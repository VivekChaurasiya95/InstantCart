package in.swiggy.address.formV2.ui;

import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.z0;
import com.google.mlkit.common.MlKitException;
import in.swiggy.address.formV2.data.PoiLabellingXpVariant;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class z implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28361a = 0;
    public final /* synthetic */ in.swiggy.address.formV2.actionHandler.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f28363d;

    public /* synthetic */ z(y2 y2Var, in.swiggy.address.formV2.actionHandler.b bVar, y2 y2Var2) {
        this.f28362c = y2Var;
        this.b = bVar;
        this.f28363d = y2Var2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f28361a;
        Object obj3 = this.f28363d;
        Object obj4 = this.f28362c;
        switch (i2) {
            case 0:
                y2 y2Var = (y2) obj4;
                y2 y2Var2 = (y2) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(1 & iIntValue, (iIntValue & 3) != 2)) {
                    in.swiggy.address.formV2.data.j jVar = (in.swiggy.address.formV2.data.j) y2Var.getValue();
                    if (jVar == null) {
                        i0Var.j0(-880633815);
                    } else {
                        i0Var.j0(-880633814);
                        String str = (String) y2Var2.getValue();
                        in.swiggy.address.formV2.actionHandler.b bVar = this.b;
                        boolean zI = i0Var.i(bVar);
                        Object objU = i0Var.U();
                        w0 w0Var = androidx.compose.runtime.l.f6605a;
                        if (zI || objU == w0Var) {
                            AddressFormScreenKt$AddressFormScreen$13$1$1$1$1$1$1$1 addressFormScreenKt$AddressFormScreen$13$1$1$1$1$1$1$1 = new AddressFormScreenKt$AddressFormScreen$13$1$1$1$1$1$1$1(0, bVar, in.swiggy.address.formV2.actionHandler.b.class, "dismissFullScreenViewer", "dismissFullScreenViewer()V", 0);
                            i0Var.t0(addressFormScreenKt$AddressFormScreen$13$1$1$1$1$1$1$1);
                            objU = addressFormScreenKt$AddressFormScreen$13$1$1$1$1$1$1$1;
                        }
                        Function0 function0 = (Function0) ((kotlin.reflect.f) objU);
                        boolean zI2 = i0Var.i(bVar);
                        Object objU2 = i0Var.U();
                        if (zI2 || objU2 == w0Var) {
                            AddressFormScreenKt$AddressFormScreen$13$1$1$1$1$1$2$1 addressFormScreenKt$AddressFormScreen$13$1$1$1$1$1$2$1 = new AddressFormScreenKt$AddressFormScreen$13$1$1$1$1$1$2$1(0, bVar, in.swiggy.address.formV2.actionHandler.b.class, "onFullScreenPhotoPageChanged", "onFullScreenPhotoPageChanged()V", 0);
                            i0Var.t0(addressFormScreenKt$AddressFormScreen$13$1$1$1$1$1$2$1);
                            objU2 = addressFormScreenKt$AddressFormScreen$13$1$1$1$1$1$2$1;
                        }
                        androidx.transition.o.e(jVar, str, function0, (Function0) ((kotlin.reflect.f) objU2), i0Var, 0);
                    }
                    i0Var.s(false);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            default:
                in.swiggy.address.formV2.statemanagers.buildingPhoto.d dVar = (in.swiggy.address.formV2.statemanagers.buildingPhoto.d) obj4;
                in.swiggy.address.formV2.m mVar2 = (in.swiggy.address.formV2.m) obj3;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar3;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    k0 k0Var = n2.f3607c;
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, k0Var);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function1 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function1);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                    h1 h1VarD = androidx.compose.runtime.t.d(dVar.f27938g, i0Var2, 0);
                    h1 h1VarD2 = androidx.compose.runtime.t.d(dVar.f27939h, i0Var2, 0);
                    h1 h1VarD3 = androidx.compose.runtime.t.d(dVar.f27933a, i0Var2, 0);
                    in.swiggy.address.formV2.statemanagers.a aVar = (in.swiggy.address.formV2.statemanagers.a) mVar2.C.getF87262a();
                    in.swiggy.address.formV2.statemanagers.i iVar = mVar2.E;
                    if (iVar == null) {
                        Intrinsics.l("receiverDetailsComponentState");
                        throw null;
                    }
                    in.swiggy.address.formV2.statemanagers.f fVar = mVar2.F;
                    if (fVar == null) {
                        Intrinsics.l("locationDetailsComponentState");
                        throw null;
                    }
                    in.swiggy.address.formV2.statemanagers.p pVar = mVar2.G;
                    if (pVar == null) {
                        Intrinsics.l("saveAsComponentState");
                        throw null;
                    }
                    in.swiggy.address.formV2.statemanagers.c cVar = mVar2.H;
                    if (cVar == null) {
                        Intrinsics.l("directionsComponentState");
                        throw null;
                    }
                    in.swiggy.address.formV2.statemanagers.k kVar = (in.swiggy.address.formV2.statemanagers.k) mVar2.I.getF87262a();
                    kotlinx.coroutines.flow.d0 d0Var = mVar2.p;
                    PoiLabellingXpVariant poiLabellingXpVariant = mVar2.f27869j;
                    in.swiggy.address.formV2.actionHandler.b bVar2 = this.b;
                    w.a(aVar, iVar, fVar, pVar, cVar, dVar, kVar, bVar2, d0Var, poiLabellingXpVariant, i0Var2, 0);
                    androidx.compose.animation.o.d(((Boolean) h1VarD.getValue()).booleanValue(), null, androidx.compose.animation.c0.e(androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6), 2), androidx.compose.animation.c0.f(androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6), 2), null, androidx.compose.runtime.internal.g.d(1380709330, new y(h1VarD2, bVar2, h1VarD3), i0Var2), i0Var2, 200064, 18);
                    i0Var2.s(true);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ z(in.swiggy.address.formV2.statemanagers.buildingPhoto.d dVar, in.swiggy.address.formV2.m mVar, in.swiggy.address.formV2.actionHandler.b bVar) {
        this.f28362c = dVar;
        this.f28363d = mVar;
        this.b = bVar;
    }
}
