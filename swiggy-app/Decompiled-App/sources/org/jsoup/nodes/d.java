package org.jsoup.nodes;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends m {
    @Override // org.jsoup.nodes.n
    /* JADX INFO: renamed from: clone */
    public final Object h() {
        return (d) super.h();
    }

    @Override // org.jsoup.nodes.n
    public final n h() {
        return (d) super.h();
    }

    @Override // org.jsoup.nodes.n
    public final String p() {
        return "#comment";
    }

    @Override // org.jsoup.nodes.n
    public final void r(Appendable appendable, int i2, f fVar) throws IOException {
        if (fVar.f90273e && this.b == 0) {
            n nVar = this.f90290a;
            if ((nVar instanceof i) && ((i) nVar).f90281c.f90325d) {
                n.n(appendable, i2, fVar);
            }
        }
        appendable.append("<!--").append(y()).append("-->");
    }

    @Override // org.jsoup.nodes.n
    public final void s(Appendable appendable, int i2, f fVar) {
    }

    @Override // org.jsoup.nodes.n
    public final String toString() {
        return q();
    }
}
