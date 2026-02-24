package tobyspring.hellospringdev.payment;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import tobyspring.hellospringdev.TestPaymentConfig;

import java.io.IOException;
import java.math.BigDecimal;


@ExtendWith(SpringExtension.class)// jnuit에서 아래 기능을 사용하려면 이것을 먼저 선언해야한다
@ContextConfiguration(classes = TestPaymentConfig.class)    // 구성정보를 미리 읽을 수있게 설정하여 스프링컨테이너를 만든다
class PaymentServiceSpringTest {

    //@Autowired BeanFactory beanFactory;
    @Autowired
    PaymentService paymentService;
    @Autowired
    ExRateProviderStub exRateProviderStub;  // 이건 에러가 아니다. 잘돌아가는 코드다. 인텔리j에서 못찾는것

    @Test
    @DisplayName("prepare 메소드가 요구사항 3가지를 잘 충족했는지 검증")
    void prepare() throws IOException {
        //PaymentService paymentService = beanFactory.getBean(PaymentService.class);
asdasd
        Payment payment = paymentService.prepare(1L, "USD", BigDecimal.TEN);
        Assertions.assertThat(payment.getExRate()).isEqualByComparingTo(BigDecimal.valueOf(1_000));

        exRateProviderStub.setExRate(BigDecimal.valueOf(500));
        Payment payment2 = paymentService.prepare(1L, "USD", BigDecimal.TEN);
        Assertions.assertThat(payment2.getExRate()).isEqualByComparingTo(BigDecimal.valueOf(500));
    }

}