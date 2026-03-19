package university.oop.example1_2;

class Weapon {
    // ประกาศตัวแปร (Attributes) ตาม Class Diagram โดยใช้ access modifier แบบ private (-)
    private String name;      // เก็บชื่อของอาวุธ
    private String type;      // เก็บประเภทของอาวุธ
    private String attribute; // เก็บธาตุหรือคุณลักษณะของอาวุธ
    private int attack;       // เก็บค่าพลังโจมตีของอาวุธ
    private int magic;        // เก็บค่าพลังเวทมนตร์ของอาวุธ

    // Constructor สำหรับกำหนดค่าเริ่มต้นเมื่อมีการสร้าง Object Weapon
    public Weapon(String name, String type, String attribute, int attack, int magic) {
        this.name = name;           // นำค่า name ที่รับมา กำหนดให้กับตัวแปร name ของคลาส
        this.type = type;           // นำค่า type ที่รับมา กำหนดให้กับตัวแปร type ของคลาส
        this.attribute = attribute; // นำค่า attribute ที่รับมา กำหนดให้กับตัวแปร attribute ของคลาส
        this.attack = attack;       // นำค่า attack ที่รับมา กำหนดให้กับตัวแปร attack ของคลาส
        this.magic = magic;         // นำค่า magic ที่รับมา กำหนดให้กับตัวแปร magic ของคลาส
    }

    // เมธอด Getter สำหรับดึงค่าตัวแปรออกไปใช้
    public String getName() {
        return name;  // คืนค่าชื่ออาวุธ
    }

    public int getAttack() {
        return attack; // คืนค่าพลังโจมตีของอาวุธ
    }

    public int getMagic() {
        return magic;  // คืนค่าพลังเวทมนตร์ของอาวุธ
    }

    // เมธอด Setter สำหรับอัปเดตหรือแก้ไขค่าตัวแปร
    public void setName(String name) {
        this.name = name;  // แก้ไขชื่ออาวุธเป็นค่าใหม่ที่รับเข้ามา
    }

    public void setAttack(int attack) {
        this.attack = attack; // แก้ไขค่าพลังโจมตีเป็นค่าใหม่ที่รับเข้ามา
    }

    public void setMagic(int magic) {
        this.magic = magic;   // แก้ไขค่าพลังเวทมนตร์เป็นค่าใหม่ที่รับเข้ามา
    }
}

class Hunter {
    // ประกาศตัวแปรพร้อมกำหนดค่าเริ่มต้นตามที่โจทย์ระบุ
    private String name = "Sung jin woo"; // กำหนดชื่อตัวละครเริ่มต้นเป็น Sung jin woo
    private String race = "Human";        // กำหนดเผ่าพันธุ์เริ่มต้นเป็น Human
    private String job = "Hunter Rank S"; // กำหนดอาชีพเริ่มต้นเป็น Hunter Rank S
    
    // ประกาศตัวแปรสถานะต่างๆ ของตัวละคร
    private int level;      // เก็บระดับของตัวละคร
    private double hp;      // เก็บค่าพลังชีวิต (สังเกตว่าเป็น double ตาม Class Diagram)
    private int attack;     // เก็บค่าพลังโจมตี
    private int magic;      // เก็บค่าพลังเวทมนตร์
    private int defense;    // เก็บค่าพลังป้องกัน
    private int speed;      // เก็บค่าความเร็ว
    private int luck;       // เก็บค่าโชคดี
    private Weapon weapon;  // เก็บ Object ของอาวุธที่ตัวละครสวมใส่ (ความสัมพันธ์แบบ Association)

    // Constructor รับค่า level และคำนวณค่าสถานะต่างๆ
    public Hunter(int level) {
        this.level = level;            // กำหนดค่า level ตามที่ส่งเข้ามา
        this.hp = level * 52;          // คำนวณ HP: level คูณ 52 
        this.attack = level * 70;      // คำนวณ Attack: level คูณ 70
        this.magic = level * 55;       // คำนวณ Magic: level คูณ 55
        this.defense = level * 50;     // คำนวณ Defense: level คูณ 50
        this.speed = level * 98;       // คำนวณ Speed: level คูณ 98
        this.luck = level * 40;        // คำนวณ Luck: level คูณ 40
    }

    // เมธอดสำหรับสวมใส่อาวุธ
    public void equipWeapon(Weapon weapon) {
        this.weapon = weapon;                    // นำอาวุธที่รับมา ใส่ให้กับตัวละคร
        this.attack += weapon.getAttack();       // เอาค่าพลังโจมตีของอาวุธ มาบวกเพิ่มให้พลังโจมตีของตัวละคร
        this.magic += weapon.getMagic();         // เอาค่าพลังเวทมนตร์ของอาวุธ มาบวกเพิ่มให้พลังเวทของตัวละคร
    }

    // เมธอดสำหรับแสดงผลข้อมูลตัวละคร (อิงรูปแบบ output จากโจทย์)
    public String toString() {
        // เช็คว่ามีอาวุธสวมใส่หรือไม่ ถ้ามีให้ดึงชื่อมาแสดง ถ้าไม่มีให้แสดงเป็น None ป้องกัน Error
        String equipmentName = (weapon != null) ? weapon.getName() : "None";

        // คืนค่า String ที่ต่อข้อความกันตามรูปแบบที่กำหนดในตัวอย่าง Output
        return name + " " + race + " " + job + "\n" +
            "Equipment: " + equipmentName + "\n" +
            "level: " + level + "\n" +
            "hp: " + hp + "\n" +
            "attack: " + attack + "\n" +
            "magic: " + magic + "\n" +   // ในเอกสารมีพิมพ์ตกบรรทัด แต่จัดให้อยู่รูปแบบเดียวกันเพื่อความถูกต้อง
            "defend: " + defense + "\n" + // สะกด defend ตามตัวอย่าง Output ของโจทย์
            "speed: " + speed + "\n" +
            "luck: " + luck;
    }
}
public class Main {
    //เอาไฟล์ Main ที่เขาให้มาใส่ในนี้เพื่อให้สามารถรันโปรแกรมได้
}
