public abstract class Unit extends GameObject{
    private float hp;
    public Unit(int id, String name, int x, int y, float hp){
        super(id, name, x, y);
        this.hp = hp;
    }
    public boolean isAlive(){
        return hp > 0;
    }

    public float getHp() {
        return hp;
    }

    public void recieveDamage(float damage){
        if(!isAlive() || damage <= 0){
            return;
        }
        this.hp = Math.max(0, this.hp - damage);
    }
}
