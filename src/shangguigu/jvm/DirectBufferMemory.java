package shangguigu.jvm;

import java.nio.ByteBuffer;

/**
 * @author 齐军林
 * @date 2021/7/19 9:46 上午
 */
public class DirectBufferMemory {
    public static void main(String[] args) {
        System.out.println(sun.misc.VM.maxDirectMemory()/1024/1024);

        ByteBuffer b =  ByteBuffer.allocateDirect(600*1024*1024);

    }
}
