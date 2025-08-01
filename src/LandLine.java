public class LandLine extends PhoneBase{
    public LandLine(String originalString) {
        super(originalString);
    }

    @Override
    public boolean isValid() {
        return justNumbers.length() == 8 || justNumbers.length() == 10;
    }

    @Override
    public String format() {

        if (justNumbers.length() == 8) {
            return justNumbers.replaceFirst("(\\d{4})(\\d{4})", "$1-$2");
        }

        if (justNumbers.length() == 10) {
            return justNumbers.replaceFirst("(\\d{2})(\\d{4})(\\d{4})", "($1)$2-$3");
        }

        return "Formato inválido!";
    }

    @Override
    public TypesTel getType() {
        return TypesTel.FIXO;
    }
}
