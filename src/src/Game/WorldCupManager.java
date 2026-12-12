package Game;

import model.LunchMenu;
import java.util.*;

public class WorldCupManager {

    private ArrayList<LunchMenu> originalMenus;
    private ArrayList<LunchMenu> menus;
    private ArrayList<LunchMenu> winners;
    private int matchIndex;
    private boolean finished;
    private LunchMenu winner;

    public WorldCupManager(List<LunchMenu>menus){
        if(menus == null || menus.size() != 64){
            throw new IllegalArgumentException("급식 메뉴는 64개 입니다.");
        }
        this.originalMenus = new ArrayList<>(menus);
        this.winners = new ArrayList<>();

        start();
    }

    public void start() {
        menus = new ArrayList<>(originalMenus);
        Collections.shuffle(menus);

        winners.clear();
        matchIndex = 0;
        finished = false;
        winner = null;
    }

    public List<LunchMenu> getCurrentMenus(){
        if(finished){
            return Collections.emptyList();
        }
        int firstIndex = matchIndex*2;
        ArrayList<LunchMenu> current = new ArrayList<>();
        current.add(menus.get(firstIndex));
        current.add(menus.get(firstIndex+1));

        return current;
    }

    public void selectMenu(int index){
        if(finished){
            throw new IllegalArgumentException("이미 월드컵이 끝났습니다.");
        }
        if(index !=0 && index !=1){
            throw new IllegalArgumentException("선택 번호는 0 또는 1이어야 합니다.");
        }

        LunchMenu selected = getCurrentMenus().get(index);
        winners.add(selected);
        matchIndex++;

        if(matchIndex == menus.size()/2){
            if(winners.size() ==1){
                winner = winners.get(0);
                finished=true;
            }else {
                menus = new ArrayList<>(winners);

                winners.clear();
                matchIndex = 0;
            }

        }
    }

    public boolean isFinished(){
        return finished;
    }
    public LunchMenu getWinner(){
        return winner;
    }
    public String getRoundName(){
        return menus.size()+"강";
    }
    public int getCurrnetMatchNumber(){
        return matchIndex+1;
    }
    public int getTotalMatchesInRound(){
        return menus.size()/2;
    }
}
