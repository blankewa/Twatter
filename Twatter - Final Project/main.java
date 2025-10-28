//imports
//WILL DELETE EITHER WAY ONCE ACCOUNT IS CREATED SO DOSENT MATTER TOO MUCH ABOUT PERSISTANCE
//MAKE IT RETURN NULL IF SIGNUP PRESSED AND OPP WAY ROUND AS A WAY TO INDICATE TO CHANGE IT

public class main
{


    //constructor   
    public main()
    {

    }
    
    
    public static void main(String[] args)
    {
        filehandler userData = new filehandler();
       
        LoginScreen.displayGUI();
        System.out.println("Login Screen Booted");
    }

    //Get the logingUser called in LoginScreen
    public void recieveLoginUser(String user, String password)
    {
        System.out.println("User: " + user + ", Password: " + password);
        //Then you can store that shit in whatever you want
    }
    
    //Get the SigninUser called in SingupScreen
    public void recieveSignUpUser(String user, String password, String workplace, String hometown, String fullName)
    {
        System.out.println("User: " + user + ", Password: " + password + ", Workplace: " + workplace + ", Hometown: " + hometown + ", Full Name: " + fullName);
    }
}
