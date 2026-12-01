
////////////////////////////////////////////////////////////////////////////////
// Program Name  : program430
// Function Name : main
// Input         : No direct input
// Output        : Stack elements, popped element, and top element
// Description   : Demonstrates Stack traversal, pop, peek, and clear operations
// Date          : 01/12/2026
// Author        : Suraj Navanath Naykude
////////////////////////////////////////////////////////////////////////////////
import java.util.*;

class program430
{
    public static void main(String A[])
    {
        Stack <String> sobj = new Stack<String>();


        sobj.push("pune");
        sobj.push("mumbai");
        sobj.push("satara");
        sobj.push("nashik");

        System.out.println(sobj);

        System.out.println(sobj.pop());

        System.out.println(sobj);

        System.out.println(sobj.peek());

        System.out.println(sobj);

        sobj.clear();

    }
}