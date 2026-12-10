import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.util.ArrayList;
import java.util.Collections;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.*;

//this program was written by Leo

public class cardgamewithgraphics {

    public static void cardWindow (Cardplayer activePlayer, Deck activeDeck){

        JFrame playerWindow = new JFrame(activePlayer.name);
        playerWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        playerWindow.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();


        JTextArea cardSlot1 = new JTextArea();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 0.5;
        c.weightx = 0;
        c.gridx = 0;
        c.gridy = 0;
        cardSlot1.setText(activePlayer.hand.get(0).toString().trim());
        playerWindow.add(cardSlot1, c);

        JTextArea cardSlot2 = new JTextArea();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 0.5;
        c.gridx = 1;
        c.gridy = 0;
        cardSlot2.setText(activePlayer.hand.get(1).toString().trim());
        playerWindow.add(cardSlot2, c);

        JTextArea cardSlot3 = new JTextArea();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 0.5;
        c.gridx = 2;
        c.gridy = 0;
        cardSlot3.setText(activePlayer.hand.get(2).toString().trim());
        playerWindow.add(cardSlot3, c);
        
        JTextArea cardSlot4 = new JTextArea();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 0.5;
        c.gridx = 3;
        c.gridy = 0;
        cardSlot4.setText(activePlayer.hand.get(3).toString().trim());
        playerWindow.add(cardSlot4, c);
        
        JTextArea cardSlot5 = new JTextArea();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 0.5;
        c.gridx = 4;
        c.gridy = 0;
        cardSlot5.setText(activePlayer.hand.get(4).toString().trim());
        playerWindow.add(cardSlot5, c);

        JCheckBox selectCard1 = new JCheckBox();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 0.5;
        c.gridx = 0;
        c.gridy = 1;
        playerWindow.add(selectCard1, c);

        JCheckBox selectCard2 = new JCheckBox();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 0.5;
        c.gridx = 1;
        c.gridy = 1;
        playerWindow.add(selectCard2, c);

        JCheckBox selectCard3 = new JCheckBox();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 0.5;
        c.gridx = 2;
        c.gridy = 1;
        playerWindow.add(selectCard3, c);

        JCheckBox selectCard4 = new JCheckBox();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 0.5;
        c.gridx = 3;
        c.gridy = 1;
        playerWindow.add(selectCard4, c);
        
        JCheckBox selectCard5 = new JCheckBox();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 0.5;
        c.gridx = 4;
        c.gridy = 1;
        playerWindow.add(selectCard5, c);
        
        JButton buttonDiscard = new JButton("discard");
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weighty = 0.2;
        c.gridx = 4;
        c.gridy = 2;
        playerWindow.add(buttonDiscard, c);

        JButton buttonContinue = new JButton("continue without discard");
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weighty = 0;
        c.gridx = 4;
        c.gridy = 3;
        playerWindow.add(buttonContinue, c);
        
        playerWindow.pack();
        playerWindow.setSize(600,200);
        playerWindow.setLocationRelativeTo(null);
        playerWindow.setVisible(true);

            ActionListener continueWithOutDiscard = new ActionListener() {
                @Override 
                    public void actionPerformed(ActionEvent e){
                        //this closes the window
                    playerWindow.dispose();

                    }
            };
        buttonContinue.addActionListener(continueWithOutDiscard);

            ActionListener continueWithDiscard = new ActionListener() {
                @Override 
                    public void actionPerformed(ActionEvent e){
                       
                       
                        if (selectCard1.isSelected() == true){
                            activePlayer.replacecard(0, activeDeck.draw());

                        }
                        if (selectCard2.isSelected() == true){
                            activePlayer.replacecard(1, activeDeck.draw());

                        }
                        if (selectCard3.isSelected() == true){
                            activePlayer.replacecard(2, activeDeck.draw());

                        }
                        if (selectCard4.isSelected() == true){
                            activePlayer.replacecard(3, activeDeck.draw());

                        }
                        if (selectCard5.isSelected() == true){
                            activePlayer.replacecard(4, activeDeck.draw());

                        }
                        
                                              
                        //this closes the window
                    playerWindow.dispose();

                    }
            };
        buttonDiscard.addActionListener(continueWithDiscard);


    }

public static void main(String[] args) {
    // this sets up all of the variables
    int tempNumber;
    int temperNumber;
    String tempString;
    Card tempCard;
    Cardplayer tempPlayer;
    Deck deck;
    String input;
    String playerName;
    int numberOfPlayers = 0;
    //this sets up the arraylist with all of the players in it
    ArrayList<Cardplayer> playerList = new ArrayList<Cardplayer>();

    while (numberOfPlayers == 0){
    try {
    tempString = (String) JOptionPane.showInputDialog(null, "How many players?", "player count", JOptionPane.PLAIN_MESSAGE, null, null, null);
    numberOfPlayers = Integer.parseInt(tempString.trim());
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null,"Input a number", "Try again", JOptionPane.ERROR_MESSAGE);        
    }
    }

