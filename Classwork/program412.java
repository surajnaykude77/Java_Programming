////////////////////////////////////////////////////////////////////////////////
// Program Name  : program412
// Function Name : main
// Input         : No direct input
// Output        : Integer elements of ArrayList
// Description   : Demonstrates traversal of an ArrayList using a for loop
// Date          : 30/11/2026
// Author        : Suraj Navanath Naykude
////////////////////////////////////////////////////////////////////////////////

import java.util.*;

class program412
{
    public static void main(String A[])
    {
        ArrayList <Integer> aobj = new ArrayList <Integer> (10);

        aobj.add(11);
        aobj.add(21);
        aobj.add(51);
        aobj.add(101);
        aobj.add(111);

        for(int iCnt = 0; iCnt < aobj.size(); iCnt++)
        {
            System.out.println(aobj.get(iCnt));
        }
    }
}