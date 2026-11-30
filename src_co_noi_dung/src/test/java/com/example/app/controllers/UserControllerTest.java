package com.example.app.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class UserControllerTest {

    private final UserController controller = new UserController();

    @ParameterizedTest
    @CsvSource({
        "Huy, true",
        "Nam, true",
        "'', false",
        "' ', false",
        "A, false"
    })
    void kiemTraHoTen(String name, boolean expected) {
        assertEquals(expected, controller.isValidName(name));
    }

    @ParameterizedTest
    @CsvSource({
        "0912345678, true",
        "0123456789, true",
        "1234567890, false",
        "091234567, false",
        "'', false"
    })
    void kiemTraSoDienThoai(String phone, boolean expected) {
        assertEquals(expected, controller.isValidPhone(phone));
    }

    @Test
    void formHopLe() {
        assertTrue(controller.isValidForm("Huy", "0912345678"));
    }

    @Test
    void formKhongHopLe() {
        assertFalse(controller.isValidForm("", "123"));
    }
}
