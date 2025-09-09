package Commands;

import Turtle.Turtle;

public interface Command {
    void execute(Turtle t);
    String getName();
}
