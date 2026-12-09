
/**
 * Write a description of class Act here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Act
{
    // instance variables - replace the example below with your own
    private int gage;
    private String act;

    /**
     * Constructor for objects of class Act
     */
    public Act()
    {}
    
    public Act(String act, int gage){
        this.act = act;
        this.gage = gage;
    }
    
    public void setAct(String act){
        this.act = act;
    }
    
    public void setGage(int gage){
        this.gage = gage;
    }
    
    public String getActName(){
        return act;
    }
    public int getActGage(){
        return gage;
    }

    
}
