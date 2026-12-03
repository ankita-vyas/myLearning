package com.example.example.dsa;


class StringIsSubstringOfAnotherString {
    /*public static boolean isSubstring(String main, String sub) {
        int n = main.length();
        int m = sub.length();

        for(int i = 0; i <= n - m; i++) {
            int j;
            for(j = 0; j < m; j++) {
                if(main.charAt(i + j) != sub.charAt(j)) {
                    break;
                }
            }
            if(j == m) return true; // full match
        }
        return false;
    }

    public static void main(String[] args) {
        String main = "abracadabra";
        String sub = "cad";

        System.out.println(isSubstring(main, sub));
    }*/
    public static void main(String[] args) {
        String str="abracadabra";
        String sub="cad";

        System.out.println(isSubString(str,sub));
    }

    private static boolean isSubString(String str, String sub) {
        int n=str.length();
        int m=sub.length();

        for(int i=0;i<=n-m;i++)
        {
            int j;
            for(j=0;j<m;j++)
            {
                if(str.charAt(i+j)!=sub.charAt(j))
                    break;
            }

            if(j==m)
            {
                System.out.println(i +" ,"+j);
                return true;
            }
        }
        return false;
    }
}
