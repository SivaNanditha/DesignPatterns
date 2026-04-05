package com.design.flyweight;

public class Main {
    public static void main(String[] args) {
        Glyph c1 = CharacterFactory.getCharacter('A');
        Glyph c2 = CharacterFactory.getCharacter('A');
        Glyph c3 = CharacterFactory.getCharacter('B');

        c1.display(1);
        c2.display(2);
        c3.display(3);
        System.out.println(c1);

        System.out.println(c1 == c2); // true (same object reused)
        System.out.println(c1 == c3); // false
    }
}