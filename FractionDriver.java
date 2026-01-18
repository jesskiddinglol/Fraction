
public class FractionDriver
{
   
    public static void main (String [] args) {
      
        Fraction a = new Fraction ();
        Fraction b = new Fraction (1, 2); //instantiate
        Fraction c = new Fraction ("6/7"); //the arrow that apppears means that Fraction driver uses the fraction class
        Fraction d = new Fraction (c);
        
        System.out.println (Fraction.multiply(b, c));
        System.out.println (Fraction.subtract(b, c));
        //since its a static method you dont need object? just fraction
        //static method means its not called from obejct
        //its called from the class
        //cant use this. in static methods because it belongs
        // to class
        
        System.out.println("a: "+ a); //this prints out the reference 
        System.out.println("b: "+ b); //best option is to write a to string method
        System.out.println("c: "+ c); //this could be a trap on the test so DONT FORGET TO STRING METHOD - it is a behaviour method
        System.out.println("d: "+ d);
        System.out.println("d as a decimal: "+ d.toDouble());
    }
    
    
    
    
}