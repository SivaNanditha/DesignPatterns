package com.design.flyweight;

import java.util.HashMap;
import java.util.Map;



public class CharacterFactory {
    private static Map<Character, ConcreteCharacter> map = new HashMap<>();

    public static ConcreteCharacter getCharacter(char c) {
        if (!map.containsKey(c)) {
            map.put(c, new ConcreteCharacter(c));
        }
        return map.get(c);
    }
}
