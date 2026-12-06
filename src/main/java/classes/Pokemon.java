package classes;

public class Pokemon {
    private int index;
    private String name;
    private String type1;
    private String type2;
    private int hp;
    private String ability;

    public Pokemon(int index, String name, String type1, String type2, int hp, String ability) {
        this.index = index;
        this.name = name;
        this.type1 = type1;
        this.type2 = type2;
        this.hp = hp;
        this.ability = ability;
    }

    public int getHp() {
        return hp;
    }

    public int getIndex() {
        return index;
    }

    public String getAbility() {
        return ability;
    }

    public String getName() {
        return name;
    }

    public String getType1() {
        return type1;
    }

    public String getType2() {
        return type2;
    }
}
