package org.jsoup.nodes;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class p extends m {
    public p(String str) {
        this.f90289c = str;
    }

    public static boolean B(StringBuilder sb) {
        return sb.length() != 0 && sb.charAt(sb.length() - 1) == ' ';
    }

    @Override // org.jsoup.nodes.n
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public p h() {
        return (p) super.h();
    }

    @Override // org.jsoup.nodes.n
    public String p() {
        return "#text";
    }

    @Override // org.jsoup.nodes.n
    public void r(Appendable appendable, int i2, f fVar) throws IOException {
        boolean z = fVar.f90273e;
        if (z && this.b == 0) {
            n nVar = this.f90290a;
            if ((nVar instanceof i) && ((i) nVar).f90281c.f90325d && !org.jsoup.internal.b.d(y())) {
                n.n(appendable, i2, fVar);
            }
        }
        k.b(appendable, y(), fVar, false, z && !i.H(this.f90290a), z && (this.f90290a instanceof g));
    }

    @Override // org.jsoup.nodes.n
    public void s(Appendable appendable, int i2, f fVar) {
    }

    @Override // org.jsoup.nodes.n
    public final String toString() {
        return q();
    }
}
