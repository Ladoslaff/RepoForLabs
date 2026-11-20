public class Archer extends Unit implements Attacker, Moveable{
    private final float damage;

    public Archer(int id, String name, int x, int y, float hp, float damage) {
        super(id, name, x, y, hp);
        this.damage = damage;
    }

    public float getDamage() {
        return damage;
    }
    @Override
    public void attack(Unit unit) {
        if (!isAlive() || unit == null || !unit.isAlive()){
            return;
        }
        unit.recieveDamage(damage);
    }
    @Override
    public void move(int dx, int dy){
        if(!isAlive()){
            return;
        }
        this.x += dx;
        this.y += dy;
    }
}
