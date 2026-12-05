package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends s {
    public k(androidx.constraintlayout.core.widgets.e eVar) {
        super(eVar);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.e
    public final void a(e eVar) {
        androidx.constraintlayout.core.widgets.a aVar = (androidx.constraintlayout.core.widgets.a) this.b;
        int i2 = aVar.w0;
        g gVar = this.f9149h;
        Iterator it = gVar.f9128l.iterator();
        int i3 = 0;
        int i4 = -1;
        while (it.hasNext()) {
            int i5 = ((g) it.next()).f9123g;
            if (i4 == -1 || i5 < i4) {
                i4 = i5;
            }
            if (i3 < i5) {
                i3 = i5;
            }
        }
        if (i2 == 0 || i2 == 2) {
            gVar.d(i4 + aVar.y0);
        } else {
            gVar.d(i3 + aVar.y0);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.s
    public final void d() {
        androidx.constraintlayout.core.widgets.e eVar = this.b;
        if (eVar instanceof androidx.constraintlayout.core.widgets.a) {
            g gVar = this.f9149h;
            gVar.b = true;
            ArrayList arrayList = gVar.f9128l;
            androidx.constraintlayout.core.widgets.a aVar = (androidx.constraintlayout.core.widgets.a) eVar;
            int i2 = aVar.w0;
            boolean z = aVar.x0;
            int i3 = 0;
            if (i2 == 0) {
                gVar.f9121e = DependencyNode$Type.LEFT;
                while (i3 < aVar.v0) {
                    androidx.constraintlayout.core.widgets.e eVar2 = aVar.u0[i3];
                    if (z || eVar2.i0 != 8) {
                        g gVar2 = eVar2.f9175d.f9149h;
                        gVar2.f9127k.add(gVar);
                        arrayList.add(gVar2);
                    }
                    i3++;
                }
                m(this.b.f9175d.f9149h);
                m(this.b.f9175d.f9150i);
                return;
            }
            if (i2 == 1) {
                gVar.f9121e = DependencyNode$Type.RIGHT;
                while (i3 < aVar.v0) {
                    androidx.constraintlayout.core.widgets.e eVar3 = aVar.u0[i3];
                    if (z || eVar3.i0 != 8) {
                        g gVar3 = eVar3.f9175d.f9150i;
                        gVar3.f9127k.add(gVar);
                        arrayList.add(gVar3);
                    }
                    i3++;
                }
                m(this.b.f9175d.f9149h);
                m(this.b.f9175d.f9150i);
                return;
            }
            if (i2 == 2) {
                gVar.f9121e = DependencyNode$Type.TOP;
                while (i3 < aVar.v0) {
                    androidx.constraintlayout.core.widgets.e eVar4 = aVar.u0[i3];
                    if (z || eVar4.i0 != 8) {
                        g gVar4 = eVar4.f9176e.f9149h;
                        gVar4.f9127k.add(gVar);
                        arrayList.add(gVar4);
                    }
                    i3++;
                }
                m(this.b.f9176e.f9149h);
                m(this.b.f9176e.f9150i);
                return;
            }
            if (i2 != 3) {
                return;
            }
            gVar.f9121e = DependencyNode$Type.BOTTOM;
            while (i3 < aVar.v0) {
                androidx.constraintlayout.core.widgets.e eVar5 = aVar.u0[i3];
                if (z || eVar5.i0 != 8) {
                    g gVar5 = eVar5.f9176e.f9150i;
                    gVar5.f9127k.add(gVar);
                    arrayList.add(gVar5);
                }
                i3++;
            }
            m(this.b.f9176e.f9149h);
            m(this.b.f9176e.f9150i);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.s
    public final void e() {
        androidx.constraintlayout.core.widgets.e eVar = this.b;
        if (eVar instanceof androidx.constraintlayout.core.widgets.a) {
            int i2 = ((androidx.constraintlayout.core.widgets.a) eVar).w0;
            g gVar = this.f9149h;
            if (i2 == 0 || i2 == 1) {
                eVar.a0 = gVar.f9123g;
            } else {
                eVar.b0 = gVar.f9123g;
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.s
    public final void f() {
        this.f9144c = null;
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
