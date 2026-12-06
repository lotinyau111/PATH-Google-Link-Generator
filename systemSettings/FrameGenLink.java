package systemSettings;

import java.awt.Button;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.AbstractButton;
import javax.swing.ButtonGroup;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.text.BadLocationException;

public class FrameGenLink implements ActionListener, KeyListener {
    private ImageIcon imgAppLogo;
    private JFrame frameGenlink;
    private JPanel panelGenlink;
    private JLabel lblActname, lblstartDT, lblendDT, lbldateformat, lblactDeatils, lbllocation, lblHistory;
    private JTextField txtActname, txtstartDT, txtendDT, txtlocationOthers, txtaddxdays;
    private JTextArea txtactDetails, txtLinkOutput;
    private JRadioButton rblocationCentre, rblocationOthers;
    private ButtonGroup btngrp = new ButtonGroup();
    private JButton btnCreate, btnadd1day, btnadd7days, btnaddxdays, btnRecovery;
    private JScrollPane spActDetails, spHistoryname;
    private JList listHistoryActname, listHistoryActDetails, listHistoryLocation;
    private DefaultListModel modelHistoryActname, modelHistoryActDetails, modelHistoryLocation;

    private final Font FONT_20P = new Font("Dialog", Font.PLAIN, 20),
            FONT_16P = new Font("Dialog", Font.PLAIN, 16),
            FONT_12P = new Font("Dialog", Font.PLAIN, 12);
    private final Color DISABLE_BGCLR = Color.decode("#EEEEEE"), ENABLE_BGCLR = Color.WHITE;

    public void setTitle(String title) {
        frameGenlink.setTitle(title);
    }

    public void createFrame() {
        frameGenlink = new JFrame();
        frameGenlink.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frameGenlink.setResizable(false);
    }

    public void setImgAppLogo(String filename) {
        imgAppLogo = new ImageIcon(filename);
        frameGenlink.setIconImage(imgAppLogo.getImage());
    }

    public void setFrameTitle(String title) {
        frameGenlink.setTitle(title);
    }

    public void setFrameSize(int width, int height) {
        frameGenlink.setSize(width, height);
    }

    public void setVisible(boolean visible) {
        frameGenlink.setVisible(visible);
    }

    public void createPanel() {
        panelGenlink = new JPanel();
        panelGenlink.setLayout(null);
        frameGenlink.add(panelGenlink);
    }

    public void setlblActname(String name, int x, int y, int width, int height) {
        lblActname = new JLabel();
        lblActname.setText(name);
        lblActname.setFont(FONT_20P);
        AddpanelGenLink(lblActname);
        lblActname.setBounds(x, y, width, height);
    }

    public void settxtActname(int x, int y, int width, int height) {
        txtActname = new JTextField();
        txtActname.setFont(FONT_20P);
        AddpanelGenLink(txtActname);
        txtActname.setBounds(x, y, width, height);
    }

    public void setlblstartDT(String name, int x, int y, int width, int height) {
        lblstartDT = new JLabel();
        lblstartDT.setText(name);
        lblstartDT.setFont(FONT_20P);
        AddpanelGenLink(lblstartDT);
        lblstartDT.setBounds(x, y, width, height);

    }

    public void settxtstartDT(int x, int y, int width, int height) {
        txtstartDT = new JTextField();
        txtstartDT.setFont(FONT_20P);
        AddpanelGenLink(txtstartDT);
        txtstartDT.setBounds(x, y, width, height);
        txtstartDT.addKeyListener(this);
    }

    public void setlblendDT(String name, int x, int y, int width, int height) {
        lblendDT = new JLabel();
        lblendDT.setText(name);
        lblendDT.setFont(FONT_20P);
        AddpanelGenLink(lblendDT);
        lblendDT.setBounds(x, y, width, height);

    }

    public void settxtendDT(int x, int y, int width, int height) {
        txtendDT = new JTextField();
        txtendDT.setFont(FONT_20P);
        AddpanelGenLink(txtendDT);
        txtendDT.setBounds(x, y, width, height);
        txtendDT.addKeyListener(this);
    }

    public void setlbldateformat(String name, int x, int y, int width, int height) {
        lbldateformat = new JLabel();
        lbldateformat.setText(name);
        lbldateformat.setFont(new Font("Dialog", Font.PLAIN, 14));
        AddpanelGenLink(lbldateformat);
        lbldateformat.setBounds(x, y, width, height);
    }

    public void setlblactDetails(String name, int x, int y, int width, int height) {
        lblactDeatils = new JLabel();
        lblactDeatils.setText(name);
        lblactDeatils.setFont(FONT_20P);
        AddpanelGenLink(lblactDeatils);
        lblactDeatils.setBounds(x, y, width, height);
    }

