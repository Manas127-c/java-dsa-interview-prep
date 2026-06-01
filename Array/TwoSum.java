import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static void main(String[] args) {
        TwoSum t=new TwoSum();
        int[] result=t.twoSumUsingHashMap(new int[]{3,2,3},6);
        for (int i:result){
            System.out.println(i);
        }
    }

    //time complexity - O(n^2)
    //space complexity - O(1)
    public int[] twoSum(int[] nums, int target) {
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(i<nums.length-1&&nums[i]<=target&&nums[j]<=target){
                    if(nums[i]+nums[j]==target){
                        return new int[]{i, j};
                    }
                }
            }
        }
        return new int[]{};
    }

    //time complexity - O(n)
    //space comlexity - O(n)
    public int[] twoSumUsingHashMap(int[] nums, int target) {
        Map<Integer,Integer> map= new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int compare=target-nums[i];
            if(map.containsKey(compare)){
                return new int[]{map.get(nums[i]),i};
            }else {
                map.put(nums[i],i);
            }
        }
        return new int[]{};
    }

}
