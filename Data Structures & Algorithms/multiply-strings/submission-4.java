class Solution {
    public String multiply(String num1, String num2) {
        if(num1.equals("0") || num2.equals("0"))return "0";
        int n1 = num1.length(), n2 = num2.length();
        int[] res = new int[n1+n2];
        num1 = new StringBuilder(num1).reverse().toString();
        num2 = new StringBuilder(num2).reverse().toString();

        for(int i = 0; i < n1; i++){
            for(int j = 0; j < n2; j++){
                int digit = (num1.charAt(i)-'0') * (num2.charAt(j)-'0');
                res[i+j]+=digit;
                res[i+j+1]+=(res[i+j]/10);
                res[i+j]%=10;
            }
        }

        int i = res.length-1;
        while(res[i]==0)i--;
        StringBuilder sb = new StringBuilder();
        while(i>=0)sb.append(res[i--]);
        
        return sb.toString();
    }
}