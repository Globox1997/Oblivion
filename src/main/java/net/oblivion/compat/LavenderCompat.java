package net.oblivion.compat;

import io.wispforest.lavender.book.Book;
import io.wispforest.lavender.book.BookLoader;
import io.wispforest.lavender.client.LavenderBookScreen;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.oblivion.OblivionMain;

@Environment(EnvType.CLIENT)
public class LavenderCompat {

    public static boolean openBook() {
        Book book = BookLoader.get(OblivionMain.identifierOf("oblivion"));
        if (book == null) {
            return false;
        }
        MinecraftClient.getInstance().setScreen(new LavenderBookScreen(book));
        return true;
    }
}
