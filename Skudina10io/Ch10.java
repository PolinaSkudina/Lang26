import java.io.*;
public class Ch10 {
    public static void main(String[] args) throws IOException {
        System.out.println("Классы ввода-вывода");
       /*Чтение файлов с клавиатуры
       byte[] data = new byte[10];
       System.out.println("введите  последовательность символов в одну строку");
       System.in.read(data);
       System.out.print("Введеные символы: ");
       for(int i=0; i<data.length; i++)
           System.out.print((char) data[i]);
       System.out.println();

       //Использование метода System.out.write()
       int b;
       b = 'X';
       System.out.write(b);
       System.out.write('\n');



       //отображение содержимого текстового файла
       int i;
       FileInputStream fin;
       //Проверяется параметр при запуске программы
       if(args.length !=1 ) {
           System.out.println("Запуск программы: java Pr10 <имя_файла>");
           return;
       }
       try {
           fin = new FileInputStream(args[0]);
       }
       catch (FileNotFoundException exc) {
           System.out.println("Не удалось открыть файл " + args[0]);
           return;
       }
       try {
           //чтение байтов последовательно до признака окончания файла
           System.out.println("Содержимое файла " + args[0] + ":");
           do {
               i = fin.read();
               if(i != -1)
                   System.out.print((char) i);
           } while (i != -1);
       }
       catch (IOException exc) {
           System.out.println("произошла ошибка при чтении файла " + args[0]);
       }
       try {
           fin.close();
       }
       catch (IOException exc) {
           System.out.println("не удалось закрыть файл");
       }

        //Закрытие файла при помощи инструкции finally
        int i;
        //Инициализыция переменной fin
        FileInputStream fin = null;
        //Проверяется параметр при запуске программы
        if (args.length != 1) {
            System.out.println("Запуск программы: java Pr10 <имя_файла>");
            return;
        }
        try {
            fin = new FileInputStream(args[0]);
        } catch (FileNotFoundException exc) {
            System.out.println("Не удалось открыть файл " + args[0]);
            return;
        }
        try {
            //чтение байтов последовательно до признака окончания файла
            System.out.println("Содержимое файла " + args[0] + ":");
            do {
                i = fin.read();
                if (i != -1)
                    System.out.print((char) i);
            } while (i != -1);
        } catch (IOException exc) {
            System.out.println("произошла ошибка при чтении файла " + args[0]);
        } finally {
            //Закрытие файла при возникновении любого исключения или при завершении программы
            try {
                if (fin != null)
                    fin.close();
            } catch (IOException exe) {
                System.out.println("Ошибка при закрытии файла");
            }
        }


        //Копирование текстового файла
        int i;
        FileInputStream fin = null;
        FileOutputStream fout = null;
        //Проверяем правильно еоллическтво парамметров
        if(args.length != 2) {
            System.out.println("Запуск программы: java Pr10 <имя файла> <имя целевого файла>");
        }
       //Процесс копирования  байтов
       try {
           fin = new FileInputStream(args[0]);
           fout = new FileOutputStream(args[1]);
           System.out.println("Начало копипирования " + args[0] + " в " + args[1] );
           System.out.println("...");
           do {
               i = fin.read();
               if(i != -1)
                   fout.write(i);
           } while (i != -1);
           System.out.println("Файл скопирован");
       }
       catch (IOException exc) {
           System.out.println("Ошибка при вводе или выводе информации " + exc);
       }
       finally {
           try {
               if(fin != null)
                   fin.close();
           }
           catch (IOException exc){
               System.out.println("Не удалось закрыть файл");
           }
           try {
                  if (fout != null)
                      fout.close();
           }
           catch (IOException exc){
               System.out.println("Не удалось закрыть файл");
           }
       }



        int i;

        //Проверяется параметр при запуске программы
        if(args.length !=1 ) {
            System.out.println("Запуск программы: java Pr10 <имя_файла>");
            return;
        }
        //Использование try с ресурсами
        try (FileInputStream fin = new FileInputStream(args[0])){
            //чтение байтов последовательно до признака окончания файла
            System.out.println("Содержимое файла " + args[0] + ":");
            do {
                i = fin.read();
                if(i != -1)
                    System.out.print((char) i);
            } while (i != -1);
        }
        catch (IOException exc) {
            System.out.println("произошла ошибка при чтении файла " + args[0]);
        }


        //Копирование файла спри помощи try с ресурсами
        int i;
        //Проверяем правильно еоллическтво парамметров
        if(args.length != 2) {
            System.out.println("Запуск программы: java Pr10 <имя файла> <имя целевого файла>");
        }
        //Процесс копирования  байтов
        try (FileInputStream fin = new FileInputStream(args[0]);
            FileOutputStream fout = new FileOutputStream(args[1])){
            System.out.println("Начало копипирования " + args[0] + " в " + args[1] );
            System.out.println("...");
            do {
                i = fin.read();
                if(i != -1)
                    fout.write(i);
            } while (i != -1);
            System.out.println("Файл скопирован");
        }
        catch (IOException exc) {
            System.out.println("Ошибка при вводе или выводе информации " + exc);
        }


        //Запись и чтение двоичных данных
        int i = 11;
        double d = 1023.56;
        boolean b = true;
        try (DataOutputStream dataOut =
                     new DataOutputStream(new FileOutputStream("testdata"))) {

            System.out.println("Записывается " + i);
            dataOut.writeInt(i);

            System.out.println("Записывается " + d);
            dataOut.writeDouble(d);

            System.out.println("Записывается " + b);
            dataOut.writeBoolean(b);

            System.out.println("Записывается " + 12.2 * 7.4);
            dataOut.writeDouble(12.2*7.4);

        }
        catch (IOException exc) {
            System.out.println("ошибка при записи");
            return;
        }
        //чтение записанных значений
        try (DataInputStream dataIn =
                new DataInputStream(new FileInputStream("testdata"))) {
            i = dataIn.readInt();
            System.out.println("Прочитали " + i);

            d = dataIn.readDouble();
            System.out.println("Прочитали " + d);

            b = dataIn.readBoolean();
            System.out.println("Прочитали " + b);

            d = dataIn.readDouble();
            System.out.println("Прочитали " + d);
        }
        catch (IOException exc) {
            System.out.println("ошибка при чтении данных");
        }


        //Сравнение файлов
        int i1=0, j=0;
        //Проверка параммертов запуска программы
        //Проверяем правильно еоллическтво парамметров
        if(args.length != 2) {
            System.out.println("Запуск программы: java Pr10 <имя 1-го файла> <имя 2-го файла>");
            return;
        }
        //Процесс сравнения
        try (FileInputStream f1 = new FileInputStream(args[0]);
            FileInputStream f2 = new FileInputStream(args[1])) {
        do {
            i1 = f1.read();
            j= f2.read();
            if(i1 != j)
                break;
        } while (i1 != -1 && j != -1);
        if (i1 != j)
            System.out.println("Содержимое файлов отличается");
        else
            System.out.println("Содержимое файлов совпадает");
    }
    catch (IOException exc) {
                System.out.println("ошибка ввода-вывода");
        }



        //Файлы с произвольным доступом
        double [] data = {19.4, 10.1, 12.51, 33.01, 87.9, 74.25};
        double d;

        try (RandomAccessFile raf = new RandomAccessFile("random.dat", "rw")) {
            for(int i=0; i< data.length; i++) {
                raf.writeDouble(data[i]);
            }
            raf.seek(0);
            d = raf.readDouble();
            System.out.println("Первое прочитанное значение: " + d);

            raf.seek(8);
            d = raf.readDouble();
            System.out.println("Второе прочитанное значение: " + d);

            raf.seek(8*3);
            d = raf.readDouble();
            System.out.println("Четвертое прочитанное значение: " + d);
            //Считывание каждого второго значения из файлаС
            for (int i=0; i< data.length; i+=2) {
                raf.seek(8*i);
                d = raf.readDouble();
                System.out.print(d + " ");
            }
        }
        catch (IOException exc) {
            System.out.println("Ошибка ввода-вывода" + exc);
        }





        //Использование потоков ввода-вывода, основанных на символах
         //посимвольное считываение с клавиатуры при помощи метода  read() класса BufferedReader

        char c;
        BufferedReader br  = new
                BufferedReader(new InputStreamReader(System.in, System.console().charset()));
        System.out.println("Введите несколько символов. Выход - \".\"");
        do{
            c = (char) br.read();
            System.out.print(c);
        } while (c != '.');




        //
        String str;
        BufferedReader br  = new
                BufferedReader(new InputStreamReader(System.in, System.console().charset()));
        System.out.println("Введите строки. Выход - строка \"stop\"");
        do{
            str =  br.readLine();
            System.out.println(str);
        } while ( !str.equals("stop"));



        //Использование класса PrintWriter ля вывода на консоль
        PrintWriter pw = new PrintWriter(System.out, true);
        int i = 10;
        double d = 123.65;

        pw.println("Использование класса PrintWriter");
        pw.println(i);
        pw.println(d);
        pw.println(i + " + " + d + " равно " + (i+d));


        //использованеи класса FileWriter для записи символьной информации в файл
        String str;
        BufferedReader br = new
                BufferedReader(new InputStreamReader(System.in));
        System.out.println("Введите текст для записи в файл (\"stop\" для выхода)");
        try (FileWriter fw = new FileWriter("text11.txt")) {
            do {
                System.out.print(": ");
                str = br.readLine();
                if (str.compareTo("stop") == 0)
                    break;
                str = str + "\r\n";
                fw.write(str);
            } while (str.compareTo("stop") !=0 );
        }
        catch (IOException exc) {
            System.out.println("Ошибка ввода-вывода: " + exc);
        }


        //использование класса FileReader
        String s;
        try (
            BufferedReader br = new
                    BufferedReader(new FileReader("text11.txt"))) {
            while ((s = br.readLine()) != null) {
                System.out.println(s);
            }
        }
        catch (IOException exc) {
            System.out.println("Ошибка ввода-вывода: " + exc);
        }

        */
        //чтение из устройств ввода числовых значений
        //Программа запрашивает ввод с клавиатуры нескольких значений , после чего вычисляет их среднее
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String str;
        int n;
        double sum =0.0;
        double avg, t;
        System.out.print("Введите колличество ожидаемых значений: ");
        str = br.readLine();
        try {
            n = Integer.parseInt(str);
        }
        catch (NumberFormatException exc) {
            System.out.println("Недопустимый числовой формат");
            n = 0;
        }
        System.out.println("Введите " + n + " вещественных значений");
        for (int i=0; i<n; i++) {
            System.out.print(": ");
            str = br.readLine();
            try {
                t = Double.parseDouble(str);
            }
            catch (NumberFormatException exc) {
                System.out.println("Недопустимый числовой формат");
                t = 0.0;
            }
            sum += t;
        }
        avg = sum/n;
        System.out.println("Среднее значиние введенного массива чисел: " + avg);
    }
}