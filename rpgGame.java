package rpggame;


abstract class Character {
 protected String name;
 protected int hp;
 protected int baseDamage;

 public Character(String name, int hp, int baseDamage) {
     this.name = name;
     this.hp = hp;
     this.baseDamage = baseDamage;
 }

 public abstract void attack();
}

class Warrior extends Character {
 public Warrior(String name, int hp, int baseDamage) {
     super(name, hp, baseDamage);
 }

 @Override
 public void attack() {
     System.out.println(name + " cận chiến bằng rìu" + "!");
 }
}


class Archer extends Character {
 public Archer(String name, int hp, int baseDamage) {
     super(name, hp, baseDamage);
 }

 @Override
 public void attack() {
     System.out.println(name + " tấn công tầm xa bằng cung " + "!");
 }
}

//Lớp Mage (Pháp sư)
class Mage extends Character {
 public Mage(String name, int hp, int baseDamage) {
     super(name, hp, baseDamage);
 }

 @Override
 public void attack() {
     System.out.println(name + " thi triển phép thuật "  + "!");
 }
}

//Lớp ArcaneArcher (Cung thủ phép)
class ArcaneArcher extends Archer {
 public ArcaneArcher(String name, int hp, int baseDamage) {
     super(name, hp, baseDamage);
 }

 @Override
 public void attack() {
     System.out.println(name + " tấn công tầm xa " + "!");
     System.out.println(name + " thi triển phép thuật " + "!");
 }
}


public class rpgGame {
 public static void main(String[] args) {
     
     Character[] characters = {
         new Warrior("Arthur", 110, 15),
         new Archer("Archer", 70, 10),
         new Mage("Gandalf", 60, 10),
         new ArcaneArcher("Sylvanas", 75, 12)
     };

 
     for (Character character : characters) {
         character.attack();
     }
 }
}
