package org.jsoup.parser;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f90302a;

    static {
        int[] iArr = new int[Token$TokenType.values().length];
        f90302a = iArr;
        try {
            iArr[Token$TokenType.Comment.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f90302a[Token$TokenType.Doctype.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f90302a[Token$TokenType.StartTag.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f90302a[Token$TokenType.EndTag.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f90302a[Token$TokenType.Character.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f90302a[Token$TokenType.EOF.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
