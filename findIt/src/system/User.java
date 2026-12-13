package system;

public class User{

      int userId;
      String name;
      String email;
      String password;

      public User(int userId, String name, String email, String password) {
          this.userId =  userId;
          this.name = name;
          this.email = email;
          this.password = password;
      }

      public void displayUser( ) {
            System.out.println("User Id: " + userId);;
            System.out.println("Name: " + name);
            System.out.println("Email: " + email);
      }
}