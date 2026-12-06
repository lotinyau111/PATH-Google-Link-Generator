import systemSettings.*;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;
import javax.swing.text.BadLocationException;

public class SystemGenlinkSettings extends FrameGenLink {

    MainPage mainPage = new MainPage();

    FrameGenLink frameGenLink = new FrameGenLink();
    SystemAction systemAction = new SystemAction();
    LogHistory logHistory = new LogHistory();

    public void defaultGenlinkSettings() {

        frameGenLink.createFrame();
        frameGenLink.createPanel();
        frameGenLink.setFrameTitle("Google Calendar 連結生成器");
        frameGenLink.setFrameSize(750 + 14, 400 + 37);
        frameGenLink.setVisible(true);
        frameGenLink.setImgAppLogo("AppLogo.png");
        frameGenLink.setlblActname("活動名稱", 30, 20, 100, 20);
        frameGenLink.settxtActname(30, 40, 320, 25);
        frameGenLink.setlblstartDT("活動開始時間", 30, 70, 150, 20);
        frameGenLink.settxtstartDT(30, 90, 150, 25);
        frameGenLink.setlblendDT("活動結束時間", 200, 70, 150, 20);
        frameGenLink.settxtendDT(200, 90, 150, 25);
        frameGenLink.setlbldateformat(
                "<html><body style=\"line-height: 0cm;\">日期格式為 年年年年月月日日時時分分<br>(例: 202301010900)</body></html>", 30,
                110, 450, 45);
        frameGenLink.setlblactDetails("活動內容", 30, 160, 150, 20);
        frameGenLink.settxtactDetails(30, 180, 320, 200);
        frameGenLink.setlbllocation("活動地點", 375, 20, 200, 20);
        frameGenLink.setrblocationCentre("本中心", 375, 40, 200, 20);
        frameGenLink.setrblocationOthers("其他（請註明：）", 375, 60, 200, 20);
        frameGenLink.settxtlocationOthers(375, 80, 200, 25);
        frameGenLink.settxtLinkOutput(375, 110, 200, 100);
        frameGenLink.setbtnCreate("建立連結並複製到剪貼板", 375, 220, 200, 30);
        frameGenLink.setbtnAdd1day("加1日", 375, 260, 90, 30);
        frameGenLink.setbtnAdd7day("加7日", 485, 260, 90, 30);
        frameGenLink.settxtAddxday(375, 315, 200, 30);
        frameGenLink.setbtnAddxday("加__日", 485, 350, 90, 30);
        frameGenLink.setlblHistory("建立記錄", 600, 20, 200, 20);
        frameGenLink.setHistoryName(600, 40, 120, 305);
        frameGenLink.setbtnRecovery("復原", 600, 350, 120, 30);
        frameGenLink.setbtnAddDayEnable(false);
        frameGenLink.setActionListener(this);
        frameGenLink.setNextTab(frameGenLink.getJComponent("txtActname"), frameGenLink.getJComponent("txtstartDT"));
        frameGenLink.setNextTab(frameGenLink.getJComponent("txtstartDT"), frameGenLink.getJComponent("txtendDT"));
        frameGenLink.setNextTab(frameGenLink.getJComponent("txtendDT"), frameGenLink.getJComponent("txtactDetails"));
        frameGenLink.setNextTab(frameGenLink.getJComponent("txtactDetails"),
                frameGenLink.getJComponent("rblocationCentre"));
        frameGenLink.setNextTab(frameGenLink.getJComponent("rblocationCentre"),
                frameGenLink.getJComponent("rblocationOthers"));
        frameGenLink.setNextTab(frameGenLink.getJComponent("rblocationOthers"),
                frameGenLink.getJComponent("txtlocationOthers"));
        frameGenLink.setNextTab(frameGenLink.getJComponent("txtlocationOthers"),
                frameGenLink.getJComponent("btnCreate"));
        frameGenLink.setNextTab(frameGenLink.getJComponent("btnCreate"), frameGenLink.getJComponent("btnadd1day"));
        frameGenLink.setNextTab(frameGenLink.getJComponent("btnadd1day"), frameGenLink.getJComponent("btnadd7days"));
        frameGenLink.setNextTab(frameGenLink.getJComponent("btnadd7days"), frameGenLink.getJComponent("btnaddxdays"));
        frameGenLink.setNextTab(frameGenLink.getJComponent("btnaddxdays"), frameGenLink.getJComponent("btnRecovery"));
        frameGenLink.setNextTab(frameGenLink.getJComponent("btnRecovery"), frameGenLink.getJComponent("txtActname"));

    }

