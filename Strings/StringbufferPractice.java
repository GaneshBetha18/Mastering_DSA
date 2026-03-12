package Strings;

public class StringbufferPractice {
    public static void main(String[] args) {

        //Level 1 – Basic Understanding
        //✅ Q1
        // StringBuffer sb = new StringBuffer();
        // System.out.println(sb.capacity());
        // System.out.println(sb.length());

        //✅ Q2
        // StringBuffer s1 = new StringBuffer("Java");
        // System.out.println(s1.capacity());
        // System.out.println(s1.length());

        //✅ Q3
        // StringBuffer s1 = new StringBuffer(50);
        // System.out.println(s1.capacity());

        //🟡 Level 2 – Capacity Growth Logic
        //✅ Q4
        // StringBuffer sb = new StringBuffer();
        // sb.append("abcdefghijklmnop");
        // System.out.println(sb.capacity());

        //✅ Q5
        // StringBuffer sb = new StringBuffer();  //(formula = New Capacity = (Old Capacity × 2) + 2)
        // sb.append("abcdefghijklmnopq");
        // System.out.println(sb.capacity());

        //🟠 Level 3 – Mixed Operations
        //✅ Q6
        // StringBuffer sb = new StringBuffer("Hello");
        // sb.append("World");
        // System.out.println(sb.capacity());
        // System.out.println(sb.length());

        //✅ Q7
        // StringBuffer sb = new StringBuffer(10);
        // sb.append("12345678901");
        // System.out.println(sb.capacity());

        //✅ Q8
        //Write a program that:
        //Creates a StringBuffer with initial capacity 5
        //Adds characters until capacity increases
        //Prints old and new capacity
        // StringBuffer s1 = new StringBuffer(5);
        // System.out.println(s1.capacity()); //old capacity

        // s1.append("BethaGanesh");
        // System.out.println(s1.capacity()); //new capacity

        //✅ Q9
        // StringBuffer sb = new StringBuffer("ABCDE");
        // sb.delete(1, 3);
        // System.out.println(sb);
        // System.out.println(sb.capacity());

        //🔥 StringBuffer – Practice Questions (Method Wise)
        //✅ Q1
        // StringBuffer sb = new StringBuffer("Java");
        // sb.append(" Programming");
        // System.out.println(sb);

        //🟢 1️⃣ append()
        //✅ Q2
        // StringBuffer sb = new StringBuffer();
        // sb.append(10);
        // sb.append(20);
        // System.out.println(sb);

        //🟢 2️⃣ insert()
        // ✅ Q3
        // StringBuffer s1 = new StringBuffer("Hello");
        // s1.insert(0, "Betha ");
        // System.out.println(s1);

        //✅ Q4
        // StringBuffer s1 = new StringBuffer("ABCDE");
        // s1.insert(1, "XX");
        // System.out.println(s1);

        //🟡 3️⃣ delete()
        //✅ Q5
        // StringBuffer s1 = new StringBuffer("Programming");
        // s1.delete(3,6);
        // System.out.println(s1);

        //✅ Q6
        // StringBuffer s1 = new StringBuffer("ABCDE");
        // s1.delete(1, s1.length());
        // System.out.println(s1);

        //🟡 4️⃣ replace()
        //✅ Q7
        // StringBuffer s1 = new StringBuffer("ABCDE");
        // s1.replace(0,5,"XY");
        // System.out.println(s1);

        //✅ Q8
        // StringBuffer s1 = new StringBuffer("HelloWorld");
        // s1.replace(5,10, "Java");
        // System.out.println(s1);

        //🟠 5️⃣ reverse()
        //✅ Q9
        // StringBuffer s1 = new StringBuffer("Varun");
        // s1.reverse();
        // System.out.println(s1);

        //✅ Q10
        // StringBuffer s1 = new StringBuffer("12345");
        // s1.reverse();
        // s1.append("67");
        // s1.insert(0,67);
        // System.out.println(s1);

        //🔴 6️⃣ capacity() & length()
        //✅ Q11
        
    }
}
