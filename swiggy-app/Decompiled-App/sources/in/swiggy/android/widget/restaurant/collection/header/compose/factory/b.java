package in.swiggy.android.widget.restaurant.collection.header.compose.factory;

import androidx.camera.camera2.internal.l;
import androidx.work.impl.model.p;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.facebook.appevents.j;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commonapp.search.compose.result.l0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.restaurant.collection.header.compose.kit.RestaurantCollectionHeaderBackground;
import in.swiggy.android.widget.restaurant.collection.header.compose.kit.RestaurantCollectionHeaderTitleTypography;
import in.swiggy.android.widget.restaurant.collection.header.compose.kit.g;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.collections.x0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f77163a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f77164c;

    public b(in.swiggy.android.mxn_common.helpers.b bVar, e eVar, in.swiggy.android.analytics.interfaces.a aVar, l0 l0Var, IFeatureFlags iFeatureFlags) {
        aVar.getClass();
        iFeatureFlags.getClass();
        this.f77163a = eVar;
        this.b = aVar;
        this.f77164c = iFeatureFlags;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(in.swiggy.android.tejas.feature.listing.collection.model.f.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        listingCardEntity.getClass();
        in.swiggy.android.tejas.feature.listing.collection.model.f fVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.collection.model.f ? (in.swiggy.android.tejas.feature.listing.collection.model.f) listingCardEntity : null;
        if (fVar == null) {
            return null;
        }
        return e(fVar, hVar, new c(RestaurantCollectionHeaderV1Style.COLLECTION, RestaurantCollectionHeaderPreviousRow.OTHER, null, null));
    }

    public final h0 e(in.swiggy.android.tejas.feature.listing.collection.model.f fVar, h hVar, c cVar) {
        Object next;
        g gVar;
        in.swiggy.android.widget.restaurant.collection.header.compose.kit.b bVar;
        in.swiggy.android.widget.restaurant.collection.header.compose.kit.f fVar2;
        Map<String, String> mapC;
        String widgetId = fVar.getWidgetId();
        String strF = fVar.a().f();
        String strA = fVar.a().a();
        AnalyticsData analyticsDataCopyWithExtraParams = null;
        Iterator it = a0.j(widgetId, strF, strA != null ? "restaurant-collection-header:".concat(strA) : null, cVar.f77167d).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String str = (String) next;
            if (str != null && !StringsKt.T(str) && !str.equals("null")) {
                break;
            }
        }
        String strI = (String) next;
        if (strI == null) {
            strI = l.i(hVar.f69877a, "restaurant-collection-header:");
        }
        boolean zE = Intrinsics.e(hVar.f69880e.get(q.a(in.swiggy.android.tejas.feature.listing.collection.model.f.class)), "VARIANT_V2");
        e eVar = this.f77163a;
        k kVar = eVar.b;
        if (zE) {
            RestaurantCollectionHeaderPreviousRow restaurantCollectionHeaderPreviousRow = cVar.b;
            fVar2 = new in.swiggy.android.widget.restaurant.collection.header.compose.kit.f(strI, fVar.a().e(), new in.swiggy.android.widget.restaurant.collection.header.compose.kit.d(kVar.n((restaurantCollectionHeaderPreviousRow == RestaurantCollectionHeaderPreviousRow.NATIVE_GRID_V2 || restaurantCollectionHeaderPreviousRow == RestaurantCollectionHeaderPreviousRow.RIG_RDG) && j.O(this.f77164c.getValue("enabled_padding_fix_restaurant_collection"), j.O("true", true)) ? in.swiggy.android.dls.h.spacing_medium : in.swiggy.android.dls.h.spacing_x_large)));
        } else {
            RestaurantCollectionHeaderV1Style restaurantCollectionHeaderV1Style = cVar.f77165a;
            restaurantCollectionHeaderV1Style.getClass();
            int i2 = d.f77168a[restaurantCollectionHeaderV1Style.ordinal()];
            if (i2 == 1) {
                gVar = new g(RestaurantCollectionHeaderBackground.PRIMARY, new androidx.dynamicanimation.animation.g(4.375f, ((in.swiggy.android.commons.utils.contextservice.b) eVar.f77169a).b.c()).a().intValue(), 7.0f, 6.0f, true, RestaurantCollectionHeaderTitleTypography.COLLECTION_19_EXTRA_BOLD);
            } else {
                if (i2 != 2) {
                    p.j();
                    return null;
                }
                gVar = new g(RestaurantCollectionHeaderBackground.SECONDARY, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_27dp), 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, RestaurantCollectionHeaderTitleTypography.SEARCH_17_BOLD);
            }
            String strB = fVar.a().b();
            if (strB != null) {
                int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_24dp);
                HashMap map = new HashMap();
                String strA2 = fVar.a().a();
                if (strA2 != null) {
                }
                map.put("widgetId", fVar.a().f());
                int iQ = com.bumptech.glide.d.Q();
                bVar = new in.swiggy.android.widget.restaurant.collection.header.compose.kit.b(in.swiggy.android.commons.utils.contextservice.c.f(eVar.f77169a, iN, iN, strB, null, map, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE), eVar.f77170c.a(BucketKey$BucketKeyValue.PASSIVE, Integer.valueOf(iQ)), iQ);
            } else {
                bVar = null;
            }
            fVar2 = new in.swiggy.android.widget.restaurant.collection.header.compose.kit.f(strI, fVar.a().e(), new in.swiggy.android.widget.restaurant.collection.header.compose.kit.c(fVar.a().c(), bVar, gVar));
        }
        Integer num = cVar.f77166c;
        int iIntValue = num != null ? num.intValue() : hVar.b;
        AnalyticsData analyticsData = fVar.getAnalyticsData();
        if (analyticsData != null) {
            Map<String, String> extraData = analyticsData.getExtraData();
            if (extraData == null || extraData.isEmpty()) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata = fVar.getContextMetadata();
                String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                String widgetId2 = fVar.getWidgetId();
                aVar.getClass();
                mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId2);
            } else {
                mapC = analyticsData.getExtraData();
            }
            analyticsDataCopyWithExtraParams = analyticsData.copyWithExtraParams(mapC != null ? p0.o(mapC) : null);
            analyticsDataCopyWithExtraParams.setPosition(Integer.valueOf(iIntValue));
        }
        a aVar2 = new a(fVar2, analyticsDataCopyWithExtraParams, this.b);
        return new h0(aVar2.f77162c, new RestaurantCollectionHeaderComposeWidgetFactory$createItemSlot$1(1, aVar2, a.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new RestaurantCollectionHeaderComposeWidgetFactory$createItemSlot$2(0, aVar2, a.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }
}
