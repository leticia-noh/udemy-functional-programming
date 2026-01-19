package programming;

import java.util.stream.LongStream;

public class FP08Parallelizing {

    public static void main(String[] args) {

        System.out.println("Sem paralelização:");

        long time = System.currentTimeMillis();

        System.out.println(LongStream.range(0, 1000000000).sum());

        System.out.println("Tempo: " + (System.currentTimeMillis() - time));

        System.out.println();

        System.out.println("Com paralelização:");

        time = System.currentTimeMillis();

        System.out.println(LongStream.range(0, 1000000000).parallel().sum());

        System.out.println("Tempo: " + (System.currentTimeMillis() - time));


    }
}
