package Btth_ss08;

public class Student {
    private String id;
    private String name;
    private double score;

    public Student() {
    }

    public Student(String id, String name, double score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if(id.matches("SV\\d{3}")){
            this.id = id;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getRank(){
        if (score >= 8.0) {
            return "Gioi";
        }
        if (score >= 6.5) {
            return "Kha";
        }
        return "Trung Binh";
    }

    public String toString(){
        return id + " | " + name + " | " + score + " | " + getRank();
    }
}
