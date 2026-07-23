public class SecurityGuard extends SecurityStaff implements EmergencyResponder {

    public SecurityGuard(String name, String securityIdCode) {
        super(name, securityIdCode);
    }

    @Override
    public void securityDuty() {
        System.out.println("Guardia di sicurezza " + name + " entra di guardia presso l'ospedale.");
    }

    @Override
    public void handleEmergency() {
        System.out.println("Guardia di sicurezza " + name + " risponde all'emergenza con il codice di sicurezza " + getsecurityIdCode() + ".");
    }   
}
