import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamCollectorsExample {
    public static void main(String[] args) {
        List<Order> orders = List.of(
                new Order("Laptop", 1200.0),
                new Order("Smartphone", 800.0),
                new Order("Laptop", 1500.0),
                new Order("Tablet", 500.0),
                new Order("Smartphone", 900.0)
        );

        // Продукт и общая стоимость заказов этого продукта
        Map<String, Double> ordersGrouped = orders.stream()
                .collect(Collectors.groupingBy(Order::getProduct, Collectors.summingDouble(Order::getCost)));

        // Три самых дорогих заказа
        List<Order> sortedTop3 = orders.stream()
                .sorted(Comparator.comparingDouble(Order::getCost).reversed()).limit(3).toList();

        // Три продукта с самой высокой общей стоимостью, отсортированные
        // В выводе не участвуют, сделаны для задания (пункт 4)
        List<Map.Entry<String, Double>> sortedTop3Grouped = ordersGrouped.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed()).limit(3).toList();


        // Вывод самых дорогих продуктов, их цены и общей стоимости всх заказов
        sortedTop3.forEach(order -> System.out.println("Продукт: " + order.getProduct()
                + " | цена: " + order.getCost()
                + " | общая стоимость: " + ordersGrouped.get(order.getProduct())));
    }
}
