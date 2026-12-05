package androidx.constraintlayout.core.widgets;

import androidx.appcompat.widget.a1;
import androidx.constraintlayout.core.widgets.analyzer.p;
import androidx.work.impl.model.z;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public float A;
    public int B;
    public float C;
    public int[] D;
    public float E;
    public boolean F;
    public boolean G;
    public int H;
    public int I;
    public final c J;
    public final c K;
    public final c L;
    public final c M;
    public final c N;
    public final c O;
    public final c P;
    public final c Q;
    public final c[] R;
    public final ArrayList S;
    public final boolean[] T;
    public ConstraintWidget$DimensionBehaviour[] U;
    public e V;
    public int W;
    public int X;
    public float Y;
    public int Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9173a;
    public int a0;
    public androidx.constraintlayout.core.widgets.analyzer.d b;
    public int b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.constraintlayout.core.widgets.analyzer.d f9174c;
    public int c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.constraintlayout.core.widgets.analyzer.m f9175d;
    public int d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p f9176e;
    public int e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f9177f;
    public float f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9178g;
    public float g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9179h;
    public Object h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9180i;
    public int i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.constraintlayout.core.state.e f9181j;
    public boolean j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f9182k;
    public String k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f9183l;
    public int l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f9184m;
    public int m0;
    public boolean n;
    public final float[] n0;
    public boolean o;
    public final e[] o0;
    public int p;
    public final e[] p0;
    public int q;
    public e q0;
    public int r;
    public e r0;
    public int s;
    public int s0;
    public int t;
    public int t0;
    public final int[] u;
    public int v;
    public int w;
    public float x;
    public int y;
    public int z;

    public e() {
        this.f9173a = false;
        this.f9175d = null;
        this.f9176e = null;
        this.f9177f = new boolean[]{true, true};
        this.f9178g = true;
        this.f9179h = -1;
        this.f9180i = -1;
        this.f9181j = new androidx.constraintlayout.core.state.e(this);
        this.f9183l = false;
        this.f9184m = false;
        this.n = false;
        this.o = false;
        this.p = -1;
        this.q = -1;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = new int[2];
        this.v = 0;
        this.w = 0;
        this.x = 1.0f;
        this.y = 0;
        this.z = 0;
        this.A = 1.0f;
        this.B = -1;
        this.C = 1.0f;
        this.D = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.E = Float.NaN;
        this.F = false;
        this.G = false;
        this.H = 0;
        this.I = 0;
        c cVar = new c(this, ConstraintAnchor$Type.LEFT);
        this.J = cVar;
        c cVar2 = new c(this, ConstraintAnchor$Type.TOP);
        this.K = cVar2;
        c cVar3 = new c(this, ConstraintAnchor$Type.RIGHT);
        this.L = cVar3;
        c cVar4 = new c(this, ConstraintAnchor$Type.BOTTOM);
        this.M = cVar4;
        c cVar5 = new c(this, ConstraintAnchor$Type.BASELINE);
        this.N = cVar5;
        this.O = new c(this, ConstraintAnchor$Type.CENTER_X);
        this.P = new c(this, ConstraintAnchor$Type.CENTER_Y);
        c cVar6 = new c(this, ConstraintAnchor$Type.CENTER);
        this.Q = cVar6;
        this.R = new c[]{cVar, cVar3, cVar2, cVar4, cVar5, cVar6};
        this.S = new ArrayList();
        this.T = new boolean[2];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.FIXED;
        this.U = new ConstraintWidget$DimensionBehaviour[]{constraintWidget$DimensionBehaviour, constraintWidget$DimensionBehaviour};
        this.V = null;
        this.W = 0;
        this.X = 0;
        this.Y = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.Z = -1;
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.f0 = 0.5f;
        this.g0 = 0.5f;
        this.i0 = 0;
        this.j0 = false;
        this.k0 = null;
        this.l0 = 0;
        this.m0 = 0;
        this.n0 = new float[]{-1.0f, -1.0f};
        this.o0 = new e[]{null, null};
        this.p0 = new e[]{null, null};
        this.q0 = null;
        this.r0 = null;
        this.s0 = -1;
        this.t0 = -1;
        a();
    }

    public static void I(StringBuilder sb, String str, float f2, float f3) {
        if (f2 == f3) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(f2);
        sb.append(",\n");
    }

    public static void J(StringBuilder sb, String str, int i2, int i3) {
        if (i2 == i3) {
            return;
        }
        androidx.compose.ui.unit.a.y(sb, str, " :   ", i2, ",\n");
    }

    public static void q(StringBuilder sb, String str, int i2, int i3, int i4, int i5, int i6, float f2, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour) {
        sb.append(str);
        sb.append(" :  {\n");
        String string = constraintWidget$DimensionBehaviour.toString();
        if (!ConstraintWidget$DimensionBehaviour.FIXED.toString().equals(string)) {
            androidx.compose.ui.unit.a.z(sb, "      behavior", " :   ", string, ",\n");
        }
        J(sb, "      size", i2, 0);
        J(sb, "      min", i3, 0);
        J(sb, "      max", i4, Integer.MAX_VALUE);
        J(sb, "      matchMin", i5, 0);
        J(sb, "      matchDef", i6, 0);
        I(sb, "      matchPercent", f2, 1.0f);
        sb.append("    },\n");
    }

    public static void r(StringBuilder sb, String str, c cVar) {
        if (cVar.f9168f == null) {
            return;
        }
        a1.B(sb, "    ", str, " : [ '");
        sb.append(cVar.f9168f);
        sb.append("'");
        if (cVar.f9170h != Integer.MIN_VALUE || cVar.f9169g != 0) {
            sb.append(",");
            sb.append(cVar.f9169g);
            if (cVar.f9170h != Integer.MIN_VALUE) {
                sb.append(",");
                sb.append(cVar.f9170h);
                sb.append(",");
            }
        }
        sb.append(" ] ,\n");
    }

    public final boolean A() {
        c cVar = this.K;
        c cVar2 = cVar.f9168f;
        if (cVar2 != null && cVar2.f9168f == cVar) {
            return true;
        }
        c cVar3 = this.M;
        c cVar4 = cVar3.f9168f;
        return cVar4 != null && cVar4.f9168f == cVar3;
    }

    public final boolean B() {
        return this.f9178g && this.i0 != 8;
    }

    public boolean C() {
        if (this.f9183l) {
            return true;
        }
        return this.J.f9165c && this.L.f9165c;
    }

    public boolean D() {
        if (this.f9184m) {
            return true;
        }
        return this.K.f9165c && this.M.f9165c;
    }

    public void E() {
        this.J.j();
        this.K.j();
        this.L.j();
        this.M.j();
        this.N.j();
        this.O.j();
        this.P.j();
        this.Q.j();
        this.V = null;
        this.E = Float.NaN;
        this.W = 0;
        this.X = 0;
        this.Y = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.Z = -1;
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.d0 = 0;
        this.e0 = 0;
        this.f0 = 0.5f;
        this.g0 = 0.5f;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = this.U;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.FIXED;
        constraintWidget$DimensionBehaviourArr[0] = constraintWidget$DimensionBehaviour;
        constraintWidget$DimensionBehaviourArr[1] = constraintWidget$DimensionBehaviour;
        this.h0 = null;
        this.i0 = 0;
        this.l0 = 0;
        this.m0 = 0;
        float[] fArr = this.n0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.p = -1;
        this.q = -1;
        int[] iArr = this.D;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.s = 0;
        this.t = 0;
        this.x = 1.0f;
        this.A = 1.0f;
        this.w = Integer.MAX_VALUE;
        this.z = Integer.MAX_VALUE;
        this.v = 0;
        this.y = 0;
        this.B = -1;
        this.C = 1.0f;
        boolean[] zArr = this.f9177f;
        zArr[0] = true;
        zArr[1] = true;
        this.G = false;
        boolean[] zArr2 = this.T;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f9178g = true;
        int[] iArr2 = this.u;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.f9179h = -1;
        this.f9180i = -1;
    }

    public final void F() {
        e eVar = this.V;
        if (eVar != null && (eVar instanceof f)) {
            ((f) eVar).getClass();
        }
        ArrayList arrayList = this.S;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((c) arrayList.get(i2)).j();
        }
    }

    public final void G() {
        this.f9183l = false;
        this.f9184m = false;
        this.n = false;
        this.o = false;
        ArrayList arrayList = this.S;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            c cVar = (c) arrayList.get(i2);
            cVar.f9165c = false;
            cVar.b = 0;
        }
    }

    public void H(z zVar) {
        this.J.k();
        this.K.k();
        this.L.k();
        this.M.k();
        this.N.k();
        this.Q.k();
        this.O.k();
        this.P.k();
    }

    public final void K(int i2) {
        this.c0 = i2;
        this.F = i2 > 0;
    }

    public final void L(int i2, int i3) {
        if (this.f9183l) {
            return;
        }
        this.J.l(i2);
        this.L.l(i3);
        this.a0 = i2;
        this.W = i3 - i2;
        this.f9183l = true;
    }

    public final void M(int i2, int i3) {
        if (this.f9184m) {
            return;
        }
        this.K.l(i2);
        this.M.l(i3);
        this.b0 = i2;
        this.X = i3 - i2;
        if (this.F) {
            this.N.l(i2 + this.c0);
        }
        this.f9184m = true;
    }

    public final void N(int i2) {
        this.X = i2;
        int i3 = this.e0;
        if (i2 < i3) {
            this.X = i3;
        }
    }

    public final void O(ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour) {
        this.U[0] = constraintWidget$DimensionBehaviour;
    }

    public final void P(float f2, int i2, int i3, int i4) {
        this.s = i2;
        this.v = i3;
        if (i4 == Integer.MAX_VALUE) {
            i4 = 0;
        }
        this.w = i4;
        this.x = f2;
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f2 >= 1.0f || i2 != 0) {
            return;
        }
        this.s = 2;
    }

    public final void Q(ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour) {
        this.U[1] = constraintWidget$DimensionBehaviour;
    }

    public final void R(float f2, int i2, int i3, int i4) {
        this.t = i2;
        this.y = i3;
        if (i4 == Integer.MAX_VALUE) {
            i4 = 0;
        }
        this.z = i4;
        this.A = f2;
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f2 >= 1.0f || i2 != 0) {
            return;
        }
        this.t = 2;
    }

    public final void S(int i2) {
        this.W = i2;
        int i3 = this.d0;
        if (i2 < i3) {
            this.W = i3;
        }
    }

    public void T(boolean z, boolean z2) {
        int i2;
        int i3;
        androidx.constraintlayout.core.widgets.analyzer.m mVar = this.f9175d;
        boolean z3 = z & mVar.f9148g;
        p pVar = this.f9176e;
        boolean z4 = z2 & pVar.f9148g;
        int i4 = mVar.f9149h.f9123g;
        int i5 = pVar.f9149h.f9123g;
        int i6 = mVar.f9150i.f9123g;
        int i7 = pVar.f9150i.f9123g;
        int i8 = i7 - i5;
        if (i6 - i4 < 0 || i8 < 0 || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE || i7 == Integer.MIN_VALUE || i7 == Integer.MAX_VALUE) {
            i6 = 0;
            i7 = 0;
            i4 = 0;
            i5 = 0;
        }
        int i9 = i6 - i4;
        int i10 = i7 - i5;
        if (z3) {
            this.a0 = i4;
        }
        if (z4) {
            this.b0 = i5;
        }
        if (this.i0 == 8) {
            this.W = 0;
            this.X = 0;
            return;
        }
        if (z3) {
            if (this.U[0] == ConstraintWidget$DimensionBehaviour.FIXED && i9 < (i3 = this.W)) {
                i9 = i3;
            }
            this.W = i9;
            int i11 = this.d0;
            if (i9 < i11) {
                this.W = i11;
            }
        }
        if (z4) {
            if (this.U[1] == ConstraintWidget$DimensionBehaviour.FIXED && i10 < (i2 = this.X)) {
                i10 = i2;
            }
            this.X = i10;
            int i12 = this.e0;
            if (i10 < i12) {
                this.X = i12;
            }
        }
    }

    public void U(androidx.constraintlayout.core.c cVar, boolean z) {
        int i2;
        int i3;
        p pVar;
        androidx.constraintlayout.core.widgets.analyzer.m mVar;
        cVar.getClass();
        int iN = androidx.constraintlayout.core.c.n(this.J);
        int iN2 = androidx.constraintlayout.core.c.n(this.K);
        int iN3 = androidx.constraintlayout.core.c.n(this.L);
        int iN4 = androidx.constraintlayout.core.c.n(this.M);
        if (z && (mVar = this.f9175d) != null) {
            androidx.constraintlayout.core.widgets.analyzer.g gVar = mVar.f9149h;
            if (gVar.f9126j) {
                androidx.constraintlayout.core.widgets.analyzer.g gVar2 = mVar.f9150i;
                if (gVar2.f9126j) {
                    iN = gVar.f9123g;
                    iN3 = gVar2.f9123g;
                }
            }
        }
        if (z && (pVar = this.f9176e) != null) {
            androidx.constraintlayout.core.widgets.analyzer.g gVar3 = pVar.f9149h;
            if (gVar3.f9126j) {
                androidx.constraintlayout.core.widgets.analyzer.g gVar4 = pVar.f9150i;
                if (gVar4.f9126j) {
                    iN2 = gVar3.f9123g;
                    iN4 = gVar4.f9123g;
                }
            }
        }
        int i4 = iN4 - iN2;
        if (iN3 - iN < 0 || i4 < 0 || iN == Integer.MIN_VALUE || iN == Integer.MAX_VALUE || iN2 == Integer.MIN_VALUE || iN2 == Integer.MAX_VALUE || iN3 == Integer.MIN_VALUE || iN3 == Integer.MAX_VALUE || iN4 == Integer.MIN_VALUE || iN4 == Integer.MAX_VALUE) {
            iN = 0;
            iN2 = 0;
            iN3 = 0;
            iN4 = 0;
        }
        int i5 = iN3 - iN;
        int i6 = iN4 - iN2;
        this.a0 = iN;
        this.b0 = iN2;
        if (this.i0 == 8) {
            this.W = 0;
            this.X = 0;
            return;
        }
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = this.U;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.FIXED;
        if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2 && i5 < (i3 = this.W)) {
            i5 = i3;
        }
        if (constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour2 && i6 < (i2 = this.X)) {
            i6 = i2;
        }
        this.W = i5;
        this.X = i6;
        int i7 = this.e0;
        if (i6 < i7) {
            this.X = i7;
        }
        int i8 = this.d0;
        if (i5 < i8) {
            this.W = i8;
        }
        int i9 = this.w;
        if (i9 > 0 && constraintWidget$DimensionBehaviour == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            this.W = Math.min(this.W, i9);
        }
        int i10 = this.z;
        if (i10 > 0 && this.U[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            this.X = Math.min(this.X, i10);
        }
        int i11 = this.W;
        if (i5 != i11) {
            this.f9179h = i11;
        }
        int i12 = this.X;
        if (i6 != i12) {
            this.f9180i = i12;
        }
    }

    public final void a() {
        c cVar = this.J;
        ArrayList arrayList = this.S;
        arrayList.add(cVar);
        arrayList.add(this.K);
        arrayList.add(this.L);
        arrayList.add(this.M);
        arrayList.add(this.O);
        arrayList.add(this.P);
        arrayList.add(this.Q);
        arrayList.add(this.N);
    }

    public final void b(f fVar, androidx.constraintlayout.core.c cVar, HashSet hashSet, int i2, boolean z) {
        if (z) {
            if (!hashSet.contains(this)) {
                return;
            }
            l.a(fVar, cVar, this);
            hashSet.remove(this);
            c(cVar, fVar.c0(64));
        }
        if (i2 == 0) {
            HashSet hashSet2 = this.J.f9164a;
            if (hashSet2 != null) {
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).f9166d.b(fVar, cVar, hashSet, i2, true);
                }
            }
            HashSet hashSet3 = this.L.f9164a;
            if (hashSet3 != null) {
                Iterator it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    ((c) it2.next()).f9166d.b(fVar, cVar, hashSet, i2, true);
                }
                return;
            }
            return;
        }
        HashSet hashSet4 = this.K.f9164a;
        if (hashSet4 != null) {
            Iterator it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                ((c) it3.next()).f9166d.b(fVar, cVar, hashSet, i2, true);
            }
        }
        HashSet hashSet5 = this.M.f9164a;
        if (hashSet5 != null) {
            Iterator it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                ((c) it4.next()).f9166d.b(fVar, cVar, hashSet, i2, true);
            }
        }
        HashSet hashSet6 = this.N.f9164a;
        if (hashSet6 != null) {
            Iterator it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                ((c) it5.next()).f9166d.b(fVar, cVar, hashSet, i2, true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:124:0x020b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0213  */
    /* JADX WARN: Code duplicated, block: B:131:0x021c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0222  */
    /* JADX WARN: Code duplicated, block: B:134:0x022d  */
    /* JADX WARN: Code duplicated, block: B:137:0x0239  */
    /* JADX WARN: Code duplicated, block: B:138:0x0242  */
    /* JADX WARN: Code duplicated, block: B:148:0x0268  */
    /* JADX WARN: Code duplicated, block: B:160:0x0292  */
    /* JADX WARN: Code duplicated, block: B:164:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:167:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:168:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:171:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:173:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:176:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:178:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:181:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:183:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:186:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:190:0x0305  */
    /* JADX WARN: Code duplicated, block: B:253:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:255:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:262:0x03d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:263:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:275:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:279:0x0417  */
    /* JADX WARN: Code duplicated, block: B:281:0x041c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:283:0x0420  */
    /* JADX WARN: Code duplicated, block: B:286:0x0424  */
    /* JADX WARN: Code duplicated, block: B:290:0x042e  */
    /* JADX WARN: Code duplicated, block: B:293:0x043a  */
    /* JADX WARN: Code duplicated, block: B:296:0x0441  */
    /* JADX WARN: Code duplicated, block: B:298:0x0445  */
    /* JADX WARN: Code duplicated, block: B:301:0x045f  */
    /* JADX WARN: Code duplicated, block: B:320:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:336:0x054e  */
    /* JADX WARN: Code duplicated, block: B:352:0x059f  */
    /* JADX WARN: Code duplicated, block: B:355:0x05af  */
    /* JADX WARN: Code duplicated, block: B:357:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:379:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:381:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:383:0x0602  */
    /* JADX WARN: Code duplicated, block: B:385:0x060f  */
    /* JADX WARN: Code duplicated, block: B:387:0x0613  */
    /* JADX WARN: Code duplicated, block: B:388:0x061b  */
    /* JADX WARN: Code duplicated, block: B:394:0x0677  */
    /* JADX WARN: Code duplicated, block: B:396:0x067d  */
    /* JADX WARN: Code duplicated, block: B:398:0x0686  */
    /* JADX WARN: Code duplicated, block: B:399:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:402:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:41:0x0099  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00be  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:67:0x0104  */
    /* JADX WARN: Code duplicated, block: B:70:0x0116  */
    /* JADX WARN: Code duplicated, block: B:74:0x0126  */
    /* JADX WARN: Code duplicated, block: B:78:0x0130  */
    /* JADX WARN: Code duplicated, block: B:82:0x0148  */
    /* JADX WARN: Code duplicated, block: B:85:0x0153  */
    /* JADX WARN: Code duplicated, block: B:89:0x016b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0176  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r20v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r27v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v6 */
    /* JADX WARN: Type inference failed for: r27v7 */
    /* JADX WARN: Type inference failed for: r27v8 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r4v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v22, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r59v0, types: [androidx.constraintlayout.core.widgets.e] */
    /* JADX WARN: Type inference failed for: r9v15, types: [boolean] */
    public void c(androidx.constraintlayout.core.c cVar, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z2;
        HashSet hashSet;
        e eVar;
        f fVar;
        WeakReference weakReference;
        WeakReference weakReference2;
        e eVar2;
        f fVar2;
        WeakReference weakReference3;
        WeakReference weakReference4;
        boolean[] zArr;
        c cVar2;
        boolean[] zArr2;
        ?? r12;
        boolean z3;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        boolean z4;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3;
        boolean z5;
        float f2;
        int i14;
        int i15;
        androidx.constraintlayout.core.g gVar;
        androidx.constraintlayout.core.g gVar2;
        int i16;
        int i17;
        int i18;
        boolean z6;
        int i19;
        boolean z7;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5;
        boolean z8;
        c cVar3;
        c cVar4;
        androidx.constraintlayout.core.g gVar3;
        androidx.constraintlayout.core.g gVar4;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6;
        ?? r19;
        ?? r3;
        ?? r4;
        int i20;
        androidx.constraintlayout.core.g gVar5;
        androidx.constraintlayout.core.g gVar6;
        androidx.constraintlayout.core.g gVar7;
        int i21;
        int i22;
        int i23;
        int i24;
        androidx.constraintlayout.core.g gVar8;
        int i25;
        float f3;
        c cVar5;
        ?? r27;
        p pVar;
        androidx.constraintlayout.core.widgets.analyzer.m mVar;
        int i26;
        int i27;
        int i28;
        ?? Z;
        boolean zA;
        androidx.constraintlayout.core.widgets.analyzer.m mVar2;
        p pVar2;
        boolean z9;
        androidx.constraintlayout.core.c cVar6 = cVar;
        c cVar7 = this.J;
        androidx.constraintlayout.core.g gVarK = cVar6.k(cVar7);
        c cVar8 = this.L;
        androidx.constraintlayout.core.g gVarK2 = cVar6.k(cVar8);
        c cVar9 = this.K;
        androidx.constraintlayout.core.g gVarK3 = cVar6.k(cVar9);
        c cVar10 = this.M;
        androidx.constraintlayout.core.g gVarK4 = cVar6.k(cVar10);
        c cVar11 = this.N;
        androidx.constraintlayout.core.g gVarK5 = cVar6.k(cVar11);
        e eVar3 = this.V;
        if (eVar3 != null) {
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = eVar3.U;
            i3 = 0;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7 = constraintWidget$DimensionBehaviourArr[0];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour8 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            i4 = constraintWidget$DimensionBehaviour7 == constraintWidget$DimensionBehaviour8 ? 1 : 0;
            i5 = constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour8 ? 1 : 0;
            int i29 = this.r;
            if (i29 != 1) {
                i2 = 1;
                if (i29 == 2) {
                    i4 = 0;
                } else if (i29 == 3) {
                }
            } else {
                i2 = 1;
                i5 = 0;
            }
            i6 = this.i0;
            boolean[] zArr3 = this.T;
            i7 = i5;
            if (i6 != 8 && !this.j0) {
                ArrayList arrayList = this.S;
                int size = arrayList.size();
                i8 = i4;
                int i30 = i3;
                while (true) {
                    if (i30 >= size) {
                        if (zArr3[i3] || zArr3[i2]) {
                            break;
                            break;
                        }
                        return;
                    }
                    int i31 = size;
                    HashSet hashSet2 = ((c) arrayList.get(i30)).f9164a;
                    if (hashSet2 != null && hashSet2.size() > 0) {
                        break;
                    }
                    i30++;
                    size = i31;
                }
            } else {
                i8 = i4;
            }
            z2 = this.f9183l;
            if (z2 || this.f9184m) {
                if (z2) {
                    cVar6.d(gVarK, this.a0);
                    cVar6.d(gVarK2, this.a0 + this.W);
                    if (i8 != 0 && (eVar2 = this.V) != null) {
                        fVar2 = (f) eVar2;
                        weakReference3 = fVar2.L0;
                        if (weakReference3 != null || weakReference3.get() == null || cVar7.d() > ((c) fVar2.L0.get()).d()) {
                            fVar2.L0 = new WeakReference(cVar7);
                        }
                        weakReference4 = fVar2.N0;
                        if (weakReference4 != null || weakReference4.get() == null || cVar8.d() > ((c) fVar2.N0.get()).d()) {
                            fVar2.N0 = new WeakReference(cVar8);
                        }
                    }
                }
                if (this.f9184m) {
                    cVar6.d(gVarK3, this.b0);
                    cVar6.d(gVarK4, this.b0 + this.X);
                    hashSet = cVar11.f9164a;
                    if (hashSet != null && hashSet.size() > 0) {
                        cVar6.d(gVarK5, this.b0 + this.c0);
                    }
                    if (i7 != 0 && (eVar = this.V) != null) {
                        fVar = (f) eVar;
                        weakReference = fVar.K0;
                        if (weakReference != null || weakReference.get() == null || cVar9.d() > ((c) fVar.K0.get()).d()) {
                            fVar.K0 = new WeakReference(cVar9);
                        }
                        weakReference2 = fVar.M0;
                        if (weakReference2 != null || weakReference2.get() == null || cVar10.d() > ((c) fVar.M0.get()).d()) {
                            fVar.M0 = new WeakReference(cVar10);
                        }
                    }
                }
                if (this.f9183l && this.f9184m) {
                    ?? r13 = i3;
                    this.f9183l = r13;
                    this.f9184m = r13;
                    return;
                }
            }
            zArr = this.f9177f;
            if (z || (mVar2 = this.f9175d) == null || (pVar2 = this.f9176e) == null) {
                cVar2 = cVar11;
                zArr2 = zArr;
            } else {
                cVar2 = cVar11;
                androidx.constraintlayout.core.widgets.analyzer.g gVar9 = mVar2.f9149h;
                zArr2 = zArr;
                if (gVar9.f9126j && mVar2.f9150i.f9126j && pVar2.f9149h.f9126j && pVar2.f9150i.f9126j) {
                    cVar6.d(gVarK, gVar9.f9123g);
                    cVar6.d(gVarK2, this.f9175d.f9150i.f9123g);
                    cVar6.d(gVarK3, this.f9176e.f9149h.f9123g);
                    cVar6.d(gVarK4, this.f9176e.f9150i.f9123g);
                    cVar6.d(gVarK5, this.f9176e.f9135k.f9123g);
                    if (this.V == null) {
                        z9 = false;
                    } else {
                        if (i8 != 0 && zArr2[0] && !z()) {
                            cVar6.f(cVar6.k(this.V.L), gVarK2, 0, 8);
                        }
                        if (i7 == 0 || !zArr2[i2] || A()) {
                            z9 = false;
                        } else {
                            z9 = false;
                            cVar6.f(cVar6.k(this.V.M), gVarK4, 0, 8);
                        }
                    }
                    this.f9183l = z9;
                    this.f9184m = z9;
                    return;
                }
            }
            if (this.V != null) {
                if (y(0)) {
                    ((f) this.V).W(this, 0);
                    int i32 = i2;
                    i28 = i32 == true ? 1 : 0;
                    Z = i32;
                } else {
                    i28 = i2;
                    Z = z();
                }
                if (y(i28)) {
                    ((f) this.V).W(this, i28);
                    zA = true;
                } else {
                    zA = A();
                }
                if (Z != 0 && i8 != 0 && this.i0 != 8 && cVar7.f9168f == null && cVar8.f9168f == null) {
                    cVar6.f(cVar6.k(this.V.L), gVarK2, 0, 1);
                }
                if (!zA && i7 != 0 && this.i0 != 8 && cVar9.f9168f == null && cVar10.f9168f == null && cVar2 == null) {
                    cVar6.f(cVar6.k(this.V.M), gVarK4, 0, 1);
                }
                z3 = zA;
                r12 = Z;
            } else {
                cVar7 = cVar7;
                r12 = 0;
                z3 = false;
            }
            i9 = this.W;
            i10 = this.d0;
            if (i9 >= i10) {
                i10 = i9;
            }
            i11 = this.X;
            i12 = this.e0;
            if (i11 < i12) {
                i13 = i12;
            } else {
                i13 = i11;
            }
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = this.U;
            constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr2[0];
            constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
            if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2) {
                z4 = true;
            } else {
                z4 = false;
            }
            constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr2[1];
            if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
                z5 = true;
            } else {
                z5 = false;
            }
            int i33 = this.Z;
            this.B = i33;
            f2 = this.Y;
            this.C = f2;
            i14 = this.s;
            i15 = this.t;
            if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                gVar = gVarK4;
                if (this.i0 != 8) {
                    if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2 || i14 != 0) {
                        i17 = i14;
                    } else {
                        i17 = 3;
                    }
                    if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour2 || i15 != 0) {
                        i27 = i15;
                    } else {
                        i27 = 3;
                    }
                    if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2 && constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour2) {
                        gVar2 = gVarK5;
                        if (i17 == 3 && i27 == 3) {
                            if (i33 == -1) {
                                if (z4 && !z5) {
                                    this.B = 0;
                                } else if (!z4 && z5) {
                                    this.B = 1;
                                    if (i33 == -1) {
                                        this.C = 1.0f / f2;
                                    }
                                }
                            }
                            if (this.B == 0 && (!cVar9.h() || !cVar10.h())) {
                                this.B = 1;
                            } else if (this.B == 1 && (!cVar7.h() || !cVar8.h())) {
                                this.B = 0;
                            }
                            if (this.B == -1 && (!cVar9.h() || !cVar10.h() || !cVar7.h() || !cVar8.h())) {
                                if (cVar9.h() && cVar10.h()) {
                                    this.B = 0;
                                } else if (cVar7.h() && cVar8.h()) {
                                    this.C = 1.0f / this.C;
                                    this.B = 1;
                                }
                            }
                            if (this.B == -1) {
                                int i34 = this.v;
                                if (i34 > 0 && this.y == 0) {
                                    this.B = 0;
                                } else if (i34 == 0 && this.y > 0) {
                                    this.C = 1.0f / this.C;
                                    this.B = 1;
                                }
                            }
                        }
                        cVar2 = cVar2;
                        i16 = i13;
                        z6 = true;
                        i18 = i27;
                        int[] iArr = this.u;
                        iArr[0] = i17;
                        iArr[1] = i18;
                        if (z6) {
                            int i35 = this.B;
                            i19 = -1;
                            boolean z10 = i35 != 0 || i35 == -1;
                            if (z6 || !((i26 = this.B) == 1 || i26 == i19)) {
                                z7 = false;
                            } else {
                                z7 = true;
                            }
                            constraintWidget$DimensionBehaviour4 = this.U[0];
                            constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                            if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5 || !(this instanceof f)) {
                                z8 = false;
                            } else {
                                z8 = true;
                            }
                            if (z8) {
                                i10 = 0;
                            }
                            cVar3 = this.Q;
                            boolean z11 = !cVar3.h();
                            boolean z12 = zArr3[0];
                            boolean z13 = zArr3[1];
                            if (this.p != 2 || this.f9183l) {
                                cVar4 = cVar2;
                                gVar3 = gVarK;
                                gVar4 = gVarK2;
                                constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                                r19 = r12;
                                r3 = i8;
                                r4 = i7;
                                i20 = i17;
                            } else {
                                if (z && (mVar = this.f9175d) != null) {
                                    androidx.constraintlayout.core.widgets.analyzer.g gVar10 = mVar.f9149h;
                                    if (gVar10.f9126j && mVar.f9150i.f9126j) {
                                        if (z) {
                                            cVar6.d(gVarK, gVar10.f9123g);
                                            cVar6.d(gVarK2, this.f9175d.f9150i.f9123g);
                                            if (this.V != null && i8 != 0 && zArr2[0] && !z()) {
                                                cVar6.f(cVar6.k(this.V.L), gVarK2, 0, 8);
                                            }
                                        }
                                        cVar4 = cVar2;
                                        gVar3 = gVarK;
                                        gVar4 = gVarK2;
                                        constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                                        r19 = r12;
                                        r3 = i8;
                                        r4 = i7;
                                        i20 = i17;
                                    }
                                }
                                e eVar4 = this.V;
                                androidx.constraintlayout.core.g gVarK6 = eVar4 != null ? cVar6.k(eVar4.L) : null;
                                e eVar5 = this.V;
                                androidx.constraintlayout.core.g gVarK7 = eVar5 != null ? cVar6.k(eVar5.J) : null;
                                boolean z14 = zArr2[0];
                                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr3 = this.U;
                                ?? r5 = i8;
                                i20 = i17;
                                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour9 = constraintWidget$DimensionBehaviourArr3[0];
                                ?? r110 = r12;
                                int i36 = this.a0;
                                int i37 = this.d0;
                                int i38 = this.D[0];
                                float f4 = this.f0;
                                boolean z15 = constraintWidget$DimensionBehaviourArr3[1] == constraintWidget$DimensionBehaviour2;
                                gVar4 = gVarK2;
                                gVar3 = gVarK;
                                ?? r6 = i7;
                                cVar4 = cVar2;
                                constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                                cVar6 = cVar;
                                e(cVar6, true, r5, r6, z14, gVarK7, gVarK6, constraintWidget$DimensionBehaviour9, z8, this.J, this.L, i36, i10, i37, i38, f4, z10, z15, r110, z3, z12, i20, i18, this.v, this.w, this.x, z11);
                                r3 = r5;
                                r4 = r6;
                                r19 = r110;
                            }
                            if (z || (pVar = this.f9176e) == null) {
                                gVar5 = r32;
                                gVar6 = gVar;
                                gVar7 = gVar2;
                                i21 = 0;
                                i22 = 8;
                                i23 = 1;
                                i24 = 1;
                            } else {
                                androidx.constraintlayout.core.widgets.analyzer.g gVar11 = pVar.f9149h;
                                if (gVar11.f9126j && pVar.f9150i.f9126j) {
                                    int i39 = gVar11.f9123g;
                                    gVar5 = gVarK3;
                                    cVar6.d(gVar5, i39);
                                    gVar6 = gVar;
                                    cVar6.d(gVar6, this.f9176e.f9150i.f9123g);
                                    gVar7 = gVar2;
                                    cVar6.d(gVar7, this.f9176e.f9135k.f9123g);
                                    e eVar6 = this.V;
                                    if (eVar6 == null || z3 || r4 == 0) {
                                        i21 = 0;
                                        i22 = 8;
                                        i23 = 1;
                                    } else {
                                        i23 = 1;
                                        if (zArr2[1]) {
                                            i21 = 0;
                                            i22 = 8;
                                            cVar6.f(cVar6.k(eVar6.M), gVar6, 0, 8);
                                        } else {
                                            i21 = 0;
                                            i22 = 8;
                                        }
                                    }
                                    i24 = i21;
                                } else {
                                    gVar5 = r32;
                                    gVar6 = gVar;
                                    gVar7 = gVar2;
                                    i21 = 0;
                                    i22 = 8;
                                    i23 = 1;
                                    i24 = 1;
                                }
                            }
                            if (this.q == 2) {
                                i24 = i21;
                            }
                            if (i24 != 0 || this.f9184m) {
                                gVar8 = gVar5;
                            } else {
                                int i40 = (this.U[i23] == constraintWidget$DimensionBehaviour6 && (this instanceof f)) ? i23 : i21;
                                int i41 = i40 != 0 ? i21 : i16;
                                e eVar7 = this.V;
                                androidx.constraintlayout.core.g gVarK8 = eVar7 != null ? cVar6.k(eVar7.M) : null;
                                e eVar8 = this.V;
                                androidx.constraintlayout.core.g gVarK9 = eVar8 != null ? cVar6.k(eVar8.K) : null;
                                int i42 = this.c0;
                                if (i42 <= 0) {
                                    r27 = z11;
                                    if (this.i0 == i22) {
                                        cVar5 = cVar4;
                                        if (cVar5.f9168f != null) {
                                            cVar6.e(gVar7, gVar5, i42, i22);
                                            cVar6.e(gVar7, cVar6.k(cVar5.f9168f), cVar5.e(), i22);
                                            if (r4 != 0) {
                                                cVar6.f(gVarK8, cVar6.k(cVar10), i21, 5);
                                            }
                                            r27 = i21;
                                        } else if (this.i0 == i22) {
                                            cVar6.e(gVar7, gVar5, cVar5.e(), i22);
                                            r27 = z11;
                                        } else {
                                            cVar6.e(gVar7, gVar5, i42, i22);
                                            r27 = z11;
                                        }
                                    }
                                } else {
                                    cVar5 = cVar4;
                                    if (cVar5.f9168f != null) {
                                        cVar6.e(gVar7, gVar5, i42, i22);
                                        cVar6.e(gVar7, cVar6.k(cVar5.f9168f), cVar5.e(), i22);
                                        if (r4 != 0) {
                                            cVar6.f(gVarK8, cVar6.k(cVar10), i21, 5);
                                        }
                                        r27 = i21;
                                    } else if (this.i0 == i22) {
                                        cVar6.e(gVar7, gVar5, cVar5.e(), i22);
                                        r27 = z11;
                                    } else {
                                        cVar6.e(gVar7, gVar5, i42, i22);
                                        r27 = z11;
                                    }
                                }
                                boolean z16 = zArr2[i23];
                                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr4 = this.U;
                                int i43 = i21;
                                int i44 = i23;
                                gVar8 = gVar5;
                                cVar6 = cVar;
                                e(cVar6, false, r4, r3, z16, gVarK9, gVarK8, constraintWidget$DimensionBehaviourArr4[i23], i40, this.K, this.M, this.b0, i41, this.e0, this.D[i44], this.g0, z7, constraintWidget$DimensionBehaviourArr4[i43] == constraintWidget$DimensionBehaviour2 ? i44 : i43, z3, r19, z13, i18, i20, this.y, this.z, this.A, r27);
                            }
                            if (z6) {
                                i25 = this.B;
                                f3 = this.C;
                                if (i25 == 1) {
                                    androidx.constraintlayout.core.b bVarL = cVar6.l();
                                    bVarL.f8974d.g(gVar6, -1.0f);
                                    bVarL.f8974d.g(gVar8, 1.0f);
                                    bVarL.f8974d.g(gVar4, f3);
                                    bVarL.f8974d.g(gVar3, -f3);
                                    cVar6.c(bVarL);
                                } else {
                                    androidx.constraintlayout.core.b bVarL2 = cVar6.l();
                                    bVarL2.f8974d.g(gVar4, -1.0f);
                                    bVarL2.f8974d.g(gVar3, 1.0f);
                                    bVarL2.f8974d.g(gVar6, f3);
                                    bVarL2.f8974d.g(gVar8, -f3);
                                    cVar6.c(bVarL2);
                                }
                            }
                            if (cVar3.h()) {
                                e eVar9 = cVar3.f9168f.f9166d;
                                float radians = (float) Math.toRadians(this.E + 90.0f);
                                int iE = cVar3.e();
                                ConstraintAnchor$Type constraintAnchor$Type = ConstraintAnchor$Type.LEFT;
                                androidx.constraintlayout.core.g gVarK10 = cVar6.k(k(constraintAnchor$Type));
                                ConstraintAnchor$Type constraintAnchor$Type2 = ConstraintAnchor$Type.TOP;
                                androidx.constraintlayout.core.g gVarK11 = cVar6.k(k(constraintAnchor$Type2));
                                ConstraintAnchor$Type constraintAnchor$Type3 = ConstraintAnchor$Type.RIGHT;
                                androidx.constraintlayout.core.g gVarK12 = cVar6.k(k(constraintAnchor$Type3));
                                ConstraintAnchor$Type constraintAnchor$Type4 = ConstraintAnchor$Type.BOTTOM;
                                androidx.constraintlayout.core.g gVarK13 = cVar6.k(k(constraintAnchor$Type4));
                                androidx.constraintlayout.core.g gVarK14 = cVar6.k(eVar9.k(constraintAnchor$Type));
                                androidx.constraintlayout.core.g gVarK15 = cVar6.k(eVar9.k(constraintAnchor$Type2));
                                androidx.constraintlayout.core.g gVarK16 = cVar6.k(eVar9.k(constraintAnchor$Type3));
                                androidx.constraintlayout.core.g gVarK17 = cVar6.k(eVar9.k(constraintAnchor$Type4));
                                androidx.constraintlayout.core.b bVarL3 = cVar6.l();
                                double d2 = radians;
                                double dSin = Math.sin(d2);
                                double d3 = iE;
                                bVarL3.f8974d.g(gVarK15, 0.5f);
                                bVarL3.f8974d.g(gVarK17, 0.5f);
                                bVarL3.f8974d.g(gVarK11, -0.5f);
                                bVarL3.f8974d.g(gVarK13, -0.5f);
                                bVarL3.b = -((float) (dSin * d3));
                                cVar6.c(bVarL3);
                                androidx.constraintlayout.core.b bVarL4 = cVar6.l();
                                float fCos = (float) (Math.cos(d2) * d3);
                                bVarL4.f8974d.g(gVarK14, 0.5f);
                                bVarL4.f8974d.g(gVarK16, 0.5f);
                                bVarL4.f8974d.g(gVarK10, -0.5f);
                                bVarL4.f8974d.g(gVarK12, -0.5f);
                                bVarL4.b = -fCos;
                                cVar6.c(bVarL4);
                            }
                            this.f9183l = false;
                            this.f9184m = false;
                        }
                        i19 = -1;
                        if (z6) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        constraintWidget$DimensionBehaviour4 = this.U[0];
                        constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                        if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                            i10 = 0;
                        }
                        cVar3 = this.Q;
                        boolean z17 = !cVar3.h();
                        boolean z18 = zArr3[0];
                        boolean z19 = zArr3[1];
                        if (this.p != 2) {
                            cVar4 = cVar2;
                            gVar3 = gVarK;
                            gVar4 = gVarK2;
                            constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                            r19 = r12;
                            r3 = i8;
                            r4 = i7;
                            i20 = i17;
                        } else {
                            cVar4 = cVar2;
                            gVar3 = gVarK;
                            gVar4 = gVarK2;
                            constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                            r19 = r12;
                            r3 = i8;
                            r4 = i7;
                            i20 = i17;
                        }
                        if (z) {
                            gVar5 = r32;
                            gVar6 = gVar;
                            gVar7 = gVar2;
                            i21 = 0;
                            i22 = 8;
                            i23 = 1;
                            i24 = 1;
                        } else {
                            gVar5 = r32;
                            gVar6 = gVar;
                            gVar7 = gVar2;
                            i21 = 0;
                            i22 = 8;
                            i23 = 1;
                            i24 = 1;
                        }
                        if (this.q == 2) {
                            i24 = i21;
                        }
                        if (i24 != 0) {
                            gVar8 = gVar5;
                        } else {
                            gVar8 = gVar5;
                        }
                        if (z6) {
                            i25 = this.B;
                            f3 = this.C;
                            if (i25 == 1) {
                                androidx.constraintlayout.core.b bVarL5 = cVar6.l();
                                bVarL5.f8974d.g(gVar6, -1.0f);
                                bVarL5.f8974d.g(gVar8, 1.0f);
                                bVarL5.f8974d.g(gVar4, f3);
                                bVarL5.f8974d.g(gVar3, -f3);
                                cVar6.c(bVarL5);
                            } else {
                                androidx.constraintlayout.core.b bVarL6 = cVar6.l();
                                bVarL6.f8974d.g(gVar4, -1.0f);
                                bVarL6.f8974d.g(gVar3, 1.0f);
                                bVarL6.f8974d.g(gVar6, f3);
                                bVarL6.f8974d.g(gVar8, -f3);
                                cVar6.c(bVarL6);
                            }
                        }
                        if (cVar3.h()) {
                            e eVar10 = cVar3.f9168f.f9166d;
                            float radians2 = (float) Math.toRadians(this.E + 90.0f);
                            int iE2 = cVar3.e();
                            ConstraintAnchor$Type constraintAnchor$Type5 = ConstraintAnchor$Type.LEFT;
                            androidx.constraintlayout.core.g gVarK18 = cVar6.k(k(constraintAnchor$Type5));
                            ConstraintAnchor$Type constraintAnchor$Type6 = ConstraintAnchor$Type.TOP;
                            androidx.constraintlayout.core.g gVarK19 = cVar6.k(k(constraintAnchor$Type6));
                            ConstraintAnchor$Type constraintAnchor$Type7 = ConstraintAnchor$Type.RIGHT;
                            androidx.constraintlayout.core.g gVarK110 = cVar6.k(k(constraintAnchor$Type7));
                            ConstraintAnchor$Type constraintAnchor$Type8 = ConstraintAnchor$Type.BOTTOM;
                            androidx.constraintlayout.core.g gVarK111 = cVar6.k(k(constraintAnchor$Type8));
                            androidx.constraintlayout.core.g gVarK112 = cVar6.k(eVar10.k(constraintAnchor$Type5));
                            androidx.constraintlayout.core.g gVarK113 = cVar6.k(eVar10.k(constraintAnchor$Type6));
                            androidx.constraintlayout.core.g gVarK114 = cVar6.k(eVar10.k(constraintAnchor$Type7));
                            androidx.constraintlayout.core.g gVarK115 = cVar6.k(eVar10.k(constraintAnchor$Type8));
                            androidx.constraintlayout.core.b bVarL7 = cVar6.l();
                            double d4 = radians2;
                            double dSin2 = Math.sin(d4);
                            double d5 = iE2;
                            bVarL7.f8974d.g(gVarK113, 0.5f);
                            bVarL7.f8974d.g(gVarK115, 0.5f);
                            bVarL7.f8974d.g(gVarK19, -0.5f);
                            bVarL7.f8974d.g(gVarK111, -0.5f);
                            bVarL7.b = -((float) (dSin2 * d5));
                            cVar6.c(bVarL7);
                            androidx.constraintlayout.core.b bVarL8 = cVar6.l();
                            float fCos2 = (float) (Math.cos(d4) * d5);
                            bVarL8.f8974d.g(gVarK112, 0.5f);
                            bVarL8.f8974d.g(gVarK114, 0.5f);
                            bVarL8.f8974d.g(gVarK18, -0.5f);
                            bVarL8.f8974d.g(gVarK110, -0.5f);
                            bVarL8.b = -fCos2;
                            cVar6.c(bVarL8);
                        }
                        this.f9183l = false;
                        this.f9184m = false;
                    }
                    gVar2 = gVarK5;
                    if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2 && i17 == 3) {
                        this.B = 0;
                        i10 = (int) (i11 * f2);
                        cVar2 = cVar2;
                        i16 = i13;
                        if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
                            i17 = 4;
                            z6 = false;
                        }
                        i18 = i27;
                        int[] iArr2 = this.u;
                        iArr2[0] = i17;
                        iArr2[1] = i18;
                        if (z6) {
                            int i310 = this.B;
                            i19 = -1;
                            if (i310 != 0) {
                            }
                            if (z6) {
                                z7 = false;
                            } else {
                                z7 = false;
                            }
                            constraintWidget$DimensionBehaviour4 = this.U[0];
                            constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                            if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                                z8 = false;
                            } else {
                                z8 = false;
                            }
                            if (z8) {
                                i10 = 0;
                            }
                            cVar3 = this.Q;
                            boolean z110 = !cVar3.h();
                            boolean z111 = zArr3[0];
                            boolean z112 = zArr3[1];
                            if (this.p != 2) {
                                cVar4 = cVar2;
                                gVar3 = gVarK;
                                gVar4 = gVarK2;
                                constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                                r19 = r12;
                                r3 = i8;
                                r4 = i7;
                                i20 = i17;
                            } else {
                                cVar4 = cVar2;
                                gVar3 = gVarK;
                                gVar4 = gVarK2;
                                constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                                r19 = r12;
                                r3 = i8;
                                r4 = i7;
                                i20 = i17;
                            }
                            if (z) {
                                gVar5 = r32;
                                gVar6 = gVar;
                                gVar7 = gVar2;
                                i21 = 0;
                                i22 = 8;
                                i23 = 1;
                                i24 = 1;
                            } else {
                                gVar5 = r32;
                                gVar6 = gVar;
                                gVar7 = gVar2;
                                i21 = 0;
                                i22 = 8;
                                i23 = 1;
                                i24 = 1;
                            }
                            if (this.q == 2) {
                                i24 = i21;
                            }
                            if (i24 != 0) {
                                gVar8 = gVar5;
                            } else {
                                gVar8 = gVar5;
                            }
                            if (z6) {
                                i25 = this.B;
                                f3 = this.C;
                                if (i25 == 1) {
                                    androidx.constraintlayout.core.b bVarL9 = cVar6.l();
                                    bVarL9.f8974d.g(gVar6, -1.0f);
                                    bVarL9.f8974d.g(gVar8, 1.0f);
                                    bVarL9.f8974d.g(gVar4, f3);
                                    bVarL9.f8974d.g(gVar3, -f3);
                                    cVar6.c(bVarL9);
                                } else {
                                    androidx.constraintlayout.core.b bVarL10 = cVar6.l();
                                    bVarL10.f8974d.g(gVar4, -1.0f);
                                    bVarL10.f8974d.g(gVar3, 1.0f);
                                    bVarL10.f8974d.g(gVar6, f3);
                                    bVarL10.f8974d.g(gVar8, -f3);
                                    cVar6.c(bVarL10);
                                }
                            }
                            if (cVar3.h()) {
                                e eVar11 = cVar3.f9168f.f9166d;
                                float radians3 = (float) Math.toRadians(this.E + 90.0f);
                                int iE3 = cVar3.e();
                                ConstraintAnchor$Type constraintAnchor$Type9 = ConstraintAnchor$Type.LEFT;
                                androidx.constraintlayout.core.g gVarK116 = cVar6.k(k(constraintAnchor$Type9));
                                ConstraintAnchor$Type constraintAnchor$Type10 = ConstraintAnchor$Type.TOP;
                                androidx.constraintlayout.core.g gVarK117 = cVar6.k(k(constraintAnchor$Type10));
                                ConstraintAnchor$Type constraintAnchor$Type11 = ConstraintAnchor$Type.RIGHT;
                                androidx.constraintlayout.core.g gVarK118 = cVar6.k(k(constraintAnchor$Type11));
                                ConstraintAnchor$Type constraintAnchor$Type12 = ConstraintAnchor$Type.BOTTOM;
                                androidx.constraintlayout.core.g gVarK119 = cVar6.k(k(constraintAnchor$Type12));
                                androidx.constraintlayout.core.g gVarK1110 = cVar6.k(eVar11.k(constraintAnchor$Type9));
                                androidx.constraintlayout.core.g gVarK1111 = cVar6.k(eVar11.k(constraintAnchor$Type10));
                                androidx.constraintlayout.core.g gVarK1112 = cVar6.k(eVar11.k(constraintAnchor$Type11));
                                androidx.constraintlayout.core.g gVarK1113 = cVar6.k(eVar11.k(constraintAnchor$Type12));
                                androidx.constraintlayout.core.b bVarL11 = cVar6.l();
                                double d6 = radians3;
                                double dSin3 = Math.sin(d6);
                                double d7 = iE3;
                                bVarL11.f8974d.g(gVarK1111, 0.5f);
                                bVarL11.f8974d.g(gVarK1113, 0.5f);
                                bVarL11.f8974d.g(gVarK117, -0.5f);
                                bVarL11.f8974d.g(gVarK119, -0.5f);
                                bVarL11.b = -((float) (dSin3 * d7));
                                cVar6.c(bVarL11);
                                androidx.constraintlayout.core.b bVarL12 = cVar6.l();
                                float fCos3 = (float) (Math.cos(d6) * d7);
                                bVarL12.f8974d.g(gVarK1110, 0.5f);
                                bVarL12.f8974d.g(gVarK1112, 0.5f);
                                bVarL12.f8974d.g(gVarK116, -0.5f);
                                bVarL12.f8974d.g(gVarK118, -0.5f);
                                bVarL12.b = -fCos3;
                                cVar6.c(bVarL12);
                            }
                            this.f9183l = false;
                            this.f9184m = false;
                        }
                        i19 = -1;
                        if (z6) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        constraintWidget$DimensionBehaviour4 = this.U[0];
                        constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                        if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                            i10 = 0;
                        }
                        cVar3 = this.Q;
                        boolean z113 = !cVar3.h();
                        boolean z114 = zArr3[0];
                        boolean z115 = zArr3[1];
                        if (this.p != 2) {
                            cVar4 = cVar2;
                            gVar3 = gVarK;
                            gVar4 = gVarK2;
                            constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                            r19 = r12;
                            r3 = i8;
                            r4 = i7;
                            i20 = i17;
                        } else {
                            cVar4 = cVar2;
                            gVar3 = gVarK;
                            gVar4 = gVarK2;
                            constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                            r19 = r12;
                            r3 = i8;
                            r4 = i7;
                            i20 = i17;
                        }
                        if (z) {
                            gVar5 = r32;
                            gVar6 = gVar;
                            gVar7 = gVar2;
                            i21 = 0;
                            i22 = 8;
                            i23 = 1;
                            i24 = 1;
                        } else {
                            gVar5 = r32;
                            gVar6 = gVar;
                            gVar7 = gVar2;
                            i21 = 0;
                            i22 = 8;
                            i23 = 1;
                            i24 = 1;
                        }
                        if (this.q == 2) {
                            i24 = i21;
                        }
                        if (i24 != 0) {
                            gVar8 = gVar5;
                        } else {
                            gVar8 = gVar5;
                        }
                        if (z6) {
                            i25 = this.B;
                            f3 = this.C;
                            if (i25 == 1) {
                                androidx.constraintlayout.core.b bVarL13 = cVar6.l();
                                bVarL13.f8974d.g(gVar6, -1.0f);
                                bVarL13.f8974d.g(gVar8, 1.0f);
                                bVarL13.f8974d.g(gVar4, f3);
                                bVarL13.f8974d.g(gVar3, -f3);
                                cVar6.c(bVarL13);
                            } else {
                                androidx.constraintlayout.core.b bVarL14 = cVar6.l();
                                bVarL14.f8974d.g(gVar4, -1.0f);
                                bVarL14.f8974d.g(gVar3, 1.0f);
                                bVarL14.f8974d.g(gVar6, f3);
                                bVarL14.f8974d.g(gVar8, -f3);
                                cVar6.c(bVarL14);
                            }
                        }
                        if (cVar3.h()) {
                            e eVar12 = cVar3.f9168f.f9166d;
                            float radians4 = (float) Math.toRadians(this.E + 90.0f);
                            int iE4 = cVar3.e();
                            ConstraintAnchor$Type constraintAnchor$Type13 = ConstraintAnchor$Type.LEFT;
                            androidx.constraintlayout.core.g gVarK1114 = cVar6.k(k(constraintAnchor$Type13));
                            ConstraintAnchor$Type constraintAnchor$Type14 = ConstraintAnchor$Type.TOP;
                            androidx.constraintlayout.core.g gVarK1115 = cVar6.k(k(constraintAnchor$Type14));
                            ConstraintAnchor$Type constraintAnchor$Type15 = ConstraintAnchor$Type.RIGHT;
                            androidx.constraintlayout.core.g gVarK1116 = cVar6.k(k(constraintAnchor$Type15));
                            ConstraintAnchor$Type constraintAnchor$Type16 = ConstraintAnchor$Type.BOTTOM;
                            androidx.constraintlayout.core.g gVarK1117 = cVar6.k(k(constraintAnchor$Type16));
                            androidx.constraintlayout.core.g gVarK1118 = cVar6.k(eVar12.k(constraintAnchor$Type13));
                            androidx.constraintlayout.core.g gVarK1119 = cVar6.k(eVar12.k(constraintAnchor$Type14));
                            androidx.constraintlayout.core.g gVarK11110 = cVar6.k(eVar12.k(constraintAnchor$Type15));
                            androidx.constraintlayout.core.g gVarK11111 = cVar6.k(eVar12.k(constraintAnchor$Type16));
                            androidx.constraintlayout.core.b bVarL15 = cVar6.l();
                            double d8 = radians4;
                            double dSin4 = Math.sin(d8);
                            double d9 = iE4;
                            bVarL15.f8974d.g(gVarK1119, 0.5f);
                            bVarL15.f8974d.g(gVarK11111, 0.5f);
                            bVarL15.f8974d.g(gVarK1115, -0.5f);
                            bVarL15.f8974d.g(gVarK1117, -0.5f);
                            bVarL15.b = -((float) (dSin4 * d9));
                            cVar6.c(bVarL15);
                            androidx.constraintlayout.core.b bVarL16 = cVar6.l();
                            float fCos4 = (float) (Math.cos(d8) * d9);
                            bVarL16.f8974d.g(gVarK1118, 0.5f);
                            bVarL16.f8974d.g(gVarK11110, 0.5f);
                            bVarL16.f8974d.g(gVarK1114, -0.5f);
                            bVarL16.f8974d.g(gVarK1116, -0.5f);
                            bVarL16.b = -fCos4;
                            cVar6.c(bVarL16);
                        }
                        this.f9183l = false;
                        this.f9184m = false;
                    }
                    if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour2 || i27 != 3) {
                        cVar2 = cVar2;
                        i16 = i13;
                    } else {
                        this.B = 1;
                        if (i33 == -1) {
                            this.C = 1.0f / f2;
                        }
                        i16 = (int) (this.C * i9);
                        if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2) {
                            i18 = 4;
                        } else {
                            cVar2 = cVar2;
                        }
                    }
                    z6 = true;
                    i18 = i27;
                    int[] iArr3 = this.u;
                    iArr3[0] = i17;
                    iArr3[1] = i18;
                    if (z6) {
                        int i311 = this.B;
                        i19 = -1;
                        if (i311 != 0) {
                        }
                        if (z6) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        constraintWidget$DimensionBehaviour4 = this.U[0];
                        constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                        if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                            i10 = 0;
                        }
                        cVar3 = this.Q;
                        boolean z116 = !cVar3.h();
                        boolean z117 = zArr3[0];
                        boolean z118 = zArr3[1];
                        if (this.p != 2) {
                            cVar4 = cVar2;
                            gVar3 = gVarK;
                            gVar4 = gVarK2;
                            constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                            r19 = r12;
                            r3 = i8;
                            r4 = i7;
                            i20 = i17;
                        } else {
                            cVar4 = cVar2;
                            gVar3 = gVarK;
                            gVar4 = gVarK2;
                            constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                            r19 = r12;
                            r3 = i8;
                            r4 = i7;
                            i20 = i17;
                        }
                        if (z) {
                            gVar5 = r32;
                            gVar6 = gVar;
                            gVar7 = gVar2;
                            i21 = 0;
                            i22 = 8;
                            i23 = 1;
                            i24 = 1;
                        } else {
                            gVar5 = r32;
                            gVar6 = gVar;
                            gVar7 = gVar2;
                            i21 = 0;
                            i22 = 8;
                            i23 = 1;
                            i24 = 1;
                        }
                        if (this.q == 2) {
                            i24 = i21;
                        }
                        if (i24 != 0) {
                            gVar8 = gVar5;
                        } else {
                            gVar8 = gVar5;
                        }
                        if (z6) {
                            i25 = this.B;
                            f3 = this.C;
                            if (i25 == 1) {
                                androidx.constraintlayout.core.b bVarL17 = cVar6.l();
                                bVarL17.f8974d.g(gVar6, -1.0f);
                                bVarL17.f8974d.g(gVar8, 1.0f);
                                bVarL17.f8974d.g(gVar4, f3);
                                bVarL17.f8974d.g(gVar3, -f3);
                                cVar6.c(bVarL17);
                            } else {
                                androidx.constraintlayout.core.b bVarL18 = cVar6.l();
                                bVarL18.f8974d.g(gVar4, -1.0f);
                                bVarL18.f8974d.g(gVar3, 1.0f);
                                bVarL18.f8974d.g(gVar6, f3);
                                bVarL18.f8974d.g(gVar8, -f3);
                                cVar6.c(bVarL18);
                            }
                        }
                        if (cVar3.h()) {
                            e eVar13 = cVar3.f9168f.f9166d;
                            float radians5 = (float) Math.toRadians(this.E + 90.0f);
                            int iE5 = cVar3.e();
                            ConstraintAnchor$Type constraintAnchor$Type17 = ConstraintAnchor$Type.LEFT;
                            androidx.constraintlayout.core.g gVarK11112 = cVar6.k(k(constraintAnchor$Type17));
                            ConstraintAnchor$Type constraintAnchor$Type18 = ConstraintAnchor$Type.TOP;
                            androidx.constraintlayout.core.g gVarK11113 = cVar6.k(k(constraintAnchor$Type18));
                            ConstraintAnchor$Type constraintAnchor$Type19 = ConstraintAnchor$Type.RIGHT;
                            androidx.constraintlayout.core.g gVarK11114 = cVar6.k(k(constraintAnchor$Type19));
                            ConstraintAnchor$Type constraintAnchor$Type110 = ConstraintAnchor$Type.BOTTOM;
                            androidx.constraintlayout.core.g gVarK11115 = cVar6.k(k(constraintAnchor$Type110));
                            androidx.constraintlayout.core.g gVarK11116 = cVar6.k(eVar13.k(constraintAnchor$Type17));
                            androidx.constraintlayout.core.g gVarK11117 = cVar6.k(eVar13.k(constraintAnchor$Type18));
                            androidx.constraintlayout.core.g gVarK11118 = cVar6.k(eVar13.k(constraintAnchor$Type19));
                            androidx.constraintlayout.core.g gVarK11119 = cVar6.k(eVar13.k(constraintAnchor$Type110));
                            androidx.constraintlayout.core.b bVarL19 = cVar6.l();
                            double d10 = radians5;
                            double dSin5 = Math.sin(d10);
                            double d11 = iE5;
                            bVarL19.f8974d.g(gVarK11117, 0.5f);
                            bVarL19.f8974d.g(gVarK11119, 0.5f);
                            bVarL19.f8974d.g(gVarK11113, -0.5f);
                            bVarL19.f8974d.g(gVarK11115, -0.5f);
                            bVarL19.b = -((float) (dSin5 * d11));
                            cVar6.c(bVarL19);
                            androidx.constraintlayout.core.b bVarL110 = cVar6.l();
                            float fCos5 = (float) (Math.cos(d10) * d11);
                            bVarL110.f8974d.g(gVarK11116, 0.5f);
                            bVarL110.f8974d.g(gVarK11118, 0.5f);
                            bVarL110.f8974d.g(gVarK11112, -0.5f);
                            bVarL110.f8974d.g(gVarK11114, -0.5f);
                            bVarL110.b = -fCos5;
                            cVar6.c(bVarL110);
                        }
                        this.f9183l = false;
                        this.f9184m = false;
                    }
                    i19 = -1;
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    constraintWidget$DimensionBehaviour4 = this.U[0];
                    constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (z8) {
                        i10 = 0;
                    }
                    cVar3 = this.Q;
                    boolean z119 = !cVar3.h();
                    boolean z1110 = zArr3[0];
                    boolean z1111 = zArr3[1];
                    if (this.p != 2) {
                        cVar4 = cVar2;
                        gVar3 = gVarK;
                        gVar4 = gVarK2;
                        constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                        r19 = r12;
                        r3 = i8;
                        r4 = i7;
                        i20 = i17;
                    } else {
                        cVar4 = cVar2;
                        gVar3 = gVarK;
                        gVar4 = gVarK2;
                        constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                        r19 = r12;
                        r3 = i8;
                        r4 = i7;
                        i20 = i17;
                    }
                    if (z) {
                        gVar5 = r32;
                        gVar6 = gVar;
                        gVar7 = gVar2;
                        i21 = 0;
                        i22 = 8;
                        i23 = 1;
                        i24 = 1;
                    } else {
                        gVar5 = r32;
                        gVar6 = gVar;
                        gVar7 = gVar2;
                        i21 = 0;
                        i22 = 8;
                        i23 = 1;
                        i24 = 1;
                    }
                    if (this.q == 2) {
                        i24 = i21;
                    }
                    if (i24 != 0) {
                        gVar8 = gVar5;
                    } else {
                        gVar8 = gVar5;
                    }
                    if (z6) {
                        i25 = this.B;
                        f3 = this.C;
                        if (i25 == 1) {
                            androidx.constraintlayout.core.b bVarL111 = cVar6.l();
                            bVarL111.f8974d.g(gVar6, -1.0f);
                            bVarL111.f8974d.g(gVar8, 1.0f);
                            bVarL111.f8974d.g(gVar4, f3);
                            bVarL111.f8974d.g(gVar3, -f3);
                            cVar6.c(bVarL111);
                        } else {
                            androidx.constraintlayout.core.b bVarL112 = cVar6.l();
                            bVarL112.f8974d.g(gVar4, -1.0f);
                            bVarL112.f8974d.g(gVar3, 1.0f);
                            bVarL112.f8974d.g(gVar6, f3);
                            bVarL112.f8974d.g(gVar8, -f3);
                            cVar6.c(bVarL112);
                        }
                    }
                    if (cVar3.h()) {
                        e eVar14 = cVar3.f9168f.f9166d;
                        float radians6 = (float) Math.toRadians(this.E + 90.0f);
                        int iE6 = cVar3.e();
                        ConstraintAnchor$Type constraintAnchor$Type111 = ConstraintAnchor$Type.LEFT;
                        androidx.constraintlayout.core.g gVarK111110 = cVar6.k(k(constraintAnchor$Type111));
                        ConstraintAnchor$Type constraintAnchor$Type112 = ConstraintAnchor$Type.TOP;
                        androidx.constraintlayout.core.g gVarK111111 = cVar6.k(k(constraintAnchor$Type112));
                        ConstraintAnchor$Type constraintAnchor$Type113 = ConstraintAnchor$Type.RIGHT;
                        androidx.constraintlayout.core.g gVarK111112 = cVar6.k(k(constraintAnchor$Type113));
                        ConstraintAnchor$Type constraintAnchor$Type114 = ConstraintAnchor$Type.BOTTOM;
                        androidx.constraintlayout.core.g gVarK111113 = cVar6.k(k(constraintAnchor$Type114));
                        androidx.constraintlayout.core.g gVarK111114 = cVar6.k(eVar14.k(constraintAnchor$Type111));
                        androidx.constraintlayout.core.g gVarK111115 = cVar6.k(eVar14.k(constraintAnchor$Type112));
                        androidx.constraintlayout.core.g gVarK111116 = cVar6.k(eVar14.k(constraintAnchor$Type113));
                        androidx.constraintlayout.core.g gVarK111117 = cVar6.k(eVar14.k(constraintAnchor$Type114));
                        androidx.constraintlayout.core.b bVarL113 = cVar6.l();
                        double d12 = radians6;
                        double dSin6 = Math.sin(d12);
                        double d13 = iE6;
                        bVarL113.f8974d.g(gVarK111115, 0.5f);
                        bVarL113.f8974d.g(gVarK111117, 0.5f);
                        bVarL113.f8974d.g(gVarK111111, -0.5f);
                        bVarL113.f8974d.g(gVarK111113, -0.5f);
                        bVarL113.b = -((float) (dSin6 * d13));
                        cVar6.c(bVarL113);
                        androidx.constraintlayout.core.b bVarL114 = cVar6.l();
                        float fCos6 = (float) (Math.cos(d12) * d13);
                        bVarL114.f8974d.g(gVarK111114, 0.5f);
                        bVarL114.f8974d.g(gVarK111116, 0.5f);
                        bVarL114.f8974d.g(gVarK111110, -0.5f);
                        bVarL114.f8974d.g(gVarK111112, -0.5f);
                        bVarL114.b = -fCos6;
                        cVar6.c(bVarL114);
                    }
                    this.f9183l = false;
                    this.f9184m = false;
                }
                z6 = false;
                int[] iArr4 = this.u;
                iArr4[0] = i17;
                iArr4[1] = i18;
                if (z6) {
                    int i312 = this.B;
                    i19 = -1;
                    if (i312 != 0) {
                    }
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    constraintWidget$DimensionBehaviour4 = this.U[0];
                    constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (z8) {
                        i10 = 0;
                    }
                    cVar3 = this.Q;
                    boolean z1112 = !cVar3.h();
                    boolean z1113 = zArr3[0];
                    boolean z1114 = zArr3[1];
                    if (this.p != 2) {
                        cVar4 = cVar2;
                        gVar3 = gVarK;
                        gVar4 = gVarK2;
                        constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                        r19 = r12;
                        r3 = i8;
                        r4 = i7;
                        i20 = i17;
                    } else {
                        cVar4 = cVar2;
                        gVar3 = gVarK;
                        gVar4 = gVarK2;
                        constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                        r19 = r12;
                        r3 = i8;
                        r4 = i7;
                        i20 = i17;
                    }
                    if (z) {
                        gVar5 = r32;
                        gVar6 = gVar;
                        gVar7 = gVar2;
                        i21 = 0;
                        i22 = 8;
                        i23 = 1;
                        i24 = 1;
                    } else {
                        gVar5 = r32;
                        gVar6 = gVar;
                        gVar7 = gVar2;
                        i21 = 0;
                        i22 = 8;
                        i23 = 1;
                        i24 = 1;
                    }
                    if (this.q == 2) {
                        i24 = i21;
                    }
                    if (i24 != 0) {
                        gVar8 = gVar5;
                    } else {
                        gVar8 = gVar5;
                    }
                    if (z6) {
                        i25 = this.B;
                        f3 = this.C;
                        if (i25 == 1) {
                            androidx.constraintlayout.core.b bVarL115 = cVar6.l();
                            bVarL115.f8974d.g(gVar6, -1.0f);
                            bVarL115.f8974d.g(gVar8, 1.0f);
                            bVarL115.f8974d.g(gVar4, f3);
                            bVarL115.f8974d.g(gVar3, -f3);
                            cVar6.c(bVarL115);
                        } else {
                            androidx.constraintlayout.core.b bVarL116 = cVar6.l();
                            bVarL116.f8974d.g(gVar4, -1.0f);
                            bVarL116.f8974d.g(gVar3, 1.0f);
                            bVarL116.f8974d.g(gVar6, f3);
                            bVarL116.f8974d.g(gVar8, -f3);
                            cVar6.c(bVarL116);
                        }
                    }
                    if (cVar3.h()) {
                        e eVar15 = cVar3.f9168f.f9166d;
                        float radians7 = (float) Math.toRadians(this.E + 90.0f);
                        int iE7 = cVar3.e();
                        ConstraintAnchor$Type constraintAnchor$Type115 = ConstraintAnchor$Type.LEFT;
                        androidx.constraintlayout.core.g gVarK111118 = cVar6.k(k(constraintAnchor$Type115));
                        ConstraintAnchor$Type constraintAnchor$Type116 = ConstraintAnchor$Type.TOP;
                        androidx.constraintlayout.core.g gVarK111119 = cVar6.k(k(constraintAnchor$Type116));
                        ConstraintAnchor$Type constraintAnchor$Type117 = ConstraintAnchor$Type.RIGHT;
                        androidx.constraintlayout.core.g gVarK1111110 = cVar6.k(k(constraintAnchor$Type117));
                        ConstraintAnchor$Type constraintAnchor$Type118 = ConstraintAnchor$Type.BOTTOM;
                        androidx.constraintlayout.core.g gVarK1111111 = cVar6.k(k(constraintAnchor$Type118));
                        androidx.constraintlayout.core.g gVarK1111112 = cVar6.k(eVar15.k(constraintAnchor$Type115));
                        androidx.constraintlayout.core.g gVarK1111113 = cVar6.k(eVar15.k(constraintAnchor$Type116));
                        androidx.constraintlayout.core.g gVarK1111114 = cVar6.k(eVar15.k(constraintAnchor$Type117));
                        androidx.constraintlayout.core.g gVarK1111115 = cVar6.k(eVar15.k(constraintAnchor$Type118));
                        androidx.constraintlayout.core.b bVarL117 = cVar6.l();
                        double d14 = radians7;
                        double dSin7 = Math.sin(d14);
                        double d15 = iE7;
                        bVarL117.f8974d.g(gVarK1111113, 0.5f);
                        bVarL117.f8974d.g(gVarK1111115, 0.5f);
                        bVarL117.f8974d.g(gVarK111119, -0.5f);
                        bVarL117.f8974d.g(gVarK1111111, -0.5f);
                        bVarL117.b = -((float) (dSin7 * d15));
                        cVar6.c(bVarL117);
                        androidx.constraintlayout.core.b bVarL118 = cVar6.l();
                        float fCos7 = (float) (Math.cos(d14) * d15);
                        bVarL118.f8974d.g(gVarK1111112, 0.5f);
                        bVarL118.f8974d.g(gVarK1111114, 0.5f);
                        bVarL118.f8974d.g(gVarK111118, -0.5f);
                        bVarL118.f8974d.g(gVarK1111110, -0.5f);
                        bVarL118.b = -fCos7;
                        cVar6.c(bVarL118);
                    }
                    this.f9183l = false;
                    this.f9184m = false;
                }
                i19 = -1;
                if (z6) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                constraintWidget$DimensionBehaviour4 = this.U[0];
                constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                if (z8) {
                    i10 = 0;
                }
                cVar3 = this.Q;
                boolean z1115 = !cVar3.h();
                boolean z1116 = zArr3[0];
                boolean z1117 = zArr3[1];
                if (this.p != 2) {
                    cVar4 = cVar2;
                    gVar3 = gVarK;
                    gVar4 = gVarK2;
                    constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                    r19 = r12;
                    r3 = i8;
                    r4 = i7;
                    i20 = i17;
                } else {
                    cVar4 = cVar2;
                    gVar3 = gVarK;
                    gVar4 = gVarK2;
                    constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                    r19 = r12;
                    r3 = i8;
                    r4 = i7;
                    i20 = i17;
                }
                if (z) {
                    gVar5 = r32;
                    gVar6 = gVar;
                    gVar7 = gVar2;
                    i21 = 0;
                    i22 = 8;
                    i23 = 1;
                    i24 = 1;
                } else {
                    gVar5 = r32;
                    gVar6 = gVar;
                    gVar7 = gVar2;
                    i21 = 0;
                    i22 = 8;
                    i23 = 1;
                    i24 = 1;
                }
                if (this.q == 2) {
                    i24 = i21;
                }
                if (i24 != 0) {
                    gVar8 = gVar5;
                } else {
                    gVar8 = gVar5;
                }
                if (z6) {
                    i25 = this.B;
                    f3 = this.C;
                    if (i25 == 1) {
                        androidx.constraintlayout.core.b bVarL119 = cVar6.l();
                        bVarL119.f8974d.g(gVar6, -1.0f);
                        bVarL119.f8974d.g(gVar8, 1.0f);
                        bVarL119.f8974d.g(gVar4, f3);
                        bVarL119.f8974d.g(gVar3, -f3);
                        cVar6.c(bVarL119);
                    } else {
                        androidx.constraintlayout.core.b bVarL1110 = cVar6.l();
                        bVarL1110.f8974d.g(gVar4, -1.0f);
                        bVarL1110.f8974d.g(gVar3, 1.0f);
                        bVarL1110.f8974d.g(gVar6, f3);
                        bVarL1110.f8974d.g(gVar8, -f3);
                        cVar6.c(bVarL1110);
                    }
                }
                if (cVar3.h()) {
                    e eVar16 = cVar3.f9168f.f9166d;
                    float radians8 = (float) Math.toRadians(this.E + 90.0f);
                    int iE8 = cVar3.e();
                    ConstraintAnchor$Type constraintAnchor$Type119 = ConstraintAnchor$Type.LEFT;
                    androidx.constraintlayout.core.g gVarK1111116 = cVar6.k(k(constraintAnchor$Type119));
                    ConstraintAnchor$Type constraintAnchor$Type1110 = ConstraintAnchor$Type.TOP;
                    androidx.constraintlayout.core.g gVarK1111117 = cVar6.k(k(constraintAnchor$Type1110));
                    ConstraintAnchor$Type constraintAnchor$Type1111 = ConstraintAnchor$Type.RIGHT;
                    androidx.constraintlayout.core.g gVarK1111118 = cVar6.k(k(constraintAnchor$Type1111));
                    ConstraintAnchor$Type constraintAnchor$Type1112 = ConstraintAnchor$Type.BOTTOM;
                    androidx.constraintlayout.core.g gVarK1111119 = cVar6.k(k(constraintAnchor$Type1112));
                    androidx.constraintlayout.core.g gVarK11111110 = cVar6.k(eVar16.k(constraintAnchor$Type119));
                    androidx.constraintlayout.core.g gVarK11111111 = cVar6.k(eVar16.k(constraintAnchor$Type1110));
                    androidx.constraintlayout.core.g gVarK11111112 = cVar6.k(eVar16.k(constraintAnchor$Type1111));
                    androidx.constraintlayout.core.g gVarK11111113 = cVar6.k(eVar16.k(constraintAnchor$Type1112));
                    androidx.constraintlayout.core.b bVarL1111 = cVar6.l();
                    double d16 = radians8;
                    double dSin8 = Math.sin(d16);
                    double d17 = iE8;
                    bVarL1111.f8974d.g(gVarK11111111, 0.5f);
                    bVarL1111.f8974d.g(gVarK11111113, 0.5f);
                    bVarL1111.f8974d.g(gVarK1111117, -0.5f);
                    bVarL1111.f8974d.g(gVarK1111119, -0.5f);
                    bVarL1111.b = -((float) (dSin8 * d17));
                    cVar6.c(bVarL1111);
                    androidx.constraintlayout.core.b bVarL1112 = cVar6.l();
                    float fCos8 = (float) (Math.cos(d16) * d17);
                    bVarL1112.f8974d.g(gVarK11111110, 0.5f);
                    bVarL1112.f8974d.g(gVarK11111112, 0.5f);
                    bVarL1112.f8974d.g(gVarK1111116, -0.5f);
                    bVarL1112.f8974d.g(gVarK1111118, -0.5f);
                    bVarL1112.b = -fCos8;
                    cVar6.c(bVarL1112);
                }
                this.f9183l = false;
                this.f9184m = false;
            }
            gVar = gVarK4;
            gVar2 = gVarK5;
            i16 = i13;
            i17 = i14;
            i18 = i15;
            z6 = false;
            int[] iArr5 = this.u;
            iArr5[0] = i17;
            iArr5[1] = i18;
            if (z6) {
                int i313 = this.B;
                i19 = -1;
                if (i313 != 0) {
                }
                if (z6) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                constraintWidget$DimensionBehaviour4 = this.U[0];
                constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                if (z8) {
                    i10 = 0;
                }
                cVar3 = this.Q;
                boolean z1118 = !cVar3.h();
                boolean z1119 = zArr3[0];
                boolean z11110 = zArr3[1];
                if (this.p != 2) {
                    cVar4 = cVar2;
                    gVar3 = gVarK;
                    gVar4 = gVarK2;
                    constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                    r19 = r12;
                    r3 = i8;
                    r4 = i7;
                    i20 = i17;
                } else {
                    cVar4 = cVar2;
                    gVar3 = gVarK;
                    gVar4 = gVarK2;
                    constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                    r19 = r12;
                    r3 = i8;
                    r4 = i7;
                    i20 = i17;
                }
                if (z) {
                    gVar5 = r32;
                    gVar6 = gVar;
                    gVar7 = gVar2;
                    i21 = 0;
                    i22 = 8;
                    i23 = 1;
                    i24 = 1;
                } else {
                    gVar5 = r32;
                    gVar6 = gVar;
                    gVar7 = gVar2;
                    i21 = 0;
                    i22 = 8;
                    i23 = 1;
                    i24 = 1;
                }
                if (this.q == 2) {
                    i24 = i21;
                }
                if (i24 != 0) {
                    gVar8 = gVar5;
                } else {
                    gVar8 = gVar5;
                }
                if (z6) {
                    i25 = this.B;
                    f3 = this.C;
                    if (i25 == 1) {
                        androidx.constraintlayout.core.b bVarL1113 = cVar6.l();
                        bVarL1113.f8974d.g(gVar6, -1.0f);
                        bVarL1113.f8974d.g(gVar8, 1.0f);
                        bVarL1113.f8974d.g(gVar4, f3);
                        bVarL1113.f8974d.g(gVar3, -f3);
                        cVar6.c(bVarL1113);
                    } else {
                        androidx.constraintlayout.core.b bVarL1114 = cVar6.l();
                        bVarL1114.f8974d.g(gVar4, -1.0f);
                        bVarL1114.f8974d.g(gVar3, 1.0f);
                        bVarL1114.f8974d.g(gVar6, f3);
                        bVarL1114.f8974d.g(gVar8, -f3);
                        cVar6.c(bVarL1114);
                    }
                }
                if (cVar3.h()) {
                    e eVar17 = cVar3.f9168f.f9166d;
                    float radians9 = (float) Math.toRadians(this.E + 90.0f);
                    int iE9 = cVar3.e();
                    ConstraintAnchor$Type constraintAnchor$Type1113 = ConstraintAnchor$Type.LEFT;
                    androidx.constraintlayout.core.g gVarK11111114 = cVar6.k(k(constraintAnchor$Type1113));
                    ConstraintAnchor$Type constraintAnchor$Type1114 = ConstraintAnchor$Type.TOP;
                    androidx.constraintlayout.core.g gVarK11111115 = cVar6.k(k(constraintAnchor$Type1114));
                    ConstraintAnchor$Type constraintAnchor$Type1115 = ConstraintAnchor$Type.RIGHT;
                    androidx.constraintlayout.core.g gVarK11111116 = cVar6.k(k(constraintAnchor$Type1115));
                    ConstraintAnchor$Type constraintAnchor$Type1116 = ConstraintAnchor$Type.BOTTOM;
                    androidx.constraintlayout.core.g gVarK11111117 = cVar6.k(k(constraintAnchor$Type1116));
                    androidx.constraintlayout.core.g gVarK11111118 = cVar6.k(eVar17.k(constraintAnchor$Type1113));
                    androidx.constraintlayout.core.g gVarK11111119 = cVar6.k(eVar17.k(constraintAnchor$Type1114));
                    androidx.constraintlayout.core.g gVarK111111110 = cVar6.k(eVar17.k(constraintAnchor$Type1115));
                    androidx.constraintlayout.core.g gVarK111111111 = cVar6.k(eVar17.k(constraintAnchor$Type1116));
                    androidx.constraintlayout.core.b bVarL1115 = cVar6.l();
                    double d18 = radians9;
                    double dSin9 = Math.sin(d18);
                    double d19 = iE9;
                    bVarL1115.f8974d.g(gVarK11111119, 0.5f);
                    bVarL1115.f8974d.g(gVarK111111111, 0.5f);
                    bVarL1115.f8974d.g(gVarK11111115, -0.5f);
                    bVarL1115.f8974d.g(gVarK11111117, -0.5f);
                    bVarL1115.b = -((float) (dSin9 * d19));
                    cVar6.c(bVarL1115);
                    androidx.constraintlayout.core.b bVarL1116 = cVar6.l();
                    float fCos9 = (float) (Math.cos(d18) * d19);
                    bVarL1116.f8974d.g(gVarK11111118, 0.5f);
                    bVarL1116.f8974d.g(gVarK111111110, 0.5f);
                    bVarL1116.f8974d.g(gVarK11111114, -0.5f);
                    bVarL1116.f8974d.g(gVarK11111116, -0.5f);
                    bVarL1116.b = -fCos9;
                    cVar6.c(bVarL1116);
                }
                this.f9183l = false;
                this.f9184m = false;
            }
            i19 = -1;
            if (z6) {
                z7 = false;
            } else {
                z7 = false;
            }
            constraintWidget$DimensionBehaviour4 = this.U[0];
            constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                z8 = false;
            } else {
                z8 = false;
            }
            if (z8) {
                i10 = 0;
            }
            cVar3 = this.Q;
            boolean z11111 = !cVar3.h();
            boolean z11112 = zArr3[0];
            boolean z11113 = zArr3[1];
            if (this.p != 2) {
                cVar4 = cVar2;
                gVar3 = gVarK;
                gVar4 = gVarK2;
                constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                r19 = r12;
                r3 = i8;
                r4 = i7;
                i20 = i17;
            } else {
                cVar4 = cVar2;
                gVar3 = gVarK;
                gVar4 = gVarK2;
                constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                r19 = r12;
                r3 = i8;
                r4 = i7;
                i20 = i17;
            }
            if (z) {
                gVar5 = r32;
                gVar6 = gVar;
                gVar7 = gVar2;
                i21 = 0;
                i22 = 8;
                i23 = 1;
                i24 = 1;
            } else {
                gVar5 = r32;
                gVar6 = gVar;
                gVar7 = gVar2;
                i21 = 0;
                i22 = 8;
                i23 = 1;
                i24 = 1;
            }
            if (this.q == 2) {
                i24 = i21;
            }
            if (i24 != 0) {
                gVar8 = gVar5;
            } else {
                gVar8 = gVar5;
            }
            if (z6) {
                i25 = this.B;
                f3 = this.C;
                if (i25 == 1) {
                    androidx.constraintlayout.core.b bVarL1117 = cVar6.l();
                    bVarL1117.f8974d.g(gVar6, -1.0f);
                    bVarL1117.f8974d.g(gVar8, 1.0f);
                    bVarL1117.f8974d.g(gVar4, f3);
                    bVarL1117.f8974d.g(gVar3, -f3);
                    cVar6.c(bVarL1117);
                } else {
                    androidx.constraintlayout.core.b bVarL1118 = cVar6.l();
                    bVarL1118.f8974d.g(gVar4, -1.0f);
                    bVarL1118.f8974d.g(gVar3, 1.0f);
                    bVarL1118.f8974d.g(gVar6, f3);
                    bVarL1118.f8974d.g(gVar8, -f3);
                    cVar6.c(bVarL1118);
                }
            }
            if (cVar3.h()) {
                e eVar18 = cVar3.f9168f.f9166d;
                float radians10 = (float) Math.toRadians(this.E + 90.0f);
                int iE10 = cVar3.e();
                ConstraintAnchor$Type constraintAnchor$Type1117 = ConstraintAnchor$Type.LEFT;
                androidx.constraintlayout.core.g gVarK111111112 = cVar6.k(k(constraintAnchor$Type1117));
                ConstraintAnchor$Type constraintAnchor$Type1118 = ConstraintAnchor$Type.TOP;
                androidx.constraintlayout.core.g gVarK111111113 = cVar6.k(k(constraintAnchor$Type1118));
                ConstraintAnchor$Type constraintAnchor$Type1119 = ConstraintAnchor$Type.RIGHT;
                androidx.constraintlayout.core.g gVarK111111114 = cVar6.k(k(constraintAnchor$Type1119));
                ConstraintAnchor$Type constraintAnchor$Type11110 = ConstraintAnchor$Type.BOTTOM;
                androidx.constraintlayout.core.g gVarK111111115 = cVar6.k(k(constraintAnchor$Type11110));
                androidx.constraintlayout.core.g gVarK111111116 = cVar6.k(eVar18.k(constraintAnchor$Type1117));
                androidx.constraintlayout.core.g gVarK111111117 = cVar6.k(eVar18.k(constraintAnchor$Type1118));
                androidx.constraintlayout.core.g gVarK111111118 = cVar6.k(eVar18.k(constraintAnchor$Type1119));
                androidx.constraintlayout.core.g gVarK111111119 = cVar6.k(eVar18.k(constraintAnchor$Type11110));
                androidx.constraintlayout.core.b bVarL1119 = cVar6.l();
                double d110 = radians10;
                double dSin10 = Math.sin(d110);
                double d111 = iE10;
                bVarL1119.f8974d.g(gVarK111111117, 0.5f);
                bVarL1119.f8974d.g(gVarK111111119, 0.5f);
                bVarL1119.f8974d.g(gVarK111111113, -0.5f);
                bVarL1119.f8974d.g(gVarK111111115, -0.5f);
                bVarL1119.b = -((float) (dSin10 * d111));
                cVar6.c(bVarL1119);
                androidx.constraintlayout.core.b bVarL11110 = cVar6.l();
                float fCos10 = (float) (Math.cos(d110) * d111);
                bVarL11110.f8974d.g(gVarK111111116, 0.5f);
                bVarL11110.f8974d.g(gVarK111111118, 0.5f);
                bVarL11110.f8974d.g(gVarK111111112, -0.5f);
                bVarL11110.f8974d.g(gVarK111111114, -0.5f);
                bVarL11110.b = -fCos10;
                cVar6.c(bVarL11110);
            }
            this.f9183l = false;
            this.f9184m = false;
        }
        i2 = 1;
        i3 = 0;
        i5 = i3;
        i4 = i5;
        i6 = this.i0;
        boolean[] zArr4 = this.T;
        i7 = i5;
        if (i6 != 8) {
            i8 = i4;
        } else {
            i8 = i4;
        }
        z2 = this.f9183l;
        if (z2) {
            if (z2) {
                cVar6.d(gVarK, this.a0);
                cVar6.d(gVarK2, this.a0 + this.W);
                if (i8 != 0) {
                    fVar2 = (f) eVar2;
                    weakReference3 = fVar2.L0;
                    if (weakReference3 != null) {
                        fVar2.L0 = new WeakReference(cVar7);
                    } else {
                        fVar2.L0 = new WeakReference(cVar7);
                    }
                    weakReference4 = fVar2.N0;
                    if (weakReference4 != null) {
                        fVar2.N0 = new WeakReference(cVar8);
                    } else {
                        fVar2.N0 = new WeakReference(cVar8);
                    }
                }
            }
            if (this.f9184m) {
                cVar6.d(gVarK3, this.b0);
                cVar6.d(gVarK4, this.b0 + this.X);
                hashSet = cVar11.f9164a;
                if (hashSet != null) {
                    cVar6.d(gVarK5, this.b0 + this.c0);
                }
                if (i7 != 0) {
                    fVar = (f) eVar;
                    weakReference = fVar.K0;
                    if (weakReference != null) {
                        fVar.K0 = new WeakReference(cVar9);
                    } else {
                        fVar.K0 = new WeakReference(cVar9);
                    }
                    weakReference2 = fVar.M0;
                    if (weakReference2 != null) {
                        fVar.M0 = new WeakReference(cVar10);
                    } else {
                        fVar.M0 = new WeakReference(cVar10);
                    }
                }
            }
            if (this.f9183l) {
                ?? r14 = i3;
                this.f9183l = r14;
                this.f9184m = r14;
                return;
            }
        } else {
            if (z2) {
                cVar6.d(gVarK, this.a0);
                cVar6.d(gVarK2, this.a0 + this.W);
                if (i8 != 0) {
                    fVar2 = (f) eVar2;
                    weakReference3 = fVar2.L0;
                    if (weakReference3 != null) {
                        fVar2.L0 = new WeakReference(cVar7);
                    } else {
                        fVar2.L0 = new WeakReference(cVar7);
                    }
                    weakReference4 = fVar2.N0;
                    if (weakReference4 != null) {
                        fVar2.N0 = new WeakReference(cVar8);
                    } else {
                        fVar2.N0 = new WeakReference(cVar8);
                    }
                }
            }
            if (this.f9184m) {
                cVar6.d(gVarK3, this.b0);
                cVar6.d(gVarK4, this.b0 + this.X);
                hashSet = cVar11.f9164a;
                if (hashSet != null) {
                    cVar6.d(gVarK5, this.b0 + this.c0);
                }
                if (i7 != 0) {
                    fVar = (f) eVar;
                    weakReference = fVar.K0;
                    if (weakReference != null) {
                        fVar.K0 = new WeakReference(cVar9);
                    } else {
                        fVar.K0 = new WeakReference(cVar9);
                    }
                    weakReference2 = fVar.M0;
                    if (weakReference2 != null) {
                        fVar.M0 = new WeakReference(cVar10);
                    } else {
                        fVar.M0 = new WeakReference(cVar10);
                    }
                }
            }
            if (this.f9183l) {
                ?? r15 = i3;
                this.f9183l = r15;
                this.f9184m = r15;
                return;
            }
        }
        zArr = this.f9177f;
        if (z) {
            cVar2 = cVar11;
            zArr2 = zArr;
        } else {
            cVar2 = cVar11;
            zArr2 = zArr;
        }
        if (this.V != null) {
            if (y(0)) {
                ((f) this.V).W(this, 0);
                int i314 = i2;
                i28 = i314 == true ? 1 : 0;
                Z = i314;
            } else {
                i28 = i2;
                Z = z();
            }
            if (y(i28)) {
                ((f) this.V).W(this, i28);
                zA = true;
            } else {
                zA = A();
            }
            if (Z != 0) {
            }
            if (!zA) {
                cVar6.f(cVar6.k(this.V.M), gVarK4, 0, 1);
            }
            z3 = zA;
            r12 = Z;
        } else {
            cVar7 = cVar7;
            r12 = 0;
            z3 = false;
        }
        i9 = this.W;
        i10 = this.d0;
        if (i9 >= i10) {
            i10 = i9;
        }
        i11 = this.X;
        i12 = this.e0;
        if (i11 < i12) {
            i13 = i12;
        } else {
            i13 = i11;
        }
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr5 = this.U;
        constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr5[0];
        constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
        if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2) {
            z4 = true;
        } else {
            z4 = false;
        }
        constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr5[1];
        if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour2) {
            z5 = true;
        } else {
            z5 = false;
        }
        int i315 = this.Z;
        this.B = i315;
        f2 = this.Y;
        this.C = f2;
        i14 = this.s;
        i15 = this.t;
        if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            gVar = gVarK4;
            if (this.i0 != 8) {
                if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2) {
                    i17 = i14;
                } else {
                    i17 = i14;
                }
                if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour2) {
                    i27 = i15;
                } else {
                    i27 = i15;
                }
                if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2) {
                    gVar2 = gVarK5;
                    if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2) {
                        if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour2) {
                        }
                        z6 = true;
                    } else {
                        if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour2) {
                        }
                        z6 = true;
                    }
                    i18 = i27;
                    int[] iArr6 = this.u;
                    iArr6[0] = i17;
                    iArr6[1] = i18;
                    if (z6) {
                        int i316 = this.B;
                        i19 = -1;
                        if (i316 != 0) {
                        }
                        if (z6) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        constraintWidget$DimensionBehaviour4 = this.U[0];
                        constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                        if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                            i10 = 0;
                        }
                        cVar3 = this.Q;
                        boolean z11114 = !cVar3.h();
                        boolean z11115 = zArr4[0];
                        boolean z11116 = zArr4[1];
                        if (this.p != 2) {
                            cVar4 = cVar2;
                            gVar3 = gVarK;
                            gVar4 = gVarK2;
                            constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                            r19 = r12;
                            r3 = i8;
                            r4 = i7;
                            i20 = i17;
                        } else {
                            cVar4 = cVar2;
                            gVar3 = gVarK;
                            gVar4 = gVarK2;
                            constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                            r19 = r12;
                            r3 = i8;
                            r4 = i7;
                            i20 = i17;
                        }
                        if (z) {
                            gVar5 = r32;
                            gVar6 = gVar;
                            gVar7 = gVar2;
                            i21 = 0;
                            i22 = 8;
                            i23 = 1;
                            i24 = 1;
                        } else {
                            gVar5 = r32;
                            gVar6 = gVar;
                            gVar7 = gVar2;
                            i21 = 0;
                            i22 = 8;
                            i23 = 1;
                            i24 = 1;
                        }
                        if (this.q == 2) {
                            i24 = i21;
                        }
                        if (i24 != 0) {
                            gVar8 = gVar5;
                        } else {
                            gVar8 = gVar5;
                        }
                        if (z6) {
                            i25 = this.B;
                            f3 = this.C;
                            if (i25 == 1) {
                                androidx.constraintlayout.core.b bVarL11111 = cVar6.l();
                                bVarL11111.f8974d.g(gVar6, -1.0f);
                                bVarL11111.f8974d.g(gVar8, 1.0f);
                                bVarL11111.f8974d.g(gVar4, f3);
                                bVarL11111.f8974d.g(gVar3, -f3);
                                cVar6.c(bVarL11111);
                            } else {
                                androidx.constraintlayout.core.b bVarL11112 = cVar6.l();
                                bVarL11112.f8974d.g(gVar4, -1.0f);
                                bVarL11112.f8974d.g(gVar3, 1.0f);
                                bVarL11112.f8974d.g(gVar6, f3);
                                bVarL11112.f8974d.g(gVar8, -f3);
                                cVar6.c(bVarL11112);
                            }
                        }
                        if (cVar3.h()) {
                            e eVar19 = cVar3.f9168f.f9166d;
                            float radians11 = (float) Math.toRadians(this.E + 90.0f);
                            int iE11 = cVar3.e();
                            ConstraintAnchor$Type constraintAnchor$Type11111 = ConstraintAnchor$Type.LEFT;
                            androidx.constraintlayout.core.g gVarK1111111110 = cVar6.k(k(constraintAnchor$Type11111));
                            ConstraintAnchor$Type constraintAnchor$Type11112 = ConstraintAnchor$Type.TOP;
                            androidx.constraintlayout.core.g gVarK1111111111 = cVar6.k(k(constraintAnchor$Type11112));
                            ConstraintAnchor$Type constraintAnchor$Type11113 = ConstraintAnchor$Type.RIGHT;
                            androidx.constraintlayout.core.g gVarK1111111112 = cVar6.k(k(constraintAnchor$Type11113));
                            ConstraintAnchor$Type constraintAnchor$Type11114 = ConstraintAnchor$Type.BOTTOM;
                            androidx.constraintlayout.core.g gVarK1111111113 = cVar6.k(k(constraintAnchor$Type11114));
                            androidx.constraintlayout.core.g gVarK1111111114 = cVar6.k(eVar19.k(constraintAnchor$Type11111));
                            androidx.constraintlayout.core.g gVarK1111111115 = cVar6.k(eVar19.k(constraintAnchor$Type11112));
                            androidx.constraintlayout.core.g gVarK1111111116 = cVar6.k(eVar19.k(constraintAnchor$Type11113));
                            androidx.constraintlayout.core.g gVarK1111111117 = cVar6.k(eVar19.k(constraintAnchor$Type11114));
                            androidx.constraintlayout.core.b bVarL11113 = cVar6.l();
                            double d112 = radians11;
                            double dSin11 = Math.sin(d112);
                            double d113 = iE11;
                            bVarL11113.f8974d.g(gVarK1111111115, 0.5f);
                            bVarL11113.f8974d.g(gVarK1111111117, 0.5f);
                            bVarL11113.f8974d.g(gVarK1111111111, -0.5f);
                            bVarL11113.f8974d.g(gVarK1111111113, -0.5f);
                            bVarL11113.b = -((float) (dSin11 * d113));
                            cVar6.c(bVarL11113);
                            androidx.constraintlayout.core.b bVarL11114 = cVar6.l();
                            float fCos11 = (float) (Math.cos(d112) * d113);
                            bVarL11114.f8974d.g(gVarK1111111114, 0.5f);
                            bVarL11114.f8974d.g(gVarK1111111116, 0.5f);
                            bVarL11114.f8974d.g(gVarK1111111110, -0.5f);
                            bVarL11114.f8974d.g(gVarK1111111112, -0.5f);
                            bVarL11114.b = -fCos11;
                            cVar6.c(bVarL11114);
                        }
                        this.f9183l = false;
                        this.f9184m = false;
                    }
                    i19 = -1;
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    constraintWidget$DimensionBehaviour4 = this.U[0];
                    constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (z8) {
                        i10 = 0;
                    }
                    cVar3 = this.Q;
                    boolean z11117 = !cVar3.h();
                    boolean z11118 = zArr4[0];
                    boolean z11119 = zArr4[1];
                    if (this.p != 2) {
                        cVar4 = cVar2;
                        gVar3 = gVarK;
                        gVar4 = gVarK2;
                        constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                        r19 = r12;
                        r3 = i8;
                        r4 = i7;
                        i20 = i17;
                    } else {
                        cVar4 = cVar2;
                        gVar3 = gVarK;
                        gVar4 = gVarK2;
                        constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                        r19 = r12;
                        r3 = i8;
                        r4 = i7;
                        i20 = i17;
                    }
                    if (z) {
                        gVar5 = r32;
                        gVar6 = gVar;
                        gVar7 = gVar2;
                        i21 = 0;
                        i22 = 8;
                        i23 = 1;
                        i24 = 1;
                    } else {
                        gVar5 = r32;
                        gVar6 = gVar;
                        gVar7 = gVar2;
                        i21 = 0;
                        i22 = 8;
                        i23 = 1;
                        i24 = 1;
                    }
                    if (this.q == 2) {
                        i24 = i21;
                    }
                    if (i24 != 0) {
                        gVar8 = gVar5;
                    } else {
                        gVar8 = gVar5;
                    }
                    if (z6) {
                        i25 = this.B;
                        f3 = this.C;
                        if (i25 == 1) {
                            androidx.constraintlayout.core.b bVarL11115 = cVar6.l();
                            bVarL11115.f8974d.g(gVar6, -1.0f);
                            bVarL11115.f8974d.g(gVar8, 1.0f);
                            bVarL11115.f8974d.g(gVar4, f3);
                            bVarL11115.f8974d.g(gVar3, -f3);
                            cVar6.c(bVarL11115);
                        } else {
                            androidx.constraintlayout.core.b bVarL11116 = cVar6.l();
                            bVarL11116.f8974d.g(gVar4, -1.0f);
                            bVarL11116.f8974d.g(gVar3, 1.0f);
                            bVarL11116.f8974d.g(gVar6, f3);
                            bVarL11116.f8974d.g(gVar8, -f3);
                            cVar6.c(bVarL11116);
                        }
                    }
                    if (cVar3.h()) {
                        e eVar110 = cVar3.f9168f.f9166d;
                        float radians12 = (float) Math.toRadians(this.E + 90.0f);
                        int iE12 = cVar3.e();
                        ConstraintAnchor$Type constraintAnchor$Type11115 = ConstraintAnchor$Type.LEFT;
                        androidx.constraintlayout.core.g gVarK1111111118 = cVar6.k(k(constraintAnchor$Type11115));
                        ConstraintAnchor$Type constraintAnchor$Type11116 = ConstraintAnchor$Type.TOP;
                        androidx.constraintlayout.core.g gVarK1111111119 = cVar6.k(k(constraintAnchor$Type11116));
                        ConstraintAnchor$Type constraintAnchor$Type11117 = ConstraintAnchor$Type.RIGHT;
                        androidx.constraintlayout.core.g gVarK11111111110 = cVar6.k(k(constraintAnchor$Type11117));
                        ConstraintAnchor$Type constraintAnchor$Type11118 = ConstraintAnchor$Type.BOTTOM;
                        androidx.constraintlayout.core.g gVarK11111111111 = cVar6.k(k(constraintAnchor$Type11118));
                        androidx.constraintlayout.core.g gVarK11111111112 = cVar6.k(eVar110.k(constraintAnchor$Type11115));
                        androidx.constraintlayout.core.g gVarK11111111113 = cVar6.k(eVar110.k(constraintAnchor$Type11116));
                        androidx.constraintlayout.core.g gVarK11111111114 = cVar6.k(eVar110.k(constraintAnchor$Type11117));
                        androidx.constraintlayout.core.g gVarK11111111115 = cVar6.k(eVar110.k(constraintAnchor$Type11118));
                        androidx.constraintlayout.core.b bVarL11117 = cVar6.l();
                        double d114 = radians12;
                        double dSin12 = Math.sin(d114);
                        double d115 = iE12;
                        bVarL11117.f8974d.g(gVarK11111111113, 0.5f);
                        bVarL11117.f8974d.g(gVarK11111111115, 0.5f);
                        bVarL11117.f8974d.g(gVarK1111111119, -0.5f);
                        bVarL11117.f8974d.g(gVarK11111111111, -0.5f);
                        bVarL11117.b = -((float) (dSin12 * d115));
                        cVar6.c(bVarL11117);
                        androidx.constraintlayout.core.b bVarL11118 = cVar6.l();
                        float fCos12 = (float) (Math.cos(d114) * d115);
                        bVarL11118.f8974d.g(gVarK11111111112, 0.5f);
                        bVarL11118.f8974d.g(gVarK11111111114, 0.5f);
                        bVarL11118.f8974d.g(gVarK1111111118, -0.5f);
                        bVarL11118.f8974d.g(gVarK11111111110, -0.5f);
                        bVarL11118.b = -fCos12;
                        cVar6.c(bVarL11118);
                    }
                    this.f9183l = false;
                    this.f9184m = false;
                }
                gVar2 = gVarK5;
                if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2) {
                    if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour2) {
                    }
                    z6 = true;
                } else {
                    if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour2) {
                    }
                    z6 = true;
                }
                i18 = i27;
                int[] iArr7 = this.u;
                iArr7[0] = i17;
                iArr7[1] = i18;
                if (z6) {
                    int i317 = this.B;
                    i19 = -1;
                    if (i317 != 0) {
                    }
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    constraintWidget$DimensionBehaviour4 = this.U[0];
                    constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (z8) {
                        i10 = 0;
                    }
                    cVar3 = this.Q;
                    boolean z111110 = !cVar3.h();
                    boolean z111111 = zArr4[0];
                    boolean z111112 = zArr4[1];
                    if (this.p != 2) {
                        cVar4 = cVar2;
                        gVar3 = gVarK;
                        gVar4 = gVarK2;
                        constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                        r19 = r12;
                        r3 = i8;
                        r4 = i7;
                        i20 = i17;
                    } else {
                        cVar4 = cVar2;
                        gVar3 = gVarK;
                        gVar4 = gVarK2;
                        constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                        r19 = r12;
                        r3 = i8;
                        r4 = i7;
                        i20 = i17;
                    }
                    if (z) {
                        gVar5 = r32;
                        gVar6 = gVar;
                        gVar7 = gVar2;
                        i21 = 0;
                        i22 = 8;
                        i23 = 1;
                        i24 = 1;
                    } else {
                        gVar5 = r32;
                        gVar6 = gVar;
                        gVar7 = gVar2;
                        i21 = 0;
                        i22 = 8;
                        i23 = 1;
                        i24 = 1;
                    }
                    if (this.q == 2) {
                        i24 = i21;
                    }
                    if (i24 != 0) {
                        gVar8 = gVar5;
                    } else {
                        gVar8 = gVar5;
                    }
                    if (z6) {
                        i25 = this.B;
                        f3 = this.C;
                        if (i25 == 1) {
                            androidx.constraintlayout.core.b bVarL11119 = cVar6.l();
                            bVarL11119.f8974d.g(gVar6, -1.0f);
                            bVarL11119.f8974d.g(gVar8, 1.0f);
                            bVarL11119.f8974d.g(gVar4, f3);
                            bVarL11119.f8974d.g(gVar3, -f3);
                            cVar6.c(bVarL11119);
                        } else {
                            androidx.constraintlayout.core.b bVarL111110 = cVar6.l();
                            bVarL111110.f8974d.g(gVar4, -1.0f);
                            bVarL111110.f8974d.g(gVar3, 1.0f);
                            bVarL111110.f8974d.g(gVar6, f3);
                            bVarL111110.f8974d.g(gVar8, -f3);
                            cVar6.c(bVarL111110);
                        }
                    }
                    if (cVar3.h()) {
                        e eVar111 = cVar3.f9168f.f9166d;
                        float radians13 = (float) Math.toRadians(this.E + 90.0f);
                        int iE13 = cVar3.e();
                        ConstraintAnchor$Type constraintAnchor$Type11119 = ConstraintAnchor$Type.LEFT;
                        androidx.constraintlayout.core.g gVarK11111111116 = cVar6.k(k(constraintAnchor$Type11119));
                        ConstraintAnchor$Type constraintAnchor$Type111110 = ConstraintAnchor$Type.TOP;
                        androidx.constraintlayout.core.g gVarK11111111117 = cVar6.k(k(constraintAnchor$Type111110));
                        ConstraintAnchor$Type constraintAnchor$Type111111 = ConstraintAnchor$Type.RIGHT;
                        androidx.constraintlayout.core.g gVarK11111111118 = cVar6.k(k(constraintAnchor$Type111111));
                        ConstraintAnchor$Type constraintAnchor$Type111112 = ConstraintAnchor$Type.BOTTOM;
                        androidx.constraintlayout.core.g gVarK11111111119 = cVar6.k(k(constraintAnchor$Type111112));
                        androidx.constraintlayout.core.g gVarK111111111110 = cVar6.k(eVar111.k(constraintAnchor$Type11119));
                        androidx.constraintlayout.core.g gVarK111111111111 = cVar6.k(eVar111.k(constraintAnchor$Type111110));
                        androidx.constraintlayout.core.g gVarK111111111112 = cVar6.k(eVar111.k(constraintAnchor$Type111111));
                        androidx.constraintlayout.core.g gVarK111111111113 = cVar6.k(eVar111.k(constraintAnchor$Type111112));
                        androidx.constraintlayout.core.b bVarL111111 = cVar6.l();
                        double d116 = radians13;
                        double dSin13 = Math.sin(d116);
                        double d117 = iE13;
                        bVarL111111.f8974d.g(gVarK111111111111, 0.5f);
                        bVarL111111.f8974d.g(gVarK111111111113, 0.5f);
                        bVarL111111.f8974d.g(gVarK11111111117, -0.5f);
                        bVarL111111.f8974d.g(gVarK11111111119, -0.5f);
                        bVarL111111.b = -((float) (dSin13 * d117));
                        cVar6.c(bVarL111111);
                        androidx.constraintlayout.core.b bVarL111112 = cVar6.l();
                        float fCos13 = (float) (Math.cos(d116) * d117);
                        bVarL111112.f8974d.g(gVarK111111111110, 0.5f);
                        bVarL111112.f8974d.g(gVarK111111111112, 0.5f);
                        bVarL111112.f8974d.g(gVarK11111111116, -0.5f);
                        bVarL111112.f8974d.g(gVarK11111111118, -0.5f);
                        bVarL111112.b = -fCos13;
                        cVar6.c(bVarL111112);
                    }
                    this.f9183l = false;
                    this.f9184m = false;
                }
                i19 = -1;
                if (z6) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                constraintWidget$DimensionBehaviour4 = this.U[0];
                constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                if (z8) {
                    i10 = 0;
                }
                cVar3 = this.Q;
                boolean z111113 = !cVar3.h();
                boolean z111114 = zArr4[0];
                boolean z111115 = zArr4[1];
                if (this.p != 2) {
                    cVar4 = cVar2;
                    gVar3 = gVarK;
                    gVar4 = gVarK2;
                    constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                    r19 = r12;
                    r3 = i8;
                    r4 = i7;
                    i20 = i17;
                } else {
                    cVar4 = cVar2;
                    gVar3 = gVarK;
                    gVar4 = gVarK2;
                    constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                    r19 = r12;
                    r3 = i8;
                    r4 = i7;
                    i20 = i17;
                }
                if (z) {
                    gVar5 = r32;
                    gVar6 = gVar;
                    gVar7 = gVar2;
                    i21 = 0;
                    i22 = 8;
                    i23 = 1;
                    i24 = 1;
                } else {
                    gVar5 = r32;
                    gVar6 = gVar;
                    gVar7 = gVar2;
                    i21 = 0;
                    i22 = 8;
                    i23 = 1;
                    i24 = 1;
                }
                if (this.q == 2) {
                    i24 = i21;
                }
                if (i24 != 0) {
                    gVar8 = gVar5;
                } else {
                    gVar8 = gVar5;
                }
                if (z6) {
                    i25 = this.B;
                    f3 = this.C;
                    if (i25 == 1) {
                        androidx.constraintlayout.core.b bVarL111113 = cVar6.l();
                        bVarL111113.f8974d.g(gVar6, -1.0f);
                        bVarL111113.f8974d.g(gVar8, 1.0f);
                        bVarL111113.f8974d.g(gVar4, f3);
                        bVarL111113.f8974d.g(gVar3, -f3);
                        cVar6.c(bVarL111113);
                    } else {
                        androidx.constraintlayout.core.b bVarL111114 = cVar6.l();
                        bVarL111114.f8974d.g(gVar4, -1.0f);
                        bVarL111114.f8974d.g(gVar3, 1.0f);
                        bVarL111114.f8974d.g(gVar6, f3);
                        bVarL111114.f8974d.g(gVar8, -f3);
                        cVar6.c(bVarL111114);
                    }
                }
                if (cVar3.h()) {
                    e eVar112 = cVar3.f9168f.f9166d;
                    float radians14 = (float) Math.toRadians(this.E + 90.0f);
                    int iE14 = cVar3.e();
                    ConstraintAnchor$Type constraintAnchor$Type111113 = ConstraintAnchor$Type.LEFT;
                    androidx.constraintlayout.core.g gVarK111111111114 = cVar6.k(k(constraintAnchor$Type111113));
                    ConstraintAnchor$Type constraintAnchor$Type111114 = ConstraintAnchor$Type.TOP;
                    androidx.constraintlayout.core.g gVarK111111111115 = cVar6.k(k(constraintAnchor$Type111114));
                    ConstraintAnchor$Type constraintAnchor$Type111115 = ConstraintAnchor$Type.RIGHT;
                    androidx.constraintlayout.core.g gVarK111111111116 = cVar6.k(k(constraintAnchor$Type111115));
                    ConstraintAnchor$Type constraintAnchor$Type111116 = ConstraintAnchor$Type.BOTTOM;
                    androidx.constraintlayout.core.g gVarK111111111117 = cVar6.k(k(constraintAnchor$Type111116));
                    androidx.constraintlayout.core.g gVarK111111111118 = cVar6.k(eVar112.k(constraintAnchor$Type111113));
                    androidx.constraintlayout.core.g gVarK111111111119 = cVar6.k(eVar112.k(constraintAnchor$Type111114));
                    androidx.constraintlayout.core.g gVarK1111111111110 = cVar6.k(eVar112.k(constraintAnchor$Type111115));
                    androidx.constraintlayout.core.g gVarK1111111111111 = cVar6.k(eVar112.k(constraintAnchor$Type111116));
                    androidx.constraintlayout.core.b bVarL111115 = cVar6.l();
                    double d118 = radians14;
                    double dSin14 = Math.sin(d118);
                    double d119 = iE14;
                    bVarL111115.f8974d.g(gVarK111111111119, 0.5f);
                    bVarL111115.f8974d.g(gVarK1111111111111, 0.5f);
                    bVarL111115.f8974d.g(gVarK111111111115, -0.5f);
                    bVarL111115.f8974d.g(gVarK111111111117, -0.5f);
                    bVarL111115.b = -((float) (dSin14 * d119));
                    cVar6.c(bVarL111115);
                    androidx.constraintlayout.core.b bVarL111116 = cVar6.l();
                    float fCos14 = (float) (Math.cos(d118) * d119);
                    bVarL111116.f8974d.g(gVarK111111111118, 0.5f);
                    bVarL111116.f8974d.g(gVarK1111111111110, 0.5f);
                    bVarL111116.f8974d.g(gVarK111111111114, -0.5f);
                    bVarL111116.f8974d.g(gVarK111111111116, -0.5f);
                    bVarL111116.b = -fCos14;
                    cVar6.c(bVarL111116);
                }
                this.f9183l = false;
                this.f9184m = false;
                cVar2 = cVar2;
                i16 = i13;
                z6 = true;
                i18 = i27;
                int[] iArr8 = this.u;
                iArr8[0] = i17;
                iArr8[1] = i18;
                if (z6) {
                    int i318 = this.B;
                    i19 = -1;
                    if (i318 != 0) {
                    }
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    constraintWidget$DimensionBehaviour4 = this.U[0];
                    constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (z8) {
                        i10 = 0;
                    }
                    cVar3 = this.Q;
                    boolean z111116 = !cVar3.h();
                    boolean z111117 = zArr4[0];
                    boolean z111118 = zArr4[1];
                    if (this.p != 2) {
                        cVar4 = cVar2;
                        gVar3 = gVarK;
                        gVar4 = gVarK2;
                        constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                        r19 = r12;
                        r3 = i8;
                        r4 = i7;
                        i20 = i17;
                    } else {
                        cVar4 = cVar2;
                        gVar3 = gVarK;
                        gVar4 = gVarK2;
                        constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                        r19 = r12;
                        r3 = i8;
                        r4 = i7;
                        i20 = i17;
                    }
                    if (z) {
                        gVar5 = r32;
                        gVar6 = gVar;
                        gVar7 = gVar2;
                        i21 = 0;
                        i22 = 8;
                        i23 = 1;
                        i24 = 1;
                    } else {
                        gVar5 = r32;
                        gVar6 = gVar;
                        gVar7 = gVar2;
                        i21 = 0;
                        i22 = 8;
                        i23 = 1;
                        i24 = 1;
                    }
                    if (this.q == 2) {
                        i24 = i21;
                    }
                    if (i24 != 0) {
                        gVar8 = gVar5;
                    } else {
                        gVar8 = gVar5;
                    }
                    if (z6) {
                        i25 = this.B;
                        f3 = this.C;
                        if (i25 == 1) {
                            androidx.constraintlayout.core.b bVarL111117 = cVar6.l();
                            bVarL111117.f8974d.g(gVar6, -1.0f);
                            bVarL111117.f8974d.g(gVar8, 1.0f);
                            bVarL111117.f8974d.g(gVar4, f3);
                            bVarL111117.f8974d.g(gVar3, -f3);
                            cVar6.c(bVarL111117);
                        } else {
                            androidx.constraintlayout.core.b bVarL111118 = cVar6.l();
                            bVarL111118.f8974d.g(gVar4, -1.0f);
                            bVarL111118.f8974d.g(gVar3, 1.0f);
                            bVarL111118.f8974d.g(gVar6, f3);
                            bVarL111118.f8974d.g(gVar8, -f3);
                            cVar6.c(bVarL111118);
                        }
                    }
                    if (cVar3.h()) {
                        e eVar113 = cVar3.f9168f.f9166d;
                        float radians15 = (float) Math.toRadians(this.E + 90.0f);
                        int iE15 = cVar3.e();
                        ConstraintAnchor$Type constraintAnchor$Type111117 = ConstraintAnchor$Type.LEFT;
                        androidx.constraintlayout.core.g gVarK1111111111112 = cVar6.k(k(constraintAnchor$Type111117));
                        ConstraintAnchor$Type constraintAnchor$Type111118 = ConstraintAnchor$Type.TOP;
                        androidx.constraintlayout.core.g gVarK1111111111113 = cVar6.k(k(constraintAnchor$Type111118));
                        ConstraintAnchor$Type constraintAnchor$Type111119 = ConstraintAnchor$Type.RIGHT;
                        androidx.constraintlayout.core.g gVarK1111111111114 = cVar6.k(k(constraintAnchor$Type111119));
                        ConstraintAnchor$Type constraintAnchor$Type1111110 = ConstraintAnchor$Type.BOTTOM;
                        androidx.constraintlayout.core.g gVarK1111111111115 = cVar6.k(k(constraintAnchor$Type1111110));
                        androidx.constraintlayout.core.g gVarK1111111111116 = cVar6.k(eVar113.k(constraintAnchor$Type111117));
                        androidx.constraintlayout.core.g gVarK1111111111117 = cVar6.k(eVar113.k(constraintAnchor$Type111118));
                        androidx.constraintlayout.core.g gVarK1111111111118 = cVar6.k(eVar113.k(constraintAnchor$Type111119));
                        androidx.constraintlayout.core.g gVarK1111111111119 = cVar6.k(eVar113.k(constraintAnchor$Type1111110));
                        androidx.constraintlayout.core.b bVarL111119 = cVar6.l();
                        double d1110 = radians15;
                        double dSin15 = Math.sin(d1110);
                        double d1111 = iE15;
                        bVarL111119.f8974d.g(gVarK1111111111117, 0.5f);
                        bVarL111119.f8974d.g(gVarK1111111111119, 0.5f);
                        bVarL111119.f8974d.g(gVarK1111111111113, -0.5f);
                        bVarL111119.f8974d.g(gVarK1111111111115, -0.5f);
                        bVarL111119.b = -((float) (dSin15 * d1111));
                        cVar6.c(bVarL111119);
                        androidx.constraintlayout.core.b bVarL1111110 = cVar6.l();
                        float fCos15 = (float) (Math.cos(d1110) * d1111);
                        bVarL1111110.f8974d.g(gVarK1111111111116, 0.5f);
                        bVarL1111110.f8974d.g(gVarK1111111111118, 0.5f);
                        bVarL1111110.f8974d.g(gVarK1111111111112, -0.5f);
                        bVarL1111110.f8974d.g(gVarK1111111111114, -0.5f);
                        bVarL1111110.b = -fCos15;
                        cVar6.c(bVarL1111110);
                    }
                    this.f9183l = false;
                    this.f9184m = false;
                }
                i19 = -1;
                if (z6) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                constraintWidget$DimensionBehaviour4 = this.U[0];
                constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                if (z8) {
                    i10 = 0;
                }
                cVar3 = this.Q;
                boolean z111119 = !cVar3.h();
                boolean z1111110 = zArr4[0];
                boolean z1111111 = zArr4[1];
                if (this.p != 2) {
                    cVar4 = cVar2;
                    gVar3 = gVarK;
                    gVar4 = gVarK2;
                    constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                    r19 = r12;
                    r3 = i8;
                    r4 = i7;
                    i20 = i17;
                } else {
                    cVar4 = cVar2;
                    gVar3 = gVarK;
                    gVar4 = gVarK2;
                    constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                    r19 = r12;
                    r3 = i8;
                    r4 = i7;
                    i20 = i17;
                }
                if (z) {
                    gVar5 = r32;
                    gVar6 = gVar;
                    gVar7 = gVar2;
                    i21 = 0;
                    i22 = 8;
                    i23 = 1;
                    i24 = 1;
                } else {
                    gVar5 = r32;
                    gVar6 = gVar;
                    gVar7 = gVar2;
                    i21 = 0;
                    i22 = 8;
                    i23 = 1;
                    i24 = 1;
                }
                if (this.q == 2) {
                    i24 = i21;
                }
                if (i24 != 0) {
                    gVar8 = gVar5;
                } else {
                    gVar8 = gVar5;
                }
                if (z6) {
                    i25 = this.B;
                    f3 = this.C;
                    if (i25 == 1) {
                        androidx.constraintlayout.core.b bVarL1111111 = cVar6.l();
                        bVarL1111111.f8974d.g(gVar6, -1.0f);
                        bVarL1111111.f8974d.g(gVar8, 1.0f);
                        bVarL1111111.f8974d.g(gVar4, f3);
                        bVarL1111111.f8974d.g(gVar3, -f3);
                        cVar6.c(bVarL1111111);
                    } else {
                        androidx.constraintlayout.core.b bVarL1111112 = cVar6.l();
                        bVarL1111112.f8974d.g(gVar4, -1.0f);
                        bVarL1111112.f8974d.g(gVar3, 1.0f);
                        bVarL1111112.f8974d.g(gVar6, f3);
                        bVarL1111112.f8974d.g(gVar8, -f3);
                        cVar6.c(bVarL1111112);
                    }
                }
                if (cVar3.h()) {
                    e eVar114 = cVar3.f9168f.f9166d;
                    float radians16 = (float) Math.toRadians(this.E + 90.0f);
                    int iE16 = cVar3.e();
                    ConstraintAnchor$Type constraintAnchor$Type1111111 = ConstraintAnchor$Type.LEFT;
                    androidx.constraintlayout.core.g gVarK11111111111110 = cVar6.k(k(constraintAnchor$Type1111111));
                    ConstraintAnchor$Type constraintAnchor$Type1111112 = ConstraintAnchor$Type.TOP;
                    androidx.constraintlayout.core.g gVarK11111111111111 = cVar6.k(k(constraintAnchor$Type1111112));
                    ConstraintAnchor$Type constraintAnchor$Type1111113 = ConstraintAnchor$Type.RIGHT;
                    androidx.constraintlayout.core.g gVarK11111111111112 = cVar6.k(k(constraintAnchor$Type1111113));
                    ConstraintAnchor$Type constraintAnchor$Type1111114 = ConstraintAnchor$Type.BOTTOM;
                    androidx.constraintlayout.core.g gVarK11111111111113 = cVar6.k(k(constraintAnchor$Type1111114));
                    androidx.constraintlayout.core.g gVarK11111111111114 = cVar6.k(eVar114.k(constraintAnchor$Type1111111));
                    androidx.constraintlayout.core.g gVarK11111111111115 = cVar6.k(eVar114.k(constraintAnchor$Type1111112));
                    androidx.constraintlayout.core.g gVarK11111111111116 = cVar6.k(eVar114.k(constraintAnchor$Type1111113));
                    androidx.constraintlayout.core.g gVarK11111111111117 = cVar6.k(eVar114.k(constraintAnchor$Type1111114));
                    androidx.constraintlayout.core.b bVarL1111113 = cVar6.l();
                    double d1112 = radians16;
                    double dSin16 = Math.sin(d1112);
                    double d1113 = iE16;
                    bVarL1111113.f8974d.g(gVarK11111111111115, 0.5f);
                    bVarL1111113.f8974d.g(gVarK11111111111117, 0.5f);
                    bVarL1111113.f8974d.g(gVarK11111111111111, -0.5f);
                    bVarL1111113.f8974d.g(gVarK11111111111113, -0.5f);
                    bVarL1111113.b = -((float) (dSin16 * d1113));
                    cVar6.c(bVarL1111113);
                    androidx.constraintlayout.core.b bVarL1111114 = cVar6.l();
                    float fCos16 = (float) (Math.cos(d1112) * d1113);
                    bVarL1111114.f8974d.g(gVarK11111111111114, 0.5f);
                    bVarL1111114.f8974d.g(gVarK11111111111116, 0.5f);
                    bVarL1111114.f8974d.g(gVarK11111111111110, -0.5f);
                    bVarL1111114.f8974d.g(gVarK11111111111112, -0.5f);
                    bVarL1111114.b = -fCos16;
                    cVar6.c(bVarL1111114);
                }
                this.f9183l = false;
                this.f9184m = false;
            }
            z6 = false;
            int[] iArr9 = this.u;
            iArr9[0] = i17;
            iArr9[1] = i18;
            if (z6) {
                int i319 = this.B;
                i19 = -1;
                if (i319 != 0) {
                }
                if (z6) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                constraintWidget$DimensionBehaviour4 = this.U[0];
                constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                if (z8) {
                    i10 = 0;
                }
                cVar3 = this.Q;
                boolean z1111112 = !cVar3.h();
                boolean z1111113 = zArr4[0];
                boolean z1111114 = zArr4[1];
                if (this.p != 2) {
                    cVar4 = cVar2;
                    gVar3 = gVarK;
                    gVar4 = gVarK2;
                    constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                    r19 = r12;
                    r3 = i8;
                    r4 = i7;
                    i20 = i17;
                } else {
                    cVar4 = cVar2;
                    gVar3 = gVarK;
                    gVar4 = gVarK2;
                    constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                    r19 = r12;
                    r3 = i8;
                    r4 = i7;
                    i20 = i17;
                }
                if (z) {
                    gVar5 = r32;
                    gVar6 = gVar;
                    gVar7 = gVar2;
                    i21 = 0;
                    i22 = 8;
                    i23 = 1;
                    i24 = 1;
                } else {
                    gVar5 = r32;
                    gVar6 = gVar;
                    gVar7 = gVar2;
                    i21 = 0;
                    i22 = 8;
                    i23 = 1;
                    i24 = 1;
                }
                if (this.q == 2) {
                    i24 = i21;
                }
                if (i24 != 0) {
                    gVar8 = gVar5;
                } else {
                    gVar8 = gVar5;
                }
                if (z6) {
                    i25 = this.B;
                    f3 = this.C;
                    if (i25 == 1) {
                        androidx.constraintlayout.core.b bVarL1111115 = cVar6.l();
                        bVarL1111115.f8974d.g(gVar6, -1.0f);
                        bVarL1111115.f8974d.g(gVar8, 1.0f);
                        bVarL1111115.f8974d.g(gVar4, f3);
                        bVarL1111115.f8974d.g(gVar3, -f3);
                        cVar6.c(bVarL1111115);
                    } else {
                        androidx.constraintlayout.core.b bVarL1111116 = cVar6.l();
                        bVarL1111116.f8974d.g(gVar4, -1.0f);
                        bVarL1111116.f8974d.g(gVar3, 1.0f);
                        bVarL1111116.f8974d.g(gVar6, f3);
                        bVarL1111116.f8974d.g(gVar8, -f3);
                        cVar6.c(bVarL1111116);
                    }
                }
                if (cVar3.h()) {
                    e eVar115 = cVar3.f9168f.f9166d;
                    float radians17 = (float) Math.toRadians(this.E + 90.0f);
                    int iE17 = cVar3.e();
                    ConstraintAnchor$Type constraintAnchor$Type1111115 = ConstraintAnchor$Type.LEFT;
                    androidx.constraintlayout.core.g gVarK11111111111118 = cVar6.k(k(constraintAnchor$Type1111115));
                    ConstraintAnchor$Type constraintAnchor$Type1111116 = ConstraintAnchor$Type.TOP;
                    androidx.constraintlayout.core.g gVarK11111111111119 = cVar6.k(k(constraintAnchor$Type1111116));
                    ConstraintAnchor$Type constraintAnchor$Type1111117 = ConstraintAnchor$Type.RIGHT;
                    androidx.constraintlayout.core.g gVarK111111111111110 = cVar6.k(k(constraintAnchor$Type1111117));
                    ConstraintAnchor$Type constraintAnchor$Type1111118 = ConstraintAnchor$Type.BOTTOM;
                    androidx.constraintlayout.core.g gVarK111111111111111 = cVar6.k(k(constraintAnchor$Type1111118));
                    androidx.constraintlayout.core.g gVarK111111111111112 = cVar6.k(eVar115.k(constraintAnchor$Type1111115));
                    androidx.constraintlayout.core.g gVarK111111111111113 = cVar6.k(eVar115.k(constraintAnchor$Type1111116));
                    androidx.constraintlayout.core.g gVarK111111111111114 = cVar6.k(eVar115.k(constraintAnchor$Type1111117));
                    androidx.constraintlayout.core.g gVarK111111111111115 = cVar6.k(eVar115.k(constraintAnchor$Type1111118));
                    androidx.constraintlayout.core.b bVarL1111117 = cVar6.l();
                    double d1114 = radians17;
                    double dSin17 = Math.sin(d1114);
                    double d1115 = iE17;
                    bVarL1111117.f8974d.g(gVarK111111111111113, 0.5f);
                    bVarL1111117.f8974d.g(gVarK111111111111115, 0.5f);
                    bVarL1111117.f8974d.g(gVarK11111111111119, -0.5f);
                    bVarL1111117.f8974d.g(gVarK111111111111111, -0.5f);
                    bVarL1111117.b = -((float) (dSin17 * d1115));
                    cVar6.c(bVarL1111117);
                    androidx.constraintlayout.core.b bVarL1111118 = cVar6.l();
                    float fCos17 = (float) (Math.cos(d1114) * d1115);
                    bVarL1111118.f8974d.g(gVarK111111111111112, 0.5f);
                    bVarL1111118.f8974d.g(gVarK111111111111114, 0.5f);
                    bVarL1111118.f8974d.g(gVarK11111111111118, -0.5f);
                    bVarL1111118.f8974d.g(gVarK111111111111110, -0.5f);
                    bVarL1111118.b = -fCos17;
                    cVar6.c(bVarL1111118);
                }
                this.f9183l = false;
                this.f9184m = false;
            }
            i19 = -1;
            if (z6) {
                z7 = false;
            } else {
                z7 = false;
            }
            constraintWidget$DimensionBehaviour4 = this.U[0];
            constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                z8 = false;
            } else {
                z8 = false;
            }
            if (z8) {
                i10 = 0;
            }
            cVar3 = this.Q;
            boolean z1111115 = !cVar3.h();
            boolean z1111116 = zArr4[0];
            boolean z1111117 = zArr4[1];
            if (this.p != 2) {
                cVar4 = cVar2;
                gVar3 = gVarK;
                gVar4 = gVarK2;
                constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                r19 = r12;
                r3 = i8;
                r4 = i7;
                i20 = i17;
            } else {
                cVar4 = cVar2;
                gVar3 = gVarK;
                gVar4 = gVarK2;
                constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                r19 = r12;
                r3 = i8;
                r4 = i7;
                i20 = i17;
            }
            if (z) {
                gVar5 = r32;
                gVar6 = gVar;
                gVar7 = gVar2;
                i21 = 0;
                i22 = 8;
                i23 = 1;
                i24 = 1;
            } else {
                gVar5 = r32;
                gVar6 = gVar;
                gVar7 = gVar2;
                i21 = 0;
                i22 = 8;
                i23 = 1;
                i24 = 1;
            }
            if (this.q == 2) {
                i24 = i21;
            }
            if (i24 != 0) {
                gVar8 = gVar5;
            } else {
                gVar8 = gVar5;
            }
            if (z6) {
                i25 = this.B;
                f3 = this.C;
                if (i25 == 1) {
                    androidx.constraintlayout.core.b bVarL1111119 = cVar6.l();
                    bVarL1111119.f8974d.g(gVar6, -1.0f);
                    bVarL1111119.f8974d.g(gVar8, 1.0f);
                    bVarL1111119.f8974d.g(gVar4, f3);
                    bVarL1111119.f8974d.g(gVar3, -f3);
                    cVar6.c(bVarL1111119);
                } else {
                    androidx.constraintlayout.core.b bVarL11111110 = cVar6.l();
                    bVarL11111110.f8974d.g(gVar4, -1.0f);
                    bVarL11111110.f8974d.g(gVar3, 1.0f);
                    bVarL11111110.f8974d.g(gVar6, f3);
                    bVarL11111110.f8974d.g(gVar8, -f3);
                    cVar6.c(bVarL11111110);
                }
            }
            if (cVar3.h()) {
                e eVar116 = cVar3.f9168f.f9166d;
                float radians18 = (float) Math.toRadians(this.E + 90.0f);
                int iE18 = cVar3.e();
                ConstraintAnchor$Type constraintAnchor$Type1111119 = ConstraintAnchor$Type.LEFT;
                androidx.constraintlayout.core.g gVarK111111111111116 = cVar6.k(k(constraintAnchor$Type1111119));
                ConstraintAnchor$Type constraintAnchor$Type11111110 = ConstraintAnchor$Type.TOP;
                androidx.constraintlayout.core.g gVarK111111111111117 = cVar6.k(k(constraintAnchor$Type11111110));
                ConstraintAnchor$Type constraintAnchor$Type11111111 = ConstraintAnchor$Type.RIGHT;
                androidx.constraintlayout.core.g gVarK111111111111118 = cVar6.k(k(constraintAnchor$Type11111111));
                ConstraintAnchor$Type constraintAnchor$Type11111112 = ConstraintAnchor$Type.BOTTOM;
                androidx.constraintlayout.core.g gVarK111111111111119 = cVar6.k(k(constraintAnchor$Type11111112));
                androidx.constraintlayout.core.g gVarK1111111111111110 = cVar6.k(eVar116.k(constraintAnchor$Type1111119));
                androidx.constraintlayout.core.g gVarK1111111111111111 = cVar6.k(eVar116.k(constraintAnchor$Type11111110));
                androidx.constraintlayout.core.g gVarK1111111111111112 = cVar6.k(eVar116.k(constraintAnchor$Type11111111));
                androidx.constraintlayout.core.g gVarK1111111111111113 = cVar6.k(eVar116.k(constraintAnchor$Type11111112));
                androidx.constraintlayout.core.b bVarL11111111 = cVar6.l();
                double d1116 = radians18;
                double dSin18 = Math.sin(d1116);
                double d1117 = iE18;
                bVarL11111111.f8974d.g(gVarK1111111111111111, 0.5f);
                bVarL11111111.f8974d.g(gVarK1111111111111113, 0.5f);
                bVarL11111111.f8974d.g(gVarK111111111111117, -0.5f);
                bVarL11111111.f8974d.g(gVarK111111111111119, -0.5f);
                bVarL11111111.b = -((float) (dSin18 * d1117));
                cVar6.c(bVarL11111111);
                androidx.constraintlayout.core.b bVarL11111112 = cVar6.l();
                float fCos18 = (float) (Math.cos(d1116) * d1117);
                bVarL11111112.f8974d.g(gVarK1111111111111110, 0.5f);
                bVarL11111112.f8974d.g(gVarK1111111111111112, 0.5f);
                bVarL11111112.f8974d.g(gVarK111111111111116, -0.5f);
                bVarL11111112.f8974d.g(gVarK111111111111118, -0.5f);
                bVarL11111112.b = -fCos18;
                cVar6.c(bVarL11111112);
            }
            this.f9183l = false;
            this.f9184m = false;
        }
        gVar = gVarK4;
        gVar2 = gVarK5;
        i16 = i13;
        i17 = i14;
        i18 = i15;
        z6 = false;
        int[] iArr10 = this.u;
        iArr10[0] = i17;
        iArr10[1] = i18;
        if (z6) {
            int i3110 = this.B;
            i19 = -1;
            if (i3110 != 0) {
            }
            if (z6) {
                z7 = false;
            } else {
                z7 = false;
            }
            constraintWidget$DimensionBehaviour4 = this.U[0];
            constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                z8 = false;
            } else {
                z8 = false;
            }
            if (z8) {
                i10 = 0;
            }
            cVar3 = this.Q;
            boolean z1111118 = !cVar3.h();
            boolean z1111119 = zArr4[0];
            boolean z11111110 = zArr4[1];
            if (this.p != 2) {
                cVar4 = cVar2;
                gVar3 = gVarK;
                gVar4 = gVarK2;
                constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                r19 = r12;
                r3 = i8;
                r4 = i7;
                i20 = i17;
            } else {
                cVar4 = cVar2;
                gVar3 = gVarK;
                gVar4 = gVarK2;
                constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
                r19 = r12;
                r3 = i8;
                r4 = i7;
                i20 = i17;
            }
            if (z) {
                gVar5 = r32;
                gVar6 = gVar;
                gVar7 = gVar2;
                i21 = 0;
                i22 = 8;
                i23 = 1;
                i24 = 1;
            } else {
                gVar5 = r32;
                gVar6 = gVar;
                gVar7 = gVar2;
                i21 = 0;
                i22 = 8;
                i23 = 1;
                i24 = 1;
            }
            if (this.q == 2) {
                i24 = i21;
            }
            if (i24 != 0) {
                gVar8 = gVar5;
            } else {
                gVar8 = gVar5;
            }
            if (z6) {
                i25 = this.B;
                f3 = this.C;
                if (i25 == 1) {
                    androidx.constraintlayout.core.b bVarL11111113 = cVar6.l();
                    bVarL11111113.f8974d.g(gVar6, -1.0f);
                    bVarL11111113.f8974d.g(gVar8, 1.0f);
                    bVarL11111113.f8974d.g(gVar4, f3);
                    bVarL11111113.f8974d.g(gVar3, -f3);
                    cVar6.c(bVarL11111113);
                } else {
                    androidx.constraintlayout.core.b bVarL11111114 = cVar6.l();
                    bVarL11111114.f8974d.g(gVar4, -1.0f);
                    bVarL11111114.f8974d.g(gVar3, 1.0f);
                    bVarL11111114.f8974d.g(gVar6, f3);
                    bVarL11111114.f8974d.g(gVar8, -f3);
                    cVar6.c(bVarL11111114);
                }
            }
            if (cVar3.h()) {
                e eVar117 = cVar3.f9168f.f9166d;
                float radians19 = (float) Math.toRadians(this.E + 90.0f);
                int iE19 = cVar3.e();
                ConstraintAnchor$Type constraintAnchor$Type11111113 = ConstraintAnchor$Type.LEFT;
                androidx.constraintlayout.core.g gVarK1111111111111114 = cVar6.k(k(constraintAnchor$Type11111113));
                ConstraintAnchor$Type constraintAnchor$Type11111114 = ConstraintAnchor$Type.TOP;
                androidx.constraintlayout.core.g gVarK1111111111111115 = cVar6.k(k(constraintAnchor$Type11111114));
                ConstraintAnchor$Type constraintAnchor$Type11111115 = ConstraintAnchor$Type.RIGHT;
                androidx.constraintlayout.core.g gVarK1111111111111116 = cVar6.k(k(constraintAnchor$Type11111115));
                ConstraintAnchor$Type constraintAnchor$Type11111116 = ConstraintAnchor$Type.BOTTOM;
                androidx.constraintlayout.core.g gVarK1111111111111117 = cVar6.k(k(constraintAnchor$Type11111116));
                androidx.constraintlayout.core.g gVarK1111111111111118 = cVar6.k(eVar117.k(constraintAnchor$Type11111113));
                androidx.constraintlayout.core.g gVarK1111111111111119 = cVar6.k(eVar117.k(constraintAnchor$Type11111114));
                androidx.constraintlayout.core.g gVarK11111111111111110 = cVar6.k(eVar117.k(constraintAnchor$Type11111115));
                androidx.constraintlayout.core.g gVarK11111111111111111 = cVar6.k(eVar117.k(constraintAnchor$Type11111116));
                androidx.constraintlayout.core.b bVarL11111115 = cVar6.l();
                double d1118 = radians19;
                double dSin19 = Math.sin(d1118);
                double d1119 = iE19;
                bVarL11111115.f8974d.g(gVarK1111111111111119, 0.5f);
                bVarL11111115.f8974d.g(gVarK11111111111111111, 0.5f);
                bVarL11111115.f8974d.g(gVarK1111111111111115, -0.5f);
                bVarL11111115.f8974d.g(gVarK1111111111111117, -0.5f);
                bVarL11111115.b = -((float) (dSin19 * d1119));
                cVar6.c(bVarL11111115);
                androidx.constraintlayout.core.b bVarL11111116 = cVar6.l();
                float fCos19 = (float) (Math.cos(d1118) * d1119);
                bVarL11111116.f8974d.g(gVarK1111111111111118, 0.5f);
                bVarL11111116.f8974d.g(gVarK11111111111111110, 0.5f);
                bVarL11111116.f8974d.g(gVarK1111111111111114, -0.5f);
                bVarL11111116.f8974d.g(gVarK1111111111111116, -0.5f);
                bVarL11111116.b = -fCos19;
                cVar6.c(bVarL11111116);
            }
            this.f9183l = false;
            this.f9184m = false;
        }
        i19 = -1;
        if (z6) {
            z7 = false;
        } else {
            z7 = false;
        }
        constraintWidget$DimensionBehaviour4 = this.U[0];
        constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
        if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
            z8 = false;
        } else {
            z8 = false;
        }
        if (z8) {
            i10 = 0;
        }
        cVar3 = this.Q;
        boolean z11111111 = !cVar3.h();
        boolean z11111112 = zArr4[0];
        boolean z11111113 = zArr4[1];
        if (this.p != 2) {
            cVar4 = cVar2;
            gVar3 = gVarK;
            gVar4 = gVarK2;
            constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
            r19 = r12;
            r3 = i8;
            r4 = i7;
            i20 = i17;
        } else {
            cVar4 = cVar2;
            gVar3 = gVarK;
            gVar4 = gVarK2;
            constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour5;
            r19 = r12;
            r3 = i8;
            r4 = i7;
            i20 = i17;
        }
        if (z) {
            gVar5 = r32;
            gVar6 = gVar;
            gVar7 = gVar2;
            i21 = 0;
            i22 = 8;
            i23 = 1;
            i24 = 1;
        } else {
            gVar5 = r32;
            gVar6 = gVar;
            gVar7 = gVar2;
            i21 = 0;
            i22 = 8;
            i23 = 1;
            i24 = 1;
        }
        if (this.q == 2) {
            i24 = i21;
        }
        if (i24 != 0) {
            gVar8 = gVar5;
        } else {
            gVar8 = gVar5;
        }
        if (z6) {
            i25 = this.B;
            f3 = this.C;
            if (i25 == 1) {
                androidx.constraintlayout.core.b bVarL11111117 = cVar6.l();
                bVarL11111117.f8974d.g(gVar6, -1.0f);
                bVarL11111117.f8974d.g(gVar8, 1.0f);
                bVarL11111117.f8974d.g(gVar4, f3);
                bVarL11111117.f8974d.g(gVar3, -f3);
                cVar6.c(bVarL11111117);
            } else {
                androidx.constraintlayout.core.b bVarL11111118 = cVar6.l();
                bVarL11111118.f8974d.g(gVar4, -1.0f);
                bVarL11111118.f8974d.g(gVar3, 1.0f);
                bVarL11111118.f8974d.g(gVar6, f3);
                bVarL11111118.f8974d.g(gVar8, -f3);
                cVar6.c(bVarL11111118);
            }
        }
        if (cVar3.h()) {
            e eVar118 = cVar3.f9168f.f9166d;
            float radians110 = (float) Math.toRadians(this.E + 90.0f);
            int iE110 = cVar3.e();
            ConstraintAnchor$Type constraintAnchor$Type11111117 = ConstraintAnchor$Type.LEFT;
            androidx.constraintlayout.core.g gVarK11111111111111112 = cVar6.k(k(constraintAnchor$Type11111117));
            ConstraintAnchor$Type constraintAnchor$Type11111118 = ConstraintAnchor$Type.TOP;
            androidx.constraintlayout.core.g gVarK11111111111111113 = cVar6.k(k(constraintAnchor$Type11111118));
            ConstraintAnchor$Type constraintAnchor$Type11111119 = ConstraintAnchor$Type.RIGHT;
            androidx.constraintlayout.core.g gVarK11111111111111114 = cVar6.k(k(constraintAnchor$Type11111119));
            ConstraintAnchor$Type constraintAnchor$Type111111110 = ConstraintAnchor$Type.BOTTOM;
            androidx.constraintlayout.core.g gVarK11111111111111115 = cVar6.k(k(constraintAnchor$Type111111110));
            androidx.constraintlayout.core.g gVarK11111111111111116 = cVar6.k(eVar118.k(constraintAnchor$Type11111117));
            androidx.constraintlayout.core.g gVarK11111111111111117 = cVar6.k(eVar118.k(constraintAnchor$Type11111118));
            androidx.constraintlayout.core.g gVarK11111111111111118 = cVar6.k(eVar118.k(constraintAnchor$Type11111119));
            androidx.constraintlayout.core.g gVarK11111111111111119 = cVar6.k(eVar118.k(constraintAnchor$Type111111110));
            androidx.constraintlayout.core.b bVarL11111119 = cVar6.l();
            double d11110 = radians110;
            double dSin110 = Math.sin(d11110);
            double d11111 = iE110;
            bVarL11111119.f8974d.g(gVarK11111111111111117, 0.5f);
            bVarL11111119.f8974d.g(gVarK11111111111111119, 0.5f);
            bVarL11111119.f8974d.g(gVarK11111111111111113, -0.5f);
            bVarL11111119.f8974d.g(gVarK11111111111111115, -0.5f);
            bVarL11111119.b = -((float) (dSin110 * d11111));
            cVar6.c(bVarL11111119);
            androidx.constraintlayout.core.b bVarL111111110 = cVar6.l();
            float fCos110 = (float) (Math.cos(d11110) * d11111);
            bVarL111111110.f8974d.g(gVarK11111111111111116, 0.5f);
            bVarL111111110.f8974d.g(gVarK11111111111111118, 0.5f);
            bVarL111111110.f8974d.g(gVarK11111111111111112, -0.5f);
            bVarL111111110.f8974d.g(gVarK11111111111111114, -0.5f);
            bVarL111111110.b = -fCos110;
            cVar6.c(bVarL111111110);
        }
        this.f9183l = false;
        this.f9184m = false;
    }

    public boolean d() {
        return this.i0 != 8;
    }

    /* JADX WARN: Code duplicated, block: B:221:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:223:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:230:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:232:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:241:0x041c  */
    /* JADX WARN: Code duplicated, block: B:258:0x044f  */
    /* JADX WARN: Code duplicated, block: B:260:0x0455  */
    /* JADX WARN: Code duplicated, block: B:271:0x046a  */
    /* JADX WARN: Code duplicated, block: B:276:0x0474  */
    /* JADX WARN: Code duplicated, block: B:278:0x0478  */
    /* JADX WARN: Code duplicated, block: B:279:0x047a  */
    /* JADX WARN: Code duplicated, block: B:282:0x0482  */
    /* JADX WARN: Code duplicated, block: B:288:0x0490 A[PHI: r0
  0x0490: PHI (r0v16 int) = (r0v15 int), (r0v20 int), (r0v20 int), (r0v20 int) binds: [B:281:0x0480, B:283:0x0486, B:284:0x0488, B:286:0x048c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:291:0x04a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:292:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:293:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:295:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:304:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:338:0x0520  */
    public final void e(androidx.constraintlayout.core.c cVar, boolean z, boolean z2, boolean z3, boolean z4, androidx.constraintlayout.core.g gVar, androidx.constraintlayout.core.g gVar2, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour, boolean z5, c cVar2, c cVar3, int i2, int i3, int i4, int i5, float f2, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, int i6, int i7, int i8, int i9, float f3, boolean z11) {
        int iMin;
        int i10;
        int i11;
        boolean z12;
        androidx.constraintlayout.core.g gVarK;
        androidx.constraintlayout.core.g gVarK2;
        c cVar4;
        androidx.constraintlayout.core.g gVar3;
        int i12;
        int i13;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        e eVar;
        boolean z17;
        int iMin2;
        boolean z18;
        int i14;
        int iE;
        int i15;
        int i16;
        HashSet hashSet;
        boolean z19;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        boolean z20;
        boolean z21;
        int i23;
        cVar = cVar;
        int i24 = i8;
        int i25 = i9;
        androidx.constraintlayout.core.g gVarK3 = cVar.k(cVar2);
        androidx.constraintlayout.core.g gVarK4 = cVar.k(cVar3);
        androidx.constraintlayout.core.g gVarK5 = cVar.k(cVar2.f9168f);
        androidx.constraintlayout.core.g gVarK6 = cVar.k(cVar3.f9168f);
        boolean zH = cVar2.h();
        boolean zH2 = cVar3.h();
        boolean zH3 = this.Q.h();
        int i26 = zH2 ? (zH ? 1 : 0) + 1 : zH ? 1 : 0;
        if (zH3) {
            i26++;
        }
        int i27 = i26;
        int i28 = z6 ? 3 : i6;
        int iOrdinal = constraintWidget$DimensionBehaviour.ordinal();
        boolean z22 = (iOrdinal == 0 || iOrdinal == 1 || iOrdinal != 2 || i28 == 4) ? false : true;
        int i29 = this.f9179h;
        if (i29 != -1 && z) {
            this.f9179h = -1;
            i3 = i29;
            z22 = false;
        }
        int i30 = this.f9180i;
        if (i30 == -1 || z) {
            i30 = i3;
        } else {
            this.f9180i = -1;
            z22 = false;
        }
        int i31 = i30;
        if (this.i0 == 8) {
            z22 = false;
            iMin = 0;
        } else {
            iMin = i31;
        }
        if (z11) {
            if (!zH && !zH2 && !zH3) {
                cVar.d(gVarK3, i2);
            } else if (zH && !zH2) {
                i10 = 8;
                cVar.e(gVarK3, gVarK5, cVar2.e(), 8);
            }
            i10 = 8;
        } else {
            i10 = 8;
        }
        if (z22 != 0) {
            if (i27 == 2 || z6 || !(i28 == 1 || i28 == 0)) {
                if (i24 == -2) {
                    i24 = iMin;
                }
                if (i25 == -2) {
                    i25 = iMin;
                }
                if (iMin > 0 && i28 != 1) {
                    iMin = 0;
                }
                if (i24 > 0) {
                    cVar.f(gVarK4, gVarK3, i24, 8);
                    iMin = Math.max(iMin, i24);
                }
                if (i25 > 0) {
                    if (!z2 || i28 != 1) {
                        cVar.g(gVarK4, gVarK3, i25, 8);
                    }
                    iMin = Math.min(iMin, i25);
                }
                if (i28 == 1) {
                    if (z2) {
                        cVar.e(gVarK4, gVarK3, iMin, 8);
                    } else if (z8) {
                        cVar.e(gVarK4, gVarK3, iMin, 5);
                        cVar.g(gVarK4, gVarK3, iMin, 8);
                    } else {
                        cVar.e(gVarK4, gVarK3, iMin, 5);
                        cVar.g(gVarK4, gVarK3, iMin, 8);
                    }
                } else if (i28 == 2) {
                    ConstraintAnchor$Type constraintAnchor$Type = cVar2.f9167e;
                    ConstraintAnchor$Type constraintAnchor$Type2 = ConstraintAnchor$Type.TOP;
                    if (constraintAnchor$Type == constraintAnchor$Type2 || constraintAnchor$Type == ConstraintAnchor$Type.BOTTOM) {
                        gVarK = cVar.k(this.V.k(constraintAnchor$Type2));
                        gVarK2 = cVar.k(this.V.k(ConstraintAnchor$Type.BOTTOM));
                    } else {
                        gVarK = cVar.k(this.V.k(ConstraintAnchor$Type.LEFT));
                        gVarK2 = cVar.k(this.V.k(ConstraintAnchor$Type.RIGHT));
                    }
                    androidx.constraintlayout.core.b bVarL = cVar.l();
                    int i32 = i24;
                    bVarL.f8974d.g(gVarK4, -1.0f);
                    bVarL.f8974d.g(gVarK3, 1.0f);
                    bVarL.f8974d.g(gVarK2, f3);
                    bVarL.f8974d.g(gVarK, -f3);
                    cVar.c(bVarL);
                    if (z2) {
                        z22 = false;
                    }
                    z12 = z4;
                    i11 = i32;
                } else {
                    i11 = i24;
                    z12 = true;
                }
            } else {
                int iMax = Math.max(i24, iMin);
                if (i25 > 0) {
                    iMax = Math.min(i25, iMax);
                }
                cVar.e(gVarK4, gVarK3, iMax, 8);
                z12 = z4;
                i11 = i24;
                z22 = false;
            }
            if (z11 || z8) {
                boolean z23 = z12;
                if (i27 >= 2 && z2 && z23) {
                    cVar.f(gVarK3, gVar, 0, 8);
                    c cVar5 = this.N;
                    boolean z24 = z || cVar5.f9168f == null;
                    if (!z && (cVar4 = cVar5.f9168f) != null) {
                        e eVar2 = cVar4.f9166d;
                        if (eVar2.Y != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = eVar2.U;
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[0];
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                            if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3 && constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour3) {
                                z24 = true;
                            } else {
                                z24 = false;
                            }
                        } else {
                            z24 = false;
                        }
                    }
                    if (z24) {
                        cVar.f(gVar2, gVarK4, 0, 8);
                        return;
                    }
                    return;
                }
                return;
            }
            if (zH || zH2 || zH3) {
                if (zH && !zH2) {
                    cVar3 = cVar3;
                    gVarK4 = gVarK4;
                    z12 = z12;
                    gVar3 = gVarK6;
                    z17 = z2;
                    i23 = (z2 && (cVar2.f9168f.f9166d instanceof a)) ? 8 : 5;
                } else if (zH || !zH2) {
                    gVar3 = gVarK6;
                    if (zH && zH2) {
                        e eVar3 = cVar2.f9168f.f9166d;
                        e eVar4 = cVar3.f9168f.f9166d;
                        z12 = z12;
                        e eVar5 = this.V;
                        int i33 = 6;
                        if (z22) {
                            if (i28 == 0) {
                                if (i25 != 0 || i11 != 0) {
                                    i21 = 5;
                                    i22 = 5;
                                    z20 = true;
                                    z21 = false;
                                    z14 = true;
                                } else if (gVarK5.f8996f && gVar3.f8996f) {
                                    cVar.e(gVarK3, gVarK5, cVar2.e(), 8);
                                    cVar.e(gVarK4, gVar3, -cVar3.e(), 8);
                                    return;
                                } else {
                                    i21 = 8;
                                    i22 = 8;
                                    z20 = false;
                                    z21 = true;
                                    z14 = false;
                                }
                                if ((eVar3 instanceof a) || (eVar4 instanceof a)) {
                                    i12 = i21;
                                    gVarK5 = gVarK5;
                                    cVar = cVar;
                                    i28 = i28;
                                    gVarK3 = gVarK3;
                                    gVarK4 = gVarK4;
                                    i33 = 6;
                                    z15 = z21;
                                    gVar2 = gVar2;
                                    z13 = z20;
                                    i13 = 4;
                                } else {
                                    i12 = i21;
                                    gVarK5 = gVarK5;
                                    cVar = cVar;
                                    gVarK3 = gVarK3;
                                    gVarK4 = gVarK4;
                                    i33 = 6;
                                    z15 = z21;
                                    z13 = z20;
                                    i13 = i22;
                                    i28 = i28;
                                    gVar2 = gVar2;
                                }
                            } else {
                                if (i28 == 2) {
                                    if ((eVar3 instanceof a) || (eVar4 instanceof a)) {
                                        i12 = 5;
                                    } else {
                                        cVar = cVar;
                                        i28 = i28;
                                        gVarK3 = gVarK3;
                                        gVarK4 = gVarK4;
                                        gVarK5 = gVarK5;
                                        i33 = 6;
                                        i12 = 5;
                                        i13 = 5;
                                    }
                                    z13 = true;
                                    z14 = true;
                                    z15 = false;
                                    gVar2 = gVar2;
                                } else if (i28 == 1) {
                                    i12 = 8;
                                } else if (i28 == 3) {
                                    i28 = i28;
                                    if (this.B == -1) {
                                        if (z9) {
                                            cVar = cVar;
                                            gVar2 = gVar2;
                                            gVarK3 = gVarK3;
                                            gVarK4 = gVarK4;
                                            gVarK5 = gVarK5;
                                            i33 = z2 ? 5 : 4;
                                        } else {
                                            cVar = cVar;
                                            gVar2 = gVar2;
                                            gVarK3 = gVarK3;
                                            gVarK4 = gVarK4;
                                            gVarK5 = gVarK5;
                                            i33 = 8;
                                        }
                                        i12 = 8;
                                    } else {
                                        if (z6) {
                                            if (i7 == 2 || i7 == 1) {
                                                i19 = 5;
                                                i20 = 4;
                                            } else {
                                                i19 = 8;
                                                i20 = 5;
                                            }
                                            i13 = i20;
                                            z13 = true;
                                            z14 = true;
                                            z15 = true;
                                        } else {
                                            if (i25 > 0) {
                                                cVar = cVar;
                                                gVar2 = gVar2;
                                                gVarK3 = gVarK3;
                                                gVarK4 = gVarK4;
                                                gVarK5 = gVarK5;
                                                i33 = 6;
                                                i12 = 5;
                                            } else if (i25 != 0 || i11 != 0) {
                                                cVar = cVar;
                                                gVar2 = gVar2;
                                                gVarK3 = gVarK3;
                                                gVarK4 = gVarK4;
                                                gVarK5 = gVarK5;
                                                i33 = 6;
                                                i12 = 5;
                                                i13 = 4;
                                            } else if (z9) {
                                                i19 = (eVar3 == eVar5 || eVar4 == eVar5) ? 5 : 4;
                                                i13 = 4;
                                                z13 = true;
                                                z14 = true;
                                                z15 = true;
                                            } else {
                                                cVar = cVar;
                                                gVar2 = gVar2;
                                                gVarK3 = gVarK3;
                                                gVarK4 = gVarK4;
                                                gVarK5 = gVarK5;
                                                i33 = 6;
                                                i12 = 5;
                                                i13 = 8;
                                            }
                                            z13 = true;
                                            z14 = true;
                                            z15 = true;
                                        }
                                        i12 = i19;
                                        cVar = cVar;
                                    }
                                    i13 = 5;
                                    z13 = true;
                                    z14 = true;
                                    z15 = true;
                                } else {
                                    i12 = 5;
                                    i13 = 4;
                                    z13 = false;
                                    z14 = false;
                                }
                                i13 = 4;
                                z13 = true;
                                z14 = true;
                                z15 = false;
                                gVar2 = gVar2;
                            }
                            if (z14 || gVarK5 != gVar3 || eVar3 == eVar5) {
                                z16 = true;
                            } else {
                                z14 = false;
                                z16 = false;
                            }
                            if (z13) {
                                if (z22 && !z7 && !z9 && gVarK5 == gVar && gVar3 == gVar2) {
                                    i18 = 8;
                                    z17 = false;
                                    i17 = 8;
                                    z19 = false;
                                } else {
                                    z17 = z2;
                                    z19 = z16;
                                    i17 = i12;
                                    i18 = i33;
                                }
                                androidx.constraintlayout.core.g gVar4 = gVarK5;
                                eVar = eVar4;
                                cVar.b(gVarK3, gVar4, cVar2.e(), f2, gVar3, gVarK4, cVar3.e(), i18);
                                gVarK5 = gVar4;
                                i12 = i17;
                                z16 = z19;
                            } else {
                                eVar = eVar4;
                                z17 = z2;
                            }
                            if (this.i0 != 8 && ((hashSet = cVar3.f9164a) == null || hashSet.size() <= 0)) {
                                return;
                            }
                            if (z14) {
                                if (z17 && gVarK5 != gVar3 && !z22 && ((eVar3 instanceof a) || (eVar instanceof a))) {
                                    i12 = 6;
                                }
                                cVar.f(gVarK3, gVarK5, cVar2.e(), i12);
                                cVar.g(gVarK4, gVar3, -cVar3.e(), i12);
                            }
                            if (z17 || !z10 || (eVar3 instanceof a) || (eVar instanceof a) || eVar == eVar5) {
                                iMin2 = i13;
                                z18 = z16;
                            } else {
                                iMin2 = 6;
                                i12 = 6;
                                z18 = true;
                            }
                            if (z18) {
                                if (z15 && (!z9 || z3)) {
                                    if (eVar3 != eVar5 && eVar != eVar5) {
                                        i33 = iMin2;
                                    }
                                    if ((eVar3 instanceof j) || (eVar instanceof j)) {
                                        i33 = 5;
                                    }
                                    if ((eVar3 instanceof a) || (eVar instanceof a)) {
                                        i33 = 5;
                                    }
                                    if (z9) {
                                        i16 = 5;
                                    } else {
                                        i16 = i33;
                                    }
                                    iMin2 = Math.max(i16, iMin2);
                                }
                                if (z17) {
                                    iMin2 = Math.min(i12, iMin2);
                                    if (z6 || z9 || !(eVar3 == eVar5 || eVar == eVar5)) {
                                        i15 = iMin2;
                                    } else {
                                        i15 = 4;
                                    }
                                } else {
                                    i15 = iMin2;
                                }
                                cVar.e(gVarK3, gVarK5, cVar2.e(), i15);
                                cVar.e(gVarK4, gVar3, -cVar3.e(), i15);
                            }
                            if (z17) {
                                if (gVar == gVarK5) {
                                    iE = cVar2.e();
                                } else {
                                    iE = 0;
                                }
                                if (gVarK5 != gVar) {
                                    cVar.f(gVarK3, gVar, iE, 5);
                                }
                            }
                            if (z17 || !z22 || i4 != 0 || i11 != 0) {
                                i14 = 5;
                            } else if (z22 && i28 == 3) {
                                cVar.f(gVarK4, gVarK3, 0, 8);
                                i14 = 5;
                            } else {
                                i14 = 5;
                                cVar.f(gVarK4, gVarK3, 0, 5);
                            }
                        } else {
                            if (gVarK5.f8996f && gVar3.f8996f) {
                                cVar.b(gVarK3, gVarK5, cVar2.e(), f2, gVar3, gVarK4, cVar3.e(), 8);
                                if (z2 && z12) {
                                    int iE2 = cVar3.f9168f != null ? cVar3.e() : 0;
                                    if (gVar3 != gVar2) {
                                        cVar.f(gVar2, gVarK4, iE2, 5);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            i12 = 5;
                            i13 = 4;
                            z13 = true;
                            z14 = true;
                        }
                        z15 = false;
                        if (z14) {
                            z16 = true;
                        } else {
                            z16 = true;
                        }
                        if (z13) {
                            if (z22) {
                                z17 = z2;
                                z19 = z16;
                                i17 = i12;
                                i18 = i33;
                            } else {
                                z17 = z2;
                                z19 = z16;
                                i17 = i12;
                                i18 = i33;
                            }
                            androidx.constraintlayout.core.g gVar5 = gVarK5;
                            eVar = eVar4;
                            cVar.b(gVarK3, gVar5, cVar2.e(), f2, gVar3, gVarK4, cVar3.e(), i18);
                            gVarK5 = gVar5;
                            i12 = i17;
                            z16 = z19;
                        } else {
                            eVar = eVar4;
                            z17 = z2;
                        }
                        if (this.i0 != 8) {
                        }
                        if (z14) {
                            if (z17) {
                                i12 = 6;
                            }
                            cVar.f(gVarK3, gVarK5, cVar2.e(), i12);
                            cVar.g(gVarK4, gVar3, -cVar3.e(), i12);
                        }
                        if (z17) {
                            iMin2 = i13;
                            z18 = z16;
                        } else {
                            iMin2 = i13;
                            z18 = z16;
                        }
                        if (z18) {
                            if (z15) {
                                if (eVar3 != eVar5) {
                                    i33 = iMin2;
                                }
                                if (eVar3 instanceof j) {
                                    i33 = 5;
                                } else {
                                    i33 = 5;
                                }
                                if (eVar3 instanceof a) {
                                    i33 = 5;
                                } else {
                                    i33 = 5;
                                }
                                if (z9) {
                                    i16 = 5;
                                } else {
                                    i16 = i33;
                                }
                                iMin2 = Math.max(i16, iMin2);
                            }
                            if (z17) {
                                iMin2 = Math.min(i12, iMin2);
                                if (z6) {
                                    i15 = iMin2;
                                } else {
                                    i15 = iMin2;
                                }
                            } else {
                                i15 = iMin2;
                            }
                            cVar.e(gVarK3, gVarK5, cVar2.e(), i15);
                            cVar.e(gVarK4, gVar3, -cVar3.e(), i15);
                        }
                        if (z17) {
                            if (gVar == gVarK5) {
                                iE = cVar2.e();
                            } else {
                                iE = 0;
                            }
                            if (gVarK5 != gVar) {
                                cVar.f(gVarK3, gVar, iE, 5);
                            }
                        }
                        if (z17) {
                            i14 = 5;
                        } else {
                            i14 = 5;
                        }
                    }
                    i23 = i14;
                } else {
                    gVar3 = gVarK6;
                    cVar.e(gVarK4, gVar3, -cVar3.e(), 8);
                    if (z2) {
                        cVar.f(gVarK3, gVar, 0, 5);
                        cVar3 = cVar3;
                        i14 = 5;
                        gVarK4 = gVarK4;
                        z12 = z12;
                    }
                    z17 = z2;
                    i23 = i14;
                }
                if (z17 || !z12) {
                    return;
                }
                int iE3 = cVar3.f9168f != null ? cVar3.e() : 0;
                if (gVar3 != gVar2) {
                    cVar.f(gVar2, gVarK4, iE3, i23);
                    return;
                }
                return;
            }
            gVar3 = gVarK6;
            i14 = 5;
            z17 = z2;
            i23 = i14;
            if (z17) {
                return;
            } else {
                return;
            }
        }
        if (z5) {
            cVar.e(gVarK4, gVarK3, 0, 3);
            if (i4 > 0) {
                cVar.f(gVarK4, gVarK3, i4, i10);
            }
            if (i5 < Integer.MAX_VALUE) {
                cVar.g(gVarK4, gVarK3, i5, i10);
            }
        } else {
            cVar.e(gVarK4, gVarK3, iMin, i10);
        }
        z12 = z4;
        i11 = i24;
        if (z11) {
        }
        boolean z25 = z12;
        if (i27 >= 2) {
        }
    }

    public final void f(ConstraintAnchor$Type constraintAnchor$Type, e eVar, ConstraintAnchor$Type constraintAnchor$Type2, int i2) {
        ConstraintAnchor$Type constraintAnchor$Type3;
        ConstraintAnchor$Type constraintAnchor$Type4;
        boolean z;
        ConstraintAnchor$Type constraintAnchor$Type5 = ConstraintAnchor$Type.CENTER;
        if (constraintAnchor$Type == constraintAnchor$Type5) {
            if (constraintAnchor$Type2 != constraintAnchor$Type5) {
                ConstraintAnchor$Type constraintAnchor$Type6 = ConstraintAnchor$Type.LEFT;
                if (constraintAnchor$Type2 == constraintAnchor$Type6 || constraintAnchor$Type2 == ConstraintAnchor$Type.RIGHT) {
                    f(constraintAnchor$Type6, eVar, constraintAnchor$Type2, 0);
                    f(ConstraintAnchor$Type.RIGHT, eVar, constraintAnchor$Type2, 0);
                    k(constraintAnchor$Type5).a(eVar.k(constraintAnchor$Type2), 0);
                    return;
                }
                ConstraintAnchor$Type constraintAnchor$Type7 = ConstraintAnchor$Type.TOP;
                if (constraintAnchor$Type2 == constraintAnchor$Type7 || constraintAnchor$Type2 == ConstraintAnchor$Type.BOTTOM) {
                    f(constraintAnchor$Type7, eVar, constraintAnchor$Type2, 0);
                    f(ConstraintAnchor$Type.BOTTOM, eVar, constraintAnchor$Type2, 0);
                    k(constraintAnchor$Type5).a(eVar.k(constraintAnchor$Type2), 0);
                    return;
                }
                return;
            }
            ConstraintAnchor$Type constraintAnchor$Type8 = ConstraintAnchor$Type.LEFT;
            c cVarK = k(constraintAnchor$Type8);
            ConstraintAnchor$Type constraintAnchor$Type9 = ConstraintAnchor$Type.RIGHT;
            c cVarK2 = k(constraintAnchor$Type9);
            ConstraintAnchor$Type constraintAnchor$Type10 = ConstraintAnchor$Type.TOP;
            c cVarK3 = k(constraintAnchor$Type10);
            ConstraintAnchor$Type constraintAnchor$Type11 = ConstraintAnchor$Type.BOTTOM;
            c cVarK4 = k(constraintAnchor$Type11);
            boolean z2 = true;
            if ((cVarK == null || !cVarK.h()) && (cVarK2 == null || !cVarK2.h())) {
                f(constraintAnchor$Type8, eVar, constraintAnchor$Type8, 0);
                f(constraintAnchor$Type9, eVar, constraintAnchor$Type9, 0);
                z = true;
            } else {
                z = false;
            }
            if ((cVarK3 == null || !cVarK3.h()) && (cVarK4 == null || !cVarK4.h())) {
                f(constraintAnchor$Type10, eVar, constraintAnchor$Type10, 0);
                f(constraintAnchor$Type11, eVar, constraintAnchor$Type11, 0);
            } else {
                z2 = false;
            }
            if (z && z2) {
                k(constraintAnchor$Type5).a(eVar.k(constraintAnchor$Type5), 0);
                return;
            }
            if (z) {
                ConstraintAnchor$Type constraintAnchor$Type12 = ConstraintAnchor$Type.CENTER_X;
                k(constraintAnchor$Type12).a(eVar.k(constraintAnchor$Type12), 0);
                return;
            } else {
                if (z2) {
                    ConstraintAnchor$Type constraintAnchor$Type13 = ConstraintAnchor$Type.CENTER_Y;
                    k(constraintAnchor$Type13).a(eVar.k(constraintAnchor$Type13), 0);
                    return;
                }
                return;
            }
        }
        ConstraintAnchor$Type constraintAnchor$Type14 = ConstraintAnchor$Type.CENTER_X;
        if (constraintAnchor$Type == constraintAnchor$Type14 && (constraintAnchor$Type2 == (constraintAnchor$Type4 = ConstraintAnchor$Type.LEFT) || constraintAnchor$Type2 == ConstraintAnchor$Type.RIGHT)) {
            c cVarK5 = k(constraintAnchor$Type4);
            c cVarK6 = eVar.k(constraintAnchor$Type2);
            c cVarK7 = k(ConstraintAnchor$Type.RIGHT);
            cVarK5.a(cVarK6, 0);
            cVarK7.a(cVarK6, 0);
            k(constraintAnchor$Type14).a(cVarK6, 0);
            return;
        }
        ConstraintAnchor$Type constraintAnchor$Type15 = ConstraintAnchor$Type.CENTER_Y;
        if (constraintAnchor$Type == constraintAnchor$Type15 && (constraintAnchor$Type2 == (constraintAnchor$Type3 = ConstraintAnchor$Type.TOP) || constraintAnchor$Type2 == ConstraintAnchor$Type.BOTTOM)) {
            c cVarK8 = eVar.k(constraintAnchor$Type2);
            k(constraintAnchor$Type3).a(cVarK8, 0);
            k(ConstraintAnchor$Type.BOTTOM).a(cVarK8, 0);
            k(constraintAnchor$Type15).a(cVarK8, 0);
            return;
        }
        if (constraintAnchor$Type == constraintAnchor$Type14 && constraintAnchor$Type2 == constraintAnchor$Type14) {
            ConstraintAnchor$Type constraintAnchor$Type16 = ConstraintAnchor$Type.LEFT;
            k(constraintAnchor$Type16).a(eVar.k(constraintAnchor$Type16), 0);
            ConstraintAnchor$Type constraintAnchor$Type17 = ConstraintAnchor$Type.RIGHT;
            k(constraintAnchor$Type17).a(eVar.k(constraintAnchor$Type17), 0);
            k(constraintAnchor$Type14).a(eVar.k(constraintAnchor$Type2), 0);
            return;
        }
        if (constraintAnchor$Type == constraintAnchor$Type15 && constraintAnchor$Type2 == constraintAnchor$Type15) {
            ConstraintAnchor$Type constraintAnchor$Type18 = ConstraintAnchor$Type.TOP;
            k(constraintAnchor$Type18).a(eVar.k(constraintAnchor$Type18), 0);
            ConstraintAnchor$Type constraintAnchor$Type19 = ConstraintAnchor$Type.BOTTOM;
            k(constraintAnchor$Type19).a(eVar.k(constraintAnchor$Type19), 0);
            k(constraintAnchor$Type15).a(eVar.k(constraintAnchor$Type2), 0);
            return;
        }
        c cVarK9 = k(constraintAnchor$Type);
        c cVarK10 = eVar.k(constraintAnchor$Type2);
        if (cVarK9.i(cVarK10)) {
            ConstraintAnchor$Type constraintAnchor$Type20 = ConstraintAnchor$Type.BASELINE;
            if (constraintAnchor$Type == constraintAnchor$Type20) {
                c cVarK11 = k(ConstraintAnchor$Type.TOP);
                c cVarK12 = k(ConstraintAnchor$Type.BOTTOM);
                if (cVarK11 != null) {
                    cVarK11.j();
                }
                if (cVarK12 != null) {
                    cVarK12.j();
                }
            } else if (constraintAnchor$Type == ConstraintAnchor$Type.TOP || constraintAnchor$Type == ConstraintAnchor$Type.BOTTOM) {
                c cVarK13 = k(constraintAnchor$Type20);
                if (cVarK13 != null) {
                    cVarK13.j();
                }
                c cVarK14 = k(constraintAnchor$Type5);
                if (cVarK14.f9168f != cVarK10) {
                    cVarK14.j();
                }
                c cVarF = k(constraintAnchor$Type).f();
                c cVarK15 = k(constraintAnchor$Type15);
                if (cVarK15.h()) {
                    cVarF.j();
                    cVarK15.j();
                }
            } else if (constraintAnchor$Type == ConstraintAnchor$Type.LEFT || constraintAnchor$Type == ConstraintAnchor$Type.RIGHT) {
                c cVarK16 = k(constraintAnchor$Type5);
                if (cVarK16.f9168f != cVarK10) {
                    cVarK16.j();
                }
                c cVarF2 = k(constraintAnchor$Type).f();
                c cVarK17 = k(constraintAnchor$Type14);
                if (cVarK17.h()) {
                    cVarF2.j();
                    cVarK17.j();
                }
            }
            cVarK9.a(cVarK10, i2);
        }
    }

    public final void g(c cVar, c cVar2, int i2) {
        if (cVar.f9166d == this) {
            f(cVar.f9167e, cVar2.f9166d, cVar2.f9167e, i2);
        }
    }

    public void h(e eVar, HashMap map) {
        this.p = eVar.p;
        this.q = eVar.q;
        this.s = eVar.s;
        this.t = eVar.t;
        int[] iArr = eVar.u;
        int i2 = iArr[0];
        int[] iArr2 = this.u;
        iArr2[0] = i2;
        iArr2[1] = iArr[1];
        this.v = eVar.v;
        this.w = eVar.w;
        this.y = eVar.y;
        this.z = eVar.z;
        this.A = eVar.A;
        this.B = eVar.B;
        this.C = eVar.C;
        int[] iArr3 = eVar.D;
        this.D = Arrays.copyOf(iArr3, iArr3.length);
        this.E = eVar.E;
        this.F = eVar.F;
        this.J.j();
        this.K.j();
        this.L.j();
        this.M.j();
        this.N.j();
        this.O.j();
        this.P.j();
        this.Q.j();
        this.U = (ConstraintWidget$DimensionBehaviour[]) Arrays.copyOf(this.U, 2);
        this.V = this.V == null ? null : (e) map.get(eVar.V);
        this.W = eVar.W;
        this.X = eVar.X;
        this.Y = eVar.Y;
        this.Z = eVar.Z;
        this.a0 = eVar.a0;
        this.b0 = eVar.b0;
        this.c0 = eVar.c0;
        this.d0 = eVar.d0;
        this.e0 = eVar.e0;
        this.f0 = eVar.f0;
        this.g0 = eVar.g0;
        this.h0 = eVar.h0;
        this.i0 = eVar.i0;
        this.j0 = eVar.j0;
        this.k0 = eVar.k0;
        this.l0 = eVar.l0;
        this.m0 = eVar.m0;
        float[] fArr = eVar.n0;
        float f2 = fArr[0];
        float[] fArr2 = this.n0;
        fArr2[0] = f2;
        fArr2[1] = fArr[1];
        e[] eVarArr = eVar.o0;
        e eVar2 = eVarArr[0];
        e[] eVarArr2 = this.o0;
        eVarArr2[0] = eVar2;
        eVarArr2[1] = eVarArr[1];
        e[] eVarArr3 = eVar.p0;
        e eVar3 = eVarArr3[0];
        e[] eVarArr4 = this.p0;
        eVarArr4[0] = eVar3;
        eVarArr4[1] = eVarArr3[1];
        e eVar4 = eVar.q0;
        this.q0 = eVar4 == null ? null : (e) map.get(eVar4);
        e eVar5 = eVar.r0;
        this.r0 = eVar5 != null ? (e) map.get(eVar5) : null;
    }

    public final void i(androidx.constraintlayout.core.c cVar) {
        cVar.k(this.J);
        cVar.k(this.K);
        cVar.k(this.L);
        cVar.k(this.M);
        if (this.c0 > 0) {
            cVar.k(this.N);
        }
    }

    public final void j() {
        if (this.f9175d == null) {
            this.f9175d = new androidx.constraintlayout.core.widgets.analyzer.m(this);
        }
        if (this.f9176e == null) {
            this.f9176e = new p(this);
        }
    }

    public c k(ConstraintAnchor$Type constraintAnchor$Type) {
        switch (d.f9172a[constraintAnchor$Type.ordinal()]) {
            case 1:
                return this.J;
            case 2:
                return this.K;
            case 3:
                return this.L;
            case 4:
                return this.M;
            case 5:
                return this.N;
            case 6:
                return this.Q;
            case 7:
                return this.O;
            case 8:
                return this.P;
            default:
                kotlinx.io.a.d(constraintAnchor$Type.name());
            case 9:
                return null;
        }
    }

    public final ConstraintWidget$DimensionBehaviour l(int i2) {
        if (i2 == 0) {
            return this.U[0];
        }
        if (i2 == 1) {
            return this.U[1];
        }
        return null;
    }

    public final int m() {
        if (this.i0 == 8) {
            return 0;
        }
        return this.X;
    }

    public final e n(int i2) {
        c cVar;
        c cVar2;
        if (i2 != 0) {
            if (i2 == 1 && (cVar2 = (cVar = this.M).f9168f) != null && cVar2.f9168f == cVar) {
                return cVar2.f9166d;
            }
            return null;
        }
        c cVar3 = this.L;
        c cVar4 = cVar3.f9168f;
        if (cVar4 == null || cVar4.f9168f != cVar3) {
            return null;
        }
        return cVar4.f9166d;
    }

    public final e o(int i2) {
        c cVar;
        c cVar2;
        if (i2 != 0) {
            if (i2 == 1 && (cVar2 = (cVar = this.K).f9168f) != null && cVar2.f9168f == cVar) {
                return cVar2.f9166d;
            }
            return null;
        }
        c cVar3 = this.J;
        c cVar4 = cVar3.f9168f;
        if (cVar4 == null || cVar4.f9168f != cVar3) {
            return null;
        }
        return cVar4.f9166d;
    }

    public void p(StringBuilder sb) {
        sb.append("  " + this.f9182k + ":{\n");
        StringBuilder sb2 = new StringBuilder("    actualWidth:");
        sb2.append(this.W);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("    actualHeight:" + this.X);
        sb.append("\n");
        sb.append("    actualLeft:" + this.a0);
        sb.append("\n");
        sb.append("    actualTop:" + this.b0);
        sb.append("\n");
        r(sb, "left", this.J);
        r(sb, ComposeSessionReplayConstants.CSS.TOP, this.K);
        r(sb, ComposeSessionReplayConstants.CSS.RIGHT, this.L);
        r(sb, "bottom", this.M);
        r(sb, "baseline", this.N);
        r(sb, "centerX", this.O);
        r(sb, "centerY", this.P);
        int i2 = this.W;
        int i3 = this.d0;
        int i4 = this.D[0];
        int i5 = this.v;
        int i6 = this.s;
        float f2 = this.x;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = this.U[0];
        float[] fArr = this.n0;
        float f3 = fArr[0];
        q(sb, "    width", i2, i3, i4, i5, i6, f2, constraintWidget$DimensionBehaviour);
        int i7 = this.X;
        int i8 = this.e0;
        int i9 = this.D[1];
        int i10 = this.y;
        int i11 = this.t;
        float f4 = this.A;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = this.U[1];
        float f5 = fArr[1];
        q(sb, "    height", i7, i8, i9, i10, i11, f4, constraintWidget$DimensionBehaviour2);
        float f6 = this.Y;
        int i12 = this.Z;
        if (f6 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            sb.append("    dimensionRatio");
            sb.append(" :  [");
            sb.append(f6);
            sb.append(",");
            sb.append(i12);
            sb.append("");
            sb.append("],\n");
        }
        I(sb, "    horizontalBias", this.f0, 0.5f);
        I(sb, "    verticalBias", this.g0, 0.5f);
        J(sb, "    horizontalChainStyle", this.l0, 0);
        J(sb, "    verticalChainStyle", this.m0, 0);
        sb.append("  }");
    }

    public final int s() {
        if (this.i0 == 8) {
            return 0;
        }
        return this.W;
    }

    public final int t() {
        e eVar = this.V;
        return (eVar == null || !(eVar instanceof f)) ? this.a0 : ((f) eVar).B0 + this.a0;
    }

    public String toString() {
        StringBuilder sbY = androidx.camera.camera2.internal.l.y("");
        sbY.append(this.k0 != null ? androidx.camera.camera2.internal.l.v(new StringBuilder("id: "), this.k0, " ") : "");
        sbY.append("(");
        sbY.append(this.a0);
        sbY.append(", ");
        sbY.append(this.b0);
        sbY.append(") - (");
        sbY.append(this.W);
        sbY.append(" x ");
        return androidx.camera.camera2.internal.l.r(sbY, this.X, ")");
    }

    public final int u() {
        e eVar = this.V;
        return (eVar == null || !(eVar instanceof f)) ? this.b0 : ((f) eVar).C0 + this.b0;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x003a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x003b A[RETURN] */
    public final boolean v(int i2) {
        if (i2 == 0) {
            if ((this.J.f9168f != null ? 1 : 0) + (this.L.f9168f != null ? 1 : 0) < 2) {
                return true;
            }
            return false;
        }
        if ((this.K.f9168f != null ? 1 : 0) + (this.M.f9168f != null ? 1 : 0) + (this.N.f9168f != null ? 1 : 0) < 2) {
            return true;
        }
        return false;
    }

    public final boolean w(int i2, int i3) {
        c cVar;
        c cVar2;
        c cVar3;
        c cVar4;
        if (i2 == 0) {
            c cVar5 = this.J;
            c cVar6 = cVar5.f9168f;
            if (cVar6 == null || !cVar6.f9165c || (cVar4 = (cVar3 = this.L).f9168f) == null || !cVar4.f9165c) {
                return false;
            }
            return (cVar4.d() - cVar3.e()) - (cVar5.e() + cVar5.f9168f.d()) >= i3;
        }
        c cVar7 = this.K;
        c cVar8 = cVar7.f9168f;
        if (cVar8 == null || !cVar8.f9165c || (cVar2 = (cVar = this.M).f9168f) == null || !cVar2.f9165c) {
            return false;
        }
        return (cVar2.d() - cVar.e()) - (cVar7.e() + cVar7.f9168f.d()) >= i3;
    }

    public final void x(ConstraintAnchor$Type constraintAnchor$Type, e eVar, ConstraintAnchor$Type constraintAnchor$Type2, int i2, int i3) {
        k(constraintAnchor$Type).b(eVar.k(constraintAnchor$Type2), i2, i3, true);
    }

    public final boolean y(int i2) {
        c cVar;
        c cVar2;
        int i3 = i2 * 2;
        c[] cVarArr = this.R;
        c cVar3 = cVarArr[i3];
        c cVar4 = cVar3.f9168f;
        return (cVar4 == null || cVar4.f9168f == cVar3 || (cVar2 = (cVar = cVarArr[i3 + 1]).f9168f) == null || cVar2.f9168f != cVar) ? false : true;
    }

    public final boolean z() {
        c cVar = this.J;
        c cVar2 = cVar.f9168f;
        if (cVar2 != null && cVar2.f9168f == cVar) {
            return true;
        }
        c cVar3 = this.L;
        c cVar4 = cVar3.f9168f;
        return cVar4 != null && cVar4.f9168f == cVar3;
    }

    public e(int i2, int i3) {
        this.f9173a = false;
        this.f9175d = null;
        this.f9176e = null;
        this.f9177f = new boolean[]{true, true};
        this.f9178g = true;
        this.f9179h = -1;
        this.f9180i = -1;
        this.f9181j = new androidx.constraintlayout.core.state.e(this);
        this.f9183l = false;
        this.f9184m = false;
        this.n = false;
        this.o = false;
        this.p = -1;
        this.q = -1;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = new int[2];
        this.v = 0;
        this.w = 0;
        this.x = 1.0f;
        this.y = 0;
        this.z = 0;
        this.A = 1.0f;
        this.B = -1;
        this.C = 1.0f;
        this.D = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.E = Float.NaN;
        this.F = false;
        this.G = false;
        this.H = 0;
        this.I = 0;
        c cVar = new c(this, ConstraintAnchor$Type.LEFT);
        this.J = cVar;
        c cVar2 = new c(this, ConstraintAnchor$Type.TOP);
        this.K = cVar2;
        c cVar3 = new c(this, ConstraintAnchor$Type.RIGHT);
        this.L = cVar3;
        c cVar4 = new c(this, ConstraintAnchor$Type.BOTTOM);
        this.M = cVar4;
        c cVar5 = new c(this, ConstraintAnchor$Type.BASELINE);
        this.N = cVar5;
        this.O = new c(this, ConstraintAnchor$Type.CENTER_X);
        this.P = new c(this, ConstraintAnchor$Type.CENTER_Y);
        c cVar6 = new c(this, ConstraintAnchor$Type.CENTER);
        this.Q = cVar6;
        this.R = new c[]{cVar, cVar3, cVar2, cVar4, cVar5, cVar6};
        this.S = new ArrayList();
        this.T = new boolean[2];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.FIXED;
        this.U = new ConstraintWidget$DimensionBehaviour[]{constraintWidget$DimensionBehaviour, constraintWidget$DimensionBehaviour};
        this.V = null;
        this.Y = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.Z = -1;
        this.c0 = 0;
        this.f0 = 0.5f;
        this.g0 = 0.5f;
        this.i0 = 0;
        this.j0 = false;
        this.k0 = null;
        this.l0 = 0;
        this.m0 = 0;
        this.n0 = new float[]{-1.0f, -1.0f};
        this.o0 = new e[]{null, null};
        this.p0 = new e[]{null, null};
        this.q0 = null;
        this.r0 = null;
        this.s0 = -1;
        this.t0 = -1;
        this.a0 = 0;
        this.b0 = 0;
        this.W = i2;
        this.X = i3;
        a();
    }
}
