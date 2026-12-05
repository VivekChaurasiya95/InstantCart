package in.swiggy.android.track.v4.ui.orderinfo;

import androidx.compose.foundation.layout.k;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.ui.n;
import defpackage.w;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.track.v4.data.trackactions.g;
import in.swiggy.android.track.v4.data.trackactions.j;
import in.swiggy.android.track.v4.data.trackactions.l;
import in.swiggy.android.track.v4.ui.orderinfo.widgets.e;
import in.swiggy.android.track.v4.ui.orderinfo.widgets.h;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.d;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f67311a;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f67312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f67313d;

    public b(ArrayList arrayList, Function0 function0, Function1 function1, boolean z) {
        this.f67311a = arrayList;
        this.b = function1;
        this.f67312c = function0;
        this.f67313d = z;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2;
        androidx.compose.foundation.lazy.d dVar = (androidx.compose.foundation.lazy.d) obj;
        int iIntValue = ((Number) obj2).intValue();
        m mVar = (m) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i2 = (((i0) mVar).g(dVar) ? 4 : 2) | iIntValue2;
        } else {
            i2 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i2 |= ((i0) mVar).e(iIntValue) ? 32 : 16;
        }
        i0 i0Var = (i0) mVar;
        if (i0Var.Z(i2 & 1, (i2 & 147) != 146)) {
            l lVar = (l) this.f67311a.get(iIntValue);
            i0Var.j0(6816442);
            boolean z = lVar instanceof in.swiggy.android.track.v4.data.trackactions.b;
            n nVar = n.b;
            if (z) {
                i0Var.j0(6858973);
                i0Var.j0(1043118094);
                d0 d0Var = (d0) i0Var.k(e0.f44707a);
                i0Var.s(false);
                d0Var.getClass();
                in.swiggy.android.discovery.b.b((in.swiggy.android.track.v4.data.trackactions.b) lVar, k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var, 0);
                i0Var.s(false);
            } else if (lVar instanceof j) {
                i0Var.j0(7163858);
                j jVar = (j) lVar;
                i0Var.j0(1043118094);
                d0 d0Var2 = (d0) i0Var.k(e0.f44707a);
                i0Var.s(false);
                d0Var2.getClass();
                h.e(jVar, this.b, this.f67312c, this.f67313d, k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var, 0);
                i0Var.s(false);
            } else if (lVar instanceof g) {
                i0Var.j0(7683604);
                i0Var.j0(1043118094);
                d0 d0Var3 = (d0) i0Var.k(e0.f44707a);
                i0Var.s(false);
                d0Var3.getClass();
                e.e((g) lVar, k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var, 0);
                i0Var.s(false);
            } else {
                if (!(lVar instanceof in.swiggy.android.track.v4.data.trackactions.k)) {
                    throw w.y(-138327447, i0Var, false);
                }
                i0Var.j0(-138289986);
                i0Var.s(false);
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }
}
