package system;

public class LostItem extends Item{

    private String dateLost;
    private String status;

    public LostItem(int itemId, String itemName, String category,
                    String description, String location, String dateLost){
        suoer(itemId, itemName, category, description,location);

        this.dateLost = dateLost;
        this.status = "Lost";
    }
    public void displayLostItem(){
        displayItem();
        System.out.println("Date Lost: " + dateLost);
        System.out.println("Status: " + status);
    }
    public String getDateLost(){
        return dateLost;
    }
    @override
    public void displayItem(){
        System.out.println("Date Lost: " + dateLost);
    }
}