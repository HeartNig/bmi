public class BmiCalculator {
    public double calculateBmi(double weightKg, double heightCm) {
        if (weightKg < 20.0 || weightKg > 300.0) {
            throw new IllegalArgumentException("Invalid weight");
        }
        if (heightCm < 100.0 || heightCm > 250.0) {
            throw new IllegalArgumentException("Invalid height");
        }
        double heightM = heightCm / 100.0;
        return Math.round(weightKg / (heightM * heightM) * 10) / 10.0;
    }
 
    public BmiCategory classify(double bmi) {
        if (bmi < 18.5) {
            return BmiCategory.UNDERWEIGHT;
        } else if (bmi < 23.0) {
            return BmiCategory.NORMAL;
        } else if (bmi < 25.0) {
            return BmiCategory.OVERWEIGHT;
        }
        return BmiCategory.OBESE;
    }
}
