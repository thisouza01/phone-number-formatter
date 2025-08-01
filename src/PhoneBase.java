public abstract class PhoneBase {

    protected String originalString;
    protected String justNumbers;

    public PhoneBase(String originalString){
        this.originalString = originalString;
        this.justNumbers = originalString.replaceAll("\\D", "");
    }

    public abstract boolean isValid();

    public abstract String format();

    public abstract TypesTel getType();
}

