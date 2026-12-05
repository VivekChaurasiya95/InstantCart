package in.swiggy.android.searchresults;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.tejas.im.feature.model.cartdata.GetIMCartData;
import in.swiggy.android.tejas.im.feature.model.cartdata.InstamartStoresInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class m0 implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64070a;
    public final /* synthetic */ o0 b;

    public /* synthetic */ m0(o0 o0Var, int i2) {
        this.f64070a = i2;
        this.b = o0Var;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        List<InstamartStoresInfo> storesInfo;
        InstamartStoresInfo instamartStoresInfo;
        int i2 = this.f64070a;
        o0 o0Var = this.b;
        String strValueOf = null;
        switch (i2) {
            case 0:
                if (((in.swiggy.android.apputils.network.d) obj) instanceof in.swiggy.android.apputils.network.a) {
                    f fVar = o0Var.h2;
                    if (fVar == null) {
                        Intrinsics.l("networkStatusListener");
                        throw null;
                    }
                    o0 o0Var2 = this.b;
                    fVar.a(new SearchResultVMProvider$attachConnectionObserver$1$2$1(0, o0Var2, o0.class, "retryDataHandler", "retryDataHandler()V", 0), o0Var2.k(), o0Var.j(), ViewModelKt.getViewModelScope(o0Var), false);
                    o0Var.P2 = false;
                    o0Var.E2 = true;
                }
                return Unit.f87273a;
            default:
                in.swiggy.android.tejas.im.feature.h hVar = (in.swiggy.android.tejas.im.feature.h) obj;
                if (hVar instanceof in.swiggy.android.tejas.im.feature.j) {
                    o0Var.getClass();
                    in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar = o0Var.M;
                    o0Var.U4().edit().putBoolean("IM_SHOULD_NOT_MAKE_API_CALL", true).apply();
                    GetIMCartData getIMCartData = (GetIMCartData) ((in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.im.feature.j) hVar).a()).getData();
                    if (aVar.D() && !o0Var.I4().isInstamartCartEmpty()) {
                        if (o0Var.g5()) {
                            in.swiggy.android.cartkit.interfaces.a aVar2 = o0Var.p1;
                            if (aVar2 == null) {
                                Intrinsics.l("cartCommunicationService");
                                throw null;
                            }
                            aVar2.u();
                        }
                        if (getIMCartData != null && (storesInfo = getIMCartData.getStoresInfo()) != null && (instamartStoresInfo = (InstamartStoresInfo) CollectionsKt.U(storesInfo)) != null) {
                            strValueOf = String.valueOf(instamartStoresInfo.getId());
                        }
                        aVar.b = strValueOf;
                    } else if (getIMCartData != null) {
                        aVar.b = null;
                        o0Var.I4().addInstamartCartData(getIMCartData);
                    }
                } else {
                    if (!(hVar instanceof in.swiggy.android.tejas.im.feature.i)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    o0Var.M.b = o0Var.I4().getInstamartCartStoreId();
                    if (o0Var.M.D() && o0Var.g5() && !o0Var.I4().isInstamartCartEmpty()) {
                        in.swiggy.android.cartkit.interfaces.a aVar3 = o0Var.p1;
                        if (aVar3 == null) {
                            Intrinsics.l("cartCommunicationService");
                            throw null;
                        }
                        aVar3.u();
                    }
                    in.swiggy.android.commons.utils.w.l("SearchResultVMProvider", new Throwable("instamart Cart fetch failure"));
                }
                return Unit.f87273a;
        }
    }
}
