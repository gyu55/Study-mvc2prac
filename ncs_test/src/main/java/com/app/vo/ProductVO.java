package com.app.vo;

import java.sql.Timestamp;
import java.util.Objects;

public class ProductVO {
	private Long id;
	private String productName;
	private Integer productPrice;
	private String productSeller;
	
	public ProductVO() {;}

	public ProductVO(Long id, String productName, Integer productPrice, String productSeller) {
		super();
		this.id = id;
		this.productName = productName;
		this.productPrice = productPrice;
		this.productSeller = productSeller;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public Integer getProductPrice() {
		return productPrice;
	}

	public void setProductPrice(Integer productPrice) {
		this.productPrice = productPrice;
	}

	public String getProductSeller() {
		return productSeller;
	}

	public void setProductSeller(String productSeller) {
		this.productSeller = productSeller;
	}

	@Override
	public String toString() {
		return "ProductVO [id=" + id + ", productName=" + productName + ", productPrice=" + productPrice
				+ ", productSeller=" + productSeller + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ProductVO other = (ProductVO) obj;
		return Objects.equals(id, other.id);
	}
	
	
	
	
	
}
