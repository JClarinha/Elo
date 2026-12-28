package pt.elo.backend.entity;
import jakarta.persistence.*;


@Entity
@Table(name = "location")



public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idlocation")
    private Integer idLocation;

    @Column(name = "address")
    private String Address;

    @Column(name = "country")
    private String Country;

    @Column(name = "city")
    private String City;

    @Column(name = "postalcode")
    private String PostalCode;

    //Construtores
    public Location(){

    }

    public Location(String Address, String Country, String City, String PostalCode)
    {
        this.Address = Address;
        this.Country = Country;
        this.City = City;
        this.PostalCode = PostalCode;
    }

    //Getters
    public Integer getIdLocation(){return idLocation;}
    public String getAddress(){return Address;}
    public String getCountry(){return Country;}
    public String getCity(){return City;}
    public String getPostalCode(){return PostalCode;}

    //Setters
    public void setAddress(){this.Address = Address;}
    public void setCountry(){this.Country = Country;}
    public void setCity(){this.City = City;}
    public void setPostalCode(){this.PostalCode = PostalCode;}
}
