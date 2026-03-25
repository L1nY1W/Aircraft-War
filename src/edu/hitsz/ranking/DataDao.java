package edu.hitsz.ranking;

import java.util.List;

public interface DataDao {
    List<Data> getAllData(String difficulty);
    void addData(Data data, String diffculty);
    void deleteData(Data data, String diffculty);
}
