package catchtheball;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CatchTheBall extends JPanel implements ActionListener {

    // Window size
    private final int WIDTH = 500;
    private final int HEIGHT = 700;
    private final int PADDLE_WIDTH = 100;
    private final int PADDLE_HEIGHT = 15;
    private final int BALL_SIZE = 30;

    private int paddleX = WIDTH / 2 - PADDLE_WIDTH / 2;
    private int ballX = (int)(Math.random() * (WIDTH - BALL_SIZE));
    private int ballY = 0;

    private int ballSpeed = 5;
    private int score = 0;

    private boolean gameRunning = true;

    private Timer timer;

    public CatchTheBall() {
        this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
        this.setBackground(Color.black);

        // Timer for game loop (60fps roughly)
        timer = new Timer(16, this);
        timer.start();

        // Add key listener for paddle control and restart
        this.setFocusable(true);
        this.requestFocusInWindow();
        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int key = e.getKeyCode();

                if (gameRunning) {
                    if (key == KeyEvent.VK_LEFT) {
                        paddleX -= 30;
                        if (paddleX < 0) paddleX = 0;
                    } else if (key == KeyEvent.VK_RIGHT) {
                        paddleX += 30;
                        if (paddleX > WIDTH - PADDLE_WIDTH) paddleX = WIDTH - PADDLE_WIDTH;
                    }
                } else {
                    // Game is over, allow restart with R key
                    if (key == KeyEvent.VK_R) {
                        restart();
                    }
                }
                repaint();
            }
        });
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (gameRunning) {
            // Draw paddle (blue rectangle)
            g.setColor(Color.blue);
            g.fillRect(paddleX, HEIGHT - 50, PADDLE_WIDTH, PADDLE_HEIGHT);

            // Draw ball (red circle)
            g.setColor(Color.red);
            g.fillOval(ballX, ballY, BALL_SIZE, BALL_SIZE);

            // Draw score
            g.setColor(Color.white);
            g.setFont(new Font("SansSerif", Font.BOLD, 24));
            g.drawString("Score: " + score, 20, 30);
        } else {
            // Game Over text
            g.setColor(Color.red);
            g.setFont(new Font("SansSerif", Font.BOLD, 48));
            String msg = "Game Over";
            int msgWidth = g.getFontMetrics().stringWidth(msg);
            g.drawString(msg, (WIDTH - msgWidth) / 2, HEIGHT / 2);

            // Show final score
            g.setFont(new Font("SansSerif", Font.BOLD, 32));
            String scoreMsg = "Final Score: " + score;
            int scoreWidth = g.getFontMetrics().stringWidth(scoreMsg);
            g.drawString(scoreMsg, (WIDTH - scoreWidth) / 2, HEIGHT / 2 + 50);

            // Restart instruction
            g.setFont(new Font("SansSerif", Font.PLAIN, 20));
            String restartMsg = "Press R to Restart";
            int restartWidth = g.getFontMetrics().stringWidth(restartMsg);
            g.drawString(restartMsg, (WIDTH - restartWidth) / 2, HEIGHT / 2 + 100);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            ballY += ballSpeed;

            // Check if ball hits paddle
            if (ballY + BALL_SIZE >= HEIGHT - 50 && ballY + BALL_SIZE <= HEIGHT - 50 + PADDLE_HEIGHT) {
                if (ballX + BALL_SIZE >= paddleX && ballX <= paddleX + PADDLE_WIDTH) {
                    score++;
                    resetBall();
                }
            }

            // Check if ball missed paddle
            if (ballY > HEIGHT) {
                gameRunning = false;
            }
        }
        repaint();
    }

    private void resetBall() {
        ballY = 0;
        ballX = (int)(Math.random() * (WIDTH - BALL_SIZE));
    }

    // Restart game on R key
    public void restart() {
        gameRunning = true;
        score = 0;
        paddleX = WIDTH / 2 - PADDLE_WIDTH / 2;
        resetBall();
        repaint();
        this.requestFocusInWindow();
    }

    public static void main(String[] args) {
        JFrame window = new JFrame("Catch The Ball");
        CatchTheBall gamePanel = new CatchTheBall();
        window.add(gamePanel);
        window.pack();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLocationRelativeTo(null);
        window.setResizable(false);
        window.setVisible(true);
    }
}

