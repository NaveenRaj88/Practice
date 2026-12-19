package hard;

public class TrappingRainWater {

    static void main() {
        int height[] = {0,1,0,2,1,0,1,3,2,1,2,1};
        System.out.println(trap(height));
    }

    public static  int trap(int[] height) {
        if(height == null || height.length<2){
            return 0;
        }
        int left =0;
        int right = height.length-1;
        int water = 0;
        int leftMax = height[left];
        int rightMax = height[right];
        while(left < right){
            if(height[left] < height[right]) {
                left++;
                if(height[left] > leftMax){
                    leftMax = height[left];
                }else{
                    water += leftMax - height[left];
                }
            }else{
                right--;
                if(height[right] > rightMax){
                    rightMax = height[right];
                }else {
                    water += rightMax - height[right];
                }
            }
        }
        return water;

    }

}
