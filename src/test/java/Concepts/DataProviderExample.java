package Concepts;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderExample {

    public static void main(String[] args){
        // 2D arrays
        String[][] letters = {  {"a","b"},
                                {"c","d"},
                                {"e","f"}};

        System.out.println(letters[1][0]); // c

        System.out.println(letters[2][1]); // f

        System.out.println(letters.length); // 3

        System.out.println(letters[0].length); // 2
    }
    // We want to store first and last name of 3 people in the 2D array
    @DataProvider(name = "fullnames")
    public Object[][] getFullNames(){
        Object[][] fullNames = new Object[][]{
                {"John","Doe"},
                {"Dave","White"},
                {"Jane","Doe"}
        };
        return fullNames;

    }
    // I am going to print all 3 peoples' first and last name.
    // Everything in java is Object except primitives.
    // Java converts object to primitive automatically.
    @Test (dataProvider = "fullnames")
    public void printNames(String firstName, String lastName){
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " +  lastName);

    }

    // We are going to have 4 students' information
    // For students, we are going to store in order
    // 1. FirstName 2. LastName, 3. Age, 4. Street Address 5. Grade
    @DataProvider(name = "studentInformation")
    public Object[][] getStudentInformation(){
        Object[][] fullNames = new Object[][]{
                {"John","Doe",24,"123 Plum Grove",3.64},
                {"Dave","White",29,"213 Pirates Cove",2.8},
                {"Jane","Doe",22,"333 Buttita Dr",3.25},
                {"Jamie","Test",22,"333 Buttita Dr",3.25}
        };
        return fullNames;
    }

    @Test(dataProvider = "studentInformation")
    public void testStudentInfo(String firstName, String lastName,int age,String streetAddress,double gpa){
        System.out.println("FullName: " + firstName + " " + lastName);
        System.out.println("Age: " + age);
        System.out.println("Street Address: " + streetAddress);
        System.out.println("GPA: " + gpa);


    }
















}
