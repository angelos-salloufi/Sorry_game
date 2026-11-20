package View;

import Model.pawns.Pawn;
import Model.player.Player;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URL;
import java.util.concurrent.CountDownLatch;


/**
 * @author agg
 */
public class GUI extends JFrame  {
    private Image image;
    private JLayeredPane totalGraph;
    private ClassLoader cldr;
    private JLabel logo;
    private JLabel backgroundLabel;
    private JPanel cyanSquarePanel;
    private JButton drawCard;
    private JMenuBar NewGame,SaveGame,ContinueSavedGame,ExitGame;
    private JButton FoldButton;
    private JTextArea infoArea;
    private JLabel bellowCardsText1;
    private JLabel bellowCardsText2;
    private JButton option1button;
    private JButton option2button;
    private int playersChoice;
    private CountDownLatch latch;
    private JLabel redPawnImageLabel1;
    private JLabel redPawnImageLabel2;
    private JLabel yellowPawnImageLabel1;
    private JLabel yellowPawnImageLabel2;
    private JLabel[] allSquares=new JLabel[74];
    private JLabel[] simpleSquares=new JLabel[60];
    private JLabel[] homeSquaresRed=new JLabel[5];
    private JLabel[] homeSquaresYellow=new JLabel[5];
    private CountDownLatch cardLatch;
    private JLabel startSquareRed;        //in these variables if the first letter is capital I mean the text
    private JLabel startSquareYellow;
    private JLabel StartSquareRed;
    private JLabel StartSquareYellow;
    private JLabel homeSquareRed;
    private JLabel homeSquareYellow;
    private JLabel HomeSquareRed;
    private JLabel HomeSquareYellow;
    private int[] xs=new int[74];
    private int[] ys=new int[74];
    private JLabel currentCard;

    public GUI() {

    }

