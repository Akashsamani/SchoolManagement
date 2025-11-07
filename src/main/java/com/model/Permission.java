package com.model;


import javax.persistence.*;

@Entity
@Table(name="permission")
public class Permission {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name="permission_id")
    private int id;

    @Column(name = "permission")
    private String permission;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getPermission() { return permission; }
    public void setPermission(String permission) { this.permission = permission; }
}
