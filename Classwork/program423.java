
////////////////////////////////////////////////////////////////////////////////
// Program Name  : program423
// Function Name : main
// Input         : No direct input
// Output        : Integer elements of Vector
// Description   : Demonstrates adding and displaying elements in a Vector
// Date          : 01/12/2026
// Author        : Suraj Navanath Naykude
////////////////////////////////////////////////////////////////////////////////
import java.util.*;

class program423
{
    public static void main(String A[])
    {
        Vector <Integer> vobj = new Vector <Integer> ();

        vobj.add(11);
        vobj.add(21);
        vobj.add(51);
        vobj.add(101);
        vobj.add(111);
        vobj.add(51);

        System.out.println(vobj);

    }
}