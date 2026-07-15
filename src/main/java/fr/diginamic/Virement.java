package fr.diginamic;

import javax.persistence.Entity;
import javax.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "VIREMENT")
public class Virement extends Operation {

    private String beneficiaire;

    public Virement() {
    }

    public Virement(LocalDateTime date, double montant, String motif, String beneficiaire) {
        super(date, montant, motif);
        this.beneficiaire = beneficiaire;
    }

    public String getBeneficiaire() {
        return beneficiaire;
    }

    public void setBeneficiaire(String beneficiaire) {
        this.beneficiaire = beneficiaire;
    }

    @Override
    public String toString() {
        return "Virement{id=" + getId() + ", date=" + getDate() + ", montant=" + getMontant()
                + ", motif='" + getMotif() + "', beneficiaire='" + beneficiaire + "'}";
    }
}