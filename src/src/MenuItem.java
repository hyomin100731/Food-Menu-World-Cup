import javax.swing.ImageIcon;

public class MenuItem {
    private final String name;
    private final String imagePath;
    private ImageIcon icon;
    private int winCount; // 우승 횟수
    private int pickCount; // 대결에서 선택된 횟수

    public MenuItem(String name, String imagePath) {
        this.name = name;
        this.imagePath = imagePath;
        this.winCount = 0;
        this.pickCount = 0;
    }

    public String getName() {
        return name;
    }

    public String getImagePath() {
        return imagePath;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public void setIcon(ImageIcon icon) {
        this.icon = icon;
    }

    public int getWinCount() {
        return winCount;
    }

    public void incrementWinCount() {
        this.winCount++;
    }

    public int getPickCount() {
        return pickCount;
    }

    public void incrementPickCount() {
        this.pickCount++;
    }
}