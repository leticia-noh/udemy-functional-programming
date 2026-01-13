package programming;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public class FP05CreatingStreams {

    public static void main(String[] args) {

        System.out.println("Creating a simple stream:");
        Stream.of(1, 2, 3, 4, 5, 6, 7).forEach(System.out::println);

        System.out.println();

        // STREAM PRIMITIVA
        System.out.print("Creating a primitive stream and calculating its sum: ");
        int[] numbers = {1, 2, 3, 4, 5, 6, 7};

        IntStream stream = Arrays.stream(numbers);
        System.out.println(stream.sum());

        System.out.println();

        // STREAM A PARTIR DE UM RANGE
        System.out.println("Creating a stream from a range of numbers:");
        IntStream streamRange = IntStream.range(1, 10);
        streamRange.forEach(System.out::println);

        System.out.println();

        System.out.println("Creating a stream from a closed range of numbers:");
        IntStream streamRangeClosed = IntStream.rangeClosed(1, 10);
        streamRangeClosed.forEach(System.out::println);

        System.out.println();

        // ITERATE
        System.out.println("Creating a stream with iterate method:");
        IntStream streamIterate = IntStream.iterate(1, e -> e + 2)
                .limit(10);
        streamIterate.forEach(System.out::println);

        System.out.println();

        System.out.println("Creating an even stream with iterate method:");
        IntStream streamIterate2 = IntStream.iterate(2, e -> e + 2)
                .limit(10);

        int sum = streamIterate2.peek(System.out::println)
                .sum();

        System.out.println();

        System.out.print("Sum of the numbers in the even stream: ");
        System.out.println(sum);

        System.out.println();

        System.out.println("Creating a stream with powers of two:");
        IntStream streamIterate3 = IntStream.iterate(2, e -> e * 2)
                .limit(10);
        streamIterate3.forEach(System.out::println);

        System.out.println();

        // BIG INTEGER
        System.out.print("50! = ");
        System.out.println(LongStream.rangeClosed(1,50)
                .mapToObj(BigInteger::valueOf)
                .reduce(BigInteger.ONE, BigInteger::multiply));


    }
}
