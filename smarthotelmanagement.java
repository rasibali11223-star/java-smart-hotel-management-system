import java.util.Scanner;
public class smarthotelmanagement {
   public static void main(String[]args)
   {
    Scanner input= new Scanner(System.in);
    String staffName;
    int staffID;
    int staffPin;
    int choice;
    double rent=0.0;

    System.out.print("||----  WellCome to Smart Hotel Management  ----||  \n\n");
    System.out.print("Enter Your Name (Staff) : ");
    staffName= input.nextLine();
    System.out.print("Enter  YOur Id Number : ");
    staffID= input.nextInt();
    System.out.print("Enter Your PIN : ");
    staffPin= input.nextInt();
    if(staffID==15121472)
    {
        if(staffPin==151214)
        {
            System.out.println("Login Successfully !");
            System.out.print(" ||---- Menu ------||\n");
            System.out.println("1. Room Booking ");
            System.out.println("2. Discounts & MemberShip ");
            System.out.println("3. Extra Services ");
            System.out.println("4. Checkout and Billing ");

            System.out.print("Enter Your Choice(1-4): ");
            choice= input.nextInt();
            input.nextLine(); // clear leftover Enter key from nextInt()

            switch(choice)
            {
                case 1:
                    System.out.print("*|WellCome to Room Booking Portal ! |*\n");
                    int roomRent=0;
                    int roomTotal;
                    String roomType;
                    System.out.print("1. Basic Room \n");
                    System.out.print("2. Standard \n");
                    System.out.print("3. Suite \n");
                    System.out.print("Enter your Room Type (Basic/Standard/Suite): ");
                    roomType= input.nextLine();
                    System.out.print("Enter Your Total Number of Rooms: ");
                    roomTotal= input.nextInt();

                    switch(roomType)
                    {
                        case "Basic":
                            int maxGuestBasic=2;
                            roomRent= roomRent+ 5000;
                            if(roomTotal>0)
                            {
                                roomRent= roomTotal*5000;
                                rent= roomRent;
                                System.out.print("Your Total Bill for Basic Rooms Rent: "+rent);
                            }
                            break;
                        case "Standard":
                            int maxGuestStandard=3;
                            roomRent=roomRent+10000;
                            if(roomTotal>0)
                            {
                                roomRent= roomTotal*10000;
                                rent=roomRent;
                                System.out.print("Your Total Bill For Standard Rooms : "+ rent);
                            }
                            break;
                        case "Suite":
                            int maxGuestSuite=4;
                            roomRent= roomRent+ 15000;
                            if(roomTotal>0)
                            {
                                roomRent= roomTotal*15000;
                                rent=roomRent;
                                System.out.print("Your Total Bill For Suite Rooms : "+rent);
                            }
                            break;
                        default:
                            System.out.print("Sorry, We Dont Have another Type of Rooms ! ");
                    }
                    break;
                case 2:
                    int planChoice;
                    System.out.print("*|WellCome To Discount & Membership Portal|* \n\n");
                    System.out.println("1.Basic Plan ");
                    System.out.println("2. Standard Plan");
                    System.out.println("3. Premium Plan ");
                    System.out.print("Enter Your Plan : ");
                    planChoice= input.nextInt();
                    double discount=0.0;
                    int rentBefore;
                    double rentAfter=0.0;
                    switch(planChoice)
                    {
                        case 1:
                            double basicPlan=0.25;
                            System.out.print("Enter Your Rent Before Discount: ");
                            rentBefore= input.nextInt();
                            discount= basicPlan*rentBefore;
                            rentAfter=rentBefore- discount;
                            rent=rentAfter;
                            System.out.println("Your Total Bill After Discount: "+rent);
                            break;
                        case 2:
                            double standardPlan= 0.50;
                            System.out.print("Enter Your Rent Before Discount: ");
                            rentBefore= input.nextInt();
                            discount= rentBefore*standardPlan ;
                            rentAfter= rentBefore-discount;
                            rent= rentAfter; // was missing
                            System.out.println("Your Final Discounted Bill : "+rentAfter);
                            break;
                        case 3:
                            double premiumPlan= 0.75;
                            System.out.print("Enter Your Rent Before Discount: ");
                            rentBefore= input.nextInt();
                            discount= rentBefore*premiumPlan;
                            rentAfter= rentBefore - discount;
                            rent= rentAfter;
                            System.out.println("Your Bill After Discounted : "+rent);
                            break;
                        default:
                            System.out.print("Input Error, There is No such Type Plan !");
                            break;
                    }
                    break; // was missing: case 2 fell through into case 3
                case 3:
                    int extraService;
                    System.out.print("|| ----- WellCome TO Extra Services Portal ---|| \n");
                    System.out.println("1. Break Fast ");
                    System.out.println("2. Laundry ");
                    System.out.println("3. Airport Pick Up Service ");
                    System.out.print("Enter Your Choice For Extra Services(1-3):  ");
                    extraService= input.nextInt();
                    input.nextLine(); // clear leftover Enter key from nextInt()
                    String breakFast;
                    String laundry;
                    String airportPick;
                    switch(extraService)
                    {
                        case 1:
                            System.out.print("Have You Done Breakfast: ");
                            breakFast= input.nextLine();
                            if(breakFast.equals("Yes"))
                            {
                                rent= rent + 1000;
                                System.out.print("Your New Bill Including Service: "+rent);
                            }
                            else
                            {
                                System.out.print("Okay, next time Try Iya !");
                            }
                            break;
                        case 2:
                            System.out.print("Have You Used Laundry Fasility: ");
                            laundry= input.nextLine();
                            if(laundry.equals("Yes"))
                            {
                                rent= rent+ 2000;
                                System.out.print("Your New Bill Including Laundry : "+rent);
                            }
                            else
                            {
                                System.out.println("Try Our Serice Next Time iya !");
                            }
                            break;
                        case 3:
                            System.out.print("Have You Used Airport Puckup Service: ");
                            airportPick= input.nextLine();
                            if(airportPick.equals("Yes"))
                            {
                                rent= rent + 3000;
                                System.out.print("Your Total Bill Including Airport Pickup: "+rent);
                            }
                            else
                            {
                                System.out.println("Next Time Try Our service Iya !");
                            }
                            break;
                        default:
                            System.out.print("Sorry, We Dont Have Service like This !");
                    }
                    break;
                case 4:
                    System.out.print("*| WellCome To Our CheckOut & Billing Portal ! |* \n");
                    String paid;
                    String keys;
                    String things;
                    System.out.print("Have You Paid Your Bill : ");
                    paid= input.nextLine();
                    System.out.print("Have You Submitted Your Keys At desk Counter : ");
                    keys= input.nextLine();
                    System.out.print("Have You Collected Your Things: ");
                    things= input.nextLine();

                    if(paid.equals("Yes"))
                    {
                        if(keys.equals("Yes"))
                        {
                            if(things.equals("Yes"))
                            {
                                System.out.println("Thank You For Choosing Us. ");
                            }
                            else
                            {
                                System.out.print("Please Collect Your Things First !");
                            }

                           System.out.println("All Clear Sir, See You soon Again. ");
                        }
                        else 
                           {
                            System.out.println("Please Submit Keys First !");
                           }
                    }
                else
                {
                    System.out.println("Please Pay Your Bill First ! ");
                }
                break;

                default:
                    System.out.print("Oncorrect Choice !");
            }
        }
        else
        {
            System.out.print("Sorry, Pin Error !! Try Again "); // wrong PIN
        }
    }
    else
    {
        System.out.print("Sorry, ID Error !! Try Again "); // wrong ID
    }

    input.close();
   }
}