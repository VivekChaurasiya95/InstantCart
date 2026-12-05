package androidx.constraintlayout.core.state;

import androidx.compose.ui.layout.y0;
import androidx.compose.ui.unit.g;
import androidx.constraintlayout.compose.x;
import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class b implements d {
    public float G;
    public c I;
    public c J;
    public y0 K;
    public androidx.constraintlayout.core.widgets.e L;
    public final HashMap M;
    public final HashMap N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f9072a;
    public final x b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.constraintlayout.core.state.helpers.a f9073c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9074d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9075e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9076f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9077g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9078h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9079i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9080j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9081k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9082l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9083m = 0;
    public int n = 0;
    public int o = 0;
    public int p = 0;
    public int q = 0;
    public Object r = null;
    public Object s = null;
    public Object t = null;
    public Object u = null;
    public Object v = null;
    public Object w = null;
    public Object x = null;
    public Object y = null;
    public Object z = null;
    public Object A = null;
    public Object B = null;
    public Object C = null;
    public Object D = null;
    public Object E = null;
    public Object F = null;
    public State$Constraint H = null;

    public b(x xVar) {
        String str = c.f9084f;
        c cVar = new c(str);
        String str2 = c.f9085g;
        cVar.f9091d = str2;
        this.I = cVar;
        c cVar2 = new c(str);
        cVar2.f9091d = str2;
        this.J = cVar2;
        this.M = new HashMap();
        this.N = new HashMap();
        this.b = xVar;
    }

    @Override // androidx.constraintlayout.core.state.d
    public final void a(androidx.constraintlayout.core.widgets.e eVar) {
        if (eVar == null) {
            return;
        }
        this.L = eVar;
        eVar.h0 = this.K;
    }

    @Override // androidx.constraintlayout.core.state.d
    public void apply() {
        if (this.L == null) {
            return;
        }
        androidx.constraintlayout.core.state.helpers.a aVar = this.f9073c;
        if (aVar != null) {
            aVar.apply();
        }
        this.I.a(this.L, 0);
        this.J.a(this.L, 1);
        this.r = e(this.r);
        this.s = e(this.s);
        this.t = e(this.t);
        this.u = e(this.u);
        this.v = e(this.v);
        this.w = e(this.w);
        this.x = e(this.x);
        this.y = e(this.y);
        this.z = e(this.z);
        this.A = e(this.A);
        this.B = e(this.B);
        this.C = e(this.C);
        this.D = e(this.D);
        this.E = e(this.E);
        this.F = e(this.F);
        d(this.L, this.r, State$Constraint.LEFT_TO_LEFT);
        d(this.L, this.s, State$Constraint.LEFT_TO_RIGHT);
        d(this.L, this.t, State$Constraint.RIGHT_TO_LEFT);
        d(this.L, this.u, State$Constraint.RIGHT_TO_RIGHT);
        d(this.L, this.v, State$Constraint.START_TO_START);
        d(this.L, this.w, State$Constraint.START_TO_END);
        d(this.L, this.x, State$Constraint.END_TO_START);
        d(this.L, this.y, State$Constraint.END_TO_END);
        d(this.L, this.z, State$Constraint.TOP_TO_TOP);
        d(this.L, this.A, State$Constraint.TOP_TO_BOTTOM);
        d(this.L, null, State$Constraint.TOP_TO_BASELINE);
        d(this.L, this.B, State$Constraint.BOTTOM_TO_TOP);
        d(this.L, this.C, State$Constraint.BOTTOM_TO_BOTTOM);
        d(this.L, null, State$Constraint.BOTTOM_TO_BASELINE);
        d(this.L, this.D, State$Constraint.BASELINE_TO_BASELINE);
        d(this.L, this.E, State$Constraint.BASELINE_TO_TOP);
        d(this.L, this.F, State$Constraint.BASELINE_TO_BOTTOM);
        d(this.L, null, State$Constraint.CIRCULAR_CONSTRAINT);
        androidx.constraintlayout.core.widgets.e eVar = this.L;
        eVar.f0 = 0.5f;
        eVar.g0 = 0.5f;
        eVar.f9181j.getClass();
        eVar.i0 = 0;
        HashMap map = this.M;
        if (map != null) {
            for (String str : map.keySet()) {
                Integer num = (Integer) map.get(str);
                e eVar2 = this.L.f9181j;
                int iIntValue = num.intValue();
                HashMap map2 = eVar2.f9097f;
                if (map2.containsKey(str)) {
                    ((androidx.constraintlayout.core.motion.a) map2.get(str)).f9004c = iIntValue;
                } else {
                    androidx.constraintlayout.core.motion.a aVar2 = new androidx.constraintlayout.core.motion.a();
                    aVar2.f9005d = Float.NaN;
                    aVar2.f9003a = str;
                    aVar2.b = 902;
                    aVar2.f9004c = iIntValue;
                    map2.put(str, aVar2);
                }
            }
        }
        HashMap map3 = this.N;
        if (map3 != null) {
            for (String str2 : map3.keySet()) {
                float fFloatValue = ((Float) map3.get(str2)).floatValue();
                HashMap map4 = this.L.f9181j.f9097f;
                if (map4.containsKey(str2)) {
                    ((androidx.constraintlayout.core.motion.a) map4.get(str2)).f9005d = fFloatValue;
                } else {
                    androidx.constraintlayout.core.motion.a aVar3 = new androidx.constraintlayout.core.motion.a();
                    aVar3.f9004c = Integer.MIN_VALUE;
                    aVar3.f9003a = str2;
                    aVar3.b = 901;
                    aVar3.f9005d = fFloatValue;
                    map4.put(str2, aVar3);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.state.d
    public final androidx.constraintlayout.core.widgets.e b() {
        if (this.L == null) {
            androidx.constraintlayout.core.widgets.e eVar = new androidx.constraintlayout.core.widgets.e(this.I.f9090c, this.J.f9090c);
            this.L = eVar;
            eVar.h0 = this.K;
        }
        return this.L;
    }

    @Override // androidx.constraintlayout.core.state.d
    public final androidx.constraintlayout.core.state.helpers.a c() {
        return this.f9073c;
    }

    public final void d(androidx.constraintlayout.core.widgets.e eVar, Object obj, State$Constraint state$Constraint) {
        androidx.constraintlayout.core.widgets.e eVarB = obj instanceof d ? ((d) obj).b() : null;
        if (eVarB == null) {
            return;
        }
        int[] iArr = a.f9071a;
        int i2 = iArr[state$Constraint.ordinal()];
        switch (iArr[state$Constraint.ordinal()]) {
            case 1:
                ConstraintAnchor$Type constraintAnchor$Type = ConstraintAnchor$Type.LEFT;
                eVar.k(constraintAnchor$Type).b(eVarB.k(constraintAnchor$Type), this.f9074d, this.f9080j, false);
                break;
            case 2:
                eVar.k(ConstraintAnchor$Type.LEFT).b(eVarB.k(ConstraintAnchor$Type.RIGHT), this.f9074d, this.f9080j, false);
                break;
            case 3:
                eVar.k(ConstraintAnchor$Type.RIGHT).b(eVarB.k(ConstraintAnchor$Type.LEFT), this.f9075e, this.f9081k, false);
                break;
            case 4:
                ConstraintAnchor$Type constraintAnchor$Type2 = ConstraintAnchor$Type.RIGHT;
                eVar.k(constraintAnchor$Type2).b(eVarB.k(constraintAnchor$Type2), this.f9075e, this.f9081k, false);
                break;
            case 5:
                ConstraintAnchor$Type constraintAnchor$Type3 = ConstraintAnchor$Type.LEFT;
                eVar.k(constraintAnchor$Type3).b(eVarB.k(constraintAnchor$Type3), this.f9076f, this.f9082l, false);
                break;
            case 6:
                eVar.k(ConstraintAnchor$Type.LEFT).b(eVarB.k(ConstraintAnchor$Type.RIGHT), this.f9076f, this.f9082l, false);
                break;
            case 7:
                eVar.k(ConstraintAnchor$Type.RIGHT).b(eVarB.k(ConstraintAnchor$Type.LEFT), this.f9077g, this.f9083m, false);
                break;
            case 8:
                ConstraintAnchor$Type constraintAnchor$Type4 = ConstraintAnchor$Type.RIGHT;
                eVar.k(constraintAnchor$Type4).b(eVarB.k(constraintAnchor$Type4), this.f9077g, this.f9083m, false);
                break;
            case 9:
                ConstraintAnchor$Type constraintAnchor$Type5 = ConstraintAnchor$Type.TOP;
                eVar.k(constraintAnchor$Type5).b(eVarB.k(constraintAnchor$Type5), this.f9078h, this.n, false);
                break;
            case 10:
                eVar.k(ConstraintAnchor$Type.TOP).b(eVarB.k(ConstraintAnchor$Type.BOTTOM), this.f9078h, this.n, false);
                break;
            case 11:
                eVar.x(ConstraintAnchor$Type.TOP, eVarB, ConstraintAnchor$Type.BASELINE, this.f9078h, this.n);
                break;
            case 12:
                eVar.k(ConstraintAnchor$Type.BOTTOM).b(eVarB.k(ConstraintAnchor$Type.TOP), this.f9079i, this.o, false);
                break;
            case 13:
                ConstraintAnchor$Type constraintAnchor$Type6 = ConstraintAnchor$Type.BOTTOM;
                eVar.k(constraintAnchor$Type6).b(eVarB.k(constraintAnchor$Type6), this.f9079i, this.o, false);
                break;
            case 14:
                eVar.x(ConstraintAnchor$Type.BOTTOM, eVarB, ConstraintAnchor$Type.BASELINE, this.f9079i, this.o);
                break;
            case 15:
                eVar.x(ConstraintAnchor$Type.BASELINE, eVarB, ConstraintAnchor$Type.BOTTOM, this.p, this.q);
                break;
            case 16:
                eVar.x(ConstraintAnchor$Type.BASELINE, eVarB, ConstraintAnchor$Type.TOP, this.p, this.q);
                break;
            case 17:
                ConstraintAnchor$Type constraintAnchor$Type7 = ConstraintAnchor$Type.BASELINE;
                eVar.x(constraintAnchor$Type7, eVarB, constraintAnchor$Type7, this.p, this.q);
                break;
            case 18:
                int i3 = (int) this.G;
                eVar.getClass();
                ConstraintAnchor$Type constraintAnchor$Type8 = ConstraintAnchor$Type.CENTER;
                eVar.x(constraintAnchor$Type8, eVarB, constraintAnchor$Type8, i3, 0);
                eVar.E = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                break;
        }
    }

    public final Object e(Object obj) {
        if (obj == null) {
            return null;
        }
        return !(obj instanceof b) ? (d) this.b.f8952a.get(obj) : obj;
    }

    public final void f(g gVar) {
        int iB = this.b.b(gVar);
        State$Constraint state$Constraint = this.H;
        if (state$Constraint == null) {
            this.f9074d = iB;
            this.f9075e = iB;
            this.f9076f = iB;
            this.f9077g = iB;
            this.f9078h = iB;
            this.f9079i = iB;
            return;
        }
        switch (a.f9071a[state$Constraint.ordinal()]) {
            case 1:
            case 2:
                this.f9074d = iB;
                break;
            case 3:
            case 4:
                this.f9075e = iB;
                break;
            case 5:
            case 6:
                this.f9076f = iB;
                break;
            case 7:
            case 8:
                this.f9077g = iB;
                break;
            case 9:
            case 10:
            case 11:
                this.f9078h = iB;
                break;
            case 12:
            case 13:
            case 14:
                this.f9079i = iB;
                break;
            case 15:
            case 16:
            case 17:
                this.p = iB;
                break;
            case 18:
                this.G = iB;
                break;
        }
    }

    public final void g(g gVar) {
        int iB = this.b.b(gVar);
        State$Constraint state$Constraint = this.H;
        if (state$Constraint == null) {
            this.f9080j = iB;
            this.f9081k = iB;
            this.f9082l = iB;
            this.f9083m = iB;
            this.n = iB;
            this.o = iB;
            return;
        }
        switch (a.f9071a[state$Constraint.ordinal()]) {
            case 1:
            case 2:
                this.f9080j = iB;
                break;
            case 3:
            case 4:
                this.f9081k = iB;
                break;
            case 5:
            case 6:
                this.f9082l = iB;
                break;
            case 7:
            case 8:
                this.f9083m = iB;
                break;
            case 9:
            case 10:
            case 11:
                this.n = iB;
                break;
            case 12:
            case 13:
            case 14:
                this.o = iB;
                break;
            case 15:
            case 16:
            case 17:
                this.q = iB;
                break;
        }
    }

    @Override // androidx.constraintlayout.core.state.d
    public final Object getKey() {
        return this.f9072a;
    }
}
