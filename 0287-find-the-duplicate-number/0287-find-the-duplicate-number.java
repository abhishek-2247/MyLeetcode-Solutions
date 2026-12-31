class Solution {
    public int findDuplicate(int[] nums) {
        int []arr = nums;
        Arrays.sort(arr);

        int l=0;
        int r = 1;
        while(r < arr.length){
            if(arr[l] == arr[r])
                return arr[l];
            l++;
            r++;
        }
        return 0;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna