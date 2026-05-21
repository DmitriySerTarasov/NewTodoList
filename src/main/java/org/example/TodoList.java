package org.example;


import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;



public class TodoList {
    public static void saveToFile(ArrayList<String> list, String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (String task : list) {
                writer.println(task);
            }
            System.out.println("Задачи сохранены в файл: " + filename);
        } catch (IOException e) {
            System.out.println("Ошибка при сохранении: " + e.getMessage());
        }
    }
    public static void loadFile(ArrayList<String> list, String filename) {
        File file = new File(filename);
        if (!file.exists()) {
            return;
        }
        try (BufferedReader reader = new BufferedReader((new FileReader(file)))) {
            String line;
            while ((line = reader.readLine()) != null) {
                list.add(line);
            }
            System.out.println("Загружено задач: " + list.size());
        } catch (IOException e) {
            System.out.println("ошибка при загрузке: " + e.getMessage());
        }
    }
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        loadFile(list, "tasks.txt");

        int choise;

        while (true) {
            System.out.println("Выбирите действие: ");
            System.out.println("1. Добавить задачу: ");
            System.out.println("2. Удалить задачу: ");
            System.out.println("3. Показать список задач");
            System.out.println("4. Выход");
            System.out.println("5. редактировать задачу.");
            choise = scanner.nextInt();
            scanner.nextLine();


            switch (choise) {
                case 1:
                    System.out.println("Введите задачу: ");
                    String task = scanner.nextLine();
                    list.add(task);
                    System.out.println("Задача добавлена");
                    break;
                case 2:
                    if (list.isEmpty()) {
                        System.out.println("Список задач пуст");
                    } else {
                        System.out.println("Выберите задачу для удаления: ");
                        int index = scanner.nextInt();
                        if (index >= 1 && index <= list.size()) {
                            list.remove(index - 1);
                            System.out.println("Задача удалена.");
                        } else {
                            System.out.println("Неверный номер");
                        }
                    }
                    break;
                case 3:
                    if (list.isEmpty()) {
                        System.out.println("Список пуст");
                    } else {
                        System.out.println("Список задач: ");
                        for (int i = 0; i < list.size(); i++) {
                            System.out.println((i + 1) + " " + list.get(i));
                        }
                    }
                    break;

                case 4:
                    saveToFile(list, "tasks.txt");
                    System.out.println("Выход выполнен успешно.");
                    scanner.close();
                    return;
                case 5:
                    if (list.isEmpty()) {
                        System.out.println("Список пуст.");
                    } else {
                        System.out.println("Введите номер задачи для редактирования: ");
                        int editIndex = scanner.nextInt();
                        scanner.nextLine();
                        if (editIndex >= 1 && editIndex <= list.size()) {
                            System.out.println("введите новый текст задачи: ");
                            String newTask = scanner.nextLine();
                            list.set(editIndex - 1, newTask);
                            System.out.println("Задача обновлена.");
                        } else {
                            System.out.println("Неверный номер.");
                        }
                    }
                    break;
                default:
                    System.out.println("Неверный выбор");
            }

        }


    }
}







































