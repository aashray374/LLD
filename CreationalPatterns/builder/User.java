package LLD.CreationalPatterns.builder;

public class User {
    String name;
    String address;
    String mobileNumber;
    String email;
    int age;
    String position;
    String schoolName;

    private User(UserBuilder builder){
        this.name = builder.name;
        this.address = builder.address;
        this.age = builder.age;
        this.email = builder.email;
        this.mobileNumber = builder.mobileNumber;
        this.position = builder.position;
        this.schoolName = builder.schoolName;
    }


    public static class UserBuilder{
        String name;
        String address;
        String mobileNumber;
        String email;
        int age;
        String position;
        String schoolName;

        public UserBuilder(String name,String email){
            this.name = name;
            this.email = email;
        }

        public UserBuilder setAddress(String address){
            this.address = address;
            return this;
        }

        public UserBuilder setMobileNumber(String number){
            this.mobileNumber = number;
            return this;
        }

        public UserBuilder setAge(int age){
            this.age = age;
            return this;
        }

        public UserBuilder setPosition(String position){
            this.position = position;
            return this;
        }

        public UserBuilder setSchool(String school){
            this.schoolName = school;
            return this;
        }

        public User build(){
            User user = new User(this);
            return user;
        }
    }
}
