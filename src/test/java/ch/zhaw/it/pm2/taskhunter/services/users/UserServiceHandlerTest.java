package ch.zhaw.it.pm2.taskhunter.services.users;

import ch.zhaw.it.pm2.taskhunter.enums.BalanceType;
import ch.zhaw.it.pm2.taskhunter.enums.RoleTypes;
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
        String user1 = "{\"userStringProperties\":{\"username\":\"luca\",\"firstName\":\"\",\"lastName\":\"\",\"phone\":\"\",\"email\":\"\",\"passwordHash\":\"15e2b0d3c33891ebb0f1ef609ec419420c20e320ce94c65fbc8c3312448eb225\"},\"userObjectProperties\":{\"userId\":1,\"experiencePoints\":0,\"wallet\":{\"walletId\":1,\"balances\":[{\"balanceId\":1,\"balanceType\":\"CASH\",\"balance\":0},{\"balanceId\":1,\"balanceType\":\"BITCOIN\",\"balance\":0}]}},\"userListProperties\":{\"roles\":[{\"organizationKey\":\"ZHAW\",\"roleName\":\"ADMIN\"}],\"currentTasks\":[1,2],\"organizations\":[\"ZHAW\"],\"skills\":[\"Pick cotton\"]}}";
        ret.put(BigDecimal.ONE, user1);
        String user2 = "{\"userStringProperties\":{\"username\":\"User\",\"firstName\":\"\",\"lastName\":\"\",\"phone\":\"\",\"email\":\"\",\"passwordHash\":\"523aa18ecb892c51fbdbe28c57e10a92419e0a73e8931e578b98baffccf99cdd\"},\"userObjectProperties\":{\"userId\":2,\"experiencePoints\":0,\"wallet\":{\"walletId\":2,\"balances\":[{\"balanceId\":2,\"balanceType\":\"CASH\",\"balance\":0},{\"balanceId\":2,\"balanceType\":\"BITCOIN\",\"balance\":0}]}},\"userListProperties\":{\"roles\":[{\"organizationKey\":\"ZHAW\",\"roleName\":\"MEMBER\"}],\"currentTasks\":[5,8],\"organizations\":[\"ZHAW\"],\"skills\":[\"Pick cotton\"]}}";
        ret.put(new BigDecimal(2), user2);
        String user3 = "{\"userStringProperties\":{\"username\":\"Test\",\"firstName\":\"\",\"lastName\":\"\",\"phone\":\"\",\"email\":\"\",\"passwordHash\":\"2f7e2ea57f3dbf40f00a3d92b149778831cd23f399b1dcdede5c495421b698c0\"},\"userObjectProperties\":{\"userId\":3,\"experiencePoints\":0,\"wallet\":{\"walletId\":3,\"balances\":[{\"balanceId\":3,\"balanceType\":\"CASH\",\"balance\":0},{\"balanceId\":3,\"balanceType\":\"BITCOIN\",\"balance\":0}]}},\"userListProperties\":{\"roles\":[{\"organizationKey\":\"ZHAW\",\"roleName\":\"MEMBER\"}],\"currentTasks\":[6,2,12],\"organizations\":[\"ZHAW\"],\"skills\":[\"Pick cotton\"]}}";
        ret.put(new BigDecimal(3), user3);
        when(api.get()).thenReturn(ret);
        when(api.get(BigDecimal.ONE)).thenReturn(user1);
        when(api.get(new BigDecimal(2))).thenReturn(user2);
        when(api.get(new BigDecimal(3))).thenReturn(user3);
    }

    @Test
    void testGetAll() {
        Map<BigDecimal, UserModel> res = userServiceHandler.get();
        Map.Entry<BigDecimal, UserModel> entry = res.entrySet().iterator().next();
        UserModel userModel = entry.getValue();

        assertEquals(3, res.size());
    }

    @Test
    void testGetUser1() {
        UserModel userModel = userServiceHandler.get(BigDecimal.ONE);

        assertEquals(BigDecimal.ONE, userModel.getUserId());
        assertEquals("15e2b0d3c33891ebb0f1ef609ec419420c20e320ce94c65fbc8c3312448eb225", userModel.getPasswordHash());
        assertEquals("luca", userModel.getUsername());
        assertEquals(2, userModel.getCurrentTasks().size());
        assertEquals(BigDecimal.ZERO, userModel.getExperiencePoints());
        assertEquals("ZHAW", userModel.getOrganizations().get(0));
        assertEquals(2, userModel.getWallet().getBalances().size());
        assertEquals(BigDecimal.ONE, userModel.getWallet().getBalances().get(0).getBalanceId());
        assertEquals(BalanceType.CASH, userModel.getWallet().getBalances().get(0).getBalanceType());
        assertEquals(BigDecimal.ZERO, userModel.getWallet().getBalances().get(0).getBalance());
        assertEquals(RoleTypes.ADMIN.getText(), userModel.getRoles().get(0).getRoleName());
        assertEquals(1, userModel.getSkills().size());
        assertEquals("Pick cotton", userModel.getSkills().get(0));
    }

    @Test
    void testGetUser2() {
        BigDecimal userId = new BigDecimal(2);
        UserModel userModel = userServiceHandler.get(userId);

        assertEquals(userId, userModel.getUserId());
        assertEquals("523aa18ecb892c51fbdbe28c57e10a92419e0a73e8931e578b98baffccf99cdd", userModel.getPasswordHash());
        assertEquals("User", userModel.getUsername());
        assertEquals(2, userModel.getCurrentTasks().size());
        assertEquals(BigDecimal.ZERO, userModel.getExperiencePoints());
        assertEquals("ZHAW", userModel.getOrganizations().get(0));
        assertEquals(2, userModel.getWallet().getBalances().size());
        assertEquals(userId, userModel.getWallet().getBalances().get(0).getBalanceId());
        assertEquals(BalanceType.CASH, userModel.getWallet().getBalances().get(0).getBalanceType());
        assertEquals(BigDecimal.ZERO, userModel.getWallet().getBalances().get(0).getBalance());
        assertEquals(RoleTypes.MEMBER.getText(), userModel.getRoles().get(0).getRoleName());
        assertEquals(1, userModel.getSkills().size());
        assertEquals("Pick cotton", userModel.getSkills().get(0));
    }

    @Test
    void testGetUser3() {
        BigDecimal userId = new BigDecimal(3);
        UserModel userModel = userServiceHandler.get(userId);

        assertEquals(userId, userModel.getUserId());
        assertEquals("2f7e2ea57f3dbf40f00a3d92b149778831cd23f399b1dcdede5c495421b698c0", userModel.getPasswordHash());
        assertEquals("Test", userModel.getUsername());
        assertEquals(3, userModel.getCurrentTasks().size());
        assertEquals(BigDecimal.ZERO, userModel.getExperiencePoints());
        assertEquals("ZHAW", userModel.getOrganizations().get(0));
        assertEquals(2, userModel.getWallet().getBalances().size());
        assertEquals(userId, userModel.getWallet().getBalances().get(0).getBalanceId());
        assertEquals(BalanceType.CASH, userModel.getWallet().getBalances().get(0).getBalanceType());
        assertEquals(BigDecimal.ZERO, userModel.getWallet().getBalances().get(0).getBalance());
        assertEquals(RoleTypes.MEMBER.getText(), userModel.getRoles().get(0).getRoleName());
        assertEquals(1, userModel.getSkills().size());
        assertEquals("Pick cotton", userModel.getSkills().get(0));
    }
}
