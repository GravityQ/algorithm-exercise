package interview;

/**
 * {"a": "value", "b": true, "c": 1} 解析成Map，不要用String # split方法，不要用第三方库
 *
 * @author 齐军林
 * @date 2021/11/10 1:32 下午
 */
public class XMLAY {

    //    public HashMap solution(String value) {
//        HashMap<String, String> map = new HashMap<>();
//        value = value.replace("{", "");
//        value = value.replace("}", "");
//        int left=0;
//        int right = value.indexOf(",", left);
//        while () {
//            String kv = value.substring(left, right);
//            int index= kv.indexOf(":");
//            String k = kv.substring(0,index );
//            k = k.replace("\"", "");
//            String v = kv.substring(index);
//            v = v.replace("\"", "");
//        }
//
//    }

    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6,7};
        int solution = new XMLAY().solution(array, 3);
        System.out.println(solution);
    }
    public int solution(int[] array, int k) {
        int left = 0;
        int right = array.length-1;

        while (left <= right) {
            int index = (left + right) / 2;
            if (array[index] == k) {
                return index;
            }
            if (array[index] < k) {
                left = index+1;
            } else {
                right = index-1;
            }

        }
        return -1;
    }

}
