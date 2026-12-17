class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int c1=0;
        int c2=0;
        int el1=0;
        int el2=0;
        for(int x:nums){
            if(c1==0 && x!=el2){
                c1=1;
                el1=x;
            }
            else if(c2==0 && x!=el1){
                c2=1;
                el2=x;
            }
            else if(el1==x){
                c1++;
            }
            else if(x==el2){
                c2++;
            }
            else{
                c1--;
                c2--;

            }
        }
        c1=0;
        c2=0;
        for(int c:nums){
            if(c==el1){
                c1++;
            }
            else if(c==el2){
                c2++;
            }
        }
        ArrayList<Integer> l=new ArrayList<>();
        if(c1>nums.length/3){
            l.add(el1);
        }
        if(c2>nums.length/3){
            l.add(el2);
        }
        return l;

    }
}