package Easy;

import java.util.Arrays;

public class ProductofArrayExceptSelf {

    static void main() {
        int[] nums = new int[]{1, 2, 3, 4};
//        System.out.println(Arrays.toString(productExceptSelf(nums)));
//        nums = new int[]{-1,1,0,-3,3};
        System.out.println(Arrays.toString(productExceptSelf2(nums)));
    }

    public static int[] productExceptSelf(int[] nums) {
        int i = 0;
        int zeroCount = 0;
        int product = 1;
        while (i < nums.length) {
            if (nums[i] == 0) {
                zeroCount++;
            } else {
                product *= nums[i];
            }
            i++;
        }
        int[] returnArray = new int[nums.length];
        Arrays.fill(returnArray, 0);
        if (zeroCount > 1 || product == 0) {
            return returnArray;
        }
        i = 0;
        while (i < nums.length) {
            int currentVal = nums[i];

            if (zeroCount == 1) {
                if (currentVal != 0) {

                } else {
                    returnArray[i] = product;
                }
                i++;
                continue;
            }
            int calculatedVal = Math.abs(product) / Math.abs(currentVal);
            if (currentVal < 0 && product < 0) {
                returnArray[i] = calculatedVal;
            } else if (currentVal < 0 && product > 0) {
                returnArray[i] = Math.negateExact(calculatedVal);
            } else if (currentVal > 0 && product < 0) {
                returnArray[i] = Math.negateExact(calculatedVal);
            } else {
                returnArray[i] = calculatedVal;
            }
            i++;
        }
        return returnArray;
    }

    public static int[] productExceptSelf2(int[] nums) {

        int ans[] = new int[nums.length];

        int leftProduct = 1;
        for(int i = 0; i < nums.length; i++) {
            ans[i] = leftProduct;
            leftProduct *= nums[i];
        }

        int rightProduct = 1;

        for(int i = nums.length - 1; i >= 0; i--) {
            ans[i] *= rightProduct;
            rightProduct *= nums[i];
        }

        return ans;
    }
}
