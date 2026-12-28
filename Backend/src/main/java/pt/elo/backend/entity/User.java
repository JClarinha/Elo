package pt.elo.backend.entity;

import jakarta.persistence.*;
/* Importa todas as anotações e ferramentas
da API de persistencia de java. Sem isto o
compilador não reconhece as anotações que ligam a
classe à base de dados
*/

@Entity
@Table(name = "user")
/*
Dizem ao Spring Boot que esta classe não é apenas um objeto Java comum,
mas sim o espelho de uma tabela real no MySQL, o atributo name tem de ser
exatamente igual ao da tabela. É case sensitive.
*/


public class User {

        @Id//Indica que o atributo abaixo é uma chave primária
        @GeneratedValue(strategy =  GenerationType.IDENTITY)//Diz como o ID deve ser criado quando é inserida uma nova entrada. Também indica que deve usar a estratégia do próprio MySQL
        @Column(name = "idUser")//Confirma o nome exato da coluna no MySQL
        private Integer idUser; // Usamos Integer para evitar o idUser seja 0 antes de instanciar.

        @Column(name = "name", nullable = false) //Verifica o nome da coluna em si e garante que o valor inserido não pode ser null.
        private String name;

        @Column(name = "email", nullable = false, unique = true)
        private String email;

        @Column(name = "password", nullable = false)
        private String password;

        @Column(name = "phoneNumber", nullable = false)
        private String phoneNumber;

        @Column(name = "address")
        private String address;

        public User() //Construtor vazio, obrigatório para o JPA/Hibernate
        {}

        //Construtor com o idUser
        public User(int idUser, String name, String email, String password, String phoneNumber, String address)
        {
            this.idUser=idUser;
            this.name = name;
            this.email = email;
            this.password = password;
            this.phoneNumber = phoneNumber;
            this.address = address;
        }

        //Construtor sem o iduser
        public User(String name, String email, String password, String phoneNumber, String address)
        {
            this.name = name;
            this.email = email;
            this.password = password;
            this.phoneNumber = phoneNumber;
            this.address = address;
        }

        //Getters
        public int getIdUser() {return idUser;}

        public String getName() {return name;}

        public String getEmail()
        {
            return email;
        }

        public String getPassword()
        {
            return password;
        }

        public String getPhoneNumber()
        {
            return phoneNumber;
        }

        public String getAddress()
        {
            return address;
        }

        //Setters

        public void setIdUser(int newid) // Não será usado porque será
        //autoincrementado na própria base de dados
        {
            this.idUser = newid;
        }

        public void setName(String newName)
        {
            this.name = newName;
        }

        public void setEmail(String newemail)
        {
            this.email = newemail;
        }

        public void setPassword(String newpassword)
        {
            this.password = newpassword;
        }

        public void setPhoneNumber(String newphoneNumber)
        {
            this.phoneNumber = newphoneNumber;
        }

        public void setAddress(String newaddress)
        {
            this.address = newaddress;
        }


    }



