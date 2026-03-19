package university.oop.example4;

interface Adventurer {
    // กำหนดเมธอดบังคับที่นักผจญภัยทุกคนต้องมี (ไม่ต้องใส่ body ของเมธอด)
    public void useMagic();       // เมธอดสำหรับใช้เวทมนตร์ [cite: 87]
    public void studyMagic();     // เมธอดสำหรับศึกษาเวทมนตร์ [cite: 88]
    public String introduce();    // เมธอดสำหรับแนะนำตัวที่ต้องคืนค่าเป็น String [cite: 89]
}

class Character {
    // ใช้ protected เพื่อให้คลาสลูก (Frieren) สามารถเรียกใช้งานตัวแปรเหล่านี้ได้โดยตรง
    protected String name; 
    protected int age;

    // Constructor สำหรับกำหนดชื่อและอายุให้ตัวละคร
    public Character(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // เมธอดแนะนำตัว คืนค่าเป็นข้อความตามตัวอย่าง Output 
    public String introduce() {
        return "Hello, my name is " + name + " and I am " + age + " years old.";
    }
}
// สืบทอด Character (extends) และใช้งาน Adventurer (implements) 
class Frieren extends Character implements Adventurer {
    
    // ประกาศฟิลด์เฉพาะของคลาส Frieren 
    private int experience;
    private int magicLevel;

    // Constructor รับค่า 4 ตัวตาม Class Diagram [cite: 96, 97]
    public Frieren(String name, int age, int experience, int magicLevel) {
        // เรียกใช้ Constructor ของคลาสแม่ (Character) เพื่อเซ็ต name และ age
        super(name, age); 
        // เซ็ตค่าเฉพาะของ Frieren
        this.experience = experience;
        this.magicLevel = magicLevel;
    }

    // โอเวอร์ไรด์ (Override) เมธอดจากอินเตอร์เฟซ Adventurer ให้ทำงานตามโจทย์ 
    @Override
    public void useMagic() {
        System.out.println("Using magic..."); // แสดงข้อความเมื่อใช้เวทมนตร์ [cite: 107]
    }

    @Override
    public void studyMagic() {
        System.out.println("Studying magic..."); // แสดงข้อความเมื่อศึกษาเวทมนตร์ [cite: 108]
    }

    // เมธอด introduce() ถูกบังคับโดยอินเตอร์เฟซและสืบทอดมาจากคลาสแม่ 
    // เราสามารถเรียกใช้การทำงานจากคลาสแม่ได้เลยเพื่อคืนค่าข้อความตามตัวอย่าง [cite: 110]
    @Override
    public String introduce() {
        return super.introduce(); 
    }
}
public class main {
    //เอาไฟล์ Main ที่เขาให้มาใส่ในนี้เพื่อให้สามารถรันโปรแกรมได้
}
