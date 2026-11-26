package by.khaltura.lab5.repository.specification;

import java.util.Arrays;
import java.util.List;

import by.khaltura.lab5.model.BidStatus;

// Смена состояния отклика
public class BidStatusChange implements Parameter {

    private final BidStatus status;
    private final int bidId;

    public BidStatusChange(BidStatus status, int bidId) {
        this.status = status;
        this.bidId = bidId;
    }

    @Override
    public List<Object> getParameters() {
        return Arrays.asList(status.name(), bidId);
    }
}
