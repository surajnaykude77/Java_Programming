
////////////////////////////////////////////////////////////////////////////////
// Program Name  : program424
// Function Name : main
// Input         : No direct input
// Output        : Integer elements of Vector after insertion and removal
// Description   : Demonstrates inserting and removing elements in a Vector
// Date          : 01/12/2026
// Author        : Suraj Navanath Naykude
////////////////////////////////////////////////////////////////////////////////
import java.util.*;

class program424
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

        vobj.add(2,75);

        System.out.println(vobj);

        vobj.remove(2);

        System.out.println(vobj);

    }
}