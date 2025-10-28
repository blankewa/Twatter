import java.util.LinkedList;
import java.io.FileWriter;   // Import the FileWriter class
import java.io.IOException;

public class User
{
    private int id;
    private String username;
    private String password;
    private String name;
    private String workplace;
    private String hometown;
    
    
    public User()
    {
        id = 0;
        username = "";
        password = "";
        name = "test";
        workplace = "";
        hometown = "";
    }
    public User(String new_username, String new_password,String new_name, String new_workplace, String new_town)
    {
        id = 0;
        username = new_username;
        password = new_password;
        name = new_name;
        workplace = new_workplace;
        hometown = new_town;
    }
    
    public int get_id()
    {
        return id;
    }
    public String get_name()
    {
        return name;
    }
    public String get_workplace()
    {
        return workplace;
    }
    public String get_town()
    {
        return hometown;
    }
    public String get_password()
    {
        return password;
    }
    public String get_data()
    {
        String data = id + "," +  username + "," + password +","+ name + ","+   workplace + "," +  hometown;
        return data;
    }
    
    public LinkedList load_users()
    {
        LinkedList<User> users = new LinkedList<User>(); 
        
        return users;
    }
    public void save_users(LinkedList<User> users)
    {
        for (int i = 0; i < users.size(); i++) 
        {
            User user = users.get(i);
            try {
                FileWriter myWriter = new FileWriter("filename.txt");
                String text = "";
                myWriter.write(user.get_data());
                
                myWriter.close();
                System.out.println("Successfully wrote to the file.");
            } catch (IOException e) {
                System.out.println("An error occurred.");
                e.printStackTrace();
            }
        }   
    }
}
