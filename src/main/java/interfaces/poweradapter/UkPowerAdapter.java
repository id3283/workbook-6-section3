package interfaces.poweradapter;

public class UkPowerAdapter implements ApplePowerAdapter {
    @Override
    public int hot() {
        return 220;
    }

    @Override
    public void ground() {

    }

    @Override
    public void neutral() {

    }
}
