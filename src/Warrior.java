public class Warrior extends Fighter{

    Warrior (String name, int health,  int attackPower, int defense){
        super(name,health, attackPower,defense);
        this.type = "Warrior";
        this.health = 100;
        this.ascii =
                """
                  O
                 /|>-\\
                 / \\
                /___\\
                """;
    }

    @Override
    public String toString() {
        return "Warrior -> " + " Health: " + this.health + ", " + " Attack: " + this.attackPower + ", " + " Defense: " + this.defense + "\n" + this.ascii;
    }
}
