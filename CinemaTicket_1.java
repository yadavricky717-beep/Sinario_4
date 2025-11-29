import java.util.Scanner;
class CinemaTicket_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double price = 0;

        System.out.print("Enter language: ");
        String lang = sc.next();

        switch(lang.toLowerCase()) {
            case "nepali": price = 200; break;
            case "hindi": price = 250; break;
            case "english": price = 300; break;
        }

        System.out.print("Enter age: ");
        int age = sc.nextInt();
        if(age < 12) price *= 0.5;
        else if(age >= 60) price *= 0.7;

        System.out.println("Final Price = Rs. " + price);
    }
}
