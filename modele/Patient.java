
package modele;

import java.time.LocalDate;
import java.util.Scanner;

public class Patient {
    private  int _idp;
    private  String _nom;
    private  String _prenom;
    private  LocalDate _dateN;

    public Patient(int aInt, String string, String string0) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    

    public int getIdp() {
        return _idp;
    }

    public void setIdp(int _idp) {
        this._idp = _idp;
    }

    public String getNom() {
        return _nom;
    }

    public void setNom(String _nom) {
        this._nom = _nom;
    }

    public String getPrenom() {
        return _prenom;
    }

    public void setPrenom(String _prenom) {
        this._prenom = _prenom;
    }

    public LocalDate getDateN() {
        return _dateN;
    }

    public void setDateN(LocalDate _dateN) {
        this._dateN = _dateN;
    }

   
    

    public Patient() {
        _idp=0;
        _nom="";
        _prenom="";
        _dateN=null;
    }
    public Patient(int _idp,String _nom, String _prenom, LocalDate _dateN) {
        this._idp=_idp;
        this._nom=_nom;
        this._prenom=_prenom;
        this._dateN=_dateN;
    }
    public Patient SaisiePatient(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Entrez les informations du patient");
        System.out.println("Donnez son nom:");
        _nom=sc.nextLine();
        System.out.println("Donnez son prenom:");
        _prenom=sc.nextLine();
        System.out.println("Donnez sa date de naissance");
        _dateN=LocalDate.parse(sc.nextLine());
        return this;
    }
    public String toString(){
        return _idp + " "+_nom +" "+_prenom + " "+ _dateN;
    }
}
