public class App {
    public static void main(String[] args) throws Exception {

        Nurse nurse = new Nurse("Alice", "NUR123", "Pediatria", "Cura del pargolo");
        nurse.executeDuty();

        Doctor doctor = new Doctor("Franco", "DOC456", "Cardiologia", "Cuori infranti");
        doctor.executeDuty();

        AdministrativeStaff adminStaff = new AdministrativeStaff("Giulia", "ADM789", "Amministrazione", "101");
        adminStaff.executeDuty();

        SecurityGuard securityGuard = new SecurityGuard("Luca", "SEC321");
        securityGuard.securityDuty();
        
        //Emergency Responder
        doctor.handleEmergency();
        securityGuard.handleEmergency();

        // Ho deciso avere due rami separati per dimostrare l'uso dell'interfaccia EmergencyResponder. Per il principio DRY avrei dovuto creare una superclasse che comprendesse tutto il personale sanitario e di sicurezza, ma ho preferito mantenere le due gerarchie separate per chiarezza.
    }
}  

