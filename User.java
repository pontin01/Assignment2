import java.util.HashMap;

abstract class User {
    protected String userID;
    protected String username;
    protected String firstname;
    protected String lastname;
    protected String email;
    protected String phone;
    protected String role;

    public User() {

    }

    public boolean login(String username, String password) {
        // get user ID
        String userID = LoginDetails.getUserID(username, password);

        if (userID.isEmpty()) {
            // this username + password combo doesn't exist
            return false;
        }

        // get and set user details
        this.userID = userID;
        this.username = username;
        HashMap<String, String> userDetails = UserData.getUserDetails(userID);
        firstname = userDetails.get("firstname");
        lastname = userDetails.get("lastname");
        email = userDetails.get("email");
        phone = userDetails.get("phone");
        role = userDetails.get("role");

        return true;
    }

    // ==================================================
    // SETTERS
    // ==================================================

    protected boolean setUserID(String newUserID, String password) {
        if (!UserData.isUserIDFree(newUserID)) {
            // userID is already taken
            return false;
        }

        UserData.setUserID(userID, newUserID);
        return LoginDetails.setUserID(username, password, newUserID);
    }

    protected boolean setUsername(String newUsername, String password) {
        return LoginDetails.setUsername(username, password, newUsername);
    }

    protected boolean setPassword(String newPassword, String password) {
        return LoginDetails.setPassword(username, password, newPassword);
    }

    protected void setFirstname(String newFirstname) {
        firstname = newFirstname;
        UserData.setUserData(userID, "firstname", newFirstname);
    }

    protected void setLastname(String newLastname) {
        lastname = newLastname;
        UserData.setUserData(userID, "lastname", newLastname);
    }

    protected void setEmail(String newEmail) {
        email = newEmail;
        UserData.setUserData(userID, "email", newEmail);
    }

    protected void setPhone(String newPhone) {
        phone = newPhone;
        UserData.setUserData(userID, "phone", newPhone);
    }
}
