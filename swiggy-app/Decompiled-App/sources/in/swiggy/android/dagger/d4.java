package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import androidx.lifecycle.MutableLiveData;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.feature.landing.LandingCollectionFragment;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileListingCardEntity;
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
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.CompositeCardSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridCategoryCollectionSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMealsSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.tejas.commons.widgets.model.NudgeListingCardEntity;
import in.swiggy.android.tejas.im.clustercard.data.ClusterCardContainerEntity;
import in.swiggy.android.tejas.im.itemscard.data.ItemsCollectionCardEntity;
import in.swiggy.android.tejas.im.stackedDiscovery.data.StackedDiscoveryWidgetEntity;
import java.util.Map;
import java.util.Set;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class d4 implements dagger.android.b {
    public final f3 A;
    public final dagger.internal.c A0;
    public final dagger.internal.c A1;
    public final dagger.internal.c A2;
    public final dagger.internal.c A3;
    public dagger.internal.e A4;
    public final dagger.internal.e B;
    public final f3 B2;
    public dagger.internal.c B3;
    public dagger.internal.e B4;
    public final dagger.internal.c C;
    public final dagger.internal.c C0;
    public final dagger.internal.c C1;
    public final dagger.internal.c C2;
    public dagger.internal.c C3;
    public dagger.internal.e C4;
    public final dagger.internal.e D;
    public final dagger.internal.c D2;
    public f3 D3;
    public dagger.internal.a D4;
    public final dagger.internal.c E;
    public final dagger.internal.c E2;
    public f3 E3;
    public f3 E4;
    public final dagger.internal.c F;
    public final dagger.internal.c F2;
    public dagger.internal.c F3;
    public dagger.internal.e F4;
    public final dagger.internal.c G;
    public final f3 G2;
    public dagger.internal.c G3;
    public dagger.internal.e G4;
    public final dagger.internal.c H;
    public final dagger.internal.e H2;
    public dagger.internal.c H3;
    public f3 H4;
    public final dagger.internal.c I;
    public final dagger.internal.e I2;
    public dagger.internal.c I3;
    public f3 I4;
    public final dagger.internal.c J;
    public final dagger.internal.c J2;
    public f3 J3;
    public dagger.internal.c J4;
    public final dagger.internal.e K;
    public final dagger.internal.e K2;
    public f3 K3;
    public dagger.internal.c K4;
    public final dagger.internal.c L;
    public final dagger.internal.c L2;
    public dagger.internal.c L3;
    public dagger.internal.c L4;
    public final dagger.internal.c M;
    public final dagger.internal.c M2;
    public dagger.internal.c M3;
    public dagger.internal.e M4;
    public final dagger.internal.c N;
    public final dagger.internal.c N2;
    public dagger.internal.c N3;
    public dagger.internal.e N4;
    public final dagger.internal.c O;
    public final dagger.internal.e O2;
    public dagger.internal.c O3;
    public f3 O4;
    public final dagger.internal.c P;
    public final dagger.internal.e P2;
    public dagger.internal.c P3;
    public dagger.internal.c P4;
    public final dagger.internal.c Q;
    public final dagger.internal.c Q2;
    public dagger.internal.c Q3;
    public dagger.internal.c Q4;
    public final dagger.internal.c R;
    public final dagger.internal.c R2;
    public dagger.internal.c R3;
    public dagger.internal.c R4;
    public final dagger.internal.c S;
    public final dagger.internal.c S2;
    public f3 S3;
    public dagger.internal.c S4;
    public final dagger.internal.c T;
    public final dagger.internal.c T1;
    public final dagger.internal.c T2;
    public f3 T3;
    public dagger.internal.c T4;
    public final dagger.internal.c U;
    public final dagger.internal.e U1;
    public final dagger.internal.c U2;
    public dagger.internal.c U3;
    public dagger.internal.e U4;
    public final dagger.internal.c V;
    public final dagger.internal.c V1;
    public final f3 V2;
    public dagger.internal.c V3;
    public dagger.internal.e V4;
    public final dagger.internal.e W;
    public final dagger.internal.c W1;
    public final dagger.internal.c W2;
    public dagger.internal.c W3;
    public dagger.internal.e W4;
    public final dagger.internal.e X;
    public final dagger.internal.c X1;
    public final dagger.internal.c X2;
    public dagger.internal.c X3;
    public f3 X4;
    public final dagger.internal.e Y;
    public final f3 Y1;
    public final dagger.internal.c Y2;
    public dagger.internal.c Y3;
    public final f3 Y4;
    public final dagger.internal.c Z;
    public final dagger.internal.c Z1;
    public final dagger.internal.c Z2;
    public dagger.internal.c Z3;
    public final dagger.internal.e Z4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LandingCollectionFragment f39455a;
    public final dagger.internal.c a2;
    public final dagger.internal.c a3;
    public dagger.internal.c a4;
    public final dagger.internal.e a5;
    public final w1 b;
    public final dagger.internal.c b2;
    public final dagger.internal.c b3;
    public f3 b4;
    public final f3 b5;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z3 f39456c;
    public final dagger.internal.c c0;
    public final dagger.internal.c c1;
    public final dagger.internal.a c2;
    public final dagger.internal.c c3;
    public dagger.internal.c c4;
    public final dagger.internal.e c5;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d4 f39457d = this;
    public final f3 d2;
    public final dagger.internal.c d3;
    public dagger.internal.c d4;
    public final dagger.internal.e d5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.c f39458e;
    public final dagger.internal.c e1;
    public final f3 e2;
    public final dagger.internal.c e3;
    public dagger.internal.c e4;
    public final dagger.internal.e e5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f3 f39459f;
    public final f3 f2;
    public final dagger.internal.c f3;
    public dagger.internal.e f4;
    public final dagger.internal.e f5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.c f39460g;
    public final dagger.internal.e g1;
    public final dagger.internal.c g2;
    public final dagger.internal.e g3;
    public dagger.internal.e g4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.c f39461h;
    public final dagger.internal.c h2;
    public final dagger.internal.e h3;
    public dagger.internal.e h4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.c f39462i;
    public final dagger.internal.c i2;
    public final dagger.internal.c i3;
    public dagger.internal.c i4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f39463j;
    public final dagger.internal.c j2;
    public final dagger.internal.c j3;
    public dagger.internal.c j4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f39464k;
    public final dagger.internal.c k2;
    public final f3 k3;
    public dagger.internal.c k4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f39465l;
    public final f3 l2;
    public final dagger.internal.c l3;
    public dagger.internal.c l4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.c f39466m;
    public final dagger.internal.c m2;
    public final dagger.internal.c m3;
    public dagger.internal.c m4;
    public final dagger.internal.c n;
    public final dagger.internal.c n2;
    public final dagger.internal.c n3;
    public dagger.internal.c n4;
    public final f3 o;
    public final dagger.internal.c o2;
    public final dagger.internal.c o3;
    public dagger.internal.c o4;
    public final dagger.internal.c p;
    public final dagger.internal.c p0;
    public final dagger.internal.c p1;
    public final dagger.internal.c p2;
    public final f3 p3;
    public dagger.internal.c p4;
    public final dagger.internal.e q;
    public final dagger.internal.c q2;
    public final f3 q3;
    public dagger.internal.e q4;
    public final dagger.internal.e r;
    public final dagger.internal.e r2;
    public final dagger.internal.c r3;
    public dagger.internal.c r4;
    public final dagger.internal.e s;
    public final f3 s2;
    public final dagger.internal.c s3;
    public dagger.internal.e s4;
    public final dagger.internal.c t;
    public final dagger.internal.c t2;
    public final f3 t3;
    public dagger.internal.c t4;
    public final f3 u;
    public final f3 u2;
    public final dagger.internal.c u3;
    public dagger.internal.c u4;
    public final f3 v;
    public final dagger.internal.e v2;
    public final dagger.internal.c v3;
    public dagger.internal.c v4;
    public final f3 w;
    public final dagger.internal.e w2;
    public final dagger.internal.e w3;
    public dagger.internal.c w4;
    public final f3 x;
    public final dagger.internal.c x1;
    public final dagger.internal.c x2;
    public final dagger.internal.e x3;
    public dagger.internal.c x4;
    public final f3 y;
    public final dagger.internal.c y1;
    public final dagger.internal.c y2;
    public final f3 y3;
    public dagger.internal.c y4;
    public final f3 z;
    public final dagger.internal.c z2;
    public final f3 z3;
    public dagger.internal.e z4;

    public d4(w1 w1Var, z3 z3Var, LandingCollectionFragment landingCollectionFragment) {
        this.b = w1Var;
        this.f39456c = z3Var;
        this.f39455a = landingCollectionFragment;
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
        this.f39458e = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(eVar, v1Var, eVar2, v1Var2, eVar3, eVar4, eVar5, v1Var3, v1Var3, aVar, eVar6, eVar6, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, w1Var.L, w1Var.x5, w1Var.g1, w1Var.H5, w1Var.J7, w1Var.y1, w1Var.Y1, 2));
        this.f39459f = new f3(w1Var, z3Var, this, 1, 11);
        v1 v1Var4 = w1Var.r;
        this.f39460g = l0.B(w1Var.t, w1Var.f40463h, v1Var4, w1Var.f40467l);
        this.f39461h = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.v8, 19));
        this.f39462i = dagger.internal.c.a(new in.swiggy.android.feature.featureFlags.v2.usecase.c(w1Var.f40465j, w1Var.t));
        int i2 = 11;
        this.f39463j = dagger.internal.f.a(new f3(w1Var, z3Var, this, 2, i2));
        this.f39464k = dagger.internal.f.a(new f3(w1Var, z3Var, this, 3, i2));
        this.f39465l = dagger.internal.f.a(new f3(w1Var, z3Var, this, 4, i2));
        this.f39466m = dagger.internal.c.a(new in.swiggy.android.feature.landing.viewmodel.l0(w1Var.r, w1Var.p0, z3Var.f40695k, w1Var.N, w1Var.f40467l, z3Var.f40692h, w1Var.t, w1Var.f40466k, w1Var.f40459d, w1Var.H5, w1Var.J6, w1Var.u9, w1Var.s, w1Var.G5, z3Var.f40697m, w1Var.f40463h, z3Var.f40696l, w1Var.o, w1Var.L7, w1Var.K7, w1Var.v9, 0));
        this.n = dagger.internal.c.a(new in.swiggy.android.accounts.servicelines.t(w1Var.N, z3Var.f40692h, dagger.internal.c.a(dagger.internal.d.a()), w1Var.t, w1Var.o, w1Var.L8, w1Var.f40465j, 2));
        int i3 = 11;
        this.o = new f3(w1Var, z3Var, this, 5, i3);
        this.p = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.t(dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.P7, w1Var.L9, this.o, w1Var.v, n0.q(w1Var, z3Var, this, 6), w1Var.p0, w1Var.r, new f3(w1Var, z3Var, this, 7, i3), w1Var.f40465j, w1Var.f40463h, 3)), 4));
        this.q = n0.q(w1Var, z3Var, this, 11);
        this.r = n0.q(w1Var, z3Var, this, 10);
        this.s = n0.q(w1Var, z3Var, this, 12);
        this.t = m0.d(w1Var.N, w1Var.t, n0.q(w1Var, z3Var, this, 13), w1Var.r);
        int i4 = 11;
        this.u = new f3(w1Var, z3Var, this, 14, i4);
        this.v = new f3(w1Var, z3Var, this, 15, i4);
        this.w = new f3(w1Var, z3Var, this, 16, i4);
        this.x = new f3(w1Var, z3Var, this, 17, i4);
        this.y = new f3(w1Var, z3Var, this, 18, i4);
        this.z = new f3(w1Var, z3Var, this, 19, i4);
        this.A = new f3(w1Var, z3Var, this, 20, i4);
        dagger.internal.e eVarQ = n0.q(w1Var, z3Var, this, 21);
        this.B = eVarQ;
        this.C = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.v, this.w, w1Var.L7, z3Var.f40692h, this.x, w1Var.U7, w1Var.f40465j, this.y, this.z, this.A, eVarQ, w1Var.W7, w1Var.o9, w1Var.p9, w1Var.f40463h, 1));
        dagger.internal.e eVarQ2 = n0.q(w1Var, z3Var, this, 22);
        this.D = eVarQ2;
        int i5 = 3;
        this.E = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.u, this.C, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, z3Var.f40692h, w1Var.l3, eVarQ2, i5));
        this.F = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.u, this.C, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, z3Var.f40692h, w1Var.l3, this.D, i5));
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.u, this.C, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, z3Var.f40692h, w1Var.l3, this.D, i5));
        this.G = cVarA;
        this.H = in.swiggy.android.compose.screen.host.o6.j(l0.r(w1Var.l3, w1Var.N, this.E, this.F, cVarA));
        this.I = dagger.internal.c.a(dagger.internal.d.a());
        this.J = k0.e(w1Var.N, w1Var.r, w1Var.f40463h);
        dagger.internal.e eVarQ3 = n0.q(w1Var, z3Var, this, 23);
        this.K = eVarQ3;
        this.L = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.r, w1Var.K7, w1Var.L7, z3Var.f40692h, w1Var.N, w1Var.t, eVarQ3, w1Var.l3, 3));
        v1 v1Var5 = w1Var.K7;
        v1 v1Var6 = w1Var.L7;
        this.M = m0.f(w1Var.N, z3Var.f40692h, v1Var5, v1Var6);
        this.N = k0.c(w1Var.N, w1Var.t);
        this.O = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.P = l0.q(w1Var.r, w1Var.N);
        this.Q = in.swiggy.android.compose.screen.host.o6.z(w1Var.N, w1Var.r, w1Var.t);
        this.R = k0.l(w1Var.r, w1Var.N);
        this.S = k0.m(w1Var.r, w1Var.N, w1Var.t);
        this.T = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.U = m0.g(w1Var.N, w1Var.r, w1Var.u5);
        this.V = l0.z(w1Var.N, w1Var.r);
        this.W = n0.q(w1Var, z3Var, this, 24);
        this.X = n0.q(w1Var, z3Var, this, 25);
        this.Y = n0.q(w1Var, z3Var, this, 26);
        dagger.internal.c cVarV = k0.v(w1Var.N, w1Var.r);
        this.Z = cVarV;
        dagger.internal.c cVar = this.O;
        dagger.internal.c cVar2 = this.P;
        dagger.internal.c cVar3 = this.Q;
        dagger.internal.c cVar4 = this.R;
        dagger.internal.c cVar5 = this.S;
        dagger.internal.c cVar6 = this.T;
        dagger.internal.c cVar7 = this.U;
        dagger.internal.c cVar8 = this.V;
        v1 v1Var7 = w1Var.r;
        dagger.internal.e eVar7 = w1Var.f40459d;
        dagger.internal.a aVar2 = w1Var.N;
        v1 v1Var8 = w1Var.K7;
        v1 v1Var9 = w1Var.L7;
        dagger.internal.e eVar8 = w1Var.g3;
        dagger.internal.e eVar9 = w1Var.s3;
        dagger.internal.e eVar10 = w1Var.f40463h;
        this.c0 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, v1Var7, eVar7, aVar2, v1Var8, v1Var9, eVar8, eVar9, eVar10, this.W, this.X, this.Y, cVarV, w1Var.G7, eVar10, w1Var.f40467l));
        dagger.internal.c cVar9 = this.O;
        dagger.internal.c cVar10 = this.P;
        dagger.internal.c cVar11 = this.Q;
        dagger.internal.c cVar12 = this.R;
        dagger.internal.c cVar13 = this.S;
        dagger.internal.c cVar14 = this.T;
        dagger.internal.c cVar15 = this.U;
        dagger.internal.c cVar16 = this.V;
        v1 v1Var10 = w1Var.r;
        dagger.internal.e eVar11 = w1Var.f40459d;
        dagger.internal.a aVar3 = w1Var.N;
        v1 v1Var11 = w1Var.K7;
        v1 v1Var12 = w1Var.L7;
        dagger.internal.e eVar12 = w1Var.g3;
        dagger.internal.e eVar13 = w1Var.s3;
        dagger.internal.e eVar14 = w1Var.f40463h;
        this.p0 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar9, cVar10, cVar11, cVar12, cVar13, cVar14, cVar15, cVar16, v1Var10, eVar11, aVar3, v1Var11, v1Var12, eVar12, eVar13, eVar14, this.X, this.Y, this.Z, w1Var.G7, eVar14, w1Var.f40467l, aVar3, 0));
        dagger.internal.c cVar17 = this.O;
        dagger.internal.c cVar18 = this.P;
        dagger.internal.c cVar19 = this.Q;
        dagger.internal.c cVar20 = this.R;
        dagger.internal.c cVar21 = this.S;
        dagger.internal.c cVar22 = this.T;
        dagger.internal.c cVar23 = this.U;
        dagger.internal.c cVar24 = this.V;
        v1 v1Var13 = w1Var.r;
        dagger.internal.e eVar15 = w1Var.f40459d;
        dagger.internal.a aVar4 = w1Var.N;
        v1 v1Var14 = w1Var.K7;
        v1 v1Var15 = w1Var.L7;
        dagger.internal.e eVar16 = w1Var.g3;
        dagger.internal.e eVar17 = w1Var.s3;
        dagger.internal.e eVar18 = w1Var.f40463h;
        this.A0 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar17, cVar18, cVar19, cVar20, cVar21, cVar22, cVar23, cVar24, v1Var13, eVar15, aVar4, v1Var14, v1Var15, eVar16, eVar17, eVar18, this.X, this.Y, this.Z, w1Var.G7, eVar18, w1Var.f40467l, aVar4, 1));
        v1 v1Var16 = w1Var.r;
        this.C0 = l0.n(w1Var.t, this.D, v1Var16, w1Var.l3);
        this.c1 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, w1Var.r, w1Var.f40459d, w1Var.N, w1Var.K7, w1Var.L7, w1Var.g3, w1Var.s3, w1Var.f40463h, this.W, this.X, 1));
        this.e1 = l0.l(w1Var.t, this.D, w1Var.r);
        dagger.internal.e eVarQ4 = n0.q(w1Var, z3Var, this, 27);
        this.g1 = eVarQ4;
        this.p1 = m0.c(w1Var.N, z3Var.f40692h, eVarQ4);
        this.x1 = k0.u(w1Var.N, z3Var.f40692h);
        v1 v1Var17 = w1Var.u5;
        this.y1 = l0.e(w1Var.N, z3Var.f40692h, v1Var17, w1Var.r);
        v1 v1Var18 = w1Var.u5;
        this.A1 = l0.e(w1Var.N, z3Var.f40692h, v1Var18, w1Var.r);
        this.C1 = in.swiggy.android.compose.screen.host.o6.h(w1Var.N, w1Var.r, z3Var.f40692h);
        this.T1 = l0.f(w1Var.N, w1Var.r);
        dagger.internal.e eVarQ5 = n0.q(w1Var, z3Var, this, 28);
        this.U1 = eVarQ5;
        this.V1 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.r, this.g1, z3Var.f40692h, eVarQ5, 4));
        this.W1 = k0.d(w1Var.N, w1Var.t, w1Var.u5, w1Var.r);
        this.X1 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.f40460e, w1Var.r, w1Var.U7, z3Var.f40692h, 12));
        f3 f3Var = new f3(w1Var, z3Var, this, 29, 11);
        this.Y1 = f3Var;
        this.Z1 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, f3Var, this.D, 5));
        this.a2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.Y1, this.D, z3Var.f40692h, w1Var.Q, 2));
        this.b2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.Y1, this.D, 5));
        dagger.internal.a aVar5 = new dagger.internal.a();
        this.c2 = aVar5;
        int i6 = 11;
        this.d2 = new f3(w1Var, z3Var, this, 31, i6);
        this.e2 = new f3(w1Var, z3Var, this, 32, i6);
        f3 f3Var2 = new f3(w1Var, z3Var, this, 30, i6);
        this.f2 = f3Var2;
        this.g2 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.Y1, this.D, w1Var.K7, aVar5, w1Var.H7, f3Var2));
        this.h2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, w1Var.t, w1Var.u5, w1Var.N, z3Var.f40692h, w1Var.f40463h, 18));
        v1 v1Var19 = w1Var.r;
        this.i2 = m0.e(w1Var.N, w1Var.t, z3Var.f40692h, v1Var19, w1Var.u5);
        v1 v1Var20 = w1Var.r;
        this.j2 = l0.d(w1Var.N, w1Var.t, z3Var.f40692h, v1Var20, w1Var.u5);
        this.k2 = k0.k(dagger.internal.f.a(new f3(w1Var, z3Var, this, 33, 11)), w1Var.o, w1Var.r, w1Var.N, z3Var.f40692h);
        f3 f3Var3 = new f3(w1Var, z3Var, this, 34, 11);
        this.l2 = f3Var3;
        dagger.internal.e eVar19 = w1Var.v;
        v1 v1Var21 = w1Var.w7;
        dagger.internal.e eVar20 = w1Var.x1;
        v1 v1Var22 = w1Var.m3;
        dagger.internal.e eVar21 = w1Var.I5;
        dagger.internal.e eVar22 = w1Var.o;
        dagger.internal.e eVar23 = w1Var.f40459d;
        v1 v1Var23 = w1Var.r;
        dagger.internal.a aVar6 = w1Var.N;
        dagger.internal.e eVar24 = w1Var.t;
        this.m2 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar19, v1Var21, eVar20, v1Var22, eVar21, eVar22, eVar23, v1Var23, v1Var23, aVar6, eVar24, eVar24, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, z3Var.f40692h, f3Var3, w1Var.Y, 1));
        this.n2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.K7, w1Var.L7, w1Var.N, w1Var.r, w1Var.U7, 11));
        this.o2 = l0.m(z3Var.f40692h, w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d);
        this.p2 = k0.t(w1Var.N);
        this.q2 = k0.z(w1Var.r, w1Var.t);
        this.r2 = n0.q(w1Var, z3Var, this, 36);
        this.s2 = new f3(w1Var, z3Var, this, 35, 11);
        this.t2 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(this.q, (dagger.internal.e) w1Var.r, w1Var.t, (dagger.internal.e) w1Var.N, z3Var.f40692h, (dagger.internal.e) this.q2, (dagger.internal.e) this.s2, dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.f40467l, w1Var.N, w1Var.f40466k, w1Var.r, w1Var.f40463h, w1Var.Y, w1Var.f40459d, w1Var.K7, w1Var.L7, w1Var.o, w1Var.f40465j, w1Var.s3, 1)), w1Var.f40466k, (dagger.internal.e) w1Var.Z, w1Var.f40463h, this.D));
        this.u2 = new f3(w1Var, z3Var, this, 37, 11);
        this.v2 = n0.q(w1Var, z3Var, this, 38);
        dagger.internal.e eVarQ6 = n0.q(w1Var, z3Var, this, 39);
        this.w2 = eVarQ6;
        this.x2 = l0.o(z3Var.f40692h, w1Var.r, w1Var.N, this.v2, eVarQ6);
        dagger.internal.e eVarQ7 = n0.q(w1Var, z3Var, this, 40);
        v1 v1Var24 = w1Var.r;
        f3 f3Var4 = this.u2;
        dagger.internal.e eVar25 = w1Var.t;
        dagger.internal.e eVar26 = w1Var.r9;
        dagger.internal.e eVar27 = this.U1;
        this.y2 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(v1Var24, f3Var4, eVar25, eVar26, eVar27, w1Var.o, z3Var.f40692h, eVar27, this.x2, z3Var.f40695k, eVarQ7, w1Var.N, w1Var.j9, this.D, 1));
        this.z2 = l0.c(w1Var.N, w1Var.Y, w1Var.H7);
        dagger.internal.e eVar28 = w1Var.v;
        v1 v1Var25 = w1Var.w7;
        dagger.internal.e eVar29 = w1Var.x1;
        v1 v1Var26 = w1Var.m3;
        dagger.internal.e eVar30 = w1Var.I5;
        dagger.internal.e eVar31 = w1Var.o;
        dagger.internal.e eVar32 = w1Var.f40459d;
        v1 v1Var27 = w1Var.r;
        dagger.internal.a aVar7 = w1Var.N;
        dagger.internal.e eVar33 = w1Var.t;
        this.A2 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar28, v1Var25, eVar29, v1Var26, eVar30, eVar31, eVar32, v1Var27, v1Var27, aVar7, eVar33, eVar33, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, z3Var.f40692h, this.l2, w1Var.Y, 1));
        this.B2 = new f3(w1Var, z3Var, this, 41, 11);
        dagger.internal.c cVarT = l0.t(w1Var.L7, w1Var.K7, z3Var.f40695k);
        dagger.internal.a aVar8 = w1Var.N;
        this.C2 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(aVar8, z3Var.f40692h, this.C, this.B2, cVarT, this.c2, w1Var.s9, w1Var.f40466k, w1Var.f40465j, w1Var.l3, this.U1, w1Var.u5, aVar8, w1Var.t9, w1Var.f40459d));
        this.D2 = l0.b(w1Var.N, z3Var.f40692h);
        this.E2 = m0.b(w1Var.N, z3Var.f40692h);
        this.F2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, this.K, z3Var.f40692h, w1Var.f40459d, w1Var.t, w1Var.r, 6));
        int i7 = 11;
        this.G2 = new f3(w1Var, z3Var, this, 42, i7);
        this.H2 = dagger.internal.b.b(new f3(w1Var, z3Var, this, 9, i7));
        this.I2 = n0.q(w1Var, z3Var, this, 44);
        this.J2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.g1, this.G2, z3Var.n, this.W, w1Var.L9, 12));
        dagger.internal.e eVarQ8 = n0.q(w1Var, z3Var, this, 45);
        this.K2 = eVarQ8;
        int i8 = 2;
        this.L2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.g1, this.G2, z3Var.n, this.W, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.D, eVarQ8, i8));
        this.M2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.g1, this.G2, z3Var.n, this.W, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.D, this.K2, i8));
        this.N2 = dagger.internal.c.a(dagger.internal.d.a());
        this.O2 = n0.q(w1Var, z3Var, this, 46);
        this.P2 = n0.q(w1Var, z3Var, this, 47);
        this.Q2 = k0.h(in.swiggy.android.compose.screen.host.o6.k(this.n2, w1Var.N, w1Var.f40459d, z3Var.f40692h), w1Var.r);
        this.R2 = k0.f(this.a2);
        this.S2 = l0.j(w1Var.t);
        this.T2 = l0.p(w1Var.G5);
        this.U2 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.g1, w1Var.U7, w1Var.Ra, w1Var.f40463h, w1Var.r, w1Var.W7, w1Var.Sa, w1Var.K7, w1Var.L7, this.W, 2));
        f3 f3Var5 = new f3(w1Var, z3Var, this, 48, 11);
        this.V2 = f3Var5;
        dagger.internal.c cVarA2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, f3Var5, this.g1, w1Var.f40465j, w1Var.Sa, w1Var.f40463h, 15));
        this.W2 = cVarA2;
        this.X2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.N, w1Var.r, w1Var.f40465j, w1Var.f40459d, w1Var.f40466k, this.U2, cVarA2, new f3(w1Var, z3Var, this, 49, 11), w1Var.Ra, w1Var.f40463h));
        this.Y2 = k0.o(w1Var.l3, this.B, w1Var.s9, w1Var.n9);
        dagger.internal.c cVarI = k0.i(w1Var.m7);
        this.Z2 = cVarI;
        this.a3 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.u, this.U2, this.W2, this.Y2, this.C, w1Var.K7, z3Var.f40691g, w1Var.L7, cVarI, w1Var.s3));
        this.b3 = dagger.internal.c.a(dagger.internal.d.a());
        this.c3 = l0.h(k0.y(w1Var.s9, w1Var.n9, w1Var.l3), this.B);
        this.d3 = k0.g(k0.j(w1Var.s9, w1Var.n9, w1Var.l3), this.B);
        this.e3 = l0.A(this.W);
        this.f3 = k0.C(this.y2);
        this.g3 = n0.q(w1Var, z3Var, this, 50);
        dagger.internal.e eVarQ9 = n0.q(w1Var, z3Var, this, 51);
        this.h3 = eVarQ9;
        this.i3 = k0.w(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.t, w1Var.r, w1Var.f40459d, w1Var.Y, w1Var.f40467l, this.g3, eVarQ9, 8)));
        this.j3 = k0.b(w1Var.N, l0.k(w1Var.f40463h, l0.u(w1Var.K7, w1Var.L7, w1Var.r, w1Var.N)), this.W);
        this.k3 = new f3(w1Var, z3Var, this, 52, 11);
        this.l3 = l0.i(in.swiggy.android.compose.screen.host.o6.A(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.r, w1Var.t, this.k3, w1Var.Fa, w1Var.Va, m0.h(w1Var.K7, w1Var.y9, w1Var.L7, w1Var.r, w1Var.f40459d), z3Var.q))), w1Var.K7, w1Var.L7, w1Var.N);
        this.m3 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, z3Var.f40692h, w1Var.o, w1Var.l3, 1));
        this.n3 = l0.g(this.m3, dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, z3Var.f40692h, w1Var.o, w1Var.l3, 0)));
        dagger.internal.c cVarX = k0.x(w1Var.t);
        this.o3 = cVarX;
        int i9 = 11;
        f3 f3Var6 = new f3(w1Var, z3Var, this, 54, i9);
        f3 f3Var7 = new f3(w1Var, z3Var, this, 55, i9);
        f3 f3Var8 = new f3(w1Var, z3Var, this, 56, i9);
        this.p3 = f3Var8;
        f3 f3Var9 = new f3(w1Var, z3Var, this, 57, i9);
        this.q3 = f3Var9;
        this.r3 = dagger.internal.c.a(new in.swiggy.android.widget.griddishfirst.f(w1Var.L9, w1Var.r, w1Var.f40463h, w1Var.L7, w1Var.K7, z3Var.f40695k, w1Var.o, z3Var.f40692h, this.U1, w1Var.f40466k, w1Var.f40459d, w1Var.u5, w1Var.f40467l, w1Var.s, this.v2, w1Var.s3, cVarX, f3Var6, f3Var7, f3Var8, f3Var9, this.w, this.A, this.x, w1Var.f40465j, this.z, w1Var.o9, w1Var.p9, w1Var.H5, z3Var.f40697m, this.w2, this.W, this.D, new f3(w1Var, z3Var, this, 58, i9)));
        this.s3 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.l3, this.B2, this.o3, z3Var.f40697m, 1));
        int i10 = 11;
        this.t3 = new f3(w1Var, z3Var, this, 60, i10);
        this.u3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.t, w1Var.r, w1Var.N, z3Var.f40692h, w1Var.f40466k, w1Var.f40459d, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.o3, new f3(w1Var, z3Var, this, 59, i10), 5));
        this.v3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.f40466k, w1Var.f40459d, w1Var.t, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.o3, new f3(w1Var, z3Var, this, 61, 11), 6));
        this.w3 = n0.q(w1Var, z3Var, this, 64);
        this.x3 = n0.q(w1Var, z3Var, this, 65);
        int i11 = 11;
        this.y3 = new f3(w1Var, z3Var, this, 63, i11);
        f3 f3Var10 = new f3(w1Var, z3Var, this, 62, i11);
        f3 f3Var11 = new f3(w1Var, z3Var, this, 66, i11);
        this.z3 = f3Var11;
        this.A3 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(w1Var.t, w1Var.r, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.G7, w1Var.Z, w1Var.K7, w1Var.L7, z3Var.f40692h, this.U1, w1Var.f40463h, this.o3, w1Var.s3, w1Var.f40465j, this.t3, f3Var10, f3Var11, 6));
        k();
        f3 f3Var12 = this.S3;
        f3 f3Var13 = this.T3;
        w1 w1Var2 = this.b;
        this.V3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(f3Var12, f3Var13, w1Var2.N, 17));
        this.W3 = in.swiggy.android.compose.screen.host.o6.d(w1Var2.N);
        z3 z3Var2 = this.f39456c;
        this.X3 = in.swiggy.android.compose.screen.host.o6.l(z3Var2.f40692h);
        this.Y3 = in.swiggy.android.compose.screen.host.o6.l(z3Var2.f40692h);
        int i12 = 8;
        this.Z3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var2.u5, z3Var2.f40691g, w1Var2.N, w1Var2.K7, w1Var2.L7, w1Var2.r, i12));
        this.a4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var2.u5, z3Var2.f40691g, w1Var2.N, w1Var2.K7, w1Var2.L7, w1Var2.r, i12));
        d4 d4Var = this.f39457d;
        this.b4 = new f3(w1Var2, z3Var2, d4Var, 75, 11);
        this.c4 = dagger.internal.c.a(dagger.internal.d.a());
        this.d4 = com.swiggy.assure.v1.x0.i(w1Var2.r, w1Var2.N, this.W);
        this.e4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var2.K7, w1Var2.E3, w1Var2.N, z3Var2.f40692h, w1Var2.I, this.W, 9));
        this.f4 = dagger.internal.b.b(new f3(w1Var2, z3Var2, d4Var, 43, 11));
        this.g4 = n0.q(w1Var2, z3Var2, d4Var, 77);
        this.h4 = n0.q(w1Var2, z3Var2, d4Var, 78);
        this.i4 = dagger.internal.c.a(dagger.internal.d.a());
        this.j4 = dagger.internal.c.a(dagger.internal.d.a());
        this.k4 = dagger.internal.c.a(dagger.internal.d.a());
        this.l4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var2.u5, w1Var2.N, w1Var2.r, z3Var2.f40692h, w1Var2.f40463h, this.D, 17));
        dagger.internal.c cVarA3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var2.t, w1Var2.f40463h, w1Var2.r, w1Var2.H5, w1Var2.N, w1Var2.f40466k, w1Var2.f40459d, w1Var2.s, w1Var2.f40467l, w1Var2.o, 0));
        dagger.internal.e eVar34 = w1Var2.t;
        dagger.internal.a aVar9 = w1Var2.N;
        dagger.internal.e eVar35 = z3Var2.f40697m;
        dagger.internal.e eVar36 = z3Var2.f40692h;
        v1 v1Var28 = w1Var2.r;
        this.m4 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(eVar34, aVar9, cVarA3, eVar35, eVar36, v1Var28, z3Var2.f40695k, w1Var2.f40466k, w1Var2.f40459d, w1Var2.f40463h, w1Var2.H5, v1Var28, w1Var2.L7, w1Var2.K7, w1Var2.s, w1Var2.f40467l, this.D, this.w2, 0));
        this.n4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var2.r, w1Var2.t, this.v2, w1Var2.f40459d, w1Var2.N, w1Var2.f40467l, w1Var2.s, w1Var2.f40463h, w1Var2.o, 0));
        this.o4 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(w1Var2.r, w1Var2.t, w1Var2.p0, w1Var2.N, z3Var2.r, 8));
        int i13 = 11;
        this.p4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(z3Var2.f40692h, z3Var2.r, new f3(w1Var2, z3Var2, d4Var, 79, i13), this.p3, w1Var2.I5, w1Var2.f40463h, w1Var2.K7, w1Var2.L7, w1Var2.f40467l, w1Var2.s, new f3(w1Var2, z3Var2, d4Var, 80, i13), w1Var2.s3, this.D, this.W, this.w2, 0));
        i();
        j();
        int i14 = 11;
        this.Y4 = new f3(w1Var, z3Var, this, PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE, i14);
        this.Z4 = n0.q(w1Var, z3Var, this, 109);
        this.a5 = n0.q(w1Var, z3Var, this, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE);
        this.b5 = new f3(w1Var, z3Var, this, 0, i14);
        this.c5 = n0.q(w1Var, z3Var, this, 111);
        this.d5 = n0.q(w1Var, z3Var, this, 110);
        this.e5 = n0.q(w1Var, z3Var, this, 112);
        this.f5 = n0.q(w1Var, z3Var, this, 113);
    }

    public static void b(d4 d4Var, in.swiggy.android.feature.listing.factories.c cVar) {
        cVar.W = (in.swiggy.android.apputils.d0) d4Var.b.l3.get();
    }

    public static void c(d4 d4Var, in.swiggy.android.feature.landing.viewmodel.u uVar) {
        w1 w1Var = d4Var.b;
        uVar.f30499g = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
        w1Var.B();
        uVar.f30500h = (in.swiggy.android.compass.defaulting.d) w1Var.x1.get();
        uVar.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) w1Var.I5.get();
        uVar.f30502j = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        uVar.f30503k = (SharedPreferences) w1Var.f40459d.get();
        uVar.f30504l = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        uVar.f30505m = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        uVar.n = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        uVar.o = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        uVar.p = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        uVar.q = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        uVar.r = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
        uVar.s = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        uVar.t = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
        uVar.v = w1Var.u();
        uVar.w = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        uVar.x = (dagger.b) d4Var.f39458e.f27364a;
        uVar.y = (in.swiggy.android.ratingkit.a) d4Var.f39459f.get();
        uVar.z = (in.swiggy.android.lottieloader.k) w1Var.M2.get();
        uVar.A = (dagger.b) d4Var.f39460g.f27364a;
        uVar.B = (dagger.b) d4Var.f39461h.f27364a;
        uVar.C = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        uVar.D = (dagger.b) w1Var.F7.f27364a;
        uVar.E = (dagger.b) d4Var.f39462i.f27364a;
        uVar.F = (IFeatureFlags) w1Var.f40463h.get();
        uVar.m2 = new in.swiggy.android.tejas.feature.landing.a(new in.swiggy.android.tejas.feature.landing.d(in.swiggy.android.config.e.l((Retrofit) w1Var.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get()), (in.swiggy.android.tejas.commons.transformers.c) d4Var.f39463j.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) d4Var.f39464k.get(), (in.swiggy.android.tejas.commons.transformers.c) d4Var.f39465l.get());
        uVar.n2 = (in.swiggy.android.feature.landing.croutonbanner.b) w1Var.C9.get();
        z3 z3Var = d4Var.f39456c;
        uVar.r2 = (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get();
        uVar.s2 = (dagger.b) d4Var.f39466m.f27364a;
        uVar.t2 = (dagger.b) d4Var.n.f27364a;
        uVar.u2 = (dagger.b) d4Var.p.f27364a;
        uVar.v2 = (in.swiggy.android.landingkit.b) w1Var.eb.get();
        uVar.w2 = (IMroCartService) w1Var.p0.get();
        uVar.x2 = dagger.internal.b.a(d4Var.c2);
        uVar.y2 = dagger.internal.b.a(d4Var.D4);
        uVar.z2 = (io.reactivex.processors.b) d4Var.B.get();
        uVar.B2 = (in.swiggy.android.discovery.timetracker.a) w1Var.oa.get();
        uVar.C2 = (dagger.b) w1Var.wb.f27364a;
        uVar.D2 = (in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c) d4Var.V4.get();
        uVar.E2 = (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get();
        uVar.F2 = (io.reactivex.processors.c) w1Var.X8.get();
        uVar.H2 = dagger.internal.b.a(d4Var.X4);
        uVar.I2 = (in.swiggy.android.dish.impl.a) d4Var.v2.get();
        uVar.J2 = dagger.internal.b.a(d4Var.f2);
        uVar.K2 = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
        uVar.l4 = dagger.internal.b.a(d4Var.N4);
        uVar.o4 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
        uVar.p4 = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        uVar.q4 = (in.swiggy.android.splashcommon.b) z3Var.t.get();
        uVar.r4 = new in.swiggy.android.apputils.usecase.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
        uVar.s4 = (in.swiggy.android.fragments.p004dynamicwidget.k) w1Var.c8.get();
        uVar.u4 = (in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a) d4Var.Y4.get();
        dagger.internal.b.a(w1Var.jb);
        uVar.v4 = dagger.internal.b.a(w1Var.kb);
        uVar.w4 = (c) z3Var.f40694j.get();
        uVar.y4 = dagger.internal.b.a(w1Var.ib);
        uVar.z4 = dagger.internal.b.a(w1Var.hb);
        uVar.A4 = dagger.internal.b.a(w1Var.gb);
        uVar.B4 = (in.swiggy.android.swiggylocation.base.a) w1Var.f40468m.get();
        uVar.L4 = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        uVar.G2 = (in.swiggy.android.commonapp_kit.feature.header.location.a) d4Var.a5.get();
    }

    public static void d(d4 d4Var, in.swiggy.android.widget.item.meals.d dVar) {
        dVar.f74521e = d4Var.h();
        dVar.f74522f = (in.swiggy.android.dish.impl.a) d4Var.v2.get();
        w1 w1Var = d4Var.b;
        dVar.f74523g = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        dVar.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        dVar.f74525i = (IFeatureFlags) w1Var.f40463h.get();
        dVar.f74526j = (SharedPreferences) w1Var.f40459d.get();
        dVar.f74527k = (in.swiggy.android.apputils.c0) w1Var.s3.get();
        dVar.f74520d = (in.swiggy.android.dishkit.interfaces.a) d4Var.w2.get();
        dVar.f74528l = (in.swiggy.android.listingkit.handlers.c) d4Var.W.get();
    }

    public static void e(d4 d4Var, in.swiggy.android.feature.listing.factories.f fVar) {
        fVar.f0 = (in.swiggy.android.mxn.grid.nativemxn.j) d4Var.G2.get();
        fVar.d0 = (in.swiggy.android.listingkit.handlers.a) d4Var.D.get();
        fVar.e0 = (in.swiggy.android.listingkit.handlers.c) d4Var.W.get();
    }

    public final Set A() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) this.Q3.f27364a));
    }

    public final Set B() {
        w1 w1Var = this.b;
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (dagger.b) this.X3.f27364a, (dagger.b) this.Y3.f27364a));
    }

    public final Set C() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) this.P3.f27364a));
    }

    public final Set D() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) this.Z3.f27364a, (dagger.b) this.a4.f27364a));
    }

    public final Set E() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) this.U3.f27364a));
    }

    public final Set F() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) this.e4.f27364a));
    }

    public final Set G() {
        in.swiggy.android.viewmodelfactoryutils.e eVar = (in.swiggy.android.viewmodelfactoryutils.e) this.H2.get();
        in.swiggy.android.viewmodelfactoryutils.e eVar2 = (in.swiggy.android.viewmodelfactoryutils.e) this.f4.get();
        in.swiggy.android.viewmodelfactoryutils.e eVar3 = (in.swiggy.android.viewmodelfactoryutils.e) this.s4.get();
        in.swiggy.android.widget.grid.rxcards.factory.b bVar = new in.swiggy.android.widget.grid.rxcards.factory.b((in.swiggy.android.listingkit.interfaces.e) this.w3.get(), (in.swiggy.android.listingkit.interfaces.e) this.x3.get(), (in.swiggy.android.listingkit.handlers.c) this.W.get(), (String) this.q.get(), (io.reactivex.internal.disposables.a) this.U1.get(), ((Boolean) this.f39456c.n.get()).booleanValue(), (IFeatureFlags) this.b.f40463h.get());
        m(bVar);
        return ImmutableSet.s(eVar, eVar2, eVar3, bVar);
    }

    public final Set H() {
        return ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]);
    }

    public final in.swiggy.android.dodineoutwidgets.factories.b f() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dodineoutwidgets.factories.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f39456c.f40692h.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), new in.swiggy.android.web.intentChooser.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())), (String) this.q.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get());
    }

    public final in.swiggy.android.dodineoutwidgets.factories.p g() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dodineoutwidgets.factories.p((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f39456c.f40692h.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), new in.swiggy.android.web.intentChooser.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())));
    }

    public final in.swiggy.android.dynamicwidget.common.theme.d h() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
    }

    public final void i() {
        w1 w1Var = this.b;
        z3 z3Var = this.f39456c;
        d4 d4Var = this.f39457d;
        this.q4 = dagger.internal.b.b(new f3(w1Var, z3Var, d4Var, 81, 11));
        dagger.internal.e eVarQ = n0.q(w1Var, z3Var, d4Var, 82);
        this.r4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.r, w1Var.t, w1Var.f40459d, w1Var.H5, w1Var.N, w1Var.u5, w1Var.o, w1Var.f40466k, this.v2, this.Y1, this.q4, this.D, eVarQ, 0));
        this.s4 = dagger.internal.b.b(new f3(w1Var, z3Var, d4Var, 76, 11));
        this.t4 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.K7, w1Var.L7, z3Var.f40692h, w1Var.N, 4));
        this.u4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(z3Var.f40692h, w1Var.N, w1Var.r, 29));
        this.v4 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.K7, w1Var.L7, z3Var.f40692h, w1Var.N, 3));
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.l3, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, z3Var.f40692h, w1Var.U7, 2));
        this.w4 = cVarA;
        this.x4 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(cVarA, w1Var.Q, w1Var.L7, w1Var.K7, z3Var.f40692h, w1Var.N, w1Var.t, w1Var.u5, w1Var.r, w1Var.s, w1Var.f40465j, 3));
        this.y4 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.K7, w1Var.L7, w1Var.t, w1Var.r, w1Var.f40459d, this.c2, this.G2, 7));
        int i2 = 11;
        dagger.internal.a.a(this.c2, new f3(w1Var, z3Var, d4Var, 8, i2));
        this.z4 = n0.q(w1Var, z3Var, d4Var, 84);
        this.A4 = n0.q(w1Var, z3Var, d4Var, 85);
        this.B4 = n0.q(w1Var, z3Var, d4Var, 86);
        this.C4 = n0.q(w1Var, z3Var, d4Var, 87);
        this.D4 = new dagger.internal.a();
        this.E4 = new f3(w1Var, z3Var, d4Var, 89, i2);
        this.F4 = dagger.internal.f.a(new f3(w1Var, z3Var, d4Var, 92, i2));
        this.G4 = dagger.internal.f.a(new f3(w1Var, z3Var, d4Var, 93, i2));
        this.H4 = new f3(w1Var, z3Var, d4Var, 91, i2);
        this.I4 = new f3(w1Var, z3Var, d4Var, 90, i2);
        this.J4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.E4, z3Var.f40692h, w1Var.f40463h, w1Var.Ja, this.I4, z3Var.f40691g, dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.L7, w1Var.o, w1Var.K7, k0.p(w1Var.r, w1Var.f40467l))), this.E3, this.W, 5));
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        LandingCollectionFragment landingCollectionFragment = (LandingCollectionFragment) obj;
        z3 z3Var = this.f39456c;
        landingCollectionFragment.O = (dagger.android.c) ((v3) z3Var.L).get();
        landingCollectionFragment.Q = this.b5;
        w1 w1Var = this.b;
        landingCollectionFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        landingCollectionFragment.Y = dagger.internal.b.a(w1Var.E2);
        landingCollectionFragment.c0 = (in.swiggy.android.feature.landing.service.g) this.d5.get();
        landingCollectionFragment.p0 = (in.swiggy.android.fragmentservices.impl.e) this.e5.get();
        landingCollectionFragment.A0 = (in.swiggy.android.discovery.services.a) this.f5.get();
        landingCollectionFragment.C0 = (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get();
        landingCollectionFragment.c1 = (in.swiggy.android.cartkit.interfaces.a) z3Var.f40697m.get();
        landingCollectionFragment.g1 = (in.swiggy.android.mndutils.interfaces.p) z3Var.f40691g.get();
        landingCollectionFragment.p1 = (in.swiggy.android.discovery.contextualtrigger.triggers.l) w1Var.X9.get();
        landingCollectionFragment.x1 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
        landingCollectionFragment.y1 = (in.swiggy.android.feature.loyalty.a) w1Var.G.get();
        landingCollectionFragment.A1 = new in.swiggy.android.partialcart.o((in.swiggy.android.repositories.cart.interfaces.f) w1Var.X1.get(), (ICartServiceProvider) z3Var.f40695k.get(), (IMroCartService) w1Var.p0.get());
    }

    public final void j() {
        w1 w1Var = this.b;
        z3 z3Var = this.f39456c;
        d4 d4Var = this.f39457d;
        f3 f3Var = new f3(w1Var, z3Var, d4Var, 88, 11);
        int i2 = 11;
        f3 f3Var2 = new f3(w1Var, z3Var, d4Var, 94, i2);
        f3 f3Var3 = new f3(w1Var, z3Var, d4Var, 95, i2);
        f3 f3Var4 = new f3(w1Var, z3Var, d4Var, 96, i2);
        f3 f3Var5 = new f3(w1Var, z3Var, d4Var, 97, i2);
        this.K4 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.u, w1Var.N, w1Var.t, this.d2, this.D4, z3Var.f40692h, this.G2, this.C, this.E3, f3Var, this.E4, w1Var.E3, w1Var.I, f3Var2, w1Var.Y, w1Var.v, f3Var3, f3Var4, f3Var5, this.J3, w1Var.f40463h, 2));
        this.L4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.U7, w1Var.Ka, w1Var.La, this.V2, z3Var.f40692h, 0));
        this.M4 = n0.q(w1Var, z3Var, d4Var, 99);
        this.N4 = n0.q(w1Var, z3Var, d4Var, 98);
        int i3 = 11;
        this.O4 = new f3(w1Var, z3Var, d4Var, 100, i3);
        this.P4 = in.swiggy.android.compose.screen.host.o6.i(w1Var.N, w1Var.K7, w1Var.L7);
        this.Q4 = k0.n(w1Var.r, w1Var.f40463h);
        dagger.internal.c cVarG = in.swiggy.android.compose.screen.host.o6.g(w1Var.N, w1Var.Y, w1Var.K7, w1Var.L7);
        f3 f3Var6 = new f3(w1Var, z3Var, d4Var, 101, i3);
        this.R4 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(w1Var.K7, w1Var.L7, w1Var.E3, w1Var.f40459d, w1Var.La, w1Var.I, this.E3, this.O4, w1Var.Y, w1Var.H7, w1Var.f40465j, this.K3, this.o3, this.P4, this.Q4, cVarG, w1Var.t, f3Var6, w1Var.f40463h, this.W, this.K2, 3));
        this.S4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(new f3(w1Var, z3Var, d4Var, 102, 11), w1Var.f40463h, 27));
        dagger.internal.c cVarA = k0.a(w1Var.N);
        this.T4 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(w1Var.N, z3Var.f40692h, w1Var.u5, w1Var.s, w1Var.K7, w1Var.L7, w1Var.f40459d, w1Var.l3, this.D, w1Var.Y, this.S4, cVarA, w1Var.f40463h, this.K2, 4));
        int i4 = 11;
        dagger.internal.a.a(this.D4, dagger.internal.b.b(new f3(w1Var, z3Var, d4Var, 83, i4)));
        this.U4 = n0.q(w1Var, z3Var, d4Var, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
        this.V4 = n0.q(w1Var, z3Var, d4Var, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE);
        this.W4 = dagger.internal.b.b(new f3(w1Var, z3Var, d4Var, PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE, i4));
        this.X4 = new f3(w1Var, z3Var, d4Var, PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE, i4);
    }

    public final void k() {
        w1 w1Var = this.b;
        dagger.internal.e eVar = w1Var.o;
        z3 z3Var = this.f39456c;
        this.B3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(this.Y1, eVar, z3Var.f40692h, w1Var.r9, this.U1, this.t3, this.o3, w1Var.f40463h, this.z3, z3Var.n, 4));
        d4 d4Var = this.f39457d;
        f3 f3Var = new f3(w1Var, z3Var, d4Var, 67, 11);
        this.C3 = dagger.internal.c.a(new in.swiggy.android.accounts.viewmodel.n(w1Var.t, w1Var.y9, w1Var.f40463h, this.Y1, w1Var.o, z3Var.f40692h, this.U1, w1Var.K7, w1Var.L7, w1Var.x9, w1Var.r, w1Var.N, w1Var.Q, w1Var.f40459d, z3Var.f40691g, this.o3, this.B, w1Var.ab, this.D, f3Var, 3));
        int i2 = 11;
        this.D3 = new f3(w1Var, z3Var, d4Var, 69, i2);
        this.E3 = new f3(w1Var, z3Var, d4Var, 68, i2);
        f3 f3Var2 = new f3(w1Var, z3Var, d4Var, 53, i2);
        this.F3 = dagger.internal.c.a(new in.swiggy.android.mxn.grid.basevm.g(this.Q2, this.R2, this.H, this.S2, this.T2, this.X2, this.a3, this.b3, this.c3, this.d3, this.e3, this.f3, w1Var.f40459d, w1Var.f40465j, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.Ta, w1Var.f40466k, this.i3, w1Var.E3, this.j3, this.l3, z3Var.f40692h, w1Var.I, w1Var.f40463h, this.Z2, f3Var2, w1Var.l3, this.W, w1Var.H7));
        dagger.internal.c cVarH = com.swiggy.assure.v1.x0.h(this.g1);
        this.G3 = cVarH;
        this.H3 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(w1Var.G5, w1Var.N, w1Var.Qa, w1Var.s, w1Var.f40467l, w1Var.u5, this.U1, this.J2, z3Var.f40692h, z3Var.f40691g, this.F3, cVarH, w1Var.f40463h, w1Var.r, w1Var.t));
        this.I3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.g1, this.G2, z3Var.n, this.W, w1Var.L9, 12));
        dagger.internal.c cVarA = dagger.internal.c.a(dagger.internal.d.a());
        int i3 = 11;
        f3 f3Var3 = new f3(w1Var, z3Var, d4Var, 70, i3);
        this.J3 = f3Var3;
        f3 f3Var4 = new f3(w1Var, z3Var, d4Var, 71, i3);
        this.K3 = f3Var4;
        this.L3 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.F3, cVarA, w1Var.q9, w1Var.U7, w1Var.f40463h, w1Var.W7, w1Var.L7, w1Var.K7, w1Var.f40467l, w1Var.La, w1Var.s, w1Var.Qa, w1Var.s3, w1Var.f40465j, f3Var3, f3Var4, w1Var.Y, this.G2, this.W, this.K2, z3Var.n, 1));
        this.M3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, this.d2, w1Var.N, w1Var.r, z3Var.f40692h, w1Var.H7, w1Var.K7, w1Var.Ca, w1Var.f40463h, this.E3, w1Var.I, w1Var.La, this.W, 1));
        f3 f3Var5 = new f3(w1Var, z3Var, d4Var, 72, 11);
        this.N3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, w1Var.K7, w1Var.N, z3Var.f40692h, w1Var.I, w1Var.Y, w1Var.La, w1Var.t, this.E3, this.d2, f3Var5, this.W, this.K2, 2));
        dagger.internal.a aVar = w1Var.N;
        v1 v1Var = w1Var.r;
        this.O3 = in.swiggy.android.compose.screen.host.o6.e(aVar, this.C, this.K2, this.W, v1Var);
        this.P3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.K7, w1Var.t, z3Var.f40692h, w1Var.E3, w1Var.I, w1Var.N, w1Var.H7, this.E3, this.d2, w1Var.f40463h, this.W, this.K2, 3));
        v1 v1Var2 = w1Var.K7;
        this.Q3 = com.swiggy.assure.v1.x0.f(w1Var.N, w1Var.t, w1Var.H7, v1Var2);
        v1 v1Var3 = w1Var.K7;
        this.R3 = in.swiggy.android.compose.screen.host.o6.f(w1Var.N, w1Var.t, z3Var.f40692h, v1Var3, w1Var.r);
        int i4 = 11;
        f3 f3Var6 = new f3(w1Var, z3Var, d4Var, 73, i4);
        this.S3 = f3Var6;
        f3 f3Var7 = new f3(w1Var, z3Var, d4Var, 74, i4);
        this.T3 = f3Var7;
        this.U3 = com.swiggy.assure.v1.x0.g(dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(f3Var6, f3Var7, w1Var.r, 18)), w1Var.r);
    }

    public final void l(in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar) {
        w1 w1Var = this.b;
        bVar.f69362c = dagger.internal.b.a(w1Var.L7);
        bVar.f69363d = dagger.internal.b.a(w1Var.K7);
        bVar.f69364e = dagger.internal.b.a(w1Var.E3);
        bVar.f69365f = dagger.internal.b.a(this.f39456c.f40692h);
        bVar.f69366g = dagger.internal.b.a(w1Var.I);
        bVar.f69368i = dagger.internal.b.a(w1Var.N);
        bVar.f69369j = dagger.internal.b.a(w1Var.Y);
    }

    public final void m(in.swiggy.android.widget.grid.rxcards.factory.b bVar) {
        w1 w1Var = this.b;
        bVar.f72945g = dagger.internal.b.a(this.t3);
        bVar.f72946h = new in.swiggy.android.mxn.feature.dynamicwidget.g((in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.dynamicwidget.common.d) this.v.get(), (in.swiggy.android.dynamicwidget.common.b) this.w.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) this.A.get(), (in.swiggy.android.tejas.feature.dynamicwidget.network.a) this.x.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.mxn.feature.dynamicwidget.h) this.z.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) this.f39456c.f40692h.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) w1Var.o9.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) w1Var.p9.get(), (IFeatureFlags) w1Var.f40463h.get());
    }

    public final in.swiggy.android.listingkit.utils.h n() {
        return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final in.swiggy.android.instamart.alerts.b o() {
        return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final Map p() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(18);
        in.swiggy.android.dovoucher.factory.a aVar = new in.swiggy.android.dovoucher.factory.a(0);
        aVar.b = (dagger.b) this.n3.f27364a;
        in.swiggy.android.widget.griddishfirst.b bVarN = in.swiggy.android.compose.screen.host.o6.n(n0VarA, GridSkuCollectionsSection.class, aVar);
        bVarN.f73057c = (dagger.b) this.r3.f27364a;
        w1 w1Var = this.b;
        bVarN.f73058d = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        bVarN.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        n0VarA.b(GridDishFirstSection.class, bVarN);
        in.swiggy.android.widget.grid.meals.b bVar = new in.swiggy.android.widget.grid.meals.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
        bVar.f72382c = (dagger.b) this.s3.f27364a;
        in.swiggy.android.dovoucher.factory.a aVarV = l0.v(n0VarA, GridMealsSection.class, bVar);
        aVarV.b = (dagger.b) this.u3.f27364a;
        in.swiggy.android.widget.grid.rxcards.similar.a aVarW = l0.w(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.restaurants.a.class, aVarV);
        aVarW.b = (dagger.b) this.v3.f27364a;
        aVarW.f73018c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarW.f73019d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarW.f73020e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        in.swiggy.android.widget.grid.rxcards.favourite.a aVarA = m0.A(n0VarA, GridSimilarRestaurantSection.class, aVarW);
        aVarA.f72949a = (dagger.b) this.A3.f27364a;
        aVarA.b = (dagger.b) this.B3.f27364a;
        aVarA.f72950c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarA.f72951d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarA.f72952e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVarA.f72953f = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        aVarA.f72954g = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVarA.f72955h = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVarA.f72956i = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        aVarA.f72957j = (SharedPreferences) w1Var.f40459d.get();
        in.swiggy.android.dovoucher.factory.a aVarJ = com.swiggy.assure.v1.x0.j(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class, aVarA);
        aVarJ.b = (dagger.b) this.C3.f27364a;
        n0VarA.b(GridGenericDinersoneRestaurantSection.class, aVarJ);
        n0VarA.b(in.swiggy.android.tejas.commons.instamart.grid.models.a.class, new in.swiggy.android.widget.grid.meals.b(da.c(w1Var), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.E3.get()));
        n0VarA.b(GridCategoryCollectionSection.class, new in.swiggy.android.widget.instamart.grid.factory.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.E3.get()));
        n0VarA.b(CompositeCardSection.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.E3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), da.c(w1Var)));
        n0VarA.b(in.swiggy.android.tejas.im.multicategory.models.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.E3.get(), 0));
        z3 z3Var = this.f39456c;
        n0VarA.b(in.swiggy.android.tejas.im.topPicks.c.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.E3.get(), n()));
        n0VarA.b(in.swiggy.android.tejas.im.valuePerception.a.class, new in.swiggy.android.widget.instamart.grid.factory.d((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), w1Var.n0(), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.E3.get(), n()));
        n0VarA.b(in.swiggy.android.tejas.im.prebook.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.E3.get(), 1));
        n0VarA.b(in.swiggy.android.tejas.im.reels.models.b.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.component.reels.c) w1Var.bb.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.E3.get(), (in.swiggy.android.instamart.repository.d) w1Var.cb.get()));
        n0VarA.b(in.swiggy.android.tejas.im.dynamicItemCard.a.class, new in.swiggy.android.widget.grid.rxcards.similar.a(h(), da.c(w1Var), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.E3.get(), (dagger.b) this.C.f27364a));
        n0VarA.b(in.swiggy.android.feature.home.bookinghud.b.class, new in.swiggy.android.feature.home.bookinghud.e());
        n0VarA.b(DineoutRestaurantSection.class, new in.swiggy.android.dodineoutwidgets.factories.l((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), new in.swiggy.android.web.intentChooser.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())), (in.swiggy.android.apputils.d0) w1Var.l3.get()));
        return n0VarA.a();
    }

    public final Map q() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(17);
        n0VarA.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
        n0VarA.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
        n0VarA.b(x6.class, i9.g());
        n0VarA.b(in.swiggy.android.dodineoutwidgets.di.a.class, in.swiggy.android.dagger.gifting.a.e());
        return n0VarA.a();
    }

    public final ImmutableMap r() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(9);
        dagger.b bVar = (dagger.b) this.t4.f27364a;
        dagger.internal.e eVar = this.q;
        n0VarA.b(TextBannerEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a(bVar, (String) eVar.get(), 2));
        n0VarA.b(DinersoneRestaurantEntity.class, new in.swiggy.android.widget_item_ticket_info.factories.b((dagger.b) this.u4.f27364a, (String) eVar.get(), (in.swiggy.android.listingkit.interfaces.e) this.r.get()));
        dagger.b bVar2 = (dagger.b) this.v4.f27364a;
        w1 w1Var = this.b;
        n0VarA.b(in.swiggy.android.tejas.feature.floatingprogressbutton.model.c.class, new in.swiggy.android.widget_item_floating_progress_button.factories.a(bVar2, (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (String) eVar.get()));
        n0VarA.b(BookingDataEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) this.x4.f27364a, (String) eVar.get(), 0));
        n0VarA.b(in.swiggy.android.tejas.feature.container.model.a.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) this.y4.f27364a, (String) eVar.get(), 1));
        n0VarA.b(EntityTileListingCardEntity.class, new in.swiggy.android.widget_item_entity_tile.factories.b((in.swiggy.android.apputils.d0) w1Var.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) this.E.f27364a, (dagger.b) this.G.f27364a, (dagger.b) this.F.f27364a, (String) eVar.get()));
        n0VarA.b(DineoutRestaurantBigTileEntity.class, f());
        n0VarA.b(DineoutRestaurantCollectionEntity.class, new in.swiggy.android.dodineoutwidgets.factories.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f39456c.f40692h.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), f(), g()));
        n0VarA.b(DineoutRestaurantSmallTileEntity.class, g());
        return n0VarA.a();
    }

    public final Map s() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(17);
        in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a aVar = new in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a();
        w1 w1Var = this.b;
        aVar.f79388a = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVar.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVar.f79389c = (IFeatureFlags) w1Var.f40463h.get();
        aVar.f79390d = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
        aVar.f79391e = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        z3 z3Var = this.f39456c;
        aVar.f79392f = (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get();
        dagger.internal.e eVar = this.U1;
        aVar.f79394h = (io.reactivex.internal.disposables.a) eVar.get();
        aVar.f79395i = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVar.f79396j = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVar.f79397k = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVar.f79398l = (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get();
        aVar.f79399m = (io.reactivex.processors.b) this.B.get();
        aVar.n = dagger.internal.b.a(w1Var.y9);
        aVar.o = (in.swiggy.android.mndutils.interfaces.p) z3Var.f40691g.get();
        aVar.p = (SharedPreferences) w1Var.f40459d.get();
        aVar.f79393g = (in.swiggy.android.listingkit.handlers.a) this.D.get();
        n0VarA.b(DinersoneRestaurantEntity.class, aVar);
        n0VarA.b(LabelEntity.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), in.swiggy.android.tejas.feature.trackv3.b.x((String) this.q.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
        n0VarA.b(in.swiggy.android.tejas.feature.listing.collection.model.d.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), dagger.internal.b.a(this.c2), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
        n0VarA.b(in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.handlers.b) this.z4.get()));
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        in.swiggy.android.menucommons.datamodel.h1 h1Var = (in.swiggy.android.menucommons.datamodel.h1) z3Var.r.get();
        dagger.internal.e eVar2 = this.h3;
        n0VarA.b(in.swiggy.android.tejas.feature.menu.restlicense.model.b.class, new in.swiggy.android.widget.list.expandable.cta.factory.a(kVar, cVar, h1Var, (in.swiggy.android.menu.impl.a) eVar2.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), dagger.internal.b.a(this.f2)));
        n0VarA.b(in.swiggy.android.tejas.feature.menu.restaddress.model.b.class, new in.swiggy.android.widgetlist.menufooter.factory.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.menu.impl.a) eVar2.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get()));
        in.swiggy.android.widget.multisizemxn.a aVar2 = new in.swiggy.android.widget.multisizemxn.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get(), (in.swiggy.android.mndutils.interfaces.p) z3Var.f40691g.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), n());
        aVar2.s = (io.reactivex.d) this.g1.get();
        aVar2.t = (io.reactivex.internal.disposables.a) eVar.get();
        aVar2.u = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
        dagger.internal.e eVar3 = this.Y;
        aVar2.v = (MutableLiveData) eVar3.get();
        aVar2.w = (MutableLiveData) this.A4.get();
        aVar2.x = (in.swiggy.android.mndutils.h) w1Var.q9.get();
        aVar2.y = new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (SharedPreferences) w1Var.f40459d.get());
        aVar2.z = (BusinessLine) this.B4.get();
        aVar2.A = (in.swiggy.android.apputils.d0) w1Var.l3.get();
        aVar2.B = (dagger.b) this.C.f27364a;
        dagger.internal.e eVar4 = this.W;
        aVar2.q = (in.swiggy.android.listingkit.handlers.c) eVar4.get();
        aVar2.r = (in.swiggy.android.listingkit.interfaces.v) this.C4.get();
        n0VarA.b(in.swiggy.android.tejas.feature.home.model.staggeredgrid.d.class, aVar2);
        in.swiggy.android.widget.clustercard.j jVar = new in.swiggy.android.widget.clustercard.j((dagger.b) this.K4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get());
        jVar.f69456e = dagger.internal.b.a(w1Var.L7);
        jVar.f69457f = dagger.internal.b.a(w1Var.K7);
        n0VarA.b(ClusterCardContainerEntity.class, jVar);
        in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) this.J4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
        l(bVar);
        n0VarA.b(ItemsCollectionCardEntity.class, bVar);
        in.swiggy.android.feature.progressivebanner.b bVar2 = new in.swiggy.android.feature.progressivebanner.b((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get());
        bVar2.f49873f = (in.swiggy.android.listingkit.handlers.c) eVar4.get();
        n0VarA.b(in.swiggy.android.tejas.feature.home.model.progressivebanner.c.class, bVar2);
        in.swiggy.android.clusterwidget.factory.a aVarX = m0.x(n0VarA, in.swiggy.android.tejas.feature.home.model.progressivebanner.e.class, new in.swiggy.android.feature.progressivebanner.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (io.reactivex.internal.disposables.a) eVar.get(), (io.reactivex.processors.a) w1Var.Y8.get(), (MutableLiveData) eVar3.get()));
        aVarX.f31177a = (dagger.b) this.L4.f27364a;
        aVarX.b = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVarX.f31178c = (IFeatureFlags) w1Var.f40463h.get();
        aVarX.f31179d = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVarX.f31180e = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarX.f31181f = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarX.f31182g = dagger.internal.b.a(this.N4);
        aVarX.f31183h = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVarX.f31184i = (BusinessLine) this.B4.get();
        aVarX.f31185j = dagger.internal.b.a(w1Var.f40459d);
        aVarX.f31187l = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        aVarX.f31186k = (in.swiggy.android.listingkit.handlers.c) eVar4.get();
        n0VarA.b(in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b.class, aVarX);
        in.swiggy.android.widget.primaryfilters.a aVar3 = new in.swiggy.android.widget.primaryfilters.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (SharedPreferences) w1Var.f40459d.get());
        aVar3.f76407h = (in.swiggy.android.listingkit.handlers.c) eVar4.get();
        n0VarA.b(in.swiggy.android.tejas.feature.home.model.primaryfilter.d.class, aVar3);
        in.swiggy.android.feature.progressivebanner.b bVar3 = new in.swiggy.android.feature.progressivebanner.b((dagger.b) this.R4.f27364a);
        bVar3.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        bVar3.f49870c = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        bVar3.f49872e = (in.swiggy.android.mndutils.interfaces.p) z3Var.f40691g.get();
        bVar3.f49873f = (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get();
        n0VarA.b(StackedDiscoveryWidgetEntity.class, bVar3);
        in.swiggy.android.widget.inlineFilters.utils.b bVar4 = new in.swiggy.android.widget.inlineFilters.utils.b((dagger.b) this.T4.f27364a);
        bVar4.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        bVar4.f73570c = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.dodineoutwidgets.factories.a aVarV = n0.v(n0VarA, in.swiggy.android.tejas.instamart.inlineFilters.data.b.class, bVar4);
        aVarV.b = (dagger.b) this.w4.f27364a;
        in.swiggy.android.dodineoutwidgets.factories.a aVarY = m0.y(n0VarA, NudgeListingCardEntity.class, aVarV);
        aVarY.b = (dagger.b) this.M.f27364a;
        n0VarA.b(BalanceSummaryWidgetEntity.class, aVarY);
        return n0VarA.a();
    }

    public final in.swiggy.android.discovery.models.d t() {
        return in.swiggy.android.feature.collection.module.a.o((IFeatureFlags) this.b.f40463h.get());
    }

    public final in.swiggy.android.itemcollection.quicks.analytics.a u() {
        return new in.swiggy.android.itemcollection.quicks.analytics.a((String) this.q.get(), dagger.internal.b.a(this.b.N), (String) this.q.get());
    }

    public final in.swiggy.android.tejas.feature.relevance.c v() {
        w1 w1Var = this.b;
        return new in.swiggy.android.tejas.feature.relevance.c(in.swiggy.android.launchApi.aggregated.b.A((Retrofit) w1Var.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
    }

    public final Set w() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) this.R3.f27364a));
    }

    public final Set x() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) this.W3.f27364a));
    }

    public final Set y() {
        in.swiggy.android.dynamicwidget.common.theme.d dVarH = h();
        dagger.b bVar = (dagger.b) this.O3.f27364a;
        in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.E3.get();
        in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) this.f39456c.f40692h.get();
        in.swiggy.android.gridsectionfactory.view.a aVar2 = (in.swiggy.android.gridsectionfactory.view.a) this.d2.get();
        w1 w1Var = this.b;
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(dVarH, bVar, aVar, kVar, aVar2, dagger.internal.b.a(w1Var.E3), dagger.internal.b.a(w1Var.La), (SharedPreferences) w1Var.I.get()));
    }

    public final Set z() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) this.V3.f27364a));
    }
}
