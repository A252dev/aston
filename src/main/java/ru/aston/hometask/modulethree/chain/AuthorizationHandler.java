package ru.aston.hometask.modulethree.chain;

public class AuthorizationHandler extends Handler {

    @Override
    public void handle(String request) {
        if (!request.contains("admin")) {
            System.out.println("Ошибка: недостаточно прав!");
            return;
        }

        System.out.println("Проверка прав пройдена.");

        super.handle(request);
    }
}
