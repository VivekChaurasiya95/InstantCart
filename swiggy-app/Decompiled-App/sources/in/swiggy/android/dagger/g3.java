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
public final class g3 implements dagger.android.b {
    public final dagger.internal.c A;
    public final dagger.internal.c A0;
    public final dagger.internal.c A1;
    public final f3 A2;
    public dagger.internal.c A3;
    public f3 A4;
    public final dagger.internal.c B;
    public final dagger.internal.e B2;
    public dagger.internal.c B3;
    public dagger.internal.c B4;
    public final dagger.internal.c C;
    public final dagger.internal.c C0;
    public final dagger.internal.c C1;
    public final dagger.internal.e C2;
    public dagger.internal.c C3;
    public dagger.internal.c C4;
    public final dagger.internal.c D;
    public final dagger.internal.c D2;
    public dagger.internal.c D3;
    public dagger.internal.c D4;
    public final dagger.internal.c E;
    public final dagger.internal.e E2;
    public f3 E3;
    public dagger.internal.e E4;
    public final dagger.internal.e F;
    public final dagger.internal.c F2;
    public f3 F3;
    public dagger.internal.e F4;
    public final dagger.internal.c G;
    public final dagger.internal.c G2;
    public dagger.internal.c G3;
    public f3 G4;
    public final dagger.internal.c H;
    public final dagger.internal.c H2;
    public dagger.internal.c H3;
    public dagger.internal.c H4;
    public final dagger.internal.c I;
    public final dagger.internal.e I2;
    public dagger.internal.c I3;
    public dagger.internal.c I4;
    public final dagger.internal.c J;
    public final dagger.internal.e J2;
    public dagger.internal.c J3;
    public dagger.internal.c J4;
    public final dagger.internal.c K;
    public final dagger.internal.c K2;
    public dagger.internal.c K3;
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
    public f3 N3;
    public dagger.internal.e N4;
    public final dagger.internal.c O;
    public final dagger.internal.c O2;
    public f3 O3;
    public dagger.internal.e O4;
    public final dagger.internal.c P;
    public final f3 P2;
    public dagger.internal.c P3;
    public f3 P4;
    public final dagger.internal.c Q;
    public final dagger.internal.c Q2;
    public dagger.internal.c Q3;
    public f3 Q4;
    public final dagger.internal.e R;
    public final dagger.internal.c R2;
    public dagger.internal.c R3;
    public dagger.internal.e R4;
    public final dagger.internal.e S;
    public final dagger.internal.c S2;
    public dagger.internal.c S3;
    public dagger.internal.e S4;
    public final dagger.internal.e T;
    public final f3 T1;
    public final dagger.internal.c T2;
    public dagger.internal.c T3;
    public f3 T4;
    public final dagger.internal.c U;
    public final dagger.internal.c U1;
    public final dagger.internal.c U2;
    public dagger.internal.c U3;
    public dagger.internal.e U4;
    public final dagger.internal.c V;
    public final dagger.internal.c V1;
    public final dagger.internal.c V2;
    public dagger.internal.c V3;
    public dagger.internal.e V4;
    public final dagger.internal.c W;
    public final dagger.internal.c W1;
    public final dagger.internal.c W2;
    public f3 W3;
    public dagger.internal.e W4;
    public final dagger.internal.c X;
    public final dagger.internal.a X1;
    public final dagger.internal.c X2;
    public dagger.internal.c X3;
    public dagger.internal.e X4;
    public final dagger.internal.c Y;
    public final f3 Y1;
    public final dagger.internal.c Y2;
    public dagger.internal.c Y3;
    public final dagger.internal.c Z;
    public final f3 Z1;
    public final dagger.internal.c Z2;
    public dagger.internal.c Z3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LandingCollectionFragment f39642a;
    public final f3 a2;
    public final dagger.internal.e a3;
    public dagger.internal.e a4;
    public final w1 b;
    public final dagger.internal.c b2;
    public final dagger.internal.e b3;
    public dagger.internal.e b4;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m3 f39643c;
    public final dagger.internal.c c0;
    public final dagger.internal.c c1;
    public final dagger.internal.c c2;
    public final dagger.internal.c c3;
    public dagger.internal.e c4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g3 f39644d = this;
    public final dagger.internal.c d2;
    public final dagger.internal.c d3;
    public dagger.internal.c d4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.c f39645e;
    public final dagger.internal.c e1;
    public final dagger.internal.c e2;
    public final f3 e3;
    public dagger.internal.c e4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.c f39646f;
    public final dagger.internal.c f2;
    public final dagger.internal.c f3;
    public dagger.internal.c f4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.c f39647g;
    public final dagger.internal.c g1;
    public final dagger.internal.c g2;
    public final dagger.internal.c g3;
    public dagger.internal.c g4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.c f39648h;
    public final dagger.internal.c h2;
    public final dagger.internal.c h3;
    public dagger.internal.c h4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.c f39649i;
    public final dagger.internal.c i2;
    public final dagger.internal.c i3;
    public dagger.internal.c i4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f3 f39650j;
    public final dagger.internal.c j2;
    public final f3 j3;
    public dagger.internal.c j4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.c f39651k;
    public final dagger.internal.c k2;
    public final f3 k3;
    public dagger.internal.c k4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f39652l;
    public final dagger.internal.e l2;
    public final dagger.internal.c l3;
    public dagger.internal.e l4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f39653m;
    public final f3 m2;
    public final dagger.internal.c m3;
    public dagger.internal.c m4;
    public final dagger.internal.e n;
    public final dagger.internal.c n2;
    public final f3 n3;
    public dagger.internal.e n4;
    public final dagger.internal.c o;
    public final f3 o2;
    public final dagger.internal.c o3;
    public dagger.internal.c o4;
    public final f3 p;
    public final dagger.internal.e p0;
    public final dagger.internal.c p1;
    public final dagger.internal.e p2;
    public final dagger.internal.c p3;
    public dagger.internal.c p4;
    public final f3 q;
    public final dagger.internal.e q2;
    public final dagger.internal.e q3;
    public dagger.internal.c q4;
    public final f3 r;
    public final dagger.internal.c r2;
    public final dagger.internal.e r3;
    public dagger.internal.c r4;
    public final f3 s;
    public final dagger.internal.c s2;
    public final f3 s3;
    public dagger.internal.c s4;
    public final f3 t;
    public final dagger.internal.c t2;
    public final f3 t3;
    public dagger.internal.c t4;
    public final f3 u;
    public final dagger.internal.c u2;
    public final dagger.internal.c u3;
    public dagger.internal.e u4;
    public final f3 v;
    public final f3 v2;
    public final dagger.internal.c v3;
    public dagger.internal.e v4;
    public final dagger.internal.e w;
    public final dagger.internal.c w2;
    public final dagger.internal.c w3;
    public dagger.internal.e w4;
    public final dagger.internal.c x;
    public final dagger.internal.e x1;
    public final dagger.internal.c x2;
    public final f3 x3;
    public dagger.internal.e x4;
    public final dagger.internal.e y;
    public final dagger.internal.c y1;
    public final dagger.internal.c y2;
    public final f3 y3;
    public dagger.internal.a y4;
    public final dagger.internal.c z;
    public final dagger.internal.c z2;
    public final f3 z3;
    public f3 z4;

