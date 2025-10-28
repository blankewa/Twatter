//otherfwirds ฅ^>⩊<^ ฅ

//importwss :33
import java.awt.*;
import java.awt.event.*;
import javax.print.attribute.standard.MediaSize;
import javax.swing.*;

//Create cutesy Class
public class OtherFriendsScreen extends JFrame implements ActionListener
{
    //create varibles
    private JTextField search;
    private JTextField friends = new javax.swing.JTextField();

    
    //ooo look a constructor, watch out!
    public OtherFriendsScreen()
    {
        //set the flowww (layout)
        this.getContentPane().setLayout(new FlowLayout());
        this.setLayout(null);

        //Create elements for la menuuuu >w<
        //label stuff!!!!
        //create text b o x for otherfwends screen
        JLabel title = new JLabel();
        title.setText("Twatter");
        title.setBounds(200, 0, 200, 150);
        title.setFont(new Font(title.getFont().getName(),title.getFont().getStyle(), 40));

        //Create friend label
        JLabel friendLabel = new JLabel();
        friendLabel.setText("Friends");
        friendLabel.setBounds(130, 75, 200, 150);
        friendLabel.setFont(new Font(friendLabel.getFont().getName(),friendLabel.getFont().getStyle(), 20));

        //JLabel for reccomended friends
        JLabel reccomended = new JLabel();
        reccomended.setText("Friends in Common");
        reccomended.setBounds(70, 250, 250, 150);
        reccomended.setFont(new Font(reccomended.getFont().getName(),reccomended.getFont().getStyle(), 20));


        //boottennsss ⸜(｡˃ ᵕ ˂ )⸝♡
        //create back buttonnnn!!! (*ᴗ͈ˬᴗ͈)ꕤ*.ﾟ
        JButton back = new JButton();
        back.setText("Back");
        back.addActionListener(this);
        back.setBounds(450, 50, 100, 50);
        back.setLayout(null);

        //Create JTextarea for displaying friends
        JTextArea friends = new JTextArea("friends \n", 16, 30);
        friends.setBounds(75, 175, 200, 100);

        //Make friends text  area scrollable
        JScrollPane scroll = new JScrollPane(friends);
        scroll.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        
        add(friends);
        add(scroll);

        //Create JTextArea for displaying Reccomended Friends
        JTextArea friendsInCommon = new JTextArea("Friends in Coomon \n", 16, 30);
        friendsInCommon.setBounds(75, 350, 200, 100);

        //make reccomendedFriends text area scrollable
        JScrollPane scroll2 = new JScrollPane(friendsInCommon);
        scroll2.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        add(friendsInCommon);
        add(scroll2);
        
        //add text to frammmeee ૮ ˶ᵔ ᵕ ᵔ˶ ა
        add(title);
        add(friendLabel);
        add(reccomended);

        //add boottenns to frameee (⸝⸝> ᴗ•⸝⸝)
        add(back);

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
        JFrame frame = new OtherFriendsScreen();
        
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