package in.swiggy.android.composer.feature.settings.ui;

import androidx.appcompat.app.c0;
import androidx.compose.animation.core.u;
import androidx.compose.animation.w1;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.y;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.g;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import com.google.android.exoplayer2.r;
import defpackage.w;
import in.swiggy.android.composer.feature.referral.ui.v;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.widget.discovery.card.compose.kit.k;
import in.swiggy.android.widget.discovery.card.compose.kit.s;
import in.swiggy.android.widget.discovery.card.compose.kit.t;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38872a = 1;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f38873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f38874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f38875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f38876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f38877g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f38878h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f38879i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f38880j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f38881k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f38882l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f38883m;
    public final /* synthetic */ Object n;

    public /* synthetic */ c(h1 h1Var, k kVar, List list, d0 d0Var, g1 g1Var, g1 g1Var2, boolean z, r rVar, y2 y2Var, h1 h1Var2, h1 h1Var3, h1 h1Var4, h1 h1Var5) {
        this.f38873c = h1Var;
        this.f38874d = kVar;
        this.f38875e = list;
        this.f38876f = d0Var;
        this.f38877g = g1Var;
        this.f38878h = g1Var2;
        this.b = z;
        this.f38879i = rVar;
        this.f38880j = y2Var;
        this.f38881k = h1Var2;
        this.f38882l = h1Var3;
        this.f38883m = h1Var4;
        this.n = h1Var5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f38872a;
        Object obj3 = this.n;
        Object obj4 = this.f38883m;
        Object obj5 = this.f38882l;
        Object obj6 = this.f38881k;
        Object obj7 = this.f38880j;
        Object obj8 = this.f38879i;
        Object obj9 = this.f38878h;
        Object obj10 = this.f38877g;
        Object obj11 = this.f38876f;
        Object obj12 = this.f38875e;
        Object obj13 = this.f38874d;
        Object obj14 = this.f38873c;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                f.k((in.swiggy.android.composer.feature.settings.ui.state.e) obj14, (Function2) obj13, (Function1) obj12, (Function0) obj10, (Function0) obj9, (Function0) obj8, (Function1) obj11, (Function0) obj7, (Function0) obj6, (Function0) obj5, (Function0) obj4, this.b, (ThemeType) obj3, (m) obj, j.t(9));
                break;
            default:
                h1 h1Var = (h1) obj14;
                final k kVar = (k) obj13;
                final List list = (List) obj12;
                final d0 d0Var = (d0) obj11;
                final g1 g1Var = (g1) obj10;
                final g1 g1Var2 = (g1) obj9;
                final r rVar = (r) obj8;
                final y2 y2Var = (y2) obj7;
                final h1 h1Var2 = (h1) obj6;
                final h1 h1Var3 = (h1) obj5;
                final h1 h1Var4 = (h1) obj4;
                final h1 h1Var5 = (h1) obj3;
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    n nVar = n.b;
                    q qVarE = n2.e(nVar, 1.0f);
                    Object objU = i0Var.U();
                    if (objU == l.f6605a) {
                        objU = new in.swiggy.android.dls.compose.filterchip.dropdown.k(15, h1Var);
                        i0Var.t0(objU);
                    }
                    q qVarH = androidx.compose.ui.layout.i0.h(qVarE, 0L, 0.3f, (Function1) objU, 4);
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    q qVarD = androidx.compose.ui.j.d(i0Var, qVarH);
                    g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                    j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    q qVarE2 = n2.e(nVar, 1.0f);
                    final boolean z = this.b;
                    z2.a(qVarE2, null, false, androidx.compose.runtime.internal.g.d(-978764397, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.discovery.card.compose.i
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj15, Object obj16, Object obj17) {
                            y yVar = (y) obj15;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj16;
                            int iIntValue2 = ((Integer) obj17).intValue();
                            yVar.getClass();
                            if ((iIntValue2 & 6) == 0) {
                                iIntValue2 |= ((i0) mVar2).g(yVar) ? 4 : 2;
                            }
                            i0 i0Var2 = (i0) mVar2;
                            if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                final in.swiggy.android.widget.discovery.card.compose.kit.k kVar2 = kVar;
                                float f2 = kVar2.f70430i;
                                float f3 = kVar2.n;
                                float f4 = kVar2.f70434m;
                                float f5 = kVar2.f70432k;
                                final List list2 = list;
                                float size = f2 * list2.size();
                                int size2 = list2.size() - 1;
                                if (size2 < 0) {
                                    size2 = 0;
                                }
                                boolean z2 = (((float) size2) * f5) + size > yVar.d();
                                d0 d0Var2 = d0Var;
                                boolean zG = i0Var2.g(d0Var2);
                                Object objU2 = i0Var2.U();
                                w0 w0Var = androidx.compose.runtime.l.f6605a;
                                if (zG || objU2 == w0Var) {
                                    objU2 = new androidx.compose.foundation.gestures.snapping.c(d0Var2, androidx.compose.foundation.gestures.snapping.j.f3465a);
                                    i0Var2.t0(objU2);
                                }
                                androidx.compose.foundation.gestures.snapping.i iVar = (androidx.compose.foundation.gestures.snapping.i) objU2;
                                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
                                u uVarA = w1.a(i0Var2);
                                boolean zG2 = i0Var2.g(dVar) | i0Var2.g(iVar) | i0Var2.g(uVarA);
                                Object objU3 = i0Var2.U();
                                if (zG2 || objU3 == w0Var) {
                                    objU3 = new androidx.compose.foundation.gestures.snapping.f(iVar, uVarA, androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, null, 5));
                                    i0Var2.t0(objU3);
                                }
                                androidx.compose.foundation.gestures.snapping.f fVar = (androidx.compose.foundation.gestures.snapping.f) objU3;
                                androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(f5, true, new c0(false));
                                c2 c2VarC = androidx.compose.foundation.layout.k.c(f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
                                q qVarF = f0.f(n2.e(androidx.compose.ui.n.b, 1.0f), new v(f4, f3, 1));
                                float f6 = kVar2.f70431j;
                                int i3 = kVar2.f70427f;
                                q qVarG = n2.g(qVarF, (kVar2.f70433l * (i3 - 1)) + (f6 * i3));
                                boolean zI = i0Var2.i(list2) | i0Var2.g(kVar2);
                                final g1 g1Var3 = g1Var;
                                boolean zG3 = zI | i0Var2.g(g1Var3);
                                final g1 g1Var4 = g1Var2;
                                boolean zG4 = zG3 | i0Var2.g(g1Var4);
                                final boolean z3 = z;
                                boolean zH = zG4 | i0Var2.h(z3);
                                final r rVar2 = rVar;
                                boolean zI2 = zH | i0Var2.i(rVar2);
                                final y2 y2Var2 = y2Var;
                                boolean zG5 = zI2 | i0Var2.g(y2Var2);
                                final h1 h1Var6 = h1Var2;
                                boolean zG6 = zG5 | i0Var2.g(h1Var6);
                                boolean z4 = z2;
                                Object objU4 = i0Var2.U();
                                if (zG6 || objU4 == w0Var) {
                                    final h1 h1Var7 = h1Var3;
                                    final h1 h1Var8 = h1Var4;
                                    final h1 h1Var9 = h1Var5;
                                    Function1 function1 = new Function1() { // from class: in.swiggy.android.widget.discovery.card.compose.b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj18) {
                                            androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) obj18;
                                            lVar.getClass();
                                            final List list3 = list2;
                                            int size3 = list3.size();
                                            in.swiggy.android.composer.common.u uVar = new in.swiggy.android.composer.common.u(list3, 5);
                                            final g1 g1Var5 = g1Var3;
                                            final g1 g1Var6 = g1Var4;
                                            final h1 h1Var10 = h1Var6;
                                            final h1 h1Var11 = h1Var7;
                                            final h1 h1Var12 = h1Var8;
                                            final h1 h1Var13 = h1Var9;
                                            final y2 y2Var3 = y2Var2;
                                            final r rVar3 = rVar2;
                                            final in.swiggy.android.widget.discovery.card.compose.kit.k kVar3 = kVar2;
                                            final boolean z5 = z3;
                                            androidx.compose.foundation.lazy.l.o(lVar, size3, uVar, new androidx.compose.runtime.internal.f(new kotlin.jvm.functions.d() { // from class: in.swiggy.android.widget.discovery.card.compose.c
                                                /* JADX WARN: Multi-variable type inference failed */
                                                /* JADX WARN: Type inference failed for: r12v2, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
                                                /* JADX WARN: Type inference failed for: r12v3 */
                                                /* JADX WARN: Type inference failed for: r12v5, types: [androidx.compose.runtime.i0] */
                                                /* JADX WARN: Type inference failed for: r12v6 */
                                                /* JADX WARN: Type inference failed for: r12v7 */
                                                /* JADX WARN: Type inference failed for: r13v3 */
                                                /* JADX WARN: Type inference failed for: r13v4, types: [int] */
                                                /* JADX WARN: Type inference failed for: r13v9 */
                                                /* JADX WARN: Type inference failed for: r20v0, types: [androidx.compose.runtime.m] */
                                                @Override // kotlin.jvm.functions.d
                                                public final Object invoke(Object obj19, Object obj20, Object obj21, Object obj22) {
                                                    Iterator it;
                                                    androidx.compose.ui.n nVar2;
                                                    boolean z6;
                                                    int iIntValue3 = ((Integer) obj20).intValue();
                                                    androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj21;
                                                    int iIntValue4 = ((Integer) obj22).intValue();
                                                    ((androidx.compose.foundation.lazy.d) obj19).getClass();
                                                    if ((iIntValue4 & 48) == 0) {
                                                        iIntValue4 |= ((i0) mVar3).e(iIntValue3) ? 32 : 16;
                                                    }
                                                    boolean z7 = true;
                                                    boolean z8 = false;
                                                    i0 i0Var3 = (i0) mVar3;
                                                    if (i0Var3.Z(iIntValue4 & 1, (iIntValue4 & 145) != 144)) {
                                                        in.swiggy.android.widget.discovery.card.compose.kit.k kVar4 = kVar3;
                                                        float f7 = kVar4.f70433l;
                                                        float f8 = kVar4.f70431j;
                                                        float f9 = kVar4.f70430i;
                                                        a0 a0VarA = z.a(new androidx.compose.foundation.layout.h(f7, true, new c0(false)), androidx.compose.ui.b.f6890m, i0Var3, 0);
                                                        int iHashCode2 = Long.hashCode(i0Var3.T);
                                                        androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                                                        androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
                                                        q qVarD2 = androidx.compose.ui.j.d(i0Var3, nVar3);
                                                        androidx.compose.ui.node.g.N0.getClass();
                                                        Function0 function2 = androidx.compose.ui.node.f.b;
                                                        i0Var3.n0();
                                                        if (i0Var3.S) {
                                                            i0Var3.l(function2);
                                                        } else {
                                                            i0Var3.w0();
                                                        }
                                                        androidx.compose.runtime.j.r(i0Var3, a0VarA, androidx.compose.ui.node.f.f7797g);
                                                        androidx.compose.runtime.j.r(i0Var3, kVarM2, androidx.compose.ui.node.f.f7796f);
                                                        androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                                                        androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                                                        androidx.compose.runtime.j.r(i0Var3, qVarD2, androidx.compose.ui.node.f.f7794d);
                                                        i0Var3.j0(-263468238);
                                                        Iterator it2 = ((Iterable) list3.get(iIntValue3)).iterator();
                                                        ?? r12 = i0Var3;
                                                        while (it2.hasNext()) {
                                                            n nVar4 = (n) it2.next();
                                                            boolean z9 = nVar4 instanceof l;
                                                            final h1 h1Var14 = h1Var10;
                                                            Object obj23 = androidx.compose.runtime.l.f6605a;
                                                            if (z9) {
                                                                r12.j0(-944429221);
                                                                l lVar2 = (l) nVar4;
                                                                final int i4 = lVar2.f70494a;
                                                                s2 s2Var = (s2) g1Var5;
                                                                final ?? I = i4 == s2Var.i() ? ((s2) g1Var6).i() : z8;
                                                                in.swiggy.android.widget.discovery.card.compose.kit.l lVar3 = lVar2.b;
                                                                s sVar = (s) CollectionsKt.W(I, lVar3.f70436c);
                                                                boolean z10 = (i4 == s2Var.i() && ((Boolean) h1Var11.getValue()).booleanValue()) ? z7 : z8;
                                                                boolean zBooleanValue = ((Boolean) h1Var12.getValue()).booleanValue();
                                                                boolean zBooleanValue2 = ((Boolean) y2Var3.getValue()).booleanValue();
                                                                boolean zBooleanValue3 = ((Boolean) h1Var13.getValue()).booleanValue();
                                                                boolean zG7 = r12.g(h1Var14);
                                                                it = it2;
                                                                Object objU5 = r12.U();
                                                                if (zG7 || objU5 == obj23) {
                                                                    objU5 = new in.swiggy.android.track.v4.ui.orderinfo.widgets.a(2, h1Var14);
                                                                    r12.t0(objU5);
                                                                }
                                                                Function0 function3 = (Function0) objU5;
                                                                boolean zG8 = r12.g(h1Var14) | r12.e(i4) | r12.e(I);
                                                                Object objU6 = r12.U();
                                                                if (zG8 || objU6 == obj23) {
                                                                    final int i5 = 0;
                                                                    objU6 = new Function0() { // from class: in.swiggy.android.widget.discovery.card.compose.d
                                                                        @Override // kotlin.jvm.functions.Function0
                                                                        public final Object invoke() {
                                                                            int i6 = i5;
                                                                            h1 h1Var15 = h1Var14;
                                                                            int i7 = I;
                                                                            int i8 = i4;
                                                                            switch (i6) {
                                                                                case 0:
                                                                                    ((Function1) h1Var15.getValue()).invoke(new in.swiggy.android.widget.discovery.card.compose.kit.c(i8, i7));
                                                                                    break;
                                                                                default:
                                                                                    ((Function1) h1Var15.getValue()).invoke(new in.swiggy.android.widget.discovery.card.compose.kit.b(i8, i7));
                                                                                    break;
                                                                            }
                                                                            return Unit.f87273a;
                                                                        }
                                                                    };
                                                                    r12.t0(objU6);
                                                                }
                                                                Function0 function4 = (Function0) objU6;
                                                                boolean zG9 = r12.g(h1Var14) | r12.e(i4) | r12.e(I);
                                                                Object objU7 = r12.U();
                                                                if (zG9 || objU7 == obj23) {
                                                                    final int i6 = 1;
                                                                    objU7 = new Function0() { // from class: in.swiggy.android.widget.discovery.card.compose.d
                                                                        @Override // kotlin.jvm.functions.Function0
                                                                        public final Object invoke() {
                                                                            int i7 = i6;
                                                                            h1 h1Var15 = h1Var14;
                                                                            int i8 = I;
                                                                            int i9 = i4;
                                                                            switch (i7) {
                                                                                case 0:
                                                                                    ((Function1) h1Var15.getValue()).invoke(new in.swiggy.android.widget.discovery.card.compose.kit.c(i9, i8));
                                                                                    break;
                                                                                default:
                                                                                    ((Function1) h1Var15.getValue()).invoke(new in.swiggy.android.widget.discovery.card.compose.kit.b(i9, i8));
                                                                                    break;
                                                                            }
                                                                            return Unit.f87273a;
                                                                        }
                                                                    };
                                                                    r12.t0(objU7);
                                                                }
                                                                nVar2 = nVar3;
                                                                ?? r20 = r12;
                                                                k.b(lVar3, sVar, z10, z5, zBooleanValue, rVar3, zBooleanValue2, zBooleanValue3, function3, function4, (Function0) objU7, n2.g(n2.s(nVar3, f9), f8), r20, 0);
                                                                r12 = r20;
                                                                r12.s(false);
                                                                z6 = false;
                                                            } else {
                                                                it = it2;
                                                                nVar2 = nVar3;
                                                                if (nVar4 instanceof m) {
                                                                    r12.j0(1909252966);
                                                                    t tVar = ((m) nVar4).f70496a;
                                                                    boolean zG10 = r12.g(h1Var14);
                                                                    Object objU8 = r12.U();
                                                                    if (zG10 || objU8 == obj23) {
                                                                        objU8 = new in.swiggy.android.track.v4.ui.orderinfo.widgets.a(3, h1Var14);
                                                                        r12.t0(objU8);
                                                                    }
                                                                    Function0 function5 = (Function0) objU8;
                                                                    boolean zG11 = r12.g(h1Var14);
                                                                    Object objU9 = r12.U();
                                                                    if (zG11 || objU9 == obj23) {
                                                                        objU9 = new in.swiggy.android.track.v4.ui.orderinfo.widgets.a(4, h1Var14);
                                                                        r12.t0(objU9);
                                                                    }
                                                                    k.g(tVar, function5, (Function0) objU9, n2.g(n2.s(nVar2, f9), f8), r12, 0);
                                                                    z6 = false;
                                                                    r12.s(false);
                                                                } else {
                                                                    z6 = false;
                                                                    if (nVar4 != null) {
                                                                        throw w.y(1909195660, r12, false);
                                                                    }
                                                                    r12.j0(1909274676);
                                                                    n1.a(r12, n2.g(n2.s(nVar2, f9), f8));
                                                                    r12.s(false);
                                                                }
                                                            }
                                                            nVar3 = nVar2;
                                                            z8 = z6;
                                                            z7 = true;
                                                            it2 = it;
                                                            r12 = r12;
                                                        }
                                                        r12.s(z8);
                                                        r12.s(true);
                                                    } else {
                                                        i0Var3.c0();
                                                    }
                                                    return Unit.f87273a;
                                                }
                                            }, true, -397345985), 4);
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var2.t0(function1);
                                    objU4 = function1;
                                }
                                androidx.compose.foundation.lazy.s.c(qVarG, d0Var2, c2VarC, hVar, null, fVar, z4, null, (Function1) objU4, i0Var2, 0, 296);
                            } else {
                                i0Var2.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var), i0Var, 3078, 6);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ c(in.swiggy.android.composer.feature.settings.ui.state.e eVar, Function2 function2, Function1 function1, Function0 function0, Function0 function3, Function0 function4, Function1 function5, Function0 function6, Function0 function7, Function0 function8, Function0 function9, boolean z, ThemeType themeType, int i2) {
        this.f38873c = eVar;
        this.f38874d = function2;
        this.f38875e = function1;
        this.f38877g = function0;
        this.f38878h = function3;
        this.f38879i = function4;
        this.f38876f = function5;
        this.f38880j = function6;
        this.f38881k = function7;
        this.f38882l = function8;
        this.f38883m = function9;
        this.b = z;
        this.n = themeType;
    }
}
