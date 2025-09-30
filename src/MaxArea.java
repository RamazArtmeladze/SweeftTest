import java.util.Arrays;

/*
შემოგდის მთელი რიცხვების მასივი heights, რომლის სიგრძეა n. გატარებულია n
ვერტიკალური ხაზი ისე, რომ i-ე ხაზის ორი ბოლო წერტილი არის (i, 0) და (i,
height[i]). იპოვეთ ორი ასეთი ვერტიკალური ხაზი რომლებიც x-ს ღერძთან ერთად
შექმნიან კონტეინერს ისე, რომ ამ კონტეინერის ფართობი იყოს მაქსიმალური და
დააბრუნეთ ეს ფართობი შედეგად.
მაგ: heights = [1,8,6,2,5,4,8,3,7] result= 49. 7x7=49
 */

public class MaxArea {
    public int maxArea(int[] heights) {
        int maxArea = 0;

        int left = 0;
        int right = heights.length - 1;

        while (left < right) {
            int h = Math.min(heights[left], heights[right]);
            int w = right - left;

            int current_area = h * w;
            maxArea = Math.max(maxArea, current_area);

            if (heights[left] < heights[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxArea;
    }

    public static void main(String[] args) {
        int[] heights = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        MaxArea maxArea = new MaxArea();

        int result = maxArea.maxArea(heights);

        System.out.println(Arrays.toString(heights));
        System.out.println(result);
    }

}
