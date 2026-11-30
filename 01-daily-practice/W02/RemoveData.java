public class RemoveData {
    public static void main(String[] args) {
//        快慢指针
//        慢指针：应存入的位置
//        快指针：找数字2  如果是2 舍弃快指针位置的数据  不是2 快指针的数据存入慢指针的位置
      /*  给你一个数组 nums和一个值 val，你需要删除所有数值等于 val的元素
        举例1:
        输入:nums = [3,2,2,3]val = 3输出:[2,2] 剩余2个元素nums =
                举例1:
        输入:nums=输出:nums
                [0,1,2,2,3,0,4,2]
        val = 2
                [0,1,4,0,3] 剩余5个元素*/
        int[] nums = {3, 2, 2, 3};
        int val = 3;
        int slow = 0;
        int fast = 0;
        while (fast < nums.length) {
            if (nums[fast] != val) {
                nums[slow] = nums[fast];
                slow++;

            }
            fast++;
        }
        for (int i = 0; i < slow; i++) {
            System.out.print(nums[i]);
        }
        System.out.println();
    }
}
