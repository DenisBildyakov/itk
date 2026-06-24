import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Виртуальный банк, управляющий счетами и выполняющий переводы.
 * Обеспечивает атомарность переводов и согласованность общего баланса.
 */
public class ConcurrentBank {
    private final List<BankAccount> accounts = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1);

    /**
     * Создать новый счёт с начальным балансом.
     */
    public BankAccount createAccount(double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        long id = nextId.getAndIncrement();
        BankAccount account = new BankAccount(id, initialBalance);
        synchronized (accounts) {
            accounts.add(account);
        }
        return account;
    }

    /**
     * Выполнить атомарный перевод между двумя счетами.
     * Если на счете-источнике недостаточно средств, перевод не выполняется.
     */
    public void transfer(BankAccount from, BankAccount to, double amount) {
        if (from == null || to == null) {
            throw new IllegalArgumentException("Accounts cannot be null");
        }
        if (from == to) {
            return; // перевод самому себе не имеет смысла
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        // Определяем порядок захвата блокировок по ID во избежание deadlock
        BankAccount first, second;
        if (from.getId() < to.getId()) {
            first = from;
            second = to;
        } else {
            first = to;
            second = from;
        }

        first.getLock().lock();
        try {
            second.getLock().lock();
            try {
                // Оба счета заблокированы — операция атомарна
                if (from.withdraw(amount)) {
                    to.deposit(amount);
                }
                // Если снять не удалось, ничего не делаем
            } finally {
                second.getLock().unlock();
            }
        } finally {
            first.getLock().unlock();
        }
    }

    /**
     * Возвращает общий баланс всех счетов.
     * Для согласованности блокируются все счета на время суммирования.
     */
    public double getTotalBalance() {
        // Создаём снимок списка счетов
        List<BankAccount> snapshot;
        synchronized (accounts) {
            snapshot = new ArrayList<>(accounts);
        }

        // Сортируем по ID для единообразного порядка захвата блокировок
        snapshot.sort(Comparator.comparingLong(BankAccount::getId));

        // Захватываем все блокировки
        for (BankAccount acc : snapshot) {
            acc.getLock().lock();
        }

        try {
            double total = 0;
            for (BankAccount acc : snapshot) {
                // getBalance() реентерабельно использует ту же блокировку
                total += acc.getBalance();
            }
            return total;
        } finally {
            // Освобождаем в обратном порядке
            for (int i = snapshot.size() - 1; i >= 0; i--) {
                snapshot.get(i).getLock().unlock();
            }
        }
    }
}