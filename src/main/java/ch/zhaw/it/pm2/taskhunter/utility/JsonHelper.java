package ch.zhaw.it.pm2.taskhunter.utility;

import ch.zhaw.it.pm2.taskhunter.enums.BalanceType;
import ch.zhaw.it.pm2.taskhunter.mvc.models.*;

import ch.zhaw.it.pm2.taskhunter.network.GenericApi;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonStreamParser;
import javafx.collections.FXCollections;
import org.hildan.fxgson.FxGson;

import java.math.BigDecimal;
import java.security.GeneralSecurityException;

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

    public static void main(String[] args) {
        GenericApi u = new GenericApi("res/users");
        u.post(new JsonHelper().createExampleUserJson());
    }
    /**
     * Generates an example of a user and stringifies it
     *
     */
    //TODO: This method is temporary remove as soons as GUI and Network are connected together
    public String createExampleUserJson() {
        String json = null;
        Gson gson = FxGson.create();

        try {
            BalanceModel balance = new BalanceModel(new BigDecimal(1), BalanceType.CASH, new BigDecimal(500));

            WalletModel wallet = new WalletModel(new BigDecimal(1), FXCollections.observableArrayList(balance));

            PrivilegeModel privilege = new PrivilegeModel(new BigDecimal(1), "Member");

            AddressModel address = new AddressModel(new BigDecimal(1), "Breitestrasse", "56D", "5734", "Reinach", "Switzerland");

            UserStringCriteria userStringCriteria = new UserStringCriteria("marcegolf", "Marc", "Egolf", "078 822 20 25", "marc.egolf@outlook.com", "92390jjr292340");

            UserObjectCriteria userObjectCriteria = new UserObjectCriteria(new BigDecimal(1), new BigDecimal(900), wallet, address);

            UserListCriteria userListCriteria = new UserListCriteria(FXCollections.observableArrayList(privilege), FXCollections.observableArrayList(new BigDecimal(1)), FXCollections.observableArrayList("")); // TODO: handle empty string list

            UserModel user = new UserModel(userStringCriteria, userObjectCriteria, userListCriteria);

            // convert user object to JSON
            json = gson.toJson(user);

        } catch (Exception e) {
            System.out.println("[ERROR] " + e);
        }
        return json;
    }

    public UserModel parseExampleUserJson(String jsonStringified) {
        Gson gson = FxGson.create();

        UserModel userModel = gson.fromJson(jsonStringified, UserModel.class);

        return userModel;
    }
}
