package pt.elo.backend.entity;
import jakarta.persistence.*;


@Entity
@Table(name = "category")


public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idCategory", nullable = false)
    private Integer idCategory;

    @Column(name = "name")
    private String Name;


    //Contrutores
    public Category(){

    }

    public Category(String Name)
    {
        this.Name = Name;
    }

    //Getter
    public Integer getIdCategory(){return idCategory;}
    public String getName(){return Name;}

    //Setters
    public void setName(String Name){this.Name = Name;}
}

