package memory.match.game;

public class GameBoard extends javax.swing.JFrame {
    
    
    private int gameLevel;
    private int rows, cols;
    private javax.swing.JButton[] cardButtons;
    private String[] cardValues;
    private javax.swing.JButton firstCard = null;
    private javax.swing.JButton secondCard = null;
    private boolean isChecking = false;
    private javax.swing.Timer roundTimer;
    private int timeLeft = 180;
    private int cardWidth;
    private int cardHeight;

    public GameBoard(int level) {
        initComponents();
        this.setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
        this.gameLevel = level;
        lblLevelTitle.setText("LEVEL " + level);
        
        if (level == 1 || level == 2) {
            rows = 2; cols = 2; 
        } else if (level == 3 || level == 4) {
            rows = 2; cols = 3; 
        } else if (level == 5 || level == 6) {
            rows = 2; cols = 4; 
        } else if (level == 7 || level == 8) {
            rows = 3; cols = 4; 
        } else if (level == 9 || level == 10) {
            rows = 4; cols = 4; 
        } else {
            rows = 4; cols = 8;
        }
        
        setupCards();
        startRoundTimer();
        
        if (HomePage.isDarkMode){
            jPanel1.setBackground(new java.awt.Color(15, 23, 42));
            cardPanel.setBackground(new java.awt.Color(15, 23, 42));
            
            lblLevelTitle.setForeground (java.awt.Color.WHITE);
            lblTimer.setForeground(java.awt.Color.WHITE);
            
            btnBack.setBackground(new java.awt.Color(30, 41, 59));
            btnBack.setForeground(java.awt.Color.WHITE);
            
            btnRestart.setBackground(new java.awt.Color(30, 41, 59));
            btnRestart.setForeground(java.awt.Color.WHITE);
        } else {
            jPanel1.setBackground(new java.awt.Color(153, 204, 255));
            cardPanel.setBackground(new java.awt.Color(153, 204, 255));
            
            lblLevelTitle.setForeground(new java.awt.Color(0, 0, 51));
            lblTimer.setForeground(new java.awt.Color(0, 0, 51));
            
            btnBack.setBackground(new java.awt.Color(153, 204, 255));
            btnBack.setForeground(new java.awt.Color(0, 0, 51));
            
            btnRestart.setBackground(new java.awt.Color(153, 204, 255));
            btnRestart.setForeground(new java.awt.Color(0, 0, 51));
        }
    }
    
private void startRoundTimer (){
    timeLeft = 180;
    roundTimer = new javax.swing.Timer(1000, new java.awt.event.ActionListener() {
        @Override
        public void actionPerformed(java.awt.event.ActionEvent e) {
            timeLeft--;
            int mins = timeLeft / 60;
            int secs = timeLeft % 60;
            
            if (lblTimer != null){
                lblTimer.setText(String.format("TIME: %d:%02d", mins, secs));
            }
            if (timeLeft <= 0){
                roundTimer.stop();
                
                Object[] options = {"Play Again", "Home"};
                int choice = javax.swing.JOptionPane.showOptionDialog(
                        null,
                        "TIME'S UP! GAME OVER",
                        "GAME OVER",
                        javax.swing.JOptionPane.YES_NO_OPTION,
                        javax.swing.JOptionPane.INFORMATION_MESSAGE,
                        null,
                        options,
                        options[0]
                );
                
                if (choice == javax.swing.JOptionPane.YES_OPTION) {
                    firstCard = null;
                    secondCard = null;
                    isChecking = false;
                    timeLeft = 180;
                    lblTimer.setText("TIME: 3:00");
                    cardPanel.removeAll();
                    setupCards();
                    cardPanel.revalidate();
                    cardPanel.repaint();
                    roundTimer.start();
                } else {
                    new HomePage().setVisible(true);
                    dispose();
                }
            }
        }
    });
    roundTimer.start();
}
private void setupCards() {
        int gridRows = rows;
        int gridCols = cols;
        int totalCards = gridRows * gridCols;

        if (totalCards % 2 != 0) {
            gridCols++;
            totalCards = gridRows * gridCols;
        }

        cardButtons = new javax.swing.JButton[totalCards];
        cardValues = new String[totalCards];

        int pairsCount = totalCards / 2;
        java.util.ArrayList<Integer> allPhotoNumbers = new java.util.ArrayList<>();
        for (int i = 1; i <= 40; i++) {
            allPhotoNumbers.add(i);
        }
        
        java.util.Collections.shuffle(allPhotoNumbers);
        
        for (int i = 0; i < pairsCount; i++) {
            String imageName = "mc (" + allPhotoNumbers.get(i) + ").jpg";
            cardValues[i * 2] = imageName;
            cardValues[i * 2 + 1] = imageName;
        }
        
        java.util.List<String> cardList = java.util.Arrays.asList(cardValues);
        java.util.Collections.shuffle(cardList);
        cardValues = cardList.toArray(new String[0]);
        
        javax.swing.JPanel gridWrapper = new javax.swing.JPanel();

        cardWidth = 120;
        cardHeight = 160;
        int gapX = 30;
        int gapY = 20;

        if (gridRows >= 4 || gridCols >= 8) {
            cardWidth = 65;
            cardHeight = 90;
            gapX = 10;
            gapY = 6;
        } else if (gridCols >= 6) {
            cardWidth = 95;
            cardHeight = 125;
            gapX = 20;
            gapY = 12;
        } else if (gridCols >= 4) {
            cardWidth = 110;
            cardHeight = 145;
            gapX = 25;
            gapY = 15;
        }

        gridWrapper.setLayout(new java.awt.GridLayout(gridRows, gridCols, gapX, gapY));
        gridWrapper.setOpaque(false);

        javax.swing.ImageIcon rawBack = new javax.swing.ImageIcon(getClass().getResource("/memory/match/game/images/back.jpg"));
        java.awt.Image scaledImg = rawBack.getImage().getScaledInstance(cardWidth, cardHeight, java.awt.Image.SCALE_SMOOTH);
        javax.swing.ImageIcon cardBackIcon = new javax.swing.ImageIcon(scaledImg);

        for (int i = 0; i < totalCards; i++) {
            final int index = i;
            cardButtons[i] = new javax.swing.JButton("");
            cardButtons[i].setName(String.valueOf(i));
            cardButtons[i].setFont(new java.awt.Font("Cooper Black", java.awt.Font.BOLD, 24));
            cardButtons[i].setBackground(new java.awt.Color(226, 191, 131));
            cardButtons[i].setFocusPainted(false);
            cardButtons[i].setIcon(cardBackIcon);
            cardButtons[i].setForeground(new java.awt.Color(226, 191, 131));

            cardButtons[i].setPreferredSize(new java.awt.Dimension(cardWidth, cardHeight));
            cardButtons[i].setMinimumSize(new java.awt.Dimension(cardWidth, cardHeight));
            cardButtons[i].setMaximumSize(new java.awt.Dimension(cardWidth, cardHeight));
            cardButtons[i].addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent evt) {
                    cardClicked(index);
                }
            });
            gridWrapper.add(cardButtons[i]);
        }

        cardPanel.removeAll();
        cardPanel.setLayout(new java.awt.GridBagLayout());
        cardPanel.add(gridWrapper, new java.awt.GridBagConstraints());

        cardPanel.setOpaque(false);
        cardPanel.revalidate();
        cardPanel.repaint();
    }
    private void cardClicked(int index) {
        if (isChecking || cardButtons[index] == firstCard || cardButtons[index] == secondCard) {
            return;
        }
        
        if (cardButtons[index].getIcon() == null){
            return;
        }
        
        String frontImageName = cardValues[index];
        javax.swing.ImageIcon rawFront = new javax.swing.ImageIcon(getClass().getResource("images/" + frontImageName));
        java.awt.Image scaledFrontImg = rawFront.getImage().getScaledInstance(cardWidth, cardHeight, java.awt.Image.SCALE_SMOOTH);
        javax.swing.ImageIcon cardFrontIcon = new javax.swing.ImageIcon(scaledFrontImg);
        
        cardButtons[index].setIcon(cardFrontIcon);
        cardButtons[index].setText("");
        
        if (firstCard == null){
            firstCard = cardButtons[index];
        } else {
            secondCard = cardButtons[index];
            isChecking = true;
            
            if (cardValues [Integer.parseInt(firstCard.getName())].equals(cardValues[Integer.parseInt(secondCard.getName())])){
                javax.swing.Timer timer = new javax.swing.Timer(500, e -> {
                    firstCard.setEnabled(false);
                    secondCard.setEnabled(false);
                    firstCard = null;
                    secondCard = null;
                    isChecking = false;
                    checkWinCondition();
                });
                timer.setRepeats(false);
                timer.start();
            } else {
                javax.swing.Timer timer = new javax.swing.Timer(500, e -> {
                   javax.swing.ImageIcon rawBack = new javax.swing.ImageIcon(getClass().getResource("images/back.JPG"));
                   java.awt.Image scaledBackImg = rawBack.getImage().getScaledInstance(cardWidth, cardHeight, java.awt.Image.SCALE_SMOOTH);
                   javax.swing.ImageIcon cardBackIcon = new javax.swing.ImageIcon(scaledBackImg);
                   
                   firstCard.setIcon(cardBackIcon);
                   secondCard.setIcon(cardBackIcon);
                   
                   firstCard = null;
                   secondCard = null;
                   isChecking = false;
                });
                timer.setRepeats(false);
                timer.start();
            }
        }    
    }

    private void checkWinCondition() {
        boolean allMatched = true;
        for (javax.swing.JButton btn : cardButtons) {
            if (btn.isEnabled()) {
                allMatched = false;
                break;
            }
        }
        
        if (allMatched) {
            roundTimer.stop();
            javax.swing.JOptionPane.showMessageDialog(this, "WIN LEVEL " + gameLevel + "!");
            
            if (gameLevel == memory.match.game.HomePage.unlockedLevel){
                memory.match.game.HomePage.unlockedLevel++;
            }
            
            new GameBoard(gameLevel + 1).setVisible(true);
            dispose();
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblLevelTitle = new javax.swing.JLabel();
        btnBack = new javax.swing.JButton();
        cardPanel = new javax.swing.JPanel();
        lblTimer = new javax.swing.JLabel();
        btnRestart = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new java.awt.GridBagLayout());

        jPanel1.setBackground(new java.awt.Color(153, 204, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblLevelTitle.setFont(new java.awt.Font("Cooper Black", 0, 48)); // NOI18N
        lblLevelTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblLevelTitle.setText("LEVEL 1");
        jPanel1.add(lblLevelTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 60, 238, 64));

        btnBack.setBackground(new java.awt.Color(153, 204, 255));
        btnBack.setFont(new java.awt.Font("Cooper Black", 1, 18)); // NOI18N
        btnBack.setText("HOME");
        btnBack.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnBack.addActionListener(this::btnBackActionPerformed);
        jPanel1.add(btnBack, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 70, 100, 64));

        cardPanel.setBackground(new java.awt.Color(153, 204, 255));
        cardPanel.setLayout(new java.awt.GridLayout(1, 0));
        jPanel1.add(cardPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 230, 1070, 470));

        lblTimer.setBackground(new java.awt.Color(102, 204, 255));
        lblTimer.setFont(new java.awt.Font("Cooper Black", 1, 24)); // NOI18N
        lblTimer.setText("Time:");
        jPanel1.add(lblTimer, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 130, 200, 70));

        btnRestart.setBackground(new java.awt.Color(153, 204, 255));
        btnRestart.setFont(new java.awt.Font("Cooper Black", 1, 18)); // NOI18N
        btnRestart.setText("RESTART");
        btnRestart.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnRestart.addActionListener(this::btnRestartActionPerformed);
        jPanel1.add(btnRestart, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 60, 130, 70));

        getContentPane().add(jPanel1, new java.awt.GridBagConstraints());

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        memory.match.game.HomePage.isDarkMode = false;
        new HomePage().setVisible(true);
        
        dispose();
    }//GEN-LAST:event_btnBackActionPerformed

    private void btnRestartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRestartActionPerformed
        firstCard = null;
        secondCard = null;
        isChecking = false;
        
        if (roundTimer != null) {
            roundTimer.stop();
    }
        timeLeft = 180;
        lblTimer.setText("TIME: 3:00");
        
        cardPanel.removeAll();
        
        if (this.gameLevel == HomePage.unlockedLevel) {
            this.gameLevel = HomePage.unlockedLevel;
        }
        
        setupCards();
        
        cardPanel.revalidate();
        cardPanel.repaint();
        
        if (roundTimer != null) {
            roundTimer.start();
        }
    }//GEN-LAST:event_btnRestartActionPerformed

    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new GameBoard(1).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnRestart;
    private javax.swing.JPanel cardPanel;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblLevelTitle;
    private javax.swing.JLabel lblTimer;
    // End of variables declaration//GEN-END:variables
}
