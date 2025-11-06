import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;


abstract class WaterQuality {
    String location;
    double pH;
    double turbidity;
    double tds;

    abstract void checkQuality();
}


class WaterReport extends WaterQuality {

    public WaterReport(String location, double pH, double turbidity, double tds) {
        this.location = location;
        this.pH = pH;
        this.turbidity = turbidity;
        this.tds = tds;
    }

    @Override
    void checkQuality() {
        System.out.println("\nLocation: " + location);
        System.out.println("pH Level: " + pH);
        System.out.println("Turbidity: " + turbidity);
        System.out.println("TDS (mg/L): " + tds);

        
        if (pH >= 6.5 && pH <= 8.5) {
            System.out.println("Status:Safe for Drinking");
        } else {
            System.out.println("Status:Not Safe for Drinking");
        }
    }
}


public class WaterQualityMonitoringSystem {
    public static void main(String[] args) {
        String filePath = "water_data.csv"; 
        String line;

        System.out.println("=== WATER QUALITY MONITORING SYSTEM ===");

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            br.readLine(); 

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                String location = data[0];
                double pH = Double.parseDouble(data[1]);
                double turbidity = Double.parseDouble(data[2]);
                double tds = Double.parseDouble(data[3]);

                
                WaterReport report = new WaterReport(location, pH, turbidity, tds);
                report.checkQuality();
            }

        } catch (IOException e) {
            System.out.println("Error: Unable to read file.");
        }
    }
}

