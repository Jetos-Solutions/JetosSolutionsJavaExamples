public class StudentsExample {
    // create a Student class

    String name;
    int rollNo;
    String section;
 
    // initialize attributes
    StudentsExample(String name, int rollNo, String section){
       this.name= name;
       this.rollNo = rollNo;
       this.section = section;
    }
    // print details	  
    public void printDetails() {
       System.out.print("Student Details: ");
       System.out.println(this.name+ ", " + this.rollNo + ", " + section);
    }
 
    public static void main(String[] args) {
       // create student objects  
       Students student1 = new Students("Robert", 1, "IX Blue");
       Students student2 = new Students("Adam", 2, "IX Red");
       Students student3 = new Students("Julie", 3, "IX Blue");
 
       // print student details
       student1.printDetails();
       student2.printDetails();
       student3.printDetails();
    }
}

