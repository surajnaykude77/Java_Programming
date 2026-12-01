
////////////////////////////////////////////////////////////////////////////////
// Program Name  : program426
// Function Name : main
// Input         : No direct input
// Output        : Vector elements, size, and capacity
// Description   : Demonstrates a synchronized Vector with an initial capacity
// Date          : 01/12/2026
// Author        : Suraj Navanath Naykude
////////////////////////////////////////////////////////////////////////////////
import java.util.*;

class program426
{
    public static void main(String A[])
    {   
        // Synchronised (Thread safe)
        Vector <Integer> vobj = new Vector <Integer> (20);

        vobj.add(11);
        vobj.add(21);
        vobj.add(51);
        vobj.add(101);
        vobj.add(111);

        System.out.println(vobj);

        System.out.println(vobj.size());         // 4
        System.out.println(vobj.capacity());    // 10

    }
}