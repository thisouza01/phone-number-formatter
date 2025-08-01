public class CellPhone extends PhoneBase{
    public CellPhone(String originalString) {
        super(originalString);
    }

    @Override
    public boolean isValid() {
        return justNumbers.length() == 9 || justNumbers.length() == 11;
    }

    @Override
    public String format() {

        if(justNumbers.length() == 9){
            return justNumbers.replaceFirst("(\\d{5})(\\d{4})", "$1-$2");
        }

        if(justNumbers.length() == 11){
            return justNumbers.replaceFirst("(\\d{2})(\\d{5})(\\d{4})", "($1)$2-$3");
        }

        return "Formato inválido!";
    }

    @Override
    public TypesTel getType() {
        return TypesTel.CELULAR;
    }
}
