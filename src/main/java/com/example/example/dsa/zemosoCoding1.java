package com.example.example.dsa;

public class zemosoCoding1 {

    public static void main(String args[])
    {
        int num=457241;
//formatNumber(457241);     // Output: 45-72*41
       String number= String.valueOf(num);
       StringBuilder sb=new StringBuilder();

       for(int i=0;i<number.length()-1;i++)
       {
           int first=number.charAt(i);
           int second=number.charAt(i+1);

           sb.append(Character.getNumericValue(first));

           if(first==0 || second==0)
               continue;
           else if(first%2==0 && second%2==0)
               sb.append("*");
           else if(first%2!=0 && second%2!=0)
               sb.append("-");

//           sb.append(Character.getNumericValue(second));
       }
        sb.append(number.charAt(number.length() - 1));

        System.out.println(sb.toString());

    }
}
