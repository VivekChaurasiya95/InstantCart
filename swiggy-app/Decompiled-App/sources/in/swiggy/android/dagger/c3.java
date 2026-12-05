package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import androidx.lifecycle.MutableLiveData;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.feature.collection.CollectionFragment;
import in.swiggy.android.repositories.cart.services.ICartPageLifecycleObserver;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileListingCardEntity;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DineoutRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.GridGenericDinersoneRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BookingDataEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantBigTileEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GridSkuCollectionsSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextBannerEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.CompositeCardSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridCategoryCollectionSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMealsSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class c3 implements dagger.android.b {
    public final dagger.internal.e A;
    public final dagger.internal.c A0;
    public final dagger.internal.e A1;
    public final dagger.internal.c A2;
    public final dagger.internal.c A3;
    public dagger.internal.e A4;
    public final dagger.internal.c B;
    public final dagger.internal.c B2;
    public o0 B3;
    public dagger.internal.e B4;
    public final dagger.internal.c C;
    public final dagger.internal.e C0;
    public final dagger.internal.c C1;
    public final o0 C2;
    public o0 C3;
    public dagger.internal.a C4;
    public final dagger.internal.c D;
    public final dagger.internal.e D2;
    public dagger.internal.c D3;
    public o0 D4;
    public final dagger.internal.c E;
    public final dagger.internal.e E2;
    public dagger.internal.c E3;
    public o0 E4;
    public final dagger.internal.c F;
    public final dagger.internal.e F2;
    public dagger.internal.c F3;
    public dagger.internal.c F4;
    public final dagger.internal.c G;
    public final dagger.internal.c G2;
    public dagger.internal.c G3;
    public dagger.internal.c G4;
    public final dagger.internal.e H;
    public final dagger.internal.e H2;
    public o0 H3;
    public dagger.internal.c H4;
    public final dagger.internal.c I;
    public final dagger.internal.c I2;
    public o0 I3;
    public dagger.internal.e I4;
    public final dagger.internal.c J;
    public final dagger.internal.c J2;
    public dagger.internal.c J3;
    public dagger.internal.e J4;
    public final dagger.internal.c K;
    public final dagger.internal.c K2;
    public dagger.internal.c K3;
    public dagger.internal.e K4;
    public final dagger.internal.c L;
    public final dagger.internal.e L2;
    public dagger.internal.c L3;
    public o0 L4;
    public final dagger.internal.c M;
    public final dagger.internal.c M2;
    public dagger.internal.c M3;
    public dagger.internal.c M4;
    public final dagger.internal.c N;
    public final dagger.internal.c N2;
    public dagger.internal.c N3;
    public dagger.internal.c N4;
    public final dagger.internal.c O;
    public final dagger.internal.c O2;
    public dagger.internal.c O3;
    public dagger.internal.c O4;
    public final dagger.internal.c P;
    public final dagger.internal.c P2;
    public dagger.internal.c P3;
    public dagger.internal.c P4;
    public final dagger.internal.c Q;
    public final dagger.internal.c Q2;
    public o0 Q3;
    public dagger.internal.c Q4;
    public final dagger.internal.c R;
    public final o0 R2;
    public o0 R3;
    public dagger.internal.e R4;
    public final dagger.internal.c S;
    public final dagger.internal.c S2;
    public dagger.internal.c S3;
    public dagger.internal.e S4;
    public final dagger.internal.e T;
    public final dagger.internal.c T1;
    public final dagger.internal.c T2;
    public dagger.internal.c T3;
    public dagger.internal.e T4;
    public final dagger.internal.e U;
    public final dagger.internal.c U1;
    public final dagger.internal.c U2;
    public dagger.internal.c U3;
    public o0 U4;
    public final dagger.internal.e V;
    public final o0 V1;
    public final dagger.internal.c V2;
    public dagger.internal.c V3;
    public o0 V4;
    public final dagger.internal.c W;
    public final dagger.internal.c W1;
    public final dagger.internal.c W2;
    public dagger.internal.c W3;
    public dagger.internal.e W4;
    public final dagger.internal.c X;
    public final dagger.internal.c X1;
    public final dagger.internal.c X2;
    public dagger.internal.c X3;
    public dagger.internal.e X4;
    public final dagger.internal.c Y;
    public final dagger.internal.c Y1;
    public final dagger.internal.c Y2;
    public dagger.internal.c Y3;
    public o0 Y4;
    public final dagger.internal.c Z;
    public final dagger.internal.a Z1;
    public final dagger.internal.c Z2;
    public o0 Z3;
    public dagger.internal.e Z4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CollectionFragment f39394a;
    public final o0 a2;
    public final dagger.internal.c a3;
    public dagger.internal.c a4;
    public dagger.internal.e a5;
    public final w1 b;
    public final o0 b2;
    public final dagger.internal.c b3;
    public dagger.internal.c b4;
    public final dagger.internal.e b5;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m3 f39395c;
    public final dagger.internal.c c0;
    public final dagger.internal.c c1;
    public final o0 c2;
    public final dagger.internal.e c3;
    public dagger.internal.c c4;
    public final dagger.internal.e c5;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c3 f39396d = this;
    public final dagger.internal.c d2;
    public final dagger.internal.e d3;
    public dagger.internal.e d4;
    public final o0 d5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.c f39397e;
    public final dagger.internal.c e1;
    public final dagger.internal.c e2;
    public final dagger.internal.c e3;
    public dagger.internal.e e4;
    public final o0 e5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.c f39398f;
    public final dagger.internal.c f2;
    public final dagger.internal.c f3;
    public dagger.internal.e f4;
    public final o0 f5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.c f39399g;
    public final dagger.internal.c g1;
    public final dagger.internal.c g2;
    public final o0 g3;
    public dagger.internal.c g4;
    public final dagger.internal.e g5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.c f39400h;
    public final dagger.internal.c h2;
    public final dagger.internal.c h3;
    public dagger.internal.c h4;
    public final dagger.internal.e h5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.c f39401i;
    public final dagger.internal.c i2;
    public final o0 i3;
    public dagger.internal.c i4;
    public final o0 i5;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final o0 f39402j;
    public final dagger.internal.c j2;
    public final o0 j3;
    public dagger.internal.c j4;
    public final o0 j5;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.c f39403k;
    public final dagger.internal.c k2;
    public final dagger.internal.c k3;
    public dagger.internal.c k4;
    public final dagger.internal.e k5;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f39404l;
    public final dagger.internal.c l2;
    public final dagger.internal.c l3;
    public dagger.internal.c l4;
    public final dagger.internal.e l5;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f39405m;
    public final dagger.internal.c m2;
    public final dagger.internal.c m3;
    public dagger.internal.c m4;
    public final dagger.internal.e n;
    public final dagger.internal.e n2;
    public final o0 n3;
    public dagger.internal.c n4;
    public final dagger.internal.e o;
    public final o0 o2;
    public final o0 o3;
    public o0 o4;
    public final dagger.internal.e p;
    public final dagger.internal.c p0;
    public final dagger.internal.c p1;
    public final dagger.internal.c p2;
    public final dagger.internal.c p3;
    public dagger.internal.c p4;
    public final dagger.internal.c q;
    public final o0 q2;
    public final dagger.internal.c q3;
    public o0 q4;
    public final o0 r;
    public final dagger.internal.e r2;
    public final o0 r3;
    public dagger.internal.e r4;
    public final o0 s;
    public final dagger.internal.e s2;
    public final dagger.internal.c s3;
    public dagger.internal.c s4;
    public final o0 t;
    public final dagger.internal.c t2;
    public final dagger.internal.c t3;
    public dagger.internal.c t4;
    public final o0 u;
    public final dagger.internal.c u2;
    public final dagger.internal.e u3;
    public dagger.internal.c u4;
    public final o0 v;
    public final dagger.internal.c v2;
    public final dagger.internal.e v3;
    public dagger.internal.c v4;
    public final o0 w;
    public final dagger.internal.c w2;
    public final o0 w3;
    public dagger.internal.c w4;
    public final o0 x;
    public final dagger.internal.c x1;
    public final o0 x2;
    public final o0 x3;
    public dagger.internal.c x4;
    public final dagger.internal.e y;
    public final dagger.internal.c y1;
    public final dagger.internal.c y2;
    public final dagger.internal.c y3;
    public dagger.internal.e y4;
    public final dagger.internal.c z;
    public final dagger.internal.c z2;
    public final dagger.internal.c z3;
    public dagger.internal.e z4;

    public c3(w1 w1Var, m3 m3Var, CollectionFragment collectionFragment) {
        this.b = w1Var;
        this.f39395c = m3Var;
        this.f39394a = collectionFragment;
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
        this.f39397e = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(eVar, v1Var, eVar2, v1Var2, eVar3, eVar4, eVar5, v1Var3, v1Var3, aVar, eVar6, eVar6, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, w1Var.L, w1Var.x5, w1Var.g1, w1Var.H5, w1Var.J7, w1Var.y1, w1Var.Y1, 2));
        v1 v1Var4 = w1Var.r;
        this.f39398f = l0.B(w1Var.t, w1Var.f40463h, v1Var4, w1Var.f40467l);
        this.f39399g = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.v8, 19));
        this.f39400h = dagger.internal.c.a(new in.swiggy.android.feature.featureFlags.v2.usecase.c(w1Var.f40465j, w1Var.t));
        this.f39401i = dagger.internal.c.a(new in.swiggy.android.accounts.servicelines.t(w1Var.N, m3Var.o2, dagger.internal.c.a(dagger.internal.d.a()), w1Var.t, w1Var.o, w1Var.L8, w1Var.f40465j, 2));
        int i2 = 26;
        this.f39402j = new o0(w1Var, m3Var, this, 1, i2);
        this.f39403k = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.t(dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.P7, w1Var.L9, this.f39402j, w1Var.v, n0.m(w1Var, m3Var, this, 2), w1Var.p0, w1Var.r, new o0(w1Var, m3Var, this, 3, i2), w1Var.f40465j, w1Var.f40463h, 3)), 4));
        this.f39404l = n0.m(w1Var, m3Var, this, 7);
        this.f39405m = n0.m(w1Var, m3Var, this, 8);
        this.n = n0.m(w1Var, m3Var, this, 9);
        this.o = n0.m(w1Var, m3Var, this, 6);
        this.p = n0.m(w1Var, m3Var, this, 10);
        this.q = m0.d(w1Var.N, w1Var.t, n0.m(w1Var, m3Var, this, 11), w1Var.r);
        int i3 = 26;
        this.r = new o0(w1Var, m3Var, this, 12, i3);
        this.s = new o0(w1Var, m3Var, this, 13, i3);
        this.t = new o0(w1Var, m3Var, this, 14, i3);
        this.u = new o0(w1Var, m3Var, this, 15, i3);
        this.v = new o0(w1Var, m3Var, this, 16, i3);
        this.w = new o0(w1Var, m3Var, this, 17, i3);
        this.x = new o0(w1Var, m3Var, this, 18, i3);
        dagger.internal.e eVarM = n0.m(w1Var, m3Var, this, 19);
        this.y = eVarM;
        this.z = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.s, this.t, w1Var.L7, m3Var.o2, this.u, w1Var.U7, w1Var.f40465j, this.v, this.w, this.x, eVarM, w1Var.W7, w1Var.o9, w1Var.p9, w1Var.f40463h, 1));
        dagger.internal.e eVarM2 = n0.m(w1Var, m3Var, this, 20);
        this.A = eVarM2;
        int i4 = 3;
        this.B = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.r, this.z, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, m3Var.o2, w1Var.l3, eVarM2, i4));
        this.C = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.r, this.z, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, m3Var.o2, w1Var.l3, this.A, i4));
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.r, this.z, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, m3Var.o2, w1Var.l3, this.A, i4));
        this.D = cVarA;
        this.E = in.swiggy.android.compose.screen.host.o6.j(l0.r(w1Var.l3, w1Var.N, this.B, this.C, cVarA));
        this.F = dagger.internal.c.a(dagger.internal.d.a());
        this.G = k0.e(w1Var.N, w1Var.r, w1Var.f40463h);
        dagger.internal.e eVarM3 = n0.m(w1Var, m3Var, this, 21);
        this.H = eVarM3;
        this.I = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.r, w1Var.K7, w1Var.L7, m3Var.o2, w1Var.N, w1Var.t, eVarM3, w1Var.l3, 3));
        v1 v1Var5 = w1Var.K7;
        v1 v1Var6 = w1Var.L7;
        this.J = m0.f(w1Var.N, m3Var.o2, v1Var5, v1Var6);
        this.K = k0.c(w1Var.N, w1Var.t);
        this.L = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.M = l0.q(w1Var.r, w1Var.N);
        this.N = in.swiggy.android.compose.screen.host.o6.z(w1Var.N, w1Var.r, w1Var.t);
        this.O = k0.l(w1Var.r, w1Var.N);
        this.P = k0.m(w1Var.r, w1Var.N, w1Var.t);
        this.Q = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.R = m0.g(w1Var.N, w1Var.r, w1Var.u5);
        this.S = l0.z(w1Var.N, w1Var.r);
        this.T = n0.m(w1Var, m3Var, this, 22);
        this.U = n0.m(w1Var, m3Var, this, 23);
        this.V = n0.m(w1Var, m3Var, this, 24);
        dagger.internal.c cVarV = k0.v(w1Var.N, w1Var.r);
        this.W = cVarV;
        dagger.internal.c cVar = this.L;
        dagger.internal.c cVar2 = this.M;
        dagger.internal.c cVar3 = this.N;
        dagger.internal.c cVar4 = this.O;
        dagger.internal.c cVar5 = this.P;
        dagger.internal.c cVar6 = this.Q;
        dagger.internal.c cVar7 = this.R;
        dagger.internal.c cVar8 = this.S;
        v1 v1Var7 = w1Var.r;
        dagger.internal.e eVar7 = w1Var.f40459d;
        dagger.internal.a aVar2 = w1Var.N;
        v1 v1Var8 = w1Var.K7;
        v1 v1Var9 = w1Var.L7;
        dagger.internal.e eVar8 = w1Var.g3;
        dagger.internal.e eVar9 = w1Var.s3;
        dagger.internal.e eVar10 = w1Var.f40463h;
        this.X = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, v1Var7, eVar7, aVar2, v1Var8, v1Var9, eVar8, eVar9, eVar10, this.T, this.U, this.V, cVarV, w1Var.G7, eVar10, w1Var.f40467l));
        dagger.internal.c cVar9 = this.L;
        dagger.internal.c cVar10 = this.M;
        dagger.internal.c cVar11 = this.N;
        dagger.internal.c cVar12 = this.O;
        dagger.internal.c cVar13 = this.P;
        dagger.internal.c cVar14 = this.Q;
        dagger.internal.c cVar15 = this.R;
        dagger.internal.c cVar16 = this.S;
        v1 v1Var10 = w1Var.r;
        dagger.internal.e eVar11 = w1Var.f40459d;
        dagger.internal.a aVar3 = w1Var.N;
        v1 v1Var11 = w1Var.K7;
        v1 v1Var12 = w1Var.L7;
        dagger.internal.e eVar12 = w1Var.g3;
        dagger.internal.e eVar13 = w1Var.s3;
        dagger.internal.e eVar14 = w1Var.f40463h;
        this.Y = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar9, cVar10, cVar11, cVar12, cVar13, cVar14, cVar15, cVar16, v1Var10, eVar11, aVar3, v1Var11, v1Var12, eVar12, eVar13, eVar14, this.U, this.V, this.W, w1Var.G7, eVar14, w1Var.f40467l, aVar3, 0));
        dagger.internal.c cVar17 = this.L;
        dagger.internal.c cVar18 = this.M;
        dagger.internal.c cVar19 = this.N;
        dagger.internal.c cVar20 = this.O;
        dagger.internal.c cVar21 = this.P;
        dagger.internal.c cVar22 = this.Q;
        dagger.internal.c cVar23 = this.R;
        dagger.internal.c cVar24 = this.S;
        v1 v1Var13 = w1Var.r;
        dagger.internal.e eVar15 = w1Var.f40459d;
        dagger.internal.a aVar4 = w1Var.N;
        v1 v1Var14 = w1Var.K7;
        v1 v1Var15 = w1Var.L7;
        dagger.internal.e eVar16 = w1Var.g3;
        dagger.internal.e eVar17 = w1Var.s3;
        dagger.internal.e eVar18 = w1Var.f40463h;
        this.Z = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar17, cVar18, cVar19, cVar20, cVar21, cVar22, cVar23, cVar24, v1Var13, eVar15, aVar4, v1Var14, v1Var15, eVar16, eVar17, eVar18, this.U, this.V, this.W, w1Var.G7, eVar18, w1Var.f40467l, aVar4, 1));
        v1 v1Var16 = w1Var.r;
        this.c0 = l0.n(w1Var.t, this.A, v1Var16, w1Var.l3);
        this.p0 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, w1Var.r, w1Var.f40459d, w1Var.N, w1Var.K7, w1Var.L7, w1Var.g3, w1Var.s3, w1Var.f40463h, this.T, this.U, 1));
        this.A0 = l0.l(w1Var.t, this.A, w1Var.r);
        dagger.internal.e eVarM4 = n0.m(w1Var, m3Var, this, 25);
        this.C0 = eVarM4;
        this.c1 = m0.c(w1Var.N, m3Var.o2, eVarM4);
        this.e1 = k0.u(w1Var.N, m3Var.o2);
        v1 v1Var17 = w1Var.u5;
        this.g1 = l0.e(w1Var.N, m3Var.o2, v1Var17, w1Var.r);
        v1 v1Var18 = w1Var.u5;
        this.p1 = l0.e(w1Var.N, m3Var.o2, v1Var18, w1Var.r);
        this.x1 = in.swiggy.android.compose.screen.host.o6.h(w1Var.N, w1Var.r, m3Var.o2);
        this.y1 = l0.f(w1Var.N, w1Var.r);
        dagger.internal.e eVarM5 = n0.m(w1Var, m3Var, this, 26);
        this.A1 = eVarM5;
        this.C1 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.r, this.C0, m3Var.o2, eVarM5, 4));
        this.T1 = k0.d(w1Var.N, w1Var.t, w1Var.u5, w1Var.r);
        this.U1 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.f40460e, w1Var.r, w1Var.U7, m3Var.o2, 12));
        o0 o0Var = new o0(w1Var, m3Var, this, 27, 26);
        this.V1 = o0Var;
        this.W1 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, o0Var, this.A, 5));
        this.X1 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.V1, this.A, m3Var.o2, w1Var.Q, 2));
        this.Y1 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.V1, this.A, 5));
        dagger.internal.a aVar5 = new dagger.internal.a();
        this.Z1 = aVar5;
        int i5 = 26;
        this.a2 = new o0(w1Var, m3Var, this, 29, i5);
        this.b2 = new o0(w1Var, m3Var, this, 30, i5);
        o0 o0Var2 = new o0(w1Var, m3Var, this, 28, i5);
        this.c2 = o0Var2;
        this.d2 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.V1, this.A, w1Var.K7, aVar5, w1Var.H7, o0Var2));
        this.e2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, w1Var.t, w1Var.u5, w1Var.N, m3Var.o2, w1Var.f40463h, 18));
        v1 v1Var19 = w1Var.r;
        this.f2 = m0.e(w1Var.N, w1Var.t, m3Var.o2, v1Var19, w1Var.u5);
        v1 v1Var20 = w1Var.r;
        this.g2 = l0.d(w1Var.N, w1Var.t, m3Var.o2, v1Var20, w1Var.u5);
        this.h2 = k0.k(dagger.internal.f.a(new o0(w1Var, m3Var, this, 31, 26)), w1Var.o, w1Var.r, w1Var.N, m3Var.o2);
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
        this.i2 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar19, v1Var21, eVar20, v1Var22, eVar21, eVar22, eVar23, v1Var23, v1Var23, aVar6, eVar24, eVar24, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, m3Var.o2, m3Var.m3, w1Var.Y, i6));
        this.j2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.K7, w1Var.L7, w1Var.N, w1Var.r, w1Var.U7, 11));
        this.k2 = l0.m(m3Var.o2, w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d);
        this.l2 = k0.t(w1Var.N);
        this.m2 = k0.z(w1Var.r, w1Var.t);
        this.n2 = n0.m(w1Var, m3Var, this, 33);
        this.o2 = new o0(w1Var, m3Var, this, 32, 26);
        this.p2 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(this.f39404l, (dagger.internal.e) w1Var.r, w1Var.t, (dagger.internal.e) w1Var.N, m3Var.o2, (dagger.internal.e) this.m2, (dagger.internal.e) this.o2, dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.f40467l, w1Var.N, w1Var.f40466k, w1Var.r, w1Var.f40463h, w1Var.Y, w1Var.f40459d, w1Var.K7, w1Var.L7, w1Var.o, w1Var.f40465j, w1Var.s3, 1)), w1Var.f40466k, (dagger.internal.e) w1Var.Z, w1Var.f40463h, this.A));
        this.q2 = new o0(w1Var, m3Var, this, 34, 26);
        this.r2 = n0.m(w1Var, m3Var, this, 35);
        dagger.internal.e eVarM6 = n0.m(w1Var, m3Var, this, 36);
        this.s2 = eVarM6;
        this.t2 = l0.o(m3Var.o2, w1Var.r, w1Var.N, this.r2, eVarM6);
        dagger.internal.e eVarM7 = n0.m(w1Var, m3Var, this, 37);
        v1 v1Var24 = w1Var.r;
        o0 o0Var3 = this.q2;
        dagger.internal.e eVar25 = w1Var.t;
        dagger.internal.e eVar26 = w1Var.r9;
        dagger.internal.e eVar27 = this.A1;
        this.u2 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(v1Var24, o0Var3, eVar25, eVar26, eVar27, w1Var.o, m3Var.o2, eVar27, this.t2, m3Var.w2, eVarM7, w1Var.N, w1Var.j9, this.A, 1));
        this.v2 = l0.c(w1Var.N, w1Var.Y, w1Var.H7);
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
        this.w2 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar28, v1Var25, eVar29, v1Var26, eVar30, eVar31, eVar32, v1Var27, v1Var27, aVar7, eVar33, eVar33, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, m3Var.o2, m3Var.m3, w1Var.Y, i6));
        this.x2 = new o0(w1Var, m3Var, this, 38, 26);
        dagger.internal.c cVarT = l0.t(w1Var.L7, w1Var.K7, m3Var.w2);
        dagger.internal.a aVar8 = w1Var.N;
        this.y2 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(aVar8, m3Var.o2, this.z, this.x2, cVarT, this.Z1, w1Var.s9, w1Var.f40466k, w1Var.f40465j, w1Var.l3, this.A1, w1Var.u5, aVar8, w1Var.t9, w1Var.f40459d));
        this.z2 = l0.b(w1Var.N, m3Var.o2);
        this.A2 = m0.b(w1Var.N, m3Var.o2);
        this.B2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, this.H, m3Var.o2, w1Var.f40459d, w1Var.t, w1Var.r, 6));
        this.C2 = new o0(w1Var, m3Var, this, 39, 26);
        this.D2 = n0.m(w1Var, m3Var, this, 40);
        this.E2 = n0.m(w1Var, m3Var, this, 5);
        this.F2 = n0.m(w1Var, m3Var, this, 42);
        this.G2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.C0, this.C2, m3Var.S3, this.T, w1Var.L9, 12));
        dagger.internal.e eVarM8 = n0.m(w1Var, m3Var, this, 43);
        this.H2 = eVarM8;
        int i7 = 2;
        this.I2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.C0, this.C2, m3Var.S3, this.T, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.A, eVarM8, i7));
        this.J2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.C0, this.C2, m3Var.S3, this.T, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.A, this.H2, i7));
        this.K2 = dagger.internal.c.a(dagger.internal.d.a());
        this.L2 = n0.m(w1Var, m3Var, this, 44);
        this.M2 = k0.h(in.swiggy.android.compose.screen.host.o6.k(this.j2, w1Var.N, w1Var.f40459d, m3Var.o2), w1Var.r);
        this.N2 = k0.f(this.X1);
        this.O2 = l0.j(w1Var.t);
        this.P2 = l0.p(w1Var.G5);
        this.Q2 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.C0, w1Var.U7, w1Var.Ra, w1Var.f40463h, w1Var.r, w1Var.W7, w1Var.Sa, w1Var.K7, w1Var.L7, this.T, 2));
        o0 o0Var4 = new o0(w1Var, m3Var, this, 45, 26);
        this.R2 = o0Var4;
        dagger.internal.c cVarA2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, o0Var4, this.C0, w1Var.f40465j, w1Var.Sa, w1Var.f40463h, 15));
        this.S2 = cVarA2;
        this.T2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.N, w1Var.r, w1Var.f40465j, w1Var.f40459d, w1Var.f40466k, this.Q2, cVarA2, new o0(w1Var, m3Var, this, 46, 26), w1Var.Ra, w1Var.f40463h));
        this.U2 = k0.o(w1Var.l3, this.y, w1Var.s9, w1Var.n9);
        dagger.internal.c cVarI = k0.i(w1Var.m7);
        this.V2 = cVarI;
        this.W2 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.r, this.Q2, this.S2, this.U2, this.z, w1Var.K7, m3Var.n2, w1Var.L7, cVarI, w1Var.s3));
        this.X2 = dagger.internal.c.a(dagger.internal.d.a());
        this.Y2 = l0.h(k0.y(w1Var.s9, w1Var.n9, w1Var.l3), this.y);
        this.Z2 = k0.g(k0.j(w1Var.s9, w1Var.n9, w1Var.l3), this.y);
        this.a3 = l0.A(this.T);
        this.b3 = k0.C(this.u2);
        this.c3 = n0.m(w1Var, m3Var, this, 47);
        dagger.internal.e eVarM9 = n0.m(w1Var, m3Var, this, 48);
        this.d3 = eVarM9;
        this.e3 = k0.w(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.t, w1Var.r, w1Var.f40459d, w1Var.Y, w1Var.f40467l, this.c3, eVarM9, 8)));
        this.f3 = k0.b(w1Var.N, l0.k(w1Var.f40463h, l0.u(w1Var.K7, w1Var.L7, w1Var.r, w1Var.N)), this.T);
        this.g3 = new o0(w1Var, m3Var, this, 49, 26);
        this.h3 = l0.i(in.swiggy.android.compose.screen.host.o6.A(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.r, w1Var.t, this.g3, w1Var.Fa, w1Var.Va, m0.h(w1Var.K7, w1Var.y9, w1Var.L7, w1Var.r, w1Var.f40459d), m3Var.V3))), w1Var.K7, w1Var.L7, w1Var.N);
        int i8 = 26;
        o0 o0Var5 = new o0(w1Var, m3Var, this, 51, i8);
        this.i3 = o0Var5;
        o0 o0Var6 = new o0(w1Var, m3Var, this, 52, i8);
        this.j3 = o0Var6;
        this.k3 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, o0Var5, o0Var6, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, m3Var.o2, w1Var.o, w1Var.l3, 1));
        this.l3 = l0.g(this.k3, dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, this.i3, this.j3, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, m3Var.o2, w1Var.o, w1Var.l3, 0)));
        dagger.internal.c cVarX = k0.x(w1Var.t);
        this.m3 = cVarX;
        int i9 = 26;
        o0 o0Var7 = new o0(w1Var, m3Var, this, 53, i9);
        o0 o0Var8 = new o0(w1Var, m3Var, this, 54, i9);
        o0 o0Var9 = new o0(w1Var, m3Var, this, 55, i9);
        this.n3 = o0Var9;
        o0 o0Var10 = new o0(w1Var, m3Var, this, 56, i9);
        this.o3 = o0Var10;
        this.p3 = dagger.internal.c.a(new in.swiggy.android.widget.griddishfirst.f(w1Var.L9, w1Var.r, w1Var.f40463h, w1Var.L7, w1Var.K7, m3Var.w2, w1Var.o, m3Var.o2, this.A1, w1Var.f40466k, w1Var.f40459d, w1Var.u5, w1Var.f40467l, w1Var.s, this.r2, w1Var.s3, cVarX, o0Var7, o0Var8, o0Var9, o0Var10, this.t, this.x, this.u, w1Var.f40465j, this.w, w1Var.o9, w1Var.p9, w1Var.H5, m3Var.y2, this.s2, this.T, this.A, new o0(w1Var, m3Var, this, 57, i9)));
        this.q3 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.l3, this.x2, this.m3, m3Var.y2, 1));
        int i10 = 26;
        this.r3 = new o0(w1Var, m3Var, this, 59, i10);
        this.s3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.t, w1Var.r, w1Var.N, m3Var.o2, w1Var.f40466k, w1Var.f40459d, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.m3, new o0(w1Var, m3Var, this, 58, i10), 5));
        this.t3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.f40466k, w1Var.f40459d, w1Var.t, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.m3, new o0(w1Var, m3Var, this, 60, 26), 6));
        this.u3 = n0.m(w1Var, m3Var, this, 63);
        this.v3 = n0.m(w1Var, m3Var, this, 64);
        int i11 = 26;
        this.w3 = new o0(w1Var, m3Var, this, 62, i11);
        o0 o0Var11 = new o0(w1Var, m3Var, this, 61, i11);
        o0 o0Var12 = new o0(w1Var, m3Var, this, 65, i11);
        this.x3 = o0Var12;
        this.y3 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(w1Var.t, w1Var.r, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.G7, w1Var.Z, w1Var.K7, w1Var.L7, m3Var.o2, this.A1, w1Var.f40463h, this.m3, w1Var.s3, w1Var.f40465j, this.r3, o0Var11, o0Var12, 6));
        this.z3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(this.V1, w1Var.o, m3Var.o2, w1Var.r9, this.A1, this.r3, this.m3, w1Var.f40463h, this.x3, m3Var.S3, 4));
        this.A3 = dagger.internal.c.a(new in.swiggy.android.accounts.viewmodel.n(w1Var.t, w1Var.y9, w1Var.f40463h, this.V1, w1Var.o, m3Var.o2, this.A1, w1Var.K7, w1Var.L7, w1Var.x9, w1Var.r, w1Var.N, w1Var.Q, w1Var.f40459d, m3Var.n2, this.m3, this.y, w1Var.ab, this.A, new o0(w1Var, m3Var, this, 66, 26), 3));
        i();
        j();
        this.r4 = dagger.internal.b.b(this.q4);
        w1 w1Var2 = this.b;
        v1 v1Var28 = w1Var2.K7;
        v1 v1Var29 = w1Var2.L7;
        m3 m3Var2 = this.f39395c;
        this.s4 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(v1Var28, v1Var29, m3Var2.o2, w1Var2.N, 4));
        this.t4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(m3Var2.o2, w1Var2.N, w1Var2.r, 29));
        this.u4 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var2.K7, w1Var2.L7, m3Var2.o2, w1Var2.N, 3));
        dagger.internal.c cVarA3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var2.N, w1Var2.l3, w1Var2.K7, w1Var2.L7, w1Var2.r, w1Var2.t, m3Var2.o2, w1Var2.U7, 2));
        this.v4 = cVarA3;
        this.w4 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(cVarA3, w1Var2.Q, w1Var2.L7, w1Var2.K7, m3Var2.o2, w1Var2.N, w1Var2.t, w1Var2.u5, w1Var2.r, w1Var2.s, w1Var2.f40465j, 3));
        this.x4 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var2.K7, w1Var2.L7, w1Var2.t, w1Var2.r, w1Var2.f40459d, this.Z1, this.C2, 7));
        dagger.internal.a aVar9 = this.Z1;
        c3 c3Var = this.f39396d;
        int i12 = 26;
        dagger.internal.a.a(aVar9, new o0(w1Var2, m3Var2, c3Var, 4, i12));
        this.y4 = n0.m(w1Var2, m3Var2, c3Var, 83);
        this.z4 = n0.m(w1Var2, m3Var2, c3Var, 84);
        this.A4 = n0.m(w1Var2, m3Var2, c3Var, 85);
        this.B4 = n0.m(w1Var2, m3Var2, c3Var, 86);
        this.C4 = new dagger.internal.a();
        this.D4 = new o0(w1Var2, m3Var2, c3Var, 88, i12);
        this.E4 = new o0(w1Var2, m3Var2, c3Var, 89, i12);
        this.F4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.D4, m3Var2.o2, w1Var2.f40463h, w1Var2.Ja, this.E4, m3Var2.n2, dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var2.t, w1Var2.r, w1Var2.N, w1Var2.f40459d, w1Var2.E7, w1Var2.L7, w1Var2.o, w1Var2.K7, k0.p(w1Var2.r, w1Var2.f40467l))), this.C3, this.T, 5));
        int i13 = 26;
        this.G4 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.r, w1Var2.N, w1Var2.t, this.a2, this.C4, m3Var2.o2, this.C2, this.z, this.C3, new o0(w1Var2, m3Var2, c3Var, 87, i13), this.D4, w1Var2.E3, w1Var2.I, new o0(w1Var2, m3Var2, c3Var, 90, i13), w1Var2.Y, w1Var2.v, new o0(w1Var2, m3Var2, c3Var, 91, i13), new o0(w1Var2, m3Var2, c3Var, 92, i13), new o0(w1Var2, m3Var2, c3Var, 93, i13), this.H3, w1Var2.f40463h, 2));
        this.H4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var2.l3, w1Var2.U7, w1Var2.Ka, w1Var2.La, this.R2, m3Var2.o2, 0));
        h();
        int i14 = 26;
        this.b5 = dagger.internal.b.b(new o0(w1Var, m3Var, this, 112, i14));
        this.c5 = n0.m(w1Var, m3Var, this, 111);
        this.d5 = new o0(w1Var, m3Var, this, 110, i14);
        this.e5 = new o0(w1Var, m3Var, this, 113, i14);
        this.f5 = new o0(w1Var, m3Var, this, 0, i14);
        this.g5 = n0.m(w1Var, m3Var, this, Ed448PrivateKeyParameters.SIGNATURE_SIZE);
        this.h5 = n0.m(w1Var, m3Var, this, 115);
        this.i5 = new o0(w1Var, m3Var, this, 116, i14);
        this.j5 = new o0(w1Var, m3Var, this, 117, i14);
        this.k5 = n0.m(w1Var, m3Var, this, 119);
        this.l5 = n0.m(w1Var, m3Var, this, 118);
    }

    public static void b(c3 c3Var, in.swiggy.android.feature.collection.k0 k0Var) {
        w1 w1Var = c3Var.b;
        k0Var.f30499g = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
        w1Var.B();
        k0Var.f30500h = (in.swiggy.android.compass.defaulting.d) w1Var.x1.get();
        k0Var.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) w1Var.I5.get();
        k0Var.f30502j = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        k0Var.f30503k = (SharedPreferences) w1Var.f40459d.get();
        k0Var.f30504l = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        k0Var.f30505m = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        k0Var.n = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        k0Var.o = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        k0Var.p = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        k0Var.q = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        k0Var.r = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
        k0Var.s = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        k0Var.t = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
        k0Var.v = w1Var.u();
        k0Var.w = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        k0Var.x = (dagger.b) c3Var.f39397e.f27364a;
        m3 m3Var = c3Var.f39395c;
        k0Var.y = (in.swiggy.android.ratingkit.a) m3Var.r2.get();
        k0Var.z = (in.swiggy.android.lottieloader.k) w1Var.M2.get();
        k0Var.A = (dagger.b) c3Var.f39398f.f27364a;
        k0Var.B = (dagger.b) c3Var.f39399g.f27364a;
        k0Var.C = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        k0Var.D = (dagger.b) w1Var.F7.f27364a;
        k0Var.E = (dagger.b) c3Var.f39400h.f27364a;
        k0Var.F = (IFeatureFlags) w1Var.f40463h.get();
        k0Var.m2 = new in.swiggy.android.tejas.feature.landing.a(new in.swiggy.android.tejas.feature.landing.d(in.swiggy.android.config.e.l((Retrofit) w1Var.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get()), (in.swiggy.android.tejas.commons.transformers.c) m3Var.g2.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) m3Var.h2.get(), (in.swiggy.android.tejas.commons.transformers.c) m3Var.k2.get());
        k0Var.n2 = (in.swiggy.android.feature.landing.croutonbanner.b) w1Var.C9.get();
        k0Var.r2 = (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get();
        k0Var.s2 = (dagger.b) m3Var.z2.f27364a;
        k0Var.t2 = (dagger.b) c3Var.f39401i.f27364a;
        k0Var.u2 = (dagger.b) c3Var.f39403k.f27364a;
        k0Var.v2 = (in.swiggy.android.landingkit.b) w1Var.eb.get();
        k0Var.w2 = (IMroCartService) w1Var.p0.get();
        k0Var.x2 = dagger.internal.b.a(c3Var.Z1);
        k0Var.y2 = dagger.internal.b.a(c3Var.C4);
        k0Var.z2 = (io.reactivex.processors.b) c3Var.y.get();
        k0Var.B2 = (in.swiggy.android.discovery.timetracker.a) w1Var.oa.get();
        k0Var.C2 = (dagger.b) m3Var.C2.f27364a;
        k0Var.D2 = (in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c) c3Var.S4.get();
        k0Var.E2 = (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get();
        k0Var.F2 = (io.reactivex.processors.c) w1Var.X8.get();
        k0Var.H2 = dagger.internal.b.a(c3Var.U4);
        k0Var.I2 = (in.swiggy.android.dish.impl.a) c3Var.r2.get();
        k0Var.J2 = dagger.internal.b.a(c3Var.c2);
        k0Var.K2 = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
        k0Var.l4 = dagger.internal.b.a(c3Var.K4);
        k0Var.o4 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
        k0Var.p4 = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        k0Var.q4 = (in.swiggy.android.splashcommon.b) m3Var.C1.get();
        k0Var.r4 = new in.swiggy.android.apputils.usecase.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
        k0Var.s4 = (in.swiggy.android.fragments.p004dynamicwidget.k) w1Var.c8.get();
        k0Var.u4 = (in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a) c3Var.V4.get();
        dagger.internal.b.a(w1Var.jb);
        k0Var.v4 = dagger.internal.b.a(w1Var.kb);
        k0Var.w4 = (c) m3Var.v2.get();
        k0Var.y4 = dagger.internal.b.a(w1Var.ib);
        k0Var.z4 = dagger.internal.b.a(w1Var.hb);
        k0Var.A4 = dagger.internal.b.a(w1Var.gb);
        k0Var.B4 = (in.swiggy.android.swiggylocation.base.a) w1Var.f40468m.get();
        k0Var.L4 = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        k0Var.G2 = (in.swiggy.android.commonapp_kit.feature.header.location.a) c3Var.X4.get();
        k0Var.h5 = (in.swiggy.android.repositories.listing.d) w1Var.G7.get();
        k0Var.j5 = (in.swiggy.android.apputils.relevance.a) c3Var.Y4.get();
        k0Var.k5 = dagger.internal.b.a(c3Var.d5);
        k0Var.l5 = dagger.internal.b.a(c3Var.e5);
        k0Var.r5 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        k0Var.s5 = (in.swiggy.android.giftingCart.d) m3Var.V3.get();
        k0Var.t5 = dagger.internal.b.a(m3Var.c4);
        k0Var.u5 = (in.swiggy.android.apputils.c0) w1Var.s3.get();
        k0Var.v5 = new in.swiggy.android.dochatbot.databinding.b(dagger.internal.b.a(w1Var.f40464i));
        k0Var.w5 = (ICartServiceProvider) m3Var.w2.get();
        k0Var.x5 = (in.swiggy.android.repositories.cart.interfaces.f) w1Var.X1.get();
        k0Var.y5 = dagger.internal.b.a(m3Var.y2);
        k0Var.z5 = dagger.internal.b.a(w1Var.a2);
        k0Var.A5 = dagger.internal.b.a(w1Var.W1);
        k0Var.B5 = (in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get();
    }

    public static void c(c3 c3Var, in.swiggy.android.widget.item.meals.d dVar) {
        dVar.f74521e = c3Var.g();
        dVar.f74522f = (in.swiggy.android.dish.impl.a) c3Var.r2.get();
        w1 w1Var = c3Var.b;
        dVar.f74523g = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        dVar.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        dVar.f74525i = (IFeatureFlags) w1Var.f40463h.get();
        dVar.f74526j = (SharedPreferences) w1Var.f40459d.get();
        dVar.f74527k = (in.swiggy.android.apputils.c0) w1Var.s3.get();
        dVar.f74520d = (in.swiggy.android.dishkit.interfaces.a) c3Var.s2.get();
        dVar.f74528l = (in.swiggy.android.listingkit.handlers.c) c3Var.T.get();
    }

    public final in.swiggy.android.feature.listing.factories.c d() {
        in.swiggy.android.listingkit.interfaces.e eVar = (in.swiggy.android.listingkit.interfaces.e) this.F2.get();
        dagger.b bVar = (dagger.b) this.G2.f27364a;
        dagger.b bVar2 = (dagger.b) this.I2.f27364a;
        dagger.b bVar3 = (dagger.b) this.J2.f27364a;
        dagger.b bVar4 = (dagger.b) this.K2.f27364a;
        String str = (String) this.f39404l.get();
        w1 w1Var = this.b;
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.commonsui.view.fonts.d dVar = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        in.swiggy.android.mvvm.e eVar2 = (in.swiggy.android.mvvm.e) w1Var.G5.get();
        in.swiggy.android.mvvm.e eVar3 = (in.swiggy.android.mvvm.e) w1Var.G5.get();
        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        in.swiggy.android.repositories.interfaces.a aVar2 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        m3 m3Var = this.f39395c;
        in.swiggy.android.feature.listing.factories.c cVar2 = new in.swiggy.android.feature.listing.factories.c(eVar, bVar, bVar2, bVar3, bVar4, str, kVar, dVar, aVar, eVar2, eVar3, cVar, aVar2, (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) this.A1.get(), (String) this.n.get(), (String) this.L2.get(), (dagger.b) this.F3.f27364a, (dagger.b) this.G3.f27364a, (dagger.b) this.J3.f27364a, (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (MutableLiveData) this.V.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) this.D3.f27364a, (dagger.b) this.E3.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) this.K3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) this.L3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(g(), (dagger.b) this.M3.f27364a, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.C3.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.gridsectionfactory.view.a) this.a2.get(), dagger.internal.b.a(w1Var.E3), dagger.internal.b.a(w1Var.La), (SharedPreferences) w1Var.I.get())), ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) this.N3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) this.O3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) this.P3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) this.S3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) this.T3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) this.U3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (dagger.b) this.V3.f27364a, (dagger.b) this.W3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) this.X3.f27364a, (dagger.b) this.Y3.f27364a)), dagger.internal.b.a(this.Z3), (dagger.b) this.a4.f27364a, (dagger.b) this.b4.f27364a, (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) this.c4.f27364a)), new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), new in.swiggy.android.listingkit.utils.f(m()));
        cVar2.W = (in.swiggy.android.apputils.d0) w1Var.l3.get();
        return cVar2;
    }

    public final in.swiggy.android.dodineoutwidgets.factories.b e() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dodineoutwidgets.factories.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f39395c.o2.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), new in.swiggy.android.web.intentChooser.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())), (String) this.f39404l.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get());
    }

    public final in.swiggy.android.dodineoutwidgets.factories.p f() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dodineoutwidgets.factories.p((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f39395c.o2.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), new in.swiggy.android.web.intentChooser.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())));
    }

    public final in.swiggy.android.dynamicwidget.common.theme.d g() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
    }

    public final void h() {
        w1 w1Var = this.b;
        m3 m3Var = this.f39395c;
        c3 c3Var = this.f39396d;
        this.I4 = dagger.internal.b.b(new o0(w1Var, m3Var, c3Var, 95, 26));
        this.J4 = n0.m(w1Var, m3Var, c3Var, 96);
        this.K4 = n0.m(w1Var, m3Var, c3Var, 94);
        int i2 = 26;
        this.L4 = new o0(w1Var, m3Var, c3Var, 97, i2);
        this.M4 = in.swiggy.android.compose.screen.host.o6.i(w1Var.N, w1Var.K7, w1Var.L7);
        this.N4 = k0.n(w1Var.r, w1Var.f40463h);
        dagger.internal.c cVarG = in.swiggy.android.compose.screen.host.o6.g(w1Var.N, w1Var.Y, w1Var.K7, w1Var.L7);
        o0 o0Var = new o0(w1Var, m3Var, c3Var, 98, i2);
        this.O4 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(w1Var.K7, w1Var.L7, w1Var.E3, w1Var.f40459d, w1Var.La, w1Var.I, this.C3, this.L4, w1Var.Y, w1Var.H7, w1Var.f40465j, this.I3, this.m3, this.M4, this.N4, cVarG, w1Var.t, o0Var, w1Var.f40463h, this.T, this.H2, 3));
        this.P4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(new o0(w1Var, m3Var, c3Var, 99, 26), w1Var.f40463h, 27));
        dagger.internal.c cVarA = k0.a(w1Var.N);
        this.Q4 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(w1Var.N, m3Var.o2, w1Var.u5, w1Var.s, w1Var.K7, w1Var.L7, w1Var.f40459d, w1Var.l3, this.A, w1Var.Y, this.P4, cVarA, w1Var.f40463h, this.H2, 4));
        int i3 = 26;
        dagger.internal.a.a(this.C4, dagger.internal.b.b(new o0(w1Var, m3Var, c3Var, 82, i3)));
        this.R4 = n0.m(w1Var, m3Var, c3Var, 101);
        this.S4 = n0.m(w1Var, m3Var, c3Var, 100);
        this.T4 = dagger.internal.b.b(new o0(w1Var, m3Var, c3Var, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE, i3));
        this.U4 = new o0(w1Var, m3Var, c3Var, 102, i3);
        this.V4 = new o0(w1Var, m3Var, c3Var, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE, i3);
        this.W4 = n0.m(w1Var, m3Var, c3Var, PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE);
        this.X4 = n0.m(w1Var, m3Var, c3Var, PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE);
        this.Y4 = new o0(w1Var, m3Var, c3Var, PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE, i3);
        this.Z4 = n0.m(w1Var, m3Var, c3Var, 109);
        this.a5 = n0.m(w1Var, m3Var, c3Var, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE);
    }

    public final void i() {
        w1 w1Var = this.b;
        m3 m3Var = this.f39395c;
        c3 c3Var = this.f39396d;
        this.B3 = new o0(w1Var, m3Var, c3Var, 68, 26);
        int i2 = 26;
        this.C3 = new o0(w1Var, m3Var, c3Var, 67, i2);
        o0 o0Var = new o0(w1Var, m3Var, c3Var, 50, i2);
        this.D3 = dagger.internal.c.a(new in.swiggy.android.mxn.grid.basevm.g(this.M2, this.N2, this.E, this.O2, this.P2, this.T2, this.W2, this.X2, this.Y2, this.Z2, this.a3, this.b3, w1Var.f40459d, w1Var.f40465j, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.Ta, w1Var.f40466k, this.e3, w1Var.E3, this.f3, this.h3, m3Var.o2, w1Var.I, w1Var.f40463h, this.V2, o0Var, w1Var.l3, this.T, w1Var.H7));
        dagger.internal.c cVarH = com.swiggy.assure.v1.x0.h(this.C0);
        this.E3 = cVarH;
        this.F3 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(w1Var.G5, w1Var.N, w1Var.Qa, w1Var.s, w1Var.f40467l, w1Var.u5, this.A1, this.G2, m3Var.o2, m3Var.n2, this.D3, cVarH, w1Var.f40463h, w1Var.r, w1Var.t));
        this.G3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.C0, this.C2, m3Var.S3, this.T, w1Var.L9, 12));
        dagger.internal.c cVarA = dagger.internal.c.a(dagger.internal.d.a());
        int i3 = 26;
        o0 o0Var2 = new o0(w1Var, m3Var, c3Var, 69, i3);
        this.H3 = o0Var2;
        o0 o0Var3 = new o0(w1Var, m3Var, c3Var, 70, i3);
        this.I3 = o0Var3;
        this.J3 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.D3, cVarA, w1Var.q9, w1Var.U7, w1Var.f40463h, w1Var.W7, w1Var.L7, w1Var.K7, w1Var.f40467l, w1Var.La, w1Var.s, w1Var.Qa, w1Var.s3, w1Var.f40465j, o0Var2, o0Var3, w1Var.Y, this.C2, this.T, this.H2, m3Var.S3, 1));
        this.K3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, this.a2, w1Var.N, w1Var.r, m3Var.o2, w1Var.H7, w1Var.K7, w1Var.Ca, w1Var.f40463h, this.C3, w1Var.I, w1Var.La, this.T, 1));
        o0 o0Var4 = new o0(w1Var, m3Var, c3Var, 71, 26);
        this.L3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, w1Var.K7, w1Var.N, m3Var.o2, w1Var.I, w1Var.Y, w1Var.La, w1Var.t, this.C3, this.a2, o0Var4, this.T, this.H2, 2));
        dagger.internal.a aVar = w1Var.N;
        v1 v1Var = w1Var.r;
        this.M3 = in.swiggy.android.compose.screen.host.o6.e(aVar, this.z, this.H2, this.T, v1Var);
        this.N3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.K7, w1Var.t, m3Var.o2, w1Var.E3, w1Var.I, w1Var.N, w1Var.H7, this.C3, this.a2, w1Var.f40463h, this.T, this.H2, 3));
        v1 v1Var2 = w1Var.K7;
        this.O3 = com.swiggy.assure.v1.x0.f(w1Var.N, w1Var.t, w1Var.H7, v1Var2);
        v1 v1Var3 = w1Var.K7;
        this.P3 = in.swiggy.android.compose.screen.host.o6.f(w1Var.N, w1Var.t, m3Var.o2, v1Var3, w1Var.r);
        int i4 = 26;
        o0 o0Var5 = new o0(w1Var, m3Var, c3Var, 72, i4);
        this.Q3 = o0Var5;
        o0 o0Var6 = new o0(w1Var, m3Var, c3Var, 73, i4);
        this.R3 = o0Var6;
        this.S3 = com.swiggy.assure.v1.x0.g(dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(o0Var5, o0Var6, w1Var.r, 18)), w1Var.r);
        this.T3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(this.Q3, this.R3, w1Var.N, 17));
        this.U3 = in.swiggy.android.compose.screen.host.o6.d(w1Var.N);
        this.V3 = in.swiggy.android.compose.screen.host.o6.l(m3Var.o2);
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        CollectionFragment collectionFragment = (CollectionFragment) obj;
        m3 m3Var = this.f39395c;
        collectionFragment.O = (dagger.android.c) m3Var.C0.get();
        collectionFragment.Q = this.f5;
        w1 w1Var = this.b;
        collectionFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        collectionFragment.Y = dagger.internal.b.a(w1Var.E2);
        collectionFragment.c1 = (in.swiggy.android.discovery.services.a) this.g5.get();
        collectionFragment.e1 = (in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get();
        collectionFragment.g1 = (in.swiggy.android.fragmentservices.impl.e) this.h5.get();
        collectionFragment.p1 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
        collectionFragment.x1 = (in.swiggy.android.discovery.contextualtrigger.triggers.l) w1Var.X9.get();
        collectionFragment.y1 = dagger.internal.b.a(this.i5);
        collectionFragment.A1 = (in.swiggy.android.searchresults.f) this.j5.get();
        collectionFragment.C1 = dagger.internal.b.a(w1Var.G);
        collectionFragment.T1 = dagger.internal.b.a(w1Var.r9);
        collectionFragment.U1 = dagger.internal.b.a(m3Var.y2);
        collectionFragment.V1 = Optional.of(new in.swiggy.android.floatingcta.i());
        collectionFragment.W1 = (in.swiggy.android.foodcart.overlay.a) w1Var.nb.get();
        collectionFragment.X1 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        collectionFragment.Y1 = (in.swiggy.android.navigation.a) m3Var.L3.get();
        collectionFragment.Z1 = dagger.internal.b.a(w1Var.f40461f);
        collectionFragment.a2 = new in.swiggy.android.partialcart.o((in.swiggy.android.repositories.cart.interfaces.f) w1Var.X1.get(), (ICartServiceProvider) m3Var.w2.get(), (IMroCartService) w1Var.p0.get());
        collectionFragment.b2 = (ICartPageLifecycleObserver) w1Var.ob.get();
        collectionFragment.c2 = dagger.internal.b.a(w1Var.l3);
        collectionFragment.C0 = (in.swiggy.android.feature.landing.service.g) this.l5.get();
    }

    public final void j() {
        m3 m3Var = this.f39395c;
        this.W3 = in.swiggy.android.compose.screen.host.o6.l(m3Var.o2);
        w1 w1Var = this.b;
        int i2 = 8;
        this.X3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, m3Var.n2, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, i2));
        this.Y3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, m3Var.n2, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, i2));
        c3 c3Var = this.f39396d;
        this.Z3 = new o0(w1Var, m3Var, c3Var, 74, 26);
        this.a4 = dagger.internal.c.a(dagger.internal.d.a());
        this.b4 = com.swiggy.assure.v1.x0.i(w1Var.r, w1Var.N, this.T);
        this.c4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.K7, w1Var.E3, w1Var.N, m3Var.o2, w1Var.I, this.T, 9));
        this.d4 = n0.m(w1Var, m3Var, c3Var, 41);
        this.e4 = n0.m(w1Var, m3Var, c3Var, 76);
        this.f4 = n0.m(w1Var, m3Var, c3Var, 77);
        this.g4 = dagger.internal.c.a(dagger.internal.d.a());
        this.h4 = dagger.internal.c.a(dagger.internal.d.a());
        this.i4 = dagger.internal.c.a(dagger.internal.d.a());
        this.j4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, w1Var.N, w1Var.r, m3Var.o2, w1Var.f40463h, this.A, 17));
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.t, w1Var.f40463h, w1Var.r, w1Var.H5, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.s, w1Var.f40467l, w1Var.o, 0));
        dagger.internal.e eVar = w1Var.t;
        dagger.internal.a aVar = w1Var.N;
        dagger.internal.e eVar2 = m3Var.y2;
        dagger.internal.e eVar3 = m3Var.o2;
        v1 v1Var = w1Var.r;
        this.k4 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(eVar, aVar, cVarA, eVar2, eVar3, v1Var, m3Var.w2, w1Var.f40466k, w1Var.f40459d, w1Var.f40463h, w1Var.H5, v1Var, w1Var.L7, w1Var.K7, w1Var.s, w1Var.f40467l, this.A, this.s2, 0));
        this.l4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.r, w1Var.t, this.r2, w1Var.f40459d, w1Var.N, w1Var.f40467l, w1Var.s, w1Var.f40463h, w1Var.o, 0));
        this.m4 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(w1Var.r, w1Var.t, w1Var.p0, w1Var.N, m3Var.W3, 8));
        int i3 = 26;
        o0 o0Var = new o0(w1Var, m3Var, c3Var, 78, i3);
        o0 o0Var2 = new o0(w1Var, m3Var, c3Var, 79, i3);
        this.n4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(m3Var.o2, m3Var.W3, o0Var, this.n3, w1Var.I5, w1Var.f40463h, w1Var.K7, w1Var.L7, w1Var.f40467l, w1Var.s, o0Var2, w1Var.s3, this.A, this.T, this.s2, 0));
        this.o4 = new o0(w1Var, m3Var, c3Var, 80, 26);
        dagger.internal.e eVarM = n0.m(w1Var, m3Var, c3Var, 81);
        this.p4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.r, w1Var.t, w1Var.f40459d, w1Var.H5, w1Var.N, w1Var.u5, w1Var.o, w1Var.f40466k, this.r2, this.V1, this.o4, this.A, eVarM, 0));
        this.q4 = new o0(w1Var, m3Var, c3Var, 75, 26);
    }

    public final void k(in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar) {
        w1 w1Var = this.b;
        bVar.f69362c = dagger.internal.b.a(w1Var.L7);
        bVar.f69363d = dagger.internal.b.a(w1Var.K7);
        bVar.f69364e = dagger.internal.b.a(w1Var.E3);
        bVar.f69365f = dagger.internal.b.a(this.f39395c.o2);
        bVar.f69366g = dagger.internal.b.a(w1Var.I);
        bVar.f69368i = dagger.internal.b.a(w1Var.N);
        bVar.f69369j = dagger.internal.b.a(w1Var.Y);
    }

    public final void l(in.swiggy.android.widget.grid.rxcards.factory.b bVar) {
        w1 w1Var = this.b;
        bVar.f72945g = dagger.internal.b.a(this.r3);
        bVar.f72946h = new in.swiggy.android.mxn.feature.dynamicwidget.g((in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.dynamicwidget.common.d) this.s.get(), (in.swiggy.android.dynamicwidget.common.b) this.t.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) this.x.get(), (in.swiggy.android.tejas.feature.dynamicwidget.network.a) this.u.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.mxn.feature.dynamicwidget.h) this.w.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) this.f39395c.o2.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) w1Var.o9.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) w1Var.p9.get(), (IFeatureFlags) w1Var.f40463h.get());
    }

    public final in.swiggy.android.listingkit.utils.h m() {
        return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final Map n() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(18);
        in.swiggy.android.dovoucher.factory.a aVar = new in.swiggy.android.dovoucher.factory.a(0);
        aVar.b = (dagger.b) this.l3.f27364a;
        in.swiggy.android.widget.griddishfirst.b bVarN = in.swiggy.android.compose.screen.host.o6.n(n0VarA, GridSkuCollectionsSection.class, aVar);
        bVarN.f73057c = (dagger.b) this.p3.f27364a;
        w1 w1Var = this.b;
        bVarN.f73058d = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        bVarN.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        n0VarA.b(GridDishFirstSection.class, bVarN);
        in.swiggy.android.widget.grid.meals.b bVar = new in.swiggy.android.widget.grid.meals.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
        bVar.f72382c = (dagger.b) this.q3.f27364a;
        in.swiggy.android.dovoucher.factory.a aVarV = l0.v(n0VarA, GridMealsSection.class, bVar);
        aVarV.b = (dagger.b) this.s3.f27364a;
        in.swiggy.android.widget.grid.rxcards.similar.a aVarW = l0.w(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.restaurants.a.class, aVarV);
        aVarW.b = (dagger.b) this.t3.f27364a;
        aVarW.f73018c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarW.f73019d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarW.f73020e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        in.swiggy.android.widget.grid.rxcards.favourite.a aVarA = m0.A(n0VarA, GridSimilarRestaurantSection.class, aVarW);
        aVarA.f72949a = (dagger.b) this.y3.f27364a;
        aVarA.b = (dagger.b) this.z3.f27364a;
        aVarA.f72950c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarA.f72951d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarA.f72952e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVarA.f72953f = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        aVarA.f72954g = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVarA.f72955h = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVarA.f72956i = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        aVarA.f72957j = (SharedPreferences) w1Var.f40459d.get();
        in.swiggy.android.dovoucher.factory.a aVarJ = com.swiggy.assure.v1.x0.j(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class, aVarA);
        aVarJ.b = (dagger.b) this.A3.f27364a;
        n0VarA.b(GridGenericDinersoneRestaurantSection.class, aVarJ);
        n0VarA.b(in.swiggy.android.tejas.commons.instamart.grid.models.a.class, new in.swiggy.android.widget.grid.meals.b(da.c(w1Var), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.C3.get()));
        n0VarA.b(GridCategoryCollectionSection.class, new in.swiggy.android.widget.instamart.grid.factory.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.C3.get()));
        n0VarA.b(CompositeCardSection.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.C3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), da.c(w1Var)));
        n0VarA.b(in.swiggy.android.tejas.im.multicategory.models.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.C3.get(), 0));
        m3 m3Var = this.f39395c;
        n0VarA.b(in.swiggy.android.tejas.im.topPicks.c.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.C3.get(), m()));
        n0VarA.b(in.swiggy.android.tejas.im.valuePerception.a.class, new in.swiggy.android.widget.instamart.grid.factory.d((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), w1Var.n0(), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.C3.get(), m()));
        n0VarA.b(in.swiggy.android.tejas.im.prebook.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.C3.get(), 1));
        n0VarA.b(in.swiggy.android.tejas.im.reels.models.b.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.component.reels.c) w1Var.bb.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.C3.get(), (in.swiggy.android.instamart.repository.d) w1Var.cb.get()));
        n0VarA.b(in.swiggy.android.tejas.im.dynamicItemCard.a.class, new in.swiggy.android.widget.grid.rxcards.similar.a(g(), da.c(w1Var), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.C3.get(), (dagger.b) this.z.f27364a));
        n0VarA.b(in.swiggy.android.feature.home.bookinghud.b.class, new in.swiggy.android.feature.home.bookinghud.e());
        n0VarA.b(DineoutRestaurantSection.class, new in.swiggy.android.dodineoutwidgets.factories.l((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), new in.swiggy.android.web.intentChooser.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())), (in.swiggy.android.apputils.d0) w1Var.l3.get()));
        return n0VarA.a();
    }

    public final Map o() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(17);
        n0VarA.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
        n0VarA.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
        n0VarA.b(in.swiggy.android.dodineoutwidgets.di.a.class, in.swiggy.android.dagger.gifting.a.e());
        n0VarA.b(x6.class, i9.g());
        return n0VarA.a();
    }

    public final ImmutableMap p() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(9);
        dagger.b bVar = (dagger.b) this.s4.f27364a;
        dagger.internal.e eVar = this.f39404l;
        n0VarA.b(TextBannerEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a(bVar, (String) eVar.get(), 2));
        n0VarA.b(DinersoneRestaurantEntity.class, new in.swiggy.android.widget_item_ticket_info.factories.b((dagger.b) this.t4.f27364a, (String) eVar.get(), (in.swiggy.android.listingkit.interfaces.e) this.o.get()));
        dagger.b bVar2 = (dagger.b) this.u4.f27364a;
        w1 w1Var = this.b;
        n0VarA.b(in.swiggy.android.tejas.feature.floatingprogressbutton.model.c.class, new in.swiggy.android.widget_item_floating_progress_button.factories.a(bVar2, (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (String) eVar.get()));
        n0VarA.b(BookingDataEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) this.w4.f27364a, (String) eVar.get(), 0));
        n0VarA.b(in.swiggy.android.tejas.feature.container.model.a.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) this.x4.f27364a, (String) eVar.get(), 1));
        n0VarA.b(EntityTileListingCardEntity.class, new in.swiggy.android.widget_item_entity_tile.factories.b((in.swiggy.android.apputils.d0) w1Var.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) this.B.f27364a, (dagger.b) this.D.f27364a, (dagger.b) this.C.f27364a, (String) eVar.get()));
        n0VarA.b(DineoutRestaurantBigTileEntity.class, e());
        n0VarA.b(DineoutRestaurantCollectionEntity.class, new in.swiggy.android.dodineoutwidgets.factories.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f39395c.o2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), e(), f()));
        n0VarA.b(DineoutRestaurantSmallTileEntity.class, f());
        return n0VarA.a();
    }

    public final ImmutableMap q() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(10);
        k0.r(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST);
        k0.r(n0VarA, WidgetType.WIDGET_TYPE_DIGITAL_MENU);
        k0.B(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT);
        in.swiggy.android.compose.screen.host.o6.u(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED);
        in.swiggy.android.compose.screen.host.o6.C(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE);
        in.swiggy.android.compose.screen.host.o6.B(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT);
        k0.D(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING);
        in.swiggy.android.compose.screen.host.o6.D(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2);
        k0.D(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD);
        return in.swiggy.android.compose.screen.host.o6.c(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2);
    }

    public final in.swiggy.android.discovery.models.d r() {
        return in.swiggy.android.feature.collection.module.a.n((IFeatureFlags) this.b.f40463h.get());
    }

    public final in.swiggy.android.itemcollection.quicks.analytics.a s() {
        return new in.swiggy.android.itemcollection.quicks.analytics.a((String) this.f39404l.get(), dagger.internal.b.a(this.b.N), (String) this.f39404l.get());
    }

    public final in.swiggy.android.mxn.feature.reels.analytics.b t() {
        return new in.swiggy.android.mxn.feature.reels.analytics.b((in.swiggy.android.analytics.interfaces.a) this.b.N.get(), (String) this.f39404l.get());
    }

    public final in.swiggy.android.tejas.feature.relevance.c u() {
        w1 w1Var = this.b;
        return new in.swiggy.android.tejas.feature.relevance.c(in.swiggy.android.launchApi.aggregated.b.A((Retrofit) w1Var.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
    }

    public final in.swiggy.android.widget.grid.rxcards.items.factories.b v() {
        in.swiggy.android.widget.grid.rxcards.items.factories.b bVar = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar = (in.swiggy.android.widget.grid.rxcards.dependencies.a) this.r3.get();
        aVar.getClass();
        bVar.b = aVar;
        return bVar;
    }

    public final in.swiggy.android.widget.grid.rxcards.items.factories.b w() {
        in.swiggy.android.widget.grid.rxcards.items.factories.b bVar = new in.swiggy.android.widget.grid.rxcards.items.factories.b(1);
        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar = (in.swiggy.android.widget.grid.rxcards.dependencies.a) this.r3.get();
        aVar.getClass();
        bVar.b = aVar;
        return bVar;
    }

    public final Set x() {
        in.swiggy.android.viewmodelfactoryutils.e eVar = (in.swiggy.android.viewmodelfactoryutils.e) this.E2.get();
        in.swiggy.android.viewmodelfactoryutils.e eVar2 = (in.swiggy.android.viewmodelfactoryutils.e) this.d4.get();
        in.swiggy.android.viewmodelfactoryutils.e eVar3 = (in.swiggy.android.viewmodelfactoryutils.e) this.r4.get();
        in.swiggy.android.widget.grid.rxcards.factory.b bVar = new in.swiggy.android.widget.grid.rxcards.factory.b((in.swiggy.android.listingkit.interfaces.e) this.u3.get(), (in.swiggy.android.listingkit.interfaces.e) this.v3.get(), (in.swiggy.android.listingkit.handlers.c) this.T.get(), (String) this.f39404l.get(), (io.reactivex.internal.disposables.a) this.A1.get(), ((Boolean) this.f39395c.S3.get()).booleanValue(), (IFeatureFlags) this.b.f40463h.get());
        l(bVar);
        return ImmutableSet.s(eVar, eVar2, eVar3, bVar);
    }

    public final Set y() {
        return ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]);
    }

    public final in.swiggy.android.feature.listing.factories.f z() {
        in.swiggy.android.listingkit.interfaces.e eVar = (in.swiggy.android.listingkit.interfaces.e) this.o.get();
        in.swiggy.android.listingkit.interfaces.e eVar2 = (in.swiggy.android.listingkit.interfaces.e) this.p.get();
        in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) this.f39395c.o2.get();
        w1 w1Var = this.b;
        in.swiggy.android.feature.listing.factories.f fVar = new in.swiggy.android.feature.listing.factories.f(eVar, eVar2, kVar, (in.swiggy.android.mvvm.e) w1Var.G5.get(), dagger.internal.b.a(w1Var.H7), dagger.internal.b.a(w1Var.Y), (String) this.f39404l.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) this.q.f27364a, (dagger.b) this.E.f27364a, (dagger.b) this.D.f27364a, (dagger.b) this.F.f27364a, (dagger.b) this.G.f27364a, (dagger.b) this.I.f27364a, (dagger.b) this.J.f27364a, (dagger.b) this.K.f27364a, (dagger.b) this.X.f27364a, (dagger.b) this.Y.f27364a, (dagger.b) this.Z.f27364a, (dagger.b) this.c0.f27364a, (dagger.b) this.p0.f27364a, (dagger.b) this.A0.f27364a, (dagger.b) this.c1.f27364a, (dagger.b) this.e1.f27364a, (dagger.b) this.g1.f27364a, (dagger.b) this.p1.f27364a, (dagger.b) this.x1.f27364a, (dagger.b) this.y1.f27364a, (dagger.b) this.C1.f27364a, (dagger.b) this.T1.f27364a, (dagger.b) this.U1.f27364a, (dagger.b) this.W1.f27364a, (dagger.b) this.X1.f27364a, (dagger.b) this.Y1.f27364a, (dagger.b) this.d2.f27364a, (dagger.b) this.e2.f27364a, (dagger.b) this.f2.f27364a, (dagger.b) this.g2.f27364a, (dagger.b) this.h2.f27364a, (dagger.b) this.i2.f27364a, (dagger.b) this.j2.f27364a, (dagger.b) this.k2.f27364a, (dagger.b) this.l2.f27364a, (dagger.b) this.p2.f27364a, (dagger.b) this.u2.f27364a, (dagger.b) this.v2.f27364a, (dagger.b) this.w2.f27364a, dagger.internal.b.a(w1Var.U7), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (dagger.b) this.y2.f27364a, (dagger.b) this.z2.f27364a, (dagger.b) this.A2.f27364a, (dagger.b) this.B2.f27364a);
        fVar.f0 = (in.swiggy.android.mxn.grid.nativemxn.j) this.C2.get();
        fVar.d0 = (in.swiggy.android.listingkit.handlers.a) this.A.get();
        fVar.e0 = (in.swiggy.android.listingkit.handlers.c) this.T.get();
        return fVar;
    }
}
