import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String castle = "\uD83C\uDFF0";
        int sizeBoard = 5;
        Person person = new Person(sizeBoard);
        int step = 0;
        String[][] board = new String[sizeBoard][sizeBoard];
        for (int y = 0; y < sizeBoard; y++) {
            for (int x = 0; x < sizeBoard; x++) {
                board[y][x] = "  ";
            }
        }
        int countMonster = sizeBoard * sizeBoard - sizeBoard - 5;
        Random r = new Random();
        Monster[] arrMonster = new Monster[countMonster + 1];
        int count = 0;
        Monster test;
        while (count <= countMonster){
            if (r.nextBoolean()) {
                test = new Monster(sizeBoard);
            }else if(r.nextBoolean()) {
                test = new BigMonster(sizeBoard);
            } else{
                test = new SmallMonster(sizeBoard);
            }
            if (board[test.getY()][test.getX()].equals("  ")){
                board[test.getY()][test.getX()] = test.getImage();
                arrMonster[count] = test;
                count++;
            }
        }
        int castleX = r.nextInt(sizeBoard);
        int castleY = 0;

        board[castleY][castleX] = castle;

        System.out.println("Привет! Ты готов начать играть в игру? (Напиши: ДА или НЕТ)");

        Scanner sc = new Scanner(System.in);
        String answer = sc.nextLine();
        System.out.println("Ваш ответ:\t" + answer);

        switch (answer) {
            case "ДА", "Да", "да" -> {
                System.out.println("Ваша цель спасти принцессу. У вас на пути встречаются разные монстры: \uD83D\uDC7B - мини-монстр, \uD83E\uDDDF\u200D - средний монстр, \uD83D\uDC79 - большой монстр.");
                System.out.println("Выбери сложность игры(от 1 до 5):");
                int difficultGame = sc.nextInt();
                System.out.println("Выбранная сложность:\t" + difficultGame);
                while (true) {
                    board[person.getY() - 1][person.getX() - 1] = person.getImage();
                    outputBoard(board, person.getLive());
                    System.out.println("Введите куда будет ходить персонаж(ход возможен только по вертикали и горизонтали на одну клетку;" +
                            "\nКоординаты персонажа - (x: " + person.getX() + ", y: " + person.getY() + "))");
                    int x = sc.nextInt();
                    int y = sc.nextInt();

                    if (person.moveCorrect(x, y)) {
                        String next = board[y - 1][x - 1];
                        if (next.equals("  ")) {
                            board[person.getY() - 1][person.getX() - 1] = "  ";
                            person.move(x, y);
                            step++;
                            System.out.println("Ход корректный; Новые координаты: " + person.getX() + ", " + person.getY() +
                                    "\nХод номер: " + step);
                        } else if (next.equals(castle)) {
                            //castleFinish(difficultGame,person);
                            String[] questions = {
                                    "Чем больше ты у меня берешь, тем больше я становлюсь",
                                    "Два конца, два кольца, посередине гвоздик",
                                    "Я легок как перо, но даже самый сильный человек не может удержать меня долго",
                                    "Что принадлежит тебе, но другие используют это чаще, чем ты?",
                                    "Что умирает, когда начинает жить?"
                            };
                            String[] answers = {"яма", "ножницы", "дыхание", "имя", "свеча"};
                            System.out.println("Поздравляю! Вы добрались до замка! Решите загадку:");
                            System.out.println(questions[difficultGame - 1]);
                            Scanner sc1 = new Scanner(System.in);
                            String userAnswer = sc1.nextLine();
                            if (userAnswer.equals(answers[difficultGame - 1])) {
                                System.out.println("Поздравляю! Вы спасли принцессу!");
                                break;
                            } else {
                                System.out.println("К сожалению, вы попали в ловушку(");
                                person.downLive();
                            }
                        }else {
                            for (Monster monster : arrMonster) {
                                if (monster.conflictPerson(x, y)) {
                                    if (monster.taskMonster(difficultGame)) {
                                        board[person.getY() - 1][person.getX() - 1] = "  ";
                                        person.move(x, y);

                                    } else {
                                        person.downLive();
                                    }
                                    break;
                                }
                            }
                        }
                    } else {
                        System.out.println("Неккоректный ход");
                    }
                }
            }
            case "НЕТ","Нет","нет" -> System.out.println("Жаль, приходи еще!");
            default -> System.out.println("Данные введены неккоректно");
        }
    }
    static void outputBoard(String[][] board, int live) {
        String leftBlock = "| ";
        String rightBlock = "|";
        String wall = "+ —— + —— + —— + —— + —— +";

        for (String[] raw : board) {
            System.out.println(wall);
            for (String col : raw) {
                System.out.print(leftBlock + col + " ");
            }
            System.out.println(rightBlock);
        }
        System.out.println(wall);


        System.out.println("Количество жизней:\t" + live + "\n");
    }
}