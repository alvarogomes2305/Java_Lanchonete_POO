
public class Main {

	public static void main(String[] args) {
        System.out.println();
        
        Item item1 = new Item("\nChocolate Branco Laka Oreo", 8.99, 1);
        Item item2 = new Item("\nBombom Ouro Branco", 2.99, 2);
        Item item3 = new Item("\nCoca-Cola", 5.99, 3);
        Item item4 = new Item("\nGuarana", 4.99, 4);
        
        Carrinho c = new Carrinho();
        
        c.adicionarItem(item1);
        c.adicionarItem(item2);
        c.adicionarItem(item3);
        c.adicionarItem(item4);
        
        c.removerItem(4);
        c.adicionarItem(item3);
        
        c.calcularPreco();
	}

}
