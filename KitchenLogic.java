import java.util.*;

public class KitchenLogic {
    private HashMap<IngredientID, StockDetails> stock;

    public KitchenLogic() {
        stock = new HashMap<>();
    }

    public void addIngredient(IngredientID ingrediente, StockDetails dettagli) {
        stock.put(ingrediente, dettagli);
    }

    public LinkedList<IngredientID> generateShoppingList(double threshold) {

        LinkedList<IngredientID> listaSpesa = new LinkedList<>();

        for(Map.Entry<IngredientID, StockDetails> elemento : stock.entrySet()) {

            IngredientID ingrediente = elemento.getKey();

            StockDetails dettagli = elemento.getValue();

            if(dettagli.getQuantity() < threshold) {

                listaSpesa.add(ingrediente);

            }
        }

        return listaSpesa;
    }

    public boolean allergensFilter(LinkedList<IngredientID> ingredientiPiatto) {

        for(IngredientID ingrediente : ingredientiPiatto) {

            if(stock.containsKey(ingrediente)) {

                StockDetails dettagli = stock.get(ingrediente);

                if(dettagli.isAllergen()) {

                    return true;

                }
            }
        }

        return false;
    }

    public void prepareDish(Map<IngredientID, Double> recipe) {

        for(Map.Entry<IngredientID, Double> elemento : recipe.entrySet()) {

            IngredientID ingrediente = elemento.getKey();

            double quantitaNecessaria = elemento.getValue();

            if(stock.containsKey(ingrediente)) {

                StockDetails dettagli = stock.get(ingrediente);

                double quantitaAttuale = dettagli.getQuantity();

                dettagli.setQuantity(quantitaAttuale - quantitaNecessaria);
            }
        }
    }
}
