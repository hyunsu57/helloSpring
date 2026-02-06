package tobyspring.hellospringdev;

import java.util.*;

public class Sort {

    public List<String> sortByLength(List<String> list) {
        list.sort((o1, o2) -> o1.length() - o2.length());
        return list;
    }

    // 전략 패턴이 적용된 예시
    // collections 의 sort가 전형적인 전략패턴이 들어간 기능이다.
    /*public static void main(String[] args) {
        List<String> scores = Arrays.asList("z", "jaba", "java", "Spring", "t", "a");
        Collections.sort(scores, (o1, o2) -> o1.length() - o2.length());
        scores.forEach(System.out::println);
    }*/
}
