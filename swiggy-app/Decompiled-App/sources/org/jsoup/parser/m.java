package org.jsoup.parser;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends o {
    public m() {
        this.f90344a = Token$TokenType.EndTag;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("</");
        String str = this.b;
        if (str == null) {
            str = "(unset)";
        }
        return androidx.camera.camera2.internal.l.v(sb, str, ">");
    }
}
