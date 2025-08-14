package interview;

/**
 * 工作中实际用到的替换敏感词
 *
 * @author 齐军林
 * @date 2021/11/15 6:47 下午
 */
public class ReplaceBlack {

    public static void main(String[] args) {

//        String str = "虚；；；拟‘货’】】币";
        String str = "简介： 虚？》〉》？拟；；；；。货+++；币 喊你 虚拟。。。。/资产，，，，，虚；；虚；；；拟‘货’】】币，，，项项目；；；；推-----荐";

        String pattern = "虚拟货币";
        String ex = ",;？》；：〉。+/‘】-，’";
        String s = new ReplaceBlack().replaceBlack(str, pattern, ex);
        System.out.println(s);

    }

    public String replaceBlack(String str, String pattern, String ex) {
        if (str.length() < pattern.length()) {
            return str;
        }
        int i = 0;
        int j = 0;
        int k = 0;
        char[] chars = str.toCharArray();
        // 定义一个数组,把字符串中包含特殊字符的位置设置成true
        boolean[] e = new boolean[str.length()];
        outer:
        while (j < str.length()) {
            // 第一步判断当前字符是否是特殊字符
            inner:
            for (char c : ex.toCharArray()) {
                if (c == str.charAt(j)) {
                    e[j] = true;
                    j++;
                    continue outer;
                }
            }
            // 判断是否相同
            if (str.charAt(j) == pattern.charAt(k)) {
                // 是否找到最后一个
                if (k == pattern.length() - 1) {
                    //如果是,替换成*
                    for (int n = i; n <= j; n++) {
                        if (!e[n]) {
                            chars[n] = '*';
                        }
                    }
                    i++;
                    j = i;
                    k = 0;
                } else {
                    j++;
                    k++;
                }
            } else {
                i++;
                j = i;
                k = 0;
            }
        }
        return new String(chars);
    }
}
