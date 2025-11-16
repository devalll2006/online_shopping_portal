
import java.sql.*;
import java.util.Scanner;

public class OnlineShoppingPortal {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        DBConnect db = new DBConnect();

        if (db.con != null) {
            System.out.println("Connection successful");
            boolean exit = false;
            SimpleArrayDeque deque = new SimpleArrayDeque(); // Initialize deque

            while (!exit) {
                System.out.println("1. Register");
                System.out.println("2. Login");
                System.out.println("3. Admin Login");
                System.out.println("4. Exit");
                System.out.print("Choose option: ");
                int option = scanner.nextInt();
                scanner.nextLine(); // consume newline

                switch (option) {
                    case 1:
                        registerCustomer(db.con);
                        break;
                    case 2:
                        loginCustomer(db.con, deque);
                        break;
                    case 3:
                        adminLogin(db.con);
                        break;
                    case 4:
                        exit = true;
                        break;
                    default:
                        System.out.println("Invalid option. Try again.");
                }
            }

            db.con.close();
        } else {
            System.out.println("Connection failed");
        }
    }

    // Register customer
    public static void registerCustomer(Connection connection) throws Exception {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        System.out.print("Enter address: ");
        String address = scanner.nextLine();
        System.out.print("Enter phone number: ");
        String phoneNumber = scanner.nextLine();

        String sql = "INSERT INTO customers (username, email, password, address, phone_number) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, username);
        statement.setString(2, email);
        statement.setString(3, password);
        statement.setString(4, address);
        statement.setString(5, phoneNumber);
        int r = statement.executeUpdate();

        if (r > 0) {
            System.out.println("Customer registered successfully!");
        } else {
            System.out.println("Registration unsuccessful");
        }
        statement.close();
    }

    // Login customer
    public static void loginCustomer(Connection connection, SimpleArrayDeque deque) throws Exception {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        String sql = "SELECT customer_id FROM customers WHERE username = ? AND password = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, username);
        statement.setString(2, password);

        ResultSet resultSet = statement.executeQuery();
        if (resultSet.next()) {
            int customerId = resultSet.getInt("customer_id");
            System.out.println("Login successful!");

            // Enter customer portal
            customerPortal(connection, customerId, deque);
        } else {
            System.out.println("Invalid email or password.");
        }

        resultSet.close();
        statement.close();
    }

    // Admin login
    public static void adminLogin(Connection connection) throws Exception {
        System.out.print("Enter admin username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        String sql = "SELECT admin_id FROM admin WHERE username = ? AND password = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, username);
        statement.setString(2, password);

        ResultSet resultSet = statement.executeQuery();
        if (resultSet.next()) {
            System.out.println("Admin login successful!");
            adminPortal(connection);
        } else {
            System.out.println("Invalid admin credentials.");
        }

        resultSet.close();
        statement.close();
    }

    // Admin portal
    public static void adminPortal(Connection connection) throws Exception {
        boolean exit = false;

        while (!exit) {
            System.out.println("Admin Portal:");
            System.out.println("1. Add Product");
            System.out.println("2. User Management");
            System.out.println("3. Product Management");
            System.out.println("4. Inventory Management");
            System.out.println("5. Reporting & Analytics");
            System.out.println("6. Get Total Sales for Product");
            System.out.println("7. Logout");
            System.out.print("Choose option: ");
            int option = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (option) {
                case 1:
                    addProduct(connection);
                    break;
               
                case 2:
                    userManagement(connection);
                    break;
                case 3:
                    productManagement(connection);
                    break;
                case 4:
                    inventoryManagement(connection);
                    break;
                case 5:
                    generateReports(connection);
                    break;
                    case 6:
                    getTotalSalesForProduct(connection);
                    break;
                case 7:
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    // User management (Admin)
    public static void userManagement(Connection connection) throws Exception {
        System.out.println("User Management:");
        System.out.println("1. View All Users");
        System.out.println("2. Update User");
        System.out.println("3. Delete User");
        System.out.print("Choose option: ");
        int option = scanner.nextInt();
        scanner.nextLine(); // consume newline

        switch (option) {
            case 1:
                viewAllUsers(connection);
                break;
            case 2:
                updateUser(connection);
                break;
            case 3:
                deleteUser(connection);
                break;
            default:
                System.out.println("Invalid option.");
        }
    }

    // View all users
    public static void viewAllUsers(Connection connection) throws Exception {
        String sql = "SELECT customer_id, username, email,address,phone_number FROM customers";
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery();

        System.out.println("All Users:");
        while (resultSet.next()) {
            int customerId = resultSet.getInt("customer_id");
            String username = resultSet.getString("username");
            String email = resultSet.getString("email");
            String address = resultSet.getString("address");
            String phone_number = resultSet.getString("phone_number");


            System.out.println("ID: " + customerId + ", Username: " + username + ", Email: " + email +  "  , Address: "+ address+" , phone_number"+phone_number);
        }

        resultSet.close();
        statement.close();
    }

    // Update user
    public static void updateUser(Connection connection) throws Exception {
        System.out.print("Enter user ID to update: ");
        int userId = scanner.nextInt();
        scanner.nextLine(); // consume newline
    
        System.out.print("Enter new email: ");
        String email = scanner.nextLine();
        System.out.print("Enter new address: ");
        String address = scanner.nextLine();
        System.out.print("Enter new phone number: ");
        String phoneNumber = scanner.nextLine();
    
        String sql = "UPDATE customers SET email = ?, address = ?, phone_number = ? WHERE customer_id = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, email);
        statement.setString(2, address);
        statement.setString(3, phoneNumber);
        statement.setInt(4, userId);
        int r = statement.executeUpdate();
    
        if (r > 0) {
            System.out.println("User updated successfully!");
        } else {
            System.out.println("Update unsuccessful");
        }
    
        statement.close();
    }

    // Delete user
    public static void deleteUser(Connection connection) throws Exception {
        System.out.print("Enter user ID to delete: ");
        int userId = scanner.nextInt();
        scanner.nextLine(); // consume newline

        String sql = "DELETE FROM customers WHERE customer_id = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, userId);
        int r = statement.executeUpdate();

        if (r > 0) {
            System.out.println("User deleted successfully!");
        } else {
            System.out.println("Deletion unsuccessful");
        }

        statement.close();
    }

    // Product management (Admin)
    public static void productManagement(Connection connection) throws Exception {
        System.out.println("Product Management:");
        System.out.println("1. Add Product");
        System.out.println("2. Update Product");
        System.out.println("3. Delete Product");
        System.out.print("Choose option: ");
        int option = scanner.nextInt();
        scanner.nextLine(); // consume newline

        switch (option) {
            case 1:
                addProduct(connection);
                break;
            case 2:
                updateProduct(connection);
                break;
            case 3:
                deleteProduct(connection);
                break;
            default:
                System.out.println("Invalid option.");
        }
    }

    // Add product
    public static void addProduct(Connection connection) throws Exception {
        System.out.print("Enter product name: ");
        String productName = scanner.nextLine();
        System.out.print("Enter product price: ");
        double price = scanner.nextDouble();
        scanner.nextLine(); // consume newline
        System.out.print("Enter product description: ");
        String description = scanner.nextLine();

        String sql = "INSERT INTO products (product_name, price, description) VALUES (?, ?, ?)";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, productName);
        statement.setDouble(2, price);
        statement.setString(3, description);
        int r = statement.executeUpdate();

        if (r > 0) {
            System.out.println("Product added successfully!");
        } else {
            System.out.println("Product addition unsuccessful");
        }

        statement.close();
    }

    // Update product
    public static void updateProduct(Connection connection) throws Exception {
        System.out.print("Enter product ID to update: ");
        int productId = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.print("Enter new product name: ");
        String productName = scanner.nextLine();
        System.out.print("Enter new price: ");
        double price = scanner.nextDouble();
        scanner.nextLine(); // consume newline
        System.out.print("Enter new description: ");
        String description = scanner.nextLine();

        String sql = "UPDATE products SET product_name = ?, price = ?, description = ? WHERE product_id = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, productName);
        statement.setDouble(2, price);
        statement.setString(3, description);
        statement.setInt(4, productId);
        int r = statement.executeUpdate();

        if (r > 0) {
            System.out.println("Product updated successfully!");
        } else {
            System.out.println("Product update unsuccessful");
        }

        statement.close();
    }

    // Delete product
    public static void deleteProduct(Connection connection) throws Exception {
        System.out.print("Enter product ID to delete: ");
        int productId = scanner.nextInt();
        scanner.nextLine(); // consume newline

        String sql = "DELETE FROM products WHERE product_id = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, productId);
        int r = statement.executeUpdate();

        if (r > 0) {
            System.out.println("Product deleted successfully!");
        } else {
            System.out.println("Product deletion unsuccessful");
        }

        statement.close();
    }

    // Inventory management (Admin)
    public static void inventoryManagement(Connection connection) throws Exception {
        System.out.println("Inventory Management:");
        System.out.println("1. View Inventory");
        System.out.println("2. Update Inventory");
        System.out.print("Choose option: ");
        int option = scanner.nextInt();
        scanner.nextLine(); // consume newline

        switch (option) {
            case 1:
                viewInventory(connection);
                break;
            case 2:
                updateInventory(connection);
                break;
            default:
                System.out.println("Invalid option.");
        }
    }

    // View inventory
    public static void viewInventory(Connection connection) throws Exception {
        String sql = "SELECT product_id, product_name, quantity FROM inventory";
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery();

        System.out.println("Inventory:");
        while (resultSet.next()) {
            int productId = resultSet.getInt("product_id");
            String productName = resultSet.getString("product_name");
            int quantity = resultSet.getInt("quantity");
            System.out.println("Product ID: " + productId + ", Name: " + productName + ", Quantity: " + quantity);
        }

        resultSet.close();
        statement.close();
    }

    // Update inventory
    public static void updateInventory(Connection connection) throws Exception {
        System.out.print("Enter product ID to update: ");
        int productId = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.print("Enter new quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine(); // consume newline

        String sql = "UPDATE inventory SET quantity = ? WHERE product_id = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, quantity);
        statement.setInt(2, productId);
        int r = statement.executeUpdate();

        if (r > 0) {
            System.out.println("Inventory updated successfully!");
        } else {
            System.out.println("Inventory update unsuccessful");
        }

        statement.close();
    }

    // Reporting & analytics (Admin)
    public static void generateReports(Connection connection) throws Exception {
        System.out.println("Reporting & Analytics:");
        System.out.println("1. Sales Report");
        System.out.println("2. Customer Report");
        System.out.print("Choose option: ");
        int option = scanner.nextInt();
        scanner.nextLine(); // consume newline

        switch (option) {
            case 1:
                generateSalesReport(connection);
                break;
            case 2:
                generateCustomerReport(connection);
                break;
            default:
                System.out.println("Invalid option.");
        }
    }

    // Generate sales report
    public static void generateSalesReport(Connection connection) throws Exception {
        String sql = "SELECT * FROM sales_report"; // Update with your actual sales report query
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery();

        System.out.println("Sales Report:");
        while (resultSet.next()) {
            // Display sales report details
            System.out.println("Sales ID: " + resultSet.getInt("sales_id") + ", Total Amount: " + resultSet.getDouble("total_amount"));
        }

        resultSet.close();
        statement.close();
    }

    // Generate customer report
    public static void generateCustomerReport(Connection connection) throws Exception {
        String sql = "SELECT * FROM customer_report"; // Update with your actual customer report query
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery();

        System.out.println("Customer Report:");
        while (resultSet.next()) {
            // Display customer report details
            System.out.println("Customer ID: " + resultSet.getInt("customer_id") + ", Total Orders: " + resultSet.getInt("total_orders"));
        }

        resultSet.close();
        statement.close();
    }
    public static void getTotalSalesForProduct(Connection connection) throws Exception {
        System.out.print("Enter product ID to get total sales: ");
        int productId = scanner.nextInt();
        scanner.nextLine(); // consume newline
    
        String sql = "{CALL GetTotalSalesForProduct(?, ?)}";
        CallableStatement statement = connection.prepareCall(sql);
        statement.setInt(1, productId);
        statement.registerOutParameter(2, Types.DOUBLE);
    
        statement.execute();
    
        double totalSales = statement.getDouble(2);
        System.out.println("Total sales for product ID " + productId + ": " + totalSales);
    
        statement.close();
    }

    // Customer portal
    public static void customerPortal(Connection connection, int customerId, SimpleArrayDeque deque) throws Exception {
        boolean exit = false;

        while (!exit) {
            System.out.println("Customer Portal:");
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Remove from Cart");
            System.out.println("5. Place Order");
            System.out.println("6. Track Order");
            System.out.println("7. Logout");
            System.out.print("Choose option: ");
            int option = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (option) {
                case 1:
                    viewProducts(connection);
                    break;
                case 2:
                    addToCart(connection, customerId, deque);
                    break;
                case 3:
                    viewCart(deque);
                    break;
                case 4:
                    removeFromCart(deque);
                    break;
                case 5:
                    placeOrder(connection, customerId, deque);
                    break;
                case 6:
                    trackOrder(connection, customerId);
                    break;
                case 7:
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    // View products
    public static void viewProducts(Connection connection) throws Exception {
        String sql = "SELECT * FROM products";
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery();

        System.out.println("Products:");
        while (resultSet.next()) {
            int productId = resultSet.getInt("product_id");
            String productName = resultSet.getString("product_name");
            double price = resultSet.getDouble("price");
            System.out.println("Product ID: " + productId + ", Name: " + productName + ", Price: " + price);
        }

        resultSet.close();
        statement.close();
    }

    // Add to cart
    public static void addToCart(Connection connection, int customerId, SimpleArrayDeque deque) throws Exception {
        System.out.print("Enter product ID to add to cart: ");
        int productId = scanner.nextInt();
        scanner.nextLine(); // consume newline

        String sql = "SELECT product_name, price FROM products WHERE product_id = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, productId);
        ResultSet resultSet = statement.executeQuery();

        if (resultSet.next()) {
            String productName = resultSet.getString("product_name");
            double price = resultSet.getDouble("price");
            deque.add(productId, productName, price);
            System.out.println("Product added to cart.");
        } else {
            System.out.println("Product not found.");
        }

        resultSet.close();
        statement.close();
    }

    // View cart
    public static void viewCart(SimpleArrayDeque deque) {
        deque.display();
    }

    // Remove from cart
    public static void removeFromCart(SimpleArrayDeque deque) {
        deque.removeLast();
        System.out.println("Last item removed from cart.");
    }

    // Place order
    public static void placeOrder(Connection connection, int customerId, SimpleArrayDeque deque) throws Exception {
        if (deque.isEmpty()) {
            System.out.println("Cart is empty. Cannot place order.");
            return;
        }

        String sql = "INSERT INTO orders (customer_id, order_date) VALUES (?, CURRENT_DATE)";
        PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        statement.setInt(1, customerId);
        int r = statement.executeUpdate();

        if (r > 0) {
            ResultSet generatedKeys = statement.getGeneratedKeys();
            if (generatedKeys.next()) {
                int orderId = generatedKeys.getInt(1);

                while (!deque.isEmpty()) {
                    SimpleArrayDeque.CartItem item = deque.get(0);
                    addOrderItem(connection, orderId, item.getProductId(), item.getPrice());
                    deque.removeLast();
                }

                System.out.println("Order placed successfully! Order ID: " + orderId);
            }
            generatedKeys.close();
        } else {
            System.out.println("Order placement unsuccessful");
        }

        statement.close();
    }

    // Add order item
    public static void addOrderItem(Connection connection, int orderId, int productId, double price) throws Exception {
        String sql = "INSERT INTO order_items (order_id, product_id, price) VALUES (?, ?, ?)";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, orderId);
        statement.setInt(2, productId);
        statement.setDouble(3, price);
        statement.executeUpdate();
        statement.close();
    }
     // Track order
    public static void trackOrder(Connection connection, int customerId) throws Exception {
        System.out.print("Enter order ID to track: ");
        int orderId = scanner.nextInt();
        scanner.nextLine(); // consume newline

        String sql = "SELECT * FROM orders WHERE order_id = ? AND customer_id = ?";
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, orderId);
        statement.setInt(2, customerId);
        ResultSet resultSet = statement.executeQuery();

        if (resultSet.next()) {
            System.out.println("Order ID: " + resultSet.getInt("order_id") + ", Order Date: " + resultSet.getDate("order_date"));
        } else {
            System.out.println("Order not found or does not belong to you.");
        }

        resultSet.close();
        statement.close();
    }
}
