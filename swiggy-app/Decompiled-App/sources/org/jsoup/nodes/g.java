package org.jsoup.nodes;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f90276i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public org.jsoup.parser.f f90277j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Document$QuirksMode f90278k;

    public g(String str) {
        super(org.jsoup.parser.g.valueOf("#root", org.jsoup.parser.e.f90315c), str, null);
        f fVar = new f();
        fVar.f90270a = Entities$EscapeMode.base;
        fVar.f90271c = new ThreadLocal();
        fVar.f90273e = true;
        fVar.f90274f = 1;
        fVar.f90275g = Document$OutputSettings$Syntax.html;
        fVar.b = Charset.forName("UTF8");
        this.f90276i = fVar;
        this.f90278k = Document$QuirksMode.noQuirks;
    }

    @Override // org.jsoup.nodes.i
    /* JADX INFO: renamed from: C */
    public final i clone() {
        g gVar = (g) super.clone();
        gVar.f90276i = this.f90276i.clone();
        return gVar;
    }

    @Override // org.jsoup.nodes.i, org.jsoup.nodes.n
    /* JADX INFO: renamed from: clone */
    public final Object h() {
        g gVar = (g) super.clone();
        gVar.f90276i = this.f90276i.clone();
        return gVar;
    }

    @Override // org.jsoup.nodes.i, org.jsoup.nodes.n
    public final n h() {
        g gVar = (g) super.clone();
        gVar.f90276i = this.f90276i.clone();
        return gVar;
    }

    @Override // org.jsoup.nodes.i, org.jsoup.nodes.n
    public final String p() {
        return "#document";
    }

    @Override // org.jsoup.nodes.n
    public final String q() {
        g gVar;
        StringBuilder sbA = org.jsoup.internal.b.a();
        int size = this.f90283e.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            n nVar = (n) this.f90283e.get(i2);
            n nVarX = nVar.x();
            gVar = nVarX instanceof g ? (g) nVarX : null;
            if (gVar == null) {
                gVar = new g("");
            }
            f fVar = gVar.f90276i;
            com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
            bVar.f23455a = sbA;
            bVar.b = fVar;
            CharsetEncoder charsetEncoderNewEncoder = fVar.b.newEncoder();
            fVar.f90271c.set(charsetEncoderNewEncoder);
            fVar.f90272d = Entities$CoreCharset.byName(charsetEncoderNewEncoder.charset().name());
            coil3.svg.internal.a.Y(bVar, nVar);
            i2++;
        }
        String strG = org.jsoup.internal.b.g(sbA);
        n nVarX2 = x();
        gVar = nVarX2 instanceof g ? (g) nVarX2 : null;
        return (gVar != null ? gVar.f90276i : new g("").f90276i).f90273e ? strG.trim() : strG;
    }
}
