
/**
 * Write a description of class Auto here.
 *
 * @author (Jeremiah Agboola)
 * @version (23.9.2019)
 */
public class Auto
{
    // instance variables - replace the example below with your own
    private String marke;
    private String typ;
    private double litre;
    private boolean turbo;
    private int lagerbestand;

    /**
     * Constructor for objects of class Auto
     */
    public Auto(String marke, String typ, double litre, boolean turbo)
    {
        // initialise instance variables
        this.marke = checkString(marke);
        this.typ = checkString(typ);
        this.litre = checkDouble(litre);
        this.turbo = checkBoolean(turbo);
        this.lagerbestand = 0;
    }
    public String checkString(String check){
        if (check.length() <= 10 && check.length()>2){
            return check;
        }
        else{
            report(check);
            check = "___";
            return check;
        }
    }
    public double checkDouble(double check){
        if (check <= 8 && check>=0.5){
            return check;
        }
        else{
            report(""+check);
            check = 0;
            return check;
        }
    }
    
    public void report(String issue){
        System.out.println(issue + " is an invalid expression.");
    }
    
    public String changeMarke(String change){
        if(checkString(change)=="___"){
            report(change);
            return marke;
        }
        else{
        marke = change;
        return marke;
    }
    }
    
    public String changeTyp(String change){
        if(checkString(change)=="___"){
            report(change);
            return typ;
        }
        else{
        typ = change;
        return typ;
    }
    }
    
    public double changeLitre(double change){
        if(checkDouble(change)==0){
            report(""+change);
            return litre;
        }
        else{
            litre = change;
            return litre;
        }
    }
    
    public boolean checkBoolean(boolean check){
        if(check || !check){
        return check;
        }
        else{
        report("Turbo-value");
        return check;
    }
    }
    
    public Boolean changeTurbo(Boolean change){
        if(change || !change){
        turbo = change;
        return turbo;
        }
        else{
        report("Turbo-value");
        return turbo;
    }
    }
    
    public void changeLager(int change){
        if (lagerbestand-10<change || lagerbestand+10>change){
            int neuerBestand = lagerbestand + change;
            System.out.println("Alter Bestand: "+lagerbestand);
            System.out.println("Neuer Bestand: "+neuerBestand);
            lagerbestand = neuerBestand;
        }
        else{
            report(""+change);
        }
    }
    
    public void printInfo(){
        if(turbo){
            System.out.println(marke+", "+ litre +" Liter" + " turbo");
            System.out.println("Code: "+ marke.substring(0, 3)+"-"+litre+"-t");
            System.out.println("Lagerbestand: "+lagerbestand);
            System.out.println();
        }
        if(!turbo){
            System.out.println(marke+", "+ litre +" Liter");
            System.out.println("Code: "+ marke.substring(0, 3)+"-"+litre);
            System.out.println("Lagerbestand: "+lagerbestand);
            System.out.println();
        }
    }
    
    
}
