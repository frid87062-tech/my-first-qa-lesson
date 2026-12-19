import java.util.Scanner;
public class Lesson2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
//for (int i = 1; i<=20 ; i+=2) {
//    System.out.println(i);

//    int i = 1;
//    while (i <= 20) {
//        if (i % 2 == 0) {
//            System.out.println(i);
//        }
//        i++;
//    }

//        for (int i = 1 ; i<=30 ; i+=2)
//            System.out.println(i);

//        int sum = 0 ;
//        for (int i = 1 ; i<=100 ; i++){
//            sum = sum +i;
//        }
//        System.out.println(sum);

//        for (int i = 1 ; i<=50 ; i++){
//            if (i%5 == 0)
//                System.out.println(i);
//        }
//        for (int i = 1 ; i<=10 ; i++)
//            System.out.println(i * i);
//        int say = 0;
//
//        while (say <= 50) {
//            say = say + 1;
//        }
//        System.out.println(say);

//      int cut = 0;
//      int tek = 0;
//      for (int i = 1 ; i<=100 ; i++)
//          if (i % 2 ==0)
//              cut++;
//      else
//
//          tek++;
//        System.out.println(cut);
//        System.out.println((tek));
//        System.out.println("Eded daxil edin");
//        int n = scanner.nextInt();
//        int cem = 0;
//        int hasil = 1;
//        for (int i = 1 ; i<=n ; i++) {
//            cem = cem + i;
//            hasil = i * hasil;
//
//        }
//        System.out.println("Cem" + cem);
//        System.out.println("Hasil" + hasil);

//int say = 0;
//for (int i = 1; i<=50 ; i++) {
//    if (i % 3 == 0 || i % 5 == 0)
//        System.out.println(i);
//        say = say + 1;
//    System.out.println("Say " + say);
//}
//for (int i = 1; i<=10 ; i++) {
//    if (i == 5) {
//        break;
//    }
//    System.out.println(i);
//}
//for (int i = 1 ; i<=20 ; i++) {
//    if (i == 10) {
//        break;
//    }
//    System.out.println(i);
//}
//for (int i = 1 ; i<=15 ; i++) {
//    if (i == 7) {
//        continue;
//    }
//    System.out.println(i);
//}
//
//for (int i = 1; i<=20 ; i++){
//    if (i%2==0) {
//        continue;
//    }
//    System.out.println("Tek numbers : " + i);
//}

//        for (int i = 1; i<=10 ; i++) {
//            if (i == 8) {
//                break;
//            }
//            System.out.println(i);
//        }

        int secret = 37;
        int eded = 0;
        int cehd = 0;
        Scanner sc = new Scanner(System.in);

        while (eded != secret) {
            System.out.print("Eded daxil edin: ");
            eded = sc.nextInt();
            cehd++;

            if (eded > secret) {
                System.out.println("Boyukdur");
            } else if (eded < secret) {
                System.out.println("Kicikdir");
            }
        }

        System.out.println("Gizli eded tapildi");
        System.out.println("Cehd sayı: " + cehd);


        int[] num = {4, 9, 2, 7, 10, 1, 8, 3, 6, 5};
        int cem = 0;
        int max = num[0];
        int min = num[0];
        int cut = 0;
        for (int i = 0; i < num.length; i++) {
            cem += num[i];

            if (num[i] > max) {
                max = num[i];
            }
            if (num[i] < min) {
                min = num[i];
            }
            if (num[i] % 2 == 0) {
                cut++;
            }
        }
        double avg = cem / 10.0;
        System.out.println("Cəm: " + cem);
        System.out.println("Orta: " + avg);
        System.out.println("Max: " + max);
        System.out.println("Min: " + min);
        System.out.println("Cüt elementlərin sayı: " + cut);




        System.out.print("Metn daxil edin: ");
        String text = sc.nextLine();

        int boyukherf = 0;
        int kicikherf = 0;
        int reqem = 0;
        int bosluq = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (Character.isUpperCase(ch)) {
                boyukherf++;
            } else if (Character.isLowerCase(ch)) {
                kicikherf++;
            } else if (Character.isDigit(ch)) {
                reqem++;
            } else if (ch == ' ') {
                bosluq++;
            }
        }

        System.out.println("Böyük hərflər: " + boyukherf);
        System.out.println("Kiçik hərflər: " + kicikherf);
        System.out.println("Rəqəmlər: " + reqem);
        System.out.println("Boşluqlar: " + bosluq);
    }


    }











