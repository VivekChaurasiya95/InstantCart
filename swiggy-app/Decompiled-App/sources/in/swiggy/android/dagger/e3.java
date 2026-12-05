package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import android.os.Handler;
import androidx.lifecycle.MutableLiveData;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesFragment;
import in.swiggy.android.discovery.fragment.HomeDiscoveryFragment;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.events.grid.transformers.ContainerStyleV2Transformer;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DineoutRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.GridGenericDinersoneRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BalanceSummaryWidgetEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GridSkuCollectionsSection;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.listing.grid.model.CompositeCardSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridCategoryCollectionSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMealsSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.FontTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridPaddingTransformer;
import in.swiggy.android.tejas.commons.widgets.model.NudgeListingCardEntity;
import in.swiggy.android.tejas.im.clustercard.data.ClusterCardContainerEntity;
import in.swiggy.android.tejas.im.itemscard.data.ItemsCollectionCardEntity;
import in.swiggy.android.tejas.im.stackedDiscovery.data.StackedDiscoveryWidgetEntity;
import java.util.Map;
import java.util.Set;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class e3 implements dagger.android.b {
    public final dagger.internal.c A;
    public final dagger.internal.c A0;
    public final dagger.internal.c A1;
    public final dagger.internal.c A2;
    public dagger.internal.c A3;
    public dagger.internal.e A4;
    public final dagger.internal.c B;
    public final dagger.internal.c B2;
    public dagger.internal.c B3;
    public dagger.internal.e B4;
    public final dagger.internal.e C;
    public final dagger.internal.c C0;
    public final dagger.internal.c C1;
    public final dagger.internal.c C2;
    public dagger.internal.c C3;
    public dagger.internal.e C4;
    public final dagger.internal.e D;
    public final dagger.internal.c D2;
    public dagger.internal.c D3;
    public dagger.internal.e D4;
    public final dagger.internal.e E;
    public final dagger.internal.e E2;
    public dagger.internal.c E3;
    public dagger.internal.e E4;
    public final dagger.internal.c F;
    public final dagger.internal.e F2;
    public dagger.internal.c F3;
    public dagger.internal.e F4;
    public final dagger.internal.c G;
    public dagger.internal.c G2;
    public dagger.internal.e G3;
    public dagger.internal.e G4;
    public final dagger.internal.c H;
    public dagger.internal.c H2;
    public dagger.internal.c H3;
    public dagger.internal.e H4;
    public final dagger.internal.c I;
    public dagger.internal.c I2;
    public dagger.internal.c I3;
    public dagger.internal.e I4;
    public final dagger.internal.c J;
    public dagger.internal.c J2;
    public dagger.internal.c J3;
    public dagger.internal.e J4;
    public final dagger.internal.c K;
    public dagger.internal.c K2;
    public dagger.internal.c K3;
    public dagger.internal.e K4;
    public final dagger.internal.c L;
    public dagger.internal.c L2;
    public dagger.internal.e L3;
    public dagger.internal.e L4;
    public final dagger.internal.e M;
    public dagger.internal.c M2;
    public dagger.internal.e M3;
    public final dagger.internal.c N;
    public dagger.internal.c N2;
    public dagger.internal.e N3;
    public final dagger.internal.c O;
    public dagger.internal.c O2;
    public dagger.internal.e O3;
    public final dagger.internal.c P;
    public dagger.internal.c P2;
    public dagger.internal.e P3;
    public final dagger.internal.c Q;
    public final dagger.internal.e Q2;
    public dagger.internal.e Q3;
    public final dagger.internal.c R;
    public final dagger.internal.e R2;
    public dagger.internal.e R3;
    public final dagger.internal.c S;
    public dagger.internal.c S2;
    public dagger.internal.e S3;
    public final dagger.internal.e T;
    public final dagger.internal.e T1;
    public dagger.internal.c T2;
    public final dagger.internal.e T3;
    public final dagger.internal.e U;
    public final dagger.internal.c U1;
    public dagger.internal.c U2;
    public final dagger.internal.e U3;
    public final dagger.internal.c V;
    public final dagger.internal.c V1;
    public dagger.internal.c V2;
    public final BaseFragment V3;
    public final dagger.internal.c W;
    public final dagger.internal.e W1;
    public dagger.internal.c W2;
    public final dagger.internal.c X;
    public final dagger.internal.e X1;
    public dagger.internal.c X2;
    public final dagger.internal.e X3;
    public final dagger.internal.c Y;
    public final dagger.internal.c Y1;
    public dagger.internal.c Y2;
    public final dagger.internal.e Y3;
    public final dagger.internal.c Z;
    public final dagger.internal.c Z1;
    public dagger.internal.c Z2;
    public final dagger.internal.e Z3;
    public final dagger.internal.c a2;
    public dagger.internal.c a3;
    public final dagger.internal.e a4;
    public final w1 b;
    public final dagger.internal.c b2;
    public dagger.internal.c b3;
    public final dagger.internal.e b4;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m3 f39526c;
    public final dagger.internal.c c0;
    public final dagger.internal.c c1;
    public final dagger.internal.c c2;
    public dagger.internal.c c3;
    public final dagger.internal.e c4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f39527d;
    public final dagger.internal.c d2;
    public dagger.internal.c d3;
    public final dagger.internal.e d4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f39528e;
    public final dagger.internal.c e1;
    public final dagger.internal.c e2;
    public dagger.internal.c e3;
    public final dagger.internal.e e4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f39529f;
    public final dagger.internal.c f2;
    public dagger.internal.c f3;
    public final dagger.internal.e f4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.c f39530g;
    public final dagger.internal.c g1;
    public final dagger.internal.e g2;
    public dagger.internal.c g3;
    public final dagger.internal.e g4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f39531h;
    public final dagger.internal.e h2;
    public dagger.internal.c h3;
    public final dagger.internal.e h4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.c f39532i;
    public final dagger.internal.c i2;
    public dagger.internal.c i3;
    public final dagger.internal.e i4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f39533j;
    public final dagger.internal.e j2;
    public dagger.internal.c j3;
    public final dagger.internal.e j4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.c f39534k;
    public final dagger.internal.c k2;
    public dagger.internal.c k3;
    public final dagger.internal.e k4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.c f39535l;
    public final dagger.internal.c l2;
    public dagger.internal.c l3;
    public final dagger.internal.e l4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.c f39536m;
    public final dagger.internal.c m2;
    public dagger.internal.c m3;
    public final dagger.internal.e m4;
    public final dagger.internal.c n;
    public final dagger.internal.e n2;
    public dagger.internal.c n3;
    public final dagger.internal.e n4;
    public final dagger.internal.c o;
    public final dagger.internal.e o2;
    public dagger.internal.c o3;
    public final dagger.internal.e o4;
    public final dagger.internal.c p;
    public final dagger.internal.a p0;
    public final dagger.internal.c p1;
    public final dagger.internal.c p2;
    public dagger.internal.c p3;
    public final dagger.internal.e p4;
    public final dagger.internal.e q;
    public final dagger.internal.c q2;
    public dagger.internal.e q3;
    public final dagger.internal.e q4;
    public final dagger.internal.c r;
    public final dagger.internal.c r2;
    public dagger.internal.e r3;
    public final dagger.internal.e r4;
    public final dagger.internal.c s;
    public final dagger.internal.c s2;
    public dagger.internal.e s3;
    public final dagger.internal.e s4;
    public final dagger.internal.c t;
    public final dagger.internal.c t2;
    public dagger.internal.e t3;
    public final dagger.internal.e t4;
    public final dagger.internal.c u;
    public final dagger.internal.c u2;
    public dagger.internal.a u3;
    public final dagger.internal.e u4;
    public final dagger.internal.c v;
    public final dagger.internal.c v2;
    public dagger.internal.c v3;
    public final dagger.internal.e v4;
    public final dagger.internal.c w;
    public final dagger.internal.c w2;
    public dagger.internal.c w3;
    public final dagger.internal.e w4;
    public final dagger.internal.c x;
    public final dagger.internal.c x1;
    public final dagger.internal.c x2;
    public dagger.internal.c x3;
    public dagger.internal.e x4;
    public final dagger.internal.c y;
    public final dagger.internal.c y1;
    public final dagger.internal.c y2;
    public dagger.internal.e y3;
    public dagger.internal.e y4;
    public final dagger.internal.c z;
    public final dagger.internal.c z2;
    public dagger.internal.e z3;
    public dagger.internal.e z4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39525a = 0;
    public final dagger.android.b W3 = this;

    public e3(w1 w1Var, m3 m3Var, DineoutScenesFragment dineoutScenesFragment) {
        this.b = w1Var;
        this.f39526c = m3Var;
        this.V3 = dineoutScenesFragment;
        this.f39527d = n0.n(w1Var, m3Var, this, 1);
        this.f39528e = n0.n(w1Var, m3Var, this, 2);
        this.f39529f = n0.n(w1Var, m3Var, this, 5);
        this.f39531h = n0.n(w1Var, m3Var, this, 6);
        this.f39533j = n0.n(w1Var, m3Var, this, 4);
        this.q = n0.n(w1Var, m3Var, this, 3);
        this.C = n0.n(w1Var, m3Var, this, 7);
        this.D = n0.n(w1Var, m3Var, this, 8);
        int i2 = 29;
        this.X3 = new o0(w1Var, m3Var, this, 10, i2);
        this.Y3 = new o0(w1Var, m3Var, this, 9, i2);
        this.E = n0.n(w1Var, m3Var, this, 11);
        this.M = n0.n(w1Var, m3Var, this, 13);
        this.T = n0.n(w1Var, m3Var, this, 12);
        this.f39530g = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, 8));
        this.f39532i = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(w1Var.N, w1Var.za, w1Var.l3, 9));
        this.U = n0.n(w1Var, m3Var, this, 15);
        this.T1 = n0.n(w1Var, m3Var, this, 16);
        this.W1 = n0.n(w1Var, m3Var, this, 17);
        int i3 = 29;
        o0 o0Var = new o0(w1Var, m3Var, this, 18, i3);
        o0 o0Var2 = new o0(w1Var, m3Var, this, 19, i3);
        this.Z3 = o0Var2;
        o0 o0Var3 = new o0(w1Var, m3Var, this, 20, i3);
        this.a4 = o0Var3;
        o0 o0Var4 = new o0(w1Var, m3Var, this, 21, i3);
        o0 o0Var5 = new o0(w1Var, m3Var, this, 22, i3);
        this.b4 = o0Var5;
        o0 o0Var6 = new o0(w1Var, m3Var, this, 23, i3);
        this.c4 = o0Var6;
        this.f39534k = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(o0Var, o0Var2, w1Var.L7, m3Var.o2, o0Var3, w1Var.U7, w1Var.f40465j, o0Var4, o0Var5, o0Var6, this.E, w1Var.W7, w1Var.o9, w1Var.p9, w1Var.f40463h, 1));
        this.X1 = n0.n(w1Var, m3Var, this, 24);
        this.g2 = n0.n(w1Var, m3Var, this, 25);
        int i4 = 29;
        this.d4 = new o0(w1Var, m3Var, this, 26, i4);
        this.e4 = new o0(w1Var, m3Var, this, 27, i4);
        this.p0 = new dagger.internal.a();
        this.f4 = new o0(w1Var, m3Var, this, 28, i4);
        this.g4 = new o0(w1Var, m3Var, this, 30, i4);
        this.h4 = new o0(w1Var, m3Var, this, 31, i4);
        this.i4 = new o0(w1Var, m3Var, this, 29, i4);
        this.f39535l = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.K7, w1Var.E3, w1Var.N, m3Var.o2, w1Var.I, this.X1, 9));
        int i5 = 29;
        this.j4 = new o0(w1Var, m3Var, this, 33, i5);
        this.k4 = new o0(w1Var, m3Var, this, 34, i5);
        this.f39536m = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0((o0) this.j4, m3Var.o2, w1Var.f40463h, w1Var.Ja, (o0) this.k4, m3Var.n2, dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.L7, w1Var.o, w1Var.K7, k0.p(w1Var.r, w1Var.f40467l))), (o0) this.i4, this.X1, 5));
        int i6 = 29;
        o0 o0Var7 = new o0(w1Var, m3Var, this, 32, i6);
        o0 o0Var8 = new o0(w1Var, m3Var, this, 35, i6);
        o0 o0Var9 = new o0(w1Var, m3Var, this, 36, i6);
        o0 o0Var10 = new o0(w1Var, m3Var, this, 37, i6);
        o0 o0Var11 = new o0(w1Var, m3Var, this, 38, i6);
        o0 o0Var12 = new o0(w1Var, m3Var, this, 39, i6);
        this.l4 = o0Var12;
        this.n = dagger.internal.c.a(new in.swiggy.android.menu.header.i0((o0) this.d4, w1Var.N, w1Var.t, (o0) this.e4, this.p0, m3Var.o2, (o0) this.f4, this.f39534k, (o0) this.i4, o0Var7, (o0) this.j4, w1Var.E3, w1Var.I, o0Var8, w1Var.Y, w1Var.v, o0Var9, o0Var10, o0Var11, o0Var12, w1Var.f40463h, 2));
        o0 o0Var13 = new o0(w1Var, m3Var, this, 40, 29);
        this.m4 = o0Var13;
        this.o = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.U7, w1Var.Ka, w1Var.La, o0Var13, m3Var.o2, 0));
        int i7 = 29;
        this.n4 = new o0(w1Var, m3Var, this, 41, i7);
        this.o4 = new o0(w1Var, m3Var, this, 42, i7);
        this.p = k0.x(w1Var.t);
        this.r = in.swiggy.android.compose.screen.host.o6.i(w1Var.N, w1Var.K7, w1Var.L7);
        this.s = k0.n(w1Var.r, w1Var.f40463h);
        this.t = in.swiggy.android.compose.screen.host.o6.g(w1Var.N, w1Var.Y, w1Var.K7, w1Var.L7);
        this.p4 = new o0(w1Var, m3Var, this, 43, 29);
        dagger.internal.e eVarN = n0.n(w1Var, m3Var, this, 44);
        this.h2 = eVarN;
        this.u = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(w1Var.K7, w1Var.L7, w1Var.E3, w1Var.f40459d, w1Var.La, w1Var.I, (o0) this.i4, (o0) this.n4, w1Var.Y, w1Var.H7, w1Var.f40465j, (o0) this.o4, this.p, this.r, this.s, this.t, w1Var.t, (o0) this.p4, w1Var.f40463h, this.X1, eVarN, 3));
        this.j2 = n0.n(w1Var, m3Var, this, 45);
        this.v = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(new o0(w1Var, m3Var, this, 46, 29), w1Var.f40463h, 27));
        this.w = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(w1Var.N, m3Var.o2, w1Var.u5, w1Var.s, w1Var.K7, w1Var.L7, w1Var.f40459d, w1Var.l3, this.j2, w1Var.Y, this.v, k0.a(w1Var.N), w1Var.f40463h, this.h2, 4));
        this.x = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.l3, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, m3Var.o2, w1Var.U7, 2));
        v1 v1Var = w1Var.K7;
        v1 v1Var2 = w1Var.L7;
        this.y = m0.f(w1Var.N, m3Var.o2, v1Var, v1Var2);
        this.n2 = n0.n(w1Var, m3Var, this, 49);
        this.z = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.U, (o0) this.f4, m3Var.S3, this.X1, w1Var.L9, 12));
        int i8 = 2;
        this.A = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.U, (o0) this.f4, m3Var.S3, this.X1, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.j2, this.h2, i8));
        this.B = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.U, (o0) this.f4, m3Var.S3, this.X1, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.j2, this.h2, i8));
        this.F = dagger.internal.c.a(dagger.internal.d.a());
        this.o2 = n0.n(w1Var, m3Var, this, 50);
        this.E2 = n0.n(w1Var, m3Var, this, 51);
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.K7, w1Var.L7, w1Var.N, w1Var.r, w1Var.U7, 11));
        this.G = cVarA;
        this.H = k0.h(in.swiggy.android.compose.screen.host.o6.k(cVarA, w1Var.N, w1Var.f40459d, m3Var.o2), w1Var.r);
        o0 o0Var14 = new o0(w1Var, m3Var, this, 52, 29);
        this.q4 = o0Var14;
        dagger.internal.c cVarA2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, o0Var14, this.j2, m3Var.o2, w1Var.Q, 2));
        this.I = cVarA2;
        this.J = k0.f(cVarA2);
        int i9 = 3;
        this.K = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0((o0) this.d4, this.f39534k, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, m3Var.o2, w1Var.l3, this.j2, i9));
        this.L = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0((o0) this.d4, this.f39534k, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, m3Var.o2, w1Var.l3, this.j2, i9));
        dagger.internal.c cVarA3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0((o0) this.d4, this.f39534k, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, m3Var.o2, w1Var.l3, this.j2, i9));
        this.N = cVarA3;
        this.O = in.swiggy.android.compose.screen.host.o6.j(l0.r(w1Var.l3, w1Var.N, this.K, this.L, cVarA3));
        this.P = l0.j(w1Var.t);
        this.Q = l0.p(w1Var.G5);
        this.R = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.U, w1Var.U7, w1Var.Ra, w1Var.f40463h, w1Var.r, w1Var.W7, w1Var.Sa, w1Var.K7, w1Var.L7, this.X1, 2));
        dagger.internal.c cVarA4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, (o0) this.m4, this.U, w1Var.f40465j, w1Var.Sa, w1Var.f40463h, 15));
        this.S = cVarA4;
        this.V = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.N, w1Var.r, w1Var.f40465j, w1Var.f40459d, w1Var.f40466k, this.R, cVarA4, new o0(w1Var, m3Var, this, 53, 29), w1Var.Ra, w1Var.f40463h));
        this.W = k0.o(w1Var.l3, this.E, w1Var.s9, w1Var.n9);
        dagger.internal.c cVarI = k0.i(w1Var.m7);
        this.X = cVarI;
        this.Y = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, (o0) this.d4, this.R, this.S, this.W, this.f39534k, w1Var.K7, m3Var.n2, w1Var.L7, cVarI, w1Var.s3));
        this.Z = dagger.internal.c.a(dagger.internal.d.a());
        this.c0 = l0.h(k0.y(w1Var.s9, w1Var.n9, w1Var.l3), this.E);
        this.A0 = k0.g(k0.j(w1Var.s9, w1Var.n9, w1Var.l3), this.E);
        this.C0 = l0.A(this.X1);
        this.r4 = new o0(w1Var, m3Var, this, 54, 29);
        this.F2 = n0.n(w1Var, m3Var, this, 55);
        dagger.internal.e eVarN2 = n0.n(w1Var, m3Var, this, 56);
        this.Q2 = eVarN2;
        this.c1 = l0.o(m3Var.o2, w1Var.r, w1Var.N, this.F2, eVarN2);
        dagger.internal.e eVarN3 = n0.n(w1Var, m3Var, this, 57);
        v1 v1Var3 = w1Var.r;
        o0 o0Var15 = (o0) this.r4;
        dagger.internal.e eVar = w1Var.t;
        dagger.internal.e eVar2 = w1Var.r9;
        dagger.internal.e eVar3 = this.T1;
        dagger.internal.c cVarA5 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(v1Var3, o0Var15, eVar, eVar2, eVar3, w1Var.o, m3Var.o2, eVar3, this.c1, m3Var.w2, eVarN3, w1Var.N, w1Var.j9, this.j2, 1));
        this.e1 = cVarA5;
        this.g1 = k0.C(cVarA5);
        this.R2 = n0.n(w1Var, m3Var, this, 58);
        dagger.internal.e eVarN4 = n0.n(w1Var, m3Var, this, 59);
        this.q3 = eVarN4;
        this.p1 = k0.w(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.t, w1Var.r, w1Var.f40459d, w1Var.Y, w1Var.f40467l, this.R2, eVarN4, 8)));
        this.x1 = k0.b(w1Var.N, l0.k(w1Var.f40463h, l0.u(w1Var.K7, w1Var.L7, w1Var.r, w1Var.N)), this.X1);
        this.y1 = l0.i(in.swiggy.android.compose.screen.host.o6.A(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.r, w1Var.t, (o0) this.h4, w1Var.Fa, w1Var.Va, m0.h(w1Var.K7, w1Var.y9, w1Var.L7, w1Var.r, w1Var.f40459d), m3Var.V3))), w1Var.K7, w1Var.L7, w1Var.N);
        int i10 = 29;
        o0 o0Var16 = new o0(w1Var, m3Var, this, 61, i10);
        this.s4 = o0Var16;
        o0 o0Var17 = new o0(w1Var, m3Var, this, 62, i10);
        this.t4 = o0Var17;
        this.A1 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, o0Var16, o0Var17, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, m3Var.o2, w1Var.o, w1Var.l3, 1));
        this.C1 = l0.g(this.A1, dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, (o0) this.s4, (o0) this.t4, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, m3Var.o2, w1Var.o, w1Var.l3, 0)));
        int i11 = 29;
        this.U1 = dagger.internal.c.a(new in.swiggy.android.widget.griddishfirst.f(w1Var.L9, w1Var.r, w1Var.f40463h, w1Var.L7, w1Var.K7, m3Var.w2, w1Var.o, m3Var.o2, this.T1, w1Var.f40466k, w1Var.f40459d, w1Var.u5, w1Var.f40467l, w1Var.s, this.F2, w1Var.s3, this.p, new o0(w1Var, m3Var, this, 63, i11), new o0(w1Var, m3Var, this, 64, i11), new o0(w1Var, m3Var, this, 65, i11), new o0(w1Var, m3Var, this, 66, i11), (o0) this.Z3, (o0) this.c4, (o0) this.a4, w1Var.f40465j, (o0) this.b4, w1Var.o9, w1Var.p9, w1Var.H5, m3Var.y2, this.Q2, this.X1, this.j2, new o0(w1Var, m3Var, this, 67, i11)));
        o0 o0Var18 = new o0(w1Var, m3Var, this, 68, 29);
        this.u4 = o0Var18;
        this.V1 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.l3, o0Var18, this.p, m3Var.y2, 1));
        int i12 = 29;
        this.v4 = new o0(w1Var, m3Var, this, 70, i12);
        this.Y1 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.t, w1Var.r, w1Var.N, m3Var.o2, w1Var.f40466k, w1Var.f40459d, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.p, new o0(w1Var, m3Var, this, 69, i12), 5));
        this.Z1 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.f40466k, w1Var.f40459d, w1Var.t, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.p, new o0(w1Var, m3Var, this, 71, 29), 6));
        dagger.internal.c cVar = m6.f40001a;
        o0 o0Var19 = new o0(w1Var, m3Var, this, 72, 29);
        this.w4 = o0Var19;
        this.a2 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(w1Var.t, w1Var.r, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.G7, w1Var.Z, w1Var.K7, w1Var.L7, m3Var.o2, this.T1, w1Var.f40463h, this.p, w1Var.s3, w1Var.f40465j, (o0) this.v4, cVar, o0Var19, 6));
        this.b2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0((o0) this.q4, w1Var.o, m3Var.o2, w1Var.r9, this.T1, (o0) this.v4, this.p, w1Var.f40463h, (o0) this.w4, m3Var.S3, 4));
        this.c2 = dagger.internal.c.a(new in.swiggy.android.accounts.viewmodel.n(w1Var.t, w1Var.y9, w1Var.f40463h, (o0) this.q4, w1Var.o, m3Var.o2, this.T1, w1Var.K7, w1Var.L7, w1Var.x9, w1Var.r, w1Var.N, w1Var.Q, w1Var.f40459d, m3Var.n2, this.p, this.E, w1Var.ab, this.j2, new o0(w1Var, m3Var, this, 73, 29), 3));
        this.d2 = dagger.internal.c.a(new in.swiggy.android.mxn.grid.basevm.g(this.H, this.J, this.O, this.P, this.Q, this.V, this.Y, this.Z, this.c0, this.A0, this.C0, this.g1, w1Var.f40459d, w1Var.f40465j, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.Ta, w1Var.f40466k, this.p1, w1Var.E3, this.x1, this.y1, m3Var.o2, w1Var.I, w1Var.f40463h, this.X, new o0(w1Var, m3Var, this, 60, 29), w1Var.l3, this.X1, w1Var.H7));
        dagger.internal.c cVarH = com.swiggy.assure.v1.x0.h(this.U);
        this.e2 = cVarH;
        this.f2 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(w1Var.G5, w1Var.N, w1Var.Qa, w1Var.s, w1Var.f40467l, w1Var.u5, this.T1, this.z, m3Var.o2, m3Var.n2, this.d2, cVarH, w1Var.f40463h, w1Var.r, w1Var.t));
        this.i2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.U, (o0) this.f4, m3Var.S3, this.X1, w1Var.L9, 12));
        this.k2 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.d2, dagger.internal.c.a(dagger.internal.d.a()), w1Var.q9, w1Var.U7, w1Var.f40463h, w1Var.W7, w1Var.L7, w1Var.K7, w1Var.f40467l, w1Var.La, w1Var.s, w1Var.Qa, w1Var.s3, w1Var.f40465j, (o0) this.l4, (o0) this.o4, w1Var.Y, (o0) this.f4, this.X1, this.h2, m3Var.S3, 1));
        this.l2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, (o0) this.e4, w1Var.N, w1Var.r, m3Var.o2, w1Var.H7, w1Var.K7, w1Var.Ca, w1Var.f40463h, (o0) this.i4, w1Var.I, w1Var.La, this.X1, 1));
        this.m2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, w1Var.K7, w1Var.N, m3Var.o2, w1Var.I, w1Var.Y, w1Var.La, w1Var.t, (o0) this.i4, (o0) this.e4, new o0(w1Var, m3Var, this, 74, 29), this.X1, this.h2, 2));
        dagger.internal.a aVar = w1Var.N;
        v1 v1Var4 = w1Var.r;
        this.p2 = in.swiggy.android.compose.screen.host.o6.e(aVar, this.f39534k, this.h2, this.X1, v1Var4);
        int i13 = 3;
        this.q2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.K7, w1Var.t, m3Var.o2, w1Var.E3, w1Var.I, w1Var.N, w1Var.H7, (o0) this.i4, (o0) this.e4, w1Var.f40463h, this.X1, this.h2, i13));
        v1 v1Var5 = w1Var.K7;
        this.r2 = com.swiggy.assure.v1.x0.f(w1Var.N, w1Var.t, w1Var.H7, v1Var5);
        v1 v1Var6 = w1Var.K7;
        this.s2 = in.swiggy.android.compose.screen.host.o6.f(w1Var.N, w1Var.t, m3Var.o2, v1Var6, w1Var.r);
        int i14 = 29;
        o0 o0Var20 = new o0(w1Var, m3Var, this, 75, i14);
        this.x4 = o0Var20;
        o0 o0Var21 = new o0(w1Var, m3Var, this, 76, i14);
        this.y4 = o0Var21;
        this.t2 = com.swiggy.assure.v1.x0.g(dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(o0Var20, o0Var21, w1Var.r, 18)), w1Var.r);
        this.u2 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p((o0) this.x4, (o0) this.y4, w1Var.N, 17));
        this.v2 = in.swiggy.android.compose.screen.host.o6.d(w1Var.N);
        this.w2 = in.swiggy.android.compose.screen.host.o6.l(m3Var.o2);
        this.x2 = in.swiggy.android.compose.screen.host.o6.l(m3Var.o2);
        int i15 = 8;
        this.y2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, m3Var.n2, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, i15));
        this.z2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, m3Var.n2, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, i15));
        int i16 = 29;
        this.z4 = new o0(w1Var, m3Var, this, 77, i16);
        this.A2 = dagger.internal.c.a(dagger.internal.d.a());
        this.B2 = com.swiggy.assure.v1.x0.i(w1Var.r, w1Var.N, this.X1);
        this.r3 = dagger.internal.b.b(new o0(w1Var, m3Var, this, 48, i16));
        this.s3 = n0.n(w1Var, m3Var, this, 80);
        this.t3 = n0.n(w1Var, m3Var, this, 79);
        this.y3 = n0.n(w1Var, m3Var, this, 81);
        this.C2 = m0.d(w1Var.N, w1Var.t, n0.n(w1Var, m3Var, this, 82), w1Var.r);
        this.D2 = dagger.internal.c.a(dagger.internal.d.a());
        w1 w1Var2 = this.b;
        this.G2 = k0.e(w1Var2.N, w1Var2.r, w1Var2.f40463h);
        m3 m3Var2 = this.f39526c;
        e3 e3Var = (e3) this.W3;
        dagger.internal.e eVarB = dagger.internal.b.b(new o0(w1Var2, m3Var2, e3Var, 83, 29));
        this.z3 = eVarB;
        this.H2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var2.r, w1Var2.K7, w1Var2.L7, m3Var2.o2, w1Var2.N, w1Var2.t, eVarB, w1Var2.l3, i13));
        this.I2 = k0.c(w1Var2.N, w1Var2.t);
        this.J2 = l0.s(w1Var2.r, w1Var2.N, w1Var2.K7, w1Var2.L7);
        this.K2 = l0.q(w1Var2.r, w1Var2.N);
        this.L2 = in.swiggy.android.compose.screen.host.o6.z(w1Var2.N, w1Var2.r, w1Var2.t);
        this.M2 = k0.l(w1Var2.r, w1Var2.N);
        this.N2 = k0.m(w1Var2.r, w1Var2.N, w1Var2.t);
        this.O2 = l0.s(w1Var2.r, w1Var2.N, w1Var2.K7, w1Var2.L7);
        this.P2 = m0.g(w1Var2.N, w1Var2.r, w1Var2.u5);
        this.S2 = l0.z(w1Var2.N, w1Var2.r);
        this.G3 = n0.n(w1Var2, m3Var2, e3Var, 84);
        dagger.internal.c cVarV = k0.v(w1Var2.N, w1Var2.r);
        this.T2 = cVarV;
        dagger.internal.c cVar2 = this.J2;
        dagger.internal.c cVar3 = this.K2;
        dagger.internal.c cVar4 = this.L2;
        dagger.internal.c cVar5 = this.M2;
        dagger.internal.c cVar6 = this.N2;
        dagger.internal.c cVar7 = this.O2;
        dagger.internal.c cVar8 = this.P2;
        dagger.internal.c cVar9 = this.S2;
        v1 v1Var7 = w1Var2.r;
        dagger.internal.e eVar4 = w1Var2.f40459d;
        dagger.internal.a aVar2 = w1Var2.N;
        v1 v1Var8 = w1Var2.K7;
        v1 v1Var9 = w1Var2.L7;
        dagger.internal.e eVar5 = w1Var2.g3;
        dagger.internal.e eVar6 = w1Var2.s3;
        dagger.internal.e eVar7 = w1Var2.f40463h;
        this.U2 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9, v1Var7, eVar4, aVar2, v1Var8, v1Var9, eVar5, eVar6, eVar7, this.X1, this.G3, this.M, cVarV, w1Var2.G7, eVar7, w1Var2.f40467l));
        dagger.internal.c cVar10 = this.J2;
        dagger.internal.c cVar11 = this.K2;
        dagger.internal.c cVar12 = this.L2;
        dagger.internal.c cVar13 = this.M2;
        dagger.internal.c cVar14 = this.N2;
        dagger.internal.c cVar15 = this.O2;
        dagger.internal.c cVar16 = this.P2;
        dagger.internal.c cVar17 = this.S2;
        v1 v1Var10 = w1Var2.r;
        dagger.internal.e eVar8 = w1Var2.f40459d;
        dagger.internal.a aVar3 = w1Var2.N;
        v1 v1Var11 = w1Var2.K7;
        v1 v1Var12 = w1Var2.L7;
        dagger.internal.e eVar9 = w1Var2.g3;
        dagger.internal.e eVar10 = w1Var2.s3;
        dagger.internal.e eVar11 = w1Var2.f40463h;
        this.V2 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar10, cVar11, cVar12, cVar13, cVar14, cVar15, cVar16, cVar17, v1Var10, eVar8, aVar3, v1Var11, v1Var12, eVar9, eVar10, eVar11, this.G3, this.M, this.T2, w1Var2.G7, eVar11, w1Var2.f40467l, aVar3, 0));
        dagger.internal.c cVar18 = this.J2;
        dagger.internal.c cVar19 = this.K2;
        dagger.internal.c cVar20 = this.L2;
        dagger.internal.c cVar21 = this.M2;
        dagger.internal.c cVar22 = this.N2;
        dagger.internal.c cVar23 = this.O2;
        dagger.internal.c cVar24 = this.P2;
        dagger.internal.c cVar25 = this.S2;
        v1 v1Var13 = w1Var2.r;
        dagger.internal.e eVar12 = w1Var2.f40459d;
        dagger.internal.a aVar4 = w1Var2.N;
        v1 v1Var14 = w1Var2.K7;
        v1 v1Var15 = w1Var2.L7;
        dagger.internal.e eVar13 = w1Var2.g3;
        dagger.internal.e eVar14 = w1Var2.s3;
        dagger.internal.e eVar15 = w1Var2.f40463h;
        this.W2 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar18, cVar19, cVar20, cVar21, cVar22, cVar23, cVar24, cVar25, v1Var13, eVar12, aVar4, v1Var14, v1Var15, eVar13, eVar14, eVar15, this.G3, this.M, this.T2, w1Var2.G7, eVar15, w1Var2.f40467l, aVar4, 1));
        v1 v1Var16 = w1Var2.r;
        this.X2 = l0.n(w1Var2.t, this.j2, v1Var16, w1Var2.l3);
        this.Y2 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(this.J2, this.K2, this.L2, this.M2, this.N2, this.O2, this.P2, this.S2, w1Var2.r, w1Var2.f40459d, w1Var2.N, w1Var2.K7, w1Var2.L7, w1Var2.g3, w1Var2.s3, w1Var2.f40463h, this.X1, this.G3, 1));
        this.Z2 = l0.l(w1Var2.t, this.j2, w1Var2.r);
        this.a3 = m0.c(w1Var2.N, m3Var2.o2, this.U);
        this.b3 = k0.u(w1Var2.N, m3Var2.o2);
        v1 v1Var17 = w1Var2.u5;
        this.c3 = l0.e(w1Var2.N, m3Var2.o2, v1Var17, w1Var2.r);
        v1 v1Var18 = w1Var2.u5;
        this.d3 = l0.e(w1Var2.N, m3Var2.o2, v1Var18, w1Var2.r);
        this.e3 = in.swiggy.android.compose.screen.host.o6.h(w1Var2.N, w1Var2.r, m3Var2.o2);
        m();
        j();
        int i17 = 29;
        this.T3 = dagger.internal.b.b(new o0(w1Var, m3Var, this, 100, i17));
        this.U3 = n0.n(w1Var, m3Var, this, 95);
        this.G4 = new o0(w1Var, m3Var, this, 94, i17);
    }

    public static void a(e3 e3Var, in.swiggy.android.feature.listing.factories.c cVar) {
        cVar.W = (in.swiggy.android.apputils.d0) e3Var.b.l3.get();
    }

    public static void b(e3 e3Var, in.swiggy.android.dinersone.viewmodel.scenes.i iVar) {
        w1 w1Var = e3Var.b;
        iVar.K = dagger.internal.b.a(w1Var.s7);
        in.swiggy.android.food.helpers.a aVar = new in.swiggy.android.food.helpers.a();
        aVar.b = (in.swiggy.android.discovery.pageskeleton.request.b) ((o0) e3Var.Y3).get();
        aVar.f50837c = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        aVar.f50838d = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        iVar.L = aVar;
        iVar.M = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        iVar.N = (io.reactivex.processors.b) e3Var.E.get();
        iVar.O = (dagger.b) e3Var.f39530g.f27364a;
        iVar.P = (dagger.b) e3Var.f39532i.f27364a;
        m3 m3Var = e3Var.f39526c;
        iVar.Q = (dagger.b) m3Var.C2.f27364a;
        iVar.R = dagger.internal.b.a(m3Var.D2);
        iVar.S = (in.swiggy.android.instamart.repository.k) w1Var.Y.get();
        iVar.T = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        iVar.U = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        iVar.V = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        iVar.W = new in.swiggy.android.doutils.viewmodels.a();
        iVar.X = (in.swiggy.android.splashcommon.b) m3Var.C1.get();
        iVar.Y = dagger.internal.b.a(e3Var.p0);
        iVar.Z = (in.swiggy.android.fragments.p004dynamicwidget.k) w1Var.c8.get();
        iVar.c0 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        iVar.p0 = dagger.internal.b.a(w1Var.N);
        iVar.A0 = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
        iVar.C0 = (SharedPreferences) w1Var.f40459d.get();
        iVar.c1 = dagger.internal.b.a(e3Var.u3);
        iVar.e1 = in.swiggy.android.config.e.k();
        iVar.g1 = (in.swiggy.android.swiggylocation.reverseGeocode.a) w1Var.p3.get();
        iVar.p1 = (in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get();
        iVar.x1 = (in.swiggy.android.discovery.services.a) e3Var.O3.get();
        iVar.y1 = (io.reactivex.internal.disposables.a) e3Var.T1.get();
        iVar.A1 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
        iVar.C1 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        iVar.T1 = (in.swiggy.android.apputils.relevance.a) ((o0) e3Var.E4).get();
        iVar.U1 = (in.swiggy.android.feature.header.e) w1Var.G9.get();
        iVar.V1 = dagger.internal.b.a(e3Var.f39533j);
        iVar.W1 = (dagger.b) ((dagger.internal.c) e3Var.L4).f27364a;
        iVar.X1 = (dagger.b) e3Var.B3.f27364a;
        iVar.Y1 = (in.swiggy.android.deeplink.interfaces.b) w1Var.U2.get();
        iVar.Z1 = dagger.internal.b.a(w1Var.Q2);
        iVar.a2 = dagger.internal.b.a(w1Var.f40467l);
        com.google.android.exoplayer2.util.r rVar = new com.google.android.exoplayer2.util.r(9, false);
        rVar.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        iVar.b2 = rVar;
        iVar.c2 = dagger.internal.b.a((o0) e3Var.B4);
        iVar.d2 = (in.swiggy.android.swiggylocation.base.a) w1Var.f40468m.get();
        iVar.e2 = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
    }

    public static void c(e3 e3Var, in.swiggy.android.discovery.pageviewmodels.c0 c0Var) {
        e3Var.getClass();
        m3 m3Var = e3Var.f39526c;
        in.swiggy.android.tejas.api.c cVar = (in.swiggy.android.tejas.api.c) m3Var.h2.get();
        Map map = (Map) m3Var.Q2.get();
        w1 w1Var = e3Var.b;
        c0Var.F = new in.swiggy.android.tejas.feature.discovery.homev2.b(cVar, map, (in.swiggy.android.tejas.feature.discovery.homev2.d) w1Var.ia.get());
        c0Var.G = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        c0Var.H = (ICartOperationsService) w1Var.A0.get();
        c0Var.I = dagger.internal.b.a(e3Var.p0);
        c0Var.J = dagger.internal.b.a(e3Var.u3);
        c0Var.K = (in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) w1Var.y1.get();
        c0Var.L = (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get();
        c0Var.M = (dagger.b) e3Var.H3.f27364a;
        c0Var.N = (in.swiggy.android.landingkit.b) w1Var.eb.get();
        c0Var.O = (io.reactivex.processors.b) e3Var.f39531h.get();
        c0Var.P = w1Var.B0();
        c0Var.Q = (in.swiggy.android.feature.landing.croutonbanner.b) w1Var.C9.get();
        c0Var.S = (in.swiggy.android.ratingkit.a) m3Var.r2.get();
        c0Var.T = (in.swiggy.android.swiggylocation.utils.locationRefreshUtils.a) w1Var.J7.get();
        c0Var.U = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        c0Var.V = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
        c0Var.W = (in.swiggy.android.repositories.saveablecontexts.d) w1Var.I5.get();
        c0Var.X = (in.swiggy.android.tejas.feature.discovery.homev2.d) w1Var.ia.get();
        c0Var.Y = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        c0Var.Z = (dagger.b) e3Var.I3.f27364a;
        c0Var.c0 = (dagger.b) w1Var.F7.f27364a;
        c0Var.p0 = (dagger.b) e3Var.J3.f27364a;
        c0Var.A0 = (dagger.b) e3Var.K3.f27364a;
        c0Var.C0 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        c0Var.c1 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        c0Var.e1 = (in.swiggy.android.feature.splash.a) m3Var.U1.get();
        c0Var.g1 = new in.swiggy.android.discovery.usecases.e((in.swiggy.android.mndutils.h) w1Var.q9.get(), e3Var.A(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) e3Var.f39527d.get(), (Handler) e3Var.T1.get());
        c0Var.p1 = new in.swiggy.android.feature.homevideopopup.c((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get());
        c0Var.x1 = (in.swiggy.android.fragments.p004dynamicwidget.k) w1Var.c8.get();
        c0Var.y1 = new in.swiggy.android.discovery.permissions.pushnotification.a((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get());
        c0Var.A1 = (in.swiggy.android.feature.dbbpopup.datamanager.d) w1Var.N8.get();
        c0Var.C1 = (in.swiggy.android.mndutils.e) m3Var.X1.get();
        c0Var.T1 = (dagger.b) e3Var.U1.f27364a;
        c0Var.U1 = (dagger.b) m3Var.C2.f27364a;
        c0Var.V1 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        c0Var.W1 = (in.swiggy.android.mndutils.g) w1Var.ha.get();
        c0Var.X1 = (in.swiggy.android.utils.w) w1Var.Y1.get();
        c0Var.Y1 = (in.swiggy.android.mndutils.f) w1Var.ga.get();
        c0Var.Z1 = (in.swiggy.android.apputils.relevance.a) ((f3) e3Var.D4).get();
        c0Var.a2 = (in.swiggy.android.mndutils.d) w1Var.fb.get();
        c0Var.b2 = dagger.internal.b.a((f3) e3Var.E4);
        c0Var.c2 = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        c0Var.d2 = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        c0Var.e2 = (MutableLiveData) e3Var.r3.get();
        c0Var.g2 = (in.swiggy.android.overlay.handler.b) w1Var.J6.get();
        c0Var.h2 = (io.reactivex.internal.disposables.a) e3Var.U.get();
        c0Var.i2 = (in.swiggy.android.mndutils.locationintelligence.a) w1Var.I9.get();
        in.swiggy.android.food.helpers.a aVar = new in.swiggy.android.food.helpers.a();
        aVar.b = (in.swiggy.android.discovery.pageskeleton.request.b) ((f3) e3Var.G4).get();
        aVar.f50837c = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        aVar.f50838d = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        c0Var.j2 = aVar;
        c0Var.k2 = (IFeatureFlags) w1Var.f40463h.get();
        c0Var.l2 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        c0Var.m2 = (in.swiggy.android.discovery.contextualtrigger.triggers.d) m3Var.B3.get();
        c0Var.n2 = (in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c) e3Var.N3.get();
        c0Var.o2 = (in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a) ((f3) e3Var.H4).get();
        c0Var.p2 = (in.swiggy.android.utils.locationdefaulting.a) w1Var.u7.get();
        c0Var.q2 = dagger.internal.b.a(w1Var.p1);
        c0Var.r2 = dagger.internal.b.a(e3Var.z3);
        c0Var.s2 = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
        c0Var.t2 = (in.swiggy.matchhours.ui.margin.a) m3Var.B3.get();
        dagger.internal.b.a((f3) e3Var.I4);
        c0Var.u2 = dagger.internal.b.a(w1Var.ib);
        c0Var.v2 = dagger.internal.b.a(w1Var.hb);
        c0Var.w2 = dagger.internal.b.a(w1Var.gb);
        c0Var.x2 = dagger.internal.b.a(w1Var.kb);
        c0Var.y2 = dagger.internal.b.a((f3) e3Var.h4);
        c0Var.z2 = dagger.internal.b.a(w1Var.f40468m);
        c0Var.A2 = (ICartServiceProvider) m3Var.w2.get();
        c0Var.A4 = (in.swiggy.android.discovery.permissions.pushnotification.c) w1Var.i9.get();
    }

    public static void d(e3 e3Var, in.swiggy.android.widget.item.meals.d dVar) {
        dVar.f74521e = e3Var.i();
        dVar.f74522f = (in.swiggy.android.dish.impl.a) e3Var.W1.get();
        w1 w1Var = e3Var.b;
        dVar.f74523g = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        dVar.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        dVar.f74525i = (IFeatureFlags) w1Var.f40463h.get();
        dVar.f74526j = (SharedPreferences) w1Var.f40459d.get();
        dVar.f74527k = (in.swiggy.android.apputils.c0) w1Var.s3.get();
        dVar.f74520d = (in.swiggy.android.dishkit.interfaces.a) e3Var.X1.get();
        dVar.f74528l = (in.swiggy.android.listingkit.handlers.c) e3Var.C.get();
    }

    public static void e(e3 e3Var, in.swiggy.android.feature.listing.factories.f fVar) {
        fVar.f0 = (in.swiggy.android.mxn.grid.nativemxn.j) ((f3) e3Var.l4).get();
        fVar.d0 = (in.swiggy.android.listingkit.handlers.a) e3Var.f39533j.get();
        fVar.e0 = (in.swiggy.android.listingkit.handlers.c) e3Var.C.get();
    }

    public in.swiggy.android.mndutils.n A() {
        w1 w1Var = this.b;
        return new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (SharedPreferences) w1Var.f40459d.get());
    }

    public Set B() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) this.f3.f27364a));
    }

    public final Set C() {
        switch (this.f39525a) {
            case 0:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) this.v2.f27364a));
            default:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) this.i3.f27364a));
        }
    }

    public final Set D() {
        int i2 = this.f39525a;
        w1 w1Var = this.b;
        m3 m3Var = this.f39526c;
        switch (i2) {
            case 0:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(i(), (dagger.b) this.p2.f27364a, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((o0) this.i4).get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.gridsectionfactory.view.a) ((o0) this.e4).get(), dagger.internal.b.a(w1Var.E3), dagger.internal.b.a(w1Var.La), (SharedPreferences) w1Var.I.get()));
            default:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(i(), (dagger.b) this.c3.f27364a, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) this.u4).get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.gridsectionfactory.view.a) ((f3) this.f4).get(), dagger.internal.b.a(w1Var.E3), dagger.internal.b.a(w1Var.La), (SharedPreferences) w1Var.I.get()));
        }
    }

    public final Set E() {
        switch (this.f39525a) {
            case 0:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) this.u2.f27364a));
            default:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) this.h3.f27364a));
        }
    }

    public final Set F() {
        int i2 = this.f39525a;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (dagger.b) this.w2.f27364a, (dagger.b) this.x2.f27364a));
            default:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (dagger.b) this.j3.f27364a, (dagger.b) this.k3.f27364a));
        }
    }

    public final Set G() {
        switch (this.f39525a) {
            case 0:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) this.y2.f27364a, (dagger.b) this.z2.f27364a));
            default:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) this.l3.f27364a, (dagger.b) this.m3.f27364a));
        }
    }

    public final Set H() {
        switch (this.f39525a) {
            case 0:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) this.t2.f27364a));
            default:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) this.g3.f27364a));
        }
    }

    public final Set I() {
        switch (this.f39525a) {
            case 0:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) this.f39535l.f27364a));
            default:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) this.p3.f27364a));
        }
    }

    public final Set J() {
        switch (this.f39525a) {
            case 0:
                return ImmutableSet.q((in.swiggy.android.viewmodelfactoryutils.e) this.r3.get(), (in.swiggy.android.viewmodelfactoryutils.e) this.M3.get());
            default:
                in.swiggy.android.viewmodelfactoryutils.e eVar = (in.swiggy.android.viewmodelfactoryutils.e) this.g2.get();
                in.swiggy.android.viewmodelfactoryutils.e eVar2 = (in.swiggy.android.viewmodelfactoryutils.e) this.q3.get();
                in.swiggy.android.widget.grid.rxcards.factory.b bVar = new in.swiggy.android.widget.grid.rxcards.factory.b((in.swiggy.android.listingkit.interfaces.e) this.Q2.get(), (in.swiggy.android.listingkit.interfaces.e) this.R2.get(), (in.swiggy.android.listingkit.handlers.c) this.C.get(), (String) this.f39527d.get(), (io.reactivex.internal.disposables.a) this.U.get(), ((Boolean) this.f39526c.S3.get()).booleanValue(), (IFeatureFlags) this.b.f40463h.get());
                p(bVar);
                return ImmutableSet.r(eVar, eVar2, bVar);
        }
    }

    public Set K() {
        return ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]);
    }

    public in.swiggy.android.tejas.feature.discovery.pageskeleton.d L() {
        w1 w1Var = this.b;
        return new in.swiggy.android.tejas.feature.discovery.pageskeleton.d(new in.swiggy.android.tejas.feature.discovery.pageskeleton.c(in.swiggy.android.launchApi.aggregated.b.k((Retrofit) w1Var.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.a(x(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.j(x()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.d(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.e()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.i());
    }

    public in.swiggy.android.dodineoutwidgets.factories.b f() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dodineoutwidgets.factories.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f39526c.o2.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), new in.swiggy.android.web.intentChooser.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())), (String) this.f39527d.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get());
    }

    public in.swiggy.android.dodineoutwidgets.factories.p g() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dodineoutwidgets.factories.p((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f39526c.o2.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), new in.swiggy.android.web.intentChooser.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())));
    }

    public in.swiggy.android.dinersone.viewmodel.scenes.a h() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dinersone.viewmodel.scenes.a((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.dosceneshome.repository.a) this.f39526c.i2.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
    }

    public final in.swiggy.android.dynamicwidget.common.theme.d i() {
        int i2 = this.f39525a;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                break;
        }
        return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        int i2 = this.f39525a;
        w1 w1Var = this.b;
        m3 m3Var = this.f39526c;
        switch (i2) {
            case 0:
                DineoutScenesFragment dineoutScenesFragment = (DineoutScenesFragment) obj;
                dineoutScenesFragment.O = (dagger.android.c) m3Var.C0.get();
                dineoutScenesFragment.Q = (o0) this.F4;
                dineoutScenesFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                dineoutScenesFragment.Y = dagger.internal.b.a(w1Var.E2);
                dineoutScenesFragment.C0 = (in.swiggy.android.mndutils.navigation.x4) ((o0) this.G4).get();
                dineoutScenesFragment.c1 = dagger.internal.b.a(w1Var.f40459d);
                dineoutScenesFragment.e1 = (in.swiggy.android.lottieloader.k) w1Var.M2.get();
                dineoutScenesFragment.g1 = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                dineoutScenesFragment.p1 = (IFeatureFlags) w1Var.f40463h.get();
                dineoutScenesFragment.x1 = dagger.internal.b.a(w1Var.s2);
                break;
            default:
                HomeDiscoveryFragment homeDiscoveryFragment = (HomeDiscoveryFragment) obj;
                homeDiscoveryFragment.O = (dagger.android.c) m3Var.C0.get();
                homeDiscoveryFragment.Q = (f3) this.J4;
                homeDiscoveryFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                homeDiscoveryFragment.Y = dagger.internal.b.a(w1Var.E2);
                homeDiscoveryFragment.c0 = (in.swiggy.android.mndutils.navigation.x4) ((f3) this.K4).get();
                homeDiscoveryFragment.p0 = (in.swiggy.android.discovery.services.a) this.U3.get();
                homeDiscoveryFragment.A0 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                homeDiscoveryFragment.C0 = (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get();
                homeDiscoveryFragment.c1 = (in.swiggy.android.fragmentservices.impl.e) this.R3.get();
                homeDiscoveryFragment.e1 = (io.reactivex.disposables.a) this.T.get();
                homeDiscoveryFragment.g1 = (in.swiggy.android.discovery.contextualtrigger.triggers.l) w1Var.X9.get();
                homeDiscoveryFragment.p1 = (in.swiggy.android.searchresults.f) ((f3) this.L4).get();
                break;
        }
    }

    public void j() {
        w1 w1Var = this.b;
        this.D3 = l0.c(w1Var.N, w1Var.Y, w1Var.H7);
        dagger.internal.e eVar = w1Var.v;
        v1 v1Var = w1Var.w7;
        dagger.internal.e eVar2 = w1Var.x1;
        v1 v1Var2 = w1Var.m3;
        dagger.internal.e eVar3 = w1Var.I5;
        dagger.internal.e eVar4 = w1Var.o;
        dagger.internal.e eVar5 = w1Var.f40459d;
        v1 v1Var3 = w1Var.r;
        dagger.internal.a aVar = w1Var.N;
        dagger.internal.e eVar6 = w1Var.t;
        dagger.internal.e eVar7 = w1Var.f40466k;
        dagger.internal.e eVar8 = w1Var.Q;
        dagger.internal.e eVar9 = w1Var.f40465j;
        v1 v1Var4 = w1Var.u5;
        m3 m3Var = this.f39526c;
        this.E3 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar, v1Var, eVar2, v1Var2, eVar3, eVar4, eVar5, v1Var3, v1Var3, aVar, eVar6, eVar6, eVar7, eVar8, eVar9, v1Var4, m3Var.o2, (o0) this.C4, w1Var.Y, 1));
        dagger.internal.c cVarT = l0.t(w1Var.L7, w1Var.K7, m3Var.w2);
        dagger.internal.a aVar2 = w1Var.N;
        this.F3 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(aVar2, m3Var.o2, this.f39534k, (o0) this.u4, cVarT, this.u3, w1Var.s9, w1Var.f40466k, w1Var.f40465j, w1Var.l3, this.T1, w1Var.u5, aVar2, w1Var.t9, w1Var.f40459d));
        this.H3 = l0.b(w1Var.N, m3Var.o2);
        this.I3 = m0.b(w1Var.N, m3Var.o2);
        this.J3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, this.z3, m3Var.o2, w1Var.f40459d, w1Var.t, w1Var.r, 6));
        e3 e3Var = (e3) this.W3;
        this.M3 = dagger.internal.b.b(new o0(w1Var, m3Var, e3Var, 78, 29));
        this.K3 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.K7, w1Var.L7, m3Var.o2, w1Var.N, 4));
        this.H4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(m3Var.o2, w1Var.N, w1Var.r, 29));
        this.I4 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.K7, w1Var.L7, m3Var.o2, w1Var.N, 3));
        this.J4 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(this.x, w1Var.Q, w1Var.L7, w1Var.K7, m3Var.o2, w1Var.N, w1Var.t, w1Var.u5, w1Var.r, w1Var.s, w1Var.f40465j, 3));
        this.K4 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.K7, w1Var.L7, w1Var.t, w1Var.r, w1Var.f40459d, this.u3, (o0) this.f4, 7));
        int i2 = 29;
        dagger.internal.a.a(this.u3, new o0(w1Var, m3Var, e3Var, 47, i2));
        this.N3 = n0.n(w1Var, m3Var, e3Var, 91);
        dagger.internal.a.a(this.p0, dagger.internal.b.b(new o0(w1Var, m3Var, e3Var, 14, i2)));
        this.O3 = n0.n(w1Var, m3Var, e3Var, 92);
        this.E4 = new o0(w1Var, m3Var, e3Var, 93, i2);
        v1 v1Var5 = w1Var.r;
        this.L4 = l0.B(w1Var.t, w1Var.f40463h, v1Var5, w1Var.f40467l);
        this.F4 = new o0(w1Var, m3Var, e3Var, 0, 29);
        this.P3 = n0.n(w1Var, m3Var, e3Var, 96);
        this.Q3 = n0.n(w1Var, m3Var, e3Var, 97);
        this.R3 = n0.n(w1Var, m3Var, e3Var, 98);
        this.S3 = n0.n(w1Var, m3Var, e3Var, 99);
    }

    public void k() {
        w1 w1Var = this.b;
        dagger.internal.e eVar = w1Var.E3;
        dagger.internal.e eVar2 = this.f4;
        dagger.internal.a aVar = w1Var.N;
        v1 v1Var = w1Var.r;
        m3 m3Var = this.f39526c;
        dagger.internal.e eVar3 = m3Var.o2;
        dagger.internal.e eVar4 = w1Var.H7;
        v1 v1Var2 = w1Var.K7;
        dagger.internal.e eVar5 = w1Var.Ca;
        dagger.internal.e eVar6 = w1Var.f40463h;
        dagger.internal.e eVar7 = this.u4;
        this.a3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(eVar, (f3) eVar2, aVar, v1Var, eVar3, eVar4, v1Var2, eVar5, eVar6, (f3) eVar7, w1Var.I, w1Var.La, this.C, 1));
        e3 e3Var = (e3) this.W3;
        this.b3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, w1Var.K7, w1Var.N, m3Var.o2, w1Var.I, w1Var.Y, w1Var.La, w1Var.t, (f3) eVar7, (f3) eVar2, new f3(w1Var, m3Var, e3Var, 67, 4), this.C, this.j2, 2));
        dagger.internal.a aVar2 = w1Var.N;
        v1 v1Var3 = w1Var.r;
        dagger.internal.c cVar = this.f39532i;
        dagger.internal.e eVar8 = this.j2;
        dagger.internal.e eVar9 = this.C;
        this.c3 = in.swiggy.android.compose.screen.host.o6.e(aVar2, cVar, eVar8, eVar9, v1Var3);
        this.d3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.K7, w1Var.t, m3Var.o2, w1Var.E3, w1Var.I, w1Var.N, w1Var.H7, (f3) eVar7, (f3) eVar2, w1Var.f40463h, this.C, this.j2, 3));
        v1 v1Var4 = w1Var.K7;
        this.e3 = com.swiggy.assure.v1.x0.f(w1Var.N, w1Var.t, w1Var.H7, v1Var4);
        v1 v1Var5 = w1Var.K7;
        this.f3 = in.swiggy.android.compose.screen.host.o6.f(w1Var.N, w1Var.t, m3Var.o2, v1Var5, w1Var.r);
        int i2 = 4;
        f3 f3Var = new f3(w1Var, m3Var, e3Var, 68, i2);
        this.x4 = f3Var;
        f3 f3Var2 = new f3(w1Var, m3Var, e3Var, 69, i2);
        this.y4 = f3Var2;
        this.g3 = com.swiggy.assure.v1.x0.g(dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(f3Var, f3Var2, w1Var.r, 18)), w1Var.r);
        this.h3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p((f3) this.x4, (f3) this.y4, w1Var.N, 17));
        this.i3 = in.swiggy.android.compose.screen.host.o6.d(w1Var.N);
        this.j3 = in.swiggy.android.compose.screen.host.o6.l(m3Var.o2);
        this.k3 = in.swiggy.android.compose.screen.host.o6.l(m3Var.o2);
        int i3 = 8;
        this.l3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, m3Var.n2, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, i3));
        this.m3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, m3Var.n2, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, i3));
        this.z4 = new f3(w1Var, m3Var, e3Var, 70, 4);
        this.n3 = dagger.internal.c.a(dagger.internal.d.a());
        this.o3 = com.swiggy.assure.v1.x0.i(w1Var.r, w1Var.N, eVar9);
        this.p3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.K7, w1Var.E3, w1Var.N, m3Var.o2, w1Var.I, this.C, 9));
        int i4 = 4;
        this.q3 = dagger.internal.b.b(new f3(w1Var, m3Var, e3Var, 36, i4));
        dagger.internal.a.a(this.p0, new f3(w1Var, m3Var, e3Var, 1, i4));
        this.r3 = m0.t(w1Var, m3Var, e3Var, 72);
    }

    public void l() {
        e3 e3Var = (e3) this.W3;
        w1 w1Var = this.b;
        m3 m3Var = this.f39526c;
        this.s3 = dagger.internal.b.b(new f3(w1Var, m3Var, e3Var, 73, 4));
        this.t3 = m0.t(w1Var, m3Var, e3Var, 74);
        this.u3 = new dagger.internal.a();
        int i2 = 4;
        this.A4 = new f3(w1Var, m3Var, e3Var, 76, i2);
        this.B4 = new f3(w1Var, m3Var, e3Var, 77, i2);
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.L7, w1Var.o, w1Var.K7, k0.p(w1Var.r, w1Var.f40467l)));
        f3 f3Var = (f3) this.A4;
        dagger.internal.e eVar = m3Var.o2;
        dagger.internal.e eVar2 = w1Var.f40463h;
        dagger.internal.e eVar3 = w1Var.Ja;
        f3 f3Var2 = (f3) this.B4;
        dagger.internal.e eVar4 = m3Var.n2;
        dagger.internal.e eVar5 = this.u4;
        this.v3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(f3Var, eVar, eVar2, eVar3, f3Var2, eVar4, cVarA, (f3) eVar5, this.C, 5));
        int i3 = 4;
        f3 f3Var3 = new f3(w1Var, m3Var, e3Var, 75, i3);
        f3 f3Var4 = new f3(w1Var, m3Var, e3Var, 78, i3);
        f3 f3Var5 = new f3(w1Var, m3Var, e3Var, 79, i3);
        f3 f3Var6 = new f3(w1Var, m3Var, e3Var, 80, i3);
        f3 f3Var7 = new f3(w1Var, m3Var, e3Var, 81, i3);
        this.w3 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0((f3) this.X3, w1Var.N, w1Var.t, (f3) this.f4, this.u3, m3Var.o2, (f3) this.l4, this.f39532i, (f3) eVar5, f3Var3, (f3) this.A4, w1Var.E3, w1Var.I, f3Var4, w1Var.Y, w1Var.v, f3Var5, f3Var6, f3Var7, (f3) this.v4, w1Var.f40463h, 2));
        this.x3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.U7, w1Var.Ka, w1Var.La, (f3) this.m4, m3Var.o2, 0));
        this.y3 = m0.t(w1Var, m3Var, e3Var, 83);
        this.z3 = m0.t(w1Var, m3Var, e3Var, 82);
        int i4 = 4;
        this.C4 = new f3(w1Var, m3Var, e3Var, 84, i4);
        this.A3 = in.swiggy.android.compose.screen.host.o6.i(w1Var.N, w1Var.K7, w1Var.L7);
        this.B3 = k0.n(w1Var.r, w1Var.f40463h);
        this.C3 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(w1Var.K7, w1Var.L7, w1Var.E3, w1Var.f40459d, w1Var.La, w1Var.I, (f3) eVar5, (f3) this.C4, w1Var.Y, w1Var.H7, w1Var.f40465j, (f3) this.w4, this.L2, this.A3, this.B3, in.swiggy.android.compose.screen.host.o6.g(w1Var.N, w1Var.Y, w1Var.K7, w1Var.L7), w1Var.t, new f3(w1Var, m3Var, e3Var, 85, i4), w1Var.f40463h, this.C, this.j2, 3));
        this.D3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(new f3(w1Var, m3Var, e3Var, 86, 4), w1Var.f40463h, 27));
    }

    public void m() {
        w1 w1Var = this.b;
        this.f3 = l0.f(w1Var.N, w1Var.r);
        dagger.internal.a aVar = w1Var.N;
        dagger.internal.e eVar = w1Var.t;
        v1 v1Var = w1Var.r;
        m3 m3Var = this.f39526c;
        this.g3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(aVar, eVar, v1Var, this.U, m3Var.o2, this.T1, 4));
        this.h3 = k0.d(w1Var.N, w1Var.t, w1Var.u5, w1Var.r);
        this.i3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.f40460e, w1Var.r, w1Var.U7, m3Var.o2, 12));
        v1 v1Var2 = w1Var.l3;
        v1 v1Var3 = w1Var.r;
        dagger.internal.e eVar2 = w1Var.t;
        v1 v1Var4 = w1Var.u5;
        dagger.internal.a aVar2 = w1Var.N;
        dagger.internal.e eVar3 = w1Var.f40463h;
        dagger.internal.e eVar4 = this.q4;
        int i2 = 5;
        this.j3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(v1Var2, v1Var3, eVar2, v1Var4, aVar2, eVar3, (o0) eVar4, this.j2, i2));
        this.k3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, (o0) eVar4, this.j2, i2));
        dagger.internal.a aVar3 = new dagger.internal.a();
        this.u3 = aVar3;
        e3 e3Var = (e3) this.W3;
        int i3 = 29;
        this.A4 = new o0(w1Var, m3Var, e3Var, 86, i3);
        o0 o0Var = new o0(w1Var, m3Var, e3Var, 85, i3);
        this.B4 = o0Var;
        this.l3 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, (o0) eVar4, this.j2, w1Var.K7, aVar3, w1Var.H7, o0Var));
        this.m3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, w1Var.t, w1Var.u5, w1Var.N, m3Var.o2, w1Var.f40463h, 18));
        this.n3 = m0.e(w1Var.N, w1Var.t, m3Var.o2, w1Var.r, w1Var.u5);
        this.o3 = l0.d(w1Var.N, w1Var.t, m3Var.o2, w1Var.r, w1Var.u5);
        this.p3 = k0.k(dagger.internal.f.a(new o0(w1Var, m3Var, e3Var, 87, 29)), w1Var.o, w1Var.r, w1Var.N, m3Var.o2);
        o0 o0Var2 = new o0(w1Var, m3Var, e3Var, 88, 29);
        this.C4 = o0Var2;
        dagger.internal.e eVar5 = w1Var.v;
        v1 v1Var5 = w1Var.w7;
        dagger.internal.e eVar6 = w1Var.x1;
        v1 v1Var6 = w1Var.m3;
        dagger.internal.e eVar7 = w1Var.I5;
        dagger.internal.e eVar8 = w1Var.o;
        dagger.internal.e eVar9 = w1Var.f40459d;
        v1 v1Var7 = w1Var.r;
        dagger.internal.a aVar4 = w1Var.N;
        dagger.internal.e eVar10 = w1Var.t;
        this.v3 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar5, v1Var5, eVar6, v1Var6, eVar7, eVar8, eVar9, v1Var7, v1Var7, aVar4, eVar10, eVar10, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, m3Var.o2, o0Var2, w1Var.Y, 1));
        this.w3 = l0.m(m3Var.o2, w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d);
        this.x3 = k0.t(w1Var.N);
        this.A3 = k0.z(w1Var.r, w1Var.t);
        this.L3 = n0.n(w1Var, m3Var, e3Var, 90);
        this.D4 = new o0(w1Var, m3Var, e3Var, 89, 29);
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.f40467l, w1Var.N, w1Var.f40466k, w1Var.r, w1Var.f40463h, w1Var.Y, w1Var.f40459d, w1Var.K7, w1Var.L7, w1Var.o, w1Var.f40465j, w1Var.s3, 1));
        this.B3 = cVarA;
        this.C3 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(this.f39527d, (dagger.internal.e) w1Var.r, w1Var.t, (dagger.internal.e) w1Var.N, m3Var.o2, (dagger.internal.e) this.A3, this.D4, cVarA, w1Var.f40466k, (dagger.internal.e) w1Var.Z, w1Var.f40463h, this.j2));
    }

    public void n(in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar) {
        w1 w1Var = this.b;
        bVar.f69362c = dagger.internal.b.a(w1Var.L7);
        bVar.f69363d = dagger.internal.b.a(w1Var.K7);
        bVar.f69364e = dagger.internal.b.a(w1Var.E3);
        bVar.f69365f = dagger.internal.b.a(this.f39526c.o2);
        bVar.f69366g = dagger.internal.b.a(w1Var.I);
        bVar.f69368i = dagger.internal.b.a(w1Var.N);
        bVar.f69369j = dagger.internal.b.a(w1Var.Y);
    }

    public void o(in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar) {
        w1 w1Var = this.b;
        bVar.f69362c = dagger.internal.b.a(w1Var.L7);
        bVar.f69363d = dagger.internal.b.a(w1Var.K7);
        bVar.f69364e = dagger.internal.b.a(w1Var.E3);
        bVar.f69365f = dagger.internal.b.a(this.f39526c.o2);
        bVar.f69366g = dagger.internal.b.a(w1Var.I);
        bVar.f69368i = dagger.internal.b.a(w1Var.N);
        bVar.f69369j = dagger.internal.b.a(w1Var.Y);
    }

    public void p(in.swiggy.android.widget.grid.rxcards.factory.b bVar) {
        w1 w1Var = this.b;
        bVar.f72945g = dagger.internal.b.a((f3) this.q4);
        bVar.f72946h = new in.swiggy.android.mxn.feature.dynamicwidget.g((in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.dynamicwidget.common.d) ((f3) this.Y3).get(), (in.swiggy.android.dynamicwidget.common.b) ((f3) this.Z3).get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) ((f3) this.d4).get(), (in.swiggy.android.tejas.feature.dynamicwidget.network.a) ((f3) this.a4).get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.mxn.feature.dynamicwidget.h) ((f3) this.c4).get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) this.f39526c.o2.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) w1Var.o9.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) w1Var.p9.get(), (IFeatureFlags) w1Var.f40463h.get());
    }

    public final in.swiggy.android.listingkit.utils.f q() {
        switch (this.f39525a) {
            case 0:
                break;
        }
        return new in.swiggy.android.listingkit.utils.f(r());
    }

    public final in.swiggy.android.listingkit.utils.h r() {
        switch (this.f39525a) {
            case 0:
                break;
        }
        return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public in.swiggy.android.widget.instamart.item.dependencies.a s() {
        w1 w1Var = this.b;
        return new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (o0) this.g4, (IFeatureFlags) w1Var.f40463h.get(), dagger.internal.b.a(w1Var.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), this.X1, w1Var.P0(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), w1Var.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), dagger.internal.b.a(w1Var.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) ((o0) this.h4).get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), w1Var.n0(), w1Var.H(), w1Var.J0(), (in.swiggy.android.imCart.u) w1Var.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) this.f39526c.o2.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var.y9.get(), w1Var.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get());
    }

    public final in.swiggy.android.instamart.alerts.b t() {
        switch (this.f39525a) {
            case 0:
                break;
        }
        return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final Map u() {
        int i2 = this.f39525a;
        m3 m3Var = this.f39526c;
        w1 w1Var = this.b;
        int i3 = 0;
        switch (i2) {
            case 0:
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(18);
                in.swiggy.android.dovoucher.factory.a aVar = new in.swiggy.android.dovoucher.factory.a(0);
                aVar.b = (dagger.b) this.C1.f27364a;
                in.swiggy.android.widget.griddishfirst.b bVarN = in.swiggy.android.compose.screen.host.o6.n(n0VarA, GridSkuCollectionsSection.class, aVar);
                bVarN.f73057c = (dagger.b) this.U1.f27364a;
                bVarN.f73058d = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                bVarN.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                n0VarA.b(GridDishFirstSection.class, bVarN);
                in.swiggy.android.widget.grid.meals.b bVar = new in.swiggy.android.widget.grid.meals.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                bVar.f72382c = (dagger.b) this.V1.f27364a;
                in.swiggy.android.dovoucher.factory.a aVarV = l0.v(n0VarA, GridMealsSection.class, bVar);
                aVarV.b = (dagger.b) this.Y1.f27364a;
                in.swiggy.android.widget.grid.rxcards.similar.a aVarW = l0.w(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.restaurants.a.class, aVarV);
                aVarW.b = (dagger.b) this.Z1.f27364a;
                aVarW.f73018c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                aVarW.f73019d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                aVarW.f73020e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.widget.grid.rxcards.favourite.a aVarA = m0.A(n0VarA, GridSimilarRestaurantSection.class, aVarW);
                aVarA.f72949a = (dagger.b) this.a2.f27364a;
                aVarA.b = (dagger.b) this.b2.f27364a;
                aVarA.f72950c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                aVarA.f72951d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                aVarA.f72952e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                aVarA.f72953f = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                aVarA.f72954g = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                aVarA.f72955h = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                aVarA.f72956i = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                aVarA.f72957j = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.dovoucher.factory.a aVarJ = com.swiggy.assure.v1.x0.j(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class, aVarA);
                aVarJ.b = (dagger.b) this.c2.f27364a;
                n0VarA.b(GridGenericDinersoneRestaurantSection.class, aVarJ);
                in.swiggy.android.mvvm.h hVarC = da.c(w1Var);
                dagger.internal.e eVar = this.i4;
                n0VarA.b(in.swiggy.android.tejas.commons.instamart.grid.models.a.class, new in.swiggy.android.widget.grid.meals.b(hVarC, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((o0) eVar).get()));
                n0VarA.b(GridCategoryCollectionSection.class, new in.swiggy.android.widget.instamart.grid.factory.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((o0) eVar).get()));
                n0VarA.b(CompositeCardSection.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((o0) eVar).get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), da.c(w1Var)));
                n0VarA.b(in.swiggy.android.tejas.im.multicategory.models.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((o0) eVar).get(), 0));
                n0VarA.b(in.swiggy.android.tejas.im.topPicks.c.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((o0) eVar).get(), r()));
                n0VarA.b(in.swiggy.android.tejas.im.valuePerception.a.class, new in.swiggy.android.widget.instamart.grid.factory.d((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), w1Var.n0(), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((o0) eVar).get(), r()));
                n0VarA.b(in.swiggy.android.tejas.im.prebook.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((o0) eVar).get(), 1));
                n0VarA.b(in.swiggy.android.tejas.im.reels.models.b.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.component.reels.c) w1Var.bb.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((o0) eVar).get(), (in.swiggy.android.instamart.repository.d) w1Var.cb.get()));
                n0VarA.b(in.swiggy.android.tejas.im.dynamicItemCard.a.class, new in.swiggy.android.widget.grid.rxcards.similar.a(i(), da.c(w1Var), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((o0) eVar).get(), (dagger.b) this.f39534k.f27364a));
                n0VarA.b(in.swiggy.android.feature.home.bookinghud.b.class, new in.swiggy.android.feature.home.bookinghud.e());
                n0VarA.b(DineoutRestaurantSection.class, new in.swiggy.android.dodineoutwidgets.factories.l((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), new in.swiggy.android.web.intentChooser.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())), (in.swiggy.android.apputils.d0) w1Var.l3.get()));
                return n0VarA.a();
            default:
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(17);
                in.swiggy.android.dovoucher.factory.a aVar2 = new in.swiggy.android.dovoucher.factory.a(i3);
                aVar2.b = (dagger.b) this.K2.f27364a;
                in.swiggy.android.widget.griddishfirst.b bVarN2 = in.swiggy.android.compose.screen.host.o6.n(n0VarA2, GridSkuCollectionsSection.class, aVar2);
                bVarN2.f73057c = (dagger.b) this.M2.f27364a;
                bVarN2.f73058d = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                bVarN2.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                n0VarA2.b(GridDishFirstSection.class, bVarN2);
                in.swiggy.android.widget.grid.meals.b bVar2 = new in.swiggy.android.widget.grid.meals.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                bVar2.f72382c = (dagger.b) this.N2.f27364a;
                in.swiggy.android.dovoucher.factory.a aVarV2 = l0.v(n0VarA2, GridMealsSection.class, bVar2);
                aVarV2.b = (dagger.b) this.O2.f27364a;
                in.swiggy.android.widget.grid.rxcards.similar.a aVarW2 = l0.w(n0VarA2, in.swiggy.android.tejas.feature.home.grid.model.restaurants.a.class, aVarV2);
                aVarW2.b = (dagger.b) this.P2.f27364a;
                aVarW2.f73018c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                aVarW2.f73019d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                aVarW2.f73020e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.widget.grid.rxcards.favourite.a aVarA2 = m0.A(n0VarA2, GridSimilarRestaurantSection.class, aVarW2);
                aVarA2.f72949a = (dagger.b) this.S2.f27364a;
                aVarA2.b = (dagger.b) this.T2.f27364a;
                aVarA2.f72950c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                aVarA2.f72951d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                aVarA2.f72952e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                aVarA2.f72953f = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                aVarA2.f72954g = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                aVarA2.f72955h = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                aVarA2.f72956i = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                aVarA2.f72957j = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.dovoucher.factory.a aVarJ2 = com.swiggy.assure.v1.x0.j(n0VarA2, in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class, aVarA2);
                aVarJ2.b = (dagger.b) this.U2.f27364a;
                n0VarA2.b(GridGenericDinersoneRestaurantSection.class, aVarJ2);
                in.swiggy.android.mvvm.h hVarC2 = da.c(w1Var);
                dagger.internal.e eVar2 = this.u4;
                n0VarA2.b(in.swiggy.android.tejas.commons.instamart.grid.models.a.class, new in.swiggy.android.widget.grid.meals.b(hVarC2, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar2).get()));
                n0VarA2.b(GridCategoryCollectionSection.class, new in.swiggy.android.widget.instamart.grid.factory.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar2).get()));
                n0VarA2.b(CompositeCardSection.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar2).get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), da.c(w1Var)));
                n0VarA2.b(in.swiggy.android.tejas.im.multicategory.models.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar2).get(), 0));
                n0VarA2.b(in.swiggy.android.tejas.im.topPicks.c.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar2).get(), r()));
                n0VarA2.b(in.swiggy.android.tejas.im.valuePerception.a.class, new in.swiggy.android.widget.instamart.grid.factory.d((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), w1Var.n0(), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar2).get(), r()));
                n0VarA2.b(in.swiggy.android.tejas.im.prebook.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar2).get(), 1));
                n0VarA2.b(in.swiggy.android.tejas.im.reels.models.b.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.component.reels.c) w1Var.bb.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar2).get(), (in.swiggy.android.instamart.repository.d) w1Var.cb.get()));
                n0VarA2.b(in.swiggy.android.tejas.im.dynamicItemCard.a.class, new in.swiggy.android.widget.grid.rxcards.similar.a(i(), da.c(w1Var), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((f3) eVar2).get(), (dagger.b) this.f39532i.f27364a));
                n0VarA2.b(in.swiggy.android.feature.home.bookinghud.b.class, new in.swiggy.android.feature.home.bookinghud.e());
                return n0VarA2.a();
        }
    }

    public final Map v() {
        switch (this.f39525a) {
            case 0:
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(16);
                n0VarA.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
                n0VarA.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
                n0VarA.b(in.swiggy.android.dodineoutwidgets.di.a.class, in.swiggy.android.dagger.gifting.a.e());
                return n0VarA.a();
            default:
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(16);
                n0VarA2.b(in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.dagger.gifting.a.k());
                n0VarA2.b(x6.class, i9.g());
                n0VarA2.b(in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.tejas.feature.trackv3.b.b());
                n0VarA2.b(in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.rxcards.view.di.a.f());
                n0VarA2.b(in.swiggy.android.widget.grid.meals.view.di.a.class, in.swiggy.android.tejas.feature.trackv3.b.n());
                n0VarA2.b(in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.tejas.feature.trackv3.b.e());
                n0VarA2.b(in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.a.b());
                n0VarA2.b(in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class, in.swiggy.android.widget.grid.rxcards.view.di.a.e());
                n0VarA2.b(in.swiggy.android.widget.instamart.grid.di.a.class, in.swiggy.android.widget.grid.rxcards.view.di.a.l());
                n0VarA2.b(in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.feature.suggester.fragment.a.f());
                n0VarA2.b(in.swiggy.android.instamart_widgets.di.b.class, in.swiggy.android.feature.suggester.fragment.a.g());
                n0VarA2.b(in.swiggy.android.widget.list.label.di.a.class, in.swiggy.android.tejas.feature.trackv3.b.t());
                n0VarA2.b(in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.grid.rxcards.view.di.a.q());
                n0VarA2.b(in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.a.d());
                n0VarA2.b(in.swiggy.android.widgetlist.menufooter.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.a.c());
                n0VarA2.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
                return n0VarA2.a();
        }
    }

    public final Map w() {
        int i2 = this.f39525a;
        dagger.internal.e eVar = this.f39533j;
        m3 m3Var = this.f39526c;
        w1 w1Var = this.b;
        dagger.internal.e eVar2 = this.E;
        dagger.internal.e eVar3 = this.M;
        dagger.internal.e eVar4 = this.U;
        switch (i2) {
            case 0:
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(17);
                in.swiggy.android.widget.multisizemxn.a aVar = new in.swiggy.android.widget.multisizemxn.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), r());
                aVar.s = (io.reactivex.d) eVar4.get();
                dagger.internal.e eVar5 = this.T1;
                aVar.t = (io.reactivex.internal.disposables.a) eVar5.get();
                aVar.u = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
                aVar.v = (MutableLiveData) eVar3.get();
                aVar.w = (MutableLiveData) this.W1.get();
                aVar.x = (in.swiggy.android.mndutils.h) w1Var.q9.get();
                aVar.y = new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (SharedPreferences) w1Var.f40459d.get());
                aVar.z = (BusinessLine) this.f39529f.get();
                aVar.A = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                aVar.B = (dagger.b) this.f39534k.f27364a;
                dagger.internal.e eVar6 = this.X1;
                aVar.q = (in.swiggy.android.listingkit.handlers.c) eVar6.get();
                aVar.r = (in.swiggy.android.listingkit.interfaces.v) this.g2.get();
                n0VarA.b(in.swiggy.android.tejas.feature.home.model.staggeredgrid.d.class, aVar);
                in.swiggy.android.widget.clustercard.j jVar = new in.swiggy.android.widget.clustercard.j((dagger.b) this.n.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get());
                jVar.f69456e = dagger.internal.b.a(w1Var.L7);
                jVar.f69457f = dagger.internal.b.a(w1Var.K7);
                n0VarA.b(ClusterCardContainerEntity.class, jVar);
                in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) this.f39536m.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                n(bVar);
                n0VarA.b(ItemsCollectionCardEntity.class, bVar);
                in.swiggy.android.feature.progressivebanner.b bVar2 = new in.swiggy.android.feature.progressivebanner.b((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get());
                bVar2.f49873f = (in.swiggy.android.listingkit.handlers.c) eVar6.get();
                n0VarA.b(in.swiggy.android.tejas.feature.home.model.progressivebanner.c.class, bVar2);
                in.swiggy.android.clusterwidget.factory.a aVarX = m0.x(n0VarA, in.swiggy.android.tejas.feature.home.model.progressivebanner.e.class, new in.swiggy.android.feature.progressivebanner.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (io.reactivex.internal.disposables.a) eVar5.get(), (io.reactivex.processors.a) w1Var.Y8.get(), (MutableLiveData) eVar3.get()));
                aVarX.f31177a = (dagger.b) this.o.f27364a;
                aVarX.b = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                aVarX.f31178c = (IFeatureFlags) w1Var.f40463h.get();
                aVarX.f31179d = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                aVarX.f31180e = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                aVarX.f31181f = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                aVarX.f31182g = dagger.internal.b.a(eVar);
                aVarX.f31183h = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                aVarX.f31184i = (BusinessLine) this.f39529f.get();
                aVarX.f31185j = dagger.internal.b.a(w1Var.f40459d);
                aVarX.f31187l = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                aVarX.f31186k = (in.swiggy.android.listingkit.handlers.c) eVar6.get();
                n0VarA.b(in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b.class, aVarX);
                in.swiggy.android.widget.primaryfilters.a aVar2 = new in.swiggy.android.widget.primaryfilters.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (SharedPreferences) w1Var.f40459d.get());
                aVar2.f76407h = (in.swiggy.android.listingkit.handlers.c) eVar6.get();
                n0VarA.b(in.swiggy.android.tejas.feature.home.model.primaryfilter.d.class, aVar2);
                in.swiggy.android.feature.progressivebanner.b bVar3 = new in.swiggy.android.feature.progressivebanner.b((dagger.b) this.u.f27364a);
                bVar3.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                bVar3.f49870c = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                bVar3.f49872e = (in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get();
                bVar3.f49873f = (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get();
                n0VarA.b(StackedDiscoveryWidgetEntity.class, bVar3);
                in.swiggy.android.widget.inlineFilters.utils.b bVar4 = new in.swiggy.android.widget.inlineFilters.utils.b((dagger.b) this.w.f27364a);
                bVar4.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                bVar4.f73570c = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.dodineoutwidgets.factories.a aVarV = n0.v(n0VarA, in.swiggy.android.tejas.instamart.inlineFilters.data.b.class, bVar4);
                aVarV.b = (dagger.b) this.x.f27364a;
                in.swiggy.android.dodineoutwidgets.factories.a aVarY = m0.y(n0VarA, NudgeListingCardEntity.class, aVarV);
                aVarY.b = (dagger.b) this.y.f27364a;
                n0VarA.b(BalanceSummaryWidgetEntity.class, aVarY);
                in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a aVar3 = new in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a();
                aVar3.f79388a = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                aVar3.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                aVar3.f79389c = (IFeatureFlags) w1Var.f40463h.get();
                aVar3.f79390d = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
                aVar3.f79391e = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                aVar3.f79392f = (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get();
                aVar3.f79394h = (io.reactivex.internal.disposables.a) eVar5.get();
                aVar3.f79395i = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                aVar3.f79396j = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                aVar3.f79397k = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                aVar3.f79398l = (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get();
                aVar3.f79399m = (io.reactivex.processors.b) eVar2.get();
                aVar3.n = dagger.internal.b.a(w1Var.y9);
                aVar3.o = (in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get();
                aVar3.p = (SharedPreferences) w1Var.f40459d.get();
                aVar3.f79393g = (in.swiggy.android.listingkit.handlers.a) this.j2.get();
                n0VarA.b(DinersoneRestaurantEntity.class, aVar3);
                n0VarA.b(LabelEntity.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), in.swiggy.android.tejas.feature.trackv3.b.x((String) this.f39527d.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
                n0VarA.b(in.swiggy.android.tejas.feature.listing.collection.model.d.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), dagger.internal.b.a(this.u3), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
                n0VarA.b(in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.handlers.b) this.N3.get()));
                n0VarA.b(in.swiggy.android.tejas.feature.menu.restlicense.model.b.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.menucommons.datamodel.h1) m3Var.W3.get(), (in.swiggy.android.menu.impl.a) this.q3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), dagger.internal.b.a((o0) this.B4)));
                n0VarA.b(in.swiggy.android.tejas.feature.menu.restaddress.model.b.class, new in.swiggy.android.widgetlist.menufooter.factory.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.menu.impl.a) this.q3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get()));
                return n0VarA.a();
            default:
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(17);
                in.swiggy.android.widget.multisizemxn.a aVar4 = new in.swiggy.android.widget.multisizemxn.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), r());
                aVar4.s = (io.reactivex.d) eVar3.get();
                aVar4.t = (io.reactivex.internal.disposables.a) eVar4.get();
                aVar4.u = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
                aVar4.v = (MutableLiveData) eVar2.get();
                aVar4.w = (MutableLiveData) this.r3.get();
                aVar4.x = (in.swiggy.android.mndutils.h) w1Var.q9.get();
                aVar4.y = A();
                aVar4.z = (BusinessLine) this.s3.get();
                aVar4.A = (in.swiggy.android.apputils.d0) w1Var.l3.get();
                aVar4.B = (dagger.b) this.f39532i.f27364a;
                dagger.internal.e eVar7 = this.C;
                aVar4.q = (in.swiggy.android.listingkit.handlers.c) eVar7.get();
                aVar4.r = (in.swiggy.android.listingkit.interfaces.v) this.t3.get();
                n0VarA2.b(in.swiggy.android.tejas.feature.home.model.staggeredgrid.d.class, aVar4);
                in.swiggy.android.widget.clustercard.j jVar2 = new in.swiggy.android.widget.clustercard.j((dagger.b) this.w3.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get());
                jVar2.f69456e = dagger.internal.b.a(w1Var.L7);
                jVar2.f69457f = dagger.internal.b.a(w1Var.K7);
                n0VarA2.b(ClusterCardContainerEntity.class, jVar2);
                in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar5 = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) this.v3.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                o(bVar5);
                n0VarA2.b(ItemsCollectionCardEntity.class, bVar5);
                in.swiggy.android.feature.progressivebanner.b bVar6 = new in.swiggy.android.feature.progressivebanner.b((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get());
                bVar6.f49873f = (in.swiggy.android.listingkit.handlers.c) eVar7.get();
                n0VarA2.b(in.swiggy.android.tejas.feature.home.model.progressivebanner.c.class, bVar6);
                in.swiggy.android.clusterwidget.factory.a aVarX2 = m0.x(n0VarA2, in.swiggy.android.tejas.feature.home.model.progressivebanner.e.class, new in.swiggy.android.feature.progressivebanner.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (io.reactivex.internal.disposables.a) eVar4.get(), (io.reactivex.processors.a) w1Var.Y8.get(), (MutableLiveData) eVar2.get()));
                aVarX2.f31177a = (dagger.b) this.x3.f27364a;
                aVarX2.b = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                aVarX2.f31178c = (IFeatureFlags) w1Var.f40463h.get();
                aVarX2.f31179d = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                aVarX2.f31180e = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                aVarX2.f31181f = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                aVarX2.f31182g = dagger.internal.b.a(this.z3);
                aVarX2.f31183h = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                aVarX2.f31184i = (BusinessLine) this.s3.get();
                aVarX2.f31185j = dagger.internal.b.a(w1Var.f40459d);
                aVarX2.f31187l = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                aVarX2.f31186k = (in.swiggy.android.listingkit.handlers.c) eVar7.get();
                n0VarA2.b(in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b.class, aVarX2);
                in.swiggy.android.widget.primaryfilters.a aVar5 = new in.swiggy.android.widget.primaryfilters.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (SharedPreferences) w1Var.f40459d.get());
                aVar5.f76407h = (in.swiggy.android.listingkit.handlers.c) eVar7.get();
                n0VarA2.b(in.swiggy.android.tejas.feature.home.model.primaryfilter.d.class, aVar5);
                in.swiggy.android.feature.progressivebanner.b bVar7 = new in.swiggy.android.feature.progressivebanner.b((dagger.b) this.C3.f27364a);
                bVar7.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                bVar7.f49870c = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                bVar7.f49872e = (in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get();
                bVar7.f49873f = (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get();
                n0VarA2.b(StackedDiscoveryWidgetEntity.class, bVar7);
                in.swiggy.android.widget.inlineFilters.utils.b bVar8 = new in.swiggy.android.widget.inlineFilters.utils.b((dagger.b) this.E3.f27364a);
                bVar8.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                bVar8.f73570c = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.dodineoutwidgets.factories.a aVarV2 = n0.v(n0VarA2, in.swiggy.android.tejas.instamart.inlineFilters.data.b.class, bVar8);
                aVarV2.b = (dagger.b) this.F3.f27364a;
                in.swiggy.android.dodineoutwidgets.factories.a aVarY2 = m0.y(n0VarA2, NudgeListingCardEntity.class, aVarV2);
                aVarY2.b = (dagger.b) this.s.f27364a;
                n0VarA2.b(BalanceSummaryWidgetEntity.class, aVarY2);
                in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a aVar6 = new in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a();
                aVar6.f79388a = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                aVar6.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                aVar6.f79389c = (IFeatureFlags) w1Var.f40463h.get();
                aVar6.f79390d = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
                aVar6.f79391e = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                aVar6.f79392f = (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get();
                aVar6.f79394h = (io.reactivex.internal.disposables.a) eVar4.get();
                aVar6.f79395i = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                aVar6.f79396j = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                aVar6.f79397k = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                aVar6.f79398l = (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get();
                aVar6.f79399m = (io.reactivex.processors.b) this.f39531h.get();
                aVar6.n = dagger.internal.b.a(w1Var.y9);
                aVar6.o = (in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get();
                aVar6.p = (SharedPreferences) w1Var.f40459d.get();
                aVar6.f79393g = (in.swiggy.android.listingkit.handlers.a) eVar.get();
                n0VarA2.b(DinersoneRestaurantEntity.class, aVar6);
                n0VarA2.b(LabelEntity.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), in.swiggy.android.tejas.feature.trackv3.b.x((String) this.f39527d.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
                n0VarA2.b(in.swiggy.android.tejas.feature.listing.collection.model.d.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), dagger.internal.b.a(this.p0), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
                n0VarA2.b(in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.handlers.b) this.G3.get()));
                n0VarA2.b(in.swiggy.android.tejas.feature.menu.restlicense.model.b.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.menucommons.datamodel.h1) m3Var.W3.get(), (in.swiggy.android.menu.impl.a) this.F2.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), dagger.internal.b.a((f3) this.h4)));
                n0VarA2.b(in.swiggy.android.tejas.feature.menu.restaddress.model.b.class, new in.swiggy.android.widgetlist.menufooter.factory.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.menu.impl.a) this.F2.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get()));
                return n0VarA2.a();
        }
    }

    public final in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.k x() {
        int i2 = this.f39525a;
        m3 m3Var = this.f39526c;
        switch (i2) {
            case 0:
                return new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.k(new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.h(new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.c((in.swiggy.android.tejas.feature.listing.accessibility.transformers.a) m3Var.H2.get(), new in.swiggy.android.tejas.feature.egregiouscart.transformer.h(new in.swiggy.android.tejas.feature.egregiouscart.transformer.g()), new AnalyticsTransformer(), new in.swiggy.android.tejas.feature.home.transformers.multicreative.a(), new FontTransformer(), new ContainerStyleV2Transformer(new GridPaddingTransformer(), new in.swiggy.android.tejas.feature.events.grid.transformers.d(), new in.swiggy.android.tejas.feature.events.grid.transformers.a(new in.swiggy.android.tejas.commons.gradient.d()), m3Var.n(), m3Var.j(), new in.swiggy.android.tejas.commons.gradient.a()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.b(new DimensionTransformer()), new in.swiggy.android.tejas.feature.listing.clusterwidget.transformer.d(), new in.swiggy.android.tejas.commons.transformers.b(new in.swiggy.android.tejas.commons.transformers.g((in.swiggy.android.tejas.commons.transformers.c) m3Var.J2.get()), new in.swiggy.android.tejas.commons.transformers.a((in.swiggy.android.tejas.commons.transformers.c) m3Var.L2.get()), (in.swiggy.android.tejas.commons.transformers.c) m3Var.M2.get())), m3Var.m(), m3Var.f(), new in.swiggy.android.tejas.feature.home.transformers.discovery.configs.shimmer.a()));
            default:
                return new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.k(new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.h(new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.c((in.swiggy.android.tejas.feature.listing.accessibility.transformers.a) m3Var.H2.get(), new in.swiggy.android.tejas.feature.egregiouscart.transformer.h(new in.swiggy.android.tejas.feature.egregiouscart.transformer.g()), new AnalyticsTransformer(), new in.swiggy.android.tejas.feature.home.transformers.multicreative.a(), new FontTransformer(), new ContainerStyleV2Transformer(new GridPaddingTransformer(), new in.swiggy.android.tejas.feature.events.grid.transformers.d(), new in.swiggy.android.tejas.feature.events.grid.transformers.a(new in.swiggy.android.tejas.commons.gradient.d()), m3Var.n(), m3Var.j(), new in.swiggy.android.tejas.commons.gradient.a()), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.b(new DimensionTransformer()), new in.swiggy.android.tejas.feature.listing.clusterwidget.transformer.d(), new in.swiggy.android.tejas.commons.transformers.b(new in.swiggy.android.tejas.commons.transformers.g((in.swiggy.android.tejas.commons.transformers.c) m3Var.J2.get()), new in.swiggy.android.tejas.commons.transformers.a((in.swiggy.android.tejas.commons.transformers.c) this.L3.get()), (in.swiggy.android.tejas.commons.transformers.c) m3Var.M2.get())), m3Var.m(), m3Var.f(), new in.swiggy.android.tejas.feature.home.transformers.discovery.configs.shimmer.a()));
        }
    }

    public in.swiggy.android.discovery.models.d y() {
        boolean zBooleanValue;
        IFeatureFlags iFeatureFlags = (IFeatureFlags) this.b.f40463h.get();
        iFeatureFlags.getClass();
        Boolean bool = in.swiggy.android.discovery.helpers.c.f42003d;
        if (bool == null) {
            String value = iFeatureFlags.getValue("enable_keep_items_on_pull_to_refresh");
            if (value == null) {
                value = "true";
            }
            zBooleanValue = com.facebook.appevents.j.O(value, false);
            in.swiggy.android.discovery.helpers.c.f42003d = Boolean.valueOf(zBooleanValue);
        } else {
            zBooleanValue = bool.booleanValue();
        }
        return zBooleanValue ? in.swiggy.android.discovery.models.b.f42010a : in.swiggy.android.discovery.models.a.f42009a;
    }

    public in.swiggy.android.itemcollection.quicks.analytics.a z() {
        return new in.swiggy.android.itemcollection.quicks.analytics.a((String) this.f39527d.get(), dagger.internal.b.a(this.b.N), (String) this.f39527d.get());
    }

    public e3(w1 w1Var, m3 m3Var, HomeDiscoveryFragment homeDiscoveryFragment) {
        this.b = w1Var;
        this.f39526c = m3Var;
        this.V3 = homeDiscoveryFragment;
        this.f39527d = m0.t(w1Var, m3Var, this, 4);
        this.f39528e = m0.t(w1Var, m3Var, this, 3);
        this.f39529f = m0.t(w1Var, m3Var, this, 5);
        this.f39530g = m0.d(w1Var.N, w1Var.t, m0.t(w1Var, m3Var, this, 6), w1Var.r);
        int i2 = 4;
        this.X3 = new f3(w1Var, m3Var, this, 7, i2);
        this.Y3 = new f3(w1Var, m3Var, this, 8, i2);
        this.Z3 = new f3(w1Var, m3Var, this, 9, i2);
        this.a4 = new f3(w1Var, m3Var, this, 10, i2);
        this.b4 = new f3(w1Var, m3Var, this, 11, i2);
        this.c4 = new f3(w1Var, m3Var, this, 12, i2);
        this.d4 = new f3(w1Var, m3Var, this, 13, i2);
        dagger.internal.e eVarT = m0.t(w1Var, m3Var, this, 14);
        this.f39531h = eVarT;
        this.f39532i = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0((f3) this.Y3, (f3) this.Z3, w1Var.L7, m3Var.o2, (f3) this.a4, w1Var.U7, w1Var.f40465j, (f3) this.b4, (f3) this.c4, (f3) this.d4, eVarT, w1Var.W7, w1Var.o9, w1Var.p9, w1Var.f40463h, 1));
        dagger.internal.e eVarT2 = m0.t(w1Var, m3Var, this, 15);
        this.f39533j = eVarT2;
        int i3 = 3;
        this.f39534k = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0((f3) this.X3, this.f39532i, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, m3Var.o2, w1Var.l3, eVarT2, i3));
        this.f39535l = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0((f3) this.X3, this.f39532i, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, m3Var.o2, w1Var.l3, this.f39533j, i3));
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0((f3) this.X3, this.f39532i, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, m3Var.o2, w1Var.l3, this.f39533j, i3));
        this.f39536m = cVarA;
        this.n = in.swiggy.android.compose.screen.host.o6.j(l0.r(w1Var.l3, w1Var.N, this.f39534k, this.f39535l, cVarA));
        this.o = dagger.internal.c.a(dagger.internal.d.a());
        this.p = k0.e(w1Var.N, w1Var.r, w1Var.f40463h);
        dagger.internal.e eVarT3 = m0.t(w1Var, m3Var, this, 16);
        this.q = eVarT3;
        this.r = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.r, w1Var.K7, w1Var.L7, m3Var.o2, w1Var.N, w1Var.t, eVarT3, w1Var.l3, 3));
        this.s = m0.f(w1Var.N, m3Var.o2, w1Var.K7, w1Var.L7);
        this.t = k0.c(w1Var.N, w1Var.t);
        this.u = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.v = l0.q(w1Var.r, w1Var.N);
        this.w = in.swiggy.android.compose.screen.host.o6.z(w1Var.N, w1Var.r, w1Var.t);
        this.x = k0.l(w1Var.r, w1Var.N);
        this.y = k0.m(w1Var.r, w1Var.N, w1Var.t);
        this.z = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.A = m0.g(w1Var.N, w1Var.r, w1Var.u5);
        this.B = l0.z(w1Var.N, w1Var.r);
        this.C = m0.t(w1Var, m3Var, this, 17);
        this.D = m0.t(w1Var, m3Var, this, 18);
        this.E = m0.t(w1Var, m3Var, this, 19);
        dagger.internal.c cVarV = k0.v(w1Var.N, w1Var.r);
        this.F = cVarV;
        dagger.internal.c cVar = this.u;
        dagger.internal.c cVar2 = this.v;
        dagger.internal.c cVar3 = this.w;
        dagger.internal.c cVar4 = this.x;
        dagger.internal.c cVar5 = this.y;
        dagger.internal.c cVar6 = this.z;
        dagger.internal.c cVar7 = this.A;
        dagger.internal.c cVar8 = this.B;
        v1 v1Var = w1Var.r;
        dagger.internal.e eVar = w1Var.f40459d;
        dagger.internal.a aVar = w1Var.N;
        v1 v1Var2 = w1Var.K7;
        v1 v1Var3 = w1Var.L7;
        dagger.internal.e eVar2 = w1Var.g3;
        dagger.internal.e eVar3 = w1Var.s3;
        dagger.internal.e eVar4 = w1Var.f40463h;
        this.G = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, v1Var, eVar, aVar, v1Var2, v1Var3, eVar2, eVar3, eVar4, this.C, this.D, this.E, cVarV, w1Var.G7, eVar4, w1Var.f40467l));
        dagger.internal.c cVar9 = this.u;
        dagger.internal.c cVar10 = this.v;
        dagger.internal.c cVar11 = this.w;
        dagger.internal.c cVar12 = this.x;
        dagger.internal.c cVar13 = this.y;
        dagger.internal.c cVar14 = this.z;
        dagger.internal.c cVar15 = this.A;
        dagger.internal.c cVar16 = this.B;
        v1 v1Var4 = w1Var.r;
        dagger.internal.e eVar5 = w1Var.f40459d;
        dagger.internal.a aVar2 = w1Var.N;
        v1 v1Var5 = w1Var.K7;
        v1 v1Var6 = w1Var.L7;
        dagger.internal.e eVar6 = w1Var.g3;
        dagger.internal.e eVar7 = w1Var.s3;
        dagger.internal.e eVar8 = w1Var.f40463h;
        this.H = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar9, cVar10, cVar11, cVar12, cVar13, cVar14, cVar15, cVar16, v1Var4, eVar5, aVar2, v1Var5, v1Var6, eVar6, eVar7, eVar8, this.D, this.E, this.F, w1Var.G7, eVar8, w1Var.f40467l, aVar2, 0));
        dagger.internal.c cVar17 = this.u;
        dagger.internal.c cVar18 = this.v;
        dagger.internal.c cVar19 = this.w;
        dagger.internal.c cVar20 = this.x;
        dagger.internal.c cVar21 = this.y;
        dagger.internal.c cVar22 = this.z;
        dagger.internal.c cVar23 = this.A;
        dagger.internal.c cVar24 = this.B;
        v1 v1Var7 = w1Var.r;
        dagger.internal.e eVar9 = w1Var.f40459d;
        dagger.internal.a aVar3 = w1Var.N;
        v1 v1Var8 = w1Var.K7;
        v1 v1Var9 = w1Var.L7;
        dagger.internal.e eVar10 = w1Var.g3;
        dagger.internal.e eVar11 = w1Var.s3;
        dagger.internal.e eVar12 = w1Var.f40463h;
        this.I = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar17, cVar18, cVar19, cVar20, cVar21, cVar22, cVar23, cVar24, v1Var7, eVar9, aVar3, v1Var8, v1Var9, eVar10, eVar11, eVar12, this.D, this.E, this.F, w1Var.G7, eVar12, w1Var.f40467l, aVar3, 1));
        this.J = l0.n(w1Var.t, this.f39533j, w1Var.r, w1Var.l3);
        this.K = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, w1Var.r, w1Var.f40459d, w1Var.N, w1Var.K7, w1Var.L7, w1Var.g3, w1Var.s3, w1Var.f40463h, this.C, this.D, 1));
        this.L = l0.l(w1Var.t, this.f39533j, w1Var.r);
        dagger.internal.e eVarT4 = m0.t(w1Var, m3Var, this, 20);
        this.M = eVarT4;
        this.N = m0.c(w1Var.N, m3Var.o2, eVarT4);
        this.O = k0.u(w1Var.N, m3Var.o2);
        this.P = l0.e(w1Var.N, m3Var.o2, w1Var.u5, w1Var.r);
        this.Q = l0.e(w1Var.N, m3Var.o2, w1Var.u5, w1Var.r);
        this.R = in.swiggy.android.compose.screen.host.o6.h(w1Var.N, w1Var.r, m3Var.o2);
        this.S = l0.f(w1Var.N, w1Var.r);
        this.T = m0.t(w1Var, m3Var, this, 22);
        dagger.internal.e eVarT5 = m0.t(w1Var, m3Var, this, 21);
        this.U = eVarT5;
        this.V = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.r, this.M, m3Var.o2, eVarT5, 4));
        this.W = k0.d(w1Var.N, w1Var.t, w1Var.u5, w1Var.r);
        this.X = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.f40460e, w1Var.r, w1Var.U7, m3Var.o2, 12));
        f3 f3Var = new f3(w1Var, m3Var, this, 23, 4);
        this.e4 = f3Var;
        this.Y = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, f3Var, this.f39533j, 5));
        this.Z = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, (f3) this.e4, this.f39533j, m3Var.o2, w1Var.Q, 2));
        this.c0 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, (f3) this.e4, this.f39533j, 5));
        dagger.internal.a aVar4 = new dagger.internal.a();
        this.p0 = aVar4;
        int i4 = 4;
        this.f4 = new f3(w1Var, m3Var, this, 25, i4);
        this.g4 = new f3(w1Var, m3Var, this, 26, i4);
        f3 f3Var2 = new f3(w1Var, m3Var, this, 24, i4);
        this.h4 = f3Var2;
        this.A0 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, (f3) this.e4, this.f39533j, w1Var.K7, aVar4, w1Var.H7, f3Var2));
        this.C0 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, w1Var.t, w1Var.u5, w1Var.N, m3Var.o2, w1Var.f40463h, 18));
        this.c1 = m0.e(w1Var.N, w1Var.t, m3Var.o2, w1Var.r, w1Var.u5);
        this.e1 = l0.d(w1Var.N, w1Var.t, m3Var.o2, w1Var.r, w1Var.u5);
        this.g1 = k0.k(dagger.internal.f.a(new f3(w1Var, m3Var, this, 27, 4)), w1Var.o, w1Var.r, w1Var.N, m3Var.o2);
        dagger.internal.e eVar13 = w1Var.v;
        v1 v1Var10 = w1Var.w7;
        dagger.internal.e eVar14 = w1Var.x1;
        v1 v1Var11 = w1Var.m3;
        dagger.internal.e eVar15 = w1Var.I5;
        dagger.internal.e eVar16 = w1Var.o;
        dagger.internal.e eVar17 = w1Var.f40459d;
        v1 v1Var12 = w1Var.r;
        dagger.internal.a aVar5 = w1Var.N;
        dagger.internal.e eVar18 = w1Var.t;
        int i5 = 1;
        this.p1 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar13, v1Var10, eVar14, v1Var11, eVar15, eVar16, eVar17, v1Var12, v1Var12, aVar5, eVar18, eVar18, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, m3Var.o2, m3Var.m3, w1Var.Y, i5));
        this.x1 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.K7, w1Var.L7, w1Var.N, w1Var.r, w1Var.U7, 11));
        this.y1 = l0.m(m3Var.o2, w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d);
        this.A1 = k0.t(w1Var.N);
        this.C1 = k0.z(w1Var.r, w1Var.t);
        this.T1 = m0.t(w1Var, m3Var, this, 29);
        this.i4 = new f3(w1Var, m3Var, this, 28, 4);
        dagger.internal.c cVarA2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.f40467l, w1Var.N, w1Var.f40466k, w1Var.r, w1Var.f40463h, w1Var.Y, w1Var.f40459d, w1Var.K7, w1Var.L7, w1Var.o, w1Var.f40465j, w1Var.s3, 1));
        this.U1 = cVarA2;
        this.V1 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(this.f39527d, (dagger.internal.e) w1Var.r, w1Var.t, (dagger.internal.e) w1Var.N, m3Var.o2, (dagger.internal.e) this.C1, this.i4, cVarA2, w1Var.f40466k, (dagger.internal.e) w1Var.Z, w1Var.f40463h, this.f39533j));
        this.j4 = new f3(w1Var, m3Var, this, 30, 4);
        this.W1 = m0.t(w1Var, m3Var, this, 31);
        dagger.internal.e eVarT6 = m0.t(w1Var, m3Var, this, 32);
        this.X1 = eVarT6;
        this.Y1 = l0.o(m3Var.o2, w1Var.r, w1Var.N, this.W1, eVarT6);
        dagger.internal.e eVarT7 = m0.t(w1Var, m3Var, this, 33);
        v1 v1Var13 = w1Var.r;
        f3 f3Var3 = (f3) this.j4;
        dagger.internal.e eVar19 = w1Var.t;
        dagger.internal.e eVar20 = w1Var.r9;
        dagger.internal.e eVar21 = this.U;
        this.Z1 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(v1Var13, f3Var3, eVar19, eVar20, eVar21, w1Var.o, m3Var.o2, eVar21, this.Y1, m3Var.w2, eVarT7, w1Var.N, w1Var.j9, this.f39533j, 1));
        this.a2 = l0.c(w1Var.N, w1Var.Y, w1Var.H7);
        dagger.internal.e eVar22 = w1Var.v;
        v1 v1Var14 = w1Var.w7;
        dagger.internal.e eVar23 = w1Var.x1;
        v1 v1Var15 = w1Var.m3;
        dagger.internal.e eVar24 = w1Var.I5;
        dagger.internal.e eVar25 = w1Var.o;
        dagger.internal.e eVar26 = w1Var.f40459d;
        v1 v1Var16 = w1Var.r;
        dagger.internal.a aVar6 = w1Var.N;
        dagger.internal.e eVar27 = w1Var.t;
        this.b2 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar22, v1Var14, eVar23, v1Var15, eVar24, eVar25, eVar26, v1Var16, v1Var16, aVar6, eVar27, eVar27, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, m3Var.o2, m3Var.m3, w1Var.Y, i5));
        this.k4 = new f3(w1Var, m3Var, this, 34, 4);
        dagger.internal.c cVarT = l0.t(w1Var.L7, w1Var.K7, m3Var.w2);
        dagger.internal.a aVar7 = w1Var.N;
        this.c2 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(aVar7, m3Var.o2, this.f39532i, (f3) this.k4, cVarT, this.p0, w1Var.s9, w1Var.f40466k, w1Var.f40465j, w1Var.l3, this.U, w1Var.u5, aVar7, w1Var.t9, w1Var.f40459d));
        this.d2 = l0.b(w1Var.N, m3Var.o2);
        this.e2 = m0.b(w1Var.N, m3Var.o2);
        this.f2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, this.q, m3Var.o2, w1Var.f40459d, w1Var.t, w1Var.r, 6));
        int i6 = 4;
        this.l4 = new f3(w1Var, m3Var, this, 35, i6);
        this.g2 = dagger.internal.b.b(new f3(w1Var, m3Var, this, 2, i6));
        this.h2 = m0.t(w1Var, m3Var, this, 37);
        this.i2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.M, (f3) this.l4, m3Var.S3, this.C, w1Var.L9, 12));
        dagger.internal.e eVarT8 = m0.t(w1Var, m3Var, this, 38);
        this.j2 = eVarT8;
        int i7 = 2;
        this.k2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.M, (f3) this.l4, m3Var.S3, this.C, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.f39533j, eVarT8, i7));
        this.l2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.M, (f3) this.l4, m3Var.S3, this.C, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.f39533j, this.j2, i7));
        this.m2 = dagger.internal.c.a(dagger.internal.d.a());
        this.n2 = m0.t(w1Var, m3Var, this, 39);
        this.o2 = m0.t(w1Var, m3Var, this, 40);
        this.p2 = k0.h(in.swiggy.android.compose.screen.host.o6.k(this.x1, w1Var.N, w1Var.f40459d, m3Var.o2), w1Var.r);
        this.q2 = k0.f(this.Z);
        this.r2 = l0.j(w1Var.t);
        this.s2 = l0.p(w1Var.G5);
        this.t2 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.M, w1Var.U7, w1Var.Ra, w1Var.f40463h, w1Var.r, w1Var.W7, w1Var.Sa, w1Var.K7, w1Var.L7, this.C, 2));
        f3 f3Var4 = new f3(w1Var, m3Var, this, 41, 4);
        this.m4 = f3Var4;
        dagger.internal.c cVarA3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, f3Var4, this.M, w1Var.f40465j, w1Var.Sa, w1Var.f40463h, 15));
        this.u2 = cVarA3;
        this.v2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.N, w1Var.r, w1Var.f40465j, w1Var.f40459d, w1Var.f40466k, this.t2, cVarA3, new f3(w1Var, m3Var, this, 42, 4), w1Var.Ra, w1Var.f40463h));
        this.w2 = k0.o(w1Var.l3, this.f39531h, w1Var.s9, w1Var.n9);
        dagger.internal.c cVarI = k0.i(w1Var.m7);
        this.x2 = cVarI;
        this.y2 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, (f3) this.X3, this.t2, this.u2, this.w2, this.f39532i, w1Var.K7, m3Var.n2, w1Var.L7, cVarI, w1Var.s3));
        this.z2 = dagger.internal.c.a(dagger.internal.d.a());
        this.A2 = l0.h(k0.y(w1Var.s9, w1Var.n9, w1Var.l3), this.f39531h);
        this.B2 = k0.g(k0.j(w1Var.s9, w1Var.n9, w1Var.l3), this.f39531h);
        this.C2 = l0.A(this.C);
        this.D2 = k0.C(this.Z1);
        this.E2 = m0.t(w1Var, m3Var, this, 43);
        dagger.internal.e eVarT9 = m0.t(w1Var, m3Var, this, 44);
        this.F2 = eVarT9;
        this.G2 = k0.w(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.t, w1Var.r, w1Var.f40459d, w1Var.Y, w1Var.f40467l, this.E2, eVarT9, 8)));
        this.H2 = k0.b(w1Var.N, l0.k(w1Var.f40463h, l0.u(w1Var.K7, w1Var.L7, w1Var.r, w1Var.N)), this.C);
        this.n4 = new f3(w1Var, m3Var, this, 45, 4);
        this.I2 = l0.i(in.swiggy.android.compose.screen.host.o6.A(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.r, w1Var.t, (f3) this.n4, w1Var.Fa, w1Var.Va, m0.h(w1Var.K7, w1Var.y9, w1Var.L7, w1Var.r, w1Var.f40459d), m3Var.V3))), w1Var.K7, w1Var.L7, w1Var.N);
        int i8 = 4;
        f3 f3Var5 = new f3(w1Var, m3Var, this, 47, i8);
        this.o4 = f3Var5;
        f3 f3Var6 = new f3(w1Var, m3Var, this, 48, i8);
        this.p4 = f3Var6;
        this.J2 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, f3Var5, f3Var6, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, m3Var.o2, w1Var.o, w1Var.l3, 1));
        this.K2 = l0.g(this.J2, dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, (f3) this.o4, (f3) this.p4, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, m3Var.o2, w1Var.o, w1Var.l3, 0)));
        dagger.internal.c cVarX = k0.x(w1Var.t);
        this.L2 = cVarX;
        int i9 = 4;
        this.M2 = dagger.internal.c.a(new in.swiggy.android.widget.griddishfirst.f(w1Var.L9, w1Var.r, w1Var.f40463h, w1Var.L7, w1Var.K7, m3Var.w2, w1Var.o, m3Var.o2, this.U, w1Var.f40466k, w1Var.f40459d, w1Var.u5, w1Var.f40467l, w1Var.s, this.W1, w1Var.s3, cVarX, new f3(w1Var, m3Var, this, 49, i9), new f3(w1Var, m3Var, this, 50, i9), new f3(w1Var, m3Var, this, 51, i9), new f3(w1Var, m3Var, this, 52, i9), (f3) this.Z3, (f3) this.d4, (f3) this.a4, w1Var.f40465j, (f3) this.c4, w1Var.o9, w1Var.p9, w1Var.H5, m3Var.y2, this.X1, this.C, this.f39533j, new f3(w1Var, m3Var, this, 53, i9)));
        this.N2 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.l3, (f3) this.k4, this.L2, m3Var.y2, 1));
        int i10 = 4;
        this.q4 = new f3(w1Var, m3Var, this, 55, i10);
        this.O2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.t, w1Var.r, w1Var.N, m3Var.o2, w1Var.f40466k, w1Var.f40459d, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.L2, new f3(w1Var, m3Var, this, 54, i10), 5));
        this.P2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.f40466k, w1Var.f40459d, w1Var.t, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.L2, new f3(w1Var, m3Var, this, 56, 4), 6));
        this.Q2 = m0.t(w1Var, m3Var, this, 59);
        this.R2 = m0.t(w1Var, m3Var, this, 60);
        int i11 = 4;
        this.r4 = new f3(w1Var, m3Var, this, 58, i11);
        f3 f3Var7 = new f3(w1Var, m3Var, this, 57, i11);
        f3 f3Var8 = new f3(w1Var, m3Var, this, 61, i11);
        this.s4 = f3Var8;
        this.S2 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(w1Var.t, w1Var.r, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.G7, w1Var.Z, w1Var.K7, w1Var.L7, m3Var.o2, this.U, w1Var.f40463h, this.L2, w1Var.s3, w1Var.f40465j, (f3) this.q4, f3Var7, f3Var8, 6));
        this.T2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0((f3) this.e4, w1Var.o, m3Var.o2, w1Var.r9, this.U, (f3) this.q4, this.L2, w1Var.f40463h, (f3) this.s4, m3Var.S3, 4));
        this.U2 = dagger.internal.c.a(new in.swiggy.android.accounts.viewmodel.n(w1Var.t, w1Var.y9, w1Var.f40463h, (f3) this.e4, w1Var.o, m3Var.o2, this.U, w1Var.K7, w1Var.L7, w1Var.x9, w1Var.r, w1Var.N, w1Var.Q, w1Var.f40459d, m3Var.n2, this.L2, this.f39531h, w1Var.ab, this.f39533j, new f3(w1Var, m3Var, this, 62, 4), 3));
        int i12 = 4;
        this.t4 = new f3(w1Var, m3Var, this, 64, i12);
        this.u4 = new f3(w1Var, m3Var, this, 63, i12);
        this.V2 = dagger.internal.c.a(new in.swiggy.android.mxn.grid.basevm.g(this.p2, this.q2, this.n, this.r2, this.s2, this.v2, this.y2, this.z2, this.A2, this.B2, this.C2, this.D2, w1Var.f40459d, w1Var.f40465j, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.Ta, w1Var.f40466k, this.G2, w1Var.E3, this.H2, this.I2, m3Var.o2, w1Var.I, w1Var.f40463h, this.x2, new f3(w1Var, m3Var, this, 46, i12), w1Var.l3, this.C, w1Var.H7));
        dagger.internal.c cVarH = com.swiggy.assure.v1.x0.h(this.M);
        this.W2 = cVarH;
        this.X2 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(w1Var.G5, w1Var.N, w1Var.Qa, w1Var.s, w1Var.f40467l, w1Var.u5, this.U, this.i2, m3Var.o2, m3Var.n2, this.V2, cVarH, w1Var.f40463h, w1Var.r, w1Var.t));
        this.Y2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.M, (f3) this.l4, m3Var.S3, this.C, w1Var.L9, 12));
        dagger.internal.c cVarA4 = dagger.internal.c.a(dagger.internal.d.a());
        int i13 = 4;
        f3 f3Var9 = new f3(w1Var, m3Var, this, 65, i13);
        this.v4 = f3Var9;
        f3 f3Var10 = new f3(w1Var, m3Var, this, 66, i13);
        this.w4 = f3Var10;
        this.Z2 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.V2, cVarA4, w1Var.q9, w1Var.U7, w1Var.f40463h, w1Var.W7, w1Var.L7, w1Var.K7, w1Var.f40467l, w1Var.La, w1Var.s, w1Var.Qa, w1Var.s3, w1Var.f40465j, f3Var9, f3Var10, w1Var.Y, (f3) this.l4, this.C, this.j2, m3Var.S3, 1));
        k();
        l();
        w1 w1Var2 = this.b;
        dagger.internal.c cVarA5 = k0.a(w1Var2.N);
        dagger.internal.a aVar8 = w1Var2.N;
        m3 m3Var2 = this.f39526c;
        this.E3 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(aVar8, m3Var2.o2, w1Var2.u5, w1Var2.s, w1Var2.K7, w1Var2.L7, w1Var2.f40459d, w1Var2.l3, this.f39533j, w1Var2.Y, this.D3, cVarA5, w1Var2.f40463h, this.j2, 4));
        this.F3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var2.N, w1Var2.l3, w1Var2.K7, w1Var2.L7, w1Var2.r, w1Var2.t, m3Var2.o2, w1Var2.U7, 2));
        e3 e3Var = (e3) this.W3;
        int i14 = 4;
        this.G3 = dagger.internal.b.b(new f3(w1Var2, m3Var2, e3Var, 87, i14));
        dagger.internal.a.a(this.u3, new f3(w1Var2, m3Var2, e3Var, 71, i14));
        this.H3 = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.t(dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var2.P7, w1Var2.L9, new f3(w1Var2, m3Var2, e3Var, 88, i14), w1Var2.v, this.T, w1Var2.p0, w1Var2.r, new f3(w1Var2, m3Var2, e3Var, 89, i14), w1Var2.f40465j, w1Var2.f40463h, 3)), 4));
        this.I3 = l0.B(w1Var2.t, w1Var2.f40463h, w1Var2.r, w1Var2.f40467l);
        this.J3 = dagger.internal.c.a(new in.swiggy.android.feature.featureFlags.v2.usecase.c(w1Var2.f40465j, w1Var2.t));
        this.K3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var2.t, w1Var2.r, w1Var2.N, w1Var2.f40459d, w1Var2.E7, w1Var2.v8, 19));
        int i15 = 4;
        this.D4 = new f3(w1Var2, m3Var2, e3Var, 90, i15);
        this.E4 = new f3(w1Var2, m3Var2, e3Var, 91, i15);
        this.L3 = dagger.internal.f.a(m3Var2.K2);
        this.F4 = new f3(w1Var2, m3Var2, e3Var, 93, i15);
        this.G4 = new f3(w1Var2, m3Var2, e3Var, 92, i15);
        this.M3 = m0.t(w1Var2, m3Var2, e3Var, 95);
        this.N3 = m0.t(w1Var2, m3Var2, e3Var, 94);
        this.H4 = new f3(w1Var2, m3Var2, e3Var, 96, i15);
        this.I4 = new f3(w1Var2, m3Var2, e3Var, 97, i15);
        this.J4 = new f3(w1Var2, m3Var2, e3Var, 0, i15);
        this.O3 = m0.t(w1Var2, m3Var2, e3Var, 100);
        this.P3 = m0.t(w1Var2, m3Var2, e3Var, 101);
        this.Q3 = m0.t(w1Var2, m3Var2, e3Var, 102);
        int i16 = 4;
        this.R3 = dagger.internal.b.b(new f3(w1Var, m3Var, this, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE, i16));
        this.S3 = m0.t(w1Var, m3Var, this, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
        this.T3 = m0.t(w1Var, m3Var, this, 99);
        this.K4 = new f3(w1Var, m3Var, this, 98, i16);
        this.U3 = m0.t(w1Var, m3Var, this, PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE);
        this.L4 = new f3(w1Var, m3Var, this, PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE, i16);
    }
}
