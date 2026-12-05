package in.swiggy.android.feature.landing.analytics;

import androidx.camera.camera2.internal.l;
import androidx.camera.core.impl.utils.executor.i;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.feature.egregiouscart.d;
import in.swiggy.android.listingkit.interfaces.e;
import in.swiggy.android.tejas.commons.feature.fyibanner.model.FYIBannerTypes;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.CollectionMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantFooterInfoDto;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.FeaturedSection;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g;
import in.swiggy.android.tejas.feature.listing.collection.model.RestaurantCollectionCtaEntity;
import in.swiggy.android.tejas.feature.listing.collection.model.f;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import in.swiggy.android.tejas.feature.restaurant.model.j;
import in.swiggy.android.tejas.feature.restaurant.model.m;
import in.swiggy.android.tejas.feature.restaurant.model.q;
import in.swiggy.android.tejas.feature.restaurant.model.u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49245a;
    public final String b;

    public c(String str, int i2) {
        this.f49245a = i2;
        switch (i2) {
            case 1:
                str.getClass();
                this.b = str;
                break;
            case 2:
                str.getClass();
                this.b = str;
                break;
            case 3:
                str.getClass();
                this.b = str;
                break;
            case 4:
                this.b = str;
                break;
            case 5:
                str.getClass();
                this.b = str;
                break;
            case 6:
                str.getClass();
                this.b = str;
                break;
            case 7:
                str.getClass();
                this.b = str;
                break;
            default:
                str.getClass();
                this.b = str;
                break;
        }
    }

    private final Object c(int i2, ListingCardEntity listingCardEntity) {
        String str;
        String screenName;
        String impressionObjectName;
        String clickObjectName;
        String requestId;
        String requestId2;
        listingCardEntity.getClass();
        String str2 = "null";
        if (listingCardEntity instanceof GridEntity) {
            GridEntity gridEntity = (GridEntity) listingCardEntity;
            CardGrid data = gridEntity.getData();
            String id = data.getId();
            Integer numValueOf = Integer.valueOf(i2);
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata = gridEntity.getContextMetadata();
            if (contextMetadata != null && (requestId2 = contextMetadata.getRequestId()) != null) {
                str2 = requestId2;
            }
            String widgetId = gridEntity.getWidgetId();
            aVar.getClass();
            AnalyticsData analyticsData = new AnalyticsData(this.b, id, null, "impression-image-card", "click-image-card-see-all", numValueOf, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str2, widgetId), 68, null);
            analyticsData.addExtraParam(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(i2 + 1)));
            analyticsData.addExtraParam(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TILE_TYPE, data.getLayout().getRows() + "," + data.getLayout().getColumns()));
            return analyticsData;
        }
        if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.fyibanner.model.b)) {
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.habitforming.models.a) {
                return new AnalyticsData(this.b, null, null, null, null, null, null, null, 254, null);
            }
            return null;
        }
        in.swiggy.android.tejas.feature.fyibanner.model.b bVar = (in.swiggy.android.tejas.feature.fyibanner.model.b) listingCardEntity;
        if (bVar.a().b() != FYIBannerTypes.FYI_BANNER_TYPE_ORDER_TRACKING) {
            int i3 = in.swiggy.android.track.mxncards.analytics.a.f66359a[bVar.a().b().ordinal()];
            if (i3 == 1) {
                str = "offerBundle";
            } else if (i3 != 2) {
                str = i3 != 3 ? "invalid" : "churnManagement";
            } else {
                str = "swiggyLite";
            }
            return new AnalyticsData(this.b, str, d.f(d.f("{}", "expired", String.valueOf(bVar.a().d())), ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, bVar.a().n().getText() + " " + bVar.a().m().getText()), "offer_bundle_fyi_banner", null, Integer.valueOf(i2), null, null, 208, null);
        }
        AnalyticsData analyticsDataA = bVar.a().a();
        if (analyticsDataA == null || (screenName = analyticsDataA.getScreenName()) == null) {
            screenName = this.b;
        }
        String str3 = screenName;
        AnalyticsData analyticsDataA2 = bVar.a().a();
        if (analyticsDataA2 == null || (impressionObjectName = analyticsDataA2.getImpressionObjectName()) == null) {
            impressionObjectName = "impression-track-fyi-widget";
        }
        String str4 = impressionObjectName;
        AnalyticsData analyticsDataA3 = bVar.a().a();
        if (analyticsDataA3 == null || (clickObjectName = analyticsDataA3.getClickObjectName()) == null) {
            clickObjectName = "click-fyi-widget";
        }
        String str5 = clickObjectName;
        AnalyticsData analyticsDataA4 = bVar.a().a();
        String value = analyticsDataA4 != null ? analyticsDataA4.getValue() : null;
        AnalyticsData analyticsDataA5 = bVar.a().a();
        String context = analyticsDataA5 != null ? analyticsDataA5.getContext() : null;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        RequestContextMetadata contextMetadata2 = bVar.getContextMetadata();
        if (contextMetadata2 != null && (requestId = contextMetadata2.getRequestId()) != null) {
            str2 = requestId;
        }
        String strG = bVar.a().g();
        AnalyticsData analyticsData2 = bVar.getAnalyticsData();
        Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
        aVar2.getClass();
        return new AnalyticsData(str3, value, context, str4, str5, Integer.valueOf(i2), null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str2, strG, extraData), 64, null);
    }

    @Override // in.swiggy.android.listingkit.interfaces.e
    public final Object a(int i2, ListingCardEntity listingCardEntity) {
        String requestId;
        HashMap mapC;
        AnalyticsData analyticsData;
        String str;
        AnalyticsData analyticsData2;
        AnalyticsData analyticsData3;
        String string;
        Boolean boolValueOf;
        String requestId2;
        String requestId3;
        String str2;
        AnalyticsData analyticsData4;
        AnalyticsData analyticsData5;
        String string2;
        Boolean boolValueOf2;
        String requestId4;
        String requestId5;
        ListingMenuItem data;
        MenuItem menuItem;
        String str3;
        String str4;
        String clickObjectName;
        Integer position;
        Restaurant restaurant;
        String screenName;
        AnalyticsData analyticsData6;
        String requestId6;
        String clickObjectName2;
        String screenName2;
        AnalyticsData analyticsData7;
        String requestId7;
        String clickObjectName3;
        String screenName3;
        String requestId8;
        String clickObjectName4;
        String screenName4;
        String requestId9;
        String clickObjectName5;
        Integer position2;
        String screenName5;
        String footerText;
        Map<String, String> metaData;
        String requestId10;
        AnalyticsData analyticsData8;
        int iIntValue = i2;
        String str5 = "null";
        String strD = "";
        switch (this.f49245a) {
            case 0:
                listingCardEntity.getClass();
                if (!(listingCardEntity instanceof f)) {
                    if (listingCardEntity instanceof RestaurantCollectionCtaEntity) {
                        RestaurantCollectionCtaEntity restaurantCollectionCtaEntity = (RestaurantCollectionCtaEntity) listingCardEntity;
                        String theme = restaurantCollectionCtaEntity.getTheme();
                        String collectionId = restaurantCollectionCtaEntity.getCollectionId();
                        if (theme != null && !StringsKt.T(theme)) {
                            strD = w.D("t=", theme, "~");
                        }
                        String strM = strD;
                        if (collectionId != null && !StringsKt.T(collectionId)) {
                            strM = w.m(strM, "collid=", collectionId);
                        }
                        String str6 = strM;
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = restaurantCollectionCtaEntity.getContextMetadata();
                        String requestId11 = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = restaurantCollectionCtaEntity.getWidgetId();
                        aVar.getClass();
                        return new AnalyticsData(this.b, null, str6, "impression-delivering-now-see-more", "click-delivering-now-see-more", null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId11, widgetId), 98, null);
                    }
                    if (listingCardEntity instanceof m) {
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        m mVar = (m) listingCardEntity;
                        RequestContextMetadata contextMetadata2 = mVar.getContextMetadata();
                        String requestId12 = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
                        String widgetId2 = mVar.getWidgetId();
                        aVar2.getClass();
                        analyticsData3 = new AnalyticsData(this.b, null, null, "impression-membership-banner", null, null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId12, widgetId2), 118, null);
                    } else if (listingCardEntity instanceof q) {
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        q qVar = (q) listingCardEntity;
                        RequestContextMetadata contextMetadata3 = qVar.getContextMetadata();
                        String requestId13 = contextMetadata3 != null ? contextMetadata3.getRequestId() : null;
                        String widgetId3 = qVar.getWidgetId();
                        aVar3.getClass();
                        analyticsData3 = new AnalyticsData(this.b, null, null, "impression-savings-banner", null, null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId13, widgetId3), 118, null);
                    } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.fliptext.model.a) {
                        Integer numValueOf = Integer.valueOf(i2);
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        in.swiggy.android.tejas.feature.listing.fliptext.model.a aVar5 = (in.swiggy.android.tejas.feature.listing.fliptext.model.a) listingCardEntity;
                        RequestContextMetadata contextMetadata4 = aVar5.getContextMetadata();
                        String requestId14 = contextMetadata4 != null ? contextMetadata4.getRequestId() : null;
                        String widgetId4 = aVar5.getWidgetId();
                        aVar4.getClass();
                        analyticsData3 = new AnalyticsData(this.b, null, null, "impression-flip-text-comm", "click-flip-text-comm", numValueOf, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId14, widgetId4), 70, null);
                    } else if (listingCardEntity instanceof u) {
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar6 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        u uVar = (u) listingCardEntity;
                        RequestContextMetadata contextMetadata5 = uVar.getContextMetadata();
                        String requestId15 = contextMetadata5 != null ? contextMetadata5.getRequestId() : null;
                        String widgetId5 = uVar.getWidgetId();
                        aVar6.getClass();
                        analyticsData3 = new AnalyticsData(this.b, null, null, "impression-pp-potentialsavings", "click-pp-potentialsavings", null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId15, widgetId5), 102, null);
                    } else {
                        if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.timernudge.model.b)) {
                            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.fyibanner.model.b) {
                                in.swiggy.android.tejas.feature.fyibanner.model.b bVar = (in.swiggy.android.tejas.feature.fyibanner.model.b) listingCardEntity;
                                int i3 = b.f49244a[bVar.a().b().ordinal()];
                                if (i3 == 1) {
                                    str = "offerBundle";
                                } else if (i3 != 2) {
                                    str = i3 != 3 ? "invalid" : "churnManagement";
                                } else {
                                    str = "swiggyLite";
                                }
                                return new AnalyticsData(this.b, str, in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d("{}", "expired", String.valueOf(bVar.a().d())), ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, bVar.a().n().getText() + " " + bVar.a().m().getText()), "offer_bundle_fyi_banner", null, Integer.valueOf(i2), null, null, 208, null);
                            }
                            if (listingCardEntity instanceof j) {
                                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar7 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                                j jVar = (j) listingCardEntity;
                                RequestContextMetadata contextMetadata6 = jVar.getContextMetadata();
                                String requestId16 = contextMetadata6 != null ? contextMetadata6.getRequestId() : null;
                                String widgetId6 = jVar.getWidgetId();
                                aVar7.getClass();
                                analyticsData = new AnalyticsData(this.b, null, null, "impression-benefit-tracker-banner", null, null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId16, widgetId6), 118, null);
                            } else {
                                if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.facets.model.b)) {
                                    AnalyticsData analyticsData9 = listingCardEntity.getAnalyticsData();
                                    if (analyticsData9 == null) {
                                        return null;
                                    }
                                    RequestContextMetadata contextMetadata7 = listingCardEntity.getContextMetadata();
                                    if (contextMetadata7 != null && (requestId = contextMetadata7.getRequestId()) != null) {
                                        str5 = requestId;
                                    }
                                    return analyticsData9.copyWithExtraParams(str5, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID);
                                }
                                String str7 = this.b;
                                if (Intrinsics.e(str7, g.REORDER_XP_KEY)) {
                                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar8 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                                    in.swiggy.android.tejas.feature.listing.facets.model.b bVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity;
                                    RequestContextMetadata contextMetadata8 = bVar2.getContextMetadata();
                                    String requestId17 = contextMetadata8 != null ? contextMetadata8.getRequestId() : null;
                                    String widgetId7 = bVar2.getWidgetId();
                                    String currentPageTab = bVar2.getCurrentPageTab();
                                    aVar8.getClass();
                                    mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.i(requestId17, widgetId7, currentPageTab);
                                } else {
                                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar9 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                                    in.swiggy.android.tejas.feature.listing.facets.model.b bVar3 = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity;
                                    RequestContextMetadata contextMetadata9 = bVar3.getContextMetadata();
                                    String requestId18 = contextMetadata9 != null ? contextMetadata9.getRequestId() : null;
                                    String widgetId8 = bVar3.getWidgetId();
                                    aVar9.getClass();
                                    mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId18, widgetId8);
                                }
                                analyticsData = new AnalyticsData(str7, null, null, "impression-image-card-item", "click-image-card-item", null, null, mapC, 102, null);
                            }
                            return analyticsData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar10 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        in.swiggy.android.tejas.feature.listing.timernudge.model.b bVar4 = (in.swiggy.android.tejas.feature.listing.timernudge.model.b) listingCardEntity;
                        RequestContextMetadata contextMetadata10 = bVar4.getContextMetadata();
                        String requestId19 = contextMetadata10 != null ? contextMetadata10.getRequestId() : null;
                        String widgetId9 = bVar4.getWidgetId();
                        aVar10.getClass();
                        analyticsData2 = new AnalyticsData(this.b, null, null, "impression-header-banner", "click-header-banner", Integer.valueOf(i2), null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId19, widgetId9), 70, null);
                    }
                    return analyticsData3;
                }
                f fVar = (f) listingCardEntity;
                AnalyticsData analyticsData10 = fVar.getAnalyticsData();
                if (analyticsData10 != null) {
                    return analyticsData10;
                }
                String strF = fVar.a().f();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("wid", strF);
                    string = JSONObjectInstrumentation.toString(jSONObject);
                } catch (JSONException e2) {
                    in.swiggy.android.commons.utils.w.g(e2.getMessage());
                    string = null;
                }
                String strD2 = fVar.a().d();
                String strA = fVar.a().a();
                if (strD2 != null) {
                    boolValueOf = Boolean.valueOf(strD2.length() > 0);
                } else {
                    boolValueOf = null;
                }
                String strO = l.o(strA, Intrinsics.e(boolValueOf, Boolean.TRUE) ? w.k("~", strD2) : "");
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar11 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata11 = fVar.getContextMetadata();
                String requestId20 = contextMetadata11 != null ? contextMetadata11.getRequestId() : null;
                String widgetId10 = fVar.getWidgetId();
                aVar11.getClass();
                analyticsData2 = new AnalyticsData(this.b, strO, string, "impression-delivering-now-widget", null, null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId20, widgetId10), 112, null);
                return analyticsData2;
            case 1:
                listingCardEntity.getClass();
                if (!(listingCardEntity instanceof RestaurantCollectionCtaEntity)) {
                    return null;
                }
                RestaurantCollectionCtaEntity restaurantCollectionCtaEntity2 = (RestaurantCollectionCtaEntity) listingCardEntity;
                String theme2 = restaurantCollectionCtaEntity2.getTheme();
                String collectionId2 = restaurantCollectionCtaEntity2.getCollectionId();
                if (theme2 != null && !StringsKt.T(theme2)) {
                    strD = w.D("t=", theme2, "~");
                }
                String strM2 = strD;
                if (collectionId2 != null && !StringsKt.T(collectionId2)) {
                    strM2 = w.m(strM2, "collid=", collectionId2);
                }
                String str8 = strM2;
                String widgetId11 = restaurantCollectionCtaEntity2.getWidgetId();
                RequestContextMetadata contextMetadata12 = restaurantCollectionCtaEntity2.getContextMetadata();
                return new in.swiggy.android.analytics.attribution.b(this.b, "collection", "delivering_now_see_all", (String) null, new in.swiggy.android.analytics.attribution.a(null, null, 9999, null, null, str8, null, null, null, widgetId11, (contextMetadata12 == null || (requestId2 = contextMetadata12.getRequestId()) == null) ? "null" : requestId2, null, null, null, 14811), 40);
            case 2:
                listingCardEntity.getClass();
                if (!(listingCardEntity instanceof f)) {
                    if (listingCardEntity instanceof RestaurantCollectionCtaEntity) {
                        RestaurantCollectionCtaEntity restaurantCollectionCtaEntity3 = (RestaurantCollectionCtaEntity) listingCardEntity;
                        String theme3 = restaurantCollectionCtaEntity3.getTheme();
                        String collectionId3 = restaurantCollectionCtaEntity3.getCollectionId();
                        if (theme3 != null && !StringsKt.T(theme3)) {
                            strD = w.D("t=", theme3, "~");
                        }
                        String strM3 = strD;
                        if (collectionId3 != null && !StringsKt.T(collectionId3)) {
                            strM3 = w.m(strM3, "collid=", collectionId3);
                        }
                        String str9 = strM3;
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar12 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata13 = restaurantCollectionCtaEntity3.getContextMetadata();
                        String requestId21 = contextMetadata13 != null ? contextMetadata13.getRequestId() : null;
                        String widgetId12 = restaurantCollectionCtaEntity3.getWidgetId();
                        aVar12.getClass();
                        return new AnalyticsData(this.b, null, str9, "impression-delivering-now-see-more", "click-delivering-now-see-more", null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId21, widgetId12), 98, null);
                    }
                    if (listingCardEntity instanceof m) {
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar13 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        m mVar2 = (m) listingCardEntity;
                        RequestContextMetadata contextMetadata14 = mVar2.getContextMetadata();
                        String requestId22 = contextMetadata14 != null ? contextMetadata14.getRequestId() : null;
                        String widgetId13 = mVar2.getWidgetId();
                        aVar13.getClass();
                        analyticsData5 = new AnalyticsData(this.b, null, null, "impression-membership-banner", null, null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId22, widgetId13), 118, null);
                    } else if (listingCardEntity instanceof q) {
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar14 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        q qVar2 = (q) listingCardEntity;
                        RequestContextMetadata contextMetadata15 = qVar2.getContextMetadata();
                        String requestId23 = contextMetadata15 != null ? contextMetadata15.getRequestId() : null;
                        String widgetId14 = qVar2.getWidgetId();
                        aVar14.getClass();
                        analyticsData5 = new AnalyticsData(this.b, null, null, "impression-savings-banner", null, null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId23, widgetId14), 118, null);
                    } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.fliptext.model.a) {
                        Integer numValueOf2 = Integer.valueOf(i2);
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar15 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        in.swiggy.android.tejas.feature.listing.fliptext.model.a aVar16 = (in.swiggy.android.tejas.feature.listing.fliptext.model.a) listingCardEntity;
                        RequestContextMetadata contextMetadata16 = aVar16.getContextMetadata();
                        String requestId24 = contextMetadata16 != null ? contextMetadata16.getRequestId() : null;
                        String widgetId15 = aVar16.getWidgetId();
                        aVar15.getClass();
                        analyticsData5 = new AnalyticsData(this.b, null, null, "impression-flip-text-comm", "click-flip-text-comm", numValueOf2, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId24, widgetId15), 70, null);
                    } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar17 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        in.swiggy.android.tejas.feature.listing.facets.model.b bVar5 = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity;
                        RequestContextMetadata contextMetadata17 = bVar5.getContextMetadata();
                        String requestId25 = contextMetadata17 != null ? contextMetadata17.getRequestId() : null;
                        String widgetId16 = bVar5.getWidgetId();
                        aVar17.getClass();
                        analyticsData5 = new AnalyticsData(this.b, null, null, "impression-image-card-item", "click-image-card-item", null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId25, widgetId16), 102, null);
                    } else if (listingCardEntity instanceof u) {
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar18 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        u uVar2 = (u) listingCardEntity;
                        RequestContextMetadata contextMetadata18 = uVar2.getContextMetadata();
                        String requestId26 = contextMetadata18 != null ? contextMetadata18.getRequestId() : null;
                        String widgetId17 = uVar2.getWidgetId();
                        aVar18.getClass();
                        analyticsData5 = new AnalyticsData(this.b, null, null, "impression-pp-potentialsavings", "click-pp-potentialsavings", null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId26, widgetId17), 102, null);
                    } else {
                        if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.timernudge.model.b)) {
                            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.fyibanner.model.b) {
                                in.swiggy.android.tejas.feature.fyibanner.model.b bVar6 = (in.swiggy.android.tejas.feature.fyibanner.model.b) listingCardEntity;
                                int i4 = in.swiggy.android.food.analytics.a.f50771a[bVar6.a().b().ordinal()];
                                if (i4 == 1) {
                                    str2 = "offerBundle";
                                } else if (i4 != 2) {
                                    str2 = i4 != 3 ? "invalid" : "churnManagement";
                                } else {
                                    str2 = "swiggyLite";
                                }
                                return new AnalyticsData(this.b, str2, in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d("{}", "expired", String.valueOf(bVar6.a().d())), ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, bVar6.a().n().getText() + " " + bVar6.a().m().getText()), "offer_bundle_fyi_banner", null, Integer.valueOf(i2), null, null, 208, null);
                            }
                            if (listingCardEntity instanceof j) {
                                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar19 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                                j jVar2 = (j) listingCardEntity;
                                RequestContextMetadata contextMetadata19 = jVar2.getContextMetadata();
                                String requestId27 = contextMetadata19 != null ? contextMetadata19.getRequestId() : null;
                                String widgetId18 = jVar2.getWidgetId();
                                aVar19.getClass();
                                return new AnalyticsData(this.b, null, null, "impression-benefit-tracker-banner", null, null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId27, widgetId18), 118, null);
                            }
                            AnalyticsData analyticsData11 = listingCardEntity.getAnalyticsData();
                            if (analyticsData11 == null) {
                                return null;
                            }
                            RequestContextMetadata contextMetadata20 = listingCardEntity.getContextMetadata();
                            if (contextMetadata20 == null || (requestId3 = contextMetadata20.getRequestId()) == null) {
                                requestId3 = "null";
                            }
                            return analyticsData11.copyWithExtraParams(requestId3, "null");
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar20 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        in.swiggy.android.tejas.feature.listing.timernudge.model.b bVar7 = (in.swiggy.android.tejas.feature.listing.timernudge.model.b) listingCardEntity;
                        RequestContextMetadata contextMetadata21 = bVar7.getContextMetadata();
                        String requestId28 = contextMetadata21 != null ? contextMetadata21.getRequestId() : null;
                        String widgetId19 = bVar7.getWidgetId();
                        aVar20.getClass();
                        analyticsData4 = new AnalyticsData(this.b, null, null, "impression-header-banner", "click-header-banner", Integer.valueOf(i2), null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId28, widgetId19), 70, null);
                    }
                    return analyticsData5;
                }
                f fVar2 = (f) listingCardEntity;
                AnalyticsData analyticsData12 = fVar2.getAnalyticsData();
                if (analyticsData12 != null) {
                    String widgetId20 = fVar2.getWidgetId();
                    RequestContextMetadata contextMetadata22 = fVar2.getContextMetadata();
                    if (contextMetadata22 != null && (requestId4 = contextMetadata22.getRequestId()) != null) {
                        str5 = requestId4;
                    }
                    AnalyticsData analyticsDataCopyWithExtraParams = analyticsData12.copyWithExtraParams(widgetId20, str5);
                    if (analyticsDataCopyWithExtraParams != null) {
                        return analyticsDataCopyWithExtraParams;
                    }
                }
                String strF2 = fVar2.a().f();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("wid", strF2);
                    string2 = JSONObjectInstrumentation.toString(jSONObject2);
                } catch (JSONException e3) {
                    in.swiggy.android.commons.utils.w.g(e3.getMessage());
                    string2 = null;
                }
                String strD3 = fVar2.a().d();
                String strA2 = fVar2.a().a();
                if (strD3 != null) {
                    boolValueOf2 = Boolean.valueOf(strD3.length() > 0);
                } else {
                    boolValueOf2 = null;
                }
                String strO2 = l.o(strA2, Intrinsics.e(boolValueOf2, Boolean.TRUE) ? w.k("~", strD3) : "");
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar21 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata23 = fVar2.getContextMetadata();
                String requestId29 = contextMetadata23 != null ? contextMetadata23.getRequestId() : null;
                String widgetId21 = fVar2.getWidgetId();
                aVar21.getClass();
                analyticsData4 = new AnalyticsData(this.b, strO2, string2, "impression-delivering-now-widget", null, null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId29, widgetId21), 112, null);
                return analyticsData4;
            case 3:
                listingCardEntity.getClass();
                boolean z = listingCardEntity instanceof MenuItemV2Entity;
                String str10 = "click-item";
                String str11 = this.b;
                if (!z) {
                    if (listingCardEntity instanceof RIGEntity) {
                        RIGEntity rIGEntity = (RIGEntity) listingCardEntity;
                        AnalyticsData analyticsData13 = rIGEntity.getAnalyticsData();
                        if (analyticsData13 != null && (screenName4 = analyticsData13.getScreenName()) != null) {
                            str11 = screenName4;
                        }
                        AnalyticsData analyticsData14 = rIGEntity.getAnalyticsData();
                        String context = analyticsData14 != null ? analyticsData14.getContext() : null;
                        AnalyticsData analyticsData15 = rIGEntity.getAnalyticsData();
                        if (analyticsData15 != null && (clickObjectName4 = analyticsData15.getClickObjectName()) != null) {
                            str10 = clickObjectName4;
                        }
                        AnalyticsData analyticsData16 = rIGEntity.getAnalyticsData();
                        String impressionObjectName = analyticsData16 != null ? analyticsData16.getImpressionObjectName() : null;
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar22 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata24 = rIGEntity.getContextMetadata();
                        if (contextMetadata24 != null && (requestId8 = contextMetadata24.getRequestId()) != null) {
                            str5 = requestId8;
                        }
                        String widgetId22 = rIGEntity.getWidgetId();
                        AnalyticsData analyticsData17 = rIGEntity.getAnalyticsData();
                        Map<String, String> extraData = analyticsData17 != null ? analyticsData17.getExtraData() : null;
                        aVar22.getClass();
                        analyticsData7 = new AnalyticsData(str11, "", context, impressionObjectName, str10, 0, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str5, widgetId22, extraData), 64, null);
                    } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.rdg.model.a) {
                        in.swiggy.android.tejas.feature.listing.rdg.model.a aVar23 = (in.swiggy.android.tejas.feature.listing.rdg.model.a) listingCardEntity;
                        AnalyticsData analyticsData18 = aVar23.getAnalyticsData();
                        if (analyticsData18 != null && (screenName3 = analyticsData18.getScreenName()) != null) {
                            str11 = screenName3;
                        }
                        AnalyticsData analyticsData19 = aVar23.getAnalyticsData();
                        String context2 = analyticsData19 != null ? analyticsData19.getContext() : null;
                        AnalyticsData analyticsData20 = aVar23.getAnalyticsData();
                        if (analyticsData20 != null && (clickObjectName3 = analyticsData20.getClickObjectName()) != null) {
                            str10 = clickObjectName3;
                        }
                        AnalyticsData analyticsData21 = aVar23.getAnalyticsData();
                        String impressionObjectName2 = analyticsData21 != null ? analyticsData21.getImpressionObjectName() : null;
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar24 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata25 = aVar23.getContextMetadata();
                        if (contextMetadata25 != null && (requestId7 = contextMetadata25.getRequestId()) != null) {
                            str5 = requestId7;
                        }
                        String widgetId23 = aVar23.getWidgetId();
                        AnalyticsData analyticsData22 = aVar23.getAnalyticsData();
                        Map<String, String> extraData2 = analyticsData22 != null ? analyticsData22.getExtraData() : null;
                        aVar24.getClass();
                        analyticsData7 = new AnalyticsData(str11, "", context2, impressionObjectName2, str10, 0, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str5, widgetId23, extraData2), 64, null);
                    } else {
                        if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.crossSell.model.a)) {
                            if (!(listingCardEntity instanceof MenuComboEntity)) {
                                if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.freebieItem.model.b)) {
                                    return null;
                                }
                                in.swiggy.android.tejas.feature.menu.freebieItem.model.b bVar8 = (in.swiggy.android.tejas.feature.menu.freebieItem.model.b) listingCardEntity;
                                MenuItemV2Entity item = bVar8.a().getItem();
                                String str12 = (item == null || (data = item.getData()) == null || (menuItem = data.getMenuItem()) == null || (str3 = menuItem.mId) == null) ? "" : str3;
                                RequestContextMetadata contextMetadata26 = bVar8.getContextMetadata();
                                return new AnalyticsData("menu", str12, (contextMetadata26 == null || (requestId5 = contextMetadata26.getRequestId()) == null) ? "" : requestId5, "impression-available-freebie-item-nudge", null, null, null, null, 240, null);
                            }
                            ArrayList arrayList = new ArrayList();
                            MenuComboEntity menuComboEntity = (MenuComboEntity) listingCardEntity;
                            Iterator<T> it = menuComboEntity.getData().getItems().iterator();
                            while (it.hasNext()) {
                                arrayList.add(((ListingMenuItem) it.next()).getMenuItem().mId);
                            }
                            AnalyticsData analyticsData23 = menuComboEntity.getAnalyticsData();
                            String str13 = (analyticsData23 == null || (screenName = analyticsData23.getScreenName()) == null) ? str11 : screenName;
                            String section = menuComboEntity.getSection();
                            section.getClass();
                            String strK = i.k("{}", "section", section);
                            ListingMenuItem listingMenuItem = (ListingMenuItem) CollectionsKt.firstOrNull(menuComboEntity.getData().getItems());
                            if (listingMenuItem == null || (restaurant = listingMenuItem.getRestaurant()) == null || (str4 = restaurant.mId) == null) {
                                str4 = "";
                            }
                            String strM4 = i.m(strK, "restaurantid", str4);
                            AnalyticsData analyticsData24 = menuComboEntity.getAnalyticsData();
                            if (analyticsData24 != null && (position = analyticsData24.getPosition()) != null) {
                                iIntValue = position.intValue();
                            }
                            String strC = kotlin.jvm.internal.m.t().c(arrayList);
                            strC.getClass();
                            AnalyticsData analyticsData25 = menuComboEntity.getAnalyticsData();
                            return new AnalyticsData(str13, strC, strM4, null, (analyticsData25 == null || (clickObjectName = analyticsData25.getClickObjectName()) == null) ? "click-item" : clickObjectName, Integer.valueOf(iIntValue), null, null, 200, null);
                        }
                        in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar25 = (in.swiggy.android.tejas.feature.menu.crossSell.model.a) listingCardEntity;
                        AnalyticsData analyticsData26 = aVar25.getAnalyticsData();
                        String str14 = (analyticsData26 == null || (screenName2 = analyticsData26.getScreenName()) == null) ? str11 : screenName2;
                        AnalyticsData analyticsData27 = aVar25.getAnalyticsData();
                        String context3 = analyticsData27 != null ? analyticsData27.getContext() : null;
                        AnalyticsData analyticsData28 = aVar25.getAnalyticsData();
                        Integer position3 = analyticsData28 != null ? analyticsData28.getPosition() : null;
                        AnalyticsData analyticsData29 = aVar25.getAnalyticsData();
                        String str15 = (analyticsData29 == null || (clickObjectName2 = analyticsData29.getClickObjectName()) == null) ? "click-item" : clickObjectName2;
                        AnalyticsData analyticsData30 = aVar25.getAnalyticsData();
                        String impressionObjectName3 = analyticsData30 != null ? analyticsData30.getImpressionObjectName() : null;
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar26 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata27 = aVar25.getContextMetadata();
                        if (contextMetadata27 != null && (requestId6 = contextMetadata27.getRequestId()) != null) {
                            str5 = requestId6;
                        }
                        String widgetId24 = aVar25.getWidgetId();
                        aVar26.getClass();
                        analyticsData6 = new AnalyticsData(str14, "", context3, impressionObjectName3, str15, position3, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str5, widgetId24), 64, null);
                    }
                    return analyticsData7;
                }
                MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) listingCardEntity;
                if (menuItemV2Entity.getData().getMenuItem().B() && menuItemV2Entity.getRestaurantAnalyticsData() == null) {
                    String strM5 = w.m(menuItemV2Entity.getData().getRestaurant().mId, "~", menuItemV2Entity.getData().getMenuItem().mId);
                    String str16 = menuItemV2Entity.getData().getRestaurant().mId;
                    str16.getClass();
                    String strB = in.swiggy.android.searchutils.c.b("{}", "rest_id", str16);
                    String str17 = menuItemV2Entity.getData().getMenuItem().mId;
                    str17.getClass();
                    menuItemV2Entity.setRestaurantAnalyticsData(new AnalyticsData("affordable-meals", strM5, in.swiggy.android.searchutils.c.c(iIntValue, in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(strB, "item_id", str17), "shown_price", String.valueOf(menuItemV2Entity.getData().getMenuItem().e())), "actual_price", String.valueOf(menuItemV2Entity.getData().getMenuItem().n())), "verticalTiles"), "impression-more-dishes", null, Integer.valueOf(iIntValue + 1), null, null));
                }
                AnalyticsData analyticsData31 = menuItemV2Entity.getAnalyticsData();
                String str18 = (analyticsData31 == null || (screenName5 = analyticsData31.getScreenName()) == null) ? str11 : screenName5;
                AnalyticsData analyticsData32 = menuItemV2Entity.getAnalyticsData();
                String context4 = analyticsData32 != null ? analyticsData32.getContext() : null;
                AnalyticsData analyticsData33 = menuItemV2Entity.getAnalyticsData();
                if (analyticsData33 != null && (position2 = analyticsData33.getPosition()) != null) {
                    iIntValue = position2.intValue();
                }
                String str19 = menuItemV2Entity.getData().getMenuItem().mId;
                AnalyticsData analyticsData34 = menuItemV2Entity.getAnalyticsData();
                String str20 = (analyticsData34 == null || (clickObjectName5 = analyticsData34.getClickObjectName()) == null) ? "click-item" : clickObjectName5;
                AnalyticsData analyticsData35 = menuItemV2Entity.getAnalyticsData();
                String impressionObjectName4 = analyticsData35 != null ? analyticsData35.getImpressionObjectName() : null;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar27 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata28 = menuItemV2Entity.getContextMetadata();
                if (contextMetadata28 != null && (requestId9 = contextMetadata28.getRequestId()) != null) {
                    str5 = requestId9;
                }
                String widgetId25 = menuItemV2Entity.getWidgetId();
                aVar27.getClass();
                analyticsData6 = new AnalyticsData(str18, str19, context4, impressionObjectName4, str20, Integer.valueOf(iIntValue), null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str5, widgetId25), 64, null);
                return analyticsData6;
            case 4:
                listingCardEntity.getClass();
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.search.suggestions.model.f) {
                    return new AnalyticsData(this.b, null, null, null, null, null, null, null, 254, null);
                }
                return null;
            case 5:
                return c(i2, listingCardEntity);
            case 6:
                return b(i2, listingCardEntity);
            default:
                listingCardEntity.getClass();
                if (!(listingCardEntity instanceof RestaurantEntity)) {
                    return null;
                }
                RestaurantEntity restaurantEntity = (RestaurantEntity) listingCardEntity;
                Restaurant data2 = restaurantEntity.getData();
                String str21 = data2.adTrackingID;
                str21.getClass();
                String str22 = !StringsKt.T(str21) ? "-ad" : "";
                CollectionMetadata collectionMetadata = restaurantEntity.getCollectionMetadata();
                String theme4 = collectionMetadata != null ? collectionMetadata.getTheme() : null;
                CollectionMetadata collectionMetadata2 = restaurantEntity.getCollectionMetadata();
                String strT = in.swiggy.android.swiggylynx.utils.f.t(theme4, collectionMetadata2 != null ? collectionMetadata2.getId() : null);
                String str23 = data2.adTrackingID;
                str23.getClass();
                if (StringsKt.T(str23) || StringsKt.T(strT)) {
                    String str24 = data2.adTrackingID;
                    str24.getClass();
                    if (!StringsKt.T(str24) && StringsKt.T(strT)) {
                        strT = data2.adTrackingID;
                    }
                } else {
                    strT = w.m(data2.adTrackingID, "~", strT);
                }
                String str25 = strT;
                FeaturedSection featuredSection = restaurantEntity.getData().featuredSectionInfo;
                String sectionTitle = featuredSection != null ? featuredSection.getSectionTitle() : null;
                if (sectionTitle != null && !StringsKt.T(sectionTitle) && (analyticsData8 = restaurantEntity.getAnalyticsData()) != null) {
                    analyticsData8.addExtraParam(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.SUB_SECTION, sectionTitle));
                }
                AnalyticsData analyticsData36 = restaurantEntity.getAnalyticsData();
                Map<String, String> extraData3 = analyticsData36 != null ? analyticsData36.getExtraData() : null;
                if (!kotlin.jvm.internal.u.K(extraData3)) {
                    extraData3 = null;
                }
                if (extraData3 != null) {
                    coil3.svg.internal.a.g(data2, extraData3);
                }
                AnalyticsData analyticsData37 = restaurantEntity.getAnalyticsData();
                if (analyticsData37 != null) {
                    return analyticsData37;
                }
                String strConcat = "impression-delivering-now".concat(str22);
                String strConcat2 = "click-delivering-now".concat(str22);
                String str26 = data2.mId;
                CollectionMetadata collectionMetadata3 = restaurantEntity.getCollectionMetadata();
                Integer numValueOf3 = collectionMetadata3 != null ? Integer.valueOf(collectionMetadata3.getPosition()) : null;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar28 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata29 = restaurantEntity.getContextMetadata();
                if (contextMetadata29 != null && (requestId10 = contextMetadata29.getRequestId()) != null) {
                    str5 = requestId10;
                }
                String widgetId26 = restaurantEntity.getWidgetId();
                String strL = x0.l("PH", String.valueOf(h0.T(data2) || data2.pocketHeroMenuPopup != null), in.swiggy.android.tejas.commons.utils.a.a());
                FeaturedSection featuredSection2 = restaurantEntity.getData().featuredSectionInfo;
                String sectionTitle2 = featuredSection2 != null ? featuredSection2.getSectionTitle() : null;
                aVar28.getClass();
                HashMap mapL = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.l(str5, widgetId26, strL, sectionTitle2, data2);
                RequestContextMetadata contextMetadata30 = restaurantEntity.getContextMetadata();
                if (contextMetadata30 != null && (metaData = contextMetadata30.getMetaData()) != null) {
                    mapL.putAll(metaData);
                }
                RestaurantFooterInfoDto restaurantFooterInfoDto = data2.restaurantFooterInfoDto;
                String footerText2 = restaurantFooterInfoDto != null ? restaurantFooterInfoDto.getFooterText() : null;
                if (footerText2 != null && !StringsKt.T(footerText2)) {
                    RestaurantFooterInfoDto restaurantFooterInfoDto2 = data2.restaurantFooterInfoDto;
                    if (restaurantFooterInfoDto2 == null || (footerText = restaurantFooterInfoDto2.getFooterText()) == null) {
                        footerText = "";
                    }
                    mapL.put("personalized_badge", footerText);
                }
                return new AnalyticsData(this.b, str26, str25, strConcat, strConcat2, numValueOf3, null, mapL, 64, null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.e((r1 == null || (r1 = r1.getLink()) == null) ? null : java.lang.Boolean.valueOf(kotlin.text.x.x(r1, "swiggy://menu", false)), java.lang.Boolean.TRUE) != false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public in.swiggy.android.analytics.attribution.b b(int i2, ListingCardEntity listingCardEntity) {
        String requestId;
        String screenName;
        String type;
        listingCardEntity.getClass();
        if (listingCardEntity instanceof LabelEntity) {
            LabelEntity labelEntity = (LabelEntity) listingCardEntity;
            CTA cta = labelEntity.getData().getCta();
            if (cta == null || (type = cta.getType()) == null || !StringsKt.K(type, "menu", true)) {
                CTA cta2 = labelEntity.getData().getCta();
            }
            String widgetId = labelEntity.getWidgetId();
            RequestContextMetadata contextMetadata = labelEntity.getContextMetadata();
            if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
                requestId = "null";
            }
            in.swiggy.android.analytics.attribution.a aVar = new in.swiggy.android.analytics.attribution.a(null, null, 9999, null, null, null, null, null, null, widgetId, requestId, null, null, null, 14811);
            AnalyticsData analyticsData = labelEntity.getAnalyticsData();
            if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                screenName = this.b;
            }
            CTA cta3 = labelEntity.getData().getCta();
            return new in.swiggy.android.analytics.attribution.b(screenName, "restaurant", cta3 != null ? cta3.getLink() : null, (String) null, aVar, 32);
        }
        return null;
    }
}
