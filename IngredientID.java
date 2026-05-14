import java.time.LocalDate;
import java.util.Objects;

public class IngredientID {
    private String name;
    private String supplierCode;
    LocalDate expirationDate;

    public IngredientID(String name, String supplierCode, LocalDate expirationDate) {
        this.name = name;
        this.supplierCode = supplierCode;
        this.expirationDate = expirationDate;
    }

    @Override
    public String toString() {
        return "IngredientID{" +
                "name='" + name + '\'' +
                ", supplierCode='" + supplierCode + '\'' +
                ", expirationDate=" + expirationDate +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        IngredientID that = (IngredientID) o;
        return Objects.equals(name, that.name) && Objects.equals(supplierCode, that.supplierCode) && Objects.equals(expirationDate, that.expirationDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, supplierCode, expirationDate);
    }
}
