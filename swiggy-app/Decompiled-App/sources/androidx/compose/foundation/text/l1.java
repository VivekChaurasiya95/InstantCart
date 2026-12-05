package androidx.compose.foundation.text;

import androidx.compose.material.i4;
import androidx.compose.material.j4;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class l1 implements androidx.compose.ui.layout.z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4903a;
    public final Object b;

    public /* synthetic */ l1(Object obj, int i2) {
        this.f4903a = i2;
        this.b = obj;
    }

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final androidx.compose.ui.layout.a1 mo3measure3p2s80s(androidx.compose.ui.layout.b1 b1Var, List list, long j2) {
        androidx.compose.ui.layout.t1 t1VarR;
        int i2 = this.f4903a;
        int i3 = 18;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return b1Var.c0(androidx.compose.ui.unit.b.i(j2), androidx.compose.ui.unit.b.h(j2), kotlin.collections.p0.c(), new androidx.activity.compose.i(i3, list, this));
            case 1:
                androidx.compose.ui.layout.t1 t1Var = null;
                if (((Function2) obj) != null) {
                    int size = list.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size) {
                            androidx.compose.ui.util.a.c("Collection contains no element matching the predicate.");
                            androidx.work.impl.model.p.e();
                            return null;
                        }
                        androidx.compose.ui.layout.y0 y0Var = (androidx.compose.ui.layout.y0) list.get(i4);
                        if (Intrinsics.e(androidx.compose.ui.layout.f0.e(y0Var), ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)) {
                            t1VarR = y0Var.R(androidx.compose.ui.unit.b.b(j2, 0, 0, 0, 0, 11));
                        } else {
                            i4++;
                        }
                    }
                } else {
                    t1VarR = null;
                }
                int iMax = Math.max(t1VarR != null ? t1VarR.f7711a : 0, 0);
                float f2 = j4.b;
                int iS = b1Var.S(48.0f);
                return b1Var.c0(iMax, iS, kotlin.collections.p0.c(), new i4(t1VarR, t1Var, b1Var, iMax, iS, t1VarR != null ? Integer.valueOf(t1VarR.g0(androidx.compose.ui.layout.b.f7615a)) : null, t1VarR != null ? Integer.valueOf(t1VarR.g0(androidx.compose.ui.layout.b.b)) : null));
            case 2:
                b1Var.getClass();
                list.getClass();
                int iS2 = b1Var.S(58.0f);
                final in.swiggy.android.compose.search.result.veg.f fVar = (in.swiggy.android.compose.search.result.veg.f) obj;
                int i5 = fVar.f37201i;
                Integer numValueOf = i5 != 0 ? Integer.valueOf(i5) : null;
                int iIntValue = numValueOf != null ? numValueOf.intValue() : iS2 - b1Var.S(9.0f);
                final int iS3 = ((int) (iIntValue * fVar.f37200h)) - b1Var.S(1.0f);
                final int iS4 = b1Var.S(6.0f);
                final int iS5 = b1Var.S(4.0f);
                Integer num = fVar.f37202j;
                int iIntValue2 = num != null ? num.intValue() : (iS4 * 2) + iS3;
                final int i6 = (iS5 * 2) + iIntValue;
                final androidx.compose.ui.layout.t1 t1VarR2 = ((androidx.compose.ui.layout.y0) list.get(0)).R(com.facebook.appevents.f.s(iIntValue2, i6));
                final androidx.compose.ui.layout.t1 t1VarR3 = ((androidx.compose.ui.layout.y0) list.get(1)).R(com.facebook.appevents.f.s(iS3, iIntValue));
                androidx.compose.ui.layout.y0 y0Var2 = (androidx.compose.ui.layout.y0) list.get(2);
                int iS6 = iS3 - b1Var.S(12.0f);
                if (iS6 < 0) {
                    iS6 = 0;
                }
                final androidx.compose.ui.layout.t1 t1VarR4 = y0Var2.R(androidx.compose.ui.unit.c.b(0, iS6, 0, iIntValue, 5));
                final int iS7 = b1Var.S(30.0f);
                final androidx.compose.ui.layout.t1 t1VarR5 = ((androidx.compose.ui.layout.y0) list.get(3)).R(com.facebook.appevents.f.s(iS7, b1Var.S(14.0f)));
                int iG = androidx.compose.ui.unit.c.g(iIntValue2, j2);
                final int iF = androidx.compose.ui.unit.c.f(iS2, j2);
                final int i7 = iIntValue;
                final int i8 = iIntValue2;
                return b1Var.c0(iG, iF, kotlin.collections.p0.c(), new Function1() { // from class: in.swiggy.android.compose.search.result.veg.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        s1 s1Var = (s1) obj2;
                        s1Var.getClass();
                        int iB = kotlin.math.c.b((iF - i6) / 2.0f);
                        int i9 = iS4;
                        int i10 = i8 - (i9 * 2);
                        int i11 = iS3;
                        int i12 = ((i10 - i11) / 2) + i9;
                        int i13 = iS5 + iB;
                        int iB2 = kotlin.math.c.b(((i7 - s1Var.S(6.0f)) - s1Var.S(8.0f)) * 0.5f) + s1Var.S(6.0f);
                        int i14 = fVar.f37203k;
                        Integer numValueOf2 = Integer.valueOf(i14);
                        if (i14 == 0) {
                            numValueOf2 = null;
                        }
                        int i15 = iB2 + i13;
                        int iIntValue3 = (numValueOf2 != null ? numValueOf2.intValue() : s1Var.S(3.0f)) + i15;
                        int iA = w.a(i11, iS7, 2, i12);
                        s1Var.f(t1VarR2, 0, iB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        s1Var.f(t1VarR3, i12, i13, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        t1 t1Var2 = t1VarR4;
                        s1Var.f(t1Var2, w.a(i11, t1Var2.f7711a, 2, i12), i15 - t1Var2.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        s1Var.f(t1VarR5, iA, iIntValue3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        return Unit.f87273a;
                    }
                });
            case 3:
                b1Var.getClass();
                list.getClass();
                androidx.compose.ui.layout.t1 t1VarR6 = ((androidx.compose.ui.layout.y0) list.get(0)).R(j2);
                ArrayList arrayList = new ArrayList();
                int i9 = 0;
                for (Object obj2 : ((in.swiggy.android.composer.feature.referral.data.w) obj).b) {
                    int i10 = i9 + 1;
                    if (i9 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    arrayList.add(((androidx.compose.ui.layout.y0) list.get(i10)).R(j2));
                    i9 = i10;
                }
                int i11 = t1VarR6.b;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    i11 += ((androidx.compose.ui.layout.t1) it.next()).b;
                }
                return b1Var.c0(androidx.compose.ui.unit.b.i(j2), i11, kotlin.collections.p0.c(), new in.swiggy.android.compose.search.result.l0(i3, t1VarR6, arrayList));
            default:
                in.swiggy.android.widget.restaurant.collection.header.compose.kit.g gVar = (in.swiggy.android.widget.restaurant.collection.header.compose.kit.g) obj;
                b1Var.getClass();
                list.getClass();
                long jB = androidx.compose.ui.unit.b.b(j2, 0, 0, 0, 0, 10);
                androidx.compose.ui.layout.t1 t1VarR7 = ((androidx.compose.ui.layout.y0) list.get(0)).R(jB);
                int iS8 = t1VarR7.f7711a > 0 ? b1Var.S(gVar.f77185d) : 0;
                androidx.compose.ui.layout.y0 y0Var3 = (androidx.compose.ui.layout.y0) list.get(1);
                int i12 = (androidx.compose.ui.unit.b.i(j2) - t1VarR7.f7711a) - iS8;
                androidx.compose.ui.layout.t1 t1VarR8 = y0Var3.R(androidx.compose.ui.unit.b.b(jB, 0, i12 < 0 ? 0 : i12, 0, 0, 13));
                androidx.compose.ui.layout.t1 t1VarR9 = ((androidx.compose.ui.layout.y0) list.get(2)).R(jB);
                int i13 = t1VarR8.b;
                int i14 = t1VarR7.b;
                int i15 = i13 < i14 ? (i14 - i13) / 2 : 0;
                int i16 = i15 + i13;
                int iS9 = i16 + (t1VarR9.b > 0 ? b1Var.S(4.0f) : 0);
                return b1Var.c0(androidx.compose.ui.unit.b.i(j2) == Integer.MAX_VALUE ? Math.max(t1VarR7.f7711a + iS8 + t1VarR8.f7711a, t1VarR9.f7711a) : androidx.compose.ui.unit.b.i(j2), Math.max(t1VarR7.b, Math.max(i16, iS9 + t1VarR9.b)), kotlin.collections.p0.c(), new in.swiggy.android.dodigitalmenu.ui.compose.i(t1VarR7, t1VarR8, iS8, i15, t1VarR9, iS9));
        }
    }
}
