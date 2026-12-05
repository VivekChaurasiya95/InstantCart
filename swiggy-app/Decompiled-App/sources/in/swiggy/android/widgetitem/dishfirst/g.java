package in.swiggy.android.widgetitem.dishfirst;

import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f79447a;
    public final /* synthetic */ in.swiggy.android.widget.commons.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f79448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f79449d;

    public /* synthetic */ g(in.swiggy.android.widget.commons.d dVar, int i2, int i3, int i4) {
        this.f79447a = i4;
        this.b = dVar;
        this.f79448c = i2;
        this.f79449d = i3;
    }

    @Override // in.swiggy.android.commons.utils.e0
    public final void run() {
        in.swiggy.android.listingkit.handlers.c cVar;
        int i2 = this.f79447a;
        int i3 = this.f79449d;
        int i4 = this.f79448c;
        in.swiggy.android.widget.commons.d dVar = this.b;
        switch (i2) {
            case 0:
                h hVar = (h) dVar;
                in.swiggy.android.repositories.cart.interfaces.cart.a aVarF0 = hVar.F0();
                Restaurant restaurant = hVar.b;
                if (aVarF0.c0(hVar.f79450a.getMenuItem()) > i4) {
                    List<String> list = restaurant.requestContexts;
                    if (list != null && !list.isEmpty()) {
                        hVar.f79453e.b(restaurant.requestContexts);
                    }
                    in.swiggy.android.listingkit.handlers.c cVar2 = hVar.C;
                    if (cVar2 != null) {
                        cVar2.I2(new in.swiggy.android.widgetitem.dishfirst.kit.actions.a(hVar.R0(), i3), hVar);
                    }
                }
                break;
            case 1:
                h hVar2 = (h) dVar;
                if (hVar2.F0().c0(hVar2.f79450a.getMenuItem()) > i4 && (cVar = hVar2.C) != null) {
                    cVar.I2(new in.swiggy.android.widgetitem.dishfirst.kit.actions.a(hVar2.R0(), i3), hVar2);
                    break;
                }
                break;
            default:
                o oVar = (o) dVar;
                if (oVar.l1() > i4) {
                    int iL1 = oVar.l1();
                    oVar.K0();
                    oVar.W1.f(iL1);
                    in.swiggy.android.listingkit.handlers.c cVar3 = oVar.n;
                    if (cVar3 != null) {
                        cVar3.I2(new in.swiggy.android.widgetitem.dishfirst.kit.actions.a((MenuItemV2Entity) oVar.Y1.getF87262a(), i3), oVar);
                    }
                }
                break;
        }
    }
}
