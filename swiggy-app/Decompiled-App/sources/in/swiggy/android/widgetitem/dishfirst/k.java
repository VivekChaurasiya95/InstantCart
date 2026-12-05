package in.swiggy.android.widgetitem.dishfirst;

import android.content.SharedPreferences;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes8.dex */
public class k extends o {
    public final Lazy a2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, in.swiggy.android.mvvm.services.k kVar, IFeatureFlags iFeatureFlags, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.cartkit.interfaces.a aVar2, in.swiggy.android.dishkit.interfaces.a aVar3, in.swiggy.android.listingkit.interfaces.k kVar2, ICartServiceProvider iCartServiceProvider, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.commons.utils.contextservice.c cVar, boolean z, io.reactivex.internal.disposables.a aVar4, in.swiggy.android.listingkit.handlers.c cVar2, in.swiggy.android.analytics.interfaces.a aVar5, String str, String str2, String str3, AnalyticsData analyticsData, Integer num, Integer num2, in.swiggy.android.widgetitem.dishfirst.analytics.a aVar6, in.swiggy.android.differentialapps.b bVar2, AppType appType, c0 c0Var, in.swiggy.dls.componentkit.menuitem.usecase.b bVar3, in.swiggy.android.apputils.usecase.d dVar, in.swiggy.android.commons.utils.a aVar7, boolean z2) {
        super(aVar, kVar, iFeatureFlags, iVar, jVar, aVar2, aVar3, kVar2, iCartServiceProvider, sharedPreferences, bVar, cVar, z, aVar4, cVar2, aVar5, str, str2, str3, analyticsData, null, aVar6, num, num2, bVar2, null, appType, null, null, c0Var, null, null, bVar3, dVar, aVar7, z2, null, null, -1174405120, 481);
        cVar.getClass();
        aVar5.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        aVar6.getClass();
        appType.getClass();
        this.a2 = LazyKt.lazy(new in.swiggy.address.v5.ui.map.j(kVar, z, num2, 11));
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.o, in.swiggy.android.listingkit.interfaces.o
    public final int b() {
        return ((Number) this.a2.getF87262a()).intValue();
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.o
    public final in.swiggy.dls.componentkit.menuitem.t k1(MenuItem menuItem, Restaurant restaurant) {
        String str;
        in.swiggy.dls.componentkit.menuitem.s sVar;
        boolean z = false;
        menuItem.getClass();
        restaurant.getClass();
        RibbonData ribbonData = menuItem.ribbonData;
        if (ribbonData == null || (str = ribbonData.mText) == null) {
            str = "";
        }
        if (menuItem.isBestSeller.booleanValue() || (str.length() > 0 && "Bestseller".equalsIgnoreCase(str))) {
            z = true;
        }
        List<DishImageBadge> list = menuItem.itemOverlayTags;
        list.getClass();
        DishImageBadge dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list);
        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(this.f79497e, false, 0, 0, true, false, 496);
        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(this.f79496d, 0, false, BucketKey$BucketKeyValue.AGGRESSIVE, false, 25);
        if (dishImageBadge != null) {
            sVar = new in.swiggy.dls.componentkit.menuitem.s(new in.swiggy.android.dls.imageloading.e(dishImageBadge.getImageId(), aVarB, gVarC));
        } else {
            sVar = z ? new in.swiggy.dls.componentkit.menuitem.s(new in.swiggy.android.dls.imageloading.e("Menu_Top_Picks/dls_ck_bestseller.png", aVarB, gVarC)) : null;
        }
        int i2 = menuItem.itemLevelDiscount;
        if (i2 == 1 || i2 == 3) {
            sVar = new in.swiggy.dls.componentkit.menuitem.s(new in.swiggy.android.dls.imageloading.e(i2 != 1 ? "Menu_Top_Picks/dls_ck_b2g1.png" : "Menu_Top_Picks/dls_ck_b1g1.png", aVarB, gVarC));
        }
        if (sVar != null || !menuItem.isBolt.booleanValue()) {
            return sVar;
        }
        String str2 = menuItem.boltImageId;
        return new in.swiggy.dls.componentkit.menuitem.s(new in.swiggy.android.dls.imageloading.e(str2 != null ? str2 : "", aVarB, gVarC));
    }
}
