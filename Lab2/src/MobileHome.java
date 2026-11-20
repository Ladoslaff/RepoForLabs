public class MobileHome extends Building implements Moveable{
    public MobileHome(int id, String name, int x, int y, boolean built) {
        super(id, name, x, y, built);
    }
    @Override
    public void move(int dx, int dy){
        this.x += dx;
        this.y += dy;
    }
}
