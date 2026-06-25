public class Main {public static void main(String[] args) {
    DataAggregator aggregator = new DataAggregator();

    System.out.println("Начинаем сбор данных...");
    ProductInfo product = aggregator.aggregateProductInfo("Ноутбук");
    System.out.println("Результат: " + product);
}
}
