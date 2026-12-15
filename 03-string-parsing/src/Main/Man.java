package Main;

public class Man {
    private int age;
    private double height;
    private String occupation;
    private String name;

    public double pHeight(String s, int startindex, int endinsdex){
        String fpDouble = s.substring(startindex, endinsdex);
        double pDouble = Double.parseDouble(fpDouble);
        return pDouble;
    }
    public int pAge(String s, int startindex,int endindex){
        String fpInteger = s.substring(startindex, endindex);
        int pInteger = Integer.parseInt(fpInteger);
        return pInteger;
    }
    public String pWord(String s, int startindex, int endindex){
        String pfWord = s.substring(startindex, endindex);
        return pfWord;
    }

    public void setAge(String s, int startindex,int endindex) {
        this.age = pAge(s, startindex, endindex);
    }

    public void setHeight(String s, int startindex, int endinsdex) {
        this.height = pHeight(s, startindex, endinsdex);
    }

    public void setOccupation(String s, int startindex, int endindex) {
        this.occupation = pWord(s, startindex, endindex);
    }

    public void setName(String s, int startindex, int endindex) {
        this.name = pWord(s, startindex,endindex);
    }

    public int getAge() {
        return age;
    }

    public double getHeight() {
        return height;
    }

    public String getOccupation() {
        return occupation;
    }

    public String getName() {
        return name;
    }

}
