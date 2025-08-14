package java8.stream;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @author qijunlin
 * @date 2022/2/9 10:10 PM 周三
 */
public class StreamTest {
    public static void main(String[] args) {
        Map<String, Set<Integer>> prodMap = getList().stream().collect(Collectors.groupingBy(Product::getCategory, Collectors.mapping(Product::getNum, Collectors.toSet())));
        StringBuilder builder = new StringBuilder();
        prodMap.forEach((k,v)->{
            builder.append(k).append(":").append(v);});
        System.out.println(builder.toString());
    }

    private static ArrayList<Product> getList() {
        Product prod1 = new Product(1L, 1, new BigDecimal("15.5"), "面包", "零食");
        Product prod2 = new Product(2L, 2, new BigDecimal("20"), "饼干", "零食");
        Product prod3 = new Product(3L, 3, new BigDecimal("30"), "月饼", "零食");
        Product prod4 = new Product(4L, 3, new BigDecimal("10"), "青岛啤酒", "啤酒");
        Product prod5 = new Product(5L, 10, new BigDecimal("15"), "百威啤酒", "啤酒");
        ArrayList<Product> prodList = new ArrayList<>();
        prodList.add(prod1);
        prodList.add(prod2);
        prodList.add(prod3);
        prodList.add(prod4);
        prodList.add(prod5);
        return prodList;
    }
}
