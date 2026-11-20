public class Main {
    static void main() {
        Archer jonesy = new Archer(1, "Джонси", 100, 200, 100f, 35f);
        Archer peely = new Archer(2, "Банан", 120, 210, 100f, 30f);
        Fort tiltedTowers = new Fort(3, "форт в Тильтах", 150, 250, true, 50f);
        MobileHome rebootVan = new MobileHome(4, "Фургон для ребута", 0, 0, true);

        rebootVan.move(110, 205);
        System.out.println(rebootVan.getName() + " припарковался в секторе(" + rebootVan.getX() + "; " + rebootVan.getY() + ")");
        jonesy.move(15, 8);
        System.out.println(jonesy.getName() + " ушел на поизцию (" + jonesy.getX() + "; " + jonesy.getY() + ")");
        jonesy.attack(peely);
        System.out.println(jonesy.getName() + " шотнул в " + peely.getName() + " Осталось hp: " + peely.getHp());
        tiltedTowers.attack(peely);//там турель стоит типа на хайграунде
        System.out.println(tiltedTowers.getName() + " нанес залп по " + peely.getName() + " Осталось хп: " + peely.getHp());
        jonesy.attack(peely);//он спамит из золотого скара жестко
        System.out.println("Спамит! " + peely.getName() + " hp:" + peely.getHp() + " живой: " + peely.isAlive());
    }
}
