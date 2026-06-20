package com.example.example.dsa;

public class Palindrome {

    public static void main(String args[])
    {
        String name="madlam";
        int left=0;
        int right=name.length()-1;
        boolean r=true;

        while(left<right)
        {
            if(name.charAt(left)!=name.charAt(right))
                r=false;
            left++;
            right--;
        }
        if(r)
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");

        int num=534905;
        int rev=0;
        while(num>0)
        {
            rev=rev*10+num%10;
            num=num/10;
        }
        System.out.println(rev);
    }

}
