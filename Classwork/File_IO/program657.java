//////////////////////////////////////////////////////////////////////////
//
// Function Name  : main
// Input          : String[]
// Output         : Void
// Description    : Displays a string's length before and after trimming
//                  surrounding spaces
// Date           : 31/12/2026
// Author         : Suraj Navanath Naykude
//
//////////////////////////////////////////////////////////////////////////
import java.io.*;
import java.util.*;

class program657
{
    public void main(String A[])
    {
        String str = "   Marve   llous   ";

        System.out.println(str.length());   //19
        
        str = str.trim();

        System.out.println(str.length());   //13
        
    }
}