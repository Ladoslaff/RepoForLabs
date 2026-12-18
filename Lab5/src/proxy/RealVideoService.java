package proxy;

public final class RealVideoService implements VideoService{
    @Override
    public void play(String title){
        System.out.println("Воспроизведение видео: " + title);
    }
}
