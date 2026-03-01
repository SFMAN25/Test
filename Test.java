import java.util.Scanner;

public class Day {
    public static void main(String args[]) {
        int num;
        Scanner input = new Scanner(System.in);

        System.out.print("أدخل رقم اليوم: ");
        num = input.nextInt();

        switch (num) {
            case 1: System.out.println("السبت"); break;
            case 2: System.out.println("الأحد"); break;
            case 3: System.out.println("الاثنين"); break;
            case 4: System.out.println("الثلاثاء"); break;
            case 5: System.out.println("الأربعاء"); break;
            case 6: System.out.println("الخميس"); break;
            case 7: System.out.println("الجمعة"); break;
            default: System.out.println("الرقم خطأ، أدخل رقم من 1 إلى 7");
        }
    } // إغلاق main
} // إغلاق class
