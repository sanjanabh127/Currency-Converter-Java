public class Main {
    public static void main(String[] args) {
        try {
            Cash.start();
        } catch (Exception e) {
            System.out.println("Error occurred: " + e.getMessage());
        }
    }
}
