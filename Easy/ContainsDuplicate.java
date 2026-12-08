import java.util.*;


class ContainsDuplicate {

    public int counter(int[] array,int target){

        int count=0;
        for(int i=0; i< array.length;i++){
            
            if((array[i])==(target)){
                count++;
            }
        }
        return count;
    }
    public boolean hasDuplicate(int[] nums) {

        Set<Integer> unique = new HashSet<>();
        for (int i=0;i<nums.length;i++){
            if(unique.contains(nums[i])){

                return true;
            }
            unique.add(nums[i]);
        }
        return false;
        
    }
}