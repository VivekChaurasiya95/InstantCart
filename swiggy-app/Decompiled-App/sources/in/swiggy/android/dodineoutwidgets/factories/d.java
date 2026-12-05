package in.swiggy.android.dodineoutwidgets.factories;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionCardData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionEntity;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements in.swiggy.android.viewmodelfactoryutils.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f46566a;
    public final in.swiggy.android.listingkit.interfaces.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f46567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f46568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f46569e;

    public d(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.listingkit.interfaces.k kVar, in.swiggy.android.analytics.interfaces.a aVar, b bVar, p pVar) {
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        this.f46566a = cVar;
        this.b = kVar;
        this.f46567c = aVar;
        this.f46568d = bVar;
        this.f46569e = pVar;
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.g
    public final in.swiggy.android.mvvm.base.a a(int i2, BusinessLine businessLine, ListingCardEntity listingCardEntity, HashMap map, HashMap map2, Function0 function0) {
        DineoutRestaurantCollectionEntity dineoutRestaurantCollectionEntity = (DineoutRestaurantCollectionEntity) listingCardEntity;
        dineoutRestaurantCollectionEntity.getClass();
        businessLine.getClass();
        List<DineoutRestaurantCollectionCardData> listResolvedCards = dineoutRestaurantCollectionEntity.getData().resolvedCards();
        if ((listResolvedCards instanceof Collection) && listResolvedCards.isEmpty()) {
            return null;
        }
        Iterator<T> it = listResolvedCards.iterator();
        while (it.hasNext()) {
            if (!((DineoutRestaurantCollectionCardData) it.next()).resolvedItems().isEmpty()) {
                return new in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.i(dineoutRestaurantCollectionEntity, i2, businessLine, this.f46566a, this.b, this.f46567c, new c(this, map, function0, map2, 0), new c(this, map, function0, map2, 1));
            }
        }
        return null;
    }
}
