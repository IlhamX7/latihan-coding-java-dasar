import java.util.Scanner;

public class BilanganPrima {

    public static boolean cekBilanganPrima(int bilangan) {
        if (bilangan <= 1) return false;
        for (int i = 2; i <= Math.sqrt(bilangan); i++) {
            if (bilangan % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukan angka: ");
        int n = input.nextInt();

        boolean result = cekBilanganPrima(n);
        if (result){
            System.out.println(n + " adalah bilangan prima");
        } else {
            System.out.println(n + " bukan bilangan prima");
        }

    }
}
