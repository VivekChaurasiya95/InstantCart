package in.swiggy.address.v5.ui;

import androidx.compose.animation.core.w1;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y2;
import androidx.compose.ui.platform.t1;
import com.google.mlkit.common.MlKitException;
import in.swiggy.android.dls.compose.theme.w;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29001a = 1;
    public final /* synthetic */ y2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y2 f29002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.address.v5.ui.permissionCard.d f29003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.address.v5.actionHandler.a f29004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.address.ui.addAddress.b f29005f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function1 f29006g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.address.v5.actionHandler.b f29007h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ y2 f29008i;

    public /* synthetic */ b(y2 y2Var, y2 y2Var2, in.swiggy.address.v5.ui.permissionCard.d dVar, in.swiggy.address.v5.actionHandler.a aVar, in.swiggy.address.ui.addAddress.b bVar, Function1 function1, in.swiggy.address.v5.actionHandler.b bVar2, y2 y2Var3) {
        this.b = y2Var;
        this.f29002c = y2Var2;
        this.f29003d = dVar;
        this.f29004e = aVar;
        this.f29005f = bVar;
        this.f29006g = function1;
        this.f29007h = bVar2;
        this.f29008i = y2Var3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f29001a) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    i0Var.j0(468356887);
                    w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    long jQ1 = wVar.Q1();
                    k0 k0Var = n2.f3607c;
                    in.swiggy.address.v5.ui.permissionCard.d dVar = this.f29003d;
                    w1 w1VarI = androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6);
                    k0Var.getClass();
                    u.b(androidx.compose.ui.j.a(k0Var, t1.a(), new androidx.compose.foundation.text.selection.h(dVar instanceof in.swiggy.address.v5.ui.permissionCard.e, w1VarI, 2)), null, jQ1, 0L, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(-1676635422, new b(this.b, this.f29002c, dVar, this.f29004e, this.f29005f, this.f29006g, this.f29007h, this.f29008i), i0Var), i0Var, 1572864, 58);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            default:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    f fVar = (f) this.b.getValue();
                    if (Intrinsics.e(fVar, j.f29057a)) {
                        i0Var2.j0(1823893950);
                        i0Var2.s(false);
                    } else {
                        if (!(fVar instanceof m)) {
                            throw defpackage.w.y(-633902294, i0Var2, false);
                        }
                        i0Var2.j0(1823985059);
                        m mVar3 = (m) fVar;
                        in.swiggy.koordinates.core.e eVar = mVar3.f29069a;
                        in.swiggy.address.v5.ui.map.data.a aVar = mVar3.f29072e;
                        k kVar = mVar3.f29074g;
                        in.swiggy.address.ui.map.data.b bVar = mVar3.f29070c;
                        float f2 = mVar3.b;
                        float f3 = mVar3.f29073f;
                        boolean z = mVar3.f29075h;
                        in.swiggy.android.swiggylynx.utils.f fVar2 = mVar3.f29076i;
                        boolean z2 = mVar3.f29077j;
                        boolean z3 = mVar3.f29078k;
                        in.swiggy.android.dls.compose.tooltip.i iVar = (in.swiggy.android.dls.compose.tooltip.i) this.f29002c.getValue();
                        boolean z4 = this.f29003d instanceof in.swiggy.address.v5.ui.permissionCard.e;
                        boolean z5 = mVar3.f29079l;
                        in.swiggy.address.v5.actionHandler.a aVar2 = this.f29004e;
                        in.swiggy.address.ui.addAddress.b bVar2 = this.f29005f;
                        in.swiggy.address.v5.ui.map.n.c(eVar, kVar, bVar, aVar2, aVar, f2, f3, z, bVar2, fVar2, z2, z3, iVar, z4, z5, this.f29006g, i0Var2, 0);
                        boolean zBooleanValue = ((Boolean) this.f29008i.getValue()).booleanValue();
                        in.swiggy.address.v5.actionHandler.b bVar3 = this.f29007h;
                        boolean zI = i0Var2.i(bVar3);
                        Object objU = i0Var2.U();
                        w0 w0Var = androidx.compose.runtime.l.f6605a;
                        if (zI || objU == w0Var) {
                            objU = new d(bVar3, 0);
                            i0Var2.t0(objU);
                        }
                        Function0 function0 = (Function0) objU;
                        boolean zI2 = i0Var2.i(bVar3);
                        Object objU2 = i0Var2.U();
                        if (zI2 || objU2 == w0Var) {
                            objU2 = new d(bVar3, 1);
                            i0Var2.t0(objU2);
                        }
                        in.swiggy.android.widget.grid.meals.view.di.a.e(zBooleanValue, bVar2, function0, (Function0) objU2, i0Var2, 0);
                        i0Var2.s(false);
                    }
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ b(in.swiggy.address.v5.ui.permissionCard.d dVar, y2 y2Var, y2 y2Var2, in.swiggy.address.v5.actionHandler.a aVar, in.swiggy.address.ui.addAddress.b bVar, Function1 function1, in.swiggy.address.v5.actionHandler.b bVar2, y2 y2Var3) {
        this.f29003d = dVar;
        this.b = y2Var;
        this.f29002c = y2Var2;
        this.f29004e = aVar;
        this.f29005f = bVar;
        this.f29006g = function1;
        this.f29007h = bVar2;
        this.f29008i = y2Var3;
    }
}
