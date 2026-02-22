package org.example.factory;

import org.example.flyweightobject.Character;
import org.example.flyweightobject.IDocumentCharacter;

import java.util.HashMap;

public class DocumentCharacterFactory {
    public HashMap<String, IDocumentCharacter> documentCharacterHashMap = new HashMap<>();

    public IDocumentCharacter getDocumentCharacter(String s, int fs, String fm, String fstyle) {
        if (documentCharacterHashMap.containsKey(s)) {
            return documentCharacterHashMap.get(s);
        }
        else {
            IDocumentCharacter docChar = new Character(s, fs, fm, fstyle);
            documentCharacterHashMap.put(s, docChar);
            return docChar;
        }
    }
}
