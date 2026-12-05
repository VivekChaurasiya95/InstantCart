package org.jsoup.parser;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends o {
    public n() {
        this.f90344a = Token$TokenType.StartTag;
    }

    @Override // org.jsoup.parser.o, org.jsoup.parser.p
    public final /* bridge */ /* synthetic */ p f() {
        f();
        return this;
    }

    @Override // org.jsoup.parser.o
    /* JADX INFO: renamed from: p */
    public final o f() {
        super.f();
        this.f90343j = null;
        return this;
    }

    public final String toString() {
        org.jsoup.nodes.b bVar = this.f90343j;
        if (bVar != null) {
            int i2 = 0;
            for (int i3 = 0; i3 < bVar.f90268a; i3++) {
                if (!org.jsoup.nodes.b.j(bVar.b[i3])) {
                    i2++;
                }
            }
            if (i2 > 0) {
                return "<" + m() + " " + this.f90343j.toString() + ">";
            }
        }
        return "<" + m() + ">";
    }
}
