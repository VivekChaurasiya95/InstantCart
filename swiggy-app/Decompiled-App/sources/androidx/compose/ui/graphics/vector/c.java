package androidx.compose.ui.graphics.vector;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b0 {
    public float[] b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.compose.ui.graphics.l f7265h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function1 f7266i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f7269l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f7270m;
    public float n;
    public float q;
    public float r;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f7260c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7261d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f7262e = androidx.compose.ui.graphics.a0.f7015k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f7263f = i0.f7348a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7264g = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function1 f7267j = new Function1<b0, Unit>() { // from class: androidx.compose.ui.graphics.vector.GroupComponent$wrappedListener$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            b0 b0Var = (b0) obj;
            c cVar = this.b;
            cVar.g(b0Var);
            Function1 function1 = cVar.f7266i;
            if (function1 != null) {
                function1.invoke(b0Var);
            }
            return Unit.f87273a;
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f7268k = "";
    public float o = 1.0f;
    public float p = 1.0f;
    public boolean s = true;

    @Override // androidx.compose.ui.graphics.vector.b0
    public final void a(androidx.compose.ui.graphics.drawscope.d dVar) {
        if (this.s) {
            float[] fArrA = this.b;
            if (fArrA == null) {
                fArrA = androidx.compose.ui.graphics.n0.a();
                this.b = fArrA;
            } else {
                androidx.compose.ui.graphics.n0.d(fArrA);
            }
            androidx.compose.ui.graphics.n0.f(fArrA, this.q + this.f7270m, this.r + this.n);
            float f2 = this.f7269l;
            if (fArrA.length >= 16) {
                double d2 = ((double) f2) * 0.017453292519943295d;
                float fSin = (float) Math.sin(d2);
                float fCos = (float) Math.cos(d2);
                float f3 = fArrA[0];
                float f4 = fArrA[4];
                float f5 = (fSin * f4) + (fCos * f3);
                float f6 = -fSin;
                float f7 = (f4 * fCos) + (f3 * f6);
                float f8 = fArrA[1];
                float f9 = fArrA[5];
                float f10 = (fSin * f9) + (fCos * f8);
                float f11 = (f9 * fCos) + (f8 * f6);
                float f12 = fArrA[2];
                float f13 = fArrA[6];
                float f14 = (fSin * f13) + (fCos * f12);
                float f15 = (f13 * fCos) + (f12 * f6);
                float f16 = fArrA[3];
                float f17 = fArrA[7];
                float f18 = (fSin * f17) + (fCos * f16);
                fArrA[0] = f5;
                fArrA[1] = f10;
                fArrA[2] = f14;
                fArrA[3] = f18;
                fArrA[4] = f7;
                fArrA[5] = f11;
                fArrA[6] = f15;
                fArrA[7] = (fCos * f17) + (f6 * f16);
            }
            float f19 = this.o;
            float f20 = this.p;
            if (fArrA.length >= 16) {
                fArrA[0] = fArrA[0] * f19;
                fArrA[1] = fArrA[1] * f19;
                fArrA[2] = fArrA[2] * f19;
                fArrA[3] = fArrA[3] * f19;
                fArrA[4] = fArrA[4] * f20;
                fArrA[5] = fArrA[5] * f20;
                fArrA[6] = fArrA[6] * f20;
                fArrA[7] = fArrA[7] * f20;
                fArrA[8] = fArrA[8] * 1.0f;
                fArrA[9] = fArrA[9] * 1.0f;
                fArrA[10] = fArrA[10] * 1.0f;
                fArrA[11] = fArrA[11] * 1.0f;
            }
            androidx.compose.ui.graphics.n0.f(fArrA, -this.f7270m, -this.n);
            this.s = false;
        }
        if (this.f7264g) {
            if (!this.f7263f.isEmpty()) {
                androidx.compose.ui.graphics.l lVarA = this.f7265h;
                if (lVarA == null) {
                    lVarA = androidx.compose.ui.graphics.p.a();
                    this.f7265h = lVarA;
                }
                m0.h(this.f7263f, lVarA);
            }
            this.f7264g = false;
        }
        androidx.work.impl.model.z zVarX0 = dVar.x0();
        long jY = zVarX0.y();
        zVarX0.k().save();
        try {
            androidx.work.impl.model.z zVar = (androidx.work.impl.model.z) ((androidx.appcompat.app.v) zVarX0.b).b;
            float[] fArr = this.b;
            if (fArr != null) {
                zVar.k().l(fArr);
            }
            androidx.compose.ui.graphics.l lVar = this.f7265h;
            if (!this.f7263f.isEmpty() && lVar != null) {
                zVar.k().b(lVar);
            }
            ArrayList arrayList = this.f7260c;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((b0) arrayList.get(i2)).a(dVar);
            }
        } finally {
            defpackage.w.C(zVarX0, jY);
        }
    }

    @Override // androidx.compose.ui.graphics.vector.b0
    public final Function1 b() {
        return this.f7266i;
    }

    @Override // androidx.compose.ui.graphics.vector.b0
    public final void d(Function1 function1) {
        this.f7266i = function1;
    }

    public final void e(int i2, b0 b0Var) {
        ArrayList arrayList = this.f7260c;
        if (i2 < arrayList.size()) {
            arrayList.set(i2, b0Var);
        } else {
            arrayList.add(b0Var);
        }
        g(b0Var);
        b0Var.d(this.f7267j);
        c();
    }

    public final void f(long j2) {
        if (this.f7261d && j2 != 16) {
            long j3 = this.f7262e;
            if (j3 == 16) {
                this.f7262e = j2;
                return;
            }
            EmptyList emptyList = i0.f7348a;
            if (androidx.compose.ui.graphics.a0.i(j3) == androidx.compose.ui.graphics.a0.i(j2) && androidx.compose.ui.graphics.a0.h(j3) == androidx.compose.ui.graphics.a0.h(j2) && androidx.compose.ui.graphics.a0.f(j3) == androidx.compose.ui.graphics.a0.f(j2)) {
                return;
            }
            this.f7261d = false;
            this.f7262e = androidx.compose.ui.graphics.a0.f7015k;
        }
    }

    public final void g(b0 b0Var) {
        if (!(b0Var instanceof g)) {
            if (b0Var instanceof c) {
                c cVar = (c) b0Var;
                if (cVar.f7261d && this.f7261d) {
                    f(cVar.f7262e);
                    return;
                } else {
                    this.f7261d = false;
                    this.f7262e = androidx.compose.ui.graphics.a0.f7015k;
                    return;
                }
            }
            return;
        }
        g gVar = (g) b0Var;
        androidx.compose.ui.graphics.w wVar = gVar.b;
        if (this.f7261d && wVar != null) {
            if (wVar instanceof androidx.compose.ui.graphics.b1) {
                f(((androidx.compose.ui.graphics.b1) wVar).f7023a);
            } else {
                this.f7261d = false;
                this.f7262e = androidx.compose.ui.graphics.a0.f7015k;
            }
        }
        androidx.compose.ui.graphics.w wVar2 = gVar.f7323g;
        if (this.f7261d && wVar2 != null) {
            if (wVar2 instanceof androidx.compose.ui.graphics.b1) {
                f(((androidx.compose.ui.graphics.b1) wVar2).f7023a);
            } else {
                this.f7261d = false;
                this.f7262e = androidx.compose.ui.graphics.a0.f7015k;
            }
        }
    }

    public final void h(int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            ArrayList arrayList = this.f7260c;
            if (i2 < arrayList.size()) {
                ((b0) arrayList.get(i2)).d(null);
                arrayList.remove(i2);
            }
        }
        c();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.f7268k);
        ArrayList arrayList = this.f7260c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            b0 b0Var = (b0) arrayList.get(i2);
            sb.append("\t");
            sb.append(b0Var.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
