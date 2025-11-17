import java.util.*;

class InvalidAge extends Exception 
{
    InvalidAge(String message)
    {
        super(message);
    }
}

class Age {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);
        System.out.println("Enter age");
        
        try {
            int age = ob.nextInt();
            if (age < 18) {
                throw new InvalidAge("Age is less than 18"); 
            }
            System.out.println("Valid age: " + age);
        } 
        catch (InvalidAge e) {
            System.out.println(e.getMessage());
        }
    }
}
