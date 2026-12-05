package org.jsoup.nodes;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends m {
    public final boolean A(String str) {
        return !org.jsoup.internal.b.d(c(str));
    }

    @Override // org.jsoup.nodes.n
    public final String p() {
        return "#doctype";
    }

    @Override // org.jsoup.nodes.n
    public final void r(Appendable appendable, int i2, f fVar) throws IOException {
        if (fVar.f90275g != Document$OutputSettings$Syntax.html || A("publicId") || A("systemId")) {
            appendable.append("<!DOCTYPE");
        } else {
            appendable.append("<!doctype");
        }
        if (A("name")) {
            appendable.append(" ").append(c("name"));
        }
        if (A("pubSysKey")) {
            appendable.append(" ").append(c("pubSysKey"));
        }
        if (A("publicId")) {
            appendable.append(" \"").append(c("publicId")).append('\"');
        }
        if (A("systemId")) {
            appendable.append(" \"").append(c("systemId")).append('\"');
        }
        appendable.append('>');
    }

    @Override // org.jsoup.nodes.n
    public final void s(Appendable appendable, int i2, f fVar) {
    }
}
