package com.hayley.notification.entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity // JPA should manage/persist this class
@Table(name = "users")
public class User {
    
    @Id // primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // IDENTITY: database generates the ID
    private Long id;

    private String name;
    private String email;

    @OneToMany(mappedBy = "user") // The relationship is already mapped by the java entity field named 'user' inside the Notification entity.
    private List<Notification> notifications;

    public User(){}

    public User(
            String name,
            String email
    ){
        this.name = name;
        this.email = email;
    }
       public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Notification> getNotifications() {
        return notifications;
    }

    public void setNotifications(List<Notification> notifications) {
        this.notifications = notifications;
    }
}
