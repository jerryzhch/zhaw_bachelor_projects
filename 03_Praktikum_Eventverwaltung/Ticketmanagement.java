
/**
 * Write a description of class Ticketmanagement here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Ticketmanagement
{
    // instance variables - replace the example below with your own
    private int amount;
    private int price;
    private int sold;

    /**
     * Constructor for objects of class Ticketmanagement
     */
    public Ticketmanagement(int amount, int price)
    {
        // initialise instance variables
       this.amount = amount;
       this.price = price;
    }
    
    public Ticketmanagement(){}
    
    public void setPrice(int price){
        this.price = price;
    }
    public void setAmount(int amount){
        this.amount = amount;
    }
    
    
    public void setSold(int acquire){
        if (!(amount-sold >= acquire)){
         System.out.println("Not enough tickets");   
        }
        else {
        sold = sold+acquire;
        System.out.println(acquire+" tickets bought");
        }
    }
    
    public int getSold(){
        return sold;
    }
    public int getPrice(){
        return price;
    }
    public int getAmount(){
        return amount;
    }
    
    

    
}
