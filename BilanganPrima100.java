public class BilanganPrima100 {

    public static void main(String[] args) {

        for (int i = 2; i<= 100; i++){
            boolean isPrima = true;

            for (int j = 2; j<= i / 2; j++) {
                if (i % j == 0) {
                    isPrima = false;
                    break;
                }
            }

            if (isPrima) {
                System.out.print(i + " ");
            }
        }
    }
}
