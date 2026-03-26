public class UserBuilder {

    private String name;
    private int age;
    private String email;
    private String phone;
    private String address;

    private UserBuilder(Builder builder) {

    }

    public static class Builder{
        private  String name;
        private  int age;
        private String email;
        private String phone;
        private String address;

        // Полиморфизм(многообразие) - возможность создавать методы с одинаковыми названиями, но разными наборами параметров
        public Builder(String name){
            this.name = name;
        }

        public Builder(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public Builder email(String email){
            this.email = email;             // this - текущий экземпяр класса
            return this;                    // Таким образом эта строчка возвращает объект Builder
        }

        public Builder phone(String phone){
            this.phone = phone;
            return this;
        }

        public Builder address(String address){
            this.address = address;
            return this;
        }

        public UserBuilder build(){
            return new UserBuilder(this);
        }
    }
}
