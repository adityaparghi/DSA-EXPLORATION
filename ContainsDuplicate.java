import java.util.HashSet;

public class ContainsDuplicate {

    public static Boolean Duplicate(int[] nums){
        int n = nums.length;

        HashSet<Integer> hs = new HashSet<>();
        for(int i=0; i<n; i++){
            if(hs.contains(nums[i])){
                return  true;
            }else{
                hs.add(nums[i]);
            }
        }
        return false;
    }

    public static void main(String[] args){
        int[] nums = {1,2,3,4};

        System.out.println(Duplicate(nums));
    }
    
}
