public class CinemaTicket_2 {

    public static void main(String[] args) {

        int age = 20;
        String lang = "English";
        boolean student = true;
        boolean festival = true;
        double price;

        if (age < 12) price = 150;
        else if (age < 60) price = 250;
        else price = 200;

        if (lang.equalsIgnoreCase("Hindi")) price += 50;
        else if (lang.equalsIgnoreCase("English")) price += 100;

        if (student) price *= 0.80;
        if (festival) price *= 0.85;

        System.out.println("Ticket Price = Rs. " + price);
    }
}
