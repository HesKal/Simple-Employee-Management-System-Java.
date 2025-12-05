import java.util.*;

public class Main {
  public static void main(String[] args) {
    //Creating Arrays
    String[] ID = new String[3];
    String[] Name = new String[3];
    Double[] commissions = new Double[3];
    Scanner scanner = new Scanner(System.in);
    int num;
    int i = 0; 
    
//Creating a loop 
    do{
    System.out.println("\nChoose an option: \n1. Add new employee \n2. Search for employee \n3. Exit");
      System.out.print("Enter your choice: ");
      num = scanner.nextInt();

      switch(num){
        case 1:
          //Adding New Employees
          if (i < ID.length) {
              System.out.print("Enter employee ID: ");
              ID[i] = scanner.next();

              System.out.print("Enter employee name: ");
              scanner.nextLine();// allowing the next scanner.nextLine() to read the next line of input correctly.
              Name[i] = scanner.nextLine(); 

              System.out.print("Enter employee commission: ");
              commissions[i] = scanner.nextDouble();

              System.out.println("Employee details added successfully!");
              i++;
          }
          else{
            System.out.println("Employee list is full.");}
          break;
        case 2:
        // Searching for Employees:
        System.out.print("Enter employee ID to search: ");
        String searchID = scanner.next();
        boolean found = false;
        for (int j = 0; j < ID.length; j++) {
            if (searchID.equals(ID[j])) {
                System.out.println("Employee found:");
                System.out.println("Name: " + Name[j]);
                System.out.println("Commission: AED" + commissions[j]);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Error: Employee not found.");
        }
        break;
        case 3:
          //Exiting the program
          System.out.println("Exiting program...");
          break;
        default:
          //Invalid choice
          System.out.println("Invalid choice. Please try again.");
          break;
          
          }
      
      
    }while(num != 3);



      
  }


}