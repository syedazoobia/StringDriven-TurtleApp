package Commands;

import Turtle.Turtle;

public class Square_Command implements Command {
    @Override
    public void execute(Turtle t) {
        for (int i = 0; i < 4; i++) {
            t.forward(100);
            t.turnRight(90);
        }
    }

    @Override
    public String getName() {
        return "Square";
    }
}
