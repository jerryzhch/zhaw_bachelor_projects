package ch.zhaw.it.pm2.taskhunter.services.datamanipulation;

import ch.zhaw.it.pm2.taskhunter.mvc.models.users.UserModel;

import java.util.List;

public class LeaderboardHandler {

    private LeaderboardHandler() {
    }

    public static List<UserModel> sortUserList(List<UserModel> allUsers) {
        int n = allUsers.size();
        for (int i = 1; i < n; i++) {
            UserModel key = allUsers.get(i);
            int j = i - 1;

            /* Move elements of arr[0..i-1], that are
               greater than key, to one position ahead
               of their current position */
            while ((j >= 0) && (allUsers.get(j).getExperiencePoints().compareTo(key.getExperiencePoints()) == -1)) {
                allUsers.set(j + 1, allUsers.get(j));
                j--;
            }
            allUsers.set(j + 1, key);
        }
        return allUsers;
    }
}
