package org.example.flyweightobject;

public class Character implements IDocumentCharacter{
    String character;
    int fontSize;
    String fontFamily;
    String fontStyle;

    public Character(String c, int fs, String fm, String fstyle) {
        this.character = c;
        this.fontFamily = fm;
        this.fontSize = fs;
        this.fontStyle = fstyle;
    }

    @Override
    public void printCharacter(int x, int y) {
        System.out.println("SIDLOG:: printing character = " + character + " at loc x = " + x + " and y = " + y);
    }
}
