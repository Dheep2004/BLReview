//move zeros to end
import java.util.*;
class Solution {
    public void moveZeroes(int[] nums){
        int index =0;
        int n = nums.length;
        for(int i =0;i<n;i++){
            if(nums[i] != 0 ){
                int temp = nums[index];
                nums[index] = nums[i];
                nums[i] = temp;
                index++;   //wrote i inplace of index
            }
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i =0;i<=n;i++){
            arr[i] = sc.nextInt();
        }
    }

}









//#move zeros to end
//import java.util.*;
//class Solution {
//    public void moveZeroes(int[] nums){
//        int index =0;
//        int n = nums.length;
//        for(int i =0;i<n;i++){
//            if(nums[i] != 0 ){
//                int temp = nums[index];
//                nums[index] = nums[i];
//                nums[i] = temp;
//                i++;
//            }
//        }
//    }
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        int arr[] = new int[n]
//        for(int i =0;i<=n;i++){
//            arr[i] = sc.nextInt();
//        }
//    }
