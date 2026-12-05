package in.swiggy.android.mxn.grid.nativemxn;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import com.amazon.identity.auth.device.authorization.RegionUtil;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.gandalf.widgets.v2.GradientType;
import com.swiggy.presentation.food.v2.PageType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.discovery.usecases.n1;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mxn.grid.helpers.ParallaxGridLayoutManager;
import in.swiggy.android.mxn.grid.viewmodels.c0;
import in.swiggy.android.tejas.commons.container.model.AnimationType;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DineoutRestaurantSection;
import in.swiggy.android.tejas.commons.feature.home.grid.model.footer.FooterEntity;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.gradient.GradientStyle;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.home.model.AutoscrollType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.BackgroundInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDiscoveryCartSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridPageIndicator;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridType;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.SectionIntro;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.utils.d0;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.android.widget.commons.grid.GridLayoutOrientation;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public class u extends in.swiggy.android.mxn.grid.basevm.d implements in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.g, in.swiggy.android.commonsui.analytics.a, in.swiggy.android.commonsui.analytics.b, in.swiggy.android.imCart.listeners.b, in.swiggy.android.mxn.grid.helpers.k, in.swiggy.android.mvvm.interfaces.a, in.swiggy.android.imCart.listeners.n, in.swiggy.android.mxn.grid.viewmodels.remotelottie.h, in.swiggy.android.giftingCartKit.interfaces.a, in.swiggy.android.giftingCartKit.interfaces.b, in.swiggy.android.imCart.listeners.o, in.swiggy.swiggy.mxn_kit.interfaces.b, in.swiggy.android.listingkit.interfaces.p, in.swiggy.android.mxn.grid.helpers.h, in.swiggy.android.listingkit.interfaces.w, in.swiggy.android.mxn.interfaces.a, in.swiggy.swiggy.mxn_kit.multivariant.a {
    public in.swiggy.android.widget.commons.relevance.b A3;
    public final int A4;
    public n1 B3;
    public final int B4;
    public final Lazy C3;
    public final ObservableInt C4;
    public final Lazy D3;
    public final ObservableInt D4;
    public final Lazy E3;
    public boolean E4;
    public final Lazy F3;
    public final in.swiggy.android.widget.commons.cardheader.b F4;
    public d0 G3;
    public final in.swiggy.android.widget.commons.cardheader.b G4;
    public in.swiggy.android.cappingsdk.b H3;
    public final r H4;
    public in.swiggy.android.listingkit.handlers.a I3;
    public final q I4;
    public in.swiggy.android.commonsui.lifecycle.a J3;
    public final q J4;
    public in.swiggy.android.mxn_common.helpers.d K3;
    public final boolean K4;
    public dagger.a L3;
    public dagger.a M3;
    public in.swiggy.android.apputils.relevance.interfaces.b N3;
    public PageType O3;
    public final String P3;
    public final Lazy Q3;
    public final Lazy R3;
    public final boolean S3;
    public dagger.b T3;
    public final in.swiggy.android.mxn.f U3;
    public final Lazy V3;
    public final Lazy W3;
    public final boolean X3;
    public final Lazy Y3;
    public final androidx.compose.foundation.lazy.grid.l Z3;
    public final ObservableBoolean a4;
    public final ObservableInt b4;
    public final Lazy c4;
    public final b1 d4;
    public final Lazy e4;
    public final AnalyticsData f3;
    public final m f4;
    public final IFeatureFlags g3;
    public final Lazy g4;
    public final MutableLiveData h3;
    public final Lazy h4;
    public final in.swiggy.android.mxn.utils.extras.a i3;
    public final ObservableBoolean i4;
    public final ThemeCategories j3;
    public final ObservableInt j4;
    public String k3;
    public final ObservableBoolean k4;
    public final boolean l3;
    public final ObservableBoolean l4;
    public final ObservableInt m3;
    public final SectionIntro m4;
    public boolean n3;
    public final ObservableFloat n4;
    public final ObservableField o3;
    public final c0 o4;
    public final ObservableField p3;
    public final int p4;
    public final ObservableField q3;
    public final boolean q4;
    public final ObservableInt r3;
    public final boolean r4;
    public final ObservableInt s3;
    public final boolean s4;
    public final ObservableField t3;
    public final boolean t4;
    public final ObservableField u3;
    public final int u4;
    public String v3;
    public final int v4;
    public final Lazy w3;
    public final int w4;
    public int x3;
    public final int x4;
    public in.swiggy.android.commonsui.utils.dls.j y3;
    public final int y4;
    public in.swiggy.android.apputils.d0 z3;
    public final int z4;

    /* JADX WARN: Code duplicated, block: B:40:0x0206  */
    /* JADX WARN: Code duplicated, block: B:66:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:77:0x030a  */
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r1v42, types: [in.swiggy.android.mxn.grid.nativemxn.r] */
    public u(final GridEntity gridEntity, in.swiggy.android.mvvm.e eVar, AnalyticsData analyticsData, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commonsui.view.fonts.d dVar, in.swiggy.android.analytics.interfaces.a aVar, final in.swiggy.android.commons.utils.contextservice.c cVar, IFeatureFlags iFeatureFlags, dagger.b bVar, dagger.b bVar2, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.mndutils.interfaces.p pVar, io.reactivex.internal.disposables.a aVar2, in.swiggy.android.differentialapps.b bVar3, MutableLiveData mutableLiveData, in.swiggy.android.mxn.utils.extras.a aVar3, BusinessLine businessLine, ThemeType themeType, Function0 function0, HashMap map, HashMap map2, in.swiggy.android.viewmodelfactoryutils.b bVar4, ThemeCategories themeCategories) {
        boolean z;
        b1 aVar4;
        SectionIntro sectionIntro;
        boolean z2;
        int iB;
        SectionIntro sectionIntro2;
        gridEntity.getClass();
        eVar.getClass();
        analyticsData.getClass();
        kVar.getClass();
        dVar.getClass();
        aVar.getClass();
        cVar.getClass();
        iFeatureFlags.getClass();
        bVar.getClass();
        bVar2.getClass();
        kVar2.getClass();
        pVar.getClass();
        aVar2.getClass();
        bVar3.getClass();
        mutableLiveData.getClass();
        businessLine.getClass();
        themeType.getClass();
        themeCategories.getClass();
        Integer position = analyticsData.getPosition();
        int iIntValue = position != null ? position.intValue() : 9999;
        String screenName = analyticsData.getScreenName();
        Map<String, String> extraData = analyticsData.getExtraData();
        super(gridEntity, eVar, kVar, dVar, aVar, bVar3, iFeatureFlags, bVar, bVar2, iIntValue, cVar, kVar2, pVar, screenName, aVar2, null, extraData != null ? extraData.get("order_id") : null, businessLine, analyticsData.getExtraData(), themeType, function0, map, map2, bVar4, analyticsData, themeCategories, Streams.DEFAULT_BUFFER_SIZE);
        this.f3 = analyticsData;
        this.g3 = iFeatureFlags;
        this.h3 = mutableLiveData;
        this.i3 = aVar3;
        this.j3 = themeCategories;
        this.k3 = "";
        this.l3 = this.u2.P0();
        this.m3 = new ObservableInt(-1);
        this.o3 = new ObservableField();
        this.p3 = new ObservableField();
        this.q3 = new ObservableField();
        Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a;
        this.r3 = new ObservableInt(com.google.android.play.core.appupdate.b.Q(115.0f, context));
        this.s3 = new ObservableInt(com.google.android.play.core.appupdate.b.Q(165.0f, context));
        this.t3 = new ObservableField();
        this.u3 = new ObservableField();
        this.v3 = RegionUtil.REGION_STRING_AUTO;
        final int i2 = 0;
        this.w3 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.nativemxn.p
            public final /* synthetic */ u b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                GridEntity gridEntity2 = gridEntity;
                u uVar = this.b;
                switch (i3) {
                    case 0:
                        return new in.swiggy.android.mxn.analytics.c(uVar.n).a(uVar.f59359j, gridEntity2);
                    default:
                        AnalyticsData analyticsData2 = uVar.f3;
                        Map<String, String> extraData2 = analyticsData2.getExtraData();
                        if (extraData2 != null && !extraData2.isEmpty()) {
                            return analyticsData2.getExtraData();
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar5 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = gridEntity2.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = gridEntity2.getWidgetId();
                        aVar5.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                }
            }
        });
        this.x3 = (int) kVar.s(in.swiggy.android.commonsui.ui.g.dimen_130dp);
        final int i3 = 1;
        this.C3 = LazyKt.lazy(new q(this, i3));
        this.D3 = LazyKt.lazy(new in.swiggy.android.compose.search.result.filters.v(this, gridEntity, businessLine, kVar, cVar, 12));
        this.E3 = LazyKt.lazy(new q(this, 5));
        this.F3 = LazyKt.lazy(new q(this, 6));
        this.P3 = gridEntity.getWidgetId();
        this.Q3 = LazyKt.lazy(new q(this, 7));
        this.R3 = LazyKt.lazy(new q(this, 9));
        this.S3 = ((map != null ? (WidgetVariant) map.get(kotlin.jvm.internal.q.a(u.class)) : null) == WidgetVariant.VARIANT_INSTAMART_SEARCH || (gridEntity.getData().getWidgetItem() instanceof in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.d) || (gridEntity.getData().getWidgetItem() instanceof GridImageSection)) ? false : true;
        in.swiggy.android.mxn.e eVarU = coil3.svg.internal.a.U(this.T.getContainerStyle().getContainerCornerRadius(), cVar);
        in.swiggy.android.mxn.c cVarT = coil3.svg.internal.a.T(this.T.getBorderStyle(), cVar);
        this.U3 = (eVarU == null && cVarT == null) ? null : new in.swiggy.android.mxn.f(eVarU, cVarT);
        this.V3 = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.mxn.grid.nativemxn.s
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z3;
                int i4 = i2;
                GridEntity gridEntity2 = gridEntity;
                switch (i4) {
                    case 0:
                        z3 = gridEntity2.getData().getWidgetItem() instanceof GridSimilarRestaurantSection;
                        break;
                    default:
                        z3 = gridEntity2.getData().getWidgetItem() instanceof GridDiscoveryCartSection;
                        break;
                }
                return Boolean.valueOf(z3);
            }
        });
        this.W3 = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.mxn.grid.nativemxn.s
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z3;
                int i4 = i3;
                GridEntity gridEntity2 = gridEntity;
                switch (i4) {
                    case 0:
                        z3 = gridEntity2.getData().getWidgetItem() instanceof GridSimilarRestaurantSection;
                        break;
                    default:
                        z3 = gridEntity2.getData().getWidgetItem() instanceof GridDiscoveryCartSection;
                        break;
                }
                return Boolean.valueOf(z3);
            }
        });
        if ((aVar3 != null ? aVar3.a() : null) == null) {
            z = false;
        } else {
            if ((map != null ? (WidgetVariant) map.get(kotlin.jvm.internal.q.a(u.class)) : null) != WidgetVariant.VARIANT_TRACK_CROSS_SELL) {
                z = true;
            } else {
                z = false;
            }
        }
        this.X3 = z;
        this.Y3 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.nativemxn.r
            public final /* synthetic */ u b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                in.swiggy.android.commons.utils.contextservice.c cVar2 = cVar;
                u uVar = this.b;
                switch (i4) {
                    case 0:
                        uVar.v3 = RegionUtil.REGION_STRING_AUTO;
                        ObservableBoolean observableBoolean = uVar.l4;
                        ObservableBoolean observableBoolean2 = uVar.i4;
                        ObservableInt observableInt = uVar.D4;
                        if (((in.swiggy.android.commons.utils.contextservice.b) cVar2).H()) {
                            uVar.V1.f(false);
                            observableBoolean2.f(false);
                            observableBoolean.f(false);
                        } else {
                            in.swiggy.android.mvvm.base.a aVar5 = (in.swiggy.android.mvvm.base.a) CollectionsKt.firstOrNull(uVar.I);
                            if (uVar.j2) {
                                if (aVar5 instanceof in.swiggy.android.mxn.feature.home.a) {
                                    observableInt.f(((Number) ((in.swiggy.android.mxn.feature.home.a) aVar5).x.invoke()).intValue());
                                    observableInt.b();
                                } else if (aVar5 instanceof in.swiggy.android.mxn.feature.home.b) {
                                    observableInt.f(((Number) ((in.swiggy.android.mxn.feature.home.b) aVar5).u.invoke()).intValue());
                                    observableInt.b();
                                }
                                observableBoolean.f(true);
                                observableBoolean.b();
                            } else {
                                observableBoolean2.f(true);
                                observableBoolean2.b();
                            }
                        }
                        return Unit.f87273a;
                    default:
                        boolean z3 = uVar.X3;
                        in.swiggy.android.mxn.utils.extras.a aVar6 = uVar.i3;
                        if (!z3) {
                            return null;
                        }
                        if ((aVar6 != null ? aVar6.b : null) == null) {
                            return null;
                        }
                        in.swiggy.android.commonsui.analytics.d dVar2 = new in.swiggy.android.commonsui.analytics.d(aVar6.b, uVar.I.size(), uVar);
                        dVar2.f32105e = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).b.d();
                        dVar2.f32106f = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).b.c();
                        dVar2.f32104d = aVar6.f60105c;
                        return dVar2;
                }
            }
        });
        this.Z3 = coil3.network.g.u(businessLine, iFeatureFlags, new q(this, 8), new q(this, 10), new t(this, i3));
        AutoscrollConfig autoscrollConfig = this.G.getLayout().getAutoscrollConfig();
        this.a4 = new ObservableBoolean((autoscrollConfig != null ? autoscrollConfig.getAutoScollType() : null) == AutoscrollType.CONTINUOUS);
        this.b4 = new ObservableInt();
        this.c4 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.nativemxn.p
            public final /* synthetic */ u b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                GridEntity gridEntity2 = gridEntity;
                u uVar = this.b;
                switch (i4) {
                    case 0:
                        return new in.swiggy.android.mxn.analytics.c(uVar.n).a(uVar.f59359j, gridEntity2);
                    default:
                        AnalyticsData analyticsData2 = uVar.f3;
                        Map<String, String> extraData2 = analyticsData2.getExtraData();
                        if (extraData2 != null && !extraData2.isEmpty()) {
                            return analyticsData2.getExtraData();
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar5 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = gridEntity2.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = gridEntity2.getWidgetId();
                        aVar5.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                }
            }
        });
        if (this.T.getPageIndicator() == null) {
            aVar4 = new in.swiggy.android.mxn.grid.viewmodels.decorations.a(this);
        } else {
            int i4 = this.l2;
            aVar4 = new in.swiggy.android.feature.listing.decorations.a(i4, i4, this.m2, i3);
        }
        this.d4 = aVar4;
        this.e4 = LazyKt.lazy(new q(this, 11));
        this.f4 = new m(this, i3);
        this.g4 = LazyKt.lazy(new q(this, 12));
        this.h4 = LazyKt.lazy(new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(14, this, businessLine));
        this.i4 = new ObservableBoolean();
        this.j4 = new ObservableInt(-1);
        this.k4 = new ObservableBoolean(false);
        this.l4 = new ObservableBoolean(false);
        GridHeaderData header = this.G.getHeader();
        if (header == null || (sectionIntro2 = header.getSectionIntro()) == null) {
            sectionIntro = null;
        } else {
            TextInfoV2 text = sectionIntro2.getText();
            String title = text != null ? text.getTitle() : null;
            if (title == null || title.length() == 0) {
                sectionIntro = null;
            } else {
                sectionIntro = sectionIntro2;
            }
        }
        this.m4 = sectionIntro;
        if (sectionIntro != null) {
            GridWidgetItem widgetItem = gridEntity.getData().getWidgetItem();
            DineoutRestaurantSection dineoutRestaurantSection = widgetItem instanceof DineoutRestaurantSection ? (DineoutRestaurantSection) widgetItem : null;
            if (dineoutRestaurantSection == null || !dineoutRestaurantSection.isLuxe()) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else {
            z2 = false;
        }
        this.n4 = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        c0 c0Var = sectionIntro != null ? new c0(sectionIntro, cVar, com.google.android.play.core.appupdate.b.Q(40.0f, context), businessLine, z2, themeType, new q(this, 13)) : null;
        this.o4 = c0Var;
        int iE = c0Var != null ? c0Var.e() : 0;
        this.p4 = iE;
        boolean z3 = (gridEntity.getData().getWidgetItem() instanceof DineoutRestaurantSection) && sectionIntro != null;
        this.q4 = z3;
        this.r4 = this.f2 || this.g2;
        this.s4 = this.e2 && !z3;
        this.t4 = this.g2;
        int iC = (!z3 || c0Var == null) ? 0 : c0Var.c();
        this.u4 = iC;
        this.v4 = z2 ? this.i2.b() : (!z3 || c0Var == null) ? 0 : c0Var.d();
        this.w4 = z2 ? this.i2.a() : (!z3 || c0Var == null) ? 0 : c0Var.a();
        if (z3) {
            iB = iC + iE + (c0Var != null ? c0Var.b() : 0);
        } else {
            iB = 0;
        }
        this.x4 = iB;
        this.y4 = z3 ? 0 : this.v2;
        this.z4 = z3 ? 0 : this.w2;
        this.A4 = z3 ? 0 : this.x2;
        this.B4 = z3 ? 0 : this.y2;
        this.C4 = new ObservableInt(0);
        this.D4 = new ObservableInt(0);
        in.swiggy.android.widget.commons.cardheader.b bVar5 = this.a2;
        this.F4 = new in.swiggy.android.widget.commons.cardheader.b(bVar5.a(), bVar5.e(), aVar, this.n, bVar5.d(), bVar5.b(), bVar5.f(), new q(this, i2), bVar3, kVar, cVar, businessLine, bVar5.g(), bVar5.c(), false, false, 98308);
        in.swiggy.android.widget.commons.cardheader.b bVar6 = this.b2;
        this.G4 = new in.swiggy.android.widget.commons.cardheader.b(bVar6.a(), bVar6.e(), aVar, this.n, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, bVar6.f(), new q(this, 2), bVar3, kVar, null, null, bVar6.g(), null, false, false, 120932);
        final int i5 = 0;
        this.H4 = new Function0(this) { // from class: in.swiggy.android.mxn.grid.nativemxn.r
            public final /* synthetic */ u b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                in.swiggy.android.commons.utils.contextservice.c cVar2 = cVar;
                u uVar = this.b;
                switch (i6) {
                    case 0:
                        uVar.v3 = RegionUtil.REGION_STRING_AUTO;
                        ObservableBoolean observableBoolean = uVar.l4;
                        ObservableBoolean observableBoolean2 = uVar.i4;
                        ObservableInt observableInt = uVar.D4;
                        if (((in.swiggy.android.commons.utils.contextservice.b) cVar2).H()) {
                            uVar.V1.f(false);
                            observableBoolean2.f(false);
                            observableBoolean.f(false);
                        } else {
                            in.swiggy.android.mvvm.base.a aVar5 = (in.swiggy.android.mvvm.base.a) CollectionsKt.firstOrNull(uVar.I);
                            if (uVar.j2) {
                                if (aVar5 instanceof in.swiggy.android.mxn.feature.home.a) {
                                    observableInt.f(((Number) ((in.swiggy.android.mxn.feature.home.a) aVar5).x.invoke()).intValue());
                                    observableInt.b();
                                } else if (aVar5 instanceof in.swiggy.android.mxn.feature.home.b) {
                                    observableInt.f(((Number) ((in.swiggy.android.mxn.feature.home.b) aVar5).u.invoke()).intValue());
                                    observableInt.b();
                                }
                                observableBoolean.f(true);
                                observableBoolean.b();
                            } else {
                                observableBoolean2.f(true);
                                observableBoolean2.b();
                            }
                        }
                        return Unit.f87273a;
                    default:
                        boolean z4 = uVar.X3;
                        in.swiggy.android.mxn.utils.extras.a aVar6 = uVar.i3;
                        if (!z4) {
                            return null;
                        }
                        if ((aVar6 != null ? aVar6.b : null) == null) {
                            return null;
                        }
                        in.swiggy.android.commonsui.analytics.d dVar2 = new in.swiggy.android.commonsui.analytics.d(aVar6.b, uVar.I.size(), uVar);
                        dVar2.f32105e = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).b.d();
                        dVar2.f32106f = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).b.c();
                        dVar2.f32104d = aVar6.f60105c;
                        return dVar2;
                }
            }
        };
        this.I4 = new q(this, 3);
        this.J4 = new q(this, 4);
        ContainerAnimation animationConfig = gridEntity.getData().getAnimationConfig();
        this.K4 = (animationConfig != null ? animationConfig.getType() : null) == AnimationType.ANIMATION_TYPE_WIDGET_SCROLL_PARALLAX;
    }

    public static Unit l1(u uVar) {
        CTA action;
        String type;
        GridHeaderData header = uVar.G.getHeader();
        String string = (header == null || (action = header.getAction()) == null || (type = action.getType()) == null) ? null : StringsKt.u0(type).toString();
        if ((com.google.android.play.core.appupdate.b.v0(string) ? string : null) != null) {
            super.onClick();
        }
        uVar.F0();
        return Unit.f87273a;
    }

    public static Unit m1(u uVar) {
        CTA cta;
        String type;
        FooterEntity footer = uVar.G.getFooter();
        String string = (footer == null || (cta = footer.getCta()) == null || (type = cta.getType()) == null) ? null : StringsKt.u0(type).toString();
        if ((com.google.android.play.core.appupdate.b.v0(string) ? string : null) != null) {
            super.onClick();
        }
        uVar.F0();
        return Unit.f87273a;
    }

    public void A1(RecyclerView recyclerView) {
        recyclerView.getClass();
        if (!this.K4 || in.swiggy.android.commons.liteListing.g.c()) {
            return;
        }
        Context context = recyclerView.getContext();
        context.getClass();
        ParallaxGridLayoutManager parallaxGridLayoutManager = new ParallaxGridLayoutManager(context, this.t2 == GridLayoutOrientation.LINEAR ? 1 : 0, 0);
        parallaxGridLayoutManager.z1();
        recyclerView.setLayoutManager(parallaxGridLayoutManager);
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.gtm.c G1(in.swiggy.android.analytics.gtm.c cVar) {
        cVar.getClass();
        AnalyticsData analyticsData = (AnalyticsData) this.w3.getF87262a();
        cVar.f30022h = analyticsData != null ? analyticsData.getValue() : null;
        cVar.p = (List) this.e4.getF87262a();
        return cVar;
    }

    @Override // in.swiggy.android.mxn.grid.helpers.k
    public final void I1(View view) {
        ((in.swiggy.android.listingkit.rv.b) this.R3.getF87262a()).n(false);
    }

    @Override // in.swiggy.android.mxn.grid.basevm.d
    public final Function0 K0() {
        return this.H4;
    }

    @Override // in.swiggy.android.mxn.grid.helpers.h
    public void M(in.swiggy.android.mxn.grid.helpers.b bVar) {
        BackgroundInfo backGroundInfo;
        ObservableField observableField;
        String strA = bVar.a();
        if (strA != null && (backGroundInfo = this.T.getBackGroundInfo()) != null && backGroundInfo.getFetchAssetFromChild() && (observableField = this.o3) != null && strA.length() != 0) {
            observableField.f(strA);
        }
        ObservableField observableField2 = this.p3;
        if (observableField2 != null) {
            DoTextInfoV2 doTextInfoV2D = bVar.d();
            if (doTextInfoV2D != null) {
                observableField2.f(doTextInfoV2D);
            } else {
                observableField2.f(null);
            }
        }
        ObservableField observableField3 = this.q3;
        if (observableField3 != null) {
            DoTextInfoV2 doTextInfoV2C = bVar.c();
            if (doTextInfoV2C != null) {
                observableField3.f(doTextInfoV2C);
            } else {
                observableField3.f(null);
            }
        }
        Map mapB = bVar.b();
        if (mapB != null) {
            z1((GradientStyle) mapB.get(Integer.valueOf(GradientType.GRADIENT_TYPE_TOP.INSTANCE.getF26884a())), true);
            z1((GradientStyle) mapB.get(Integer.valueOf(GradientType.GRADIENT_TYPE_BOTTOM.INSTANCE.getF26884a())), false);
        }
    }

    @Override // in.swiggy.android.mxn.grid.basevm.d
    public final int M0() {
        return this.x3;
    }

    @Override // in.swiggy.android.giftingCartKit.interfaces.a
    public final void O1(in.swiggy.android.giftingCartKit.operations.f fVar) {
        fVar.getClass();
        for (in.swiggy.android.mvvm.base.a aVar : this.I) {
            if (aVar instanceof in.swiggy.android.giftingCartKit.interfaces.a) {
                ((in.swiggy.android.giftingCartKit.interfaces.a) aVar).O1(fVar);
            }
        }
    }

    @Override // in.swiggy.android.giftingCartKit.interfaces.b
    public final String T() {
        for (in.swiggy.android.mvvm.base.a aVar : this.I) {
            if (aVar instanceof in.swiggy.android.giftingCartKit.interfaces.b) {
                in.swiggy.android.giftingCartKit.interfaces.b bVar = (in.swiggy.android.giftingCartKit.interfaces.b) aVar;
                if (bVar.T() != null) {
                    return bVar.T();
                }
            }
        }
        return null;
    }

    @Override // in.swiggy.android.mxn.grid.basevm.d
    public final Function0 T0() {
        return this.I4;
    }

    @Override // in.swiggy.android.imCart.listeners.o
    public final void U(Set set) {
        set.getClass();
        dagger.a aVar = this.M3;
        if (aVar == null) {
            Intrinsics.l("stealDealStateUpdateHandler");
            throw null;
        }
        ((in.swiggy.android.imCart.listeners.p) aVar.get()).getClass();
        in.swiggy.android.imCart.listeners.p.a(this.I, set);
    }

    @Override // in.swiggy.android.mxn.grid.basevm.d
    public final String U0() {
        return this.v3;
    }

    @Override // in.swiggy.swiggy.mxn_kit.multivariant.a
    public final String V() {
        return this.k3;
    }

    @Override // in.swiggy.android.mxn.grid.helpers.k
    public final void W(View view) {
        ((in.swiggy.android.listingkit.rv.b) this.R3.getF87262a()).n(true);
    }

    @Override // in.swiggy.android.commonsui.analytics.a
    public final void W2(float f2) {
        this.b4.f((int) f2);
    }

    @Override // in.swiggy.android.commonsui.analytics.a
    public final void X1() {
        if (this.X3) {
            ObservableBoolean observableBoolean = this.a4;
            if (!observableBoolean.b) {
                observableBoolean.f(true);
            }
            observableBoolean.b();
        }
    }

    @Override // in.swiggy.swiggy.mxn_kit.multivariant.a
    public final void Y(String str) {
        str.getClass();
        this.k3 = str;
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public void a() {
        this.V1.f(!((in.swiggy.android.commons.utils.contextservice.b) this.f59360k).H());
        in.swiggy.android.mxn.grid.helpers.a aVar = this.X2;
        if (aVar != null) {
            aVar.d(100.0f);
        }
        ArrayList<in.swiggy.android.listingkit.interfaces.g> arrayList = new ArrayList();
        for (Object obj : this.I) {
            if (obj instanceof in.swiggy.android.listingkit.interfaces.g) {
                arrayList.add(obj);
            }
        }
        for (in.swiggy.android.listingkit.interfaces.g gVar : arrayList) {
            if (!(gVar instanceof in.swiggy.android.mxn.grid.viewmodels.w) && !(gVar instanceof in.swiggy.android.mxn.feature.home.b) && !(gVar instanceof in.swiggy.android.mxn.feature.home.a)) {
                gVar.e(100);
            }
        }
        s1().a();
        a1();
        androidx.compose.foundation.lazy.grid.l lVar = this.Z3;
        if (lVar != null) {
            lVar.e();
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public void c() {
        this.V1.f(false);
        d1();
        this.i4.f(false);
        in.swiggy.android.mxn.grid.helpers.a aVar = this.X2;
        if (aVar != null) {
            aVar.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        ArrayList<in.swiggy.android.listingkit.interfaces.g> arrayList = new ArrayList();
        for (Object obj : this.I) {
            if (obj instanceof in.swiggy.android.listingkit.interfaces.g) {
                arrayList.add(obj);
            }
        }
        for (in.swiggy.android.listingkit.interfaces.g gVar : arrayList) {
            if (gVar instanceof in.swiggy.android.widget_item_dinersone_restaurant_kit.f) {
                ((in.swiggy.android.widget_item_dinersone_restaurant_kit.f) gVar).S2(LifeCycleVideoViewConstants.ON_DISAPPEARED);
            }
        }
        s1().c();
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        boolean z = false;
        if (i2 < 100) {
            this.b3 = true;
        } else {
            this.a3 = false;
        }
        this.C1 = i2;
        if (!((in.swiggy.android.commons.utils.contextservice.b) this.f59360k).H() && i2 > 60) {
            z = true;
        }
        this.V1.f(z);
        ArrayList<in.swiggy.android.listingkit.interfaces.g> arrayList = new ArrayList();
        for (Object obj : this.I) {
            if (obj instanceof in.swiggy.android.listingkit.interfaces.g) {
                arrayList.add(obj);
            }
        }
        for (in.swiggy.android.listingkit.interfaces.g gVar : arrayList) {
            if (!(gVar instanceof in.swiggy.android.mxn.grid.viewmodels.w) && !(gVar instanceof in.swiggy.android.mxn.feature.home.b) && !(gVar instanceof in.swiggy.android.mxn.feature.home.a)) {
                gVar.e(i2);
            }
        }
        s1().f(i2);
        androidx.compose.foundation.lazy.grid.l lVar = this.Z3;
        if (lVar != null) {
            lVar.f(i2);
        }
    }

    @Override // in.swiggy.android.imCart.listeners.n
    public final void f(boolean z) {
        dagger.a aVar = this.L3;
        if (aVar == null) {
            Intrinsics.l("maxSaverStateUpdateHandler");
            throw null;
        }
        ((in.swiggy.android.imCart.listeners.l) aVar.get()).getClass();
        in.swiggy.android.imCart.listeners.l.a(this.I, z);
    }

    @Override // in.swiggy.android.listingkit.interfaces.p
    public final void f3(int i2) {
        s1().h(i2);
    }

    @Override // in.swiggy.android.imCart.listeners.o
    public final void h0(Map map) {
        dagger.a aVar = this.M3;
        if (aVar == null) {
            Intrinsics.l("stealDealStateUpdateHandler");
            throw null;
        }
        ((in.swiggy.android.imCart.listeners.p) aVar.get()).getClass();
        in.swiggy.android.imCart.listeners.p.b(this.I, map);
    }

    @Override // in.swiggy.android.mxn.grid.basevm.d
    public final void i1(int i2) {
        this.x3 = i2;
    }

    @Override // in.swiggy.android.mxn.grid.basevm.d, in.swiggy.android.landingkit.viewmodels.a, in.swiggy.android.mvvm.base.a
    public void init() {
        u uVar;
        int size;
        super.init();
        int i2 = 0;
        this.k4.f(false);
        this.l4.f(false);
        ArrayList<in.swiggy.android.mvvm.base.a> arrayList = this.I;
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.firstOrNull(arrayList);
        if (this.j2) {
            if (aVar instanceof in.swiggy.android.mxn.feature.home.a) {
                ((in.swiggy.android.mxn.feature.home.a) aVar).I0().invoke();
            } else if (aVar instanceof in.swiggy.android.mxn.feature.home.b) {
                ((in.swiggy.android.mxn.feature.home.b) aVar).I0().invoke();
            }
        }
        if (!k1()) {
            this.L.f(0);
        }
        if (this.n3) {
            return;
        }
        in.swiggy.android.apputils.relevance.interfaces.b bVar = this.N3;
        if (bVar != null) {
            this.n3 = true;
            GridLayoutOrientation gridLayoutOrientation = this.t2;
            GridLayoutOrientation gridLayoutOrientation2 = GridLayoutOrientation.LINEAR;
            GridEntity gridEntity = this.f59351a;
            if (gridLayoutOrientation == gridLayoutOrientation2) {
                uVar = this;
                in.swiggy.android.mxn.feature.landing.b bVar2 = new in.swiggy.android.mxn.feature.landing.b(bVar, uVar, this.m3, this.f59360k, this.f59352c);
                for (in.swiggy.android.mvvm.base.a aVar2 : arrayList) {
                    if (aVar2 instanceof in.swiggy.android.widget.commons.d) {
                        in.swiggy.android.mxn.relevance.d dVar = new in.swiggy.android.mxn.relevance.d(gridEntity.getRelevance(), aVar2, bVar2, uVar.O3);
                        dagger.b bVar3 = uVar.T3;
                        if (bVar3 != null) {
                            bVar3.injectMembers(dVar);
                        }
                        ((in.swiggy.android.widget.commons.d) aVar2).setOrchestratorProvider(dVar);
                    }
                }
            } else {
                uVar = this;
                for (in.swiggy.android.mvvm.base.a aVar3 : arrayList) {
                    if (aVar3 instanceof in.swiggy.android.widget.commons.d) {
                        in.swiggy.android.mxn.relevance.d dVar2 = new in.swiggy.android.mxn.relevance.d(gridEntity.getRelevance(), uVar, bVar, uVar.O3);
                        dagger.b bVar4 = uVar.T3;
                        if (bVar4 != null) {
                            bVar4.injectMembers(dVar2);
                        }
                        ((in.swiggy.android.widget.commons.d) aVar3).setOrchestratorProvider(dVar2);
                    }
                }
            }
        } else {
            uVar = this;
        }
        in.swiggy.android.utils.toolargetool.d.z(uVar.h3, uVar, new t(uVar, i2));
        in.swiggy.android.widget.commons.grid.a aVar4 = uVar.I2;
        if (aVar4 != null) {
            int iG = aVar4.g();
            int iH = aVar4.h();
            GridPageIndicator gridPageIndicatorC = uVar.Q0().c();
            if ((gridPageIndicatorC == null || gridPageIndicatorC.getPageCount() != 0) && uVar.Q0() != null && uVar.Q0().d().b && (size = arrayList.size() % 6) != 0) {
                int i3 = 6 - size;
                while (i2 < i3) {
                    arrayList.add(new in.swiggy.swiggy.mxn_kit.common.e(iG, iH, uVar.f59360k));
                    i2++;
                }
            }
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f3;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        GridType type = this.f59351a.getData().getType();
        if (type instanceof GridType.Unmodified) {
            sendImpressionEvent();
        } else if (type instanceof GridType.ExplodedFirst) {
            sendImpressionEvent();
        }
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) {
        iVar.getClass();
        for (in.swiggy.android.mvvm.base.a aVar : this.I) {
            if (aVar instanceof in.swiggy.android.imCart.listeners.b) {
                ((in.swiggy.android.imCart.listeners.b) aVar).n1(iVar);
            }
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
    }

    @Override // in.swiggy.swiggy.mxn_kit.interfaces.b
    public final void onDestroy() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.I) {
            if (obj instanceof in.swiggy.swiggy.mxn_kit.interfaces.b) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.swiggy.mxn_kit.interfaces.b) it.next()).onDestroy();
        }
        in.swiggy.android.mxn.grid.helpers.a aVar = this.X2;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        super.onRelease();
        in.swiggy.android.widget.commons.grid.a aVar = this.I2;
        if (aVar != null) {
            aVar.onRelease();
        }
        Iterator it = this.I.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.mvvm.base.a) it.next()).onRelease();
        }
        this.I3 = null;
    }

    public final d0 p1() {
        d0 d0Var = this.G3;
        if (d0Var != null) {
            return d0Var;
        }
        Intrinsics.l("bindingToRecyclerViewProvider");
        throw null;
    }

    public final Map q1() {
        return (Map) this.c4.getF87262a();
    }

    @Override // in.swiggy.android.mxn.grid.viewmodels.remotelottie.h
    public final void r0() {
        for (in.swiggy.android.mvvm.base.a aVar : this.I) {
            in.swiggy.android.mxn.grid.viewmodels.remotelottie.h hVar = aVar instanceof in.swiggy.android.mxn.grid.viewmodels.remotelottie.h ? (in.swiggy.android.mxn.grid.viewmodels.remotelottie.h) aVar : null;
            if (hVar != null) {
                hVar.r0();
            }
        }
    }

    public final f s1() {
        return (f) this.Q3.getF87262a();
    }

    public final void sendImpressionEvent() {
        in.swiggy.android.widget.commons.cardheader.b bVar;
        in.swiggy.android.widget.commons.cardheader.b bVar2;
        if (this.r == BusinessLine.Instamart && this.E4) {
            return;
        }
        this.E4 = true;
        GridEntity gridEntity = this.f59351a;
        if (Boolean.valueOf(gridEntity.getData().isFrequencyCappingEnabled()).equals(Boolean.TRUE) && gridEntity.getData().getEntityId() != null) {
            in.swiggy.android.cappingsdk.b bVar3 = this.H3;
            if (bVar3 == null) {
                Intrinsics.l("frequencyCappingHelper");
                throw null;
            }
            CappingMode cappingMode = CappingMode.VIEW;
            String entityId = gridEntity.getData().getEntityId();
            if (entityId == null) {
                entityId = "";
            }
            String entityType = gridEntity.getData().getEntityType();
            bVar3.c(cappingMode, new in.swiggy.android.cappingsdk.a(entityId, entityType != null ? entityType : "", gridEntity.getData().getFrequencyCapping(), false));
        }
        super.n();
        if (this.g2 && (bVar2 = this.F4) != null) {
            bVar2.i();
        }
        if (!this.h2 || (bVar = this.G4) == null) {
            return;
        }
        bVar.i();
    }

    @Override // in.swiggy.android.mxn.interfaces.a
    public final void t(Map map) {
        HashMap map2 = this.N;
        map2.clear();
        if (map != null) {
            map2.putAll(map);
        }
        ArrayList<in.swiggy.android.mvvm.base.a> arrayList = this.I;
        if (arrayList != null) {
            for (in.swiggy.android.mvvm.base.a aVar : arrayList) {
                if (aVar instanceof in.swiggy.android.mxn.interfaces.a) {
                    ((in.swiggy.android.mxn.interfaces.a) aVar).t(map);
                }
            }
        }
    }

    public final void u1(in.swiggy.android.mxn.feature.dynamicwidget.e eVar, Map map, boolean z) {
        String pixelSeenImpressionUrl;
        boolean z2 = this.E;
        if (z2 && ((!this.Z2 || !z2) && !z)) {
            this.d3 = true;
            return;
        }
        in.swiggy.android.mxn.utils.extras.a aVar = this.i3;
        eVar.g0(aVar != null ? aVar.b() : false);
        eVar.I0(map);
        ThirdPartyAdsTracker thirdPartyAdsTracker = eVar.V0().getThirdPartyAdsTracker();
        if (thirdPartyAdsTracker == null || (pixelSeenImpressionUrl = thirdPartyAdsTracker.getPixelSeenImpressionUrl()) == null) {
            return;
        }
        in.swiggy.android.mxn_common.helpers.d dVar = this.K3;
        if (dVar != null) {
            dVar.c(pixelSeenImpressionUrl, eVar.U0().U3(), eVar.j());
        } else {
            Intrinsics.l("thirdPartyAdsTrackerManager");
            throw null;
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.p
    public final boolean w() {
        ArrayList arrayList = this.I;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.listingkit.interfaces.p) {
                return true;
            }
        }
        return false;
    }

    @Override // in.swiggy.android.listingkit.interfaces.w
    public final void w1() {
        if (this.r == BusinessLine.Instamart) {
            n();
            ObservableInt observableInt = this.M;
            observableInt.f(observableInt.b + 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000c  */
    public final void x1(int i2, boolean z) {
        ArrayList arrayList;
        String pixelSeenImpressionUrl;
        String pixelSeenImpressionUrl2;
        String pixelSeenImpressionUrl3;
        if (i2 >= 0) {
            arrayList = this.I;
            if (i2 >= arrayList.size()) {
                arrayList = null;
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            Object obj = arrayList.get(i2);
            obj.getClass();
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
            if (aVar instanceof in.swiggy.android.listingkit.interfaces.b) {
                in.swiggy.android.listingkit.interfaces.b bVar = (in.swiggy.android.listingkit.interfaces.b) aVar;
                if (bVar.v()) {
                    in.swiggy.android.cappingsdk.b bVar2 = this.H3;
                    if (bVar2 == null) {
                        Intrinsics.l("frequencyCappingHelper");
                        throw null;
                    }
                    bVar2.c(CappingMode.VIEW, bVar.x());
                }
            }
            boolean z2 = aVar instanceof in.swiggy.android.mxn.grid.viewmodels.k;
            in.swiggy.android.mxn.utils.extras.a aVar2 = this.i3;
            if (z2) {
                boolean z3 = this.E;
                if (z3 && ((!this.Z2 || !z3) && !z)) {
                    this.d3 = true;
                    return;
                }
                in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b bVar3 = (in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b) aVar;
                bVar3.g0(aVar2 != null ? aVar2.b() : false);
                bVar3.I0(q1());
                in.swiggy.android.mxn.grid.viewmodels.k kVar = (in.swiggy.android.mxn.grid.viewmodels.k) aVar;
                ThirdPartyAdsTracker thirdPartyAdsTracker = kVar.R0().getThirdPartyAdsTracker();
                if (thirdPartyAdsTracker == null || (pixelSeenImpressionUrl3 = thirdPartyAdsTracker.getPixelSeenImpressionUrl()) == null) {
                    return;
                }
                in.swiggy.android.mxn_common.helpers.d dVar = this.K3;
                if (dVar != null) {
                    dVar.c(pixelSeenImpressionUrl3, kVar.R0().getId(), kVar.j());
                    return;
                } else {
                    Intrinsics.l("thirdPartyAdsTrackerManager");
                    throw null;
                }
            }
            if (aVar instanceof in.swiggy.android.mxn.grid.viewmodels.remotelottie.e) {
                in.swiggy.android.mxn.grid.viewmodels.remotelottie.e eVar = (in.swiggy.android.mxn.grid.viewmodels.remotelottie.e) aVar;
                ThirdPartyAdsTracker thirdPartyAdsTracker2 = eVar.T0().getData().getThirdPartyAdsTracker();
                if (thirdPartyAdsTracker2 != null && (pixelSeenImpressionUrl2 = thirdPartyAdsTracker2.getPixelSeenImpressionUrl()) != null) {
                    in.swiggy.android.mxn_common.helpers.d dVar2 = this.K3;
                    if (dVar2 == null) {
                        Intrinsics.l("thirdPartyAdsTrackerManager");
                        throw null;
                    }
                    dVar2.c(pixelSeenImpressionUrl2, eVar.T0().getData().getId(), eVar.j());
                }
                in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b bVar4 = (in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b) aVar;
                bVar4.g0(aVar2 != null ? aVar2.b() : false);
                bVar4.I0(q1());
                return;
            }
            if ((aVar instanceof in.swiggy.android.mxn.feature.home.timebound.d) || (aVar instanceof in.swiggy.android.mxn.feature.home.timebound.a) || (aVar instanceof in.swiggy.android.mxn.feature.home.offer.d) || (aVar instanceof in.swiggy.android.mxn.feature.home.fliptext.c) || (aVar instanceof in.swiggy.android.mxn.feature.home.swiggyonenba.d) || (aVar instanceof in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.b)) {
                ((in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b) aVar).I0(q1());
                return;
            }
            if (aVar instanceof in.swiggy.android.widget_item_dinersone_restaurant_kit.e) {
                ((in.swiggy.android.widget_item_dinersone_restaurant.c) ((in.swiggy.android.widget_item_dinersone_restaurant_kit.e) aVar)).F0(q1());
                return;
            }
            if (aVar instanceof in.swiggy.android.widget.rxcards.kit.contracts.b) {
                ((in.swiggy.android.widget.rxcards.viewmodels.item.p) ((in.swiggy.android.widget.rxcards.kit.contracts.b) aVar)).I0(q1());
                return;
            }
            if (aVar instanceof in.swiggy.android.widget.rxcards.viewmodels.item.k) {
                ((in.swiggy.android.widget.rxcards.viewmodels.item.k) aVar).I0(q1());
                return;
            }
            if (aVar instanceof in.swiggy.android.widget.rxcards.kit.contracts.f) {
                in.swiggy.android.widget.rxcards.kit.contracts.f.z((in.swiggy.android.widget.rxcards.kit.contracts.f) aVar, q1());
                return;
            }
            if (aVar instanceof in.swiggy.android.widget.rxcards.viewmodels.a) {
                ((in.swiggy.android.listingkit.handlers.d) aVar).q();
                return;
            }
            if (aVar instanceof in.swiggy.android.mxn.grid.viewmodels.browsabililty.b) {
                in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b bVar5 = (in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b) aVar;
                AnalyticsData analyticsDataA = ((in.swiggy.android.mxn.grid.viewmodels.browsabililty.b) aVar).M0().a();
                bVar5.I0(analyticsDataA != null ? analyticsDataA.getExtraData() : null);
                return;
            }
            if (aVar instanceof in.swiggy.android.widget.item.meals.c) {
                u1(((in.swiggy.android.widget.item.meals.c) aVar).I0(), q1(), z);
                return;
            }
            if (aVar instanceof in.swiggy.android.mxn.feature.dynamicwidget.e) {
                u1((in.swiggy.android.mxn.feature.dynamicwidget.e) aVar, q1(), z);
                return;
            }
            if (aVar instanceof in.swiggy.android.widget.instamart.item.kit.interfaces.a) {
                androidx.compose.foundation.lazy.grid.l lVar = this.Z3;
                if (lVar == null || !lVar.g(this.C1)) {
                    ((in.swiggy.android.widget.instamart.item.kit.interfaces.a) aVar).q();
                    return;
                } else {
                    lVar.b(i2);
                    return;
                }
            }
            if (aVar instanceof in.swiggy.android.mxn.gifting.grid.viewmodel.items.c) {
                ((in.swiggy.android.mxn.gifting.grid.viewmodel.items.c) aVar).n();
                return;
            }
            if (aVar instanceof in.swiggy.android.mxn.grid.viewmodels.w) {
                ((in.swiggy.android.mxn.grid.viewmodels.w) aVar).n();
                return;
            }
            if (aVar instanceof in.swiggy.android.mxn.feature.home.textbox.b) {
                ((in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b) aVar).I0(q1());
                return;
            }
            if (aVar instanceof in.swiggy.android.listingkit.interfaces.s) {
                ((in.swiggy.android.listingkit.interfaces.s) aVar).n();
                return;
            }
            if (aVar instanceof in.swiggy.android.widget.rxcards.viewmodels.cta.b) {
                ((in.swiggy.android.widget.rxcards.viewmodels.cta.b) aVar).Q0(q1());
                return;
            }
            if (aVar instanceof in.swiggy.android.mxn.grid.viewmodels.a) {
                in.swiggy.android.mxn.grid.viewmodels.a aVar3 = (in.swiggy.android.mxn.grid.viewmodels.a) aVar;
                if (aVar3.K0().b) {
                    in.swiggy.android.mxn.grid.viewmodels.d dVar3 = (in.swiggy.android.mxn.grid.viewmodels.d) aVar3.F0().b;
                    if (dVar3 != null) {
                        dVar3.m(q1());
                        return;
                    }
                    return;
                }
                in.swiggy.android.mxn.grid.viewmodels.k kVar2 = (in.swiggy.android.mxn.grid.viewmodels.k) aVar3.I0().b;
                boolean z4 = this.E;
                if (z4 && ((!this.Z2 || !z4) && !z)) {
                    this.d3 = true;
                    return;
                }
                kVar2.getClass();
                kVar2.g0(aVar2 != null ? aVar2.b() : false);
                kVar2.I0(q1());
                ThirdPartyAdsTracker thirdPartyAdsTracker3 = kVar2.R0().getThirdPartyAdsTracker();
                if (thirdPartyAdsTracker3 == null || (pixelSeenImpressionUrl = thirdPartyAdsTracker3.getPixelSeenImpressionUrl()) == null) {
                    return;
                }
                in.swiggy.android.mxn_common.helpers.d dVar4 = this.K3;
                if (dVar4 != null) {
                    dVar4.c(pixelSeenImpressionUrl, kVar2.R0().getId(), kVar2.j());
                } else {
                    Intrinsics.l("thirdPartyAdsTrackerManager");
                    throw null;
                }
            }
        }
    }

    @Override // in.swiggy.android.commonsui.analytics.b
    public final void y(int i2) {
        LinkedHashMap linkedHashMapG;
        in.swiggy.android.commonsui.analytics.c cVar;
        LinkedHashMap linkedHashMapG2;
        in.swiggy.android.commonsui.analytics.c cVar2;
        x1(i2, true);
        String widgetId = this.f59351a.getWidgetId();
        Lazy lazy = this.Y3;
        in.swiggy.android.commonsui.analytics.d dVar = (in.swiggy.android.commonsui.analytics.d) lazy.getF87262a();
        Float fValueOf = null;
        Integer numValueOf = dVar != null ? Integer.valueOf(dVar.h()) : null;
        in.swiggy.android.commonsui.analytics.d dVar2 = (in.swiggy.android.commonsui.analytics.d) lazy.getF87262a();
        Float fValueOf2 = (dVar2 == null || (linkedHashMapG2 = dVar2.g()) == null || (cVar2 = (in.swiggy.android.commonsui.analytics.c) linkedHashMapG2.get(Integer.valueOf(i2))) == null) ? null : Float.valueOf(cVar2.a());
        in.swiggy.android.commonsui.analytics.d dVar3 = (in.swiggy.android.commonsui.analytics.d) lazy.getF87262a();
        if (dVar3 != null && (linkedHashMapG = dVar3.g()) != null && (cVar = (in.swiggy.android.commonsui.analytics.c) linkedHashMapG.get(Integer.valueOf(i2))) != null) {
            fValueOf = Float.valueOf(cVar.b());
        }
        StringBuilder sbN = androidx.compose.ui.unit.a.n(i2, "onImpression: ", " widgetId: ", widgetId, " state: ");
        sbN.append(numValueOf);
        sbN.append("hPerc: ");
        sbN.append(fValueOf2);
        sbN.append(" vPerc: ");
        sbN.append(fValueOf);
        in.swiggy.android.commons.utils.w.e("NativeGridViewModelV2", sbN.toString());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object y1(int i2, ContinuationImpl continuationImpl) {
        NativeGridViewModelV2$scrollAndResetObservables$1 nativeGridViewModelV2$scrollAndResetObservables$1;
        if (continuationImpl instanceof NativeGridViewModelV2$scrollAndResetObservables$1) {
            nativeGridViewModelV2$scrollAndResetObservables$1 = (NativeGridViewModelV2$scrollAndResetObservables$1) continuationImpl;
            int i3 = nativeGridViewModelV2$scrollAndResetObservables$1.f59429c;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                nativeGridViewModelV2$scrollAndResetObservables$1.f59429c = i3 - Integer.MIN_VALUE;
            } else {
                nativeGridViewModelV2$scrollAndResetObservables$1 = new NativeGridViewModelV2$scrollAndResetObservables$1(this, continuationImpl);
            }
        } else {
            nativeGridViewModelV2$scrollAndResetObservables$1 = new NativeGridViewModelV2$scrollAndResetObservables$1(this, continuationImpl);
        }
        Object obj = nativeGridViewModelV2$scrollAndResetObservables$1.f59428a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = nativeGridViewModelV2$scrollAndResetObservables$1.f59429c;
        ObservableInt observableInt = this.L;
        if (i4 == 0) {
            kotlin.l.b(obj);
            observableInt.f(i2);
            nativeGridViewModelV2$scrollAndResetObservables$1.f59429c = 1;
            if (kotlinx.coroutines.n.l(200L, nativeGridViewModelV2$scrollAndResetObservables$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        observableInt.f(-1);
        return Unit.f87273a;
    }

    public final void z1(GradientStyle gradientStyle, boolean z) {
        int iE = gradientStyle != null ? (int) in.swiggy.android.utils.k.e(gradientStyle.getHeight(), this.f59360k) : 0;
        if (z) {
            ObservableInt observableInt = this.r3;
            if (observableInt != null) {
                observableInt.f(iE);
            }
        } else {
            ObservableInt observableInt2 = this.s3;
            if (observableInt2 != null) {
                observableInt2.f(iE);
            }
        }
        List colors = gradientStyle != null ? gradientStyle.getColors() : null;
        Integer numValueOf = gradientStyle != null ? Integer.valueOf(gradientStyle.getAngle()) : null;
        ArrayList arrayList = new ArrayList();
        if (colors != null) {
            Iterator it = colors.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(in.swiggy.android.foodcartcommons.services.c.N((String) it.next(), 0)));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == 1) {
            arrayList.add(arrayList.get(0));
        }
        GradientDrawable gradientDrawable = new GradientDrawable(in.swiggy.android.listingkit.e.i(numValueOf != null ? numValueOf.intValue() : 270), CollectionsKt.D0(arrayList));
        gradientDrawable.setShape(0);
        LayerDrawable layerDrawable = new LayerDrawable(new GradientDrawable[]{gradientDrawable});
        if (z) {
            ObservableField observableField = this.t3;
            if (observableField != null) {
                observableField.f(layerDrawable);
                return;
            }
            return;
        }
        ObservableField observableField2 = this.u3;
        if (observableField2 != null) {
            observableField2.f(layerDrawable);
        }
    }

    public /* synthetic */ u(GridEntity gridEntity, in.swiggy.android.mvvm.e eVar, AnalyticsData analyticsData, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commonsui.view.fonts.d dVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, IFeatureFlags iFeatureFlags, dagger.b bVar, dagger.b bVar2, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.mndutils.interfaces.p pVar, io.reactivex.internal.disposables.a aVar2, in.swiggy.android.differentialapps.b bVar3, MutableLiveData mutableLiveData, in.swiggy.android.mxn.utils.extras.a aVar3, BusinessLine businessLine, ThemeType themeType, Function0 function0, HashMap map, HashMap map2, in.swiggy.android.viewmodelfactoryutils.b bVar4, int i2) {
        this(gridEntity, eVar, analyticsData, kVar, dVar, aVar, cVar, iFeatureFlags, bVar, bVar2, kVar2, pVar, aVar2, bVar3, mutableLiveData, aVar3, businessLine, themeType, (i2 & 524288) != 0 ? null : function0, (i2 & 1048576) != 0 ? null : map, map2, bVar4, ThemeCategories.THEME_DEFAULT);
    }
}
