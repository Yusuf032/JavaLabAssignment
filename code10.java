public class code10 {
    public static void main(String[] args) {
        System.out.println("Testing MySQL Connector...");
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver Loaded Successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}
