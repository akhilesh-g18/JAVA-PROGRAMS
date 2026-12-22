//package StreamApis;
//
//import java.util.stream.*;
//public class StreamGenerate {
//	public static void main(String[] args) {
//		Stream.generate(() -> 1).limit(6).forEach(System.out::println);
//	}
//}


package StreamApis;

import java.util.stream.*;
import java.util.concurrent.atomic.AtomicInteger;

public class StreamGenerate {

    public static void main(String[] args) {

        AtomicInteger num = new AtomicInteger(1);

        Stream.generate(() -> num.getAndIncrement())
              .limit(6)
              .forEach(System.out::println);
    }
}


//package StreamApis;
//
//import java.util.stream.*;
//import java.util.concurrent.atomic.AtomicInteger;
//
//public class StreamGenerate {
//
//    public static void main(String[] args) {
//
//        AtomicInteger num = new AtomicInteger(1);
//
//        Stream.generate(() -> num.getAndAdd(32))
//              .limit(6)
//              .forEach(System.out::println);
//    }
//}