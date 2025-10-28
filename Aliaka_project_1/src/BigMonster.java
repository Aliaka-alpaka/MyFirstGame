import java.util.Scanner;

public class BigMonster extends Monster{

    static int defeatedBig = 0;

    private String image = "\uD83D\uDC7E";

    BigMonster(int sizeBoard) {
        super(sizeBoard);
    }

    @Override
    public String getImage() {
        return image;
    }

    @Override
    public void setImage(String image) {
        this.image = image;
    }

    // переопредилим метод:
    @Override
    public boolean taskMonster(int difficultGame){
        if (difficultGame == 1) {
            int x = r.nextInt(100);
            int y = r.nextInt(100);
            int trueAnswer = x + y;
            System.out.println("Реши пример: " + x + " + " + y + " = ?");
            Scanner sc = new Scanner(System.in);
            int ans = sc.nextInt();
            if (trueAnswer == ans) {
                System.out.println("Верно! Ты победил монстра");
                return true;
            } else {
                System.out.println("Ты проиграл эту битву!");
                return false;
            }
        }
        if (difficultGame == 2) {
            int x = r.nextInt(-100, 100);
            int y = r.nextInt(-100, 100);
            int trueAnswer = x + y;
            System.out.println("Реши пример: " + x + " + " + y + " = ?");
            Scanner sc = new Scanner(System.in);
            int ans = sc.nextInt();
            if (trueAnswer == ans) {
                System.out.println("Верно! Ты победил монстра");
                return true;
            } else {
                System.out.println("Ты проиграл эту битву!");
                return false;
            }
        }
        if (difficultGame == 3 || difficultGame == 4) {
            int x = r.nextInt(-10, 10);
            int y = r.nextInt(-10, 100);
            int z = r.nextInt(-100, 100);
            int trueAnswer = x * y + z;
            System.out.println("Реши пример: " + x + " * " + y + " + " + z + " = ?");
            Scanner sc = new Scanner(System.in);
            int ans = sc.nextInt();
            if (trueAnswer == ans) {
                System.out.println("Верно! Ты победил монстра");
                defeatedBig++;
                return true;
            }
            System.out.println("Ты проиграл эту битву!");
            return false;
        }
        if (difficultGame == 5) {

            int x = r.nextInt(50, 200);
            int y = r.nextInt(10, 100);
            int z = r.nextInt(-100, 100);
            int trueAnswer = x / y + z;
            System.out.println("Реши пример: " + x + " : " + y + " + " + z + " = ?");
            Scanner sc = new Scanner(System.in);
            int ans = sc.nextInt();
            if (trueAnswer == ans) {
                System.out.println("Верно! Ты победил монстра");
                defeatedBig++;
                return true;
            }
            System.out.println("Ты проиграл эту битву!");
            return false;

        }
        return false;
    }

    public boolean taskMonster() {
        return super.taskMonster(0);
    }
}