package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Product;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Serao digitados dados de quantos produtos? ");
		int n = sc.nextInt();
		Product [] vect = new Product[n];

		for (int i=0; i<n; i++) {
			System.out.println("Produto " + (i+1) + ":");
			System.out.print("Nome: ");
			sc.nextLine();
			String name = sc.nextLine();
			System.out.print("Preço de compra: ");
			double purchaseValue = sc.nextDouble();
			System.out.print("Preço de venda: ");
			double saleValue = sc.nextDouble();
			vect[i]= new Product(name, purchaseValue, saleValue);
			
		}
		int a = 0, b=0, c=0; //valores referentes a menos de 10%, de 10 a 20 e maior que 20%
		double totalPurchase = 0, totalSale = 0;
		for (int i =0; i<n; i++) {
			totalPurchase += vect[i].getPurchaseValue();
			totalSale += vect[i].getSaleValue();
			double percentage = (vect[i].getSaleValue()/vect[i].getPurchaseValue()*100)-100;
			if (percentage > 20.0) {
				a++;
			} else if (percentage > 10.0) {
				b++;
			}else {
				c++;
			}
		}
		
		System.out.println("\nRELATORIO:");
		System.out.println("Lucro abaixo de 10%: "+ c);
		System.out.println("Lucro entre 10% e 20%: "+ b);
		System.out.println("Lucro acima de 20%: "+ a);
		System.out.printf("Valor total de  compra: %.2f%n", totalPurchase);
		System.out.printf("Valor total de  venda: %.2f%n", totalSale);
		System.out.printf("Lucro total: %.2f%n", (totalSale - totalPurchase));
		
		
		
		
		
		
		sc.close();
	}

}
