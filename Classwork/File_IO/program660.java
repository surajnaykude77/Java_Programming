//////////////////////////////////////////////////////////////////////////
//
// Function Name  : main
// Input          : String[]
// Output         : Void
// Description    : Removes all spaces from a string and displays it
// Date           : 31/12/2026
// Author         : Suraj Navanath Naykude
//
//////////////////////////////////////////////////////////////////////////
import java.io.*;
import java.util.*;

class program660
{
    public void main(String A[])
    {
        String str = "   Hello   World   ";

        System.out.println(str);
        str = str.replaceAll(" ","");
        System.out.println(str);
        
    }
}