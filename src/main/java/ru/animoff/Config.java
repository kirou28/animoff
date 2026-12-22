package ru.animoff;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** Обычные static-поля: проверка настройки в кадре почти ничего не стоит. true = анимация УБРАНА. */
public final class Config {
    public static boolean items, pickup, hotbar, sway, eating, mobs;

    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("animoff.properties");

    static {
        Properties p = new Properties();
        if (Files.exists(FILE)) {
            try (Reader r = Files.newBufferedReader(FILE)) {
                p.load(r);
            } catch (IOException | IllegalArgumentException e) {
                System.err.println("[AnimOff] Не удалось прочитать настройки: " + e);
            }
        }
        items = get(p, "items");
        pickup = get(p, "pickup");
        hotbar = get(p, "hotbar");
        sway = get(p, "sway");
        eating = get(p, "eating");
        mobs = get(p, "mobs");
    }

    private static boolean get(Properties p, String key) {
        return Boolean.parseBoolean(p.getProperty(key, "false"));
    }

    public static void setAll(boolean value) {
        items = pickup = hotbar = sway = eating = mobs = value;
    }

    public static void save() {
        Properties p = new Properties();
        p.setProperty("items", Boolean.toString(items));
        p.setProperty("pickup", Boolean.toString(pickup));
        p.setProperty("hotbar", Boolean.toString(hotbar));
        p.setProperty("sway", Boolean.toString(sway));
        p.setProperty("eating", Boolean.toString(eating));
        p.setProperty("mobs", Boolean.toString(mobs));
        try (Writer w = Files.newBufferedWriter(FILE)) {
            p.store(w, "AnimOff: true = animation disabled");
        } catch (IOException e) {
            System.err.println("[AnimOff] Не удалось сохранить настройки: " + e);
        }
    }
}
