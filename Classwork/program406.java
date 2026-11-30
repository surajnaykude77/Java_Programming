////////////////////////////////////////////////////////////////////////////////
// Program Name  : program406
// Function Name : main
// Input         : Command-line arguments
// Output        : Integer elements stored in ArrayList
// Description   : Demonstrates the Java Collection Framework using ArrayList
//                 to store, maintain, and display integer values
// Date          : 30/11/2026
// Author        : Suraj Navanath Naykude
////////////////////////////////////////////////////////////////////////////////

import java.util.*;

class program406
{
    public static void main(String A[])
    {
        ArrayList <Integer> aobj = new ArrayList <Integer> ();

        aobj.add(11);
        aobj.add(21);
        aobj.add(51);
        aobj.add(51);
        aobj.add(111);
    
        System.out.println(aobj);
    }
}