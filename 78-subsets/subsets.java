class Solution {
    public void solve(int i, int[] arr, ArrayList<Integer> curr, List<List<Integer>> ans){
        if(i == arr.length) {
            ans.add(new ArrayList<>(curr));
            return;
        }
        curr.add(arr[i]);
        solve(i+1, arr,curr,ans);
        curr.remove(curr.size()-1);
        solve(i+1,arr,curr,ans);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> curr = new ArrayList<>();
        solve(0,nums,curr,ans);
        return ans;
    }
}