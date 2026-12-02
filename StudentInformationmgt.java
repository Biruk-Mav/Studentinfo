package StudentInformationmgt;

import static java.lang.Object.*;

class Students {
    //field
    String name;
    double CGPA;
    int age;
    String dept;

    // Class method for property
    public String setName() {
        return name;
    }

    //class constructor
    public Students(String name, double CGPA, int age, String dept) {
        //referencing for caller
        this.name = name;
        this.CGPA = CGPA;
        this.age = age;
        this.dept = dept;
    }

    // Class method for
    public String dispStudInfo() {
        return ("My name is " + this.name + " ,22with CGPA of " + this.CGPA + " and I am " + this.age + " years old and " + "from the department of " + this.dept);
    }
}
    //main method class
    class StudentInformationmgt{
        public static void main(String[] args) {
            //object instantiation
            Students Stud= new Students("A",3.98,28,"Cs");
            //Calling the constructor
            System.out.println(Stud.dispStudInfo());
        }
    }
