/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author LENOVO
 */
public class Candidate implements CandidateInterface {

    private int id;
    private String nama;
    private String path;
    private int writing;
    private int coding;
    private int interview;
    private float score;
    private String status;

    public Candidate() {

    }

    public Candidate(String nama, String path,
            int writing, int coding, int interview) {

        this.nama = nama;
        this.path = path;
        this.writing = writing;
        this.coding = coding;
        this.interview = interview;

        this.score = calculateScore();
        this.status = getStatus();
    }

    @Override
    public float calculateScore() {

        return (writing + coding + interview) / 3f;

    }

    @Override
    public String getStatus() {

        if (calculateScore() >= 85) {
            return "DITERIMA";
        } else {
            return "TIDAK DITERIMA";
        }

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public int getWriting() {
        return writing;
    }

    public void setWriting(int writing) {
        this.writing = writing;
    }

    public int getCoding() {
        return coding;
    }

    public void setCoding(int coding) {
        this.coding = coding;
    }

    public int getInterview() {
        return interview;
    }

    public void setInterview(int interview) {
        this.interview = interview;
    }

    public float getScore() {
        return score;
    }

    public void setScore(float score) {
        this.score = score;
    }

    public String getStatusValue() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
