package in.swiggy.android.widget.rxcards.explicitsignals.helper;

import android.widget.PopupWindow;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.widget.restaurant.commons.services.d;
import in.swiggy.android.widget.restaurant.commons.services.e;
import in.swiggy.android.widget.rxcards.viewmodels.l;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.RestoNetworkState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ExplicitSignalRestoHelper$showOverflow$2 extends FunctionReferenceImpl implements Function1<in.swiggy.dls.componentkit.overflow.datamodels.a, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String collectionId;
        in.swiggy.dls.componentkit.overflow.datamodels.a aVar = (in.swiggy.dls.componentkit.overflow.datamodels.a) obj;
        aVar.getClass();
        c cVar = (c) this.receiver;
        l lVar = cVar.f77945m;
        RestaurantEntity restaurantEntity = cVar.f77937e;
        com.google.android.material.datepicker.c cVar2 = cVar.x;
        if (cVar2 != null) {
            PopupWindow popupWindow = (PopupWindow) cVar2.f22073d;
            if (popupWindow != null) {
                popupWindow.dismiss();
            }
            cVar2.f22073d = null;
            cVar.x = null;
            cVar.v.f(false);
        }
        boolean z = aVar instanceof in.swiggy.android.widget.restaurant.commons.services.a;
        if (z || (aVar instanceof d)) {
            cVar.f77941i.invoke();
            in.swiggy.android.analytics.interfaces.a aVar2 = cVar.f77936d;
            aVar2.d(aVar2.s(cVar.f77938f, "click-explicit-half-card", restaurantEntity.getData().mId, cVar.f77939g, z ? "Favourite" : "Unfavourite", cVar.f77944l));
        } else if ((aVar instanceof e) || (aVar instanceof in.swiggy.android.widget.restaurant.commons.services.b)) {
            if (((f) cVar.f77942j).T()) {
                in.swiggy.android.analytics.interfaces.a aVar3 = cVar.f77936d;
                boolean z2 = aVar instanceof in.swiggy.android.widget.restaurant.commons.services.b;
                aVar3.d(aVar3.s(cVar.f77938f, "click-explicit-half-card", restaurantEntity.getData().mId, cVar.f77939g, z2 ? "Hide" : "Unhide", cVar.f77944l));
                in.swiggy.android.analytics.interfaces.a aVar4 = cVar.f77936d;
                aVar4.a(aVar4.v(cVar.f77939g, cVar.f77938f, z2 ? "impression-hide-comm" : "impression-unhide-comm", restaurantEntity.getData().mId, cVar.f77944l));
                cVar.u.f(RestoNetworkState.LOADING);
                lVar.invoke(z2 ? new in.swiggy.android.listingkit.actions.a(cVar.s) : new in.swiggy.android.listingkit.actions.a(cVar.t));
            } else {
                k.v(cVar.f77943k, "login", null, null, 6);
            }
        } else if (aVar instanceof in.swiggy.android.widget.restaurant.commons.services.c) {
            in.swiggy.android.analytics.interfaces.a aVar5 = cVar.f77936d;
            aVar5.d(aVar5.f(cVar.f77939g, cVar.f77938f, "click-explicit-half-card", restaurantEntity.getData().mId, "SMLT"));
            in.swiggy.android.analytics.attribution.a aVar6 = new in.swiggy.android.analytics.attribution.a(null, null, Integer.valueOf(cVar.f77939g), null, "organic", "SMLT", restaurantEntity.getData().mId, null, null, null, null, null, null, null, 16267);
            String str = cVar.f77938f;
            in.swiggy.android.apputils.models.b bVarB = cVar.f77935c.b();
            if (bVarB == null || (collectionId = bVarB.getCollectionId()) == null) {
                collectionId = "75256";
            }
            cVar.f77936d.k(new in.swiggy.android.analytics.attribution.b(str, "collection", collectionId, "image_card", aVar6, 32));
            lVar.invoke(in.swiggy.android.listingkit.actions.b.f55413a);
        }
        return Unit.f87273a;
    }
}
