package Components;

import com.google.gson.annotations.SerializedName;

public class ConversionRates {
    @SerializedName("USD")
    private String toDolar;
    @SerializedName("ARS")
    private String toPesosArg;
    @SerializedName("BRL")
    private String toReal;
    @SerializedName("EUR")
    private String toEur;

    public String getToEur() {
        return toEur;
    }

    public void setToEur(String toEur) {
        this.toEur = toEur;
    }

    public String getToReal() {
        return toReal;
    }

    public void setToReal(String toReal) {
        this.toReal = toReal;
    }

    public String getToPesosArg() {
        return toPesosArg;
    }

    public void setToPesosArg(String toPesosArg) {
        this.toPesosArg = toPesosArg;
    }

    public String getToDolar() {
        return toDolar;
    }

    public void setToDolar(String toDolar) {
        this.toDolar = toDolar;
    }
}
