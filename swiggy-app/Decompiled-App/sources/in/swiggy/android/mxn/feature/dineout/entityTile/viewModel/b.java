package in.swiggy.android.mxn.feature.dineout.entityTile.viewModel;

import com.google.android.exoplayer2.util.r;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.swiggy.android.dw.schema.model.v2.SystemTheme;
import com.swiggy.android.dw.schema.model.v2.g1;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.properties.i7;
import com.swiggy.android.dw.schema.properties.m7;
import com.swiggy.android.dw.schema.properties.t2;
import com.swiggy.android.dw.schema.properties.w6;
import com.swiggy.android.dw.schema.properties.x6;
import com.swiggy.android.dw.schema.properties.y6;
import com.swiggy.android.dw.schema.properties.z7;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileListingCardEntity;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileOverlay;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileV1;
import in.swiggy.android.tejas.commons.events.grid.model.TileMediaSectionV1;
import in.swiggy.android.tejas.commons.events.grid.model.TileTypeV1;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.RestaurantRibbon;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetLoadType;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import java.util.HashMap;
import java.util.List;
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
import kotlin.text.x;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b extends in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b implements in.swiggy.android.listingkit.interfaces.g, s, in.swiggy.android.listingkit.interfaces.d {
    public final EntityTileV1 A;
    public final String B;
    public final String C;
    public final String D;
    public final String E;
    public final int F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;
    public final Lazy J;
    public final Lazy K;
    public final in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a L;
    public final in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a M;
    public final Lazy N;
    public final Lazy O;
    public final Lazy P;
    public final boolean Q;
    public boolean R;
    public final String S;
    public final HashMap T;
    public final Lazy U;
    public in.swiggy.android.mxn.feature.dynamicwidget.e V;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final EntityTileListingCardEntity f58518k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f58519l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f58520m;
    public final int n;
    public final CornerRadius o;
    public final BusinessLine p;
    public in.swiggy.android.dynamicwidget.common.theme.d q;
    public dagger.b r;
    public in.swiggy.android.commonsui.utils.dls.j s;
    public in.swiggy.android.commonsui.utils.dls.i t;
    public in.swiggy.android.mvvm.services.k u;
    public in.swiggy.android.commons.utils.contextservice.c v;
    public in.swiggy.android.listingkit.interfaces.k w;
    public d0 x;
    public final io.reactivex.disposables.a y;
    public in.swiggy.android.listingkit.handlers.a z;

    /* JADX WARN: Illegal instructions before constructor call */
    public b(EntityTileListingCardEntity entityTileListingCardEntity, int i2, int i3, int i4, CornerRadius cornerRadius, BusinessLine businessLine, String str, in.swiggy.android.analytics.interfaces.a aVar) {
        List<Media> mediaList;
        Media media;
        List<Media> mediaList2;
        Media media2;
        String url;
        List<Media> mediaList3;
        Media media3;
        EntityTileOverlay overlay;
        RestaurantRibbon ribbon;
        String screenName;
        entityTileListingCardEntity.getClass();
        businessLine.getClass();
        str.getClass();
        aVar.getClass();
        AnalyticsData analyticsInfo = entityTileListingCardEntity.getData().getAnalyticsInfo();
        String id = null;
        String impressionObjectName = analyticsInfo != null ? analyticsInfo.getImpressionObjectName() : null;
        String str2 = "";
        String str3 = impressionObjectName == null ? "" : impressionObjectName;
        AnalyticsData analyticsInfo2 = entityTileListingCardEntity.getData().getAnalyticsInfo();
        String value = analyticsInfo2 != null ? analyticsInfo2.getValue() : null;
        String str4 = value == null ? "" : value;
        AnalyticsData analyticsInfo3 = entityTileListingCardEntity.getData().getAnalyticsInfo();
        String context = analyticsInfo3 != null ? analyticsInfo3.getContext() : null;
        String str5 = context == null ? "" : context;
        AnalyticsData analyticsInfo4 = entityTileListingCardEntity.getData().getAnalyticsInfo();
        String clickObjectName = analyticsInfo4 != null ? analyticsInfo4.getClickObjectName() : null;
        clickObjectName = (clickObjectName == null || StringsKt.T(clickObjectName)) ? null : clickObjectName;
        String str6 = clickObjectName == null ? "click-item" : clickObjectName;
        AnalyticsData analyticsInfo5 = entityTileListingCardEntity.getData().getAnalyticsInfo();
        String value2 = analyticsInfo5 != null ? analyticsInfo5.getValue() : null;
        String str7 = value2 == null ? "" : value2;
        AnalyticsData analyticsInfo6 = entityTileListingCardEntity.getData().getAnalyticsInfo();
        String context2 = analyticsInfo6 != null ? analyticsInfo6.getContext() : null;
        super(aVar, str3, str4, str5, str6, str7, context2 == null ? "" : context2, i4);
        this.f58518k = entityTileListingCardEntity;
        this.f58519l = i2;
        this.f58520m = i3;
        this.n = i4;
        this.o = cornerRadius;
        this.p = businessLine;
        this.y = new io.reactivex.disposables.a();
        EntityTileV1 data = entityTileListingCardEntity.getData();
        this.A = data;
        AnalyticsData analyticsInfo7 = data.getAnalyticsInfo();
        this.B = (analyticsInfo7 == null || (screenName = analyticsInfo7.getScreenName()) == null) ? str : screenName;
        this.C = "";
        this.D = "";
        this.E = "";
        this.F = i4;
        final int i5 = 0;
        this.G = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Integer numValueOf;
                int i6 = i5;
                float fN = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                b bVar = this.b;
                switch (i6) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVarP0 = bVar.P0();
                        DimensionType dimensionType = DimensionType.TYPE_RELATIVE;
                        return new in.swiggy.android.listingkit.utils.c(cVarP0, new Dimension(dimensionType, 1.0f, DimensionReference.RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH), new Dimension(dimensionType, 1.3f, DimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH), new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 24.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112);
                    case 1:
                        int i7 = bVar.f58519l;
                        numValueOf = i7 > 0 ? Integer.valueOf(i7) : null;
                        return Integer.valueOf(numValueOf != null ? numValueOf.intValue() : bVar.Q0().d());
                    case 2:
                        int i8 = bVar.f58520m;
                        numValueOf = i8 > 0 ? Integer.valueOf(i8) : null;
                        return Integer.valueOf(numValueOf != null ? numValueOf.intValue() : bVar.Q0().c());
                    case 3:
                        if (bVar.f58520m <= 0) {
                            fN = bVar.U0().n(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp);
                        }
                        return Float.valueOf(fN);
                    case 4:
                        if (bVar.f58520m <= 0) {
                            fN = bVar.U0().n(in.swiggy.dls.componentkit.e.dls_ck_dimen_24dp);
                        }
                        return Float.valueOf(fN);
                    case 5:
                        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                        CornerRadius cornerRadius2 = bVar.o;
                        if (cornerRadius2 != null) {
                            mVar.d(bVar.M0(Float.valueOf(cornerRadius2.getBottomLeft())));
                            mVar.f(bVar.M0(Float.valueOf(cornerRadius2.getBottomRight())));
                            mVar.h(bVar.M0(Float.valueOf(cornerRadius2.getTopLeft())));
                            mVar.j(bVar.M0(Float.valueOf(cornerRadius2.getTopRight())), 0);
                        } else {
                            mVar.c(bVar.U0().n(bVar.A.getTileType() == TileTypeV1.TILE_TYPE_EVENTS_SMALL ? in.swiggy.android.commonsui.ui.g.dimen_16dp : in.swiggy.android.commonsui.ui.g.dimen_24dp));
                        }
                        return mVar.a();
                    case 6:
                        return bVar.U0().f(in.swiggy.dls.componentkit.f.dls_ck_events_placeholder);
                    case 7:
                        d0 d0Var = bVar.x;
                        if (d0Var != null) {
                            return Integer.valueOf(in.swiggy.android.menu.header.s.w(d0Var.e(bVar.p, null, bVar.B)) ? in.swiggy.dls.componentkit.f.dls_ck_events_placeholder_dark : in.swiggy.dls.componentkit.f.dls_ck_events_placeholder);
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar = bVar.s;
                        if (jVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar, bVar.p, null, null, false, false, 1022).a(bVar.S, (int) (((double) bVar.T0()) * 1.33d), bVar.T0(), bVar.T);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                }
            }
        });
        final int i6 = 1;
        this.H = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Integer numValueOf;
                int i7 = i6;
                float fN = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                b bVar = this.b;
                switch (i7) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVarP0 = bVar.P0();
                        DimensionType dimensionType = DimensionType.TYPE_RELATIVE;
                        return new in.swiggy.android.listingkit.utils.c(cVarP0, new Dimension(dimensionType, 1.0f, DimensionReference.RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH), new Dimension(dimensionType, 1.3f, DimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH), new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 24.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112);
                    case 1:
                        int i8 = bVar.f58519l;
                        numValueOf = i8 > 0 ? Integer.valueOf(i8) : null;
                        return Integer.valueOf(numValueOf != null ? numValueOf.intValue() : bVar.Q0().d());
                    case 2:
                        int i9 = bVar.f58520m;
                        numValueOf = i9 > 0 ? Integer.valueOf(i9) : null;
                        return Integer.valueOf(numValueOf != null ? numValueOf.intValue() : bVar.Q0().c());
                    case 3:
                        if (bVar.f58520m <= 0) {
                            fN = bVar.U0().n(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp);
                        }
                        return Float.valueOf(fN);
                    case 4:
                        if (bVar.f58520m <= 0) {
                            fN = bVar.U0().n(in.swiggy.dls.componentkit.e.dls_ck_dimen_24dp);
                        }
                        return Float.valueOf(fN);
                    case 5:
                        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                        CornerRadius cornerRadius2 = bVar.o;
                        if (cornerRadius2 != null) {
                            mVar.d(bVar.M0(Float.valueOf(cornerRadius2.getBottomLeft())));
                            mVar.f(bVar.M0(Float.valueOf(cornerRadius2.getBottomRight())));
                            mVar.h(bVar.M0(Float.valueOf(cornerRadius2.getTopLeft())));
                            mVar.j(bVar.M0(Float.valueOf(cornerRadius2.getTopRight())), 0);
                        } else {
                            mVar.c(bVar.U0().n(bVar.A.getTileType() == TileTypeV1.TILE_TYPE_EVENTS_SMALL ? in.swiggy.android.commonsui.ui.g.dimen_16dp : in.swiggy.android.commonsui.ui.g.dimen_24dp));
                        }
                        return mVar.a();
                    case 6:
                        return bVar.U0().f(in.swiggy.dls.componentkit.f.dls_ck_events_placeholder);
                    case 7:
                        d0 d0Var = bVar.x;
                        if (d0Var != null) {
                            return Integer.valueOf(in.swiggy.android.menu.header.s.w(d0Var.e(bVar.p, null, bVar.B)) ? in.swiggy.dls.componentkit.f.dls_ck_events_placeholder_dark : in.swiggy.dls.componentkit.f.dls_ck_events_placeholder);
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar = bVar.s;
                        if (jVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar, bVar.p, null, null, false, false, 1022).a(bVar.S, (int) (((double) bVar.T0()) * 1.33d), bVar.T0(), bVar.T);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                }
            }
        });
        final int i7 = 2;
        this.I = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Integer numValueOf;
                int i8 = i7;
                float fN = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                b bVar = this.b;
                switch (i8) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVarP0 = bVar.P0();
                        DimensionType dimensionType = DimensionType.TYPE_RELATIVE;
                        return new in.swiggy.android.listingkit.utils.c(cVarP0, new Dimension(dimensionType, 1.0f, DimensionReference.RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH), new Dimension(dimensionType, 1.3f, DimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH), new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 24.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112);
                    case 1:
                        int i9 = bVar.f58519l;
                        numValueOf = i9 > 0 ? Integer.valueOf(i9) : null;
                        return Integer.valueOf(numValueOf != null ? numValueOf.intValue() : bVar.Q0().d());
                    case 2:
                        int i10 = bVar.f58520m;
                        numValueOf = i10 > 0 ? Integer.valueOf(i10) : null;
                        return Integer.valueOf(numValueOf != null ? numValueOf.intValue() : bVar.Q0().c());
                    case 3:
                        if (bVar.f58520m <= 0) {
                            fN = bVar.U0().n(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp);
                        }
                        return Float.valueOf(fN);
                    case 4:
                        if (bVar.f58520m <= 0) {
                            fN = bVar.U0().n(in.swiggy.dls.componentkit.e.dls_ck_dimen_24dp);
                        }
                        return Float.valueOf(fN);
                    case 5:
                        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                        CornerRadius cornerRadius2 = bVar.o;
                        if (cornerRadius2 != null) {
                            mVar.d(bVar.M0(Float.valueOf(cornerRadius2.getBottomLeft())));
                            mVar.f(bVar.M0(Float.valueOf(cornerRadius2.getBottomRight())));
                            mVar.h(bVar.M0(Float.valueOf(cornerRadius2.getTopLeft())));
                            mVar.j(bVar.M0(Float.valueOf(cornerRadius2.getTopRight())), 0);
                        } else {
                            mVar.c(bVar.U0().n(bVar.A.getTileType() == TileTypeV1.TILE_TYPE_EVENTS_SMALL ? in.swiggy.android.commonsui.ui.g.dimen_16dp : in.swiggy.android.commonsui.ui.g.dimen_24dp));
                        }
                        return mVar.a();
                    case 6:
                        return bVar.U0().f(in.swiggy.dls.componentkit.f.dls_ck_events_placeholder);
                    case 7:
                        d0 d0Var = bVar.x;
                        if (d0Var != null) {
                            return Integer.valueOf(in.swiggy.android.menu.header.s.w(d0Var.e(bVar.p, null, bVar.B)) ? in.swiggy.dls.componentkit.f.dls_ck_events_placeholder_dark : in.swiggy.dls.componentkit.f.dls_ck_events_placeholder);
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar = bVar.s;
                        if (jVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar, bVar.p, null, null, false, false, 1022).a(bVar.S, (int) (((double) bVar.T0()) * 1.33d), bVar.T0(), bVar.T);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                }
            }
        });
        final int i8 = 3;
        this.J = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Integer numValueOf;
                int i9 = i8;
                float fN = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                b bVar = this.b;
                switch (i9) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVarP0 = bVar.P0();
                        DimensionType dimensionType = DimensionType.TYPE_RELATIVE;
                        return new in.swiggy.android.listingkit.utils.c(cVarP0, new Dimension(dimensionType, 1.0f, DimensionReference.RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH), new Dimension(dimensionType, 1.3f, DimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH), new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 24.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112);
                    case 1:
                        int i10 = bVar.f58519l;
                        numValueOf = i10 > 0 ? Integer.valueOf(i10) : null;
                        return Integer.valueOf(numValueOf != null ? numValueOf.intValue() : bVar.Q0().d());
                    case 2:
                        int i11 = bVar.f58520m;
                        numValueOf = i11 > 0 ? Integer.valueOf(i11) : null;
                        return Integer.valueOf(numValueOf != null ? numValueOf.intValue() : bVar.Q0().c());
                    case 3:
                        if (bVar.f58520m <= 0) {
                            fN = bVar.U0().n(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp);
                        }
                        return Float.valueOf(fN);
                    case 4:
                        if (bVar.f58520m <= 0) {
                            fN = bVar.U0().n(in.swiggy.dls.componentkit.e.dls_ck_dimen_24dp);
                        }
                        return Float.valueOf(fN);
                    case 5:
                        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                        CornerRadius cornerRadius2 = bVar.o;
                        if (cornerRadius2 != null) {
                            mVar.d(bVar.M0(Float.valueOf(cornerRadius2.getBottomLeft())));
                            mVar.f(bVar.M0(Float.valueOf(cornerRadius2.getBottomRight())));
                            mVar.h(bVar.M0(Float.valueOf(cornerRadius2.getTopLeft())));
                            mVar.j(bVar.M0(Float.valueOf(cornerRadius2.getTopRight())), 0);
                        } else {
                            mVar.c(bVar.U0().n(bVar.A.getTileType() == TileTypeV1.TILE_TYPE_EVENTS_SMALL ? in.swiggy.android.commonsui.ui.g.dimen_16dp : in.swiggy.android.commonsui.ui.g.dimen_24dp));
                        }
                        return mVar.a();
                    case 6:
                        return bVar.U0().f(in.swiggy.dls.componentkit.f.dls_ck_events_placeholder);
                    case 7:
                        d0 d0Var = bVar.x;
                        if (d0Var != null) {
                            return Integer.valueOf(in.swiggy.android.menu.header.s.w(d0Var.e(bVar.p, null, bVar.B)) ? in.swiggy.dls.componentkit.f.dls_ck_events_placeholder_dark : in.swiggy.dls.componentkit.f.dls_ck_events_placeholder);
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar = bVar.s;
                        if (jVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar, bVar.p, null, null, false, false, 1022).a(bVar.S, (int) (((double) bVar.T0()) * 1.33d), bVar.T0(), bVar.T);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                }
            }
        });
        final int i9 = 4;
        this.K = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Integer numValueOf;
                int i10 = i9;
                float fN = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                b bVar = this.b;
                switch (i10) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVarP0 = bVar.P0();
                        DimensionType dimensionType = DimensionType.TYPE_RELATIVE;
                        return new in.swiggy.android.listingkit.utils.c(cVarP0, new Dimension(dimensionType, 1.0f, DimensionReference.RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH), new Dimension(dimensionType, 1.3f, DimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH), new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 24.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112);
                    case 1:
                        int i11 = bVar.f58519l;
                        numValueOf = i11 > 0 ? Integer.valueOf(i11) : null;
                        return Integer.valueOf(numValueOf != null ? numValueOf.intValue() : bVar.Q0().d());
                    case 2:
                        int i12 = bVar.f58520m;
                        numValueOf = i12 > 0 ? Integer.valueOf(i12) : null;
                        return Integer.valueOf(numValueOf != null ? numValueOf.intValue() : bVar.Q0().c());
                    case 3:
                        if (bVar.f58520m <= 0) {
                            fN = bVar.U0().n(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp);
                        }
                        return Float.valueOf(fN);
                    case 4:
                        if (bVar.f58520m <= 0) {
                            fN = bVar.U0().n(in.swiggy.dls.componentkit.e.dls_ck_dimen_24dp);
                        }
                        return Float.valueOf(fN);
                    case 5:
                        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                        CornerRadius cornerRadius2 = bVar.o;
                        if (cornerRadius2 != null) {
                            mVar.d(bVar.M0(Float.valueOf(cornerRadius2.getBottomLeft())));
                            mVar.f(bVar.M0(Float.valueOf(cornerRadius2.getBottomRight())));
                            mVar.h(bVar.M0(Float.valueOf(cornerRadius2.getTopLeft())));
                            mVar.j(bVar.M0(Float.valueOf(cornerRadius2.getTopRight())), 0);
                        } else {
                            mVar.c(bVar.U0().n(bVar.A.getTileType() == TileTypeV1.TILE_TYPE_EVENTS_SMALL ? in.swiggy.android.commonsui.ui.g.dimen_16dp : in.swiggy.android.commonsui.ui.g.dimen_24dp));
                        }
                        return mVar.a();
                    case 6:
                        return bVar.U0().f(in.swiggy.dls.componentkit.f.dls_ck_events_placeholder);
                    case 7:
                        d0 d0Var = bVar.x;
                        if (d0Var != null) {
                            return Integer.valueOf(in.swiggy.android.menu.header.s.w(d0Var.e(bVar.p, null, bVar.B)) ? in.swiggy.dls.componentkit.f.dls_ck_events_placeholder_dark : in.swiggy.dls.componentkit.f.dls_ck_events_placeholder);
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar = bVar.s;
                        if (jVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar, bVar.p, null, null, false, false, 1022).a(bVar.S, (int) (((double) bVar.T0()) * 1.33d), bVar.T0(), bVar.T);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                }
            }
        });
        in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a aVar2 = new in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a((String) null, (TextColor) null, (String) null, (List) null, 0, (String) null, (in.swiggy.android.dls.imageloading.e) null, 192);
        this.L = aVar2;
        TileMediaSectionV1 tileMediaSection = data.getTileMediaSection();
        if (tileMediaSection != null && (overlay = tileMediaSection.getOverlay()) != null && (ribbon = overlay.getRibbon()) != null) {
            String text = ribbon.getText();
            String textColour = ribbon.getTextColour();
            aVar2 = new in.swiggy.dls.componentkit.dineout.restaurantlisting.datamodels.a(text, (textColour == null || StringsKt.T(textColour)) ? null : in.swiggy.android.dlsutils.e.c(textColour, "text_color_high_emphasis"), ribbon.getBgColour(), ribbon.getGradientColors(), ribbon.getGradientAngle(), ribbon.getImageId(), (in.swiggy.android.dls.imageloading.e) null, 192);
        }
        this.M = aVar2;
        final int i10 = 5;
        this.N = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Integer numValueOf;
                int i11 = i10;
                float fN = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                b bVar = this.b;
                switch (i11) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVarP0 = bVar.P0();
                        DimensionType dimensionType = DimensionType.TYPE_RELATIVE;
                        return new in.swiggy.android.listingkit.utils.c(cVarP0, new Dimension(dimensionType, 1.0f, DimensionReference.RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH), new Dimension(dimensionType, 1.3f, DimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH), new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 24.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112);
                    case 1:
                        int i12 = bVar.f58519l;
                        numValueOf = i12 > 0 ? Integer.valueOf(i12) : null;
                        return Integer.valueOf(numValueOf != null ? numValueOf.intValue() : bVar.Q0().d());
                    case 2:
                        int i13 = bVar.f58520m;
                        numValueOf = i13 > 0 ? Integer.valueOf(i13) : null;
                        return Integer.valueOf(numValueOf != null ? numValueOf.intValue() : bVar.Q0().c());
                    case 3:
                        if (bVar.f58520m <= 0) {
                            fN = bVar.U0().n(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp);
                        }
                        return Float.valueOf(fN);
                    case 4:
                        if (bVar.f58520m <= 0) {
                            fN = bVar.U0().n(in.swiggy.dls.componentkit.e.dls_ck_dimen_24dp);
                        }
                        return Float.valueOf(fN);
                    case 5:
                        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                        CornerRadius cornerRadius2 = bVar.o;
                        if (cornerRadius2 != null) {
                            mVar.d(bVar.M0(Float.valueOf(cornerRadius2.getBottomLeft())));
                            mVar.f(bVar.M0(Float.valueOf(cornerRadius2.getBottomRight())));
                            mVar.h(bVar.M0(Float.valueOf(cornerRadius2.getTopLeft())));
                            mVar.j(bVar.M0(Float.valueOf(cornerRadius2.getTopRight())), 0);
                        } else {
                            mVar.c(bVar.U0().n(bVar.A.getTileType() == TileTypeV1.TILE_TYPE_EVENTS_SMALL ? in.swiggy.android.commonsui.ui.g.dimen_16dp : in.swiggy.android.commonsui.ui.g.dimen_24dp));
                        }
                        return mVar.a();
                    case 6:
                        return bVar.U0().f(in.swiggy.dls.componentkit.f.dls_ck_events_placeholder);
                    case 7:
                        d0 d0Var = bVar.x;
                        if (d0Var != null) {
                            return Integer.valueOf(in.swiggy.android.menu.header.s.w(d0Var.e(bVar.p, null, bVar.B)) ? in.swiggy.dls.componentkit.f.dls_ck_events_placeholder_dark : in.swiggy.dls.componentkit.f.dls_ck_events_placeholder);
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar = bVar.s;
                        if (jVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar, bVar.p, null, null, false, false, 1022).a(bVar.S, (int) (((double) bVar.T0()) * 1.33d), bVar.T0(), bVar.T);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                }
            }
        });
        final int i11 = 6;
        this.O = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Integer numValueOf;
                int i12 = i11;
                float fN = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                b bVar = this.b;
                switch (i12) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVarP0 = bVar.P0();
                        DimensionType dimensionType = DimensionType.TYPE_RELATIVE;
                        return new in.swiggy.android.listingkit.utils.c(cVarP0, new Dimension(dimensionType, 1.0f, DimensionReference.RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH), new Dimension(dimensionType, 1.3f, DimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH), new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 24.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112);
                    case 1:
                        int i13 = bVar.f58519l;
                        numValueOf = i13 > 0 ? Integer.valueOf(i13) : null;
                        return Integer.valueOf(numValueOf != null ? numValueOf.intValue() : bVar.Q0().d());
                    case 2:
                        int i14 = bVar.f58520m;
                        numValueOf = i14 > 0 ? Integer.valueOf(i14) : null;
                        return Integer.valueOf(numValueOf != null ? numValueOf.intValue() : bVar.Q0().c());
                    case 3:
                        if (bVar.f58520m <= 0) {
                            fN = bVar.U0().n(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp);
                        }
                        return Float.valueOf(fN);
                    case 4:
                        if (bVar.f58520m <= 0) {
                            fN = bVar.U0().n(in.swiggy.dls.componentkit.e.dls_ck_dimen_24dp);
                        }
                        return Float.valueOf(fN);
                    case 5:
                        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                        CornerRadius cornerRadius2 = bVar.o;
                        if (cornerRadius2 != null) {
                            mVar.d(bVar.M0(Float.valueOf(cornerRadius2.getBottomLeft())));
                            mVar.f(bVar.M0(Float.valueOf(cornerRadius2.getBottomRight())));
                            mVar.h(bVar.M0(Float.valueOf(cornerRadius2.getTopLeft())));
                            mVar.j(bVar.M0(Float.valueOf(cornerRadius2.getTopRight())), 0);
                        } else {
                            mVar.c(bVar.U0().n(bVar.A.getTileType() == TileTypeV1.TILE_TYPE_EVENTS_SMALL ? in.swiggy.android.commonsui.ui.g.dimen_16dp : in.swiggy.android.commonsui.ui.g.dimen_24dp));
                        }
                        return mVar.a();
                    case 6:
                        return bVar.U0().f(in.swiggy.dls.componentkit.f.dls_ck_events_placeholder);
                    case 7:
                        d0 d0Var = bVar.x;
                        if (d0Var != null) {
                            return Integer.valueOf(in.swiggy.android.menu.header.s.w(d0Var.e(bVar.p, null, bVar.B)) ? in.swiggy.dls.componentkit.f.dls_ck_events_placeholder_dark : in.swiggy.dls.componentkit.f.dls_ck_events_placeholder);
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar = bVar.s;
                        if (jVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar, bVar.p, null, null, false, false, 1022).a(bVar.S, (int) (((double) bVar.T0()) * 1.33d), bVar.T0(), bVar.T);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                }
            }
        });
        final int i12 = 7;
        this.P = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Integer numValueOf;
                int i13 = i12;
                float fN = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                b bVar = this.b;
                switch (i13) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVarP0 = bVar.P0();
                        DimensionType dimensionType = DimensionType.TYPE_RELATIVE;
                        return new in.swiggy.android.listingkit.utils.c(cVarP0, new Dimension(dimensionType, 1.0f, DimensionReference.RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH), new Dimension(dimensionType, 1.3f, DimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH), new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 24.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112);
                    case 1:
                        int i14 = bVar.f58519l;
                        numValueOf = i14 > 0 ? Integer.valueOf(i14) : null;
                        return Integer.valueOf(numValueOf != null ? numValueOf.intValue() : bVar.Q0().d());
                    case 2:
                        int i15 = bVar.f58520m;
                        numValueOf = i15 > 0 ? Integer.valueOf(i15) : null;
                        return Integer.valueOf(numValueOf != null ? numValueOf.intValue() : bVar.Q0().c());
                    case 3:
                        if (bVar.f58520m <= 0) {
                            fN = bVar.U0().n(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp);
                        }
                        return Float.valueOf(fN);
                    case 4:
                        if (bVar.f58520m <= 0) {
                            fN = bVar.U0().n(in.swiggy.dls.componentkit.e.dls_ck_dimen_24dp);
                        }
                        return Float.valueOf(fN);
                    case 5:
                        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                        CornerRadius cornerRadius2 = bVar.o;
                        if (cornerRadius2 != null) {
                            mVar.d(bVar.M0(Float.valueOf(cornerRadius2.getBottomLeft())));
                            mVar.f(bVar.M0(Float.valueOf(cornerRadius2.getBottomRight())));
                            mVar.h(bVar.M0(Float.valueOf(cornerRadius2.getTopLeft())));
                            mVar.j(bVar.M0(Float.valueOf(cornerRadius2.getTopRight())), 0);
                        } else {
                            mVar.c(bVar.U0().n(bVar.A.getTileType() == TileTypeV1.TILE_TYPE_EVENTS_SMALL ? in.swiggy.android.commonsui.ui.g.dimen_16dp : in.swiggy.android.commonsui.ui.g.dimen_24dp));
                        }
                        return mVar.a();
                    case 6:
                        return bVar.U0().f(in.swiggy.dls.componentkit.f.dls_ck_events_placeholder);
                    case 7:
                        d0 d0Var = bVar.x;
                        if (d0Var != null) {
                            return Integer.valueOf(in.swiggy.android.menu.header.s.w(d0Var.e(bVar.p, null, bVar.B)) ? in.swiggy.dls.componentkit.f.dls_ck_events_placeholder_dark : in.swiggy.dls.componentkit.f.dls_ck_events_placeholder);
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar = bVar.s;
                        if (jVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar, bVar.p, null, null, false, false, 1022).a(bVar.S, (int) (((double) bVar.T0()) * 1.33d), bVar.T0(), bVar.T);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                }
            }
        });
        TileMediaSectionV1 tileMediaSection2 = data.getTileMediaSection();
        this.Q = x.q((tileMediaSection2 == null || (mediaList3 = tileMediaSection2.getMediaList()) == null || (media3 = (Media) CollectionsKt.firstOrNull(mediaList3)) == null) ? null : media3.getType(), CardContainer.SubTypes.SUBTYPE_MEDIA_VIDEO, true);
        TileMediaSectionV1 tileMediaSection3 = data.getTileMediaSection();
        if (tileMediaSection3 != null && (mediaList2 = tileMediaSection3.getMediaList()) != null && (media2 = (Media) CollectionsKt.firstOrNull(mediaList2)) != null && (url = media2.getUrl()) != null) {
            str2 = url;
        }
        this.S = str2;
        TileMediaSectionV1 tileMediaSection4 = data.getTileMediaSection();
        if (tileMediaSection4 != null && (mediaList = tileMediaSection4.getMediaList()) != null && (media = (Media) CollectionsKt.firstOrNull(mediaList)) != null) {
            id = media.getId();
        }
        this.T = p0.e(new Pair("id", id));
        final int i13 = 8;
        this.U = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Integer numValueOf;
                int i14 = i13;
                float fN = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                b bVar = this.b;
                switch (i14) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVarP0 = bVar.P0();
                        DimensionType dimensionType = DimensionType.TYPE_RELATIVE;
                        return new in.swiggy.android.listingkit.utils.c(cVarP0, new Dimension(dimensionType, 1.0f, DimensionReference.RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH), new Dimension(dimensionType, 1.3f, DimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH), new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 24.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112);
                    case 1:
                        int i15 = bVar.f58519l;
                        numValueOf = i15 > 0 ? Integer.valueOf(i15) : null;
                        return Integer.valueOf(numValueOf != null ? numValueOf.intValue() : bVar.Q0().d());
                    case 2:
                        int i16 = bVar.f58520m;
                        numValueOf = i16 > 0 ? Integer.valueOf(i16) : null;
                        return Integer.valueOf(numValueOf != null ? numValueOf.intValue() : bVar.Q0().c());
                    case 3:
                        if (bVar.f58520m <= 0) {
                            fN = bVar.U0().n(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp);
                        }
                        return Float.valueOf(fN);
                    case 4:
                        if (bVar.f58520m <= 0) {
                            fN = bVar.U0().n(in.swiggy.dls.componentkit.e.dls_ck_dimen_24dp);
                        }
                        return Float.valueOf(fN);
                    case 5:
                        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                        CornerRadius cornerRadius2 = bVar.o;
                        if (cornerRadius2 != null) {
                            mVar.d(bVar.M0(Float.valueOf(cornerRadius2.getBottomLeft())));
                            mVar.f(bVar.M0(Float.valueOf(cornerRadius2.getBottomRight())));
                            mVar.h(bVar.M0(Float.valueOf(cornerRadius2.getTopLeft())));
                            mVar.j(bVar.M0(Float.valueOf(cornerRadius2.getTopRight())), 0);
                        } else {
                            mVar.c(bVar.U0().n(bVar.A.getTileType() == TileTypeV1.TILE_TYPE_EVENTS_SMALL ? in.swiggy.android.commonsui.ui.g.dimen_16dp : in.swiggy.android.commonsui.ui.g.dimen_24dp));
                        }
                        return mVar.a();
                    case 6:
                        return bVar.U0().f(in.swiggy.dls.componentkit.f.dls_ck_events_placeholder);
                    case 7:
                        d0 d0Var = bVar.x;
                        if (d0Var != null) {
                            return Integer.valueOf(in.swiggy.android.menu.header.s.w(d0Var.e(bVar.p, null, bVar.B)) ? in.swiggy.dls.componentkit.f.dls_ck_events_placeholder_dark : in.swiggy.dls.componentkit.f.dls_ck_events_placeholder);
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar = bVar.s;
                        if (jVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar, bVar.p, null, null, false, false, 1022).a(bVar.S, (int) (((double) bVar.T0()) * 1.33d), bVar.T0(), bVar.T);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                }
            }
        });
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return Integer.valueOf(this.F);
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return this.C;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return this.E;
    }

    public final float M0(Float f2) {
        return com.google.android.play.core.appupdate.b.Q(f2.floatValue(), ((in.swiggy.android.commons.utils.contextservice.b) P0()).f31949a);
    }

    public final in.swiggy.android.commons.utils.contextservice.c P0() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.v;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final in.swiggy.android.listingkit.utils.c Q0() {
        return (in.swiggy.android.listingkit.utils.c) this.G.getF87262a();
    }

    public final int R0() {
        return X0(((Number) this.H.getF87262a()).intValue(), ((Number) this.I.getF87262a()).intValue(), T0());
    }

    public final int T0() {
        return Y0(((Number) this.H.getF87262a()).intValue());
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return null;
    }

    public final in.swiggy.android.mvvm.services.k U0() {
        in.swiggy.android.mvvm.services.k kVar = this.u;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final void V0() {
        String string;
        this.R = !this.R;
        try {
            JSONObject jSONObject = new JSONObject(this.f69575g);
            jSONObject.put("mutePostClickStatus", !this.R ? 1 : 0);
            jSONObject.remove("muteStatus");
            string = JSONObjectInstrumentation.toString(jSONObject);
        } catch (Exception unused) {
            string = null;
        }
        String str = this.f69574f;
        if (str == null) {
            str = "-";
        }
        String str2 = str;
        int i2 = this.n + 1;
        AnalyticsData analyticsInfo = this.A.getAnalyticsInfo();
        this.f69570a.d(this.f69570a.s(this.B, "do-event-mute-click", str2, i2, string, analyticsInfo != null ? analyticsInfo.getExtraData() : null));
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final /* bridge */ /* synthetic */ Integer W0() {
        return null;
    }

    public int X0(int i2, int i3, int i4) {
        return i3;
    }

    public int Y0(int i2) {
        return i2;
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
    }

    public final void a1(boolean z) {
        int i2 = z ? 100 : 0;
        in.swiggy.android.mxn.feature.dynamicwidget.e eVar = this.V;
        if (eVar != null) {
            eVar.e(i2);
        }
        in.swiggy.android.mxn.feature.dynamicwidget.e eVar2 = this.V;
        if (eVar2 != null) {
            eVar2.C1(z);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        if (i2 < 50) {
            a1(false);
        } else {
            a1(true);
        }
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return Integer.valueOf(this.n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public void init() {
        VideoCard videoCard;
        List<Media> mediaList;
        Media media;
        if (this.Q) {
            TileMediaSectionV1 tileMediaSection = this.A.getTileMediaSection();
            if (tileMediaSection == null || (mediaList = tileMediaSection.getMediaList()) == null || (media = (Media) CollectionsKt.firstOrNull(mediaList)) == null || (videoCard = media.getVideoCardInfo()) == null) {
                videoCard = new VideoCard("", "", "", null, false, false, false, null, 0, false, null, null, null, false, null, null, null, null, null, null, 1048568, null);
            }
            this.R = videoCard.getMute();
            in.swiggy.android.dynamicwidget.common.theme.d dVar = this.q;
            Map map = null;
            if (dVar == null) {
                Intrinsics.l("dynamicWidgetThemeResolver");
                throw null;
            }
            d0 d0Var = this.x;
            if (d0Var == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            in.swiggy.android.dynamicwidget.common.theme.b bVarB = dVar.b(d0Var.e(this.p, null, this.B));
            r rVar = bVarB.f47581a;
            SystemTheme systemTheme = bVarB.b;
            DynamicWidgetLoadType.CDN cdn = DynamicWidgetLoadType.CDN.INSTANCE;
            String id = videoCard.getId();
            i7 i7Var = new i7(this.S, null, null, true);
            t2 t2Var = new t2(30, videoCard.getThumbnail(), map);
            boolean mute = videoCard.getMute();
            y6 y6Var = videoCard.getRepeat() ? w6.INSTANCE : x6.INSTANCE;
            z7 z7Var = z7.INSTANCE;
            boolean z = false;
            FrequencyCapping frequencyCapping = null;
            boolean z2 = false;
            Object[] objArr = 0 == true ? 1 : 0;
            in.swiggy.android.mxn.feature.dynamicwidget.e eVar = new in.swiggy.android.mxn.feature.dynamicwidget.e(new DynamicCreativeConfig(new DynamicWidgetConfig("", cdn, "https://dineout-media-assets.swiggy.com/dineout/json/events/entity_tile.json", o0.b(new Pair("video-player-view", new g1(id, new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z7Var, z7Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097139), i7Var, t2Var, y6Var, new m7(false, false), new m7(videoCard.getShowVideoMuteButton(), false), new m7(false, false), mute, 14416))), null, 16, null), new CTA(null, null, "", null, null, null, null, null, null, null, null, null, 4088, null), null, z, frequencyCapping, z2, null, objArr, 252, null), T0(), R0(), "", this.B, this.f69570a, new androidx.compose.animation.graphics.res.e(8), "", this.n, 0, false, null, null, this.p, 1, 1, null, null, null, null, null, null, null, rVar, systemTheme, 66468864);
            dagger.b bVar = this.r;
            if (bVar == null) {
                Intrinsics.l("dynamicCreativeViewModelMembersInjector");
                throw null;
            }
            bVar.injectMembers(eVar);
            eVar.init();
            e(0);
            this.V = eVar;
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.B;
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        AnalyticsData analyticsInfo = this.A.getAnalyticsInfo();
        m(analyticsInfo != null ? analyticsInfo.getExtraData() : null);
    }

    @Override // in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        String type;
        in.swiggy.android.listingkit.handlers.a aVar = this.z;
        if (aVar != null) {
            aVar.Q0(this.f58518k);
        }
        EntityTileV1 entityTileV1 = this.A;
        AnalyticsData analyticsInfo = entityTileV1.getAnalyticsInfo();
        Z0(analyticsInfo != null ? analyticsInfo.getExtraData() : null);
        CTA cta = entityTileV1.getCta();
        in.swiggy.android.listingkit.interfaces.k kVar = this.w;
        if (kVar == null) {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
        if (cta == null || (type = cta.getType()) == null) {
            type = "";
        }
        in.swiggy.android.listingkit.interfaces.k.v(kVar, type, cta != null ? cta.getLink() : null, null, 4);
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public void onRelease() {
        super.onRelease();
        a1(false);
        this.V = null;
        this.y.dispose();
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.D;
    }
}
