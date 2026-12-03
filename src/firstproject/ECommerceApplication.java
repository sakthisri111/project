package firstproject;


// 1. Address Class
class Address {
    private int houseNo;
    private String street;
    private String city;
    private int pincode;

    public Address(int houseNo, String street, String city, int pincode) {
        this.houseNo = houseNo;
        this.street = street;
        this.city = city;
        this.pincode = pincode;
    }

    public void displayAddress() {
        System.out.println("House No: " + houseNo);
        System.out.println("Street: " + street);
        System.out.println("City: " + city);
        System.out.println("Pincode: " + pincode);
    }
}


// 2. Customer Class
    class Customer {
        private int customerId;
        private String customerName;
        private Address address;

        public Customer(int customerId, String customerName, Address address) {
            this.customerId = customerId;
            this.customerName = customerName;
            this.address = address;
        }

        public void displayCustomer() {
            System.out.println("\n--- Customer Details ---");
            System.out.println("Customer ID: " + customerId);
            System.out.println("Customer Name: " + customerName);
            address.displayAddress();
        }
    }


    // 3. Product Class
    class Product {
        private int productId;
        private String productName;
        private double price;

        public Product(int productId, String productName, double price) {
            this.productId = productId;
            this.productName = productName;
            this.price = price;
        }

        public int getProductId() {
            return productId;
        }

        public String getProductName() {
            return productName;
        }

        public double getPrice() {
            return price;
        }

        public void displayProduct() {
            System.out.println(productId + " | " + productName + " | Rs." + price);
        }
    }


    // 4. Seller Class - Aggregation
    class Seller {
        private int sellerId;
        private String sellerName;
        private Product[] products;

        public Seller(int sellerId, String sellerName, Product[] products) {
            this.sellerId = sellerId;
            this.sellerName = sellerName;
            this.products = products;
        }

        public void displaySellerProducts() {
            System.out.println("\n--- Seller Details ---");
            System.out.println("Seller ID: " + sellerId);
            System.out.println("Seller Name: " + sellerName);

            System.out.println("\nAvailable Products:");

            for (Product p : products) {
                p.displayProduct();
            }
        }
    }


    // 5. OrderItem Class - Composition Component
    class OrderItem {
        private Product product;
        private int quantity;

        public OrderItem(Product product, int quantity) {
            this.product = product;
            this.quantity = quantity;
        }

        public double calculateItemTotal() {
            return product.getPrice() * quantity;
        }

        public void displayOrderItem() {
            System.out.println(
                    product.getProductName() +
                            " | Quantity: " + quantity +
                            " | Price: Rs." + product.getPrice() +
                            " | Total: Rs." + calculateItemTotal()
            );
        }
    }


    // 6. Order Class - Composition
    class Order {
        private int orderId;
        private Customer customer;
        private OrderItem[] items;
        private int itemCount;

        public Order(int orderId, Customer customer) {
            this.orderId = orderId;
            this.customer = customer;
            this.items = new OrderItem[10];
            this.itemCount = 0;
        }

        public void addProduct(Product product, int quantity) {
            if (quantity <= 0) {
                System.out.println("Invalid quantity");
                return;
            }

            if (itemCount == items.length) {
                System.out.println("Order is full");
                return;
            }

            items[itemCount++] = new OrderItem(product, quantity);
        }

        public void displayOrder() {
            System.out.println("\n--- Order Details ---");
            System.out.println("Order ID: " + orderId);

            System.out.println("\nOrdered Products:");

            for (int i = 0; i < itemCount; i++) {
                items[i].displayOrderItem();
            }

            System.out.println("\nTotal Order Amount: Rs." + calculateTotal());
        }

        public double calculateTotal() {
            double total = 0;

            for (int i = 0; i < itemCount; i++) {
                total += items[i].calculateItemTotal();
            }

            return total;
        }
    }


    // 7. Payment Interface
    interface Payment {
        void pay(double amount);
    }


    // 8. Refundable Interface
    interface Refundable {
        default void process() {
            System.out.println("Refund is being processed...");
        }
    }


    // 9. Reversible Interface
    interface Reversible {
        default void process() {
            System.out.println("Payment reversal is being processed...");
        }
    }


    // 10. Abstract OnlinePayment Class
    abstract class OnlinePayment {
        protected String transactionId;
        protected double amount;

        public OnlinePayment(String transactionId, double amount) {
            System.out.println("OnlinePayment Constructor Called");

            this.transactionId = transactionId;
            this.amount = amount;
        }

        public void displayTransaction() {
            System.out.println("Transaction ID: " + transactionId);
            System.out.println("Transaction Amount: Rs." + amount);
        }
    }


    // 11. UpiPayment Class
    class UpiPayment extends OnlinePayment
            implements Payment, Refundable, Reversible {

        public UpiPayment(String transactionId, double amount) {
            super(transactionId, amount);

            System.out.println("UpiPayment Constructor Called");
        }

        @Override
        public void pay(double amount) {
            System.out.println("\nPayment Method: UPI");
            System.out.println("Paid Rs." + amount + " using UPI");
        }

        @Override
        public void process() {
            System.out.println("\nUPI Refund/Reversal Options:");

            Refundable.super.process();

            Reversible.super.process();
        }
    }


    // 12. CardPayment Class
    class CardPayment extends OnlinePayment implements Payment {

        public CardPayment(String transactionId, double amount) {
            super(transactionId, amount);

            System.out.println("CardPayment Constructor Called");
        }

        @Override
        public void pay(double amount) {
            System.out.println("\nPayment Method: Card");
            System.out.println("Paid Rs." + amount + " using Card");
        }
    }


    // 13. PaymentProcessor Class
    class PaymentProcessor {

        public void processPayment(Payment payment, double amount) {
            payment.pay(amount);
        }
    }


    // 14. Main Class
    public class ECommerceApplication {

        public static void main(String[] args) {

            // Creating Address
            Address address = new Address(
                    101, "MG Road", "Bangalore", 560001
            );

            // Creating Customer
            Customer customer = new Customer(
                    1011, "Sakthisri", address
            );

            customer.displayCustomer();


            // Creating Products Independently
            Product p1 = new Product(1, "Laptop", 55000);
            Product p2 = new Product(2, "Mouse", 800);
            Product p3 = new Product(3, "Keyboard", 1500);

            Product[] products = {p1, p2, p3};


            // Creating Seller
            Seller seller = new Seller(
                    201, "ABC Electronics", products
            );

            seller.displaySellerProducts();


            // Creating Order
            Order order = new Order(301, customer);

            // Adding Products to Order
            order.addProduct(p1, 1);
            order.addProduct(p2, 2);
            order.addProduct(p3, 1);

            order.displayOrder();


            // Calculating Total Amount
            double totalAmount = order.calculateTotal();


            // Creating Payment Processor
            PaymentProcessor processor = new PaymentProcessor();


            // UPI Payment
            System.out.println("\n--- UPI Payment ---");

            UpiPayment upi = new UpiPayment(
                    "UPI101", totalAmount
            );

            Payment payment1 = upi;

            processor.processPayment(payment1, totalAmount);

            upi.displayTransaction();


            // Refund and Reversal
            upi.process();


            // Card Payment Demonstration
            System.out.println("\n--- Card Payment ---");

            CardPayment card = new CardPayment(
                    "CARD101", totalAmount
            );

            Payment payment2 = card;

            processor.processPayment(payment2, totalAmount);

            card.displayTransaction();
        }
    }
