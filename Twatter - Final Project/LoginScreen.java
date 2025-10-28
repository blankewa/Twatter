//LoginScreen (づ> v <)づ♡

//importwss :33
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.LinkedList;
import java.io.FileWriter; 
import java.io.IOException; 


//Uh oh classy wassy
public class LoginScreen extends JFrame implements ActionListener
{
    //linkedlist of users!!!!
    private LinkedList<User> users = new LinkedList<User>();

    //Create variables for JComponentsa
    public JTextField name;
    public JTextField password;

    //Create varibles for errors
    private JLabel emptyString;

    //constwucta
    public LoginScreen()
    {
        //set the flowww (˶ ˘ ³˘)ˆᵕ ˆ˶)
        this.getContentPane().setLayout(new FlowLayout());
        this.setLayout(null);

        //elelelelelements
        //create text b o x for loginscreeennn screennn
        JLabel title = new JLabel();
        title.setText("Twatter");
        title.setBounds(200, 50, 200, 150);
        title.setFont(new Font(title.getFont().getName(),title.getFont().getStyle(), 40));

        //Creatteeee booten ( ;´ - `;)
        JButton login = new JButton();
        login.setText("Login");
        login.addActionListener(this);
        login.setBounds(225, 400, 100, 50);
        login.setLayout(null);

        //Create Sign Up Button
        JButton signUp = new JButton();
        signUp.setText("Sign Up");
        signUp.addActionListener(this);
        signUp.setBounds(450, 25, 100, 25);
        signUp.setLayout(null);

        //Create text fwield for name
        name = new JTextField("Enter Name", 16);
        name.setBounds(200, 200, 150, 50);

        //Create text fwield for password
        password = new JTextField("Enter Password", 16);
        password.setBounds(200, 300, 150, 50);

        //add shit to frame /ᐠ > ˕ <マ ₊˚⊹♡
        add(title);
        add(login);
        add(name);
        add(password);
        add(signUp);

        //Create error text
        JLabel emptyString = new JLabel();
        emptyString.setText("String cannot be Empty");
        emptyString.setBounds(200,450,200,100);
        emptyString.setForeground(Color.RED);

        //Add errors
        add(emptyString);
        
        //Hide Errors
        emptyString.setVisible(false);
    }


    //actionnssss ( ˶ˆᗜˆ˵ )
    @Override
    public void actionPerformed(ActionEvent ae)
    {
        System.out.println("Action Performed");
        
        String action = ae.getActionCommand();

        //Check if Login button pressed
        if (action.equals("Login"))
        {
            //Print to the Console that Login button is pressed
            System.out.println("Login Button pressed: " + name.getText() + password.getText());
            
            //Store as varibles
            String inputtedName = name.getText();
            String inputtedPassword = password.getText();
            
            
            //Basic Verification to check if text is actually there
            if (inputtedName.isEmpty() || inputtedPassword.isEmpty())
            {
                //display the error
                emptyString.setVisible(true);
            }
            
            main receiver = new main();
            receiver.recieveLoginUser(inputtedName, inputtedPassword);
            //CONNECT TO archie USER SHIT FOR VERIFICIATION BEFORE LETTING LOSE WITH HOMESCREEN
        }

        //Add button action for when sign up button pressed
        if (action.equals("Sign Up"))
        {
            System.out.println("Sign up button pressed");

            SignUpScreen.displayGUI();
            this.dispose();
        }
    }


    //draww!!! ⪩. .⪨
    public static void displayGUI()
    {
        //Create a new frame
        JFrame frame = new LoginScreen();
        
        //Display frame
        frame.pack();
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setSize(600,600);
        frame.setTitle("Twatter");
    }
    
    public void addUser(User user)
    {
        users.add(user);
    }
}
