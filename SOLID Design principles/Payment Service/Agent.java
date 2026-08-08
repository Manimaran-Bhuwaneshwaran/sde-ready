class Agent implements PaymentMethod {
    public void initiatePayment(int amount, String creditor) {
        System.out.format("\nPaying %d to %s through %s.\n", amount, creditor, this.getClass().getSimpleName());
    }
}