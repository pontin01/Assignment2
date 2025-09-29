import com.fasterxml.jackson.databind.ObjectMapper;
import org.json.JSONObject;

import java.io.IOException;
import java.net.URL;

public class LoginDetails {
    private static JSONObject LoginDetailsFileReader() {
        URL url = User.class.getResource("/login_details.json");

        ObjectMapper objectMapper = new ObjectMapper();
        JSONObject jsonObject;

        try {
            jsonObject = objectMapper.readValue(url, JSONObject.class);
        } catch (IOException e) {
            System.out.println("LoginDetails.java: LoginDetailsFileReader(): Failed to find login_details.json");
            throw new RuntimeException(e);
        }

        return jsonObject;
    }

    private static String getLoginDetailsID(String username, String password) {
        String hashedPassword = Password.hashPassword(password);
        return username + "-" + hashedPassword;
    }

    private static boolean setLoginDetailsID(String username, String password,
                                             String newUsername, String newPassword) {
        JSONObject jsonObject = LoginDetailsFileReader();

        // get current userID and loginDetailsID
        String loginDetailsID = getLoginDetailsID(username, password);
        String userID = jsonObject.getString(loginDetailsID);

        if (userID.isEmpty()) {
            // entered password is incorrect
            return false;
        }

        // replace LoginDetails object
        jsonObject.remove(loginDetailsID);

        // add new LoginDetails object
        String newLoginDetailsID = getLoginDetailsID(newUsername, newPassword);
        jsonObject.put(newLoginDetailsID, userID);

        return true;
    }

    public static String getUserID(String username, String password) {
        JSONObject jsonObject = LoginDetailsFileReader();

        String loginDetailsID = getLoginDetailsID(username, password);

        return jsonObject.getString(loginDetailsID);
    }

    public static boolean setUsername(String username, String password, String newUsername) {
        return setLoginDetailsID(username, password, newUsername, password);
    }

    public static boolean setPassword(String username, String password, String newPassword) {
        return setLoginDetailsID(username, password, username, newPassword);
    }

    public static boolean setUserID(String username, String password, String newUserID) {
        JSONObject jsonObject = LoginDetailsFileReader();

        // get current userID and loginDetailsID
        String loginDetailsID = getLoginDetailsID(username, password);
        String userID = jsonObject.getString(loginDetailsID);

        if (userID.isEmpty()) {
            // entered password is incorrect
            return false;
        }

        jsonObject.put(loginDetailsID, newUserID);

        return true;
    }
}
