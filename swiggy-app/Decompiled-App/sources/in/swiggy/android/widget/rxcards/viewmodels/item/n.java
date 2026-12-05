package in.swiggy.android.widget.rxcards.viewmodels.item;

import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class n implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77971a;
    public final /* synthetic */ p b;

    public /* synthetic */ n(p pVar, int i2) {
        this.f77971a = i2;
        this.b = pVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f77971a;
        p pVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
                fVar.getClass();
                if (fVar instanceof in.swiggy.android.tejas.h) {
                    pVar.m1((in.swiggy.android.apputils.models.d) ((in.swiggy.android.tejas.h) fVar).c());
                } else {
                    if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
                    Object objD = gVar.d();
                    objD.getClass();
                    in.swiggy.android.apputils.models.d dVar = (in.swiggy.android.apputils.models.d) objD;
                    pVar.m1(dVar);
                    if (Intrinsics.e(dVar.f30364a, pVar.x.getData().mId) && (gVar.a() instanceof in.swiggy.android.tejas.commons.error.d)) {
                        in.swiggy.android.listingkit.interfaces.k.v(pVar.E, "login", null, null, 6);
                    }
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.dls.componentkit.restaurantcollection.uistate.a aVar = (in.swiggy.dls.componentkit.restaurantcollection.uistate.a) obj;
                aVar.getClass();
                RestaurantEntity restaurantEntity = pVar.x;
                Restaurant restaurant = pVar.p0;
                in.swiggy.dls.componentkit.restaurantcollection.e eVar = pVar.Z1;
                if (eVar != null) {
                    in.swiggy.dls.componentkit.restaurantcollection.b bVar = eVar.f81821k;
                    in.swiggy.dls.componentkit.restaurantcollection.c cVar = bVar instanceof in.swiggy.dls.componentkit.restaurantcollection.c ? (in.swiggy.dls.componentkit.restaurantcollection.c) bVar : null;
                    if (cVar != null) {
                        in.swiggy.dls.componentkit.restaurantcollection.a aVar2 = cVar.f81810a;
                        pVar.W.getClass();
                        ArrayList arrayListN = in.swiggy.android.mxn_common.helpers.b.N(aVar2, aVar);
                        if (!arrayListN.isEmpty() && restaurantEntity.getData().q()) {
                            String str = restaurant.mId;
                            str.getClass();
                            String str2 = restaurant.mName;
                            str2.getClass();
                            pVar.X.b(new in.swiggy.android.apputils.usecase.c(str, str2, restaurant.isPromoted, arrayListN, pVar.L, restaurantEntity.getWidgetId(), "ItemFavouriteViewModelV2"));
                        }
                    }
                }
                return Unit.f87273a;
            default:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                boolean zBooleanValue = bool.booleanValue();
                in.swiggy.android.widget.restaurant.commons.services.i iVar = pVar.Q;
                if (zBooleanValue && Intrinsics.e(iVar.f77252l, pVar.p0.mId)) {
                    pVar.l1();
                    iVar.f77252l = "0";
                } else if (!zBooleanValue) {
                    iVar.f77246f.onNext(in.swiggy.android.tejas.f.a.b(in.swiggy.android.tejas.f.Companion, new in.swiggy.android.apputils.models.d("0", 4, false, false), null, 6));
                    pVar.T1.f(false);
                }
                return Unit.f87273a;
        }
    }
}
