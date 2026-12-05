package androidx.compose.foundation;

import android.view.KeyEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.platform.r2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class k0 extends c {
    public final androidx.collection.e0 L;
    public final androidx.collection.e0 M;
    public androidx.compose.ui.input.pointer.q N;
    public kotlinx.coroutines.u1 O;
    public kotlinx.coroutines.u1 P;
    public boolean Q;
    public boolean R;
    public long S;
    public boolean T;
    public androidx.compose.ui.input.indirect.b U;
    public kotlinx.coroutines.u1 V;
    public kotlinx.coroutines.u1 W;
    public boolean X;
    public boolean Y;
    public long Z;
    public boolean c0;

    public k0(androidx.compose.foundation.interaction.l lVar, Function0 function0) {
        super(lVar, null, false, true, null, null, function0);
        int i2 = androidx.collection.s.f2194a;
        this.L = new androidx.collection.e0(6);
        this.M = new androidx.collection.e0(6);
        this.S = -1L;
        this.Z = -1L;
    }

    @Override // androidx.compose.ui.input.indirect.c
    public final void F0(androidx.compose.foundation.lazy.staggeredgrid.j jVar, PointerEventPass pointerEventPass) {
        ArrayList arrayList = (ArrayList) jVar.b;
        k1();
        if (this.v && this.z == null) {
            w0 w0VarD = f2.d(this);
            a1(w0VarD);
            this.z = w0VarD;
        }
        int i2 = 0;
        if (pointerEventPass != PointerEventPass.Main) {
            if (pointerEventPass != PointerEventPass.Final || this.U == null || this.Y) {
                return;
            }
            int size = arrayList.size();
            while (i2 < size) {
                androidx.compose.ui.input.indirect.b bVar = (androidx.compose.ui.input.indirect.b) arrayList.get(i2);
                if (bVar.f7463i && bVar != this.U) {
                    p1(true);
                    return;
                }
                i2++;
            }
            return;
        }
        if (this.U == null) {
            int size2 = arrayList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                if (androidx.compose.foundation.gestures.d0.g((androidx.compose.ui.input.indirect.b) arrayList.get(i3))) {
                    androidx.compose.ui.input.indirect.b bVar2 = (androidx.compose.ui.input.indirect.b) arrayList.get(0);
                    bVar2.f7463i = true;
                    this.U = bVar2;
                    if (this.v) {
                        kotlinx.coroutines.u1 u1Var = this.W;
                        if (u1Var != null && u1Var.a()) {
                            ((r2) androidx.compose.ui.node.c0.a(this, androidx.compose.ui.platform.i1.t)).getClass();
                            if (bVar2.b - this.Z < 40) {
                                this.c0 = true;
                                return;
                            }
                            this.X = true;
                            kotlinx.coroutines.u1 u1Var2 = this.W;
                            if (u1Var2 != null) {
                                u1Var2.e(null);
                            }
                            this.W = null;
                        }
                        this.Y = false;
                        i1(bVar2);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (this.Y) {
            int size3 = arrayList.size();
            for (int i4 = 0; i4 < size3; i4++) {
                androidx.compose.ui.input.indirect.b bVar3 = (androidx.compose.ui.input.indirect.b) arrayList.get(i4);
                if (!bVar3.f7462h || bVar3.f7458d) {
                    int size4 = arrayList.size();
                    while (i2 < size4) {
                        ((androidx.compose.ui.input.indirect.b) arrayList.get(i2)).f7463i = true;
                        i2++;
                    }
                    return;
                }
            }
            androidx.compose.ui.input.indirect.b bVar4 = (androidx.compose.ui.input.indirect.b) arrayList.get(0);
            bVar4.f7463i = true;
            long j2 = bVar4.b;
            androidx.compose.ui.input.indirect.b bVar5 = this.U;
            bVar5.getClass();
            q1(j2, bVar5);
            return;
        }
        int size5 = arrayList.size();
        for (int i5 = 0; i5 < size5; i5++) {
            androidx.compose.ui.input.indirect.b bVar6 = (androidx.compose.ui.input.indirect.b) arrayList.get(i5);
            if (bVar6.e() || !bVar6.d() || bVar6.c()) {
                float f2 = ((r2) androidx.compose.ui.node.c0.a(this, androidx.compose.ui.platform.i1.t)).f();
                int size6 = arrayList.size();
                for (int i6 = 0; i6 < size6; i6++) {
                    androidx.compose.ui.input.indirect.b bVar7 = (androidx.compose.ui.input.indirect.b) arrayList.get(i6);
                    long j3 = bVar7.f7457c;
                    androidx.compose.ui.input.indirect.b bVar8 = this.U;
                    bVar8.getClass();
                    boolean z = Math.abs(androidx.compose.ui.geometry.b.c(androidx.compose.ui.geometry.b.f(j3, bVar8.f7457c))) > f2;
                    if (bVar7.f7463i || z) {
                        p1(true);
                        return;
                    }
                }
                return;
            }
        }
        androidx.compose.ui.input.indirect.b bVar9 = (androidx.compose.ui.input.indirect.b) arrayList.get(0);
        bVar9.f7463i = true;
        long j4 = bVar9.b;
        androidx.compose.ui.input.indirect.b bVar10 = this.U;
        bVar10.getClass();
        q1(j4, bVar10);
    }

    @Override // androidx.compose.ui.p
    public final void U0() {
        s1();
    }

    @Override // androidx.compose.foundation.c
    public final void d1(androidx.compose.ui.semantics.b0 b0Var) {
    }

    @Override // androidx.compose.foundation.c, androidx.compose.ui.node.t1
    public final void k0() {
        super.k0();
        p1(false);
    }

    @Override // androidx.compose.foundation.c
    public final void l1() {
        s1();
    }

    @Override // androidx.compose.foundation.c
    public final boolean m1(KeyEvent keyEvent) {
        return false;
    }

    @Override // androidx.compose.foundation.c
    public final void n1(KeyEvent keyEvent) {
        long jM = in.swiggy.android.feature.fingerprint.e.M(keyEvent);
        androidx.collection.e0 e0Var = this.L;
        boolean z = false;
        if (e0Var.d(jM) != null) {
            kotlinx.coroutines.g1 g1Var = (kotlinx.coroutines.g1) e0Var.d(jM);
            if (g1Var != null) {
                if (g1Var.a()) {
                    g1Var.e(null);
                } else {
                    z = true;
                }
            }
            e0Var.f(jM);
        }
        if (z) {
            return;
        }
        this.w.invoke();
    }

    public final void p1(boolean z) {
        if (z) {
            this.U = null;
            kotlinx.coroutines.u1 u1Var = this.V;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.V = null;
            kotlinx.coroutines.u1 u1Var2 = this.W;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
            this.W = null;
            this.X = false;
            this.Y = false;
            this.Z = -1L;
            this.c0 = false;
        } else {
            this.N = null;
            kotlinx.coroutines.u1 u1Var3 = this.O;
            if (u1Var3 != null) {
                u1Var3.e(null);
            }
            this.O = null;
            kotlinx.coroutines.u1 u1Var4 = this.P;
            if (u1Var4 != null) {
                u1Var4.e(null);
            }
            this.P = null;
            this.Q = false;
            this.R = false;
            this.S = -1L;
            this.T = false;
        }
        g1(z);
    }

    public final void q1(long j2, androidx.compose.ui.input.indirect.b bVar) {
        if (this.v && !this.c0) {
            h1(bVar.f7457c, true);
            this.Z = j2;
            if (!this.Y && !this.X) {
                this.w.invoke();
            }
        }
        this.U = null;
        this.c0 = false;
        this.X = false;
        kotlinx.coroutines.u1 u1Var = this.V;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.V = null;
        this.Y = false;
    }

    public final void r1(long j2, androidx.compose.ui.input.pointer.q qVar) {
        if (this.v && !this.T) {
            h1(qVar.f7555c, false);
            this.S = j2;
            if (!this.R && !this.Q) {
                this.w.invoke();
            }
        }
        this.N = null;
        this.T = false;
        this.Q = false;
        kotlinx.coroutines.u1 u1Var = this.O;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.O = null;
        this.R = false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x009f A[LOOP:2: B:24:0x0071->B:35:0x009f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a2 A[EDGE_INSN: B:44:0x00a2->B:36:0x00a2 BREAK  A[LOOP:2: B:24:0x0071->B:35:0x009f], SYNTHETIC] */
    public final void s1() {
        char c2;
        long j2;
        long j3;
        androidx.collection.e0 e0Var = this.L;
        Object[] objArr = e0Var.f2119c;
        long[] jArr = e0Var.f2118a;
        int length = jArr.length - 2;
        char c3 = 7;
        if (length >= 0) {
            int i2 = 0;
            j2 = 128;
            while (true) {
                long j4 = jArr[i2];
                j3 = 255;
                if ((((~j4) << c3) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    int i4 = 0;
                    while (i4 < i3) {
                        if ((j4 & 255) < 128) {
                            ((kotlinx.coroutines.g1) objArr[(i2 << 3) + i4]).e(null);
                        }
                        j4 >>= 8;
                        i4++;
                        c3 = c3;
                    }
                    c2 = c3;
                    if (i3 != 8) {
                        break;
                    }
                } else {
                    c2 = c3;
                }
                if (i2 == length) {
                    break;
                }
                i2++;
                c3 = c2;
            }
        } else {
            c2 = 7;
            j2 = 128;
            j3 = 255;
        }
        e0Var.a();
        androidx.collection.e0 e0Var2 = this.M;
        Object[] objArr2 = e0Var2.f2119c;
        long[] jArr2 = e0Var2.f2118a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i5 = 0;
            while (true) {
                long j5 = jArr2[i5];
                if ((((~j5) << c2) & j5 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i5 != length2) {
                        break;
                        break;
                    }
                    i5++;
                } else {
                    int i6 = 8 - ((~(i5 - length2)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((j5 & j3) < j2) {
                            ((j0) objArr2[(i5 << 3) + i7]).getClass();
                            throw null;
                        }
                        j5 >>= 8;
                    }
                    if (i6 != 8) {
                        break;
                    } else if (i5 != length2) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
        }
        e0Var2.a();
    }

    @Override // androidx.compose.ui.input.indirect.c
    public final void w0() {
        p1(true);
    }

    @Override // androidx.compose.foundation.c, androidx.compose.ui.node.t1
    public final void x(androidx.compose.ui.input.pointer.j jVar, PointerEventPass pointerEventPass, long j2) {
        super.x(jVar, pointerEventPass, j2);
        if (pointerEventPass != PointerEventPass.Main) {
            if (pointerEventPass != PointerEventPass.Final || this.N == null || this.R) {
                return;
            }
            List list = jVar.f7545a;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                androidx.compose.ui.input.pointer.q qVar = (androidx.compose.ui.input.pointer.q) list.get(i2);
                if (qVar.l() && qVar != this.N) {
                    p1(false);
                    return;
                }
            }
            return;
        }
        if (this.N == null) {
            if (androidx.compose.foundation.gestures.k1.f(jVar, true)) {
                androidx.compose.ui.input.pointer.q qVar2 = (androidx.compose.ui.input.pointer.q) jVar.f7545a.get(0);
                qVar2.a();
                this.N = qVar2;
                if (this.v) {
                    kotlinx.coroutines.u1 u1Var = this.P;
                    if (u1Var != null && u1Var.a()) {
                        ((r2) androidx.compose.ui.node.c0.a(this, androidx.compose.ui.platform.i1.t)).getClass();
                        if (qVar2.b - this.S < 40) {
                            this.T = true;
                            return;
                        }
                        this.Q = true;
                        kotlinx.coroutines.u1 u1Var2 = this.P;
                        if (u1Var2 != null) {
                            u1Var2.e(null);
                        }
                        this.P = null;
                    }
                    this.R = false;
                    j1(qVar2);
                    return;
                }
                return;
            }
            return;
        }
        int i3 = jVar.f7546c;
        List list2 = jVar.f7545a;
        if (this.R) {
            int size2 = list2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                if (!androidx.compose.ui.input.pointer.y.d((androidx.compose.ui.input.pointer.q) list2.get(i4))) {
                    int size3 = list2.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        ((androidx.compose.ui.input.pointer.q) list2.get(i5)).a();
                    }
                    return;
                }
            }
            androidx.compose.ui.input.pointer.q qVar3 = (androidx.compose.ui.input.pointer.q) list2.get(0);
            qVar3.a();
            long j3 = qVar3.b;
            androidx.compose.ui.input.pointer.q qVar4 = this.N;
            qVar4.getClass();
            r1(j3, qVar4);
            return;
        }
        int size4 = list2.size();
        for (int i6 = 0; i6 < size4; i6++) {
            if (!androidx.compose.ui.input.pointer.y.c((androidx.compose.ui.input.pointer.q) list2.get(i6))) {
                long jF1 = f1(j2);
                int size5 = list2.size();
                for (int i7 = 0; i7 < size5; i7++) {
                    androidx.compose.ui.input.pointer.q qVar5 = (androidx.compose.ui.input.pointer.q) list2.get(i7);
                    if (qVar5.l() || androidx.compose.ui.input.pointer.y.f(qVar5, j2, jF1)) {
                        p1(false);
                        return;
                    }
                }
                return;
            }
        }
        androidx.compose.ui.input.pointer.q qVar6 = (androidx.compose.ui.input.pointer.q) list2.get(0);
        qVar6.a();
        long j4 = qVar6.b;
        androidx.compose.ui.input.pointer.q qVar7 = this.N;
        qVar7.getClass();
        r1(j4, qVar7);
    }
}
