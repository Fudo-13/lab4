package ru.bsuedu.cad.lab.app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ru.bsuedu.cad.lab.entity.Category;
import ru.bsuedu.cad.lab.entity.Customer;
import ru.bsuedu.cad.lab.entity.Order;
import ru.bsuedu.cad.lab.entity.Product;
import ru.bsuedu.cad.lab.repository.CategoryRepository;
import ru.bsuedu.cad.lab.repository.CustomerRepository;
import ru.bsuedu.cad.lab.repository.ProductRepository;
import ru.bsuedu.cad.lab.service.OrderService;

import java.math.BigDecimal;

public class App {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        CategoryRepository categoryRepository = context.getBean(CategoryRepository.class);
        ProductRepository productRepository = context.getBean(ProductRepository.class);
        CustomerRepository customerRepository = context.getBean(CustomerRepository.class);
        OrderService orderService = context.getBean(OrderService.class);

        Category category = new Category(1, "Корм", "Корма для животных");
        categoryRepository.save(category);

        Product product = new Product(
                1,
                "Корм для собак",
                "Сухой корм",
                category,
                new BigDecimal("1200.00"),
                10,
                "dog-food.jpg"
        );
        productRepository.save(product);

        Customer customer = new Customer(
                1,
                "Иван Петров",
                "ivan@mail.ru",
                "+79993231233",
                "Белгород, ул. Центральная, 1"
        );
        customerRepository.save(customer);

        Order order = orderService.createOrder(1, 1, 2);

        System.out.println("Создан заказ: " + order.getOrderId());
        System.out.println("Сумма заказа: " + order.getTotalPrice());
        System.out.println("Статус заказа: " + order.getStatus());

        System.out.println("Список заказов из базы:");
        for (Order item : orderService.findAllOrders()) {
            System.out.println(
                    "Заказ №" + item.getOrderId()
                            + ", сумма: " + item.getTotalPrice()
                            + ", статус: " + item.getStatus()
            );
        }

        context.close();
    }
}