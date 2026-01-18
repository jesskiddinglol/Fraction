

public class Fraction 
{
    
    //instance variables
    
    private int numerator; 
    //need to make it private to protect our code
    private int denominator; 
    //must make sure denominator cannot be 0
    
    
    //constructor(s)
    public Fraction () { //name must be the same as class
        numerator = (int) (Math.random()*9) +1;
        denominator = (int) (Math.random()*9) +1;
    }
    
    public Fraction (int n, int d) { 
        //as long as they have different parameters constructors
        //can have the same name
        //has to validate argument
        
        this.numerator = n;
        
        this.setDenom(d);
    }
    
    public Fraction (String s) {
        
        //could put more argument validation like if there isnt a slash
        int b = s.indexOf("/");
        String  c  = s.substring(0, b);
        String  d  = s.substring(b+1, s.length());
        
        int n = Integer.parseInt(c);
        int deno = Integer.parseInt(d);
        
        numerator = n;
        this.setDenom(deno);
        
        
    }
    
    
    public Fraction (Fraction f) { //could call it using Fraction f = new Fraction (string..)
        //purpose is to avoid aliases
        //dont need to error check it because it goes through the others
        this.numerator = f.numerator; //can acces it because its inside the class
        this.denominator = f.denominator;
        //only need this if constructor parameter has same name as instance variables
    }
    
   
    
    //behaviour method(s)
    
    
    
    //accessor method(s) non static
    //for a private instance variable it is good for others to see it publicly
     //if you want to call them form driver class they must be public
    public int getNum() { 
        return numerator;
    }
    
    public int getDenom() {
        return denominator;
    }
    
    public String toString () { 
        //unlocks the ability for fractions to get printed
        //has to be called toString because its a built in method
        return numerator + "/" + denominator;
    }
    
    public double toDouble () {
        return ((double) numerator)/denominator;
    }
    
    public boolean equals (Fraction f) {
        return (this.numerator == f.numerator 
        && this.denominator == f.denominator);
    }
    //mutator method(s) 
    //behaviour methods that can change instance variables
    //immutable objects do not have these methods
    
    public void setNum (int n) {
        numerator = n;
    }
    
    public void setDenom (int d) {
        //can put this in constructor to make dry code
        if(d != 0) {
        denominator = d;
        } else {
        denominator = 1;
        System.out.println("Error: Denominator can't be zero");
        } 
        
    }
    
    public void reduce () {
        int gcf = GCF(numerator, denominator);
        numerator = numerator/gcf;
        denominator = denominator/gcf;
    }
    
    //static method(s) or class method(s)

    public static Fraction multiply (Fraction a, Fraction b) {
        int newNum = a.numerator*b.numerator;
        int newDen = a.denominator*b.denominator;
        Fraction c = new Fraction(newNum, newDen);
        c.reduce();
        return c;
    }
    
    public static Fraction divide (Fraction a, Fraction b) {
    
        if(b.numerator == 0) {
            System.out.println("Shame on you for dividing by zero!");
            return null;
        }
            int newNum = a.numerator * b.denominator;
            int newDen = a.denominator * b.numerator;
            
            Fraction c = new Fraction (newNum, newDen);
            c.reduce();
            return c;
    }
    
    public static Fraction add(Fraction a, Fraction b) {
        int newNum = a.numerator*b.denominator + b.numerator*a.denominator;;
        int newDen = b.denominator*a.denominator;
        
        Fraction c = new Fraction (newNum, newDen);
        c.reduce();
        return c;
    }
    
    public static Fraction subtract(Fraction a, Fraction b) {
        int newNum = a.numerator*b.denominator - b.numerator*a.denominator;;
        int newDen = b.denominator*a.denominator;
        
        Fraction c = new Fraction (newNum, newDen);
        c.reduce();
        return c;
    }
    
    
    
    //helper method(s)
    
    private int GCF (int a, int b) {
        
       a = Math.abs(a);
       b = Math.abs(b);
       while( a!= b) {
           if(a >b) {
               a = a - b;
           } else {
               b = b - a;
           }
       }
       return a; 
    }
    
    
    
    
    
    
    
    
    
}