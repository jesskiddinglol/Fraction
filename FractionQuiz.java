import java.util.Scanner;

public class FractionQuiz
{ 
    public static void main (String [] args) {
    Scanner in = new Scanner (System.in);
    
    System.out.println("Let the Fraction Quiz Begin. Answers should be in lowest terms. Good luck!");
    System.out.println("");
    boolean quit = false;
    int turns = 0;
    int right = 0;
 
    while(quit == false) {
         Fraction first = new Fraction ();
         Fraction second = new Fraction ();
         Fraction c = new Fraction ();
        int dieRoll = (int) (Math.random() *4) + 1; 
        
    if(dieRoll == 1) {
        System.out.print(first + " + " + second + " = ");
        c = Fraction.add(first, second);
    } else  if(dieRoll == 2) {
        System.out.print(first + " * " + second + " = ");
        c = Fraction.multiply(first, second);
    } else if(dieRoll == 3) {
        System.out.print(first + " / " + second + " = ");
        c = Fraction.divide(first, second);
    } else if(dieRoll == 4) {
        System.out.print(first + " - " + second + " = ");
        c = Fraction.subtract(first, second);
    }
    
    String input = in.nextLine();
    if(input.equals("quit")) {
        quit = true;
    } else {
    
    Fraction user = new Fraction (input);
    turns ++;
    if(user.equals(c)) {
        System.out.println("Correct!");
         System.out.println("");
        right ++;
    } else {
        System.out.println("Wrong! The answer was: " + c);
         System.out.println("");
    }
}
}
int percent = (int) Math.round(((double)right/turns)*100);

System.out.println ("Your win/loss ratio was " 
+ right + "/" + turns + ", for a score of " + percent + " percent!");
}
}