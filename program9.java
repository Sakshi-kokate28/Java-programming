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
///////////////////////////////////////////////////
import java.util.*;
///////////////////////////////////////////////////
//
//  Function Name   :   Addition 
//  Input           :   Integer, Integer 
//  Output          :   Integer
//  Description     :   Performs addition
//  Date            :   04/10/2026
//  Author          :   Piyush Manohar Khairnar
//
///////////////////////////////////////////////////



///////////////////////////////////////////////////
//
//  Entry point of the application
//
///////////////////////////////////////////////////
class program8
{
    public static void main(String[] args)
    {
        int iValue1=0, iValue2 =0, iResult =0;

        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter a first Number :");
        iValue1 = sobj.nextInt();

        System.out.println("Enter a Second Number :");
        iValue2 = sobj.nextInt();

        Addition aobj = new Addition();

        iResult = aobj. Addition(iValue1, iValue2);

        System.out.println("Addition of the Number is :" +iResult);

 }
}
class Addition
{
    public int Addition(int iNo1, int iNo2)
    {
        int iAns = 0;

        iAns = iNo1 + iNo2;

        return iAns ;

    }
    
}

///////////////////////////////////////////////////
//     Step 5 :    Test the program
//
//      Tested test cases
//-------------------------------------------------
//      Input1      Input2      Output
//-------------------------------------------------
//      10          11          21
//      11          0           11
//      0           11          11
//      20          -9          11
//      -9          20          11
//      -20         -11         -31
//-------------------------------------------------
///////////////////////////////////////////////////