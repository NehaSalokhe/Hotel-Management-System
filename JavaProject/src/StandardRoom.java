class StandardRoom extends Room {
    public StandardRoom(String customerName, int nights) {
        super(customerName, nights, 100); 
    }

    @Override
    public double calculateCost() {
        return super.stay * super.baseRate; 
    }
}
