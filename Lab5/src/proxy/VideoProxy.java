package proxy;

public final class VideoProxy implements VideoService{
    private final RealVideoService realService;
    private final boolean hasSubscription;
    public VideoProxy(boolean hasSubscription) {
        this.realService = new RealVideoService();
        this.hasSubscription = hasSubscription;
    }
    @Override
    public void play(String title) {
        if (hasSubscription) {
            realService.play(title);
        } else {
            System.out.println("Доступ запрещен: оформите подписку для просмотра \"" + title + "\"");
        }
    }
}
