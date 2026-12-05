package in.swiggy.android.mxn.feature.stackedwidget;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import com.swiggy.presentation.food.v2.PageType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.dls.q;
import in.swiggy.android.listingkit.interfaces.p;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.mxn.feature.stackedwidget.tabs.r;
import in.swiggy.android.mxn.grid.viewmodels.w;
import in.swiggy.android.perfkit.mediapolicy.MediaIntent;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.feature.home.model.stackedwidget.TabType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.j, s, in.swiggy.android.mxn.grid.helpers.k, in.swiggy.android.imCart.listeners.b, in.swiggy.android.imCart.listeners.n, in.swiggy.android.viewtypeinfo.a, in.swiggy.android.giftingCartKit.interfaces.a, p, in.swiggy.android.listingkit.interfaces.g, in.swiggy.android.instamart_widgets_kit.crossitems.a {
    public in.swiggy.android.commonsui.utils.dls.j A;
    public final Lazy A0;
    public final int A1;
    public in.swiggy.android.commons.utils.a B;
    public dagger.a C;
    public final Lazy C0;
    public final boolean C1;
    public in.swiggy.android.differentialapps.b D;
    public in.swiggy.android.viewmodelfactoryutils.b E;
    public in.swiggy.android.listingkit.utils.f F;
    public dagger.a G;
    public dagger.a H;
    public in.swiggy.android.listingkit.handlers.c I;
    public in.swiggy.android.commonsui.lifecycle.a J;
    public boolean K;
    public in.swiggy.android.mxn.grid.nativemxn.j L;
    public final in.swiggy.android.tejas.feature.home.model.stackedwidget.f M;
    public final ThemeType N;
    public final Lazy O;
    public final Padding P;
    public final Lazy Q;
    public final in.swiggy.android.widget.commons.i R;
    public final in.swiggy.android.widget.commons.i S;
    public final m T;
    public final Lazy T1;
    public final Lazy U;
    public final ObservableInt U1;
    public final boolean V;
    public final in.swiggy.android.mxn.grid.basevm.f V1;
    public boolean W;
    public final ObservableInt W1;
    public final boolean X;
    public final LinkedHashSet X1;
    public boolean Y;
    public int Y1;
    public in.swiggy.android.widget.instamart.item.kit.interfaces.c Z;
    public boolean Z1;
    public final long a2;
    public final long b2;
    public final Lazy c0;
    public final Lazy c1;
    public final long c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.stackedwidget.e f59200d;
    public final boolean d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f59201e;
    public final Lazy e1;
    public final Lazy e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59202f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f59203g;
    public final Lazy g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f59204h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f59205i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SharedPreferences f59206j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h f59207k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AnalyticsData f59208l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final BusinessLine f59209m;
    public final Function0 n;
    public final ThemeCategories o;
    public final in.swiggy.android.dls.theme.ThemeType p;
    public final ArrayList p0;
    public final ObservableInt p1;
    public dagger.b q;
    public in.swiggy.android.apputils.relevance.interfaces.b r;
    public PageType s;
    public dagger.b t;
    public dagger.b u;
    public in.swiggy.android.mndutils.h v;
    public dagger.a w;
    public IFeatureFlags x;
    public final Lazy x1;
    public in.swiggy.android.mxn_common.helpers.d y;
    public final boolean y1;
    public in.swiggy.android.commonsui.utils.dls.i z;

    public n(in.swiggy.android.tejas.feature.home.model.stackedwidget.e eVar, String str, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commonsui.view.fonts.d dVar, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.mndutils.interfaces.p pVar, in.swiggy.android.mvvm.e eVar2, io.reactivex.internal.disposables.a aVar2, SharedPreferences sharedPreferences, h hVar, AnalyticsData analyticsData, BusinessLine businessLine, Function0 function0, ThemeCategories themeCategories, in.swiggy.android.dls.theme.ThemeType themeType, HashMap map) {
        int iA;
        ThemeInfo defaultMode;
        String title;
        HeaderStyling headerStyling;
        Padding padding;
        ThemeInfo defaultMode2;
        eVar.getClass();
        str.getClass();
        aVar.getClass();
        cVar.getClass();
        kVar.getClass();
        dVar.getClass();
        kVar2.getClass();
        pVar.getClass();
        eVar2.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        businessLine.getClass();
        themeType.getClass();
        this.f59200d = eVar;
        this.f59201e = str;
        this.f59202f = aVar;
        this.f59203g = cVar;
        this.f59204h = kVar;
        this.f59205i = kVar2;
        this.f59206j = sharedPreferences;
        this.f59207k = hVar;
        this.f59208l = analyticsData;
        this.f59209m = businessLine;
        this.n = function0;
        this.o = themeCategories;
        this.p = themeType;
        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVarA = eVar.a();
        this.M = fVarA;
        BusinessLine businessLine2 = BusinessLine.Dineout;
        if (businessLine == businessLine2) {
            in.swiggy.android.dls.theme.ThemeType themeType2 = in.swiggy.android.dls.theme.ThemeType.DINEOUT_DARK;
        }
        WidgetTheme widgetThemeO = fVarA.o();
        ThemeType themeType3 = (widgetThemeO == null || (defaultMode2 = widgetThemeO.getDefaultMode()) == null || (themeType3 = defaultMode2.getThemeType()) == null) ? ThemeType.THEME_TYPE_LIGHT : themeType3;
        this.N = themeType3;
        final int i2 = 5;
        this.O = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.l
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Padding containerPadding;
                Padding containerPadding2;
                Padding containerPadding3;
                Padding containerPadding4;
                String title2;
                String subtitle;
                String imageId;
                String str2;
                HeaderStyling headerStyling2;
                HeaderStyling headerStyling3;
                HeaderStyling headerStyling4;
                HeaderStyling headerStyling5;
                HeaderStyling headerStyling6;
                HeaderStyling headerStyling7;
                HeaderStyling headerStyling8;
                String leadingText;
                CTA action;
                int i3 = i2;
                float left = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                boolean showSeparator = false;
                n nVar = this.b;
                switch (i3) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = nVar.f59203g;
                        ContainerStyle containerStyleD = nVar.M.d();
                        if (containerStyleD != null && (containerPadding = containerStyleD.getContainerPadding()) != null) {
                            left = containerPadding.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a));
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = nVar.f59203g;
                        ContainerStyle containerStyleD2 = nVar.M.d();
                        if (containerStyleD2 != null && (containerPadding2 = containerStyleD2.getContainerPadding()) != null) {
                            left = containerPadding2.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a));
                    case 2:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = nVar.f59203g;
                        ContainerStyle containerStyleD3 = nVar.M.d();
                        if (containerStyleD3 != null && (containerPadding3 = containerStyleD3.getContainerPadding()) != null) {
                            left = containerPadding3.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = nVar.f59203g;
                        ContainerStyle containerStyleD4 = nVar.M.d();
                        if (containerStyleD4 != null && (containerPadding4 = containerStyleD4.getContainerPadding()) != null) {
                            left = containerPadding4.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    case 4:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar = nVar.M;
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = nVar.f59203g;
                        ContainerStyle containerStyleD5 = fVar.d();
                        CornerRadius containerCornerRadius = containerStyleD5 != null ? containerStyleD5.getContainerCornerRadius() : null;
                        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                        if (containerCornerRadius != null) {
                            float topLeft = containerCornerRadius.getTopLeft();
                            Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a;
                            mVar.h(com.google.android.play.core.appupdate.b.Q(topLeft, context));
                            mVar.j(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getTopRight(), context), 0);
                            mVar.d(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getBottomLeft(), context));
                            mVar.f(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getBottomRight(), context));
                        }
                        return mVar.a();
                    case 5:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar2 = nVar.M;
                        GridHeaderData gridHeaderDataH = fVar2.h();
                        if (gridHeaderDataH == null || (title2 = gridHeaderDataH.getTitle()) == null) {
                            title2 = "";
                        }
                        GridHeaderData gridHeaderDataH2 = fVar2.h();
                        if (gridHeaderDataH2 == null || (subtitle = gridHeaderDataH2.getSubtitle()) == null) {
                            subtitle = "";
                        }
                        GridHeaderData gridHeaderDataH3 = fVar2.h();
                        if (gridHeaderDataH3 == null || (imageId = gridHeaderDataH3.getImageId()) == null) {
                            imageId = "";
                            str2 = imageId;
                        } else {
                            str2 = "";
                        }
                        String str3 = title2;
                        Padding padding2 = nVar.P;
                        GridHeaderData gridHeaderDataH4 = fVar2.h();
                        Integer titleSize = gridHeaderDataH4 != null ? gridHeaderDataH4.getTitleSize() : null;
                        GridHeaderData gridHeaderDataH5 = fVar2.h();
                        if (gridHeaderDataH5 != null && (leadingText = gridHeaderDataH5.getLeadingText()) != null) {
                            str2 = leadingText;
                        }
                        GridHeaderData gridHeaderDataH6 = fVar2.h();
                        Integer subtitleSize = (gridHeaderDataH6 == null || (headerStyling8 = gridHeaderDataH6.getHeaderStyling()) == null) ? null : headerStyling8.getSubtitleSize();
                        GridHeaderData gridHeaderDataH7 = fVar2.h();
                        String titleColor = (gridHeaderDataH7 == null || (headerStyling7 = gridHeaderDataH7.getHeaderStyling()) == null) ? null : headerStyling7.getTitleColor();
                        GridHeaderData gridHeaderDataH8 = fVar2.h();
                        String subtitleColor = (gridHeaderDataH8 == null || (headerStyling6 = gridHeaderDataH8.getHeaderStyling()) == null) ? null : headerStyling6.getSubtitleColor();
                        GridHeaderData gridHeaderDataH9 = fVar2.h();
                        LabelFont titleTypography = (gridHeaderDataH9 == null || (headerStyling5 = gridHeaderDataH9.getHeaderStyling()) == null) ? null : headerStyling5.getTitleTypography();
                        GridHeaderData gridHeaderDataH10 = fVar2.h();
                        LabelFont subtitleTypography = (gridHeaderDataH10 == null || (headerStyling4 = gridHeaderDataH10.getHeaderStyling()) == null) ? null : headerStyling4.getSubtitleTypography();
                        GridHeaderData gridHeaderDataH11 = fVar2.h();
                        Integer subtitleTopPadding = (gridHeaderDataH11 == null || (headerStyling3 = gridHeaderDataH11.getHeaderStyling()) == null) ? null : headerStyling3.getSubtitleTopPadding();
                        GridHeaderData gridHeaderDataH12 = fVar2.h();
                        if (gridHeaderDataH12 != null && (headerStyling2 = gridHeaderDataH12.getHeaderStyling()) != null) {
                            showSeparator = headerStyling2.getShowSeparator();
                        }
                        return new in.swiggy.android.tejas.feature.home.model.f(str3, subtitle, imageId, padding2, titleSize, str2, subtitleSize, titleColor, subtitleColor, titleTypography, subtitleTypography, subtitleTopPadding, showSeparator, null, false, null, 122880);
                    case 6:
                        return Boolean.valueOf(((in.swiggy.android.widget.commons.cardheader.b) nVar.c0.getF87262a()) != null);
                    case 7:
                        if (!nVar.C1) {
                            return "";
                        }
                        int iD = (((in.swiggy.android.commons.utils.contextservice.b) nVar.f59203g).b.d() - ((Number) nVar.A0.getF87262a()).intValue()) - ((Number) nVar.C0.getF87262a()).intValue();
                        in.swiggy.android.commons.utils.contextservice.c cVar7 = nVar.f59203g;
                        String strB = nVar.M.b();
                        return in.swiggy.android.commons.utils.contextservice.c.i(iD, -1, 192, cVar7, nVar.f59209m, strB == null ? "" : strB, false, false);
                    case 8:
                        return Boolean.valueOf(nVar.K);
                    case 9:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(nVar.p0);
                        g gVar = objFirstOrNull instanceof g ? (g) objFirstOrNull : null;
                        return new ObservableInt(gVar != null ? ((Number) gVar.X1.getF87262a()).intValue() : 0);
                    case 10:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar3 = nVar.M;
                        List listL = fVar3.l();
                        m mVar2 = nVar.T;
                        String strI = fVar3.i();
                        BusinessLine businessLine3 = nVar.f59209m;
                        String str4 = businessLine3 != BusinessLine.Instamart ? "-stacked-widgets" : "";
                        in.swiggy.android.analytics.interfaces.a aVar3 = nVar.f59202f;
                        in.swiggy.android.mvvm.services.k kVar3 = nVar.f59204h;
                        h hVar2 = nVar.f59207k;
                        AnalyticsData analyticsData2 = nVar.f59208l;
                        SharedPreferences sharedPreferences2 = nVar.f59206j;
                        in.swiggy.android.mndutils.h hVar3 = nVar.v;
                        if (hVar3 == null) {
                            Intrinsics.l("memoryStorage");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.i iVar = nVar.z;
                        if (iVar == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.j jVar = nVar.A;
                        if (jVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar, businessLine3, null, null, false, false, 1022);
                        boolean zJ = fVar3.j();
                        BusinessLine businessLine4 = nVar.f59209m;
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.i iVarM = fVar3.m();
                        String str5 = b0.f42385e;
                        return new r(listL, kVar3, mVar2, strI, str4, aVar3, sharedPreferences2, hVar2, analyticsData2, hVar3, iVar, aVarA, zJ, businessLine4, iVarM, (str5 == null || StringsKt.T(str5)) ? null : str5, new m(nVar, 0), businessLine3 == BusinessLine.Dineout ? nVar.f59203g : null, nVar.p);
                    default:
                        GridHeaderData gridHeaderDataH13 = nVar.M.h();
                        if (gridHeaderDataH13 == null || (action = gridHeaderDataH13.getAction()) == null) {
                            return null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVar4 = nVar.f59202f;
                        String str6 = nVar.f59201e;
                        ThemeType themeType4 = nVar.N;
                        in.swiggy.android.dls.theme.ThemeType themeType5 = nVar.p;
                        in.swiggy.android.dls.theme.ThemeType themeType6 = (nVar.f59209m == BusinessLine.Dineout && in.swiggy.android.foodcartcommons.services.c.F(themeType5)) ? themeType5 : null;
                        in.swiggy.android.mvvm.services.k kVar4 = nVar.f59204h;
                        in.swiggy.android.differentialapps.b bVar = nVar.D;
                        if (bVar != null) {
                            return new in.swiggy.android.widget.commons.cardheader.b(action, null, aVar4, str6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(12, nVar, action), bVar, kVar4, null, null, themeType4, themeType6, false, false, 104678);
                        }
                        Intrinsics.l("differentialAppExperienceProvider");
                        throw null;
                }
            }
        });
        GridHeaderData gridHeaderDataH = fVarA.h();
        this.P = (gridHeaderDataH == null || (headerStyling = gridHeaderDataH.getHeaderStyling()) == null || (padding = headerStyling.getPadding()) == null) ? new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : padding;
        this.Q = LazyKt.lazy(new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(13, this, dVar));
        SeparatorConfig separatorConfigN = fVarA.n();
        this.R = new in.swiggy.android.widget.commons.i(separatorConfigN != null ? separatorConfigN.getTop() : null, cVar);
        SeparatorConfig separatorConfigN2 = fVarA.n();
        this.S = new in.swiggy.android.widget.commons.i(separatorConfigN2 != null ? separatorConfigN2.getBottom() : null, cVar);
        final int i3 = 1;
        this.T = new m(this, 1);
        final int i4 = 10;
        this.U = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.l
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Padding containerPadding;
                Padding containerPadding2;
                Padding containerPadding3;
                Padding containerPadding4;
                String title2;
                String subtitle;
                String imageId;
                String str2;
                HeaderStyling headerStyling2;
                HeaderStyling headerStyling3;
                HeaderStyling headerStyling4;
                HeaderStyling headerStyling5;
                HeaderStyling headerStyling6;
                HeaderStyling headerStyling7;
                HeaderStyling headerStyling8;
                String leadingText;
                CTA action;
                int i5 = i4;
                float left = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                boolean showSeparator = false;
                n nVar = this.b;
                switch (i5) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = nVar.f59203g;
                        ContainerStyle containerStyleD = nVar.M.d();
                        if (containerStyleD != null && (containerPadding = containerStyleD.getContainerPadding()) != null) {
                            left = containerPadding.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a));
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = nVar.f59203g;
                        ContainerStyle containerStyleD2 = nVar.M.d();
                        if (containerStyleD2 != null && (containerPadding2 = containerStyleD2.getContainerPadding()) != null) {
                            left = containerPadding2.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a));
                    case 2:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = nVar.f59203g;
                        ContainerStyle containerStyleD3 = nVar.M.d();
                        if (containerStyleD3 != null && (containerPadding3 = containerStyleD3.getContainerPadding()) != null) {
                            left = containerPadding3.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = nVar.f59203g;
                        ContainerStyle containerStyleD4 = nVar.M.d();
                        if (containerStyleD4 != null && (containerPadding4 = containerStyleD4.getContainerPadding()) != null) {
                            left = containerPadding4.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    case 4:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar = nVar.M;
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = nVar.f59203g;
                        ContainerStyle containerStyleD5 = fVar.d();
                        CornerRadius containerCornerRadius = containerStyleD5 != null ? containerStyleD5.getContainerCornerRadius() : null;
                        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                        if (containerCornerRadius != null) {
                            float topLeft = containerCornerRadius.getTopLeft();
                            Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a;
                            mVar.h(com.google.android.play.core.appupdate.b.Q(topLeft, context));
                            mVar.j(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getTopRight(), context), 0);
                            mVar.d(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getBottomLeft(), context));
                            mVar.f(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getBottomRight(), context));
                        }
                        return mVar.a();
                    case 5:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar2 = nVar.M;
                        GridHeaderData gridHeaderDataH2 = fVar2.h();
                        if (gridHeaderDataH2 == null || (title2 = gridHeaderDataH2.getTitle()) == null) {
                            title2 = "";
                        }
                        GridHeaderData gridHeaderDataH3 = fVar2.h();
                        if (gridHeaderDataH3 == null || (subtitle = gridHeaderDataH3.getSubtitle()) == null) {
                            subtitle = "";
                        }
                        GridHeaderData gridHeaderDataH4 = fVar2.h();
                        if (gridHeaderDataH4 == null || (imageId = gridHeaderDataH4.getImageId()) == null) {
                            imageId = "";
                            str2 = imageId;
                        } else {
                            str2 = "";
                        }
                        String str3 = title2;
                        Padding padding2 = nVar.P;
                        GridHeaderData gridHeaderDataH5 = fVar2.h();
                        Integer titleSize = gridHeaderDataH5 != null ? gridHeaderDataH5.getTitleSize() : null;
                        GridHeaderData gridHeaderDataH6 = fVar2.h();
                        if (gridHeaderDataH6 != null && (leadingText = gridHeaderDataH6.getLeadingText()) != null) {
                            str2 = leadingText;
                        }
                        GridHeaderData gridHeaderDataH7 = fVar2.h();
                        Integer subtitleSize = (gridHeaderDataH7 == null || (headerStyling8 = gridHeaderDataH7.getHeaderStyling()) == null) ? null : headerStyling8.getSubtitleSize();
                        GridHeaderData gridHeaderDataH8 = fVar2.h();
                        String titleColor = (gridHeaderDataH8 == null || (headerStyling7 = gridHeaderDataH8.getHeaderStyling()) == null) ? null : headerStyling7.getTitleColor();
                        GridHeaderData gridHeaderDataH9 = fVar2.h();
                        String subtitleColor = (gridHeaderDataH9 == null || (headerStyling6 = gridHeaderDataH9.getHeaderStyling()) == null) ? null : headerStyling6.getSubtitleColor();
                        GridHeaderData gridHeaderDataH10 = fVar2.h();
                        LabelFont titleTypography = (gridHeaderDataH10 == null || (headerStyling5 = gridHeaderDataH10.getHeaderStyling()) == null) ? null : headerStyling5.getTitleTypography();
                        GridHeaderData gridHeaderDataH11 = fVar2.h();
                        LabelFont subtitleTypography = (gridHeaderDataH11 == null || (headerStyling4 = gridHeaderDataH11.getHeaderStyling()) == null) ? null : headerStyling4.getSubtitleTypography();
                        GridHeaderData gridHeaderDataH12 = fVar2.h();
                        Integer subtitleTopPadding = (gridHeaderDataH12 == null || (headerStyling3 = gridHeaderDataH12.getHeaderStyling()) == null) ? null : headerStyling3.getSubtitleTopPadding();
                        GridHeaderData gridHeaderDataH13 = fVar2.h();
                        if (gridHeaderDataH13 != null && (headerStyling2 = gridHeaderDataH13.getHeaderStyling()) != null) {
                            showSeparator = headerStyling2.getShowSeparator();
                        }
                        return new in.swiggy.android.tejas.feature.home.model.f(str3, subtitle, imageId, padding2, titleSize, str2, subtitleSize, titleColor, subtitleColor, titleTypography, subtitleTypography, subtitleTopPadding, showSeparator, null, false, null, 122880);
                    case 6:
                        return Boolean.valueOf(((in.swiggy.android.widget.commons.cardheader.b) nVar.c0.getF87262a()) != null);
                    case 7:
                        if (!nVar.C1) {
                            return "";
                        }
                        int iD = (((in.swiggy.android.commons.utils.contextservice.b) nVar.f59203g).b.d() - ((Number) nVar.A0.getF87262a()).intValue()) - ((Number) nVar.C0.getF87262a()).intValue();
                        in.swiggy.android.commons.utils.contextservice.c cVar7 = nVar.f59203g;
                        String strB = nVar.M.b();
                        return in.swiggy.android.commons.utils.contextservice.c.i(iD, -1, 192, cVar7, nVar.f59209m, strB == null ? "" : strB, false, false);
                    case 8:
                        return Boolean.valueOf(nVar.K);
                    case 9:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(nVar.p0);
                        g gVar = objFirstOrNull instanceof g ? (g) objFirstOrNull : null;
                        return new ObservableInt(gVar != null ? ((Number) gVar.X1.getF87262a()).intValue() : 0);
                    case 10:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar3 = nVar.M;
                        List listL = fVar3.l();
                        m mVar2 = nVar.T;
                        String strI = fVar3.i();
                        BusinessLine businessLine3 = nVar.f59209m;
                        String str4 = businessLine3 != BusinessLine.Instamart ? "-stacked-widgets" : "";
                        in.swiggy.android.analytics.interfaces.a aVar3 = nVar.f59202f;
                        in.swiggy.android.mvvm.services.k kVar3 = nVar.f59204h;
                        h hVar2 = nVar.f59207k;
                        AnalyticsData analyticsData2 = nVar.f59208l;
                        SharedPreferences sharedPreferences2 = nVar.f59206j;
                        in.swiggy.android.mndutils.h hVar3 = nVar.v;
                        if (hVar3 == null) {
                            Intrinsics.l("memoryStorage");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.i iVar = nVar.z;
                        if (iVar == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.j jVar = nVar.A;
                        if (jVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar, businessLine3, null, null, false, false, 1022);
                        boolean zJ = fVar3.j();
                        BusinessLine businessLine4 = nVar.f59209m;
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.i iVarM = fVar3.m();
                        String str5 = b0.f42385e;
                        return new r(listL, kVar3, mVar2, strI, str4, aVar3, sharedPreferences2, hVar2, analyticsData2, hVar3, iVar, aVarA, zJ, businessLine4, iVarM, (str5 == null || StringsKt.T(str5)) ? null : str5, new m(nVar, 0), businessLine3 == BusinessLine.Dineout ? nVar.f59203g : null, nVar.p);
                    default:
                        GridHeaderData gridHeaderDataH14 = nVar.M.h();
                        if (gridHeaderDataH14 == null || (action = gridHeaderDataH14.getAction()) == null) {
                            return null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVar4 = nVar.f59202f;
                        String str6 = nVar.f59201e;
                        ThemeType themeType4 = nVar.N;
                        in.swiggy.android.dls.theme.ThemeType themeType5 = nVar.p;
                        in.swiggy.android.dls.theme.ThemeType themeType6 = (nVar.f59209m == BusinessLine.Dineout && in.swiggy.android.foodcartcommons.services.c.F(themeType5)) ? themeType5 : null;
                        in.swiggy.android.mvvm.services.k kVar4 = nVar.f59204h;
                        in.swiggy.android.differentialapps.b bVar = nVar.D;
                        if (bVar != null) {
                            return new in.swiggy.android.widget.commons.cardheader.b(action, null, aVar4, str6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(12, nVar, action), bVar, kVar4, null, null, themeType4, themeType6, false, false, 104678);
                        }
                        Intrinsics.l("differentialAppExperienceProvider");
                        throw null;
                }
            }
        });
        this.V = !eVar.a().l().isEmpty();
        this.X = true;
        final int i5 = 11;
        this.c0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.l
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Padding containerPadding;
                Padding containerPadding2;
                Padding containerPadding3;
                Padding containerPadding4;
                String title2;
                String subtitle;
                String imageId;
                String str2;
                HeaderStyling headerStyling2;
                HeaderStyling headerStyling3;
                HeaderStyling headerStyling4;
                HeaderStyling headerStyling5;
                HeaderStyling headerStyling6;
                HeaderStyling headerStyling7;
                HeaderStyling headerStyling8;
                String leadingText;
                CTA action;
                int i6 = i5;
                float left = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                boolean showSeparator = false;
                n nVar = this.b;
                switch (i6) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = nVar.f59203g;
                        ContainerStyle containerStyleD = nVar.M.d();
                        if (containerStyleD != null && (containerPadding = containerStyleD.getContainerPadding()) != null) {
                            left = containerPadding.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a));
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = nVar.f59203g;
                        ContainerStyle containerStyleD2 = nVar.M.d();
                        if (containerStyleD2 != null && (containerPadding2 = containerStyleD2.getContainerPadding()) != null) {
                            left = containerPadding2.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a));
                    case 2:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = nVar.f59203g;
                        ContainerStyle containerStyleD3 = nVar.M.d();
                        if (containerStyleD3 != null && (containerPadding3 = containerStyleD3.getContainerPadding()) != null) {
                            left = containerPadding3.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = nVar.f59203g;
                        ContainerStyle containerStyleD4 = nVar.M.d();
                        if (containerStyleD4 != null && (containerPadding4 = containerStyleD4.getContainerPadding()) != null) {
                            left = containerPadding4.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    case 4:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar = nVar.M;
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = nVar.f59203g;
                        ContainerStyle containerStyleD5 = fVar.d();
                        CornerRadius containerCornerRadius = containerStyleD5 != null ? containerStyleD5.getContainerCornerRadius() : null;
                        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                        if (containerCornerRadius != null) {
                            float topLeft = containerCornerRadius.getTopLeft();
                            Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a;
                            mVar.h(com.google.android.play.core.appupdate.b.Q(topLeft, context));
                            mVar.j(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getTopRight(), context), 0);
                            mVar.d(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getBottomLeft(), context));
                            mVar.f(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getBottomRight(), context));
                        }
                        return mVar.a();
                    case 5:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar2 = nVar.M;
                        GridHeaderData gridHeaderDataH2 = fVar2.h();
                        if (gridHeaderDataH2 == null || (title2 = gridHeaderDataH2.getTitle()) == null) {
                            title2 = "";
                        }
                        GridHeaderData gridHeaderDataH3 = fVar2.h();
                        if (gridHeaderDataH3 == null || (subtitle = gridHeaderDataH3.getSubtitle()) == null) {
                            subtitle = "";
                        }
                        GridHeaderData gridHeaderDataH4 = fVar2.h();
                        if (gridHeaderDataH4 == null || (imageId = gridHeaderDataH4.getImageId()) == null) {
                            imageId = "";
                            str2 = imageId;
                        } else {
                            str2 = "";
                        }
                        String str3 = title2;
                        Padding padding2 = nVar.P;
                        GridHeaderData gridHeaderDataH5 = fVar2.h();
                        Integer titleSize = gridHeaderDataH5 != null ? gridHeaderDataH5.getTitleSize() : null;
                        GridHeaderData gridHeaderDataH6 = fVar2.h();
                        if (gridHeaderDataH6 != null && (leadingText = gridHeaderDataH6.getLeadingText()) != null) {
                            str2 = leadingText;
                        }
                        GridHeaderData gridHeaderDataH7 = fVar2.h();
                        Integer subtitleSize = (gridHeaderDataH7 == null || (headerStyling8 = gridHeaderDataH7.getHeaderStyling()) == null) ? null : headerStyling8.getSubtitleSize();
                        GridHeaderData gridHeaderDataH8 = fVar2.h();
                        String titleColor = (gridHeaderDataH8 == null || (headerStyling7 = gridHeaderDataH8.getHeaderStyling()) == null) ? null : headerStyling7.getTitleColor();
                        GridHeaderData gridHeaderDataH9 = fVar2.h();
                        String subtitleColor = (gridHeaderDataH9 == null || (headerStyling6 = gridHeaderDataH9.getHeaderStyling()) == null) ? null : headerStyling6.getSubtitleColor();
                        GridHeaderData gridHeaderDataH10 = fVar2.h();
                        LabelFont titleTypography = (gridHeaderDataH10 == null || (headerStyling5 = gridHeaderDataH10.getHeaderStyling()) == null) ? null : headerStyling5.getTitleTypography();
                        GridHeaderData gridHeaderDataH11 = fVar2.h();
                        LabelFont subtitleTypography = (gridHeaderDataH11 == null || (headerStyling4 = gridHeaderDataH11.getHeaderStyling()) == null) ? null : headerStyling4.getSubtitleTypography();
                        GridHeaderData gridHeaderDataH12 = fVar2.h();
                        Integer subtitleTopPadding = (gridHeaderDataH12 == null || (headerStyling3 = gridHeaderDataH12.getHeaderStyling()) == null) ? null : headerStyling3.getSubtitleTopPadding();
                        GridHeaderData gridHeaderDataH13 = fVar2.h();
                        if (gridHeaderDataH13 != null && (headerStyling2 = gridHeaderDataH13.getHeaderStyling()) != null) {
                            showSeparator = headerStyling2.getShowSeparator();
                        }
                        return new in.swiggy.android.tejas.feature.home.model.f(str3, subtitle, imageId, padding2, titleSize, str2, subtitleSize, titleColor, subtitleColor, titleTypography, subtitleTypography, subtitleTopPadding, showSeparator, null, false, null, 122880);
                    case 6:
                        return Boolean.valueOf(((in.swiggy.android.widget.commons.cardheader.b) nVar.c0.getF87262a()) != null);
                    case 7:
                        if (!nVar.C1) {
                            return "";
                        }
                        int iD = (((in.swiggy.android.commons.utils.contextservice.b) nVar.f59203g).b.d() - ((Number) nVar.A0.getF87262a()).intValue()) - ((Number) nVar.C0.getF87262a()).intValue();
                        in.swiggy.android.commons.utils.contextservice.c cVar7 = nVar.f59203g;
                        String strB = nVar.M.b();
                        return in.swiggy.android.commons.utils.contextservice.c.i(iD, -1, 192, cVar7, nVar.f59209m, strB == null ? "" : strB, false, false);
                    case 8:
                        return Boolean.valueOf(nVar.K);
                    case 9:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(nVar.p0);
                        g gVar = objFirstOrNull instanceof g ? (g) objFirstOrNull : null;
                        return new ObservableInt(gVar != null ? ((Number) gVar.X1.getF87262a()).intValue() : 0);
                    case 10:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar3 = nVar.M;
                        List listL = fVar3.l();
                        m mVar2 = nVar.T;
                        String strI = fVar3.i();
                        BusinessLine businessLine3 = nVar.f59209m;
                        String str4 = businessLine3 != BusinessLine.Instamart ? "-stacked-widgets" : "";
                        in.swiggy.android.analytics.interfaces.a aVar3 = nVar.f59202f;
                        in.swiggy.android.mvvm.services.k kVar3 = nVar.f59204h;
                        h hVar2 = nVar.f59207k;
                        AnalyticsData analyticsData2 = nVar.f59208l;
                        SharedPreferences sharedPreferences2 = nVar.f59206j;
                        in.swiggy.android.mndutils.h hVar3 = nVar.v;
                        if (hVar3 == null) {
                            Intrinsics.l("memoryStorage");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.i iVar = nVar.z;
                        if (iVar == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.j jVar = nVar.A;
                        if (jVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar, businessLine3, null, null, false, false, 1022);
                        boolean zJ = fVar3.j();
                        BusinessLine businessLine4 = nVar.f59209m;
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.i iVarM = fVar3.m();
                        String str5 = b0.f42385e;
                        return new r(listL, kVar3, mVar2, strI, str4, aVar3, sharedPreferences2, hVar2, analyticsData2, hVar3, iVar, aVarA, zJ, businessLine4, iVarM, (str5 == null || StringsKt.T(str5)) ? null : str5, new m(nVar, 0), businessLine3 == BusinessLine.Dineout ? nVar.f59203g : null, nVar.p);
                    default:
                        GridHeaderData gridHeaderDataH14 = nVar.M.h();
                        if (gridHeaderDataH14 == null || (action = gridHeaderDataH14.getAction()) == null) {
                            return null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVar4 = nVar.f59202f;
                        String str6 = nVar.f59201e;
                        ThemeType themeType4 = nVar.N;
                        in.swiggy.android.dls.theme.ThemeType themeType5 = nVar.p;
                        in.swiggy.android.dls.theme.ThemeType themeType6 = (nVar.f59209m == BusinessLine.Dineout && in.swiggy.android.foodcartcommons.services.c.F(themeType5)) ? themeType5 : null;
                        in.swiggy.android.mvvm.services.k kVar4 = nVar.f59204h;
                        in.swiggy.android.differentialapps.b bVar = nVar.D;
                        if (bVar != null) {
                            return new in.swiggy.android.widget.commons.cardheader.b(action, null, aVar4, str6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(12, nVar, action), bVar, kVar4, null, null, themeType4, themeType6, false, false, 104678);
                        }
                        Intrinsics.l("differentialAppExperienceProvider");
                        throw null;
                }
            }
        });
        this.p0 = new ArrayList();
        final int i6 = 0;
        this.A0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.l
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Padding containerPadding;
                Padding containerPadding2;
                Padding containerPadding3;
                Padding containerPadding4;
                String title2;
                String subtitle;
                String imageId;
                String str2;
                HeaderStyling headerStyling2;
                HeaderStyling headerStyling3;
                HeaderStyling headerStyling4;
                HeaderStyling headerStyling5;
                HeaderStyling headerStyling6;
                HeaderStyling headerStyling7;
                HeaderStyling headerStyling8;
                String leadingText;
                CTA action;
                int i7 = i6;
                float left = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                boolean showSeparator = false;
                n nVar = this.b;
                switch (i7) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = nVar.f59203g;
                        ContainerStyle containerStyleD = nVar.M.d();
                        if (containerStyleD != null && (containerPadding = containerStyleD.getContainerPadding()) != null) {
                            left = containerPadding.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a));
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = nVar.f59203g;
                        ContainerStyle containerStyleD2 = nVar.M.d();
                        if (containerStyleD2 != null && (containerPadding2 = containerStyleD2.getContainerPadding()) != null) {
                            left = containerPadding2.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a));
                    case 2:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = nVar.f59203g;
                        ContainerStyle containerStyleD3 = nVar.M.d();
                        if (containerStyleD3 != null && (containerPadding3 = containerStyleD3.getContainerPadding()) != null) {
                            left = containerPadding3.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = nVar.f59203g;
                        ContainerStyle containerStyleD4 = nVar.M.d();
                        if (containerStyleD4 != null && (containerPadding4 = containerStyleD4.getContainerPadding()) != null) {
                            left = containerPadding4.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    case 4:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar = nVar.M;
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = nVar.f59203g;
                        ContainerStyle containerStyleD5 = fVar.d();
                        CornerRadius containerCornerRadius = containerStyleD5 != null ? containerStyleD5.getContainerCornerRadius() : null;
                        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                        if (containerCornerRadius != null) {
                            float topLeft = containerCornerRadius.getTopLeft();
                            Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a;
                            mVar.h(com.google.android.play.core.appupdate.b.Q(topLeft, context));
                            mVar.j(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getTopRight(), context), 0);
                            mVar.d(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getBottomLeft(), context));
                            mVar.f(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getBottomRight(), context));
                        }
                        return mVar.a();
                    case 5:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar2 = nVar.M;
                        GridHeaderData gridHeaderDataH2 = fVar2.h();
                        if (gridHeaderDataH2 == null || (title2 = gridHeaderDataH2.getTitle()) == null) {
                            title2 = "";
                        }
                        GridHeaderData gridHeaderDataH3 = fVar2.h();
                        if (gridHeaderDataH3 == null || (subtitle = gridHeaderDataH3.getSubtitle()) == null) {
                            subtitle = "";
                        }
                        GridHeaderData gridHeaderDataH4 = fVar2.h();
                        if (gridHeaderDataH4 == null || (imageId = gridHeaderDataH4.getImageId()) == null) {
                            imageId = "";
                            str2 = imageId;
                        } else {
                            str2 = "";
                        }
                        String str3 = title2;
                        Padding padding2 = nVar.P;
                        GridHeaderData gridHeaderDataH5 = fVar2.h();
                        Integer titleSize = gridHeaderDataH5 != null ? gridHeaderDataH5.getTitleSize() : null;
                        GridHeaderData gridHeaderDataH6 = fVar2.h();
                        if (gridHeaderDataH6 != null && (leadingText = gridHeaderDataH6.getLeadingText()) != null) {
                            str2 = leadingText;
                        }
                        GridHeaderData gridHeaderDataH7 = fVar2.h();
                        Integer subtitleSize = (gridHeaderDataH7 == null || (headerStyling8 = gridHeaderDataH7.getHeaderStyling()) == null) ? null : headerStyling8.getSubtitleSize();
                        GridHeaderData gridHeaderDataH8 = fVar2.h();
                        String titleColor = (gridHeaderDataH8 == null || (headerStyling7 = gridHeaderDataH8.getHeaderStyling()) == null) ? null : headerStyling7.getTitleColor();
                        GridHeaderData gridHeaderDataH9 = fVar2.h();
                        String subtitleColor = (gridHeaderDataH9 == null || (headerStyling6 = gridHeaderDataH9.getHeaderStyling()) == null) ? null : headerStyling6.getSubtitleColor();
                        GridHeaderData gridHeaderDataH10 = fVar2.h();
                        LabelFont titleTypography = (gridHeaderDataH10 == null || (headerStyling5 = gridHeaderDataH10.getHeaderStyling()) == null) ? null : headerStyling5.getTitleTypography();
                        GridHeaderData gridHeaderDataH11 = fVar2.h();
                        LabelFont subtitleTypography = (gridHeaderDataH11 == null || (headerStyling4 = gridHeaderDataH11.getHeaderStyling()) == null) ? null : headerStyling4.getSubtitleTypography();
                        GridHeaderData gridHeaderDataH12 = fVar2.h();
                        Integer subtitleTopPadding = (gridHeaderDataH12 == null || (headerStyling3 = gridHeaderDataH12.getHeaderStyling()) == null) ? null : headerStyling3.getSubtitleTopPadding();
                        GridHeaderData gridHeaderDataH13 = fVar2.h();
                        if (gridHeaderDataH13 != null && (headerStyling2 = gridHeaderDataH13.getHeaderStyling()) != null) {
                            showSeparator = headerStyling2.getShowSeparator();
                        }
                        return new in.swiggy.android.tejas.feature.home.model.f(str3, subtitle, imageId, padding2, titleSize, str2, subtitleSize, titleColor, subtitleColor, titleTypography, subtitleTypography, subtitleTopPadding, showSeparator, null, false, null, 122880);
                    case 6:
                        return Boolean.valueOf(((in.swiggy.android.widget.commons.cardheader.b) nVar.c0.getF87262a()) != null);
                    case 7:
                        if (!nVar.C1) {
                            return "";
                        }
                        int iD = (((in.swiggy.android.commons.utils.contextservice.b) nVar.f59203g).b.d() - ((Number) nVar.A0.getF87262a()).intValue()) - ((Number) nVar.C0.getF87262a()).intValue();
                        in.swiggy.android.commons.utils.contextservice.c cVar7 = nVar.f59203g;
                        String strB = nVar.M.b();
                        return in.swiggy.android.commons.utils.contextservice.c.i(iD, -1, 192, cVar7, nVar.f59209m, strB == null ? "" : strB, false, false);
                    case 8:
                        return Boolean.valueOf(nVar.K);
                    case 9:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(nVar.p0);
                        g gVar = objFirstOrNull instanceof g ? (g) objFirstOrNull : null;
                        return new ObservableInt(gVar != null ? ((Number) gVar.X1.getF87262a()).intValue() : 0);
                    case 10:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar3 = nVar.M;
                        List listL = fVar3.l();
                        m mVar2 = nVar.T;
                        String strI = fVar3.i();
                        BusinessLine businessLine3 = nVar.f59209m;
                        String str4 = businessLine3 != BusinessLine.Instamart ? "-stacked-widgets" : "";
                        in.swiggy.android.analytics.interfaces.a aVar3 = nVar.f59202f;
                        in.swiggy.android.mvvm.services.k kVar3 = nVar.f59204h;
                        h hVar2 = nVar.f59207k;
                        AnalyticsData analyticsData2 = nVar.f59208l;
                        SharedPreferences sharedPreferences2 = nVar.f59206j;
                        in.swiggy.android.mndutils.h hVar3 = nVar.v;
                        if (hVar3 == null) {
                            Intrinsics.l("memoryStorage");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.i iVar = nVar.z;
                        if (iVar == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.j jVar = nVar.A;
                        if (jVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar, businessLine3, null, null, false, false, 1022);
                        boolean zJ = fVar3.j();
                        BusinessLine businessLine4 = nVar.f59209m;
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.i iVarM = fVar3.m();
                        String str5 = b0.f42385e;
                        return new r(listL, kVar3, mVar2, strI, str4, aVar3, sharedPreferences2, hVar2, analyticsData2, hVar3, iVar, aVarA, zJ, businessLine4, iVarM, (str5 == null || StringsKt.T(str5)) ? null : str5, new m(nVar, 0), businessLine3 == BusinessLine.Dineout ? nVar.f59203g : null, nVar.p);
                    default:
                        GridHeaderData gridHeaderDataH14 = nVar.M.h();
                        if (gridHeaderDataH14 == null || (action = gridHeaderDataH14.getAction()) == null) {
                            return null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVar4 = nVar.f59202f;
                        String str6 = nVar.f59201e;
                        ThemeType themeType4 = nVar.N;
                        in.swiggy.android.dls.theme.ThemeType themeType5 = nVar.p;
                        in.swiggy.android.dls.theme.ThemeType themeType6 = (nVar.f59209m == BusinessLine.Dineout && in.swiggy.android.foodcartcommons.services.c.F(themeType5)) ? themeType5 : null;
                        in.swiggy.android.mvvm.services.k kVar4 = nVar.f59204h;
                        in.swiggy.android.differentialapps.b bVar = nVar.D;
                        if (bVar != null) {
                            return new in.swiggy.android.widget.commons.cardheader.b(action, null, aVar4, str6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(12, nVar, action), bVar, kVar4, null, null, themeType4, themeType6, false, false, 104678);
                        }
                        Intrinsics.l("differentialAppExperienceProvider");
                        throw null;
                }
            }
        });
        this.C0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.l
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Padding containerPadding;
                Padding containerPadding2;
                Padding containerPadding3;
                Padding containerPadding4;
                String title2;
                String subtitle;
                String imageId;
                String str2;
                HeaderStyling headerStyling2;
                HeaderStyling headerStyling3;
                HeaderStyling headerStyling4;
                HeaderStyling headerStyling5;
                HeaderStyling headerStyling6;
                HeaderStyling headerStyling7;
                HeaderStyling headerStyling8;
                String leadingText;
                CTA action;
                int i7 = i3;
                float left = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                boolean showSeparator = false;
                n nVar = this.b;
                switch (i7) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = nVar.f59203g;
                        ContainerStyle containerStyleD = nVar.M.d();
                        if (containerStyleD != null && (containerPadding = containerStyleD.getContainerPadding()) != null) {
                            left = containerPadding.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a));
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = nVar.f59203g;
                        ContainerStyle containerStyleD2 = nVar.M.d();
                        if (containerStyleD2 != null && (containerPadding2 = containerStyleD2.getContainerPadding()) != null) {
                            left = containerPadding2.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a));
                    case 2:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = nVar.f59203g;
                        ContainerStyle containerStyleD3 = nVar.M.d();
                        if (containerStyleD3 != null && (containerPadding3 = containerStyleD3.getContainerPadding()) != null) {
                            left = containerPadding3.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = nVar.f59203g;
                        ContainerStyle containerStyleD4 = nVar.M.d();
                        if (containerStyleD4 != null && (containerPadding4 = containerStyleD4.getContainerPadding()) != null) {
                            left = containerPadding4.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    case 4:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar = nVar.M;
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = nVar.f59203g;
                        ContainerStyle containerStyleD5 = fVar.d();
                        CornerRadius containerCornerRadius = containerStyleD5 != null ? containerStyleD5.getContainerCornerRadius() : null;
                        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                        if (containerCornerRadius != null) {
                            float topLeft = containerCornerRadius.getTopLeft();
                            Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a;
                            mVar.h(com.google.android.play.core.appupdate.b.Q(topLeft, context));
                            mVar.j(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getTopRight(), context), 0);
                            mVar.d(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getBottomLeft(), context));
                            mVar.f(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getBottomRight(), context));
                        }
                        return mVar.a();
                    case 5:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar2 = nVar.M;
                        GridHeaderData gridHeaderDataH2 = fVar2.h();
                        if (gridHeaderDataH2 == null || (title2 = gridHeaderDataH2.getTitle()) == null) {
                            title2 = "";
                        }
                        GridHeaderData gridHeaderDataH3 = fVar2.h();
                        if (gridHeaderDataH3 == null || (subtitle = gridHeaderDataH3.getSubtitle()) == null) {
                            subtitle = "";
                        }
                        GridHeaderData gridHeaderDataH4 = fVar2.h();
                        if (gridHeaderDataH4 == null || (imageId = gridHeaderDataH4.getImageId()) == null) {
                            imageId = "";
                            str2 = imageId;
                        } else {
                            str2 = "";
                        }
                        String str3 = title2;
                        Padding padding2 = nVar.P;
                        GridHeaderData gridHeaderDataH5 = fVar2.h();
                        Integer titleSize = gridHeaderDataH5 != null ? gridHeaderDataH5.getTitleSize() : null;
                        GridHeaderData gridHeaderDataH6 = fVar2.h();
                        if (gridHeaderDataH6 != null && (leadingText = gridHeaderDataH6.getLeadingText()) != null) {
                            str2 = leadingText;
                        }
                        GridHeaderData gridHeaderDataH7 = fVar2.h();
                        Integer subtitleSize = (gridHeaderDataH7 == null || (headerStyling8 = gridHeaderDataH7.getHeaderStyling()) == null) ? null : headerStyling8.getSubtitleSize();
                        GridHeaderData gridHeaderDataH8 = fVar2.h();
                        String titleColor = (gridHeaderDataH8 == null || (headerStyling7 = gridHeaderDataH8.getHeaderStyling()) == null) ? null : headerStyling7.getTitleColor();
                        GridHeaderData gridHeaderDataH9 = fVar2.h();
                        String subtitleColor = (gridHeaderDataH9 == null || (headerStyling6 = gridHeaderDataH9.getHeaderStyling()) == null) ? null : headerStyling6.getSubtitleColor();
                        GridHeaderData gridHeaderDataH10 = fVar2.h();
                        LabelFont titleTypography = (gridHeaderDataH10 == null || (headerStyling5 = gridHeaderDataH10.getHeaderStyling()) == null) ? null : headerStyling5.getTitleTypography();
                        GridHeaderData gridHeaderDataH11 = fVar2.h();
                        LabelFont subtitleTypography = (gridHeaderDataH11 == null || (headerStyling4 = gridHeaderDataH11.getHeaderStyling()) == null) ? null : headerStyling4.getSubtitleTypography();
                        GridHeaderData gridHeaderDataH12 = fVar2.h();
                        Integer subtitleTopPadding = (gridHeaderDataH12 == null || (headerStyling3 = gridHeaderDataH12.getHeaderStyling()) == null) ? null : headerStyling3.getSubtitleTopPadding();
                        GridHeaderData gridHeaderDataH13 = fVar2.h();
                        if (gridHeaderDataH13 != null && (headerStyling2 = gridHeaderDataH13.getHeaderStyling()) != null) {
                            showSeparator = headerStyling2.getShowSeparator();
                        }
                        return new in.swiggy.android.tejas.feature.home.model.f(str3, subtitle, imageId, padding2, titleSize, str2, subtitleSize, titleColor, subtitleColor, titleTypography, subtitleTypography, subtitleTopPadding, showSeparator, null, false, null, 122880);
                    case 6:
                        return Boolean.valueOf(((in.swiggy.android.widget.commons.cardheader.b) nVar.c0.getF87262a()) != null);
                    case 7:
                        if (!nVar.C1) {
                            return "";
                        }
                        int iD = (((in.swiggy.android.commons.utils.contextservice.b) nVar.f59203g).b.d() - ((Number) nVar.A0.getF87262a()).intValue()) - ((Number) nVar.C0.getF87262a()).intValue();
                        in.swiggy.android.commons.utils.contextservice.c cVar7 = nVar.f59203g;
                        String strB = nVar.M.b();
                        return in.swiggy.android.commons.utils.contextservice.c.i(iD, -1, 192, cVar7, nVar.f59209m, strB == null ? "" : strB, false, false);
                    case 8:
                        return Boolean.valueOf(nVar.K);
                    case 9:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(nVar.p0);
                        g gVar = objFirstOrNull instanceof g ? (g) objFirstOrNull : null;
                        return new ObservableInt(gVar != null ? ((Number) gVar.X1.getF87262a()).intValue() : 0);
                    case 10:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar3 = nVar.M;
                        List listL = fVar3.l();
                        m mVar2 = nVar.T;
                        String strI = fVar3.i();
                        BusinessLine businessLine3 = nVar.f59209m;
                        String str4 = businessLine3 != BusinessLine.Instamart ? "-stacked-widgets" : "";
                        in.swiggy.android.analytics.interfaces.a aVar3 = nVar.f59202f;
                        in.swiggy.android.mvvm.services.k kVar3 = nVar.f59204h;
                        h hVar2 = nVar.f59207k;
                        AnalyticsData analyticsData2 = nVar.f59208l;
                        SharedPreferences sharedPreferences2 = nVar.f59206j;
                        in.swiggy.android.mndutils.h hVar3 = nVar.v;
                        if (hVar3 == null) {
                            Intrinsics.l("memoryStorage");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.i iVar = nVar.z;
                        if (iVar == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.j jVar = nVar.A;
                        if (jVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar, businessLine3, null, null, false, false, 1022);
                        boolean zJ = fVar3.j();
                        BusinessLine businessLine4 = nVar.f59209m;
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.i iVarM = fVar3.m();
                        String str5 = b0.f42385e;
                        return new r(listL, kVar3, mVar2, strI, str4, aVar3, sharedPreferences2, hVar2, analyticsData2, hVar3, iVar, aVarA, zJ, businessLine4, iVarM, (str5 == null || StringsKt.T(str5)) ? null : str5, new m(nVar, 0), businessLine3 == BusinessLine.Dineout ? nVar.f59203g : null, nVar.p);
                    default:
                        GridHeaderData gridHeaderDataH14 = nVar.M.h();
                        if (gridHeaderDataH14 == null || (action = gridHeaderDataH14.getAction()) == null) {
                            return null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVar4 = nVar.f59202f;
                        String str6 = nVar.f59201e;
                        ThemeType themeType4 = nVar.N;
                        in.swiggy.android.dls.theme.ThemeType themeType5 = nVar.p;
                        in.swiggy.android.dls.theme.ThemeType themeType6 = (nVar.f59209m == BusinessLine.Dineout && in.swiggy.android.foodcartcommons.services.c.F(themeType5)) ? themeType5 : null;
                        in.swiggy.android.mvvm.services.k kVar4 = nVar.f59204h;
                        in.swiggy.android.differentialapps.b bVar = nVar.D;
                        if (bVar != null) {
                            return new in.swiggy.android.widget.commons.cardheader.b(action, null, aVar4, str6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(12, nVar, action), bVar, kVar4, null, null, themeType4, themeType6, false, false, 104678);
                        }
                        Intrinsics.l("differentialAppExperienceProvider");
                        throw null;
                }
            }
        });
        final int i7 = 2;
        this.c1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.l
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Padding containerPadding;
                Padding containerPadding2;
                Padding containerPadding3;
                Padding containerPadding4;
                String title2;
                String subtitle;
                String imageId;
                String str2;
                HeaderStyling headerStyling2;
                HeaderStyling headerStyling3;
                HeaderStyling headerStyling4;
                HeaderStyling headerStyling5;
                HeaderStyling headerStyling6;
                HeaderStyling headerStyling7;
                HeaderStyling headerStyling8;
                String leadingText;
                CTA action;
                int i8 = i7;
                float left = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                boolean showSeparator = false;
                n nVar = this.b;
                switch (i8) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = nVar.f59203g;
                        ContainerStyle containerStyleD = nVar.M.d();
                        if (containerStyleD != null && (containerPadding = containerStyleD.getContainerPadding()) != null) {
                            left = containerPadding.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a));
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = nVar.f59203g;
                        ContainerStyle containerStyleD2 = nVar.M.d();
                        if (containerStyleD2 != null && (containerPadding2 = containerStyleD2.getContainerPadding()) != null) {
                            left = containerPadding2.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a));
                    case 2:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = nVar.f59203g;
                        ContainerStyle containerStyleD3 = nVar.M.d();
                        if (containerStyleD3 != null && (containerPadding3 = containerStyleD3.getContainerPadding()) != null) {
                            left = containerPadding3.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = nVar.f59203g;
                        ContainerStyle containerStyleD4 = nVar.M.d();
                        if (containerStyleD4 != null && (containerPadding4 = containerStyleD4.getContainerPadding()) != null) {
                            left = containerPadding4.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    case 4:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar = nVar.M;
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = nVar.f59203g;
                        ContainerStyle containerStyleD5 = fVar.d();
                        CornerRadius containerCornerRadius = containerStyleD5 != null ? containerStyleD5.getContainerCornerRadius() : null;
                        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                        if (containerCornerRadius != null) {
                            float topLeft = containerCornerRadius.getTopLeft();
                            Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a;
                            mVar.h(com.google.android.play.core.appupdate.b.Q(topLeft, context));
                            mVar.j(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getTopRight(), context), 0);
                            mVar.d(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getBottomLeft(), context));
                            mVar.f(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getBottomRight(), context));
                        }
                        return mVar.a();
                    case 5:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar2 = nVar.M;
                        GridHeaderData gridHeaderDataH2 = fVar2.h();
                        if (gridHeaderDataH2 == null || (title2 = gridHeaderDataH2.getTitle()) == null) {
                            title2 = "";
                        }
                        GridHeaderData gridHeaderDataH3 = fVar2.h();
                        if (gridHeaderDataH3 == null || (subtitle = gridHeaderDataH3.getSubtitle()) == null) {
                            subtitle = "";
                        }
                        GridHeaderData gridHeaderDataH4 = fVar2.h();
                        if (gridHeaderDataH4 == null || (imageId = gridHeaderDataH4.getImageId()) == null) {
                            imageId = "";
                            str2 = imageId;
                        } else {
                            str2 = "";
                        }
                        String str3 = title2;
                        Padding padding2 = nVar.P;
                        GridHeaderData gridHeaderDataH5 = fVar2.h();
                        Integer titleSize = gridHeaderDataH5 != null ? gridHeaderDataH5.getTitleSize() : null;
                        GridHeaderData gridHeaderDataH6 = fVar2.h();
                        if (gridHeaderDataH6 != null && (leadingText = gridHeaderDataH6.getLeadingText()) != null) {
                            str2 = leadingText;
                        }
                        GridHeaderData gridHeaderDataH7 = fVar2.h();
                        Integer subtitleSize = (gridHeaderDataH7 == null || (headerStyling8 = gridHeaderDataH7.getHeaderStyling()) == null) ? null : headerStyling8.getSubtitleSize();
                        GridHeaderData gridHeaderDataH8 = fVar2.h();
                        String titleColor = (gridHeaderDataH8 == null || (headerStyling7 = gridHeaderDataH8.getHeaderStyling()) == null) ? null : headerStyling7.getTitleColor();
                        GridHeaderData gridHeaderDataH9 = fVar2.h();
                        String subtitleColor = (gridHeaderDataH9 == null || (headerStyling6 = gridHeaderDataH9.getHeaderStyling()) == null) ? null : headerStyling6.getSubtitleColor();
                        GridHeaderData gridHeaderDataH10 = fVar2.h();
                        LabelFont titleTypography = (gridHeaderDataH10 == null || (headerStyling5 = gridHeaderDataH10.getHeaderStyling()) == null) ? null : headerStyling5.getTitleTypography();
                        GridHeaderData gridHeaderDataH11 = fVar2.h();
                        LabelFont subtitleTypography = (gridHeaderDataH11 == null || (headerStyling4 = gridHeaderDataH11.getHeaderStyling()) == null) ? null : headerStyling4.getSubtitleTypography();
                        GridHeaderData gridHeaderDataH12 = fVar2.h();
                        Integer subtitleTopPadding = (gridHeaderDataH12 == null || (headerStyling3 = gridHeaderDataH12.getHeaderStyling()) == null) ? null : headerStyling3.getSubtitleTopPadding();
                        GridHeaderData gridHeaderDataH13 = fVar2.h();
                        if (gridHeaderDataH13 != null && (headerStyling2 = gridHeaderDataH13.getHeaderStyling()) != null) {
                            showSeparator = headerStyling2.getShowSeparator();
                        }
                        return new in.swiggy.android.tejas.feature.home.model.f(str3, subtitle, imageId, padding2, titleSize, str2, subtitleSize, titleColor, subtitleColor, titleTypography, subtitleTypography, subtitleTopPadding, showSeparator, null, false, null, 122880);
                    case 6:
                        return Boolean.valueOf(((in.swiggy.android.widget.commons.cardheader.b) nVar.c0.getF87262a()) != null);
                    case 7:
                        if (!nVar.C1) {
                            return "";
                        }
                        int iD = (((in.swiggy.android.commons.utils.contextservice.b) nVar.f59203g).b.d() - ((Number) nVar.A0.getF87262a()).intValue()) - ((Number) nVar.C0.getF87262a()).intValue();
                        in.swiggy.android.commons.utils.contextservice.c cVar7 = nVar.f59203g;
                        String strB = nVar.M.b();
                        return in.swiggy.android.commons.utils.contextservice.c.i(iD, -1, 192, cVar7, nVar.f59209m, strB == null ? "" : strB, false, false);
                    case 8:
                        return Boolean.valueOf(nVar.K);
                    case 9:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(nVar.p0);
                        g gVar = objFirstOrNull instanceof g ? (g) objFirstOrNull : null;
                        return new ObservableInt(gVar != null ? ((Number) gVar.X1.getF87262a()).intValue() : 0);
                    case 10:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar3 = nVar.M;
                        List listL = fVar3.l();
                        m mVar2 = nVar.T;
                        String strI = fVar3.i();
                        BusinessLine businessLine3 = nVar.f59209m;
                        String str4 = businessLine3 != BusinessLine.Instamart ? "-stacked-widgets" : "";
                        in.swiggy.android.analytics.interfaces.a aVar3 = nVar.f59202f;
                        in.swiggy.android.mvvm.services.k kVar3 = nVar.f59204h;
                        h hVar2 = nVar.f59207k;
                        AnalyticsData analyticsData2 = nVar.f59208l;
                        SharedPreferences sharedPreferences2 = nVar.f59206j;
                        in.swiggy.android.mndutils.h hVar3 = nVar.v;
                        if (hVar3 == null) {
                            Intrinsics.l("memoryStorage");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.i iVar = nVar.z;
                        if (iVar == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.j jVar = nVar.A;
                        if (jVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar, businessLine3, null, null, false, false, 1022);
                        boolean zJ = fVar3.j();
                        BusinessLine businessLine4 = nVar.f59209m;
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.i iVarM = fVar3.m();
                        String str5 = b0.f42385e;
                        return new r(listL, kVar3, mVar2, strI, str4, aVar3, sharedPreferences2, hVar2, analyticsData2, hVar3, iVar, aVarA, zJ, businessLine4, iVarM, (str5 == null || StringsKt.T(str5)) ? null : str5, new m(nVar, 0), businessLine3 == BusinessLine.Dineout ? nVar.f59203g : null, nVar.p);
                    default:
                        GridHeaderData gridHeaderDataH14 = nVar.M.h();
                        if (gridHeaderDataH14 == null || (action = gridHeaderDataH14.getAction()) == null) {
                            return null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVar4 = nVar.f59202f;
                        String str6 = nVar.f59201e;
                        ThemeType themeType4 = nVar.N;
                        in.swiggy.android.dls.theme.ThemeType themeType5 = nVar.p;
                        in.swiggy.android.dls.theme.ThemeType themeType6 = (nVar.f59209m == BusinessLine.Dineout && in.swiggy.android.foodcartcommons.services.c.F(themeType5)) ? themeType5 : null;
                        in.swiggy.android.mvvm.services.k kVar4 = nVar.f59204h;
                        in.swiggy.android.differentialapps.b bVar = nVar.D;
                        if (bVar != null) {
                            return new in.swiggy.android.widget.commons.cardheader.b(action, null, aVar4, str6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(12, nVar, action), bVar, kVar4, null, null, themeType4, themeType6, false, false, 104678);
                        }
                        Intrinsics.l("differentialAppExperienceProvider");
                        throw null;
                }
            }
        });
        final int i8 = 3;
        this.e1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.l
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Padding containerPadding;
                Padding containerPadding2;
                Padding containerPadding3;
                Padding containerPadding4;
                String title2;
                String subtitle;
                String imageId;
                String str2;
                HeaderStyling headerStyling2;
                HeaderStyling headerStyling3;
                HeaderStyling headerStyling4;
                HeaderStyling headerStyling5;
                HeaderStyling headerStyling6;
                HeaderStyling headerStyling7;
                HeaderStyling headerStyling8;
                String leadingText;
                CTA action;
                int i9 = i8;
                float left = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                boolean showSeparator = false;
                n nVar = this.b;
                switch (i9) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = nVar.f59203g;
                        ContainerStyle containerStyleD = nVar.M.d();
                        if (containerStyleD != null && (containerPadding = containerStyleD.getContainerPadding()) != null) {
                            left = containerPadding.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a));
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = nVar.f59203g;
                        ContainerStyle containerStyleD2 = nVar.M.d();
                        if (containerStyleD2 != null && (containerPadding2 = containerStyleD2.getContainerPadding()) != null) {
                            left = containerPadding2.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a));
                    case 2:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = nVar.f59203g;
                        ContainerStyle containerStyleD3 = nVar.M.d();
                        if (containerStyleD3 != null && (containerPadding3 = containerStyleD3.getContainerPadding()) != null) {
                            left = containerPadding3.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = nVar.f59203g;
                        ContainerStyle containerStyleD4 = nVar.M.d();
                        if (containerStyleD4 != null && (containerPadding4 = containerStyleD4.getContainerPadding()) != null) {
                            left = containerPadding4.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    case 4:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar = nVar.M;
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = nVar.f59203g;
                        ContainerStyle containerStyleD5 = fVar.d();
                        CornerRadius containerCornerRadius = containerStyleD5 != null ? containerStyleD5.getContainerCornerRadius() : null;
                        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                        if (containerCornerRadius != null) {
                            float topLeft = containerCornerRadius.getTopLeft();
                            Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a;
                            mVar.h(com.google.android.play.core.appupdate.b.Q(topLeft, context));
                            mVar.j(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getTopRight(), context), 0);
                            mVar.d(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getBottomLeft(), context));
                            mVar.f(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getBottomRight(), context));
                        }
                        return mVar.a();
                    case 5:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar2 = nVar.M;
                        GridHeaderData gridHeaderDataH2 = fVar2.h();
                        if (gridHeaderDataH2 == null || (title2 = gridHeaderDataH2.getTitle()) == null) {
                            title2 = "";
                        }
                        GridHeaderData gridHeaderDataH3 = fVar2.h();
                        if (gridHeaderDataH3 == null || (subtitle = gridHeaderDataH3.getSubtitle()) == null) {
                            subtitle = "";
                        }
                        GridHeaderData gridHeaderDataH4 = fVar2.h();
                        if (gridHeaderDataH4 == null || (imageId = gridHeaderDataH4.getImageId()) == null) {
                            imageId = "";
                            str2 = imageId;
                        } else {
                            str2 = "";
                        }
                        String str3 = title2;
                        Padding padding2 = nVar.P;
                        GridHeaderData gridHeaderDataH5 = fVar2.h();
                        Integer titleSize = gridHeaderDataH5 != null ? gridHeaderDataH5.getTitleSize() : null;
                        GridHeaderData gridHeaderDataH6 = fVar2.h();
                        if (gridHeaderDataH6 != null && (leadingText = gridHeaderDataH6.getLeadingText()) != null) {
                            str2 = leadingText;
                        }
                        GridHeaderData gridHeaderDataH7 = fVar2.h();
                        Integer subtitleSize = (gridHeaderDataH7 == null || (headerStyling8 = gridHeaderDataH7.getHeaderStyling()) == null) ? null : headerStyling8.getSubtitleSize();
                        GridHeaderData gridHeaderDataH8 = fVar2.h();
                        String titleColor = (gridHeaderDataH8 == null || (headerStyling7 = gridHeaderDataH8.getHeaderStyling()) == null) ? null : headerStyling7.getTitleColor();
                        GridHeaderData gridHeaderDataH9 = fVar2.h();
                        String subtitleColor = (gridHeaderDataH9 == null || (headerStyling6 = gridHeaderDataH9.getHeaderStyling()) == null) ? null : headerStyling6.getSubtitleColor();
                        GridHeaderData gridHeaderDataH10 = fVar2.h();
                        LabelFont titleTypography = (gridHeaderDataH10 == null || (headerStyling5 = gridHeaderDataH10.getHeaderStyling()) == null) ? null : headerStyling5.getTitleTypography();
                        GridHeaderData gridHeaderDataH11 = fVar2.h();
                        LabelFont subtitleTypography = (gridHeaderDataH11 == null || (headerStyling4 = gridHeaderDataH11.getHeaderStyling()) == null) ? null : headerStyling4.getSubtitleTypography();
                        GridHeaderData gridHeaderDataH12 = fVar2.h();
                        Integer subtitleTopPadding = (gridHeaderDataH12 == null || (headerStyling3 = gridHeaderDataH12.getHeaderStyling()) == null) ? null : headerStyling3.getSubtitleTopPadding();
                        GridHeaderData gridHeaderDataH13 = fVar2.h();
                        if (gridHeaderDataH13 != null && (headerStyling2 = gridHeaderDataH13.getHeaderStyling()) != null) {
                            showSeparator = headerStyling2.getShowSeparator();
                        }
                        return new in.swiggy.android.tejas.feature.home.model.f(str3, subtitle, imageId, padding2, titleSize, str2, subtitleSize, titleColor, subtitleColor, titleTypography, subtitleTypography, subtitleTopPadding, showSeparator, null, false, null, 122880);
                    case 6:
                        return Boolean.valueOf(((in.swiggy.android.widget.commons.cardheader.b) nVar.c0.getF87262a()) != null);
                    case 7:
                        if (!nVar.C1) {
                            return "";
                        }
                        int iD = (((in.swiggy.android.commons.utils.contextservice.b) nVar.f59203g).b.d() - ((Number) nVar.A0.getF87262a()).intValue()) - ((Number) nVar.C0.getF87262a()).intValue();
                        in.swiggy.android.commons.utils.contextservice.c cVar7 = nVar.f59203g;
                        String strB = nVar.M.b();
                        return in.swiggy.android.commons.utils.contextservice.c.i(iD, -1, 192, cVar7, nVar.f59209m, strB == null ? "" : strB, false, false);
                    case 8:
                        return Boolean.valueOf(nVar.K);
                    case 9:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(nVar.p0);
                        g gVar = objFirstOrNull instanceof g ? (g) objFirstOrNull : null;
                        return new ObservableInt(gVar != null ? ((Number) gVar.X1.getF87262a()).intValue() : 0);
                    case 10:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar3 = nVar.M;
                        List listL = fVar3.l();
                        m mVar2 = nVar.T;
                        String strI = fVar3.i();
                        BusinessLine businessLine3 = nVar.f59209m;
                        String str4 = businessLine3 != BusinessLine.Instamart ? "-stacked-widgets" : "";
                        in.swiggy.android.analytics.interfaces.a aVar3 = nVar.f59202f;
                        in.swiggy.android.mvvm.services.k kVar3 = nVar.f59204h;
                        h hVar2 = nVar.f59207k;
                        AnalyticsData analyticsData2 = nVar.f59208l;
                        SharedPreferences sharedPreferences2 = nVar.f59206j;
                        in.swiggy.android.mndutils.h hVar3 = nVar.v;
                        if (hVar3 == null) {
                            Intrinsics.l("memoryStorage");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.i iVar = nVar.z;
                        if (iVar == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.j jVar = nVar.A;
                        if (jVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar, businessLine3, null, null, false, false, 1022);
                        boolean zJ = fVar3.j();
                        BusinessLine businessLine4 = nVar.f59209m;
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.i iVarM = fVar3.m();
                        String str5 = b0.f42385e;
                        return new r(listL, kVar3, mVar2, strI, str4, aVar3, sharedPreferences2, hVar2, analyticsData2, hVar3, iVar, aVarA, zJ, businessLine4, iVarM, (str5 == null || StringsKt.T(str5)) ? null : str5, new m(nVar, 0), businessLine3 == BusinessLine.Dineout ? nVar.f59203g : null, nVar.p);
                    default:
                        GridHeaderData gridHeaderDataH14 = nVar.M.h();
                        if (gridHeaderDataH14 == null || (action = gridHeaderDataH14.getAction()) == null) {
                            return null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVar4 = nVar.f59202f;
                        String str6 = nVar.f59201e;
                        ThemeType themeType4 = nVar.N;
                        in.swiggy.android.dls.theme.ThemeType themeType5 = nVar.p;
                        in.swiggy.android.dls.theme.ThemeType themeType6 = (nVar.f59209m == BusinessLine.Dineout && in.swiggy.android.foodcartcommons.services.c.F(themeType5)) ? themeType5 : null;
                        in.swiggy.android.mvvm.services.k kVar4 = nVar.f59204h;
                        in.swiggy.android.differentialapps.b bVar = nVar.D;
                        if (bVar != null) {
                            return new in.swiggy.android.widget.commons.cardheader.b(action, null, aVar4, str6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(12, nVar, action), bVar, kVar4, null, null, themeType4, themeType6, false, false, 104678);
                        }
                        Intrinsics.l("differentialAppExperienceProvider");
                        throw null;
                }
            }
        });
        final int i9 = 4;
        this.g1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.l
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Padding containerPadding;
                Padding containerPadding2;
                Padding containerPadding3;
                Padding containerPadding4;
                String title2;
                String subtitle;
                String imageId;
                String str2;
                HeaderStyling headerStyling2;
                HeaderStyling headerStyling3;
                HeaderStyling headerStyling4;
                HeaderStyling headerStyling5;
                HeaderStyling headerStyling6;
                HeaderStyling headerStyling7;
                HeaderStyling headerStyling8;
                String leadingText;
                CTA action;
                int i10 = i9;
                float left = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                boolean showSeparator = false;
                n nVar = this.b;
                switch (i10) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = nVar.f59203g;
                        ContainerStyle containerStyleD = nVar.M.d();
                        if (containerStyleD != null && (containerPadding = containerStyleD.getContainerPadding()) != null) {
                            left = containerPadding.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a));
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = nVar.f59203g;
                        ContainerStyle containerStyleD2 = nVar.M.d();
                        if (containerStyleD2 != null && (containerPadding2 = containerStyleD2.getContainerPadding()) != null) {
                            left = containerPadding2.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a));
                    case 2:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = nVar.f59203g;
                        ContainerStyle containerStyleD3 = nVar.M.d();
                        if (containerStyleD3 != null && (containerPadding3 = containerStyleD3.getContainerPadding()) != null) {
                            left = containerPadding3.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = nVar.f59203g;
                        ContainerStyle containerStyleD4 = nVar.M.d();
                        if (containerStyleD4 != null && (containerPadding4 = containerStyleD4.getContainerPadding()) != null) {
                            left = containerPadding4.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    case 4:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar = nVar.M;
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = nVar.f59203g;
                        ContainerStyle containerStyleD5 = fVar.d();
                        CornerRadius containerCornerRadius = containerStyleD5 != null ? containerStyleD5.getContainerCornerRadius() : null;
                        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                        if (containerCornerRadius != null) {
                            float topLeft = containerCornerRadius.getTopLeft();
                            Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a;
                            mVar.h(com.google.android.play.core.appupdate.b.Q(topLeft, context));
                            mVar.j(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getTopRight(), context), 0);
                            mVar.d(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getBottomLeft(), context));
                            mVar.f(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getBottomRight(), context));
                        }
                        return mVar.a();
                    case 5:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar2 = nVar.M;
                        GridHeaderData gridHeaderDataH2 = fVar2.h();
                        if (gridHeaderDataH2 == null || (title2 = gridHeaderDataH2.getTitle()) == null) {
                            title2 = "";
                        }
                        GridHeaderData gridHeaderDataH3 = fVar2.h();
                        if (gridHeaderDataH3 == null || (subtitle = gridHeaderDataH3.getSubtitle()) == null) {
                            subtitle = "";
                        }
                        GridHeaderData gridHeaderDataH4 = fVar2.h();
                        if (gridHeaderDataH4 == null || (imageId = gridHeaderDataH4.getImageId()) == null) {
                            imageId = "";
                            str2 = imageId;
                        } else {
                            str2 = "";
                        }
                        String str3 = title2;
                        Padding padding2 = nVar.P;
                        GridHeaderData gridHeaderDataH5 = fVar2.h();
                        Integer titleSize = gridHeaderDataH5 != null ? gridHeaderDataH5.getTitleSize() : null;
                        GridHeaderData gridHeaderDataH6 = fVar2.h();
                        if (gridHeaderDataH6 != null && (leadingText = gridHeaderDataH6.getLeadingText()) != null) {
                            str2 = leadingText;
                        }
                        GridHeaderData gridHeaderDataH7 = fVar2.h();
                        Integer subtitleSize = (gridHeaderDataH7 == null || (headerStyling8 = gridHeaderDataH7.getHeaderStyling()) == null) ? null : headerStyling8.getSubtitleSize();
                        GridHeaderData gridHeaderDataH8 = fVar2.h();
                        String titleColor = (gridHeaderDataH8 == null || (headerStyling7 = gridHeaderDataH8.getHeaderStyling()) == null) ? null : headerStyling7.getTitleColor();
                        GridHeaderData gridHeaderDataH9 = fVar2.h();
                        String subtitleColor = (gridHeaderDataH9 == null || (headerStyling6 = gridHeaderDataH9.getHeaderStyling()) == null) ? null : headerStyling6.getSubtitleColor();
                        GridHeaderData gridHeaderDataH10 = fVar2.h();
                        LabelFont titleTypography = (gridHeaderDataH10 == null || (headerStyling5 = gridHeaderDataH10.getHeaderStyling()) == null) ? null : headerStyling5.getTitleTypography();
                        GridHeaderData gridHeaderDataH11 = fVar2.h();
                        LabelFont subtitleTypography = (gridHeaderDataH11 == null || (headerStyling4 = gridHeaderDataH11.getHeaderStyling()) == null) ? null : headerStyling4.getSubtitleTypography();
                        GridHeaderData gridHeaderDataH12 = fVar2.h();
                        Integer subtitleTopPadding = (gridHeaderDataH12 == null || (headerStyling3 = gridHeaderDataH12.getHeaderStyling()) == null) ? null : headerStyling3.getSubtitleTopPadding();
                        GridHeaderData gridHeaderDataH13 = fVar2.h();
                        if (gridHeaderDataH13 != null && (headerStyling2 = gridHeaderDataH13.getHeaderStyling()) != null) {
                            showSeparator = headerStyling2.getShowSeparator();
                        }
                        return new in.swiggy.android.tejas.feature.home.model.f(str3, subtitle, imageId, padding2, titleSize, str2, subtitleSize, titleColor, subtitleColor, titleTypography, subtitleTypography, subtitleTopPadding, showSeparator, null, false, null, 122880);
                    case 6:
                        return Boolean.valueOf(((in.swiggy.android.widget.commons.cardheader.b) nVar.c0.getF87262a()) != null);
                    case 7:
                        if (!nVar.C1) {
                            return "";
                        }
                        int iD = (((in.swiggy.android.commons.utils.contextservice.b) nVar.f59203g).b.d() - ((Number) nVar.A0.getF87262a()).intValue()) - ((Number) nVar.C0.getF87262a()).intValue();
                        in.swiggy.android.commons.utils.contextservice.c cVar7 = nVar.f59203g;
                        String strB = nVar.M.b();
                        return in.swiggy.android.commons.utils.contextservice.c.i(iD, -1, 192, cVar7, nVar.f59209m, strB == null ? "" : strB, false, false);
                    case 8:
                        return Boolean.valueOf(nVar.K);
                    case 9:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(nVar.p0);
                        g gVar = objFirstOrNull instanceof g ? (g) objFirstOrNull : null;
                        return new ObservableInt(gVar != null ? ((Number) gVar.X1.getF87262a()).intValue() : 0);
                    case 10:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar3 = nVar.M;
                        List listL = fVar3.l();
                        m mVar2 = nVar.T;
                        String strI = fVar3.i();
                        BusinessLine businessLine3 = nVar.f59209m;
                        String str4 = businessLine3 != BusinessLine.Instamart ? "-stacked-widgets" : "";
                        in.swiggy.android.analytics.interfaces.a aVar3 = nVar.f59202f;
                        in.swiggy.android.mvvm.services.k kVar3 = nVar.f59204h;
                        h hVar2 = nVar.f59207k;
                        AnalyticsData analyticsData2 = nVar.f59208l;
                        SharedPreferences sharedPreferences2 = nVar.f59206j;
                        in.swiggy.android.mndutils.h hVar3 = nVar.v;
                        if (hVar3 == null) {
                            Intrinsics.l("memoryStorage");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.i iVar = nVar.z;
                        if (iVar == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.j jVar = nVar.A;
                        if (jVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar, businessLine3, null, null, false, false, 1022);
                        boolean zJ = fVar3.j();
                        BusinessLine businessLine4 = nVar.f59209m;
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.i iVarM = fVar3.m();
                        String str5 = b0.f42385e;
                        return new r(listL, kVar3, mVar2, strI, str4, aVar3, sharedPreferences2, hVar2, analyticsData2, hVar3, iVar, aVarA, zJ, businessLine4, iVarM, (str5 == null || StringsKt.T(str5)) ? null : str5, new m(nVar, 0), businessLine3 == BusinessLine.Dineout ? nVar.f59203g : null, nVar.p);
                    default:
                        GridHeaderData gridHeaderDataH14 = nVar.M.h();
                        if (gridHeaderDataH14 == null || (action = gridHeaderDataH14.getAction()) == null) {
                            return null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVar4 = nVar.f59202f;
                        String str6 = nVar.f59201e;
                        ThemeType themeType4 = nVar.N;
                        in.swiggy.android.dls.theme.ThemeType themeType5 = nVar.p;
                        in.swiggy.android.dls.theme.ThemeType themeType6 = (nVar.f59209m == BusinessLine.Dineout && in.swiggy.android.foodcartcommons.services.c.F(themeType5)) ? themeType5 : null;
                        in.swiggy.android.mvvm.services.k kVar4 = nVar.f59204h;
                        in.swiggy.android.differentialapps.b bVar = nVar.D;
                        if (bVar != null) {
                            return new in.swiggy.android.widget.commons.cardheader.b(action, null, aVar4, str6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(12, nVar, action), bVar, kVar4, null, null, themeType4, themeType6, false, false, 104678);
                        }
                        Intrinsics.l("differentialAppExperienceProvider");
                        throw null;
                }
            }
        });
        this.p1 = new ObservableInt(0);
        final int i10 = 6;
        this.x1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.l
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Padding containerPadding;
                Padding containerPadding2;
                Padding containerPadding3;
                Padding containerPadding4;
                String title2;
                String subtitle;
                String imageId;
                String str2;
                HeaderStyling headerStyling2;
                HeaderStyling headerStyling3;
                HeaderStyling headerStyling4;
                HeaderStyling headerStyling5;
                HeaderStyling headerStyling6;
                HeaderStyling headerStyling7;
                HeaderStyling headerStyling8;
                String leadingText;
                CTA action;
                int i11 = i10;
                float left = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                boolean showSeparator = false;
                n nVar = this.b;
                switch (i11) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = nVar.f59203g;
                        ContainerStyle containerStyleD = nVar.M.d();
                        if (containerStyleD != null && (containerPadding = containerStyleD.getContainerPadding()) != null) {
                            left = containerPadding.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a));
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = nVar.f59203g;
                        ContainerStyle containerStyleD2 = nVar.M.d();
                        if (containerStyleD2 != null && (containerPadding2 = containerStyleD2.getContainerPadding()) != null) {
                            left = containerPadding2.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a));
                    case 2:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = nVar.f59203g;
                        ContainerStyle containerStyleD3 = nVar.M.d();
                        if (containerStyleD3 != null && (containerPadding3 = containerStyleD3.getContainerPadding()) != null) {
                            left = containerPadding3.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = nVar.f59203g;
                        ContainerStyle containerStyleD4 = nVar.M.d();
                        if (containerStyleD4 != null && (containerPadding4 = containerStyleD4.getContainerPadding()) != null) {
                            left = containerPadding4.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    case 4:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar = nVar.M;
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = nVar.f59203g;
                        ContainerStyle containerStyleD5 = fVar.d();
                        CornerRadius containerCornerRadius = containerStyleD5 != null ? containerStyleD5.getContainerCornerRadius() : null;
                        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                        if (containerCornerRadius != null) {
                            float topLeft = containerCornerRadius.getTopLeft();
                            Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a;
                            mVar.h(com.google.android.play.core.appupdate.b.Q(topLeft, context));
                            mVar.j(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getTopRight(), context), 0);
                            mVar.d(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getBottomLeft(), context));
                            mVar.f(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getBottomRight(), context));
                        }
                        return mVar.a();
                    case 5:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar2 = nVar.M;
                        GridHeaderData gridHeaderDataH2 = fVar2.h();
                        if (gridHeaderDataH2 == null || (title2 = gridHeaderDataH2.getTitle()) == null) {
                            title2 = "";
                        }
                        GridHeaderData gridHeaderDataH3 = fVar2.h();
                        if (gridHeaderDataH3 == null || (subtitle = gridHeaderDataH3.getSubtitle()) == null) {
                            subtitle = "";
                        }
                        GridHeaderData gridHeaderDataH4 = fVar2.h();
                        if (gridHeaderDataH4 == null || (imageId = gridHeaderDataH4.getImageId()) == null) {
                            imageId = "";
                            str2 = imageId;
                        } else {
                            str2 = "";
                        }
                        String str3 = title2;
                        Padding padding2 = nVar.P;
                        GridHeaderData gridHeaderDataH5 = fVar2.h();
                        Integer titleSize = gridHeaderDataH5 != null ? gridHeaderDataH5.getTitleSize() : null;
                        GridHeaderData gridHeaderDataH6 = fVar2.h();
                        if (gridHeaderDataH6 != null && (leadingText = gridHeaderDataH6.getLeadingText()) != null) {
                            str2 = leadingText;
                        }
                        GridHeaderData gridHeaderDataH7 = fVar2.h();
                        Integer subtitleSize = (gridHeaderDataH7 == null || (headerStyling8 = gridHeaderDataH7.getHeaderStyling()) == null) ? null : headerStyling8.getSubtitleSize();
                        GridHeaderData gridHeaderDataH8 = fVar2.h();
                        String titleColor = (gridHeaderDataH8 == null || (headerStyling7 = gridHeaderDataH8.getHeaderStyling()) == null) ? null : headerStyling7.getTitleColor();
                        GridHeaderData gridHeaderDataH9 = fVar2.h();
                        String subtitleColor = (gridHeaderDataH9 == null || (headerStyling6 = gridHeaderDataH9.getHeaderStyling()) == null) ? null : headerStyling6.getSubtitleColor();
                        GridHeaderData gridHeaderDataH10 = fVar2.h();
                        LabelFont titleTypography = (gridHeaderDataH10 == null || (headerStyling5 = gridHeaderDataH10.getHeaderStyling()) == null) ? null : headerStyling5.getTitleTypography();
                        GridHeaderData gridHeaderDataH11 = fVar2.h();
                        LabelFont subtitleTypography = (gridHeaderDataH11 == null || (headerStyling4 = gridHeaderDataH11.getHeaderStyling()) == null) ? null : headerStyling4.getSubtitleTypography();
                        GridHeaderData gridHeaderDataH12 = fVar2.h();
                        Integer subtitleTopPadding = (gridHeaderDataH12 == null || (headerStyling3 = gridHeaderDataH12.getHeaderStyling()) == null) ? null : headerStyling3.getSubtitleTopPadding();
                        GridHeaderData gridHeaderDataH13 = fVar2.h();
                        if (gridHeaderDataH13 != null && (headerStyling2 = gridHeaderDataH13.getHeaderStyling()) != null) {
                            showSeparator = headerStyling2.getShowSeparator();
                        }
                        return new in.swiggy.android.tejas.feature.home.model.f(str3, subtitle, imageId, padding2, titleSize, str2, subtitleSize, titleColor, subtitleColor, titleTypography, subtitleTypography, subtitleTopPadding, showSeparator, null, false, null, 122880);
                    case 6:
                        return Boolean.valueOf(((in.swiggy.android.widget.commons.cardheader.b) nVar.c0.getF87262a()) != null);
                    case 7:
                        if (!nVar.C1) {
                            return "";
                        }
                        int iD = (((in.swiggy.android.commons.utils.contextservice.b) nVar.f59203g).b.d() - ((Number) nVar.A0.getF87262a()).intValue()) - ((Number) nVar.C0.getF87262a()).intValue();
                        in.swiggy.android.commons.utils.contextservice.c cVar7 = nVar.f59203g;
                        String strB = nVar.M.b();
                        return in.swiggy.android.commons.utils.contextservice.c.i(iD, -1, 192, cVar7, nVar.f59209m, strB == null ? "" : strB, false, false);
                    case 8:
                        return Boolean.valueOf(nVar.K);
                    case 9:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(nVar.p0);
                        g gVar = objFirstOrNull instanceof g ? (g) objFirstOrNull : null;
                        return new ObservableInt(gVar != null ? ((Number) gVar.X1.getF87262a()).intValue() : 0);
                    case 10:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar3 = nVar.M;
                        List listL = fVar3.l();
                        m mVar2 = nVar.T;
                        String strI = fVar3.i();
                        BusinessLine businessLine3 = nVar.f59209m;
                        String str4 = businessLine3 != BusinessLine.Instamart ? "-stacked-widgets" : "";
                        in.swiggy.android.analytics.interfaces.a aVar3 = nVar.f59202f;
                        in.swiggy.android.mvvm.services.k kVar3 = nVar.f59204h;
                        h hVar2 = nVar.f59207k;
                        AnalyticsData analyticsData2 = nVar.f59208l;
                        SharedPreferences sharedPreferences2 = nVar.f59206j;
                        in.swiggy.android.mndutils.h hVar3 = nVar.v;
                        if (hVar3 == null) {
                            Intrinsics.l("memoryStorage");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.i iVar = nVar.z;
                        if (iVar == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.j jVar = nVar.A;
                        if (jVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar, businessLine3, null, null, false, false, 1022);
                        boolean zJ = fVar3.j();
                        BusinessLine businessLine4 = nVar.f59209m;
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.i iVarM = fVar3.m();
                        String str5 = b0.f42385e;
                        return new r(listL, kVar3, mVar2, strI, str4, aVar3, sharedPreferences2, hVar2, analyticsData2, hVar3, iVar, aVarA, zJ, businessLine4, iVarM, (str5 == null || StringsKt.T(str5)) ? null : str5, new m(nVar, 0), businessLine3 == BusinessLine.Dineout ? nVar.f59203g : null, nVar.p);
                    default:
                        GridHeaderData gridHeaderDataH14 = nVar.M.h();
                        if (gridHeaderDataH14 == null || (action = gridHeaderDataH14.getAction()) == null) {
                            return null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVar4 = nVar.f59202f;
                        String str6 = nVar.f59201e;
                        ThemeType themeType4 = nVar.N;
                        in.swiggy.android.dls.theme.ThemeType themeType5 = nVar.p;
                        in.swiggy.android.dls.theme.ThemeType themeType6 = (nVar.f59209m == BusinessLine.Dineout && in.swiggy.android.foodcartcommons.services.c.F(themeType5)) ? themeType5 : null;
                        in.swiggy.android.mvvm.services.k kVar4 = nVar.f59204h;
                        in.swiggy.android.differentialapps.b bVar = nVar.D;
                        if (bVar != null) {
                            return new in.swiggy.android.widget.commons.cardheader.b(action, null, aVar4, str6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(12, nVar, action), bVar, kVar4, null, null, themeType4, themeType6, false, false, 104678);
                        }
                        Intrinsics.l("differentialAppExperienceProvider");
                        throw null;
                }
            }
        });
        GridHeaderData gridHeaderDataH2 = fVarA.h();
        this.y1 = (gridHeaderDataH2 == null || (title = gridHeaderDataH2.getTitle()) == null || title.length() == 0) ? false : true;
        WidgetTheme widgetThemeO2 = fVarA.o();
        String backgroundColor = (widgetThemeO2 == null || (defaultMode = widgetThemeO2.getDefaultMode()) == null) ? null : defaultMode.getBackgroundColor();
        if (businessLine == businessLine2 && in.swiggy.android.foodcartcommons.services.c.F(themeType)) {
            int i11 = in.swiggy.android.dls.f.canvasSecondary;
            int i12 = in.swiggy.android.dlsutils.g.b[themeType.ordinal()];
            iA = kVar.t(i11, i12 != 1 ? i12 != 2 ? i12 != 3 ? q.Theme_Swiggy_Storefront_Light : q.Theme_Swiggy_Dineout_Dark : q.Theme_Swiggy_Dineout_Light : q.Theme_Swiggy_Storefront_Dark);
        } else {
            iA = kVar.a(in.swiggy.android.commonsui.ui.f.pale_grey_two);
        }
        this.A1 = V3(iA, backgroundColor);
        String strB = fVarA.b();
        boolean z = strB == null || StringsKt.T(strB);
        this.C1 = !z;
        final int i13 = 7;
        this.T1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.l
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Padding containerPadding;
                Padding containerPadding2;
                Padding containerPadding3;
                Padding containerPadding4;
                String title2;
                String subtitle;
                String imageId;
                String str2;
                HeaderStyling headerStyling2;
                HeaderStyling headerStyling3;
                HeaderStyling headerStyling4;
                HeaderStyling headerStyling5;
                HeaderStyling headerStyling6;
                HeaderStyling headerStyling7;
                HeaderStyling headerStyling8;
                String leadingText;
                CTA action;
                int i14 = i13;
                float left = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                boolean showSeparator = false;
                n nVar = this.b;
                switch (i14) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = nVar.f59203g;
                        ContainerStyle containerStyleD = nVar.M.d();
                        if (containerStyleD != null && (containerPadding = containerStyleD.getContainerPadding()) != null) {
                            left = containerPadding.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a));
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = nVar.f59203g;
                        ContainerStyle containerStyleD2 = nVar.M.d();
                        if (containerStyleD2 != null && (containerPadding2 = containerStyleD2.getContainerPadding()) != null) {
                            left = containerPadding2.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a));
                    case 2:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = nVar.f59203g;
                        ContainerStyle containerStyleD3 = nVar.M.d();
                        if (containerStyleD3 != null && (containerPadding3 = containerStyleD3.getContainerPadding()) != null) {
                            left = containerPadding3.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = nVar.f59203g;
                        ContainerStyle containerStyleD4 = nVar.M.d();
                        if (containerStyleD4 != null && (containerPadding4 = containerStyleD4.getContainerPadding()) != null) {
                            left = containerPadding4.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    case 4:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar = nVar.M;
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = nVar.f59203g;
                        ContainerStyle containerStyleD5 = fVar.d();
                        CornerRadius containerCornerRadius = containerStyleD5 != null ? containerStyleD5.getContainerCornerRadius() : null;
                        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                        if (containerCornerRadius != null) {
                            float topLeft = containerCornerRadius.getTopLeft();
                            Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a;
                            mVar.h(com.google.android.play.core.appupdate.b.Q(topLeft, context));
                            mVar.j(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getTopRight(), context), 0);
                            mVar.d(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getBottomLeft(), context));
                            mVar.f(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getBottomRight(), context));
                        }
                        return mVar.a();
                    case 5:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar2 = nVar.M;
                        GridHeaderData gridHeaderDataH3 = fVar2.h();
                        if (gridHeaderDataH3 == null || (title2 = gridHeaderDataH3.getTitle()) == null) {
                            title2 = "";
                        }
                        GridHeaderData gridHeaderDataH4 = fVar2.h();
                        if (gridHeaderDataH4 == null || (subtitle = gridHeaderDataH4.getSubtitle()) == null) {
                            subtitle = "";
                        }
                        GridHeaderData gridHeaderDataH5 = fVar2.h();
                        if (gridHeaderDataH5 == null || (imageId = gridHeaderDataH5.getImageId()) == null) {
                            imageId = "";
                            str2 = imageId;
                        } else {
                            str2 = "";
                        }
                        String str3 = title2;
                        Padding padding2 = nVar.P;
                        GridHeaderData gridHeaderDataH6 = fVar2.h();
                        Integer titleSize = gridHeaderDataH6 != null ? gridHeaderDataH6.getTitleSize() : null;
                        GridHeaderData gridHeaderDataH7 = fVar2.h();
                        if (gridHeaderDataH7 != null && (leadingText = gridHeaderDataH7.getLeadingText()) != null) {
                            str2 = leadingText;
                        }
                        GridHeaderData gridHeaderDataH8 = fVar2.h();
                        Integer subtitleSize = (gridHeaderDataH8 == null || (headerStyling8 = gridHeaderDataH8.getHeaderStyling()) == null) ? null : headerStyling8.getSubtitleSize();
                        GridHeaderData gridHeaderDataH9 = fVar2.h();
                        String titleColor = (gridHeaderDataH9 == null || (headerStyling7 = gridHeaderDataH9.getHeaderStyling()) == null) ? null : headerStyling7.getTitleColor();
                        GridHeaderData gridHeaderDataH10 = fVar2.h();
                        String subtitleColor = (gridHeaderDataH10 == null || (headerStyling6 = gridHeaderDataH10.getHeaderStyling()) == null) ? null : headerStyling6.getSubtitleColor();
                        GridHeaderData gridHeaderDataH11 = fVar2.h();
                        LabelFont titleTypography = (gridHeaderDataH11 == null || (headerStyling5 = gridHeaderDataH11.getHeaderStyling()) == null) ? null : headerStyling5.getTitleTypography();
                        GridHeaderData gridHeaderDataH12 = fVar2.h();
                        LabelFont subtitleTypography = (gridHeaderDataH12 == null || (headerStyling4 = gridHeaderDataH12.getHeaderStyling()) == null) ? null : headerStyling4.getSubtitleTypography();
                        GridHeaderData gridHeaderDataH13 = fVar2.h();
                        Integer subtitleTopPadding = (gridHeaderDataH13 == null || (headerStyling3 = gridHeaderDataH13.getHeaderStyling()) == null) ? null : headerStyling3.getSubtitleTopPadding();
                        GridHeaderData gridHeaderDataH14 = fVar2.h();
                        if (gridHeaderDataH14 != null && (headerStyling2 = gridHeaderDataH14.getHeaderStyling()) != null) {
                            showSeparator = headerStyling2.getShowSeparator();
                        }
                        return new in.swiggy.android.tejas.feature.home.model.f(str3, subtitle, imageId, padding2, titleSize, str2, subtitleSize, titleColor, subtitleColor, titleTypography, subtitleTypography, subtitleTopPadding, showSeparator, null, false, null, 122880);
                    case 6:
                        return Boolean.valueOf(((in.swiggy.android.widget.commons.cardheader.b) nVar.c0.getF87262a()) != null);
                    case 7:
                        if (!nVar.C1) {
                            return "";
                        }
                        int iD = (((in.swiggy.android.commons.utils.contextservice.b) nVar.f59203g).b.d() - ((Number) nVar.A0.getF87262a()).intValue()) - ((Number) nVar.C0.getF87262a()).intValue();
                        in.swiggy.android.commons.utils.contextservice.c cVar7 = nVar.f59203g;
                        String strB2 = nVar.M.b();
                        return in.swiggy.android.commons.utils.contextservice.c.i(iD, -1, 192, cVar7, nVar.f59209m, strB2 == null ? "" : strB2, false, false);
                    case 8:
                        return Boolean.valueOf(nVar.K);
                    case 9:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(nVar.p0);
                        g gVar = objFirstOrNull instanceof g ? (g) objFirstOrNull : null;
                        return new ObservableInt(gVar != null ? ((Number) gVar.X1.getF87262a()).intValue() : 0);
                    case 10:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar3 = nVar.M;
                        List listL = fVar3.l();
                        m mVar2 = nVar.T;
                        String strI = fVar3.i();
                        BusinessLine businessLine3 = nVar.f59209m;
                        String str4 = businessLine3 != BusinessLine.Instamart ? "-stacked-widgets" : "";
                        in.swiggy.android.analytics.interfaces.a aVar3 = nVar.f59202f;
                        in.swiggy.android.mvvm.services.k kVar3 = nVar.f59204h;
                        h hVar2 = nVar.f59207k;
                        AnalyticsData analyticsData2 = nVar.f59208l;
                        SharedPreferences sharedPreferences2 = nVar.f59206j;
                        in.swiggy.android.mndutils.h hVar3 = nVar.v;
                        if (hVar3 == null) {
                            Intrinsics.l("memoryStorage");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.i iVar = nVar.z;
                        if (iVar == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.j jVar = nVar.A;
                        if (jVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar, businessLine3, null, null, false, false, 1022);
                        boolean zJ = fVar3.j();
                        BusinessLine businessLine4 = nVar.f59209m;
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.i iVarM = fVar3.m();
                        String str5 = b0.f42385e;
                        return new r(listL, kVar3, mVar2, strI, str4, aVar3, sharedPreferences2, hVar2, analyticsData2, hVar3, iVar, aVarA, zJ, businessLine4, iVarM, (str5 == null || StringsKt.T(str5)) ? null : str5, new m(nVar, 0), businessLine3 == BusinessLine.Dineout ? nVar.f59203g : null, nVar.p);
                    default:
                        GridHeaderData gridHeaderDataH15 = nVar.M.h();
                        if (gridHeaderDataH15 == null || (action = gridHeaderDataH15.getAction()) == null) {
                            return null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVar4 = nVar.f59202f;
                        String str6 = nVar.f59201e;
                        ThemeType themeType4 = nVar.N;
                        in.swiggy.android.dls.theme.ThemeType themeType5 = nVar.p;
                        in.swiggy.android.dls.theme.ThemeType themeType6 = (nVar.f59209m == BusinessLine.Dineout && in.swiggy.android.foodcartcommons.services.c.F(themeType5)) ? themeType5 : null;
                        in.swiggy.android.mvvm.services.k kVar4 = nVar.f59204h;
                        in.swiggy.android.differentialapps.b bVar = nVar.D;
                        if (bVar != null) {
                            return new in.swiggy.android.widget.commons.cardheader.b(action, null, aVar4, str6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(12, nVar, action), bVar, kVar4, null, null, themeType4, themeType6, false, false, 104678);
                        }
                        Intrinsics.l("differentialAppExperienceProvider");
                        throw null;
                }
            }
        });
        final int i14 = 8;
        this.U1 = new ObservableInt(!z ? 4 : 8);
        RequestContextMetadata contextMetadata = eVar.getContextMetadata();
        this.V1 = new in.swiggy.android.mxn.grid.basevm.f(eVar2, cVar, kVar, aVar, str, pVar, aVar2, null, businessLine, new in.swiggy.android.mxn.feature.reels.analytics.a(3), null, contextMetadata != null ? contextMetadata.getMetaData() : null, analyticsData != null ? analyticsData.getExtraData() : null, function0, null, map, new ThemeInfo(null, themeType3, 1, null), null, null, new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.l
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Padding containerPadding;
                Padding containerPadding2;
                Padding containerPadding3;
                Padding containerPadding4;
                String title2;
                String subtitle;
                String imageId;
                String str2;
                HeaderStyling headerStyling2;
                HeaderStyling headerStyling3;
                HeaderStyling headerStyling4;
                HeaderStyling headerStyling5;
                HeaderStyling headerStyling6;
                HeaderStyling headerStyling7;
                HeaderStyling headerStyling8;
                String leadingText;
                CTA action;
                int i15 = i14;
                float left = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                boolean showSeparator = false;
                n nVar = this.b;
                switch (i15) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = nVar.f59203g;
                        ContainerStyle containerStyleD = nVar.M.d();
                        if (containerStyleD != null && (containerPadding = containerStyleD.getContainerPadding()) != null) {
                            left = containerPadding.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a));
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = nVar.f59203g;
                        ContainerStyle containerStyleD2 = nVar.M.d();
                        if (containerStyleD2 != null && (containerPadding2 = containerStyleD2.getContainerPadding()) != null) {
                            left = containerPadding2.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a));
                    case 2:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = nVar.f59203g;
                        ContainerStyle containerStyleD3 = nVar.M.d();
                        if (containerStyleD3 != null && (containerPadding3 = containerStyleD3.getContainerPadding()) != null) {
                            left = containerPadding3.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = nVar.f59203g;
                        ContainerStyle containerStyleD4 = nVar.M.d();
                        if (containerStyleD4 != null && (containerPadding4 = containerStyleD4.getContainerPadding()) != null) {
                            left = containerPadding4.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    case 4:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar = nVar.M;
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = nVar.f59203g;
                        ContainerStyle containerStyleD5 = fVar.d();
                        CornerRadius containerCornerRadius = containerStyleD5 != null ? containerStyleD5.getContainerCornerRadius() : null;
                        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                        if (containerCornerRadius != null) {
                            float topLeft = containerCornerRadius.getTopLeft();
                            Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a;
                            mVar.h(com.google.android.play.core.appupdate.b.Q(topLeft, context));
                            mVar.j(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getTopRight(), context), 0);
                            mVar.d(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getBottomLeft(), context));
                            mVar.f(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getBottomRight(), context));
                        }
                        return mVar.a();
                    case 5:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar2 = nVar.M;
                        GridHeaderData gridHeaderDataH3 = fVar2.h();
                        if (gridHeaderDataH3 == null || (title2 = gridHeaderDataH3.getTitle()) == null) {
                            title2 = "";
                        }
                        GridHeaderData gridHeaderDataH4 = fVar2.h();
                        if (gridHeaderDataH4 == null || (subtitle = gridHeaderDataH4.getSubtitle()) == null) {
                            subtitle = "";
                        }
                        GridHeaderData gridHeaderDataH5 = fVar2.h();
                        if (gridHeaderDataH5 == null || (imageId = gridHeaderDataH5.getImageId()) == null) {
                            imageId = "";
                            str2 = imageId;
                        } else {
                            str2 = "";
                        }
                        String str3 = title2;
                        Padding padding2 = nVar.P;
                        GridHeaderData gridHeaderDataH6 = fVar2.h();
                        Integer titleSize = gridHeaderDataH6 != null ? gridHeaderDataH6.getTitleSize() : null;
                        GridHeaderData gridHeaderDataH7 = fVar2.h();
                        if (gridHeaderDataH7 != null && (leadingText = gridHeaderDataH7.getLeadingText()) != null) {
                            str2 = leadingText;
                        }
                        GridHeaderData gridHeaderDataH8 = fVar2.h();
                        Integer subtitleSize = (gridHeaderDataH8 == null || (headerStyling8 = gridHeaderDataH8.getHeaderStyling()) == null) ? null : headerStyling8.getSubtitleSize();
                        GridHeaderData gridHeaderDataH9 = fVar2.h();
                        String titleColor = (gridHeaderDataH9 == null || (headerStyling7 = gridHeaderDataH9.getHeaderStyling()) == null) ? null : headerStyling7.getTitleColor();
                        GridHeaderData gridHeaderDataH10 = fVar2.h();
                        String subtitleColor = (gridHeaderDataH10 == null || (headerStyling6 = gridHeaderDataH10.getHeaderStyling()) == null) ? null : headerStyling6.getSubtitleColor();
                        GridHeaderData gridHeaderDataH11 = fVar2.h();
                        LabelFont titleTypography = (gridHeaderDataH11 == null || (headerStyling5 = gridHeaderDataH11.getHeaderStyling()) == null) ? null : headerStyling5.getTitleTypography();
                        GridHeaderData gridHeaderDataH12 = fVar2.h();
                        LabelFont subtitleTypography = (gridHeaderDataH12 == null || (headerStyling4 = gridHeaderDataH12.getHeaderStyling()) == null) ? null : headerStyling4.getSubtitleTypography();
                        GridHeaderData gridHeaderDataH13 = fVar2.h();
                        Integer subtitleTopPadding = (gridHeaderDataH13 == null || (headerStyling3 = gridHeaderDataH13.getHeaderStyling()) == null) ? null : headerStyling3.getSubtitleTopPadding();
                        GridHeaderData gridHeaderDataH14 = fVar2.h();
                        if (gridHeaderDataH14 != null && (headerStyling2 = gridHeaderDataH14.getHeaderStyling()) != null) {
                            showSeparator = headerStyling2.getShowSeparator();
                        }
                        return new in.swiggy.android.tejas.feature.home.model.f(str3, subtitle, imageId, padding2, titleSize, str2, subtitleSize, titleColor, subtitleColor, titleTypography, subtitleTypography, subtitleTopPadding, showSeparator, null, false, null, 122880);
                    case 6:
                        return Boolean.valueOf(((in.swiggy.android.widget.commons.cardheader.b) nVar.c0.getF87262a()) != null);
                    case 7:
                        if (!nVar.C1) {
                            return "";
                        }
                        int iD = (((in.swiggy.android.commons.utils.contextservice.b) nVar.f59203g).b.d() - ((Number) nVar.A0.getF87262a()).intValue()) - ((Number) nVar.C0.getF87262a()).intValue();
                        in.swiggy.android.commons.utils.contextservice.c cVar7 = nVar.f59203g;
                        String strB2 = nVar.M.b();
                        return in.swiggy.android.commons.utils.contextservice.c.i(iD, -1, 192, cVar7, nVar.f59209m, strB2 == null ? "" : strB2, false, false);
                    case 8:
                        return Boolean.valueOf(nVar.K);
                    case 9:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(nVar.p0);
                        g gVar = objFirstOrNull instanceof g ? (g) objFirstOrNull : null;
                        return new ObservableInt(gVar != null ? ((Number) gVar.X1.getF87262a()).intValue() : 0);
                    case 10:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar3 = nVar.M;
                        List listL = fVar3.l();
                        m mVar2 = nVar.T;
                        String strI = fVar3.i();
                        BusinessLine businessLine3 = nVar.f59209m;
                        String str4 = businessLine3 != BusinessLine.Instamart ? "-stacked-widgets" : "";
                        in.swiggy.android.analytics.interfaces.a aVar3 = nVar.f59202f;
                        in.swiggy.android.mvvm.services.k kVar3 = nVar.f59204h;
                        h hVar2 = nVar.f59207k;
                        AnalyticsData analyticsData2 = nVar.f59208l;
                        SharedPreferences sharedPreferences2 = nVar.f59206j;
                        in.swiggy.android.mndutils.h hVar3 = nVar.v;
                        if (hVar3 == null) {
                            Intrinsics.l("memoryStorage");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.i iVar = nVar.z;
                        if (iVar == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.j jVar = nVar.A;
                        if (jVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar, businessLine3, null, null, false, false, 1022);
                        boolean zJ = fVar3.j();
                        BusinessLine businessLine4 = nVar.f59209m;
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.i iVarM = fVar3.m();
                        String str5 = b0.f42385e;
                        return new r(listL, kVar3, mVar2, strI, str4, aVar3, sharedPreferences2, hVar2, analyticsData2, hVar3, iVar, aVarA, zJ, businessLine4, iVarM, (str5 == null || StringsKt.T(str5)) ? null : str5, new m(nVar, 0), businessLine3 == BusinessLine.Dineout ? nVar.f59203g : null, nVar.p);
                    default:
                        GridHeaderData gridHeaderDataH15 = nVar.M.h();
                        if (gridHeaderDataH15 == null || (action = gridHeaderDataH15.getAction()) == null) {
                            return null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVar4 = nVar.f59202f;
                        String str6 = nVar.f59201e;
                        ThemeType themeType4 = nVar.N;
                        in.swiggy.android.dls.theme.ThemeType themeType5 = nVar.p;
                        in.swiggy.android.dls.theme.ThemeType themeType6 = (nVar.f59209m == BusinessLine.Dineout && in.swiggy.android.foodcartcommons.services.c.F(themeType5)) ? themeType5 : null;
                        in.swiggy.android.mvvm.services.k kVar4 = nVar.f59204h;
                        in.swiggy.android.differentialapps.b bVar = nVar.D;
                        if (bVar != null) {
                            return new in.swiggy.android.widget.commons.cardheader.b(action, null, aVar4, str6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(12, nVar, action), bVar, kVar4, null, null, themeType4, themeType6, false, false, 104678);
                        }
                        Intrinsics.l("differentialAppExperienceProvider");
                        throw null;
                }
            }
        }, ThemeCategories.THEME_DEFAULT);
        this.W1 = new ObservableInt(-1);
        this.X1 = new LinkedHashSet();
        this.Y1 = 100;
        this.a2 = 100L;
        this.b2 = 200L;
        this.c2 = 700L;
        this.d2 = fVarA.m().e() == TabType.TAB_TYPE_IMAGE_WITH_PROGRESS_BAR;
        final int i15 = 9;
        this.e2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.stackedwidget.l
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Padding containerPadding;
                Padding containerPadding2;
                Padding containerPadding3;
                Padding containerPadding4;
                String title2;
                String subtitle;
                String imageId;
                String str2;
                HeaderStyling headerStyling2;
                HeaderStyling headerStyling3;
                HeaderStyling headerStyling4;
                HeaderStyling headerStyling5;
                HeaderStyling headerStyling6;
                HeaderStyling headerStyling7;
                HeaderStyling headerStyling8;
                String leadingText;
                CTA action;
                int i16 = i15;
                float left = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                boolean showSeparator = false;
                n nVar = this.b;
                switch (i16) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = nVar.f59203g;
                        ContainerStyle containerStyleD = nVar.M.d();
                        if (containerStyleD != null && (containerPadding = containerStyleD.getContainerPadding()) != null) {
                            left = containerPadding.getLeft();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a));
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = nVar.f59203g;
                        ContainerStyle containerStyleD2 = nVar.M.d();
                        if (containerStyleD2 != null && (containerPadding2 = containerStyleD2.getContainerPadding()) != null) {
                            left = containerPadding2.getRight();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a));
                    case 2:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = nVar.f59203g;
                        ContainerStyle containerStyleD3 = nVar.M.d();
                        if (containerStyleD3 != null && (containerPadding3 = containerStyleD3.getContainerPadding()) != null) {
                            left = containerPadding3.getTop();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = nVar.f59203g;
                        ContainerStyle containerStyleD4 = nVar.M.d();
                        if (containerStyleD4 != null && (containerPadding4 = containerStyleD4.getContainerPadding()) != null) {
                            left = containerPadding4.getBottom();
                        }
                        return Integer.valueOf(com.google.android.play.core.appupdate.b.Q(left, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a));
                    case 4:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar = nVar.M;
                        in.swiggy.android.commons.utils.contextservice.c cVar6 = nVar.f59203g;
                        ContainerStyle containerStyleD5 = fVar.d();
                        CornerRadius containerCornerRadius = containerStyleD5 != null ? containerStyleD5.getContainerCornerRadius() : null;
                        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                        if (containerCornerRadius != null) {
                            float topLeft = containerCornerRadius.getTopLeft();
                            Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar6).f31949a;
                            mVar.h(com.google.android.play.core.appupdate.b.Q(topLeft, context));
                            mVar.j(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getTopRight(), context), 0);
                            mVar.d(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getBottomLeft(), context));
                            mVar.f(com.google.android.play.core.appupdate.b.Q(containerCornerRadius.getBottomRight(), context));
                        }
                        return mVar.a();
                    case 5:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar2 = nVar.M;
                        GridHeaderData gridHeaderDataH3 = fVar2.h();
                        if (gridHeaderDataH3 == null || (title2 = gridHeaderDataH3.getTitle()) == null) {
                            title2 = "";
                        }
                        GridHeaderData gridHeaderDataH4 = fVar2.h();
                        if (gridHeaderDataH4 == null || (subtitle = gridHeaderDataH4.getSubtitle()) == null) {
                            subtitle = "";
                        }
                        GridHeaderData gridHeaderDataH5 = fVar2.h();
                        if (gridHeaderDataH5 == null || (imageId = gridHeaderDataH5.getImageId()) == null) {
                            imageId = "";
                            str2 = imageId;
                        } else {
                            str2 = "";
                        }
                        String str3 = title2;
                        Padding padding2 = nVar.P;
                        GridHeaderData gridHeaderDataH6 = fVar2.h();
                        Integer titleSize = gridHeaderDataH6 != null ? gridHeaderDataH6.getTitleSize() : null;
                        GridHeaderData gridHeaderDataH7 = fVar2.h();
                        if (gridHeaderDataH7 != null && (leadingText = gridHeaderDataH7.getLeadingText()) != null) {
                            str2 = leadingText;
                        }
                        GridHeaderData gridHeaderDataH8 = fVar2.h();
                        Integer subtitleSize = (gridHeaderDataH8 == null || (headerStyling8 = gridHeaderDataH8.getHeaderStyling()) == null) ? null : headerStyling8.getSubtitleSize();
                        GridHeaderData gridHeaderDataH9 = fVar2.h();
                        String titleColor = (gridHeaderDataH9 == null || (headerStyling7 = gridHeaderDataH9.getHeaderStyling()) == null) ? null : headerStyling7.getTitleColor();
                        GridHeaderData gridHeaderDataH10 = fVar2.h();
                        String subtitleColor = (gridHeaderDataH10 == null || (headerStyling6 = gridHeaderDataH10.getHeaderStyling()) == null) ? null : headerStyling6.getSubtitleColor();
                        GridHeaderData gridHeaderDataH11 = fVar2.h();
                        LabelFont titleTypography = (gridHeaderDataH11 == null || (headerStyling5 = gridHeaderDataH11.getHeaderStyling()) == null) ? null : headerStyling5.getTitleTypography();
                        GridHeaderData gridHeaderDataH12 = fVar2.h();
                        LabelFont subtitleTypography = (gridHeaderDataH12 == null || (headerStyling4 = gridHeaderDataH12.getHeaderStyling()) == null) ? null : headerStyling4.getSubtitleTypography();
                        GridHeaderData gridHeaderDataH13 = fVar2.h();
                        Integer subtitleTopPadding = (gridHeaderDataH13 == null || (headerStyling3 = gridHeaderDataH13.getHeaderStyling()) == null) ? null : headerStyling3.getSubtitleTopPadding();
                        GridHeaderData gridHeaderDataH14 = fVar2.h();
                        if (gridHeaderDataH14 != null && (headerStyling2 = gridHeaderDataH14.getHeaderStyling()) != null) {
                            showSeparator = headerStyling2.getShowSeparator();
                        }
                        return new in.swiggy.android.tejas.feature.home.model.f(str3, subtitle, imageId, padding2, titleSize, str2, subtitleSize, titleColor, subtitleColor, titleTypography, subtitleTypography, subtitleTopPadding, showSeparator, null, false, null, 122880);
                    case 6:
                        return Boolean.valueOf(((in.swiggy.android.widget.commons.cardheader.b) nVar.c0.getF87262a()) != null);
                    case 7:
                        if (!nVar.C1) {
                            return "";
                        }
                        int iD = (((in.swiggy.android.commons.utils.contextservice.b) nVar.f59203g).b.d() - ((Number) nVar.A0.getF87262a()).intValue()) - ((Number) nVar.C0.getF87262a()).intValue();
                        in.swiggy.android.commons.utils.contextservice.c cVar7 = nVar.f59203g;
                        String strB2 = nVar.M.b();
                        return in.swiggy.android.commons.utils.contextservice.c.i(iD, -1, 192, cVar7, nVar.f59209m, strB2 == null ? "" : strB2, false, false);
                    case 8:
                        return Boolean.valueOf(nVar.K);
                    case 9:
                        Object objFirstOrNull = CollectionsKt.firstOrNull(nVar.p0);
                        g gVar = objFirstOrNull instanceof g ? (g) objFirstOrNull : null;
                        return new ObservableInt(gVar != null ? ((Number) gVar.X1.getF87262a()).intValue() : 0);
                    case 10:
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar3 = nVar.M;
                        List listL = fVar3.l();
                        m mVar2 = nVar.T;
                        String strI = fVar3.i();
                        BusinessLine businessLine3 = nVar.f59209m;
                        String str4 = businessLine3 != BusinessLine.Instamart ? "-stacked-widgets" : "";
                        in.swiggy.android.analytics.interfaces.a aVar3 = nVar.f59202f;
                        in.swiggy.android.mvvm.services.k kVar3 = nVar.f59204h;
                        h hVar2 = nVar.f59207k;
                        AnalyticsData analyticsData2 = nVar.f59208l;
                        SharedPreferences sharedPreferences2 = nVar.f59206j;
                        in.swiggy.android.mndutils.h hVar3 = nVar.v;
                        if (hVar3 == null) {
                            Intrinsics.l("memoryStorage");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.i iVar = nVar.z;
                        if (iVar == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.j jVar = nVar.A;
                        if (jVar == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar, businessLine3, null, null, false, false, 1022);
                        boolean zJ = fVar3.j();
                        BusinessLine businessLine4 = nVar.f59209m;
                        in.swiggy.android.tejas.feature.home.model.stackedwidget.i iVarM = fVar3.m();
                        String str5 = b0.f42385e;
                        return new r(listL, kVar3, mVar2, strI, str4, aVar3, sharedPreferences2, hVar2, analyticsData2, hVar3, iVar, aVarA, zJ, businessLine4, iVarM, (str5 == null || StringsKt.T(str5)) ? null : str5, new m(nVar, 0), businessLine3 == BusinessLine.Dineout ? nVar.f59203g : null, nVar.p);
                    default:
                        GridHeaderData gridHeaderDataH15 = nVar.M.h();
                        if (gridHeaderDataH15 == null || (action = gridHeaderDataH15.getAction()) == null) {
                            return null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVar4 = nVar.f59202f;
                        String str6 = nVar.f59201e;
                        ThemeType themeType4 = nVar.N;
                        in.swiggy.android.dls.theme.ThemeType themeType5 = nVar.p;
                        in.swiggy.android.dls.theme.ThemeType themeType6 = (nVar.f59209m == BusinessLine.Dineout && in.swiggy.android.foodcartcommons.services.c.F(themeType5)) ? themeType5 : null;
                        in.swiggy.android.mvvm.services.k kVar4 = nVar.f59204h;
                        in.swiggy.android.differentialapps.b bVar = nVar.D;
                        if (bVar != null) {
                            return new in.swiggy.android.widget.commons.cardheader.b(action, null, aVar4, str6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(12, nVar, action), bVar, kVar4, null, null, themeType4, themeType6, false, false, 104678);
                        }
                        Intrinsics.l("differentialAppExperienceProvider");
                        throw null;
                }
            }
        });
    }

    @Override // in.swiggy.android.instamart_widgets_kit.crossitems.a
    public final boolean E2() {
        return false;
    }

    @Override // in.swiggy.android.mxn.grid.helpers.k
    public final void I1(View view) {
        S3().U3();
    }

    @Override // in.swiggy.android.instamart_widgets_kit.crossitems.a
    public final in.swiggy.android.widget.instamart.item.kit.interfaces.c K() {
        return this.Z;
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

    public final in.swiggy.android.analytics.gtm.c R3(boolean z) {
        Map<String, String> mapC;
        String clickObjectName;
        Integer position;
        String context;
        String value;
        AnalyticsData analyticsData = this.f59208l;
        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
        String str = (analyticsData == null || (value = analyticsData.getValue()) == null) ? "-" : value;
        String str2 = (analyticsData == null || (context = analyticsData.getContext()) == null) ? "-" : context;
        int iIntValue = (analyticsData == null || (position = analyticsData.getPosition()) == null) ? 9999 : position.intValue();
        if (analyticsData == null || (mapC = analyticsData.getExtraData()) == null) {
            mapC = p0.c();
        }
        in.swiggy.android.analytics.gtm.c cVarS = this.f59202f.s(screenName, (!z ? !(analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) : !(analyticsData == null || (clickObjectName = analyticsData.getImpressionObjectName()) == null)) ? "-" : clickObjectName, str, iIntValue, str2, mapC);
        cVarS.getClass();
        return cVarS;
    }

    public final r S3() {
        return (r) this.U.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0102  */
    /* JADX WARN: Code duplicated, block: B:67:0x0108  */
    public final void T3(String str, boolean z) {
        Object next;
        CTA cta;
        ObservableInt observableInt = this.W1;
        int i2 = observableInt.b;
        ArrayList arrayList = this.p0;
        Iterator it = arrayList.iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                i3 = -1;
                break;
            }
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it.next();
            if ((aVar instanceof g) && Intrinsics.e(((g) aVar).f59160h.g(), str)) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 != -1) {
            String link = null;
            if (i2 != i3 && i2 >= 0) {
                Object objW = CollectionsKt.W(i2, arrayList);
                g gVar = objW instanceof g ? (g) objW : null;
                if (gVar != null) {
                    gVar.o.U3();
                }
            }
            Object obj = arrayList.get(i3);
            g gVar2 = obj instanceof g ? (g) obj : null;
            if (gVar2 != null) {
                gVar2.Y3();
            }
            ((ObservableInt) this.e2.getF87262a()).f(gVar2 != null ? ((Number) gVar2.X1.getF87262a()).intValue() : 0);
            observableInt.f(i3);
            TabEntity tabEntity = (TabEntity) com.facebook.appevents.j.K(i3, this.M.l());
            Tab data = tabEntity != null ? tabEntity.getData() : null;
            if (data != null && gVar2 != null) {
                if (z) {
                    in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar3 = gVar2.f59160h;
                    Iterator it2 = gVar2.o.M.l().iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!Intrinsics.e(((TabEntity) next).getData().getId(), gVar3.g()));
                    TabEntity tabEntity2 = (TabEntity) next;
                    Tab data2 = tabEntity2 != null ? tabEntity2.getData() : null;
                    if (gVar2.H == StackedContainerViewModel$LazyLoadingState.EMPTY && gVar3.c().getItemsCount() == 0) {
                        if (data2 != null && (cta = data2.getCta()) != null) {
                            link = cta.getLink();
                        }
                        if (link != null && link.length() != 0) {
                            in.swiggy.android.listingkit.handlers.c cVar = this.I;
                            if (cVar != null) {
                                cVar.I2(new in.swiggy.android.mxn.feature.stackedwidget.lazyload.a(data, this.f59201e), gVar2);
                            }
                        } else if (gVar2.H == StackedContainerViewModel$LazyLoadingState.EMPTY) {
                            gVar2.H = StackedContainerViewModel$LazyLoadingState.CONTENT;
                        }
                    } else if (gVar2.H == StackedContainerViewModel$LazyLoadingState.EMPTY && gVar2.c1) {
                        gVar2.H = StackedContainerViewModel$LazyLoadingState.CONTENT;
                    }
                } else if (gVar2.H == StackedContainerViewModel$LazyLoadingState.EMPTY) {
                    gVar2.H = StackedContainerViewModel$LazyLoadingState.CONTENT;
                }
            }
            Y3();
            W3(false);
        }
    }

    public final void U3() {
        Object objW = CollectionsKt.W(this.W1.b, this.p0);
        g gVar = objW instanceof g ? (g) objW : null;
        if (gVar != null) {
            in.swiggy.android.listingkit.interfaces.g gVarX3 = gVar.X3();
            w wVar = gVarX3 instanceof w ? (w) gVarX3 : null;
            if (wVar != null) {
                wVar.e(0);
            }
        }
    }

    public final int V3(int i2, String str) {
        int i3;
        if (this.f59209m != BusinessLine.Dineout) {
            return com.facebook.appevents.internal.e.Q(str, i2);
        }
        in.swiggy.android.dls.theme.ThemeType themeType = this.p;
        int i4 = themeType == null ? -1 : in.swiggy.android.dlsutils.g.b[themeType.ordinal()];
        if (i4 == 1) {
            i3 = q.Theme_Swiggy_Storefront_Dark;
        } else if (i4 != 2) {
            i3 = i4 != 3 ? q.Theme_Swiggy_Storefront_Light : q.Theme_Swiggy_Dineout_Dark;
        } else {
            i3 = q.Theme_Swiggy_Dineout_Light;
        }
        if (in.swiggy.android.dlsutils.e.i(str)) {
            return this.f59204h.t(in.swiggy.android.dlsutils.e.f(str, "button_background_primary"), i3);
        }
        return (str == null || StringsKt.T(str)) ? i2 : com.facebook.appevents.internal.e.Q(str, i2);
    }

    @Override // in.swiggy.android.mxn.grid.helpers.k
    public final void W(View view) {
        ((Function1) S3().E.getF87262a()).invoke(view);
        S3().W3();
        if (view == null || ((int) in.swiggy.android.nux.loginlimit.h.F(view)) < 99) {
            return;
        }
        this.Y1 = 100;
        X3(100);
        W3(false);
    }

    public final void W3(boolean z) {
        in.swiggy.android.mxn.feature.home.video.f fVar;
        in.swiggy.android.perfkit.mediapolicy.c cVarA;
        if (z || this.Y1 >= 99) {
            Object objW = CollectionsKt.W(this.W1.b, this.p0);
            g gVar = objW instanceof g ? (g) objW : null;
            if (gVar == null) {
                return;
            }
            in.swiggy.android.listingkit.interfaces.g gVarX3 = gVar.X3();
            w wVar = gVarX3 instanceof w ? (w) gVarX3 : null;
            if (wVar == null) {
                return;
            }
            if (this.Y1 >= 99) {
                X3(100);
            }
            wVar.C1(true);
            wVar.e(100);
            if (!z || (fVar = wVar.A) == null) {
                return;
            }
            ObservableBoolean observableBoolean = fVar.c1;
            in.swiggy.android.discovery.b.x(observableBoolean, true);
            MediaIntent mediaIntent = MediaIntent.AUTOMATIC;
            in.swiggy.android.perfkit.mediapolicy.e eVar = fVar.w;
            if (eVar == null || (cVarA = eVar.a(mediaIntent)) == null) {
                cVarA = in.swiggy.android.perfkit.mediapolicy.c.f61918d;
            }
            boolean z2 = cVarA.f61921a;
            fVar.D.f(!z2);
            if (z2) {
                fVar.m(true);
                return;
            }
            in.swiggy.android.widget.commons.helpers.a aVar = fVar.A;
            if (aVar != null) {
                aVar.a(false);
            }
            in.swiggy.android.discovery.b.x(observableBoolean, false);
            in.swiggy.android.discovery.b.x(fVar.C, true);
            in.swiggy.android.discovery.b.x(fVar.e1, false);
            fVar.E.f(in.swiggy.dls.im.componentkit.c.ic_reel_play_button);
        }
    }

    public final void X3(int i2) {
        in.swiggy.android.listingkit.rv.b bVar;
        Object objW = CollectionsKt.W(this.W1.b, this.p0);
        g gVar = objW instanceof g ? (g) objW : null;
        if (gVar == null || (bVar = gVar.A0) == null) {
            return;
        }
        bVar.b = i2;
    }

    public final void Y3() {
        in.swiggy.android.mxn.feature.stackedwidget.cta.a aVar;
        if (this.f59209m == BusinessLine.Dineout && this.Z1 && this.Y1 >= 99) {
            Object objW = CollectionsKt.W(this.W1.b, this.p0);
            g gVar = objW instanceof g ? (g) objW : null;
            if (gVar == null || gVar.C1.b || gVar.A1.b != 0 || (aVar = gVar.T1) == null) {
                return;
            }
            AnalyticsData analyticsData = aVar.t;
            if (aVar.E) {
                return;
            }
            String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
            if (screenName == null || StringsKt.T(screenName)) {
                return;
            }
            String impressionObjectName = analyticsData != null ? analyticsData.getImpressionObjectName() : null;
            if (impressionObjectName == null || StringsKt.T(impressionObjectName)) {
                return;
            }
            aVar.n();
            aVar.E = true;
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
        this.Z1 = true;
        this.Y1 = 100;
        X3(100);
        Y3();
        W3(false);
        S3().W3();
    }

    @Override // in.swiggy.android.instamart_widgets_kit.crossitems.a
    public final void b2(boolean z) {
        this.Y = z;
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
        this.Z1 = true;
        this.Y1 = 0;
        X3(0);
        U3();
        S3().U3();
    }

    @Override // in.swiggy.android.instamart_widgets_kit.crossitems.a
    public final void d3() {
        this.W = true;
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.p0) {
            if (obj instanceof g) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((g) it.next()).a2 = true;
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        this.Z1 = true;
        this.Y1 = i2;
        X3(i2 >= 99 ? 100 : 0);
        if (i2 < 99) {
            U3();
        } else {
            Y3();
            W3(false);
        }
    }

    @Override // in.swiggy.android.imCart.listeners.n
    public final void f(boolean z) {
        dagger.a aVar = this.C;
        if (aVar == null) {
            Intrinsics.l("maxSaverStateUpdateHandler");
            throw null;
        }
        ((in.swiggy.android.imCart.listeners.l) aVar.get()).getClass();
        in.swiggy.android.imCart.listeners.l.a(this.p0, z);
    }

    @Override // in.swiggy.android.listingkit.interfaces.p
    public final void f3(int i2) {
        if (i2 == 0) {
            U3();
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        Object next;
        Tab data;
        String parentBackgroundColor;
        String title;
        Tab data2;
        in.swiggy.android.listingkit.utils.f fVar;
        ArrayList arrayList = this.p0;
        if (arrayList.isEmpty()) {
            dagger.b bVar = this.t;
            if (bVar == null) {
                Intrinsics.l("gridSectionFactoryV2Injector");
                throw null;
            }
            bVar.injectMembers(this.V1);
            BusinessLine businessLine = BusinessLine.Instamart;
            BusinessLine businessLine2 = this.f59209m;
            in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar2 = this.M;
            if (businessLine2 == businessLine && (fVar = this.F) != null) {
                if (fVar == null) {
                    Intrinsics.l("instamartAssetExtensionInspector");
                    throw null;
                }
                List listK = fVar2.k();
                ArrayList<GridWidgetItem> arrayList2 = new ArrayList(kotlin.collections.b0.q(listK, 10));
                Iterator it = listK.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((in.swiggy.android.tejas.feature.home.model.stackedwidget.g) it.next()).c());
                }
                String strI = fVar2.i();
                businessLine2.getClass();
                if (businessLine2 == BusinessLine.Instamart) {
                    for (GridWidgetItem gridWidgetItem : arrayList2) {
                        gridWidgetItem.getClass();
                        try {
                            kotlin.k kVar = Result.b;
                            fVar.b(gridWidgetItem, businessLine2, strI);
                        } catch (Throwable th) {
                            kotlin.k kVar2 = Result.b;
                            new Result.Failure(th);
                        }
                    }
                }
            }
            in.swiggy.android.analytics.gtm.c cVarR3 = (businessLine2 == BusinessLine.Instamart || businessLine2 == BusinessLine.Dineout) ? R3(false) : null;
            int i2 = 0;
            for (Object obj : fVar2.k()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar = (in.swiggy.android.tejas.feature.home.model.stackedwidget.g) obj;
                BusinessLine businessLine3 = businessLine2;
                String strI2 = fVar2.i();
                TabEntity tabEntity = (TabEntity) com.facebook.appevents.j.K(i2, fVar2.l());
                if (tabEntity == null || (data2 = tabEntity.getData()) == null || (title = data2.getTitle()) == null) {
                    title = "";
                }
                dagger.b bVar2 = this.u;
                if (bVar2 == null) {
                    Intrinsics.l("itemImageCtaViewModelMemberInjector");
                    throw null;
                }
                IFeatureFlags iFeatureFlags = this.x;
                if (iFeatureFlags == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                in.swiggy.android.mxn_common.helpers.d dVar = this.y;
                if (dVar == null) {
                    Intrinsics.l("thirdPartyAdsTrackerManager");
                    throw null;
                }
                dagger.a aVar = this.C;
                if (aVar == null) {
                    Intrinsics.l("maxSaverStateUpdateHandler");
                    throw null;
                }
                Object obj2 = aVar.get();
                obj2.getClass();
                in.swiggy.android.imCart.listeners.l lVar = (in.swiggy.android.imCart.listeners.l) obj2;
                in.swiggy.android.differentialapps.b bVar3 = this.D;
                if (bVar3 == null) {
                    Intrinsics.l("differentialAppExperienceProvider");
                    throw null;
                }
                in.swiggy.android.viewmodelfactoryutils.b bVar4 = this.E;
                if (bVar4 == null) {
                    Intrinsics.l("entityInstrumentor");
                    throw null;
                }
                in.swiggy.android.listingkit.handlers.c cVar = this.I;
                in.swiggy.android.mxn.grid.nativemxn.j jVar = this.L;
                if (jVar == null) {
                    Intrinsics.l("gridWidgetViewProviderV2");
                    throw null;
                }
                in.swiggy.android.commonsui.lifecycle.a aVar2 = this.J;
                in.swiggy.android.commons.utils.a aVar3 = this.B;
                if (aVar3 == null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                String str = title;
                in.swiggy.android.commonsui.utils.dls.j jVar2 = this.A;
                if (jVar2 == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar2, this.f59209m, null, null, false, false, 1022);
                in.swiggy.android.tejas.feature.home.model.stackedwidget.e eVar = this.f59200d;
                arrayList = arrayList;
                arrayList.add(new g(this.f59200d, strI2, str, this.f59201e, gVar, this.V1, this.f59203g, this.f59204h, this.f59205i, this.f59202f, this.f59208l, this, bVar2, this.f59209m, iFeatureFlags, dVar, cVarR3, lVar, this.n, bVar3, bVar4, cVar, jVar, aVar3, aVar2, this.o, aVarA, eVar.a().p(), eVar.a().p()));
                i2 = i3;
                fVar2 = fVar2;
                businessLine2 = businessLine3;
            }
            BusinessLine businessLine4 = businessLine2;
            in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar3 = fVar2;
            boolean z = this.V;
            if (!z && arrayList.size() > 0) {
                Object objU = CollectionsKt.U(arrayList);
                g gVar2 = objU instanceof g ? (g) objU : null;
                if (gVar2 != null) {
                    gVar2.Y3();
                }
                this.W1.f(0);
                return;
            }
            if (z) {
                Iterator it2 = fVar3.l().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!((TabEntity) next).getData().isSelected());
                TabEntity tabEntity2 = (TabEntity) next;
                if (tabEntity2 == null || (data = tabEntity2.getData()) == null) {
                    TabEntity tabEntity3 = (TabEntity) CollectionsKt.firstOrNull(fVar3.l());
                    data = tabEntity3 != null ? tabEntity3.getData() : null;
                }
                if (data != null && (parentBackgroundColor = data.getParentBackgroundColor()) != null) {
                    this.p1.f(V3(0, parentBackgroundColor));
                }
                String id = data != null ? data.getId() : null;
                if (id != null) {
                    T3(id, businessLine4 != BusinessLine.Dineout);
                }
            }
        }
    }

    @Override // in.swiggy.android.viewtypeinfo.a
    public final in.swiggy.android.commonsui.rv.i k0() {
        return new b(this.M.i());
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        Object next;
        String impressionObjectName;
        String strC;
        Integer position;
        BusinessLine businessLine = this.f59209m;
        BusinessLine businessLine2 = BusinessLine.Instamart;
        in.swiggy.android.analytics.interfaces.a aVar = this.f59202f;
        if (businessLine == businessLine2) {
            aVar.a(R3(true));
            in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVar = this.M;
            if (!Boolean.valueOf(fVar.q()).equals(Boolean.TRUE) || fVar.e() == null) {
                return;
            }
            dagger.a aVar2 = this.w;
            if (aVar2 == null) {
                Intrinsics.l("frequencyCappingHelper");
                throw null;
            }
            in.swiggy.android.cappingsdk.b bVar = (in.swiggy.android.cappingsdk.b) aVar2.get();
            CappingMode cappingMode = CappingMode.VIEW;
            String strE = fVar.e();
            if (strE == null) {
                strE = "";
            }
            String strF = fVar.f();
            bVar.c(cappingMode, new in.swiggy.android.cappingsdk.a(strE, strF != null ? strF : "", fVar.g(), false));
            return;
        }
        String str = S3().D;
        Iterator it = this.p0.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) next;
            if ((aVar3 instanceof g) && Intrinsics.e(((g) aVar3).f59160h.g(), str)) {
                break;
            }
        }
        in.swiggy.android.mvvm.base.a aVar4 = (in.swiggy.android.mvvm.base.a) next;
        if (aVar4 instanceof g) {
            AnalyticsData analyticsData = this.f59208l;
            if (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
                impressionObjectName = "-";
            }
            String str2 = impressionObjectName;
            if (analyticsData == null || (strC = analyticsData.getContext()) == null) {
                g gVar = (g) aVar4;
                strC = kotlin.jvm.internal.m.r().c(p0.g(new Pair("property_type", defpackage.w.m(gVar.f59157e, "-->", gVar.f59160h.g())), new Pair("collection_id", gVar.X)));
            }
            aVar.a(this.f59202f.s(this.f59201e, str2, strC, (analyticsData == null || (position = analyticsData.getPosition()) == null) ? 9999 : position.intValue(), "-", analyticsData != null ? analyticsData.getExtraData() : null));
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

    @Override // in.swiggy.android.instamart_widgets_kit.crossitems.a
    public final void q3(in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar) {
        this.Z = cVar;
    }

    @Override // in.swiggy.android.listingkit.interfaces.j
    public final ThemeType r1() {
        return this.N;
    }

    @Override // in.swiggy.android.instamart_widgets_kit.crossitems.a
    public final boolean r2() {
        return this.Y;
    }

    @Override // in.swiggy.android.listingkit.interfaces.p
    public final boolean w() {
        Object objW = CollectionsKt.W(this.W1.b, this.p0);
        g gVar = objW instanceof g ? (g) objW : null;
        return (gVar != null ? gVar.X3() : null) != null;
    }

    @Override // in.swiggy.android.instamart_widgets_kit.crossitems.a
    public final boolean x3() {
        return this.X;
    }
}
