package tobyspring.hellospringdev;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

//Sort 클래스를 테스트할 테스트클래스
public class SortTest {

    Sort sort;
    @BeforeEach
    void beforeEach() {
        this.sort = new Sort();
        System.out.println(this);
        // 각 실행마다 새로운 인스턴스가 생성된다. 왜냐하면 같은 인스턴스를 생성하여 테스트시 문제가 발생되는것을 방지하기위해 새로운 인스턴스가 생성되도록
        // junit 에서 설정되어있다. 
    }
    @Test
    void sort() {
        // 준비 (given)
        //Sort sort = new Sort();

        // 실행 (when)
        List<String> list = sort.sortByLength(Arrays.asList("aa", "b"));

        // 검증
        Assertions.assertThat(list).isEqualTo(List.of("b", "aa"));
    }

    @Test
    void sort3() {

        // 실행 (when)
        List<String> list = sort.sortByLength(Arrays.asList("aa", "ccc", "b"));

        // 검증
        Assertions.assertThat(list).isEqualTo(List.of("b", "aa", "ccc"));
    }

    @Test
    void sortAlreadySorted() {

        // 실행 (when)
        List<String> list = sort.sortByLength(Arrays.asList("b", "aa", "ccc"));

        // 검증
        Assertions.assertThat(list).isEqualTo(List.of("b", "aa", "ccc"));
    }

    //@Test
    void sortError() {


        // 실행 (when)
        List<String> list = sort.sortByLength(Arrays.asList("b", "aa", "ccc"));

        // 검증
        Assertions.assertThat(list).isEqualTo(List.of("dd", "aa", "ccc"));
    }

}