    /**
     * <b>transformer(mutative)</b>:initializes some buttons and labels <br />
     * <p><b>Postcondition:</b> initializes some buttons and labels </p>
     *
     */
    public void initComponents() {
        cldr = this.getClass().getClassLoader();
        totalGraph = new JLayeredPane();

        URL imageURL = cldr.getResource("Z_images/background.png");
        image = new ImageIcon(imageURL).getImage();
        backgroundLabel = new JLabel(new ImageIcon(image));
        backgroundLabel.setBounds(0, 0, image.getWidth(null), image.getHeight(null));

        cyanSquarePanel = new JPanel();
        cyanSquarePanel.setBackground(Color.CYAN);
        cyanSquarePanel.setBounds(0, 0, 700, 700);

        cyanSquarePanel.setLayout(null);
        int smallSquareSize = 39,c=0;
        for (int i = 0; i < 16; i++) {
            JLabel smallSquare = new JLabel();
            smallSquare.setBackground(Color.WHITE);
            smallSquare.setOpaque(true);
            int smallSquareX = i * (smallSquareSize + 5);
            int smallSquareY = 0;
            smallSquare.setBounds(smallSquareX, smallSquareY, smallSquareSize, smallSquareSize);
            xs[i]=smallSquareX;
            ys[i]=smallSquareY;
            if(i==1||i==9){
                URL imageOnSquareURL = cldr.getResource("Z_images/redSlideStart.png");
                Image imageOnSquare = new ImageIcon(imageOnSquareURL).getImage();
                JLabel imageOnSquareLabel = new JLabel(new ImageIcon(imageOnSquare));
                imageOnSquareLabel.setBounds(smallSquareX, smallSquareY, smallSquareSize, smallSquareSize);
                cyanSquarePanel.add(imageOnSquareLabel);
            }else if(i==2||i==3||i==10||i==11||i==12){
                URL imageOnSquareURL = cldr.getResource("Z_images/redSlideMedium.png");
                Image imageOnSquare = new ImageIcon(imageOnSquareURL).getImage();
                JLabel imageOnSquareLabel = new JLabel(new ImageIcon(imageOnSquare));
                imageOnSquareLabel.setBounds(smallSquareX, smallSquareY, smallSquareSize, smallSquareSize);
                cyanSquarePanel.add(imageOnSquareLabel);
            }else if(i==4||i==13){
                URL imageOnSquareURL = cldr.getResource("Z_images/redSlideEnd.png");
                Image imageOnSquare = new ImageIcon(imageOnSquareURL).getImage();
                JLabel imageOnSquareLabel = new JLabel(new ImageIcon(imageOnSquare));
                imageOnSquareLabel.setBounds(smallSquareX, smallSquareY, smallSquareSize, smallSquareSize);
                cyanSquarePanel.add(imageOnSquareLabel);
            }
            cyanSquarePanel.add(smallSquare);
            simpleSquares[c]=smallSquare;
            c++;
        }

        for (int i = 0; i < 16; i++) {
            JLabel smallSquare = new JLabel();
            smallSquare.setBackground(Color.WHITE);
            smallSquare.setOpaque(true);
            int smallSquareX = i * (smallSquareSize + 5);
            int smallSquareY = cyanSquarePanel.getHeight() - smallSquareSize;
            smallSquare.setBounds(smallSquareX, smallSquareY, smallSquareSize, smallSquareSize);
            xs[45-i]=smallSquareX;
            ys[45-i]=smallSquareY;
            if(i==6||i==14){
                URL imageOnSquareURL = cldr.getResource("Z_images/yellowSlideStart.png");
                Image imageOnSquare = new ImageIcon(imageOnSquareURL).getImage();
                JLabel imageOnSquareLabel = new JLabel(new ImageIcon(imageOnSquare));
                imageOnSquareLabel.setBounds(smallSquareX, smallSquareY, smallSquareSize, smallSquareSize);
                cyanSquarePanel.add(imageOnSquareLabel);
            }else if(i==3||i==4||i==5||i==12||i==13){
                URL imageOnSquareURL = cldr.getResource("Z_images/yellowSlideMedium.png");
                Image imageOnSquare = new ImageIcon(imageOnSquareURL).getImage();
                JLabel imageOnSquareLabel = new JLabel(new ImageIcon(imageOnSquare));
                imageOnSquareLabel.setBounds(smallSquareX, smallSquareY, smallSquareSize, smallSquareSize);
                cyanSquarePanel.add(imageOnSquareLabel);
            }else if(i==2||i==11){
                URL imageOnSquareURL = cldr.getResource("Z_images/yellowSlideEnd.png");
                Image imageOnSquare = new ImageIcon(imageOnSquareURL).getImage();
                JLabel imageOnSquareLabel = new JLabel(new ImageIcon(imageOnSquare));
                imageOnSquareLabel.setBounds(smallSquareX, smallSquareY, smallSquareSize, smallSquareSize);
                cyanSquarePanel.add(imageOnSquareLabel);
            }
            cyanSquarePanel.add(smallSquare);
            simpleSquares[c]=smallSquare;
            c++;
        }

        for (int i = 0; i < 14; i++) {
            JLabel smallSquare = new JLabel();
            smallSquare.setBackground(Color.WHITE);
            smallSquare.setOpaque(true);
            int smallSquareX = 0;
            int smallSquareY = (i + 1) * (smallSquareSize + 5);
            smallSquare.setBounds(smallSquareX, smallSquareY, smallSquareSize, smallSquareSize);
            xs[59-i]=smallSquareX;
            ys[59-i]=smallSquareY;
            if(i==5||i==13){
                URL imageOnSquareURL = cldr.getResource("Z_images/greenSlideStart.png");
                Image imageOnSquare = new ImageIcon(imageOnSquareURL).getImage();
                JLabel imageOnSquareLabel = new JLabel(new ImageIcon(imageOnSquare));
                imageOnSquareLabel.setBounds(smallSquareX, smallSquareY, smallSquareSize, smallSquareSize);
                cyanSquarePanel.add(imageOnSquareLabel);
            }else if(i==2||i==3||i==4||i==11||i==12){
                URL imageOnSquareURL = cldr.getResource("Z_images/greenSlideMedium.png");
                Image imageOnSquare = new ImageIcon(imageOnSquareURL).getImage();
                JLabel imageOnSquareLabel = new JLabel(new ImageIcon(imageOnSquare));
                imageOnSquareLabel.setBounds(smallSquareX, smallSquareY, smallSquareSize, smallSquareSize);
                cyanSquarePanel.add(imageOnSquareLabel);
            }else if(i==1||i==10){
                URL imageOnSquareURL = cldr.getResource("Z_images/greenSlideEnd.png");
                Image imageOnSquare = new ImageIcon(imageOnSquareURL).getImage();
                JLabel imageOnSquareLabel = new JLabel(new ImageIcon(imageOnSquare));
                imageOnSquareLabel.setBounds(smallSquareX, smallSquareY, smallSquareSize, smallSquareSize);
                cyanSquarePanel.add(imageOnSquareLabel);
            }
            cyanSquarePanel.add(smallSquare);
            simpleSquares[c]=smallSquare;
            c++;
        }

        for (int i = 0; i < 14; i++) {
            JLabel smallSquare = new JLabel();
            smallSquare.setBackground(Color.WHITE);
            smallSquare.setOpaque(true);
            int smallSquareX = cyanSquarePanel.getWidth() - smallSquareSize;
            int smallSquareY = (i + 1) * (smallSquareSize + 5);
            smallSquare.setBounds(smallSquareX, smallSquareY, smallSquareSize, smallSquareSize);
            xs[i+16]=smallSquareX;
            ys[i+16]=smallSquareY;
            if(i==0||i==8){
                URL imageOnSquareURL = cldr.getResource("Z_images/blueSlideStart.png");
                Image imageOnSquare = new ImageIcon(imageOnSquareURL).getImage();
                JLabel imageOnSquareLabel = new JLabel(new ImageIcon(imageOnSquare));
                imageOnSquareLabel.setBounds(smallSquareX, smallSquareY, smallSquareSize, smallSquareSize);
                cyanSquarePanel.add(imageOnSquareLabel);
            }else if(i==1||i==2||i==9||i==10||i==11){
                URL imageOnSquareURL = cldr.getResource("Z_images/blueSlideMedium.png");
                Image imageOnSquare = new ImageIcon(imageOnSquareURL).getImage();
                JLabel imageOnSquareLabel = new JLabel(new ImageIcon(imageOnSquare));
                imageOnSquareLabel.setBounds(smallSquareX, smallSquareY, smallSquareSize, smallSquareSize);
                cyanSquarePanel.add(imageOnSquareLabel);
            }else if(i==3||i==12){
                URL imageOnSquareURL = cldr.getResource("Z_images/blueSlideEnd.png");
                Image imageOnSquare = new ImageIcon(imageOnSquareURL).getImage();
                JLabel imageOnSquareLabel = new JLabel(new ImageIcon(imageOnSquare));
                imageOnSquareLabel.setBounds(smallSquareX, smallSquareY, smallSquareSize, smallSquareSize);
                cyanSquarePanel.add(imageOnSquareLabel);
            }
            cyanSquarePanel.add(smallSquare);
            simpleSquares[c]=smallSquare;
            c++;
        }

        for (int i = 1; i < 6; i++) {
            homeSquaresRed[i-1] = new JLabel();
            homeSquaresRed[i-1].setBackground(Color.RED);
            homeSquaresRed[i-1].setOpaque(true);
            int redSquareX = 2 * (smallSquareSize + 5);
            int redSquareY = i * (smallSquareSize + 5);
            homeSquaresRed[i-1].setBounds(redSquareX, redSquareY, smallSquareSize, smallSquareSize);
            xs[i+65]=redSquareX;
            ys[i+65]=redSquareY;
            cyanSquarePanel.add(homeSquaresRed[i-1]);
        }

        homeSquareRed = new JLabel();
        homeSquareRed.setBackground(Color.RED);
        homeSquareRed.setOpaque(true);
        int biggerRedSquareX = 2 * (smallSquareSize + 5) - 10;
        int biggerRedSquareY = 6 * (smallSquareSize + 5) - 10;
        int biggerRedSquareSize = smallSquareSize + 20;
        homeSquareRed.setBounds(biggerRedSquareX, biggerRedSquareY + 10, biggerRedSquareSize, biggerRedSquareSize);
        xs[71]=biggerRedSquareX;
        ys[71]=biggerRedSquareY;
        cyanSquarePanel.add(homeSquareRed);

        JLabel smallWhiteSquareInsideRed2 = new JLabel();
        smallWhiteSquareInsideRed2.setBackground(Color.WHITE);
        smallWhiteSquareInsideRed2.setOpaque(true);
        int smallWhiteSquareInsideRedSize2 = smallSquareSize+10;
        int smallWhiteSquareInsideRedX2 = biggerRedSquareX+5;
        int smallWhiteSquareInsideRedY2 = biggerRedSquareY+15;
        smallWhiteSquareInsideRed2.setBounds(smallWhiteSquareInsideRedX2, smallWhiteSquareInsideRedY2, smallWhiteSquareInsideRedSize2, smallWhiteSquareInsideRedSize2);

        HomeSquareRed = new JLabel("Home");
        HomeSquareRed.setBounds(smallWhiteSquareInsideRedX2, smallWhiteSquareInsideRedY2-15, smallWhiteSquareInsideRedSize2, smallWhiteSquareInsideRedSize2);
        HomeSquareRed.setHorizontalAlignment(JLabel.CENTER);
        HomeSquareRed.setVerticalAlignment(JLabel.CENTER);
        cyanSquarePanel.add(HomeSquareRed);
        cyanSquarePanel.add(smallWhiteSquareInsideRed2);
        cyanSquarePanel.add(homeSquareRed);

        startSquareRed = new JLabel();
        startSquareRed.setBackground(Color.RED);
        startSquareRed.setOpaque(true);
        int bigRedSquareX = 4 * (smallSquareSize + 5) - 10;
        int bigRedSquareY = 43;
        int bigRedSquareSize = smallSquareSize + 20;
        startSquareRed.setBounds(bigRedSquareX, bigRedSquareY, bigRedSquareSize, bigRedSquareSize);
        xs[73]=bigRedSquareX;
        ys[73]=bigRedSquareY;

        JLabel smallWhiteSquareInsideRed = new JLabel();
        smallWhiteSquareInsideRed.setBackground(Color.WHITE);
        smallWhiteSquareInsideRed.setOpaque(true);
        int smallWhiteSquareInsideRedSize = smallSquareSize+10;
        int smallWhiteSquareInsideRedX = bigRedSquareX+5;
        int smallWhiteSquareInsideRedY = bigRedSquareY+5;
        smallWhiteSquareInsideRed.setBounds(smallWhiteSquareInsideRedX, smallWhiteSquareInsideRedY, smallWhiteSquareInsideRedSize, smallWhiteSquareInsideRedSize);

        StartSquareRed = new JLabel("Start");
        StartSquareRed.setBounds(smallWhiteSquareInsideRedX, smallWhiteSquareInsideRedY-15, smallWhiteSquareInsideRedSize, smallWhiteSquareInsideRedSize);
        StartSquareRed.setHorizontalAlignment(JLabel.CENTER);
        StartSquareRed.setVerticalAlignment(JLabel.CENTER);

        URL redPawnImageURL1 = cldr.getResource("Z_images/resizedPictures/rsz_1rsz_redpawn1[1].png");
        Image redPawnImage1 = new ImageIcon(redPawnImageURL1).getImage();
        redPawnImageLabel1 = new JLabel(new ImageIcon(redPawnImage1));
        redPawnImageLabel1.setBounds(bigRedSquareX-1, bigRedSquareY+20, smallSquareSize, smallSquareSize);
        cyanSquarePanel.add(redPawnImageLabel1);

        URL redPawnImageURL2 = cldr.getResource("Z_images/resizedPictures/rsz_redpawn2.png");
        Image redPawnImage2 = new ImageIcon(redPawnImageURL2).getImage();
        redPawnImageLabel2 = new JLabel(new ImageIcon(redPawnImage2));
        redPawnImageLabel2.setBounds(bigRedSquareX+22, bigRedSquareY+20, smallSquareSize, smallSquareSize);
        cyanSquarePanel.add(redPawnImageLabel2);

        cyanSquarePanel.add(StartSquareRed);
        cyanSquarePanel.add(smallWhiteSquareInsideRed);
        cyanSquarePanel.add(startSquareRed);

        startSquareYellow = new JLabel();
        startSquareYellow.setBackground(Color.YELLOW);
        startSquareYellow.setOpaque(true);
        int bigYellowSquareX = 11 * (smallSquareSize + 5) - 10;
        int bigYellowSquareY = 597;
        int bigYellowSquareSize = smallSquareSize + 20;
        startSquareYellow.setBounds(bigYellowSquareX, bigYellowSquareY, bigYellowSquareSize, bigYellowSquareSize);
        xs[72]=bigYellowSquareX;
        ys[72]=bigYellowSquareY;

        JLabel smallWhiteSquareInsideYellow = new JLabel();
        smallWhiteSquareInsideYellow.setBackground(Color.WHITE);
        smallWhiteSquareInsideYellow.setOpaque(true);
        int smallWhiteSquareInsideYellowSize = smallSquareSize+10;
        int smallWhiteSquareInsideYellowX = bigYellowSquareX+5;
        int smallWhiteSquareInsideYellowY = bigYellowSquareY+5;
        smallWhiteSquareInsideYellow.setBounds(smallWhiteSquareInsideYellowX, smallWhiteSquareInsideYellowY, smallWhiteSquareInsideYellowSize, smallWhiteSquareInsideYellowSize);

        StartSquareYellow = new JLabel("Start");
        StartSquareYellow.setBounds(smallWhiteSquareInsideYellowX, smallWhiteSquareInsideYellowY-15, smallWhiteSquareInsideYellowSize, smallWhiteSquareInsideYellowSize);
        StartSquareYellow.setHorizontalAlignment(JLabel.CENTER);
        StartSquareYellow.setVerticalAlignment(JLabel.CENTER);

        URL yellowPawnImageURL1 = cldr.getResource("Z_images/resizedPictures/rsz_yellowpawn1[1].png");
        Image yellowPawnImage1 = new ImageIcon(yellowPawnImageURL1).getImage();
        yellowPawnImageLabel1 = new JLabel(new ImageIcon(yellowPawnImage1));
        yellowPawnImageLabel1.setBounds(bigYellowSquareX-2, bigYellowSquareY+20, smallSquareSize, smallSquareSize);
        cyanSquarePanel.add(yellowPawnImageLabel1);

        URL yellowPawnImageURL2 = cldr.getResource("Z_images/resizedPictures/rsz_1yellowpawn2[1].png");
        Image yellowPawnImage2 = new ImageIcon(yellowPawnImageURL2).getImage();
        yellowPawnImageLabel2 = new JLabel(new ImageIcon(yellowPawnImage2));
        yellowPawnImageLabel2.setBounds(bigYellowSquareX+22, bigYellowSquareY+20, smallSquareSize, smallSquareSize);
        cyanSquarePanel.add(yellowPawnImageLabel2);

        cyanSquarePanel.add(StartSquareYellow);
        cyanSquarePanel.add(smallWhiteSquareInsideYellow);
        cyanSquarePanel.add(startSquareYellow);

        for (int i = 0; i < 5; i++) {
            homeSquaresYellow[i] = new JLabel();
            homeSquaresYellow[i].setBackground(Color.YELLOW);
            homeSquaresYellow[i].setOpaque(true);
            int yellowSquareX = 13 * (smallSquareSize + 5);
            int yellowSquareY = (cyanSquarePanel.getHeight() - 6 * (smallSquareSize + 5) + i * (smallSquareSize + 5)) + 4;
            homeSquaresYellow[i].setBounds(yellowSquareX, yellowSquareY, smallSquareSize, smallSquareSize);
            xs[64-i]=yellowSquareX;
            ys[64-i]=yellowSquareY;
            cyanSquarePanel.add(homeSquaresYellow[i]);
        }

        homeSquareYellow = new JLabel();
        homeSquareYellow.setBackground(Color.YELLOW);
        homeSquareYellow.setOpaque(true);
        int biggerYellowSquareX = 13 * (smallSquareSize + 5) - 10;
        int biggerYellowSquareY = (cyanSquarePanel.getHeight() - 10) - 314;
        int biggerYellowSquareSize = smallSquareSize + 20;
        homeSquareYellow.setBounds(biggerYellowSquareX, biggerYellowSquareY, biggerYellowSquareSize, biggerYellowSquareSize);
        xs[65]=biggerYellowSquareX;
        ys[65]=biggerYellowSquareY;

        JLabel smallWhiteSquareInsideYellow2 = new JLabel();
        smallWhiteSquareInsideYellow2.setBackground(Color.WHITE);
        smallWhiteSquareInsideYellow2.setOpaque(true);
        int smallWhiteSquareInsideYellowSize2 = smallSquareSize + 10;
        int smallWhiteSquareInsideYellowX2 = biggerYellowSquareX + 5;
        int smallWhiteSquareInsideYellowY2 = biggerYellowSquareY + 5;
        smallWhiteSquareInsideYellow2.setBounds(smallWhiteSquareInsideYellowX2, smallWhiteSquareInsideYellowY2, smallWhiteSquareInsideYellowSize2, smallWhiteSquareInsideYellowSize2);

        HomeSquareYellow = new JLabel("Home");
        HomeSquareYellow.setBounds(smallWhiteSquareInsideYellowX2, smallWhiteSquareInsideYellowY2 - 15, smallWhiteSquareInsideYellowSize2, smallWhiteSquareInsideYellowSize2);
        HomeSquareYellow.setHorizontalAlignment(JLabel.CENTER);
        HomeSquareYellow.setVerticalAlignment(JLabel.CENTER);
        cyanSquarePanel.add(HomeSquareYellow);
        cyanSquarePanel.add(smallWhiteSquareInsideYellow2);
        cyanSquarePanel.add(homeSquareYellow);

        infoArea = new JTextArea("Info Box\ndraw a card");
        infoArea.setBounds(722, 450, 240, 150);
        infoArea.setEditable(false);
        infoArea.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        bellowCardsText1 = new JLabel("Receive Card");
        bellowCardsText1.setBounds(722, 375, 120, 20);

        URL receiveCardImageURL = cldr.getResource("Z_images/resizedPictures/rsz_backcard.png");
        Image receiveCardImage = new ImageIcon(receiveCardImageURL).getImage();
        drawCard = new JButton(new ImageIcon(receiveCardImage));
        int receiveCardImageSize = 170;
        int receiveCardImageX = bellowCardsText1.getX() + bellowCardsText1.getWidth() + 10;
        int receiveCardImageY = bellowCardsText1.getY() - receiveCardImageSize / 2;
        drawCard.setBounds(receiveCardImageX - 140, receiveCardImageY - 150, receiveCardImageSize - 50, receiveCardImageSize + 45);
        CardListener cardPressed=new CardListener();
        drawCard.addActionListener(cardPressed);

        bellowCardsText2 = new JLabel("Current Card");
        bellowCardsText2.setBounds(890, 375, 120, 20);

        FoldButton = new JButton("Fold Button");
        FoldButton.setBounds(722, 400, 240, 40);
        FoldButton.setBackground(Color.RED);
        FoldListener foldPressed = new FoldListener();
        FoldButton.addActionListener(foldPressed);

        URL imageInSquareURL = cldr.getResource("Z_images/sorryImage.png");
        Image imageInSquare = new ImageIcon(imageInSquareURL).getImage();
        logo = new JLabel(new ImageIcon(imageInSquare));
        int imageSize = 400;
        int centerX = (cyanSquarePanel.getWidth() - imageSize) / 2;
        int centerY = (cyanSquarePanel.getHeight() - imageSize) / 2 - 25;
        logo.setBounds(centerX, centerY, imageSize, imageSize);

        totalGraph.add(backgroundLabel, JLayeredPane.DEFAULT_LAYER);
        totalGraph.add(cyanSquarePanel, JLayeredPane.PALETTE_LAYER);
        totalGraph.add(infoArea, JLayeredPane.PALETTE_LAYER);
        totalGraph.add(bellowCardsText1, JLayeredPane.PALETTE_LAYER);
        totalGraph.add(drawCard, JLayeredPane.PALETTE_LAYER);
        totalGraph.add(bellowCardsText2, JLayeredPane.PALETTE_LAYER);
        totalGraph.add(FoldButton, JLayeredPane.PALETTE_LAYER);
        totalGraph.add(logo, JLayeredPane.MODAL_LAYER);

        setContentPane(totalGraph);
        setTitle("Sorry Game");
        setSize(1000, 748);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
        init_allSquares();
        currentCard=new JLabel();
    }

