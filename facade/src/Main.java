class InventoryService {
    public boolean checkStock(String productId, int quantity) {
        System.out.println("InventoryService: Checking stock for product " + productId + " with quantity " + quantity);
        return true;
    }
}

class PaymentProcessor {
    public boolean chargeCard(double amount, String cardNumber) {
        System.out.println("PaymentProcessor: Charging $" + amount + " to card ending in " + cardNumber.substring(cardNumber.length() - 4));
        return true;
    }
}

class ShippingService {
    public String createShipment(String customerAddress, String productId) {
        String trackingNumber = "TRACK" + System.currentTimeMillis();
        System.out.println("ShippingService: Creating shipment for product " + productId + " to address: " + customerAddress);
        System.out.println("ShippingService: Tracking number generated: " + trackingNumber);
        return trackingNumber;
    }
}

class NotificationService {
    public void sendConfirmationEmail(String customerEmail, String orderId) {
        System.out.println("NotificationService: Sending confirmation email to " + customerEmail + " for order " + orderId);
    }
}

class OrderProcessingFacade {
    private InventoryService inventoryService;
    private PaymentProcessor paymentProcessor;
    private ShippingService shippingService;
    private NotificationService notificationService;

    public OrderProcessingFacade() {
        this.inventoryService = new InventoryService();
        this.paymentProcessor = new PaymentProcessor();
        this.shippingService = new ShippingService();
        this.notificationService = new NotificationService();
    }

    public boolean placeOrder(String productId, int quantity, double amount, String cardNumber, String customerEmail, String customerAddress) {
        System.out.println("\n========== Order Processing Started ==========");

        boolean stockAvailable = inventoryService.checkStock(productId, quantity);
        if (!stockAvailable) {
            System.out.println("Order failed: Product out of stock");
            return false;
        }

        boolean paymentSuccessful = paymentProcessor.chargeCard(amount, cardNumber);
        if (!paymentSuccessful) {
            System.out.println("Order failed: Payment processing failed");
            return false;
        }

        String trackingNumber = shippingService.createShipment(customerAddress, productId);

        String orderId = "ORD" + System.currentTimeMillis();
        notificationService.sendConfirmationEmail(customerEmail, orderId);

        System.out.println("========== Order Processing Completed Successfully ==========");
        System.out.println("Order ID: " + orderId);
        System.out.println("Tracking Number: " + trackingNumber);

        return true;
    }
}

public class Main {
    public static void main(String[] args) {
        OrderProcessingFacade orderFacade = new OrderProcessingFacade();

        String productId = "PROD12345";
        int quantity = 2;
        double amount = 99.99;
        String cardNumber = "1234567812345678";
        String customerEmail = "customer@example.com";
        String customerAddress = "123 Main Street, New York, NY 10001";

        boolean orderSuccess = orderFacade.placeOrder(productId, quantity, amount, cardNumber, customerEmail, customerAddress);

        if (orderSuccess) {
            System.out.println("\nClient: Order placed successfully!");
        } else {
            System.out.println("\nClient: Order placement failed!");
        }
    }
}