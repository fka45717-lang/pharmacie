
package Gestion_pharmacie;

import dao.IImplePpm;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import javax.naming.ldap.ManageReferralControl;
import modele.Medicaments;
import modele.Patient;
import modele.Prescriptions;

public class Gestion_parmacie {

    public static void main(String[] args) throws Exception {
        Scanner sc= new Scanner(System.in);
        int choixP=0;
        int choix1=0;
        int choix2=0;
        int choix3=0;
        
        do{
            System.out.println("###Bienvenue dans le systeme de gestion de la pharmacie###");
            System.out.println("1. Gestion des patients");
            System.out.println("2. Gestion des medicaments");
            System.out.println("3. Gestion des prescriptions");
            System.out.println("0. Quitter");
            System.out.print("Votre choix:");
            choixP=sc.nextInt();
            
            switch (choixP){
                case 1:
                    do{
                        System.out.println("###Gestion des patients###");
                        System.out.println("1. Ajouter un patient");
                        System.out.println("2. Afficher un patient");
                        System.out.println("3. Supprimer un patient");
                        System.out.println("0. Retour");
                        System.out.print("Votre choix:");
                        choix1=sc.nextInt();
                        switch(choix1){
                            case 1: 
                                Patient p= new Patient();
                                IImplePpm imp =new IImplePpm();
                                int a = imp.addPatient(p.SaisiePatient());
                                if(a>0){
                                    System.out.println("Enregistrement réussi!");
                                }
                                break;
                            case 2:
                                IImplePpm impp =new IImplePpm();
                                List<Patient> pa=impp.getAllPatient();
                                for(Patient pat : pa){
                                    System.out.println(pat);
                                }
                                break;
                            case 3:
                                IImplePpm impe =new IImplePpm();
                                System.out.print("Entrez l'id du patient à supprimer: ");
                                int idSupp = sc.nextInt();

                                if(impe.deletePatient(idSupp)){
                                System.out.println("Suppression réussie !");
                                } else {
                                System.out.println("Aucun patient trouvé !");
                                }
                            case 0:
                                System.out.println("retour au menu principal...");
                                break;
                            default: 
                                System.out.println("choix invalide");
                        }
                    }while (choix1!=0);
                break;
                case 2:
                    do{
                        System.out.println("###Gestion des medicaments###");
                        System.out.println("1. Ajouter un medicament");
                        System.out.println("2. Afficher un medicament");
                        System.out.println("3. Supprimer un medicament");
                        System.out.println("4. Modifier un medicament");
                        System.out.println("0. Retour");
                        System.out.print("Votre choix:");
                        choix2=sc.nextInt();
                        switch(choix2){
                            case 1: 
                                Medicaments medicament= new Medicaments();
                                
                                IImplePpm imp =new IImplePpm();
                                
                                int b = imp.addMedoc(medicament.SaisieMedoc());
                                if(b>0){
                                    System.out.println("Enregistrement réussi!");
                                }
                                break;
                            case 2:
                                IImplePpm imppp =new IImplePpm();
                                List<Medicaments> med=imppp.getAllMedoc();
                                for(Medicaments medo : med){
                                    System.out.println(medo);
                                }
                                break;
                            case 3:
                                IImplePpm impe =new IImplePpm();
                                System.out.print("Entrez l'id du medicament à supprimer: ");
                                int idSup = sc.nextInt();

                                if(impe.deleteMedoc(idSup)){
                                System.out.println("Suppression réussie !");
                                } else {
                                System.out.println("Aucun médicament trouvé !");
                                }
                                break; 
                            case 4:
                                IImplePpm impm =new IImplePpm();
                                System.out.print("Entrez l'id du medicament à modifier: ");
                                int idMod = sc.nextInt();
                                sc.nextLine(); 

                                Medicaments medi = new Medicaments();
                                medi.setIdm(idMod);

                                System.out.print("Nouveau nom: ");
                                medi.setNom(sc.nextLine());

                                System.out.print("Nouveau dosage: ");
                                medi.setDosage(sc.nextLine());

                                System.out.print("Nouvelle description: ");
                                medi.setDescription(sc.nextLine());

                                boolean mod = impm.updateMedoc(medi);

                                if(mod = true){
                                System.out.println("Modification réussie !");
                                } else {
                                 System.out.println("Médicament non trouvé !");
                                }
                                break;

                            case 0:
                                System.out.println("retour au menu principal...");
                                break;
                            default: 
                                System.out.println("choix invalide");
                        }
                    }while(choix2!=0);
                break;  
                case 3:
                    do{
                        System.out.println("###Gestion des prescriptionss###");
                        System.out.println("1. Prescrire une prescription");
                        System.out.println("2. Afficher la prescription");
                        System.out.println("3. Supprimer la prescriptino");
                        System.out.println("0. Retour");
                        System.out.print("Votre choix:");
                        choix3=sc.nextInt();
                        switch(choix3){
                            case 1: 
                                Prescriptions presc= new Prescriptions();
                                
                                IImplePpm imp =new IImplePpm();
                                List<Prescriptions> pres=new ArrayList<>();
                                int c = imp.addPresc(presc.SaisiePresc());
                                if(c>0){
                                    System.out.println("Enregistrement réussi!");
                                }
                                break;
                            case 2:
                                IImplePpm imppp =new IImplePpm();
                                List<Prescriptions> pp=imppp.getAllPresc();
                                for(Prescriptions prescr : pp){
                                    System.out.println(prescr);
                                }
                                break;
                            case 3:
                                IImplePpm impe =new IImplePpm();
                                System.out.print("Entrez l'id de la prescription à supprimer: ");
                                int idSupp = sc.nextInt();

                                if(impe.deletePresc(idSupp)){
                                System.out.println("Suppression réussie !");
                                } else {
                                System.out.println("Aucune prescription trouvée !");
                                }
                                break; 
                            case 0:
                                System.out.println("retour au menu principal...");
                                break;
                            default: 
                                System.out.println("choix invalide");
                        }
                    }while(choix3!=0);
                break;  
                case 0:
                    System.out.println("retour au menu principal...");
                break;
                default: 
                    System.out.println("choix invalide");
            }
        }while (choixP!=0);            
    }
    
}
