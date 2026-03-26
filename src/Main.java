//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        /*
        Паттерн Строитель
        1) Создать класс со всеми параметрами
        2) Закрыть конструктор - сделать private
        3) Добавить внутрений класс Builder
        4) Определить обязательные поля для создания объекта - можно сделать их final
        5) Прописываем методы для инициализации дополнительных полей
        6) Создаем метод Build с инициализацией самого объекта
         */

        User user = new User("Vlad", 27, "example@yandex.com", null, null);
        user.setAddress("Moscow");

        UserBuilder userBuilder = new UserBuilder.Builder("Vlad", 27)
                .email("Vlad72229@yandex")
                .phone("89683725778")
                .build();

    }
}