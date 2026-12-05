package in.swiggy.android.widget.rxcards.viewmodels.rig;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import in.swiggy.dls.componentkit.restaurantcard.datamodel.DotIndicatorPosition;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes8.dex */
public final class x extends in.swiggy.android.widget.rxcards.viewmodels.e {
    public final RIGEntity W2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(RIGEntity rIGEntity, RestaurantEntity restaurantEntity, AnalyticsData analyticsData, in.swiggy.android.analytics.attribution.b bVar, String str, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar) {
        super(restaurantEntity, analyticsData, bVar, str, aVar, false, DotIndicatorPosition.Hidden, 0, false, 0, 15360);
        rIGEntity.getClass();
        str.getClass();
        aVar.getClass();
        this.W2 = rIGEntity;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.e
    public final List h1() {
        List menuItems = this.W2.getData().getMenuItems();
        ArrayList arrayList = new ArrayList();
        for (Object obj : menuItems) {
            String str = ((ListingMenuItem) obj).getMenuItem().mImagePath;
            str.getClass();
            if (str.length() > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = ((ListingMenuItem) it.next()).getMenuItem().mName;
            str2.getClass();
            arrayList2.add(new in.swiggy.dls.componentkit.restaurantcard.datamodel.f(str2));
        }
        return arrayList2;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.e
    public final List i1() {
        List menuItems = this.W2.getData().getMenuItems();
        ArrayList arrayList = new ArrayList();
        for (Object obj : menuItems) {
            String str = ((ListingMenuItem) obj).getMenuItem().mImagePath;
            str.getClass();
            if (str.length() > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = ((ListingMenuItem) it.next()).getMenuItem().mImagePath;
            if (str2 == null) {
                str2 = "";
            }
            in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(this.x, k1(), null, null, false, true, 494);
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.MODERATE_HIGH;
            arrayList2.add(new in.swiggy.dls.componentkit.restaurantcard.datamodel.e(new in.swiggy.android.dls.imageloading.e(str2, aVarB, in.swiggy.android.commonsui.utils.dls.i.c(this.y, in.swiggy.dls.componentkit.f.dls_ck_placeholder_vertical_listing, false, bucketKey$BucketKeyValue, false, 24)), k1()));
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        List listI1 = arrayList2;
        if (zIsEmpty) {
            listI1 = super.i1();
        }
        return listI1;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final in.swiggy.android.menucommons.intefaces.b m2() {
        List menuItems = this.W2.getData().getMenuItems();
        ArrayList arrayList = new ArrayList();
        for (Object obj : menuItems) {
            String str = ((ListingMenuItem) obj).getMenuItem().mImagePath;
            if (!(str == null || str.length() == 0)) {
                arrayList.add(obj);
            }
        }
        ListingMenuItem listingMenuItem = (ListingMenuItem) CollectionsKt.W(this.T2, arrayList);
        if (listingMenuItem == null) {
            return null;
        }
        String str2 = listingMenuItem.getMenuItem().mId;
        str2.getClass();
        return new in.swiggy.android.menucommons.intefaces.b(str2, listingMenuItem.getMenuItem().menuScrollConfig);
    }
}
