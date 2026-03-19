public class User {
    private String name;
    private int age;
    private String hobby;

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    
    // NAME AGE
    public void DisplayInfo() {
    	    name = name.substring(0,1).toUpperCase() + name.substring(1); // AUTO CAPITALIZE (Doesn't work properly if user inputs a space)
        System.out.print(name + " is " + age + " years old");
    }

    
    // HOBBY
    public void DisplayInfo(String hobby) {
        this.hobby = hobby;
        System.out.print(" and one of there favorite things to do is " + hobby);
    }

    
    // YEARSTORETIRE
    public void DisplayInfo(int yearsToRetire) {
        String yearWord;

        if (yearsToRetire == 1) {
            yearWord = "year";
        } else {
            yearWord = "years";
        }

        System.out.println(". They will retire in " + yearsToRetire + " " + yearWord + ".");
    }
}