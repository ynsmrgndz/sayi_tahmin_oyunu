import java.util.Random;
import java.util.Scanner;

public class sayiTahminOyunu {

    public static void main(String[] args) {

      //  Scanner scanner = new Scanner(System.in);
        String tekrar;
        Scanner scanner;


        do {
           System.out.println("Sayi tahmin oyununa hosgeldin");

           Random random = new Random();
           int hedef = random.nextInt(100) + 1;
            System.out.println(hedef);

           int deneme = 0;

           System.out.println("Lutfen 0 - 100 arasinda tahminini gir. ");



           while (true) {
               scanner = new Scanner(System.in);


               try {


                   int tahmin = scanner.nextInt();


                   if (tahmin < hedef && tahmin > -1) {
                       System.out.println("Tahminin tuttugum sayidan kucuk , daha buyuk bir tahmin gir ");
                       deneme++;

                   } else if (tahmin < 101 && tahmin > hedef) {
                       System.out.println("Tahminin tuttugum sayidan buyuk , daha kucuk bir tahmin gir ");
                       deneme++;

                   } else if (tahmin <= -1 || tahmin >= 101) {
                       System.out.println("Lutfen 0-100 arasinda bir sayi gir ");
                       deneme++;

                   } else {
                       System.out.println("Tebrikler tuttugum sayiyi buldun ");
                       deneme++;
                       System.out.println("Oyunu " + deneme + " deneme sonrasinda kazandin");
                       break;
                   }if (deneme == 6) {

                       System.out.println((deneme) + " Deneme sonrasi oyunu kaybettin. Tuttugum sayi " + hedef + " idi.");
                       break;

                   }
               } catch (Exception e) {
                   System.out.println("Lutfen sadece sayi gir!");
                   deneme++;
                   scanner.next();
               }

           }
            do {
                System.out.println("Oyunu tekrar oynamak ister misin? (E / H)");
                tekrar = scanner.next();
                if (!tekrar.equalsIgnoreCase("E") && !tekrar.equalsIgnoreCase("H")) {
                    System.out.println("Lütfen sadece E veya H gir.");
                }
            } while (!tekrar.equalsIgnoreCase("E") && !tekrar.equalsIgnoreCase("H"));

            if (tekrar.equalsIgnoreCase("H")) {
                System.out.println("Görüşmek üzere!");
                break;
            }

       }while (true);







        }

    }