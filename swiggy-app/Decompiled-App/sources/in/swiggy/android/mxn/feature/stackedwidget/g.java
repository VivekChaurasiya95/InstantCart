package in.swiggy.android.mxn.feature.stackedwidget;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.pager.h0;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.mxn.grid.viewmodels.w;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DineoutRestaurantSection;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.feature.home.model.stackedwidget.CtaType;
import in.swiggy.android.tejas.feature.home.model.stackedwidget.TabType;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.widget.commons.grid.GridLayoutOrientation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.feature.home.stackedwidget.d, in.swiggy.android.imCart.listeners.b, in.swiggy.android.imCart.listeners.n, in.swiggy.android.giftingCartKit.interfaces.a {
    public final in.swiggy.android.commons.utils.a A;
    public final in.swiggy.android.listingkit.rv.b A0;
    public final ObservableInt A1;
    public final in.swiggy.android.commonsui.lifecycle.a B;
    public final ThemeCategories C;
    public float C0;
    public final ObservableBoolean C1;
    public final in.swiggy.android.commonsui.utils.dls.a D;
    public final boolean E;
    public final boolean F;
    public boolean G;
    public StackedContainerViewModel$LazyLoadingState H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final boolean O;
    public final ThemeType P;
    public int Q;
    public int R;
    public in.swiggy.android.widget.commons.grid.a S;
    public GridLayoutOrientation T;
    public in.swiggy.android.mxn.feature.stackedwidget.cta.a T1;
    public final in.swiggy.android.feature.home.stackedwidget.c U;
    public final Lazy U1;
    public final ObservableInt V;
    public final Lazy V1;
    public final ObservableInt W;
    public boolean W1;
    public final String X;
    public final Lazy X1;
    public boolean Y;
    public final Lazy Y1;
    public boolean Z;
    public final Lazy Z1;
    public boolean a2;
    public final in.swiggy.android.feature.scenes.viewmodel.a b2;
    public final ObservableBoolean c0;
    public boolean c1;
    public final in.swiggy.android.dls.titleBar.delegate.f c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.stackedwidget.e f59156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f59157e;
    public final Lazy e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f59158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f59159g;
    public final Lazy g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.stackedwidget.g f59160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.mxn.grid.basevm.f f59161i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f59162j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f59163k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f59164l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59165m;
    public final AnalyticsData n;
    public final n o;
    public final dagger.b p;
    public final ObservableArrayList p0;
    public final boolean p1;
    public final BusinessLine q;
    public final IFeatureFlags r;
    public final in.swiggy.android.mxn_common.helpers.d s;
    public final in.swiggy.android.analytics.gtm.c t;
    public final in.swiggy.android.imCart.listeners.l u;
    public final Function0 v;
    public final in.swiggy.android.differentialapps.b w;
    public final in.swiggy.android.viewmodelfactoryutils.b x;
    public in.swiggy.android.tejas.feature.home.model.stackedwidget.a x1;
    public final in.swiggy.android.listingkit.handlers.c y;
    public final Lazy y1;
    public final in.swiggy.android.mxn.grid.nativemxn.j z;

    public g(in.swiggy.android.tejas.feature.home.model.stackedwidget.e eVar, String str, String str2, String str3, in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar, in.swiggy.android.mxn.grid.basevm.f fVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.analytics.interfaces.a aVar, AnalyticsData analyticsData, n nVar, dagger.b bVar, BusinessLine businessLine, IFeatureFlags iFeatureFlags, in.swiggy.android.mxn_common.helpers.d dVar, in.swiggy.android.analytics.gtm.c cVar2, in.swiggy.android.imCart.listeners.l lVar, Function0 function0, in.swiggy.android.differentialapps.b bVar2, in.swiggy.android.viewmodelfactoryutils.b bVar3, in.swiggy.android.listingkit.handlers.c cVar3, in.swiggy.android.mxn.grid.nativemxn.j jVar, in.swiggy.android.commons.utils.a aVar2, in.swiggy.android.commonsui.lifecycle.a aVar3, ThemeCategories themeCategories, in.swiggy.android.commonsui.utils.dls.a aVar4, boolean z, boolean z2) {
        String title;
        eVar.getClass();
        str.getClass();
        str3.getClass();
        gVar.getClass();
        fVar.getClass();
        cVar.getClass();
        kVar.getClass();
        kVar2.getClass();
        aVar.getClass();
        bVar.getClass();
        businessLine.getClass();
        dVar.getClass();
        lVar.getClass();
        bVar3.getClass();
        jVar.getClass();
        aVar2.getClass();
        this.f59156d = eVar;
        this.f59157e = str;
        this.f59158f = str2;
        this.f59159g = str3;
        this.f59160h = gVar;
        this.f59161i = fVar;
        this.f59162j = cVar;
        this.f59163k = kVar;
        this.f59164l = kVar2;
        this.f59165m = aVar;
        this.n = analyticsData;
        this.o = nVar;
        this.p = bVar;
        this.q = businessLine;
        this.r = iFeatureFlags;
        this.s = dVar;
        this.t = cVar2;
        this.u = lVar;
        this.v = function0;
        this.w = bVar2;
        this.x = bVar3;
        this.y = cVar3;
        this.z = jVar;
        this.A = aVar2;
        this.B = aVar3;
        this.C = themeCategories;
        this.D = aVar4;
        this.E = z;
        this.F = z2;
        this.H = StackedContainerViewModel$LazyLoadingState.EMPTY;
        Padding containerPadding = gVar.e().getContainerStyle().getContainerPadding();
        float top = containerPadding.getTop();
        Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a;
        this.I = com.google.android.play.core.appupdate.b.Q(top, context);
        this.J = com.google.android.play.core.appupdate.b.Q(containerPadding.getBottom(), context);
        this.K = com.google.android.play.core.appupdate.b.Q(gVar.e().getLineSpacing(), context);
        this.L = com.google.android.play.core.appupdate.b.Q(containerPadding.getLeft(), context);
        this.M = com.google.android.play.core.appupdate.b.Q(containerPadding.getRight(), context);
        this.N = com.google.android.play.core.appupdate.b.Q(gVar.e().getItemSpacing(), context);
        BusinessLine businessLine2 = BusinessLine.Dineout;
        char c2 = 1;
        final int i2 = 0;
        this.O = businessLine == businessLine2 && gVar.h() && (gVar.c() instanceof DineoutRestaurantSection) && eVar.a().m().e() == TabType.TAB_TYPE_CUSTOM_SIZE_IMAGE_WITH_TEXT_BELOW;
        this.P = businessLine == businessLine2 ? nVar.N : ThemeType.THEME_TYPE_LIGHT;
        this.Q = gVar.e().getRows();
        this.R = gVar.e().getColumns();
        this.T = GridLayoutOrientation.DEFAULT;
        this.U = new in.swiggy.android.feature.home.stackedwidget.c(this);
        this.V = new ObservableInt(0);
        this.W = new ObservableInt(0);
        GridWidgetItem gridWidgetItemC = gVar.c();
        gridWidgetItemC.getClass();
        this.X = gridWidgetItemC instanceof in.swiggy.android.tejas.feature.home.grid.model.favourite.b ? ((in.swiggy.android.tejas.feature.home.grid.model.favourite.b) gridWidgetItemC).getCollectionId() : null;
        this.Y = true;
        this.c0 = new ObservableBoolean(false);
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.p0 = observableArrayList;
        this.A0 = new in.swiggy.android.listingkit.rv.b(observableArrayList);
        final char c3 = c2 == true ? 1 : 0;
        this.e1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.c
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String title2;
                TextStyleV2 textStyleV2L0;
                TextStyleV2 textStyleV2L1;
                Integer subtitleTopPadding;
                LabelFont subtitleTypography;
                DlsFontV2 dlsFontV2B0;
                LabelFont titleTypography;
                DlsFontV2 dlsFontV2B1;
                Padding padding;
                Padding padding2;
                Padding padding3;
                Padding padding4;
                in.swiggy.android.commonsui.utils.dls.a aVar5;
                in.swiggy.android.mxn.feature.stackedwidget.cta.a aVar6;
                int i3 = c3;
                String str4 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                i = 0;
                int i4 = 0;
                g gVar2 = this.b;
                switch (i3) {
                    case 0:
                        return com.airbnb.lottie.compose.a.i(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, gVar2.r.getValue("android_stacked_widget_parallax_enabled_v2"), false);
                    case 1:
                        AnalyticsData analyticsData2 = gVar2.n;
                        Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData != null && !extraData.isEmpty()) {
                            if (analyticsData2 != null) {
                                return analyticsData2.getExtraData();
                            }
                            return null;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar7 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = gVar2.f59156d.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String str5 = gVar2.f59157e;
                        aVar7.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, str5);
                    case 2:
                        IFeatureFlags iFeatureFlags2 = gVar2.r;
                        iFeatureFlags2.getClass();
                        String value = iFeatureFlags2.getValue("im_pdp_ard_changes");
                        if (value != null) {
                            str4 = value;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(str4, false));
                    case 3:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar3 = gVar2.f59160h;
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = gVar2.f59162j;
                        GridHeaderData gridHeaderDataD = gVar3.d();
                        if (gridHeaderDataD == null || (title2 = gridHeaderDataD.getTitle()) == null || title2.length() == 0) {
                            return null;
                        }
                        HeaderStyling headerStyling = gridHeaderDataD.getHeaderStyling();
                        Context context2 = ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a;
                        int iQ = com.google.android.play.core.appupdate.b.Q(16.0f, context2);
                        String subtitlePrefixIcon = gridHeaderDataD.getSubtitlePrefixIcon();
                        if (subtitlePrefixIcon != null && (aVar5 = gVar2.D) != null) {
                            aVar5.b(iQ, iQ, subtitlePrefixIcon);
                        }
                        String title3 = gridHeaderDataD.getTitle();
                        String str6 = title3 == null ? "" : title3;
                        String subtitle = gridHeaderDataD.getSubtitle();
                        String str7 = subtitle == null ? "" : subtitle;
                        CTA action = gridHeaderDataD.getAction();
                        String text = action != null ? action.getText() : null;
                        String str8 = text == null ? "" : text;
                        CTA action2 = gridHeaderDataD.getAction();
                        String text2 = action2 != null ? action2.getText() : null;
                        boolean z3 = !(text2 == null || text2.length() == 0);
                        float bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        float fQ = com.google.android.play.core.appupdate.b.Q((headerStyling == null || (padding4 = headerStyling.getPadding()) == null) ? 0.0f : padding4.getLeft(), context2);
                        float fQ2 = com.google.android.play.core.appupdate.b.Q((headerStyling == null || (padding3 = headerStyling.getPadding()) == null) ? 0.0f : padding3.getTop(), context2);
                        float fQ3 = com.google.android.play.core.appupdate.b.Q((headerStyling == null || (padding2 = headerStyling.getPadding()) == null) ? 0.0f : padding2.getRight(), context2);
                        if (headerStyling != null && (padding = headerStyling.getPadding()) != null) {
                            bottom = padding.getBottom();
                        }
                        float fQ4 = com.google.android.play.core.appupdate.b.Q(bottom, context2);
                        TextColor textColorC = in.swiggy.android.dlsutils.e.c(headerStyling != null ? headerStyling.getTitleColor() : null, "text_color_highest_emphasis");
                        TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(headerStyling != null ? headerStyling.getSubtitleColor() : null, "text_color_med_emphasis");
                        if (headerStyling == null || (titleTypography = headerStyling.getTitleTypography()) == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(titleTypography, null)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1)) == null) {
                            textStyleV2L0 = TextStyleV2.BODY1_NEUTRAL_BOLD;
                        }
                        TextStyleV2 textStyleV2 = textStyleV2L0;
                        if (headerStyling == null || (subtitleTypography = headerStyling.getSubtitleTypography()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(subtitleTypography, null)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                            textStyleV2L1 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                        }
                        return new in.swiggy.android.mxn.feature.stackedwidget.header.a(str6, str7, str8, z3, new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(11, gridHeaderDataD, gVar2), fQ, fQ2, fQ3, fQ4, textColorC, textColorC2, textStyleV2, textStyleV2L1, com.google.android.play.core.appupdate.b.Q((headerStyling == null || (subtitleTopPadding = headerStyling.getSubtitleTopPadding()) == null) ? 2 : subtitleTopPadding.intValue(), context2), headerStyling != null ? headerStyling.getShowSeparator() : false);
                    case 4:
                        return gVar2.F ? new in.swiggy.android.dash.timeline.list.viewModel.l(gVar2, 5) : new in.swiggy.android.instamart_widgets.featuredproducts.k(gVar2, gVar2.q, ((Boolean) gVar2.g1.getF87262a()).booleanValue(), gVar2.B);
                    case 5:
                        if (gVar2.W3() && (aVar6 = gVar2.T1) != null) {
                            i4 = aVar6.K;
                        }
                        return Integer.valueOf(i4);
                    case 6:
                        gVar2.Y3();
                        in.swiggy.android.widget.commons.grid.a aVar8 = gVar2.S;
                        return Integer.valueOf(((Number) gVar2.V1.getF87262a()).intValue() + (aVar8 != null ? aVar8.o() : 0) + gVar2.I + gVar2.J + gVar2.K);
                    default:
                        return new in.swiggy.android.instamart_widgets_kit.usecase.a(in.swiggy.android.widget.multisizemxn.item.n.L(gVar2.r, gVar2.p0));
                }
            }
        });
        final int i3 = 2;
        this.g1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.c
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String title2;
                TextStyleV2 textStyleV2L0;
                TextStyleV2 textStyleV2L1;
                Integer subtitleTopPadding;
                LabelFont subtitleTypography;
                DlsFontV2 dlsFontV2B0;
                LabelFont titleTypography;
                DlsFontV2 dlsFontV2B1;
                Padding padding;
                Padding padding2;
                Padding padding3;
                Padding padding4;
                in.swiggy.android.commonsui.utils.dls.a aVar5;
                in.swiggy.android.mxn.feature.stackedwidget.cta.a aVar6;
                int i4 = i3;
                String str4 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                i4 = 0;
                int i5 = 0;
                g gVar2 = this.b;
                switch (i4) {
                    case 0:
                        return com.airbnb.lottie.compose.a.i(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, gVar2.r.getValue("android_stacked_widget_parallax_enabled_v2"), false);
                    case 1:
                        AnalyticsData analyticsData2 = gVar2.n;
                        Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData != null && !extraData.isEmpty()) {
                            if (analyticsData2 != null) {
                                return analyticsData2.getExtraData();
                            }
                            return null;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar7 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = gVar2.f59156d.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String str5 = gVar2.f59157e;
                        aVar7.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, str5);
                    case 2:
                        IFeatureFlags iFeatureFlags2 = gVar2.r;
                        iFeatureFlags2.getClass();
                        String value = iFeatureFlags2.getValue("im_pdp_ard_changes");
                        if (value != null) {
                            str4 = value;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(str4, false));
                    case 3:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar3 = gVar2.f59160h;
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = gVar2.f59162j;
                        GridHeaderData gridHeaderDataD = gVar3.d();
                        if (gridHeaderDataD == null || (title2 = gridHeaderDataD.getTitle()) == null || title2.length() == 0) {
                            return null;
                        }
                        HeaderStyling headerStyling = gridHeaderDataD.getHeaderStyling();
                        Context context2 = ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a;
                        int iQ = com.google.android.play.core.appupdate.b.Q(16.0f, context2);
                        String subtitlePrefixIcon = gridHeaderDataD.getSubtitlePrefixIcon();
                        if (subtitlePrefixIcon != null && (aVar5 = gVar2.D) != null) {
                            aVar5.b(iQ, iQ, subtitlePrefixIcon);
                        }
                        String title3 = gridHeaderDataD.getTitle();
                        String str6 = title3 == null ? "" : title3;
                        String subtitle = gridHeaderDataD.getSubtitle();
                        String str7 = subtitle == null ? "" : subtitle;
                        CTA action = gridHeaderDataD.getAction();
                        String text = action != null ? action.getText() : null;
                        String str8 = text == null ? "" : text;
                        CTA action2 = gridHeaderDataD.getAction();
                        String text2 = action2 != null ? action2.getText() : null;
                        boolean z3 = !(text2 == null || text2.length() == 0);
                        float bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        float fQ = com.google.android.play.core.appupdate.b.Q((headerStyling == null || (padding4 = headerStyling.getPadding()) == null) ? 0.0f : padding4.getLeft(), context2);
                        float fQ2 = com.google.android.play.core.appupdate.b.Q((headerStyling == null || (padding3 = headerStyling.getPadding()) == null) ? 0.0f : padding3.getTop(), context2);
                        float fQ3 = com.google.android.play.core.appupdate.b.Q((headerStyling == null || (padding2 = headerStyling.getPadding()) == null) ? 0.0f : padding2.getRight(), context2);
                        if (headerStyling != null && (padding = headerStyling.getPadding()) != null) {
                            bottom = padding.getBottom();
                        }
                        float fQ4 = com.google.android.play.core.appupdate.b.Q(bottom, context2);
                        TextColor textColorC = in.swiggy.android.dlsutils.e.c(headerStyling != null ? headerStyling.getTitleColor() : null, "text_color_highest_emphasis");
                        TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(headerStyling != null ? headerStyling.getSubtitleColor() : null, "text_color_med_emphasis");
                        if (headerStyling == null || (titleTypography = headerStyling.getTitleTypography()) == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(titleTypography, null)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1)) == null) {
                            textStyleV2L0 = TextStyleV2.BODY1_NEUTRAL_BOLD;
                        }
                        TextStyleV2 textStyleV2 = textStyleV2L0;
                        if (headerStyling == null || (subtitleTypography = headerStyling.getSubtitleTypography()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(subtitleTypography, null)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                            textStyleV2L1 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                        }
                        return new in.swiggy.android.mxn.feature.stackedwidget.header.a(str6, str7, str8, z3, new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(11, gridHeaderDataD, gVar2), fQ, fQ2, fQ3, fQ4, textColorC, textColorC2, textStyleV2, textStyleV2L1, com.google.android.play.core.appupdate.b.Q((headerStyling == null || (subtitleTopPadding = headerStyling.getSubtitleTopPadding()) == null) ? 2 : subtitleTopPadding.intValue(), context2), headerStyling != null ? headerStyling.getShowSeparator() : false);
                    case 4:
                        return gVar2.F ? new in.swiggy.android.dash.timeline.list.viewModel.l(gVar2, 5) : new in.swiggy.android.instamart_widgets.featuredproducts.k(gVar2, gVar2.q, ((Boolean) gVar2.g1.getF87262a()).booleanValue(), gVar2.B);
                    case 5:
                        if (gVar2.W3() && (aVar6 = gVar2.T1) != null) {
                            i5 = aVar6.K;
                        }
                        return Integer.valueOf(i5);
                    case 6:
                        gVar2.Y3();
                        in.swiggy.android.widget.commons.grid.a aVar8 = gVar2.S;
                        return Integer.valueOf(((Number) gVar2.V1.getF87262a()).intValue() + (aVar8 != null ? aVar8.o() : 0) + gVar2.I + gVar2.J + gVar2.K);
                    default:
                        return new in.swiggy.android.instamart_widgets_kit.usecase.a(in.swiggy.android.widget.multisizemxn.item.n.L(gVar2.r, gVar2.p0));
                }
            }
        });
        GridHeaderData gridHeaderDataD = gVar.d();
        this.p1 = (gridHeaderDataD == null || (title = gridHeaderDataD.getTitle()) == null || title.length() == 0) ? false : true;
        this.x1 = gVar.b();
        final int i4 = 3;
        this.y1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.c
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String title2;
                TextStyleV2 textStyleV2L0;
                TextStyleV2 textStyleV2L1;
                Integer subtitleTopPadding;
                LabelFont subtitleTypography;
                DlsFontV2 dlsFontV2B0;
                LabelFont titleTypography;
                DlsFontV2 dlsFontV2B1;
                Padding padding;
                Padding padding2;
                Padding padding3;
                Padding padding4;
                in.swiggy.android.commonsui.utils.dls.a aVar5;
                in.swiggy.android.mxn.feature.stackedwidget.cta.a aVar6;
                int i5 = i4;
                String str4 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                i5 = 0;
                int i6 = 0;
                g gVar2 = this.b;
                switch (i5) {
                    case 0:
                        return com.airbnb.lottie.compose.a.i(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, gVar2.r.getValue("android_stacked_widget_parallax_enabled_v2"), false);
                    case 1:
                        AnalyticsData analyticsData2 = gVar2.n;
                        Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData != null && !extraData.isEmpty()) {
                            if (analyticsData2 != null) {
                                return analyticsData2.getExtraData();
                            }
                            return null;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar7 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = gVar2.f59156d.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String str5 = gVar2.f59157e;
                        aVar7.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, str5);
                    case 2:
                        IFeatureFlags iFeatureFlags2 = gVar2.r;
                        iFeatureFlags2.getClass();
                        String value = iFeatureFlags2.getValue("im_pdp_ard_changes");
                        if (value != null) {
                            str4 = value;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(str4, false));
                    case 3:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar3 = gVar2.f59160h;
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = gVar2.f59162j;
                        GridHeaderData gridHeaderDataD2 = gVar3.d();
                        if (gridHeaderDataD2 == null || (title2 = gridHeaderDataD2.getTitle()) == null || title2.length() == 0) {
                            return null;
                        }
                        HeaderStyling headerStyling = gridHeaderDataD2.getHeaderStyling();
                        Context context2 = ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a;
                        int iQ = com.google.android.play.core.appupdate.b.Q(16.0f, context2);
                        String subtitlePrefixIcon = gridHeaderDataD2.getSubtitlePrefixIcon();
                        if (subtitlePrefixIcon != null && (aVar5 = gVar2.D) != null) {
                            aVar5.b(iQ, iQ, subtitlePrefixIcon);
                        }
                        String title3 = gridHeaderDataD2.getTitle();
                        String str6 = title3 == null ? "" : title3;
                        String subtitle = gridHeaderDataD2.getSubtitle();
                        String str7 = subtitle == null ? "" : subtitle;
                        CTA action = gridHeaderDataD2.getAction();
                        String text = action != null ? action.getText() : null;
                        String str8 = text == null ? "" : text;
                        CTA action2 = gridHeaderDataD2.getAction();
                        String text2 = action2 != null ? action2.getText() : null;
                        boolean z3 = !(text2 == null || text2.length() == 0);
                        float bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        float fQ = com.google.android.play.core.appupdate.b.Q((headerStyling == null || (padding4 = headerStyling.getPadding()) == null) ? 0.0f : padding4.getLeft(), context2);
                        float fQ2 = com.google.android.play.core.appupdate.b.Q((headerStyling == null || (padding3 = headerStyling.getPadding()) == null) ? 0.0f : padding3.getTop(), context2);
                        float fQ3 = com.google.android.play.core.appupdate.b.Q((headerStyling == null || (padding2 = headerStyling.getPadding()) == null) ? 0.0f : padding2.getRight(), context2);
                        if (headerStyling != null && (padding = headerStyling.getPadding()) != null) {
                            bottom = padding.getBottom();
                        }
                        float fQ4 = com.google.android.play.core.appupdate.b.Q(bottom, context2);
                        TextColor textColorC = in.swiggy.android.dlsutils.e.c(headerStyling != null ? headerStyling.getTitleColor() : null, "text_color_highest_emphasis");
                        TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(headerStyling != null ? headerStyling.getSubtitleColor() : null, "text_color_med_emphasis");
                        if (headerStyling == null || (titleTypography = headerStyling.getTitleTypography()) == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(titleTypography, null)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1)) == null) {
                            textStyleV2L0 = TextStyleV2.BODY1_NEUTRAL_BOLD;
                        }
                        TextStyleV2 textStyleV2 = textStyleV2L0;
                        if (headerStyling == null || (subtitleTypography = headerStyling.getSubtitleTypography()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(subtitleTypography, null)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                            textStyleV2L1 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                        }
                        return new in.swiggy.android.mxn.feature.stackedwidget.header.a(str6, str7, str8, z3, new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(11, gridHeaderDataD2, gVar2), fQ, fQ2, fQ3, fQ4, textColorC, textColorC2, textStyleV2, textStyleV2L1, com.google.android.play.core.appupdate.b.Q((headerStyling == null || (subtitleTopPadding = headerStyling.getSubtitleTopPadding()) == null) ? 2 : subtitleTopPadding.intValue(), context2), headerStyling != null ? headerStyling.getShowSeparator() : false);
                    case 4:
                        return gVar2.F ? new in.swiggy.android.dash.timeline.list.viewModel.l(gVar2, 5) : new in.swiggy.android.instamart_widgets.featuredproducts.k(gVar2, gVar2.q, ((Boolean) gVar2.g1.getF87262a()).booleanValue(), gVar2.B);
                    case 5:
                        if (gVar2.W3() && (aVar6 = gVar2.T1) != null) {
                            i6 = aVar6.K;
                        }
                        return Integer.valueOf(i6);
                    case 6:
                        gVar2.Y3();
                        in.swiggy.android.widget.commons.grid.a aVar8 = gVar2.S;
                        return Integer.valueOf(((Number) gVar2.V1.getF87262a()).intValue() + (aVar8 != null ? aVar8.o() : 0) + gVar2.I + gVar2.J + gVar2.K);
                    default:
                        return new in.swiggy.android.instamart_widgets_kit.usecase.a(in.swiggy.android.widget.multisizemxn.item.n.L(gVar2.r, gVar2.p0));
                }
            }
        });
        this.A1 = new ObservableInt(W3() ? 0 : 8);
        this.C1 = new ObservableBoolean(false);
        this.T1 = S3(this.x1);
        final int i5 = 4;
        this.U1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.c
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String title2;
                TextStyleV2 textStyleV2L0;
                TextStyleV2 textStyleV2L1;
                Integer subtitleTopPadding;
                LabelFont subtitleTypography;
                DlsFontV2 dlsFontV2B0;
                LabelFont titleTypography;
                DlsFontV2 dlsFontV2B1;
                Padding padding;
                Padding padding2;
                Padding padding3;
                Padding padding4;
                in.swiggy.android.commonsui.utils.dls.a aVar5;
                in.swiggy.android.mxn.feature.stackedwidget.cta.a aVar6;
                int i6 = i5;
                String str4 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                i6 = 0;
                int i7 = 0;
                g gVar2 = this.b;
                switch (i6) {
                    case 0:
                        return com.airbnb.lottie.compose.a.i(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, gVar2.r.getValue("android_stacked_widget_parallax_enabled_v2"), false);
                    case 1:
                        AnalyticsData analyticsData2 = gVar2.n;
                        Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData != null && !extraData.isEmpty()) {
                            if (analyticsData2 != null) {
                                return analyticsData2.getExtraData();
                            }
                            return null;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar7 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = gVar2.f59156d.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String str5 = gVar2.f59157e;
                        aVar7.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, str5);
                    case 2:
                        IFeatureFlags iFeatureFlags2 = gVar2.r;
                        iFeatureFlags2.getClass();
                        String value = iFeatureFlags2.getValue("im_pdp_ard_changes");
                        if (value != null) {
                            str4 = value;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(str4, false));
                    case 3:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar3 = gVar2.f59160h;
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = gVar2.f59162j;
                        GridHeaderData gridHeaderDataD2 = gVar3.d();
                        if (gridHeaderDataD2 == null || (title2 = gridHeaderDataD2.getTitle()) == null || title2.length() == 0) {
                            return null;
                        }
                        HeaderStyling headerStyling = gridHeaderDataD2.getHeaderStyling();
                        Context context2 = ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a;
                        int iQ = com.google.android.play.core.appupdate.b.Q(16.0f, context2);
                        String subtitlePrefixIcon = gridHeaderDataD2.getSubtitlePrefixIcon();
                        if (subtitlePrefixIcon != null && (aVar5 = gVar2.D) != null) {
                            aVar5.b(iQ, iQ, subtitlePrefixIcon);
                        }
                        String title3 = gridHeaderDataD2.getTitle();
                        String str6 = title3 == null ? "" : title3;
                        String subtitle = gridHeaderDataD2.getSubtitle();
                        String str7 = subtitle == null ? "" : subtitle;
                        CTA action = gridHeaderDataD2.getAction();
                        String text = action != null ? action.getText() : null;
                        String str8 = text == null ? "" : text;
                        CTA action2 = gridHeaderDataD2.getAction();
                        String text2 = action2 != null ? action2.getText() : null;
                        boolean z3 = !(text2 == null || text2.length() == 0);
                        float bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        float fQ = com.google.android.play.core.appupdate.b.Q((headerStyling == null || (padding4 = headerStyling.getPadding()) == null) ? 0.0f : padding4.getLeft(), context2);
                        float fQ2 = com.google.android.play.core.appupdate.b.Q((headerStyling == null || (padding3 = headerStyling.getPadding()) == null) ? 0.0f : padding3.getTop(), context2);
                        float fQ3 = com.google.android.play.core.appupdate.b.Q((headerStyling == null || (padding2 = headerStyling.getPadding()) == null) ? 0.0f : padding2.getRight(), context2);
                        if (headerStyling != null && (padding = headerStyling.getPadding()) != null) {
                            bottom = padding.getBottom();
                        }
                        float fQ4 = com.google.android.play.core.appupdate.b.Q(bottom, context2);
                        TextColor textColorC = in.swiggy.android.dlsutils.e.c(headerStyling != null ? headerStyling.getTitleColor() : null, "text_color_highest_emphasis");
                        TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(headerStyling != null ? headerStyling.getSubtitleColor() : null, "text_color_med_emphasis");
                        if (headerStyling == null || (titleTypography = headerStyling.getTitleTypography()) == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(titleTypography, null)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1)) == null) {
                            textStyleV2L0 = TextStyleV2.BODY1_NEUTRAL_BOLD;
                        }
                        TextStyleV2 textStyleV2 = textStyleV2L0;
                        if (headerStyling == null || (subtitleTypography = headerStyling.getSubtitleTypography()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(subtitleTypography, null)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                            textStyleV2L1 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                        }
                        return new in.swiggy.android.mxn.feature.stackedwidget.header.a(str6, str7, str8, z3, new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(11, gridHeaderDataD2, gVar2), fQ, fQ2, fQ3, fQ4, textColorC, textColorC2, textStyleV2, textStyleV2L1, com.google.android.play.core.appupdate.b.Q((headerStyling == null || (subtitleTopPadding = headerStyling.getSubtitleTopPadding()) == null) ? 2 : subtitleTopPadding.intValue(), context2), headerStyling != null ? headerStyling.getShowSeparator() : false);
                    case 4:
                        return gVar2.F ? new in.swiggy.android.dash.timeline.list.viewModel.l(gVar2, 5) : new in.swiggy.android.instamart_widgets.featuredproducts.k(gVar2, gVar2.q, ((Boolean) gVar2.g1.getF87262a()).booleanValue(), gVar2.B);
                    case 5:
                        if (gVar2.W3() && (aVar6 = gVar2.T1) != null) {
                            i7 = aVar6.K;
                        }
                        return Integer.valueOf(i7);
                    case 6:
                        gVar2.Y3();
                        in.swiggy.android.widget.commons.grid.a aVar8 = gVar2.S;
                        return Integer.valueOf(((Number) gVar2.V1.getF87262a()).intValue() + (aVar8 != null ? aVar8.o() : 0) + gVar2.I + gVar2.J + gVar2.K);
                    default:
                        return new in.swiggy.android.instamart_widgets_kit.usecase.a(in.swiggy.android.widget.multisizemxn.item.n.L(gVar2.r, gVar2.p0));
                }
            }
        });
        final int i6 = 5;
        this.V1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.c
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String title2;
                TextStyleV2 textStyleV2L0;
                TextStyleV2 textStyleV2L1;
                Integer subtitleTopPadding;
                LabelFont subtitleTypography;
                DlsFontV2 dlsFontV2B0;
                LabelFont titleTypography;
                DlsFontV2 dlsFontV2B1;
                Padding padding;
                Padding padding2;
                Padding padding3;
                Padding padding4;
                in.swiggy.android.commonsui.utils.dls.a aVar5;
                in.swiggy.android.mxn.feature.stackedwidget.cta.a aVar6;
                int i7 = i6;
                String str4 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                i7 = 0;
                int i8 = 0;
                g gVar2 = this.b;
                switch (i7) {
                    case 0:
                        return com.airbnb.lottie.compose.a.i(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, gVar2.r.getValue("android_stacked_widget_parallax_enabled_v2"), false);
                    case 1:
                        AnalyticsData analyticsData2 = gVar2.n;
                        Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData != null && !extraData.isEmpty()) {
                            if (analyticsData2 != null) {
                                return analyticsData2.getExtraData();
                            }
                            return null;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar7 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = gVar2.f59156d.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String str5 = gVar2.f59157e;
                        aVar7.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, str5);
                    case 2:
                        IFeatureFlags iFeatureFlags2 = gVar2.r;
                        iFeatureFlags2.getClass();
                        String value = iFeatureFlags2.getValue("im_pdp_ard_changes");
                        if (value != null) {
                            str4 = value;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(str4, false));
                    case 3:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar3 = gVar2.f59160h;
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = gVar2.f59162j;
                        GridHeaderData gridHeaderDataD2 = gVar3.d();
                        if (gridHeaderDataD2 == null || (title2 = gridHeaderDataD2.getTitle()) == null || title2.length() == 0) {
                            return null;
                        }
                        HeaderStyling headerStyling = gridHeaderDataD2.getHeaderStyling();
                        Context context2 = ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a;
                        int iQ = com.google.android.play.core.appupdate.b.Q(16.0f, context2);
                        String subtitlePrefixIcon = gridHeaderDataD2.getSubtitlePrefixIcon();
                        if (subtitlePrefixIcon != null && (aVar5 = gVar2.D) != null) {
                            aVar5.b(iQ, iQ, subtitlePrefixIcon);
                        }
                        String title3 = gridHeaderDataD2.getTitle();
                        String str6 = title3 == null ? "" : title3;
                        String subtitle = gridHeaderDataD2.getSubtitle();
                        String str7 = subtitle == null ? "" : subtitle;
                        CTA action = gridHeaderDataD2.getAction();
                        String text = action != null ? action.getText() : null;
                        String str8 = text == null ? "" : text;
                        CTA action2 = gridHeaderDataD2.getAction();
                        String text2 = action2 != null ? action2.getText() : null;
                        boolean z3 = !(text2 == null || text2.length() == 0);
                        float bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        float fQ = com.google.android.play.core.appupdate.b.Q((headerStyling == null || (padding4 = headerStyling.getPadding()) == null) ? 0.0f : padding4.getLeft(), context2);
                        float fQ2 = com.google.android.play.core.appupdate.b.Q((headerStyling == null || (padding3 = headerStyling.getPadding()) == null) ? 0.0f : padding3.getTop(), context2);
                        float fQ3 = com.google.android.play.core.appupdate.b.Q((headerStyling == null || (padding2 = headerStyling.getPadding()) == null) ? 0.0f : padding2.getRight(), context2);
                        if (headerStyling != null && (padding = headerStyling.getPadding()) != null) {
                            bottom = padding.getBottom();
                        }
                        float fQ4 = com.google.android.play.core.appupdate.b.Q(bottom, context2);
                        TextColor textColorC = in.swiggy.android.dlsutils.e.c(headerStyling != null ? headerStyling.getTitleColor() : null, "text_color_highest_emphasis");
                        TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(headerStyling != null ? headerStyling.getSubtitleColor() : null, "text_color_med_emphasis");
                        if (headerStyling == null || (titleTypography = headerStyling.getTitleTypography()) == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(titleTypography, null)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1)) == null) {
                            textStyleV2L0 = TextStyleV2.BODY1_NEUTRAL_BOLD;
                        }
                        TextStyleV2 textStyleV2 = textStyleV2L0;
                        if (headerStyling == null || (subtitleTypography = headerStyling.getSubtitleTypography()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(subtitleTypography, null)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                            textStyleV2L1 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                        }
                        return new in.swiggy.android.mxn.feature.stackedwidget.header.a(str6, str7, str8, z3, new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(11, gridHeaderDataD2, gVar2), fQ, fQ2, fQ3, fQ4, textColorC, textColorC2, textStyleV2, textStyleV2L1, com.google.android.play.core.appupdate.b.Q((headerStyling == null || (subtitleTopPadding = headerStyling.getSubtitleTopPadding()) == null) ? 2 : subtitleTopPadding.intValue(), context2), headerStyling != null ? headerStyling.getShowSeparator() : false);
                    case 4:
                        return gVar2.F ? new in.swiggy.android.dash.timeline.list.viewModel.l(gVar2, 5) : new in.swiggy.android.instamart_widgets.featuredproducts.k(gVar2, gVar2.q, ((Boolean) gVar2.g1.getF87262a()).booleanValue(), gVar2.B);
                    case 5:
                        if (gVar2.W3() && (aVar6 = gVar2.T1) != null) {
                            i8 = aVar6.K;
                        }
                        return Integer.valueOf(i8);
                    case 6:
                        gVar2.Y3();
                        in.swiggy.android.widget.commons.grid.a aVar8 = gVar2.S;
                        return Integer.valueOf(((Number) gVar2.V1.getF87262a()).intValue() + (aVar8 != null ? aVar8.o() : 0) + gVar2.I + gVar2.J + gVar2.K);
                    default:
                        return new in.swiggy.android.instamart_widgets_kit.usecase.a(in.swiggy.android.widget.multisizemxn.item.n.L(gVar2.r, gVar2.p0));
                }
            }
        });
        final int i7 = 6;
        this.X1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.c
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String title2;
                TextStyleV2 textStyleV2L0;
                TextStyleV2 textStyleV2L1;
                Integer subtitleTopPadding;
                LabelFont subtitleTypography;
                DlsFontV2 dlsFontV2B0;
                LabelFont titleTypography;
                DlsFontV2 dlsFontV2B1;
                Padding padding;
                Padding padding2;
                Padding padding3;
                Padding padding4;
                in.swiggy.android.commonsui.utils.dls.a aVar5;
                in.swiggy.android.mxn.feature.stackedwidget.cta.a aVar6;
                int i8 = i7;
                String str4 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                i8 = 0;
                int i9 = 0;
                g gVar2 = this.b;
                switch (i8) {
                    case 0:
                        return com.airbnb.lottie.compose.a.i(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, gVar2.r.getValue("android_stacked_widget_parallax_enabled_v2"), false);
                    case 1:
                        AnalyticsData analyticsData2 = gVar2.n;
                        Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData != null && !extraData.isEmpty()) {
                            if (analyticsData2 != null) {
                                return analyticsData2.getExtraData();
                            }
                            return null;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar7 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = gVar2.f59156d.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String str5 = gVar2.f59157e;
                        aVar7.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, str5);
                    case 2:
                        IFeatureFlags iFeatureFlags2 = gVar2.r;
                        iFeatureFlags2.getClass();
                        String value = iFeatureFlags2.getValue("im_pdp_ard_changes");
                        if (value != null) {
                            str4 = value;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(str4, false));
                    case 3:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar3 = gVar2.f59160h;
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = gVar2.f59162j;
                        GridHeaderData gridHeaderDataD2 = gVar3.d();
                        if (gridHeaderDataD2 == null || (title2 = gridHeaderDataD2.getTitle()) == null || title2.length() == 0) {
                            return null;
                        }
                        HeaderStyling headerStyling = gridHeaderDataD2.getHeaderStyling();
                        Context context2 = ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a;
                        int iQ = com.google.android.play.core.appupdate.b.Q(16.0f, context2);
                        String subtitlePrefixIcon = gridHeaderDataD2.getSubtitlePrefixIcon();
                        if (subtitlePrefixIcon != null && (aVar5 = gVar2.D) != null) {
                            aVar5.b(iQ, iQ, subtitlePrefixIcon);
                        }
                        String title3 = gridHeaderDataD2.getTitle();
                        String str6 = title3 == null ? "" : title3;
                        String subtitle = gridHeaderDataD2.getSubtitle();
                        String str7 = subtitle == null ? "" : subtitle;
                        CTA action = gridHeaderDataD2.getAction();
                        String text = action != null ? action.getText() : null;
                        String str8 = text == null ? "" : text;
                        CTA action2 = gridHeaderDataD2.getAction();
                        String text2 = action2 != null ? action2.getText() : null;
                        boolean z3 = !(text2 == null || text2.length() == 0);
                        float bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        float fQ = com.google.android.play.core.appupdate.b.Q((headerStyling == null || (padding4 = headerStyling.getPadding()) == null) ? 0.0f : padding4.getLeft(), context2);
                        float fQ2 = com.google.android.play.core.appupdate.b.Q((headerStyling == null || (padding3 = headerStyling.getPadding()) == null) ? 0.0f : padding3.getTop(), context2);
                        float fQ3 = com.google.android.play.core.appupdate.b.Q((headerStyling == null || (padding2 = headerStyling.getPadding()) == null) ? 0.0f : padding2.getRight(), context2);
                        if (headerStyling != null && (padding = headerStyling.getPadding()) != null) {
                            bottom = padding.getBottom();
                        }
                        float fQ4 = com.google.android.play.core.appupdate.b.Q(bottom, context2);
                        TextColor textColorC = in.swiggy.android.dlsutils.e.c(headerStyling != null ? headerStyling.getTitleColor() : null, "text_color_highest_emphasis");
                        TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(headerStyling != null ? headerStyling.getSubtitleColor() : null, "text_color_med_emphasis");
                        if (headerStyling == null || (titleTypography = headerStyling.getTitleTypography()) == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(titleTypography, null)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1)) == null) {
                            textStyleV2L0 = TextStyleV2.BODY1_NEUTRAL_BOLD;
                        }
                        TextStyleV2 textStyleV2 = textStyleV2L0;
                        if (headerStyling == null || (subtitleTypography = headerStyling.getSubtitleTypography()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(subtitleTypography, null)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                            textStyleV2L1 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                        }
                        return new in.swiggy.android.mxn.feature.stackedwidget.header.a(str6, str7, str8, z3, new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(11, gridHeaderDataD2, gVar2), fQ, fQ2, fQ3, fQ4, textColorC, textColorC2, textStyleV2, textStyleV2L1, com.google.android.play.core.appupdate.b.Q((headerStyling == null || (subtitleTopPadding = headerStyling.getSubtitleTopPadding()) == null) ? 2 : subtitleTopPadding.intValue(), context2), headerStyling != null ? headerStyling.getShowSeparator() : false);
                    case 4:
                        return gVar2.F ? new in.swiggy.android.dash.timeline.list.viewModel.l(gVar2, 5) : new in.swiggy.android.instamart_widgets.featuredproducts.k(gVar2, gVar2.q, ((Boolean) gVar2.g1.getF87262a()).booleanValue(), gVar2.B);
                    case 5:
                        if (gVar2.W3() && (aVar6 = gVar2.T1) != null) {
                            i9 = aVar6.K;
                        }
                        return Integer.valueOf(i9);
                    case 6:
                        gVar2.Y3();
                        in.swiggy.android.widget.commons.grid.a aVar8 = gVar2.S;
                        return Integer.valueOf(((Number) gVar2.V1.getF87262a()).intValue() + (aVar8 != null ? aVar8.o() : 0) + gVar2.I + gVar2.J + gVar2.K);
                    default:
                        return new in.swiggy.android.instamart_widgets_kit.usecase.a(in.swiggy.android.widget.multisizemxn.item.n.L(gVar2.r, gVar2.p0));
                }
            }
        });
        final int i8 = 7;
        this.Y1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.c
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String title2;
                TextStyleV2 textStyleV2L0;
                TextStyleV2 textStyleV2L1;
                Integer subtitleTopPadding;
                LabelFont subtitleTypography;
                DlsFontV2 dlsFontV2B0;
                LabelFont titleTypography;
                DlsFontV2 dlsFontV2B1;
                Padding padding;
                Padding padding2;
                Padding padding3;
                Padding padding4;
                in.swiggy.android.commonsui.utils.dls.a aVar5;
                in.swiggy.android.mxn.feature.stackedwidget.cta.a aVar6;
                int i9 = i8;
                String str4 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                i9 = 0;
                int i10 = 0;
                g gVar2 = this.b;
                switch (i9) {
                    case 0:
                        return com.airbnb.lottie.compose.a.i(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, gVar2.r.getValue("android_stacked_widget_parallax_enabled_v2"), false);
                    case 1:
                        AnalyticsData analyticsData2 = gVar2.n;
                        Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData != null && !extraData.isEmpty()) {
                            if (analyticsData2 != null) {
                                return analyticsData2.getExtraData();
                            }
                            return null;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar7 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = gVar2.f59156d.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String str5 = gVar2.f59157e;
                        aVar7.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, str5);
                    case 2:
                        IFeatureFlags iFeatureFlags2 = gVar2.r;
                        iFeatureFlags2.getClass();
                        String value = iFeatureFlags2.getValue("im_pdp_ard_changes");
                        if (value != null) {
                            str4 = value;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(str4, false));
                    case 3:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar3 = gVar2.f59160h;
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = gVar2.f59162j;
                        GridHeaderData gridHeaderDataD2 = gVar3.d();
                        if (gridHeaderDataD2 == null || (title2 = gridHeaderDataD2.getTitle()) == null || title2.length() == 0) {
                            return null;
                        }
                        HeaderStyling headerStyling = gridHeaderDataD2.getHeaderStyling();
                        Context context2 = ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a;
                        int iQ = com.google.android.play.core.appupdate.b.Q(16.0f, context2);
                        String subtitlePrefixIcon = gridHeaderDataD2.getSubtitlePrefixIcon();
                        if (subtitlePrefixIcon != null && (aVar5 = gVar2.D) != null) {
                            aVar5.b(iQ, iQ, subtitlePrefixIcon);
                        }
                        String title3 = gridHeaderDataD2.getTitle();
                        String str6 = title3 == null ? "" : title3;
                        String subtitle = gridHeaderDataD2.getSubtitle();
                        String str7 = subtitle == null ? "" : subtitle;
                        CTA action = gridHeaderDataD2.getAction();
                        String text = action != null ? action.getText() : null;
                        String str8 = text == null ? "" : text;
                        CTA action2 = gridHeaderDataD2.getAction();
                        String text2 = action2 != null ? action2.getText() : null;
                        boolean z3 = !(text2 == null || text2.length() == 0);
                        float bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        float fQ = com.google.android.play.core.appupdate.b.Q((headerStyling == null || (padding4 = headerStyling.getPadding()) == null) ? 0.0f : padding4.getLeft(), context2);
                        float fQ2 = com.google.android.play.core.appupdate.b.Q((headerStyling == null || (padding3 = headerStyling.getPadding()) == null) ? 0.0f : padding3.getTop(), context2);
                        float fQ3 = com.google.android.play.core.appupdate.b.Q((headerStyling == null || (padding2 = headerStyling.getPadding()) == null) ? 0.0f : padding2.getRight(), context2);
                        if (headerStyling != null && (padding = headerStyling.getPadding()) != null) {
                            bottom = padding.getBottom();
                        }
                        float fQ4 = com.google.android.play.core.appupdate.b.Q(bottom, context2);
                        TextColor textColorC = in.swiggy.android.dlsutils.e.c(headerStyling != null ? headerStyling.getTitleColor() : null, "text_color_highest_emphasis");
                        TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(headerStyling != null ? headerStyling.getSubtitleColor() : null, "text_color_med_emphasis");
                        if (headerStyling == null || (titleTypography = headerStyling.getTitleTypography()) == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(titleTypography, null)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1)) == null) {
                            textStyleV2L0 = TextStyleV2.BODY1_NEUTRAL_BOLD;
                        }
                        TextStyleV2 textStyleV2 = textStyleV2L0;
                        if (headerStyling == null || (subtitleTypography = headerStyling.getSubtitleTypography()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(subtitleTypography, null)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                            textStyleV2L1 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                        }
                        return new in.swiggy.android.mxn.feature.stackedwidget.header.a(str6, str7, str8, z3, new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(11, gridHeaderDataD2, gVar2), fQ, fQ2, fQ3, fQ4, textColorC, textColorC2, textStyleV2, textStyleV2L1, com.google.android.play.core.appupdate.b.Q((headerStyling == null || (subtitleTopPadding = headerStyling.getSubtitleTopPadding()) == null) ? 2 : subtitleTopPadding.intValue(), context2), headerStyling != null ? headerStyling.getShowSeparator() : false);
                    case 4:
                        return gVar2.F ? new in.swiggy.android.dash.timeline.list.viewModel.l(gVar2, 5) : new in.swiggy.android.instamart_widgets.featuredproducts.k(gVar2, gVar2.q, ((Boolean) gVar2.g1.getF87262a()).booleanValue(), gVar2.B);
                    case 5:
                        if (gVar2.W3() && (aVar6 = gVar2.T1) != null) {
                            i10 = aVar6.K;
                        }
                        return Integer.valueOf(i10);
                    case 6:
                        gVar2.Y3();
                        in.swiggy.android.widget.commons.grid.a aVar8 = gVar2.S;
                        return Integer.valueOf(((Number) gVar2.V1.getF87262a()).intValue() + (aVar8 != null ? aVar8.o() : 0) + gVar2.I + gVar2.J + gVar2.K);
                    default:
                        return new in.swiggy.android.instamart_widgets_kit.usecase.a(in.swiggy.android.widget.multisizemxn.item.n.L(gVar2.r, gVar2.p0));
                }
            }
        });
        this.Z1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.c
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String title2;
                TextStyleV2 textStyleV2L0;
                TextStyleV2 textStyleV2L1;
                Integer subtitleTopPadding;
                LabelFont subtitleTypography;
                DlsFontV2 dlsFontV2B0;
                LabelFont titleTypography;
                DlsFontV2 dlsFontV2B1;
                Padding padding;
                Padding padding2;
                Padding padding3;
                Padding padding4;
                in.swiggy.android.commonsui.utils.dls.a aVar5;
                in.swiggy.android.mxn.feature.stackedwidget.cta.a aVar6;
                int i9 = i2;
                String str4 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                i10 = 0;
                int i10 = 0;
                g gVar2 = this.b;
                switch (i9) {
                    case 0:
                        return com.airbnb.lottie.compose.a.i(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, gVar2.r.getValue("android_stacked_widget_parallax_enabled_v2"), false);
                    case 1:
                        AnalyticsData analyticsData2 = gVar2.n;
                        Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData != null && !extraData.isEmpty()) {
                            if (analyticsData2 != null) {
                                return analyticsData2.getExtraData();
                            }
                            return null;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar7 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = gVar2.f59156d.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String str5 = gVar2.f59157e;
                        aVar7.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, str5);
                    case 2:
                        IFeatureFlags iFeatureFlags2 = gVar2.r;
                        iFeatureFlags2.getClass();
                        String value = iFeatureFlags2.getValue("im_pdp_ard_changes");
                        if (value != null) {
                            str4 = value;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(str4, false));
                    case 3:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar3 = gVar2.f59160h;
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = gVar2.f59162j;
                        GridHeaderData gridHeaderDataD2 = gVar3.d();
                        if (gridHeaderDataD2 == null || (title2 = gridHeaderDataD2.getTitle()) == null || title2.length() == 0) {
                            return null;
                        }
                        HeaderStyling headerStyling = gridHeaderDataD2.getHeaderStyling();
                        Context context2 = ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a;
                        int iQ = com.google.android.play.core.appupdate.b.Q(16.0f, context2);
                        String subtitlePrefixIcon = gridHeaderDataD2.getSubtitlePrefixIcon();
                        if (subtitlePrefixIcon != null && (aVar5 = gVar2.D) != null) {
                            aVar5.b(iQ, iQ, subtitlePrefixIcon);
                        }
                        String title3 = gridHeaderDataD2.getTitle();
                        String str6 = title3 == null ? "" : title3;
                        String subtitle = gridHeaderDataD2.getSubtitle();
                        String str7 = subtitle == null ? "" : subtitle;
                        CTA action = gridHeaderDataD2.getAction();
                        String text = action != null ? action.getText() : null;
                        String str8 = text == null ? "" : text;
                        CTA action2 = gridHeaderDataD2.getAction();
                        String text2 = action2 != null ? action2.getText() : null;
                        boolean z3 = !(text2 == null || text2.length() == 0);
                        float bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        float fQ = com.google.android.play.core.appupdate.b.Q((headerStyling == null || (padding4 = headerStyling.getPadding()) == null) ? 0.0f : padding4.getLeft(), context2);
                        float fQ2 = com.google.android.play.core.appupdate.b.Q((headerStyling == null || (padding3 = headerStyling.getPadding()) == null) ? 0.0f : padding3.getTop(), context2);
                        float fQ3 = com.google.android.play.core.appupdate.b.Q((headerStyling == null || (padding2 = headerStyling.getPadding()) == null) ? 0.0f : padding2.getRight(), context2);
                        if (headerStyling != null && (padding = headerStyling.getPadding()) != null) {
                            bottom = padding.getBottom();
                        }
                        float fQ4 = com.google.android.play.core.appupdate.b.Q(bottom, context2);
                        TextColor textColorC = in.swiggy.android.dlsutils.e.c(headerStyling != null ? headerStyling.getTitleColor() : null, "text_color_highest_emphasis");
                        TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(headerStyling != null ? headerStyling.getSubtitleColor() : null, "text_color_med_emphasis");
                        if (headerStyling == null || (titleTypography = headerStyling.getTitleTypography()) == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(titleTypography, null)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1)) == null) {
                            textStyleV2L0 = TextStyleV2.BODY1_NEUTRAL_BOLD;
                        }
                        TextStyleV2 textStyleV2 = textStyleV2L0;
                        if (headerStyling == null || (subtitleTypography = headerStyling.getSubtitleTypography()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(subtitleTypography, null)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                            textStyleV2L1 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                        }
                        return new in.swiggy.android.mxn.feature.stackedwidget.header.a(str6, str7, str8, z3, new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(11, gridHeaderDataD2, gVar2), fQ, fQ2, fQ3, fQ4, textColorC, textColorC2, textStyleV2, textStyleV2L1, com.google.android.play.core.appupdate.b.Q((headerStyling == null || (subtitleTopPadding = headerStyling.getSubtitleTopPadding()) == null) ? 2 : subtitleTopPadding.intValue(), context2), headerStyling != null ? headerStyling.getShowSeparator() : false);
                    case 4:
                        return gVar2.F ? new in.swiggy.android.dash.timeline.list.viewModel.l(gVar2, 5) : new in.swiggy.android.instamart_widgets.featuredproducts.k(gVar2, gVar2.q, ((Boolean) gVar2.g1.getF87262a()).booleanValue(), gVar2.B);
                    case 5:
                        if (gVar2.W3() && (aVar6 = gVar2.T1) != null) {
                            i10 = aVar6.K;
                        }
                        return Integer.valueOf(i10);
                    case 6:
                        gVar2.Y3();
                        in.swiggy.android.widget.commons.grid.a aVar8 = gVar2.S;
                        return Integer.valueOf(((Number) gVar2.V1.getF87262a()).intValue() + (aVar8 != null ? aVar8.o() : 0) + gVar2.I + gVar2.J + gVar2.K);
                    default:
                        return new in.swiggy.android.instamart_widgets_kit.usecase.a(in.swiggy.android.widget.multisizemxn.item.n.L(gVar2.r, gVar2.p0));
                }
            }
        });
        this.b2 = new in.swiggy.android.feature.scenes.viewmodel.a(i3);
        this.c2 = new in.swiggy.android.dls.titleBar.delegate.f(this, 10);
    }

    public static final void R3(g gVar, int i2) {
        String pixelSeenImpressionUrl;
        ObservableArrayList observableArrayList = gVar.p0;
        ObservableArrayList observableArrayList2 = (i2 < 0 || i2 >= observableArrayList.size()) ? null : observableArrayList;
        if (observableArrayList2 != null) {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) observableArrayList2.get(i2);
            if (aVar instanceof in.swiggy.android.widget.rxcards.kit.contracts.a) {
                ((in.swiggy.android.widget.rxcards.viewmodels.item.d) ((in.swiggy.android.widget.rxcards.kit.contracts.a) aVar)).I0(gVar.T3());
                return;
            }
            if (aVar instanceof in.swiggy.android.widget_item_dinersone_restaurant_kit.e) {
                ((in.swiggy.android.widget_item_dinersone_restaurant.c) ((in.swiggy.android.widget_item_dinersone_restaurant_kit.e) aVar)).I0(gVar.T3());
                return;
            }
            if (aVar instanceof in.swiggy.android.mxn.grid.viewmodels.k) {
                ((in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b) aVar).I0(gVar.T3());
                return;
            }
            if (aVar instanceof in.swiggy.android.mxn.grid.viewmodels.remotelottie.e) {
                ((in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b) aVar).I0(gVar.T3());
                return;
            }
            if (!(aVar instanceof in.swiggy.android.mxn.feature.dynamicwidget.e)) {
                if (aVar instanceof in.swiggy.android.widget.instamart.item.kit.interfaces.a) {
                    ((in.swiggy.android.widget.instamart.item.kit.interfaces.a) aVar).q();
                    return;
                }
                if (aVar instanceof in.swiggy.android.mxn.gifting.grid.viewmodel.items.c) {
                    ((in.swiggy.android.mxn.gifting.grid.viewmodel.items.c) aVar).n();
                    return;
                } else if (aVar instanceof s) {
                    ((s) aVar).n();
                    return;
                } else {
                    if (aVar instanceof in.swiggy.android.widget.rxcards.viewmodels.cta.b) {
                        ((in.swiggy.android.widget.rxcards.viewmodels.cta.b) aVar).Q0(gVar.T3());
                        return;
                    }
                    return;
                }
            }
            boolean z = gVar.Y;
            if (!z || ((((in.swiggy.android.mxn.feature.dynamicwidget.e) aVar).S || !gVar.Z) && z)) {
                ((in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b) aVar).I0(gVar.T3());
                in.swiggy.android.mxn.feature.dynamicwidget.e eVar = (in.swiggy.android.mxn.feature.dynamicwidget.e) aVar;
                ThirdPartyAdsTracker thirdPartyAdsTracker = eVar.f58776k.getThirdPartyAdsTracker();
                if (thirdPartyAdsTracker != null && (pixelSeenImpressionUrl = thirdPartyAdsTracker.getPixelSeenImpressionUrl()) != null) {
                    gVar.s.c(pixelSeenImpressionUrl, eVar.U0().n.f47569c, eVar.O);
                }
                if (i2 == observableArrayList.size() - 1) {
                    gVar.Z = true;
                }
            }
        }
    }

    @Override // in.swiggy.android.giftingCartKit.interfaces.a
    public final void O1(in.swiggy.android.giftingCartKit.operations.f fVar) {
        fVar.getClass();
        for (in.swiggy.android.mvvm.base.a aVar : this.p0) {
            if (aVar instanceof in.swiggy.android.giftingCartKit.interfaces.a) {
                ((in.swiggy.android.giftingCartKit.interfaces.a) aVar).O1(fVar);
            }
        }
    }

    public final in.swiggy.android.mxn.feature.stackedwidget.cta.a S3(in.swiggy.android.tejas.feature.home.model.stackedwidget.a aVar) {
        if (aVar != null) {
            in.swiggy.android.tejas.feature.home.model.stackedwidget.a aVar2 = aVar.c() == CtaType.TEXT_CTA ? aVar : null;
            if (aVar2 != null) {
                in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar = this.f59160h;
                String strG = gVar.g();
                Map mapT3 = T3();
                boolean zJ = gVar.j();
                boolean zH = gVar.h();
                float fQ = com.google.android.play.core.appupdate.b.Q(gVar.e().getWidgetPadding().getBottom(), ((in.swiggy.android.commons.utils.contextservice.b) this.f59162j).f31949a);
                boolean zI = gVar.i();
                in.swiggy.android.tejas.feature.home.model.stackedwidget.e eVar = this.f59156d;
                boolean z = eVar.a().m().e() == TabType.TAB_TYPE_TEXT_ADJACENT_SQUARE;
                BusinessLine businessLine = BusinessLine.Dineout;
                BusinessLine businessLine2 = this.q;
                boolean z2 = businessLine2 == businessLine && eVar.a().m().e() == TabType.TAB_TYPE_CUSTOM_SIZE_IMAGE_WITH_TEXT_BELOW;
                in.swiggy.android.dls.theme.ThemeType themeType = this.o.p;
                in.swiggy.android.mxn.grid.basevm.f fVar = this.f59161i;
                return new in.swiggy.android.mxn.feature.stackedwidget.cta.a(aVar2, this.f59159g, this.f59157e, this.X, strG, this.f59162j, this.f59163k, this.f59165m, new d(this, 2), this.f59158f, mapT3, zJ, zH, this.t, this.q, fQ, this.w, zI, z, z2, themeType, businessLine2 == businessLine && fVar.g().i(), businessLine2 == businessLine && fVar.g().i() && fVar.g().h());
            }
        }
        return null;
    }

    public final Map T3() {
        return (Map) this.e1.getF87262a();
    }

    public final in.swiggy.android.mxn.feature.stackedwidget.cta.c U3(in.swiggy.android.widget.commons.grid.a aVar) {
        CtaMetaInfo meta;
        String ctaBgImage;
        in.swiggy.android.tejas.feature.home.model.stackedwidget.a aVar2 = this.x1;
        if (aVar2 == null || aVar2.c() != CtaType.IMAGE_CTA) {
            return null;
        }
        Object objA = aVar2.a();
        CTA cta = objA instanceof CTA ? (CTA) objA : null;
        if (cta == null || (meta = cta.getMeta()) == null || (ctaBgImage = meta.getCtaBgImage()) == null) {
            return null;
        }
        BusinessLine businessLine = this.q;
        BusinessLine businessLine2 = BusinessLine.Dineout;
        in.swiggy.android.mxn.grid.basevm.f fVar = this.f59161i;
        boolean z = businessLine == businessLine2 && fVar.g().i();
        in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar = this.f59160h;
        in.swiggy.android.mxn.feature.stackedwidget.cta.c cVar = new in.swiggy.android.mxn.feature.stackedwidget.cta.c(aVar2, ctaBgImage, aVar, this.f59159g, this.f59157e, this.X, gVar.g(), this.f59162j, this.f59163k, this.f59165m, new d(this, 0), this.f59158f, T3(), this.t, this.q, this.w, gVar.i(), z, z && fVar.g().h());
        this.p.injectMembers(cVar);
        return cVar;
    }

    public final boolean V3() {
        return ((Boolean) this.Z1.getF87262a()).booleanValue() && !in.swiggy.android.commons.liteListing.g.c();
    }

    public final boolean W3() {
        in.swiggy.android.tejas.feature.home.model.stackedwidget.a aVar = this.x1;
        if ((aVar != null ? aVar.c() : null) != CtaType.TEXT_CTA) {
            return false;
        }
        in.swiggy.android.tejas.feature.home.model.stackedwidget.a aVar2 = this.x1;
        Object objA = aVar2 != null ? aVar2.a() : null;
        CTA cta = objA instanceof CTA ? (CTA) objA : null;
        String text = cta != null ? cta.getText() : null;
        return (text == null || text.length() == 0) ? false : true;
    }

    public final in.swiggy.android.listingkit.interfaces.g X3() {
        Object next;
        Iterator<T> it = this.p0.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof w));
        if (next instanceof in.swiggy.android.listingkit.interfaces.g) {
            return (in.swiggy.android.listingkit.interfaces.g) next;
        }
        return null;
    }

    public final void Y3() {
        Object next;
        String requestId;
        Map<String, String> extraData;
        Integer position;
        CTA cta;
        CtaMetaInfo meta;
        String ctaBgImage;
        int i2;
        int i3;
        if (this.W1) {
            return;
        }
        this.W1 = true;
        in.swiggy.android.tejas.feature.home.model.stackedwidget.a aVar = this.x1;
        in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar = this.f59160h;
        if (aVar != null && aVar.c() == CtaType.IMAGE_CTA) {
            Object objA = aVar.a();
            CTA cta2 = objA instanceof CTA ? (CTA) objA : null;
            if (cta2 != null && (meta = cta2.getMeta()) != null && (ctaBgImage = meta.getCtaBgImage()) != null && ctaBgImage.length() > 0 && (i2 = this.Q) != 0 && (i3 = this.R) != 0) {
                int i4 = i2 * i3;
                int itemsCount = gVar.c().getItemsCount() + 1;
                int i5 = itemsCount - i4;
                if (i5 > 0) {
                    if (this.Q == 1) {
                        this.R = itemsCount;
                    } else if (gVar.e().getHorizontalScrollEnabled()) {
                        this.R += (int) Math.ceil(i5 / this.Q);
                    } else {
                        this.Q += (int) Math.ceil(i5 / this.R);
                    }
                }
            }
        }
        this.Y = com.facebook.appevents.j.O(this.r.getValue("android_enable_cpv_impression_logic"), true);
        Iterator it = this.o.M.l().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((TabEntity) next).getData().getId(), gVar.g()));
        TabEntity tabEntity = (TabEntity) next;
        Tab data = tabEntity != null ? tabEntity.getData() : null;
        if (gVar.c().getItemsCount() == 0) {
            String link = (data == null || (cta = data.getCta()) == null) ? null : cta.getLink();
            if (link != null && link.length() != 0) {
                this.H = StackedContainerViewModel$LazyLoadingState.EMPTY;
                return;
            }
        }
        String str = null;
        GridWidgetItem gridWidgetItemC = gVar.c();
        int i6 = this.Q;
        String strG = gVar.g();
        int i7 = this.R;
        GridLayout gridLayoutE = gVar.e();
        RequestContextMetadata contextMetadata = this.f59156d.getContextMetadata();
        if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
            requestId = "null";
        }
        String str2 = requestId;
        AnalyticsData analyticsData = this.n;
        int iIntValue = (analyticsData == null || (position = analyticsData.getPosition()) == null) ? 0 : position.intValue();
        boolean z = this.Y;
        if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null) {
            str = extraData.get("order_id");
        }
        in.swiggy.android.widget.commons.grid.a aVarF = this.f59161i.f(gridWidgetItemC, this.f59157e, strG, this.f59158f, i6, i7, gridLayoutE, new e(this, 1), str2, iIntValue, z, str, new d(this, 3));
        this.S = aVarF;
        if (aVarF != null) {
            this.T = aVarF.m();
            List listJ = aVarF.j();
            ObservableArrayList observableArrayList = this.p0;
            observableArrayList.addAll(listJ);
            in.swiggy.android.mxn.feature.stackedwidget.cta.c cVarU3 = U3(aVarF);
            if (cVarU3 != null) {
                observableArrayList.add(cVarU3);
            }
            this.x.b(this, observableArrayList, this.f59159g);
            this.c1 = true;
            Z3();
            this.H = StackedContainerViewModel$LazyLoadingState.CONTENT;
        }
    }

    public final void Z3() {
        ObservableBoolean observableBoolean = this.c0;
        if (observableBoolean.b) {
            observableBoolean.b();
        } else {
            observableBoolean.f(true);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a4(String str, String str2, ArrayList arrayList, HashMap map) {
        in.swiggy.android.listingkit.handlers.c cVar;
        in.swiggy.android.mndutils.model.j jVar;
        View view;
        in.swiggy.android.mndutils.model.j jVar2;
        View view2;
        in.swiggy.android.mndutils.model.j jVar3;
        View view3;
        Function0 function0 = this.v;
        ArrayList arrayList2 = function0 != null ? (ArrayList) function0.invoke() : null;
        if (arrayList2 != null) {
            if (arrayList != null) {
                arrayList2.addAll(arrayList);
            }
            arrayList = arrayList2;
        }
        if (Intrinsics.e(str, "IM_PDP_V2") && (cVar = this.y) != null) {
            try {
                ObservableArrayList observableArrayList = this.p0;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : observableArrayList) {
                    if (((in.swiggy.android.mvvm.base.a) obj) instanceof in.swiggy.android.widget.instamart.item.kit.interfaces.a) {
                        arrayList3.add(obj);
                    }
                }
                Object obj2 = map != null ? map.get("QUICK_OVERLAY_SHARED_VIEWS") : null;
                List list = obj2 instanceof List ? (List) obj2 : null;
                Object obj3 = map != null ? map.get("INSTAMART_PRODUCT_POSITION") : null;
                Integer num = obj3 instanceof Integer ? (Integer) obj3 : null;
                int height = 0;
                int iIntValue = num != null ? num.intValue() : 0;
                if (iIntValue >= 0 && iIntValue < arrayList3.size()) {
                    int[] iArr = new int[2];
                    if (list != null && (jVar3 = (in.swiggy.android.mndutils.model.j) CollectionsKt.firstOrNull(list)) != null && (view3 = jVar3.b) != null) {
                        view3.getLocationInWindow(iArr);
                    }
                    Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) this.f59162j).u().z();
                    int i2 = iArr[0];
                    int i3 = iArr[1];
                    numZ.getClass();
                    int iIntValue2 = i3 + numZ.intValue();
                    int width = (list == null || (jVar2 = (in.swiggy.android.mndutils.model.j) CollectionsKt.firstOrNull(list)) == null || (view2 = jVar2.b) == null) ? 0 : view2.getWidth();
                    if (list != null && (jVar = (in.swiggy.android.mndutils.model.j) CollectionsKt.firstOrNull(list)) != null && (view = jVar.b) != null) {
                        height = view.getHeight();
                    }
                    cVar.U1(arrayList3, true, iIntValue, 0, this.V, new int[]{i2, iIntValue2, width, height}, this.W, false);
                }
            } catch (Exception unused) {
            }
        }
        this.f59164l.h(str, str2, arrayList, map);
    }

    public final void b4(GridWidgetItem gridWidgetItem, in.swiggy.android.tejas.feature.home.model.stackedwidget.a aVar) {
        n nVar;
        String requestId;
        Map<String, String> extraData;
        Integer position;
        in.swiggy.android.listingkit.utils.f fVar;
        dagger.a aVar2;
        boolean z;
        gridWidgetItem.getClass();
        StackedContainerViewModel$LazyLoadingState stackedContainerViewModel$LazyLoadingState = this.H;
        if (stackedContainerViewModel$LazyLoadingState == StackedContainerViewModel$LazyLoadingState.LOADING || stackedContainerViewModel$LazyLoadingState == StackedContainerViewModel$LazyLoadingState.ERROR) {
            this.x1 = aVar;
            this.T1 = S3(aVar);
            in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar = this.f59160h;
            String strG = gVar.g();
            n nVar2 = this.o;
            nVar2.getClass();
            in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar2 = nVar2.M;
            BusinessLine businessLine = nVar2.f59209m;
            if (businessLine != BusinessLine.Instamart || (aVar2 = nVar2.G) == null || nVar2.H == null) {
                nVar = nVar2;
            } else {
                in.swiggy.android.listingkit.utils.i iVar = (in.swiggy.android.listingkit.utils.i) aVar2.get();
                int itemsCount = gridWidgetItem.getItemsCount();
                if (gridWidgetItem instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a) {
                    List items = ((in.swiggy.android.tejas.commons.instamart.grid.models.a) gridWidgetItem).getItems();
                    if (!(items instanceof Collection) || !items.isEmpty()) {
                        Iterator it = items.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) it.next();
                                if (iMProductWithAnalytics.getItem().isAvailable() && iMProductWithAnalytics.getItem().getInStock()) {
                                    z = false;
                                }
                            }
                        }
                    }
                    z = true;
                } else {
                    z = false;
                }
                String strI = fVar2.i();
                String str = nVar2.f59201e;
                dagger.a aVar3 = nVar2.H;
                if (aVar3 == null) {
                    Intrinsics.l("storeIdRepository");
                    throw null;
                }
                Object obj = aVar3.get();
                obj.getClass();
                String strF = ((in.swiggy.android.instamart.repository.k) obj).f(StoreType.PRIMARY);
                LinkedHashSet linkedHashSet = nVar2.X1;
                iVar.getClass();
                businessLine.getClass();
                nVar = nVar2;
                iVar.a("instamart_stacked_items_empty", strG, null, null, itemsCount, z, businessLine, strI, str, strF, linkedHashSet, false);
            }
            if (businessLine == BusinessLine.Instamart && (fVar = nVar.F) != null) {
                if (fVar == null) {
                    Intrinsics.l("instamartAssetExtensionInspector");
                    throw null;
                }
                String strI2 = fVar2.i();
                businessLine.getClass();
                try {
                    kotlin.k kVar = Result.b;
                    fVar.b(gridWidgetItem, businessLine, strI2);
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    new Result.Failure(th);
                }
            }
            ObservableArrayList observableArrayList = this.p0;
            observableArrayList.clear();
            int i2 = this.Q;
            String strG2 = gVar.g();
            int i3 = this.R;
            GridLayout gridLayoutE = gVar.e();
            RequestContextMetadata contextMetadata = this.f59156d.getContextMetadata();
            if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
                requestId = "null";
            }
            String str2 = requestId;
            AnalyticsData analyticsData = this.n;
            n nVar3 = nVar;
            in.swiggy.android.widget.commons.grid.a aVarF = this.f59161i.f(gridWidgetItem, this.f59157e, strG2, this.f59158f, i2, i3, gridLayoutE, new e(this, 0), str2, (analyticsData == null || (position = analyticsData.getPosition()) == null) ? 0 : position.intValue(), this.Y, (analyticsData == null || (extraData = analyticsData.getExtraData()) == null) ? null : extraData.get("order_id"), new d(this, 1));
            if (aVarF != null) {
                this.T = aVarF.m();
                observableArrayList.addAll(aVarF.j());
                in.swiggy.android.mxn.feature.stackedwidget.cta.c cVarU3 = U3(aVarF);
                if (cVarU3 != null) {
                    observableArrayList.add(cVarU3);
                }
                this.x.b(this, observableArrayList, this.f59159g);
                this.c1 = true;
                Z3();
            } else {
                aVarF = null;
            }
            this.S = aVarF;
            in.swiggy.android.mxn.feature.stackedwidget.cta.a aVar4 = this.T1;
            int i4 = (aVar4 != null ? aVar4.H : null) == null ? 8 : 0;
            this.C1.f(false);
            this.A1.f(i4);
            this.H = StackedContainerViewModel$LazyLoadingState.CONTENT;
            nVar3.Y3();
        }
    }

    @Override // in.swiggy.android.feature.home.stackedwidget.d
    public final int c1(int i2) {
        int i3;
        int i4 = this.Q;
        try {
            if (i4 <= 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            try {
                if (i4 <= 0) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                i3 = i2 % i4;
                return (i3 * this.K) / this.Q;
            } catch (Exception unused) {
                i3 = 0;
            }
        } catch (Exception unused2) {
            return 0;
        }
    }

    public final void c4() {
        ThemeColorMode themeColorMode;
        ObservableArrayList observableArrayList = this.p0;
        observableArrayList.clear();
        int[] iArr = f.f59155a;
        BusinessLine businessLine = this.q;
        int i2 = iArr[businessLine.ordinal()];
        if (i2 == 1) {
            themeColorMode = ThemeColorMode.InstamartLight;
        } else if (i2 != 2) {
            themeColorMode = ThemeColorMode.Light;
        } else {
            in.swiggy.android.dls.theme.ThemeType themeTypeE = this.f59161i.g().e(businessLine, null, this.f59159g);
            themeTypeE.getClass();
            int i3 = in.swiggy.android.dlsutils.c.f45336a[themeTypeE.ordinal()];
            if (i3 != 1) {
                themeColorMode = i3 != 2 ? ThemeColorMode.Light : ThemeColorMode.DineoutDark;
            } else {
                themeColorMode = ThemeColorMode.DineoutLight;
            }
        }
        observableArrayList.add(new in.swiggy.android.mxn.feature.stackedwidget.placeholder.e(this.f59163k, this.q, themeColorMode, this.A, new StackedContainerViewModel$showErrorState$1(0, this, g.class, "retryLazyLoading", "retryLazyLoading()V", 0)));
        this.H = StackedContainerViewModel$LazyLoadingState.ERROR;
        this.C1.f(false);
        this.A1.f(8);
        Z3();
    }

    public final void d4() {
        ObservableArrayList observableArrayList = this.p0;
        observableArrayList.clear();
        int i2 = this.Q * 4;
        for (int i3 = 0; i3 < i2; i3++) {
            observableArrayList.add(this.O ? new in.swiggy.android.mxn.feature.stackedwidget.placeholder.a() : this.a2 ? new in.swiggy.android.mxn.feature.stackedwidget.placeholder.c() : new in.swiggy.android.mxn.feature.stackedwidget.placeholder.b());
        }
        this.A1.f(8);
        this.C1.f(true);
        this.H = StackedContainerViewModel$LazyLoadingState.LOADING;
        Z3();
    }

    @Override // in.swiggy.android.feature.home.stackedwidget.d
    public final int e1(int i2) {
        return i2 >= ((this.H == StackedContainerViewModel$LazyLoadingState.LOADING ? 4 : this.R) + (-1)) * this.Q ? this.M : this.N / 2;
    }

    @Override // in.swiggy.android.imCart.listeners.n
    public final void f(boolean z) {
        this.u.getClass();
        in.swiggy.android.imCart.listeners.l.a(this.p0, z);
    }

    @Override // in.swiggy.android.feature.home.stackedwidget.d
    public final int i0(int i2) {
        return i2 < this.Q ? this.L : this.N / 2;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        n nVar;
        in.swiggy.android.apputils.relevance.interfaces.b bVar;
        in.swiggy.android.mxn.feature.stackedwidget.cta.a aVar;
        if (W3() && this.q != BusinessLine.Instamart && ((aVar = this.T1) == null || !aVar.D)) {
            this.f59165m.a(this.f59165m.s(this.f59159g, "impression-stacked-widgets-see-more", "-", 9999, aVar != null ? aVar.I : null, T3()));
        }
        boolean z = this.G;
        ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList = this.p0;
        if (!z && (bVar = (nVar = this.o).r) != null) {
            for (in.swiggy.android.mvvm.base.a aVar2 : observableArrayList) {
                if (aVar2 instanceof in.swiggy.android.widget.commons.d) {
                    in.swiggy.android.mxn.relevance.d dVar = new in.swiggy.android.mxn.relevance.d(this.f59160h.f(), nVar, bVar, nVar.s, null);
                    dagger.b bVar2 = nVar.q;
                    if (bVar2 != null) {
                        bVar2.injectMembers(dVar);
                    }
                    ((in.swiggy.android.widget.commons.d) aVar2).setOrchestratorProvider(dVar);
                }
            }
            this.G = true;
        }
        if (V3()) {
            this.C0 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            int i2 = 0;
            for (Object obj : observableArrayList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) obj;
                if (aVar3 instanceof in.swiggy.android.widget.rxcards.kit.contracts.a) {
                    h0 h0Var = new h0(i2, aVar3, 13);
                    in.swiggy.android.widget.rxcards.viewmodels.item.d dVar2 = (in.swiggy.android.widget.rxcards.viewmodels.item.d) ((in.swiggy.android.widget.rxcards.kit.contracts.a) aVar3);
                    dVar2.getClass();
                    dVar2.X2 = h0Var;
                }
                i2 = i3;
            }
        }
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) {
        iVar.getClass();
        for (in.swiggy.android.mvvm.base.a aVar : this.p0) {
            if (aVar instanceof in.swiggy.android.imCart.listeners.b) {
                ((in.swiggy.android.imCart.listeners.b) aVar).n1(iVar);
            }
        }
    }

    @Override // in.swiggy.android.feature.home.stackedwidget.d
    public final int t1(int i2) {
        int i3;
        int i4 = this.Q;
        try {
            if (i4 <= 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int i5 = i4 - 1;
            try {
                if (i4 <= 0) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                i3 = i2 % i4;
                return ((i5 - i3) * this.K) / this.Q;
            } catch (Exception unused) {
                i3 = 0;
            }
        } catch (Exception unused2) {
            return 0;
        }
    }
}
