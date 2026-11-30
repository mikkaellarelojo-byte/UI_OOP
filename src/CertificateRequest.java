// Child class for the details of one certificate request
public class CertificateRequest extends BookingItem {
    private final String certificateType;
    private final String relationship;
    private final String firstName;
    private final String middleName;
    private final String lastName;

    public CertificateRequest(String certificateType, String relationship, String firstName, String middleName, String lastName) 
    {
        this.certificateType = certificateType;
        this.relationship = relationship;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
    }

    @Override
    public String getSummary() {
        return "Certificate Type: " + certificateType + "\nRelationship: " + relationship + "\nName: " + firstName + " " + middleName + " " + lastName;
    }
}
