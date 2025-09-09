import java.io.Serializable;
import java.util.Random;

public class Pokemon implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private int rank;
    private String type;
    private int hp;
    private int maxHp;
    private int attack;
    private int defense;
    private int speed;
    private String move;
    private Random rand = new Random();

    public Pokemon(String name, int rank, String type, int hp, int attack, int defense, int speed, String move) {
        this.name = name;
        this.rank = rank;
        this.type = type;
        this.hp = hp;
        this.maxHp = hp;
        this.attack = attack;
        this.defense = defense;
        this.speed = speed;
        this.move = move;
    }

    public String getName() {
        return name;
    }

    public int getRank() {
        return rank;
    }

    public String getType() {
        return type;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getAttack() {
        return attack;
    }

    public int getDefense() {
        return defense;
    }

    public int getSpeed() {
        return speed;
    }

    public String getMove() {
        return move;
    }
    
    public void attack(Pokemon target) {
        // Basic attack logic
        int damage = Math.max(1, this.attack - target.getDefense() / 2);
        target.setHp(Math.max(0, target.getHp() - damage));
        System.out.println(this.name + " attacked " + target.getName() + " and dealt " + damage + " damage.");
    }

    public boolean isFainted() {
        return hp <= 0;
    }

    // Counterattack method
    public boolean attemptCounterattack(Pokemon opponent) {
        if (rand.nextDouble() < 0.5) { // 50% chance
            System.out.println("The wild " + opponent.getName() + " damages " + this.name + ", but " + this.name + " counterattacks!");
            this.attack(opponent); // Counterattack
            return true;
        }
        return false;
    }
}
