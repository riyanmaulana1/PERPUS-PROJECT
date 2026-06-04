package CRUD;


public class User {
    protected String username;
    protected String email;
    protected String password;
    private int idrole;
    public User(){}
    
    public User(String name){
        this.username = name;
    }
    public User(String name,String email, String password, int idrole){
        this.username = name;
        this.email = email;
        this.password = password;
        this.idrole = idrole;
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
    public int getIdRole(){
        return this.idrole;
    }
    public void setUsername(String Username){
        this.username = Username;
    }
    public void setEmail(String Email){
        this.email = Email;
    }
    public void setIdRole(int idRole){
        this.idrole = idRole;
    }
}
