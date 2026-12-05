package androidx.transition;

import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class b0 extends v {
    public int E;
    public v[] H;
    public ArrayList C = new ArrayList();
    public boolean D = true;
    public boolean F = false;
    public int G = 0;

    @Override // androidx.transition.v
    public final void A() {
        ArrayList arrayList;
        if (this.C.isEmpty()) {
            H();
            m();
            return;
        }
        a0 a0Var = new a0();
        a0Var.b = this;
        Iterator it = this.C.iterator();
        while (it.hasNext()) {
            ((v) it.next()).a(a0Var);
        }
        this.E = this.C.size();
        if (this.D) {
            Iterator it2 = this.C.iterator();
            while (it2.hasNext()) {
                ((v) it2.next()).A();
            }
            return;
        }
        int i2 = 1;
        while (true) {
            int size = this.C.size();
            arrayList = this.C;
            if (i2 >= size) {
                break;
            }
            ((v) arrayList.get(i2 - 1)).a(new a0((v) this.C.get(i2)));
            i2++;
        }
        v vVar = (v) arrayList.get(0);
        if (vVar != null) {
            vVar.A();
        }
    }

    @Override // androidx.transition.v
    public final void B(long j2) {
        ArrayList arrayList;
        this.f12134c = j2;
        if (j2 < 0 || (arrayList = this.C) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((v) this.C.get(i2)).B(j2);
        }
    }

    @Override // androidx.transition.v
    public final void C(h hVar) {
        this.w = hVar;
        this.G |= 8;
        int size = this.C.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((v) this.C.get(i2)).C(hVar);
        }
    }

    @Override // androidx.transition.v
    public final void D(TimeInterpolator timeInterpolator) {
        this.G |= 1;
        ArrayList arrayList = this.C;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((v) this.C.get(i2)).D(timeInterpolator);
            }
        }
        this.f12135d = timeInterpolator;
    }

    @Override // androidx.transition.v
    public final void E(n nVar) {
        super.E(nVar);
        this.G |= 4;
        if (this.C != null) {
            for (int i2 = 0; i2 < this.C.size(); i2++) {
                ((v) this.C.get(i2)).E(nVar);
            }
        }
    }

    @Override // androidx.transition.v
    public final void F(n nVar) {
        this.v = nVar;
        this.G |= 2;
        int size = this.C.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((v) this.C.get(i2)).F(nVar);
        }
    }

    @Override // androidx.transition.v
    public final void G(long j2) {
        this.b = j2;
    }

    @Override // androidx.transition.v
    public final String I(String str) {
        String strI = super.I(str);
        for (int i2 = 0; i2 < this.C.size(); i2++) {
            StringBuilder sbZ = androidx.camera.camera2.internal.l.z(strI, "\n");
            sbZ.append(((v) this.C.get(i2)).I(str.concat("  ")));
            strI = sbZ.toString();
        }
        return strI;
    }

    public final void J(v vVar) {
        this.C.add(vVar);
        vVar.f12140i = this;
        long j2 = this.f12134c;
        if (j2 >= 0) {
            vVar.B(j2);
        }
        if ((this.G & 1) != 0) {
            vVar.D(this.f12135d);
        }
        if ((this.G & 2) != 0) {
            vVar.F(this.v);
        }
        if ((this.G & 4) != 0) {
            vVar.E(this.x);
        }
        if ((this.G & 8) != 0) {
            vVar.C(this.w);
        }
    }

    @Override // androidx.transition.v
    public final void b(View view) {
        for (int i2 = 0; i2 < this.C.size(); i2++) {
            ((v) this.C.get(i2)).b(view);
        }
        this.f12137f.add(view);
    }

    @Override // androidx.transition.v
    public final void cancel() {
        super.cancel();
        v[] vVarArr = this.H;
        this.H = null;
        if (vVarArr == null) {
            vVarArr = new v[this.C.size()];
        }
        v[] vVarArr2 = (v[]) this.C.toArray(vVarArr);
        int size = this.C.size();
        for (int i2 = 0; i2 < size; i2++) {
            vVarArr2[i2].cancel();
        }
        Arrays.fill(vVarArr2, (Object) null);
        this.H = vVarArr2;
    }

    @Override // androidx.transition.v
    public final void d(d0 d0Var) {
        View view = d0Var.b;
        if (t(view)) {
            for (v vVar : this.C) {
                if (vVar.t(view)) {
                    vVar.d(d0Var);
                    d0Var.f12086c.add(vVar);
                }
            }
        }
    }

    @Override // androidx.transition.v
    public final void f(d0 d0Var) {
        super.f(d0Var);
        int size = this.C.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((v) this.C.get(i2)).f(d0Var);
        }
    }

    @Override // androidx.transition.v
    public final void g(d0 d0Var) {
        View view = d0Var.b;
        if (t(view)) {
            for (v vVar : this.C) {
                if (vVar.t(view)) {
                    vVar.g(d0Var);
                    d0Var.f12086c.add(vVar);
                }
            }
        }
    }

    @Override // androidx.transition.v
    /* JADX INFO: renamed from: j */
    public final v clone() {
        b0 b0Var = (b0) super.clone();
        b0Var.C = new ArrayList();
        int size = this.C.size();
        for (int i2 = 0; i2 < size; i2++) {
            v vVarClone = ((v) this.C.get(i2)).clone();
            b0Var.C.add(vVarClone);
            vVarClone.f12140i = b0Var;
        }
        return b0Var;
    }

    @Override // androidx.transition.v
    public final void l(ViewGroup viewGroup, androidx.appcompat.view.f fVar, androidx.appcompat.view.f fVar2, ArrayList arrayList, ArrayList arrayList2) {
        long j2 = this.b;
        int size = this.C.size();
        for (int i2 = 0; i2 < size; i2++) {
            v vVar = (v) this.C.get(i2);
            if (j2 > 0 && (this.D || i2 == 0)) {
                long j3 = vVar.b;
                if (j3 > 0) {
                    vVar.G(j3 + j2);
                } else {
                    vVar.G(j2);
                }
            }
            vVar.l(viewGroup, fVar, fVar2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.v
    public final void w(View view) {
        super.w(view);
        int size = this.C.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((v) this.C.get(i2)).w(view);
        }
    }

    @Override // androidx.transition.v
    public final v x(t tVar) {
        super.x(tVar);
        return this;
    }

    @Override // androidx.transition.v
    public final void y(View view) {
        for (int i2 = 0; i2 < this.C.size(); i2++) {
            ((v) this.C.get(i2)).y(view);
        }
        this.f12137f.remove(view);
    }

    @Override // androidx.transition.v
    public final void z(View view) {
        super.z(view);
        v[] vVarArr = this.H;
        this.H = null;
        if (vVarArr == null) {
            vVarArr = new v[this.C.size()];
        }
        v[] vVarArr2 = (v[]) this.C.toArray(vVarArr);
        int size = this.C.size();
        for (int i2 = 0; i2 < size; i2++) {
            vVarArr2[i2].z(view);
        }
        Arrays.fill(vVarArr2, (Object) null);
        this.H = vVarArr2;
    }
}
