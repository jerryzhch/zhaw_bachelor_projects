package ch.zhaw.it.pm2.taskhunter.utility;

import ch.zhaw.it.pm2.taskhunter.mvc.models.BalanceModel;
import ch.zhaw.it.pm2.taskhunter.mvc.models.PrivilegeModel;
import ch.zhaw.it.pm2.taskhunter.mvc.models.UserModel;
import ch.zhaw.it.pm2.taskhunter.mvc.models.WalletModel;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonStreamParser;
import javafx.collections.FXCollections;

import java.math.BigDecimal;

/**
 * The JsonHelper class handles all operations of the gson library
 *
 * @author Marc Egolf (egolfmar)
 */
public class JsonHelper {

    /**
     * Parses a json object from a provided stringified json object
     *
     * @param jsonStringified is a stringified json object
     */
    public JsonElement parseJsonFromString(String jsonStringified) {
        JsonStreamParser parser = new JsonStreamParser(jsonStringified);
        JsonElement element = null;

        synchronized (parser) {
            if (parser.hasNext()) {
                element = parser.next();
            }
        }

        return element;
    }

    /**
     * Generates an example of a user and stringifies it
     *
     */
    //TODO: This method is temporary remove as soons as GUI and Network are connected together
    public String createExampleUserJson() {
        String json = null;
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        try {
            BalanceModel balance = new BalanceModel();
            balance.setBalanceId(new BigDecimal(5));
            balance.setBalanceType(new BigDecimal(3));
            balance.setBalance(new BigDecimal(500));

            WalletModel wallet = new WalletModel();
            wallet.setWalletId(new BigDecimal(15));
            wallet.setBalances(FXCollections.observableArrayList(balance));

            PrivilegeModel privilege = new PrivilegeModel();
            privilege.setPrivilegeId(new BigDecimal(86));
            privilege.setPrivilegeName("Member");

            UserModel user = new UserModel();
            user.setUserId(new BigDecimal(1));
            user.setUsername("hansmuster");
            user.setFirstName("Hans");
            user.setLastName("Muster");
            user.setPhone("077 896 14 25");
            user.setEmail("hans.muster@outlook.com");
            user.setWallet(wallet);
            user.setPrivileges(FXCollections.observableArrayList(privilege));
            user.setExperiencePoints(new BigDecimal(900));
            user.setCurrentTasks(FXCollections.observableArrayList(new BigDecimal(20)));
            user.setOrganizations(FXCollections.observableArrayList(new BigDecimal(57)));

            // convert book object to JSON
            json = gson.toJson(user);

        } catch (Exception e) {
            System.out.println("[ERROR] " + e);
        }
        return json;
    }
}
