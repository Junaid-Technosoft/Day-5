
public class Computer {

    private InputDevice device;

    Computer(InputDevice device) {
        this.device = device;
    }

    void start() {
        device.type();
    }
}