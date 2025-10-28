//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String castle = "\uD83D\uDDFC";
        int sizeBoard = 5;

        Person person = new Person(sizeBoard);


        int step = 0;
        int fightDone = 0;

        String[][] board = new String[sizeBoard][sizeBoard];
        for (int y = 0; y < sizeBoard; y++) {
            for (int x = 0; x < sizeBoard; x++) {
                board[y][x] = "  ";
            }
        }


        int countMonster = sizeBoard * sizeBoard - sizeBoard - 5;
        Random r = new Random();

        // для работы сбольшим количеством монстров воспользуемся массивом
        Monster[] arrMonster = new Monster[countMonster + 1];
        int count = 0;
        Monster test;

        while (count <= countMonster) {
            if (r.nextBoolean()) {
                test = new Monster(sizeBoard);
            } else {
                test = new BigMonster(sizeBoard);
            }
            if (board[test.getY()][test.getX()].equals("  ")) {
                board[test.getY()][test.getX()] = test.getImage();
                arrMonster[count] = test;
                count++;
            }

        }

        int castleX = r.nextInt(sizeBoard);
        int castleY = 0;


        board[castleY][castleX] = castle;

        System.out.println("Привет! Ты готов начать играть в игру? (Напиши: да или нет)");

        Scanner sc = new Scanner(System.in);
        String answer = sc.nextLine();

        switch (answer) {
            case "да", "yes", "da", "ДА", "YES", "DA" -> {
                System.out.println("Выбери сложность игры (от 1 до 5):");
                int difficultGame = sc.nextInt();
                if (difficultGame <= 5 && difficultGame >= 1) {
                    System.out.println("Выбранная сложность:\t" + difficultGame);

                    int x = person.getX();
                    int y = person.getY();

                    while (person.live > 0) {
                        board[person.getY() - 1][person.getX() - 1] = person.getImage();
                        outputBoard(board, person.getLive());
                        System.out.println("Введите направление хода (по wasd)");
                        System.out.println("Помни: монстр не позволит ударить себя дважды подряд с одной стороны!");

                       answer = sc.nextLine();
                       switch (answer){
                           case "ц", "w", "Ц", "W" -> {
                               x = person.getX();
                               y--;
                           }
                           case "ф", "a", "Ф", "A" -> {
                               x--;
                               y = person.getY();
                           }
                           case "ы", "s", "Ы", "S" -> {
                               x = person.getX();
                               y++;
                           }
                           case "в", "d", "В", "D" -> {
                               x++;
                               y = person.getY();
                           }
                           default -> System.out.println("Данные введены неккоректно");
                       }

                        // проверка
                        if (person.moveCorrect(x, y, sizeBoard)) {
                            String next = board[y - 1][x - 1];
                            if (next.equals("  ")) {
                                board[person.getY() - 1][person.getX() - 1] = "  ";
                                person.move(x, y);
                                step++;
                                System.out.println("Ход корректный");
                            } else if (next.equals(castle)) {
                                step++;
                                System.out.println("Вы прошли игру!");
                                System.out.println("Ходов сделано: " + step);
                                System.out.println("Битв выиграно: " + fightDone);
                                if (difficultGame >= 3){
                                    System.out.println("Больших монстров побеждено: " + BigMonster.defeatedBig);
                                }
                                break;
                            } else {
                                for (Monster monster : arrMonster) {
                                    if (monster.conflictPerson(x, y)) {
                                        if (monster.taskMonster(difficultGame)) {
                                            board[person.getY() - 1][person.getX() - 1] = "  ";
                                            person.move(x, y);
                                            step++;
                                            fightDone++;

                                        } else {
                                            person.downLive();
                                            step++;
                                        }
                                        break;
                                    }
                                }
                            }
                        } else {
                            System.out.println("Неккоректный ход");
                        }
                    }
                    if (person.live <= 0) {
                        System.out.println("Вы проиграли, игра окончена!");
                        System.out.println("Ходов сделано: " + step);
                        System.out.println("Битв выиграно: " + fightDone);
                        if (difficultGame >= 3){
                            System.out.println("Больших монстров побеждено: " + BigMonster.defeatedBig);
                        }
                    }
                } else {
                    System.out.println("Данные введены неккоректно");
                }
            }
            case "нет", "no", "net" -> System.out.println("Жаль, приходи еще!");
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

