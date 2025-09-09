public class Students {
   // Declaring attributes
   String name;
   int rollNo;
   String section;

   // initialize attributes
   Students(String name, int rollNo, String section) {
    this.name = name;
    this.rollNo = rollNo;
    this.section = section;
   }
   // print details
   public void printDetails() {
    System.out.println("Name: " + name);
    System.out.println("Roll No: " + rollNo);
    System.out.println("Section: " + section);
   }
    
}