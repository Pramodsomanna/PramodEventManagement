package edu.pramod.eventmanagement.Model;

import javax.persistence.Entity;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Id;
import javax.persistence.Table;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Component
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Table(name = "Event")

public class EventEntity {
	
	@Id
	private int id ;
	private String name ;
	private String discription ;
	private String location ;
	private String date ;
	private long contactnum ;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDiscription() {
		return discription;
	}
	public void setDiscription(String discription) {
		this.discription = discription;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public long getContactnum() {
		return contactnum;
	}
	public void setContactnum(long contactnum) {
		this.contactnum = contactnum;
	}
	
	
}
