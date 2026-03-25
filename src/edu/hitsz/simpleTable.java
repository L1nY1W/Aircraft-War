package edu.hitsz;

import edu.hitsz.application.Main;
import edu.hitsz.ranking.Data;
import edu.hitsz.ranking.DataDaoImpl;
import edu.hitsz.start.StartMenu;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.List;

public class simpleTable {
    public JPanel MainPanel;
    private JButton deleteButton;
    private JButton returnButton;
    private JLabel headerLabel;
    private JPanel topPanel;
    private JScrollPane tableScrollPanel;
    private JPanel bottomPanel;
    private JTable scoreTable;
    private JLabel difficultiesLabel;

    private DataDaoImpl dataDao;
    private DefaultTableModel model;
    private SimpleDateFormat sdf = new SimpleDateFormat("MM-dd HH:mm");
    private String userName;
    private int score;
    private String difficulty;

    public void nameInput(){
        String inputName = JOptionPane.showInputDialog(null,
                "游戏结束，您的得分为" + score + "\n请输入名字记录得分：",
                "保存得分", JOptionPane.QUESTION_MESSAGE);
        if (inputName == null || inputName.trim().isEmpty()) {
            userName = "ANONYMOUS";
        } else {
            userName = inputName.trim();
        }
        saveScore();
        loadData();
    }

    private void saveScore(){
        Data newData = new Data(userName, score);
        dataDao.addData(newData, difficulty);
    }

    public simpleTable(int score, String difficulty){
        this.dataDao = new DataDaoImpl();
        this.score = score;
        this.difficulty = difficulty;
        String[] columnName = {"排名", "玩家名", "得分", "记录时间"};
        model = new DefaultTableModel(columnName, 0){
            @Override
                    public boolean isCellEditable(int row,int col){
                return false;
            }
        };
        scoreTable.setModel(model);
        tableScrollPanel.setViewportView(scoreTable);

        setLabel(difficulty);
        loadData();

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int row = scoreTable.getSelectedRow();
                System.out.println(row);
                int result = JOptionPane.showConfirmDialog(MainPanel,
                        "是否确定中删除？");
                if (JOptionPane.YES_OPTION == result && row != -1) {
                    String player = (String) model.getValueAt(row, 1);
                    int scoreValue = (int) model.getValueAt(row, 2);
                    String timeStr = (String) model.getValueAt(row, 3);

                    List<Data> allData = dataDao.getAllData(difficulty);
                    for (Data d : allData) {
                        if (d.getPlayerName().equals(player)
                                && d.getScore() == scoreValue
                                && sdf.format(d.getRecordTime()).equals(timeStr)) {
                            dataDao.deleteData(d, difficulty);  // 删除并保存
                            break;
                        }
                    }
                    model.removeRow(row);
                }
            }
        });
        returnButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Main.cardLayout.show(Main.cardPanel, "startMenu");
                Main.cardPanel.revalidate();
                Main.cardPanel.repaint();
            }
        });
    }
    private void setLabel(String difficulty) {
        String displayText;
        switch (difficulty.toLowerCase()) {
            case "easy":
                displayText = "难度：EASY";
                break;
            case "normal":
                displayText = "难度：NORMAL";
                break;
            case "hard":
                displayText = "难度：HARD";
                break;
            default:
                displayText = "难度：" + difficulty.toUpperCase();
                break;
        }
        difficultiesLabel.setText(displayText);
    }
    private void loadData(){
        model.setRowCount(0);
        List<Data> dataList = dataDao.getAllData(difficulty);
        dataList.sort((d1, d2) -> Integer.compare(d2.getScore(), d1.getScore()));
        for (int i = 0; i < dataList.size(); i++) {
            Data data = dataList.get(i);

            Object[] rowData = {
                    i + 1,
                    data.getPlayerName(),
                    data.getScore(),
                    sdf.format(data.getRecordTime())
            };
            model.addRow(rowData);
        }
    }

}
