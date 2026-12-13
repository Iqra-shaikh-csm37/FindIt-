package system;

public class Claim{

    int claimId;
    String claimantName;
    int itemId;
    String status;

    public Claim(int claimId, String claimantName, int itemId ){
        this.claimId = claimId;
        this.claimName = claimantName;
        this.itemId = itemId;
        this.status = "pending";
    }
    public void displayClaim(){
        System.out.println("Claim ID: " + claimId);
        System.out.println("Claim Name: " + claimantName);
        System.out.println("Item ID: " + itemId);
        System.out.println("Status: " + status);
    }
    public void updateStatus(String newStatus){
        this.status = newStatus;
        System.out.println("Claim status updated successfully");
    }
}