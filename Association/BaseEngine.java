public abstract class BaseEngine implements Engine {

    private boolean isStarted;

    @Override
    public void start() {
        if (isStarted) {
            System.out.println("Engine is already started.");
            return;
        }

        isStarted = true;
        System.out.println("Engine started.");
    }

    @Override
    public void stop() {
        if (!isStarted) {
            System.out.println("Engine is already stopped.");
            return;
        }

        isStarted = false;
        System.out.println("Engine stopped.");
    }
}
