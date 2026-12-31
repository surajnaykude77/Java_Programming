//////////////////////////////////////////////////////////////////////////
//
// Function Name  : main
// Input          : String[]
// Output         : Void
// Description    : Displays string lengths before and after trimming and
//                  collapsing consecutive whitespace
// Date           : 31/12/2026
// Author         : Suraj Navanath Naykude
//
//////////////////////////////////////////////////////////////////////////
import java.io.*;
import java.util.*;

class program662
{
    public void main(String A[])
    {
        String str = "  abc   de  fgh   ijk lm   yz  ";

        System.out.println(str.length());   //31

        System.out.println(str);
        str = str.trim();
        System.out.println(str);
        System.out.println(str.length());   // 27

        str = str.replaceAll("\\s+"," ");
        System.out.println(str);
        System.out.println(str.length());   // 20

    }
}