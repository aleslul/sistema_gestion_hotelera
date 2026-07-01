package command;
 //Clase base del command (interfaz)
public interface Command {
    void execute();
    void undo();
}
