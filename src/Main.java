import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

//Задание 1
        //Ввожу "ввод с клавиатуры" для более лёгкой проверки кода.


        System.out.print("Введите дату: "); //Строка запроса даты для проверки дня недели
        int firstFriday = scanner.nextInt(); // Ввод даты

        //Даты пятниц с условием что понедельник - 1 число
        int firstFriday5 =   5 ;    // Даты для проверки дня недели.
        int firstFriday12 = 12 ;   // Даты для проверки дня недели.
        int firstFriday19 = 19 ;  // Даты для проверки дня недели.
        int firstFriday26 = 26 ; // Даты для проверки дня недели.

        for ( int i = 0 ; i < 1; i = i + 1){
          if ( firstFriday == firstFriday5 || firstFriday == firstFriday12 || firstFriday == firstFriday19 || firstFriday == firstFriday26){
              System.out.println( "Сегодня пятница," + firstFriday + "е число. Необходимо подготовить отчет");}
              else {
              System.out.println("Не отчетный день");
              }
            scanner.close(); // закрываем Scanner
          }
Задание 2
        System.out.print("Введите пройденые метры: ");
        int completedMax  = 42195 ;
        int completedDistance = 0 ;
        int completed500 = 500 ;

        do {
            int Left = completedMax - completedDistance;
            System.out.println("Держитесь! Осталось " + Left + " метров");
            completedDistance += completed500;
        } while (completedDistance <= completedMax);


//Задание 2.1
        int totalDistance = 42195; // Общая дистанция марафона в метрах
        int interval = 500; // Интервал мотивационных сообщений

        // Проход по дистанции с шагом в 500 метров
        for (int progress = interval; progress <= totalDistance; progress += interval) {
            int remaining = totalDistance - progress;
            System.out.println("Держитесь! Осталось " + remaining + " метров");
        }

 //Задание 3
        Scanner dayZ = new Scanner(System.in);

        // 1. Ввод бюджета от пользователя
        System.out.print("Введите сумму бюджета для парковки (руб.): ");
        int budget = scanner.nextInt();

        final int DayCost = 100;     // Стоимость одного дня парковки
        int totalDays = 0;           // Общее количество дней парковки
        int paidDays = 0;           // Количество оплаченных дней

        // 2. Цикл while для расчёта дней парковки
        while (budget >= DayCost) {
            totalDays++;  // Увеличиваем счётчик дней на 1

            // 3. Проверка, является ли текущий день бесплатным (каждый пятый)
            if (totalDays % 5 == 0) {
                // Бесплатный день: пропускаем оплату с помощью continue
                continue;
            }
            budget -= DayCost;   // 4. Оплата за день: вычитаем стоимость из бюджета
            paidDays++;          // Увеличиваем счётчик оплаченных дней
        }

        // 5. Вывод результатов расчёта
        System.out.println("=== Результаты расчёта ===");
        System.out.println("Общий бюджет: " + (budget + paidDays * Day_Cost) + " руб.");
        System.out.println("Общее количество дней парковки: " + totalDays);
        System.out.println("Оплаченные дни: " + paidDays);
        System.out.println("Бесплатные дни: " + (totalDays - paidDays));
        System.out.println("Остаток бюджета: " + budget + " руб.");

        dayZ.close(); // закрываем Scanner


     //Задание 3.1
        Scanner dayZfor = new Scanner(System.in);

// 1. Ввод бюджета от пользователя
        System.out.print("Введите сумму бюджета для парковки (руб.): ");
        int budgetFor = dayZfor.nextInt();

        final int DayCostFor = 100;     // Стоимость одного дня парковки
        int totalDaysFor = 0;           // Общее количество дней парковки
        int paidDaysFor = 0;           // Количество оплаченных дней


        for (totalDaysFor = 0; budgetFor >= DayCostFor; totalDaysFor++) { // 2. Цикл for для расчёта дней парковки
            if ((totalDaysFor + 1) % 5 == 0) {        // 3. Проверка, является ли текущий день бесплатным (каждый пятый)
                continue; // Бесплатный день: пропускаем оплату с помощью continue
            }
            budgetFor -= DayCostFor;   // 4. Оплата за день: вычитаем стоимость из бюджета
            paidDaysFor++;          // Увеличиваем счётчик оплаченных дней
        }

