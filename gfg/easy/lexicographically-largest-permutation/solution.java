class Solution {
    public ArrayList<Integer> largestPermutation(int[] arr) {
       ArrayList<Integer>result = new ArrayList<>();
       int n = arr.length;
       result.add(arr[0]);
       for(int i=1;i<n;i++){
           if (arr[i] < result.get(0)){
               result.add(arr[i]);
           }
            else{
                result.add(0, arr[i]);
            }
       }
    return result;
    }
}