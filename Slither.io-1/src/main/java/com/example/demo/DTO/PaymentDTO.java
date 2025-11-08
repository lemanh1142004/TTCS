package com.example.demo.DTO;

public class PaymentDTO {
private Long id;
private Long total;
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public Long getTotal() {
	return total;
}
public void setTotal(Long total) {
	this.total = total;
}
public PaymentDTO(Long id, Long total) {
	super();
	this.id = id;
	this.total = total;
}
public PaymentDTO() {
	super();
	// TODO Auto-generated constructor stub
}
}
