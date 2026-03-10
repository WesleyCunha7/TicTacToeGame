import javax.swing.*;
import java.awt.*;

public class TicTacToeGUI {

    JFrame frame;
    JButton[] buttons = new JButton[9];
    JLabel status;

    boolean playerX = true;
    boolean gameOver = false;

    Color bgColor = new Color(30,30,30);
    Color boardColor = new Color(50,50,50);

    public TicTacToeGUI(){

        frame = new JFrame("Tic Tac Toe");
        frame.setSize(420,500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(bgColor);

        status = new JLabel("Player X Turn", JLabel.CENTER);
        status.setFont(new Font("Segoe UI", Font.BOLD, 22));
        status.setForeground(Color.WHITE);
        status.setBorder(BorderFactory.createEmptyBorder(10,0,10,0));

        JPanel board = new JPanel();
        board.setLayout(new GridLayout(3,3,5,5));
        board.setBackground(bgColor);
        board.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        for(int i=0;i<9;i++){

            buttons[i] = new JButton();
            buttons[i].setFont(new Font("Segoe UI",Font.BOLD,60));
            buttons[i].setFocusPainted(false);
            buttons[i].setBackground(boardColor);
            buttons[i].setForeground(Color.WHITE);
            buttons[i].setBorder(BorderFactory.createLineBorder(new Color(80,80,80),2));

            int index = i;

            buttons[i].addActionListener(e -> move(index));

            board.add(buttons[i]);
        }

        JButton restart = new JButton("Restart Game");
        restart.setFont(new Font("Segoe UI",Font.BOLD,16));
        restart.setBackground(new Color(70,130,180));
        restart.setForeground(Color.WHITE);
        restart.setFocusPainted(false);

        restart.addActionListener(e -> reset());

        frame.add(status,BorderLayout.NORTH);
        frame.add(board,BorderLayout.CENTER);
        frame.add(restart,BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    void move(int i){

        if(gameOver) return;

        if(buttons[i].getText().equals("")){

            if(playerX){
                buttons[i].setText("X");
                buttons[i].setForeground(new Color(255,80,80));
                status.setText("Player O Turn");
            }else{
                buttons[i].setText("O");
                buttons[i].setForeground(new Color(80,160,255));
                status.setText("Player X Turn");
            }

            playerX = !playerX;

            checkWin();
        }
    }

    void checkWin(){

        int[][] w = {
                {0,1,2},{3,4,5},{6,7,8},
                {0,3,6},{1,4,7},{2,5,8},
                {0,4,8},{2,4,6}
        };

        for(int[] c : w){

            String a = buttons[c[0]].getText();
            String b = buttons[c[1]].getText();
            String d = buttons[c[2]].getText();

            if(!a.equals("") && a.equals(b) && a.equals(d)){

                buttons[c[0]].setBackground(new Color(90,200,120));
                buttons[c[1]].setBackground(new Color(90,200,120));
                buttons[c[2]].setBackground(new Color(90,200,120));

                JOptionPane.showMessageDialog(frame,a+" wins!");
                gameOver = true;
                return;
            }
        }

        checkDraw();
    }

    void checkDraw(){

        for(JButton b : buttons){
            if(b.getText().equals("")) return;
        }

        JOptionPane.showMessageDialog(frame,"Draw!");
        gameOver = true;
    }

    void reset(){

        for(JButton b : buttons){
            b.setText("");
            b.setForeground(Color.WHITE);
            b.setBackground(boardColor);
        }

        playerX = true;
        gameOver = false;
        status.setText("Player X Turn");
    }

    public static void main(String[] args){
        new TicTacToeGUI();
    }
}