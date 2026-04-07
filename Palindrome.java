public class Palindrome {

    public static void main(String[] args) {
//        String kata = "madam";

        String kata = "anjing";

        String reversed = new StringBuilder(kata).reverse().toString();

        if (kata.equals(reversed)){
            System.out.println("Palidrome");
        } else {
            System.out.println("Bukan Palidrome");
        }
    }
}