    public void init_allSquares(){
        for(int i=0;i<60;i++)allSquares[i]=simpleSquares[i];
        int c=0;
        for(int i=60;i<65;i++){
            allSquares[i]=homeSquaresYellow[c];
            c++;
        }
        allSquares[66]=homeSquareYellow;
        c=0;
        for(int i=66;i<71;i++){
            allSquares[i]=homeSquaresRed[c];
            c++;
        }
        allSquares[71]=homeSquareRed;
        allSquares[72]=StartSquareYellow;
        allSquares[73]=StartSquareRed;
    }

    public void updatePawn(Pawn pawn,int position) {
        int newX = xs[position];
        int newY = ys[position];

        JLabel pawnImageLabel;
        if (pawn.getColour().equals("red")&&pawn.getPawnNumber()==1) {
            pawnImageLabel = redPawnImageLabel1;
        } else if (pawn.getColour().equals("yellow")&&pawn.getPawnNumber()==1) {
            pawnImageLabel = yellowPawnImageLabel1;
        }else if(pawn.getColour().equals("red")&&pawn.getPawnNumber()==2){
            pawnImageLabel=redPawnImageLabel2;
        }else if(pawn.getColour().equals("yellow")&&pawn.getPawnNumber()==2){
            pawnImageLabel=yellowPawnImageLabel2;
        } else {
            pawnImageLabel = null;
        }
        if (pawnImageLabel != null) {
            pawnImageLabel.setBounds(newX - 1, newY , 39, 39);
            totalGraph.remove(pawnImageLabel);
            totalGraph.add(pawnImageLabel, JLayeredPane.MODAL_LAYER);
        }
    }

