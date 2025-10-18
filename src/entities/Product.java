package entities;

public class Product {
	private String name;
	private double purchaseValue;
	private double saleValue;
	public Product(String name, double purchaseValue, double saleValue) {
		this.name = name;
		this.purchaseValue = purchaseValue;
		this.saleValue = saleValue;
	}
	public String getName() {
		return name;
	}

	public double getPurchaseValue() {
		return purchaseValue;
	}
	public void setPurchaseValue(double purchaseValue) {
		this.purchaseValue = purchaseValue;
	}
	public double getSaleValue() {
		return saleValue;
	}
	public void setSaleValue(double saleValue) {
		this.saleValue = saleValue;
	}

	}
