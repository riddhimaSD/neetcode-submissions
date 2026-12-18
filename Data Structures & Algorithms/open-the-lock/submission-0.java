
class Solution {
    public int openLock(String[] deadends, String target) {
        Set<String> dead = new HashSet<>();

        for (String s : deadends) {
            dead.add(s);
        }

        if (dead.contains("0000")) return -1;

        Queue<String> q = new LinkedList<>();
        q.offer("0000");

        Set<String> vis = new HashSet<>();
        vis.add("0000");

        int[] moves = {1000, 100, 10, 1};
        int ans = 0;

        while (!q.isEmpty()) {
            int size = q.size();

            for (int i = 0; i < size; i++) {
                String code = q.poll();

                if (code.equals(target)) return ans;

                int num = Integer.parseInt(code);

                for (int k = 0; k < 4; k++) {
                    // Add 1
                    if (code.charAt(k) == '9')
                        num -= 9 * moves[k];
                    else
                        num += moves[k];

                    String new_code = String.format("%04d", num);

                    if (!dead.contains(new_code) && !vis.contains(new_code)) {
                        q.offer(new_code);
                        vis.add(new_code);
                    }

                    num = Integer.parseInt(code);

                    // Subtract 1
                    if (code.charAt(k) == '0')
                        num += 9 * moves[k];
                    else
                        num -= moves[k];

                    new_code = String.format("%04d", num);

                    if (!dead.contains(new_code) && !vis.contains(new_code)) {
                        q.offer(new_code);
                        vis.add(new_code);
                    }

                    num = Integer.parseInt(code);
                }
            }

            ans++;
        }

        return -1;
    }
}
