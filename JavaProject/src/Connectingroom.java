class Connectingroom extends Room {
    private static final double ADDITIONAL_CHARGE = 50; 
    public Connectingroom(String customerName, int nights) {
        super(customerName, nights, 150); 
    }

    @Override
    public double calculateCost() {
        return (super.stay * super.baseRate) + ADDITIONAL_CHARGE; 
    }
}