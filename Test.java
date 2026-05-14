import java.time.LocalDate;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public class Test {

    public static void main(String[] args) {

        KitchenLogic cucina = new KitchenLogic();
        IngredientID pasta = new IngredientID("Pasta", "SUP01", LocalDate.of(2026, 5, 20));
        IngredientID latte = new IngredientID("Latte", "SUP02", LocalDate.of(2026, 5, 18));
        IngredientID gamberi = new IngredientID("Gamberi", "SUP03", LocalDate.of(2026, 5, 16));

        StockDetails dettagliPasta = new StockDetails(500, 100, 0.02, false);
        StockDetails dettagliLatte = new StockDetails(50, 100, 0.01, true);
        StockDetails dettagliGamberi = new StockDetails(30, 50, 0.10, true);

        cucina.addIngredient(pasta, dettagliPasta);
        cucina.addIngredient(latte, dettagliLatte);
        cucina.addIngredient(gamberi, dettagliGamberi);

        System.out.println("LISTA SPESA:");
        LinkedList<IngredientID> lista = cucina.generateShoppingList(100);

        for(IngredientID ingrediente : lista) {
            System.out.println(ingrediente);
        }

        System.out.println("\nCONTROLLO ALLERGENI:");

        LinkedList<IngredientID> ingredientiPiatto = new LinkedList<>();

        ingredientiPiatto.add(pasta);
        ingredientiPiatto.add(latte);

        boolean allergeni = cucina.allergensFilter(ingredientiPiatto);

        if(allergeni) {
            System.out.println("ATTENZIONE: presenti allergeni");
        } else {
            System.out.println("Nessun allergene");
        }

        System.out.println("\nPREPARAZIONE PIATTO:");

        Map<IngredientID, Double> ricetta = new HashMap<>();

        ricetta.put(pasta, 200.0);
        ricetta.put(latte, 20.0);

        cucina.prepareDish(ricetta);

        System.out.println("\nMAGAZZINO AGGIORNATO:");

        System.out.println("Pasta:");
        System.out.println(dettagliPasta);

        System.out.println("Latte:");
        System.out.println(dettagliLatte);

    }
}