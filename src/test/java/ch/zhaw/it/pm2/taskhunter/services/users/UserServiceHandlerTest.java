package ch.zhaw.it.pm2.taskhunter.services.users;

import ch.zhaw.it.pm2.taskhunter.interfaces.ApiInterface;
import ch.zhaw.it.pm2.taskhunter.mvc.models.UserModel;
import ch.zhaw.it.pm2.taskhunter.observers.UserServiceHandlerSubject;
import ch.zhaw.it.pm2.taskhunter.utility.FileIO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;
/**
 * UserServiceHandlerTest class to test the UserServiceHandler getter functionalities (model conversion).
 * @author: Tirabassi, Luca (tirabluc)
 */
class UserServiceHandlerTest {

    @Mock
    ApiInterface api;
    @Mock
    UserServiceHandlerSubject userServiceHandlerSubject;
    UserServiceHandler userServiceHandler;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
        userServiceHandler = new UserServiceHandler(api, userServiceHandlerSubject);
        configureApi();
    }

    private void configureApi() {
        Map<BigDecimal, String> ret = new HashMap<>();
        String user1 = "{\"userStringProperties\":{\"username\":\"luca\",\"firstName\":\"\",\"lastName\":\"\",\"phone\":\"\",\"email\":\"\",\"passwordHash\":\"15e2b0d3c33891ebb0f1ef609ec419420c20e320ce94c65fbc8c3312448eb225\"},\"userObjectProperties\":{\"userId\":1,\"experiencePoints\":0,\"wallet\":{\"walletId\":1,\"balances\":[{\"balanceId\":1,\"balanceType\":\"CASH\",\"balance\":0},{\"balanceId\":1,\"balanceType\":\"BITCOIN\",\"balance\":0}]}},\"userListProperties\":{\"privileges\":[{\"organizationKey\":\"ZHAW\",\"privilegeName\":\"ADMIN\"}],\"currentTasks\":[],\"organizations\":[\"ZHAW\"],\"skills\":[\"Pick cotton\"]}}";
        ret.put(BigDecimal.ONE, user1);
        String user2 = "{\"userStringProperties\":{\"username\":\"test\",\"firstName\":\"\",\"lastName\":\"\",\"phone\":\"\",\"email\":\"\",\"passwordHash\":\"15e2b0d3c33891ebb0f1ef609ec419420c20e320ce94c65fbc8c3312448eb225\"},\"userObjectProperties\":{\"userId\":2,\"experiencePoints\":0,\"wallet\":{\"walletId\":2,\"balances\":[{\"balanceId\":2,\"balanceType\":\"CASH\",\"balance\":0},{\"balanceId\":2,\"balanceType\":\"BITCOIN\",\"balance\":0}]}},\"userListProperties\":{\"privileges\":[{\"organizationKey\":\"ZHAW\",\"privilegeName\":\"MEMBER\"}],\"currentTasks\":[],\"organizations\":[\"ZHAW\"],\"skills\":[\"Pick cotton\"]}}";
        ret.put(new BigDecimal(2), user2);
        when(api.get()).thenReturn(ret);
        when(api.get(BigDecimal.ONE)).thenReturn(user1);
        when(api.get(new BigDecimal(2))).thenReturn(user2);
    }

    @Test
    void testGetAll() {
        Map<BigDecimal, UserModel> res = userServiceHandler.get();
        Map.Entry<BigDecimal, UserModel> entry = res.entrySet().iterator().next();
        UserModel userModel = entry.getValue();

        assertEquals(2, res.size());
    }

    @Test
    void testGet() {
        UserModel userModel = userServiceHandler.get(BigDecimal.ONE);
        UserModel userModel2 = userServiceHandler.get(new BigDecimal(2));

        assertEquals(BigDecimal.ONE, userModel.getUserId());
        assertEquals(userModel.getUsername(), "luca");
        assertEquals(userModel.getPasswordHash(), "15e2b0d3c33891ebb0f1ef609ec419420c20e320ce94c65fbc8c3312448eb225");

        assertEquals(new BigDecimal(2), userModel2.getUserId());
        assertEquals(userModel2.getUsername(), "test");
        assertEquals(userModel2.getPasswordHash(), "15e2b0d3c33891ebb0f1ef609ec419420c20e320ce94c65fbc8c3312448eb225");
    }
}
