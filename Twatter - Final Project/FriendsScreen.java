//HomeScreen ฅ^>⩊<^ ฅ

//importwss :33
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

//Create cutesy Class
public class FriendsScreen extends JFrame implements ActionListener
{
    //create varibles
    private JTextField search;
    private JTextField friends = new javax.swing.JTextField();

    
    //ooo look a constructor, watch out!
    public FriendsScreen()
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

        //Create friend label
        JLabel friendLabel = new JLabel();
        friendLabel.setText("Friends");
        friendLabel.setBounds(130, 75, 200, 150);
        friendLabel.setFont(new Font(friendLabel.getFont().getName(),friendLabel.getFont().getStyle(), 20));

        //JLabel for reccomended friends
        JLabel reccomended = new JLabel();
        reccomended.setText("Reccomended Friends");
        reccomended.setBounds(70, 250, 250, 150);
        reccomended.setFont(new Font(reccomended.getFont().getName(),reccomended.getFont().getStyle(), 20));


        //boottennsss ⸜(｡˃ ᵕ ˂ )⸝♡
        //create back buttonnnn!!! (*ᴗ͈ˬᴗ͈)ꕤ*.ﾟ
        JButton back = new JButton();
        back.setText("Back");
        back.addActionListener(this);
        back.setBounds(450, 50, 100, 50);
        back.setLayout(null);

        //button for filter
        JButton filter = new JButton();
        filter.setText("Filter");
        filter.addActionListener(this);
        filter.setBounds(275, 125, 100, 50);
        filter.setLayout(null);

        JPanel friendsArea = new JPanel();
        friendsArea.setLayout(new BoxLayout(friendsArea, BoxLayout.Y_AXIS));

        for (int i = 1; i <= 10; i++) {
            JButton button = new JButton("Friend " + i);
            button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, button.getText() + " clicked!");
            }
            });
            friendsArea.add(button);
        }

        // Wrap the panel in a JScrollPane
        JScrollPane scroll = new JScrollPane(friendsArea);
        scroll.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.setBounds(75, 175, 200, 100);

        add(scroll);

        JPanel recommended = new JPanel();
        recommended.setLayout(new BoxLayout(recommended, BoxLayout.Y_AXIS));

        for (int i = 1; i <= 10; i++) {
            JButton button = new JButton("Recommended " + i);
            button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, button.getText() + " clicked!");
            }
            });
            recommended.add(button);
        }

        JScrollPane scroll2 = new JScrollPane(recommended);
        scroll2.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        scroll2.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scroll2.setBounds(75, 350, 200, 100);

        add(scroll2);
        
        //add text to frammmeee ૮ ˶ᵔ ᵕ ᵔ˶ ა
        add(title);
        add(friendLabel);
        add(reccomended);

        //add boottenns to frameee (⸝⸝> ᴗ•⸝⸝)
        add(back);




    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
    panel.setBounds(275, 200, 120, 200);

    add(panel);
    
    String[] choices = {"None", "Hometown", "Workplace"};

    final JComboBox<String> dropbox = new JComboBox<>(choices);

    dropbox.setMaximumSize(dropbox.getPreferredSize());
    dropbox.setAlignmentX(Component.CENTER_ALIGNMENT);
    panel.add(dropbox);

    JButton filterButton = new JButton("Filter");
    filterButton.setAlignmentX(Component.CENTER_ALIGNMENT);
    filterButton.addActionListener(e -> System.out.println(dropbox.getSelectedItem()));
    panel.add(filterButton);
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
        JFrame frame = new FriendsScreen();
        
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