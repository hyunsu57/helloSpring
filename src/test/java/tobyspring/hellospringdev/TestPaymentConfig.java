package tobyspring.hellospringdev;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tobyspring.hellospringdev.exrate.ExRateProvider;
import tobyspring.hellospringdev.payment.ExRateProviderStub;
import tobyspring.hellospringdev.payment.PaymentService;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;

@Configuration
public class TestPaymentConfig {
    @Bean
    public PaymentService paymentService() {
        return new PaymentService(exRateProvider(), clock());
    }

    //bean을 만드는 메소드다 라는걸 나타내는 bean 어노테이션
    @Bean
    public ExRateProvider exRateProvider() {
        return new ExRateProviderStub(BigDecimal.valueOf(1_000));
    }

    @Bean
     public Clock clock() {
        return Clock.fixed(Instant.now(), ZoneId.systemDefault());
    }
}
