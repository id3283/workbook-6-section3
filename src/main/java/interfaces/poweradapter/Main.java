package interfaces.poweradapter;

public class Main {

    ApplePowerAdapter myCountrysAdapter = new UsAdapter();


    public boolean willItKillMe(ApplePowerAdapter adapter) {
        if (adapter.hot() > 180) {
            return true;
        }
        else {
            return false;
        }
    }
}


