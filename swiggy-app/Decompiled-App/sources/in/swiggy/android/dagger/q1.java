package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import androidx.lifecycle.MutableLiveData;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesFragment;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileListingCardEntity;
import in.swiggy.android.tejas.commons.events.grid.transformers.ContainerStyleV2Transformer;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DineoutRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.GridGenericDinersoneRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BalanceSummaryWidgetEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BookingDataEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantBigTileEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GridSkuCollectionsSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextBannerEntity;
import in.swiggy.android.tejas.commons.feature.home.grid.transformers.favourites.WidgetV2StyleTransformer;
import in.swiggy.android.tejas.commons.feature.listing.cta.transformer.ToolTipInfoTransformer;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.listing.cta.transformer.CtaTransformer;
import in.swiggy.android.tejas.commons.listing.grid.model.CompositeCardSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridCategoryCollectionSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMealsSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.FontTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridPaddingTransformer;
import in.swiggy.android.tejas.commons.reminderWidgetV2.transformer.CreativePositionTransformer;
import in.swiggy.android.tejas.commons.widgets.model.NudgeListingCardEntity;
import in.swiggy.android.tejas.commons.widgets.transformers.ChevronTypeTransformer;
import in.swiggy.android.tejas.commons.widgets.transformers.NudgeChevronTransformer;
import in.swiggy.android.tejas.im.clustercard.data.ClusterCardContainerEntity;
import in.swiggy.android.tejas.im.itemscard.data.ItemsCollectionCardEntity;
import in.swiggy.android.tejas.im.stackedDiscovery.data.StackedDiscoveryWidgetEntity;
import java.util.Map;
import java.util.Set;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class q1 implements dagger.android.b {
    public final dagger.internal.c A;
    public final dagger.internal.c A0;
    public final dagger.internal.c A1;
    public final dagger.internal.c A2;
    public final dagger.internal.c A3;
    public dagger.internal.c A4;
    public final dagger.internal.c B;
    public final dagger.internal.c B2;
    public final dagger.internal.c B3;
    public dagger.internal.c B4;
    public final dagger.internal.c C;
    public final o0 C0;
    public final o0 C1;
    public final o0 C2;
    public final dagger.internal.c C3;
    public dagger.internal.c C4;
    public final dagger.internal.e D;
    public final dagger.internal.e D2;
    public final dagger.internal.e D3;
    public dagger.internal.c D4;
    public final dagger.internal.e E;
    public final dagger.internal.e E2;
    public final dagger.internal.c E3;
    public dagger.internal.e E4;
    public final dagger.internal.e F;
    public final dagger.internal.c F2;
    public final dagger.internal.c F3;
    public dagger.internal.c F4;
    public final o0 G;
    public final dagger.internal.c G2;
    public final dagger.internal.c G3;
    public dagger.internal.c G4;
    public final o0 H;
    public final dagger.internal.c H2;
    public final dagger.internal.c H3;
    public dagger.internal.c H4;
    public final o0 I;
    public final dagger.internal.e I2;
    public final dagger.internal.c I3;
    public dagger.internal.c I4;
    public final o0 J;
    public final dagger.internal.e J2;
    public final dagger.internal.c J3;
    public dagger.internal.c J4;
    public final dagger.internal.c K;
    public final dagger.internal.c K2;
    public final dagger.internal.c K3;
    public dagger.internal.e K4;
    public final dagger.internal.e L;
    public final dagger.internal.c L2;
    public final dagger.internal.c L3;
    public dagger.internal.e L4;
    public final dagger.internal.e M;
    public final dagger.internal.c M2;
    public dagger.internal.c M3;
    public o0 M4;
    public final o0 N;
    public final dagger.internal.c N2;
    public dagger.internal.c N3;
    public dagger.internal.c N4;
    public final o0 O;
    public final dagger.internal.c O2;
    public dagger.internal.e O3;
    public o0 O4;
    public final dagger.internal.a P;
    public final dagger.internal.c P2;
    public dagger.internal.c P3;
    public dagger.internal.e P4;
    public final o0 Q;
    public final o0 Q2;
    public dagger.internal.c Q3;
    public dagger.internal.e Q4;
    public final o0 R;
    public final dagger.internal.c R2;
    public dagger.internal.c R3;
    public dagger.internal.e R4;
    public final o0 S;
    public final o0 S2;
    public dagger.internal.c S3;
    public dagger.internal.e S4;
    public final o0 T;
    public final dagger.internal.e T1;
    public final dagger.internal.c T2;
    public dagger.internal.c T3;
    public dagger.internal.e T4;
    public final dagger.internal.c U;
    public final dagger.internal.c U1;
    public final dagger.internal.c U2;
    public dagger.internal.c U3;
    public dagger.internal.e U4;
    public final o0 V;
    public final dagger.internal.e V1;
    public final o0 V2;
    public dagger.internal.c V3;
    public o0 V4;
    public final dagger.internal.e W;
    public final dagger.internal.c W1;
    public final dagger.internal.c W2;
    public dagger.internal.c W3;
    public final dagger.internal.e X;
    public final dagger.internal.c X1;
    public final dagger.internal.c X2;
    public dagger.internal.c X3;
    public final o0 Y;
    public final dagger.internal.c Y1;
    public final dagger.internal.c Y2;
    public dagger.internal.c Y3;
    public final o0 Z;
    public final dagger.internal.c Z1;
    public final dagger.internal.c Z2;
    public dagger.internal.c Z3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DineoutScenesFragment f40177a;
    public final dagger.internal.e a2;
    public final dagger.internal.c a3;
    public dagger.internal.c a4;
    public final w1 b;
    public final dagger.internal.c b2;
    public final dagger.internal.c b3;
    public dagger.internal.c b4;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c2 f40178c;
    public final dagger.internal.c c0;
    public final dagger.internal.c c1;
    public final dagger.internal.c c2;
    public final dagger.internal.c c3;
    public dagger.internal.c c4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q1 f40179d = this;
    public final dagger.internal.c d2;
    public final dagger.internal.c d3;
    public dagger.internal.c d4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f40180e;
    public final o0 e1;
    public final dagger.internal.c e2;
    public final dagger.internal.c e3;
    public dagger.internal.c e4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f40181f;
    public final dagger.internal.e f2;
    public final dagger.internal.c f3;
    public dagger.internal.c f4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f40182g;
    public final o0 g1;
    public final dagger.internal.e g2;
    public final dagger.internal.c g3;
    public dagger.internal.c g4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f40183h;
    public final dagger.internal.c h2;
    public final dagger.internal.c h3;
    public dagger.internal.a h4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f40184i;
    public final dagger.internal.c i2;
    public final dagger.internal.c i3;
    public o0 i4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f40185j;
    public final o0 j2;
    public final dagger.internal.c j3;
    public o0 j4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f40186k;
    public final dagger.internal.c k2;
    public final o0 k3;
    public dagger.internal.c k4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f40187l;
    public final dagger.internal.c l2;
    public final o0 l3;
    public dagger.internal.c l4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f40188m;
    public final dagger.internal.c m2;
    public final dagger.internal.c m3;
    public dagger.internal.c m4;
    public final dagger.internal.e n;
    public final dagger.internal.c n2;
    public final dagger.internal.c n3;
    public dagger.internal.c n4;
    public final dagger.internal.e o;
    public final dagger.internal.c o2;
    public final dagger.internal.c o3;
    public dagger.internal.c o4;
    public final dagger.internal.e p;
    public final o0 p0;
    public final dagger.internal.c p1;
    public final dagger.internal.c p2;
    public final dagger.internal.c p3;
    public o0 p4;
    public final dagger.internal.e q;
    public final dagger.internal.c q2;
    public final dagger.internal.c q3;
    public dagger.internal.c q4;
    public final dagger.internal.e r;
    public final dagger.internal.c r2;
    public final dagger.internal.c r3;
    public dagger.internal.c r4;
    public final dagger.internal.e s;
    public final dagger.internal.c s2;
    public final dagger.internal.c s3;
    public dagger.internal.c s4;
    public final dagger.internal.e t;
    public final dagger.internal.c t2;
    public final o0 t3;
    public dagger.internal.c t4;
    public final o0 u;
    public final dagger.internal.c u2;
    public final dagger.internal.c u3;
    public dagger.internal.e u4;
    public final o0 v;
    public final dagger.internal.c v2;
    public final dagger.internal.c v3;
    public o0 v4;
    public final o0 w;
    public final dagger.internal.c w2;
    public final dagger.internal.e w3;
    public dagger.internal.c w4;
    public final dagger.internal.e x;
    public final dagger.internal.c x1;
    public final dagger.internal.c x2;
    public final dagger.internal.e x3;
    public dagger.internal.c x4;
    public final dagger.internal.e y;
    public final dagger.internal.c y1;
    public final dagger.internal.c y2;
    public final dagger.internal.e y3;
    public dagger.internal.c y4;
    public final dagger.internal.e z;
    public final dagger.internal.c z2;
    public final dagger.internal.e z3;
    public dagger.internal.c z4;

    public q1(w1 w1Var, c2 c2Var, DineoutScenesFragment dineoutScenesFragment) {
        this.b = w1Var;
        this.f40178c = c2Var;
        this.f40177a = dineoutScenesFragment;
        this.f40180e = m0.p(w1Var, c2Var, this, 1);
        int i2 = 11;
        this.f40181f = dagger.internal.f.a(new o0(w1Var, c2Var, this, 3, i2));
        this.f40182g = dagger.internal.f.a(new o0(w1Var, c2Var, this, 4, i2));
        this.f40183h = dagger.internal.f.a(new o0(w1Var, c2Var, this, 2, i2));
        this.f40184i = m0.p(w1Var, c2Var, this, 5);
        this.f40185j = m0.p(w1Var, c2Var, this, 8);
        this.f40186k = m0.p(w1Var, c2Var, this, 9);
        this.f40187l = m0.p(w1Var, c2Var, this, 7);
        this.f40188m = m0.p(w1Var, c2Var, this, 6);
        this.n = m0.p(w1Var, c2Var, this, 10);
        this.o = m0.p(w1Var, c2Var, this, 11);
        this.p = dagger.internal.f.a(new o0(w1Var, c2Var, this, 14, i2));
        this.q = dagger.internal.f.a(new o0(w1Var, c2Var, this, 15, i2));
        this.r = dagger.internal.f.a(new o0(w1Var, c2Var, this, 16, i2));
        this.s = dagger.internal.f.a(new o0(w1Var, c2Var, this, 17, i2));
        this.t = dagger.internal.f.a(new o0(w1Var, c2Var, this, 18, i2));
        this.u = new o0(w1Var, c2Var, this, 13, i2);
        this.v = new o0(w1Var, c2Var, this, 19, i2);
        this.w = new o0(w1Var, c2Var, this, 12, i2);
        this.x = m0.p(w1Var, c2Var, this, 20);
        this.y = m0.p(w1Var, c2Var, this, 22);
        this.z = m0.p(w1Var, c2Var, this, 21);
        this.A = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, 8));
        this.B = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(w1Var.N, w1Var.za, w1Var.l3, 9));
        this.C = dagger.internal.c.a(new in.swiggy.android.mvvm.home.viewmodel.d0(w1Var.p3, w1Var.l3, w1Var.H3, w1Var.f40459d, w1Var.t, w1Var.f40463h, w1Var.r, w1Var.v, w1Var.o, w1Var.x1, w1Var.f40467l, w1Var.d2, c2Var.f39384d, w1Var.K7, w1Var.L7, w1Var.Z, w1Var.wb, w1Var.s3, w1Var.f40468m));
        this.D = m0.p(w1Var, c2Var, this, 24);
        this.E = m0.p(w1Var, c2Var, this, 25);
        this.F = m0.p(w1Var, c2Var, this, 26);
        int i3 = 11;
        o0 o0Var = new o0(w1Var, c2Var, this, 27, i3);
        o0 o0Var2 = new o0(w1Var, c2Var, this, 28, i3);
        this.G = o0Var2;
        o0 o0Var3 = new o0(w1Var, c2Var, this, 29, i3);
        this.H = o0Var3;
        o0 o0Var4 = new o0(w1Var, c2Var, this, 30, i3);
        o0 o0Var5 = new o0(w1Var, c2Var, this, 31, i3);
        this.I = o0Var5;
        o0 o0Var6 = new o0(w1Var, c2Var, this, 32, i3);
        this.J = o0Var6;
        this.K = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(o0Var, o0Var2, w1Var.L7, c2Var.f39384d, o0Var3, w1Var.U7, w1Var.f40465j, o0Var4, o0Var5, o0Var6, this.x, w1Var.W7, w1Var.o9, w1Var.p9, w1Var.f40463h, 1));
        this.L = m0.p(w1Var, c2Var, this, 33);
        this.M = m0.p(w1Var, c2Var, this, 34);
        int i4 = 11;
        this.N = new o0(w1Var, c2Var, this, 35, i4);
        this.O = new o0(w1Var, c2Var, this, 36, i4);
        this.P = new dagger.internal.a();
        this.Q = new o0(w1Var, c2Var, this, 37, i4);
        this.R = new o0(w1Var, c2Var, this, 39, i4);
        this.S = new o0(w1Var, c2Var, this, 40, i4);
        this.T = new o0(w1Var, c2Var, this, 38, i4);
        this.U = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.K7, w1Var.E3, w1Var.N, c2Var.f39384d, w1Var.I, this.L, 9));
        int i5 = 11;
        this.V = new o0(w1Var, c2Var, this, 42, i5);
        this.W = dagger.internal.f.a(new o0(w1Var, c2Var, this, 45, i5));
        this.X = dagger.internal.f.a(new o0(w1Var, c2Var, this, 46, i5));
        this.Y = new o0(w1Var, c2Var, this, 44, i5);
        this.Z = new o0(w1Var, c2Var, this, 43, i5);
        this.c0 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.V, c2Var.f39384d, w1Var.f40463h, w1Var.Ja, this.Z, c2Var.f39383c, dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.L7, w1Var.o, w1Var.K7, k0.p(w1Var.r, w1Var.f40467l))), this.T, this.L, 5));
        int i6 = 11;
        o0 o0Var7 = new o0(w1Var, c2Var, this, 41, i6);
        o0 o0Var8 = new o0(w1Var, c2Var, this, 47, i6);
        o0 o0Var9 = new o0(w1Var, c2Var, this, 48, i6);
        o0 o0Var10 = new o0(w1Var, c2Var, this, 49, i6);
        o0 o0Var11 = new o0(w1Var, c2Var, this, 50, i6);
        o0 o0Var12 = new o0(w1Var, c2Var, this, 51, i6);
        this.p0 = o0Var12;
        this.A0 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.N, w1Var.N, w1Var.t, this.O, this.P, c2Var.f39384d, this.Q, this.K, this.T, o0Var7, this.V, w1Var.E3, w1Var.I, o0Var8, w1Var.Y, w1Var.v, o0Var9, o0Var10, o0Var11, o0Var12, w1Var.f40463h, 2));
        o0 o0Var13 = new o0(w1Var, c2Var, this, 52, 11);
        this.C0 = o0Var13;
        this.c1 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.U7, w1Var.Ka, w1Var.La, o0Var13, c2Var.f39384d, 0));
        int i7 = 11;
        this.e1 = new o0(w1Var, c2Var, this, 53, i7);
        this.g1 = new o0(w1Var, c2Var, this, 54, i7);
        this.p1 = k0.x(w1Var.t);
        this.x1 = in.swiggy.android.compose.screen.host.o6.i(w1Var.N, w1Var.K7, w1Var.L7);
        this.y1 = k0.n(w1Var.r, w1Var.f40463h);
        this.A1 = in.swiggy.android.compose.screen.host.o6.g(w1Var.N, w1Var.Y, w1Var.K7, w1Var.L7);
        this.C1 = new o0(w1Var, c2Var, this, 55, 11);
        dagger.internal.e eVarP = m0.p(w1Var, c2Var, this, 56);
        this.T1 = eVarP;
        this.U1 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(w1Var.K7, w1Var.L7, w1Var.E3, w1Var.f40459d, w1Var.La, w1Var.I, this.T, this.e1, w1Var.Y, w1Var.H7, w1Var.f40465j, this.g1, this.p1, this.x1, this.y1, this.A1, w1Var.t, this.C1, w1Var.f40463h, this.L, eVarP, 3));
        this.V1 = m0.p(w1Var, c2Var, this, 57);
        this.W1 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(new o0(w1Var, c2Var, this, 58, 11), w1Var.f40463h, 27));
        this.X1 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(w1Var.N, c2Var.f39384d, w1Var.u5, w1Var.s, w1Var.K7, w1Var.L7, w1Var.f40459d, w1Var.l3, this.V1, w1Var.Y, this.W1, k0.a(w1Var.N), w1Var.f40463h, this.T1, 4));
        this.Y1 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.l3, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, c2Var.f39384d, w1Var.U7, 2));
        v1 v1Var = w1Var.K7;
        v1 v1Var2 = w1Var.L7;
        this.Z1 = m0.f(w1Var.N, c2Var.f39384d, v1Var, v1Var2);
        this.a2 = m0.p(w1Var, c2Var, this, 61);
        this.b2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.D, this.Q, c2Var.f39387g, this.L, w1Var.L9, 12));
        this.c2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.D, this.Q, c2Var.f39387g, this.L, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.V1, this.T1, 2));
        this.d2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.D, this.Q, c2Var.f39387g, this.L, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.V1, this.T1, 2));
        this.e2 = dagger.internal.c.a(dagger.internal.d.a());
        this.f2 = m0.p(w1Var, c2Var, this, 62);
        this.g2 = m0.p(w1Var, c2Var, this, 63);
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.K7, w1Var.L7, w1Var.N, w1Var.r, w1Var.U7, 11));
        this.h2 = cVarA;
        this.i2 = k0.h(in.swiggy.android.compose.screen.host.o6.k(cVarA, w1Var.N, w1Var.f40459d, c2Var.f39384d), w1Var.r);
        o0 o0Var14 = new o0(w1Var, c2Var, this, 64, 11);
        this.j2 = o0Var14;
        dagger.internal.c cVarA2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, o0Var14, this.V1, c2Var.f39384d, w1Var.Q, 2));
        this.k2 = cVarA2;
        this.l2 = k0.f(cVarA2);
        this.m2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.N, this.K, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, c2Var.f39384d, w1Var.l3, this.V1, 3));
        this.n2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.N, this.K, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, c2Var.f39384d, w1Var.l3, this.V1, 3));
        dagger.internal.c cVarA3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.N, this.K, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, c2Var.f39384d, w1Var.l3, this.V1, 3));
        this.o2 = cVarA3;
        this.p2 = in.swiggy.android.compose.screen.host.o6.j(l0.r(w1Var.l3, w1Var.N, this.m2, this.n2, cVarA3));
        this.q2 = l0.j(w1Var.t);
        this.r2 = l0.p(w1Var.G5);
        this.s2 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.D, w1Var.U7, w1Var.Ra, w1Var.f40463h, w1Var.r, w1Var.W7, w1Var.Sa, w1Var.K7, w1Var.L7, this.L, 2));
        dagger.internal.c cVarA4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, this.C0, this.D, w1Var.f40465j, w1Var.Sa, w1Var.f40463h, 15));
        this.t2 = cVarA4;
        this.u2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.N, w1Var.r, w1Var.f40465j, w1Var.f40459d, w1Var.f40466k, this.s2, cVarA4, new o0(w1Var, c2Var, this, 65, 11), w1Var.Ra, w1Var.f40463h));
        this.v2 = k0.o(w1Var.l3, this.x, w1Var.s9, w1Var.n9);
        dagger.internal.c cVarI = k0.i(w1Var.m7);
        this.w2 = cVarI;
        this.x2 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.N, this.s2, this.t2, this.v2, this.K, w1Var.K7, c2Var.f39383c, w1Var.L7, cVarI, w1Var.s3));
        this.y2 = dagger.internal.c.a(dagger.internal.d.a());
        this.z2 = l0.h(k0.y(w1Var.s9, w1Var.n9, w1Var.l3), this.x);
        this.A2 = k0.g(k0.j(w1Var.s9, w1Var.n9, w1Var.l3), this.x);
        this.B2 = l0.A(this.L);
        this.C2 = new o0(w1Var, c2Var, this, 66, 11);
        this.D2 = m0.p(w1Var, c2Var, this, 67);
        dagger.internal.e eVarP2 = m0.p(w1Var, c2Var, this, 68);
        this.E2 = eVarP2;
        this.F2 = l0.o(c2Var.f39384d, w1Var.r, w1Var.N, this.D2, eVarP2);
        dagger.internal.e eVarP3 = m0.p(w1Var, c2Var, this, 69);
        v1 v1Var3 = w1Var.r;
        o0 o0Var15 = this.C2;
        dagger.internal.e eVar = w1Var.t;
        dagger.internal.e eVar2 = w1Var.r9;
        dagger.internal.e eVar3 = this.E;
        dagger.internal.c cVarA5 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(v1Var3, o0Var15, eVar, eVar2, eVar3, w1Var.o, c2Var.f39384d, eVar3, this.F2, c2Var.f39388h, eVarP3, w1Var.N, w1Var.j9, this.V1, 1));
        this.G2 = cVarA5;
        this.H2 = k0.C(cVarA5);
        this.I2 = m0.p(w1Var, c2Var, this, 70);
        dagger.internal.e eVarP4 = m0.p(w1Var, c2Var, this, 71);
        this.J2 = eVarP4;
        this.K2 = k0.w(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.t, w1Var.r, w1Var.f40459d, w1Var.Y, w1Var.f40467l, this.I2, eVarP4, 8)));
        this.L2 = k0.b(w1Var.N, l0.k(w1Var.f40463h, l0.u(w1Var.K7, w1Var.L7, w1Var.r, w1Var.N)), this.L);
        this.M2 = l0.i(in.swiggy.android.compose.screen.host.o6.A(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.r, w1Var.t, this.S, w1Var.Fa, w1Var.Va, m0.h(w1Var.K7, w1Var.y9, w1Var.L7, w1Var.r, w1Var.f40459d), c2Var.s))), w1Var.K7, w1Var.L7, w1Var.N);
        this.N2 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, c2Var.f39384d, w1Var.o, w1Var.l3, 1));
        this.O2 = l0.g(this.N2, dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, c2Var.f39384d, w1Var.o, w1Var.l3, 0)));
        int i8 = 11;
        this.P2 = dagger.internal.c.a(new in.swiggy.android.widget.griddishfirst.f(w1Var.L9, w1Var.r, w1Var.f40463h, w1Var.L7, w1Var.K7, c2Var.f39388h, w1Var.o, c2Var.f39384d, this.E, w1Var.f40466k, w1Var.f40459d, w1Var.u5, w1Var.f40467l, w1Var.s, this.D2, w1Var.s3, this.p1, new o0(w1Var, c2Var, this, 73, i8), new o0(w1Var, c2Var, this, 74, i8), new o0(w1Var, c2Var, this, 75, i8), new o0(w1Var, c2Var, this, 76, i8), this.G, this.J, this.H, w1Var.f40465j, this.I, w1Var.o9, w1Var.p9, w1Var.H5, c2Var.u, this.E2, this.L, this.V1, new o0(w1Var, c2Var, this, 77, i8)));
        o0 o0Var16 = new o0(w1Var, c2Var, this, 78, 11);
        this.Q2 = o0Var16;
        this.R2 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.l3, o0Var16, this.p1, c2Var.u, 1));
        int i9 = 11;
        this.S2 = new o0(w1Var, c2Var, this, 80, i9);
        this.T2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.t, w1Var.r, w1Var.N, c2Var.f39384d, w1Var.f40466k, w1Var.f40459d, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.p1, new o0(w1Var, c2Var, this, 79, i9), 5));
        this.U2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.f40466k, w1Var.f40459d, w1Var.t, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.p1, new o0(w1Var, c2Var, this, 81, 11), 6));
        dagger.internal.c cVar = m6.f40001a;
        o0 o0Var17 = new o0(w1Var, c2Var, this, 82, 11);
        this.V2 = o0Var17;
        this.W2 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(w1Var.t, w1Var.r, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.G7, w1Var.Z, w1Var.K7, w1Var.L7, c2Var.f39384d, this.E, w1Var.f40463h, this.p1, w1Var.s3, w1Var.f40465j, this.S2, cVar, o0Var17, 6));
        this.X2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(this.j2, w1Var.o, c2Var.f39384d, w1Var.r9, this.E, this.S2, this.p1, w1Var.f40463h, this.V2, c2Var.f39387g, 4));
        this.Y2 = dagger.internal.c.a(new in.swiggy.android.accounts.viewmodel.n(w1Var.t, w1Var.y9, w1Var.f40463h, this.j2, w1Var.o, c2Var.f39384d, this.E, w1Var.K7, w1Var.L7, w1Var.x9, w1Var.r, w1Var.N, w1Var.Q, w1Var.f40459d, c2Var.f39383c, this.p1, this.x, w1Var.ab, this.V1, new o0(w1Var, c2Var, this, 83, 11), 3));
        this.Z2 = dagger.internal.c.a(new in.swiggy.android.mxn.grid.basevm.g(this.i2, this.l2, this.p2, this.q2, this.r2, this.u2, this.x2, this.y2, this.z2, this.A2, this.B2, this.H2, w1Var.f40459d, w1Var.f40465j, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.Ta, w1Var.f40466k, this.K2, w1Var.E3, this.L2, this.M2, c2Var.f39384d, w1Var.I, w1Var.f40463h, this.w2, new o0(w1Var, c2Var, this, 72, 11), w1Var.l3, this.L, w1Var.H7));
        dagger.internal.c cVarH = com.swiggy.assure.v1.x0.h(this.D);
        this.a3 = cVarH;
        this.b3 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(w1Var.G5, w1Var.N, w1Var.Qa, w1Var.s, w1Var.f40467l, w1Var.u5, this.E, this.b2, c2Var.f39384d, c2Var.f39383c, this.Z2, cVarH, w1Var.f40463h, w1Var.r, w1Var.t));
        this.c3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.D, this.Q, c2Var.f39387g, this.L, w1Var.L9, 12));
        this.d3 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.Z2, dagger.internal.c.a(dagger.internal.d.a()), w1Var.q9, w1Var.U7, w1Var.f40463h, w1Var.W7, w1Var.L7, w1Var.K7, w1Var.f40467l, w1Var.La, w1Var.s, w1Var.Qa, w1Var.s3, w1Var.f40465j, this.p0, this.g1, w1Var.Y, this.Q, this.L, this.T1, c2Var.f39387g, 1));
        this.e3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, this.O, w1Var.N, w1Var.r, c2Var.f39384d, w1Var.H7, w1Var.K7, w1Var.Ca, w1Var.f40463h, this.T, w1Var.I, w1Var.La, this.L, 1));
        this.f3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, w1Var.K7, w1Var.N, c2Var.f39384d, w1Var.I, w1Var.Y, w1Var.La, w1Var.t, this.T, this.O, new o0(w1Var, c2Var, this, 84, 11), this.L, this.T1, 2));
        dagger.internal.a aVar = w1Var.N;
        v1 v1Var4 = w1Var.r;
        this.g3 = in.swiggy.android.compose.screen.host.o6.e(aVar, this.K, this.T1, this.L, v1Var4);
        this.h3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.K7, w1Var.t, c2Var.f39384d, w1Var.E3, w1Var.I, w1Var.N, w1Var.H7, this.T, this.O, w1Var.f40463h, this.L, this.T1, 3));
        v1 v1Var5 = w1Var.K7;
        this.i3 = com.swiggy.assure.v1.x0.f(w1Var.N, w1Var.t, w1Var.H7, v1Var5);
        v1 v1Var6 = w1Var.K7;
        this.j3 = in.swiggy.android.compose.screen.host.o6.f(w1Var.N, w1Var.t, c2Var.f39384d, v1Var6, w1Var.r);
        int i10 = 11;
        o0 o0Var18 = new o0(w1Var, c2Var, this, 85, i10);
        this.k3 = o0Var18;
        o0 o0Var19 = new o0(w1Var, c2Var, this, 86, i10);
        this.l3 = o0Var19;
        this.m3 = com.swiggy.assure.v1.x0.g(dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(o0Var18, o0Var19, w1Var.r, 18)), w1Var.r);
        this.n3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(this.k3, this.l3, w1Var.N, 17));
        this.o3 = in.swiggy.android.compose.screen.host.o6.d(w1Var.N);
        this.p3 = in.swiggy.android.compose.screen.host.o6.l(c2Var.f39384d);
        this.q3 = in.swiggy.android.compose.screen.host.o6.l(c2Var.f39384d);
        int i11 = 8;
        this.r3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, c2Var.f39383c, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, i11));
        this.s3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, c2Var.f39383c, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, i11));
        int i12 = 11;
        this.t3 = new o0(w1Var, c2Var, this, 87, i12);
        this.u3 = dagger.internal.c.a(dagger.internal.d.a());
        this.v3 = com.swiggy.assure.v1.x0.i(w1Var.r, w1Var.N, this.L);
        this.w3 = dagger.internal.b.b(new o0(w1Var, c2Var, this, 60, i12));
        this.x3 = m0.p(w1Var, c2Var, this, 90);
        this.y3 = m0.p(w1Var, c2Var, this, 89);
        this.z3 = m0.p(w1Var, c2Var, this, 91);
        this.A3 = m0.d(w1Var.N, w1Var.t, m0.p(w1Var, c2Var, this, 92), w1Var.r);
        this.B3 = dagger.internal.c.a(dagger.internal.d.a());
        this.C3 = k0.e(w1Var.N, w1Var.r, w1Var.f40463h);
        dagger.internal.e eVarP5 = m0.p(w1Var, c2Var, this, 93);
        this.D3 = eVarP5;
        this.E3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.r, w1Var.K7, w1Var.L7, c2Var.f39384d, w1Var.N, w1Var.t, eVarP5, w1Var.l3, 3));
        this.F3 = k0.c(w1Var.N, w1Var.t);
        this.G3 = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.H3 = l0.q(w1Var.r, w1Var.N);
        this.I3 = in.swiggy.android.compose.screen.host.o6.z(w1Var.N, w1Var.r, w1Var.t);
        this.J3 = k0.l(w1Var.r, w1Var.N);
        this.K3 = k0.m(w1Var.r, w1Var.N, w1Var.t);
        this.L3 = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        j();
        i();
        c2 c2Var2 = this.f40178c;
        dagger.internal.e eVar4 = c2Var2.f39384d;
        w1 w1Var2 = this.b;
        this.G4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(eVar4, w1Var2.N, w1Var2.r, 29));
        this.H4 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var2.K7, w1Var2.L7, c2Var2.f39384d, w1Var2.N, 3));
        this.I4 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(this.Y1, w1Var2.Q, w1Var2.L7, w1Var2.K7, c2Var2.f39384d, w1Var2.N, w1Var2.t, w1Var2.u5, w1Var2.r, w1Var2.s, w1Var2.f40465j, 3));
        this.J4 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var2.K7, w1Var2.L7, w1Var2.t, w1Var2.r, w1Var2.f40459d, this.h4, this.Q, 7));
        dagger.internal.a aVar2 = this.h4;
        q1 q1Var = this.f40179d;
        int i13 = 11;
        dagger.internal.a.a(aVar2, new o0(w1Var2, c2Var2, q1Var, 59, i13));
        this.K4 = m0.p(w1Var2, c2Var2, q1Var, 101);
        dagger.internal.a.a(this.P, dagger.internal.b.b(new o0(w1Var2, c2Var2, q1Var, 23, i13)));
        this.L4 = m0.p(w1Var2, c2Var2, q1Var, 102);
        this.M4 = new o0(w1Var2, c2Var2, q1Var, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE, i13);
        v1 v1Var7 = w1Var2.r;
        this.N4 = l0.B(w1Var2.t, w1Var2.f40463h, v1Var7, w1Var2.f40467l);
        this.O4 = new o0(w1Var2, c2Var2, q1Var, 0, i13);
        this.P4 = m0.p(w1Var2, c2Var2, q1Var, PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE);
        this.Q4 = m0.p(w1Var2, c2Var2, q1Var, PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE);
        this.R4 = m0.p(w1Var2, c2Var2, q1Var, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE);
        this.S4 = m0.p(w1Var2, c2Var2, q1Var, 109);
        this.T4 = m0.p(w1Var2, c2Var2, q1Var, 110);
        this.U4 = m0.p(w1Var2, c2Var2, q1Var, PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE);
        this.V4 = new o0(w1Var2, c2Var2, q1Var, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE, i13);
    }

    public static void a(q1 q1Var, in.swiggy.android.feature.listing.factories.c cVar) {
        cVar.W = (in.swiggy.android.apputils.d0) q1Var.b.l3.get();
    }

    public static void b(q1 q1Var, in.swiggy.android.dinersone.viewmodel.scenes.i iVar) {
        w1 w1Var = q1Var.b;
        iVar.K = dagger.internal.b.a(w1Var.s7);
        in.swiggy.android.food.helpers.a aVar = new in.swiggy.android.food.helpers.a();
        aVar.b = (in.swiggy.android.discovery.pageskeleton.request.b) q1Var.w.get();
        aVar.f50837c = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        aVar.f50838d = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        iVar.L = aVar;
        iVar.M = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        iVar.N = (io.reactivex.processors.b) q1Var.x.get();
        iVar.O = (dagger.b) q1Var.A.f27364a;
        iVar.P = (dagger.b) q1Var.B.f27364a;
        iVar.Q = (dagger.b) w1Var.wb.f27364a;
        iVar.R = dagger.internal.b.a(q1Var.C);
        iVar.S = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
        iVar.T = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        iVar.U = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        iVar.V = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        iVar.W = new in.swiggy.android.doutils.viewmodels.a();
        c2 c2Var = q1Var.f40178c;
        iVar.X = (in.swiggy.android.splashcommon.b) c2Var.f39385e.get();
        iVar.Y = dagger.internal.b.a(q1Var.P);
        iVar.Z = (in.swiggy.android.fragments.p004dynamicwidget.k) w1Var.c8.get();
        iVar.c0 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        iVar.p0 = dagger.internal.b.a(w1Var.N);
        iVar.A0 = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
        iVar.C0 = (SharedPreferences) w1Var.f40459d.get();
        iVar.c1 = dagger.internal.b.a(q1Var.h4);
        iVar.e1 = in.swiggy.android.config.e.k();
        iVar.g1 = (in.swiggy.android.swiggylocation.reverseGeocode.a) w1Var.p3.get();
        iVar.p1 = (in.swiggy.android.mndutils.interfaces.p) c2Var.f39383c.get();
        iVar.x1 = (in.swiggy.android.discovery.services.a) q1Var.L4.get();
        iVar.y1 = (io.reactivex.internal.disposables.a) q1Var.E.get();
        iVar.A1 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
        iVar.C1 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        iVar.T1 = (in.swiggy.android.apputils.relevance.a) q1Var.M4.get();
        iVar.U1 = (in.swiggy.android.feature.header.e) w1Var.G9.get();
        iVar.V1 = dagger.internal.b.a(q1Var.f40187l);
        iVar.W1 = (dagger.b) q1Var.N4.f27364a;
        iVar.X1 = (dagger.b) q1Var.w4.f27364a;
        iVar.Y1 = (in.swiggy.android.deeplink.interfaces.b) w1Var.U2.get();
        iVar.Z1 = dagger.internal.b.a(w1Var.Q2);
        iVar.a2 = dagger.internal.b.a(w1Var.f40467l);
        com.google.android.exoplayer2.util.r rVar = new com.google.android.exoplayer2.util.r(9, false);
        rVar.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        iVar.b2 = rVar;
        iVar.c2 = dagger.internal.b.a(q1Var.j4);
        iVar.d2 = (in.swiggy.android.swiggylocation.base.a) w1Var.f40468m.get();
        iVar.e2 = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
    }

    public final CtaTransformer c() {
        return new CtaTransformer(new ToolTipInfoTransformer(new FontTransformer()), new AnalyticsTransformer(), (in.swiggy.android.tejas.commons.transformers.c) this.r.get(), new DimensionTransformer());
    }

    public final in.swiggy.android.donetwork.transformers.c d() {
        return new in.swiggy.android.donetwork.transformers.c((in.swiggy.android.tejas.commons.transformers.c) this.f40181f.get());
    }

    public final in.swiggy.android.dodineoutwidgets.factories.b e() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dodineoutwidgets.factories.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f40178c.f39384d.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), new in.swiggy.android.web.intentChooser.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())), (String) this.f40180e.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get());
    }

    public final in.swiggy.android.dodineoutwidgets.factories.p f() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dodineoutwidgets.factories.p((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f40178c.f39384d.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), new in.swiggy.android.web.intentChooser.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())));
    }

    public final in.swiggy.android.dinersone.viewmodel.scenes.a g() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dinersone.viewmodel.scenes.a((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.dosceneshome.repository.a) this.f40183h.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
    }

    public final in.swiggy.android.dynamicwidget.common.theme.d h() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
    }

    public final void i() {
        w1 w1Var = this.b;
        v1 v1Var = w1Var.r;
        dagger.internal.e eVar = w1Var.t;
        v1 v1Var2 = w1Var.u5;
        dagger.internal.a aVar = w1Var.N;
        c2 c2Var = this.f40178c;
        this.l4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(v1Var, eVar, v1Var2, aVar, c2Var.f39384d, w1Var.f40463h, 18));
        v1 v1Var3 = w1Var.r;
        this.m4 = m0.e(w1Var.N, w1Var.t, c2Var.f39384d, v1Var3, w1Var.u5);
        v1 v1Var4 = w1Var.r;
        this.n4 = l0.d(w1Var.N, w1Var.t, c2Var.f39384d, v1Var4, w1Var.u5);
        q1 q1Var = this.f40179d;
        this.o4 = k0.k(dagger.internal.f.a(new o0(w1Var, c2Var, q1Var, 97, 11)), w1Var.o, w1Var.r, w1Var.N, c2Var.f39384d);
        o0 o0Var = new o0(w1Var, c2Var, q1Var, 98, 11);
        this.p4 = o0Var;
        dagger.internal.e eVar2 = w1Var.v;
        v1 v1Var5 = w1Var.w7;
        dagger.internal.e eVar3 = w1Var.x1;
        v1 v1Var6 = w1Var.m3;
        dagger.internal.e eVar4 = w1Var.I5;
        dagger.internal.e eVar5 = w1Var.o;
        dagger.internal.e eVar6 = w1Var.f40459d;
        v1 v1Var7 = w1Var.r;
        dagger.internal.a aVar2 = w1Var.N;
        dagger.internal.e eVar7 = w1Var.t;
        this.q4 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar2, v1Var5, eVar3, v1Var6, eVar4, eVar5, eVar6, v1Var7, v1Var7, aVar2, eVar7, eVar7, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, c2Var.f39384d, o0Var, w1Var.Y, 1));
        this.r4 = l0.m(c2Var.f39384d, w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d);
        this.s4 = k0.t(w1Var.N);
        this.t4 = k0.z(w1Var.r, w1Var.t);
        this.u4 = m0.p(w1Var, c2Var, q1Var, 100);
        this.v4 = new o0(w1Var, c2Var, q1Var, 99, 11);
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.f40467l, w1Var.N, w1Var.f40466k, w1Var.r, w1Var.f40463h, w1Var.Y, w1Var.f40459d, w1Var.K7, w1Var.L7, w1Var.o, w1Var.f40465j, w1Var.s3, 1));
        this.w4 = cVarA;
        this.x4 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(this.f40180e, (dagger.internal.e) w1Var.r, w1Var.t, (dagger.internal.e) w1Var.N, c2Var.f39384d, (dagger.internal.e) this.t4, (dagger.internal.e) this.v4, cVarA, w1Var.f40466k, (dagger.internal.e) w1Var.Z, w1Var.f40463h, this.V1));
        this.y4 = l0.c(w1Var.N, w1Var.Y, w1Var.H7);
        dagger.internal.e eVar8 = w1Var.v;
        v1 v1Var8 = w1Var.w7;
        dagger.internal.e eVar9 = w1Var.x1;
        v1 v1Var9 = w1Var.m3;
        dagger.internal.e eVar10 = w1Var.I5;
        dagger.internal.e eVar11 = w1Var.o;
        dagger.internal.e eVar12 = w1Var.f40459d;
        v1 v1Var10 = w1Var.r;
        dagger.internal.a aVar3 = w1Var.N;
        dagger.internal.e eVar13 = w1Var.t;
        this.z4 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar8, v1Var8, eVar9, v1Var9, eVar10, eVar11, eVar12, v1Var10, v1Var10, aVar3, eVar13, eVar13, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, c2Var.f39384d, this.p4, w1Var.Y, 1));
        dagger.internal.c cVarT = l0.t(w1Var.L7, w1Var.K7, c2Var.f39388h);
        dagger.internal.a aVar4 = w1Var.N;
        this.A4 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(aVar4, c2Var.f39384d, this.K, this.Q2, cVarT, this.h4, w1Var.s9, w1Var.f40466k, w1Var.f40465j, w1Var.l3, this.E, w1Var.u5, aVar4, w1Var.t9, w1Var.f40459d));
        this.B4 = l0.b(w1Var.N, c2Var.f39384d);
        this.C4 = m0.b(w1Var.N, c2Var.f39384d);
        this.D4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, this.D3, c2Var.f39384d, w1Var.f40459d, w1Var.t, w1Var.r, 6));
        this.E4 = dagger.internal.b.b(new o0(w1Var, c2Var, q1Var, 88, 11));
        this.F4 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.K7, w1Var.L7, c2Var.f39384d, w1Var.N, 4));
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        DineoutScenesFragment dineoutScenesFragment = (DineoutScenesFragment) obj;
        c2 c2Var = this.f40178c;
        dineoutScenesFragment.O = (dagger.android.c) ((a2) c2Var.q).get();
        dineoutScenesFragment.Q = this.O4;
        w1 w1Var = this.b;
        dineoutScenesFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        dineoutScenesFragment.Y = dagger.internal.b.a(w1Var.E2);
        dineoutScenesFragment.C0 = (in.swiggy.android.mndutils.navigation.x4) this.V4.get();
        dineoutScenesFragment.c1 = dagger.internal.b.a(w1Var.f40459d);
        dineoutScenesFragment.e1 = (in.swiggy.android.lottieloader.k) w1Var.M2.get();
        dineoutScenesFragment.g1 = (in.swiggy.android.apputils.d0) w1Var.l3.get();
        dineoutScenesFragment.p1 = (IFeatureFlags) w1Var.f40463h.get();
        dineoutScenesFragment.x1 = dagger.internal.b.a(w1Var.s2);
    }

    public final void j() {
        w1 w1Var = this.b;
        this.M3 = m0.g(w1Var.N, w1Var.r, w1Var.u5);
        this.N3 = l0.z(w1Var.N, w1Var.r);
        c2 c2Var = this.f40178c;
        q1 q1Var = this.f40179d;
        this.O3 = dagger.internal.b.b(new o0(w1Var, c2Var, q1Var, 94, 11));
        dagger.internal.c cVarV = k0.v(w1Var.N, w1Var.r);
        this.P3 = cVarV;
        dagger.internal.c cVar = this.M3;
        dagger.internal.c cVar2 = this.N3;
        v1 v1Var = w1Var.r;
        dagger.internal.e eVar = w1Var.f40459d;
        dagger.internal.a aVar = w1Var.N;
        v1 v1Var2 = w1Var.K7;
        v1 v1Var3 = w1Var.L7;
        dagger.internal.e eVar2 = w1Var.g3;
        dagger.internal.e eVar3 = w1Var.s3;
        dagger.internal.e eVar4 = w1Var.f40463h;
        this.Q3 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(this.G3, this.H3, this.I3, this.J3, this.K3, this.L3, cVar, cVar2, v1Var, eVar, aVar, v1Var2, v1Var3, eVar2, eVar3, eVar4, this.L, this.O3, this.y, cVarV, w1Var.G7, eVar4, w1Var.f40467l));
        dagger.internal.c cVar3 = this.M3;
        dagger.internal.c cVar4 = this.N3;
        v1 v1Var4 = w1Var.r;
        dagger.internal.e eVar5 = w1Var.f40459d;
        dagger.internal.a aVar2 = w1Var.N;
        v1 v1Var5 = w1Var.K7;
        v1 v1Var6 = w1Var.L7;
        dagger.internal.e eVar6 = w1Var.g3;
        dagger.internal.e eVar7 = w1Var.s3;
        dagger.internal.e eVar8 = w1Var.f40463h;
        this.R3 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(this.G3, this.H3, this.I3, this.J3, this.K3, this.L3, cVar3, cVar4, v1Var4, eVar5, aVar2, v1Var5, v1Var6, eVar6, eVar7, eVar8, this.O3, this.y, this.P3, w1Var.G7, eVar8, w1Var.f40467l, aVar2, 0));
        dagger.internal.c cVar5 = this.M3;
        dagger.internal.c cVar6 = this.N3;
        v1 v1Var7 = w1Var.r;
        dagger.internal.e eVar9 = w1Var.f40459d;
        dagger.internal.a aVar3 = w1Var.N;
        v1 v1Var8 = w1Var.K7;
        v1 v1Var9 = w1Var.L7;
        dagger.internal.e eVar10 = w1Var.g3;
        dagger.internal.e eVar11 = w1Var.s3;
        dagger.internal.e eVar12 = w1Var.f40463h;
        this.S3 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(this.G3, this.H3, this.I3, this.J3, this.K3, this.L3, cVar5, cVar6, v1Var7, eVar9, aVar3, v1Var8, v1Var9, eVar10, eVar11, eVar12, this.O3, this.y, this.P3, w1Var.G7, eVar12, w1Var.f40467l, aVar3, 1));
        v1 v1Var10 = w1Var.r;
        dagger.internal.e eVar13 = w1Var.t;
        v1 v1Var11 = w1Var.l3;
        dagger.internal.e eVar14 = this.V1;
        this.T3 = l0.n(eVar13, eVar14, v1Var10, v1Var11);
        this.U3 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(this.G3, this.H3, this.I3, this.J3, this.K3, this.L3, this.M3, this.N3, w1Var.r, w1Var.f40459d, w1Var.N, w1Var.K7, w1Var.L7, w1Var.g3, w1Var.s3, w1Var.f40463h, this.L, this.O3, 1));
        this.V3 = l0.l(w1Var.t, eVar14, w1Var.r);
        this.W3 = m0.c(w1Var.N, c2Var.f39384d, this.D);
        this.X3 = k0.u(w1Var.N, c2Var.f39384d);
        v1 v1Var12 = w1Var.u5;
        this.Y3 = l0.e(w1Var.N, c2Var.f39384d, v1Var12, w1Var.r);
        v1 v1Var13 = w1Var.u5;
        this.Z3 = l0.e(w1Var.N, c2Var.f39384d, v1Var13, w1Var.r);
        this.a4 = in.swiggy.android.compose.screen.host.o6.h(w1Var.N, w1Var.r, c2Var.f39384d);
        this.b4 = l0.f(w1Var.N, w1Var.r);
        this.c4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.r, this.D, c2Var.f39384d, this.E, 4));
        this.d4 = k0.d(w1Var.N, w1Var.t, w1Var.u5, w1Var.r);
        this.e4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.f40460e, w1Var.r, w1Var.U7, c2Var.f39384d, 12));
        this.f4 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.j2, this.V1, 5));
        this.g4 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.j2, this.V1, 5));
        dagger.internal.a aVar4 = new dagger.internal.a();
        this.h4 = aVar4;
        int i2 = 11;
        this.i4 = new o0(w1Var, c2Var, q1Var, 96, i2);
        o0 o0Var = new o0(w1Var, c2Var, q1Var, 95, i2);
        this.j4 = o0Var;
        this.k4 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.j2, this.V1, w1Var.K7, aVar4, w1Var.H7, o0Var));
    }

    public final void k(in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar) {
        w1 w1Var = this.b;
        bVar.f69362c = dagger.internal.b.a(w1Var.L7);
        bVar.f69363d = dagger.internal.b.a(w1Var.K7);
        bVar.f69364e = dagger.internal.b.a(w1Var.E3);
        bVar.f69365f = dagger.internal.b.a(this.f40178c.f39384d);
        bVar.f69366g = dagger.internal.b.a(w1Var.I);
        bVar.f69368i = dagger.internal.b.a(w1Var.N);
        bVar.f69369j = dagger.internal.b.a(w1Var.Y);
    }

    public final in.swiggy.android.listingkit.utils.f l() {
        return new in.swiggy.android.listingkit.utils.f(m());
    }

    public final in.swiggy.android.listingkit.utils.h m() {
        return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final in.swiggy.android.instamart.transformers.a n() {
        return new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final in.swiggy.android.widget.instamart.item.dependencies.a o() {
        w1 w1Var = this.b;
        return new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), this.R, (IFeatureFlags) w1Var.f40463h.get(), dagger.internal.b.a(w1Var.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), this.L, w1Var.P0(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), w1Var.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), dagger.internal.b.a(w1Var.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) this.S.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), w1Var.n0(), w1Var.H(), w1Var.J0(), (in.swiggy.android.imCart.u) w1Var.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) this.f40178c.f39384d.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var.y9.get(), w1Var.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get());
    }

    public final in.swiggy.android.instamart.alerts.b p() {
        return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final in.swiggy.android.instamart.transformers.b q() {
        return new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) this.W.get(), (in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final Map r() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(18);
        in.swiggy.android.dovoucher.factory.a aVar = new in.swiggy.android.dovoucher.factory.a(0);
        aVar.b = (dagger.b) this.O2.f27364a;
        in.swiggy.android.widget.griddishfirst.b bVarN = in.swiggy.android.compose.screen.host.o6.n(n0VarA, GridSkuCollectionsSection.class, aVar);
        bVarN.f73057c = (dagger.b) this.P2.f27364a;
        w1 w1Var = this.b;
        bVarN.f73058d = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        bVarN.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        n0VarA.b(GridDishFirstSection.class, bVarN);
        in.swiggy.android.widget.grid.meals.b bVar = new in.swiggy.android.widget.grid.meals.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
        bVar.f72382c = (dagger.b) this.R2.f27364a;
        in.swiggy.android.dovoucher.factory.a aVarV = l0.v(n0VarA, GridMealsSection.class, bVar);
        aVarV.b = (dagger.b) this.T2.f27364a;
        in.swiggy.android.widget.grid.rxcards.similar.a aVarW = l0.w(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.restaurants.a.class, aVarV);
        aVarW.b = (dagger.b) this.U2.f27364a;
        aVarW.f73018c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarW.f73019d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarW.f73020e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        in.swiggy.android.widget.grid.rxcards.favourite.a aVarA = m0.A(n0VarA, GridSimilarRestaurantSection.class, aVarW);
        aVarA.f72949a = (dagger.b) this.W2.f27364a;
        aVarA.b = (dagger.b) this.X2.f27364a;
        aVarA.f72950c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarA.f72951d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarA.f72952e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVarA.f72953f = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        aVarA.f72954g = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVarA.f72955h = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVarA.f72956i = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        aVarA.f72957j = (SharedPreferences) w1Var.f40459d.get();
        in.swiggy.android.dovoucher.factory.a aVarJ = com.swiggy.assure.v1.x0.j(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class, aVarA);
        aVarJ.b = (dagger.b) this.Y2.f27364a;
        n0VarA.b(GridGenericDinersoneRestaurantSection.class, aVarJ);
        in.swiggy.android.mvvm.h hVarC = da.c(w1Var);
        o0 o0Var = this.T;
        n0VarA.b(in.swiggy.android.tejas.commons.instamart.grid.models.a.class, new in.swiggy.android.widget.grid.meals.b(hVarC, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get()));
        n0VarA.b(GridCategoryCollectionSection.class, new in.swiggy.android.widget.instamart.grid.factory.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get()));
        n0VarA.b(CompositeCardSection.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), da.c(w1Var)));
        n0VarA.b(in.swiggy.android.tejas.im.multicategory.models.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), 0));
        c2 c2Var = this.f40178c;
        n0VarA.b(in.swiggy.android.tejas.im.topPicks.c.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.listingkit.interfaces.k) c2Var.f39384d.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), m()));
        n0VarA.b(in.swiggy.android.tejas.im.valuePerception.a.class, new in.swiggy.android.widget.instamart.grid.factory.d((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), w1Var.n0(), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.listingkit.interfaces.k) c2Var.f39384d.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), m()));
        n0VarA.b(in.swiggy.android.tejas.im.prebook.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), 1));
        n0VarA.b(in.swiggy.android.tejas.im.reels.models.b.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.component.reels.c) w1Var.bb.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), (in.swiggy.android.instamart.repository.d) w1Var.cb.get()));
        n0VarA.b(in.swiggy.android.tejas.im.dynamicItemCard.a.class, new in.swiggy.android.widget.grid.rxcards.similar.a(h(), da.c(w1Var), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), (dagger.b) this.K.f27364a));
        n0VarA.b(in.swiggy.android.feature.home.bookinghud.b.class, new in.swiggy.android.feature.home.bookinghud.e());
        n0VarA.b(DineoutRestaurantSection.class, new in.swiggy.android.dodineoutwidgets.factories.l((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) c2Var.f39384d.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), new in.swiggy.android.web.intentChooser.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())), (in.swiggy.android.apputils.d0) w1Var.l3.get()));
        return n0VarA.a();
    }

    public final Map s() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(16);
        n0VarA.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
        n0VarA.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
        n0VarA.b(in.swiggy.android.dodineoutwidgets.di.a.class, in.swiggy.android.dagger.gifting.a.e());
        return n0VarA.a();
    }

    public final ImmutableMap t() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(9);
        dagger.b bVar = (dagger.b) this.F4.f27364a;
        dagger.internal.e eVar = this.f40180e;
        n0VarA.b(TextBannerEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a(bVar, (String) eVar.get(), 2));
        n0VarA.b(DinersoneRestaurantEntity.class, new in.swiggy.android.widget_item_ticket_info.factories.b((dagger.b) this.G4.f27364a, (String) eVar.get(), (in.swiggy.android.listingkit.interfaces.e) this.y3.get()));
        dagger.b bVar2 = (dagger.b) this.H4.f27364a;
        w1 w1Var = this.b;
        n0VarA.b(in.swiggy.android.tejas.feature.floatingprogressbutton.model.c.class, new in.swiggy.android.widget_item_floating_progress_button.factories.a(bVar2, (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (String) eVar.get()));
        n0VarA.b(BookingDataEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) this.I4.f27364a, (String) eVar.get(), 0));
        n0VarA.b(in.swiggy.android.tejas.feature.container.model.a.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) this.J4.f27364a, (String) eVar.get(), 1));
        n0VarA.b(EntityTileListingCardEntity.class, new in.swiggy.android.widget_item_entity_tile.factories.b((in.swiggy.android.apputils.d0) w1Var.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) this.m2.f27364a, (dagger.b) this.o2.f27364a, (dagger.b) this.n2.f27364a, (String) eVar.get()));
        n0VarA.b(DineoutRestaurantBigTileEntity.class, e());
        n0VarA.b(DineoutRestaurantCollectionEntity.class, new in.swiggy.android.dodineoutwidgets.factories.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f40178c.f39384d.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), e(), f()));
        n0VarA.b(DineoutRestaurantSmallTileEntity.class, f());
        return n0VarA.a();
    }

    public final Map u() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(17);
        w1 w1Var = this.b;
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        c2 c2Var = this.f40178c;
        in.swiggy.android.widget.multisizemxn.a aVar2 = new in.swiggy.android.widget.multisizemxn.a(kVar, aVar, cVar, (in.swiggy.android.listingkit.interfaces.k) c2Var.f39384d.get(), (in.swiggy.android.mndutils.interfaces.p) c2Var.f39383c.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), m());
        aVar2.s = (io.reactivex.d) this.D.get();
        dagger.internal.e eVar = this.E;
        aVar2.t = (io.reactivex.internal.disposables.a) eVar.get();
        aVar2.u = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
        dagger.internal.e eVar2 = this.y;
        aVar2.v = (MutableLiveData) eVar2.get();
        aVar2.w = (MutableLiveData) this.F.get();
        aVar2.x = (in.swiggy.android.mndutils.h) w1Var.q9.get();
        aVar2.y = new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (SharedPreferences) w1Var.f40459d.get());
        dagger.internal.e eVar3 = this.f40185j;
        aVar2.z = (BusinessLine) eVar3.get();
        aVar2.A = (in.swiggy.android.apputils.d0) w1Var.l3.get();
        aVar2.B = (dagger.b) this.K.f27364a;
        dagger.internal.e eVar4 = this.L;
        aVar2.q = (in.swiggy.android.listingkit.handlers.c) eVar4.get();
        aVar2.r = (in.swiggy.android.listingkit.interfaces.v) this.M.get();
        n0VarA.b(in.swiggy.android.tejas.feature.home.model.staggeredgrid.d.class, aVar2);
        in.swiggy.android.widget.clustercard.j jVar = new in.swiggy.android.widget.clustercard.j((dagger.b) this.A0.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get());
        jVar.f69456e = dagger.internal.b.a(w1Var.L7);
        jVar.f69457f = dagger.internal.b.a(w1Var.K7);
        n0VarA.b(ClusterCardContainerEntity.class, jVar);
        in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) this.c0.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
        k(bVar);
        n0VarA.b(ItemsCollectionCardEntity.class, bVar);
        in.swiggy.android.feature.progressivebanner.b bVar2 = new in.swiggy.android.feature.progressivebanner.b((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get());
        bVar2.f49873f = (in.swiggy.android.listingkit.handlers.c) eVar4.get();
        n0VarA.b(in.swiggy.android.tejas.feature.home.model.progressivebanner.c.class, bVar2);
        in.swiggy.android.clusterwidget.factory.a aVarX = m0.x(n0VarA, in.swiggy.android.tejas.feature.home.model.progressivebanner.e.class, new in.swiggy.android.feature.progressivebanner.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) c2Var.f39384d.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (io.reactivex.internal.disposables.a) eVar.get(), (io.reactivex.processors.a) w1Var.Y8.get(), (MutableLiveData) eVar2.get()));
        aVarX.f31177a = (dagger.b) this.c1.f27364a;
        aVarX.b = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVarX.f31178c = (IFeatureFlags) w1Var.f40463h.get();
        aVarX.f31179d = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVarX.f31180e = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarX.f31181f = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarX.f31182g = dagger.internal.b.a(this.f40187l);
        aVarX.f31183h = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVarX.f31184i = (BusinessLine) eVar3.get();
        aVarX.f31185j = dagger.internal.b.a(w1Var.f40459d);
        aVarX.f31187l = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        aVarX.f31186k = (in.swiggy.android.listingkit.handlers.c) eVar4.get();
        n0VarA.b(in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b.class, aVarX);
        in.swiggy.android.widget.primaryfilters.a aVar3 = new in.swiggy.android.widget.primaryfilters.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (SharedPreferences) w1Var.f40459d.get());
        aVar3.f76407h = (in.swiggy.android.listingkit.handlers.c) eVar4.get();
        n0VarA.b(in.swiggy.android.tejas.feature.home.model.primaryfilter.d.class, aVar3);
        in.swiggy.android.feature.progressivebanner.b bVar3 = new in.swiggy.android.feature.progressivebanner.b((dagger.b) this.U1.f27364a);
        bVar3.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        bVar3.f49870c = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        bVar3.f49872e = (in.swiggy.android.mndutils.interfaces.p) c2Var.f39383c.get();
        bVar3.f49873f = (in.swiggy.android.listingkit.interfaces.k) c2Var.f39384d.get();
        n0VarA.b(StackedDiscoveryWidgetEntity.class, bVar3);
        in.swiggy.android.widget.inlineFilters.utils.b bVar4 = new in.swiggy.android.widget.inlineFilters.utils.b((dagger.b) this.X1.f27364a);
        bVar4.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        bVar4.f73570c = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.dodineoutwidgets.factories.a aVarV = n0.v(n0VarA, in.swiggy.android.tejas.instamart.inlineFilters.data.b.class, bVar4);
        aVarV.b = (dagger.b) this.Y1.f27364a;
        in.swiggy.android.dodineoutwidgets.factories.a aVarY = m0.y(n0VarA, NudgeListingCardEntity.class, aVarV);
        aVarY.b = (dagger.b) this.Z1.f27364a;
        n0VarA.b(BalanceSummaryWidgetEntity.class, aVarY);
        in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a aVar4 = new in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a();
        aVar4.f79388a = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVar4.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVar4.f79389c = (IFeatureFlags) w1Var.f40463h.get();
        aVar4.f79390d = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
        aVar4.f79391e = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        aVar4.f79392f = (in.swiggy.android.listingkit.interfaces.k) c2Var.f39384d.get();
        aVar4.f79394h = (io.reactivex.internal.disposables.a) eVar.get();
        aVar4.f79395i = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVar4.f79396j = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVar4.f79397k = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVar4.f79398l = (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get();
        aVar4.f79399m = (io.reactivex.processors.b) this.x.get();
        aVar4.n = dagger.internal.b.a(w1Var.y9);
        aVar4.o = (in.swiggy.android.mndutils.interfaces.p) c2Var.f39383c.get();
        aVar4.p = (SharedPreferences) w1Var.f40459d.get();
        aVar4.f79393g = (in.swiggy.android.listingkit.handlers.a) this.V1.get();
        n0VarA.b(DinersoneRestaurantEntity.class, aVar4);
        n0VarA.b(LabelEntity.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), in.swiggy.android.tejas.feature.trackv3.b.x((String) this.f40180e.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) c2Var.f39384d.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
        n0VarA.b(in.swiggy.android.tejas.feature.listing.collection.model.d.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), dagger.internal.b.a(this.h4), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) c2Var.f39384d.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
        n0VarA.b(in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) c2Var.f39384d.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.handlers.b) this.K4.get()));
        in.swiggy.android.mvvm.services.k kVar2 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        in.swiggy.android.menucommons.datamodel.h1 h1Var = (in.swiggy.android.menucommons.datamodel.h1) c2Var.v.get();
        dagger.internal.e eVar5 = this.J2;
        n0VarA.b(in.swiggy.android.tejas.feature.menu.restlicense.model.b.class, new in.swiggy.android.widget.list.expandable.cta.factory.a(kVar2, cVar2, h1Var, (in.swiggy.android.menu.impl.a) eVar5.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), dagger.internal.b.a(this.j4)));
        n0VarA.b(in.swiggy.android.tejas.feature.menu.restaddress.model.b.class, new in.swiggy.android.widgetlist.menufooter.factory.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.menu.impl.a) eVar5.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get()));
        return n0VarA.a();
    }

    public final in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.k v() {
        return new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.k(new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.h(new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.c((in.swiggy.android.tejas.feature.listing.accessibility.transformers.a) this.p.get(), new in.swiggy.android.tejas.feature.egregiouscart.transformer.h(new in.swiggy.android.tejas.feature.egregiouscart.transformer.g()), new AnalyticsTransformer(), new in.swiggy.android.tejas.feature.home.transformers.multicreative.a(), new FontTransformer(), new ContainerStyleV2Transformer(new GridPaddingTransformer(), new in.swiggy.android.tejas.feature.events.grid.transformers.d(), new in.swiggy.android.tejas.feature.events.grid.transformers.a(new in.swiggy.android.tejas.commons.gradient.d()), new WidgetV2StyleTransformer((in.swiggy.android.tejas.commons.transformers.c) this.q.get()), new NudgeChevronTransformer(new ChevronTypeTransformer(), new CreativePositionTransformer()), new in.swiggy.android.tejas.commons.gradient.a()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.b(new DimensionTransformer()), new in.swiggy.android.tejas.feature.listing.clusterwidget.transformer.d(), new in.swiggy.android.tejas.commons.transformers.b(new in.swiggy.android.tejas.commons.transformers.g((in.swiggy.android.tejas.commons.transformers.c) this.r.get()), new in.swiggy.android.tejas.commons.transformers.a((in.swiggy.android.tejas.commons.transformers.c) this.s.get()), (in.swiggy.android.tejas.commons.transformers.c) this.t.get())), new in.swiggy.android.tejas.feature.listing.searchbar.transformer.a(new in.swiggy.android.tejas.feature.listing.searchbar.transformer.b(c())), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.f(new in.swiggy.android.tejas.feature.home.transformers.b(c())), new in.swiggy.android.tejas.feature.home.transformers.discovery.configs.shimmer.a()));
    }

    public final Set w() {
        w1 w1Var = this.b;
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (dagger.b) this.p3.f27364a, (dagger.b) this.q3.f27364a));
    }

    public final Set x() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) this.r3.f27364a, (dagger.b) this.s3.f27364a));
    }

    public final Set y() {
        return ImmutableSet.q((in.swiggy.android.viewmodelfactoryutils.e) this.w3.get(), (in.swiggy.android.viewmodelfactoryutils.e) this.E4.get());
    }

    public final in.swiggy.android.tejas.feature.discovery.pageskeleton.d z() {
        w1 w1Var = this.b;
        return new in.swiggy.android.tejas.feature.discovery.pageskeleton.d(new in.swiggy.android.tejas.feature.discovery.pageskeleton.c(in.swiggy.android.launchApi.aggregated.b.k((Retrofit) w1Var.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.a(v(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.j(v()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.d(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.e()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.i());
    }
}
