
package modele;

import java.time.LocalDate;
import java.util.Scanner;

public class Prescriptions {
    private  int _id;
    private  Patient _patient_id;
    private  Medicaments _medicament_id;
    private  LocalDate _dateD;
    private  LocalDate _dateF;
    private  String _posologie;

    public int getId() {
        return _id;
    }

    public void setId(int _id) {
        this._id = _id;
    }

    public Patient getPatient_id() {
        return _patient_id;
    }

    public void setPatient_id(Patient _patient_id) {
        this._patient_id = _patient_id;
    }

    public Medicaments getMedicament_id() {
        return _medicament_id;
    }

    public void setMedicament_id(Medicaments _medicament_id) {
        this._medicament_id = _medicament_id;
    }

    public LocalDate getDateD() {
        return _dateD;
    }

    public void setDateD(LocalDate _dateD) {
        this._dateD = _dateD;
    }

    public LocalDate getDateF() {
        return _dateF;
    }

    public void setDateF(LocalDate _dateF) {
        this._dateF = _dateF;
    }

    public String getPosologie() {
        return _posologie;
    }

    public void setPosologie(String _posologie) {
        this._posologie = _posologie;
    }

 
    

    public Prescriptions() {
        _id=0;
        _patient_id=null;
        _medicament_id=null;
        _dateD=null;
        _dateF=null;
        _posologie=" ";
    }
    public Prescriptions(int _id, Patient _patient_id, Medicaments _medicament_id, LocalDate _dateD, LocalDate _dateF, String _posologie) {
        this._id=_id;
        this._patient_id=_patient_id;
        this._medicament_id=_medicament_id;
        this._dateD=_dateD;
        this._dateF=_dateF;
        this._posologie=_posologie;
    }
    public Prescriptions SaisiePresc(){
        Scanner sc=new Scanner(System.in);
        Prescriptions presc = new Prescriptions();
            System.out.println("Entrez la prescription");
            System.out.print("Donnez l'ID patient: ");
            int idPatient = sc.nextInt();
            sc.nextLine(); 
            Patient patient = new Patient();
            patient.setIdp(idPatient);
            presc.setPatient_id(patient);
            System.out.print("Donnez l'ID medicament: ");
            int idMed = sc.nextInt();
            sc.nextLine(); 
            Medicaments medoc = new Medicaments();
            medoc.setIdm(idMed);
            presc.setMedicament_id(medoc);
            System.out.print("Donnez la date de début (yyyy-MM-dd): ");
            presc.setDateD(LocalDate.parse(sc.nextLine()));
            System.out.print("Donnez la date de fin (yyyy-MM-dd): ");
            presc.setDateF(LocalDate.parse(sc.nextLine()));
            System.out.print("Donnez la posologie: ");
            presc.setPosologie(sc.nextLine());
            return presc;
        }

    public String toString(){
        return _id + "| "+_patient_id +" |"+_medicament_id + "| "+ _dateD+"| "+_dateF+"| "+_posologie;
    }
    
}
