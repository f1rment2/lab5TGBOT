package ru.university.textbot;

import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;
import ru.university.textbot.config.BotConfig;
import ru.university.textbot.processor.TextProcessor;

public class TextProcessorBot implements LongPollingSingleThreadUpdateConsumer {

    private final TelegramClient telegramClient;
    private final TextProcessor textProcessor;

    public TextProcessorBot() {
        this.telegramClient = new OkHttpTelegramClient(BotConfig.BOT_TOKEN);
        this.textProcessor = new TextProcessor();
    }

    @Override
    public void consume(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String userText = update.getMessage().getText();
            long chatId = update.getMessage().getChatId();

            String answer;

            if (userText.equals("/start")) {
                answer = "👋 Привет! Я бот-удалитель  гласных (Вариант 5).\n\n"
                        + "Пришли мне любой текст, и я удалю из него все гласные буквы "
                        + "(русские и английские).\n\n"
                        + "Пример:\n"
                        + "📥 Программирование\n"
                        + "📤 Пргрммвн\n\n"
                        + "Напиши /help для справки.";
            } else if (userText.equals("/help")) {
                answer = "ℹ️ Как я работаю:\n\n"
                        + "Я удаляю все гласные буквы из твоего текста.\n"
                        + "Удаляемые буквы:\n"
                        + "🇷🇺 Русские: а е ё и о у ы э ю я\n"
                        + "🇬🇧 Английские: a e i o u\n\n"
                        + "Всё остальное (согласные, цифры, знаки) остаётся без изменений.\n\n"
                        + "Просто отправь любое сообщение!";
            } else {
                String processed = textProcessor.process(userText);
                if (processed.isEmpty()) {
                    answer = "🤔 В твоём сообщении остались только гласные — после удаления ничего не осталось!";
                } else {
                    answer = "📥 Исходный текст:\n" + userText
                            + "\n\n📤 Без гласных:\n" + processed;
                }
            }

            sendText(chatId, answer);
        }
    }

    private void sendText(long chatId, String text) {
        SendMessage message = SendMessage.builder()
                .chatId(chatId)
                .text(text)
                .build();
        try {
            telegramClient.execute(message);
        } catch (TelegramApiException e) {
            System.err.println("❌ Ошибка отправки сообщения: " + e.getMessage());
        }
    }
}