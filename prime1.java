class Prime{
    public boolean prime(int nums){
        if (nums<=1)
         return false;
        for(int i=2;i<=Math.sqrt(nums);i++){
            if(nums%i==0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        int nums=7;
        Prime p= new Prime();
        boolean res= p.prime(nums);
        System.out.print(res); 
    }
}