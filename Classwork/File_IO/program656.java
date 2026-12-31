//////////////////////////////////////////////////////////////////////////
//
// Function Name  : main
// Input          : String[]
// Output         : Void
// Description    : Trims surrounding spaces from a string and displays
//                  the trimmed string length
// Date           : 31/12/2026
// Author         : Suraj Navanath Naykude
//
//////////////////////////////////////////////////////////////////////////
import java.io.*;
import java.util.*;

class program656
{
    public void main(String A[])
    {
        String str = "   Marvellous   ";

        str = str.trim();

        System.out.println(str.length());
    }
}