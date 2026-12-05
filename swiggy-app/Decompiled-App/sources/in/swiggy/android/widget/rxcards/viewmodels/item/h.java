package in.swiggy.android.widget.rxcards.viewmodels.item;

import android.content.SharedPreferences;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.LayoutAlignment;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SwiggyOneBadgeType;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends f {
    public final int A1;
    public final int C1;
    public final RestaurantEntity e1;
    public final in.swiggy.android.commonsui.utils.dls.i g1;
    public final in.swiggy.android.commonsui.utils.dls.j p1;
    public final IFeatureFlags x1;
    public final c0 y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(RestaurantEntity restaurantEntity, Integer num, Integer num2, LayoutAlignment layoutAlignment, WidgetType widgetType, String str, int i2, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, String str2, kotlin.jvm.functions.c cVar2, boolean z, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, String str3, String str4, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, c0 c0Var) {
        super(restaurantEntity, num, num2, layoutAlignment, widgetType, str, i2, cVar, kVar, aVar, str2, cVar2, z, bVar, str3, str4);
        str.getClass();
        str2.getClass();
        c0Var.getClass();
        this.e1 = restaurantEntity;
        this.g1 = iVar;
        this.p1 = jVar;
        this.x1 = iFeatureFlags;
        this.y1 = c0Var;
        this.A1 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_92dp);
        this.C1 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_112dp);
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.item.f, in.swiggy.android.widget.rxcards.viewmodels.item.k, in.swiggy.android.widget.rxcards.viewmodels.q
    public final int T0() {
        return this.C1;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.item.k, in.swiggy.android.widget.rxcards.viewmodels.q
    public final int V0() {
        return this.A1;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    @Override // in.swiggy.android.widget.rxcards.viewmodels.item.f
    public final in.swiggy.android.dls.onelabel.e f1() {
        String str;
        String string;
        if (!this.D) {
            return null;
        }
        RestaurantEntity restaurantEntity = this.x;
        SwiggyOneInfo swiggyOneInfo = restaurantEntity.getData().swiggyOneInfo;
        if (swiggyOneInfo != null) {
            Integer badgeType = swiggyOneInfo.getBadgeType();
            int badgeType2 = SwiggyOneBadgeType.ONE_LITE_BADGE.getBadgeType();
            if (badgeType != null && badgeType.intValue() == badgeType2) {
                str = "LITE";
            } else {
                str = "ONE";
            }
        } else {
            str = "ONE";
        }
        SwiggyOneInfo swiggyOneInfo2 = restaurantEntity.getData().swiggyOneInfo;
        if (swiggyOneInfo2 != null) {
            Integer badgeType3 = swiggyOneInfo2.getBadgeType();
            int badgeType4 = SwiggyOneBadgeType.ONE_LITE_BADGE.getBadgeType();
            if (badgeType3 != null && badgeType3.intValue() == badgeType4) {
                string = "";
            } else {
                string = this.z.getString(in.swiggy.android.widget.rxcards.g.benefits);
            }
        } else {
            string = this.z.getString(in.swiggy.android.widget.rxcards.g.benefits);
        }
        return new in.swiggy.android.dls.onelabel.d(string, str);
    }
}
