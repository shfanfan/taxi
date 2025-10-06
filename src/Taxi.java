public class Taxi {
    // שדות המחלקה
    private int taxiId;          // מספר רישוי
    private int numPass;         // מספר מקומות לנוסעים (לא כולל הנהג)
    private int currentPass;     // מספר נוסעים נוכחי (לא כולל הנהג)

    // פעולה בונה (Constructor)
    public Taxi(int taxiId, int numPass) {
        this.taxiId = taxiId;
        this.numPass = numPass;
        this.currentPass = 0;  // תמיד 0 בהתחלה
    }

    // פעולה לעדכון מספר הנוסעים הנוכחי
    public void setCurrentPass(int currentPass) {
        // נוודא שלא עובר את מספר המקומות
        if (currentPass <= numPass && currentPass >= 0) {
            this.currentPass = currentPass;
        } else {
            System.out.println("Invalid number of passengers.");
        }
    }

    // פעולה לעדכון מספר הרישוי
    public void setTaxiId(int taxiId) {
        this.taxiId = taxiId;
    }

    // פעולה המחזירה את מספר הרישוי
    public int getTaxiId() {
        return taxiId;
    }

    // פעולה המחזירה את מספר המקומות לנוסעים
    public int getNumPass() {
        return numPass;
    }

    // פעולה המחזירה את מספר הנוסעים הנוכחי
    public int getCurrentPass() {
        return currentPass;
    }

    // פעולה המחזירה תיאור של המונית
    @Override
    public String toString() {
        return "Taxi number " + taxiId + ", Num Pass: " + numPass + ", Current Pass: " + currentPass;
    }

}
