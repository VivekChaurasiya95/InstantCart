package in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.factory;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.RelevanceType;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneLogo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.listing.rig.model.ExploreEntity;
import in.swiggy.android.view.filtergroup.s;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.f2;
import in.swiggy.android.widget.compose.kit.i2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.m;
import in.swiggy.android.widget.compose.kit.p;
import in.swiggy.android.widget.compose.kit.w0;
import in.swiggy.android.widget.compose.kit.w1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.collections.x;
import kotlin.collections.z;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f68703a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f68704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f68705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f68706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f68707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b2 f68708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final IFeatureFlags f68709h;

    public d(g gVar, in.swiggy.android.analytics.interfaces.a aVar, String str, j jVar, i iVar, k kVar, b2 b2Var, IFeatureFlags iFeatureFlags) {
        aVar.getClass();
        str.getClass();
        jVar.getClass();
        iVar.getClass();
        kVar.getClass();
        b2Var.getClass();
        iFeatureFlags.getClass();
        this.f68703a = gVar;
        this.b = aVar;
        this.f68704c = str;
        this.f68705d = jVar;
        this.f68706e = iVar;
        this.f68707f = kVar;
        this.f68708g = b2Var;
        this.f68709h = iFeatureFlags;
    }

    public static HashMap c(GridSimilarRestaurantSection gridSimilarRestaurantSection, int i2, m mVar) {
        GridEntity gridEntity = mVar.b;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        String requestId = gridSimilarRestaurantSection.getRequestId();
        if (requestId == null) {
            RequestContextMetadata contextMetadata = gridEntity.getContextMetadata();
            requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        }
        String widgetId = gridSimilarRestaurantSection.getWidgetId();
        if (widgetId == null) {
            widgetId = gridEntity.getWidgetId();
        }
        Restaurant data = gridSimilarRestaurantSection.getInfo().get(i2).getData();
        data.getClass();
        String strL = x0.l("PH", String.valueOf(h0.T(data) || data.pocketHeroMenuPopup != null), in.swiggy.android.tejas.commons.utils.a.a());
        Restaurant data2 = gridSimilarRestaurantSection.getInfo().get(i2).getData();
        aVar.getClass();
        HashMap mapJ = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.j(requestId, widgetId, strL, data2);
        mapJ.putAll(mVar.f69927c);
        return mapJ;
    }

    @Override // in.swiggy.android.widget.compose.kit.p
    public final Set a() {
        return x.U(new kotlin.reflect.c[]{q.a(in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class), q.a(GridSimilarRestaurantSection.class)});
    }

    /* JADX WARN: Code duplicated, block: B:165:0x0317  */
    /* JADX WARN: Code duplicated, block: B:167:0x032f  */
    /* JADX WARN: Code duplicated, block: B:169:0x0335  */
    /* JADX WARN: Code duplicated, block: B:170:0x033a  */
    /* JADX WARN: Code duplicated, block: B:179:0x0354  */
    /* JADX WARN: Code duplicated, block: B:181:0x0358  */
    /* JADX WARN: Code duplicated, block: B:188:0x0378  */
    /* JADX WARN: Code duplicated, block: B:200:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:202:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:204:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:207:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:211:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:214:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:216:0x0400 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:217:0x0402  */
    /* JADX WARN: Code duplicated, block: B:218:0x040b  */
    /* JADX WARN: Code duplicated, block: B:221:0x041d  */
    /* JADX WARN: Code duplicated, block: B:224:0x042d  */
    /* JADX WARN: Code duplicated, block: B:225:0x0430  */
    /* JADX WARN: Code duplicated, block: B:228:0x043e  */
    /* JADX WARN: Code duplicated, block: B:229:0x0441  */
    /* JADX WARN: Code duplicated, block: B:231:0x0445  */
    /* JADX WARN: Code duplicated, block: B:233:0x044b  */
    /* JADX WARN: Code duplicated, block: B:234:0x0450  */
    /* JADX WARN: Code duplicated, block: B:238:0x045a  */
    /* JADX WARN: Code duplicated, block: B:240:0x0460  */
    /* JADX WARN: Code duplicated, block: B:241:0x0477  */
    /* JADX WARN: Code duplicated, block: B:248:0x0488 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:249:0x048a  */
    /* JADX WARN: Code duplicated, block: B:250:0x048f  */
    /* JADX WARN: Code duplicated, block: B:254:0x0499 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:255:0x049b  */
    /* JADX WARN: Code duplicated, block: B:256:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:258:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:259:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:261:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:262:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:264:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:265:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:269:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:271:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:272:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:274:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:277:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:278:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:280:0x0501  */
    /* JADX WARN: Code duplicated, block: B:282:0x0506  */
    /* JADX WARN: Code duplicated, block: B:283:0x050d  */
    /* JADX WARN: Code duplicated, block: B:285:0x0511  */
    /* JADX WARN: Code duplicated, block: B:287:0x051a  */
    /* JADX WARN: Code duplicated, block: B:289:0x0520  */
    /* JADX WARN: Code duplicated, block: B:292:0x052a  */
    /* JADX WARN: Code duplicated, block: B:295:0x0535  */
    /* JADX WARN: Code duplicated, block: B:297:0x0539  */
    /* JADX WARN: Code duplicated, block: B:299:0x0543  */
    /* JADX WARN: Code duplicated, block: B:301:0x0549  */
    /* JADX WARN: Code duplicated, block: B:306:0x0564  */
    /* JADX WARN: Code duplicated, block: B:307:0x056d  */
    /* JADX WARN: Code duplicated, block: B:311:0x0580  */
    /* JADX WARN: Code duplicated, block: B:339:0x03f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:341:0x03e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b9  */
    @Override // in.swiggy.android.widget.compose.kit.p
    public final List b(GridWidgetItem gridWidgetItem, GridLayout gridLayout, m mVar) {
        List info;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar;
        float f2;
        i2 i2Var;
        boolean z;
        SwiggyOneLogo logoCtx;
        ExploreEntity exploreEntityC;
        Iterable iterableC;
        Iterator it;
        GridEntity gridEntity;
        String screenName;
        Map mapC;
        String str;
        boolean zT;
        g gVar;
        String str2;
        GridWidgetItem widgetItem;
        in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar;
        GridWidgetItem widgetItem2;
        GridSimilarRestaurantSection gridSimilarRestaurantSection;
        WidgetType widgetType;
        String collectionId;
        String str3;
        String strB;
        Map map;
        String widgetId;
        String str4;
        in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar2;
        in.swiggy.android.widget.commons.relevance.b bVar3;
        boolean z2;
        String widgetId2;
        in.swiggy.android.widget.commons.relevance.b bVar4;
        Relevance relevance;
        Map map2;
        w1 w1Var;
        String theme;
        String link;
        AnalyticsData analyticsData;
        String screenName2;
        AnalyticsData analyticsData2;
        AnalyticsData analyticsDataCopy$default;
        in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar5;
        RestaurantEntity restaurantEntity;
        String requestId;
        String widgetId3;
        Restaurant data;
        boolean z3;
        String strL;
        String str5;
        String str6;
        String str7;
        String strA;
        RequestContextMetadata contextMetadata;
        String screenName3;
        String str8;
        String impressionObjectName;
        String str9;
        String clickObjectName;
        String context;
        GridWidgetItem gridWidgetItem2 = gridWidgetItem;
        Map map3 = mVar.f69927c;
        boolean z4 = mVar.f69931g;
        GridEntity gridEntity2 = mVar.b;
        w0 w0Var = mVar.f69930f;
        in.swiggy.android.widget.compose.kit.h hVar = mVar.f69926a;
        gridWidgetItem2.getClass();
        gridLayout.getClass();
        boolean z5 = gridWidgetItem2 instanceof in.swiggy.android.tejas.feature.home.grid.model.favourite.b;
        if (z5 && ((in.swiggy.android.tejas.feature.home.grid.model.favourite.b) gridWidgetItem2).getWidgetType() == WidgetType.WIDGET_TYPE_POPULAR_BRAND_BANNER_COLLECTION) {
            return null;
        }
        FavouriteItemStyle favouriteItemStyle = z5 ? ((in.swiggy.android.tejas.feature.home.grid.model.favourite.b) gridWidgetItem2).getFavouriteItemStyle() : gridWidgetItem2 instanceof GridSimilarRestaurantSection ? ((GridSimilarRestaurantSection) gridWidgetItem2).getFavouriteItemStyle() : null;
        if (favouriteItemStyle == null) {
            return null;
        }
        if (!favouriteItemStyle.getAdaptive() && !z4) {
            return null;
        }
        boolean z6 = false;
        if (favouriteItemStyle.getAdaptive() && !z4 && !com.facebook.appevents.j.O(this.f68709h.getValue("show_adaptive_tile"), false)) {
            return null;
        }
        if (z5) {
            info = ((in.swiggy.android.tejas.feature.home.grid.model.favourite.b) gridWidgetItem2).getInfo();
        } else {
            if (!(gridWidgetItem2 instanceof GridSimilarRestaurantSection)) {
                return null;
            }
            info = ((GridSimilarRestaurantSection) gridWidgetItem2).getInfo();
        }
        in.swiggy.android.widget.griddishfirst.view.di.a aVarN0 = in.swiggy.android.orderdetails.utils.b.n0(favouriteItemStyle.getWidth());
        in.swiggy.android.widget.griddishfirst.view.di.a aVarN1 = in.swiggy.android.orderdetails.utils.b.n0(favouriteItemStyle.getHeight());
        if ((aVarN1 instanceof f2) && (aVarN0 instanceof f2)) {
            float f3 = ((f2) aVarN0).b;
            if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                i2Var = new i2(((f2) aVarN1).b / f3);
            } else {
                if (aVarN1 instanceof k2) {
                    f2 = ((k2) aVarN0).b;
                    if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        i2Var = new i2(((k2) aVarN1).b / f2);
                    }
                }
                aVar = aVarN1;
            }
            aVar = i2Var;
        } else {
            if ((aVarN1 instanceof k2) && (aVarN0 instanceof k2)) {
                f2 = ((k2) aVarN0).b;
                if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    i2Var = new i2(((k2) aVarN1).b / f2);
                    aVar = i2Var;
                }
            }
            aVar = aVarN1;
        }
        List list = info;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                SwiggyOneInfo swiggyOneInfo = ((RestaurantEntity) it2.next()).getData().swiggyOneInfo;
                String logo = (swiggyOneInfo == null || (logoCtx = swiggyOneInfo.getLogoCtx()) == null) ? null : logoCtx.getLogo();
                if (logo != null && logo.length() != 0) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        Iterator it3 = list.iterator();
        int i2 = 0;
        while (it3.hasNext()) {
            Object next = it3.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            RestaurantEntity restaurantEntity2 = (RestaurantEntity) next;
            boolean z7 = gridWidgetItem2 instanceof GridSimilarRestaurantSection;
            if (z7) {
                GridSimilarRestaurantSection gridSimilarRestaurantSection2 = (GridSimilarRestaurantSection) gridWidgetItem2;
                AnalyticsData analyticsData3 = restaurantEntity2.getAnalyticsData();
                StringBuilder sb = new StringBuilder();
                String anchorRestId = gridSimilarRestaurantSection2.getAnchorRestId();
                it = it3;
                gridEntity = gridEntity2;
                sb.append("arid=".concat(anchorRestId == null ? "" : anchorRestId));
                if (!StringsKt.T(gridSimilarRestaurantSection2.getTheme())) {
                    sb.append("~t=" + gridSimilarRestaurantSection2.getTheme());
                }
                if (!StringsKt.T(gridSimilarRestaurantSection2.getCollectionId())) {
                    sb.append("~collid=" + gridSimilarRestaurantSection2.getCollectionId());
                }
                String string = sb.toString();
                if (analyticsData3 == null || (screenName3 = analyticsData3.getScreenName()) == null) {
                    screenName3 = hVar.f69878c;
                }
                String str10 = screenName3;
                String str11 = restaurantEntity2.getData().mId;
                if (analyticsData3 == null || (context = analyticsData3.getContext()) == null) {
                    String str12 = restaurantEntity2.getData().adTrackingID;
                    if (str12 == null || str12.length() == 0) {
                        str12 = null;
                    }
                    String string2 = str12 != null ? JSONObjectInstrumentation.toString(new JSONObject(androidx.compose.ui.unit.a.q("adTrackingId", w.m(str12, "~", string)))) : null;
                    str8 = string2 == null ? string : string2;
                } else {
                    str11 = str11;
                    str8 = context;
                }
                if (analyticsData3 == null || (impressionObjectName = analyticsData3.getImpressionObjectName()) == null) {
                    String str13 = restaurantEntity2.getData().adTrackingID;
                    str13.getClass();
                    impressionObjectName = (StringsKt.T(str13) || StringsKt.K("impression-similar-restaurant-item", "-ad", false)) ? "impression-similar-restaurant-item" : "impression-similar-restaurant-item-ad";
                }
                String str14 = impressionObjectName;
                if (analyticsData3 == null || (clickObjectName = analyticsData3.getClickObjectName()) == null) {
                    String str15 = restaurantEntity2.getData().adTrackingID;
                    str15.getClass();
                    str9 = (StringsKt.T(str15) || StringsKt.K("click-similar-restaurant-item", "-ad", false)) ? "click-similar-restaurant-item" : "click-similar-restaurant-item-ad";
                } else {
                    str9 = clickObjectName;
                }
                restaurantEntity2.setAnalyticsData(new AnalyticsData(str10, str11, str8, str14, str9, Integer.valueOf(i2), "similar_rest_widget", c(gridSimilarRestaurantSection2, i2, mVar)));
            } else {
                it = it3;
                gridEntity = gridEntity2;
                z5 = z5;
                if (z5 && w0Var != null) {
                    in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar6 = (in.swiggy.android.tejas.feature.home.grid.model.favourite.b) gridWidgetItem;
                    String widgetId4 = w0Var.f69980a;
                    if (widgetId4 == null) {
                        widgetId4 = gridEntity.getWidgetId();
                    }
                    String str16 = w0Var.b;
                    if (str16 == null) {
                        str16 = "";
                    }
                    String str17 = restaurantEntity2.getData().adTrackingID;
                    if (str17 == null) {
                        str17 = "";
                    }
                    String strC = kotlin.jvm.internal.m.r().c(p0.g(new Pair("property_type", w.m(widgetId4, "-->", str16)), new Pair("collection_id", bVar6.getCollectionId())));
                    strC.getClass();
                    String strZ = in.swiggy.android.feature.fingerprint.e.z(str17, strC);
                    AnalyticsData analyticsData4 = restaurantEntity2.getAnalyticsData();
                    if (analyticsData4 == null || (screenName = analyticsData4.getScreenName()) == null) {
                        screenName = hVar.f69878c;
                    }
                    String str18 = screenName;
                    String str19 = restaurantEntity2.getData().mId;
                    String strY = in.swiggy.android.feature.fingerprint.e.y(str17, "impression-stacked-widgets-item");
                    String strY2 = in.swiggy.android.feature.fingerprint.e.y(str17, "click-stacked-widgets-item");
                    AnalyticsData analyticsData5 = restaurantEntity2.getAnalyticsData();
                    Integer position = analyticsData5 != null ? analyticsData5.getPosition() : null;
                    AnalyticsData analyticsData6 = restaurantEntity2.getAnalyticsData();
                    restaurantEntity2.setAnalyticsData(new AnalyticsData(str18, str19, strZ, strY, strY2, position, null, analyticsData6 != null ? analyticsData6.getExtraData() : null, 64, null));
                }
                WidgetTheme widgetTheme = gridLayout.getWidgetTheme();
                if (z5) {
                    bVar5 = (in.swiggy.android.tejas.feature.home.grid.model.favourite.b) gridWidgetItem;
                    restaurantEntity = (RestaurantEntity) bVar5.getInfo().get(i2);
                    requestId = (String) map3.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
                    if (requestId == null) {
                        contextMetadata = gridEntity.getContextMetadata();
                        if (contextMetadata != null) {
                            requestId = contextMetadata.getRequestId();
                        } else {
                            requestId = null;
                        }
                    }
                    widgetId3 = gridEntity.getWidgetId();
                    Set set = e.f68710a;
                    if (widgetId3 != null || StringsKt.T(widgetId3) || widgetId3.equals("null")) {
                        widgetId3 = null;
                    }
                    if (widgetId3 == null) {
                        widgetId3 = (String) map3.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID);
                    }
                    data = restaurantEntity.getData();
                    data.getClass();
                    in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                    if (h0.T(data) && data.pocketHeroMenuPopup == null) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    strL = x0.l("PH", String.valueOf(z3), dVarA);
                    if (bVar5.getWidgetType() == WidgetType.WIDGET_TYPE_NEW_RX_DISCOVERY || (strA = bVar5.a()) == null || StringsKt.T(strA)) {
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        Restaurant data2 = restaurantEntity.getData();
                        aVar2.getClass();
                        mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.j(requestId, widgetId3, strL, data2);
                    } else {
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        String strA2 = bVar5.a();
                        if (strA2 == null) {
                            strA2 = "";
                        }
                        aVar3.getClass();
                        mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.k(requestId, widgetId3, strA2, strL);
                    }
                    if (w0Var != null) {
                        str5 = w0Var.b;
                        if (str5 == null) {
                            str5 = "";
                        }
                        mapC.put("tabId", str5);
                        str6 = w0Var.f69981c;
                        if (str6 == null) {
                            str6 = "";
                        }
                        mapC.put("tabName", str6);
                        mapC.put("collid", bVar5.getCollectionId());
                        for (String str20 : e.f68710a) {
                            str7 = (String) map3.get(str20);
                            if (str7 != null) {
                                mapC.put(str20, str7);
                            }
                        }
                    } else {
                        mapC.putAll(map3);
                    }
                } else if (z7) {
                    mapC = c((GridSimilarRestaurantSection) gridWidgetItem, i2, mVar);
                } else {
                    mapC = p0.c();
                }
                Map map4 = mapC;
                restaurantEntity2.getClass();
                str = hVar.f69878c;
                zT = StringsKt.T(str);
                gVar = this.f68703a;
                if (zT) {
                    str = gVar.f68712a;
                }
                str2 = str;
                widgetItem = gridEntity.getData().getWidgetItem();
                if (widgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.favourite.b) {
                    bVar = (in.swiggy.android.tejas.feature.home.grid.model.favourite.b) widgetItem;
                } else {
                    bVar = null;
                }
                widgetItem2 = gridEntity.getData().getWidgetItem();
                if (widgetItem2 instanceof GridSimilarRestaurantSection) {
                    gridSimilarRestaurantSection = (GridSimilarRestaurantSection) widgetItem2;
                } else {
                    gridSimilarRestaurantSection = null;
                }
                if (gridSimilarRestaurantSection != null) {
                    analyticsData = restaurantEntity2.getAnalyticsData();
                    if (analyticsData != null) {
                        screenName2 = analyticsData.getScreenName();
                    } else {
                        screenName2 = null;
                    }
                    if (screenName2 != null || StringsKt.T(screenName2)) {
                        analyticsData2 = restaurantEntity2.getAnalyticsData();
                        if (analyticsData2 != null) {
                            analyticsDataCopy$default = AnalyticsData.copy$default(analyticsData2, str2, null, null, null, null, null, null, null, 254, null);
                        } else {
                            analyticsDataCopy$default = null;
                        }
                        restaurantEntity2.setAnalyticsData(analyticsDataCopy$default);
                    }
                }
                if (bVar == null && (widgetType = bVar.getWidgetType()) != null) {
                    widgetType = widgetType;
                } else if (gridSimilarRestaurantSection != null) {
                    WidgetType widgetType2 = gridSimilarRestaurantSection.getWidgetType();
                    widgetType = widgetType2;
                } else {
                    widgetType = null;
                }
                if (bVar != null || (collectionId = bVar.getCollectionId()) == null) {
                    if (gridSimilarRestaurantSection != null) {
                        collectionId = gridSimilarRestaurantSection.getCollectionId();
                    } else {
                        collectionId = null;
                    }
                }
                if (collectionId == null) {
                    str3 = "";
                } else {
                    str3 = collectionId;
                }
                if (bVar != null) {
                    strB = bVar.b();
                } else {
                    strB = null;
                }
                if (w0Var != null) {
                    map = map3;
                } else {
                    map = null;
                }
                if (w0Var != null || (widgetId = w0Var.f69980a) == null) {
                    widgetId = gridEntity.getWidgetId();
                }
                if (w0Var != null) {
                    str4 = w0Var.b;
                } else {
                    str4 = null;
                }
                if (str4 == null) {
                    str4 = "";
                }
                String strM = w.m(widgetId, "-->", str4);
                in.swiggy.android.widget.restaurant.commons.services.i iVar = gVar.f68713c;
                k kVar = gVar.f68714d;
                in.swiggy.android.repositories.interfaces.a aVar4 = gVar.f68715e;
                in.swiggy.android.analytics.interfaces.a aVar5 = gVar.f68717g;
                bVar2 = bVar;
                b2 b2Var = gVar.f68716f;
                io.reactivex.internal.disposables.a aVar6 = gVar.f68718h;
                in.swiggy.android.apputils.configurablerating.b bVar7 = gVar.f68719i;
                in.swiggy.android.commons.utils.a aVar7 = gVar.f68720j;
                i iVar2 = gVar.f68721k;
                j jVar = gVar.f68722l;
                bVar3 = gVar.f68723m;
                if (gridSimilarRestaurantSection != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (gridSimilarRestaurantSection != null) {
                    gridSimilarRestaurantSection.getAnchorTheme();
                }
                if (gridSimilarRestaurantSection != null) {
                    widgetId2 = gridSimilarRestaurantSection.getWidgetId();
                } else {
                    widgetId2 = null;
                }
                if (gridSimilarRestaurantSection != null) {
                    bVar4 = bVar3;
                    boolean z8 = gridSimilarRestaurantSection.getIsCached();
                    relevance = gridEntity.getRelevance();
                    if (relevance != null) {
                        map2 = map3;
                        if (relevance.getType() != RelevanceType.HYBRID_RESTAURANTS_WIDGET) {
                            relevance = null;
                        }
                        if (relevance != null) {
                            String str21 = hVar.f69883h;
                            CTA cta = restaurantEntity2.getCta();
                            String str22 = (cta != null || (link = cta.getLink()) == null) ? restaurantEntity2.getData().mId : link;
                            str22.getClass();
                            String sectionId = relevance.getSectionId();
                            if (bVar2 != null) {
                                theme = bVar2.getTheme();
                            } else {
                                theme = null;
                            }
                            w1Var = new w1(str21, str22, sectionId, theme);
                        }
                        arrayList.add(new c(restaurantEntity2, aVarN0, aVar, str2, widgetType, str3, strB, map4, z, widgetTheme, new s(gVar, 4), i2, bVar7, kVar, aVar7, aVar4, aVar6, aVar5, iVar, b2Var, iVar2, jVar, bVar4, z2, widgetId2, z8, w1Var, map, strM));
                        gridWidgetItem2 = gridWidgetItem;
                        i2 = i3;
                        it3 = it;
                        gridEntity2 = gridEntity;
                        z5 = z5;
                        map3 = map2;
                        w0Var = w0Var;
                        z6 = false;
                    } else {
                        map2 = map3;
                    }
                    iVar = iVar;
                    w1Var = null;
                    arrayList.add(new c(restaurantEntity2, aVarN0, aVar, str2, widgetType, str3, strB, map4, z, widgetTheme, new s(gVar, 4), i2, bVar7, kVar, aVar7, aVar4, aVar6, aVar5, iVar, b2Var, iVar2, jVar, bVar4, z2, widgetId2, z8, w1Var, map, strM));
                    gridWidgetItem2 = gridWidgetItem;
                    i2 = i3;
                    it3 = it;
                    gridEntity2 = gridEntity;
                    z5 = z5;
                    map3 = map2;
                    w0Var = w0Var;
                    z6 = false;
                } else {
                    bVar4 = bVar3;
                }
                relevance = gridEntity.getRelevance();
                if (relevance != null) {
                    map2 = map3;
                    if (relevance.getType() != RelevanceType.HYBRID_RESTAURANTS_WIDGET) {
                        relevance = null;
                    }
                    if (relevance != null) {
                        String str23 = hVar.f69883h;
                        CTA cta2 = restaurantEntity2.getCta();
                        if (cta2 != null) {
                        }
                        str22.getClass();
                        String sectionId2 = relevance.getSectionId();
                        if (bVar2 != null) {
                            theme = bVar2.getTheme();
                        } else {
                            theme = null;
                        }
                        w1Var = new w1(str23, str22, sectionId2, theme);
                    }
                    arrayList.add(new c(restaurantEntity2, aVarN0, aVar, str2, widgetType, str3, strB, map4, z, widgetTheme, new s(gVar, 4), i2, bVar7, kVar, aVar7, aVar4, aVar6, aVar5, iVar, b2Var, iVar2, jVar, bVar4, z2, widgetId2, z8, w1Var, map, strM));
                    gridWidgetItem2 = gridWidgetItem;
                    i2 = i3;
                    it3 = it;
                    gridEntity2 = gridEntity;
                    z5 = z5;
                    map3 = map2;
                    w0Var = w0Var;
                    z6 = false;
                } else {
                    map2 = map3;
                }
                iVar = iVar;
                w1Var = null;
                arrayList.add(new c(restaurantEntity2, aVarN0, aVar, str2, widgetType, str3, strB, map4, z, widgetTheme, new s(gVar, 4), i2, bVar7, kVar, aVar7, aVar4, aVar6, aVar5, iVar, b2Var, iVar2, jVar, bVar4, z2, widgetId2, z8, w1Var, map, strM));
                gridWidgetItem2 = gridWidgetItem;
                i2 = i3;
                it3 = it;
                gridEntity2 = gridEntity;
                z5 = z5;
                map3 = map2;
                w0Var = w0Var;
                z6 = false;
            }
            WidgetTheme widgetTheme2 = gridLayout.getWidgetTheme();
            if (z5) {
                bVar5 = (in.swiggy.android.tejas.feature.home.grid.model.favourite.b) gridWidgetItem;
                restaurantEntity = (RestaurantEntity) bVar5.getInfo().get(i2);
                requestId = (String) map3.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
                if (requestId == null) {
                    contextMetadata = gridEntity.getContextMetadata();
                    if (contextMetadata != null) {
                        requestId = contextMetadata.getRequestId();
                    } else {
                        requestId = null;
                    }
                }
                widgetId3 = gridEntity.getWidgetId();
                Set set2 = e.f68710a;
                if (widgetId3 != null) {
                    widgetId3 = null;
                } else {
                    widgetId3 = null;
                }
                if (widgetId3 == null) {
                    widgetId3 = (String) map3.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID);
                }
                data = restaurantEntity.getData();
                data.getClass();
                in.swiggy.android.commons.utils.gson.d dVarA2 = in.swiggy.android.tejas.commons.utils.a.a();
                if (h0.T(data)) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                strL = x0.l("PH", String.valueOf(z3), dVarA2);
                if (bVar5.getWidgetType() == WidgetType.WIDGET_TYPE_NEW_RX_DISCOVERY) {
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar8 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    Restaurant data3 = restaurantEntity.getData();
                    aVar8.getClass();
                    mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.j(requestId, widgetId3, strL, data3);
                } else {
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar9 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    Restaurant data4 = restaurantEntity.getData();
                    aVar9.getClass();
                    mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.j(requestId, widgetId3, strL, data4);
                }
                if (w0Var != null) {
                    str5 = w0Var.b;
                    if (str5 == null) {
                        str5 = "";
                    }
                    mapC.put("tabId", str5);
                    str6 = w0Var.f69981c;
                    if (str6 == null) {
                        str6 = "";
                    }
                    mapC.put("tabName", str6);
                    mapC.put("collid", bVar5.getCollectionId());
                    while (r4.hasNext()) {
                        str7 = (String) map3.get(str20);
                        if (str7 != null) {
                            mapC.put(str20, str7);
                        }
                    }
                } else {
                    mapC.putAll(map3);
                }
            } else if (z7) {
                mapC = c((GridSimilarRestaurantSection) gridWidgetItem, i2, mVar);
            } else {
                mapC = p0.c();
            }
            Map map5 = mapC;
            restaurantEntity2.getClass();
            str = hVar.f69878c;
            zT = StringsKt.T(str);
            gVar = this.f68703a;
            if (zT) {
                str = gVar.f68712a;
            }
            str2 = str;
            widgetItem = gridEntity.getData().getWidgetItem();
            if (widgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.favourite.b) {
                bVar = (in.swiggy.android.tejas.feature.home.grid.model.favourite.b) widgetItem;
            } else {
                bVar = null;
            }
            widgetItem2 = gridEntity.getData().getWidgetItem();
            if (widgetItem2 instanceof GridSimilarRestaurantSection) {
                gridSimilarRestaurantSection = (GridSimilarRestaurantSection) widgetItem2;
            } else {
                gridSimilarRestaurantSection = null;
            }
            if (gridSimilarRestaurantSection != null) {
                analyticsData = restaurantEntity2.getAnalyticsData();
                if (analyticsData != null) {
                    screenName2 = analyticsData.getScreenName();
                } else {
                    screenName2 = null;
                }
                if (screenName2 != null) {
                    analyticsData2 = restaurantEntity2.getAnalyticsData();
                    if (analyticsData2 != null) {
                        analyticsDataCopy$default = AnalyticsData.copy$default(analyticsData2, str2, null, null, null, null, null, null, null, 254, null);
                    } else {
                        analyticsDataCopy$default = null;
                    }
                    restaurantEntity2.setAnalyticsData(analyticsDataCopy$default);
                } else {
                    analyticsData2 = restaurantEntity2.getAnalyticsData();
                    if (analyticsData2 != null) {
                        analyticsDataCopy$default = AnalyticsData.copy$default(analyticsData2, str2, null, null, null, null, null, null, null, 254, null);
                    } else {
                        analyticsDataCopy$default = null;
                    }
                    restaurantEntity2.setAnalyticsData(analyticsDataCopy$default);
                }
            }
            if (bVar == null) {
                if (gridSimilarRestaurantSection != null) {
                    WidgetType widgetType3 = gridSimilarRestaurantSection.getWidgetType();
                    widgetType = widgetType3;
                } else {
                    widgetType = null;
                }
            } else if (gridSimilarRestaurantSection != null) {
                WidgetType widgetType4 = gridSimilarRestaurantSection.getWidgetType();
                widgetType = widgetType4;
            } else {
                widgetType = null;
            }
            if (bVar != null) {
                if (gridSimilarRestaurantSection != null) {
                    collectionId = gridSimilarRestaurantSection.getCollectionId();
                } else {
                    collectionId = null;
                }
            } else if (gridSimilarRestaurantSection != null) {
                collectionId = gridSimilarRestaurantSection.getCollectionId();
            } else {
                collectionId = null;
            }
            if (collectionId == null) {
                str3 = "";
            } else {
                str3 = collectionId;
            }
            if (bVar != null) {
                strB = bVar.b();
            } else {
                strB = null;
            }
            if (w0Var != null) {
                map = map3;
            } else {
                map = null;
            }
            if (w0Var != null) {
                widgetId = gridEntity.getWidgetId();
            } else {
                widgetId = gridEntity.getWidgetId();
            }
            if (w0Var != null) {
                str4 = w0Var.b;
            } else {
                str4 = null;
            }
            if (str4 == null) {
                str4 = "";
            }
            String strM2 = w.m(widgetId, "-->", str4);
            in.swiggy.android.widget.restaurant.commons.services.i iVar3 = gVar.f68713c;
            k kVar2 = gVar.f68714d;
            in.swiggy.android.repositories.interfaces.a aVar10 = gVar.f68715e;
            in.swiggy.android.analytics.interfaces.a aVar11 = gVar.f68717g;
            bVar2 = bVar;
            b2 b2Var2 = gVar.f68716f;
            io.reactivex.internal.disposables.a aVar12 = gVar.f68718h;
            in.swiggy.android.apputils.configurablerating.b bVar8 = gVar.f68719i;
            in.swiggy.android.commons.utils.a aVar13 = gVar.f68720j;
            i iVar4 = gVar.f68721k;
            j jVar2 = gVar.f68722l;
            bVar3 = gVar.f68723m;
            if (gridSimilarRestaurantSection != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (gridSimilarRestaurantSection != null) {
                gridSimilarRestaurantSection.getAnchorTheme();
            }
            if (gridSimilarRestaurantSection != null) {
                widgetId2 = gridSimilarRestaurantSection.getWidgetId();
            } else {
                widgetId2 = null;
            }
            if (gridSimilarRestaurantSection != null) {
                bVar4 = bVar3;
                if (gridSimilarRestaurantSection.getIsCached()) {
                }
                relevance = gridEntity.getRelevance();
                if (relevance != null) {
                    map2 = map3;
                    if (relevance.getType() != RelevanceType.HYBRID_RESTAURANTS_WIDGET) {
                        relevance = null;
                    }
                    if (relevance != null) {
                        String str24 = hVar.f69883h;
                        CTA cta3 = restaurantEntity2.getCta();
                        if (cta3 != null) {
                        }
                        str22.getClass();
                        String sectionId3 = relevance.getSectionId();
                        if (bVar2 != null) {
                            theme = bVar2.getTheme();
                        } else {
                            theme = null;
                        }
                        w1Var = new w1(str24, str22, sectionId3, theme);
                    }
                    arrayList.add(new c(restaurantEntity2, aVarN0, aVar, str2, widgetType, str3, strB, map5, z, widgetTheme2, new s(gVar, 4), i2, bVar8, kVar2, aVar13, aVar10, aVar12, aVar11, iVar3, b2Var2, iVar4, jVar2, bVar4, z2, widgetId2, z8, w1Var, map, strM2));
                    gridWidgetItem2 = gridWidgetItem;
                    i2 = i3;
                    it3 = it;
                    gridEntity2 = gridEntity;
                    z5 = z5;
                    map3 = map2;
                    w0Var = w0Var;
                    z6 = false;
                } else {
                    map2 = map3;
                }
                iVar3 = iVar3;
                w1Var = null;
                arrayList.add(new c(restaurantEntity2, aVarN0, aVar, str2, widgetType, str3, strB, map5, z, widgetTheme2, new s(gVar, 4), i2, bVar8, kVar2, aVar13, aVar10, aVar12, aVar11, iVar3, b2Var2, iVar4, jVar2, bVar4, z2, widgetId2, z8, w1Var, map, strM2));
                gridWidgetItem2 = gridWidgetItem;
                i2 = i3;
                it3 = it;
                gridEntity2 = gridEntity;
                z5 = z5;
                map3 = map2;
                w0Var = w0Var;
                z6 = false;
            } else {
                bVar4 = bVar3;
            }
            relevance = gridEntity.getRelevance();
            if (relevance != null) {
                map2 = map3;
                if (relevance.getType() != RelevanceType.HYBRID_RESTAURANTS_WIDGET) {
                    relevance = null;
                }
                if (relevance != null) {
                    String str25 = hVar.f69883h;
                    CTA cta4 = restaurantEntity2.getCta();
                    if (cta4 != null) {
                    }
                    str22.getClass();
                    String sectionId4 = relevance.getSectionId();
                    if (bVar2 != null) {
                        theme = bVar2.getTheme();
                    } else {
                        theme = null;
                    }
                    w1Var = new w1(str25, str22, sectionId4, theme);
                }
                arrayList.add(new c(restaurantEntity2, aVarN0, aVar, str2, widgetType, str3, strB, map5, z, widgetTheme2, new s(gVar, 4), i2, bVar8, kVar2, aVar13, aVar10, aVar12, aVar11, iVar3, b2Var2, iVar4, jVar2, bVar4, z2, widgetId2, z8, w1Var, map, strM2));
                gridWidgetItem2 = gridWidgetItem;
                i2 = i3;
                it3 = it;
                gridEntity2 = gridEntity;
                z5 = z5;
                map3 = map2;
                w0Var = w0Var;
                z6 = false;
            } else {
                map2 = map3;
            }
            iVar3 = iVar3;
            w1Var = null;
            arrayList.add(new c(restaurantEntity2, aVarN0, aVar, str2, widgetType, str3, strB, map5, z, widgetTheme2, new s(gVar, 4), i2, bVar8, kVar2, aVar13, aVar10, aVar12, aVar11, iVar3, b2Var2, iVar4, jVar2, bVar4, z2, widgetId2, z8, w1Var, map, strM2));
            gridWidgetItem2 = gridWidgetItem;
            i2 = i3;
            it3 = it;
            gridEntity2 = gridEntity;
            z5 = z5;
            map3 = map2;
            w0Var = w0Var;
            z6 = false;
        }
        w0 w0Var2 = w0Var;
        in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar9 = z5 ? (in.swiggy.android.tejas.feature.home.grid.model.favourite.b) gridWidgetItem : null;
        if (bVar9 == null || (exploreEntityC = bVar9.c()) == null) {
            iterableC = EmptyList.f87280a;
        } else {
            int size = bVar9.getInfo().size();
            boolean z9 = w0Var2 != null;
            Map map6 = mVar.f69927c;
            String str26 = this.f68704c;
            if (StringsKt.T(str26)) {
                str26 = hVar.f69878c;
            }
            iterableC = z.c(new h(exploreEntityC, bVar9, size, z9, map6, str26, this.b, this.f68708g, this.f68705d, this.f68706e, this.f68707f, hVar.f69882g, hVar.f69881f));
        }
        return CollectionsKt.j0(iterableC, arrayList);
    }
}
