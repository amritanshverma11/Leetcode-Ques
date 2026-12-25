
class Solution {
    public int flipLights(int n, int presses) {

        n = Math.min(n, 6);

        Set<Integer> set = new HashSet<>();
        set.add((1 << n) - 1);

        for (int p = 0; p < presses; p++) {

            Set<Integer> next = new HashSet<>();

            for (int mask : set) {

                next.add(mask ^ ((1 << n) - 1));

                int even = 0, odd = 0, three = 0;

                for (int i = 0; i < n; i++) {
                    if ((i + 1) % 2 == 0)
                        even |= (1 << i);
                    else
                        odd |= (1 << i);

                    if ((i + 1) % 3 == 1)
                        three |= (1 << i);
                }

                next.add(mask ^ even);
                next.add(mask ^ odd);
                next.add(mask ^ three);
            }

            set = next;
        }

        return set.size();
    }
}
