package university.oop.example3;

class Monster {
    // ประกาศตัวแปรแบบ protected เพื่อให้คลาสลูก (Slime, Dragon) สามารถเข้าถึงได้
    protected String name;         // ชื่อมอนสเตอร์
    protected int age;             // อายุมอนสเตอร์
    protected String size;         // ขนาดมอนสเตอร์
    protected String[] evolution;  // อาเรย์เก็บชื่อร่างวิวัฒนาการ

    // Constructor รับค่าเริ่มต้นและกำหนดให้ตัวแปรในคลาส
    public Monster(String name, int age, String size) {
        this.name = name;
        this.age = age;
        this.size = size;
    }

    // เมธอดสำหรับกำหนดค่าอาเรย์ร่างวิวัฒนาการ
    public void setEvolution(String[] evolution) {
        this.evolution = evolution;
    }

    // เมธอดสำหรับสร้างมอนสเตอร์ร่างใหม่
    public Monster getMonster() {
        // คืนค่า Object Monster ตัวใหม่ โดยใช้ชื่อจาก evolution ช่องที่ 0 ส่วนอายุและขนาดใช้ค่าเดิมจากตัวมันเอง
        return new Monster(this.evolution[0], this.age, this.size);
    }

    // เมธอดแสดงรายละเอียดของมอนสเตอร์
    public String toString() {
        // นำค่าตัวแปรต่างๆ มาต่อกันเป็นข้อความขึ้นบรรทัดใหม่ (\n) ตามรูปแบบ Output ของโจทย์
        return "Name: " + name + "\n" +
                "age: " + age + "\n" +
                "size: " + size;
    }
}
class Slime extends Monster { // ใช้ extends เพื่อสืบทอดคลาส Monster
    private int body; // ตัวแปรเก็บค่าร่างกายเฉพาะของสไลม์

    // Constructor ของ Slime รับ Object Monster และค่า body
    public Slime(Monster monster, int body) {
        // ใช้คำสั่ง super() เพื่อส่งค่า name, age, size จาก Object monster ไปให้ Constructor ของคลาสแม่ทำงาน
        super(monster.name, monster.age, monster.size);
        this.body = body; // กำหนดค่า body
    }

    // เขียนทับ (Override) เมธอด toString() ของคลาสแม่
    @Override
    public String toString() {
        // เรียกใช้ super.toString() เพื่อดึงข้อความจากคลาสแม่มา แล้วนำมาต่อกับข้อความ body ของสไลม์เอง
        return super.toString() + "\n" +
                "body: " + body;
    }
}
class Dragon extends Monster { // ใช้ extends เพื่อสืบทอดคลาส Monster
    private String breath; // ตัวแปรเก็บธาตุที่มังกรพ่นได้ (เช่น Fire)

    // Constructor ของ Dragon รับ Object Monster และค่า breath
    public Dragon(Monster monster, String breath) {
        // ส่งค่า name, age, size จาก Object monster ไปให้คลาสแม่ (Monster) เป็นคนจัดการ
        super(monster.name, monster.age, monster.size);
        this.breath = breath; // กำหนดค่า breath
    }

    // เขียนทับ (Override) เมธอด toString() ของคลาสแม่
    @Override
    public String toString() {
        // ดึงข้อความจากคลาสแม่มาต่อกับข้อความ breath
        return super.toString() + "\n" +
               "breath " + breath; // ไม่ใส่เครื่องหมาย : เพื่อให้ผลลัพธ์ตรงกับที่โจทย์ต้องการ
    }
}
public class main {
    //เอาไฟล์ Main ที่เขาให้มาใส่ในนี้เพื่อให้สามารถรันโปรแกรมได้
}
