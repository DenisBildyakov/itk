import java.util.concurrent.locks.ReentrantLock;

/**
 * Банковский счёт с поддержкой многопоточности.
 * Каждый счёт имеет уникальный идентификатор и защищён {@link ReentrantLock}.
 */
public class BankAccount {
    private final long id;
    private double balance;
    private final ReentrantLock lock = new ReentrantLock();

    public BankAccount(long id, double initialBalance) {
        this.id = id;
        this.balance = initialBalance;
    }

    public long getId() {
        return id;
    }

    /**
     * Пополнить счёт на указанную сумму.
     */
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        lock.lock();
        try {
            balance += amount;
        } finally {
            lock.unlock();
        }
    }

    /**
     * Снять указанную сумму со счёта.
     *
     * @return true, если снятие успешно (достаточно средств), иначе false.
     */
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be positive");
        }
        lock.lock();
        try {
            if (balance >= amount) {
                balance -= amount;
                return true;
            }
            return false;
        } finally {
            lock.unlock();
        }
    }

    /**
     * Получить текущий баланс.
     */
    public double getBalance() {
        lock.lock();
        try {
            return balance;
        } finally {
            lock.unlock();
        }
    }

    /**
     * Возвращает блокировку счёта для использования в составных операциях.
     * Доступно внутри пакета.
     */
    ReentrantLock getLock() {
        return lock;
    }
}