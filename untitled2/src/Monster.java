import java.util.Random;
import java.util.Scanner;

public class Monster {
    private String image = "\uD83E\uDDDF\u200D";
    private final int x, y;
    Random r = new Random();
    Monster(int sizeBoard) {
        this.y = r.nextInt(sizeBoard - 1);
        this.x = r.nextInt(sizeBoard);
    }
    public String getImage() {
        return image;
    }
    public int getY() {
        return y;
    }
    public int getX() {
        return x;
    }
    public boolean conflictPerson(int perX, int perY) {
        return perY - 1 == this.y && perX - 1 == this.x;
    }
    public void setImage(String image) {
        this.image = image;
    }
    public boolean taskMonster(int difficultGame) {
        if (difficultGame <= 2) {

            int x = r.nextInt(50);
            int y = r.nextInt(100);
            int z = r.nextInt(300);
            int a = z - (x + y);

            System.out.println("Реши задачу чтобы победить монстра: всего у 3 монстров  " + z + " единиц силы. У первого монстра " + x + " единиц. А второго " + y + " единиц. Сколько едениц у 3 монстра?");
            Scanner sc = new Scanner(System.in);
            int ans = sc.nextInt();
            if (ans == a) {
                System.out.println("Верно! Ты победил монстра");
                return true;
            }
            System.out.println("Ты проиграл эту битву!");
            return false;
        }
        else if (difficultGame == 3 || difficultGame == 4) {
            String[][] falue = {
                    // {нужно перевезти, нужно перевезти, нужно перевезти ограничение1, ограничение2, ответ}
                    {"волка", "козу", "капусту", "волка с козой", "козу с капустой", "козу"},
                    {"льва", "антилопу", "траву", "льва с антилопой", "антилопу с травой", "антилопу"},
                    {"лису", "курицу", "зерно", "лису с курицей", "курицу с зерном", "курицу"},
                    {"кошку", "мышь", "сыр", "кошку с мышью", "мышь с сыром", "мышь"},
                    {"собаку", "кошку", "корм", "собаку с кошкой", "кошку с кормом", "кошку"},
                    {"медведя", "рыбу", "мёд", "медведя с рыбой", "рыбу с мёдом", "рыбу"},
                    {"орла", "кролика", "морковь", "орла с кроликом", "кролика с морковью", "кролика"},
                    {"тигра", "оленя", "ягоды", "тигра с оленем", "оленя с ягодами", "оленя"}
            };
            String[] randomV = falue[r.nextInt(falue.length)];
            System.out.println("Нужно перевезти через реку " + randomV[0] + ", " + randomV[1] + " и " + randomV[2] + ".");
            System.out.println("Лодка вмещает только тебя и один предмет.");
            System.out.println("Нельзя оставлять " + randomV[3] + " или " + randomV[4] + ".");
            System.out.println("Кого везёшь первым?");
            Scanner scanner = new Scanner(System.in);
            String answer = scanner.nextLine();
            if (answer.equals(randomV[5])){
                System.out.println("Верно! Ты победил монстра");
                return true;
            }System.out.println("Ты проиграл эту битву!");
            return false;;
        }else {
            int[][] validCombinations = {
                    {5, 10, 2, 25},
                    {3, 8, 2, 19},
                    {7, 14, 2, 35},
                    {4, 12, 3, 20},
                    {8, 16, 3, 28},
                    {6, 18, 3, 30},
                    {10, 20, 2, 50},
                    {2, 13, 3, 18},
                    {1, 7, 2, 13}
            };
            int[] combination = validCombinations[r.nextInt(validCombinations.length)];
            int a = combination[0];
            int b = combination[1];
            int c = combination[2];
            int age = combination[3];
            System.out.println("Реши задачу");
            System.out.println("Мудрец говорит: 'Через " + a + " лет мне будет в " + c + " раза больше лет, " +
                    "чем было " + b + " года назад'. Сколько лет мудрецу?");
            Scanner scanner = new Scanner(System.in);
            int answer = scanner.nextInt();
            if (answer == age) {
                System.out.println("Верно! Ты победил монстра");
                return true;
            } System.out.println("Ты проиграл эту битву!");
            return false;
        }
    }
}
