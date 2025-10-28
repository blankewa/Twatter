import java.util.LinkedList;
import java.io.FileWriter;   // Import the FileWriter class
import java.io.IOException;
import java.io.File;  // Import the File class
import java.io.FileNotFoundException;  // Import this class to handle errors
import java.util.Scanner; // Import the Scanner class to read text files

public class filehandler
{
    LinkedList<User> users = new LinkedList<User>(); 
    
    public filehandler()
    {
        users = load_users();
    }

    public LinkedList load_users()
    {
        LinkedList<User> users = new LinkedList<User>(); 
        
        try {
          File myObj = new File("filename.txt");
          Scanner myReader = new Scanner(myObj);
          
          while (myReader.hasNextLine()) {
            String data = myReader.nextLine();
            String[] arr = data.split(",");
            
            //create and add user
            int id = Integer.parseInt(arr[0]);
            User user = new User(arr[1], arr[2], arr[3], arr[4], arr[5]);
            users.add(user);
          }
          myReader.close();
        } catch (FileNotFoundException e) {
          System.out.println("An error occurred.");
          e.printStackTrace();
        }
        
        return users;
    }
        public void save_users(LinkedList<User> users)
    {
        String data = "";
        for (int i = 0; i < users.size(); i++) 
        {
            User user = users.get(i);
            data = data + user.get_data() + "\n";
        }
        try {
                FileWriter myWriter = new FileWriter("filename.txt");
                String text = "";
                myWriter.write(data);
                myWriter.close();
                System.out.println("Successfully Saved");
            } catch (IOException e) {
                System.out.println("An error occurred.");
                e.printStackTrace();
            }
    }
}
