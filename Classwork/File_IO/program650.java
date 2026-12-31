//////////////////////////////////////////////////////////////////////////
//
// Function Name  : main
// Input          : String[]
// Output         : Void
// Description    : Converts a string to a character array and prints each
//                  character on a separate line
// Date           : 31/12/2026
// Author         : Suraj Navanath Naykude
//
//////////////////////////////////////////////////////////////////////////
import java.io.*;
import java.util.*;

class program650
{
    public void main(String A[])
    {
        String str = "Marvellous";

        char Arr [] = str.toCharArray();

        for (int i = 0; i < (str.length()); i++)
        {
            System.out.println(Arr[i]);
        }

    }
}