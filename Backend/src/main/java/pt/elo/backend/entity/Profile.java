package pt.elo.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "profiles")
public class Profile {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    @Column(name = "idPerfis", nullable = false)
    private Integer idProfile;

    @Column(name = "Name", nullable = false)
    private String name;

    public Profile(){}

    //Construtor
    public Profile(String name)
    {
        this.name = name;
    }

    //Getters
    public int getIdProfile(){return idProfile;}
    public String getName(){return name;}

    //Seter
    public void setName(String newName) {this.name = newName;}




}

