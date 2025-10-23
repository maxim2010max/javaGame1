import java.util.Scanner;

public class SmallMonster extends Monster{
    SmallMonster(int sizeBoard) {
        super(sizeBoard);
    }
    private String image = "\uD83D\uDC7B";

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }


    public boolean taskMonster(int difficultGame){

            int x = r.nextInt(10 * (difficultGame - 1), 10 * difficultGame);
            int y = r.nextInt(10 * (difficultGame - 1), 10 * difficultGame);

            int trueAnswer = x * y;
            System.out.println("Ты попался на малеьнкого монстра. Реши пример за 20 секунд⏰: " + x + " * " + y  + " = ?");
            long start = System.currentTimeMillis();
            System.out.print("Ответ: ");
            Scanner sc = new Scanner(System.in);
            int  ans = sc.nextInt();

            long time = (System.currentTimeMillis() - start) / 1000;
            if (time > 20) {
                System.out.println("⏰Время вышло! Проиграл!");
                return false;
            }


                if (trueAnswer == ans) {
                    System.out.println("Верно! Ты победил монстра");
                    return true;
                }

            System.out.println("Ты проиграл эту битву!");
            return false;
        }

    }



