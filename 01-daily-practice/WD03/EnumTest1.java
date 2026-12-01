public class EnumTest1 {
    public static void main(String[] args) {
        OrderState paymentPending = OrderState.PAYMENT_PENDING;
//        System.out.println(paymentPending.getName());
        switch (paymentPending) {
            case PAYMENT_PENDING -> System.out.println("待支付状态");

            case PROCESSING ->  System.out.println("处理中状态");

        }

    }
}
