package org.jsoup.nodes;

import java.io.IOException;
import org.jsoup.UncheckedIOException;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends p {
    @Override // org.jsoup.nodes.p
    /* JADX INFO: renamed from: A */
    public final p h() {
        return (c) super.h();
    }

    @Override // org.jsoup.nodes.p, org.jsoup.nodes.n
    /* JADX INFO: renamed from: clone */
    public final Object h() {
        return (c) super.h();
    }

    @Override // org.jsoup.nodes.p, org.jsoup.nodes.n
    public final n h() {
        return (c) super.h();
    }

    @Override // org.jsoup.nodes.p, org.jsoup.nodes.n
    public final String p() {
        return "#cdata";
    }

    @Override // org.jsoup.nodes.p, org.jsoup.nodes.n
    public final void r(Appendable appendable, int i2, f fVar) throws IOException {
        appendable.append("<![CDATA[").append(y());
    }

    @Override // org.jsoup.nodes.p, org.jsoup.nodes.n
    public final void s(Appendable appendable, int i2, f fVar) {
        try {
            appendable.append("]]>");
        } catch (IOException e2) {
            throw new UncheckedIOException(e2);
        }
    }
}
