////////////////////////////////////////////////////////////////////////////////
// Program Name  : program413
// Function Name : main
// Input         : No direct input
// Output        : Sum of ArrayList elements and empty list
// Description   : Demonstrates sum calculation and clearing an ArrayList
// Date          : 30/11/2026
// Author        : Suraj Navanath Naykude
////////////////////////////////////////////////////////////////////////////////

import java.util.*;

class program413
{
    public static void main(String A[])
    {
        ArrayList <Integer> aobj = new ArrayList <Integer> (10);

        aobj.add(11);
        aobj.add(21);
        aobj.add(51);
        aobj.add(101);
        aobj.add(111);
    
        int iCnt = 0;
        int iSum = 0;

        for(iCnt = 0; iCnt < aobj.size(); iCnt++)
        {
            iSum = iSum + (aobj.get(iCnt));
        }
        System.out.println(iSum);

        aobj.clear();

        System.out.println(aobj);
    }
}