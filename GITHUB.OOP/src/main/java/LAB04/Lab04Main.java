/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LAB04;

public class Lab04Main {
    public static void main(String[] args) {
       
        StaffMember.showSystemName(); 
        UniversityPolicy.showPolicyHeader();
        System.out.println();

        
        Lecturer lec1 = new Lecturer("Dr. Kamal Perera", "LEC-001", "IT", 3, 50000.0);
        Lecturer lec2 = new Lecturer("Prof. Nimmi Silva", "LEC-002", "Science", 2, 60000.0);
        LabAssistant assistant1 = new LabAssistant("Saman Kumara", "LAB-055", "Engineering", 40, 1500.0);

       
        lec1.changeDepartment("Computing");

        
        lec1.displayLecturerDetails();
        System.out.println("Monthly Pay: " + lec1.calculateMonthlyPayment());
        lec1.showCommonNotice();
        System.out.println();

        lec2.displayLecturerDetails();
        System.out.println("Monthly Pay: " + lec2.calculateMonthlyPayment());
        lec2.showCommonNotice();
        System.out.println();

        assistant1.displayLabAssistantDetails();
        System.out.println("Monthly Pay: " + assistant1.calculateMonthlyPayment());
        assistant1.showCommonNotice();
        System.out.println();

        double total = lec1.calculateMonthlyPayment() + lec2.calculateMonthlyPayment() + assistant1.calculateMonthlyPayment();
        System.out.println("Total Monthly Expenditure: " + total);
        System.out.println("Total Staff Records in System: " + StaffMember.getStaffCount());
    }
}
