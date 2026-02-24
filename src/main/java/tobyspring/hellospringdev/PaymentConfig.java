package tobyspring.hellospringdev;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tobyspring.hellospringdev.exrate.CachedExRateProvider;
import tobyspring.hellospringdev.exrate.ExRateProvider;
import tobyspring.hellospringdev.exrate.WebApiExRateProvider;
import tobyspring.hellospringdev.payment.PaymentService;

import java.time.Clock;

// 이 프로젝트의 구성정보를 가진 팩토리다 라는걸 알리기 위해 어노테이션을 달아야한다.
// 구성정보 : 빈 클래스, 의존관계
@Configuration
public class PaymentConfig {
    @Bean
    public PaymentService paymentService() {
        return new PaymentService(exRateProvider(), clock());
    }

    //bean을 만드는 메소드다 라는걸 나타내는 bean 어노테이션
    @Bean
    public ExRateProvider exRateProvider() {
        return new WebApiExRateProvider();
    }

    @Bean
    public ExRateProvider cachedExRateProvider() {
        return new CachedExRateProvider(cachedExRateProvider());
    }

    @Bean
    public Clock clock() {
        return Clock.systemDefaultZone();
    }
}
