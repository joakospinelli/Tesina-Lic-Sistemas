public class Sandwich {

    private Pan pan;
    private Aderezo aderezo;
    private Principal principal;
    private Adicional adicional;

    public int getPrecio() {
        int total = 0;
        if (pan != null) {
            total += pan.getPrecio();
        }
        if (aderezo != null) {
            total += aderezo.getPrecio();
        }
        if (principal != null) {
            total += principal.getPrecio();
        }
        if (adicional != null) {
            total += adicional.getPrecio();
        }
        return total;
    }

    public Pan getPan() {
        return pan;
    }

    public Aderezo getAderezo() {
        return aderezo;
    }

    public Principal getPrincipal() {
        return principal;
    }

    public Adicional getAdicional() {
        return adicional;
    }

    protected void setPan(Pan pan) {
        this.pan = pan;
    }

    protected void setAderezo(Aderezo aderezo) {
        this.aderezo = aderezo;
    }

    protected void setPrincipal(Principal principal) {
        this.principal = principal;
    }

    protected void setAdicional(Adicional adicional) {
        this.adicional = adicional;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Sandwich {");
        if (pan != null) sb.append(" pan=").append(pan);
        if (aderezo != null) sb.append(", aderezo=").append(aderezo);
        if (principal != null) sb.append(", principal=").append(principal);
        if (adicional != null) sb.append(", adicional=").append(adicional);
        sb.append(" } = $").append(getPrecio());
        return sb.toString();
    }
}
