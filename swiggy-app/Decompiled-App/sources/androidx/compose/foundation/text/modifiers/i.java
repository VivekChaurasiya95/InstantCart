package androidx.compose.foundation.text.modifiers;

import android.os.Trace;
import androidx.compose.foundation.layout.l0;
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
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.s0;
import androidx.compose.ui.text.w0;
import androidx.compose.ui.text.x;
import androidx.compose.ui.text.x0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes.dex */
public final class i extends p implements w, o, x1 {
    public Map A;
    public d B;
    public g C;
    public h D;
    public androidx.compose.ui.text.h o;
    public b1 p;
    public androidx.compose.ui.text.font.h q;
    public Function1 r;
    public int s;
    public boolean t;
    public int u;
    public int v;
    public List w;
    public Function1 x;
    public d0 y;
    public Function1 z;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.foundation.text.modifiers.g] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    @Override // androidx.compose.ui.node.x1
    public final void I0(b0 b0Var) {
        g gVar = this.C;
        ?? r0 = gVar;
        if (gVar == null) {
            final int i2 = 0;
            ?? r1 = new Function1(this) { // from class: androidx.compose.foundation.text.modifiers.g
                public final /* synthetic */ i b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    x0 x0Var;
                    boolean z;
                    int i3 = i2;
                    i iVar = this.b;
                    switch (i3) {
                        case 0:
                            List list = (List) obj;
                            x0 x0Var2 = iVar.a1().n;
                            if (x0Var2 != null) {
                                w0 w0Var = x0Var2.f8700a;
                                androidx.compose.ui.text.h hVar = w0Var.f8684a;
                                b1 b1Var = iVar.p;
                                d0 d0Var = iVar.y;
                                x0Var = new x0(new w0(hVar, b1.f(b1Var, d0Var != null ? d0Var.a() : a0.f7015k, 0L, null, null, 0L, null, 0, 0L, 16777214), w0Var.f8685c, w0Var.f8686d, w0Var.f8687e, w0Var.f8688f, w0Var.f8689g, w0Var.f8690h, w0Var.f8691i, w0Var.f8692j), x0Var2.b, x0Var2.f8701c);
                                list.add(x0Var);
                            } else {
                                x0Var = null;
                            }
                            return Boolean.valueOf(x0Var != null);
                        case 1:
                            androidx.compose.ui.text.h hVar2 = (androidx.compose.ui.text.h) obj;
                            h hVar3 = iVar.D;
                            if (hVar3 == null) {
                                h hVar4 = new h(iVar.o, hVar2);
                                d dVar = new d(hVar2, iVar.p, iVar.q, iVar.s, iVar.t, iVar.u, iVar.v, EmptyList.f87280a);
                                dVar.d(iVar.a1().f4939j);
                                hVar4.d(dVar);
                                iVar.D = hVar4;
                            } else if (!Intrinsics.e(hVar2, hVar3.b())) {
                                hVar3.f(hVar2);
                                d dVarA = hVar3.a();
                                if (dVarA != null) {
                                    dVarA.g(hVar2, iVar.p, iVar.q, iVar.s, iVar.t, iVar.u, iVar.v, EmptyList.f87280a);
                                }
                            }
                            c0.e(iVar);
                            c0.d(iVar);
                            androidx.compose.ui.node.k.f(iVar);
                            return Boolean.TRUE;
                        default:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            h hVar5 = iVar.D;
                            if (hVar5 == null) {
                                z = false;
                            } else {
                                Function1 function1 = iVar.z;
                                if (function1 != null) {
                                    function1.invoke(hVar5);
                                }
                                h hVar6 = iVar.D;
                                if (hVar6 != null) {
                                    hVar6.e(zBooleanValue);
                                }
                                c0.e(iVar);
                                c0.d(iVar);
                                androidx.compose.ui.node.k.f(iVar);
                                z = true;
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            this.C = r1;
            r0 = r1;
        }
        androidx.compose.ui.text.h hVar = this.o;
        kotlin.reflect.k[] kVarArr = y.f8268a;
        b0Var.a(androidx.compose.ui.semantics.w.C, z.c(hVar));
        h hVar2 = this.D;
        if (hVar2 != null) {
            androidx.compose.ui.text.h hVarB = hVar2.b();
            androidx.compose.ui.semantics.a0 a0Var = androidx.compose.ui.semantics.w.D;
            kotlin.reflect.k[] kVarArr2 = y.f8268a;
            kotlin.reflect.k kVar = kVarArr2[16];
            b0Var.a(a0Var, hVarB);
            boolean zC = hVar2.c();
            androidx.compose.ui.semantics.a0 a0Var2 = androidx.compose.ui.semantics.w.E;
            kotlin.reflect.k kVar2 = kVarArr2[17];
            b0Var.a(a0Var2, Boolean.valueOf(zC));
        }
        final int i3 = 1;
        b0Var.a(androidx.compose.ui.semantics.m.f8239l, new androidx.compose.ui.semantics.a(null, new Function1(this) { // from class: androidx.compose.foundation.text.modifiers.g
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                x0 x0Var;
                boolean z;
                int i4 = i3;
                i iVar = this.b;
                switch (i4) {
                    case 0:
                        List list = (List) obj;
                        x0 x0Var2 = iVar.a1().n;
                        if (x0Var2 != null) {
                            w0 w0Var = x0Var2.f8700a;
                            androidx.compose.ui.text.h hVar3 = w0Var.f8684a;
                            b1 b1Var = iVar.p;
                            d0 d0Var = iVar.y;
                            x0Var = new x0(new w0(hVar3, b1.f(b1Var, d0Var != null ? d0Var.a() : a0.f7015k, 0L, null, null, 0L, null, 0, 0L, 16777214), w0Var.f8685c, w0Var.f8686d, w0Var.f8687e, w0Var.f8688f, w0Var.f8689g, w0Var.f8690h, w0Var.f8691i, w0Var.f8692j), x0Var2.b, x0Var2.f8701c);
                            list.add(x0Var);
                        } else {
                            x0Var = null;
                        }
                        return Boolean.valueOf(x0Var != null);
                    case 1:
                        androidx.compose.ui.text.h hVar4 = (androidx.compose.ui.text.h) obj;
                        h hVar5 = iVar.D;
                        if (hVar5 == null) {
                            h hVar6 = new h(iVar.o, hVar4);
                            d dVar = new d(hVar4, iVar.p, iVar.q, iVar.s, iVar.t, iVar.u, iVar.v, EmptyList.f87280a);
                            dVar.d(iVar.a1().f4939j);
                            hVar6.d(dVar);
                            iVar.D = hVar6;
                        } else if (!Intrinsics.e(hVar4, hVar5.b())) {
                            hVar5.f(hVar4);
                            d dVarA = hVar5.a();
                            if (dVarA != null) {
                                dVarA.g(hVar4, iVar.p, iVar.q, iVar.s, iVar.t, iVar.u, iVar.v, EmptyList.f87280a);
                            }
                        }
                        c0.e(iVar);
                        c0.d(iVar);
                        androidx.compose.ui.node.k.f(iVar);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        h hVar7 = iVar.D;
                        if (hVar7 == null) {
                            z = false;
                        } else {
                            Function1 function1 = iVar.z;
                            if (function1 != null) {
                                function1.invoke(hVar7);
                            }
                            h hVar8 = iVar.D;
                            if (hVar8 != null) {
                                hVar8.e(zBooleanValue);
                            }
                            c0.e(iVar);
                            c0.d(iVar);
                            androidx.compose.ui.node.k.f(iVar);
                            z = true;
                        }
                        return Boolean.valueOf(z);
                }
            }
        }));
        final int i4 = 2;
        b0Var.a(androidx.compose.ui.semantics.m.f8240m, new androidx.compose.ui.semantics.a(null, new Function1(this) { // from class: androidx.compose.foundation.text.modifiers.g
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                x0 x0Var;
                boolean z;
                int i5 = i4;
                i iVar = this.b;
                switch (i5) {
                    case 0:
                        List list = (List) obj;
                        x0 x0Var2 = iVar.a1().n;
                        if (x0Var2 != null) {
                            w0 w0Var = x0Var2.f8700a;
                            androidx.compose.ui.text.h hVar3 = w0Var.f8684a;
                            b1 b1Var = iVar.p;
                            d0 d0Var = iVar.y;
                            x0Var = new x0(new w0(hVar3, b1.f(b1Var, d0Var != null ? d0Var.a() : a0.f7015k, 0L, null, null, 0L, null, 0, 0L, 16777214), w0Var.f8685c, w0Var.f8686d, w0Var.f8687e, w0Var.f8688f, w0Var.f8689g, w0Var.f8690h, w0Var.f8691i, w0Var.f8692j), x0Var2.b, x0Var2.f8701c);
                            list.add(x0Var);
                        } else {
                            x0Var = null;
                        }
                        return Boolean.valueOf(x0Var != null);
                    case 1:
                        androidx.compose.ui.text.h hVar4 = (androidx.compose.ui.text.h) obj;
                        h hVar5 = iVar.D;
                        if (hVar5 == null) {
                            h hVar6 = new h(iVar.o, hVar4);
                            d dVar = new d(hVar4, iVar.p, iVar.q, iVar.s, iVar.t, iVar.u, iVar.v, EmptyList.f87280a);
                            dVar.d(iVar.a1().f4939j);
                            hVar6.d(dVar);
                            iVar.D = hVar6;
                        } else if (!Intrinsics.e(hVar4, hVar5.b())) {
                            hVar5.f(hVar4);
                            d dVarA = hVar5.a();
                            if (dVarA != null) {
                                dVarA.g(hVar4, iVar.p, iVar.q, iVar.s, iVar.t, iVar.u, iVar.v, EmptyList.f87280a);
                            }
                        }
                        c0.e(iVar);
                        c0.d(iVar);
                        androidx.compose.ui.node.k.f(iVar);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        h hVar7 = iVar.D;
                        if (hVar7 == null) {
                            z = false;
                        } else {
                            Function1 function1 = iVar.z;
                            if (function1 != null) {
                                function1.invoke(hVar7);
                            }
                            h hVar8 = iVar.D;
                            if (hVar8 != null) {
                                hVar8.e(zBooleanValue);
                            }
                            c0.e(iVar);
                            c0.d(iVar);
                            androidx.compose.ui.node.k.f(iVar);
                            z = true;
                        }
                        return Boolean.valueOf(z);
                }
            }
        }));
        b0Var.a(androidx.compose.ui.semantics.m.n, new androidx.compose.ui.semantics.a(null, new androidx.compose.foundation.relocation.b(this, 7)));
        y.c(b0Var, r0);
    }

    @Override // androidx.compose.ui.p
    public final boolean P0() {
        return false;
    }

    public final d a1() {
        if (this.B == null) {
            this.B = new d(this.o, this.p, this.q, this.s, this.t, this.u, this.v, this.w);
        }
        d dVar = this.B;
        dVar.getClass();
        return dVar;
    }

    @Override // androidx.compose.ui.node.w
    public final int b(n0 n0Var, y0 y0Var, int i2) {
        return t0.m(b1(n0Var).e(n0Var.getLayoutDirection()).c());
    }

    public final d b1(androidx.compose.ui.unit.d dVar) {
        d dVarA;
        h hVar = this.D;
        if (hVar != null && hVar.c() && (dVarA = hVar.a()) != null) {
            dVarA.d(dVar);
            return dVarA;
        }
        d dVarA1 = a1();
        dVarA1.d(dVar);
        return dVarA1;
    }

    @Override // androidx.compose.ui.node.o
    public final void c(h0 h0Var) {
        if (this.n) {
            androidx.compose.ui.graphics.y yVarK = h0Var.f7814a.b.k();
            d dVarB1 = b1(h0Var);
            x0 x0Var = dVarB1.n;
            if (x0Var == null) {
                com.facebook.appevents.h.j(dVarB1, "Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: ");
                return;
            }
            x xVar = x0Var.b;
            boolean z = true;
            boolean z2 = x0Var.d() && this.s != 3;
            if (z2) {
                long j2 = x0Var.f8701c;
                androidx.compose.ui.geometry.c cVarA = u.a(0L, (((long) Float.floatToRawIntBits((int) (j2 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j2 & 4294967295L))) & 4294967295L));
                yVarK.save();
                androidx.compose.ui.graphics.y.e(yVarK, cVarA);
            }
            try {
                s0 s0Var = this.p.f8379a;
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
                    in.swiggy.android.nux.loginlimit.h.v(xVar, yVarK, wVarC, this.p.f8379a.f8633a.a(), y0Var2, kVar2, eVar2);
                } else {
                    d0 d0Var = this.y;
                    long jA = d0Var != null ? d0Var.a() : a0.f7015k;
                    if (jA == 16) {
                        jA = this.p.c() != 16 ? this.p.c() : a0.b;
                    }
                    xVar.i(yVarK, jA, y0Var2, kVar2, eVar2);
                }
                if (z2) {
                    yVarK.a();
                }
                h hVar = this.D;
                if (!((hVar == null || !hVar.c()) ? kotlin.jvm.internal.m.F(this.o) : false)) {
                    List list = this.w;
                    if (list != null && !list.isEmpty()) {
                        z = false;
                    }
                    if (z) {
                        return;
                    }
                }
                h0Var.a();
            } catch (Throwable th) {
                if (!z2) {
                    throw th;
                }
                yVarK.a();
                throw th;
            }
        }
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
        Trace.beginSection("TextAnnotatedStringNode:measure");
        try {
            d dVarB1 = b1(b1Var);
            boolean zC = dVarB1.c(j2, b1Var.getLayoutDirection());
            x0 x0Var = dVarB1.n;
            if (x0Var == null) {
                throw new IllegalStateException("Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: " + dVarB1);
            }
            long j3 = x0Var.f8701c;
            x0Var.b.f8693a.a();
            if (zC) {
                androidx.compose.ui.node.k.g(this, 2).o1();
                Function1 function1 = this.r;
                if (function1 != null) {
                    function1.invoke(x0Var);
                }
                Map linkedHashMap = this.A;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap(2);
                }
                linkedHashMap.put(androidx.compose.ui.layout.b.f7615a, Integer.valueOf(Math.round(x0Var.f8702d)));
                linkedHashMap.put(androidx.compose.ui.layout.b.b, Integer.valueOf(Math.round(x0Var.f8703e)));
                this.A = linkedHashMap;
            }
            Function1 function2 = this.x;
            if (function2 != null) {
                function2.invoke(x0Var.f8704f);
            }
            int i2 = (int) (j3 >> 32);
            int i3 = (int) (j3 & 4294967295L);
            t1 t1VarR = y0Var.R(com.facebook.appevents.f.r(i2, i2, i3, i3));
            Map map = this.A;
            map.getClass();
            a1 a1VarC0 = b1Var.c0(i2, i3, map, new l0(t1VarR, 5));
            Trace.endSection();
            return a1VarC0;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
