public class Code15 {
    public static void main(String[] args) {
        String email = "test@gmail.com";

        boolean valid =
                email.indexOf('@') > 0 &&
                email.indexOf('@') == email.lastIndexOf('@') &&
                email.contains(".") &&
                !email.contains(" ");

        System.out.println(valid ? "Valid" : "Invalid");
    }
}
