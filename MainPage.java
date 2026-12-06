import systemSettings.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainPage implements ActionListener {
    FrameLogin frameLogin = new FrameLogin();
    FrameGenLink frameGenLink = new FrameGenLink();
    // FrameGenLink frameGenLink = new FrameGenLink();

    // Declare files connections between settings
    public static SystemLoginSettings systemLoginSettings = new SystemLoginSettings();

    public static void main(String[] args) {

        // Set default loaded settings
        systemLoginSettings.defaultLoginSettings();

    }

    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getSource() == frameLogin)
            systemLoginSettings.checkLogin();
        else {
            System.out.println("Button: " + actionEvent + " clicked, while no assignment is set. Error mainPage. \n "
                    + actionEvent.getSource().toString() + "\n\n\n\n\n");
        }
    }
}