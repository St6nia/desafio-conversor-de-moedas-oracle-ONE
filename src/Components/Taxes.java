package Components;

import com.google.gson.annotations.SerializedName;

public class Taxes {
    @SerializedName("base_code")
    private String baseCurrency;

    @SerializedName("conversion_rates")
    private ConversionRates conversionRates;

    public ConversionRates getConversionRates() {
        return conversionRates;
    }

    public void setConversionRates(ConversionRates conversionRates) {
        this.conversionRates = conversionRates;
    }

    public String getBaseCurrency() {
        return baseCurrency;
    }

    public void setBaseCurrency(String baseCurrency) {
        this.baseCurrency = baseCurrency;
    }

    @Override
    public String toString() {
        return "Taxas{"
                + "moedaBase='" + baseCurrency + '\''
                + ", taxa para dolar=" + conversionRates.getToDolar()
                + ", taxa para peso argentino= " + conversionRates.getToPesosArg() +
                '}';
    }
}
