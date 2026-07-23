public abstract class SecurityStaff {

    public String name;
    private String securityIdCode;

    public String getsecurityIdCode() {
        return securityIdCode;
    }

    public SecurityStaff(String name, String securityIdCode) {
        this.name = name;
        this.securityIdCode = securityIdCode;
   }

    abstract void securityDuty();

}
