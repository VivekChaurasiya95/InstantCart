package androidx.compose.foundation.text.modifiers;

import android.os.Trace;
import androidx.compose.foundation.p1;
import androidx.compose.foundation.text.t0;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.node.c0;
import androidx.compose.ui.node.h0;
import androidx.compose.ui.node.n0;
import androidx.compose.ui.node.o;
import androidx.compose.ui.node.w;
import androidx.compose.ui.node.x1;
import androidx.compose.ui.p;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.y;
import androidx.compose.ui.text.android.n;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.s0;
import androidx.compose.ui.text.w0;
import androidx.compose.ui.text.x;
import androidx.compose.ui.text.x0;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends p implements w, o, x1 {
    public l A;
    public String o;
    public b1 p;
    public androidx.compose.ui.text.font.h q;
    public int r;
    public boolean s;
    public int t;
    public int u;
    public d0 v;
    public HashMap w;
    public e x;
    public b1 y;
    public k z;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.foundation.text.modifiers.k] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    @Override // androidx.compose.ui.node.x1
    public final void I0(b0 b0Var) {
        k kVar = this.z;
        ?? r0 = kVar;
        if (kVar == null) {
            final int i2 = 0;
            ?? r1 = new Function1(this) { // from class: androidx.compose.foundation.text.modifiers.k
                public final /* synthetic */ m b;

                {
                    this.b = this;
                }

                /* JADX WARN: Code duplicated, block: B:27:0x00ae  */
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    androidx.compose.ui.unit.d dVar;
                    x0 x0Var;
                    int i3 = i2;
                    boolean z = true;
                    m mVar = this.b;
                    switch (i3) {
                        case 0:
                            List list = (List) obj;
                            e eVarA1 = mVar.a1();
                            b1 b1Var = mVar.p;
                            d0 d0Var = mVar.v;
                            b1 b1VarF = b1.f(b1Var, d0Var != null ? d0Var.a() : a0.f7015k, 0L, null, null, 0L, null, 0, 0L, 16777214);
                            LayoutDirection layoutDirection = eVarA1.o;
                            x0 x0Var2 = null;
                            if (layoutDirection == null || (dVar = eVarA1.f4950i) == null) {
                                x0Var = null;
                            } else {
                                androidx.compose.ui.text.h hVar = new androidx.compose.ui.text.h(eVarA1.f4943a);
                                if (eVarA1.f4951j == null || eVarA1.n == null) {
                                    x0Var = null;
                                } else {
                                    long j2 = eVarA1.p & (-8589934589L);
                                    EmptyList emptyList = EmptyList.f87280a;
                                    int i4 = eVarA1.f4947f;
                                    boolean z2 = eVarA1.f4946e;
                                    int i5 = eVarA1.f4945d;
                                    androidx.compose.ui.text.font.h hVar2 = eVarA1.f4944c;
                                    x0Var = new x0(new w0(hVar, b1VarF, emptyList, i4, z2, i5, dVar, layoutDirection, hVar2, j2), new x(new androidx.compose.runtime.internal.b(hVar, b1VarF, emptyList, dVar, hVar2), j2, eVarA1.f4947f, eVarA1.f4945d), eVarA1.f4953l);
                                }
                            }
                            if (x0Var != null) {
                                list.add(x0Var);
                                x0Var2 = x0Var;
                            }
                            return Boolean.valueOf(x0Var2 != null);
                        case 1:
                            String str = ((androidx.compose.ui.text.h) obj).b;
                            l lVar = mVar.A;
                            if (lVar == null) {
                                l lVar2 = new l(mVar.o, str);
                                e eVar = new e(str, mVar.p, mVar.q, mVar.r, mVar.s, mVar.t, mVar.u);
                                eVar.d(mVar.a1().f4950i);
                                lVar2.f4980d = eVar;
                                mVar.A = lVar2;
                            } else if (!Intrinsics.e(str, lVar.b)) {
                                lVar.b = str;
                                e eVar2 = lVar.f4980d;
                                if (eVar2 != null) {
                                    eVar2.f(str, mVar.p, mVar.q, mVar.r, mVar.s, mVar.t, mVar.u);
                                }
                            }
                            c0.e(mVar);
                            c0.d(mVar);
                            androidx.compose.ui.node.k.f(mVar);
                            return Boolean.TRUE;
                        default:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            l lVar3 = mVar.A;
                            if (lVar3 == null) {
                                z = false;
                            } else {
                                lVar3.f4979c = zBooleanValue;
                                c0.e(mVar);
                                c0.d(mVar);
                                androidx.compose.ui.node.k.f(mVar);
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            this.z = r1;
            r0 = r1;
        }
        androidx.compose.ui.text.h hVar = new androidx.compose.ui.text.h(this.o);
        kotlin.reflect.k[] kVarArr = y.f8268a;
        b0Var.a(androidx.compose.ui.semantics.w.C, z.c(hVar));
        l lVar = this.A;
        if (lVar != null) {
            boolean z = lVar.f4979c;
            androidx.compose.ui.semantics.a0 a0Var = androidx.compose.ui.semantics.w.E;
            kotlin.reflect.k[] kVarArr2 = y.f8268a;
            kotlin.reflect.k kVar2 = kVarArr2[17];
            b0Var.a(a0Var, Boolean.valueOf(z));
            androidx.compose.ui.text.h hVar2 = new androidx.compose.ui.text.h(lVar.b);
            androidx.compose.ui.semantics.a0 a0Var2 = androidx.compose.ui.semantics.w.D;
            kotlin.reflect.k kVar3 = kVarArr2[16];
            b0Var.a(a0Var2, hVar2);
        }
        final int i3 = 1;
        b0Var.a(androidx.compose.ui.semantics.m.f8239l, new androidx.compose.ui.semantics.a(null, new Function1(this) { // from class: androidx.compose.foundation.text.modifiers.k
            public final /* synthetic */ m b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:27:0x00ae  */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                androidx.compose.ui.unit.d dVar;
                x0 x0Var;
                int i4 = i3;
                boolean z2 = true;
                m mVar = this.b;
                switch (i4) {
                    case 0:
                        List list = (List) obj;
                        e eVarA1 = mVar.a1();
                        b1 b1Var = mVar.p;
                        d0 d0Var = mVar.v;
                        b1 b1VarF = b1.f(b1Var, d0Var != null ? d0Var.a() : a0.f7015k, 0L, null, null, 0L, null, 0, 0L, 16777214);
                        LayoutDirection layoutDirection = eVarA1.o;
                        x0 x0Var2 = null;
                        if (layoutDirection == null || (dVar = eVarA1.f4950i) == null) {
                            x0Var = null;
                        } else {
                            androidx.compose.ui.text.h hVar3 = new androidx.compose.ui.text.h(eVarA1.f4943a);
                            if (eVarA1.f4951j == null || eVarA1.n == null) {
                                x0Var = null;
                            } else {
                                long j2 = eVarA1.p & (-8589934589L);
                                EmptyList emptyList = EmptyList.f87280a;
                                int i5 = eVarA1.f4947f;
                                boolean z3 = eVarA1.f4946e;
                                int i6 = eVarA1.f4945d;
                                androidx.compose.ui.text.font.h hVar4 = eVarA1.f4944c;
                                x0Var = new x0(new w0(hVar3, b1VarF, emptyList, i5, z3, i6, dVar, layoutDirection, hVar4, j2), new x(new androidx.compose.runtime.internal.b(hVar3, b1VarF, emptyList, dVar, hVar4), j2, eVarA1.f4947f, eVarA1.f4945d), eVarA1.f4953l);
                            }
                        }
                        if (x0Var != null) {
                            list.add(x0Var);
                            x0Var2 = x0Var;
                        }
                        return Boolean.valueOf(x0Var2 != null);
                    case 1:
                        String str = ((androidx.compose.ui.text.h) obj).b;
                        l lVar2 = mVar.A;
                        if (lVar2 == null) {
                            l lVar3 = new l(mVar.o, str);
                            e eVar = new e(str, mVar.p, mVar.q, mVar.r, mVar.s, mVar.t, mVar.u);
                            eVar.d(mVar.a1().f4950i);
                            lVar3.f4980d = eVar;
                            mVar.A = lVar3;
                        } else if (!Intrinsics.e(str, lVar2.b)) {
                            lVar2.b = str;
                            e eVar2 = lVar2.f4980d;
                            if (eVar2 != null) {
                                eVar2.f(str, mVar.p, mVar.q, mVar.r, mVar.s, mVar.t, mVar.u);
                            }
                        }
                        c0.e(mVar);
                        c0.d(mVar);
                        androidx.compose.ui.node.k.f(mVar);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        l lVar4 = mVar.A;
                        if (lVar4 == null) {
                            z2 = false;
                        } else {
                            lVar4.f4979c = zBooleanValue;
                            c0.e(mVar);
                            c0.d(mVar);
                            androidx.compose.ui.node.k.f(mVar);
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        final int i4 = 2;
        b0Var.a(androidx.compose.ui.semantics.m.f8240m, new androidx.compose.ui.semantics.a(null, new Function1(this) { // from class: androidx.compose.foundation.text.modifiers.k
            public final /* synthetic */ m b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:27:0x00ae  */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                androidx.compose.ui.unit.d dVar;
                x0 x0Var;
                int i5 = i4;
                boolean z2 = true;
                m mVar = this.b;
                switch (i5) {
                    case 0:
                        List list = (List) obj;
                        e eVarA1 = mVar.a1();
                        b1 b1Var = mVar.p;
                        d0 d0Var = mVar.v;
                        b1 b1VarF = b1.f(b1Var, d0Var != null ? d0Var.a() : a0.f7015k, 0L, null, null, 0L, null, 0, 0L, 16777214);
                        LayoutDirection layoutDirection = eVarA1.o;
                        x0 x0Var2 = null;
                        if (layoutDirection == null || (dVar = eVarA1.f4950i) == null) {
                            x0Var = null;
                        } else {
                            androidx.compose.ui.text.h hVar3 = new androidx.compose.ui.text.h(eVarA1.f4943a);
                            if (eVarA1.f4951j == null || eVarA1.n == null) {
                                x0Var = null;
                            } else {
                                long j2 = eVarA1.p & (-8589934589L);
                                EmptyList emptyList = EmptyList.f87280a;
                                int i6 = eVarA1.f4947f;
                                boolean z3 = eVarA1.f4946e;
                                int i7 = eVarA1.f4945d;
                                androidx.compose.ui.text.font.h hVar4 = eVarA1.f4944c;
                                x0Var = new x0(new w0(hVar3, b1VarF, emptyList, i6, z3, i7, dVar, layoutDirection, hVar4, j2), new x(new androidx.compose.runtime.internal.b(hVar3, b1VarF, emptyList, dVar, hVar4), j2, eVarA1.f4947f, eVarA1.f4945d), eVarA1.f4953l);
                            }
                        }
                        if (x0Var != null) {
                            list.add(x0Var);
                            x0Var2 = x0Var;
                        }
                        return Boolean.valueOf(x0Var2 != null);
                    case 1:
                        String str = ((androidx.compose.ui.text.h) obj).b;
                        l lVar2 = mVar.A;
                        if (lVar2 == null) {
                            l lVar3 = new l(mVar.o, str);
                            e eVar = new e(str, mVar.p, mVar.q, mVar.r, mVar.s, mVar.t, mVar.u);
                            eVar.d(mVar.a1().f4950i);
                            lVar3.f4980d = eVar;
                            mVar.A = lVar3;
                        } else if (!Intrinsics.e(str, lVar2.b)) {
                            lVar2.b = str;
                            e eVar2 = lVar2.f4980d;
                            if (eVar2 != null) {
                                eVar2.f(str, mVar.p, mVar.q, mVar.r, mVar.s, mVar.t, mVar.u);
                            }
                        }
                        c0.e(mVar);
                        c0.d(mVar);
                        androidx.compose.ui.node.k.f(mVar);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        l lVar4 = mVar.A;
                        if (lVar4 == null) {
                            z2 = false;
                        } else {
                            lVar4.f4979c = zBooleanValue;
                            c0.e(mVar);
                            c0.d(mVar);
                            androidx.compose.ui.node.k.f(mVar);
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        b0Var.a(androidx.compose.ui.semantics.m.n, new androidx.compose.ui.semantics.a(null, new androidx.activity.e(this, 15)));
        y.c(b0Var, r0);
    }

    @Override // androidx.compose.ui.p
    public final boolean P0() {
        return false;
    }

    public final e a1() {
        b1 b1Var = this.y;
        if (b1Var == null) {
            b1Var = this.p;
        }
        b1 b1Var2 = b1Var;
        if (this.x == null) {
            this.x = new e(this.o, b1Var2, this.q, this.r, this.s, this.t, this.u);
        }
        e eVar = this.x;
        eVar.getClass();
        return eVar;
    }

    @Override // androidx.compose.ui.node.w
    public final int b(n0 n0Var, y0 y0Var, int i2) {
        return t0.m(b1(n0Var).e(n0Var.getLayoutDirection()).c());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0031  */
    public final e b1(androidx.compose.ui.layout.b1 b1Var) {
        e eVarA1;
        if (c1(1)) {
            b1 b1Var2 = this.y;
            if (b1Var2 == null) {
                b1Var2 = this.p;
            }
            a1().f(this.o, b1Var2, this.q, this.r, this.s, this.t, this.u);
        }
        l lVar = this.A;
        if (lVar == null) {
            eVarA1 = a1();
        } else {
            if (!lVar.f4979c) {
                lVar = null;
            }
            if (lVar == null || (eVarA1 = lVar.f4980d) == null) {
                eVarA1 = a1();
            }
        }
        eVarA1.d(b1Var);
        return eVarA1;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0016  */
    @Override // androidx.compose.ui.node.o
    public final void c(h0 h0Var) {
        e eVarA1;
        if (this.n) {
            l lVar = this.A;
            if (lVar == null) {
                eVarA1 = a1();
            } else {
                if (!lVar.f4979c) {
                    lVar = null;
                }
                if (lVar == null || (eVarA1 = lVar.f4980d) == null) {
                    eVarA1 = a1();
                }
            }
            androidx.compose.ui.text.a aVar = eVarA1.f4951j;
            if (aVar == null) {
                androidx.compose.foundation.internal.a.b("Internal Error: ParagraphLayoutCache could not provide a Paragraph during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: (layoutCache=" + this.x + ", textSubstitution=" + this.A + ')');
                androidx.work.impl.model.p.e();
                return;
            }
            androidx.compose.ui.graphics.y yVarK = h0Var.f7814a.b.k();
            boolean z = eVarA1.f4952k;
            if (z) {
                long j2 = eVarA1.f4953l;
                yVarK.save();
                yVarK.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (int) (j2 >> 32), (int) (j2 & 4294967295L), 1);
            }
            try {
                c1(2);
                b1 b1Var = this.y;
                if (b1Var == null) {
                    b1Var = this.p;
                }
                s0 s0Var = b1Var.f8379a;
                androidx.compose.ui.text.style.k kVar = s0Var.f8644m;
                if (kVar == null) {
                    kVar = androidx.compose.ui.text.style.k.b;
                }
                androidx.compose.ui.text.style.k kVar2 = kVar;
                androidx.compose.ui.graphics.y0 y0Var = s0Var.n;
                if (y0Var == null) {
                    y0Var = androidx.compose.ui.graphics.y0.f7445d;
                }
                androidx.compose.ui.graphics.y0 y0Var2 = y0Var;
                androidx.compose.ui.graphics.drawscope.e eVar = s0Var.p;
                if (eVar == null) {
                    eVar = androidx.compose.ui.graphics.drawscope.g.f7088a;
                }
                androidx.compose.ui.graphics.drawscope.e eVar2 = eVar;
                androidx.compose.ui.graphics.w wVarC = s0Var.f8633a.c();
                if (wVarC != null) {
                    aVar.g(yVarK, wVarC, b1Var.f8379a.f8633a.a(), y0Var2, kVar2, eVar2);
                } else {
                    d0 d0Var = this.v;
                    long jA = d0Var != null ? d0Var.a() : a0.f7015k;
                    if (jA == 16) {
                        jA = b1Var.c() != 16 ? b1Var.c() : a0.b;
                    }
                    aVar.f(yVarK, jA, y0Var2, kVar2, eVar2);
                }
            } finally {
                if (z) {
                    yVarK.a();
                }
            }
        }
    }

    public final boolean c1(int i2) {
        b1 b1Var = this.y;
        b1 b1Var2 = this.p;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.f87429a = b1Var2;
        androidx.compose.ui.node.k.l(this, "StyleOuterNode", new androidx.compose.foundation.lazy.grid.o(20));
        b1 b1Var3 = (b1) ref$ObjectRef.f87429a;
        this.y = b1Var3;
        if (b1Var == null) {
            return false;
        }
        return !b1Var.equals(b1Var3);
    }

    @Override // androidx.compose.ui.node.w
    public final int d(n0 n0Var, y0 y0Var, int i2) {
        return b1(n0Var).a(i2, n0Var.getLayoutDirection());
    }

    @Override // androidx.compose.ui.node.w
    public final int e(n0 n0Var, y0 y0Var, int i2) {
        return b1(n0Var).a(i2, n0Var.getLayoutDirection());
    }

    @Override // androidx.compose.ui.node.w
    public final int f(n0 n0Var, y0 y0Var, int i2) {
        return t0.m(b1(n0Var).e(n0Var.getLayoutDirection()).b());
    }

    @Override // androidx.compose.ui.node.w
    public final a1 i(androidx.compose.ui.layout.b1 b1Var, y0 y0Var, long j2) {
        Trace.beginSection("TextStringSimpleNode::measure");
        try {
            e eVarB1 = b1(b1Var);
            boolean zB = eVarB1.b(j2, b1Var.getLayoutDirection());
            androidx.compose.ui.text.b0 b0Var = eVarB1.n;
            if (b0Var != null) {
                b0Var.a();
            }
            androidx.compose.ui.text.a aVar = eVarB1.f4951j;
            aVar.getClass();
            n nVar = aVar.f8303d;
            long j3 = eVarB1.f4953l;
            if (zB) {
                androidx.compose.ui.node.k.g(this, 2).o1();
                HashMap map = this.w;
                if (map == null) {
                    map = new HashMap(2);
                    this.w = map;
                }
                map.put(androidx.compose.ui.layout.b.f7615a, Integer.valueOf(Math.round(nVar.d(0))));
                map.put(androidx.compose.ui.layout.b.b, Integer.valueOf(Math.round(nVar.d(nVar.f8333g - 1))));
            }
            int i2 = (int) (j3 >> 32);
            int i3 = (int) (j3 & 4294967295L);
            t1 t1VarR = y0Var.R(com.facebook.appevents.f.r(i2, i2, i3, i3));
            HashMap map2 = this.w;
            map2.getClass();
            return b1Var.c0(i2, i3, map2, new p1(t1VarR, 5));
        } finally {
            Trace.endSection();
        }
    }
}
