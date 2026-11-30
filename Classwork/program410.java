////////////////////////////////////////////////////////////////////////////////
// Program Name  : program410
// Function Name : main
// Input         : No direct input
// Output        : ArrayList of strings and removed element
// Description   : Demonstrates ArrayList operations with String elements
// Date          : 30/11/2026
// Author        : Suraj Navanath Naykude
////////////////////////////////////////////////////////////////////////////////

import java.util.*;

class program410
{
    public static void main(String A[])
    {
        ArrayList <String> aobj = new ArrayList <String> (10);

        aobj.add("ppa");
        aobj.add("lb");
        aobj.add("python");
        aobj.add("lsp");
        aobj.add("angular");
    
        System.out.println(aobj);
        System.out.println(aobj.size());    // 5
        System.out.println(aobj.contains("lsp"));
        System.out.println(aobj.get(2));
        System.out.println(aobj.remove(2));
        System.out.println(aobj);
    }
}