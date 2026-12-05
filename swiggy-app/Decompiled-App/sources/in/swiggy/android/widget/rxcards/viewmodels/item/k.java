package in.swiggy.android.widget.rxcards.viewmodels.item;

import android.text.Layout;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.CollectionMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneLogo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.LayoutAlignment;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import org.json.JSONException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class k extends in.swiggy.android.widget.rxcards.viewmodels.q {
    public final boolean A;
    public final String B;
    public final Restaurant C;
    public final boolean D;
    public final boolean E;
    public final boolean F;
    public final in.swiggy.android.widget.commons.offers.b G;
    public final v H;
    public final int I;
    public final int J;
    public final String K;
    public final String L;
    public final Integer M;
    public final String N;
    public final boolean O;
    public final boolean P;
    public final int Q;
    public final int R;
    public final int S;
    public final int T;
    public final Lazy U;
    public final int V;
    public final int W;
    public final w X;
    public final w Y;
    public final i Z;
    public final String c0;
    public String p0;
    public final RestaurantEntity x;
    public final String y;
    public final in.swiggy.android.mvvm.services.k z;

    /* JADX WARN: Code duplicated, block: B:263:0x046a  */
    /* JADX WARN: Code duplicated, block: B:265:0x046e  */
    /* JADX WARN: Code duplicated, block: B:268:0x0476  */
    /* JADX WARN: Code duplicated, block: B:270:0x047c  */
    /* JADX WARN: Code duplicated, block: B:273:0x0484  */
    /* JADX WARN: Code duplicated, block: B:275:0x048c  */
    /* JADX WARN: Code duplicated, block: B:277:0x0491  */
    /* JADX WARN: Code duplicated, block: B:279:0x0497  */
    /* JADX WARN: Code duplicated, block: B:282:0x049e  */
    /* JADX WARN: Code duplicated, block: B:284:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:287:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:289:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:291:0x04ba  */
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r1v39, types: [in.swiggy.android.widget.rxcards.viewmodels.item.i] */
    public k(RestaurantEntity restaurantEntity, Integer num, Integer num2, LayoutAlignment layoutAlignment, WidgetType widgetType, String str, int i2, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, String str2, kotlin.jvm.functions.c cVar2, String str3, boolean z, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, String str4, String str5, int i3) throws JSONException {
        String impressionObjectName;
        String clickObjectName;
        String strK;
        String strM;
        Map<String, String> mapJ;
        int i4;
        String str6;
        int iN;
        int iN2;
        w wVar;
        String str7;
        String str8;
        Pair pair;
        String strO;
        String strO2;
        int iN3;
        SwiggyOneLogo swiggyOneLogoD;
        String logo;
        String screenName;
        String str9 = (i3 & 4096) != 0 ? null : str3;
        boolean z2 = (i3 & 8192) != 0 ? false : z;
        String str10 = (i3 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : str5;
        restaurantEntity.getClass();
        str.getClass();
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        str2.getClass();
        AnalyticsData analyticsData = restaurantEntity.getAnalyticsData();
        if (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
            String str11 = restaurantEntity.getData().adTrackingID;
            str11.getClass();
            int i5 = widgetType == null ? -1 : l.f77969a[widgetType.ordinal()];
            if (i5 == 1 || i5 == 2) {
                impressionObjectName = "impression-brand-carousel-item";
            } else if (i5 != 3) {
                impressionObjectName = "impression-favorite-restaurant-item";
            } else if (StringsKt.K(str2, "collection", false)) {
                impressionObjectName = !StringsKt.T(str11) ? "impression-restaurant" : "";
            } else {
                impressionObjectName = "impression-delivering-now";
            }
        }
        AnalyticsData analyticsData2 = restaurantEntity.getAnalyticsData();
        if (analyticsData2 == null || (clickObjectName = analyticsData2.getClickObjectName()) == null) {
            int i6 = widgetType == null ? -1 : l.f77969a[widgetType.ordinal()];
            if (i6 == 1 || i6 == 2) {
                clickObjectName = "click-brand-carousel-item";
            } else if (i6 != 3) {
                clickObjectName = "click-favorite-restaurant-item";
            } else {
                clickObjectName = StringsKt.K(str2, "collection", false) ? "click-restaurant" : "click-delivering-now";
            }
        }
        String str12 = restaurantEntity.getData().mId;
        str12.getClass();
        AnalyticsData analyticsData3 = restaurantEntity.getAnalyticsData();
        if (analyticsData3 == null || (strM = analyticsData3.getContext()) == null) {
            int i7 = widgetType == null ? -1 : l.f77969a[widgetType.ordinal()];
            if (i7 == 1 || i7 == 2) {
                strK = defpackage.w.k("restaurant~", restaurantEntity.getData().mId);
            } else if (i7 != 3) {
                CollectionMetadata collectionMetadata = restaurantEntity.getCollectionMetadata();
                String theme = collectionMetadata != null ? collectionMetadata.getTheme() : null;
                String strD = (theme == null || StringsKt.T(theme)) ? "" : defpackage.w.D("t=", theme, "~");
                strM = StringsKt.T(str) ? strD : defpackage.w.m(strD, "collid=", str);
            } else if (StringsKt.K(str2, "collection", false)) {
                strK = defpackage.w.m(str9, "~", str);
            } else {
                CollectionMetadata collectionMetadata2 = restaurantEntity.getCollectionMetadata();
                String theme2 = collectionMetadata2 != null ? collectionMetadata2.getTheme() : null;
                strK = (theme2 == null || StringsKt.T(theme2)) ? "" : defpackage.w.D("t=", theme2, "~");
                if (!StringsKt.T(str)) {
                    strK = defpackage.w.m(strK, "collid=", str);
                }
            }
            strM = strK;
        }
        String str13 = strM;
        String str14 = restaurantEntity.getData().adTrackingID;
        String str15 = (str14 == null || str14.length() == 0) ? "" : restaurantEntity.getData().adTrackingID;
        str15.getClass();
        AnalyticsData analyticsData4 = restaurantEntity.getAnalyticsData();
        if (analyticsData4 == null || (mapJ = analyticsData4.getExtraData()) == null) {
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata = restaurantEntity.getContextMetadata();
            String requestId = (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) ? str4 : requestId;
            Restaurant data = restaurantEntity.getData();
            data.getClass();
            String strL = x0.l("PH", String.valueOf(h0.T(data) || data.pocketHeroMenuPopup != null), in.swiggy.android.tejas.commons.utils.a.a());
            Restaurant data2 = restaurantEntity.getData();
            aVar2.getClass();
            mapJ = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.j(requestId, str10, strL, data2);
        }
        in.swiggy.android.feature.egregiouscart.d.k0(new LinkedHashMap(mapJ), restaurantEntity.getData().priceComparisonComms);
        boolean z3 = z2;
        super(restaurantEntity, cVar, kVar, aVar, i2, impressionObjectName, clickObjectName, str12, str13, str15, cVar2, bVar, mapJ);
        this.x = restaurantEntity;
        this.y = str;
        this.z = kVar;
        this.A = z3;
        AnalyticsData analyticsData5 = restaurantEntity.getAnalyticsData();
        this.B = (analyticsData5 == null || (screenName = analyticsData5.getScreenName()) == null) ? str2 : screenName;
        Restaurant data3 = restaurantEntity.getData();
        this.C = data3;
        SwiggyOneInfo swiggyOneInfo = data3.swiggyOneInfo;
        this.D = ((swiggyOneInfo == null || (swiggyOneLogoD = swiggyOneInfo.getLogoCtx()) == null || (logo = swiggyOneLogoD.getLogo()) == null) ? "" : logo).length() > 0 && z3;
        boolean z4 = widgetType == WidgetType.WIDGET_TYPE_RYL || widgetType == WidgetType.WIDGET_TYPE_BYO || widgetType == WidgetType.WIDGET_TYPE_NEW_RX_DISCOVERY;
        this.E = z4;
        boolean z5 = (widgetType == null ? WidgetType.WIDGET_TYPE_FAVOURITES : widgetType) == WidgetType.WIDGET_TYPE_FAVOURITES || widgetType == WidgetType.WIDGET_TYPE_BYO_FAVOURITES;
        this.F = z5;
        in.swiggy.android.widget.commons.offers.b bVar2 = new in.swiggy.android.widget.commons.offers.b(data3, kVar, false, in.swiggy.android.commonsui.ui.g.dimen_14dp, in.swiggy.android.commonsui.ui.g.dimen_68dp);
        bVar2.f69608e = z4;
        bVar2.a();
        this.G = bVar2;
        v vVar = new v(data3.swiggyOneInfo, kVar, cVar);
        this.H = vVar;
        this.I = num != null ? num.intValue() : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_76dp);
        this.J = num2 != null ? num2.intValue() : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_88dp);
        int i8 = widgetType == null ? -1 : l.f77969a[widgetType.ordinal()];
        final int i9 = 1;
        if (i8 != 1) {
            i4 = 3;
            if (i8 != 3) {
                str6 = (i8 == 4 || i8 == 5) ? "byo_widget" : "favorites_carousel";
            } else {
                str6 = "delivering_now";
            }
        } else {
            i4 = 3;
            str6 = "brand_carousel";
        }
        this.K = str6;
        this.L = data3.mId;
        this.M = Integer.valueOf(i2);
        this.N = "restaurant";
        this.O = data3.hasSurge;
        RestaurantSla restaurantSla = restaurantEntity.getData().sla;
        this.P = restaurantSla != null ? restaurantSla.a() : false;
        int iT0 = T0();
        if (z4) {
            int iN4 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_57dp);
            if (vVar.f77978f) {
                in.swiggy.android.mvvm.services.k kVar2 = vVar.f77974a;
                String str16 = vVar.f77977e;
                iN3 = (str16 == null || str16.length() == 0) ? kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_30dp) : kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_48dp);
            } else {
                iN3 = 0;
            }
            iN = iN3 + iN4;
        } else {
            iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_68dp);
        }
        this.Q = iT0 + iN;
        this.R = z4 ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_4dp) : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
        if ((layoutAlignment == null ? -1 : j.f77968a[layoutAlignment.ordinal()]) == 1) {
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        } else {
            Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
        }
        this.S = (layoutAlignment != null ? j.f77968a[layoutAlignment.ordinal()] : -1) == 1 ? 17 : i4;
        this.T = widgetType != WidgetType.WIDGET_TYPE_POPULAR_BRANDS ? kVar.a(in.swiggy.android.commonsui.ui.f.default_image_overlay_color) : kVar.a(in.swiggy.android.commonsui.ui.f.transparent);
        final int i10 = 0;
        this.U = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.rxcards.viewmodels.item.i
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i11 = i10;
                k kVar3 = this.b;
                switch (i11) {
                    case 0:
                        return kVar3.z.f(kVar3.getPlaceHolderImageRes());
                    default:
                        kVar3.M0();
                        return Unit.f87273a;
                }
            }
        });
        this.V = z5 ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp) : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
        if (z5) {
            boolean z6 = bVar2.f69615l;
            if (z6 && bVar2.r) {
                iN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_35dp);
            } else {
                iN2 = z6 ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_45dp) : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_64dp);
            }
        } else {
            iN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
        }
        this.W = iN2;
        String str17 = this.q;
        if (z4) {
            wVar = new w(str17 == null ? "" : str17, kVar.a(in.swiggy.android.commonsui.ui.f.blackGrape100), Font.SemiBold, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_15dp), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_8dp), 0, 0, 1, 96);
        } else {
            wVar = new w(str17 == null ? "" : str17, kVar.a(in.swiggy.android.commonsui.ui.f.blackGrape100), Font.SemiBold, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_14dp), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_10dp), 0, 0, 2, 96);
        }
        this.X = wVar;
        this.Y = new w(x0.k(kVar.getString(in.swiggy.android.commonsui.ui.n.ad_text)), kVar.a(in.swiggy.android.commonsui.ui.f.white80), Font.SemiBold, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_11dp), 0, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_4dp), in.swiggy.android.commonsui.ui.f.ad_banner_background, 0, 144);
        this.Z = new Function0(this) { // from class: in.swiggy.android.widget.rxcards.viewmodels.item.i
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i11 = i9;
                k kVar3 = this.b;
                switch (i11) {
                    case 0:
                        return kVar3.z.f(kVar3.getPlaceHolderImageRes());
                    default:
                        kVar3.M0();
                        return Unit.f87273a;
                }
            }
        };
        String str18 = data3.averageRating;
        if (StringsKt.T(str18 == null ? "" : str18)) {
            str7 = data3.averageRating;
            if (StringsKt.T(str7 == null ? "" : str7)) {
                str8 = data3.averageRating;
                if (StringsKt.T(str8 == null ? "" : str8)) {
                    strO = data3.o();
                    if (StringsKt.T(strO == null ? "" : strO)) {
                        pair = new Pair("--", "");
                    } else {
                        String strO3 = data3.o();
                        pair = new Pair("--  •  ", strO3 == null ? "" : strO3);
                    }
                } else {
                    pair = new Pair("--", "");
                }
            } else {
                strO2 = data3.o();
                if (StringsKt.T(strO2 == null ? "" : strO2)) {
                    String str19 = data3.averageRating;
                    pair = new Pair(str19 == null ? "" : str19, "");
                } else {
                    str8 = data3.averageRating;
                    if (StringsKt.T(str8 == null ? "" : str8)) {
                        pair = new Pair("--", "");
                    } else {
                        strO = data3.o();
                        if (StringsKt.T(strO == null ? "" : strO)) {
                            String strO4 = data3.o();
                            pair = new Pair("--  •  ", strO4 == null ? "" : strO4);
                        } else {
                            pair = new Pair("--", "");
                        }
                    }
                }
            }
        } else {
            String strO5 = data3.o();
            if (StringsKt.T(strO5 == null ? "" : strO5)) {
                str7 = data3.averageRating;
                if (StringsKt.T(str7 == null ? "" : str7)) {
                    str8 = data3.averageRating;
                    if (StringsKt.T(str8 == null ? "" : str8)) {
                        pair = new Pair("--", "");
                    } else {
                        strO = data3.o();
                        if (StringsKt.T(strO == null ? "" : strO)) {
                            String strO6 = data3.o();
                            pair = new Pair("--  •  ", strO6 == null ? "" : strO6);
                        } else {
                            pair = new Pair("--", "");
                        }
                    }
                } else {
                    strO2 = data3.o();
                    if (StringsKt.T(strO2 == null ? "" : strO2)) {
                        String str110 = data3.averageRating;
                        pair = new Pair(str110 == null ? "" : str110, "");
                    } else {
                        str8 = data3.averageRating;
                        if (StringsKt.T(str8 == null ? "" : str8)) {
                            pair = new Pair("--", "");
                        } else {
                            strO = data3.o();
                            if (StringsKt.T(strO == null ? "" : strO)) {
                                String strO7 = data3.o();
                                pair = new Pair("--  •  ", strO7 == null ? "" : strO7);
                            } else {
                                pair = new Pair("--", "");
                            }
                        }
                    }
                }
            } else {
                String strO8 = androidx.camera.camera2.internal.l.o(data3.averageRating, "  •  ");
                String strO9 = data3.o();
                pair = new Pair(strO8, strO9 == null ? "" : strO9);
            }
        }
        this.c0 = (String) pair.f87263a;
        this.p0 = (String) pair.b;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return null;
    }

    public String F2() {
        return this.K;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b
    public void I0(Map map) throws JSONException {
        LinkedHashMap linkedHashMap = map != null ? new LinkedHashMap(map) : null;
        RestaurantEntity restaurantEntity = this.x;
        if (linkedHashMap != null) {
            Restaurant data = restaurantEntity.getData();
            data.getClass();
            String strC = in.swiggy.android.tejas.commons.utils.a.a().c(o0.b(new Pair("PH", String.valueOf(h0.T(data) || data.pocketHeroMenuPopup != null))));
            strC.getClass();
            linkedHashMap.put("category", strC);
        }
        if (linkedHashMap != null) {
            in.swiggy.android.feature.egregiouscart.d.k0(linkedHashMap, restaurantEntity.getData().priceComparisonComms);
        }
        m(linkedHashMap);
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.q
    public int T0() {
        return this.J;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return this.N;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.q
    public int V0() {
        return this.I;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return this.M;
    }

    public int Y0() {
        return this.Q;
    }

    public Function0 a1() {
        return this.Z;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.B;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.L;
    }
}
