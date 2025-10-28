//HomeScreen ฅ^>⩊<^ ฅ

//importwss :33
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

//Create cutesy Class
public class PostScreen extends JFrame implements ActionListener
{
    
    //Create field varible
    private JTextArea postText;

    //ooo look a constructor, watch out!
    public PostScreen()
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
        //create back buttonnnn!!! (*ᴗ͈ˬᴗ͈)ꕤ*.ﾟ
        JButton back = new JButton();
        back.setText("Back");
        back.addActionListener(this);
        back.setBounds(450, 50, 100, 50);
        back.setLayout(null);
        
        //postieeee woastiee ( ꜆-ࡇ-)꜆ ᶻ 𝗓 𐰁
        JButton post = new JButton();
        post.setText("Post");
        post.addActionListener(this);
        post.setBounds(225, 450, 100, 50);
        post.setLayout(null);

        //fwienddie look upie ꉂ (≧ヮ≦)
        JButton friends = new JButton();
        friends.setText("Friends");
        friends.addActionListener(this);
        friends.setBounds(450, 50, 100, 50);
        friends.setLayout(null);

        //Textbox
        postText = new JTextArea(16, 3); // Create JTextArea with rows and columns
        postText.setText("Enter Post"); // Set the initial text
        postText.setBounds(100, 200, 400, 50);
        
        //add text to frammmeee ૮ ˶ᵔ ᵕ ᵔ˶ ა
        add(title);

        //add boottenns to frameee (⸝⸝> ᴗ•⸝⸝)
        add(back);
        add(post);

        add(postText);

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
        JFrame frame = new PostScreen();
        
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