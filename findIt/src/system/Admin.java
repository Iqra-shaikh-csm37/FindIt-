package system;

public class Admin {
    int adminId;
    String adminName;

    public  Admin (int adminId, String adminName) {
        this.adminId = adminId;
        this.adminName = adminName;
    }

    public void approveClaim(Claim claim){
        claim.updateStatus("Approved");
        System.out.println("Claim approved by admin");
    }

    public void rejectClaim(Claim claim) {
        claim.updateStatus("Rejected");
        System.out.println("Claim rejected by admin");
        }
}
