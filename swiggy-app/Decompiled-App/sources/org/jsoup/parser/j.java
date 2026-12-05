package org.jsoup.parser;

/* JADX INFO: loaded from: classes8.dex */
public final class j extends p {
    public final StringBuilder b = new StringBuilder();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f90331c;

    public j() {
        this.f90344a = Token$TokenType.Comment;
    }

    @Override // org.jsoup.parser.p
    public final p f() {
        p.g(this.b);
        this.f90331c = null;
        return this;
    }

    public final void h(char c2) {
        String str = this.f90331c;
        StringBuilder sb = this.b;
        if (str != null) {
            sb.append(str);
            this.f90331c = null;
        }
        sb.append(c2);
    }

    public final void i(String str) {
        String str2 = this.f90331c;
        StringBuilder sb = this.b;
        if (str2 != null) {
            sb.append(str2);
            this.f90331c = null;
        }
        if (sb.length() == 0) {
            this.f90331c = str;
        } else {
            sb.append(str);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("<!--");
        String string = this.f90331c;
        if (string == null) {
            string = this.b.toString();
        }
        return androidx.camera.camera2.internal.l.v(sb, string, "-->");
    }
}
