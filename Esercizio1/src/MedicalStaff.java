public abstract class MedicalStaff extends HealthcareWorker {

    public String specialization;

    public MedicalStaff(String name, String sanityIdCode, String department, String specialization) {
        super(name, sanityIdCode, department);
        this.specialization = specialization;
    }

    public abstract void executeDuty();
}
