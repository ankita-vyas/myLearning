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

       /* Inplace transpose

        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        for (int i = 0; i < matrix.length; i++) {
            for (int j = i + 1; j < matrix.length; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }*/
    }
}
