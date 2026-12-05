package androidx.compose.foundation;

import android.view.KeyEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.platform.r2;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g0 extends c {
    public androidx.compose.ui.input.pointer.q L;
    public androidx.compose.ui.input.indirect.b M;

    @Override // androidx.compose.ui.input.indirect.c
    public final void F0(androidx.compose.foundation.lazy.staggeredgrid.j jVar, PointerEventPass pointerEventPass) {
        k1();
        if (this.v && this.z == null) {
            w0 w0VarD = f2.d(this);
            a1(w0VarD);
            this.z = w0VarD;
        }
        if (pointerEventPass != PointerEventPass.Main) {
            if (pointerEventPass != PointerEventPass.Final || this.M == null) {
                return;
            }
            List listR = jVar.r();
            int size = listR.size();
            for (int i2 = 0; i2 < size; i2++) {
                androidx.compose.ui.input.indirect.b bVar = (androidx.compose.ui.input.indirect.b) ((ArrayList) listR).get(i2);
                if (bVar.e() && bVar != this.M) {
                    p1(true);
                    return;
                }
            }
            return;
        }
        if (this.M == null) {
            List listR2 = jVar.r();
            int size2 = listR2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                if (androidx.compose.foundation.gestures.d0.g((androidx.compose.ui.input.indirect.b) ((ArrayList) listR2).get(i3))) {
                    androidx.compose.ui.input.indirect.b bVar2 = (androidx.compose.ui.input.indirect.b) ((ArrayList) jVar.r()).get(0);
                    bVar2.a();
                    this.M = bVar2;
                    if (this.v) {
                        i1(bVar2);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        List listR3 = jVar.r();
        int size3 = listR3.size();
        for (int i4 = 0; i4 < size3; i4++) {
            androidx.compose.ui.input.indirect.b bVar3 = (androidx.compose.ui.input.indirect.b) ((ArrayList) listR3).get(i4);
            if (bVar3.e() || !bVar3.d() || bVar3.c()) {
                float f2 = ((r2) androidx.compose.ui.node.c0.a(this, androidx.compose.ui.platform.i1.t)).f();
                List listR4 = jVar.r();
                int size4 = listR4.size();
                for (int i5 = 0; i5 < size4; i5++) {
                    androidx.compose.ui.input.indirect.b bVar4 = (androidx.compose.ui.input.indirect.b) ((ArrayList) listR4).get(i5);
                    long jB = bVar4.b();
                    androidx.compose.ui.input.indirect.b bVar5 = this.M;
                    bVar5.getClass();
                    boolean z = Math.abs(androidx.compose.ui.geometry.b.c(androidx.compose.ui.geometry.b.f(jB, bVar5.b()))) > f2;
                    if (bVar4.e() || z) {
                        p1(true);
                        return;
                    }
                }
                return;
            }
        }
        ((androidx.compose.ui.input.indirect.b) ((ArrayList) jVar.r()).get(0)).a();
        if (this.v) {
            androidx.compose.ui.input.indirect.b bVar6 = this.M;
            bVar6.getClass();
            h1(bVar6.b(), true);
            this.w.invoke();
        }
        this.M = null;
    }

    @Override // androidx.compose.foundation.c, androidx.compose.ui.node.t1
    public final void k0() {
        super.k0();
        p1(false);
    }

    @Override // androidx.compose.foundation.c
    public final boolean m1(KeyEvent keyEvent) {
        return false;
    }

    @Override // androidx.compose.foundation.c
    public final void n1(KeyEvent keyEvent) {
        this.w.invoke();
    }

    public final void p1(boolean z) {
        if (z) {
            this.M = null;
        } else {
            this.L = null;
        }
        g1(z);
    }

    @Override // androidx.compose.ui.input.indirect.c
    public final void w0() {
        p1(true);
    }

    @Override // androidx.compose.foundation.c, androidx.compose.ui.node.t1
    public final void x(androidx.compose.ui.input.pointer.j jVar, PointerEventPass pointerEventPass, long j2) {
        super.x(jVar, pointerEventPass, j2);
        if (pointerEventPass != PointerEventPass.Main) {
            if (pointerEventPass != PointerEventPass.Final || this.L == null) {
                return;
            }
            List list = jVar.f7545a;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                androidx.compose.ui.input.pointer.q qVar = (androidx.compose.ui.input.pointer.q) list.get(i2);
                if (qVar.l() && qVar != this.L) {
                    p1(false);
                    return;
                }
            }
            return;
        }
        if (this.L == null) {
            if (androidx.compose.foundation.gestures.k1.f(jVar, true)) {
                androidx.compose.ui.input.pointer.q qVar2 = (androidx.compose.ui.input.pointer.q) jVar.f7545a.get(0);
                qVar2.a();
                this.L = qVar2;
                if (this.v) {
                    j1(qVar2);
                    return;
                }
                return;
            }
            return;
        }
        List list2 = jVar.f7545a;
        int size2 = list2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            if (!androidx.compose.ui.input.pointer.y.c((androidx.compose.ui.input.pointer.q) list2.get(i3))) {
                long jF1 = f1(j2);
                int size3 = list2.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    androidx.compose.ui.input.pointer.q qVar3 = (androidx.compose.ui.input.pointer.q) list2.get(i4);
                    if (qVar3.l() || androidx.compose.ui.input.pointer.y.f(qVar3, j2, jF1)) {
                        p1(false);
                        return;
                    }
                }
                return;
            }
        }
        ((androidx.compose.ui.input.pointer.q) list2.get(0)).a();
        if (this.v) {
            androidx.compose.ui.input.pointer.q qVar4 = this.L;
            qVar4.getClass();
            h1(qVar4.e(), false);
            this.w.invoke();
        }
        this.L = null;
    }
}
