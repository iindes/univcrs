package CRS;
import java.io.*;

public abstract class User implements Serializable {
//abstract class, blueprint for Student and Admin class.
	private static final long serialVersionUID = 123L;
	
	protected String username;
	protected String password;
	protected String firstName;
	protected String lastName;
		
	public User(String un, String pw, String fn, String ln) {
			this.username = un;
			this.password = pw;
			this.firstName = fn;
			this.lastName = ln;
		}
	
	public abstract boolean checkLogIn(String username, String password); //abstract method
	
	//below are getters/setters for un/pw/fn/ln.
	
	public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
        
	
}
