
import model.LunchMenu;
import Game.WorldCupManager;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        List<LunchMenu> menuList = new ArrayList<>();

        menuList.add(new LunchMenu("1", "images/1.jpg"));
        menuList.add(new LunchMenu("2", "images/2.jpg"));
        menuList.add(new LunchMenu("3", "images/3.jpg"));
        menuList.add(new LunchMenu("4", "images/4.jpg"));
        menuList.add(new LunchMenu("5", "images/5.jpg"));
        menuList.add(new LunchMenu("6", "images/6.jpg"));
        menuList.add(new LunchMenu("7", "images/7.jpg"));
        menuList.add(new LunchMenu("8", "images/8.jpg"));
        menuList.add(new LunchMenu("9", "images/9.jpg"));
        menuList.add(new LunchMenu("10", "images/10.jpg"));
        menuList.add(new LunchMenu("11", "images/11.jpg"));
        menuList.add(new LunchMenu("12", "images/12.jpg"));
        menuList.add(new LunchMenu("13", "images/13.jpg"));
        menuList.add(new LunchMenu("14", "images/14.jpg"));
        menuList.add(new LunchMenu("15", "images/15.jpg"));
        menuList.add(new LunchMenu("16", "images/16.jpg"));
        menuList.add(new LunchMenu("17", "images/17.jpg"));
        menuList.add(new LunchMenu("18", "images/18.jpg"));
        menuList.add(new LunchMenu("19", "images/19.jpg"));
        menuList.add(new LunchMenu("20", "images/20.jpg"));
        menuList.add(new LunchMenu("21", "images/21.jpg"));
        menuList.add(new LunchMenu("22", "images/22.jpg"));
        menuList.add(new LunchMenu("23", "images/23.jpg"));
        menuList.add(new LunchMenu("24", "images/24.jpg"));
        menuList.add(new LunchMenu("25", "images/25.jpg"));
        menuList.add(new LunchMenu("26", "images/26.jpg"));
        menuList.add(new LunchMenu("27", "images/27.jpg"));
        menuList.add(new LunchMenu("28", "images/28.jpg"));
        menuList.add(new LunchMenu("29", "images/29.jpg"));
        menuList.add(new LunchMenu("30", "images/30.jpg"));
        menuList.add(new LunchMenu("31", "images/31.jpg"));
        menuList.add(new LunchMenu("32", "images/32.jpg"));
        menuList.add(new LunchMenu("33", "images/33.jpg"));
        menuList.add(new LunchMenu("34", "images/34.jpg"));
        menuList.add(new LunchMenu("35", "images/35.jpg"));
        menuList.add(new LunchMenu("36", "images/36.jpg"));
        menuList.add(new LunchMenu("37", "images/37.jpg"));
        menuList.add(new LunchMenu("38", "images/38.jpg"));
        menuList.add(new LunchMenu("39", "images/39.jpg"));
        menuList.add(new LunchMenu("40", "images/40.jpg"));
        menuList.add(new LunchMenu("41", "images/41.jpg"));
        menuList.add(new LunchMenu("42", "images/42.jpg"));
        menuList.add(new LunchMenu("43", "images/43.jpg"));
        menuList.add(new LunchMenu("44", "images/44.jpg"));
        menuList.add(new LunchMenu("45", "images/45.jpg"));
        menuList.add(new LunchMenu("46", "images/46.jpg"));
        menuList.add(new LunchMenu("47", "images/47.jpg"));
        menuList.add(new LunchMenu("48", "images/48.jpg"));
        menuList.add(new LunchMenu("49", "images/49.jpg"));
        menuList.add(new LunchMenu("50", "images/50.jpg"));
        menuList.add(new LunchMenu("51", "images/51.jpg"));
        menuList.add(new LunchMenu("52", "images/52.jpg"));
        menuList.add(new LunchMenu("53", "images/53.jpg"));
        menuList.add(new LunchMenu("54", "images/54.jpg"));
        menuList.add(new LunchMenu("55", "images/55.jpg"));
        menuList.add(new LunchMenu("56", "images/56.jpg"));
        menuList.add(new LunchMenu("57", "images/57.jpg"));
        menuList.add(new LunchMenu("58", "images/58.jpg"));
        menuList.add(new LunchMenu("59", "images/59.jpg"));
        menuList.add(new LunchMenu("60", "images/60.jpg"));
        menuList.add(new LunchMenu("61", "images/61.jpg"));
        menuList.add(new LunchMenu("62", "images/62.jpg"));
        menuList.add(new LunchMenu("63", "images/63.jpg"));
        menuList.add(new LunchMenu("64", "images/64.jpg"));

        System.out.println("등록된 메뉴 개수: " + menuList.size());

        WorldCupManager manager = new WorldCupManager(menuList);

        System.out.println("급식 메뉴 월드컵 준비 완료!");
        System.out.println("현재 라운드: " + manager.getRoundName());
    }
}
