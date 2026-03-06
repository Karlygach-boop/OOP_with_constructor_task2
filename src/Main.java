//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main(String[] args) {
    {
        Scanner scan = new Scanner(System.in);
        BankAccount bankAccount;

        for ( ; true ;) {
            menu();
        }
            int choice = scan.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Введите ФИО: ");
                String fullName = scan.nextLine();
                bankAccount = new BankAccount(fullName, 0);
                System.out.println("Ваш счет успешно создан! ");
                break;
        }

            case 2: {
                if (bankAccount == null) {
                    System.out.println("Сперва откройте счет! ");
                    break;

                }
                System.out.println("Введите сумму поплнения: ");
                double summa = scan.nextDouble();
                bankAccount.deposit(summa);

                break;
            }




    }
}

public static void menu() {
    System.out.println("""
                1. Открыть счет
                2. Пополнить баланс
                3. Снять наличные
                4. Выйти
                """);
    };
