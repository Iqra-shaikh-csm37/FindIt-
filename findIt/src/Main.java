package system;
import java.util.Scanner;

 public class Main {
     public static void main(String[] args) {

         Scanner sc = new Scanner(System.in);
         ItemManager manager = new ItemManager();
         Admin admin = new Admin(1,"Admin");

             int Choice;

              do{
                  System.out.println("=========================================");
                  System.out.println("    WELCOME TO FINDIT SYSTEM    ");
                  System.out.println("Smart Lost and Found Recovery System");
                  System.out.println("========================================");
                  System.out.println("\n1.Add Lost / Found Item");
                  System.out.println("2.Display All Items");
                  System.out.println("3.Search Item by ID");
                  System.out.println("4.Search Item by Name");
                  System.out.println("5.Search Item by Category");
                  System.out.println("6.Update Item");
                  System.out.println("7.Delete Item");
                  System.out.println("8.Submit Claim");
                  System.out.println("9.Display All Claims");
                  System.out.println("10.Approve Claim");
                  System.out.println("11.Reject Claim");
                  System.out.println("0.Exit");



                  System.out.println("Enter your Choice");
                       Choice = Integer.parseInt(sc.nextLine());

                           switch(Choice) {
                               case 1:

                  System.out.println("Select Item Type: ");
                  System.out.println("1. Lost Item");
                  System.out.println("2. Found Item");

                  int itemType = Integer.parseInt(sc.nextLine());

                  System.out.println("Enter Item ID: ");
                  int itemID = Integer.parseInt(sc.nextLine());

                  System.out.println("Enter Item Name: ");
                  String itemName = sc.nextLine();

                  System.out.println("Enter Category: ");
                  String category = sc.nextLine();

                  System.out.println("Enter Description: ");
                  String description = sc.nextLine();

                  System.out.println("Enter Location: ");
                  String location = sc.nextLine();

                  Item item;

                  if(itemType == 1) {
                      System.out.println("Enter Lost Date: ");
                      String lostDate = sc.nextLine();

                      LostItem lostitem = new LostItem(itemID, itemName, category, description, location, lostDate);


                      item = lostitem;
                  } else if(itemType == 2) {
                      System.out.println("Enter Found Date: ");
                      String foundDate = sc.nextLine();

                      FoundItem founditem = new FoundItem(itemID, itemName, category, description, location, foundDate );


                      item = founditem;
                  } else {
                      System.out.println(" Invalid Item Type! ");
                                                         break;
                  }

                  manager.addItem(item);
                                                         break;


                               case 2:
                       manager.displayAllItems();
                                             break;

                               case 3:
                  System.out.println("Enter Item ID: ");
                      int searchId = Integer.parseInt(sc.next());

                      Item result = manager.searchItembyId(searchId);

                      if(result!=null) {
                          result.displayItem();
                      }  else{
                  System.out.println("Item Not Found");
                      }
                                                 break;

                               case 4:
                  System.out.println("Enter Item Name: ");
                        String searchname = sc.nextLine();

                  Item Found = manager.searchItembyName(searchname);
                      if(Found!=null) {
                          Found.displayItem();
                      }   else{
                    System.out.println("Item Not Found");
                      }
                                                 break;
                               case 5:
                  System.out.println("Enter Category: ");
                       String searchcategory = sc.nextLine();
                       manager.searchItembyCategory(searchcategory);
                                                  break;
                               case 6:
                  System.out.println("Enter ItemName: ");
                       String updateName = sc.nextLine();

                  System.out.println("Enter New Description: ");
                       String newDescription = sc.nextLine();

                  manager.updateItem(updateName,newDescription);
                                                    break;

                               case 7:
                  System.out.println("Enter ItemName: ");
                        String deleteName = sc.nextLine();

                  manager.deleteItem(deleteName);
                                                    break;

                               case 8:
                  System.out.println("Enter Claim ID: ");
                    int claimId = sc.nextInt();
                       sc.nextLine();

                  System.out.println("Enter Claimant Name: ");
                      String claimantName  = sc.nextLine();

                   System.out.println("Enter Item ID: ");
                      int itemId = sc.nextInt();
                      sc.nextLine();

                   Claim claim = new Claim(claimId,claimantName,itemId);
                   manager.addClaim(claim);
                                                    break;

                               case 9:
                              manager.displayAllClaims();
                                                    break;

                               case 10:
                   System.out.println("Enter Claim ID to approve: ");
                       int approveId = sc.nextInt();
                       sc.nextLine();

                     Claim approveClaim = manager.findClaimbyID(approveId);

                       if(approveClaim!=null) {
                           admin.approveClaim(approveClaim);
                           manager.saveClaims();
                       } else {
                   System.out.println("Claim Not Found");
                       }
                                                       break;

                               case 11:
                   System.out.println("Enter Claim ID to reject: ");
                      int  rejectId = sc.nextInt();
                      sc.nextLine();

                     Claim rejectclaim = manager.findClaimbyID(rejectId);

                       if(rejectclaim!=null) {
                           admin.rejectClaim(rejectclaim);
                           manager.saveClaims();
                       } else {
                   System.out.println("Claim Not Found");
                       }
                                                         break;


                               case 0:
                  System.out.println(" Thank you for using our application! ");
                                                    break;

                               default:
                  System.out.println("Invalid Choice");
                              }
                     } while (Choice != 0);

                       sc.close();
              }
     }