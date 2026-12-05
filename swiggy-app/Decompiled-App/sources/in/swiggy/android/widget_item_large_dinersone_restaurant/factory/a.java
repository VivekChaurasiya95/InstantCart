package in.swiggy.android.widget_item_large_dinersone_restaurant.factory;

import android.content.SharedPreferences;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.apputils.configurablerating.b;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.listingkit.widgets.d;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DinersoneSectionType;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.RestaurantDisplayType;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.widget.menu.header.compose.a0;
import in.swiggy.android.widget_item_dinersone_restaurant.n;
import in.swiggy.android.widget_item_dinersone_restaurant.x;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements in.swiggy.android.listingkit.widgets.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f79388a;
    public c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public IFeatureFlags f79389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f79390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.a f79391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k f79392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.listingkit.handlers.a f79393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public io.reactivex.internal.disposables.a f79394h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public j f79395i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public i f79396j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f79397k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.mxn.feature.dineout.viewModels.services.c f79398l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public io.reactivex.processors.b f79399m;
    public dagger.a n;
    public p o;
    public SharedPreferences p;
    public final int q = x.dineout_restaurant_listing_item_v2;

    @Override // in.swiggy.android.listingkit.widgets.a
    public final d a(int i2, String str, ListingCardEntity listingCardEntity, HashMap map, Function0 function0, HashMap map2, BusinessLine businessLine) {
        Map<String, String> metaData;
        str.getClass();
        if (listingCardEntity instanceof DinersoneRestaurantEntity) {
            DinersoneRestaurantEntity dinersoneRestaurantEntity = (DinersoneRestaurantEntity) listingCardEntity;
            boolean z = dinersoneRestaurantEntity.getData().getDisplayType() != RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_CARD_WITH_TICKET_INFO;
            RequestContextMetadata contextMetadata = dinersoneRestaurantEntity.getContextMetadata();
            String str2 = (contextMetadata == null || (metaData = contextMetadata.getMetaData()) == null) ? null : metaData.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID);
            if (str2 == null) {
                str2 = "";
            }
            String str3 = map != null ? (String) map.get("collection_id") : null;
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata2 = dinersoneRestaurantEntity.getContextMetadata();
            String requestId = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
            String strValueOf = String.valueOf(i2);
            aVar.getClass();
            DinersoneRestaurantEntity dinersoneRestaurantEntityG = in.swiggy.android.dodineoutwidgets.di.a.g(dinersoneRestaurantEntity, DinersoneSectionType.VERTICAL_DINERSONE_RESTAURANT, str, i2, dinersoneRestaurantEntity.getAnalyticsData(), in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.d(requestId, str2, str3, strValueOf), null);
            if (z) {
                in.swiggy.android.analytics.interfaces.a aVar2 = this.f79388a;
                if (aVar2 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                dagger.a aVar3 = this.n;
                if (aVar3 == null) {
                    Intrinsics.l("exoplayerErrorLogger");
                    throw null;
                }
                Object obj = aVar3.get();
                obj.getClass();
                n nVar = new n(dinersoneRestaurantEntityG, -1, -1, i2, aVar2, str, false, (in.swiggy.android.exoplayer.b) obj);
                io.reactivex.processors.b bVar = this.f79399m;
                if (bVar == null) {
                    Intrinsics.l("foregroundSubject");
                    throw null;
                }
                nVar.P = bVar;
                c cVar = this.b;
                if (cVar == null) {
                    Intrinsics.l("contextService");
                    throw null;
                }
                nVar.c0 = cVar;
                IFeatureFlags iFeatureFlags = this.f79389c;
                if (iFeatureFlags == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                nVar.p0 = iFeatureFlags;
                b bVar2 = this.f79390d;
                if (bVar2 == null) {
                    Intrinsics.l("configurableRatingUtil");
                    throw null;
                }
                nVar.A0 = bVar2;
                in.swiggy.android.repositories.interfaces.a aVar4 = this.f79391e;
                if (aVar4 == null) {
                    Intrinsics.l(LogSubCategory.Action.USER);
                    throw null;
                }
                nVar.p = aVar4;
                k kVar = this.f79392f;
                if (kVar == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                nVar.q = kVar;
                nVar.s = this.f79393g;
                io.reactivex.internal.disposables.a aVar5 = this.f79394h;
                if (aVar5 == null) {
                    Intrinsics.l("disposableContainer");
                    throw null;
                }
                nVar.t = aVar5;
                j jVar = this.f79395i;
                if (jVar == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                nVar.u = jVar;
                i iVar = this.f79396j;
                if (iVar == null) {
                    Intrinsics.l("dlsImageLoader");
                    throw null;
                }
                nVar.v = iVar;
                in.swiggy.android.mxn.feature.dineout.viewModels.services.c cVar2 = this.f79398l;
                if (cVar2 == null) {
                    Intrinsics.l("dineoutFavouriteService");
                    throw null;
                }
                nVar.w = cVar2;
                in.swiggy.android.mvvm.services.k kVar2 = this.f79397k;
                if (kVar2 == null) {
                    Intrinsics.l("resourceService");
                    throw null;
                }
                nVar.x = kVar2;
                SharedPreferences sharedPreferences = this.p;
                if (sharedPreferences == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                nVar.C0 = sharedPreferences;
                nVar.c1 = new a0(this, 21);
                nVar.e1 = new in.swiggy.android.widget.instamart.item.component.reels.b(this, 29);
                return nVar;
            }
        }
        return null;
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final int b() {
        return this.q;
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final Class c() {
        return n.class;
    }
}
