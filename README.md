# Лабораторная работа № 1 — Java

В `src/lr1` находятся 5 примеров и 10 самостоятельных заданий, в `src/timus/Main.java` — решение задачи № 1293 «Эния».

## Запуск в IntelliJ IDEA

Откройте каталог `java-lab-1` через File → Open, затем выберите установленный JDK в File → Project Structure → Project. Каталог `src` отмечен как исходный. Для запуска выберите нужный класс и нажмите Run рядом с методом `main`.

## Компиляция в командной строке Windows

Из корневого каталога проекта:

```cmd
mkdir out
javac -encoding UTF-8 -d out src\lr1\*.java src\timus\Main.java
java -cp out lr1.Example1
java -cp out lr1.Task9
java -cp out timus.Main
```

Для воспроизведения команд из методички без пакетов:

```cmd
cd java_ex
javac -encoding UTF-8 Example1.java
java Example1
```

## Timus

https://acm.timus.ru/problem.aspx?space=1&num=1293&locale=ru

Перед отправкой решения на Timus скопируйте код `src/timus/Main.java` **без первой строки `package timus;`**. Выводится только число, без приглашения ко вводу. В примере `5 2 3` результат `60`.

Задачи 5–7 используют текущий календарный год; точный возраст без даты рождения определить нельзя. В Example5 используется точка как десятичный разделитель.
