// import java.util.*;
// class Solution {
//     public int[] dailyTemperatures(int[] n) {
//         ArrayList<Integer> v = new ArrayList<>();
//         Stack<int[]>  s = new Stack<>();

//         for(int i = n.length - 1 ; i >= 0 ; i-- ){
//             while(!s.isEmpty() && s.peek()[0] <= n[i]){
//                 s.pop();
//             }
//             v.add(s.isEmpty() ? -1 : s.peek()[1]);
//             s.push(new int[] {n[i] , i});
//         }
//         Collections.reverse(v);
//         int[] ans = new int[n.length];
//         for(int i = 0 ; i < v.size();i++){
//             if(v.get(i)!=1) ans[i] = v.get(i) - i;
//         }
//         return ans;
//     }
// }



import java.util.*;

class Solution {
    public int[] dailyTemperatures(int[] arr) {
        ArrayList<Integer> v = new ArrayList<>();           // garam din ka INDEX
        Stack<int[]> s = new Stack<>();                     // {value, index}

        for (int i = arr.length - 1; i >= 0; i--) {         // right se left
            while (!s.isEmpty() && s.peek()[0] <= arr[i]) { // thande ya barabar
                s.pop();                                    // hatao
            }
            v.add(s.isEmpty() ? -1 : s.peek()[1]);          // index lo
            s.push(new int[]{arr[i], i});                   // value + index daalo
        }

        Collections.reverse(v);                             // seedha karo

        int[] ans = new int[arr.length];                    // LeetCode ko array chahiye
        for (int i = 0; i < v.size(); i++) {
            if (v.get(i) != -1) ans[i] = v.get(i) - i;      // kitne din baad
        }
        return ans;
    }
}