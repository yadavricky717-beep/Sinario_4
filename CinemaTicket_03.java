import java.util.Scanner;
class CinemaTicket_03{
 public static void main(String[] a){
  Scanner s=new Scanner(System.in);
  int age=s.nextInt(); String lang=s.next();
  boolean stu=s.nextBoolean(), fest=s.nextBoolean();
  double p=(age<12?150:age<60?250:200);
  if(lang.equalsIgnoreCase("Hindi")) p+=50;
  if(lang.equalsIgnoreCase("English")) p+=100;
  if(stu) p*=0.8;
  if(fest) p*=0.85;
  System.out.println(p);
 }
}