    for (int i = 0; i < numberOfPlayers; i++) {
       tempString = (String) JOptionPane.showInputDialog(null,"Player"+(i+1)+"'s name", "Names of players", JOptionPane.PLAIN_MESSAGE, null, null, null);
        playerList.add(new Cardplayer(tempString));
    }

    //this makes the deck and players and shuffles the deck
       deck = new Deck();
       deck.shuffle();
    //this draws the cards for each player
       for(int x=0; x<5; x++){
        for (int i = 0; i < numberOfPlayers; i++) {
            playerList.get(i).addcard(deck.draw());
        }
       }


    //this prints each players hand and what score they got
    for (int i = 0; i < numberOfPlayers; i++) {
        
        cardWindow(playerList.get(i), deck);

        //this compares the score of every player's hand to each other and tells who won
    } 

    JFrame resultsWindow = new JFrame();
    resultsWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    resultsWindow.setLayout(new GridBagLayout());
    GridBagConstraints c = new GridBagConstraints();

    for (int i = 0; i < numberOfPlayers; i++) {

        JTextArea playerNameOnResults = new JTextArea(playerList.get(i).name);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.ipadx = 0;
        c.ipady = 0;
        c.weightx = 0;
        c.weighty = 0;
        c.gridx = 0;
        c.gridy = (i*3);
        resultsWindow.add(playerNameOnResults, c);
        
        JTextArea playerCard1OnResults = new JTextArea(playerList.get(i).hand.get(0).toString().trim());
        c.ipady = 10;
        c.weightx = 0.5;
        c.gridx = 1;
        c.gridy = (i*3)+1;
        resultsWindow.add(playerCard1OnResults, c);
        
        JTextArea playerCard2OnResults = new JTextArea(playerList.get(i).hand.get(1).toString().trim());
        c.gridx = 2;
        c.gridy = (i*3)+1;
        resultsWindow.add(playerCard2OnResults, c);
        
        JTextArea playerCard3OnResults = new JTextArea(playerList.get(i).hand.get(2).toString().trim());
        c.gridx = 3;
        c.gridy = (i*3)+1;
        resultsWindow.add(playerCard3OnResults, c);
        
        JTextArea playerCard4OnResults = new JTextArea(playerList.get(i).hand.get(3).toString().trim());
        c.gridx = 4;
        c.gridy = (i*3)+1;
        resultsWindow.add(playerCard4OnResults, c);
        
        JTextArea playerCard5OnResults = new JTextArea(playerList.get(i).hand.get(4).toString().trim());
        c.gridx = 5;
        c.gridy = (i*3)+1;
        resultsWindow.add(playerCard5OnResults, c);
        
        JTextArea playerScoreOnResults = new JTextArea("Score: "+ playerList.get(i).scorePoker());
        c.ipady = 10;
        c.gridx = 0;
        c.gridy = (i*3)+2;
        resultsWindow.add(playerScoreOnResults, c);
        }

    Collections.sort(playerList);
    JTextArea bestPlayerScoreOnResults = new JTextArea(playerList.get(0).name+" Wins!"+" With a score of "+playerList.get(0).handValue);
    c.ipady = 20;
    c.gridx = 0;
    c.gridy = (numberOfPlayers*3)+1;
    resultsWindow.add(bestPlayerScoreOnResults, c);

    resultsWindow.pack();
    resultsWindow.setLocationRelativeTo(null);
    resultsWindow.setVisible(true);
    }
}