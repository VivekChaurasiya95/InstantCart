package in.swiggy.android.widget.restaurant.card.compose.factory;

import androidx.compose.animation.core.d1;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.RelevanceType;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.CollectionMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantDisplayType;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.compose.kit.w1;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.RestaurantEntityExtraDetails;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import kotlin.collections.x0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class m implements in.swiggy.android.widget.compose.kit.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.e f76889a;
    public final Optional b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f76890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b2 f76891d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f76892e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f76893f;

    public m(in.swiggy.android.listingkit.interfaces.e eVar, Optional optional, e eVar2, b2 b2Var, String str) {
        eVar.getClass();
        optional.getClass();
        b2Var.getClass();
        str.getClass();
        this.f76889a = eVar;
        this.b = optional;
        this.f76890c = eVar2;
        this.f76891d = b2Var;
        this.f76892e = str;
        this.f76893f = true;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(kotlin.jvm.internal.q.a(RestaurantEntity.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, in.swiggy.android.widget.compose.kit.h hVar) {
        listingCardEntity.getClass();
        RestaurantEntity restaurantEntity = listingCardEntity instanceof RestaurantEntity ? (RestaurantEntity) listingCardEntity : null;
        if (restaurantEntity != null) {
            restaurantEntity.setAnalyticsData(f(restaurantEntity, hVar, null));
        }
        final i iVar = new i(0, hVar, listingCardEntity);
        return g(listingCardEntity, hVar, new o(null, null, (in.swiggy.android.analytics.attribution.b) this.b.map(new Function() { // from class: in.swiggy.android.widget.restaurant.card.compose.factory.j
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return (in.swiggy.android.analytics.attribution.b) iVar.invoke(obj);
            }
        }).orElse(null), null, null, null, null, false, null, false, 2043));
    }

    public final io.reactivex.disposables.b e(RestaurantEntity restaurantEntity, in.swiggy.android.tejas.feature.menu.explicitsignals.d dVar, in.swiggy.android.widget.compose.kit.h hVar, in.swiggy.android.listingkit.interfaces.x xVar, in.swiggy.android.accounts.components.ui.header.m mVar, d1 d1Var) {
        dVar.getClass();
        xVar.getClass();
        AnalyticsData analyticsData = restaurantEntity.getAnalyticsData();
        String str = hVar.f69878c;
        if (StringsKt.T(str)) {
            str = this.f76892e;
        }
        final r rVar = new r(restaurantEntity, analyticsData, str, hVar.f69877a, this.f76890c, this.f76891d, hVar.f69884i, mVar, xVar);
        if (((Boolean) mVar.invoke()).booleanValue()) {
            rVar.c(dVar.getMarkDislike() ? new RestaurantExplicitSignalHandler$perform$1(0, rVar, r.class, "replaceWithHiddenCard", "replaceWithHiddenCard()V", 0) : new RestaurantExplicitSignalHandler$perform$2(0, rVar, r.class, "removeUnhiddenCard", "removeUnhiddenCard()V", 0), new q(rVar, dVar, 2), dVar, d1Var);
        }
        return io.reactivex.disposables.c.b(new io.reactivex.functions.a() { // from class: in.swiggy.android.widget.restaurant.card.compose.factory.k
            @Override // io.reactivex.functions.a
            public final void run() {
                kotlinx.coroutines.n.h(rVar.f76916j, null);
            }
        });
    }

    public final AnalyticsData f(RestaurantEntity restaurantEntity, in.swiggy.android.widget.compose.kit.h hVar, AnalyticsData analyticsData) {
        Map<String, String> extraData;
        AnalyticsData analyticsData2 = restaurantEntity.getAnalyticsData();
        if (analyticsData2 != null) {
            analyticsData = analyticsData2;
        } else if (analyticsData == null) {
            analyticsData = (AnalyticsData) this.f76889a.a(hVar.f69877a, restaurantEntity);
        }
        if (analyticsData != null) {
            Integer position = analyticsData.getPosition();
            if (position == null) {
                position = Integer.valueOf(hVar.b);
            }
            analyticsData.setPosition(position);
        }
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        RequestContextMetadata contextMetadata = restaurantEntity.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        String widgetId = restaurantEntity.getWidgetId();
        aVar.getClass();
        HashMap mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
        if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null) {
            mapC.putAll(extraData);
        }
        coil3.svg.internal.a.g(restaurantEntity.getData(), mapC);
        HashMap map = hVar.f69881f;
        if (map != null) {
            mapC.putAll(map);
        }
        if (analyticsData != null) {
            return analyticsData.copyWithExtraParams(mapC);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final h0 g(ListingCardEntity listingCardEntity, in.swiggy.android.widget.compose.kit.h hVar, o oVar) {
        boolean zE;
        in.swiggy.android.widget.compose.kit.o wVar;
        String link;
        Integer position;
        listingCardEntity.getClass();
        w1 w1Var = null;
        w1Var = null;
        RestaurantEntity restaurantEntity = listingCardEntity instanceof RestaurantEntity ? (RestaurantEntity) listingCardEntity : null;
        if (restaurantEntity != null) {
            RestaurantDisplayType restaurantDisplayType = restaurantEntity.getData().restaurantDisplayType;
            int i2 = restaurantDisplayType == null ? -1 : l.f76888a[restaurantDisplayType.ordinal()];
            if (i2 != 1) {
                zE = i2 != 2 ? false : Intrinsics.e(hVar.f69880e.get(kotlin.jvm.internal.q.a(RestaurantEntity.class)), "VARIANT_BIG_CARD");
            } else {
                zE = true;
            }
            Object[] objArr = restaurantEntity.getData().restaurantDisplayType == RestaurantDisplayType.Default || restaurantEntity.getData().restaurantDisplayType == RestaurantDisplayType.WithoutPslaAndRating;
            if (zE || objArr != false) {
                AnalyticsData analyticsDataF = f(restaurantEntity, hVar, oVar.f76903i);
                String str = hVar.f69883h;
                restaurantEntity.setAnalyticsData(analyticsDataF);
                n nVar = new n(hVar.f69877a, (analyticsDataF == null || (position = analyticsDataF.getPosition()) == null) ? hVar.b : position.intValue(), hVar.f69881f);
                String str2 = hVar.f69878c;
                if (StringsKt.T(str2)) {
                    str2 = this.f76892e;
                }
                Relevance relevance = restaurantEntity.getRelevance();
                if (relevance != null) {
                    if (relevance.getType() != RelevanceType.HYBRID_RESTAURANTS_WIDGET || StringsKt.T(str)) {
                        relevance = null;
                    }
                    if (relevance != null) {
                        CTA cta = restaurantEntity.getCta();
                        if (cta == null || (link = cta.getLink()) == null) {
                            link = restaurantEntity.getData().mId;
                        }
                        link.getClass();
                        String sectionId = relevance.getSectionId();
                        CollectionMetadata collectionMetadata = restaurantEntity.getCollectionMetadata();
                        w1Var = new w1(str, link, sectionId, collectionMetadata != null ? collectionMetadata.getTheme() : null);
                    }
                }
                boolean z = true;
                e eVar = this.f76890c;
                if (zE) {
                    wVar = new h(restaurantEntity, analyticsDataF, oVar.f76897c, str2, eVar, this.f76891d, nVar, hVar.f69884i, w1Var, oVar);
                } else {
                    w1 w1Var2 = w1Var;
                    String str3 = str2;
                    boolean zT = restaurantEntity.getData().t();
                    if (!this.f76893f || !zT) {
                        z = false;
                    }
                    RestaurantEntityExtraDetails restaurantEntityExtraDetails = new RestaurantEntityExtraDetails(z);
                    if (zT) {
                        this.f76893f = false;
                    }
                    wVar = new w(restaurantEntity, analyticsDataF, oVar.f76897c, str3, eVar, this.f76891d, nVar, hVar.f69884i, restaurantEntityExtraDetails, w1Var2, oVar);
                }
                in.swiggy.android.widget.compose.kit.o oVar2 = wVar;
                try {
                    oVar2.init();
                    return new h0(oVar2.b(), new RestaurantCardComposeWidgetFactory$toItemSlots$2(1, oVar2, in.swiggy.android.widget.compose.kit.o.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new RestaurantCardComposeWidgetFactory$toItemSlots$3(0, oVar2, in.swiggy.android.widget.compose.kit.o.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, new RestaurantCardComposeWidgetFactory$toItemSlots$4(0, oVar2, in.swiggy.android.widget.compose.kit.o.class, "dispose", "dispose()V", 0), null, null, null, 61432);
                } catch (Throwable th) {
                    oVar2.a();
                    throw th;
                }
            }
        }
        return null;
    }
}
