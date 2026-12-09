package ru.aston.hometask.modulethree.chain;

public class ContentHandler extends Handler {

    @Override
    public void handle(String request) {
        if (request.isBlank()) {
            System.out.println("Ошибка: запрос пустой!");
            return;
        }

        System.out.println("Содержимое запроса проверено.");

        super.handle(request);
    }
}
