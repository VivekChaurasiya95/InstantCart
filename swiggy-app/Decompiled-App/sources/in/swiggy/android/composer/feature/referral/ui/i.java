package in.swiggy.android.composer.feature.referral.ui;

import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.layout.z0;
import in.swiggy.android.composer.feature.referral.data.d1;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes5.dex */
public final class i implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d1 f38428a;
    public final /* synthetic */ float b;

    public i(d1 d1Var, float f2) {
        this.f38428a = d1Var;
        this.b = f2;
    }

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final a1 mo3measure3p2s80s(b1 b1Var, List list, final long j2) {
        int i2;
        t1 t1VarR;
        t1 t1VarR2;
        b1Var.getClass();
        list.getClass();
        final t1 t1VarR3 = ((y0) list.get(0)).R(j2);
        final t1 t1VarR4 = ((y0) list.get(1)).R(j2);
        final t1 t1VarR5 = ((y0) list.get(2)).R(j2);
        d1 d1Var = this.f38428a;
        t1 t1VarR6 = null;
        if (d1Var.f38187a != null) {
            i2 = 3;
            t1VarR = ((y0) list.get(3)).R(j2);
        } else {
            i2 = 2;
            t1VarR = null;
        }
        if (d1Var.b != null) {
            i2++;
            t1VarR2 = ((y0) list.get(i2)).R(j2);
        } else {
            t1VarR2 = null;
        }
        if (d1Var.f38191f != null && d1Var.f38190e != null) {
            t1VarR6 = ((y0) list.get(i2 + 1)).R(j2);
        }
        final t1 t1Var = t1VarR6;
        final int iH = (androidx.compose.ui.unit.b.h(j2) - t1VarR5.b) / 2;
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        int i3 = androidx.compose.ui.unit.b.i(j2);
        int iH2 = androidx.compose.ui.unit.b.h(j2);
        final float f2 = this.b;
        final t1 t1Var2 = t1VarR;
        final t1 t1Var3 = t1VarR2;
        return b1Var.c0(i3, iH2, kotlin.collections.p0.c(), new Function1() { // from class: in.swiggy.android.composer.feature.referral.ui.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                s1 s1Var = (s1) obj;
                s1Var.getClass();
                long j3 = j2;
                s1Var.f(t1VarR3, 0, androidx.compose.ui.unit.b.h(j3) / 2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                s1Var.f(t1VarR4, (int) (s1Var.l0() * 16.0f), (int) (s1Var.l0() * f2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                s1Var.f(t1VarR5, 0, iH, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                t1 t1Var4 = t1Var2;
                Ref$IntRef ref$IntRef2 = ref$IntRef;
                if (t1Var4 != null) {
                    s1Var.f(t1Var4, 0, (int) (((double) androidx.compose.ui.unit.b.h(j3)) * 0.64d), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    ref$IntRef2.f87427a = ((int) (((double) androidx.compose.ui.unit.b.h(j3)) * 0.64d)) + t1Var4.b + ref$IntRef2.f87427a;
                }
                t1 t1Var5 = t1Var3;
                if (t1Var5 != null) {
                    s1Var.f(t1Var5, 0, ref$IntRef2.f87427a + ((int) (s1Var.l0() * 8.0f)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    ref$IntRef2.f87427a = t1Var5.b + ((int) (s1Var.l0() * 8.0f)) + ref$IntRef2.f87427a;
                }
                t1 t1Var6 = t1Var;
                if (t1Var6 != null) {
                    s1Var.f(t1Var6, (androidx.compose.ui.unit.b.i(j3) / 2) - (t1Var6.f7711a / 2), ref$IntRef2.f87427a + ((int) (s1Var.l0() * 20.0f)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                return Unit.f87273a;
            }
        });
    }
}
