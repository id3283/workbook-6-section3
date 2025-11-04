package interfaces.poweradapter;

public class UsAdapter implements ApplePowerAdapter{

    @Override
    public int hot() {
        return 110;
    }

    @Override
    public void ground() {
    }

    @Override
    public void neutral() {

    }
}
