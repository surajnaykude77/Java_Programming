//////////////////////////////////////////////////////////////////////////
//
// Function Name  : main
// Input          : String[]
// Output         : Void
// Description    : Prints every character in a string using charAt
// Date           : 31/12/2026
// Author         : Suraj Navanath Naykude
//
//////////////////////////////////////////////////////////////////////////
import java.io.*;
import java.util.*;

class program652
{
    public void main(String A[])
    {
        String str = "Marvellous";

        char Arr [] = str.toCharArray();

        for (int i = 0; i < str.length(); i++)
        {
            System.out.println(str.charAt(i));
        }



    }
}