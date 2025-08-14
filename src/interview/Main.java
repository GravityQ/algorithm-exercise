package interview;
// fixme 有问题
// 求两个字符串大整数的和
public class Main {
    public static void main(String[] args) {
        //Scanner in = new Scanner(System.in);
        //int a = in.nextInt();
        //System.out.println(a);
        System.out.println(solution("199999999", "399876"));
    }
    public static String solution(String s1,String s2){
        int m=0;
        int i=1;
        char[] l1=s1.toCharArray();
        char[] l2=s2.toCharArray();
        int c=Math.min(l1.length,l2.length);
        StringBuilder result=new StringBuilder();
        while(c>=i){
            Integer n=l1[l1.length-i]+l2[l2.length-i]+m;
            result.append(n%10);
            m=n/10;
            i++;
        }
        while (l1.length>=i){
            Integer n=Integer.valueOf(l1[l1.length-i])+m;
            result.append(n%10);
            i++;
        }
        while (l2.length>=i){
            Integer n=Integer.valueOf(l1[l1.length-i])+m;
            result.append(n%10);
            i++;
        }
        return result.reverse().toString();
                
    }
}