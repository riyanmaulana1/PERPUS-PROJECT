

public class User {
    protected String username;
    protected String email;
    protected String password;
    public User(){}
    
    public User(String name){
        this.username = name;
    }
    public User(String name,String email, String password){
        this.username = name;
        this.email = email;
        this.password = password;
    }

    public String getUsername(){
        return this.username;
    }
    public String getEmail(){
        return this.username;
    }
    public String getPassword(){
        return this.password;
    }
}
