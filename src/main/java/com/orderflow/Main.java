package com.orderflow;

import com.orderflow.entity.*;
import com.orderflow.service.CartService;
import com.orderflow.service.OrderService;
import com.orderflow.service.ProductService;
import com.orderflow.service.UserService;
import com.orderflow.storage.CartStorage;
import com.orderflow.storage.OrderStorage;
import com.orderflow.storage.ProductStorage;
import com.orderflow.storage.UserStorage;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ProductStorage productStorage = new ProductStorage();
        UserStorage userStorage = new UserStorage();
        CartStorage cartStorage = new CartStorage();
        OrderStorage orderStorage = new OrderStorage();

        ProductService productService = new ProductService(productStorage);
        UserService userService = new UserService(userStorage);
        CartService cartService = new CartService(cartStorage, productStorage);
        OrderService orderService = new OrderService(cartStorage, orderStorage);

        while (true) {
            System.out.println("\n=== МЕНЮ ===");
            System.out.println("1. Добавить продукт");
            System.out.println("2. Найти продукт по ID");
            System.out.println("3. Показать все продукты");
            System.out.println("4. Удалить продукт");
            System.out.println("5. Зарегистрировать пользователя");
            System.out.println("6. Найти пользователя по ID");
            System.out.println("7. Найти пользователя по email");
            System.out.println("8. Показать всех пользователей");
            System.out.println("9. Удалить пользователя");
            System.out.println("10. Добавить товар в корзину");
            System.out.println("11. Показать корзину");
            System.out.println("12. Оформить заказ");
            System.out.println("13. Показать мои заказы");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            int action = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (action) {
                    case 1:
                        System.out.print("Введите название товара: ");
                        String name = scanner.nextLine();
                        System.out.print("Введите цену товара: ");
                        double price = scanner.nextDouble();
                        System.out.print("Введите количество товара: ");
                        int stock = scanner.nextInt();
                        Product created = productService.createProduct(name, price, stock);
                        System.out.println("Создан: " + created);
                        break;

                    case 2:
                        System.out.print("Введите ID товара: ");
                        Long id = scanner.nextLong();
                        Product product = productService.getProductById(id);
                        System.out.println("Найден: " + product);
                        break;

                    case 3:
                        List<Product> products = productService.getAllProducts();
                        if (products.isEmpty()) {
                            System.out.println("Товаров нет");
                        } else {
                            products.forEach(System.out::println);
                        }
                        break;

                    case 4:
                        System.out.print("Введите ID товара: ");
                        Long deleteId = scanner.nextLong();
                        boolean deleted = productService.deleteProduct(deleteId);
                        System.out.println("Удалён: " + deleted);
                        break;

                    case 5:
                        System.out.print("Введите email: ");
                        String email = scanner.nextLine();
                        System.out.print("Введите пароль (мин. 6 символов): ");
                        String password = scanner.nextLine();
                        System.out.print("Введите роль (USER/ADMIN): ");
                        String role = scanner.nextLine();
                        User user = userService.register(email, password, role);
                        System.out.println("Зарегистрирован: " + user);
                        break;

                    case 6:
                        System.out.print("Введите ID пользователя: ");
                        Long userId = scanner.nextLong();
                        User foundUser = userService.getUserById(userId);
                        System.out.println("Найден: " + foundUser);
                        break;

                    case 7:
                        System.out.print("Введите email: ");
                        String searchEmail = scanner.nextLine();
                        User userByEmail = userService.getUserByEmail(searchEmail);
                        System.out.println("Найден: " + userByEmail);
                        break;

                    case 8:
                        List<User> users = userService.getAllUsers();
                        if (users.isEmpty()) {
                            System.out.println("Пользователей нет");
                        } else {
                            users.forEach(System.out::println);
                        }
                        break;

                    case 9:
                        System.out.print("Введите ID пользователя: ");
                        Long deleteUserId = scanner.nextLong();
                        boolean userDeleted = userService.deleteUser(deleteUserId);
                        System.out.println("Удалён: " + userDeleted);
                        break;

                    case 10:
                        System.out.print("Введите ID пользователя: ");
                        Long cartUserId = scanner.nextLong();
                        System.out.print("Введите ID продукта: ");
                        Long productId = scanner.nextLong();
                        System.out.print("Введите количество: ");
                        int count = scanner.nextInt();
                        cartService.addToCart(cartUserId, productId, count);
                        System.out.println("Товар добавлен в корзину");
                        break;

                    case 11:
                        System.out.print("Введите ID пользователя: ");
                        Long showCartUserId = scanner.nextLong();
                        Cart cart = cartService.getCart(showCartUserId);
                        if (cart.isEmpty()) {
                            System.out.println("Корзина пуста");
                        } else {
                            for (CartItem item : cart.getItems()) {
                                System.out.println(item);
                            }
                        }
                        break;

                    case 12:
                        System.out.print("Введите ID пользователя: ");
                        Long orderUserId = scanner.nextLong();
                        Order order = orderService.createOrder(orderUserId);
                        System.out.println("Заказ №" + order.getOrderId() + " успешно создан!");
                        break;

                    case 13:
                        System.out.print("Введите ID пользователя: ");
                        Long ordersUserId = scanner.nextLong();
                        List<Order> userOrders = orderStorage.findByUserId(ordersUserId);
                        if (userOrders.isEmpty()) {
                            System.out.println("У вас нет заказов");
                        } else {
                            userOrders.forEach(System.out::println);
                        }
                        break;

                    case 0:
                        System.out.println("До свидания!");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Некорректный ввод. Попробуйте снова.");
                }
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }
}