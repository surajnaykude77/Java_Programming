////////////////////////////////////////////////////////////////////////////////
// Program Name  : program407
// Function Name : main
// Input         : No direct input
// Output        : ArrayList elements, size, and element at index 2
// Description   : Demonstrates ArrayList size and get methods
// Date          : 30/11/2026
// Author        : Suraj Navanath Naykude
////////////////////////////////////////////////////////////////////////////////

import java.util.*;

class program407
{
    public static void main(String A[])
    {
        ArrayList <Integer> aobj = new ArrayList <Integer> ();

        aobj.add(11);
        aobj.add(21);
        aobj.add(51);
        aobj.add(101);
        aobj.add(111);
    
        System.out.println(aobj);
        System.out.println(aobj.size());    // 5
        System.out.println(aobj.get(2));
    }
}