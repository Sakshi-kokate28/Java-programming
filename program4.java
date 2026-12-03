/*
    Step 1 :    Undesrtand the problem statement
    Step 2 :    Write the algithm
    Step 3 :    Decide the programming language
    Step 4 :    Write the program
    Step 5 :    Test the program
*/

///////////////////////////////////////////////////
//
//  Step 1 : Undesrtand the problem statement
//           User is going to enter any 2 integers
//           And we have to perfom addition
//
///////////////////////////////////////////////////

///////////////////////////////////////////////////
//  Step 2 :    Write the algithm
/*
    START
        Accept first number as No1
        Accept second number as No2
        Create the variable as Ans to store the result
        Perform the addition and store into Ans
        Display the result from Ans
    END
*/
///////////////////////////////////////////////////

///////////////////////////////////////////////////
//
//    Step 3 :    Decide the programming language
//                We select C programming
///////////////////////////////////////////////////

///////////////////////////////////////////////////
//
//    Step 4 :    Write the program
//

import java.util.Scanner;

///////////////////////////////////////////////////

class program5
{
    public static void main(String A[])
    {
        int iValue1 = 0, iValue2 = 0;
        int iResult =0;

        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter a First Number:");
        iValue1 = sobj.nextInt();

        System.out.println("Enter a Second Number:");
        iValue2 = sobj.nextInt();


        iResult = iValue1 + iValue2;

        System.out.println("Addition of the two numbers:\n "+ iResult);


        
    }
}