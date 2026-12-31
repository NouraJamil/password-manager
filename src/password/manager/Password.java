
package password.manager;

public class Password {
   
    private String website;
    private String username;
    private String password;
    private String note;

    public Password(String website, String username, String password, String note) {
        this.website = website;
        this.username = username;
        this.password = password;
        this.note = note;
    }

    public String getWebsite() {
        return website;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getNote() {
        return note;
    }
   


}
    

