
/**
 * Write a description of class Event here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Event
{
    // instance variables - replace the example below with your own
    private Act act;
    private Ticketmanagement vip;
    private Ticketmanagement stands;
    private Ticketmanagement inner;

    /**
     * Constructor for objects of class Event
     */
    public Event(String actName, int gage, int vipTickets, int vipPrice, int standTickets, int standPrice, int innerTickets, int innerPrice)
    {
        // initialise instance variables
        act = new Act(actName, gage);
        vip = new Ticketmanagement(vipTickets, vipPrice);
        stands = new Ticketmanagement(standTickets, standPrice);
        inner = new Ticketmanagement(innerTickets, innerPrice);
        
    }
    
    public Event(){
    }
    
    public void buyTickets(int category, int amount){
        if (category == 1){
            vip.setSold(amount);
        }
        else if (category == 2){
            stands.setSold(amount);
        }
        else if(category == 3){
            inner.setSold(amount);
        }
    }
    public void getInfo(){
        System.out.println("Kuenstler: "+ act.getActName()+", Gage: CHF "+ act.getActGage());
        System.out.println("VIP-Tickets: "+vip.getSold()+" von "+vip.getAmount()+", Einnahmen: CHF "+vip.getSold()*vip.getPrice());
        System.out.println("Tribuehne-Tickets: "+stands.getSold()+" von "+stands.getAmount()+", Einnahmen: CHF "+stands.getSold()*stands.getPrice());
        System.out.println("Innenraum-Tickets: "+inner.getSold()+" von "+inner.getAmount()+", Einnahmen: CHF "+(inner.getSold()*inner.getPrice()));
        System.out.println("Gesamteinahmen: CHF "+(inner.getSold()*inner.getPrice()+stands.getSold()*stands.getPrice()+vip.getSold()*vip.getPrice()));
        System.out.println("Gewinn: CHF "+(inner.getSold()*inner.getPrice()+stands.getSold()*stands.getPrice()+vip.getSold()*vip.getPrice()-act.getActGage()));
    }
    
    
    
    
}
