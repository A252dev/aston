package ru.aston.hometask.modulethree.chain;

public class AuthenticationHandler extends Handler {

    @Override
    public void handle(String request) {
        if (!request.contains("authorized")) {
            System.out.println("Ошибка: пользователь не авторизован!");
            return;
        }

        System.out.println("Авторизация пройдена.");

        super.handle(request);
    }
}
