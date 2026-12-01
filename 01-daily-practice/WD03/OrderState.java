public enum OrderState {
    PAYMENT_PENDING("待支付"),
    PROCESSING("处理中");
    private String name;
    private OrderState(String name) {
        this.name = name;
    }
    public  String getName() {
        return name;
    }
}
