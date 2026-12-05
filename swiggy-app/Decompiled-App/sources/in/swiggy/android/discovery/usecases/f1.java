package in.swiggy.android.discovery.usecases;

import in.swiggy.android.instamart_base.store.StoreType;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f1 implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42825a;
    public final /* synthetic */ h1 b;

    public /* synthetic */ f1(h1 h1Var, int i2) {
        this.f42825a = i2;
        this.b = h1Var;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f42825a;
        h1 h1Var = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.overlays.l lVar = (in.swiggy.android.overlays.l) obj;
                if (lVar instanceof in.swiggy.android.overlays.k) {
                    h1Var.q = true;
                    h1Var.l();
                    if (!h1Var.O) {
                        Pair pair = new Pair("bl", "IM");
                        Pair pair2 = new Pair("storeId", h1Var.f42836h.f(StoreType.PRIMARY));
                        in.swiggy.android.overlays.trackCrouton.dataSource.a aVar = h1Var.d().n;
                        Pair pair3 = new Pair("subtext", aVar != null ? aVar.f61459c : null);
                        in.swiggy.android.overlays.trackCrouton.dataSource.a aVar2 = h1Var.d().n;
                        h1Var.f42835g.a(h1Var.f42835g.v(9999, "Instamart", "impression-tracking-hud", "-", kotlin.collections.p0.i(pair, pair2, pair3, new Pair("shipmentID", aVar2 != null ? aVar2.f61458a : null))));
                        h1Var.O = true;
                    }
                } else {
                    if (!(lVar instanceof in.swiggy.android.overlays.j)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    h1Var.q = false;
                    h1Var.l();
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.android.commonapp_kit.feature.instamart.shoppingListV2.listing.data.a aVar3 = (in.swiggy.android.commonapp_kit.feature.instamart.shoppingListV2.listing.data.a) obj;
                in.swiggy.android.imCart.crouton.f fVarA = h1Var.a();
                String str = aVar3.f31848a;
                String str2 = aVar3.b;
                String str3 = aVar3.f31849c;
                fVarA.getClass();
                str.getClass();
                ((in.swiggy.android.imCart.crouton.j) fVarA.p.getF87262a()).a(str, str2, str3);
                return Unit.f87273a;
            default:
                if (Intrinsics.e((Boolean) obj, Boolean.TRUE)) {
                    h1Var.r = false;
                    h1Var.l();
                }
                return Unit.f87273a;
        }
    }
}
