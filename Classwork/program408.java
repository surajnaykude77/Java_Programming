////////////////////////////////////////////////////////////////////////////////
// Program Name  : program408
// Function Name : main
// Input         : No direct input
// Output        : ArrayList elements, size, search result, and element at index 2
// Description   : Demonstrates ArrayList construction and contains method
// Date          : 30/11/2026
// Author        : Suraj Navanath Naykude
////////////////////////////////////////////////////////////////////////////////

import java.util.*;

class program408
{
    public static void main(String A[])
    {
        ArrayList <Integer> aobj = new ArrayList <Integer> (10);

        aobj.add(11);
        aobj.add(21);
        aobj.add(51);
        aobj.add(101);
        aobj.add(111);
    
        System.out.println(aobj);
        System.out.println(aobj.size());    // 5
        System.out.println(aobj.contains(151));
        System.out.println(aobj.get(2));
    }
}