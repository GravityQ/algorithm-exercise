package tuling;

/**
 * 用字符串数组作为井字游戏的游戏板 board。当且仅当在井字游戏过程中，玩家有可能将字符放置成游戏板所显示的状态时，才返回 true。
 * <p>
 * 该游戏板是一个 3 x 3 数组，由字符 " "，"X" 和 "O" 组成。字符 " " 代表一个空位。
 * <p>
 * 以下是井字游戏的规则：
 * <p>
 * 玩家轮流将字符放入空位（" "）中。
 * 第一个玩家总是放字符 “X”，且第二个玩家总是放字符 “O”。
 * “X” 和 “O” 只允许放置在空位中，不允许对已放有字符的位置进行填充。
 * 当有 3 个相同（且非空）的字符填充任何行、列或对角线时，游戏结束。
 * 当所有位置非空时，也算为游戏结束。
 * 如果游戏结束，玩家不允许再放置字符。
 * 示例 1:
 * 输入: board = ["O  ", "   ", "   "]
 * 输出: false
 * 解释: 第一个玩家总是放置“X”。
 * <p>
 * 示例 2:
 * 输入: board = ["XOX", " X ", "   "]
 * 输出: false
 * 解释: 玩家应该是轮流放置的。
 * <p>
 * 示例 3:
 * 输入: board = ["XXX", "   ", "OOO"]
 * 输出: false
 * <p>
 * 示例 4:
 * 输入: board = ["XOX", "O O", "XOX"]
 * 输出: true
 * <p>
 * 来源：力扣（LeetCode）
 * 链接：https://leetcode-cn.com/problems/valid-tic-tac-toe-state
 * 著作权归领扣网络所有。商业转载请联系官方授权，非商业转载请注明出处。
 *
 * @author 齐军林
 * @date 2021/8/31 9:18 上午
 */
public class p42_LeetCode794 {
    public static void main(String[] args) {
        p42_LeetCode794 p = new p42_LeetCode794();
        String[] board = {"XXX","XOO","OO "};
        System.out.println(p.validTicTacToe(board));
    }

    public boolean validTicTacToe(String[] board) {

        //第一类,是否包含X
        //第二类,是否0比X多或者x比0多2
        int xNum = 0;
        int oNum = 0;

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length(); j++) {
                if (board[i].charAt(j) == 'X') {
                    xNum++;
                }
                if (board[i].charAt(j) == 'O') {
                    oNum++;
                }
            }
        }
        if (xNum - oNum != 0 && xNum - oNum != 1) {
            return false;
        }
       int xWin= getWinNum(board, 'X');
       int oWin= getWinNum(board, 'O');
        //第三类,X赢的时候X旗子多1 O赢时相等
        if (xWin > 0 && xNum-oNum!=1) {
            return false;
        }
        if (oWin > 0 && xNum - oNum != 0) {
            return false;
        }
        return true;
    }

    private int getWinNum(String[] board, char s) {
        int winNum = 0;
        // 行
        if (board[0].charAt(0) == board[0].charAt(1) && board[0].charAt(0) == board[0].charAt(2) && board[0].charAt(0) == s) {
            winNum++;
        }
        if (board[1].charAt(0) == board[1].charAt(1) && board[1].charAt(0) == board[1].charAt(2) && board[1].charAt(0) == s) {
            winNum++;
        }
        if (board[2].charAt(0) == board[2].charAt(1) && board[2].charAt(0) == board[2].charAt(2) && board[2].charAt(0) == s) {
            winNum++;
        }
        // 列
        if (board[0].charAt(0) == board[1].charAt(0) && board[0].charAt(0) == board[2].charAt(0) && board[0].charAt(0) == s) {
            winNum++;
        }
        if (board[0].charAt(1) == board[1].charAt(1) && board[0].charAt(1) == board[2].charAt(1) && board[0].charAt(1) == s) {
            winNum++;
        }
        if (board[0].charAt(2) == board[1].charAt(2) && board[0].charAt(2) == board[2].charAt(2) && board[0].charAt(2) == s) {
            winNum++;
        }
        // \方向
        if (board[0].charAt(0) == board[1].charAt(1) && board[0].charAt(0) == board[2].charAt(2) && board[0].charAt(0) == s) {
            winNum++;
        }
        // /方向
        if (board[0].charAt(2) == board[1].charAt(1) && board[0].charAt(2) == board[2].charAt(0) && board[0].charAt(2) == s) {
            winNum++;
        }
        return winNum;
    }
}
