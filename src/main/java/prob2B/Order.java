package prob2B;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {
    private String orderNum;
    private List<OrderLine> orderLines = new ArrayList<>();


    public Order(String orderNum, OrderLine firstLine) {
        if (firstLine == null) {
            throw new IllegalArgumentException("An Order must have at least one OrderLine (1..*).");
        }
        this.orderNum = orderNum;
        addOrderLine(firstLine);
    }

    public String getOrderNum() {
        return orderNum;
    }

    public List<OrderLine> getOrderLines() {
        return Collections.unmodifiableList(orderLines);
    }

    public void addOrderLine(OrderLine line) {
        if (line == null) {
            throw new IllegalArgumentException("OrderLine cannot be null.");
        }
        if (!orderLines.contains(line)) {
            orderLines.add(line);
        }
        if (line.getOrder() != this) {
            line.setOrderInternal(this);
        }
    }

    @Override
    public String toString() {
        return "Order{orderNum='" + orderNum + "', lineCount=" + orderLines.size() + "}";
    }
}