//////////////////////////////////////////////////////////////////////////
//
// Function Name  : main
// Input          : String[]
// Output         : Void
// Description    : Splits a sentence at spaces and displays the token count
// Date           : 31/12/2026
// Author         : Suraj Navanath Naykude
//
//////////////////////////////////////////////////////////////////////////
import java.io.*;
import java.util.*;

class program663
{
    public void main(String A[])
    {
        String str = "India Is My Country";

        String Arr[] = str.split(" ");

        System.out.println(Arr.length);

    }
}