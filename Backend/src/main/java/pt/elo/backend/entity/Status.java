package pt.elo.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "status")

public class Status {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idStatus", nullable = false)
    private Integer idStatus;

    @Column(name = "name", nullable = false)
    private String name;

    //Construtores
    public Status(){

    }

    public Status(String name){this.name = name;}

    //Getters
    public Integer getIdStatus(){return idStatus;}
    public String getName(){return name;}

    //Setters
    public void setName(String Name){this.name = Name;}

}
