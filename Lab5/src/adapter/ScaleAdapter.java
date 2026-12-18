package adapter;

public final class ScaleAdapter implements WeightService{
    private final ImperialScale scale;
    public ScaleAdapter(ImperialScale scale) {
        this.scale = scale;
    }
    @Override
    public double getWeightKg() {
        return scale.getWeightPounds() * 0.453592;
    }
}
