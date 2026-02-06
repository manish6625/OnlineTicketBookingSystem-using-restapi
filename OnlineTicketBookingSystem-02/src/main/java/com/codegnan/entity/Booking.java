package com.codegnan.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "booking")

public class Booking {

	@Id
	//@GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name = "eventid")

	private Integer eventid;
	private String name;
	private String destination;
	private String datetime;
	public Integer getEventid() {
		return eventid;
	}
	public void setEventid(Integer eventid) {
		this.eventid = eventid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDestination() {
		return destination;
	}
	public void setDestination(String destination) {
		this.destination = destination;
	}
	public String getDatetime() {
		return datetime;
	}
	public void setDatetime(String datetime) {
		this.datetime = datetime;
	}
	public Booking(Integer eventid, String name, String destination, String datetime) {
		super();
		this.eventid = eventid;
		this.name = name;
		this.destination = destination;
		this.datetime = datetime;
	}
	public Booking() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
