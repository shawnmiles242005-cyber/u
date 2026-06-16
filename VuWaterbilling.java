package vu.vu.waterbilling;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class VuWaterbilling {
    private String customerId;
    private double consumption;
    private String band;
    private double ratePerCubicMeter;
    private double fixedServiceCharge;
    private double totalBill;
    private static final double[][] TARIFF_STRUCTURE = {
        {0, 5, 1000, 2000},        // LIFELINE
        {6, 20, 2500, 4000},       // DOMESTIC LOW
        {21, 50, 3800, 7500},      // DOMESTIC HIGH
        {51, 100, 4500, 15000},    // COMMERCIAL
        {101, 300, 5200, 40000},   // INDUSTRIAL
        {301, Double.MAX_VALUE, 6000, 90000}  // INSTITUTIONAL
    };
    
    private static final String[] BAND_NAMES = {
        "LIFELINE", "DOMESTIC LOW", "DOMESTIC HIGH", 
        "COMMERCIAL", "INDUSTRIAL", "INSTITUTIONAL"
    };
    public VuWaterbilling(String customerId, double consumption) {
        this.customerId = customerId;
        this.consumption = consumption;
        calculateBill();
    }
    public void calculateBill() {
        for (int i = 0; i < TARIFF_STRUCTURE.length; i++) {
            double minConsumption = TARIFF_STRUCTURE[i][0];
            double maxConsumption = TARIFF_STRUCTURE[i][1];
            
            if (consumption >= minConsumption && consumption <= maxConsumption) {
                this.band = BAND_NAMES[i];
                this.ratePerCubicMeter = TARIFF_STRUCTURE[i][2];
                this.fixedServiceCharge = TARIFF_STRUCTURE[i][3];
                this.totalBill = (consumption * ratePerCubicMeter) + fixedServiceCharge;
                break;
            }
        }
    }
    public String getCustomerId() { return customerId; }
    public double getConsumption() { return consumption; }
    public String getBand() { return band; }
    public double getRatePerCubicMeter() { return ratePerCubicMeter; }
    public double getFixedServiceCharge() { return fixedServiceCharge; }
    public double getTotalBill() { return totalBill; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public void setConsumption(double consumption) { 
        this.consumption = consumption; 
        calculateBill(); // Recalculate when consumption changes
    }
    
    @Override
    public String toString() {
        return String.format("Customer ID: %s | Consumption: %.2f m³ | Band: %s | Bill: UGX %.2f",
                customerId, consumption, band, totalBill);
    }
    public static void main(String[] args) {
        /**
 * Customer class representing a water utility customer with encapsulated fields
 */
      
    
    // Tariff constants
 

    
    /**
     * Calculates the customer's bill based on consumption
     */
    
    
    // Getters
    
    // Setters
    
    
    
}
    }

