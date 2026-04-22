package ru.university.textbot.processor;

/**
 * Вариант 5: Удалитель гласных
 * Удаляет из текста все гласные буквы (русские и английские).
 * Пример: "Программирование" → "Пргрммвн"
 */
public class TextProcessor {

    // Русские гласные (строчные и прописные)
    private static final String RUSSIAN_VOWELS = "аеёиоуыэюяАЕЁИОУЫЭЮЯ";

    // Английские гласные (строчные и прописные)
    private static final String ENGLISH_VOWELS = "aeiouAEIOU";

    /**
     * Удаляет все гласные буквы из входного текста.
     *
     * @param text входной текст
     * @return текст без гласных
     */
    public String process(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }

        StringBuilder result = new StringBuilder();
        for (char ch : text.toCharArray()) {
            if (!isVowel(ch)) {
                result.append(ch);
            }
        }
        return result.toString();
    }

    /**
     * Проверяет, является ли символ гласной буквой.
     */
    private boolean isVowel(char ch) {
        return RUSSIAN_VOWELS.indexOf(ch) >= 0
                || ENGLISH_VOWELS.indexOf(ch) >= 0;
    }
}