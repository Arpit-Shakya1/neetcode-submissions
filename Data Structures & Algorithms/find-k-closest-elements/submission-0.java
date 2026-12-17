

class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
      List<Integer> list = new ArrayList<>();

        for (int num : arr) {
            list.add(num);
        }

        Collections.sort(list, (a, b) -> {
            int d1 = Math.abs(a - x);
            int d2 = Math.abs(b - x);

            if (d1 != d2) {
                return d1 - d2;
            }
          return a - b;
        });

        List<Integer> ans = new ArrayList<>();
         for (int i = 0; i < k; i++) {
            ans.add(list.get(i));
        }

        Collections.sort(ans);
         return ans;
    }
}
