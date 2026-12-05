package androidx.constraintlayout.core.widgets.analyzer;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends s {
    public j(androidx.constraintlayout.core.widgets.j jVar) {
        super(jVar);
        jVar.f9175d.f();
        jVar.f9176e.f();
        this.f9147f = jVar.y0;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.e
    public final void a(e eVar) {
        g gVar = this.f9149h;
        if (gVar.f9119c && !gVar.f9126j) {
            gVar.d((int) ((((g) gVar.f9128l.get(0)).f9123g * ((androidx.constraintlayout.core.widgets.j) this.b).u0) + 0.5f));
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.s
    public final void d() {
        androidx.constraintlayout.core.widgets.e eVar = this.b;
        androidx.constraintlayout.core.widgets.j jVar = (androidx.constraintlayout.core.widgets.j) eVar;
        int i2 = jVar.v0;
        int i3 = jVar.w0;
        int i4 = jVar.y0;
        g gVar = this.f9149h;
        if (i4 == 1) {
            if (i2 != -1) {
                gVar.f9128l.add(eVar.V.f9175d.f9149h);
                this.b.V.f9175d.f9149h.f9127k.add(gVar);
                gVar.f9122f = i2;
            } else if (i3 != -1) {
                gVar.f9128l.add(eVar.V.f9175d.f9150i);
                this.b.V.f9175d.f9150i.f9127k.add(gVar);
                gVar.f9122f = -i3;
            } else {
                gVar.b = true;
                gVar.f9128l.add(eVar.V.f9175d.f9150i);
                this.b.V.f9175d.f9150i.f9127k.add(gVar);
            }
            m(this.b.f9175d.f9149h);
            m(this.b.f9175d.f9150i);
            return;
        }
        if (i2 != -1) {
            gVar.f9128l.add(eVar.V.f9176e.f9149h);
            this.b.V.f9176e.f9149h.f9127k.add(gVar);
            gVar.f9122f = i2;
        } else if (i3 != -1) {
            gVar.f9128l.add(eVar.V.f9176e.f9150i);
            this.b.V.f9176e.f9150i.f9127k.add(gVar);
            gVar.f9122f = -i3;
        } else {
            gVar.b = true;
            gVar.f9128l.add(eVar.V.f9176e.f9150i);
            this.b.V.f9176e.f9150i.f9127k.add(gVar);
        }
        m(this.b.f9176e.f9149h);
        m(this.b.f9176e.f9150i);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.s
    public final void e() {
        androidx.constraintlayout.core.widgets.e eVar = this.b;
        int i2 = ((androidx.constraintlayout.core.widgets.j) eVar).y0;
        g gVar = this.f9149h;
        if (i2 == 1) {
            eVar.a0 = gVar.f9123g;
        } else {
            eVar.b0 = gVar.f9123g;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.s
    public final void f() {
        this.f9149h.c();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.s
    public final boolean k() {
        return false;
    }

    public final void m(g gVar) {
        g gVar2 = this.f9149h;
        gVar2.f9127k.add(gVar);
        gVar.f9128l.add(gVar2);
    }
}
