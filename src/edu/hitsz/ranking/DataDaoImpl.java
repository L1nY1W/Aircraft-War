package edu.hitsz.ranking;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DataDaoImpl implements DataDao{
    private static final String EASY_FILE = "easy_score.dat";
    private static final String NORMAL_FILE = "normal_score.dat";
    private static final String HARD_FILE = "hard_score.dat";

    private void saveScores(List<Data> data, String difficulty) {
        String filename = getFilenameByDifficulty(difficulty);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(data);
        } catch (Exception e) {
            System.err.println("保存得分记录失败: " + e.getMessage());
        }
    }

    @Override
    public void addData(Data newData, String difficulty) {
        List<Data> data = getAllData(difficulty);
        data.add(newData);
        saveScores(data, difficulty);
    }

    public void deleteData(Data selectData, String difficulty){
        List<Data> data = getAllData(difficulty);
        data.removeIf(d ->
                d.getPlayerName().equals(selectData.getPlayerName()) &&
                        d.getScore() == selectData.getScore() &&
                        d.getRecordTime().equals(selectData.getRecordTime())
        );
        saveScores(data, difficulty);
    }

    public List<Data> getAllData(String difficulty) {
        String filename = getFilenameByDifficulty(difficulty);
        List<Data> dataList = new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            dataList = (List<Data>) ois.readObject();
        } catch (FileNotFoundException e) {
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return dataList;
    }

    private String getFilenameByDifficulty(String difficulty) {
        switch (difficulty.toLowerCase()) {
            case "easy": return EASY_FILE;
            case "normal": return NORMAL_FILE;
            case "hard": return HARD_FILE;
            default: return EASY_FILE;
        }
    }
}
