public class Fighter {
    String name;
    String type;
    String ascii;
    int health;
    int attackPower;
    int defense;


    Fighter(String name, int health,  int attackPower, int defense){
        this.name = name;
        this.health = health;
        this.attackPower = attackPower;
        this.defense = defense;
    }

    boolean isAlive (){
        return health > 0;
    }

}
