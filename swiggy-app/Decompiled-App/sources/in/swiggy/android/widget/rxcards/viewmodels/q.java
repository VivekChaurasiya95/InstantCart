package in.swiggy.android.widget.rxcards.viewmodels;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuScrollConfig;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoShortDesc;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Badges;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.ImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantBundle;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class q extends in.swiggy.android.widget.commons.commons.grid.viewmodels.base.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RestaurantEntity f78009k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f78010l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f78011m;
    public final kotlin.jvm.functions.c n;
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b o;
    public final Map p;
    public final String q;
    public final HashMap r;
    public final int s;
    public final int t;
    public String u;
    public final boolean v;
    public final Lazy w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(RestaurantEntity restaurantEntity, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, int i2, String str, String str2, String str3, String str4, String str5, kotlin.jvm.functions.c cVar2, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, Map map) {
        List shortDescription;
        super(aVar, in.swiggy.android.feature.egregiouscart.d.j(str5, str), str3, in.swiggy.android.feature.egregiouscart.d.k(str5, str4), in.swiggy.android.feature.egregiouscart.d.j(str5, str2), str3, in.swiggy.android.feature.egregiouscart.d.k(str5, str4), i2);
        restaurantEntity.getClass();
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        str3.getClass();
        str4.getClass();
        this.f78009k = restaurantEntity;
        this.f78010l = cVar;
        this.f78011m = str4;
        this.n = cVar2;
        this.o = bVar;
        this.p = map;
        this.q = restaurantEntity.getData().mName;
        this.r = p0.e(new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, restaurantEntity.getData().mId), new Pair("widgetId", restaurantEntity.getWidgetId()));
        this.s = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_92dp);
        this.t = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_112dp);
        AggregatedDiscountInfo aggregatedDiscountInfo = restaurantEntity.getData().mAggregatedDiscountInfo;
        if (aggregatedDiscountInfo != null && (shortDescription = aggregatedDiscountInfo.getShortDescription()) != null) {
            List list = shortDescription;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext() && ((AggregatedDiscountInfoShortDesc) it.next()).getMetaInfo().length() <= 0) {
                }
            }
        }
        this.u = this.f78009k.getData().o();
        this.v = this.f78009k.getData().isPromoted;
        new in.swiggy.android.widget.commons.offers.b(this.f78009k.getData(), kVar, true, in.swiggy.android.commonsui.ui.g.dimen_15dp, in.swiggy.android.commonsui.ui.g.dimen_80dp).a();
        kVar.n(in.swiggy.android.commonsui.ui.g.dimen_76dp);
        kVar.n(in.swiggy.android.commonsui.ui.g.dimen_23dp);
        in.swiggy.android.commons.utils.contextservice.c.a(this.f78010l, U0(this.f78009k.getData().restaurantBadges), this.r);
        U0(this.f78009k.getData().restaurantBadges);
        String str6 = this.f78009k.getData().contentDescription;
        String str7 = this.f78009k.getData().actionContentDescription;
        this.w = LazyKt.lazy(new g(this, 7));
    }

    public static String U0(Badges badges) {
        String imageId;
        List imageBadges;
        List imageBadges2;
        ImageBadge imageBadge = null;
        if ((badges != null ? badges.getImageBadges() : null) != null && (imageBadges = badges.getImageBadges()) != null && (!imageBadges.isEmpty()) && (imageBadges2 = badges.getImageBadges()) != null) {
            imageBadge = (ImageBadge) imageBadges2.get(0);
        }
        return (imageBadge == null || (imageId = imageBadge.getImageId()) == null) ? "" : imageId;
    }

    public final void M0() {
        String scrollIdentifier;
        RestaurantEntity restaurantEntity = this.f78009k;
        in.swiggy.android.listingkit.interfaces.c.d0(this, this.f78011m, restaurantEntity.getData().a(), Q0(), 4);
        Z0(Q0());
        CTA cta = restaurantEntity.getCta();
        Collection collection = restaurantEntity.getData().requestContexts;
        if (collection == null) {
            collection = EmptyList.f87280a;
        }
        HashMap map = new HashMap();
        MenuScrollConfig menuScrollConfig = restaurantEntity.getData().menuScrollConfigItem;
        if (menuScrollConfig != null && !menuScrollConfig.getDisableScroll() && (scrollIdentifier = restaurantEntity.getData().menuScrollConfigItem.getScrollIdentifier()) != null && scrollIdentifier.length() != 0) {
            String scrollIdentifier2 = restaurantEntity.getData().menuScrollConfigItem.getScrollIdentifier();
            if (scrollIdentifier2 == null) {
                scrollIdentifier2 = "";
            }
            map.put("menu_scroll_identifier_id", scrollIdentifier2);
        }
        map.put(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.valueOf(restaurantEntity.getData().isPromoted));
        RestaurantBundle.Companion aVar = RestaurantBundle.INSTANCE;
        Restaurant data = restaurantEntity.getData();
        aVar.getClass();
        map.put("restaurant_meta_data", RestaurantBundle.Companion.a(data));
        map.put("restaurant_request_context", collection);
        kotlin.jvm.functions.c cVar = this.n;
        if (cta == null || StringsKt.T(cta.getType())) {
            String str = restaurantEntity.getData().mId;
            cVar.invoke("menu", str, map);
            checkForRelevanceWidgetApplicable("menu", str);
        } else {
            String type = cta.getType();
            String link = cta.getLink();
            type.getClass();
            cVar.invoke(type, link, map);
            checkForRelevanceWidgetApplicable(type, link);
        }
    }

    public Map P0() {
        return this.p;
    }

    public Map Q0() {
        return (Map) this.w.getF87262a();
    }

    public final String R0() {
        return in.swiggy.android.commons.utils.contextservice.c.f(this.f78010l, T0(), V0(), this.f78009k.getData().mImagePath, null, this.r, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
    }

    public int T0() {
        return this.t;
    }

    public int V0() {
        return this.s;
    }

    public final String X0() {
        String strF;
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.o;
        if (bVar != null) {
            String str = this.f78009k.getData().mId;
            str.getClass();
            strF = ((in.swiggy.android.discovery.datamanager.c) bVar).f(str);
        } else {
            strF = null;
        }
        if (strF != null && !StringsKt.T(strF)) {
            this.u = strF;
        }
        return this.u;
    }
}
