package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class g implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f9120d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9123g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s f9118a = null;
    public boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9119c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public DependencyNode$Type f9121e = DependencyNode$Type.UNKNOWN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9124h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public h f9125i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f9126j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f9127k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f9128l = new ArrayList();

    public g(s sVar) {
        this.f9120d = sVar;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.e
    public final void a(e eVar) {
        ArrayList<g> arrayList = this.f9128l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((g) it.next()).f9126j) {
                return;
            }
        }
        this.f9119c = true;
        s sVar = this.f9118a;
        if (sVar != null) {
            sVar.a(this);
        }
        if (this.b) {
            this.f9120d.a(this);
            return;
        }
        g gVar = null;
        int i2 = 0;
        for (g gVar2 : arrayList) {
            if (!(gVar2 instanceof h)) {
                i2++;
                gVar = gVar2;
            }
        }
        if (gVar != null && i2 == 1 && gVar.f9126j) {
            h hVar = this.f9125i;
            if (hVar != null) {
                if (!hVar.f9126j) {
                    return;
                } else {
                    this.f9122f = this.f9124h * hVar.f9123g;
                }
            }
            d(gVar.f9123g + this.f9122f);
        }
        s sVar2 = this.f9118a;
        if (sVar2 != null) {
            sVar2.a(this);
        }
    }

    public final void b(s sVar) {
        this.f9127k.add(sVar);
        if (this.f9126j) {
            sVar.a(sVar);
        }
    }

    public final void c() {
        this.f9128l.clear();
        this.f9127k.clear();
        this.f9126j = false;
        this.f9123g = 0;
        this.f9119c = false;
        this.b = false;
    }

    public void d(int i2) {
        if (this.f9126j) {
            return;
        }
        this.f9126j = true;
        this.f9123g = i2;
        for (e eVar : this.f9127k) {
            eVar.a(eVar);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f9120d.b.k0);
        sb.append(":");
        sb.append(this.f9121e);
        sb.append("(");
        sb.append(this.f9126j ? Integer.valueOf(this.f9123g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f9128l.size());
        sb.append(":d=");
        sb.append(this.f9127k.size());
        sb.append(">");
        return sb.toString();
    }
}
