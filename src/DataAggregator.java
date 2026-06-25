import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadLocalRandom;

public class DataAggregator {

    // Имитация вызова сервиса цены
    private double fetchPrice(String productName) {
        randomDelay();
        if (Math.random() < 0.2) {
            throw new RuntimeException("Ошибка получения цены");
        }
        return 899.99 + ThreadLocalRandom.current().nextDouble(-50, 50);
    }

    // Имитация вызова сервиса описания
    private String fetchDescription(String productName) {
        randomDelay();
        if (Math.random() < 0.2) {
            throw new RuntimeException("Ошибка получения описания");
        }
        return "Описание для " + productName + ": мощный и надёжный.";
    }

    // Имитация вызова сервиса рейтинга
    private double fetchRating(String productName) {
        randomDelay();
        if (Math.random() < 0.2) {
            throw new RuntimeException("Ошибка получения рейтинга");
        }
        return 4.0 + ThreadLocalRandom.current().nextDouble(0, 1.5);
    }

    // Случайная задержка от 1 до 3 секунд
    private void randomDelay() {
        try {
            int delayMs = ThreadLocalRandom.current().nextInt(1000, 3001);
            Thread.sleep(delayMs);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Прерывание во время задержки", e);
        }
    }

    public ProductInfo aggregateProductInfo(String productName) {
        CompletableFuture<Double> priceFuture = CompletableFuture
                .supplyAsync(() -> fetchPrice(productName))
                .exceptionally(ex -> {
                    System.err.println("Падение цены: " + ex.getMessage());
                    return 0.0;
                });

        CompletableFuture<String> descFuture = CompletableFuture
                .supplyAsync(() -> fetchDescription(productName))
                .exceptionally(ex -> {
                    System.err.println("Падение описания: " + ex.getMessage());
                    return "Нет данных";
                });

        CompletableFuture<Double> ratingFuture = CompletableFuture
                .supplyAsync(() -> fetchRating(productName))
                .exceptionally(ex -> {
                    System.err.println("Падение рейтинга: " + ex.getMessage());
                    return 0.0;
                });

        CompletableFuture<ProductInfo> resultFuture = CompletableFuture
                .allOf(priceFuture, descFuture, ratingFuture)
                .thenApply(v -> new ProductInfo(
                        productName,
                        priceFuture.join(),
                        descFuture.join(),
                        ratingFuture.join()
                ));

        return resultFuture.join();
    }
}
