
////////////////////////////////////////////////////////////////////////////////
// Program Name  : program429
// Function Name : main
// Input         : No direct input
// Output        : Stack capacity and string elements
// Description   : Demonstrates adding elements to a Stack and checking capacity
// Date          : 01/12/2026
// Author        : Suraj Navanath Naykude
////////////////////////////////////////////////////////////////////////////////
import java.util.*;

class program429
{
    public static void main(String A[])
    {
        Stack <String> sobj = new Stack<String>();

        System.out.println(sobj.capacity());    // 10

        sobj.push("pune");
        sobj.push("mumbai");
        sobj.push("satara");
        sobj.push("nashik");

        System.out.println(sobj);
    }
}