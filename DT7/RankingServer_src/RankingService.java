package ranking;

import javax.swing.JOptionPane;
import javax.xml.ws.Endpoint;
import javax.jws.*;
import javax.jws.soap.SOAPBinding;
import javax.jws.soap.SOAPBinding.Style;

@WebService
@SOAPBinding(style = Style.RPC)
public class RankingService {
    @WebMethod
    public Competitor[] rankingList() {
        String[] ranks = {"Mueller Stefan,02:31:14","Marti Adrian,2:30:09"
        ,"Kiptum Daniel,2:11:31", "Ancay Tarcis,2:20:02","Kreibuhl Christian,2:21:47"
        ,"Ott Michael,2:33:48","Menzi Christoph,2:27:26"
        ,"Oliver Ruben,2:32:12","Elmer Beat,2:33:53"
        ,"Kuehni Martin,2:33:36"};
        Competitor[] comp = new Competitor[ranks.length];
        for (int i = 0; i< ranks.length; i++) {
           comp[i] = new Competitor(ranks[i].split(",")[0],ranks[i].split(",")[1]);
        }    
        System.out.println("Ranging Service called");
        return comp;
    }
}
