/*
Текстовый файл содержит только заглавные буквы латинского алфавита
(ABC…Z). Определите символ,
который чаще всего встречается в файле сразу после буквы A.
Например, в тексте ABCAABADDD после буквы A два раза стоит B,
по одному разу  — A и D. Для этого текста ответом будет B.
Для выполнения этого задания следует написать программу.
Ниже приведён файл, который необходимо обработать с помощью данного алгоритма.
 */

import java.nio.file.*;
public class Main {
    public static void main(String[] args) throws Exception {// Читаем весь файл в строку
        String s;
        s = Files.readString(Paths.get();

        // Начальная строка с алфавитом
        String s1 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

        // Обрабатываем строку: для каждой 'A' перемещаем следующий символ в конец s1
        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) == 'A') {
                // Находим следующий символ после 'A'
                char nextChar = s.charAt(i + 1);// Или укажите полный путь к вашему файлу
                String s = Files.readString(Paths.get("C:\\Users\\анна\\Desktop\\24.txt"));}
        }
        // Ищем самый частый последовательный символ в s1
        char maxChar = ' ';
        int maxCount = 0;
        int currentCount = 1;

        // Проходим по строке и считаем последовательности
        for (int i = 0; i < s1.length() - 1; i++) {
            // Если текущий символ равен следующему
            if (s1.charAt(i) == s1.charAt(i + 1)) {
                currentCount++;  // Увеличиваем счетчик
            } else {
                currentCount = 1;  // Сбрасываем счетчик
            }

            // Если нашли новую максимальную последовательность
            if (currentCount > maxCount) {
                maxCount = currentCount;  // Обновляем максимум
                maxChar = s1.charAt(i);   // Запоминаем символ
            }
        }

        // Выводим результат
        System.out.println(maxChar);
    }
}