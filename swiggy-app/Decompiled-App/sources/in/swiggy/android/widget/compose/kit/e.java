package in.swiggy.android.widget.compose.kit;

import android.content.res.Configuration;
import androidx.compose.foundation.layout.n2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.foundation.lazy.layout.l f69867a = new androidx.compose.foundation.lazy.layout.l(0.25f);
    public static final androidx.compose.foundation.lazy.layout.l b = new androidx.compose.foundation.lazy.layout.l(0.15f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.compose.foundation.lazy.layout.l f69868c = new androidx.compose.foundation.lazy.layout.l(0.2f);

    public static final void a(final x0 x0Var, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        final int i3;
        androidx.compose.runtime.y1 y1VarW;
        Function2 function2;
        androidx.compose.foundation.shape.f fVar;
        androidx.compose.ui.q qVar2;
        androidx.compose.ui.q qVarJ;
        final x0 x0Var2 = x0Var;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1800387179);
        int i4 = 2;
        int i5 = (i0Var.i(x0Var2) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        final int i6 = 0;
        if (i0Var.Z(i5 & 1, (i5 & 19) != 18)) {
            ArrayList arrayList = x0Var2.f69989a;
            float f2 = x0Var2.f69991d;
            float f3 = x0Var2.f69990c;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!StringsKt.T((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList2.isEmpty()) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    function2 = new Function2(x0Var2, qVar, i2, i6) { // from class: in.swiggy.android.widget.compose.kit.y0

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f70001a;
                        public final /* synthetic */ x0 b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ androidx.compose.ui.q f70002c;

                        {
                            this.f70001a = i6;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            int i7 = this.f70001a;
                            androidx.compose.ui.q qVar3 = this.f70002c;
                            x0 x0Var3 = this.b;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                            ((Integer) obj3).getClass();
                            switch (i7) {
                                case 0:
                                    e.a(x0Var3, qVar3, mVar2, androidx.compose.runtime.j.t(9));
                                    break;
                                default:
                                    e.a(x0Var3, qVar3, mVar2, androidx.compose.runtime.j.t(9));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            } else {
                int size = arrayList2.size() - 1;
                if (size < 0) {
                    size = 0;
                }
                int iS = ((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).S(f3);
                androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(x0Var2.f69992e);
                androidx.compose.ui.q qVarP = n2.p(qVar, (size * f2) + f3, f3);
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarP);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                i0Var.j0(-1654382466);
                Iterator it = kotlin.ranges.r.i(kotlin.collections.a0.h(arrayList2)).iterator();
                while (it.hasNext()) {
                    int iNextInt = ((kotlin.collections.k0) it).nextInt();
                    int size2 = (arrayList2.size() - 1) - iNextInt;
                    int i7 = iS;
                    coil.request.k kVarC = in.swiggy.android.utils.toolargetool.d.C(r.a(iS, iS, 224, x0Var2.b, (String) arrayList2.get(iNextInt), true, false, false, false), ImageBucket.AGGRESSIVE, i0Var, 48);
                    androidx.compose.ui.layout.p pVar = x0Var2.f69994g;
                    androidx.compose.ui.graphics.painter.c cVar = x0Var2.f69995h;
                    androidx.compose.ui.q qVarE = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarO = n2.o(androidx.compose.foundation.layout.n1.h(size2 * f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i4, qVarE), f3);
                    if (androidx.compose.ui.unit.g.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) > 0) {
                        androidx.compose.foundation.shape.f fVar2 = fVarB;
                        qVarE = androidx.compose.ui.draw.n.e(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fVar2, false, 0L, 0L, 28);
                        qVar2 = qVarE;
                        fVar = fVar2;
                    } else {
                        fVar = fVarB;
                        qVar2 = qVarE;
                    }
                    float f4 = f2;
                    androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(qVarO.then(qVarE), fVar), x0Var2.f69993f, androidx.compose.ui.graphics.i0.b);
                    String str = (String) CollectionsKt.W(iNextInt, x0Var2.f69996i);
                    if (str == null || (qVarJ = j(qVar2, str)) == null) {
                        qVarJ = qVar2;
                    }
                    coil.compose.l.b(kVarC, null, qVarD2.then(qVarJ), cVar, cVar, cVar, null, null, null, pVar, null, i0Var, 299056, 0, 15296);
                    x0Var2 = x0Var;
                    f3 = f3;
                    fVarB = fVar;
                    i4 = 2;
                    arrayList2 = arrayList2;
                    f2 = f4;
                    iS = i7;
                }
                i0Var.s(false);
                i3 = 1;
                i0Var.s(true);
            }
            y1VarW.f6839d = function2;
        }
        i3 = 1;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2(x0Var, qVar, i2, i3) { // from class: in.swiggy.android.widget.compose.kit.y0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f70001a;
                public final /* synthetic */ x0 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f70002c;

                {
                    this.f70001a = i3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    int i8 = this.f70001a;
                    androidx.compose.ui.q qVar3 = this.f70002c;
                    x0 x0Var3 = this.b;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    ((Integer) obj3).getClass();
                    switch (i8) {
                        case 0:
                            e.a(x0Var3, qVar3, mVar2, androidx.compose.runtime.j.t(9));
                            break;
                        default:
                            e.a(x0Var3, qVar3, mVar2, androidx.compose.runtime.j.t(9));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final androidx.compose.ui.q b(float f2) {
        return androidx.compose.foundation.layout.c.a(f2, androidx.compose.ui.layout.f0.f(n2.e(androidx.compose.ui.n.b, 1.0f), new in.swiggy.android.widget.background.layout.compose.g(f2, 1)), false);
    }

    public static final androidx.compose.ui.q c(androidx.compose.ui.q qVar, Function0 function0) {
        qVar.getClass();
        function0.getClass();
        return d(qVar, function0, true);
    }

    public static final androidx.compose.ui.q d(androidx.compose.ui.q qVar, Function0 function0, boolean z) {
        qVar.getClass();
        function0.getClass();
        return androidx.compose.foundation.p.i(qVar, null, null, z, null, null, function0, 24);
    }

    public static final androidx.compose.ui.q e(androidx.compose.ui.q qVar, androidx.compose.ui.semantics.k kVar, Function0 function0) {
        qVar.getClass();
        function0.getClass();
        return androidx.compose.foundation.p.i(qVar, null, null, false, null, kVar, function0, 12);
    }

    public static final androidx.compose.ui.q f(androidx.compose.ui.q qVar, androidx.compose.ui.semantics.k kVar, String str, Function0 function0) {
        qVar.getClass();
        function0.getClass();
        return androidx.compose.foundation.p.i(qVar, null, null, false, str, kVar, function0, 4);
    }

    public static final androidx.compose.ui.q g(boolean z, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        function1.getClass();
        androidx.compose.runtime.h1 h1VarW = androidx.compose.runtime.t.w(function1, mVar);
        Boolean boolValueOf = Boolean.valueOf(z);
        boolean z2 = (((i2 & 14) ^ 6) > 4 && ((androidx.compose.runtime.i0) mVar).h(z)) || (i2 & 6) == 4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        boolean zG = z2 | i0Var.g(h1VarW);
        Object objU = i0Var.U();
        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (zG || objU == w0Var) {
            objU = new androidx.activity.compose.h(z, h1VarW, 5);
            i0Var.t0(objU);
        }
        androidx.compose.runtime.j.e(boolValueOf, (Function1) objU, i0Var);
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        if (!z) {
            i0Var.j0(-814665395);
            i0Var.s(false);
            return nVar;
        }
        i0Var.j0(-814825851);
        boolean zG2 = i0Var.g(h1VarW);
        Object objU2 = i0Var.U();
        if (zG2 || objU2 == w0Var) {
            objU2 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(11, h1VarW);
            i0Var.t0(objU2);
        }
        androidx.compose.ui.q qVarB = androidx.compose.ui.layout.j1.b(nVar, (Function1) objU2);
        i0Var.s(false);
        return qVarB;
    }

    public static final ArrayList h(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            b1 b1Var = null;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            h0 h0Var = (h0) obj;
            c1 c1Var = h0Var.f69890c;
            if (c1Var != null) {
                String str = c1Var.f69860a;
                String str2 = !StringsKt.T(str) ? str : null;
                if (str2 != null) {
                    String strI = h0Var.f69891d;
                    if (strI == null) {
                        strI = androidx.camera.camera2.internal.l.i(i2, "idx_");
                    }
                    b1Var = new b1(h0Var, i2, strI, str2, c1Var.b);
                }
            }
            if (b1Var != null) {
                arrayList.add(b1Var);
            }
            i2 = i3;
        }
        return arrayList;
    }

    public static final androidx.compose.ui.q i(androidx.compose.ui.q qVar, androidx.compose.foundation.interaction.l lVar) {
        qVar.getClass();
        lVar.getClass();
        return qVar.then(new n0(lVar));
    }

    public static final androidx.compose.ui.q j(androidx.compose.ui.q qVar, String str) {
        qVar.getClass();
        str.getClass();
        return androidx.compose.ui.platform.h2.g(androidx.compose.ui.semantics.r.b(qVar, false, new in.swiggy.android.viewmodels.g(16)), str);
    }

    public static final androidx.compose.ui.geometry.c k(androidx.compose.ui.layout.c0 c0Var) {
        c0Var.getClass();
        return kotlin.jvm.internal.u.a(c0Var.C(0L), com.facebook.appevents.cloudbridge.c.g0(c0Var.g()));
    }

    public static final androidx.compose.ui.q l(androidx.compose.ui.q qVar) {
        qVar.getClass();
        return androidx.compose.ui.semantics.r.b(qVar, false, new in.swiggy.android.viewmodels.g(15));
    }

    public static final androidx.compose.ui.q m(in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, androidx.compose.runtime.m mVar) {
        aVar.getClass();
        aVar2.getClass();
        boolean z = aVar instanceof k2;
        if (z && (aVar2 instanceof k2)) {
            androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
            i0Var.j0(153309119);
            i0Var.s(false);
            return b(((k2) aVar).b / ((k2) aVar2).b);
        }
        if (z && (aVar2 instanceof i2)) {
            androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
            i0Var2.j0(153664658);
            i0Var2.s(false);
            return b(1.0f / ((i2) aVar2).b);
        }
        boolean z2 = aVar instanceof e2;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        if (z2 && (aVar2 instanceof e2)) {
            androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
            i0Var3.j0(153974906);
            i0Var3.s(false);
            return n2.g(n2.s(nVar, ((e2) aVar).b), ((e2) aVar2).b);
        }
        if (z2 && (aVar2 instanceof i2)) {
            androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar;
            i0Var4.j0(154196897);
            i0Var4.s(false);
            float f2 = ((e2) aVar).b;
            return n2.g(n2.s(nVar, f2), f2 * ((i2) aVar2).b);
        }
        boolean z3 = aVar instanceof f2;
        if (z3 && (aVar2 instanceof i2)) {
            androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar;
            i0Var5.j0(154646366);
            i0Var5.s(false);
            return b(1.0f / ((i2) aVar2).b);
        }
        if (z3 && (aVar2 instanceof f2)) {
            androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar;
            i0Var6.j0(154853260);
            i0Var6.s(false);
            return b(((f2) aVar).b / ((f2) aVar2).b);
        }
        if (z && (aVar2 instanceof j2)) {
            androidx.compose.runtime.i0 i0Var7 = (androidx.compose.runtime.i0) mVar;
            i0Var7.j0(155075964);
            androidx.compose.ui.q qVarG = n2.g(n2.e(nVar, 1.0f), ((Configuration) i0Var7.k(AndroidCompositionLocals_androidKt.f7932a)).screenHeightDp * ((j2) aVar2).b);
            i0Var7.s(false);
            return qVarG;
        }
        if (z2 && (aVar2 instanceof j2)) {
            androidx.compose.runtime.i0 i0Var8 = (androidx.compose.runtime.i0) mVar;
            i0Var8.j0(155393807);
            androidx.compose.ui.q qVarG2 = n2.g(n2.s(nVar, ((e2) aVar).b), ((Configuration) i0Var8.k(AndroidCompositionLocals_androidKt.f7932a)).screenHeightDp * ((j2) aVar2).b);
            i0Var8.s(false);
            return qVarG2;
        }
        boolean z4 = aVar instanceof h2;
        if (z4 && (aVar2 instanceof e2)) {
            androidx.compose.runtime.i0 i0Var9 = (androidx.compose.runtime.i0) mVar;
            i0Var9.j0(155719648);
            i0Var9.s(false);
            float f3 = ((e2) aVar2).b;
            return n2.g(n2.s(nVar, ((h2) aVar).b * f3), f3);
        }
        if (z4 && (aVar2 instanceof j2)) {
            androidx.compose.runtime.i0 i0Var10 = (androidx.compose.runtime.i0) mVar;
            i0Var10.j0(155984171);
            float f4 = ((Configuration) i0Var10.k(AndroidCompositionLocals_androidKt.f7932a)).screenHeightDp * ((j2) aVar2).b;
            androidx.compose.ui.q qVarG3 = n2.g(n2.s(nVar, ((h2) aVar).b * f4), f4);
            i0Var10.s(false);
            return qVarG3;
        }
        if ((aVar instanceof g2) || (aVar instanceof j2) || z3 || (aVar instanceof i2) || z2 || z || z4) {
            androidx.compose.runtime.i0 i0Var11 = (androidx.compose.runtime.i0) mVar;
            i0Var11.j0(-410591559);
            i0Var11.s(false);
            return n2.f3607c;
        }
        if (aVar.equals(l2.b)) {
            androidx.compose.runtime.i0 i0Var12 = (androidx.compose.runtime.i0) mVar;
            i0Var12.j0(-410589836);
            i0Var12.s(false);
            return nVar;
        }
        androidx.compose.runtime.i0 i0Var13 = (androidx.compose.runtime.i0) mVar;
        i0Var13.j0(156646393);
        i0Var13.s(false);
        return n2.f3607c;
    }
}
