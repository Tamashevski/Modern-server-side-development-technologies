package by.khaltura.lab5.repository.specification;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

// Повторная подача отозванного отклика: новые цена, срок и текст
public class BidReactivation implements Parameter {

    private final BigDecimal price;
    private final LocalDate deadline;
    private final String text;
    private final int bidId;

    public BidReactivation(BigDecimal price, LocalDate deadline, String text, int bidId) {
        this.price = price;
        this.deadline = deadline;
        this.text = text;
        this.bidId = bidId;
    }

    @Override
    public List<Object> getParameters() {
        return Arrays.asList(price, deadline, text, bidId);
    }
}
