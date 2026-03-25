public class Archer extends Fighter{

    Archer (String name, int health,  int attackPower, int defense){
        super(name,health,attackPower,defense);
        this.type = "Archer";
        this.ascii =
                """
                  O
                 {|\\---->
                 / \\
                /___\\
                """;
    }

    @Override
    public String toString() {
        return "Archer -> " + " Health: " + this.health + ", " + " Attack: " + this.attackPower + ", " + " Defense: " + this.defense + "\n" + this.ascii;
    }

}
