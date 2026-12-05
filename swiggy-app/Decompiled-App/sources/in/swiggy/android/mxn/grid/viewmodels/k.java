package in.swiggy.android.mxn.grid.viewmodels;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.gandalf.widgets.v2.GradientType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.feature.home.model.BottomOverlay;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.MediaInfoOverlayEntity;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.ScaleTypeEntity;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.TitleRenderType;
import in.swiggy.android.tejas.commons.gradient.GradientStyle;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.GridGyroConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorder;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.componentkit.scenes.datamodel.TitleRenderPosition;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public class k extends in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b implements in.swiggy.android.mvvm.recyclerview.adapter.f, in.swiggy.dls.componentkit.scenes.b, in.swiggy.android.listingkit.interfaces.u {
    public final String A;
    public final Lazy A0;
    public final ObservableInt A1;
    public final Map B;
    public final GridItemOrdering C;
    public final String C0;
    public final ObservableField C1;
    public final in.swiggy.dls.componentkit.scenes.datamodel.k D;
    public final Function0 E;
    public final IFeatureFlags F;
    public final ThemeInfo G;
    public final in.swiggy.android.mxn.grid.helpers.h H;
    public final GridGyroConfig I;
    public final ThemeCategories J;
    public final AnalyticsData K;
    public boolean L;
    public boolean M;
    public final String N;
    public final String O;
    public final String P;
    public final Integer Q;
    public final String R;
    public final String S;
    public final String T;
    public final ObservableField T1;
    public final String U;
    public final Lazy U1;
    public final String V;
    public final ObservableBoolean V1;
    public final boolean W;
    public final Lazy W1;
    public final boolean X;
    public final Lazy X1;
    public final ThemeType Y;
    public final Lazy Y1;
    public final i Z;
    public final Lazy Z1;
    public final Lazy a2;
    public final HashMap b2;
    public final ScaleTypeEntity c0;
    public final boolean c1;
    public final Lazy c2;
    public final Lazy d2;
    public in.swiggy.android.mxn.launch.a e1;
    public final Lazy e2;
    public in.swiggy.android.cappingsdk.b g1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final GridImageItem f59648k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f59649l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f59650m;
    public final int n;
    public final int o;
    public final int p;
    public final ObservableField p0;
    public in.swiggy.android.mxn_common.helpers.d p1;
    public final int q;
    public final int r;
    public final in.swiggy.android.commons.utils.contextservice.c s;
    public final in.swiggy.android.mvvm.services.k t;
    public final in.swiggy.android.analytics.interfaces.a u;
    public final kotlin.jvm.functions.d v;
    public final BusinessLine w;
    public final String x;
    public in.swiggy.android.apputils.d0 x1;
    public final boolean y;
    public final ObservableInt y1;
    public final String z;

    /* JADX WARN: Code duplicated, block: B:196:0x0378  */
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r2v52, types: [in.swiggy.android.mxn.grid.viewmodels.i] */
    public k(GridImageItem gridImageItem, String str, int i2, int i3, int i4, int i5, int i6, int i7, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, int i8, in.swiggy.android.analytics.interfaces.a aVar, kotlin.jvm.functions.d dVar, String str2, String str3, BusinessLine businessLine, String str4, boolean z, boolean z2, String str5, String str6, Map map, GridItemOrdering gridItemOrdering, CornerRadius cornerRadius, WidgetBorder widgetBorder, in.swiggy.dls.componentkit.scenes.datamodel.k kVar2, Function0 function0, IFeatureFlags iFeatureFlags, ThemeInfo themeInfo, in.swiggy.android.mxn.grid.helpers.h hVar, GridGyroConfig gridGyroConfig, ThemeCategories themeCategories, AnalyticsData analyticsData, int i9, int i10) {
        String impressionObjectName;
        String clickObjectName;
        String str7;
        Map map2;
        boolean z3;
        boolean z4;
        CornerRadius cornerRadius2;
        String strConcat;
        boolean z5;
        Map map3;
        CornerRadius cornerRadius3;
        String str8;
        String strConcat2;
        String upperCase;
        String screenName;
        boolean z6;
        String context;
        String screenName2;
        CTA cta;
        CTA cta2;
        String text;
        String host;
        String attributionContext;
        String context2;
        String strG = (i9 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? androidx.compose.ui.unit.a.g() : str4;
        boolean z7 = (i9 & 131072) != 0 ? false : z;
        boolean z8 = (i9 & 262144) != 0 ? false : z2;
        String str9 = (i9 & 1048576) != 0 ? null : str6;
        Map map4 = (i9 & 2097152) != 0 ? null : map;
        CornerRadius cornerRadius4 = (i9 & 8388608) != 0 ? null : cornerRadius;
        WidgetBorder widgetBorder2 = (i9 & 16777216) != 0 ? null : widgetBorder;
        in.swiggy.dls.componentkit.scenes.datamodel.k kVar3 = (i9 & 33554432) != 0 ? null : kVar2;
        in.swiggy.android.mxn.grid.helpers.h hVar2 = (i9 & 536870912) != 0 ? null : hVar;
        GridGyroConfig gridGyroConfig2 = (i9 & 1073741824) != 0 ? null : gridGyroConfig;
        ThemeCategories themeCategories2 = (i9 & Integer.MIN_VALUE) != 0 ? ThemeCategories.THEME_DEFAULT : themeCategories;
        AnalyticsData analyticsData2 = (i10 & 1) != 0 ? null : analyticsData;
        gridImageItem.getClass();
        str.getClass();
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        dVar.getClass();
        str2.getClass();
        businessLine.getClass();
        str5.getClass();
        iFeatureFlags.getClass();
        themeCategories2.getClass();
        if (gridImageItem.isManualAds()) {
            impressionObjectName = "impression-image-card-item-ad";
        } else {
            AnalyticsData analytics = gridImageItem.getAnalytics();
            if (analytics == null || (impressionObjectName = analytics.getImpressionObjectName()) == null) {
                impressionObjectName = "impression-image-card-item";
            }
        }
        AnalyticsData analytics2 = gridImageItem.getAnalytics();
        String id = (analytics2 == null || (id = analytics2.getValue()) == null) ? gridImageItem.getId() : id;
        AnalyticsData analytics3 = gridImageItem.getAnalytics();
        String context3 = (analytics3 == null || (context3 = analytics3.getContext()) == null) ? str3 : context3;
        if (gridImageItem.isManualAds()) {
            clickObjectName = "click-image-card-item-ad";
        } else {
            AnalyticsData analytics4 = gridImageItem.getAnalytics();
            if (analytics4 == null || (clickObjectName = analytics4.getClickObjectName()) == null) {
                clickObjectName = "click-image-card-item";
            }
        }
        AnalyticsData analytics5 = gridImageItem.getAnalytics();
        String id2 = (analytics5 == null || (id2 = analytics5.getValue()) == null) ? gridImageItem.getId() : id2;
        AnalyticsData analytics6 = gridImageItem.getAnalytics();
        if (analytics6 == null || (context2 = analytics6.getContext()) == null) {
            CTA action = gridImageItem.getAction();
            action.getClass();
            boolean z9 = z7;
            if (str2.equals("explore") || str2.equals("presearch")) {
                String link = action.getLink();
                str7 = str9;
                if (link != null) {
                    map2 = map4;
                    z4 = false;
                    z3 = true;
                    cornerRadius2 = StringsKt.K(link, "swiggy://search", false) ? cornerRadius4 : cornerRadius2;
                    strConcat = "$".concat(strG);
                    z5 = z9;
                    map3 = map2;
                    cornerRadius3 = cornerRadius2;
                    str8 = str7;
                    strConcat2 = str.concat(strConcat);
                } else {
                    map2 = map4;
                    z3 = true;
                    z4 = false;
                }
                String link2 = action.getLink();
                cornerRadius2 = cornerRadius4;
                if (link2 != null && StringsKt.K(link2, "swiggy://explore", z4) == z3) {
                    strConcat = "$".concat(strG);
                }
                z5 = z9;
                map3 = map2;
                cornerRadius3 = cornerRadius2;
                str8 = str7;
                strConcat2 = str.concat(strConcat);
            } else {
                str7 = str9;
                map2 = map4;
                cornerRadius2 = cornerRadius4;
            }
            strConcat = "";
            z5 = z9;
            map3 = map2;
            cornerRadius3 = cornerRadius2;
            str8 = str7;
            strConcat2 = str.concat(strConcat);
        } else {
            z5 = z7;
            map3 = map4;
            cornerRadius3 = cornerRadius4;
            str8 = str9;
            strConcat2 = context2;
        }
        super(aVar, impressionObjectName, id, context3, clickObjectName, id2, strConcat2, i3);
        this.f59648k = gridImageItem;
        this.f59649l = str;
        this.f59650m = i2;
        this.n = i3;
        this.o = i4;
        this.p = i5;
        this.q = i6;
        this.r = i7;
        this.s = cVar;
        this.t = kVar;
        this.u = aVar;
        this.v = dVar;
        this.w = businessLine;
        this.x = strG;
        this.y = z5;
        this.z = str5;
        this.A = str8;
        this.B = map3;
        this.C = gridItemOrdering;
        this.D = kVar3;
        this.E = function0;
        this.F = iFeatureFlags;
        this.G = themeInfo;
        this.H = hVar2;
        this.I = gridGyroConfig2;
        this.J = themeCategories2;
        this.K = analyticsData2;
        AnalyticsData analytics7 = gridImageItem.getAnalytics();
        this.N = (analytics7 == null || (attributionContext = analytics7.getAttributionContext()) == null) ? "image_card" : attributionContext;
        this.O = gridImageItem.getId();
        String link3 = gridImageItem.getAction().getLink();
        Uri uri = Uri.parse(link3 == null ? "" : link3);
        this.P = (uri == null || (host = uri.getHost()) == null || !com.bumptech.glide.d.d0(uri.getQueryParameter("query")) || com.bumptech.glide.d.a0(host) || !(host.equals("explore") || host.equals("search"))) ? null : uri.getQueryParameter("query");
        this.Q = Integer.valueOf(i3);
        this.R = "collection";
        BottomOverlay bottomOverlay = gridImageItem.getBottomOverlay();
        String title = (bottomOverlay == null || (title = bottomOverlay.getTitle()) == null) ? "" : title;
        this.S = title;
        BottomOverlay bottomOverlay2 = gridImageItem.getBottomOverlay();
        String subtitle = (bottomOverlay2 == null || (subtitle = bottomOverlay2.getSubtitle()) == null) ? "" : subtitle;
        this.T = subtitle;
        BottomOverlay bottomOverlay3 = gridImageItem.getBottomOverlay();
        if (bottomOverlay3 == null || (cta2 = bottomOverlay3.getCta()) == null || (text = cta2.getText()) == null) {
            upperCase = "";
        } else {
            upperCase = text.toUpperCase(Locale.ROOT);
            upperCase.getClass();
        }
        this.U = upperCase;
        BottomOverlay bottomOverlay4 = gridImageItem.getBottomOverlay();
        String link4 = (bottomOverlay4 == null || (cta = bottomOverlay4.getCta()) == null || (link4 = cta.getLink()) == null) ? "" : link4;
        this.V = link4;
        this.W = upperCase.length() > 0 && link4.length() > 0 && title.length() > 0;
        this.X = subtitle.length() > 0;
        BottomOverlay bottomOverlay5 = gridImageItem.getBottomOverlay();
        this.Y = (bottomOverlay5 != null ? bottomOverlay5.getThemeType() : null) == in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_DARK ? ThemeType.DARK : ThemeType.LIGHT;
        this.Z = new View.OnClickListener() { // from class: in.swiggy.android.mxn.grid.viewmodels.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                k kVar4 = this.f59618a;
                kVar4.u.d(kVar4.u.q(kVar4.C0, "click-explore-button", "-", "-", kVar4.f59649l));
                kVar4.v.invoke("deeplink", kVar4.V, null, null);
            }
        };
        this.c0 = gridImageItem.getScaleTypeEntity();
        ObservableField observableField = new ObservableField();
        this.p0 = observableField;
        final int i11 = 2;
        this.A0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.j
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iQ;
                int i12 = i11;
                k kVar4 = this.b;
                switch (i12) {
                    case 0:
                        in.swiggy.android.apputils.d0 d0Var = kVar4.x1;
                        if (d0Var == null) {
                            Intrinsics.l("themeManager");
                            throw null;
                        }
                        String str10 = kVar4.C0;
                        BusinessLine businessLine2 = kVar4.w;
                        boolean zW = in.swiggy.android.menu.header.s.w(d0Var.e(businessLine2, null, str10));
                        if (businessLine2 == BusinessLine.Events) {
                            iQ = zW ? in.swiggy.dls.componentkit.f.dls_ck_events_placeholder_dark : in.swiggy.dls.componentkit.f.dls_ck_events_placeholder;
                        } else if (businessLine2 == BusinessLine.Dineout && zW) {
                            iQ = in.swiggy.android.mxn_common.b.gourmet_dark_placeholder;
                        } else {
                            ThemeInfo themeInfo2 = kVar4.G;
                            iQ = ((themeInfo2 != null ? themeInfo2.getThemeType() : null) == in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_DARK || kVar4.J == ThemeCategories.THEME_GOURMET) ? in.swiggy.android.mxn_common.b.gourmet_dark_placeholder : com.bumptech.glide.d.Q();
                        }
                        return kVar4.t.f(iQ);
                    case 1:
                        GridImageItem gridImageItem2 = kVar4.f59648k;
                        String str11 = kVar4.f59649l;
                        String str12 = kVar4.z;
                        AnalyticsData analytics8 = gridImageItem2.getAnalytics();
                        Map<String, String> extraData = analytics8 != null ? analytics8.getExtraData() : null;
                        if (extraData == null || extraData.isEmpty()) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                            return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str12, str11);
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        AnalyticsData analytics9 = gridImageItem2.getAnalytics();
                        Map<String, String> extraData2 = analytics9 != null ? analytics9.getExtraData() : null;
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str12, str11, extraData2);
                    case 2:
                        in.swiggy.android.apputils.d0 d0Var2 = kVar4.x1;
                        if (d0Var2 != null) {
                            return d0Var2.e(kVar4.w, null, kVar4.C0);
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                    case 3:
                        return com.airbnb.lottie.compose.a.i(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, kVar4.F.getValue("enable_scaling_in_mxn"), false);
                    case 4:
                        return new in.swiggy.dls.componentkit.scenes.datamodel.h((com.google.android.material.shape.o) kVar4.W1.getF87262a(), kVar4.D);
                    case 5:
                        in.swiggy.android.mxn.launch.a aVar3 = kVar4.e1;
                        GridImageItem gridImageItem3 = kVar4.f59648k;
                        if (aVar3 != null) {
                            return aVar3.f59998c ? in.swiggy.android.tejas.commons.utils.a.a().c(new in.swiggy.android.mxn.grid.model.a(gridImageItem3.getAction().getLink(), gridImageItem3.getAltText())) : gridImageItem3.getAltText();
                        }
                        Intrinsics.l("launchIntentHandler");
                        throw null;
                    default:
                        return kVar4.Q0();
                }
            }
        });
        AnalyticsData analytics8 = gridImageItem.getAnalytics();
        if (((analytics8 == null || (screenName2 = analytics8.getScreenName()) == null) ? "" : screenName2).length() == 0) {
            screenName = str2;
        } else {
            AnalyticsData analytics9 = gridImageItem.getAnalytics();
            if (analytics9 == null || (screenName = analytics9.getScreenName()) == null) {
                screenName = "";
            }
        }
        this.C0 = screenName;
        if (z8) {
            AnalyticsData analytics10 = gridImageItem.getAnalytics();
            if (StringsKt.K((analytics10 == null || (context = analytics10.getContext()) == null) ? str3 : context, "adTrackingId", false)) {
                z6 = true;
            } else {
                z6 = false;
            }
        } else {
            z6 = false;
        }
        this.c1 = z6;
        Context context4 = ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a;
        this.y1 = new ObservableInt(com.google.android.play.core.appupdate.b.Q(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, context4));
        this.A1 = new ObservableInt(com.google.android.play.core.appupdate.b.Q(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, context4));
        this.C1 = new ObservableField();
        this.T1 = new ObservableField();
        if (gridImageItem.getMediaInfoOverlay() != null) {
            observableField.f(in.swiggy.android.listingkit.e.A(gridImageItem.getMediaInfoOverlay()));
            MediaInfoOverlayEntity mediaInfoOverlay = gridImageItem.getMediaInfoOverlay();
            if ((mediaInfoOverlay != null ? mediaInfoOverlay.getTitleRenderType() : null) != TitleRenderType.TITLE_RENDER_TYPE_BOTTOM) {
                Map<Integer, GradientStyle> mapOfGradientStyle = gridImageItem.getMapOfGradientStyle();
                T0(mapOfGradientStyle != null ? mapOfGradientStyle.get(Integer.valueOf(GradientType.GRADIENT_TYPE_TOP.INSTANCE.f26736a)) : null, true);
                Map<Integer, GradientStyle> mapOfGradientStyle2 = gridImageItem.getMapOfGradientStyle();
                T0(mapOfGradientStyle2 != null ? mapOfGradientStyle2.get(Integer.valueOf(GradientType.GRADIENT_TYPE_BOTTOM.INSTANCE.f26736a)) : null, false);
            }
        }
        final int i12 = 3;
        Lazy lazy = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.j
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iQ;
                int i13 = i12;
                k kVar4 = this.b;
                switch (i13) {
                    case 0:
                        in.swiggy.android.apputils.d0 d0Var = kVar4.x1;
                        if (d0Var == null) {
                            Intrinsics.l("themeManager");
                            throw null;
                        }
                        String str10 = kVar4.C0;
                        BusinessLine businessLine2 = kVar4.w;
                        boolean zW = in.swiggy.android.menu.header.s.w(d0Var.e(businessLine2, null, str10));
                        if (businessLine2 == BusinessLine.Events) {
                            iQ = zW ? in.swiggy.dls.componentkit.f.dls_ck_events_placeholder_dark : in.swiggy.dls.componentkit.f.dls_ck_events_placeholder;
                        } else if (businessLine2 == BusinessLine.Dineout && zW) {
                            iQ = in.swiggy.android.mxn_common.b.gourmet_dark_placeholder;
                        } else {
                            ThemeInfo themeInfo2 = kVar4.G;
                            iQ = ((themeInfo2 != null ? themeInfo2.getThemeType() : null) == in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_DARK || kVar4.J == ThemeCategories.THEME_GOURMET) ? in.swiggy.android.mxn_common.b.gourmet_dark_placeholder : com.bumptech.glide.d.Q();
                        }
                        return kVar4.t.f(iQ);
                    case 1:
                        GridImageItem gridImageItem2 = kVar4.f59648k;
                        String str11 = kVar4.f59649l;
                        String str12 = kVar4.z;
                        AnalyticsData analytics11 = gridImageItem2.getAnalytics();
                        Map<String, String> extraData = analytics11 != null ? analytics11.getExtraData() : null;
                        if (extraData == null || extraData.isEmpty()) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                            return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str12, str11);
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        AnalyticsData analytics12 = gridImageItem2.getAnalytics();
                        Map<String, String> extraData2 = analytics12 != null ? analytics12.getExtraData() : null;
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str12, str11, extraData2);
                    case 2:
                        in.swiggy.android.apputils.d0 d0Var2 = kVar4.x1;
                        if (d0Var2 != null) {
                            return d0Var2.e(kVar4.w, null, kVar4.C0);
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                    case 3:
                        return com.airbnb.lottie.compose.a.i(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, kVar4.F.getValue("enable_scaling_in_mxn"), false);
                    case 4:
                        return new in.swiggy.dls.componentkit.scenes.datamodel.h((com.google.android.material.shape.o) kVar4.W1.getF87262a(), kVar4.D);
                    case 5:
                        in.swiggy.android.mxn.launch.a aVar3 = kVar4.e1;
                        GridImageItem gridImageItem3 = kVar4.f59648k;
                        if (aVar3 != null) {
                            return aVar3.f59998c ? in.swiggy.android.tejas.commons.utils.a.a().c(new in.swiggy.android.mxn.grid.model.a(gridImageItem3.getAction().getLink(), gridImageItem3.getAltText())) : gridImageItem3.getAltText();
                        }
                        Intrinsics.l("launchIntentHandler");
                        throw null;
                    default:
                        return kVar4.Q0();
                }
            }
        });
        this.U1 = lazy;
        this.V1 = new ObservableBoolean(!(i7 == 1 && i6 == 1) && ((Boolean) lazy.getF87262a()).booleanValue());
        this.W1 = LazyKt.lazy(new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(15, cornerRadius3, this));
        WidgetBorder widgetBorder3 = widgetBorder2;
        this.X1 = LazyKt.lazy(new c(widgetBorder3, 1));
        this.Y1 = LazyKt.lazy(new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(16, this, widgetBorder3));
        final int i13 = 4;
        this.Z1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.j
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iQ;
                int i14 = i13;
                k kVar4 = this.b;
                switch (i14) {
                    case 0:
                        in.swiggy.android.apputils.d0 d0Var = kVar4.x1;
                        if (d0Var == null) {
                            Intrinsics.l("themeManager");
                            throw null;
                        }
                        String str10 = kVar4.C0;
                        BusinessLine businessLine2 = kVar4.w;
                        boolean zW = in.swiggy.android.menu.header.s.w(d0Var.e(businessLine2, null, str10));
                        if (businessLine2 == BusinessLine.Events) {
                            iQ = zW ? in.swiggy.dls.componentkit.f.dls_ck_events_placeholder_dark : in.swiggy.dls.componentkit.f.dls_ck_events_placeholder;
                        } else if (businessLine2 == BusinessLine.Dineout && zW) {
                            iQ = in.swiggy.android.mxn_common.b.gourmet_dark_placeholder;
                        } else {
                            ThemeInfo themeInfo2 = kVar4.G;
                            iQ = ((themeInfo2 != null ? themeInfo2.getThemeType() : null) == in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_DARK || kVar4.J == ThemeCategories.THEME_GOURMET) ? in.swiggy.android.mxn_common.b.gourmet_dark_placeholder : com.bumptech.glide.d.Q();
                        }
                        return kVar4.t.f(iQ);
                    case 1:
                        GridImageItem gridImageItem2 = kVar4.f59648k;
                        String str11 = kVar4.f59649l;
                        String str12 = kVar4.z;
                        AnalyticsData analytics11 = gridImageItem2.getAnalytics();
                        Map<String, String> extraData = analytics11 != null ? analytics11.getExtraData() : null;
                        if (extraData == null || extraData.isEmpty()) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                            return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str12, str11);
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        AnalyticsData analytics12 = gridImageItem2.getAnalytics();
                        Map<String, String> extraData2 = analytics12 != null ? analytics12.getExtraData() : null;
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str12, str11, extraData2);
                    case 2:
                        in.swiggy.android.apputils.d0 d0Var2 = kVar4.x1;
                        if (d0Var2 != null) {
                            return d0Var2.e(kVar4.w, null, kVar4.C0);
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                    case 3:
                        return com.airbnb.lottie.compose.a.i(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, kVar4.F.getValue("enable_scaling_in_mxn"), false);
                    case 4:
                        return new in.swiggy.dls.componentkit.scenes.datamodel.h((com.google.android.material.shape.o) kVar4.W1.getF87262a(), kVar4.D);
                    case 5:
                        in.swiggy.android.mxn.launch.a aVar3 = kVar4.e1;
                        GridImageItem gridImageItem3 = kVar4.f59648k;
                        if (aVar3 != null) {
                            return aVar3.f59998c ? in.swiggy.android.tejas.commons.utils.a.a().c(new in.swiggy.android.mxn.grid.model.a(gridImageItem3.getAction().getLink(), gridImageItem3.getAltText())) : gridImageItem3.getAltText();
                        }
                        Intrinsics.l("launchIntentHandler");
                        throw null;
                    default:
                        return kVar4.Q0();
                }
            }
        });
        final int i14 = 5;
        this.a2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.j
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iQ;
                int i15 = i14;
                k kVar4 = this.b;
                switch (i15) {
                    case 0:
                        in.swiggy.android.apputils.d0 d0Var = kVar4.x1;
                        if (d0Var == null) {
                            Intrinsics.l("themeManager");
                            throw null;
                        }
                        String str10 = kVar4.C0;
                        BusinessLine businessLine2 = kVar4.w;
                        boolean zW = in.swiggy.android.menu.header.s.w(d0Var.e(businessLine2, null, str10));
                        if (businessLine2 == BusinessLine.Events) {
                            iQ = zW ? in.swiggy.dls.componentkit.f.dls_ck_events_placeholder_dark : in.swiggy.dls.componentkit.f.dls_ck_events_placeholder;
                        } else if (businessLine2 == BusinessLine.Dineout && zW) {
                            iQ = in.swiggy.android.mxn_common.b.gourmet_dark_placeholder;
                        } else {
                            ThemeInfo themeInfo2 = kVar4.G;
                            iQ = ((themeInfo2 != null ? themeInfo2.getThemeType() : null) == in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_DARK || kVar4.J == ThemeCategories.THEME_GOURMET) ? in.swiggy.android.mxn_common.b.gourmet_dark_placeholder : com.bumptech.glide.d.Q();
                        }
                        return kVar4.t.f(iQ);
                    case 1:
                        GridImageItem gridImageItem2 = kVar4.f59648k;
                        String str11 = kVar4.f59649l;
                        String str12 = kVar4.z;
                        AnalyticsData analytics11 = gridImageItem2.getAnalytics();
                        Map<String, String> extraData = analytics11 != null ? analytics11.getExtraData() : null;
                        if (extraData == null || extraData.isEmpty()) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                            return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str12, str11);
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        AnalyticsData analytics12 = gridImageItem2.getAnalytics();
                        Map<String, String> extraData2 = analytics12 != null ? analytics12.getExtraData() : null;
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str12, str11, extraData2);
                    case 2:
                        in.swiggy.android.apputils.d0 d0Var2 = kVar4.x1;
                        if (d0Var2 != null) {
                            return d0Var2.e(kVar4.w, null, kVar4.C0);
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                    case 3:
                        return com.airbnb.lottie.compose.a.i(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, kVar4.F.getValue("enable_scaling_in_mxn"), false);
                    case 4:
                        return new in.swiggy.dls.componentkit.scenes.datamodel.h((com.google.android.material.shape.o) kVar4.W1.getF87262a(), kVar4.D);
                    case 5:
                        in.swiggy.android.mxn.launch.a aVar3 = kVar4.e1;
                        GridImageItem gridImageItem3 = kVar4.f59648k;
                        if (aVar3 != null) {
                            return aVar3.f59998c ? in.swiggy.android.tejas.commons.utils.a.a().c(new in.swiggy.android.mxn.grid.model.a(gridImageItem3.getAction().getLink(), gridImageItem3.getAltText())) : gridImageItem3.getAltText();
                        }
                        Intrinsics.l("launchIntentHandler");
                        throw null;
                    default:
                        return kVar4.Q0();
                }
            }
        });
        this.f59648k.getAltCTAText();
        this.b2 = p0.e(new Pair("bannerId", this.f59648k.getId()), new Pair("widgetId", this.f59649l));
        final int i15 = 6;
        this.c2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.j
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iQ;
                int i16 = i15;
                k kVar4 = this.b;
                switch (i16) {
                    case 0:
                        in.swiggy.android.apputils.d0 d0Var = kVar4.x1;
                        if (d0Var == null) {
                            Intrinsics.l("themeManager");
                            throw null;
                        }
                        String str10 = kVar4.C0;
                        BusinessLine businessLine2 = kVar4.w;
                        boolean zW = in.swiggy.android.menu.header.s.w(d0Var.e(businessLine2, null, str10));
                        if (businessLine2 == BusinessLine.Events) {
                            iQ = zW ? in.swiggy.dls.componentkit.f.dls_ck_events_placeholder_dark : in.swiggy.dls.componentkit.f.dls_ck_events_placeholder;
                        } else if (businessLine2 == BusinessLine.Dineout && zW) {
                            iQ = in.swiggy.android.mxn_common.b.gourmet_dark_placeholder;
                        } else {
                            ThemeInfo themeInfo2 = kVar4.G;
                            iQ = ((themeInfo2 != null ? themeInfo2.getThemeType() : null) == in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_DARK || kVar4.J == ThemeCategories.THEME_GOURMET) ? in.swiggy.android.mxn_common.b.gourmet_dark_placeholder : com.bumptech.glide.d.Q();
                        }
                        return kVar4.t.f(iQ);
                    case 1:
                        GridImageItem gridImageItem2 = kVar4.f59648k;
                        String str11 = kVar4.f59649l;
                        String str12 = kVar4.z;
                        AnalyticsData analytics11 = gridImageItem2.getAnalytics();
                        Map<String, String> extraData = analytics11 != null ? analytics11.getExtraData() : null;
                        if (extraData == null || extraData.isEmpty()) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                            return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str12, str11);
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        AnalyticsData analytics12 = gridImageItem2.getAnalytics();
                        Map<String, String> extraData2 = analytics12 != null ? analytics12.getExtraData() : null;
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str12, str11, extraData2);
                    case 2:
                        in.swiggy.android.apputils.d0 d0Var2 = kVar4.x1;
                        if (d0Var2 != null) {
                            return d0Var2.e(kVar4.w, null, kVar4.C0);
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                    case 3:
                        return com.airbnb.lottie.compose.a.i(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, kVar4.F.getValue("enable_scaling_in_mxn"), false);
                    case 4:
                        return new in.swiggy.dls.componentkit.scenes.datamodel.h((com.google.android.material.shape.o) kVar4.W1.getF87262a(), kVar4.D);
                    case 5:
                        in.swiggy.android.mxn.launch.a aVar3 = kVar4.e1;
                        GridImageItem gridImageItem3 = kVar4.f59648k;
                        if (aVar3 != null) {
                            return aVar3.f59998c ? in.swiggy.android.tejas.commons.utils.a.a().c(new in.swiggy.android.mxn.grid.model.a(gridImageItem3.getAction().getLink(), gridImageItem3.getAltText())) : gridImageItem3.getAltText();
                        }
                        Intrinsics.l("launchIntentHandler");
                        throw null;
                    default:
                        return kVar4.Q0();
                }
            }
        });
        final int i16 = 0;
        this.d2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.j
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iQ;
                int i17 = i16;
                k kVar4 = this.b;
                switch (i17) {
                    case 0:
                        in.swiggy.android.apputils.d0 d0Var = kVar4.x1;
                        if (d0Var == null) {
                            Intrinsics.l("themeManager");
                            throw null;
                        }
                        String str10 = kVar4.C0;
                        BusinessLine businessLine2 = kVar4.w;
                        boolean zW = in.swiggy.android.menu.header.s.w(d0Var.e(businessLine2, null, str10));
                        if (businessLine2 == BusinessLine.Events) {
                            iQ = zW ? in.swiggy.dls.componentkit.f.dls_ck_events_placeholder_dark : in.swiggy.dls.componentkit.f.dls_ck_events_placeholder;
                        } else if (businessLine2 == BusinessLine.Dineout && zW) {
                            iQ = in.swiggy.android.mxn_common.b.gourmet_dark_placeholder;
                        } else {
                            ThemeInfo themeInfo2 = kVar4.G;
                            iQ = ((themeInfo2 != null ? themeInfo2.getThemeType() : null) == in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_DARK || kVar4.J == ThemeCategories.THEME_GOURMET) ? in.swiggy.android.mxn_common.b.gourmet_dark_placeholder : com.bumptech.glide.d.Q();
                        }
                        return kVar4.t.f(iQ);
                    case 1:
                        GridImageItem gridImageItem2 = kVar4.f59648k;
                        String str11 = kVar4.f59649l;
                        String str12 = kVar4.z;
                        AnalyticsData analytics11 = gridImageItem2.getAnalytics();
                        Map<String, String> extraData = analytics11 != null ? analytics11.getExtraData() : null;
                        if (extraData == null || extraData.isEmpty()) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                            return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str12, str11);
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        AnalyticsData analytics12 = gridImageItem2.getAnalytics();
                        Map<String, String> extraData2 = analytics12 != null ? analytics12.getExtraData() : null;
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str12, str11, extraData2);
                    case 2:
                        in.swiggy.android.apputils.d0 d0Var2 = kVar4.x1;
                        if (d0Var2 != null) {
                            return d0Var2.e(kVar4.w, null, kVar4.C0);
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                    case 3:
                        return com.airbnb.lottie.compose.a.i(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, kVar4.F.getValue("enable_scaling_in_mxn"), false);
                    case 4:
                        return new in.swiggy.dls.componentkit.scenes.datamodel.h((com.google.android.material.shape.o) kVar4.W1.getF87262a(), kVar4.D);
                    case 5:
                        in.swiggy.android.mxn.launch.a aVar3 = kVar4.e1;
                        GridImageItem gridImageItem3 = kVar4.f59648k;
                        if (aVar3 != null) {
                            return aVar3.f59998c ? in.swiggy.android.tejas.commons.utils.a.a().c(new in.swiggy.android.mxn.grid.model.a(gridImageItem3.getAction().getLink(), gridImageItem3.getAltText())) : gridImageItem3.getAltText();
                        }
                        Intrinsics.l("launchIntentHandler");
                        throw null;
                    default:
                        return kVar4.Q0();
                }
            }
        });
        final int i17 = 1;
        this.e2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.j
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iQ;
                int i18 = i17;
                k kVar4 = this.b;
                switch (i18) {
                    case 0:
                        in.swiggy.android.apputils.d0 d0Var = kVar4.x1;
                        if (d0Var == null) {
                            Intrinsics.l("themeManager");
                            throw null;
                        }
                        String str10 = kVar4.C0;
                        BusinessLine businessLine2 = kVar4.w;
                        boolean zW = in.swiggy.android.menu.header.s.w(d0Var.e(businessLine2, null, str10));
                        if (businessLine2 == BusinessLine.Events) {
                            iQ = zW ? in.swiggy.dls.componentkit.f.dls_ck_events_placeholder_dark : in.swiggy.dls.componentkit.f.dls_ck_events_placeholder;
                        } else if (businessLine2 == BusinessLine.Dineout && zW) {
                            iQ = in.swiggy.android.mxn_common.b.gourmet_dark_placeholder;
                        } else {
                            ThemeInfo themeInfo2 = kVar4.G;
                            iQ = ((themeInfo2 != null ? themeInfo2.getThemeType() : null) == in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_DARK || kVar4.J == ThemeCategories.THEME_GOURMET) ? in.swiggy.android.mxn_common.b.gourmet_dark_placeholder : com.bumptech.glide.d.Q();
                        }
                        return kVar4.t.f(iQ);
                    case 1:
                        GridImageItem gridImageItem2 = kVar4.f59648k;
                        String str11 = kVar4.f59649l;
                        String str12 = kVar4.z;
                        AnalyticsData analytics11 = gridImageItem2.getAnalytics();
                        Map<String, String> extraData = analytics11 != null ? analytics11.getExtraData() : null;
                        if (extraData == null || extraData.isEmpty()) {
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                            return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str12, str11);
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        AnalyticsData analytics12 = gridImageItem2.getAnalytics();
                        Map<String, String> extraData2 = analytics12 != null ? analytics12.getExtraData() : null;
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str12, str11, extraData2);
                    case 2:
                        in.swiggy.android.apputils.d0 d0Var2 = kVar4.x1;
                        if (d0Var2 != null) {
                            return d0Var2.e(kVar4.w, null, kVar4.C0);
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                    case 3:
                        return com.airbnb.lottie.compose.a.i(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, kVar4.F.getValue("enable_scaling_in_mxn"), false);
                    case 4:
                        return new in.swiggy.dls.componentkit.scenes.datamodel.h((com.google.android.material.shape.o) kVar4.W1.getF87262a(), kVar4.D);
                    case 5:
                        in.swiggy.android.mxn.launch.a aVar3 = kVar4.e1;
                        GridImageItem gridImageItem3 = kVar4.f59648k;
                        if (aVar3 != null) {
                            return aVar3.f59998c ? in.swiggy.android.tejas.commons.utils.a.a().c(new in.swiggy.android.mxn.grid.model.a(gridImageItem3.getAction().getLink(), gridImageItem3.getAltText())) : gridImageItem3.getAltText();
                        }
                        Intrinsics.l("launchIntentHandler");
                        throw null;
                    default:
                        return kVar4.Q0();
                }
            }
        });
    }

    @Override // in.swiggy.android.listingkit.interfaces.u
    public final void C1(boolean z) {
        in.swiggy.dls.componentkit.scenes.datamodel.f fVar;
        in.swiggy.dls.componentkit.scenes.datamodel.f fVar2;
        if (z) {
            ObservableField observableField = this.p0;
            in.swiggy.dls.componentkit.scenes.datamodel.f fVar3 = (in.swiggy.dls.componentkit.scenes.datamodel.f) observableField.b;
            DoTextInfoV2 doTextInfoV2 = null;
            boolean z2 = (fVar3 != null ? fVar3.f81968f : null) == TitleRenderPosition.BOTTOM;
            in.swiggy.android.mxn.grid.helpers.h hVar = this.H;
            if (hVar != null) {
                String strQ0 = Q0();
                DoTextInfoV2 doTextInfoV3 = (!z2 || (fVar2 = (in.swiggy.dls.componentkit.scenes.datamodel.f) observableField.b) == null) ? null : fVar2.f81964a;
                if (z2 && (fVar = (in.swiggy.dls.componentkit.scenes.datamodel.f) observableField.b) != null) {
                    doTextInfoV2 = fVar.b;
                }
                hVar.M(new in.swiggy.android.mxn.grid.helpers.b(strQ0, doTextInfoV3, doTextInfoV2, this.f59648k.getMapOfGradientStyle()));
            }
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return null;
    }

    @Override // in.swiggy.dls.componentkit.scenes.b
    public final Integer F() {
        return Integer.valueOf(this.o);
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return this.N;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return this.P;
    }

    public final void M0() {
        String link;
        String link2;
        String strM;
        String pixelClickUrl;
        LinkedHashMap linkedHashMapS = p0.s((Map) this.e2.getF87262a());
        int i2 = this.f59650m;
        int i3 = i2 + 1;
        linkedHashMapS.putAll(o0.b(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(i3))));
        GridItemOrdering gridItemOrdering = this.C;
        if (gridItemOrdering == null) {
            gridItemOrdering = GridItemOrdering.COLUMN_WISE;
        }
        GridItemOrdering gridItemOrdering2 = gridItemOrdering;
        BusinessLine businessLine = this.w;
        businessLine.getClass();
        gridItemOrdering2.getClass();
        in.swiggy.android.dovoucher.di.a.C(linkedHashMapS, this.B, businessLine, this.n, this.r, this.q, gridItemOrdering2, this.E);
        String str = this.A;
        if (str != null) {
            linkedHashMapS.putAll(o0.b(new Pair("order_id", str)));
        }
        GridImageItem gridImageItem = this.f59648k;
        ThirdPartyAdsTracker thirdPartyAdsTracker = gridImageItem.getThirdPartyAdsTracker();
        String str2 = this.C0;
        if (thirdPartyAdsTracker != null && (pixelClickUrl = thirdPartyAdsTracker.getPixelClickUrl()) != null) {
            in.swiggy.android.mxn_common.helpers.d dVar = this.p1;
            if (dVar == null) {
                Intrinsics.l("thirdPartyAdsTrackerManager");
                throw null;
            }
            dVar.b(pixelClickUrl, gridImageItem.getId(), str2);
        }
        Z0(linkedHashMapS);
        String str3 = this.f59649l;
        in.swiggy.android.listingkit.interfaces.c.d0(this, str3, null, linkedHashMapS, 6);
        if (Intrinsics.e(str2, "ux4-home-page")) {
            i2 = i3;
        }
        String link3 = gridImageItem.getAction().getLink();
        CTA action = gridImageItem.getAction();
        str2.getClass();
        action.getClass();
        String str4 = "&";
        if ((str2.equals("explore") || str2.equals("presearch")) && (((link = action.getLink()) != null && StringsKt.K(link, "swiggy://search", false)) || ((link2 = action.getLink()) != null && StringsKt.K(link2, "swiggy://explore", false)))) {
            if (link3 != null && !StringsKt.K(link3, "?", false)) {
                str4 = "?";
            }
            strM = defpackage.w.m(androidx.camera.camera2.internal.l.o(link3, str4), "randomTrackingId=", this.x);
        } else {
            strM = gridImageItem.getAction().getLink();
            if (strM == null) {
                strM = "";
            }
            if (StringsKt.K(strM, "SWIGGY_ONE", false)) {
                strM = com.airbnb.lottie.compose.a.n(strM.concat(!StringsKt.K(strM, "?", false) ? "?" : "&"), "source_widget_type=", str3, "&source_banner_id=", gridImageItem.getId());
            } else if (StringsKt.K(strM, "push_notification_resub", false)) {
                strM = androidx.camera.camera2.internal.l.p(strM, StringsKt.K(strM, "?", false) ? "&" : "?", "bannerId=", gridImageItem.getId());
            }
        }
        this.v.invoke(gridImageItem.getAction().getType(), in.swiggy.android.widget.grid.rxcards.view.di.b.K(i2, this.n + 1, strM), p0.e(new Pair(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.TRUE)), in.swiggy.android.widget.instamart.item.kit.a.a(businessLine, null, linkedHashMapS, str2));
        checkForRelevanceWidgetApplicable(gridImageItem.getAction().getType(), gridImageItem.getAction().getLink());
        in.swiggy.android.cappingsdk.b bVar = this.g1;
        if (bVar != null) {
            bVar.c(CappingMode.CLICK, x());
        } else {
            Intrinsics.l("frequencyCappingHelper");
            throw null;
        }
    }

    public final float P0(Float f2) {
        return com.google.android.play.core.appupdate.b.Q(f2 != null ? f2.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((in.swiggy.android.commons.utils.contextservice.b) this.s).f31949a);
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.f
    public final Haptic P2() {
        return Haptic.Weak;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    public final String Q0() {
        boolean z;
        boolean z2;
        if (this.w != BusinessLine.Dineout) {
            z = false;
        } else {
            in.swiggy.android.apputils.d0 d0Var = this.x1;
            if (d0Var == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            if (d0Var.i()) {
                z = true;
            } else {
                z = false;
            }
        }
        String imageId = this.f59648k.getImageId();
        if (z) {
            in.swiggy.android.apputils.d0 d0Var2 = this.x1;
            if (d0Var2 == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            if (d0Var2.h()) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        return ((in.swiggy.android.commons.utils.contextservice.b) this.s).w(this.p, this.o, this.w, imageId, this.b2, z, z2);
    }

    public final GridImageItem R0() {
        return this.f59648k;
    }

    public final void T0(GradientStyle gradientStyle, boolean z) {
        GradientDrawable.Orientation orientation;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.s;
        if (z) {
            this.y1.f(gradientStyle != null ? (int) in.swiggy.android.utils.k.e(gradientStyle.getHeight(), cVar) : 0);
        } else {
            this.A1.f(gradientStyle != null ? (int) in.swiggy.android.utils.k.e(gradientStyle.getHeight(), cVar) : 0);
        }
        List colors = gradientStyle != null ? gradientStyle.getColors() : null;
        Integer numValueOf = gradientStyle != null ? Integer.valueOf(gradientStyle.getAngle()) : null;
        ArrayList arrayList = new ArrayList();
        if (colors != null) {
            Iterator it = colors.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(com.facebook.appevents.internal.e.Q((String) it.next(), 0)));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == 1) {
            arrayList.add(arrayList.get(0));
        }
        int iIntValue = (((numValueOf != null ? numValueOf.intValue() : 270) % 360) + 360) % 360;
        if (iIntValue == 0) {
            orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        } else if (iIntValue == 45) {
            orientation = GradientDrawable.Orientation.BL_TR;
        } else if (iIntValue == 90) {
            orientation = GradientDrawable.Orientation.BOTTOM_TOP;
        } else if (iIntValue == 135) {
            orientation = GradientDrawable.Orientation.BR_TL;
        } else if (iIntValue == 180) {
            orientation = GradientDrawable.Orientation.RIGHT_LEFT;
        } else if (iIntValue == 225) {
            orientation = GradientDrawable.Orientation.TR_BL;
        } else if (iIntValue != 270) {
            orientation = iIntValue != 315 ? GradientDrawable.Orientation.LEFT_RIGHT : GradientDrawable.Orientation.TL_BR;
        } else {
            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        }
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, CollectionsKt.D0(arrayList));
        gradientDrawable.setShape(0);
        LayerDrawable layerDrawable = new LayerDrawable(new GradientDrawable[]{gradientDrawable});
        if (z) {
            this.C1.f(layerDrawable);
        } else {
            this.T1.f(layerDrawable);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return this.R;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return this.Q;
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.f
    public final boolean g2() {
        return this.V1.b;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return Integer.valueOf(this.n);
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        if (this.M || this.f59648k.getMediaInfoOverlay() == null || this.n != 0) {
            return;
        }
        this.M = true;
        C1(true);
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.C0;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.u;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public void m(Map map) {
        BusinessLine businessLine = BusinessLine.Instamart;
        boolean z = false;
        String str = this.b;
        BusinessLine businessLine2 = this.w;
        boolean z2 = businessLine2 != businessLine && (!this.f69577i || this.c1 || this.f69578j) && str != null && (StringsKt.T(str) ^ true);
        if (businessLine2 == businessLine && !this.f69577i) {
            z = true;
        }
        in.swiggy.android.analytics.interfaces.a aVar = this.u;
        int i2 = this.n;
        int i3 = this.f59650m;
        if (z2 || z) {
            Map map2 = (Map) this.e2.getF87262a();
            if (map != null) {
                map2.putAll(map);
            }
            map2.putAll(o0.b(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(i3 + 1))));
            GridItemOrdering gridItemOrdering = this.C;
            if (gridItemOrdering == null) {
                gridItemOrdering = GridItemOrdering.COLUMN_WISE;
            }
            GridItemOrdering gridItemOrdering2 = gridItemOrdering;
            businessLine2.getClass();
            gridItemOrdering2.getClass();
            in.swiggy.android.dovoucher.di.a.C(map2, this.B, businessLine2, this.n, this.r, this.q, gridItemOrdering2, this.E);
            String str2 = str == null ? "-" : str;
            String str3 = this.f69571c;
            String str4 = str3 == null ? "-" : str3;
            int i4 = i2 + 1;
            String str5 = this.f69572d;
            aVar.a(this.u.s(this.C0, str2, str4, i4, str5 == null ? "-" : str5, map2));
            this.f69577i = true;
        }
        AnalyticsData analyticsData = this.K;
        String impressionObjectName = analyticsData != null ? analyticsData.getImpressionObjectName() : null;
        if (i2 != 0 || this.L || impressionObjectName == null || StringsKt.T(impressionObjectName)) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> extraData = analyticsData.getExtraData();
        if (extraData != null) {
            linkedHashMap.putAll(extraData);
        }
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        int iIntValue = i3 + 1;
        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(iIntValue));
        String screenName = analyticsData.getScreenName();
        if (StringsKt.T(screenName)) {
            screenName = this.C0;
        }
        String str6 = screenName;
        String value = analyticsData.getValue();
        String str7 = value == null ? "-" : value;
        Integer position = analyticsData.getPosition();
        if (position != null) {
            iIntValue = position.intValue() + 1;
        }
        int i5 = iIntValue;
        String context = analyticsData.getContext();
        aVar.a(this.u.s(str6, impressionObjectName, str7, i5, context == null ? "-" : context, linkedHashMap));
        this.L = true;
    }

    @Override // in.swiggy.dls.componentkit.scenes.b
    public final ThemeType n0() {
        return (ThemeType) this.A0.getF87262a();
    }

    @Override // in.swiggy.dls.componentkit.scenes.b
    public final ObservableField o0() {
        return this.p0;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.O;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.b
    public final in.swiggy.android.cappingsdk.a x() {
        GridImageItem gridImageItem = this.f59648k;
        String id = gridImageItem.getId();
        String entityType = gridImageItem.getEntityType();
        if (entityType == null) {
            entityType = "";
        }
        return new in.swiggy.android.cappingsdk.a(id, entityType, gridImageItem.getFrequencyCapping(), false);
    }
}
