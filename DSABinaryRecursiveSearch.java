public class DSABinaryRecursiveSearch {

    public static void main(String[] args) {

        int nums[] = {5,7,9,11,13};
        int target = 9;
        int result = binarySearch(nums , target , 0, nums.length - 1);

        if(result != -1){
            System.out.println("Element found at index " +result);}
        else{
            System.out.println("Element not found");
        }

    }

    public static int binarySearch(int[] nums, int target , int left , int right) {
       int mid = (left +right) /2;
            if(nums[mid] == target){
               return mid;
            }
            else if(nums[mid] < target){
               return binarySearch(nums, target, mid+1, right);
            }
            else if(nums[mid] > target) {
                return binarySearch(nums, target, left, mid-1);
            }
            else{
                return -1;
            }
    }
}
