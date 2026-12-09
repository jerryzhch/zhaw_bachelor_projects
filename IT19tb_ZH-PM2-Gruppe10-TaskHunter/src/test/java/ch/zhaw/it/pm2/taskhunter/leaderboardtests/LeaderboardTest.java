package ch.zhaw.it.pm2.taskhunter.leaderboardtests;

import ch.zhaw.it.pm2.taskhunter.mvc.models.users.UserModel;
import ch.zhaw.it.pm2.taskhunter.services.datamanipulation.LeaderboardHandler;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class LeaderboardTest {

    List<UserModel> users;
    @Mock
    UserModel user1;
    final String user1name = "Jerry";
    @Mock
    UserModel user2;
    final String user2name = "Tom";
    @Mock
    UserModel user3;
    final String user3name = "und";

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
        users = new ArrayList<>();
        when(user1.getExperiencePoints()).thenAnswer((invocation) -> new BigDecimal(10));
        when(user1.getFirstName()).thenAnswer((invocation) -> user1name);
        when(user2.getExperiencePoints()).thenAnswer((invocation) -> new BigDecimal(700));
        when(user2.getFirstName()).thenAnswer((invocation) -> user2name);
        when(user3.getExperiencePoints()).thenAnswer((invocation) -> new BigDecimal("10.1"));
        when(user3.getFirstName()).thenAnswer((invocation) -> user3name);
        users.add(user1);
        users.add(user2);
        users.add(user3);
    }

    @Test
    void correctSortingTest() {
        List<UserModel> sortedList = LeaderboardHandler.sortUserList(users);
        assertEquals(sortedList.get(0).getFirstName(), user2name);
        assertEquals(sortedList.get(1).getFirstName(), user3name);
        assertEquals(sortedList.get(2).getFirstName(), user1name);
    }
}
