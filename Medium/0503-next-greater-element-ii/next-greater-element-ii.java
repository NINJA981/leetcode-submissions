class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int res[] = new int[n];
        Arrays.fill(res,-1);
        Deque<Integer> Stack = new ArrayDeque<>();
        for(int i = 0 ; i<2*n ;i++){
            int index = i%n;
            while (!Stack.isEmpty() &&
       nums[index] > nums[Stack.peek()]) {

    res[Stack.pop()] = nums[index];
}
if (i < n) {
    Stack.push(index);
}
        }
        return res;

        
    }
}