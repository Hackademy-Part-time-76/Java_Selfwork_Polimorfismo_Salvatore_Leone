public class Nurse extends MedicalStaff {

    public Nurse(String name, String sanityIdCode, String department, String specialization) {
        super(name, sanityIdCode, department, specialization);
    }

    @Override
    public void executeDuty() {
        System.out.println("Infermiera " + name + " sta assistendo il paziente presso " + department + " per una cura in " + specialization + ".");
    }

}
