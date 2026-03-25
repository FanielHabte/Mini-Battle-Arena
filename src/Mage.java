public class Mage extends Fighter {

    Mage (String name, int health,  int attackPower, int defense){
        super(name,health,attackPower,defense);
        this.type = "Mage";
        this.ascii =
                """
                  *
                 \\O
                  |\\
                 / \\
                /___\\
                """;
    }

    @Override
    public String toString() {
        return "Mage -> " + " Health: " + this.health + ", " + " Attack: " + this.attackPower + ", " + " Defense: " + this.defense + "\n" + this.ascii;
    }

}
