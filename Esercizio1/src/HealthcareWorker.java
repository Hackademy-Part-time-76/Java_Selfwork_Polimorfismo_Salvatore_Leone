public abstract class HealthcareWorker {

    public String name;
    private String sanityIdCode;
    public String department;
    
    public String getsanityIdCode() {
        return sanityIdCode;
    }

    public HealthcareWorker(String name, String sanityIdCode, String department) {
        this.name = name;
        this.sanityIdCode = sanityIdCode;
        this.department = department;
    }

    abstract void executeDuty();
}
