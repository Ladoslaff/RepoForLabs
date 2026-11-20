public class Fort extends Building implements Attacker{
    private final float damage;

    public Fort(int id, String name, int x, int y, boolean built, float damage) {
        super(id, name, x, y, built);
        this.damage = damage;
    }

    public float getDamage() {
        return damage;
    }

    @Override
    public void attack(Unit unit){
        if (!isBuilt() || unit == null || !unit.isAlive()) {
            return;
        }
        unit.recieveDamage(damage);
    }
}