    public void createLink() throws BadLocationException {
        // check error
        boolean error = false;
        String errormsg = "";

        if (!systemAction.GenLinkFilled(frameGenLink.getTextbox("txtActname"))) {
            error = true;
            errormsg += "活動名稱不可為空\n";
        }

        if (!systemAction.GenLinkFilled(frameGenLink.getTextbox("txtstartDT"))) {
            error = true;
            errormsg += "活動開始日期不可為空\n";
        }

        if (!systemAction.GenLinkFilled(frameGenLink.getTextbox("txtendDT"))) {
            error = true;
            errormsg += "活動結束日期不可為空\n";
        }

        if (!systemAction.GenLinkFilled(frameGenLink.getTextbox("txtactDetails"))) {
            error = true;
            errormsg += "活動內容不可為空\n";
        }
        if (!systemAction.LocationFiled(frameGenLink.getLocationSelected("centre"),
                frameGenLink.getLocationSelected("others"), frameGenLink.getTextbox("txtlocationOthers"))) {
            error = true;
            errormsg += "活動地點不可為空\n";
        }

        if (systemAction.GenLinkFilled(frameGenLink.getTextbox("txtstartDT"))
                && systemAction.GenLinkFilled(frameGenLink.getTextbox("txtendDT"))) {
            if (!systemAction.checkDatelength(frameGenLink.getTextbox("txtstartDT"))) {
                error = true;
                errormsg += "活動開始日期格式不正確\n";
            } else if (!systemAction.checkDatelength(frameGenLink.getTextbox("txtendDT"))) {
                error = true;
                errormsg += "活動結束日期格式不正確\n";
            } else if (systemAction.checkDateFormat(frameGenLink.getTextbox("txtstartDT"),
                    frameGenLink.getTextbox("txtendDT")) != "") {
                error = true;
                errormsg += systemAction.checkDateFormat(frameGenLink.getTextbox("txtstartDT"),
                        frameGenLink.getTextbox("txtendDT"));
            }
        }
        if (error) {
            systemAction.showMessageDialog(errormsg, "錯誤", 0);
            systemAction.setClipboard("");
            frameGenLink.setLinkbox("");
        }

        else if (systemAction.checkReasonableDateFormat(frameGenLink.getTextbox("txtstartDT"),
                frameGenLink.getTextbox("txtendDT"), frameGenLink.getTextbox("txtactDetails"),
                frameGenLink.getLocation()) != "") {
            String reminder = "系統於建立連結時，發現下列錯誤，請確認下列資訊是否輸入正確:\n";
            reminder += systemAction.checkReasonableDateFormat(frameGenLink.getTextbox("txtstartDT"),
                    frameGenLink.getTextbox("txtendDT"), frameGenLink.getTextbox("txtactDetails"),
                    frameGenLink.getLocation());
            if (JOptionPane.showConfirmDialog(frameGenLink.getComponent("panelGenlink"),
                    reminder, "系統提示!", JOptionPane.OK_CANCEL_OPTION, 1) == 0) {
                frameGenLink.setLinkbox(systemAction.linkGenartion(frameGenLink.getTextbox("txtActname"),
                        frameGenLink.getTextbox("txtstartDT"),
                        frameGenLink.getTextbox("txtendDT"), frameGenLink.getactDetails1Line(),
                        frameGenLink.getLocation()));
                frameGenLink.addtoHistory();

            } else {
                systemAction.setClipboard("");
                frameGenLink.setLinkbox("");
            }

        } else {
            frameGenLink.setLinkbox(systemAction.linkGenartion(frameGenLink.getTextbox("txtActname"),
                    frameGenLink.getTextbox("txtstartDT"),
                    frameGenLink.getTextbox("txtendDT"), frameGenLink.getactDetails1Line(),
                    frameGenLink.getLocation()));
            frameGenLink.addtoHistory();
        }
    }

    public void actionPerformed(ActionEvent actionEvent) {
        try {
            if (actionEvent.getSource() == frameGenLink.getComponent("btnCreate"))
                createLink();
            else if (actionEvent.getSource() == frameGenLink.getComponent("rblocationCentre"))
                frameGenLink.settxtlocationOthersable(false);
            else if (actionEvent.getSource() == frameGenLink.getComponent("rblocationOthers"))
                frameGenLink.settxtlocationOthersable(true);
            else if (actionEvent.getSource() == frameGenLink.getComponent("btnadd1day"))
                frameGenLink.addDays(1);
            else if (actionEvent.getSource() == frameGenLink.getComponent("btnadd7days"))
                frameGenLink.addDays(7);
            else if (actionEvent.getSource() == frameGenLink.getComponent("btnaddxdays"))
                frameGenLink.addDays(Integer.parseInt(frameGenLink.getTextbox("txtaddxdays")));
            else if (actionEvent.getSource() == frameGenLink.getComponent("btnRecovery")) {
                frameGenLink.recoverfromHistory();

            } else
                System.out.print("Button Click Reveived" + actionEvent.getSource().toString());
        } catch (Exception e) {
            logHistory.addLog("error", "Error | " + e.toString());
            // TODO System.out.println("\n###ERROR###\n" + e.toString());
        }
    }

}