    public g3(w1 w1Var, m3 m3Var, LandingCollectionFragment landingCollectionFragment) {
        this.b = w1Var;
        this.f39643c = m3Var;
        this.f39642a = landingCollectionFragment;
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
        this.f39645e = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(eVar, v1Var, eVar2, v1Var2, eVar3, eVar4, eVar5, v1Var3, v1Var3, aVar, eVar6, eVar6, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, w1Var.L, w1Var.x5, w1Var.g1, w1Var.H5, w1Var.J7, w1Var.y1, w1Var.Y1, 2));
        v1 v1Var4 = w1Var.r;
        this.f39646f = l0.B(w1Var.t, w1Var.f40463h, v1Var4, w1Var.f40467l);
        this.f39647g = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.v8, 19));
        this.f39648h = dagger.internal.c.a(new in.swiggy.android.feature.featureFlags.v2.usecase.c(w1Var.f40465j, w1Var.t));
        this.f39649i = dagger.internal.c.a(new in.swiggy.android.accounts.servicelines.t(w1Var.N, m3Var.o2, dagger.internal.c.a(dagger.internal.d.a()), w1Var.t, w1Var.o, w1Var.L8, w1Var.f40465j, 2));
        int i2 = 1;
        this.f39650j = new f3(w1Var, m3Var, this, 1, i2);
        this.f39651k = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.t(dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.P7, w1Var.L9, this.f39650j, w1Var.v, m0.u(w1Var, m3Var, this, 2), w1Var.p0, w1Var.r, new f3(w1Var, m3Var, this, 3, i2), w1Var.f40465j, w1Var.f40463h, 3)), 4));
        this.f39652l = m0.u(w1Var, m3Var, this, 7);
        this.f39653m = m0.u(w1Var, m3Var, this, 6);
        this.n = m0.u(w1Var, m3Var, this, 8);
        this.o = m0.d(w1Var.N, w1Var.t, m0.u(w1Var, m3Var, this, 9), w1Var.r);
        int i3 = 1;
        this.p = new f3(w1Var, m3Var, this, 10, i3);
        this.q = new f3(w1Var, m3Var, this, 11, i3);
        this.r = new f3(w1Var, m3Var, this, 12, i3);
        this.s = new f3(w1Var, m3Var, this, 13, i3);
        this.t = new f3(w1Var, m3Var, this, 14, i3);
        this.u = new f3(w1Var, m3Var, this, 15, i3);
        this.v = new f3(w1Var, m3Var, this, 16, i3);
        dagger.internal.e eVarU = m0.u(w1Var, m3Var, this, 17);
        this.w = eVarU;
        this.x = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.q, this.r, w1Var.L7, m3Var.o2, this.s, w1Var.U7, w1Var.f40465j, this.t, this.u, this.v, eVarU, w1Var.W7, w1Var.o9, w1Var.p9, w1Var.f40463h, 1));
        dagger.internal.e eVarU2 = m0.u(w1Var, m3Var, this, 18);
        this.y = eVarU2;
        int i4 = 3;
        this.z = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.p, this.x, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, m3Var.o2, w1Var.l3, eVarU2, i4));
        this.A = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.p, this.x, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, m3Var.o2, w1Var.l3, this.y, i4));
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.p, this.x, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, m3Var.o2, w1Var.l3, this.y, i4));
        this.B = cVarA;
        this.C = in.swiggy.android.compose.screen.host.o6.j(l0.r(w1Var.l3, w1Var.N, this.z, this.A, cVarA));
        this.D = dagger.internal.c.a(dagger.internal.d.a());
        this.E = k0.e(w1Var.N, w1Var.r, w1Var.f40463h);
        dagger.internal.e eVarU3 = m0.u(w1Var, m3Var, this, 19);
        this.F = eVarU3;
        this.G = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.r, w1Var.K7, w1Var.L7, m3Var.o2, w1Var.N, w1Var.t, eVarU3, w1Var.l3, 3));
        v1 v1Var5 = w1Var.K7;
        v1 v1Var6 = w1Var.L7;
        this.H = m0.f(w1Var.N, m3Var.o2, v1Var5, v1Var6);
        this.I = k0.c(w1Var.N, w1Var.t);
        this.J = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.K = l0.q(w1Var.r, w1Var.N);
        this.L = in.swiggy.android.compose.screen.host.o6.z(w1Var.N, w1Var.r, w1Var.t);
        this.M = k0.l(w1Var.r, w1Var.N);
        this.N = k0.m(w1Var.r, w1Var.N, w1Var.t);
        this.O = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.P = m0.g(w1Var.N, w1Var.r, w1Var.u5);
        this.Q = l0.z(w1Var.N, w1Var.r);
        this.R = m0.u(w1Var, m3Var, this, 20);
        this.S = m0.u(w1Var, m3Var, this, 21);
        this.T = m0.u(w1Var, m3Var, this, 22);
        dagger.internal.c cVarV = k0.v(w1Var.N, w1Var.r);
        this.U = cVarV;
        dagger.internal.c cVar = this.J;
        dagger.internal.c cVar2 = this.K;
        dagger.internal.c cVar3 = this.L;
        dagger.internal.c cVar4 = this.M;
        dagger.internal.c cVar5 = this.N;
        dagger.internal.c cVar6 = this.O;
        dagger.internal.c cVar7 = this.P;
        dagger.internal.c cVar8 = this.Q;
        v1 v1Var7 = w1Var.r;
        dagger.internal.e eVar7 = w1Var.f40459d;
        dagger.internal.a aVar2 = w1Var.N;
        v1 v1Var8 = w1Var.K7;
        v1 v1Var9 = w1Var.L7;
        dagger.internal.e eVar8 = w1Var.g3;
        dagger.internal.e eVar9 = w1Var.s3;
        dagger.internal.e eVar10 = w1Var.f40463h;
        this.V = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, v1Var7, eVar7, aVar2, v1Var8, v1Var9, eVar8, eVar9, eVar10, this.R, this.S, this.T, cVarV, w1Var.G7, eVar10, w1Var.f40467l));
        dagger.internal.c cVar9 = this.J;
        dagger.internal.c cVar10 = this.K;
        dagger.internal.c cVar11 = this.L;
        dagger.internal.c cVar12 = this.M;
        dagger.internal.c cVar13 = this.N;
        dagger.internal.c cVar14 = this.O;
        dagger.internal.c cVar15 = this.P;
        dagger.internal.c cVar16 = this.Q;
        v1 v1Var10 = w1Var.r;
        dagger.internal.e eVar11 = w1Var.f40459d;
        dagger.internal.a aVar3 = w1Var.N;
        v1 v1Var11 = w1Var.K7;
        v1 v1Var12 = w1Var.L7;
        dagger.internal.e eVar12 = w1Var.g3;
        dagger.internal.e eVar13 = w1Var.s3;
        dagger.internal.e eVar14 = w1Var.f40463h;
        this.W = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar9, cVar10, cVar11, cVar12, cVar13, cVar14, cVar15, cVar16, v1Var10, eVar11, aVar3, v1Var11, v1Var12, eVar12, eVar13, eVar14, this.S, this.T, this.U, w1Var.G7, eVar14, w1Var.f40467l, aVar3, 0));
        dagger.internal.c cVar17 = this.J;
        dagger.internal.c cVar18 = this.K;
        dagger.internal.c cVar19 = this.L;
        dagger.internal.c cVar20 = this.M;
        dagger.internal.c cVar21 = this.N;
        dagger.internal.c cVar22 = this.O;
        dagger.internal.c cVar23 = this.P;
        dagger.internal.c cVar24 = this.Q;
        v1 v1Var13 = w1Var.r;
        dagger.internal.e eVar15 = w1Var.f40459d;
        dagger.internal.a aVar4 = w1Var.N;
        v1 v1Var14 = w1Var.K7;
        v1 v1Var15 = w1Var.L7;
        dagger.internal.e eVar16 = w1Var.g3;
        dagger.internal.e eVar17 = w1Var.s3;
        dagger.internal.e eVar18 = w1Var.f40463h;
        this.X = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar17, cVar18, cVar19, cVar20, cVar21, cVar22, cVar23, cVar24, v1Var13, eVar15, aVar4, v1Var14, v1Var15, eVar16, eVar17, eVar18, this.S, this.T, this.U, w1Var.G7, eVar18, w1Var.f40467l, aVar4, 1));
        v1 v1Var16 = w1Var.r;
        this.Y = l0.n(w1Var.t, this.y, v1Var16, w1Var.l3);
        this.Z = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, w1Var.r, w1Var.f40459d, w1Var.N, w1Var.K7, w1Var.L7, w1Var.g3, w1Var.s3, w1Var.f40463h, this.R, this.S, 1));
        this.c0 = l0.l(w1Var.t, this.y, w1Var.r);
        dagger.internal.e eVarU4 = m0.u(w1Var, m3Var, this, 23);
        this.p0 = eVarU4;
        this.A0 = m0.c(w1Var.N, m3Var.o2, eVarU4);
        this.C0 = k0.u(w1Var.N, m3Var.o2);
        v1 v1Var17 = w1Var.u5;
        this.c1 = l0.e(w1Var.N, m3Var.o2, v1Var17, w1Var.r);
        v1 v1Var18 = w1Var.u5;
        this.e1 = l0.e(w1Var.N, m3Var.o2, v1Var18, w1Var.r);
        this.g1 = in.swiggy.android.compose.screen.host.o6.h(w1Var.N, w1Var.r, m3Var.o2);
        this.p1 = l0.f(w1Var.N, w1Var.r);
        dagger.internal.e eVarU5 = m0.u(w1Var, m3Var, this, 24);
        this.x1 = eVarU5;
        this.y1 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.r, this.p0, m3Var.o2, eVarU5, 4));
        this.A1 = k0.d(w1Var.N, w1Var.t, w1Var.u5, w1Var.r);
        this.C1 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.f40460e, w1Var.r, w1Var.U7, m3Var.o2, 12));
        f3 f3Var = new f3(w1Var, m3Var, this, 25, 1);
        this.T1 = f3Var;
        this.U1 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, f3Var, this.y, 5));
        this.V1 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.T1, this.y, m3Var.o2, w1Var.Q, 2));
        this.W1 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.T1, this.y, 5));
        dagger.internal.a aVar5 = new dagger.internal.a();
        this.X1 = aVar5;
        int i5 = 1;
        this.Y1 = new f3(w1Var, m3Var, this, 27, i5);
        this.Z1 = new f3(w1Var, m3Var, this, 28, i5);
        f3 f3Var2 = new f3(w1Var, m3Var, this, 26, i5);
        this.a2 = f3Var2;
        this.b2 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.T1, this.y, w1Var.K7, aVar5, w1Var.H7, f3Var2));
        this.c2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, w1Var.t, w1Var.u5, w1Var.N, m3Var.o2, w1Var.f40463h, 18));
        v1 v1Var19 = w1Var.r;
        this.d2 = m0.e(w1Var.N, w1Var.t, m3Var.o2, v1Var19, w1Var.u5);
        v1 v1Var20 = w1Var.r;
        this.e2 = l0.d(w1Var.N, w1Var.t, m3Var.o2, v1Var20, w1Var.u5);
        this.f2 = k0.k(dagger.internal.f.a(new f3(w1Var, m3Var, this, 29, 1)), w1Var.o, w1Var.r, w1Var.N, m3Var.o2);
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
        int i6 = 1;
        this.g2 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar19, v1Var21, eVar20, v1Var22, eVar21, eVar22, eVar23, v1Var23, v1Var23, aVar6, eVar24, eVar24, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, m3Var.o2, m3Var.m3, w1Var.Y, i6));
        this.h2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.K7, w1Var.L7, w1Var.N, w1Var.r, w1Var.U7, 11));
        this.i2 = l0.m(m3Var.o2, w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d);
        this.j2 = k0.t(w1Var.N);
        this.k2 = k0.z(w1Var.r, w1Var.t);
        this.l2 = m0.u(w1Var, m3Var, this, 31);
        this.m2 = new f3(w1Var, m3Var, this, 30, 1);
        this.n2 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(this.f39652l, (dagger.internal.e) w1Var.r, w1Var.t, (dagger.internal.e) w1Var.N, m3Var.o2, (dagger.internal.e) this.k2, (dagger.internal.e) this.m2, dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.f40467l, w1Var.N, w1Var.f40466k, w1Var.r, w1Var.f40463h, w1Var.Y, w1Var.f40459d, w1Var.K7, w1Var.L7, w1Var.o, w1Var.f40465j, w1Var.s3, 1)), w1Var.f40466k, (dagger.internal.e) w1Var.Z, w1Var.f40463h, this.y));
        this.o2 = new f3(w1Var, m3Var, this, 32, 1);
        this.p2 = m0.u(w1Var, m3Var, this, 33);
        dagger.internal.e eVarU6 = m0.u(w1Var, m3Var, this, 34);
        this.q2 = eVarU6;
        this.r2 = l0.o(m3Var.o2, w1Var.r, w1Var.N, this.p2, eVarU6);
        dagger.internal.e eVarU7 = m0.u(w1Var, m3Var, this, 35);
        v1 v1Var24 = w1Var.r;
        f3 f3Var3 = this.o2;
        dagger.internal.e eVar25 = w1Var.t;
        dagger.internal.e eVar26 = w1Var.r9;
        dagger.internal.e eVar27 = this.x1;
        this.s2 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(v1Var24, f3Var3, eVar25, eVar26, eVar27, w1Var.o, m3Var.o2, eVar27, this.r2, m3Var.w2, eVarU7, w1Var.N, w1Var.j9, this.y, 1));
        this.t2 = l0.c(w1Var.N, w1Var.Y, w1Var.H7);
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
        this.u2 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar28, v1Var25, eVar29, v1Var26, eVar30, eVar31, eVar32, v1Var27, v1Var27, aVar7, eVar33, eVar33, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, m3Var.o2, m3Var.m3, w1Var.Y, i6));
        this.v2 = new f3(w1Var, m3Var, this, 36, 1);
        dagger.internal.c cVarT = l0.t(w1Var.L7, w1Var.K7, m3Var.w2);
        dagger.internal.a aVar8 = w1Var.N;
        this.w2 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(aVar8, m3Var.o2, this.x, this.v2, cVarT, this.X1, w1Var.s9, w1Var.f40466k, w1Var.f40465j, w1Var.l3, this.x1, w1Var.u5, aVar8, w1Var.t9, w1Var.f40459d));
        this.x2 = l0.b(w1Var.N, m3Var.o2);
        this.y2 = m0.b(w1Var.N, m3Var.o2);
        this.z2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, this.F, m3Var.o2, w1Var.f40459d, w1Var.t, w1Var.r, 6));
        int i7 = 1;
        this.A2 = new f3(w1Var, m3Var, this, 37, i7);
        this.B2 = dagger.internal.b.b(new f3(w1Var, m3Var, this, 5, i7));
        this.C2 = m0.u(w1Var, m3Var, this, 39);
        this.D2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.p0, this.A2, m3Var.S3, this.R, w1Var.L9, 12));
        dagger.internal.e eVarU8 = m0.u(w1Var, m3Var, this, 40);
        this.E2 = eVarU8;
        int i8 = 2;
        this.F2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.p0, this.A2, m3Var.S3, this.R, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.y, eVarU8, i8));
        this.G2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.p0, this.A2, m3Var.S3, this.R, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.y, this.E2, i8));
        this.H2 = dagger.internal.c.a(dagger.internal.d.a());
        this.I2 = m0.u(w1Var, m3Var, this, 41);
        this.J2 = m0.u(w1Var, m3Var, this, 42);
        this.K2 = k0.h(in.swiggy.android.compose.screen.host.o6.k(this.h2, w1Var.N, w1Var.f40459d, m3Var.o2), w1Var.r);
        this.L2 = k0.f(this.V1);
        this.M2 = l0.j(w1Var.t);
        this.N2 = l0.p(w1Var.G5);
        this.O2 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.p0, w1Var.U7, w1Var.Ra, w1Var.f40463h, w1Var.r, w1Var.W7, w1Var.Sa, w1Var.K7, w1Var.L7, this.R, 2));
        f3 f3Var4 = new f3(w1Var, m3Var, this, 43, 1);
        this.P2 = f3Var4;
        dagger.internal.c cVarA2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, f3Var4, this.p0, w1Var.f40465j, w1Var.Sa, w1Var.f40463h, 15));
        this.Q2 = cVarA2;
        this.R2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.N, w1Var.r, w1Var.f40465j, w1Var.f40459d, w1Var.f40466k, this.O2, cVarA2, new f3(w1Var, m3Var, this, 44, 1), w1Var.Ra, w1Var.f40463h));
        this.S2 = k0.o(w1Var.l3, this.w, w1Var.s9, w1Var.n9);
        dagger.internal.c cVarI = k0.i(w1Var.m7);
        this.T2 = cVarI;
        this.U2 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.p, this.O2, this.Q2, this.S2, this.x, w1Var.K7, m3Var.n2, w1Var.L7, cVarI, w1Var.s3));
        this.V2 = dagger.internal.c.a(dagger.internal.d.a());
        this.W2 = l0.h(k0.y(w1Var.s9, w1Var.n9, w1Var.l3), this.w);
        this.X2 = k0.g(k0.j(w1Var.s9, w1Var.n9, w1Var.l3), this.w);
        this.Y2 = l0.A(this.R);
        this.Z2 = k0.C(this.s2);
        this.a3 = m0.u(w1Var, m3Var, this, 45);
        dagger.internal.e eVarU9 = m0.u(w1Var, m3Var, this, 46);
        this.b3 = eVarU9;
        this.c3 = k0.w(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.t, w1Var.r, w1Var.f40459d, w1Var.Y, w1Var.f40467l, this.a3, eVarU9, 8)));
        this.d3 = k0.b(w1Var.N, l0.k(w1Var.f40463h, l0.u(w1Var.K7, w1Var.L7, w1Var.r, w1Var.N)), this.R);
        this.e3 = new f3(w1Var, m3Var, this, 47, 1);
        this.f3 = l0.i(in.swiggy.android.compose.screen.host.o6.A(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.r, w1Var.t, this.e3, w1Var.Fa, w1Var.Va, m0.h(w1Var.K7, w1Var.y9, w1Var.L7, w1Var.r, w1Var.f40459d), m3Var.V3))), w1Var.K7, w1Var.L7, w1Var.N);
        this.g3 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, m3Var.o2, w1Var.o, w1Var.l3, 1));
        this.h3 = l0.g(this.g3, dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, m3Var.o2, w1Var.o, w1Var.l3, 0)));
        dagger.internal.c cVarX = k0.x(w1Var.t);
        this.i3 = cVarX;
        int i9 = 1;
        f3 f3Var5 = new f3(w1Var, m3Var, this, 49, i9);
        f3 f3Var6 = new f3(w1Var, m3Var, this, 50, i9);
        f3 f3Var7 = new f3(w1Var, m3Var, this, 51, i9);
        this.j3 = f3Var7;
        f3 f3Var8 = new f3(w1Var, m3Var, this, 52, i9);
        this.k3 = f3Var8;
        this.l3 = dagger.internal.c.a(new in.swiggy.android.widget.griddishfirst.f(w1Var.L9, w1Var.r, w1Var.f40463h, w1Var.L7, w1Var.K7, m3Var.w2, w1Var.o, m3Var.o2, this.x1, w1Var.f40466k, w1Var.f40459d, w1Var.u5, w1Var.f40467l, w1Var.s, this.p2, w1Var.s3, cVarX, f3Var5, f3Var6, f3Var7, f3Var8, this.r, this.v, this.s, w1Var.f40465j, this.u, w1Var.o9, w1Var.p9, w1Var.H5, m3Var.y2, this.q2, this.R, this.y, new f3(w1Var, m3Var, this, 53, i9)));
        this.m3 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.l3, this.v2, this.i3, m3Var.y2, 1));
        int i10 = 1;
        this.n3 = new f3(w1Var, m3Var, this, 55, i10);
        this.o3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.t, w1Var.r, w1Var.N, m3Var.o2, w1Var.f40466k, w1Var.f40459d, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.i3, new f3(w1Var, m3Var, this, 54, i10), 5));
        this.p3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.f40466k, w1Var.f40459d, w1Var.t, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.i3, new f3(w1Var, m3Var, this, 56, 1), 6));
        this.q3 = m0.u(w1Var, m3Var, this, 59);
        this.r3 = m0.u(w1Var, m3Var, this, 60);
        int i11 = 1;
        this.s3 = new f3(w1Var, m3Var, this, 58, i11);
        f3 f3Var9 = new f3(w1Var, m3Var, this, 57, i11);
        f3 f3Var10 = new f3(w1Var, m3Var, this, 61, i11);
        this.t3 = f3Var10;
        this.u3 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(w1Var.t, w1Var.r, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.G7, w1Var.Z, w1Var.K7, w1Var.L7, m3Var.o2, this.x1, w1Var.f40463h, this.i3, w1Var.s3, w1Var.f40465j, this.n3, f3Var9, f3Var10, 6));
        this.v3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(this.T1, w1Var.o, m3Var.o2, w1Var.r9, this.x1, this.n3, this.i3, w1Var.f40463h, this.t3, m3Var.S3, 4));
        this.w3 = dagger.internal.c.a(new in.swiggy.android.accounts.viewmodel.n(w1Var.t, w1Var.y9, w1Var.f40463h, this.T1, w1Var.o, m3Var.o2, this.x1, w1Var.K7, w1Var.L7, w1Var.x9, w1Var.r, w1Var.N, w1Var.Q, w1Var.f40459d, m3Var.n2, this.i3, this.w, w1Var.ab, this.y, new f3(w1Var, m3Var, this, 62, 1), 3));
        int i12 = 1;
        this.x3 = new f3(w1Var, m3Var, this, 64, i12);
        this.y3 = new f3(w1Var, m3Var, this, 63, i12);
        this.z3 = new f3(w1Var, m3Var, this, 48, i12);
        k();
        w1 w1Var2 = this.b;
        m3 m3Var2 = this.f39643c;
        g3 g3Var = this.f39644d;
        this.W3 = new f3(w1Var2, m3Var2, g3Var, 70, 1);
        this.X3 = dagger.internal.c.a(dagger.internal.d.a());
        this.Y3 = com.swiggy.assure.v1.x0.i(w1Var2.r, w1Var2.N, this.R);
        this.Z3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var2.K7, w1Var2.E3, w1Var2.N, m3Var2.o2, w1Var2.I, this.R, 9));
        this.a4 = dagger.internal.b.b(new f3(w1Var2, m3Var2, g3Var, 38, 1));
        this.b4 = m0.u(w1Var2, m3Var2, g3Var, 72);
        this.c4 = m0.u(w1Var2, m3Var2, g3Var, 73);
        this.d4 = dagger.internal.c.a(dagger.internal.d.a());
        this.e4 = dagger.internal.c.a(dagger.internal.d.a());
        this.f4 = dagger.internal.c.a(dagger.internal.d.a());
        this.g4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var2.u5, w1Var2.N, w1Var2.r, m3Var2.o2, w1Var2.f40463h, this.y, 17));
        dagger.internal.c cVarA3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var2.t, w1Var2.f40463h, w1Var2.r, w1Var2.H5, w1Var2.N, w1Var2.f40466k, w1Var2.f40459d, w1Var2.s, w1Var2.f40467l, w1Var2.o, 0));
        dagger.internal.e eVar34 = w1Var2.t;
        dagger.internal.a aVar9 = w1Var2.N;
        dagger.internal.e eVar35 = m3Var2.y2;
        dagger.internal.e eVar36 = m3Var2.o2;
        v1 v1Var28 = w1Var2.r;
        this.h4 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(eVar34, aVar9, cVarA3, eVar35, eVar36, v1Var28, m3Var2.w2, w1Var2.f40466k, w1Var2.f40459d, w1Var2.f40463h, w1Var2.H5, v1Var28, w1Var2.L7, w1Var2.K7, w1Var2.s, w1Var2.f40467l, this.y, this.q2, 0));
        this.i4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var2.r, w1Var2.t, this.p2, w1Var2.f40459d, w1Var2.N, w1Var2.f40467l, w1Var2.s, w1Var2.f40463h, w1Var2.o, 0));
        this.j4 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(w1Var2.r, w1Var2.t, w1Var2.p0, w1Var2.N, m3Var2.W3, 8));
        int i13 = 1;
        this.k4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(m3Var2.o2, m3Var2.W3, new f3(w1Var2, m3Var2, g3Var, 74, i13), this.j3, w1Var2.I5, w1Var2.f40463h, w1Var2.K7, w1Var2.L7, w1Var2.f40467l, w1Var2.s, new f3(w1Var2, m3Var2, g3Var, 75, i13), w1Var2.s3, this.y, this.R, this.q2, 0));
        this.l4 = m0.u(w1Var2, m3Var2, g3Var, 76);
        this.m4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var2.r, w1Var2.t, w1Var2.f40459d, w1Var2.H5, w1Var2.N, w1Var2.u5, w1Var2.o, w1Var2.f40466k, this.p2, this.T1, this.l4, this.y, m0.u(w1Var2, m3Var2, g3Var, 77), 0));
        this.n4 = dagger.internal.b.b(new f3(w1Var2, m3Var2, g3Var, 71, 1));
        this.o4 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var2.K7, w1Var2.L7, m3Var2.o2, w1Var2.N, 4));
        i();
        j();
    }

    public static void b(g3 g3Var, in.swiggy.android.feature.listing.factories.c cVar) {
        cVar.W = (in.swiggy.android.apputils.d0) g3Var.b.l3.get();
    }

    public static void c(g3 g3Var, in.swiggy.android.feature.landing.viewmodel.u uVar) {
        w1 w1Var = g3Var.b;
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
        uVar.x = (dagger.b) g3Var.f39645e.f27364a;
        m3 m3Var = g3Var.f39643c;
        uVar.y = (in.swiggy.android.ratingkit.a) m3Var.r2.get();
        uVar.z = (in.swiggy.android.lottieloader.k) w1Var.M2.get();
        uVar.A = (dagger.b) g3Var.f39646f.f27364a;
        uVar.B = (dagger.b) g3Var.f39647g.f27364a;
        uVar.C = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        uVar.D = (dagger.b) w1Var.F7.f27364a;
        uVar.E = (dagger.b) g3Var.f39648h.f27364a;
        uVar.F = (IFeatureFlags) w1Var.f40463h.get();
        uVar.m2 = new in.swiggy.android.tejas.feature.landing.a(new in.swiggy.android.tejas.feature.landing.d(in.swiggy.android.config.e.l((Retrofit) w1Var.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get()), (in.swiggy.android.tejas.commons.transformers.c) m3Var.g2.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) m3Var.h2.get(), (in.swiggy.android.tejas.commons.transformers.c) m3Var.k2.get());
        uVar.n2 = (in.swiggy.android.feature.landing.croutonbanner.b) w1Var.C9.get();
        uVar.r2 = (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get();
        uVar.s2 = (dagger.b) m3Var.z2.f27364a;
        uVar.t2 = (dagger.b) g3Var.f39649i.f27364a;
        uVar.u2 = (dagger.b) g3Var.f39651k.f27364a;
        uVar.v2 = (in.swiggy.android.landingkit.b) w1Var.eb.get();
        uVar.w2 = (IMroCartService) w1Var.p0.get();
        uVar.x2 = dagger.internal.b.a(g3Var.X1);
        uVar.y2 = dagger.internal.b.a(g3Var.y4);
        uVar.z2 = (io.reactivex.processors.b) g3Var.w.get();
        uVar.B2 = (in.swiggy.android.discovery.timetracker.a) w1Var.oa.get();
        uVar.C2 = (dagger.b) m3Var.C2.f27364a;
        uVar.D2 = (in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c) g3Var.N4.get();
        uVar.E2 = (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get();
        uVar.F2 = (io.reactivex.processors.c) w1Var.X8.get();
        uVar.H2 = dagger.internal.b.a(g3Var.P4);
        uVar.I2 = (in.swiggy.android.dish.impl.a) g3Var.p2.get();
        uVar.J2 = dagger.internal.b.a(g3Var.a2);
        uVar.K2 = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
        uVar.l4 = dagger.internal.b.a(g3Var.F4);
        uVar.o4 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
        uVar.p4 = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        uVar.q4 = (in.swiggy.android.splashcommon.b) m3Var.C1.get();
        uVar.r4 = new in.swiggy.android.apputils.usecase.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
        uVar.s4 = (in.swiggy.android.fragments.p004dynamicwidget.k) w1Var.c8.get();
        uVar.u4 = (in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a) g3Var.Q4.get();
        dagger.internal.b.a(w1Var.jb);
        uVar.v4 = dagger.internal.b.a(w1Var.kb);
        uVar.w4 = (c) m3Var.v2.get();
        uVar.y4 = dagger.internal.b.a(w1Var.ib);
        uVar.z4 = dagger.internal.b.a(w1Var.hb);
        uVar.A4 = dagger.internal.b.a(w1Var.gb);
        uVar.B4 = (in.swiggy.android.swiggylocation.base.a) w1Var.f40468m.get();
        uVar.L4 = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        uVar.G2 = (in.swiggy.android.commonapp_kit.feature.header.location.a) g3Var.S4.get();
    }

    public static void d(g3 g3Var, in.swiggy.android.widget.item.meals.d dVar) {
        dVar.f74521e = g3Var.h();
        dVar.f74522f = (in.swiggy.android.dish.impl.a) g3Var.p2.get();
        w1 w1Var = g3Var.b;
        dVar.f74523g = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        dVar.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        dVar.f74525i = (IFeatureFlags) w1Var.f40463h.get();
        dVar.f74526j = (SharedPreferences) w1Var.f40459d.get();
        dVar.f74527k = (in.swiggy.android.apputils.c0) w1Var.s3.get();
        dVar.f74520d = (in.swiggy.android.dishkit.interfaces.a) g3Var.q2.get();
        dVar.f74528l = (in.swiggy.android.listingkit.handlers.c) g3Var.R.get();
    }

    public static void e(g3 g3Var, in.swiggy.android.feature.listing.factories.f fVar) {
        fVar.f0 = (in.swiggy.android.mxn.grid.nativemxn.j) g3Var.A2.get();
        fVar.d0 = (in.swiggy.android.listingkit.handlers.a) g3Var.y.get();
        fVar.e0 = (in.swiggy.android.listingkit.handlers.c) g3Var.R.get();
    }

    public final Set A() {
        in.swiggy.android.viewmodelfactoryutils.e eVar = (in.swiggy.android.viewmodelfactoryutils.e) this.B2.get();
        in.swiggy.android.viewmodelfactoryutils.e eVar2 = (in.swiggy.android.viewmodelfactoryutils.e) this.a4.get();
        in.swiggy.android.viewmodelfactoryutils.e eVar3 = (in.swiggy.android.viewmodelfactoryutils.e) this.n4.get();
        in.swiggy.android.widget.grid.rxcards.factory.b bVar = new in.swiggy.android.widget.grid.rxcards.factory.b((in.swiggy.android.listingkit.interfaces.e) this.q3.get(), (in.swiggy.android.listingkit.interfaces.e) this.r3.get(), (in.swiggy.android.listingkit.handlers.c) this.R.get(), (String) this.f39652l.get(), (io.reactivex.internal.disposables.a) this.x1.get(), ((Boolean) this.f39643c.S3.get()).booleanValue(), (IFeatureFlags) this.b.f40463h.get());
        m(bVar);
        return ImmutableSet.s(eVar, eVar2, eVar3, bVar);
    }

    public final Set B() {
        return ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]);
    }

    public final in.swiggy.android.dodineoutwidgets.factories.b f() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dodineoutwidgets.factories.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f39643c.o2.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), new in.swiggy.android.web.intentChooser.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())), (String) this.f39652l.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get());
    }

    public final in.swiggy.android.dodineoutwidgets.factories.p g() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dodineoutwidgets.factories.p((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f39643c.o2.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), new in.swiggy.android.web.intentChooser.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())));
    }

    public final in.swiggy.android.dynamicwidget.common.theme.d h() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
    }

    public final void i() {
        m3 m3Var = this.f39643c;
        dagger.internal.e eVar = m3Var.o2;
        w1 w1Var = this.b;
        this.p4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(eVar, w1Var.N, w1Var.r, 29));
        this.q4 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.K7, w1Var.L7, m3Var.o2, w1Var.N, 3));
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.l3, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, m3Var.o2, w1Var.U7, 2));
        this.r4 = cVarA;
        this.s4 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(cVarA, w1Var.Q, w1Var.L7, w1Var.K7, m3Var.o2, w1Var.N, w1Var.t, w1Var.u5, w1Var.r, w1Var.s, w1Var.f40465j, 3));
        this.t4 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.K7, w1Var.L7, w1Var.t, w1Var.r, w1Var.f40459d, this.X1, this.A2, 7));
        int i2 = 1;
        g3 g3Var = this.f39644d;
        dagger.internal.a.a(this.X1, new f3(w1Var, m3Var, g3Var, 4, i2));
        this.u4 = m0.u(w1Var, m3Var, g3Var, 79);
        this.v4 = m0.u(w1Var, m3Var, g3Var, 80);
        this.w4 = m0.u(w1Var, m3Var, g3Var, 81);
        this.x4 = m0.u(w1Var, m3Var, g3Var, 82);
        this.y4 = new dagger.internal.a();
        this.z4 = new f3(w1Var, m3Var, g3Var, 84, i2);
        this.A4 = new f3(w1Var, m3Var, g3Var, 85, i2);
        this.B4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.z4, m3Var.o2, w1Var.f40463h, w1Var.Ja, this.A4, m3Var.n2, dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.L7, w1Var.o, w1Var.K7, k0.p(w1Var.r, w1Var.f40467l))), this.y3, this.R, 5));
        int i3 = 1;
        f3 f3Var = new f3(w1Var, m3Var, g3Var, 83, i3);
        f3 f3Var2 = new f3(w1Var, m3Var, g3Var, 86, i3);
        f3 f3Var3 = new f3(w1Var, m3Var, g3Var, 87, i3);
        f3 f3Var4 = new f3(w1Var, m3Var, g3Var, 88, i3);
        f3 f3Var5 = new f3(w1Var, m3Var, g3Var, 89, i3);
        this.C4 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.p, w1Var.N, w1Var.t, this.Y1, this.y4, m3Var.o2, this.A2, this.x, this.y3, f3Var, this.z4, w1Var.E3, w1Var.I, f3Var2, w1Var.Y, w1Var.v, f3Var3, f3Var4, f3Var5, this.E3, w1Var.f40463h, 2));
        this.D4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.U7, w1Var.Ka, w1Var.La, this.P2, m3Var.o2, 0));
        this.E4 = m0.u(w1Var, m3Var, g3Var, 91);
        this.F4 = m0.u(w1Var, m3Var, g3Var, 90);
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        LandingCollectionFragment landingCollectionFragment = (LandingCollectionFragment) obj;
        m3 m3Var = this.f39643c;
        landingCollectionFragment.O = (dagger.android.c) m3Var.C0.get();
        landingCollectionFragment.Q = this.T4;
        w1 w1Var = this.b;
        landingCollectionFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        landingCollectionFragment.Y = dagger.internal.b.a(w1Var.E2);
        landingCollectionFragment.c0 = (in.swiggy.android.feature.landing.service.g) this.V4.get();
        landingCollectionFragment.p0 = (in.swiggy.android.fragmentservices.impl.e) this.W4.get();
        landingCollectionFragment.A0 = (in.swiggy.android.discovery.services.a) this.X4.get();
        landingCollectionFragment.C0 = (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get();
        landingCollectionFragment.c1 = (in.swiggy.android.cartkit.interfaces.a) m3Var.y2.get();
        landingCollectionFragment.g1 = (in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get();
        landingCollectionFragment.p1 = (in.swiggy.android.discovery.contextualtrigger.triggers.l) w1Var.X9.get();
        landingCollectionFragment.x1 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
        landingCollectionFragment.y1 = (in.swiggy.android.feature.loyalty.a) w1Var.G.get();
        landingCollectionFragment.A1 = new in.swiggy.android.partialcart.o((in.swiggy.android.repositories.cart.interfaces.f) w1Var.X1.get(), (ICartServiceProvider) m3Var.w2.get(), (IMroCartService) w1Var.p0.get());
    }

    public final void j() {
        w1 w1Var = this.b;
        m3 m3Var = this.f39643c;
        g3 g3Var = this.f39644d;
        this.G4 = new f3(w1Var, m3Var, g3Var, 92, 1);
        this.H4 = in.swiggy.android.compose.screen.host.o6.i(w1Var.N, w1Var.K7, w1Var.L7);
        this.I4 = k0.n(w1Var.r, w1Var.f40463h);
        dagger.internal.c cVarG = in.swiggy.android.compose.screen.host.o6.g(w1Var.N, w1Var.Y, w1Var.K7, w1Var.L7);
        f3 f3Var = new f3(w1Var, m3Var, g3Var, 93, 1);
        this.J4 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(w1Var.K7, w1Var.L7, w1Var.E3, w1Var.f40459d, w1Var.La, w1Var.I, this.y3, this.G4, w1Var.Y, w1Var.H7, w1Var.f40465j, this.F3, this.i3, this.H4, this.I4, cVarG, w1Var.t, f3Var, w1Var.f40463h, this.R, this.E2, 3));
        this.K4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(new f3(w1Var, m3Var, g3Var, 94, 1), w1Var.f40463h, 27));
        dagger.internal.c cVarA = k0.a(w1Var.N);
        this.L4 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(w1Var.N, m3Var.o2, w1Var.u5, w1Var.s, w1Var.K7, w1Var.L7, w1Var.f40459d, w1Var.l3, this.y, w1Var.Y, this.K4, cVarA, w1Var.f40463h, this.E2, 4));
        int i2 = 1;
        dagger.internal.a.a(this.y4, dagger.internal.b.b(new f3(w1Var, m3Var, g3Var, 78, i2)));
        this.M4 = m0.u(w1Var, m3Var, g3Var, 96);
        this.N4 = m0.u(w1Var, m3Var, g3Var, 95);
        this.O4 = dagger.internal.b.b(new f3(w1Var, m3Var, g3Var, 98, i2));
        this.P4 = new f3(w1Var, m3Var, g3Var, 97, i2);
        this.Q4 = new f3(w1Var, m3Var, g3Var, 99, i2);
        this.R4 = m0.u(w1Var, m3Var, g3Var, 101);
        this.S4 = m0.u(w1Var, m3Var, g3Var, 100);
        this.T4 = new f3(w1Var, m3Var, g3Var, 0, i2);
        this.U4 = m0.u(w1Var, m3Var, g3Var, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE);
        this.V4 = m0.u(w1Var, m3Var, g3Var, 102);
        this.W4 = m0.u(w1Var, m3Var, g3Var, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
        this.X4 = m0.u(w1Var, m3Var, g3Var, PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE);
    }

    public final void k() {
        w1 w1Var = this.b;
        dagger.internal.e eVar = w1Var.f40459d;
        dagger.internal.e eVar2 = w1Var.f40465j;
        dagger.internal.a aVar = w1Var.Z;
        v1 v1Var = w1Var.K7;
        v1 v1Var2 = w1Var.L7;
        v1 v1Var3 = w1Var.Ta;
        dagger.internal.e eVar3 = w1Var.f40466k;
        dagger.internal.e eVar4 = w1Var.E3;
        m3 m3Var = this.f39643c;
        this.A3 = dagger.internal.c.a(new in.swiggy.android.mxn.grid.basevm.g(this.K2, this.L2, this.C, this.M2, this.N2, this.R2, this.U2, this.V2, this.W2, this.X2, this.Y2, this.Z2, eVar, eVar2, aVar, v1Var, v1Var2, v1Var3, eVar3, this.c3, eVar4, this.d3, this.f3, m3Var.o2, w1Var.I, w1Var.f40463h, this.T2, this.z3, w1Var.l3, this.R, w1Var.H7));
        dagger.internal.c cVarH = com.swiggy.assure.v1.x0.h(this.p0);
        this.B3 = cVarH;
        this.C3 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(w1Var.G5, w1Var.N, w1Var.Qa, w1Var.s, w1Var.f40467l, w1Var.u5, this.x1, this.D2, m3Var.o2, m3Var.n2, this.A3, cVarH, w1Var.f40463h, w1Var.r, w1Var.t));
        this.D3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.p0, this.A2, m3Var.S3, this.R, w1Var.L9, 12));
        dagger.internal.c cVarA = dagger.internal.c.a(dagger.internal.d.a());
        int i2 = 1;
        g3 g3Var = this.f39644d;
        f3 f3Var = new f3(w1Var, m3Var, g3Var, 65, i2);
        this.E3 = f3Var;
        f3 f3Var2 = new f3(w1Var, m3Var, g3Var, 66, i2);
        this.F3 = f3Var2;
        this.G3 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.A3, cVarA, w1Var.q9, w1Var.U7, w1Var.f40463h, w1Var.W7, w1Var.L7, w1Var.K7, w1Var.f40467l, w1Var.La, w1Var.s, w1Var.Qa, w1Var.s3, w1Var.f40465j, f3Var, f3Var2, w1Var.Y, this.A2, this.R, this.E2, m3Var.S3, 1));
        this.H3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, this.Y1, w1Var.N, w1Var.r, m3Var.o2, w1Var.H7, w1Var.K7, w1Var.Ca, w1Var.f40463h, this.y3, w1Var.I, w1Var.La, this.R, 1));
        f3 f3Var3 = new f3(w1Var, m3Var, g3Var, 67, 1);
        this.I3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, w1Var.K7, w1Var.N, m3Var.o2, w1Var.I, w1Var.Y, w1Var.La, w1Var.t, this.y3, this.Y1, f3Var3, this.R, this.E2, 2));
        dagger.internal.a aVar2 = w1Var.N;
        v1 v1Var4 = w1Var.r;
        this.J3 = in.swiggy.android.compose.screen.host.o6.e(aVar2, this.x, this.E2, this.R, v1Var4);
        this.K3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.K7, w1Var.t, m3Var.o2, w1Var.E3, w1Var.I, w1Var.N, w1Var.H7, this.y3, this.Y1, w1Var.f40463h, this.R, this.E2, 3));
        v1 v1Var5 = w1Var.K7;
        this.L3 = com.swiggy.assure.v1.x0.f(w1Var.N, w1Var.t, w1Var.H7, v1Var5);
        v1 v1Var6 = w1Var.K7;
        this.M3 = in.swiggy.android.compose.screen.host.o6.f(w1Var.N, w1Var.t, m3Var.o2, v1Var6, w1Var.r);
        int i3 = 1;
        f3 f3Var4 = new f3(w1Var, m3Var, g3Var, 68, i3);
        this.N3 = f3Var4;
        f3 f3Var5 = new f3(w1Var, m3Var, g3Var, 69, i3);
        this.O3 = f3Var5;
        this.P3 = com.swiggy.assure.v1.x0.g(dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(f3Var4, f3Var5, w1Var.r, 18)), w1Var.r);
        this.Q3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(this.N3, this.O3, w1Var.N, 17));
        this.R3 = in.swiggy.android.compose.screen.host.o6.d(w1Var.N);
        this.S3 = in.swiggy.android.compose.screen.host.o6.l(m3Var.o2);
        this.T3 = in.swiggy.android.compose.screen.host.o6.l(m3Var.o2);
        int i4 = 8;
        this.U3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, m3Var.n2, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, i4));
        this.V3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, m3Var.n2, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, i4));
    }

    public final void l(in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar) {
        w1 w1Var = this.b;
        bVar.f69362c = dagger.internal.b.a(w1Var.L7);
        bVar.f69363d = dagger.internal.b.a(w1Var.K7);
        bVar.f69364e = dagger.internal.b.a(w1Var.E3);
        bVar.f69365f = dagger.internal.b.a(this.f39643c.o2);
        bVar.f69366g = dagger.internal.b.a(w1Var.I);
        bVar.f69368i = dagger.internal.b.a(w1Var.N);
        bVar.f69369j = dagger.internal.b.a(w1Var.Y);
    }

    public final void m(in.swiggy.android.widget.grid.rxcards.factory.b bVar) {
        w1 w1Var = this.b;
        bVar.f72945g = dagger.internal.b.a(this.n3);
        bVar.f72946h = new in.swiggy.android.mxn.feature.dynamicwidget.g((in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.dynamicwidget.common.d) this.q.get(), (in.swiggy.android.dynamicwidget.common.b) this.r.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) this.v.get(), (in.swiggy.android.tejas.feature.dynamicwidget.network.a) this.s.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.mxn.feature.dynamicwidget.h) this.u.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) this.f39643c.o2.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) w1Var.o9.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) w1Var.p9.get(), (IFeatureFlags) w1Var.f40463h.get());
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
        aVar.b = (dagger.b) this.h3.f27364a;
        in.swiggy.android.widget.griddishfirst.b bVarN = in.swiggy.android.compose.screen.host.o6.n(n0VarA, GridSkuCollectionsSection.class, aVar);
        bVarN.f73057c = (dagger.b) this.l3.f27364a;
        w1 w1Var = this.b;
        bVarN.f73058d = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        bVarN.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        n0VarA.b(GridDishFirstSection.class, bVarN);
        in.swiggy.android.widget.grid.meals.b bVar = new in.swiggy.android.widget.grid.meals.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
        bVar.f72382c = (dagger.b) this.m3.f27364a;
        in.swiggy.android.dovoucher.factory.a aVarV = l0.v(n0VarA, GridMealsSection.class, bVar);
        aVarV.b = (dagger.b) this.o3.f27364a;
        in.swiggy.android.widget.grid.rxcards.similar.a aVarW = l0.w(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.restaurants.a.class, aVarV);
        aVarW.b = (dagger.b) this.p3.f27364a;
        aVarW.f73018c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarW.f73019d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarW.f73020e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        in.swiggy.android.widget.grid.rxcards.favourite.a aVarA = m0.A(n0VarA, GridSimilarRestaurantSection.class, aVarW);
        aVarA.f72949a = (dagger.b) this.u3.f27364a;
        aVarA.b = (dagger.b) this.v3.f27364a;
        aVarA.f72950c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarA.f72951d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarA.f72952e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVarA.f72953f = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        aVarA.f72954g = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVarA.f72955h = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVarA.f72956i = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        aVarA.f72957j = (SharedPreferences) w1Var.f40459d.get();
        in.swiggy.android.dovoucher.factory.a aVarJ = com.swiggy.assure.v1.x0.j(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class, aVarA);
        aVarJ.b = (dagger.b) this.w3.f27364a;
        n0VarA.b(GridGenericDinersoneRestaurantSection.class, aVarJ);
        in.swiggy.android.mvvm.h hVarC = da.c(w1Var);
        f3 f3Var = this.y3;
        n0VarA.b(in.swiggy.android.tejas.commons.instamart.grid.models.a.class, new in.swiggy.android.widget.grid.meals.b(hVarC, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) f3Var.get()));
        n0VarA.b(GridCategoryCollectionSection.class, new in.swiggy.android.widget.instamart.grid.factory.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) f3Var.get()));
        n0VarA.b(CompositeCardSection.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) f3Var.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), da.c(w1Var)));
        n0VarA.b(in.swiggy.android.tejas.im.multicategory.models.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) f3Var.get(), 0));
        m3 m3Var = this.f39643c;
        n0VarA.b(in.swiggy.android.tejas.im.topPicks.c.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) f3Var.get(), n()));
        n0VarA.b(in.swiggy.android.tejas.im.valuePerception.a.class, new in.swiggy.android.widget.instamart.grid.factory.d((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), w1Var.n0(), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) f3Var.get(), n()));
        n0VarA.b(in.swiggy.android.tejas.im.prebook.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) f3Var.get(), 1));
        n0VarA.b(in.swiggy.android.tejas.im.reels.models.b.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.component.reels.c) w1Var.bb.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) f3Var.get(), (in.swiggy.android.instamart.repository.d) w1Var.cb.get()));
        n0VarA.b(in.swiggy.android.tejas.im.dynamicItemCard.a.class, new in.swiggy.android.widget.grid.rxcards.similar.a(h(), da.c(w1Var), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) f3Var.get(), (dagger.b) this.x.f27364a));
        n0VarA.b(in.swiggy.android.feature.home.bookinghud.b.class, new in.swiggy.android.feature.home.bookinghud.e());
        n0VarA.b(DineoutRestaurantSection.class, new in.swiggy.android.dodineoutwidgets.factories.l((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), new in.swiggy.android.web.intentChooser.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())), (in.swiggy.android.apputils.d0) w1Var.l3.get()));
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
        dagger.b bVar = (dagger.b) this.o4.f27364a;
        dagger.internal.e eVar = this.f39652l;
        n0VarA.b(TextBannerEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a(bVar, (String) eVar.get(), 2));
        n0VarA.b(DinersoneRestaurantEntity.class, new in.swiggy.android.widget_item_ticket_info.factories.b((dagger.b) this.p4.f27364a, (String) eVar.get(), (in.swiggy.android.listingkit.interfaces.e) this.f39653m.get()));
        dagger.b bVar2 = (dagger.b) this.q4.f27364a;
        w1 w1Var = this.b;
        n0VarA.b(in.swiggy.android.tejas.feature.floatingprogressbutton.model.c.class, new in.swiggy.android.widget_item_floating_progress_button.factories.a(bVar2, (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (String) eVar.get()));
        n0VarA.b(BookingDataEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) this.s4.f27364a, (String) eVar.get(), 0));
        n0VarA.b(in.swiggy.android.tejas.feature.container.model.a.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) this.t4.f27364a, (String) eVar.get(), 1));
        n0VarA.b(EntityTileListingCardEntity.class, new in.swiggy.android.widget_item_entity_tile.factories.b((in.swiggy.android.apputils.d0) w1Var.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) this.z.f27364a, (dagger.b) this.B.f27364a, (dagger.b) this.A.f27364a, (String) eVar.get()));
        n0VarA.b(DineoutRestaurantBigTileEntity.class, f());
        n0VarA.b(DineoutRestaurantCollectionEntity.class, new in.swiggy.android.dodineoutwidgets.factories.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f39643c.o2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), f(), g()));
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
        m3 m3Var = this.f39643c;
        aVar.f79392f = (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get();
        dagger.internal.e eVar = this.x1;
        aVar.f79394h = (io.reactivex.internal.disposables.a) eVar.get();
        aVar.f79395i = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVar.f79396j = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVar.f79397k = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVar.f79398l = (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get();
        aVar.f79399m = (io.reactivex.processors.b) this.w.get();
        aVar.n = dagger.internal.b.a(w1Var.y9);
        aVar.o = (in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get();
        aVar.p = (SharedPreferences) w1Var.f40459d.get();
        aVar.f79393g = (in.swiggy.android.listingkit.handlers.a) this.y.get();
        n0VarA.b(DinersoneRestaurantEntity.class, aVar);
        n0VarA.b(LabelEntity.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), in.swiggy.android.tejas.feature.trackv3.b.x((String) this.f39652l.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
        n0VarA.b(in.swiggy.android.tejas.feature.listing.collection.model.d.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), dagger.internal.b.a(this.X1), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
        n0VarA.b(in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.handlers.b) this.u4.get()));
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        in.swiggy.android.menucommons.datamodel.h1 h1Var = (in.swiggy.android.menucommons.datamodel.h1) m3Var.W3.get();
        dagger.internal.e eVar2 = this.b3;
        n0VarA.b(in.swiggy.android.tejas.feature.menu.restlicense.model.b.class, new in.swiggy.android.widget.list.expandable.cta.factory.a(kVar, cVar, h1Var, (in.swiggy.android.menu.impl.a) eVar2.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), dagger.internal.b.a(this.a2)));
        n0VarA.b(in.swiggy.android.tejas.feature.menu.restaddress.model.b.class, new in.swiggy.android.widgetlist.menufooter.factory.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.menu.impl.a) eVar2.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get()));
        in.swiggy.android.widget.multisizemxn.a aVar2 = new in.swiggy.android.widget.multisizemxn.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), n());
        aVar2.s = (io.reactivex.d) this.p0.get();
        aVar2.t = (io.reactivex.internal.disposables.a) eVar.get();
        aVar2.u = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
        dagger.internal.e eVar3 = this.T;
        aVar2.v = (MutableLiveData) eVar3.get();
        aVar2.w = (MutableLiveData) this.v4.get();
        aVar2.x = (in.swiggy.android.mndutils.h) w1Var.q9.get();
        aVar2.y = new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (SharedPreferences) w1Var.f40459d.get());
        aVar2.z = (BusinessLine) this.w4.get();
        aVar2.A = (in.swiggy.android.apputils.d0) w1Var.l3.get();
        aVar2.B = (dagger.b) this.x.f27364a;
        dagger.internal.e eVar4 = this.R;
        aVar2.q = (in.swiggy.android.listingkit.handlers.c) eVar4.get();
        aVar2.r = (in.swiggy.android.listingkit.interfaces.v) this.x4.get();
        n0VarA.b(in.swiggy.android.tejas.feature.home.model.staggeredgrid.d.class, aVar2);
        in.swiggy.android.widget.clustercard.j jVar = new in.swiggy.android.widget.clustercard.j((dagger.b) this.C4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get());
        jVar.f69456e = dagger.internal.b.a(w1Var.L7);
        jVar.f69457f = dagger.internal.b.a(w1Var.K7);
        n0VarA.b(ClusterCardContainerEntity.class, jVar);
        in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) this.B4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
        l(bVar);
        n0VarA.b(ItemsCollectionCardEntity.class, bVar);
        in.swiggy.android.feature.progressivebanner.b bVar2 = new in.swiggy.android.feature.progressivebanner.b((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get());
        bVar2.f49873f = (in.swiggy.android.listingkit.handlers.c) eVar4.get();
        n0VarA.b(in.swiggy.android.tejas.feature.home.model.progressivebanner.c.class, bVar2);
        in.swiggy.android.clusterwidget.factory.a aVarX = m0.x(n0VarA, in.swiggy.android.tejas.feature.home.model.progressivebanner.e.class, new in.swiggy.android.feature.progressivebanner.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (io.reactivex.internal.disposables.a) eVar.get(), (io.reactivex.processors.a) w1Var.Y8.get(), (MutableLiveData) eVar3.get()));
        aVarX.f31177a = (dagger.b) this.D4.f27364a;
        aVarX.b = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVarX.f31178c = (IFeatureFlags) w1Var.f40463h.get();
        aVarX.f31179d = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVarX.f31180e = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarX.f31181f = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarX.f31182g = dagger.internal.b.a(this.F4);
        aVarX.f31183h = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVarX.f31184i = (BusinessLine) this.w4.get();
        aVarX.f31185j = dagger.internal.b.a(w1Var.f40459d);
        aVarX.f31187l = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        aVarX.f31186k = (in.swiggy.android.listingkit.handlers.c) eVar4.get();
        n0VarA.b(in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b.class, aVarX);
        in.swiggy.android.widget.primaryfilters.a aVar3 = new in.swiggy.android.widget.primaryfilters.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (SharedPreferences) w1Var.f40459d.get());
        aVar3.f76407h = (in.swiggy.android.listingkit.handlers.c) eVar4.get();
        n0VarA.b(in.swiggy.android.tejas.feature.home.model.primaryfilter.d.class, aVar3);
        in.swiggy.android.feature.progressivebanner.b bVar3 = new in.swiggy.android.feature.progressivebanner.b((dagger.b) this.J4.f27364a);
        bVar3.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        bVar3.f49870c = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        bVar3.f49872e = (in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get();
        bVar3.f49873f = (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get();
        n0VarA.b(StackedDiscoveryWidgetEntity.class, bVar3);
        in.swiggy.android.widget.inlineFilters.utils.b bVar4 = new in.swiggy.android.widget.inlineFilters.utils.b((dagger.b) this.L4.f27364a);
        bVar4.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        bVar4.f73570c = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.dodineoutwidgets.factories.a aVarV = n0.v(n0VarA, in.swiggy.android.tejas.instamart.inlineFilters.data.b.class, bVar4);
        aVarV.b = (dagger.b) this.r4.f27364a;
        in.swiggy.android.dodineoutwidgets.factories.a aVarY = m0.y(n0VarA, NudgeListingCardEntity.class, aVarV);
        aVarY.b = (dagger.b) this.H.f27364a;
        n0VarA.b(BalanceSummaryWidgetEntity.class, aVarY);
        return n0VarA.a();
    }

    public final in.swiggy.android.discovery.models.d t() {
        return in.swiggy.android.feature.collection.module.a.o((IFeatureFlags) this.b.f40463h.get());
    }

    public final in.swiggy.android.itemcollection.quicks.analytics.a u() {
        return new in.swiggy.android.itemcollection.quicks.analytics.a((String) this.f39652l.get(), dagger.internal.b.a(this.b.N), (String) this.f39652l.get());
    }

    public final in.swiggy.android.tejas.feature.relevance.c v() {
        w1 w1Var = this.b;
        return new in.swiggy.android.tejas.feature.relevance.c(in.swiggy.android.launchApi.aggregated.b.A((Retrofit) w1Var.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
    }

    public final Set w() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) this.R3.f27364a));
    }

    public final Set x() {
        w1 w1Var = this.b;
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (dagger.b) this.S3.f27364a, (dagger.b) this.T3.f27364a));
    }

    public final Set y() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) this.U3.f27364a, (dagger.b) this.V3.f27364a));
    }

    public final Set z() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) this.Z3.f27364a));
    }
}
