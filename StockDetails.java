public class StockDetails {
    private double quantity;
    private double soglia;
    private double unitCost;
    private boolean isAllergen;

    public StockDetails(double quantity, double soglia, double unitCost, boolean isAllergen) {
        this.quantity = quantity;
        this.soglia = soglia;
        this.unitCost = unitCost;
        this.isAllergen = isAllergen;
    }

    public double getQuantity() {
        return quantity;
    }

    public boolean isAllergen() {
        return isAllergen;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "StockDetails{" +
                "quantity=" + quantity +
                ", soglia=" + soglia +
                ", unitCost=" + unitCost +
                ", isAllergen=" + isAllergen +
                '}';
    }
}
