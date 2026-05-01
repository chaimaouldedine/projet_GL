public class Reservation {
    
 
    private int idReservation;
    private int dateArriver;
    private int dateDepart;
    private int dateCreation;

    public Reservation() {
    }

   
    public Reservation(int idReservation, int dateArriver, int dateDepart, int dateCreation) {
        this.idReservation = idReservation;
        this.dateArriver = dateArriver;
        this.dateDepart = dateDepart;
        this.dateCreation = dateCreation;
    }

   
    public void confirmer() {
    
        System.out.println("La réservation " + idReservation + " a été confirmée.");
    }

    public void annuler() {
      
        System.out.println("La réservation " + idReservation + " a été annulée.");
    }

    public void modifier() {
       
        System.out.println("La réservation " + idReservation + " a été modifiée.");
    }

   
    public int getIdReservation() {
        return idReservation;
    }

    public void setIdReservation(int idReservation) {
        this.idReservation = idReservation;
    }

    public int getDateArriver() {
        return dateArriver;
    }

    public void setDateArriver(int dateArriver) {
        this.dateArriver = dateArriver;
    }

    public int getDateDepart() {
        return dateDepart;
    }

    public void setDateDepart(int dateDepart) {
        this.dateDepart = dateDepart;
    }

    public int getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(int dateCreation) {
        this.dateCreation = dateCreation;
    }
}