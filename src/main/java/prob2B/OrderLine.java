package prob2B;

public class OrderLine {
    public class OrderLine {
        private Order order;


        public OrderLine(Order order) {
            if (order == null) {
                throw new IllegalArgumentException("OrderLine requires a non-null Order.");
            }
            this.order = order;
            order.addOrderLine(this);
        }


        public OrderLine() {
        }

        void setOrderInternal(Order order) {
            this.order = order;
        }

        public Order getOrder() {
            return order;
        }

        @Override
        public String toString() {
            String ordNum = (order != null) ? order.getOrderNum() : "unassigned";
            return "OrderLine{orderNum='" + ordNum + "'}";
        }
    }
}
