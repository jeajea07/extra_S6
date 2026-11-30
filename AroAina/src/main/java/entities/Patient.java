package entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "patients")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nom;

    @Column(nullable = false, length = 100)
    private String prenom;

    @Column(nullable = false, unique = true, length = 150)
    private String mail;

    @Column(length = 30)
    private String contact;

    private Double poids;    // en kg

    private Double taille;   // en cm

    @Column(name = "groupe_sanguin", length = 3)
    private String groupeSanguin;

    // hash PBKDF2 ; nullable pour ne pas casser les lignes déjà présentes en base
    @Column(name = "mot_de_passe", length = 255)
    private String motDePasse;

    public Patient() {}   // obligatoire pour le binding par réflexion du framework

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getMail() { return mail; }
    public void setMail(String mail) { this.mail = mail; }
    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }
    public Double getPoids() { return poids; }
    public void setPoids(Double poids) { this.poids = poids; }
    public Double getTaille() { return taille; }
    public void setTaille(Double taille) { this.taille = taille; }
    public String getMotDePasse() { return motDePasse; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }
    public String getGroupeSanguin() { return groupeSanguin; }
    public void setGroupeSanguin(String groupeSanguin) { this.groupeSanguin = groupeSanguin; }
}
