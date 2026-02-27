
package dao;

import db.DB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import modele.Medicaments;
import modele.Patient;
import modele.Prescriptions;

public class IImplePpm implements IPpm{
private static DB _db;
    public static DB getDb(){
        if(_db==null){
            _db=new DB();
        }
        return _db;
    }
    @Override
    public int addPatient(Patient patient) throws Exception {
        String sql="INSERT INTO patient Values(null,?,?,?)";
        try(Connection con=getDb().getConnection(); PreparedStatement pst=con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            pst.setString(1, patient.getNom());
            pst.setString(2, patient.getPrenom());
            pst.setDate(3, java.sql.Date.valueOf(patient.getDateN()));
            int row=pst.executeUpdate();
            ResultSet rs=pst.getGeneratedKeys();
            if(rs.next()){
                rs.getInt(1);
            }
            rs.close();
        }catch(Exception e){
            System.out.println("erreur"+e.getMessage());
            return 0;
        }
        return 0;
    }

    @Override
    public int addPresc(Prescriptions prescription) throws Exception {
        String sql="INSERT INTO prescription Values(null,?,?,?,?,?)";
        try(Connection con=getDb().getConnection(); PreparedStatement pst=con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            pst.setInt(1, prescription.getPatient_id().getIdp());
            pst.setInt(2, prescription.getMedicament_id().getIdm());
            pst.setDate(3, java.sql.Date.valueOf(prescription.getDateD()));
            pst.setDate(4, java.sql.Date.valueOf(prescription.getDateF()));
            pst.setString(5, prescription.getPosologie());
            int row=pst.executeUpdate();
            ResultSet rs=pst.getGeneratedKeys();
            int generatedId=0;
            if(rs.next()){
                generatedId=rs.getInt(1);
            }
            rs.close();
        }catch(Exception e){
            System.out.println("erreur"+e.getMessage());
            return 0;
        }
        return 0;
    }

    @Override
    public int addMedoc(Medicaments medicament) throws Exception {
        String sql="INSERT INTO medicaments Values(null,?,?,?)";
        try(Connection con=getDb().getConnection(); PreparedStatement pst=con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            pst.setString(1, medicament.getNom());
            pst.setString(2, medicament.getDosage());
            pst.setString(3, medicament.getDescription());
            int row=pst.executeUpdate();
            ResultSet rs=pst.getGeneratedKeys();
            if(rs.next()){
                rs.getInt(1);
            }
            rs.close();
        }catch(Exception e){
            System.out.println("erreur"+e.getMessage());
            return 0;
        }
        return 0;
    }

    @Override
    public List<Patient> getAllPatient() throws Exception {
        String sql="Select * from patient";
        List<Patient> p=new ArrayList();
        try(Connection con=getDb().getConnection(); Statement stmt=con.createStatement()){
            ResultSet rs=stmt.executeQuery(sql);
            while(rs.next()){
                Patient pt=new Patient(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getDate(4).toLocalDate());
                p.add(pt);
            }
            return p;
        }catch(Exception e){
            System.out.println("erreur"+e.getMessage());
            return null;
        }
    }

    @Override
    public List<Prescriptions> getAllPresc() throws Exception {
        List<Prescriptions> liste = new ArrayList<>();
        String sql =
        "SELECT " +
        "p.id AS id_prescription, " +
        "p.patient_id, " +
        "p.medicament_id, " +
        "p.dateD, " +
        "p.dateF, " +
        "p.posologie, " +

        "pa.idp, pa.nom, pa.prenom,pa.dateN, " +

        "m.idm, m.nom AS nom_med,m.dosage,m.description " +

        "FROM prescription p " +
        "JOIN patient pa ON p.patient_id = pa.idp " +
        "JOIN medicaments m ON p.medicament_id = m.idm";

        try (Connection con = getDb().getConnection();
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {

        // -------- Patient --------
        Patient patient = new Patient(
        rs.getInt("idp"),
        rs.getString("nom"),
        rs.getString("prenom"),
        rs.getDate("dateN").toLocalDate()
        );

        // -------- Medicament --------
        Medicaments medicament = new Medicaments(
        rs.getInt("idm"),
        rs.getString("nom_med"),
        rs.getString("dosage"),
        rs.getString("description")
        );

        // -------- Prescription --------
        Prescriptions presc = new Prescriptions(
        rs.getInt("id_prescription"),
        patient,
        medicament,
        rs.getDate("dateD").toLocalDate(),
        rs.getDate("dateF").toLocalDate(),
        rs.getString("posologie")
        );

        liste.add(presc);
        }
        }

        return liste;
    }
    @Override
    public List<Medicaments> getAllMedoc() throws Exception {
        String sql="Select * from medicaments";
        List<Medicaments> m=new ArrayList();
        try(Connection con=getDb().getConnection(); Statement stmt=con.createStatement()){
            ResultSet rs=stmt.executeQuery(sql);
            while(rs.next()){
                Medicaments med=new Medicaments(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4));
                m.add(med);
            }
            return m;
        }catch(Exception e){
            System.out.println("erreur"+e.getMessage());
            return null;
        }
    }

    @Override
    public boolean deletePatient(int idPatient) throws Exception {
        String sql= "DELETE from patient where idp=?";
        try(Connection con=getDb().getConnection(); PreparedStatement pst=con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            pst.setInt(1,idPatient);
            int rows = pst.executeUpdate();
            return  rows>0;
        }catch(Exception e){
            System.out.println("erreur"+e.getMessage());
            return false;
        }
    }

    @Override
    public boolean updateMedoc(Medicaments medicament) throws Exception {
        String sql = "UPDATE medicaments SET nom=?, dosage=?, description=? WHERE idm=?";
            try (Connection con = getDb().getConnection();
            PreparedStatement pst = con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)) {

            pst.setString(1, medicament.getNom());
            pst.setString(2, medicament.getDosage());
            pst.setString(3, medicament.getDescription());
            pst.setInt(4, medicament.getIdm());

            int rows = pst.executeUpdate();
            return rows > 0; // true si au moins une ligne modifiée

            } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
            return false;
            }
    }

    @Override
    public boolean deleteMedoc(int idMedicament) throws Exception {
        String sql= "DELETE from medicaments where idm=?";
        try(Connection con=getDb().getConnection(); PreparedStatement pst=con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            pst.setInt(1,idMedicament);
            int rows = pst.executeUpdate();
            return  rows>0;
        }catch(Exception e){
            System.out.println("erreur"+e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deletePresc(int idPrescription) throws Exception {
        String sql= "DELETE from prescription where id=?";
        try(Connection con=getDb().getConnection(); PreparedStatement pst=con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            pst.setInt(1,idPrescription);
            int rows = pst.executeUpdate();
            return  rows>0;
        }catch(Exception e){
            System.out.println("erreur"+e.getMessage());
            return false;
        }
    }
    

    
}
