class Solution {
    public long gcd(long a,long b){
        if(b==0)return a;
        return gcd(b,a%b);
    }
    public long lcm(long a, long b){
        return (a/gcd(a,b))*b;
    }
    public int maxLength(int[] nums) {
       int n=nums.length;
       int ans=0;
       for(int i=0;i<n;i++){
        long p=1;
        long g=0;
        long l=1;
        for(int j=i;j<n;j++){
            p*=nums[j];
            g=gcd(g,nums[j]);
            l=lcm(l,nums[j]);
            if(p==g*l){
                ans=Math.max(ans,j-i+1);
            }
        }
       } 
       return ans;
    }
}