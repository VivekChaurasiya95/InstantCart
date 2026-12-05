package in.swiggy.android.itemcollection.quicks.viewmodel;

import androidx.databinding.ObservableField;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.dls.componentkit.menuitem.i0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f55341a;

    public /* synthetic */ a(d dVar) {
        this.f55341a = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.listingkit.handlers.a aVar;
        in.swiggy.android.analytics.attribution.b bVar;
        d dVar = this.f55341a;
        int iC0 = dVar.R3().getCart().c0(dVar.f55345e);
        ObservableField observableField = dVar.x;
        i0 i0Var = (i0) observableField.b;
        if (i0Var == null || iC0 != i0Var.f81074a) {
            observableField.f(new i0(iC0, true));
        }
        i0 i0Var2 = (i0) observableField.b;
        if ((i0Var2 != null ? i0Var2.f81074a : 0) > 0 && (aVar = dVar.f55352l) != null) {
            if (dVar.f55353m && (bVar = dVar.p) != null) {
                in.swiggy.android.analytics.interfaces.a aVar2 = dVar.u;
                if (aVar2 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                aVar2.k(bVar);
            }
            MenuItemV2Entity menuItemV2Entity = dVar.B;
            if (menuItemV2Entity == null) {
                Intrinsics.l("menuItemV2Entity");
                throw null;
            }
            aVar.Q0(menuItemV2Entity);
        }
        return Unit.f87273a;
    }
}
