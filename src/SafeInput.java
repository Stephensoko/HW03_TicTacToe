import java.util.Scanner;

public class SafeInput
{
    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = "";

        do
        {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
        } while(retString.length() == 0);

        return retString;
    }

    public static int getInt(Scanner pipe, String prompt)
    {
        int value = 0;
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + ": ");

            if(pipe.hasNextInt())
            {
                value = pipe.nextInt();
                pipe.nextLine();
                done = true;
            }
            else
            {
                System.out.println("Invalid input. Enter an integer.");
                pipe.nextLine();
            }

        } while(!done);

        return value;
    }

    public static double getDouble(Scanner pipe, String prompt)
    {
        double value = 0;
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + ": ");

            if(pipe.hasNextDouble())
            {
                value = pipe.nextDouble();
                pipe.nextLine();
                done = true;
            }
            else
            {
                System.out.println("Invalid input. Enter a number.");
                pipe.nextLine();
            }

        } while(!done);

        return value;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int value = 0;
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");

            if(pipe.hasNextInt())
            {
                value = pipe.nextInt();
                pipe.nextLine();

                if(value >= low && value <= high)
                {
                    done = true;
                }
                else
                {
                    System.out.println("Out of range.");
                }
            }
            else
            {
                System.out.println("Invalid input.");
                pipe.nextLine();
            }

        } while(!done);

        return value;
    }

    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double value = 0;
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");

            if(pipe.hasNextDouble())
            {
                value = pipe.nextDouble();
                pipe.nextLine();

                if(value >= low && value <= high)
                {
                    done = true;
                }
                else
                {
                    System.out.println("Out of range.");
                }
            }
            else
            {
                System.out.println("Invalid input.");
                pipe.nextLine();
            }

        } while(!done);

        return value;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        String input;

        do
        {
            System.out.print("\n" + prompt + " [Y/N]: ");
            input = pipe.nextLine();

            if(input.equalsIgnoreCase("Y") || input.equalsIgnoreCase("Yes"))
            {
                return true;
            }
            else if(input.equalsIgnoreCase("N") || input.equalsIgnoreCase("No"))
            {
                return false;
            }
            else
            {
                System.out.println("Invalid input.");
            }

        } while(true);
    }

    public static String getRegExString(Scanner pipe, String prompt, String regEx)
    {
        String input;

        do
        {
            System.out.print("\n" + prompt + ": ");
            input = pipe.nextLine();

            if(input.matches(regEx))
            {
                return input;
            }
            else
            {
                System.out.println("Invalid format.");
            }

        } while(true);
    }
}