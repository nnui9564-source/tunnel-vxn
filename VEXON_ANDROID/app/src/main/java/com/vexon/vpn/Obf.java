package com.vexon.vpn;

/**
 * Tiny runtime string de-obfuscator: a literal "a"+"b" is folded back into one constant string by javac,
 * so it would still show up whole in a "strings apk.apk" scan. XOR-ing each character against a running
 * key at RUNTIME (not compile time) means no single matching string exists in the compiled classes.dex.
 * This is a deterrent against a casual scan, not real secrecy — anyone reading the decompiled bytecode
 * (jadx, etc.) can still compute the same value in seconds.
 */
final class Obf {
    static String s(int[] codes, int key) {
        char[] c = new char[codes.length];
        int k = key;
        for (int i = 0; i < codes.length; i++) { c[i] = (char) (codes[i] ^ k); k = (k * 31 + i) & 0xFF; }
        return new String(c);
    }
    private Obf() {}
}
