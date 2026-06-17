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
import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ProductStorage productStorage = new ProductStorage();
        UserStorage userStorage = new UserStorage();
        CartStorage cartStorage = new CartStorage();
        OrderStorage orderStorage = new OrderStorage();

        ProductService productService = new ProductService(productStorage);
        UserService userService = new UserService(userStorage);  // пока без CartStorage, мы убрали

        CartService cartService = new CartService(cartStorage, productStorage);
        OrderService orderService = new OrderService(cartStorage, orderStorage);
        while (true) {
            System.out.println("Выберите действие:");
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
            int action = scanner.nextInt();
            scanner.nextLine();
            switch (action) {
                case 1:
                    System.out.println("Введите название товара");
                    String name = scanner.nextLine();
                    System.out.println("Введите цену товара");
                    double price = scanner.nextDouble();
                    System.out.println("Введите количество товара");
                    int stock = scanner.nextInt();

                    try {
                        Product created = productService.createProduct(name, price, stock);
                        System.out.println("Создан:" + created);
                    } catch (Exception e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    }
                    break;
                case 2:
                    System.out.println("Введите id товара");
                    Long id = scanner.nextLong();
                    scanner.nextLine();

                    try {
                        Product product = productService.getProductById(id);
                        System.out.println("Найден: " + product);
                    } catch (Exception e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    }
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
                    System.out.println("Введите id товара");
                    Long deletedId = scanner.nextLong();
                    scanner.nextLine();
                    try {
                        boolean deleted = productService.deleteProduct(deletedId);
                        System.out.println("Удалён: " + deleted);
                    } catch (Exception e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    }
                    break;
                case 5:
                    System.out.println("Введите email пользователя");
                    String email = scanner.nextLine();
                    System.out.println("Введите пароль пользователя");
                    String password = scanner.nextLine();
                    System.out.println("Введите роль пользователя");
                    String role = scanner.nextLine();

                    try {
                        User created = userService.register(email, password, role);
                        System.out.println("Зарегестрирован пользователь:" + created);
                    } catch (Exception e) {
                        System.out.println("Ошибка регистрации: " + e.getMessage());
                    }
                    break;
                case 6:
                    System.out.println("Введите id пользователя");
                    Long userIdForSearch = scanner.nextLong();
                    scanner.nextLine();
                    try {
                        User userByID = userService.getUserById(userIdForSearch);
                        System.out.println("Найден: " + userByID);
                    } catch (Exception e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    }
                    break;
                case 7:
                    System.out.println("Введите email");
                    String searchingEmail = scanner.nextLine();
                    try {
                        User userByEmail = userService.getUserByEmail(searchingEmail);
                        System.out.println("Найден: " + userByEmail);
                    } catch (Exception e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    }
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
                    System.out.println("Введите id пользователя");
                    Long userIdForDelete = scanner.nextLong();
                    scanner.nextLine();
                    try {
                        boolean deleted = userService.deleteUser(userIdForDelete);
                        System.out.println("Удалён: " + deleted);
                    } catch (Exception e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    }
                    break;
                case 10:
                    System.out.println("Введите id пользователя");
                    Long userIdForPutProductToCart = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Введите id продукта");
                    Long ProductIdForPutProductInCart = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println("Введите количество");
                    int quantityForPutProductInCart = scanner.nextInt();
                    try {
                        cartService.addToCart(userIdForPutProductToCart, ProductIdForPutProductInCart, quantityForPutProductInCart);
                        System.out.println("Товар успешно добавлен в корзину");
                    } catch (Exception e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    }
                    break;
                case 11:
                    System.out.println("Введите id пользователя");
                    Long userIdForShowCart = scanner.nextLong();
                    scanner.nextLine();

                    try {
                        Optional<Cart> cartOpt = cartService.getCart(userIdForShowCart);
                        if (cartOpt.isPresent() && !cartOpt.get().getItems().isEmpty()) {
                            for (CartItem item : cartOpt.get().getItems()) {
                                System.out.println(item);
                            }
                        } else {
                            System.out.println("Корзина пуста");
                        }
                    } catch (Exception e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    }
                    break;
                case 12:
                    System.out.println("Введите id пользователя");
                    Long userIdForCreateOrder = scanner.nextLong();
                    scanner.nextLine();
                    try {
                        Order order = orderService.createOrder(userIdForCreateOrder);
                        System.out.println("Заказ № " + order.getOrderId() + " успешно создан!");
                    } catch (Exception e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    }
                    break;
                case 13:
                    System.out.println("Введите id пользователя");
                    Long userIdForShowOrders = scanner.nextLong();
                    scanner.nextLine();
                    try {
                        List<Order> userOrders = orderStorage.findByUserId(userIdForShowOrders);
                        if (userOrders.isEmpty()) {
                            System.out.println("У вас нет заказов");
                        } else {
                            for (Order order : userOrders) {
                                System.out.println(order);
                            }
                        }
                    } catch (Exception e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    }
                    break;
                case 0:
                    System.out.println("До свидания!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Некорректный ввод. Попробуйте еще раз");
            }
        }
    }
}

