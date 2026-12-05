package in.swiggy.android.mxn.feature.dineout.featureAds.viewModel;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.camera.core.impl.utils.executor.i;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import com.google.android.exoplayer2.r;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.q;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.listingkit.interfaces.g;
import in.swiggy.android.listingkit.interfaces.j;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.mvvm.p;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.AnimatedCarouselCardEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.CarouselInfoItem;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.reels.ReelListingEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridScrollDotIndicator;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.MealCollectionType;
import in.swiggy.android.tejas.commons.listing.grid.model.MealEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollBarStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.landingkit.viewmodels.a implements g, j, s {
    public final ObservableBoolean A;
    public final ObservableInt A0;
    public final boolean B;
    public int C;
    public final in.swiggy.android.feature.scenes.viewmodel.a C0;
    public final Lazy D;
    public final MutableLiveData E;
    public in.swiggy.android.listingkit.utils.c F;
    public final ObservableArrayList G;
    public final MutableLiveData H;
    public final MutableLiveData I;
    public final a J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public final int Q;
    public final int R;
    public final int S;
    public final int T;
    public final int U;
    public final int V;
    public final Boolean W;
    public final String X;
    public final ObservableInt Y;
    public final ObservableBoolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AnimatedCarouselCardEntity f58597a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f58598c;
    public final ObservableBoolean c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f58599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BusinessLine f58600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.cartkit.interfaces.a f58601f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.listingkit.handlers.a f58602g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k f58603h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.reels.usecase.a f58604i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.reels.analytics.b f58605j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f58606k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f58607l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f58608m;
    public in.swiggy.android.listingkit.interfaces.k n;
    public dagger.b o;
    public in.swiggy.android.widget.item.meals.d p;
    public final ContainerAnimation p0;
    public dagger.b q;
    public in.swiggy.android.repositories.interfaces.b r;
    public in.swiggy.android.analytics.newrelic.b s;
    public d0 t;
    public io.reactivex.internal.disposables.a u;
    public in.swiggy.android.commonsui.view.fonts.d v;
    public in.swiggy.android.analytics.interfaces.a w;
    public r x;
    public SharedPreferences y;
    public final ObservableBoolean z;

    public d(AnimatedCarouselCardEntity animatedCarouselCardEntity, int i2, String str, in.swiggy.android.commons.utils.contextservice.c cVar, BusinessLine businessLine, in.swiggy.android.cartkit.interfaces.a aVar, in.swiggy.android.listingkit.handlers.a aVar2, k kVar, in.swiggy.android.mxn.feature.reels.usecase.a aVar3, in.swiggy.android.mxn.feature.reels.analytics.b bVar, HashMap map, HashMap map2) {
        boolean z;
        Boolean boolValueOf;
        String backgroundAsset;
        String backgroundAsset2;
        GridScrollDotIndicator scrollDotIndicator;
        ScrollBarStyling scrollPadding;
        ContainerStyle containerStyle;
        animatedCarouselCardEntity.getClass();
        str.getClass();
        cVar.getClass();
        businessLine.getClass();
        kVar.getClass();
        this.f58597a = animatedCarouselCardEntity;
        this.b = i2;
        this.f58598c = str;
        this.f58599d = cVar;
        this.f58600e = businessLine;
        this.f58601f = aVar;
        this.f58602g = aVar2;
        this.f58603h = kVar;
        this.f58604i = aVar3;
        this.f58605j = bVar;
        this.f58606k = map;
        this.f58607l = map2;
        int i3 = 1;
        this.z = new ObservableBoolean(true);
        this.A = new ObservableBoolean(false);
        List<CarouselInfoItem> info = animatedCarouselCardEntity.getData().getInfo();
        if (!(info instanceof Collection) || !info.isEmpty()) {
            Iterator<T> it = info.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                } else if (((CarouselInfoItem) it.next()) instanceof CarouselInfoItem.Meal) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        this.B = z;
        this.D = LazyKt.lazy(new x(this, 6));
        this.E = new MutableLiveData(0);
        this.G = new ObservableArrayList();
        this.H = new MutableLiveData();
        this.I = new MutableLiveData(0);
        this.J = new a(this, 1);
        GridLayout layout = this.f58597a.getData().getLayout();
        Padding padding = (layout == null || (padding = layout.getWidgetPadding()) == null) ? new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : padding;
        this.K = F0(padding.getLeft());
        this.L = F0(padding.getTop());
        this.M = F0(padding.getRight());
        this.N = F0(padding.getBottom());
        GridLayout layout2 = this.f58597a.getData().getLayout();
        Padding padding2 = (layout2 == null || (containerStyle = layout2.getContainerStyle()) == null || (padding2 = containerStyle.getContainerPadding()) == null) ? new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : padding2;
        this.O = F0(padding2.getLeft());
        this.P = F0(padding2.getTop());
        this.Q = F0(padding2.getRight());
        this.R = F0(padding2.getBottom());
        GridLayout layout3 = this.f58597a.getData().getLayout();
        Padding padding3 = (layout3 == null || (scrollDotIndicator = layout3.getScrollDotIndicator()) == null || (scrollPadding = scrollDotIndicator.getScrollPadding()) == null || (padding3 = scrollPadding.getPadding()) == null) ? new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : padding3;
        this.S = F0(padding3.getLeft());
        this.T = F0(padding3.getTop());
        this.U = F0(padding3.getRight());
        this.V = F0(padding3.getBottom());
        GridLayout layout4 = this.f58597a.getData().getLayout();
        if (layout4 == null || (backgroundAsset2 = layout4.getBackgroundAsset()) == null) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(!(backgroundAsset2.length() == 0));
        }
        this.W = boolValueOf;
        in.swiggy.android.commons.utils.contextservice.c cVar2 = this.f58599d;
        GridLayout layout5 = this.f58597a.getData().getLayout();
        this.X = in.swiggy.android.commons.utils.contextservice.c.i((((in.swiggy.android.commons.utils.contextservice.b) this.f58599d).b.d() - F0(padding.getLeft())) - F0(padding.getRight()), 0, 192, cVar2, this.f58600e, (layout5 == null || (backgroundAsset = layout5.getBackgroundAsset()) == null) ? "" : backgroundAsset, false, false);
        this.Y = new ObservableInt(0);
        this.Z = new ObservableBoolean(false);
        this.c0 = new ObservableBoolean(false);
        this.p0 = this.f58597a.getData().getAnimationConfig();
        this.A0 = new ObservableInt();
        this.C0 = new in.swiggy.android.feature.scenes.viewmodel.a(i3);
    }

    public static Padding K0(GridHeaderData gridHeaderData) {
        HeaderStyling headerStyling = gridHeaderData.getHeaderStyling();
        Padding padding = headerStyling != null ? headerStyling.getPadding() : null;
        float bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float left = padding != null ? padding.getLeft() : 0.0f;
        float right = padding != null ? padding.getRight() : 0.0f;
        float top = padding != null ? padding.getTop() : 0.0f;
        if (padding != null) {
            bottom = padding.getBottom();
        }
        return new Padding(left, top, right, bottom);
    }

    public final int F0(float f2) {
        return com.google.android.play.core.appupdate.b.Q(f2, ((in.swiggy.android.commons.utils.contextservice.b) this.f58599d).f31949a);
    }

    public final ThemeType I0() {
        d0 d0Var = this.t;
        if (d0Var != null) {
            WidgetTheme widgetTheme = this.f58597a.getData().getWidgetTheme();
            return d0Var.g(widgetTheme != null ? widgetTheme.getDefaultMode() : null, this.f58600e);
        }
        Intrinsics.l("themeManager");
        throw null;
    }

    public final LinkedHashMap M0() {
        String requestId;
        Map<String, String> extraData;
        String str;
        String str2;
        String str3;
        Map<String, String> extraData2;
        AnimatedCarouselCardEntity animatedCarouselCardEntity = this.f58597a;
        RequestContextMetadata contextMetadata = animatedCarouselCardEntity.getContextMetadata();
        if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
            AnalyticsData analyticsData = animatedCarouselCardEntity.getAnalyticsData();
            requestId = (analyticsData == null || (extraData = analyticsData.getExtraData()) == null) ? null : extraData.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
            if (requestId == null) {
                requestId = "-";
            }
        }
        HashMap map = this.f58606k;
        if (map == null || (str = (String) map.get("filter_state")) == null) {
            str = "0";
        }
        if (map == null || (str2 = (String) map.get("filter_applied")) == null) {
            str2 = "null";
        }
        if (map == null || (str3 = (String) map.get("veg_mode_state")) == null) {
            str3 = "VEG_MODE_TYPE_INVALID";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AnalyticsData analyticsData2 = animatedCarouselCardEntity.getAnalyticsData();
        if (analyticsData2 != null && (extraData2 = analyticsData2.getExtraData()) != null) {
            linkedHashMap.putAll(extraData2);
        }
        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, animatedCarouselCardEntity.getWidgetId());
        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId);
        linkedHashMap.put("filter_state", str);
        linkedHashMap.put("filter_applied", str2);
        linkedHashMap.put("veg_mode_state", str3);
        if (this.B) {
            String strP = i.p(MealCollectionType.IMMERSIVE_INLINE);
            if (strP == null) {
                strP = "";
            }
            linkedHashMap.put("meal_card_type", strP);
            int i2 = this.b + 1;
            linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(i2));
            linkedHashMap.put("vposw", String.valueOf(i2));
        }
        return linkedHashMap;
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
        this.c0.f(false);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
        this.c0.f(true);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        ObservableBoolean observableBoolean = this.Z;
        if (i2 < 50) {
            observableBoolean.f(false);
        } else {
            observableBoolean.f(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r56v0 */
    /* JADX WARN: Type inference failed for: r56v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r56v2 */
    /* JADX WARN: Type inference failed for: r57v0 */
    /* JADX WARN: Type inference failed for: r57v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r57v2 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Enum] */
    @Override // in.swiggy.android.landingkit.viewmodels.a, in.swiggy.android.mvvm.base.a
    public final void init() throws Throwable {
        in.swiggy.android.widget.commons.cardheader.g gVar;
        int i2;
        int i3;
        Throwable th;
        AnimatedCarouselCardEntity animatedCarouselCardEntity;
        String str;
        ObservableBoolean observableBoolean;
        char c2;
        final int i4;
        String requestId;
        Map<String, String> metaData;
        ThemeInfo defaultMode;
        FavouriteItemStyle dimension;
        FavouriteItemStyle dimension2;
        Padding padding;
        String strD;
        String strB;
        AnimatedCarouselCardEntity animatedCarouselCardEntity2 = this.f58597a;
        GridHeaderData header = animatedCarouselCardEntity2.getData().getHeader();
        String str2 = "";
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f58599d;
        final int i5 = 0;
        Throwable th2 = null;
        if (header != null) {
            header.getTitle();
            HeaderStyling headerStyling = header.getHeaderStyling();
            String title = header.getTitle();
            if (title == null) {
                title = "";
            }
            String subtitle = header.getSubtitle();
            if (subtitle == null) {
                subtitle = "";
            }
            String imageId = header.getImageId();
            if (imageId == null) {
                imageId = "";
            }
            Padding paddingK0 = K0(header);
            Integer titleSize = header.getTitleSize();
            String leadingText = header.getLeadingText();
            if (leadingText == null) {
                leadingText = "";
            }
            in.swiggy.android.tejas.feature.home.model.f fVar = new in.swiggy.android.tejas.feature.home.model.f(title, subtitle, imageId, paddingK0, titleSize, leadingText, headerStyling != null ? headerStyling.getSubtitleSize() : null, headerStyling != null ? headerStyling.getTitleColor() : null, headerStyling != null ? headerStyling.getSubtitleColor() : null, headerStyling != null ? headerStyling.getTitleTypography() : null, headerStyling != null ? headerStyling.getSubtitleTypography() : null, headerStyling != null ? headerStyling.getSubtitleTopPadding() : null, headerStyling != null ? headerStyling.getShowSeparator() : false, null, false, null, 122880);
            Padding paddingK1 = K0(header);
            in.swiggy.android.commonsui.view.fonts.d dVar = this.v;
            if (dVar == null) {
                Intrinsics.l("fontService");
                throw null;
            }
            float bottom = paddingK1.getBottom();
            in.swiggy.android.commons.utils.contextservice.c cVar2 = this.f58599d;
            int iQ = com.google.android.play.core.appupdate.b.Q(bottom, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a);
            float left = paddingK1.getLeft();
            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
            Context context = bVar.f31949a;
            Context context2 = bVar.f31949a;
            gVar = new in.swiggy.android.widget.commons.cardheader.g(fVar, cVar2, this.f58603h, dVar, iQ, com.google.android.play.core.appupdate.b.Q(left, context), com.google.android.play.core.appupdate.b.Q(paddingK1.getTop(), context2), com.google.android.play.core.appupdate.b.Q(paddingK1.getRight(), context2), BusinessLine.Dineout, (IFeatureFlags) null, 1536);
            gVar.n = (StringsKt.T(fVar.m()) && StringsKt.T(fVar.g()) && ((strD = fVar.d()) == null || !(StringsKt.T(strD) ^ true)) && ((strB = fVar.b()) == null || !(StringsKt.T(strB) ^ true))) ? false : true;
        } else {
            gVar = null;
        }
        this.H.setValue(gVar);
        ContainerStyleV2 style = animatedCarouselCardEntity2.getData().getStyle();
        if (style != null && (padding = style.getPadding()) != null) {
            this.A0.f(com.google.android.play.core.appupdate.b.Q(padding.getBottom(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a));
        }
        ContainerStyleV2 style2 = animatedCarouselCardEntity2.getData().getStyle();
        Dimension width = (style2 == null || (dimension2 = style2.getDimension()) == null) ? null : dimension2.getWidth();
        ContainerStyleV2 style3 = animatedCarouselCardEntity2.getData().getStyle();
        Dimension height = (style3 == null || (dimension = style3.getDimension()) == null) ? null : dimension.getHeight();
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.F = new in.swiggy.android.listingkit.utils.c(this.f58599d, width, height, new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112);
        r rVar = this.x;
        if (rVar == null) {
            Intrinsics.l("simpleExoPlayer");
            throw null;
        }
        ObservableBoolean observableBoolean2 = this.z;
        if (!observableBoolean2.b) {
            f2 = 1.0f;
        }
        rVar.T(f2);
        observableBoolean2.z(new in.swiggy.android.mvvm.viewmodels.j(this, 5));
        int i6 = in.swiggy.android.commonsui.ui.f.transparent;
        k kVar = this.f58603h;
        int iA = kVar.a(i6);
        ThemeType themeTypeI0 = I0();
        int i7 = themeTypeI0 == null ? -1 : in.swiggy.android.dlsutils.g.b[themeTypeI0.ordinal()];
        if (i7 == 1) {
            i2 = q.Theme_Swiggy_Storefront_Dark;
        } else if (i7 != 2) {
            i2 = i7 != 3 ? q.Theme_Swiggy_Storefront_Light : q.Theme_Swiggy_Dineout_Dark;
        } else {
            i2 = q.Theme_Swiggy_Dineout_Light;
        }
        WidgetTheme widgetTheme = animatedCarouselCardEntity2.getData().getWidgetTheme();
        String backgroundColor = (widgetTheme == null || (defaultMode = widgetTheme.getDefaultMode()) == null) ? null : defaultMode.getBackgroundColor();
        if (in.swiggy.android.dlsutils.e.i(backgroundColor)) {
            iA = kVar.t(in.swiggy.android.dlsutils.e.f(backgroundColor, "button_background_primary"), i2);
        } else if (backgroundColor != null && !StringsKt.T(backgroundColor)) {
            iA = com.facebook.appevents.internal.e.Q(backgroundColor, iA);
        }
        this.C = iA;
        ObservableArrayList observableArrayList = this.G;
        if (observableArrayList.isEmpty()) {
            int size = animatedCarouselCardEntity2.getData().getInfo().size();
            int i8 = 0;
            for (Object obj : animatedCarouselCardEntity2.getData().getInfo()) {
                int i9 = i8 + 1;
                if (i8 < 0) {
                    Throwable th3 = th2;
                    a0.p();
                    throw th3;
                }
                CarouselInfoItem carouselInfoItem = (CarouselInfoItem) obj;
                int i10 = 11;
                if (carouselInfoItem instanceof CarouselInfoItem.DynamicWidget) {
                    th = th2;
                    in.swiggy.android.analytics.newrelic.b bVar2 = this.s;
                    if (bVar2 == null) {
                        Intrinsics.l("newrelicUtils");
                        throw th;
                    }
                    in.swiggy.android.dynamicwidget.common.theme.b bVarB = new in.swiggy.android.dynamicwidget.common.theme.d(kVar, bVar2).b(I0());
                    DynamicCreativeConfig config = ((CarouselInfoItem.DynamicWidget) carouselInfoItem).getConfig();
                    in.swiggy.android.listingkit.utils.c cVar3 = this.F;
                    if (cVar3 == null) {
                        Intrinsics.l("dimensionUtils");
                        throw th;
                    }
                    int iD = cVar3.d();
                    in.swiggy.android.listingkit.utils.c cVar4 = this.F;
                    if (cVar4 == null) {
                        Intrinsics.l("dimensionUtils");
                        throw th;
                    }
                    int iC = cVar4.c();
                    in.swiggy.android.analytics.interfaces.a aVar = this.f58608m;
                    if (aVar == null) {
                        Intrinsics.l("eventHandler");
                        throw th;
                    }
                    i3 = i5;
                    in.swiggy.android.mxn.feature.dynamicwidget.e eVar = new in.swiggy.android.mxn.feature.dynamicwidget.e(config, iD, iC, "", this.f58598c, aVar, new kotlin.jvm.functions.d(this) { // from class: in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.b
                        public final /* synthetic */ d b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.d
                        public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                            int i11 = i5;
                            d dVar2 = this.b;
                            String str3 = (String) obj2;
                            String str4 = (String) obj3;
                            switch (i11) {
                                case 0:
                                    str3.getClass();
                                    in.swiggy.android.listingkit.interfaces.k kVar2 = dVar2.n;
                                    if (kVar2 != null) {
                                        in.swiggy.android.listingkit.interfaces.k.v(kVar2, str3, str4, null, 4);
                                        return Unit.f87273a;
                                    }
                                    Intrinsics.l("clickActionDelegate");
                                    throw null;
                                default:
                                    str3.getClass();
                                    in.swiggy.android.listingkit.interfaces.k kVar3 = dVar2.n;
                                    if (kVar3 != null) {
                                        in.swiggy.android.listingkit.interfaces.k.v(kVar3, str3, str4, null, 4);
                                        return Unit.f87273a;
                                    }
                                    Intrinsics.l("clickActionDelegate");
                                    throw null;
                            }
                        }
                    }, "", this.b, i8, false, null, null, this.f58600e, 1, 1, null, null, new p(i10), null, null, null, null, bVarB.f47581a, bVarB.b, 66075648);
                    dagger.b bVar3 = this.o;
                    if (bVar3 == null) {
                        Intrinsics.l("dynamicCreativeViewModelMembersInjector");
                        throw th;
                    }
                    bVar3.injectMembers(eVar);
                    eVar.init();
                    observableArrayList.add(eVar);
                    animatedCarouselCardEntity = animatedCarouselCardEntity2;
                    str = str2;
                    observableBoolean = observableBoolean2;
                    c2 = 2;
                } else {
                    i3 = i5;
                    th = th2;
                    int i11 = i8;
                    if (carouselInfoItem instanceof CarouselInfoItem.FoodBytes) {
                        CarouselInfoItem.FoodBytes foodBytes = (CarouselInfoItem.FoodBytes) carouselInfoItem;
                        foodBytes.getReelEntity().setContextMetadata(animatedCarouselCardEntity2.getContextMetadata());
                        HashMap map = this.f58607l;
                        ?? r5 = map != null ? (WidgetVariant) map.get(kotlin.jvm.internal.q.a(in.swiggy.android.mxn.feature.reels.b.class)) : th;
                        ThemeType themeType = (r5 == 0 ? -1 : c.f58596a[r5.ordinal()]) == 1 ? ThemeType.GOURMET_DARK : ThemeType.LIGHT;
                        ReelListingEntity reelEntity = foodBytes.getReelEntity();
                        in.swiggy.android.listingkit.utils.c cVar5 = this.F;
                        if (cVar5 == null) {
                            Intrinsics.l("dimensionUtils");
                            throw th;
                        }
                        int iC2 = cVar5.c();
                        in.swiggy.android.listingkit.utils.c cVar6 = this.F;
                        if (cVar6 == null) {
                            Intrinsics.l("dimensionUtils");
                            throw th;
                        }
                        int iD2 = cVar6.d();
                        r rVar2 = this.x;
                        if (rVar2 == null) {
                            Intrinsics.l("simpleExoPlayer");
                            throw th;
                        }
                        SharedPreferences sharedPreferences = this.y;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw th;
                        }
                        io.reactivex.internal.disposables.a aVar2 = this.u;
                        if (aVar2 == null) {
                            Intrinsics.l("subscriptions");
                            throw th;
                        }
                        in.swiggy.android.listingkit.interfaces.k kVar2 = this.n;
                        if (kVar2 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw th;
                        }
                        in.swiggy.android.repositories.interfaces.b bVar4 = this.r;
                        if (bVar4 == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw th;
                        }
                        animatedCarouselCardEntity = animatedCarouselCardEntity2;
                        in.swiggy.android.analytics.newrelic.b bVar5 = this.s;
                        if (bVar5 == null) {
                            Intrinsics.l("newrelicUtils");
                            throw th;
                        }
                        observableBoolean = observableBoolean2;
                        str = str2;
                        c2 = 2;
                        in.swiggy.android.mxn.feature.reels.b bVar6 = new in.swiggy.android.mxn.feature.reels.b(reelEntity, i11, size, this.f58604i, this.f58598c, kVar2, this.f58602g, aVar2, observableBoolean, this.f58605j, this.f58599d, this.f58603h, this.f58601f, sharedPreferences, iD2, iC2, rVar2, new p(12), bVar4, bVar5, this.A, themeType, new a(this, 2));
                        dagger.b bVar7 = this.q;
                        if (bVar7 == null) {
                            Intrinsics.l("bytesWidgetViewModelMembersInjector");
                            throw th;
                        }
                        bVar7.injectMembers(bVar6);
                        observableArrayList.add(bVar6);
                    } else {
                        animatedCarouselCardEntity = animatedCarouselCardEntity2;
                        str = str2;
                        observableBoolean = observableBoolean2;
                        c2 = 2;
                        if (carouselInfoItem instanceof CarouselInfoItem.Meal) {
                            in.swiggy.android.widget.item.meals.d dVar2 = this.p;
                            if (dVar2 == null) {
                                Intrinsics.l("mealItemViewModelFactory");
                                throw th;
                            }
                            MealEntity entity = ((CarouselInfoItem.Meal) carouselInfoItem).getEntity();
                            ThemeType themeTypeI1 = I0();
                            in.swiggy.android.listingkit.utils.c cVar7 = this.F;
                            if (cVar7 == null) {
                                Intrinsics.l("dimensionUtils");
                                throw th;
                            }
                            int iD3 = cVar7.d();
                            in.swiggy.android.listingkit.utils.c cVar8 = this.F;
                            if (cVar8 == null) {
                                Intrinsics.l("dimensionUtils");
                                throw th;
                            }
                            int iC3 = cVar8.c();
                            String widgetId = animatedCarouselCardEntity.getWidgetId();
                            i4 = 1;
                            kotlin.jvm.functions.d dVar3 = new kotlin.jvm.functions.d(this) { // from class: in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.b
                                public final /* synthetic */ d b;

                                {
                                    this.b = this;
                                }

                                @Override // kotlin.jvm.functions.d
                                public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                                    int i12 = i4;
                                    d dVar4 = this.b;
                                    String str3 = (String) obj2;
                                    String str4 = (String) obj3;
                                    switch (i12) {
                                        case 0:
                                            str3.getClass();
                                            in.swiggy.android.listingkit.interfaces.k kVar3 = dVar4.n;
                                            if (kVar3 != null) {
                                                in.swiggy.android.listingkit.interfaces.k.v(kVar3, str3, str4, null, 4);
                                                return Unit.f87273a;
                                            }
                                            Intrinsics.l("clickActionDelegate");
                                            throw null;
                                        default:
                                            str3.getClass();
                                            in.swiggy.android.listingkit.interfaces.k kVar4 = dVar4.n;
                                            if (kVar4 != null) {
                                                in.swiggy.android.listingkit.interfaces.k.v(kVar4, str3, str4, null, 4);
                                                return Unit.f87273a;
                                            }
                                            Intrinsics.l("clickActionDelegate");
                                            throw null;
                                    }
                                }
                            };
                            RequestContextMetadata contextMetadata = animatedCarouselCardEntity.getContextMetadata();
                            if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
                                requestId = "null";
                            }
                            String str3 = requestId;
                            p pVar = new p(i10);
                            CTA cta = new CTA(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
                            RequestContextMetadata contextMetadata2 = animatedCarouselCardEntity.getContextMetadata();
                            Object obj2 = (contextMetadata2 == null || (metaData = contextMetadata2.getMetaData()) == null) ? th : (String) metaData.get("collection_id");
                            ?? r56 = obj2 == null ? str : obj2;
                            GridHeaderData header2 = animatedCarouselCardEntity.getData().getHeader();
                            Object title2 = header2 != null ? header2.getTitle() : th;
                            ?? r57 = title2 == null ? str : title2;
                            LinkedHashMap linkedHashMapM0 = M0();
                            String strP = i.p(MealCollectionType.IMMERSIVE_INLINE);
                            if (strP == null) {
                                strP = str;
                            }
                            in.swiggy.android.widget.item.meals.c cVarA = dVar2.a(entity, new in.swiggy.android.widget.item.meals.f(themeTypeI1, iD3, iC3, widgetId, this.f58598c, dVar3, "", this.b, i11, false, str3, null, this.f58600e, 1, 1, null, null, pVar, cta, this.f58601f, r56, r57, p0.l(linkedHashMapM0, new Pair("meal_card_type", strP))));
                            if (cVarA != null) {
                                observableArrayList.add(cVarA);
                            }
                        }
                        observableBoolean2 = observableBoolean;
                        animatedCarouselCardEntity2 = animatedCarouselCardEntity;
                        str2 = str;
                        i8 = i9;
                        th2 = th;
                        i5 = i3;
                    }
                }
                i4 = 1;
                observableBoolean2 = observableBoolean;
                animatedCarouselCardEntity2 = animatedCarouselCardEntity;
                str2 = str;
                i8 = i9;
                th2 = th;
                i5 = i3;
            }
            this.E.setValue(observableArrayList.isEmpty() ? 8 : Integer.valueOf(i5));
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        if (this.B || (CollectionsKt.firstOrNull(this.f58597a.getData().getInfo()) instanceof CarouselInfoItem.FoodBytes)) {
            ((f) this.D.getF87262a()).m(M0());
        }
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        super.onRelease();
        for (in.swiggy.android.mvvm.base.a aVar : this.G) {
            if (aVar instanceof in.swiggy.android.mxn.feature.reels.b) {
                ((in.swiggy.android.mxn.feature.reels.b) aVar).onRelease();
            }
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.j
    public final in.swiggy.android.tejas.commons.listing.grid.model.ThemeType r1() {
        ThemeInfo defaultMode;
        in.swiggy.android.tejas.commons.listing.grid.model.ThemeType themeType;
        WidgetTheme widgetTheme = this.f58597a.getData().getWidgetTheme();
        return (widgetTheme == null || (defaultMode = widgetTheme.getDefaultMode()) == null || (themeType = defaultMode.getThemeType()) == null) ? in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_LIGHT : themeType;
    }
}
