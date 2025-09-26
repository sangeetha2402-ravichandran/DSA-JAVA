public class DSABinarySearch {

    public static void main(String[] args) {

        int nums[] = {5,7,9,11,13};
        int target = 13;
        int result = BinarySearch(nums , target);

        if(result != -1){
            System.out.println("Element found at index " +result);}
        else{
            System.out.println("Element not found");
        }

    }

    public static int BinarySearch(int[] nums, int target) {
        int step =0;
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            step++;
            int mid = (left +right) /2;
            if(nums[mid] == target){
                System.out.println("No of steps " + step);
                return mid;
            }
            else if(nums[mid] < target){
                left = mid + 1;
            }
            else if(nums[mid] > target){
                right = mid - 1;
            }
        }
        System.out.println("No of steps" + step);
        return -1;
    }
}
