import com.fasterxml.jackson.databind.ObjectMapper;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.net.URL;
import java.util.HashMap;

public class UserData {
    public static JSONObject UserDataFileReader() {
        URL url = User.class.getResource("/user_data.json");

        ObjectMapper objectMapper = new ObjectMapper();
        JSONObject jsonObject;

        try {
            jsonObject = objectMapper.readValue(url, JSONObject.class);
        } catch (IOException e) {
            System.out.println("UserData.java: UserDataFileReader(): Failed to find user_data.json");
            throw new RuntimeException(e);
        }

        return jsonObject;
    }

    public static HashMap<String, String> getUserDetails(String userID) {
        JSONObject jsonObject = UserDataFileReader();

        JSONObject userObject = jsonObject.getJSONObject(userID);

        HashMap<String, String> userDetails = new HashMap<>();
        userDetails.put("firstname", userObject.getString("firstname"));
        userDetails.put("password", userObject.getString("password"));
        userDetails.put("email", userObject.getString("email"));
        userDetails.put("phone", userObject.getString("phone"));
        userDetails.put("role", userObject.getString("role"));

        return userDetails;
    }

    public static void setUserData(String userID, String dataName, String newData) {
        JSONObject jsonObject = UserDataFileReader();

        JSONObject userObject = jsonObject.getJSONObject(userID);

        userObject.put(dataName, newData);
    }

    public static boolean isUserIDFree(String userID) {
        JSONObject jsonObject = UserDataFileReader();

        try {
            jsonObject.getJSONObject(userID);
        } catch (JSONException e) {
            return true;
        }

        return false;
    }

    public static void setUserID(String userID, String newUserID) {
        JSONObject jsonObject = UserDataFileReader();

        // replace object
        JSONObject userObject = jsonObject.getJSONObject(userID);
        jsonObject.remove(userID);
        jsonObject.put(newUserID, userObject);
    }
}
