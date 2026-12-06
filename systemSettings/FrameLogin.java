package systemSettings;

import java.awt.Component;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class FrameLogin implements ActionListener, MouseListener, KeyListener {
    private ImageIcon imgAppLogo;
    private JFrame frameLogin;
    private JPanel panelLogin;
    private JLabel lblCentreName, lblAppname, lblUsername, lblPwd;
    private JTextField txtUsername;
    private JPasswordField txtPwd;
    private JButton btnLogin, btnExit;

    private final Font TOPIC_FONT = new Font("Dialog", Font.BOLD, 24),
            LABEL_FONT = new Font("Dialog", Font.PLAIN, 20),
            TXTBOX_FONT = new Font("Dialog", Font.PLAIN, 18);

    public void setTitle(String title) {
        frameLogin.setTitle(title);
    }

    public void createFrame() {
        frameLogin = new JFrame();
        frameLogin.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frameLogin.setResizable(false);
    }

    public void setImgAppLogo(String filename) {
        imgAppLogo = new ImageIcon(filename);
        frameLogin.setIconImage(imgAppLogo.getImage());
    }

    public void setFrameTitle(String title) {
        frameLogin.setTitle(title);
    }

    public void setFrameSize(int width, int height) {
        frameLogin.setSize(width, height);
    }

    public void setVisible(boolean visible) {
        frameLogin.setVisible(visible);
    }

    public void createPanel() {
        panelLogin = new JPanel();
        panelLogin.setLayout(null);
        frameLogin.add(panelLogin);
    }

    public void setlblCentreName(String name, int x, int y, int width, int height) {
        lblCentreName = new JLabel();
        lblCentreName.setText(name);
        lblCentreName.setFont(TOPIC_FONT);
        AddpanelLogin(lblCentreName);
        lblCentreName.setBounds(x, y, width, height);
    }

    public void setlblAppname(String name, int x, int y, int width, int height) {
        lblAppname = new JLabel();
        lblAppname.setText(name);
        lblAppname.setFont(TOPIC_FONT);
        AddpanelLogin(lblAppname);
        lblAppname.setBounds(x, y, width, height);
    }

    public void setlblUsername(String name, int x, int y, int width, int height) {
        lblUsername = new JLabel();
        lblUsername.setText(name);
        lblUsername.setFont(LABEL_FONT);
        AddpanelLogin(lblUsername);
        lblUsername.setBounds(x, y, width, height);
        lblUsername.addMouseListener(this);
    }

    public void settxtUsername(int x, int y, int width, int height) {
        txtUsername = new JTextField();
        txtUsername.setFont(TXTBOX_FONT);
        AddpanelLogin(txtUsername);
        txtUsername.setBounds(x, y, width, height);
        txtUsername.requestFocus();
    }

    public void setlblPwd(String name, int x, int y, int width, int height) {
        lblPwd = new JLabel();
        lblPwd.setText(name);
        lblPwd.setFont(LABEL_FONT);
        AddpanelLogin(lblPwd);
        lblPwd.setBounds(x, y, width, height);
        lblPwd.addMouseListener(this);
    }

    public void settxtPwd(int x, int y, int width, int height) {
        txtPwd = new JPasswordField();
        txtPwd.setFont(TXTBOX_FONT);
        AddpanelLogin(txtPwd);
        txtPwd.setBounds(x, y, width, height);
        txtPwd.addKeyListener(this);
    }

    public void settxtUsername() {
        txtUsername.setText(null);
    };

    public void settxtPwd() {
        txtPwd.setText(null);
    }

    public void setbtnLogin(String name, int x, int y, int width, int height) {
        btnLogin = new JButton();
        btnLogin.setText(name);
        btnLogin.setFont(LABEL_FONT);
        AddpanelLogin(btnLogin);
        btnLogin.setBounds(x, y, width, height);
        btnLogin.addKeyListener(this);
    }

    public void setbtnExit(String name, int x, int y, int width, int height) {
        btnExit = new JButton();
        btnExit.setText(name);
        btnExit.setFont(LABEL_FONT);
        AddpanelLogin(btnExit);
        btnExit.setBounds(x, y, width, height);
        btnExit.addKeyListener(this);
    }

    public void setActionListener(ActionListener actionListener) {
        btnLogin.addActionListener(actionListener);
        btnExit.addActionListener(actionListener);
    }

    public void AddpanelLogin(Component comp) {
        panelLogin.add(comp);
    }

    public void mousePressed(MouseEvent mouseEvent) {
        if (mouseEvent.getSource() == lblUsername)
            txtUsername.requestFocus();
        else if (mouseEvent.getSource() == lblPwd)
            txtPwd.requestFocus();
    }

    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getSource() == txtPwd && keyEvent.getKeyCode() == KeyEvent.VK_ENTER)
            btnLogin.doClick();
        else if (keyEvent.getSource() == btnLogin && keyEvent.getKeyCode() == KeyEvent.VK_ENTER)
            btnLogin.doClick();
        else if (keyEvent.getSource() == btnExit && keyEvent.getKeyCode() == KeyEvent.VK_ENTER)
            btnExit.doClick();

    }

    public void actionPerformed(ActionEvent actionEvent) {

    }

    public String gettxtUsername() {
        return txtUsername.getText().toString();
    }

    public char[] gettxtpw() {
        return txtPwd.getPassword();
    }

    public JButton getBtn(String button) {
        if (button == "Login")
            return btnLogin;
        else if (button == "Exit")
            return btnExit;
        else
            return null;
    }

    public void mouseClicked(MouseEvent mouseEvent) {
    }

    public void mouseReleased(MouseEvent mouseEvent) {
    }

    public void mouseEntered(MouseEvent mouseEvent) {
    }

    public void mouseExited(MouseEvent mouseEvent) {
    }

    public void keyTyped(KeyEvent keyEvent) {
    }

    public void keyReleased(KeyEvent keyEvent) {
    }
}