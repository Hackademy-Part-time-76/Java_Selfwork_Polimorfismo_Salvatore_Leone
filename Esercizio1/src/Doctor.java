public class Doctor extends MedicalStaff implements EmergencyResponder {

    public Doctor(String name, String sanityIdCode, String department, String specialization) {
        super(name, sanityIdCode, department, specialization);
    }

    @Override
    public void executeDuty() {
        System.out.println("Dottor " + name + " sta ricevendo il paziente presso " + department + " per una visita approfondita in " + specialization + ".");
    }

    @Override
    public void handleEmergency() {
        System.out.println("Il Medico " + name + " interviene usando il codice sanitario " + getsanityIdCode() + ".");
    }

}
