//////////////////////////////////////////////////////////////////////////
//
// Function Name  : main
// Input          : String[]
// Output         : Void
// Description    : Normalizes consecutive whitespace and displays the
//                  number of space-separated tokens without trimming
// Date           : 31/12/2026
// Author         : Suraj Navanath Naykude
//
//////////////////////////////////////////////////////////////////////////
import java.io.*;
import java.util.*;

class program666
{
    public void main(String A[])
    {
        String str = "   India  Is  My  Country   ";

        //str = str.trim();

        str = str.replaceAll("\\s+"," ");

        String Arr[] = str.split(" ");

        System.out.println(Arr.length);

    }
}