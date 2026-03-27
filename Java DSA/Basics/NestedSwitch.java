import java.util.Scanner;
public class NestedSwitch {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the fruit's Name: ");
        String str = in.next();
        int input = in.nextInt();
        switch(str){
            case "Mango" :
                System.out.println("It is Yellow in colour and Sweet.");
                switch(input){
                    case 10:
                        System.out.println("Awesome!");
                        break;
                    case 9:
                        System.out.println("Excellent");
                        break;
                    case 8:
                        System.out.println("Very Good");
                        break;
                    case 7:
                        System.out.println("Good");
                        break;
                    case 6:
                        System.out.println("Average");
                        break;
                    case 5:
                        System.out.println("Not Bad");
                        break;
                    default:
                        System.out.println("Bad");

                }
            break;
            case "Apple" :
                System.out.println("It is Red in Colour and Good for Health ");
                switch(input){
                    case 10:
                        System.out.println("Awesome!");
                        break;
                    case 9:
                        System.out.println("Excellent");
                        break;
                    case 8:
                        System.out.println("Very Good");
                        break;
                    case 7:
                        System.out.println("Good");
                        break;
                    case 6:
                        System.out.println("Average");
                        break;
                    case 5:
                        System.out.println("Not Bad");
                        break;
                    default:
                        System.out.println("Bad");

                }
            break;
            default: 
            System.out.println("Enter Valid Fruit name");
        }

    }
    

}
