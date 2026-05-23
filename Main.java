public class Main {
public static void main(String[] args) {
msg("佐藤"); msg("山田", "始めまして");
}
//staticメソッド1
static void msg(String name) { System.out.println("こんにちは、" + name + "です"); }
//staticメソッドのオーバーロード
static void msg(String name, String greeting) { System.out.println(greeting + "、" + name + "です"); }

}