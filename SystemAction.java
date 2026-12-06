import systemSettings.*;
import systemSettings.fmla.*;

import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

import javax.swing.JOptionPane;

class SystemAction {
    FrameLogin frameLogin;
    Source src;
    protected int expiry = 2027;

    public boolean LoginitemFilled(String username, char[] pwd) {
        if (username.length() > 0 && pwd.length > 0)
            return true;
        return false;
    }

    public boolean validLogin(String username, char[] pwd) {
        String corrpass = "37052639";
        char corpwd[] = corrpass.toCharArray();
        if (username.equals("Path") && Arrays.equals(pwd, corpwd))
            return true;
        return false;
    }

    public void showMessageDialog(String message, String title, int messageType) {
        JOptionPane.showMessageDialog(null, message, title, messageType);
    }

    public boolean GenLinkFilled(String comp) {
        if (!comp.equals(""))
            return true;
        return false;
    }

    public boolean LocationFiled(boolean centre, boolean others, String othersLocation) {
        if (centre) {
            return true;
        } else if (others && !othersLocation.equals(""))
            return true;
        return false;
    }

    public boolean checkDatelength(String date) {
        return date.length() == 12;
    }

    public boolean checkLargerDate(Long startDate, Long endDate) {
        return endDate > startDate;
    }

    public boolean checkPossibleDate(int year, int month, int day, int hour, int mins) {
        boolean pos = true;
        if (!(month <= 12 && month > 0)) {
            pos = false;
        }
        if (month == 1 || month == 3 || month == 5 || month == 7 || month == 8 || month == 10 || month == 12) {
            if (!(day <= 31 && day > 0))
                pos = false;
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            if (!(day <= 30 && day > 0))
                pos = false;
        } else if (month == 2) {
            if (year % 4 == 0) {
                if (!(day <= 29 && day > 0))
                    pos = false;
            } else {
                if (!(day <= 28 && day > 0))
                    pos = false;
            }
        }
        if (!(hour <= 23 && hour >= 0))
            pos = false;
        if (!(mins <= 59 && mins >= 0))
            pos = false;
        return pos;
    }

    // TODO Check link create > current day
    public String checkDateFormat(String startDate, String endDate) {
        String errormsg = "";
        Long startDateLong = Long.parseLong(startDate, 10),
                endDateLong = Long.parseLong(endDate, 10);
        int startyear = Integer.parseInt(startDate.substring(0, 4)),
                startmonth = Integer.parseInt(startDate.substring(4, 6)),
                startday = Integer.parseInt(startDate.substring(6, 8)),
                startHour = Integer.parseInt(startDate.substring(8, 10)),
                startMin = Integer.parseInt(startDate.substring(10, 12)),
                endyear = Integer.parseInt(endDate.substring(0, 4)),
                endmonth = Integer.parseInt(endDate.substring(4, 6)),
                endday = Integer.parseInt(endDate.substring(6, 8)),
                endHour = Integer.parseInt(endDate.substring(8, 10)),
                endMin = Integer.parseInt(endDate.substring(10, 12));

        if (startyear > expiry || endyear > expiry)
            errormsg += "目前正使用之系統為已過期之系統，請聯繫系統管理員作更新版本。";

        if (!checkLargerDate(startDateLong, endDateLong))
            errormsg += "活動開始日期必須大於活動結束日期\n";

        if (!checkPossibleDate(startyear, startmonth, startday, startHour, startMin))
            errormsg += "活動開始日期：" + startyear + " 年 " + startmonth + " 月 " + startday + " 日 " + startHour + ":"
                    + startMin + " 並非正確日期。\n";

        if (!checkPossibleDate(endyear, endmonth, endday, endHour, endMin))
            errormsg += "活動結束日期：" + endyear + " 年 " + endmonth + " 月 " + endday + " 日 " + endHour + ":"
                    + endMin + " 並非正確日期。\n";

        return errormsg;
    }

   
    public int checkDayWeek(int year, int month, int day) {

        Calendar date = new GregorianCalendar(year, (month - 1), day);
        date.set(year, (month - 1), day);
        return date.get(Calendar.DAY_OF_WEEK) - 1;
    }

    public boolean over1days(int startyear, int startmonth, int startday, int endyear, int endmonth, int endday) {
        if (startyear == endyear && startmonth == endmonth && startday == endday) {
            return false;
        }
        return true;
    }

