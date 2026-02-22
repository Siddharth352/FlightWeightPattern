package org.example;

import org.example.factory.DocumentCharacterFactory;
import org.example.flyweightobject.IDocumentCharacter;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
//        System.out.printf("Hello and welcome!");
//
//        for (int i = 1; i <= 5; i++) {
//            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
//            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
//            System.out.println("i = " + i);
//        }

        DocumentCharacterFactory df = new DocumentCharacterFactory();
        IDocumentCharacter documentCharacter = df.getDocumentCharacter("a", 12, "ds", "12");
        df.getDocumentCharacter("a", 12, "ds", "12");
        df.getDocumentCharacter("a", 34, "ds", "12");
        df.getDocumentCharacter("4", 12, "ds", "12");
        df.getDocumentCharacter("a", 18, "ds", "12");
        df.getDocumentCharacter("b", 12, "ds", "12");
        df.getDocumentCharacter("a", 12, "ds", "12");
        df.getDocumentCharacter("D", 14, "ds", "12");
        df.getDocumentCharacter("a", 12, "ds", "12");
        df.getDocumentCharacter("e", 90, "ds", "12");
        
        
    }
}