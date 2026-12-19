import java.util.Scanner;

public class Lesson1 {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);;

//
//        System.out.println("Ededi daxil edin: ");
//int number = scanner.nextInt();
//if(number>0)
//    System.out.println("Musbet");
//else if(number <0)
//    System.out.println("Menfi");
//else
//    System.out.println("Sifira beraberdir");

//
//        System.out.println("Balinizi daxil edin (0-100) :");
//        int bal = scanner.nextInt();
//        if (bal<0 || bal>100)
//            System.out.println("Yanlis bal");
//       else  if (bal>=91)
//            System.out.println("A");
//        else if (bal >= 81)
//            System.out.println("B");
//        else if (bal>=71)
//            System.out.println("C");
//        else if (bal>=61)
//            System.out.println("D");
//        else if (bal>=51)
//            System.out.println("E");
//        else
//            System.out.println("F");

//        System.out.println("1-ci eded :");
//        int a = scanner.nextInt();
//        System.out.println("2-ci eded:");
//int b = scanner.nextInt();
//        System.out.println("3-cu eded:");
//        int c = scanner.nextInt();
//        if (a>=b && a>=c)
//            System.out.println("En boyuk eded  :" + a);
//        else if (b>=c && b>=a)
//            System.out.println("En boyuk eded :" + b);
//            else
//            System.out.println("En boyuk eded :" + c);

//        System.out.println("Il daxil edin :");
//        int il = scanner.nextInt();
//        if ((il % 4 == 0 && il % 100 != 0) || il % 400 == 0)
//            System.out.println(il + " uzun ildir");
//        else
//            System.out.println(il + " uzun il deyil");
//        System.out.println("Ayin nomresi");
//        int month = scanner.nextInt();
//        switch (month) {
//            case 1:
//                System.out.println("Yanvar");
//                break;
//            case 2:
//                System.out.println("Fevral");
//                break;
//            case 3:
//                System.out.println("Mart");
//            case 4:
//                System.out.println("Aprel");
//                break;
//            case 5:
//                System.out.println("Iyun");
//                break;
//            case 6:
//                System.out.println("Iyul");
//                break;
//            case 7:
//                System.out.println("Avqust");
//                break;
//            case 8:
//                System.out.println("Sentyabr");
//                break;
//            case 9:
//                System.out.println("Oktyabr");
//            case 10:
//                System.out.println("Noyabr");
//                break;
//            case 11:
//                System.out.println("Dekabr");
//                break;
//            case 12:
//                System.out.println("Yanvar");
//                break;
//            default:
//                System.out.println("Bele ay yoxdur");

//       int ay = 3;
//   String time = switch (ay) {
//       case 1 -> "Yanvar";
//       case 2 -> "Fevral";
//       case 3 -> "Mart";
//       case 4 -> "Aprel";
//       case 5 -> "May";
//       case 6 -> "Iyun";
//       case 7 -> "Iyul";
//       case 8 -> "Avqust";
//       case 9 -> "Senyabr";
//       case 10 -> "Oktyabr";
//       case 11 -> "Noyabr";
//       case 12 -> "Dekabr";
//       default -> "Bele ay yoxdur";
//
//   };
// System.out.println(time);


//        System.out.println("Status kodu daxil edin");
//        int statusCode = scanner.nextInt();
//        String statusMessage = switch (statusCode) {
//        case 200 -> "ok";
//        case 201 -> "created";
//        case 204 -> "no site";
//        case 400 -> "bad request";
//        case 401 -> " Unauthorized";
//        case 403 -> "forbidden";
//        case 404 -> "not found";
//        case 500 -> "server error";
//        default -> "unkown status code ";
//
//        };
//        System.out.println(statusCode);


//        System.out.println("Ededi daxil edin:");
//        int eded = scanner.nextInt();
//
//        if (eded>0){
//            System.out.println("Positive");}
//        else if (eded<0){
//            System.out.println("Negativ");}
//        else{
//            System.out.println("Zero");}
//
//
//        System.out.println("Number daxil edin:");
//double number = scanner.nextDouble();
//if (number % 2 == 0)
//    System.out.println("Cut");
//else
//    System.out.println("Tek");

//        System.out.println("Yasinizi daxil edin:");
//        int age = scanner.nextInt();
//        if (age>=18)
//            System.out.println("You can vote");
//        else
//            System.out.println("You can not vote");
//
//        System.out.println("1-ci ededi daxil edin:");
//        int a = scanner.nextInt();
//        System.out.println("2-ci ededi daxil edin");
//        int b = scanner.nextInt();
//        if (a>=b)
//            System.out.println("En boyuk eded :" + a);
//        else if (b>=a)
//            System.out.println("En boyuk eded :" + b);
//        else
//            System.out.println("Number are equal");

