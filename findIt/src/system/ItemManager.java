package system;

import java.util.ArrayList;
import java.io.*;

public class ItemManager {

    private ArrayList<Item> items = new ArrayList<>();
    private ArrayList<Claim> claims = new ArrayList<>();

public ItemManager() {
      loadItems();
      loadClaims();
}

public void addItem(Item item) {
    items.add(item);
    System.out.println("Item Added successfully");
    saveItem();
}


public void addClaim(Claim  claim) {
    claims.add(claim);
    System.out.println("Claim added successfully");
    saveClaims();
}

public void saveClaims() {
    try {
        BufferedWriter writer = new BufferedWriter(
                new
                        FileWriter("claims.txt"));

        for (Claim claim : claims) {
            writer.write(
                    claim.claimId + "|" +
                            claim.claimantName +
                            "|" +
                            claim.itemId + "|" +
                            claim.status
            );
            writer.newLine();
        }
        writer.close();
        System.out.println("Claims saved successfully");
    } catch (IOException e) {
        System.out.println("Error while saving claims");
    }
}

public void loadClaims() {
    try {
        BufferedReader reader = new BufferedReader(
                new
                        FileReader("claims.txt"));

        String Line;
        Line = reader.readLine();

        while (Line != null) {
            String[] data = Line.split("\\|", -1);
            if (data.length == 4) {
                int claimId = Integer.parseInt(data[0]);
                String claimantName = data[1];
                int itemId = Integer.parseInt(data[2]);

                Claim claim = new Claim(claimId, claimantName, itemId);

                claim.updateStatus(data[3]);

                claims.add(claim);
            }
            Line = reader.readLine();
        }
        reader.close();
     } catch (FileNotFoundException e) {
        System.out.println("No claims found");
    } catch (IOException e) {
        System.out.println("Error while reading claims");
    }
}


public Claim findClaimbyID(int claimid) {
       for (Claim claim : claims) {
           if (claim.claimId == claimid) {
               return claim;
           }
       }
       return null;
}


public void saveItem() {
    try{
        BufferedWriter writer = new BufferedWriter(new FileWriter("items.txt"));

              for (Item item : items) {

                  if (item instanceof  LostItem)
                  {
                      LostItem lost = (LostItem) item;

                      writer.write("Lost |" + +
                              item.getItemId() +
                              "|" +
                              item.getItemName() +
                              "|" +
                              item.getCategory() +
                              "|" +
                              item.getDescription() +
                              "|" +
                              item.getLocation() +
                              "|" +
                              lost.getDateLost());
                  }  else if (item instanceof FoundItem) {
                      FoundItem found = (FoundItem) item;

                      writer.write("Found |" +
                              item.getItemName() +
                              "|" +
                              item.getCategory() +
                              "|" +
                              item.getDescription() +
                              "|" +
                              item.getLocation() +
                              "|" +
                              found.getDateFound());
                  }
                  writer.newLine();
              }
                  writer.close();
        System.out.println("Items have been saved successfully");

    } catch (IOException e) {
        System.out.println("Error Saving Items");
    }
}

public void loadItems() {
    try {
        BufferedReader reader = new BufferedReader(new FileReader("item.txt"));
           String Line;
           while ((Line = reader.readLine()) != null) {

           String[] data = Line.split("\\|", -1);

           if (data.length == 7) {
               int id = Integer.parseInt(data[1].trim());
               String name = data[2].trim();
               String category = data[3].trim();
               String description = data[4].trim();
               String location = data[5].trim();
               String date = data[6].trim();

           if (data[0].trim().equals("Lost")) {
               items.add(new LostItem(id, name, category, description, location, date));
           }  else if (data[0].trim().equals("Found")) {
               items.add(new FoundItem(id, name, category, description, location, date));
                          }
                    }
              }
                reader.close();
           }  catch (FileNotFoundException e) {
        System.out.println("No items found");

           }  catch(IOException | NumberFormatException e) {
        System.out.println("Error while Loading Items");
    }
}



public void displayAllClaims() {
    for (Claim claim : claims) {
        claim.displayClaim();
        System.out.println("Claim ID: " + claim.claimId);
        System.out.println("Claimant Name: " + claim.claimantName);
        System.out.println("Item ID: " + claim.itemId);
        System.out.println("Status: " + claim.status);
        System.out.println("-----------------");
    }
}

    public void displayAllItems() {
        for (Item item : items) {
            item.displayItem();

            System.out.println("----------------");
        }
    }

    public Item searchItembyId(int id) {
         for (Item item : items) {

             if(item.getItemId() == id) {
                 return item;
             }
         }
         return null;
    }
    public Item searchItembyName(String itemName)
        {
            for (Item item : items) {
                if(item.getItemName().equalsIgnoreCase(itemName)){
                    return item;
                }
            }
            return null;
        }

    public void searchItembyCategory(String category) {

       boolean found = false;

       for (Item item : items) {
           if
           (item.getCategory().equalsIgnoreCase(category)) {

                 item.displayItem();
                 found = true;
           }
       }
       if(!found) {
           System.out.println("No such Item found in this category");
       }
    }

    public boolean updateItem(String itemName, String newDescription) {
            for(Item item :  items) {
                if(item.getItemName().equalsIgnoreCase(itemName)) {
                    item.setDescription(newDescription);
                    saveItem();
                System.out.println("Item updated successfully");
                       return true;
                }
            }
            System.out.println("Item Not Found");
            return false;
    }

    public boolean deleteItem(String itemName) {
           for(Item item :  items) {
               if(item.getItemName().equalsIgnoreCase(itemName)) {

                   items.remove(item);
                   System.out.println("Item deleted successfully");
                   saveItem();
                        return true;
               }
           }
           System.out.println("Item Not Found");
               return false;
    }

}