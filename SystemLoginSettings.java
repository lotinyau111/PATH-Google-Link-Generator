import systemSettings.*;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;

public class SystemLoginSettings extends FrameLogin {
    FrameLogin frameLogin = new FrameLogin();
    SystemGenlinkSettings systemGenlinkSettings = new SystemGenlinkSettings();
    SystemAction systemAction = new SystemAction();
    LogHistory logHistory = new LogHistory();

    public void defaultLoginSettings() {

        // Set details of form
        frameLogin.createFrame();
        frameLogin.createPanel();
        frameLogin.setFrameTitle("Google Calendar 連結生成器");
        frameLogin.setFrameSize(650 + 14, 300 + 37);
        frameLogin.setVisible(true);
        frameLogin.setImgAppLogo("AppLogo.png");
        frameLogin.setlblCentreName("救世軍天希中心", 250, 20, 200, 20);
        frameLogin.setlblAppname("活動 Google Calendar Link 生成器", 150, 50, 400, 20);
        frameLogin.setlblUsername("Username:", 30, 100, 100, 20);
        frameLogin.setlblPwd("Password: ", 30, 150, 100, 20);
        frameLogin.settxtUsername(150, 98, 450, 25);
        frameLogin.settxtPwd(150, 148, 450, 25);
        frameLogin.setbtnLogin("Login", 50, 200, 200, 50);
        frameLogin.setbtnExit("Exit", 400, 200, 200, 50);
        frameLogin.setActionListener(this);

    }

    public void checkLogin() {
        if (!systemAction.LoginitemFilled(frameLogin.gettxtUsername(), frameLogin.gettxtpw())) {
            systemAction.showMessageDialog("Username or password should not be empty.", "Fail to login",
                    JOptionPane.WARNING_MESSAGE);
            frameLogin.settxtPwd();

        } else if (systemAction.validLogin(frameLogin.gettxtUsername(), frameLogin.gettxtpw())) {
            logHistory.addLog("login", "Login | Login Success.");
            frameLogin.settxtUsername();
            frameLogin.settxtPwd();
            frameLogin.setVisible(false);
            systemGenlinkSettings.defaultGenlinkSettings();

        } else if (!systemAction.validLogin(frameLogin.gettxtUsername(), frameLogin.gettxtpw())) {
            logHistory.addLog("login", "Login | Login Fail. | User: " + frameLogin.gettxtUsername()
                    + " Error: Username/Password mismatch");
            frameLogin.settxtPwd();
            systemAction.showMessageDialog("Invalid username or password. ", "Login Fail",
                    JOptionPane.WARNING_MESSAGE);
        } else {
            logHistory.addLog("error", "Login | Login Fail. | User: " + frameLogin.gettxtUsername()
                    + " Error: Error to login");
            frameLogin.settxtPwd();
            systemAction.showMessageDialog(
                    "Error occurs in login to the system.\nPlease reopen the system or contact the system administractors.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void actionPerformed(ActionEvent actionEvent) {

        if (actionEvent.getSource() == frameLogin.getBtn("Login")) {
            checkLogin();
        } else if (actionEvent.getSource() == frameLogin.getBtn("Exit")) {
            System.exit(0);
        } else {
            System.out.print(frameLogin.getBtn(""));
        }

    }
}