    public void settxtactDetails(int x, int y, int width, int height) {
        txtactDetails = new JTextArea();
        txtactDetails.setFont(FONT_16P);
        AddpanelGenLink(txtactDetails);
        txtactDetails.setBounds(x, y, width, height);
        txtactDetails.setLineWrap(true);
        setspActDetails(x, y, width, height);
    }

    public void setspActDetails(int x, int y, int width, int height) {
        spActDetails = new JScrollPane();
        spActDetails.setViewportView(txtactDetails);
        AddpanelGenLink(spActDetails);
        spActDetails.setBounds(x, y, width, height);

    }

    public void setlbllocation(String name, int x, int y, int width, int height) {
        lbllocation = new JLabel();
        lbllocation.setText(name);
        lbllocation.setFont(FONT_20P);
        AddpanelGenLink(lbllocation);
        lbllocation.setBounds(x, y, width, height);
    }

    public void setrblocationCentre(String name, int x, int y, int width, int height) {
        rblocationCentre = new JRadioButton();
        rblocationCentre.setText(name);
        rblocationCentre.setFont(FONT_16P);
        AddpanelGenLink(rblocationCentre);
        AddbtnGrp(rblocationCentre);
        rblocationCentre.setBounds(x, y, width, height);

    }

    public void setrblocationOthers(String name, int x, int y, int width, int height) {
        rblocationOthers = new JRadioButton();
        rblocationOthers.setText(name);
        rblocationOthers.setFont(FONT_16P);
        AddpanelGenLink(rblocationOthers);
        AddbtnGrp(rblocationOthers);
        rblocationOthers.setBounds(x, y, width, height);
    }

    public void settxtlocationOthers(int x, int y, int width, int height) {
        txtlocationOthers = new JTextField();
        txtlocationOthers.setFont(FONT_20P);
        AddpanelGenLink(txtlocationOthers);
        txtlocationOthers.setBounds(x, y, width, height);
        txtlocationOthers.addKeyListener(this);
    }

    public void settxtLinkOutput(int x, int y, int width, int height) {
        txtLinkOutput = new JTextArea();
        txtLinkOutput.setFont(FONT_12P);
        AddpanelGenLink(txtLinkOutput);
        txtLinkOutput.setBounds(x, y, width, height);
        txtLinkOutput.addKeyListener(this);
        txtLinkOutput.setEditable(false);
        txtLinkOutput.setLineWrap(true);

    }

    public void setbtnCreate(String name, int x, int y, int width, int height) {
        btnCreate = new JButton();
        btnCreate.setText(name);
        AddpanelGenLink(btnCreate);
        btnCreate.setBounds(x, y, width, height);
        btnCreate.addKeyListener(this);
    }

    public void setbtnAdd1day(String name, int x, int y, int width, int height) {
        btnadd1day = new JButton();
        btnadd1day.setFont(FONT_12P);
        btnadd1day.setText(name);
        AddpanelGenLink(btnadd1day);
        btnadd1day.setBounds(x, y, width, height);
        btnadd1day.setEnabled(false);
        btnadd1day.addKeyListener(this);
    }

    public void setbtnAdd7day(String name, int x, int y, int width, int height) {
        btnadd7days = new JButton();
        btnadd7days.setFont(FONT_12P);
        btnadd7days.setText(name);
        AddpanelGenLink(btnadd7days);
        btnadd7days.setBounds(x, y, width, height);
        btnadd7days.addKeyListener(this);
    }

    public void settxtAddxday(int x, int y, int width, int height) {
        txtaddxdays = new JTextField();
        txtaddxdays.setFont(FONT_12P);
        AddpanelGenLink(txtaddxdays);
        txtaddxdays.setBounds(x, y, width, height);
        txtaddxdays.addKeyListener(this);
    }

    public void setbtnAddxday(String name, int x, int y, int width, int height) {
        btnaddxdays = new JButton();
        btnaddxdays.setFont(FONT_12P);
        btnaddxdays.setText(name);
        AddpanelGenLink(btnaddxdays);
        btnaddxdays.setBounds(x, y, width, height);
        btnaddxdays.addKeyListener(this);
    }

    public void setlblHistory(String name, int x, int y, int width, int height) {
        lblHistory = new JLabel();
        lblHistory.setText(name);
        lblHistory.setFont(FONT_20P);
        AddpanelGenLink(lblHistory);
        lblHistory.setBounds(x, y, width, height);
    }

