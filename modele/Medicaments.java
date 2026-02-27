
package modele;

import java.time.LocalDate;
import java.util.Scanner;

public class Medicaments {
    private  int _idm;
    private  String _nom;
    private  String _dosage;
    private  String _description;

    public Medicaments(int aInt) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public int getIdm() {
        return _idm;
    }

    public void setIdm(int _idm) {
        this._idm = _idm;
    }

    public String getNom() {
        return _nom;
    }

    public void setNom(String _nom) {
        this._nom = _nom;
    }

    public String getDosage() {
        return _dosage;
    }

    public void setDosage(String _dosage) {
        this._dosage = _dosage;
    }

    public String getDescription() {
        return _description;
    }

    public void setDescription(String _description) {
        this._description = _description;
    }

    public Medicaments() {
        _idm=0;
        _nom="";
        _dosage="";
        _description="";
    }
    public Medicaments(int _idm,String _nom, String _dosage, String _description){
        this._idm=_idm;
        this._nom=_nom;
        this._dosage=_dosage;
        this._description=_description;
    }
    
    public Medicaments SaisieMedoc(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Entrez le medicament");
        System.out.println("Donnez son nom:");
        _nom=sc.nextLine();
        System.out.println("Donnez le dosage:");
        _dosage=sc.nextLine();
        System.out.println("Donnez la description");
        _description=sc.nextLine();
        return this;
    }
    public String toString(){
        return _idm + " "+_nom +" "+_dosage + " "+ _description;
    }
}
