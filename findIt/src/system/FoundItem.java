package system;

public class FoundItem extemds Item{

    private String dateFound;
    private String status;

    public FoundItem(int itemId, String itemName, String category,
                     String description, String location, String dateFound){

        super(itemId, itemName, category, description, location);
        this.dateFound = dateFound;
        this.status = "Found";
    }
    public void displayFoundItem(){

        displayItem();

        System.out.println("Date Found: " + dateFound);
        System.out.println("Status: " + status);
    }
    public String getDateFound() {
        return dateFound;
    }
    @override
    public void displayItem(){
        super.displayItem();
        System.out.println("Date Found: " + dateFound);
    }
}