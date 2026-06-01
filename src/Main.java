public class Main {
    public static void main(String[] args) {
        runUserValidationExample();
        System.out.println();

        runServicePriceCalculatorExample();
        System.out.println();

        runStoreOrderExample();
        System.out.println();

        runLibraryAccountExample();
    }

    private static void runUserValidationExample() {
        UserValidator validator = new UserValidator();

        validator.addRule(form -> form.email().contains("@"));
        validator.addRule(form -> form.password().length() >= 8);
        validator.addRule(form -> form.age() >= 18);

        UserForm form = new UserForm("anna@example.com", "secure123", 20);

        System.out.println("User form valid: " + validator.isValid(form));
    }

    private static void runServicePriceCalculatorExample() {
        ServiceOrder order = new ServiceOrder("Alpha Company", 10, 120.0);
        PriceCalculator calculator = new PriceCalculator();

        PriceStrategy standard = o -> o.hours() * o.hourlyRate();
        PriceStrategy discount = o -> o.hours() * o.hourlyRate() * 0.90;
        PriceStrategy weekend = o -> o.hours() * o.hourlyRate() * 1.25;

        System.out.println("Standard price: " + calculator.calculate(order, standard));
        System.out.println("Discount price: " + calculator.calculate(order, discount));
        System.out.println("Weekend price: " + calculator.calculate(order, weekend));
    }

    private static void runStoreOrderExample() {
        Order order = new Order("ORD-100", "Anna Kowalska");

        order.addItem(new Order.OrderItem("Keyboard", 249.99, 1));
        order.addItem(new Order.OrderItem("Mouse", 99.99, 2));

        OrderSummary summary = new OrderSummary(
                order.getOrderNumber(),
                order.getCustomerName(),
                order.total()
        );

        System.out.println(summary);
    }

    private static void runLibraryAccountExample() {
        LibraryAccount account = new LibraryAccount("John Smith", 3, 5);
        LibraryAccount.FineCalculator calculator = account.new FineCalculator();

        double fine = calculator.calculate();

        MessagePrinter printer = message -> System.out.println("[LIBRARY] " + message);
        printer.print("Reader: " + account.getReaderName() + ", fine: " + fine + " PLN");
    }
}