// 5. Вывод результатов расчёта
        System.out.println("=== Результаты расчёта ===");
        System.out.println("Общий бюджет: " + (budgetFor + paidDaysFor * DayCostFor) + " руб.");
        System.out.println("Общее количество дней парковки: " + totalDaysFor);
        System.out.println("Оплаченные дни: " + paidDaysFor);
        System.out.println("Бесплатные дни: " + (totalDaysFor - paidDaysFor));
        System.out.println("Остаток бюджета: " + budgetFor + " руб.");

        dayZfor.close(); // закрываем Scanner

        //Задание 4
        // Объявление переменных
        int month = 0;
        long total = 0;  // общая сумма накоплений

        final long TARGET_AMOUNT = 12000000;  // цель: 12 млн руб.
        final int MONTHLY_CONTRIBUTION = 15000;  // взнос: 15 000 руб./мес.
        final double INTEREST_RATE = 0.07;  // ставка: 7 %

        do {
            month++;  // увеличиваем номер месяца
            total += MONTHLY_CONTRIBUTION;  // добавляем ежемесячный взнос

            // начисление процентов каждые 6 месяцев
            if (month % 6 == 0) {
                long interest = (long) (total * INTEREST_RATE);  // вычисляем проценты
                total += interest;  // добавляем проценты к общей сумме
            }
        } while (total < TARGET_AMOUNT);  // продолжаем, пока не достигли цели

        System.out.println("Желаемая сумма = " + TARGET_AMOUNT + " руб.");
        System.out.println("Количество требуемых месяцев = " + month);
        System.out.println("Итоговая сумма с учётом процентов = " + total + " руб.");


        //Задание 4 - в цикле for
        long totalFor = 0;  // общая сумма накоплений
        int monthFor = 0;

        final long TargetAmountFor = 12000000;  // цель: 12 млн руб.
        final int MonthlyContributionFor = 15000;  // взнос: 15 000 руб./мес.
        final double InterestRateFor = 0.07;  // ставка: 7 %

        // максимальное число итераций — чтобы избежать бесконечного цикла
        for (; totalFor < TargetAmountFor; monthFor++) {
            totalFor += MonthlyContributionFor;  // добавляем ежемесячный взнос

            // начисление процентов каждые 6 месяцев (учитываем, что month начинается с 0)
            if ((monthFor + 1) % 6 == 0) {
                long interest = (long) (totalFor * InterestRateFor);  // вычисляем проценты
                totalFor += interest;  // добавляем проценты к общей сумме
            }
            System.out.println("Желаемая сумма = " + TargetAmountFor + " руб.");
            System.out.println("Количество требуемых месяцев = " + monthFor);
            System.out.println("Итоговая сумма с учётом процентов = " + totalFor + " руб.");
        }



        //Задание 5- Версия в "for"

        int minute = 1; //время
        int overHeats = 0; // колличество перегревов

        for (int charge = 20; charge <= 100; charge = charge + 2) {//Условие N1- при котором "charge" = 20 будет повторятся пока не достигнет 100

            if (charge == 20){//Условие N1- если charge = 20% то произвести следующие действия
                charge = charge + 2;// При Условии N1- 'charge' + 2
                minute++;//  При Условии N1- 'minute' + 1
                System.out.println("Уровень заряда = " + charge);
            } else if (minute % 10 == 0) { // Условие N2 - расчет перегрева и остановки на две минуты
                System.out.println("Перегрев! зарядка остановлена на 2 минуты"); //вывод сообщения Условия N2
                overHeats++; //Уcловие N2 - подсчет перегревов
                minute++;//  При Условии N1- 'minute' + 1
                continue; // Уcловие N2 - остановка счета времени
            } else if (overHeats == 3) {//Условие N3 - прописанное условие окончательной остановки зарядки после 3-х перегревов
                System.out.println("Зарядка остановлена досрочно из-за превышения лимита перегревов "); //Условие N3 - вывод сообщения
                break;//Условие N3 - остановка кода.
            }
            System.out.println("Уровень заряда = " + charge + "%");
            System.out.println("Потребовалось минут = " + minute);
            System.out.println("Колличество перегревов = " + overHeats);
        }


    }
}


