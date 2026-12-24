class Solution {
    public void rotate(int[] a, int d) {
        int n=a.length;
        d=d%n;
        reverse(a,0,n-1);
        reverse(a,0,d-1);
        reverse(a,d,n-1);
    }
    public static void reverse(int[] a,int i,int j){
        while(i<j){
            int temp=a[i];
            a[i]=a[j];
            a[j]=temp;
            i++;
            j--;
        }
    }
}