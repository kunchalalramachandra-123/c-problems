
import java.util.*;

class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> ans = new ArrayList<>();
        solve(s, 0, 0, "", ans);
        return ans;
    }

    void solve(String s, int index, int count,
               String ip, List<String> ans) {

        if (count == 4) {
            if (index == s.length()) {
                ans.add(ip.substring(0, ip.length() - 1));
            }
            return;
        }

        for (int len = 1; len <= 3; len++) {
            if (index + len > s.length())
                break;

            String part = s.substring(index, index + len);

            if (part.length() > 1 && part.charAt(0) == '0')
                break;

            int num = Integer.parseInt(part);

            if (num > 255)
                break;

            solve(s, index + len, count + 1,
                  ip + part + ".", ans);
        }
    }
}
