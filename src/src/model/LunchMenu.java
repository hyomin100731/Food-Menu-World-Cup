package model;

public class LunchMenu {
    private String name;
    private String imagePath;

    public LunchMenu(String name,String imagePath){
        this.name=name;
        this.imagePath=imagePath;
    }

    public String getName(){
        return name;
    }
    public String getImagePath(){
        return imagePath;
    }
}
