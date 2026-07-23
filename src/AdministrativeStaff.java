public class AdministrativeStaff extends HealthcareWorker {

    public String officeLocation;

    public AdministrativeStaff(String name, String sanityIdCode, String department, String officeLocation) {
        super(name, sanityIdCode, department);
        this.officeLocation = officeLocation;
    }

    @Override
    public void executeDuty() {
        System.out.println( name + " del personale amministrativo sta gestendo le pratiche presso " + department + " nell'ufficio " + officeLocation + ".");
    }

}
