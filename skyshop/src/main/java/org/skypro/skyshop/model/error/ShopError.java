package org.skypro.skyshop.model.error;

public class ShopError {
    private final String code;
    private final String message;

    public ShopError(String code, String message) {
        this.code = code;
        this.message = message;
    }


    public String errorMessage(String code, String message) {
        return "Код ошибки: " + code + " Сообщение ошибки: " + message;
    }
}
