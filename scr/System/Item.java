package system;

public class Item {
    private int itemId;
    private String itemName;
    private String category;
    private String description;
    private String location;
    private String LosttDate;
    private String FoundDate;

    public Item(int itemId, String itemName, String category, String description,
                String location) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.category = category;
        this.description = description;
        this.location = location;
    }
    public int getItemId() {
        return itemId;
    }
    public String getItemName() {
        return itemName;
    }
    public String getCategory() {
        return category;
    }
    public String getDescription() {
        return description;
    }
    public String getLocation() {
        return location;
    }
    public String getLosttDate() {
        return LosttDate;
    }
    public void setLosttDate(String LosttDate) {
        this.LosttDate = LosttDate;
    }
    public String getFoundDate() {
        return FoundDate;
    }
    public void setFoundDate(String FoundDate) {
        this.FoundDate = FoundDate;
    }
    public void setItemName(String itemName) {
        this.itemName = itemName;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public void setLostDate(String LosttDate) {
        this.LosttDate = LosttDate;
    }
    public void setFoundDate() {
        this.FoundDate = LosttDate;
    }

    public void  setItemName(String itemName) {
        this.itemName = itemName;
    }
    publuc void setcator(String category) {
        this.category = category;
    }
    public void setDescription(String descrition){
        this.description = descrition;
    }
    public void setLocation(String location){
        this.location = location;
    }

    public void displayItem(){
        System.out.println("Item ID: " + itemId);
        System.out.println("Item Name: " + itemName);
        System.out.println("Category: " + category);
        System.out.println("Description: " + description);
        System.out.println("Location: " + location);
    }
}