
////////////////////////////////////////////////////////////////////////////////
// Program Name  : program428
// Function Name : main
// Input         : No direct input
// Output        : Updated Vector elements and whether it contains 55
// Description   : Demonstrates updating an element and checking Vector contents
// Date          : 01/12/2026
// Author        : Suraj Navanath Naykude
////////////////////////////////////////////////////////////////////////////////
import java.util.*;

class program428
{
    public static void main(String A[])
    {
        Vector <Integer> vobj = new Vector <Integer> ();

        vobj.add(11);
        vobj.add(21);
        vobj.add(51);
        vobj.add(101);
        vobj.add(111);

        System.out.println(vobj);

        vobj.set(2, 55);

        System.out.println(vobj);

        System.out.println(vobj.contains(55));

    }
}