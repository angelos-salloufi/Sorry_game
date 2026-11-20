package Model.table;

import Model.player.Player;
import Model.square.*;

import java.util.Objects;

/**
 * table describes the board and everything
 * related to the board
 */
public class Table {
    Square[] positions=new Square[74];

    /**
     * the public constructor sets up the table
     */
    public Table(Player p1,Player p2) {
        init_table(p1,p2);
    }

    /**
     * sets a square instance to an array of square(the table)
     * @param square
     * @param index
     */
    public void setSquares(Square square,int index){
        this.positions[index]=square;
    }

    /**
     * getter of square on table
     * @param index
     * @return
     */
    public Square getSquares(int index){
        return this.positions[index];
    }
    /**
     * <b>Transformer:</b> Initializes the 74 squares.
     * <b>Postcondition:</b> The squares have been initialized.
     */
    public void init_table(Player p1,Player p2) {
        positions[0]=new simpleSquare(0);
        positions[1]=new slideStartSquare(1);
        positions[2]=new slideInternalSquare(2);
        positions[3]=new slideInternalSquare(3);
        positions[4]=new slideEndSquare(4);
        for(int i=5;i<=8;i++){
            positions[i]=new simpleSquare(i);
        }
        positions[9]=new slideStartSquare(9);
        for(int i=10;i<=12;i++){
            positions[i]=new slideInternalSquare(i);
        }
        positions[13]=new slideEndSquare(13);
        positions[14]=new simpleSquare(14);
        positions[15]=new simpleSquare(15);
        positions[16]=new slideStartSquare(16);
        positions[17]=new slideInternalSquare(17);
        positions[18]=new slideInternalSquare(18);
        positions[19]=new slideEndSquare(19);
        for(int i=20;i<=23;i++){
            positions[i]=new simpleSquare(i);
        }
        positions[24]=new slideStartSquare(24);
        for(int i=25;i<=27;i++){
            positions[i]=new slideInternalSquare(i);
        }
        positions[28]=new slideEndSquare(28);
        positions[29]=new simpleSquare(29);
        positions[30]=new simpleSquare(30);
        positions[31]=new slideStartSquare(31);
        positions[32]=new slideInternalSquare(32);
        positions[33]=new slideInternalSquare(33);
        positions[34]=new slideEndSquare(34);
        for(int i=35;i<=38;i++){
            positions[i]=new simpleSquare(i);
        }
        positions[39]=new slideStartSquare(39);
        for(int i=40;i<=42;i++){
            positions[i]=new slideInternalSquare(i);
        }
        positions[43]=new slideEndSquare(43);
        positions[44]=new simpleSquare(44);
        positions[45]=new simpleSquare(45);
        positions[46]=new slideStartSquare(46);
        positions[47]=new slideInternalSquare(47);
        positions[48]=new slideInternalSquare(48);
        positions[49]=new slideEndSquare(49);
        for(int i=50;i<=53;i++){
            positions[i]=new simpleSquare(i);
        }
        positions[54]=new slideStartSquare(54);
        for(int i=55;i<=57;i++){
            positions[i]=new slideInternalSquare(i);
        }
        positions[58]=new slideEndSquare(58);
        positions[59]=new simpleSquare(59);
        for(int i=60;i<=64;i++){
            positions[i]=new safetyZoneSquare(i,p2);
        }
        positions[65]=new homeSquare(65);
        for(int i=66;i<=70;i++){
            positions[i]=new safetyZoneSquare(i,p1);
        }
        positions[71]=new homeSquare(71);
        positions[72]=new startSquare(72,p2.getPawn1(),p2.getPawn2());
        positions[73]=new startSquare(73,p1.getPawn1(),p1.getPawn2());
        String clr="red",clr2="yellow",tmpColour1="blue",tmpColour2="green";
        positions[1].setSquareColour(clr+" start slide");
        positions[2].setSquareColour(clr+" internal slide");
        positions[3].setSquareColour(clr+" internal slide");
        positions[4].setSquareColour(clr+" end slide");
        positions[9].setSquareColour(clr+" start slide");
        positions[10].setSquareColour(clr+" internal slide");
        positions[11].setSquareColour(clr+" internal slide");
        positions[12].setSquareColour(clr+" internal slide");
        positions[13].setSquareColour(clr+" end slide");
        positions[31].setSquareColour(clr2+" start slide");
        positions[32].setSquareColour(clr2+" internal slide");
        positions[33].setSquareColour(clr2+" internal slide");
        positions[34].setSquareColour(clr2+" end slide");
        positions[39].setSquareColour(clr2+" start slide");
        positions[40].setSquareColour(clr2+" internal slide");
        positions[41].setSquareColour(clr2+" internal slide");
        positions[42].setSquareColour(clr2+" internal slide");
        positions[43].setSquareColour(clr2+" end slide");
        String[] colourArray=new String[4];
        colourArray[0]="red";colourArray[1]="blue";colourArray[2]="yellow";colourArray[3]="green";
        for(int j=0;j<4;j++){
            if(clr.equals(colourArray[j]))colourArray[j]="";
        }
        for(int j=0;j<4;j++){
            if(clr2.equals(colourArray[j]))colourArray[j]="";
        }
        for(int j=0;j<4;j++){
            if(!colourArray[j].isEmpty()){
                tmpColour1=colourArray[j];
                colourArray[j]="";
            }
        }
        for(int j=0;j<4;j++){
            if(!colourArray[j].isEmpty()){
                tmpColour2=colourArray[j];
                colourArray[j]="";
            }
        }
        positions[16].setSquareColour(tmpColour1+" start slide");
        positions[17].setSquareColour(tmpColour1+" internal slide");
        positions[18].setSquareColour(tmpColour1+" internal slide");
        positions[19].setSquareColour(tmpColour1+" end slide");
        positions[24].setSquareColour(tmpColour1+" start slide");
        positions[25].setSquareColour(tmpColour1+" internal slide");
        positions[26].setSquareColour(tmpColour1+" internal slide");
        positions[27].setSquareColour(tmpColour1+" internal slide");
        positions[28].setSquareColour(tmpColour1+" end slide");
        positions[46].setSquareColour(tmpColour2+" start slide");
        positions[47].setSquareColour(tmpColour2+" internal slide");
        positions[48].setSquareColour(tmpColour2+" internal slide");
        positions[49].setSquareColour(tmpColour2+" end slide");
        positions[54].setSquareColour(tmpColour2+" start slide");
        positions[55].setSquareColour(tmpColour2+" internal slide");
        positions[56].setSquareColour(tmpColour2+" internal slide");
        positions[57].setSquareColour(tmpColour2+" internal slide");
        positions[58].setSquareColour(tmpColour2+" end slide");
    }
}