//        System.out.println("Balinizi daxil edin");
//        int bal = scanner.nextInt();
//        if (bal>=51)
//            System.out.println("Passed");
//        else
//            System.out.println("Failed");
//
//        System.out.println("1-den 7 ye qeder reqem daxil edin");
//        int num = scanner.nextInt();
//        switch (num) {
//            case 1:
//                System.out.println("Bazar ertesi");
//                break;
//            case 2:
//                System.out.println("Cersenbe axsami");
//                break;
//            case 3:
//                System.out.println("Cersenbe");
//                break;
//            case 4:
//                System.out.println("Cume axsami");
//                break;
//            case 5:
//                System.out.println("Cume");
//                break;
//            case 6:
//                System.out.println("Senbe");
//                break;
//            case 7:
//                System.out.println("Bazar");
//                break;
//            default:
//                System.out.println("Yanlis reqem! 1 ile 7 arasinda eded daxil edin.");
//                break;

       // }

//        System.out.println("1-den 5-e qeder reqem daxil edin");
//        int reqem = scanner.nextInt();
//        switch (reqem){
//            case 1 :
//                System.out.println("Very bad");
//                break;
//            case 2 :
//                System.out.println("Bad");
//                break;
//            case 3:
//                System.out.println("Average");
//                break;
//                case 4 :
//                    System.out.println("Good");
//                    break;
//            case 5:
//                System.out.println("Excellent");
//                break;
//            default:
//                System.out.println("Yanlis reqeqm! 1 ile 5 arasinda reqem daxil edin");
//                break;
//
//        System.out.println("Herf daxil edin");
//        char herf = scanner.next().charAt(0);
//        if (herf == 'a' || herf == 'e' || herf == 'i' || herf == 'o' || herf == 'u') {
//            System.out.println("Vowel");
//        } else {
//            System.out.println("Consonant");
//        }
//        System.out.println("Herf daxil edin");
//     char letter = scanner.next().charAt(0);
//     switch(letter){
//         case 'a':
//         case'e':
//         case 'i':
//         case'o':
//         case'u':
//         System.out.println("Vowel");
//         break;
//         default:
//             System.out.println("Constant");

     //}
//        System.out.println("Mebleginizi daxil edin");
//int cost = scanner.nextInt();
//if (cost>=100)
//    System.out.println("Discount applied");
//else
//    System.out.println("No discount");
//
//        System.out.println("1-ci ededi daxil edin");
//        int f = scanner.nextInt();
//        System.out.println("Operatoru daxil edin");
//        char op = scanner.next().charAt(0);
//        System.out.println("2-ci dedi daxil edin");
//        int d = scanner.nextInt();
//        if (op =='+')
//            System.out.println("Netice: " + (f + d));
//        else if (op == '-')
//            System.out.println("Netice: " + (f - d));
//        else if (op=='*')
//            System.out.println("Netice :" + (f * d));
//        else if (op=='/')
//            System.out.println("Netice :" + (f / d));
//        else
//            System.out.println("Bele bir operator yoxdur");

//        System.out.println("1-ci ededi daxil edin ");
//        int a = scanner.nextInt();
//        System.out.println("2-ci ededi daxil edin ");
//        int b = scanner.nextInt();
//        System.out.println("3-cu ededi daxil edin ");
//        int c = scanner.nextInt();
//        if (a>b && a>c)
//            System.out.println("En boyuk eded :" + a);
//        else if (b>a && b>c)
//            System.out.println("En boyuk eded : " + b);
//        else if (c>a && c>b)
//            System.out.println("En boyuk eded :" + c);
//        else
//            System.out.println("Beraberdirler");
//
//
//        System.out.println("Enter your exam score :");
//        int bal = scanner.nextInt();
//        if (bal>=91 && bal<=100)
//            System.out.println("A");
//        else if (bal>=81 && bal<=90)
//            System.out.println("B");
//        else if (bal>=71 && bal<=80)
//            System.out.println("C");
//else if (bal>=61 && bal<=70)
//            System.out.println("D");
//else if (bal>=51 && bal<=60)
//            System.out.println("E");
//else if (bal>=0 && bal<=50)
//            System.out.println("F");
//else
//            System.out.println("Bextinizi birde sinayin");
//
//        System.out.println("Ayin nomresini daxil edin:");
//        int num = scanner.nextInt();
//        if (num ==1 || num == 2 || num ==12)
//            System.out.println("Winter");
//        else if (num == 3 || num==4 || num==5)
//            System.out.println("Spring");
//        else if (num == 6 || num == 7 || num == 8)
//            System.out.println("Summer");
//        else if (num == 9 || num == 10 || num ==11)
//            System.out.println("Autumn");
//else
//            System.out.println("Bele bir ay nomresi yoxdur!");

    }


}






















