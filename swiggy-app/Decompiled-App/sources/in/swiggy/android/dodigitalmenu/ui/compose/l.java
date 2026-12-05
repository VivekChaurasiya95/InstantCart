package in.swiggy.android.dodigitalmenu.ui.compose;

import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.s0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.y1;
import androidx.compose.ui.layout.b2;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import androidx.work.impl.model.p;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.dls.compose.theme.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f46184a = 8.0f + 5.0f;

    public static final void a(q qVar, float f2, DMArrowDirection dMArrowDirection, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        DMArrowDirection dMArrowDirection2;
        q qVarO;
        i0 i0Var = (i0) mVar;
        i0Var.l0(16899904);
        int i3 = i2 | (i0Var.g(qVar) ? 4 : 2) | (i0Var.d(f2) ? 32 : 16) | (i0Var.e(dMArrowDirection.ordinal()) ? 256 : 128) | (i0Var.i(fVar) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jD1 = wVar.d1();
            int i4 = k.f46183a[dMArrowDirection.ordinal()];
            n nVar = n.b;
            if (i4 == 1) {
                qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 7);
            } else {
                if (i4 != 2) {
                    p.j();
                    return;
                }
                qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            }
            boolean zF = ((i3 & 112) == 32) | ((i3 & 896) == 256) | i0Var.f(jD1);
            Object objU = i0Var.U();
            if (zF || objU == androidx.compose.runtime.l.f6605a) {
                dMArrowDirection2 = dMArrowDirection;
                objU = new in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets.c(f2, dMArrowDirection2, jD1);
                i0Var.t0(objU);
            } else {
                dMArrowDirection2 = dMArrowDirection;
            }
            q qVarThen = androidx.compose.ui.draw.h.a(qVar, (Function1) objU).then(qVarO);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iJ = t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarThen);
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
            Function2 function2 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                defpackage.w.A(iJ, i0Var, iJ, function2);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            defpackage.w.B((i3 >> 9) & 14, fVar, i0Var, true);
        } else {
            dMArrowDirection2 = dMArrowDirection;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h(qVar, f2, dMArrowDirection2, fVar, i2);
        }
    }

    public static final void b(q qVar, final q qVar2, final boolean z, final float f2, DMArrowDirection dMArrowDirection, final androidx.compose.runtime.internal.f fVar, final androidx.compose.runtime.internal.f fVar2, androidx.compose.runtime.m mVar, int i2) {
        final DMArrowDirection dMArrowDirection2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1391607367);
        int i3 = i2 | (i0Var.g(qVar2) ? 32 : 16) | (i0Var.h(z) ? 256 : 128) | (i0Var.d(f2) ? 2048 : 1024) | 24576;
        if (i0Var.Z(i3 & 1, (599187 & i3) != 599186)) {
            dMArrowDirection2 = DMArrowDirection.SOUTH;
            boolean z2 = ((i3 & 112) == 32) | ((i3 & 896) == 256) | ((i3 & 7168) == 2048);
            Object objU = i0Var.U();
            if (z2 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new Function2() { // from class: in.swiggy.android.dodigitalmenu.ui.compose.j
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.List] */
                    /* JADX WARN: Type inference failed for: r4v14, types: [kotlin.collections.EmptyList] */
                    /* JADX WARN: Type inference failed for: r4v15 */
                    /* JADX WARN: Type inference failed for: r4v29, types: [java.util.ArrayList] */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Integer numValueOf;
                        ?? arrayList;
                        b2 b2Var = (b2) obj;
                        androidx.compose.ui.unit.b bVar = (androidx.compose.ui.unit.b) obj2;
                        b2Var.getClass();
                        List listN = b2Var.n(FirebaseAnalytics.Param.CONTENT, new androidx.compose.runtime.internal.f(new s0(fVar2, 10), true, 991101900));
                        ArrayList arrayList2 = new ArrayList(b0.q(listN, 10));
                        Iterator it = listN.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(((y0) it.next()).R(bVar.f8722a));
                        }
                        Iterator it2 = arrayList2.iterator();
                        Integer num = null;
                        if (it2.hasNext()) {
                            numValueOf = Integer.valueOf(((t1) it2.next()).b);
                            while (it2.hasNext()) {
                                Integer numValueOf2 = Integer.valueOf(((t1) it2.next()).b);
                                if (numValueOf.compareTo(numValueOf2) < 0) {
                                    numValueOf = numValueOf2;
                                }
                            }
                        } else {
                            numValueOf = null;
                        }
                        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
                        boolean z3 = z;
                        DMArrowDirection dMArrowDirection3 = dMArrowDirection2;
                        if (z3) {
                            List listN2 = b2Var.n("tooltip", new androidx.compose.runtime.internal.f(new h(qVar2, f2, dMArrowDirection3, fVar), true, -1105501967));
                            arrayList = new ArrayList(b0.q(listN2, 10));
                            Iterator it3 = listN2.iterator();
                            while (it3.hasNext()) {
                                arrayList.add(((y0) it3.next()).R(androidx.compose.ui.unit.b.b(bVar.f8722a, 0, 0, 0, 0, 10)));
                            }
                        } else {
                            arrayList = EmptyList.f87280a;
                        }
                        ?? r10 = arrayList;
                        Iterator it4 = ((Iterable) r10).iterator();
                        if (it4.hasNext()) {
                            Integer numValueOf3 = Integer.valueOf(((t1) it4.next()).b);
                            loop2: while (true) {
                                num = numValueOf3;
                                do {
                                    if (!it4.hasNext()) {
                                        break loop2;
                                    }
                                    numValueOf3 = Integer.valueOf(((t1) it4.next()).b);
                                } while (num.compareTo(numValueOf3) >= 0);
                            }
                        }
                        int iIntValue2 = num != null ? num.intValue() : 0;
                        int iS = iIntValue2 > 0 ? b2Var.S(l.f46184a) : 0;
                        int i4 = (iIntValue2 + iIntValue) - iS;
                        if (i4 < iIntValue) {
                            i4 = iIntValue;
                        }
                        return b2Var.c0(androidx.compose.ui.unit.b.i(bVar.f8722a), i4, p0.c(), new i(dMArrowDirection3, arrayList2, (List) r10, iIntValue2, iS, iIntValue));
                    }
                };
                i0Var.t0(objU);
            }
            f0.b(qVar, (Function2) objU, i0Var, 6, 0);
        } else {
            i0Var.c0();
            dMArrowDirection2 = dMArrowDirection;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.pop.t(qVar, qVar2, z, f2, dMArrowDirection2, fVar, fVar2, i2);
        }
    }
}
