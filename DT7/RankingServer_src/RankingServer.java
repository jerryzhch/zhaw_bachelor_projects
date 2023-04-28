/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ranking;

import javax.xml.ws.Endpoint;

public class RankingServer {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String endpointUrl = "http://localhost:8081/ranking/RankingService";
        Object service = new RankingService();
        Endpoint endpoint = Endpoint.publish(endpointUrl, service);
        System.out.println("RankingServer started on " + endpointUrl);
        try {
            Thread.sleep(Long.MAX_VALUE);
        } catch (Exception e) {
        };
        System.out.println("RankingServer stop");
    }

}