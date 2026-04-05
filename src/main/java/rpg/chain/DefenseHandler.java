package rpg.chain;

public abstract class DefenseHandler {
    protected DefenseHandler nextHandler;


    public void setNext(DefenseHandler nextHandler) {
        this.nextHandler = nextHandler;
    }


    public abstract void handleAttack(int damage);
}