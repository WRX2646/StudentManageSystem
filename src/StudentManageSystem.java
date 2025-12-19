import java.util.Scanner;
import java.util.ArrayList;

public class StudentManageSystem {
    static String choice;    //use choice to switch in the 3 modes(register,login and quit
    static String confirm;    //to confirm whether the users registered correctly

    public static void guide(){
        System.out.println("enter r to register an new account");
        System.out.println("press l to login");
        System.out.println("press q to quit");
    }// this method is used to guide the users how to control the system

    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        ArrayList<StudentAccount> students = new ArrayList<>();
        boolean execute = true;    //to determine whether to quit it or not
        guide();
        choice = in.nextLine();      //to begin
        while (execute) {
            if (choice.equals("r")) {          //register
                System.out.println("please enter your name");
                String name = in.nextLine();
                System.out.println("please enter your password");
                String password = in.nextLine();
                System.out.println("please enter your major");
                String major = in.nextLine();
                System.out.println("please enter your email address");
                String email = in.nextLine();
                boolean nameExist = StudentAccount.checkName(students,name);
                if (!nameExist){               //avoid the same name
                    StudentAccount s = new StudentAccount(name, password, major, email);
                    students.add(s);
                    System.out.println("register successfully!");
                    System.out.println("please check your personal information:");
                    s.printInformation();
                    System.out.println("press n to register again,press any other key to continue");
                    confirm = in.nextLine();
                    if (confirm.equals("n")){
                        confirm = null;
                        students.remove(students.size()-1);
                        continue;
                    }
                }
                else {
                    System.out.println("Duplicate names! please try another name to avoid conflict");
                    System.out.println("register failed!");
                }
                guide();
                choice = in.nextLine();            //to continue the while loop
            }


            else if (choice.equals("l")) {
                if (students.isEmpty()){         //to avoid someone want to login before the first account is created
                    System.out.println("NO USER registered yet!Register first!!");
                    System.out.println("press r");
                    choice = in.nextLine();
                }
                boolean check = true;
                while (check){
                    System.out.println("please enter your name");
                    String inputName = in.nextLine();
                    System.out.println("please enter your password");
                    String inputPassword = in.nextLine();
                    for (StudentAccount s : students) {
                        if (s.getName().equals(inputName) && s.getPassword().equals(inputPassword)) {
                            System.out.println("Login successfully!");
                            s.printInformation();
                            check = false;
                            guide();
                            choice = in.nextLine();
                            break;
                        }
                        else {
                            System.out.println("invalid password or non existent student");
                            guide();
                            choice = in.nextLine();
                        }
                    }       //this part is used to judge whether the users enter their name and password correctly
                }
            }
            else if (choice.equals("q")){
                System.out.println("goodbye");
                execute = false;     //quit
            }
            else {
                System.out.println("please enter valid content");
                choice = in.nextLine();    //to avoid someone enters nonsense keys
            }
        }
    }
}
class StudentAccount{
    private String name;
    private String password;
    private String major;
    private String email;
    public StudentAccount(String name, String password, String major, String email){
        this.name = name;
        this.password = password;
        this.major = major;
        this.email = email;
    }
    public String getName(){
        return name;
    }
    public String getPassword(){
        return password;
    }   //read the private variables from the class
    public void printInformation(){
        System.out.println("name:"+name);
        System.out.println("major:"+major);
        System.out.println("email:"+email);
    }
    public static boolean checkName(ArrayList<StudentAccount> students,String name){
        for (StudentAccount s :students){
            if (s.getName().equals(name)){
                return true;         //the method is aimed to check whether there are duplicate names
            }                        //it is called in the "login" part
        }
        return false;
    }
}
