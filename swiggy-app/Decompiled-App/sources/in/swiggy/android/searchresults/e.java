package in.swiggy.android.searchresults;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantDisabledInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class e {
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    public static void a(List list, in.swiggy.android.mvvm.services.k kVar, ListingDecoratorEngineSource listingDecoratorEngineSource, in.swiggy.android.apputils.interfaces.d dVar) {
        int i2;
        int i3;
        int i4;
        boolean z;
        Restaurant restaurant;
        RestaurantDisabledInfo restaurantDisabledInfo;
        list.getClass();
        dVar.getClass();
        ArrayList<d> arrayList = new ArrayList();
        int i5 = 0;
        int i6 = 0;
        for (Object obj : list) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
            if (listingDecoratorEngineSource != null && listingDecoratorEngineSource == ListingDecoratorEngineSource.SEARCH && (aVar instanceof in.swiggy.android.searchresultskit.interfaces.a) && (dVar instanceof in.swiggy.android.feature.search.g0)) {
                int i8 = i6 - 1;
                if (in.swiggy.android.feature.search.g0.e(i8, list)) {
                    if (i8 >= 0 && i8 < list.size()) {
                        in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) list.get(i8);
                        aVar2.getClass();
                        in.swiggy.android.widget.rxcards.kit.contracts.g gVar = aVar2 instanceof in.swiggy.android.widget.rxcards.kit.contracts.g ? (in.swiggy.android.widget.rxcards.kit.contracts.g) aVar2 : null;
                        if (gVar != null && (restaurant = ((in.swiggy.android.widget.rxcards.viewmodels.p) gVar).f78003h) != null && (restaurantDisabledInfo = restaurant.disabledInfo) != null && restaurantDisabledInfo.getIsDisabled()) {
                            z = false;
                        }
                    }
                    z = true;
                } else {
                    z = false;
                }
                ((in.swiggy.android.searchresultskit.interfaces.a) aVar).q0(com.facebook.appevents.j.C(Boolean.valueOf(z)), com.facebook.appevents.j.C(Boolean.valueOf(in.swiggy.android.feature.search.g0.e(i7, list) || in.swiggy.android.apputils.interfaces.d.l(kotlin.jvm.internal.q.a(in.swiggy.android.widget.item.expandable.cta.kit.a.class), i7, list))));
            }
            if (dVar.h(aVar)) {
                if (i6 < list.size() - 1) {
                }
                dVar.g(aVar);
            }
            if (dVar.a(aVar) && (i4 = i6 - 1) >= 0 && dVar.c((in.swiggy.android.mvvm.base.a) list.get(i4))) {
                arrayList.add(new d(arrayList.size() + i6, i5, 6, i5));
            }
            if (listingDecoratorEngineSource != null && listingDecoratorEngineSource == ListingDecoratorEngineSource.LANDING && dVar.d(aVar) && com.facebook.appevents.j.C(Boolean.valueOf(dVar.i(i6 - 1, list)))) {
                arrayList.add(new d(i6, in.swiggy.android.commonsui.ui.g.dimen_16dp, 4, i5));
            }
            if (listingDecoratorEngineSource != null && listingDecoratorEngineSource == ListingDecoratorEngineSource.FILTER && dVar.f(aVar)) {
                arrayList.add(new d(i7, in.swiggy.android.commonsui.ui.g.dimen_1dp, i.filter_divider));
            }
            if (listingDecoratorEngineSource != null && listingDecoratorEngineSource == ListingDecoratorEngineSource.PDP && (i3 = i6 - 1) >= 0 && dVar.m((in.swiggy.android.mvvm.base.a) list.get(i3)) && dVar.m((in.swiggy.android.mvvm.base.a) list.get(i6))) {
                arrayList.add(new d(arrayList.size() + i6, in.swiggy.android.commonsui.ui.g.dimen_1dp, i.filter_divider));
            }
            if (listingDecoratorEngineSource != null && listingDecoratorEngineSource == ListingDecoratorEngineSource.DIVIDER && (i2 = i6 - 1) >= 0 && dVar.m((in.swiggy.android.mvvm.base.a) list.get(i2)) && dVar.m((in.swiggy.android.mvvm.base.a) list.get(i6))) {
                arrayList.add(new d(arrayList.size() + i6, in.swiggy.android.commonsui.ui.g.dimen_1dp, in.swiggy.android.dls.g.slateAlpha05));
            }
            dVar.b(aVar, (in.swiggy.android.mvvm.base.a) CollectionsKt.W(i6 - 1, list));
            i6 = i7;
        }
        if (!(list instanceof ArrayList) || kVar == null) {
            return;
        }
        for (d dVar2 : arrayList) {
            ((ArrayList) list).add(dVar2.f63995a, dVar.k(kVar.n(dVar2.b), dVar2.f63996c));
        }
    }

    public static /* synthetic */ void b(ArrayList arrayList, in.swiggy.android.mvvm.services.k kVar, ListingDecoratorEngineSource listingDecoratorEngineSource, in.swiggy.android.apputils.interfaces.d dVar, int i2) {
        if ((i2 & 2) != 0) {
            kVar = null;
        }
        if ((i2 & 4) != 0) {
            listingDecoratorEngineSource = null;
        }
        a(arrayList, kVar, listingDecoratorEngineSource, dVar);
    }
}
