package edu.hitsz.ranking;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.atomic.AtomicInteger;

public class Data implements Serializable {

    private String playerName;
    private int score;
    private Date recordTime;

    public Data(String playerName, int score){
        this.playerName = playerName;
        this.score = score;
        this.recordTime = new Date();
    }

    public String getPlayerName() {
        return playerName;
    }
    public int getScore(){
        return score;
    }
    public Date getRecordTime() {
        return recordTime;
    }

    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("MM-dd HH:mm");
        return String.format("%s, %d, %s", playerName, score, sdf.format(recordTime));
    }
}
