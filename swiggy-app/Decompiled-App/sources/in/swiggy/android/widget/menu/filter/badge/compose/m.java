package in.swiggy.android.widget.menu.filter.badge.compose;

import android.view.View;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class m implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f75286a;
    public final /* synthetic */ in.swiggy.android.widget.menu.filter.badge.compose.kit.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.dls.imageloading.a f75287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.c f75288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f75289e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function1 f75290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f75291g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function2 f75292h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Function2 f75293i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.snapshots.s f75294j;

    public m(List list, in.swiggy.android.widget.menu.filter.badge.compose.kit.j jVar, in.swiggy.android.dls.imageloading.a aVar, kotlin.jvm.functions.c cVar, boolean z, Function1 function1, View view, Function2 function2, Function2 function3, androidx.compose.runtime.snapshots.s sVar) {
        this.f75286a = list;
        this.b = jVar;
        this.f75287c = aVar;
        this.f75288d = cVar;
        this.f75289e = z;
        this.f75290f = function1;
        this.f75291g = view;
        this.f75292h = function2;
        this.f75293i = function3;
        this.f75294j = sVar;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2;
        androidx.compose.foundation.lazy.d dVar = (androidx.compose.foundation.lazy.d) obj;
        int iIntValue = ((Number) obj2).intValue();
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj3;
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
            in.swiggy.android.widget.menu.filter.badge.compose.kit.l lVar = (in.swiggy.android.widget.menu.filter.badge.compose.kit.l) this.f75286a.get(iIntValue);
            i0Var.j0(-597324309);
            in.swiggy.android.widget.menu.filter.badge.compose.kit.t tVar = this.b.f75263g;
            boolean zG = i0Var.g(lVar);
            kotlin.jvm.functions.c cVar = this.f75288d;
            boolean zG2 = zG | i0Var.g(cVar);
            boolean z = this.f75289e;
            boolean zH = zG2 | i0Var.h(z);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zH || objU == w0Var) {
                objU = new i(this.f75294j, lVar, cVar, z);
                i0Var.t0(objU);
            }
            Function1 function1 = (Function1) objU;
            Function1 function2 = this.f75290f;
            boolean zG3 = i0Var.g(function2) | i0Var.g(lVar);
            Object objU2 = i0Var.U();
            if (zG3 || objU2 == w0Var) {
                objU2 = new j(function2, lVar);
                i0Var.t0(objU2);
            }
            Function0 function0 = (Function0) objU2;
            boolean zG4 = i0Var.g(lVar);
            View view = this.f75291g;
            boolean zI = zG4 | i0Var.i(view);
            Function2 function3 = this.f75292h;
            boolean zG5 = zI | i0Var.g(function3);
            Object objU3 = i0Var.U();
            if (zG5 || objU3 == w0Var) {
                objU3 = new k(0, lVar, view, function3);
                i0Var.t0(objU3);
            }
            Function1 function4 = (Function1) objU3;
            boolean zI2 = i0Var.i(view);
            Function2 function5 = this.f75293i;
            boolean zG6 = zI2 | i0Var.g(function5) | i0Var.g(lVar);
            Object objU4 = i0Var.U();
            if (zG6 || objU4 == w0Var) {
                objU4 = new k(view, function5, lVar);
                i0Var.t0(objU4);
            }
            p.g(lVar, tVar, this.f75287c, function1, function0, function4, (Function1) objU4, i0Var, 0);
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }
}
