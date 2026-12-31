//////////////////////////////////////////////////////////////////////////
//
// Function Name  : main
// Input          : String[]
// Output         : Void
// Description    : Calls trim without storing the result, then displays
//                  the original string length
// Date           : 31/12/2026
// Author         : Suraj Navanath Naykude
//
//////////////////////////////////////////////////////////////////////////
import java.io.*;
import java.util.*;

class program655
{
    public void main(String A[])
    {
        String str = "   Marvellous   ";
        str.trim();

        System.out.println(str.length());
    }
}