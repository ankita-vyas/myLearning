package com.example.example.dsa;

public class UnionExample {

    public static void main(String args[])
    {
        int arr1[] = {1,2,3,4,5};
        int arr2[] = {2,3,4,4,5};
        int i=0,j=0,k=0;
        int n=arr1.length;
        int m=arr2.length;
        int[] temp =new int[n+m];
        int lastAdded=Integer.MIN_VALUE;
        while(i<n && j<m)
        {
            if(arr1[i]<arr2[j])
            {
                if(lastAdded!=arr1[i])
                {
                    temp[k++]=arr1[i];
                    lastAdded=arr1[i];
                }
                i++;
            }
            else if(arr1[i]>arr2[j])
            {
                if(lastAdded!=arr2[j])
                {
                    temp[k++]=arr2[j];
                    lastAdded=arr2[j];
                }
                j++;
            }
            else
            {
                if(lastAdded!=arr2[j])
                {
                    temp[k++]=arr2[j];
                    lastAdded=arr2[j];
                }
                j++;
                i++;
            }

        }
        while (i < n) {
            if (arr1[i] != lastAdded) {
                temp[k++] = arr1[i];
                lastAdded = arr1[i];
            }
            i++;
        }

        while (j < m) {
            if (arr2[j] != lastAdded) {
                temp[k++] = arr2[j];
                lastAdded = arr2[j];
            }
            j++;
        }

        // Final array of correct size
        int[] result = new int[k];
        for (int index = 0; index < k; index++) {
            result[index] = temp[index]; // CORRECT
        }
        for(int arr:result)
        {
            System.out.println(arr);
        }

    }
}
