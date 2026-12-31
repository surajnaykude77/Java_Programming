//////////////////////////////////////////////////////////////////////////
//
// Function Name  : main
// Input          : String[]
// Output         : Void
// Description    : Trims a string and replaces consecutive whitespace
//                  characters with a single space
// Date           : 31/12/2026
// Author         : Suraj Navanath Naykude
//
//////////////////////////////////////////////////////////////////////////
import java.io.*;
import java.util.*;

class program661
{
    public void main(String A[])
    {
        String str = "  abc   de  fgh   ";

        System.out.println(str);
        str = str.trim();
        System.out.println(str);
        str = str.replaceAll("\\s+"," ");
        System.out.println(str);

    }
}