    public int choiceHelper(Player pl,String descriptionOfChoice){
        infoArea.setText(pl.getName()+"\n"+descriptionOfChoice);

        option1button = new JButton("option 1");
        option1button.setBounds(722, 620, 120, 20);
        option2button = new JButton("option 2");
        option2button.setBounds(842, 620, 120, 20);

        Option1Listener option1pressed = new Option1Listener();
        option1button.addActionListener(option1pressed);
        Option2Listener option2pressed = new Option2Listener();
        option2button.addActionListener(option2pressed);

        totalGraph.add(option1button, JLayeredPane.PALETTE_LAYER);
        totalGraph.add(option2button, JLayeredPane.PALETTE_LAYER);

        latch = new CountDownLatch(1);
        try {
            latch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return playersChoice;
    }

    public Pawn choiceHelper2(Player pl,String descriptionOfChoice,Pawn pawn1,Pawn pawn2){
        infoArea.setText(pl.getName()+"\n"+descriptionOfChoice);

        option1button = new JButton("option 1");
        option1button.setBounds(722, 620, 120, 20);
        Option1Listener option1pressed = new Option1Listener();
        option1button.addActionListener(option1pressed);

        option2button = new JButton("option 2");
        option2button.setBounds(842, 620, 120, 20);
        Option2Listener option2pressed = new Option2Listener();
        option2button.addActionListener(option2pressed);

        totalGraph.add(option1button, JLayeredPane.PALETTE_LAYER);
        totalGraph.add(option2button, JLayeredPane.PALETTE_LAYER);

        latch = new CountDownLatch(1);
        try {
            latch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (playersChoice == 1) return pawn1;
        return pawn2;
    }

    public void waitForCardPress() throws InterruptedException {
        cardLatch = new CountDownLatch(1);
        cardLatch.await();
    }

    public void draw357(Player pl, int x){
        if(x==3){
            infoArea.setText(pl.getName()+"\n"+"drawn number3");
        }else if(x==5){
            infoArea.setText(pl.getName()+"\n"+"drawn number5");
        }else{
            infoArea.setText(pl.getName()+"\n"+"drawn number7");
        }
    }

    public void informUsersWhenToDraw(){
        infoArea.setText("Draw card");
    }

    public void announceWinner(String winner){infoArea.setText(winner+" WON!!!\nThe game has ended");}

    public void cardUpdater(String card) {
        URL receiveCardImageURL;
        if (card.equals("number1")) {
            receiveCardImageURL = cldr.getResource("Z_images/resizedPictures/rsz_card1.png");
            Image receiveCardImage = new ImageIcon(receiveCardImageURL).getImage();
            currentCard.setIcon(new ImageIcon(receiveCardImage));
        } else if (card.equals("number2")) {
            receiveCardImageURL = cldr.getResource("Z_images/resizedPictures/card2.png");
            Image receiveCardImage = new ImageIcon(receiveCardImageURL).getImage();
            currentCard.setIcon(new ImageIcon(receiveCardImage));
        } else if (card.equals("number3")) {
            receiveCardImageURL = cldr.getResource("Z_images/resizedPictures/card3.png");
            Image receiveCardImage = new ImageIcon(receiveCardImageURL).getImage();
            currentCard.setIcon(new ImageIcon(receiveCardImage));
        } else if (card.equals("number4")) {
            receiveCardImageURL = cldr.getResource("Z_images/resizedPictures/card4.png");
            Image receiveCardImage = new ImageIcon(receiveCardImageURL).getImage();
            currentCard.setIcon(new ImageIcon(receiveCardImage));
        } else if (card.equals("number5")) {
            receiveCardImageURL = cldr.getResource("Z_images/resizedPictures/card5.png");
            Image receiveCardImage = new ImageIcon(receiveCardImageURL).getImage();
            currentCard.setIcon(new ImageIcon(receiveCardImage));
        } else if (card.equals("number7")) {
            receiveCardImageURL = cldr.getResource("Z_images/resizedPictures/card7.png");
            Image receiveCardImage = new ImageIcon(receiveCardImageURL).getImage();
            currentCard.setIcon(new ImageIcon(receiveCardImage));
        } else if (card.equals("number8")) {
            receiveCardImageURL = cldr.getResource("Z_images/resizedPictures/card8.png");
            Image receiveCardImage = new ImageIcon(receiveCardImageURL).getImage();
            currentCard.setIcon(new ImageIcon(receiveCardImage));
        } else if (card.equals("number10")) {
            receiveCardImageURL = cldr.getResource("Z_images/resizedPictures/card10.png");
            Image receiveCardImage = new ImageIcon(receiveCardImageURL).getImage();
            currentCard.setIcon(new ImageIcon(receiveCardImage));
        } else if (card.equals("number11")) {
            receiveCardImageURL = cldr.getResource("Z_images/resizedPictures/card11.png");
            Image receiveCardImage = new ImageIcon(receiveCardImageURL).getImage();
            currentCard.setIcon(new ImageIcon(receiveCardImage));
        } else if (card.equals("number12")) {
            receiveCardImageURL = cldr.getResource("Z_images/resizedPictures/card12.png");
            Image receiveCardImage = new ImageIcon(receiveCardImageURL).getImage();
            currentCard.setIcon(new ImageIcon(receiveCardImage));
        } else {
            receiveCardImageURL = cldr.getResource("Z_images/resizedPictures/cardSorry.png");
            Image receiveCardImage = new ImageIcon(receiveCardImageURL).getImage();
            currentCard.setIcon(new ImageIcon(receiveCardImage));
        }
        int receiveCardImageSize = 170;
        int receiveCardImageX = bellowCardsText1.getX() + bellowCardsText1.getWidth() + 10;
        int receiveCardImageY = bellowCardsText1.getY() - receiveCardImageSize / 2;
        currentCard.setBounds(receiveCardImageX, receiveCardImageY - 150, receiveCardImageSize - 45, receiveCardImageSize + 45);
        totalGraph.remove(currentCard);
        totalGraph.add(currentCard, JLayeredPane.MODAL_LAYER);
    }


    /* a class which is used for doing some action after a card has been pressed */
    private class CardListener implements ActionListener 	{
        /**
         * <p><b>Postcondition:</b> doing some action after the cards have been pressed</p>
         *
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            cardLatch.countDown();
        }
    }
    /* a class which is used for doing some action after a Fold button has been pushed */
    private class FoldListener implements ActionListener 	{
        /**
         * <b>transformer(mutative)</b>:doing some action after Fold button has been pushed<br />
         * <p><b>Postcondition:</b> doing some action after Fold button has been pushed</p>
         *
         */
        @Override
        public void actionPerformed(ActionEvent e) 	{
            playersChoice=3;
            latch.countDown();
        }
    }

    private class Option1Listener implements ActionListener 	{
        /**
         * <b>transformer(mutative)</b>:doing some action after a pawn has been pushed-moved<br />
         * <p><b>Postcondition:</b> doing some action after a pawn has been pushed-moved</p>
         *
         */
        @Override
        public void actionPerformed(ActionEvent e) 	{
            playersChoice=1;
            latch.countDown();
        }
    }

    private class Option2Listener implements ActionListener 	{
        /**
         * <b>transformer(mutative)</b>:doing some action after a pawn has been pushed-moved<br />
         * <p><b>Postcondition:</b> doing some action after a pawn has been pushed-moved</p>
         *
         */
        @Override
        public void actionPerformed(ActionEvent e) 	{
            playersChoice=2;
            latch.countDown();
        }
    }
}
