package lk.pasindu.van.model;

public class Child {
    private static final int MIN_AGE = 3;
    private static final int MAX_AGE = 18;

    private final int id;
    private String name;
    private int age;
    private String parentName;
    private int monthlyFeeRs;

    public Child(int id, String name, int age, String parentName, int monthlyFeeRs) {
        validateId(id);
        validateText(name, "Name");
        validateAge(age);
        validateText(parentName, "Parent name");
        validateFee(monthlyFeeRs);

        this.id = id;
        this.name = name;
        this.age = age;
        this.parentName = parentName;
        this.monthlyFeeRs = monthlyFeeRs;
    }

    private static void validateId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Id must be greater than 0");
        }
    }

    private static void validateText(String text, String field) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException(field + " cannot be blank");
        }
    }

    private static void validateAge(int age) {
        if (age < MIN_AGE || age > MAX_AGE) {
            throw new IllegalArgumentException(
                    "Age must be between " + MIN_AGE + " and " + MAX_AGE);
        }
    }

    private static void validateFee(int fee) {
        if (fee <= 0) {
            throw new IllegalArgumentException("Monthly fee must be greater than 0");
        }
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        validateText(name, "Name");
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        validateAge(age);
        this.age = age;
    }

    public String getParentName() {
        return parentName;
    }

    public void setParentName(String parentName) {
        validateText(parentName, "Parent name");
        this.parentName = parentName;
    }

    public int getMonthlyFeeRs() {
        return monthlyFeeRs;
    }

    public void setMonthlyFeeRs(int monthlyFeeRs) {
        validateFee(monthlyFeeRs);
        this.monthlyFeeRs = monthlyFeeRs;
    }

    @Override
    public String toString() {
        return "Child{id=" + id
                + ", name='" + name + '\''
                + ", age=" + age
                + ", parentName='" + parentName + '\''
                + ", monthlyFeeRs=" + monthlyFeeRs + '}';
    }
}