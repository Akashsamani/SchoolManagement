package com.model;

import javax.persistence.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

@Entity
@Table(name = "liability_arch")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Liability_arch {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    @Column(name = "customer_name")
    private String name;

    @Column(name = "working_balance")
    private double working_balance;

    @Column(name = "pool_id")
    private int pool_id;

    @Column(name = "product_id")
    private int product_id;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getWorking_balance() { return working_balance; }
    public void setWorking_balance(double working_balance) { this.working_balance = working_balance; }
    public int getPool_id() { return pool_id; }
    public void setPool_id(int pool_id) { this.pool_id = pool_id; }
    public int getProduct_id() { return product_id; }
    public void setProduct_id(int product_id) { this.product_id = product_id; }
}