    public void settxtlocationOthersable(boolean bool) {
        if (bool) {
            txtlocationOthers.setBackground(ENABLE_BGCLR);
            txtlocationOthers.setEnabled(bool);
        } else if (!bool) {
            txtlocationOthers.setBackground(DISABLE_BGCLR);
            txtlocationOthers.setText(null);
            txtlocationOthers.setEnabled(bool);
        }
    }

    public void setHistoryName(int x, int y, int width, int height) {
        listHistoryActname = new JList<>();
        spHistoryname = new JScrollPane();
        modelHistoryActname = new DefaultListModel<>();
        spHistoryname.setViewportView(listHistoryActname);
        listHistoryActname.setLayoutOrientation(JList.VERTICAL);
        listHistoryActname.setFont(FONT_12P);
        AddpanelGenLink(spHistoryname);
        spHistoryname.setBounds(x, y, width, height);
        setHistoryStorage();
    }

    public void setHistoryStorage() {
        listHistoryActDetails = new JList<>();
        listHistoryLocation = new JList<>();
        spHistoryname = new JScrollPane();
        modelHistoryActname = new DefaultListModel<>();
        modelHistoryActDetails = new DefaultListModel<>();
        modelHistoryLocation = new DefaultListModel<>();
    }

    public void setbtnRecovery(String name, int x, int y, int width, int height) {
        btnRecovery = setbtn(btnRecovery, FONT_12P, name,x, y, width, height);
    }

    public JButton setbtn(JButton comp, Font font, String Text, int x, int y, int width, int height) { 
        comp = new JButton();
        comp.setFont(font);
        comp.setText(Text);
        AddpanelGenLink(comp);
        comp.setBounds(x, y, width, height);
        comp.addKeyListener(this);
        return comp;
    }

    public void setbtnAddDayEnable(boolean enable) {
        btnadd1day.setEnabled(enable);
        btnadd7days.setEnabled(enable);
        txtaddxdays.setEnabled(enable);
        btnaddxdays.setEnabled(false);
        if (enable == true)
            txtaddxdays.setBackground(ENABLE_BGCLR);
        else if (enable == false) {
            txtaddxdays.setBackground(DISABLE_BGCLR);
            txtaddxdays.setText(null);
        }
        if (txtaddxdays.getText().length() > 0)
            btnaddxdays.setEnabled(enable);
    }

    public void setActionListener(ActionListener actionListener) {
        rblocationCentre.addActionListener(actionListener);
        rblocationOthers.addActionListener(actionListener);
        btnCreate.addActionListener(actionListener);
        btnadd1day.addActionListener(actionListener);
        btnadd7days.addActionListener(actionListener);
        btnaddxdays.addActionListener(actionListener);
        btnRecovery.addActionListener(actionListener);
    }

    public Component getComponent(String comp) {
        if (comp == "btnCreate")
            return btnCreate;
        else if (comp == "rblocationCentre")
            return rblocationCentre;
        else if (comp == "rblocationOthers")
            return rblocationOthers;
        else if (comp == "panelGenlink")
            return panelGenlink;
        else if (comp == "btnadd1day")
            return btnadd1day;
        else if (comp == "btnadd7days")
            return btnadd7days;
        else if (comp == "btnaddxdays")
            return btnaddxdays;
        else if (comp == "btnRecovery")
            return btnRecovery;
        return null;
    }

    public JComponent getJComponent(String jcomp) {
        if (jcomp == "txtActname")
            return txtActname;
        else if (jcomp == "txtstartDT")
            return txtstartDT;
        else if (jcomp == "txtendDT")
            return txtendDT;
        else if (jcomp == "txtactDetails")
            return txtactDetails;
        else if (jcomp == "rblocationCentre")
            return rblocationCentre;
        else if (jcomp == "rblocationOthers")
            return rblocationOthers;
        else if (jcomp == "txtlocationOthers")
            return txtlocationOthers;
        else if (jcomp == "btnCreate")
            return btnCreate;
        else if (jcomp == "btnadd1day")
            return btnadd1day;
        else if (jcomp == "btnadd7days")
            return btnadd7days;
        else if (jcomp == "btnaddxdays")
            return btnaddxdays;
        else if (jcomp == "btnRecovery")
            return btnRecovery;
        return null;
    }

    public String getTextbox(String txtbox) {
        if (txtbox == "txtActname")
            return txtActname.getText();
        else if (txtbox == "txtstartDT")
            return txtstartDT.getText();
        else if (txtbox == "txtendDT")
            return txtendDT.getText();
        else if (txtbox == "txtactDetails")
            return txtactDetails.getText();
        else if (txtbox == "txtlocationOthers")
            return txtlocationOthers.getText();
        else if (txtbox == "txtaddxdays")
            return txtaddxdays.getText();
        return null;
    }

