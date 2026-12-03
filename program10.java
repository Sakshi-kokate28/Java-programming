import java .util.*;
class program10
{
    public static void main(String A[])
    {
        int ret = 0;
        int no = 0;

        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter a Number:" );
        try
        
        {
            no = sobj.nextInt();     
            
            ret =1;
        }
        catch(InputMismatchException e)
        {
            ret = 0;
        }

        System.out.println("Return value is :"+ret);
        
    }
}

