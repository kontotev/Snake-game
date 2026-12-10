
package com.mycompany.mavenproject1;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.Random;
public class gamepanel extends JPanel implements ActionListener{

    static final int SCREEN_WIDTH = 600;
    static final int SCREEN_HEIGHT = 600;
    static final int UNIT_SIZE = 50;
    static final int GAME_UNITS = (SCREEN_WIDTH*SCREEN_HEIGHT)/UNIT_SIZE;
    static final int DELAY = 200;
    final int x[] = new int[GAME_UNITS];
    final int y[] = new int[GAME_UNITS];
    int bodyParts = 4;
    int applesEaten;
    int appleX;
    int appleY;
    char direction = 'd';
    boolean running = false;
    Timer timer;
    Random random;
    gamepanel(){
        //hahahahaha
        random = new Random();
        this.setPreferredSize(new Dimension(SCREEN_WIDTH,SCREEN_HEIGHT));
        this.setBackground(new Color(153, 102, 0));
        this.setFocusable(true);
        this.addKeyListener(new MyKeyAdapter());
        startGame();
        
    }
    
    public void startGame(){
        newApple();
        running = true;
        timer = new Timer(DELAY,this);
        timer.start();
    }
    
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        draw(g);
    }
    
    public void draw(Graphics g){
        
        for (int row = 0; row < SCREEN_HEIGHT / UNIT_SIZE; row++) {
            for (int col = 0; col < SCREEN_WIDTH / UNIT_SIZE; col++) {
                if ((row + col) % 2 == 0) {
                    g.setColor(new Color(90, 44, 7));
                } 
                else {
                    g.setColor(new Color(170, 91, 1));
                }
                g.fillRect(col * UNIT_SIZE, row * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);
            }
        }
        
        g.setColor(new Color(255, 51, 51));
        g.fillOval(appleX, appleY, UNIT_SIZE, UNIT_SIZE);
        
        for(int i = 0; i< bodyParts; i++){
            if(i == 0){
                g.setColor(new Color(0, 102, 0));
                g.fillRect(x[i], y[i], UNIT_SIZE, UNIT_SIZE);
            }
            else if(i%2==0){
                g.setColor(new Color(0, 204, 0));
                g.fillRect(x[i], y[i], UNIT_SIZE, UNIT_SIZE);
            }
            else{
                g.setColor(new Color(0, 153, 0));
                g.fillRect(x[i], y[i], UNIT_SIZE, UNIT_SIZE);
            }
        }
       
        g.setColor(Color.white);
        g.setFont(new Font("Calibri", Font.BOLD, 30));
        FontMetrics metrics=getFontMetrics(g.getFont());
        g.drawString(String.valueOf(applesEaten) , 10, 25);
        
    }
    public void newApple(){
        
        appleX= random.nextInt((int)(SCREEN_WIDTH/UNIT_SIZE))*UNIT_SIZE;
        appleY= random.nextInt((int)(SCREEN_HEIGHT/UNIT_SIZE))*UNIT_SIZE;
        
            for(int i = bodyParts; i>0;i--){
            if((appleX == x[i]) && (appleY == y[i])){
                appleX= random.nextInt((int)(SCREEN_WIDTH/UNIT_SIZE))*UNIT_SIZE;
                appleY= random.nextInt((int)(SCREEN_HEIGHT/UNIT_SIZE))*UNIT_SIZE;
            }
        }
    }   
    public void move(){
        for(int i = bodyParts;i>0;i--){
            x[i] = x[i-1];
            y[i] = y[i-1];
        }
        
        switch(direction){
            
            case 'w':
            case 'в':
                y[0] = y[0] - UNIT_SIZE;
                break;
            case 's':
            case 'с':
                y[0] = y[0] + UNIT_SIZE;
                break;
            case 'a':
            case 'а':
                x[0] = x[0] - UNIT_SIZE;
                break;  
            case 'd':
            case 'д':
                x[0] = x[0] + UNIT_SIZE;
                break;    
        }
    }
    public void checkApple(){
        if(appleX == x[0] && appleY == y[0]){
            bodyParts++;
            applesEaten++;
            newApple();
        }
        
    }
    public void checkCollisions(){
        
        for(int i = bodyParts; i>0;i--){
            if((x[0] == x[i]) && (y[0] == y[i])){
                gameOver();
            }
        }
        
        if (x[0] == SCREEN_WIDTH) {
            x[0] = 0;
        } else if (y[0] == SCREEN_HEIGHT) {
            y[0] = 0;
        } else if (x[0] < 0) {
            x[0] = SCREEN_WIDTH;
        } else if (y[0] < 0) {
            y[0] = SCREEN_HEIGHT;
        }
    }
    
        
    public void gameOver(){
        System.exit(0);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if(running){
            move();
            checkApple();
            checkCollisions();
            
        }
        repaint();
    }
    
    
    public class MyKeyAdapter extends KeyAdapter{
        @Override
        public void keyPressed(KeyEvent e){
            char key = e.getKeyChar();
            
            switch (key){
                
                case 'a':
                case 'а':
                    if(direction != 'd'){
                        direction = 'a';
                    } 
                    break;
                    
                case 's': 
                case 'с':
                    if(direction != 'w'){
                        direction = 's';
                    } 
                    break;
                case 'd': 
                case 'д':
                    if(direction != 'a'){
                        direction = 'd';   
                    }
                    break;
                case 'w': 
                case 'в':
                    if(direction != 's'){
                        direction = 'w';
                    }  
                    break;
            }
        }
    }
}