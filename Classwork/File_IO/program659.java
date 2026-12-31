//////////////////////////////////////////////////////////////////////////
//
// Function Name  : main
// Input          : String[]
// Output         : Void
// Description    : Removes lowercase l characters from a string and
//                  displays the result
// Date           : 31/12/2026
// Author         : Suraj Navanath Naykude
//
//////////////////////////////////////////////////////////////////////////
import java.io.*;
import java.util.*;

class program659
{
    public void main(String A[])
    {
        String str = "   Hello   World   ";

        System.out.println(str);
        str = str.replaceAll("l","");
        System.out.println(str);
        
    }
}