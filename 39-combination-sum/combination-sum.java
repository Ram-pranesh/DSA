class Solution {
    public void solve(int i, int[] arr, List<Integer> curr, List<List<Integer>> ans, int target ){
       if(target == 0){
            ans.add(new ArrayList<>(curr));
            return;
       }
       if(target<0 || i == arr.length) return;

        curr.add(arr[i]);
        solve(i, arr, curr, ans, target-arr[i]);

        curr.remove(curr.size()-1);
        solve(i+1, arr,curr, ans, target);

    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        solve(0, candidates,curr,ans, target);
        return ans;
    }
}