package tobyspring.hellospringdev.payment;

import org.springframework.stereotype.Component;
import tobyspring.hellospringdev.exrate.ExRateProvider;

import java.io.IOException;
import java.math.BigDecimal;

@Component
public class ExRateProviderStub implements ExRateProvider {
    private BigDecimal exRate;
    public ExRateProviderStub(BigDecimal exRate) {
        this.exRate = exRate;
    }

    @Override
    public BigDecimal getExRate(String currency) throws IOException {
        return exRate;
    }

    public BigDecimal getExRate() {
        return exRate;
    }

    public void setExRate(BigDecimal exRate) {
        this.exRate = exRate;
    }
}
