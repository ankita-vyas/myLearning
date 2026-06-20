package com.example.example.dsa;

import java.util.Arrays;

/*
public class ZigZagConversion {
    public String convert(String s, int numRows) {
        if (numRows == 1 || s.length() <= numRows) {
            return s;
        }

        StringBuilder[] rows = new StringBuilder[numRows];
        System.out.println(Arrays.toString(rows));
        // Initialize each row
        for (int i = 0; i < numRows; i++) {
            rows[i] = new StringBuilder();
        }
        System.out.println(Arrays.toString(rows));
        int currRow = 0;
        boolean goingDown = false;

        // Traverse the characters
        for (char c : s.toCharArray()) {
            rows[currRow].append(c);

            // Change direction if we're at top or bottom
            if (currRow == 0 || currRow == numRows - 1) {
                goingDown = !goingDown;
            }

            // Move up or down
            currRow += goingDown ? 1 : -1;
        }

        // Combine all rows
        StringBuilder result = new StringBuilder();
        for (StringBuilder row : rows) {
            result.append(row);
        }

        return result.toString();
    }

    public static void main(String[] args) {
        ZigZagConversion solution = new ZigZagConversion();
        String result = solution.convert("PAYPALISHIRING", 3);  //PAYPA
        System.out.println(result); // Output: PAHNAPLSIIGYIR
    }
}
*/

public class ZigZagConversion{
    public static void main(String[] args) {
        String s="PAYPALISHIRING";
        ZigZagConversion z=new ZigZagConversion();
        String result=z.convertToZigZag(s,3);
        System.out.println(result);
    }

    public String convertToZigZag(String s,int rows)
    {
        if(rows==1 || s.length()<=rows)
            return s;

        boolean goDown=false;
        int start=0;
        StringBuilder[] sb=new StringBuilder[rows];

        for(int i=0;i<rows;i++)
        {
            sb[i]=new StringBuilder();
        }
        StringBuilder result=new StringBuilder();

        for(char ch:s.toCharArray())
        {
            sb[start].append(ch);
            if(start==rows-1 || start==0)
                goDown=!goDown;

            start=start+(goDown?1:-1);
        }
        for(StringBuilder sb1:sb)
            result.append(sb1);
        return result.toString();
    }
}
