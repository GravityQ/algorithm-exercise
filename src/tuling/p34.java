package tuling;

/**
 * 给一个n*n的矩阵isConnected,其中isConnected[i][j]=1,表示第i个城市和第j个城市直接相连,isConnected[i][j]=0表示不直接相连
 * 省份表示一组直接或间接相连的城市,求省份的个数
 * * @author 齐军林
 *
 * @date 2021/8/2 5:24 下午
 */
public class p34 {
    public static void main(String[] args) {
        int[][] isConnected = {{1, 1, 0, 0}, {1, 1, 0, 0}, {0, 0, 1, 0}, {0, 0, 0, 1}};
        int[][] isConnected1 = {{1, 0, 0}, {0, 1, 0}, {0, 0, 1}};
        p34 p = new p34();
        System.out.println(p.getProvince(isConnected));
        System.out.println(p.getProvince(isConnected1));
    }

    int getProvince(int[][] cities) {
        int province = 0;
        int nums = cities.length;
        //这个城市是否被扫描过
        boolean[] isVisited = new boolean[nums];
        for (int i = 0; i < nums; i++) {
            // 如果这个城市没有扫描过,省份+1,扫描跟该城市相连的城市
            if (!isVisited[i]) {
//                dfs(i,isVisited,cities);
                bfs(i, isVisited, cities);
                province++;
            }

        }
        return province;
    }

    private void bfs(int i, boolean[] isVisited, int[][] cities) {
        for (int j = i + 1; j < cities.length; j++) {
            // 两个城市是相连的
            if (cities[i][j] == 1 && !isVisited[j]) {
                isVisited[j] = true;
                dfs(j, isVisited, cities);
            }
        }
    }

    /**
     * 从第i个城市开始遍历
     *
     * @param i
     * @param isVisited
     * @param cities
     */
    private void dfs(int i, boolean[] isVisited, int[][] cities) {
        for (int j = i + 1; j < cities.length; j++) {
            // 两个城市是相连的
            if (cities[i][j] == 1 && !isVisited[j]) {
                isVisited[j] = true;
                dfs(j, isVisited, cities);
            }
        }
    }
}
