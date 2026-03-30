package com.lostfound.entity;

import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

@Entity
@Table(name = "lost_items")
public class LostItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long itemId;

    @Column(nullable = false)
    private String itemName;

    private String color;
    private String location;
    
    
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateLost;
    
    private String imagePath;

    @Column(nullable = false)
    private String status = "PENDING"; // MATCHED / PENDING / REJECTED
    
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Getters & Setters
    public Long getItemId() { 
    	return itemId; 
    	}
    
    public void setItemId(Long itemId) { 
    	this.itemId = itemId; 
    	}

    public String getItemName() { 
    	return itemName; 
    	}
    public void setItemName(String itemName) { 
    	this.itemName = itemName; 
    	}

    public String getColor() { 
    	return color; 
    	}
    
    public void setColor(String color) { 
    	this.color = color; 
    	}

    public String getLocation() { 
    	return location; 
    	}
    
    public void setLocation(String location) { 
    	this.location = location; 
    	}

    public LocalDate getDateLost() { 
    	return dateLost; 
    	}
    
    public void setDateLost(LocalDate dateLost) { 
    	this.dateLost = dateLost; 
    	}

    public String getImagePath() { 
    	return imagePath; 
    	}
    
    public void setImagePath(String imagePath) { 
    	this.imagePath = imagePath; 
    	}

    public String getStatus() { 
    	return status; 
    	}
    
    public void setStatus(String status) { 
    	this.status = status; 
    	}

    public User getUser() { 
    	return user; 
    	}
    public void setUser(User user) { 
    	this.user = user; 
    	}
}
