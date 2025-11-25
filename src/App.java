public class App {
    public static void main(String[] args) throws Exception {
        for (int i = 1; i <= 9999; i++) {
            if (Mates.esCapicua(i)) {
                System.out.print(i + " ");
            }
        }
    }
}
