package tobyspring.hellospringdev;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

// 이 프로젝트의 구성정보를 가진 팩토리다 라는걸 알리기 위해 어노테이션을 달아야한다.
// 구성정보 : 빈 클래스, 의존관계
@Configuration
@ComponentScan
public class ObjectFactory {
    /*@Bean
    public PaymentService paymentService() {
        return new PaymentService(exRateProvider());
    }

    //bean을 만드는 메소드다 라는걸 나타내는 bean 어노테이션
    @Bean
    public ExRateProvider exRateProvider() {
        return new SimpleExRateProvider();
    }*/
}