    public boolean checkOpeningHours(int year, int month, int day, int hour, int mins) {
        int week = checkDayWeek(year, month, day);
        int time = hour * 100 + mins;
        if (week == 0 || week == 1)
            return false;
        else if (week == 2 || week == 3 || week == 4) {
            if (time >= 900 && time <= 1800)
                return true;
            return false;
        } else if (week == 5) {
            if (time >= 1200 && time <= 2100)
                return true;
            return false;
        } else if (week == 6) {
            if (time >= 900 && time <= 2100)
                return true;
            return false;
        }
        return true;
    }

    public String checkActDetailsandDate(int year, int month, int day, int hour, int mins, String txtactDetails) {
        String problem = "";
        int dayOfWeek = checkDayWeek(year, month, day);
        int actDetailsdayOfWeek = -1;
        String txtDate = day + "/" + month;
        String actDetailsdayString = txtactDetails.substring((txtactDetails.indexOf("星期") + 2),
                (txtactDetails.indexOf("星期") + 3));
        if (actDetailsdayString.equals("日"))
            actDetailsdayOfWeek = 0;
        else if (actDetailsdayString.equals("一"))
            actDetailsdayOfWeek = 1;
        else if (actDetailsdayString.equals("二"))
            actDetailsdayOfWeek = 2;
        else if (actDetailsdayString.equals("三"))
            actDetailsdayOfWeek = 3;
        else if (actDetailsdayString.equals("四"))
            actDetailsdayOfWeek = 4;
        else if (actDetailsdayString.equals("五"))
            actDetailsdayOfWeek = 5;
        else if (actDetailsdayString.equals("六"))
            actDetailsdayOfWeek = 6;

        if (dayOfWeek != actDetailsdayOfWeek)
            problem += "建立之星期與活動詳情所表示之星期不符\n";

        if (txtactDetails.indexOf(txtDate) == -1) {
            problem += "建立之日期未在活動詳情中顯示。\n";
        }
        return problem;

    }

    public boolean checkLocationMatch(String txtactDetails, String location) {
        String actDetailslocation = txtactDetails.substring((txtactDetails.indexOf("地點：") + 3),
                (txtactDetails.indexOf("對象") - 1));
        return actDetailslocation.equals(location);

    }

    public String checkReasonableDateFormat(String startDate, String endDate, String txtactDetails, String location) {
        String reminder = "";
        int startyear = Integer.parseInt(startDate.substring(0, 4)),
                startmonth = Integer.parseInt(startDate.substring(4, 6)),
                startday = Integer.parseInt(startDate.substring(6, 8)),
                startHour = Integer.parseInt(startDate.substring(8, 10)),
                startMin = Integer.parseInt(startDate.substring(10, 12)),
                endyear = Integer.parseInt(endDate.substring(0, 4)),
                endmonth = Integer.parseInt(endDate.substring(4, 6)),
                endday = Integer.parseInt(endDate.substring(6, 8)),
                endHour = Integer.parseInt(endDate.substring(8, 10)),
                endMin = Integer.parseInt(endDate.substring(10, 12));

        if (over1days(startyear, startmonth, startday, endyear, endmonth, endday))
            reminder += "活動持續時間超過一天。\n";

        if (!checkOpeningHours(startyear, startmonth, startday, startHour, startMin))
            reminder += "活動開始時間並非中心開放時間內。\n";

        if (!checkOpeningHours(endyear, endmonth, endday, endHour, endMin))
            reminder += "活動結束時間並非中心開放時間內。\n";

        if (checkActDetailsandDate(startyear, startmonth, startday, startHour, startMin, txtactDetails) != "")
            reminder += checkActDetailsandDate(startyear, startmonth, startday, startHour, startMin, txtactDetails);

        if (!checkLocationMatch(txtactDetails, location))
            reminder += "活動地點與活動詳情所示之地點不一致。[\ntxt = "+  "]" ;
        return reminder;
    }

    public String linkGenartion(String actName, String startDate, String endDate, String actDetails, String location) {
        String txtLocation;
        if (location.equals("本中心"))
            txtLocation = "救世軍天希中心 - 香港新界荃灣西樓角路1-17號新領域廣場512-513室";
        else
            txtLocation = location;
        String link = "";
        link += "https://calendar.google.com/calendar/render?action=TEMPLATE&text=";
        link += actName + "&ctz=Hong%20Kong&dates=";
        link += startDate.substring(0, 8) + "T" + startDate.substring(8) + "00/";
        link += endDate.substring(0, 8) + "T" + endDate.substring(8) + "00&details=";
        link += actDetails + "&location=" + txtLocation;
        setClipboard(link);
        return link;
    }

    public void setClipboard(String clipString) {
        Clipboard clip = Toolkit.getDefaultToolkit().getSystemClipboard();
        StringSelection strse1 = new StringSelection(clipString);
        clip.setContents(strse1, strse1);
    }
}
