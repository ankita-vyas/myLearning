package com.example.example.dsa;

public class TransPoseMatrix {

    public static void main(String args[])
    {
        int arr[][]={{1,2,3},{4,5,6},{7,8,9}};
        transpose(arr);
    }

    private static void transpose(int[][] arr) {
        int m=arr.length;
        int n=arr[0].length;
        int res[][] =new int[n][m];
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                res[j][i]=arr[i][j];
            }
        }
        for(int[] row:res)
        {
            for(int ele:row)
            {
                System.out.print(ele+" ");
            }
            System.out.println();
        }
    }
}
