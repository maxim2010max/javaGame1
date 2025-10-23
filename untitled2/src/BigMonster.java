import java.util.Scanner;

public class BigMonster extends Monster{

    private String image = "\uD83D\uDC79";

    BigMonster(int sizeBoard) {
        super(sizeBoard);
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    @Override
    public boolean taskMonster(int difficultGame) {

        String[] words = {"ПРИВЕТ", "КОМПЬЮТЕР", "ПРОГРАММА", "АЛГОРИТМ", "КОДЕКС", "ФИЗИКА", "ХИМИЯ", "ЛОГИКА", "СИСТЕМА",
                "МЕТОД", "ЦИФРА", "ФОРМУЛА", "СХЕМА", "ТЕОРИЯ", "АЛГОРИТМ", "ПРОГРАММА", "ФУНКЦИЯ", "МОДЕЛЬ", "КЛАСС",
                "ОБЪЕКТ", "СЕРВЕР", "ДАННЫЕ", "СЕТЬ", "ФАЙЛ", "ШИФРОВКА", "ДЕКОДЕР", "СИНТАКСИС", "КОМПИЛЯТОР", "БАЗДАННЫХ",
                "СЕРВИС", "ДОМЕН", "ХОСТИНГ", "ТРАФИК", "ПРОТОКОЛ", "ПАРОЛЬ", "ШИФРАТОР", "ДЕШИФРАТОР", "КОДИРОВКА", "ПРОГРАММИСТ",
                "СИСТЕМА", "ПРОЦЕСС", "ФАЙЛОВЫЙ", "СЕТЕВОЙ", "ВЫЧИСЛЕНИЕ", "ШИФРОВАНИЕ", "СЕРТЕФИКАТ", "ТЕЛЕВИЗОР", "МОНОГРАММА", "ИНФОРМАТИКА", "ОБОРУДЫВАНИЕ", "КЛАВИАТУРА", "МОНИТОР", "КОЛОНКИ", "ГРАМОТА", "ГЕОГРАФИЯ", "СОЛНЦЕ", "УЧЕБНИК", "КОФЕЙНЯ", "РАБОТА", "ЦЕЗАРЬ"};
        String[] easyWords = {"МАМА", "ПАПА", "ДОМ", "КОТ", "СОН"};
        int sdvig = difficultGame + 1;
        System.out.println("Решите шифр Цезаря (сдвиг на: " + sdvig + " символа алфавита, все буквы заглавные!):");
        if (difficultGame <= 1) {

            int shifrIndex = r.nextInt(easyWords.length);
            String randomWord = easyWords[shifrIndex];
            String encrypted = sdvigWord(randomWord, sdvig);
            System.out.println("Зашиврованное слово: " + encrypted);
            Scanner scanner = new Scanner(System.in);
            String answer = scanner.nextLine();
            return answer.equals(randomWord);
        } else {
            int shifrIndex2 = r.nextInt(easyWords.length);

            String randomWord2 = words[shifrIndex2];
            String encrypted = sdvigWord(randomWord2, sdvig);


            System.out.println("Зашиврованное слово: " + encrypted);
            Scanner scanner = new Scanner(System.in);
            String answer = scanner.nextLine();
            return answer.equals(randomWord2);


        }
    }

    private String sdvigWord(String text, int sdvig) {
        String alphabet = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ";
        StringBuilder result = new StringBuilder();
        for (char c : text.toCharArray()) {
            int index = alphabet.indexOf(c);
            if (index != -1) {
                int newpos = (index + sdvig) % 33;

                result.append(alphabet.charAt(newpos));
            } else {
                result.append(c);
            }
        }
        return result.toString();

    }


}