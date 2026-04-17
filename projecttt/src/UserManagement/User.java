import java.io.Serializable;

abstract class User implements Serializable {
    private static final long serialVersionUID = 1L;
    protected String name;
    protected String password;

    public User(String name, String password){
        this.name = name;
        this.password = password;
    }
    public boolean authenticate(String pass){
        return password.equals(pass);
    }
    public String getUserName(){
        return name;
    }

}
