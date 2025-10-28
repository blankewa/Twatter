//HomeScreen ฅ^>⩊<^ ฅ

//importwss :33
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

//Create cutesy Class
public class HomeScreen extends JFrame implements ActionListener
{
    //create fields for each post
    private JLabel post1;
    private JLabel post2;
    private JLabel post3;
    private JLabel post4;
    
    //ooo look a constructor, watch out!
    public HomeScreen()
    {
        //set the flowww (layout)
        this.getContentPane().setLayout(new FlowLayout());
        this.setLayout(null);

        //Create elements for la menuuuu >w<

        //label stuff!!!!
        //create text b o x for homescreeennn
        JLabel title = new JLabel();
        title.setText("Twatter");
        title.setBounds(200, 0, 200, 150);
        title.setFont(new Font(title.getFont().getName(),title.getFont().getStyle(), 40));

        //boottennsss ⸜(｡˃ ᵕ ˂ )⸝♡
        //create sign out buttonnnn!!! (*ᴗ͈ˬᴗ͈)ꕤ*.ﾟ
        JButton signOut = new JButton();
        signOut.setText("Sign Out");
        signOut.addActionListener(this);
        signOut.setBounds(50, 500, 100, 50);
        signOut.setLayout(null);
        
        //postieeee woastiee ( ꜆-ࡇ-)꜆ ᶻ 𝗓 𐰁
        JButton posts = new JButton();
        posts.setText("Posts");
        posts.addActionListener(this);
        posts.setBounds(450, 500, 100, 50);
        posts.setLayout(null);

        //User
        JButton user = new JButton();
        user.setText("Account");
        user.addActionListener(this);
        user.setBounds(250, 500, 100, 50);
        user.setLayout(null);

        //fwienddie look upie ꉂ (≧ヮ≦)
        JButton friends = new JButton();
        friends.setText("Friends");
        friends.addActionListener(this);
        friends.setBounds(450, 50, 100, 50);
        friends.setLayout(null);
        
        //add text to frammmeee ૮ ˶ᵔ ᵕ ᵔ˶ ა
        add(title);

        //add boottenns to frameee (⸝⸝> ᴗ•⸝⸝)
        add(signOut);
        add(posts);
        add(user);

        //add friends to frameee (⸝⸝> ᴗ•⸝⸝)
        add(friends);

        //Create posts
        //create post varibles
        post1 = new JLabel();
        post1.setBounds(100, 150, 400, 50);

        post2 = new JLabel();
        post2.setBounds(100, 225, 400, 50);

        post3 = new JLabel();
        post3.setBounds(100, 300, 400, 50);

        post4 = new JLabel();
        post4.setBounds(100, 375, 400, 50);

        //Create rectangles for posts
        post1.setBorder(BorderFactory.createLineBorder(Color.black));
        post2.setBorder(BorderFactory.createLineBorder(Color.black));
        post3.setBorder(BorderFactory.createLineBorder(Color.black));
        post4.setBorder(BorderFactory.createLineBorder(Color.black));

        //Add text to posts
        post1.setText("Post 1");
        
        //Add posts to frame
        add(post1);
        add(post2);
        add(post3);
        add(post4);

        //Set Visibility
        post1.setVisible(true);
        post2.setVisible(true);
        post3.setVisible(true);
        post4.setVisible(true);
    }


    //super duper cool action listennnerr!!
    @Override
    public void actionPerformed(ActionEvent ae)
    {
        //Codeeeee for button action (damm these buttons get more action than you do)
        //CREATE FUNCTIONALLITY FOR GOING TO NEXT MENU
    }

    //sneaky little method to draw + display the itty bitty homescreen
    public static void displayGUI()
    {
        //Create a new frame
        JFrame frame = new HomeScreen();
        
        //Display frame
        frame.pack();
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setSize(600,600);
        frame.setTitle("Twatter");
    }

    //Run UwU (dun dun dun dun dun)
    public static void main(String[] args)
    {
        javax.swing.SwingUtilities.invokeLater(new Runnable()
        {
            public void run()
            {
                displayGUI();
            }
        });
    }

}