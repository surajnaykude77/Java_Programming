
////////////////////////////////////////////////////////////////////////////////
// Program Name  : program427
// Function Name : main
// Input         : No direct input
// Output        : Vector elements, size, and capacity
// Description   : Demonstrates Vector capacity growth as elements are added
// Date          : 01/12/2026
// Author        : Suraj Navanath Naykude
////////////////////////////////////////////////////////////////////////////////
import java.util.*;

class program427
{
    public static void main(String A[])
    {
        Vector <Integer> vobj = new Vector <Integer> ();

        vobj.add(11);
        vobj.add(21);
        vobj.add(51);
        vobj.add(101);
        vobj.add(111);
        vobj.add(11);
        vobj.add(21);
        vobj.add(51);
        vobj.add(101);
        vobj.add(111);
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