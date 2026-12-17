//import java.io.*;
//import java.math.*;
//import java.security.*;
//import java.text.*;
//import java.util.*;
//import java.util.concurrent.*;
//import java.util.function.*;
//import java.util.regex.*;
//import java.util.stream.*;
//import static java.util.stream.Collectors.joining;
//import static java.util.stream.Collectors.toList;
//
//class Result {
//
//    /*
//     * Complete the 'runningMedian' function below.
//     *
//     * The function is expected to return a DOUBLE_ARRAY.
//     * The function accepts INTEGER_ARRAY a as parameter.
//     */
//
//    public static List<Double> runningMedian(List<Integer> a) {
//        // Write your code here
//        PriorityQueue<Integer> lowers = new PriorityQueue<>(new Comparator<Integer>() {
//            public int compare(Integer a, Integer b) {
//                return -1 * a.compareTo(b);
//            }
//        });
//        PriorityQueue<Integer> highers = new PriorityQueue<>();
//        List<Double> medians = new ArrayList<>();
//
//        for (int i = 0; i < a.size(); i++) {
//            addNumber(a.get(i), lowers, highers);
//            rebalance(lowers, highers);
//            medians.add(getMedian(lowers, highers));
//        }
//
//        return medians;
//    }
//
//    private static void addNumber(int number, PriorityQueue<Integer> lowers, PriorityQueue<Integer> highers) {
//        if (lowers.size() == 0 || number < lowers.peek()) {
//            lowers.add(number);
//        } else {
//            highers.add(number);
//        }
//    }
//
//    private static void rebalance(PriorityQueue<Integer> lowers, PriorityQueue<Integer> highers) {
//        PriorityQueue<Integer> biggerHeap = lowers.size() > highers.size() ? lowers : highers;
//        PriorityQueue<Integer> smallerHeap = lowers.size() > highers.size() ? highers : lowers;
//
//        if (biggerHeap.size() - smallerHeap.size() >= 2) {
//            smallerHeap.add(biggerHeap.poll());
//        }
//    }
//
//    private static double getMedian(PriorityQueue<Integer> lowers, PriorityQueue<Integer> highers) {
//        PriorityQueue<Integer> biggerHeap = lowers.size() > highers.size() ? lowers : highers;
//        PriorityQueue<Integer> smallerHeap = lowers.size() > highers.size() ? highers : lowers;
//
//        if (biggerHeap.size() == smallerHeap.size()) {
//            return ((double)biggerHeap.peek() + smallerHeap.peek()) / 2;
//        } else {
//            return biggerHeap.peek();
//        }
//    }
//
//}
//
//public class Solution {
//    public static void main(String[] args) throws IOException {
//        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
//        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));
//
//        int aCount = Integer.parseInt(bufferedReader.readLine().trim());
//
//        List<Integer> a = IntStream.range(0, aCount).mapToObj(i -> {
//                    try {
//                        return bufferedReader.readLine().replaceAll("\\s+$", "");
//                    } catch (IOException ex) {
//                        throw new RuntimeException(ex);
//                    }
//                })
//                .map(String::trim)
//                .map(Integer::parseInt)
//                .collect(toList());
//
//        List<Double> result = Result.runningMedian(a);
//
//        bufferedWriter.write(
//                result.stream()
//                        .map(Object::toString)
//                        .collect(joining("\n"))
//                        + "\n"
//        );
//
//        bufferedReader.close();
//        bufferedWriter.close();
//    }
//}