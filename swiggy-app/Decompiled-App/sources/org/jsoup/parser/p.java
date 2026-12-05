package org.jsoup.parser;

/* JADX INFO: loaded from: classes8.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Token$TokenType f90344a;

    public static void g(StringBuilder sb) {
        if (sb != null) {
            sb.delete(0, sb.length());
        }
    }

    public final boolean a() {
        return this.f90344a == Token$TokenType.Comment;
    }

    public final boolean b() {
        return this.f90344a == Token$TokenType.Doctype;
    }

    public final boolean c() {
        return this.f90344a == Token$TokenType.EOF;
    }

    public final boolean d() {
        return this.f90344a == Token$TokenType.EndTag;
    }

    public final boolean e() {
        return this.f90344a == Token$TokenType.StartTag;
    }

    public abstract p f();
}