    public JButton getButton(String btn) {
        if (btn == "btnCreate")
            return btnCreate;
        else if (btn == "btnadd1day")
            return btnadd1day;
        else if (btn == "btnadd7days")
            return btnadd7days;
        else if (btn == "btnaddxdays")
            return btnaddxdays;
        else if (btn == "btnRecovery")
            return btnRecovery;
        return null;
    }

    public boolean getLocationSelected(String location) {
        if (location == "centre")
            return rblocationCentre.isSelected();
        else if (location == "others")
            return rblocationOthers.isSelected();
        return false;
    }

    public String getLocation() {
        if (rblocationCentre.isSelected())
            return "本中心";
        else if (rblocationOthers.isSelected())
            return txtlocationOthers.getText();
        return "";
    }

    public void AddpanelGenLink(Component comp) {
        panelGenlink.add(comp);
    }

    public void AddbtnGrp(AbstractButton rb) {
        btngrp.add(rb);
    }

    public void setLinkbox(String link) {
        txtLinkOutput.setText(link);
    }

    public String getactDetails1Line() throws BadLocationException {
        String details = "";
        for (int i = 0; i < txtactDetails.getLineCount(); i++) {
            int start = txtactDetails.getLineStartOffset(i);
            int end = txtactDetails.getLineEndOffset(i) - 1;
            if (i + 1 == txtactDetails.getLineCount())
                end++;
            details += txtactDetails.getText(start, end - start) + "%0A";
        }
        return details;
    }

    public void keyTyped(KeyEvent keyEvent) {
        if (keyEvent.getSource() == txtstartDT || keyEvent.getSource() == txtendDT) {
            char ch = keyEvent.getKeyChar();
            if (keyEvent.getSource() == txtstartDT && (!Character.isDigit(ch) || txtstartDT.getText().length() > 11)) {
                keyEvent.consume();
            } else if (keyEvent.getSource() == txtendDT
                    && (!Character.isDigit(ch) || txtendDT.getText().length() > 11)) {
                keyEvent.consume();
            }
        }
    }

    public void addDays(int numDays) {
        for (int i = 0; i < numDays; i++) {
            if ((Integer.parseInt(txtstartDT.getText().substring(6, 8)) + 1 > 31) &&
                    ((txtstartDT.getText().substring(4, 6).equals("01")) ||
                            (txtstartDT.getText().substring(4, 6).equals("03")) ||
                            (txtstartDT.getText().substring(4, 6).equals("05")) ||
                            (txtstartDT.getText().substring(4, 6).equals("07")) ||
                            (txtstartDT.getText().substring(4, 6).equals("08")) ||
                            (txtstartDT.getText().substring(4, 6).equals("10")))) {
                txtstartDT.setText(
                        String.valueOf(Long.parseLong(txtstartDT.getText().toString()) + 1000000 - 300000));
                txtendDT.setText(
                        String.valueOf(Long.parseLong(txtendDT.getText().toString()) + 1000000 - 300000));
            } else if ((Integer.parseInt(txtstartDT.getText().substring(6, 8)) + 1 > 31) &&
                    (txtstartDT.getText().substring(4, 6).equals("12"))) {
                txtstartDT.setText(
                        String.valueOf(Long.parseLong(txtstartDT.getText().toString()) + 100000000 - 11300000));
                txtendDT.setText(
                        String.valueOf(Long.parseLong(txtendDT.getText().toString()) + 100000000 - 11300000));
            } else if ((Integer.parseInt(txtstartDT.getText().substring(6, 8)) + 1 > 30) &&
                    ((txtstartDT.getText().substring(4, 6).equals("04")) ||
                            (txtstartDT.getText().substring(4, 6).equals("06")) ||
                            (txtstartDT.getText().substring(4, 6).equals("09")) ||
                            (txtstartDT.getText().substring(4, 6).equals("11")))) {
                txtstartDT.setText(
                        String.valueOf(Long.parseLong(txtstartDT.getText().toString()) + 1000000 - 290000));
                txtendDT.setText(
                        String.valueOf(Long.parseLong(txtendDT.getText().toString()) + 1000000 - 290000));
            } else if ((Integer.parseInt(txtstartDT.getText().substring(0, 4)) % 4 != 0) &&
                    (txtstartDT.getText().substring(4, 8).equals("0228"))) {
                txtstartDT.setText(
                        String.valueOf(Long.parseLong(txtstartDT.getText().toString()) + 1000000 - 270000));
                txtendDT.setText(
                        String.valueOf(Long.parseLong(txtendDT.getText().toString()) + 1000000 - 270000));
            } else if ((Integer.parseInt(txtstartDT.getText().substring(0, 4)) % 4 == 0) &&
                    (txtstartDT.getText().substring(4, 8).equals("0229"))) {
                txtstartDT.setText(
                        String.valueOf(Long.parseLong(txtstartDT.getText().toString()) + 1000000 - 280000));
                txtendDT.setText(
                        String.valueOf(Long.parseLong(txtendDT.getText().toString()) + 1000000 - 280000));
            } else {
                txtstartDT.setText(
                        String.valueOf(Long.parseLong(txtstartDT.getText().toString()) + 10000));
                txtendDT.setText(
                        String.valueOf(Long.parseLong(txtendDT.getText().toString()) + 10000));
            }
        }
    }

