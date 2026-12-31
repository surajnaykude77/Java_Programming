//////////////////////////////////////////////////////////////////////////
//
// Function Name  : main
// Input          : String[]
// Output         : Void
// Description    : Splits a sentence with repeated spaces and displays
//                  the resulting token count, including empty tokens
// Date           : 31/12/2026
// Author         : Suraj Navanath Naykude
//
//////////////////////////////////////////////////////////////////////////
import java.io.*;
import java.util.*;

class program664
{
    public void main(String A[])
    {
        String str = "   India  Is  My  Country   ";

        String Arr[] = str.split(" ");

        System.out.println(Arr.length); // 10 wrong

    }
}