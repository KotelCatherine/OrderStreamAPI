package ru.itk;


import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {

        List<Order> orders = List.of(
                new Order("Laptop", 1200.0),
                new Order("Smartphone", 800.0),
                new Order("Laptop", 1500.0),
                new Order("Tablet", 500.0),
                new Order("Smartphone", 900.0)
        );

        //2 Группируйте заказы по продуктам.
        Map<String, Long> collect = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getProduct, Collectors.counting()
                ));

        System.out.println("Сгруппированные заказы по продуктам: \n" + collect);

        //3 Для каждого продукта найдите общую стоимость всех заказов.
        Map<String, Double> totalCostOrders = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getProduct, Collectors.summingDouble(Order::getCost)
                ));

        System.out.println("Общая стоимость заказов для каждого продукта: \n" + totalCostOrders);

        //4 Отсортируйте продукты по убыванию общей стоимости.
        LinkedHashMap<String, Double> reversedTotalCost = totalCostOrders.entrySet()
                .stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (oldValue, newValue) -> oldValue,
                        LinkedHashMap::new));

        System.out.println("Отсортируйте продукты по убыванию общей стоимости: \n" + reversedTotalCost);

        //5 Выберите три самых дорогих продукта
        Stream<Map.Entry<String, Double>> topThreeProducts = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getProduct, Collectors.summingDouble(Order::getCost)
                ))
                .entrySet()
                .stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(3);

        //6
        topThreeProducts
                .forEach(entry -> System.out.println(entry.getKey() + " - " + entry.getValue()));

    }
}