    public void addtoHistory() {
        boolean repeat = false;
        for (int i = 0; i < listHistoryActname.getModel().getSize(); i++) {

            listHistoryActname.setSelectedIndex(i);
            listHistoryActDetails.setSelectedIndex(i);
            listHistoryLocation.setSelectedIndex(i);
            if (listHistoryActname.getSelectedValue().toString().equals(txtActname.getText()) &&
                    listHistoryActDetails.getSelectedValue().toString().equals(txtactDetails.getText()) &&
                    listHistoryLocation.getSelectedValue().toString().equals(getLocation())) {
                repeat = true;
            } else {
                System.out.println(listHistoryActname.getSelectedValue().toString() + " <> " + txtActname.getText());
                System.out.println(
                        listHistoryActDetails.getSelectedValue().toString() + " <> " + txtactDetails.getText());
                System.out.println(listHistoryLocation.getSelectedValue().toString() + "<> " + getLocation());
            }

        }
        if (!repeat) {
            modelHistoryActname.addElement(txtActname.getText());
            listHistoryActname.setModel(modelHistoryActname);
            modelHistoryActDetails.addElement(txtactDetails.getText());
            listHistoryActDetails.setModel(modelHistoryActDetails);
            modelHistoryLocation.addElement(getLocation());
            listHistoryLocation.setModel(modelHistoryLocation);
        }

    }

    public void recoverfromHistory() {

        int index = listHistoryActname.getSelectedIndex();
        txtActname.setText(listHistoryActname.getSelectedValue().toString());
        listHistoryActDetails.setSelectedIndex(index);
        txtactDetails.setText(listHistoryActDetails.getSelectedValue().toString());
        listHistoryLocation.setSelectedIndex(index);
        if (listHistoryLocation.getSelectedValue().toString() == "本中心") {
            rblocationCentre.setSelected(true);
        } else {
            rblocationOthers.setSelected(true);
            txtlocationOthers.setText(listHistoryLocation.getSelectedValue().toString());
        }

    }

    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getSource() == btnCreate && keyEvent.getKeyCode() == KeyEvent.VK_ENTER)
            btnCreate.doClick();
        else if (keyEvent.getSource() == btnadd1day && keyEvent.getKeyCode() == KeyEvent.VK_ENTER)
            btnadd1day.doClick();
        else if (keyEvent.getSource() == btnadd7days && keyEvent.getKeyCode() == KeyEvent.VK_ENTER)
            btnadd7days.doClick();
        else if (keyEvent.getSource() == btnaddxdays && keyEvent.getKeyCode() == KeyEvent.VK_ENTER)
            btnaddxdays.doClick();
    }

    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getSource() == txtstartDT && txtstartDT.getText().length() == 12) {
            if (txtendDT.getText().length() == 12) {
                txtendDT.setText(txtstartDT.getText().substring(0, 8)
                        + txtendDT.getText().substring(8));
            } else {
                txtendDT.setText(txtstartDT.getText().substring(0, 8));
            }
        } else if (keyEvent.getSource() == txtaddxdays) {
            if (txtaddxdays.getText().length() != 0) {
                btnaddxdays.setEnabled(true);
            } else {
                btnaddxdays.setEnabled(false);
            }
        }
        if (keyEvent.getSource() == txtstartDT || keyEvent.getSource() == txtendDT) {
            if (txtstartDT.getText().length() == 12 && txtendDT.getText().length() == 12)
                setbtnAddDayEnable(true);
            else
                setbtnAddDayEnable(false);
        }
    }

    public void setNextTab(JComponent component, Component component2) {
        component.setNextFocusableComponent(component2);

    }

    public void actionPerformed(ActionEvent e) {
    }
}