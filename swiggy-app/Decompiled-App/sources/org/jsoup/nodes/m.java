package org.jsoup.nodes;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public abstract class m extends n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List f90288d = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f90289c;

    @Override // org.jsoup.nodes.n
    public final String a(String str) {
        z();
        return super.a(str);
    }

    @Override // org.jsoup.nodes.n
    public final String c(String str) {
        coil3.network.g.M(str);
        if (this.f90289c instanceof b) {
            return super.c(str);
        }
        return str.equals(p()) ? (String) this.f90289c : "";
    }

    @Override // org.jsoup.nodes.n
    public final void d(String str, String str2) {
        if (!(this.f90289c instanceof b) && str.equals("#doctype")) {
            this.f90289c = str2;
        } else {
            z();
            super.d(str, str2);
        }
    }

    @Override // org.jsoup.nodes.n
    public final b e() {
        z();
        return (b) this.f90289c;
    }

    @Override // org.jsoup.nodes.n
    public final String f() {
        n nVar = this.f90290a;
        return nVar != null ? nVar.f() : "";
    }

    @Override // org.jsoup.nodes.n
    public final int g() {
        return 0;
    }

    @Override // org.jsoup.nodes.n
    public final n i(n nVar) {
        m mVar = (m) super.i(nVar);
        Object obj = this.f90289c;
        if (obj instanceof b) {
            mVar.f90289c = ((b) obj).clone();
        }
        return mVar;
    }

    @Override // org.jsoup.nodes.n
    public final n j() {
        return this;
    }

    @Override // org.jsoup.nodes.n
    public final List k() {
        return f90288d;
    }

    @Override // org.jsoup.nodes.n
    public final boolean l(String str) {
        z();
        return super.l(str);
    }

    @Override // org.jsoup.nodes.n
    public final boolean m() {
        return this.f90289c instanceof b;
    }

    public final String y() {
        return c(p());
    }

    public final void z() {
        Object obj = this.f90289c;
        if (obj instanceof b) {
            return;
        }
        b bVar = new b();
        this.f90289c = bVar;
        if (obj != null) {
            bVar.k(p(), (String) obj);
        }
    }
}
