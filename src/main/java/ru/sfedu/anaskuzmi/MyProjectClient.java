package ru.sfedu.anaskuzmi;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.sfedu.anaskuzmi.model.*;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class MyProjectClient {
    private static final Logger log = LogManager.getLogger(MyProjectClient.class);

    public MyProjectClient() {
        log.debug("MyProjectClient[0]: starting application.........");
    }

    public void logBasicSystemInfo() {
        log.info("Launching the application...");
        log.info("Operating System: " + System.getProperty("os.name") + " "
                + System.getProperty("os.version"));
        log.info("JRE: " + System.getProperty("java.version"));
        log.info("Java Launched From: " + System.getProperty("java.home"));
        log.info("Class Path: " + System.getProperty("java.class.path"));
        log.info("Library Path: " + System.getProperty("java.library.path"));
        log.info("User Home Directory: " + System.getProperty("user.home"));
        log.info("User Working Directory: " + System.getProperty("user.dir"));
        log.info("Test INFO logging.");
    }
    public Driver createDriver(String login, String email, String licenseNumber, String category) {
        log.debug("Начало создания водителя с логином: {}", login);
        
        User user = new User(login, "hash_" + login, email, UserEnums.UserRole.DRIVER);
        user.setAccountStatus(UserEnums.AccountStatus.UNCONFIRMED);
        
        Driver driver = new Driver(user, licenseNumber, category);
        driver.setEmploymentDate(LocalDate.now());
        driver.setCurrentShiftStatus(UserEnums.ShiftStatus.NOT_STARTED);
        
        log.info("Успешно создан водитель: {}", driver.toString());
        return driver;
    }

    public <T> void printCollection(List<T> list, String title) {
        log.debug("Вывод коллекции: {}. Размер: {}", title, list.size());
        for (T item : list) {
            log.debug("Элемент: {}", item.toString());
        }
        log.debug("Конец вывода коллекции: {}", title);
    }

    public List<Driver> getActiveDrivers(List<Driver> drivers) {
        log.debug("Фильтрация водителей. Исходное количество: {}", drivers.size());
        List<Driver> activeDrivers = drivers.stream()
                .filter(d -> d.getCurrentShiftStatus() == UserEnums.ShiftStatus.ACTIVE)
                .collect(Collectors.toList());
        log.info("Найдено активных водителей: {}", activeDrivers.size());
        return activeDrivers;
    }
} 