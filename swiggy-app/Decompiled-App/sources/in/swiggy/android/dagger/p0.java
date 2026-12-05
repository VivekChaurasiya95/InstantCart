package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import androidx.lifecycle.MutableLiveData;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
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
public final class p0 implements dagger.android.b {
    public final o0 A;
    public final dagger.internal.c A0;
    public final dagger.internal.c A1;
    public final dagger.internal.c A2;
    public final o0 A3;
    public dagger.internal.c A4;
    public final o0 B;
    public final dagger.internal.c B2;
    public final o0 B3;
    public dagger.internal.c B4;
    public final o0 C;
    public final dagger.internal.c C0;
    public final dagger.internal.c C1;
    public final dagger.internal.c C2;
    public final o0 C3;
    public dagger.internal.c C4;
    public final dagger.internal.e D;
    public final o0 D2;
    public dagger.internal.c D3;
    public dagger.internal.e D4;
    public final dagger.internal.c E;
    public final dagger.internal.c E2;
    public dagger.internal.c E3;
    public dagger.internal.e E4;
    public final dagger.internal.e F;
    public final dagger.internal.c F2;
    public dagger.internal.c F3;
    public dagger.internal.e F4;
    public final dagger.internal.c G;
    public final dagger.internal.c G2;
    public o0 G3;
    public dagger.internal.e G4;
    public final dagger.internal.c H;
    public final dagger.internal.c H2;
    public o0 H3;
    public dagger.internal.a H4;
    public final dagger.internal.c I;
    public final o0 I2;
    public dagger.internal.c I3;
    public o0 I4;
    public final dagger.internal.c J;
    public final dagger.internal.e J2;
    public dagger.internal.c J3;
    public dagger.internal.e J4;
    public final dagger.internal.c K;
    public final dagger.internal.e K2;
    public dagger.internal.c K3;
    public dagger.internal.e K4;
    public final dagger.internal.c L;
    public final dagger.internal.e L2;
    public dagger.internal.c L3;
    public o0 L4;
    public final dagger.internal.e M;
    public final dagger.internal.c M2;
    public o0 M3;
    public o0 M4;
    public final dagger.internal.c N;
    public final dagger.internal.e N2;
    public o0 N3;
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
    public dagger.internal.c Q3;
    public dagger.internal.e Q4;
    public final dagger.internal.c R;
    public final dagger.internal.e R2;
    public dagger.internal.c R3;
    public dagger.internal.e R4;
    public final dagger.internal.c S;
    public final dagger.internal.c S2;
    public dagger.internal.c S3;
    public dagger.internal.e S4;
    public final dagger.internal.c T;
    public final dagger.internal.c T1;
    public final dagger.internal.c T2;
    public dagger.internal.c T3;
    public o0 T4;
    public final dagger.internal.c U;
    public final dagger.internal.c U1;
    public final dagger.internal.c U2;
    public dagger.internal.c U3;
    public dagger.internal.c U4;
    public final dagger.internal.c V;
    public final dagger.internal.c V1;
    public final dagger.internal.c V2;
    public o0 V3;
    public dagger.internal.c V4;
    public final dagger.internal.c W;
    public final dagger.internal.e W1;
    public final dagger.internal.c W2;
    public o0 W3;
    public dagger.internal.c W4;
    public final dagger.internal.c X;
    public final dagger.internal.c X1;
    public final o0 X2;
    public dagger.internal.c X3;
    public dagger.internal.c X4;
    public final dagger.internal.e Y;
    public final dagger.internal.c Y1;
    public final dagger.internal.c Y2;
    public dagger.internal.c Y3;
    public dagger.internal.c Y4;
    public final dagger.internal.e Z;
    public final dagger.internal.c Z1;
    public final dagger.internal.c Z2;
    public dagger.internal.c Z3;
    public dagger.internal.e Z4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CollectionFragment f40088a;
    public final o0 a2;
    public final dagger.internal.c a3;
    public dagger.internal.c a4;
    public dagger.internal.e a5;
    public final w1 b;
    public final dagger.internal.c b2;
    public final dagger.internal.c b3;
    public dagger.internal.c b4;
    public dagger.internal.e b5;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g1 f40089c;
    public final dagger.internal.e c0;
    public final dagger.internal.c c1;
    public final dagger.internal.c c2;
    public final dagger.internal.c c3;
    public dagger.internal.c c4;
    public final o0 c5;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p0 f40090d = this;
    public final dagger.internal.c d2;
    public final dagger.internal.c d3;
    public dagger.internal.c d4;
    public final o0 d5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.c f40091e;
    public final dagger.internal.c e1;
    public final dagger.internal.a e2;
    public final dagger.internal.c e3;
    public dagger.internal.c e4;
    public final dagger.internal.e e5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o0 f40092f;
    public final o0 f2;
    public final dagger.internal.c f3;
    public o0 f4;
    public final dagger.internal.e f5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.c f40093g;
    public final dagger.internal.c g1;
    public final o0 g2;
    public final dagger.internal.c g3;
    public dagger.internal.c g4;
    public final o0 g5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.c f40094h;
    public final o0 h2;
    public final dagger.internal.c h3;
    public dagger.internal.c h4;
    public final dagger.internal.e h5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.c f40095i;
    public final dagger.internal.c i2;
    public final dagger.internal.e i3;
    public dagger.internal.c i4;
    public final dagger.internal.e i5;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f40096j;
    public final dagger.internal.c j2;
    public final dagger.internal.e j3;
    public dagger.internal.e j4;
    public final dagger.internal.e j5;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f40097k;
    public final dagger.internal.c k2;
    public final dagger.internal.c k3;
    public dagger.internal.e k4;
    public final dagger.internal.e k5;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f40098l;
    public final dagger.internal.c l2;
    public final dagger.internal.c l3;
    public dagger.internal.e l4;
    public final o0 l5;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.c f40099m;
    public final dagger.internal.c m2;
    public final o0 m3;
    public dagger.internal.c m4;
    public final o0 m5;
    public final dagger.internal.c n;
    public final o0 n2;
    public final dagger.internal.c n3;
    public dagger.internal.c n4;
    public final o0 n5;
    public final o0 o;
    public final dagger.internal.c o2;
    public final dagger.internal.c o3;
    public dagger.internal.c o4;
    public final dagger.internal.e o5;
    public final dagger.internal.c p;
    public final dagger.internal.c p0;
    public final dagger.internal.c p1;
    public final dagger.internal.c p2;
    public final dagger.internal.c p3;
    public dagger.internal.c p4;
    public final dagger.internal.e p5;
    public final dagger.internal.e q;
    public final dagger.internal.c q2;
    public final dagger.internal.c q3;
    public dagger.internal.c q4;
    public final o0 q5;
    public final dagger.internal.e r;
    public final dagger.internal.c r2;
    public final o0 r3;
    public dagger.internal.c r4;
    public final o0 r5;
    public final dagger.internal.e s;
    public final dagger.internal.c s2;
    public final o0 s3;
    public dagger.internal.c s4;
    public final dagger.internal.e s5;
    public final dagger.internal.e t;
    public final dagger.internal.e t2;
    public final dagger.internal.c t3;
    public dagger.internal.c t4;
    public final dagger.internal.e t5;
    public final dagger.internal.e u;
    public final o0 u2;
    public final dagger.internal.c u3;
    public o0 u4;
    public final dagger.internal.c v;
    public final dagger.internal.c v2;
    public final o0 v3;
    public dagger.internal.c v4;
    public final o0 w;
    public final o0 w2;
    public final dagger.internal.c w3;
    public dagger.internal.e w4;
    public final o0 x;
    public final dagger.internal.e x1;
    public final dagger.internal.e x2;
    public final dagger.internal.c x3;
    public dagger.internal.c x4;
    public final o0 y;
    public final dagger.internal.c y1;
    public final dagger.internal.e y2;
    public final dagger.internal.e y3;
    public dagger.internal.c y4;
    public final o0 z;
    public final dagger.internal.c z2;
    public final dagger.internal.e z3;
    public dagger.internal.c z4;

    public p0(w1 w1Var, g1 g1Var, CollectionFragment collectionFragment) {
        this.b = w1Var;
        this.f40089c = g1Var;
        this.f40088a = collectionFragment;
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
        this.f40091e = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(eVar, v1Var, eVar2, v1Var2, eVar3, eVar4, eVar5, v1Var3, v1Var3, aVar, eVar6, eVar6, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, w1Var.L, w1Var.x5, w1Var.g1, w1Var.H5, w1Var.J7, w1Var.y1, w1Var.Y1, 2));
        this.f40092f = new o0(w1Var, g1Var, this, 1, 0);
        v1 v1Var4 = w1Var.r;
        this.f40093g = l0.B(w1Var.t, w1Var.f40463h, v1Var4, w1Var.f40467l);
        this.f40094h = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.v8, 19));
        this.f40095i = dagger.internal.c.a(new in.swiggy.android.feature.featureFlags.v2.usecase.c(w1Var.f40465j, w1Var.t));
        int i2 = 0;
        this.f40096j = dagger.internal.f.a(new o0(w1Var, g1Var, this, 2, i2));
        this.f40097k = dagger.internal.f.a(new o0(w1Var, g1Var, this, 3, i2));
        this.f40098l = dagger.internal.f.a(new o0(w1Var, g1Var, this, 4, i2));
        this.f40099m = dagger.internal.c.a(new in.swiggy.android.feature.landing.viewmodel.l0(w1Var.r, w1Var.p0, g1Var.T, w1Var.N, w1Var.f40467l, g1Var.X, w1Var.t, w1Var.f40466k, w1Var.f40459d, w1Var.H5, w1Var.J6, w1Var.u9, w1Var.s, w1Var.G5, g1Var.e1, w1Var.f40463h, g1Var.c1, w1Var.o, w1Var.L7, w1Var.K7, w1Var.v9, 0));
        this.n = dagger.internal.c.a(new in.swiggy.android.accounts.servicelines.t(w1Var.N, g1Var.X, dagger.internal.c.a(dagger.internal.d.a()), w1Var.t, w1Var.o, w1Var.L8, w1Var.f40465j, 2));
        int i3 = 0;
        this.o = new o0(w1Var, g1Var, this, 5, i3);
        this.p = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.t(dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.P7, w1Var.L9, this.o, w1Var.v, m0.l(w1Var, g1Var, this, 6), w1Var.p0, w1Var.r, new o0(w1Var, g1Var, this, 7, i3), w1Var.f40465j, w1Var.f40463h, 3)), 4));
        this.q = m0.l(w1Var, g1Var, this, 11);
        this.r = m0.l(w1Var, g1Var, this, 12);
        this.s = m0.l(w1Var, g1Var, this, 13);
        this.t = m0.l(w1Var, g1Var, this, 10);
        this.u = m0.l(w1Var, g1Var, this, 14);
        this.v = m0.d(w1Var.N, w1Var.t, m0.l(w1Var, g1Var, this, 15), w1Var.r);
        int i4 = 0;
        this.w = new o0(w1Var, g1Var, this, 16, i4);
        this.x = new o0(w1Var, g1Var, this, 17, i4);
        this.y = new o0(w1Var, g1Var, this, 18, i4);
        this.z = new o0(w1Var, g1Var, this, 19, i4);
        this.A = new o0(w1Var, g1Var, this, 20, i4);
        this.B = new o0(w1Var, g1Var, this, 21, i4);
        this.C = new o0(w1Var, g1Var, this, 22, i4);
        dagger.internal.e eVarL = m0.l(w1Var, g1Var, this, 23);
        this.D = eVarL;
        this.E = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.x, this.y, w1Var.L7, g1Var.X, this.z, w1Var.U7, w1Var.f40465j, this.A, this.B, this.C, eVarL, w1Var.W7, w1Var.o9, w1Var.p9, w1Var.f40463h, 1));
        dagger.internal.e eVarL2 = m0.l(w1Var, g1Var, this, 24);
        this.F = eVarL2;
        int i5 = 3;
        this.G = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.w, this.E, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, g1Var.X, w1Var.l3, eVarL2, i5));
        this.H = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.w, this.E, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, g1Var.X, w1Var.l3, this.F, i5));
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.w, this.E, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, g1Var.X, w1Var.l3, this.F, i5));
        this.I = cVarA;
        this.J = in.swiggy.android.compose.screen.host.o6.j(l0.r(w1Var.l3, w1Var.N, this.G, this.H, cVarA));
        this.K = dagger.internal.c.a(dagger.internal.d.a());
        this.L = k0.e(w1Var.N, w1Var.r, w1Var.f40463h);
        dagger.internal.e eVarL3 = m0.l(w1Var, g1Var, this, 25);
        this.M = eVarL3;
        this.N = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.r, w1Var.K7, w1Var.L7, g1Var.X, w1Var.N, w1Var.t, eVarL3, w1Var.l3, 3));
        v1 v1Var5 = w1Var.K7;
        v1 v1Var6 = w1Var.L7;
        this.O = m0.f(w1Var.N, g1Var.X, v1Var5, v1Var6);
        this.P = k0.c(w1Var.N, w1Var.t);
        this.Q = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.R = l0.q(w1Var.r, w1Var.N);
        this.S = in.swiggy.android.compose.screen.host.o6.z(w1Var.N, w1Var.r, w1Var.t);
        this.T = k0.l(w1Var.r, w1Var.N);
        this.U = k0.m(w1Var.r, w1Var.N, w1Var.t);
        this.V = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.W = m0.g(w1Var.N, w1Var.r, w1Var.u5);
        this.X = l0.z(w1Var.N, w1Var.r);
        this.Y = m0.l(w1Var, g1Var, this, 26);
        this.Z = m0.l(w1Var, g1Var, this, 27);
        this.c0 = m0.l(w1Var, g1Var, this, 28);
        dagger.internal.c cVarV = k0.v(w1Var.N, w1Var.r);
        this.p0 = cVarV;
        dagger.internal.c cVar = this.Q;
        dagger.internal.c cVar2 = this.R;
        dagger.internal.c cVar3 = this.S;
        dagger.internal.c cVar4 = this.T;
        dagger.internal.c cVar5 = this.U;
        dagger.internal.c cVar6 = this.V;
        dagger.internal.c cVar7 = this.W;
        dagger.internal.c cVar8 = this.X;
        v1 v1Var7 = w1Var.r;
        dagger.internal.e eVar7 = w1Var.f40459d;
        dagger.internal.a aVar2 = w1Var.N;
        v1 v1Var8 = w1Var.K7;
        v1 v1Var9 = w1Var.L7;
        dagger.internal.e eVar8 = w1Var.g3;
        dagger.internal.e eVar9 = w1Var.s3;
        dagger.internal.e eVar10 = w1Var.f40463h;
        this.A0 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, v1Var7, eVar7, aVar2, v1Var8, v1Var9, eVar8, eVar9, eVar10, this.Y, this.Z, this.c0, cVarV, w1Var.G7, eVar10, w1Var.f40467l));
        dagger.internal.c cVar9 = this.Q;
        dagger.internal.c cVar10 = this.R;
        dagger.internal.c cVar11 = this.S;
        dagger.internal.c cVar12 = this.T;
        dagger.internal.c cVar13 = this.U;
        dagger.internal.c cVar14 = this.V;
        dagger.internal.c cVar15 = this.W;
        dagger.internal.c cVar16 = this.X;
        v1 v1Var10 = w1Var.r;
        dagger.internal.e eVar11 = w1Var.f40459d;
        dagger.internal.a aVar3 = w1Var.N;
        v1 v1Var11 = w1Var.K7;
        v1 v1Var12 = w1Var.L7;
        dagger.internal.e eVar12 = w1Var.g3;
        dagger.internal.e eVar13 = w1Var.s3;
        dagger.internal.e eVar14 = w1Var.f40463h;
        this.C0 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar9, cVar10, cVar11, cVar12, cVar13, cVar14, cVar15, cVar16, v1Var10, eVar11, aVar3, v1Var11, v1Var12, eVar12, eVar13, eVar14, this.Z, this.c0, this.p0, w1Var.G7, eVar14, w1Var.f40467l, aVar3, 0));
        dagger.internal.c cVar17 = this.Q;
        dagger.internal.c cVar18 = this.R;
        dagger.internal.c cVar19 = this.S;
        dagger.internal.c cVar20 = this.T;
        dagger.internal.c cVar21 = this.U;
        dagger.internal.c cVar22 = this.V;
        dagger.internal.c cVar23 = this.W;
        dagger.internal.c cVar24 = this.X;
        v1 v1Var13 = w1Var.r;
        dagger.internal.e eVar15 = w1Var.f40459d;
        dagger.internal.a aVar4 = w1Var.N;
        v1 v1Var14 = w1Var.K7;
        v1 v1Var15 = w1Var.L7;
        dagger.internal.e eVar16 = w1Var.g3;
        dagger.internal.e eVar17 = w1Var.s3;
        dagger.internal.e eVar18 = w1Var.f40463h;
        this.c1 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar17, cVar18, cVar19, cVar20, cVar21, cVar22, cVar23, cVar24, v1Var13, eVar15, aVar4, v1Var14, v1Var15, eVar16, eVar17, eVar18, this.Z, this.c0, this.p0, w1Var.G7, eVar18, w1Var.f40467l, aVar4, 1));
        v1 v1Var16 = w1Var.r;
        this.e1 = l0.n(w1Var.t, this.F, v1Var16, w1Var.l3);
        this.g1 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, w1Var.r, w1Var.f40459d, w1Var.N, w1Var.K7, w1Var.L7, w1Var.g3, w1Var.s3, w1Var.f40463h, this.Y, this.Z, 1));
        this.p1 = l0.l(w1Var.t, this.F, w1Var.r);
        dagger.internal.e eVarL4 = m0.l(w1Var, g1Var, this, 29);
        this.x1 = eVarL4;
        this.y1 = m0.c(w1Var.N, g1Var.X, eVarL4);
        this.A1 = k0.u(w1Var.N, g1Var.X);
        v1 v1Var17 = w1Var.u5;
        this.C1 = l0.e(w1Var.N, g1Var.X, v1Var17, w1Var.r);
        v1 v1Var18 = w1Var.u5;
        this.T1 = l0.e(w1Var.N, g1Var.X, v1Var18, w1Var.r);
        this.U1 = in.swiggy.android.compose.screen.host.o6.h(w1Var.N, w1Var.r, g1Var.X);
        this.V1 = l0.f(w1Var.N, w1Var.r);
        dagger.internal.e eVarL5 = m0.l(w1Var, g1Var, this, 30);
        this.W1 = eVarL5;
        this.X1 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.r, this.x1, g1Var.X, eVarL5, 4));
        this.Y1 = k0.d(w1Var.N, w1Var.t, w1Var.u5, w1Var.r);
        this.Z1 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.f40460e, w1Var.r, w1Var.U7, g1Var.X, 12));
        int i6 = 0;
        o0 o0Var = new o0(w1Var, g1Var, this, 31, i6);
        this.a2 = o0Var;
        this.b2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, o0Var, this.F, 5));
        this.c2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.a2, this.F, g1Var.X, w1Var.Q, 2));
        this.d2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.a2, this.F, 5));
        dagger.internal.a aVar5 = new dagger.internal.a();
        this.e2 = aVar5;
        this.f2 = new o0(w1Var, g1Var, this, 33, i6);
        this.g2 = new o0(w1Var, g1Var, this, 34, i6);
        o0 o0Var2 = new o0(w1Var, g1Var, this, 32, i6);
        this.h2 = o0Var2;
        this.i2 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.a2, this.F, w1Var.K7, aVar5, w1Var.H7, o0Var2));
        this.j2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, w1Var.t, w1Var.u5, w1Var.N, g1Var.X, w1Var.f40463h, 18));
        v1 v1Var19 = w1Var.r;
        this.k2 = m0.e(w1Var.N, w1Var.t, g1Var.X, v1Var19, w1Var.u5);
        v1 v1Var20 = w1Var.r;
        this.l2 = l0.d(w1Var.N, w1Var.t, g1Var.X, v1Var20, w1Var.u5);
        this.m2 = k0.k(dagger.internal.f.a(new o0(w1Var, g1Var, this, 35, 0)), w1Var.o, w1Var.r, w1Var.N, g1Var.X);
        o0 o0Var3 = new o0(w1Var, g1Var, this, 36, 0);
        this.n2 = o0Var3;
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
        this.o2 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar19, v1Var21, eVar20, v1Var22, eVar21, eVar22, eVar23, v1Var23, v1Var23, aVar6, eVar24, eVar24, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, g1Var.X, o0Var3, w1Var.Y, 1));
        this.p2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.K7, w1Var.L7, w1Var.N, w1Var.r, w1Var.U7, 11));
        this.q2 = l0.m(g1Var.X, w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d);
        this.r2 = k0.t(w1Var.N);
        this.s2 = k0.z(w1Var.r, w1Var.t);
        this.t2 = m0.l(w1Var, g1Var, this, 38);
        this.u2 = new o0(w1Var, g1Var, this, 37, 0);
        this.v2 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(this.q, (dagger.internal.e) w1Var.r, w1Var.t, (dagger.internal.e) w1Var.N, g1Var.X, (dagger.internal.e) this.s2, (dagger.internal.e) this.u2, dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.f40467l, w1Var.N, w1Var.f40466k, w1Var.r, w1Var.f40463h, w1Var.Y, w1Var.f40459d, w1Var.K7, w1Var.L7, w1Var.o, w1Var.f40465j, w1Var.s3, 1)), w1Var.f40466k, (dagger.internal.e) w1Var.Z, w1Var.f40463h, this.F));
        this.w2 = new o0(w1Var, g1Var, this, 39, 0);
        this.x2 = m0.l(w1Var, g1Var, this, 40);
        dagger.internal.e eVarL6 = m0.l(w1Var, g1Var, this, 41);
        this.y2 = eVarL6;
        this.z2 = l0.o(g1Var.X, w1Var.r, w1Var.N, this.x2, eVarL6);
        dagger.internal.e eVarL7 = m0.l(w1Var, g1Var, this, 42);
        v1 v1Var24 = w1Var.r;
        o0 o0Var4 = this.w2;
        dagger.internal.e eVar25 = w1Var.t;
        dagger.internal.e eVar26 = w1Var.r9;
        dagger.internal.e eVar27 = this.W1;
        this.A2 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(v1Var24, o0Var4, eVar25, eVar26, eVar27, w1Var.o, g1Var.X, eVar27, this.z2, g1Var.T, eVarL7, w1Var.N, w1Var.j9, this.F, 1));
        this.B2 = l0.c(w1Var.N, w1Var.Y, w1Var.H7);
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
        this.C2 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar28, v1Var25, eVar29, v1Var26, eVar30, eVar31, eVar32, v1Var27, v1Var27, aVar7, eVar33, eVar33, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, g1Var.X, this.n2, w1Var.Y, 1));
        this.D2 = new o0(w1Var, g1Var, this, 43, 0);
        dagger.internal.c cVarT = l0.t(w1Var.L7, w1Var.K7, g1Var.T);
        dagger.internal.a aVar8 = w1Var.N;
        this.E2 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(aVar8, g1Var.X, this.E, this.D2, cVarT, this.e2, w1Var.s9, w1Var.f40466k, w1Var.f40465j, w1Var.l3, this.W1, w1Var.u5, aVar8, w1Var.t9, w1Var.f40459d));
        this.F2 = l0.b(w1Var.N, g1Var.X);
        this.G2 = m0.b(w1Var.N, g1Var.X);
        this.H2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, this.M, g1Var.X, w1Var.f40459d, w1Var.t, w1Var.r, 6));
        this.I2 = new o0(w1Var, g1Var, this, 44, 0);
        this.J2 = m0.l(w1Var, g1Var, this, 45);
        this.K2 = m0.l(w1Var, g1Var, this, 9);
        this.L2 = m0.l(w1Var, g1Var, this, 47);
        this.M2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.x1, this.I2, g1Var.g1, this.Y, w1Var.L9, 12));
        dagger.internal.e eVarL8 = m0.l(w1Var, g1Var, this, 48);
        this.N2 = eVarL8;
        int i7 = 2;
        this.O2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.x1, this.I2, g1Var.g1, this.Y, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.F, eVarL8, i7));
        this.P2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.x1, this.I2, g1Var.g1, this.Y, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.F, this.N2, i7));
        this.Q2 = dagger.internal.c.a(dagger.internal.d.a());
        this.R2 = m0.l(w1Var, g1Var, this, 49);
        this.S2 = k0.h(in.swiggy.android.compose.screen.host.o6.k(this.p2, w1Var.N, w1Var.f40459d, g1Var.X), w1Var.r);
        this.T2 = k0.f(this.c2);
        this.U2 = l0.j(w1Var.t);
        this.V2 = l0.p(w1Var.G5);
        this.W2 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.x1, w1Var.U7, w1Var.Ra, w1Var.f40463h, w1Var.r, w1Var.W7, w1Var.Sa, w1Var.K7, w1Var.L7, this.Y, 2));
        o0 o0Var5 = new o0(w1Var, g1Var, this, 50, 0);
        this.X2 = o0Var5;
        dagger.internal.c cVarA2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, o0Var5, this.x1, w1Var.f40465j, w1Var.Sa, w1Var.f40463h, 15));
        this.Y2 = cVarA2;
        this.Z2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.N, w1Var.r, w1Var.f40465j, w1Var.f40459d, w1Var.f40466k, this.W2, cVarA2, new o0(w1Var, g1Var, this, 51, 0), w1Var.Ra, w1Var.f40463h));
        this.a3 = k0.o(w1Var.l3, this.D, w1Var.s9, w1Var.n9);
        dagger.internal.c cVarI = k0.i(w1Var.m7);
        this.b3 = cVarI;
        this.c3 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.w, this.W2, this.Y2, this.a3, this.E, w1Var.K7, g1Var.W, w1Var.L7, cVarI, w1Var.s3));
        this.d3 = dagger.internal.c.a(dagger.internal.d.a());
        this.e3 = l0.h(k0.y(w1Var.s9, w1Var.n9, w1Var.l3), this.D);
        this.f3 = k0.g(k0.j(w1Var.s9, w1Var.n9, w1Var.l3), this.D);
        this.g3 = l0.A(this.Y);
        this.h3 = k0.C(this.A2);
        this.i3 = m0.l(w1Var, g1Var, this, 52);
        dagger.internal.e eVarL9 = m0.l(w1Var, g1Var, this, 53);
        this.j3 = eVarL9;
        this.k3 = k0.w(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.t, w1Var.r, w1Var.f40459d, w1Var.Y, w1Var.f40467l, this.i3, eVarL9, 8)));
        this.l3 = k0.b(w1Var.N, l0.k(w1Var.f40463h, l0.u(w1Var.K7, w1Var.L7, w1Var.r, w1Var.N)), this.Y);
        this.m3 = new o0(w1Var, g1Var, this, 54, 0);
        this.n3 = l0.i(in.swiggy.android.compose.screen.host.o6.A(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.r, w1Var.t, this.m3, w1Var.Fa, w1Var.Va, m0.h(w1Var.K7, w1Var.y9, w1Var.L7, w1Var.r, w1Var.f40459d), g1Var.C0))), w1Var.K7, w1Var.L7, w1Var.N);
        this.o3 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, g1Var.X, w1Var.o, w1Var.l3, 1));
        this.p3 = l0.g(this.o3, dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, g1Var.X, w1Var.o, w1Var.l3, 0)));
        dagger.internal.c cVarX = k0.x(w1Var.t);
        this.q3 = cVarX;
        int i8 = 0;
        o0 o0Var6 = new o0(w1Var, g1Var, this, 56, i8);
        o0 o0Var7 = new o0(w1Var, g1Var, this, 57, i8);
        o0 o0Var8 = new o0(w1Var, g1Var, this, 58, i8);
        this.r3 = o0Var8;
        o0 o0Var9 = new o0(w1Var, g1Var, this, 59, i8);
        this.s3 = o0Var9;
        this.t3 = dagger.internal.c.a(new in.swiggy.android.widget.griddishfirst.f(w1Var.L9, w1Var.r, w1Var.f40463h, w1Var.L7, w1Var.K7, g1Var.T, w1Var.o, g1Var.X, this.W1, w1Var.f40466k, w1Var.f40459d, w1Var.u5, w1Var.f40467l, w1Var.s, this.x2, w1Var.s3, cVarX, o0Var6, o0Var7, o0Var8, o0Var9, this.y, this.C, this.z, w1Var.f40465j, this.B, w1Var.o9, w1Var.p9, w1Var.H5, g1Var.e1, this.y2, this.Y, this.F, new o0(w1Var, g1Var, this, 60, i8)));
        this.u3 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.l3, this.D2, this.q3, g1Var.e1, 1));
        int i9 = 0;
        this.v3 = new o0(w1Var, g1Var, this, 62, i9);
        this.w3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.t, w1Var.r, w1Var.N, g1Var.X, w1Var.f40466k, w1Var.f40459d, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.q3, new o0(w1Var, g1Var, this, 61, i9), 5));
        this.x3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.f40466k, w1Var.f40459d, w1Var.t, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.q3, new o0(w1Var, g1Var, this, 63, 0), 6));
        this.y3 = m0.l(w1Var, g1Var, this, 66);
        this.z3 = m0.l(w1Var, g1Var, this, 67);
        int i10 = 0;
        this.A3 = new o0(w1Var, g1Var, this, 65, i10);
        this.B3 = new o0(w1Var, g1Var, this, 64, i10);
        this.C3 = new o0(w1Var, g1Var, this, 68, i10);
        j();
        k();
        w1 w1Var2 = this.b;
        g1 g1Var2 = this.f40089c;
        p0 p0Var = this.f40090d;
        this.u4 = new o0(w1Var2, g1Var2, p0Var, 83, 0);
        this.v4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var2.r, w1Var2.t, w1Var2.f40459d, w1Var2.H5, w1Var2.N, w1Var2.u5, w1Var2.o, w1Var2.f40466k, this.x2, this.a2, this.u4, this.F, m0.l(w1Var2, g1Var2, p0Var, 84), 0));
        this.w4 = dagger.internal.b.b(new o0(w1Var2, g1Var2, p0Var, 78, 0));
        this.x4 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var2.K7, w1Var2.L7, g1Var2.X, w1Var2.N, 4));
        this.y4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(g1Var2.X, w1Var2.N, w1Var2.r, 29));
        this.z4 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var2.K7, w1Var2.L7, g1Var2.X, w1Var2.N, 3));
        dagger.internal.c cVarA3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var2.N, w1Var2.l3, w1Var2.K7, w1Var2.L7, w1Var2.r, w1Var2.t, g1Var2.X, w1Var2.U7, 2));
        this.A4 = cVarA3;
        this.B4 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(cVarA3, w1Var2.Q, w1Var2.L7, w1Var2.K7, g1Var2.X, w1Var2.N, w1Var2.t, w1Var2.u5, w1Var2.r, w1Var2.s, w1Var2.f40465j, 3));
        this.C4 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var2.K7, w1Var2.L7, w1Var2.t, w1Var2.r, w1Var2.f40459d, this.e2, this.I2, 7));
        int i11 = 0;
        dagger.internal.a.a(this.e2, new o0(w1Var2, g1Var2, p0Var, 8, i11));
        this.D4 = m0.l(w1Var2, g1Var2, p0Var, 86);
        this.E4 = m0.l(w1Var2, g1Var2, p0Var, 87);
        this.F4 = m0.l(w1Var2, g1Var2, p0Var, 88);
        this.G4 = m0.l(w1Var2, g1Var2, p0Var, 89);
        this.H4 = new dagger.internal.a();
        this.I4 = new o0(w1Var2, g1Var2, p0Var, 91, i11);
        this.J4 = dagger.internal.f.a(new o0(w1Var2, g1Var2, p0Var, 94, i11));
        this.K4 = dagger.internal.f.a(new o0(w1Var2, g1Var2, p0Var, 95, i11));
        this.L4 = new o0(w1Var2, g1Var2, p0Var, 93, i11);
        this.M4 = new o0(w1Var2, g1Var2, p0Var, 92, i11);
        this.N4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.I4, g1Var2.X, w1Var2.f40463h, w1Var2.Ja, this.M4, g1Var2.W, dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var2.t, w1Var2.r, w1Var2.N, w1Var2.f40459d, w1Var2.E7, w1Var2.L7, w1Var2.o, w1Var2.K7, k0.p(w1Var2.r, w1Var2.f40467l))), this.H3, this.Y, 5));
        i();
        int i12 = 0;
        this.c5 = new o0(w1Var, g1Var, this, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, i12);
        this.d5 = new o0(w1Var, g1Var, this, 110, i12);
        this.e5 = m0.l(w1Var, g1Var, this, 112);
        this.f5 = m0.l(w1Var, g1Var, this, 111);
        this.g5 = new o0(w1Var, g1Var, this, 113, i12);
        this.h5 = m0.l(w1Var, g1Var, this, 115);
        this.i5 = m0.l(w1Var, g1Var, this, Ed448PrivateKeyParameters.SIGNATURE_SIZE);
        this.j5 = m0.l(w1Var, g1Var, this, 118);
        this.k5 = m0.l(w1Var, g1Var, this, 117);
        this.l5 = new o0(w1Var, g1Var, this, 116, i12);
        this.m5 = new o0(w1Var, g1Var, this, 119, i12);
        this.n5 = new o0(w1Var, g1Var, this, 0, i12);
        this.o5 = m0.l(w1Var, g1Var, this, 120);
        this.p5 = m0.l(w1Var, g1Var, this, 121);
        this.q5 = new o0(w1Var, g1Var, this, ModuleDescriptor.MODULE_VERSION, i12);
        this.r5 = new o0(w1Var, g1Var, this, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU, i12);
        this.s5 = m0.l(w1Var, g1Var, this, 125);
        this.t5 = m0.l(w1Var, g1Var, this, 124);
    }

    public static void b(p0 p0Var, in.swiggy.android.feature.collection.k0 k0Var) {
        w1 w1Var = p0Var.b;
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
        k0Var.x = (dagger.b) p0Var.f40091e.f27364a;
        k0Var.y = (in.swiggy.android.ratingkit.a) p0Var.f40092f.get();
        k0Var.z = (in.swiggy.android.lottieloader.k) w1Var.M2.get();
        k0Var.A = (dagger.b) p0Var.f40093g.f27364a;
        k0Var.B = (dagger.b) p0Var.f40094h.f27364a;
        k0Var.C = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        k0Var.D = (dagger.b) w1Var.F7.f27364a;
        k0Var.E = (dagger.b) p0Var.f40095i.f27364a;
        k0Var.F = (IFeatureFlags) w1Var.f40463h.get();
        k0Var.m2 = new in.swiggy.android.tejas.feature.landing.a(new in.swiggy.android.tejas.feature.landing.d(in.swiggy.android.config.e.l((Retrofit) w1Var.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get()), (in.swiggy.android.tejas.commons.transformers.c) p0Var.f40096j.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) p0Var.f40097k.get(), (in.swiggy.android.tejas.commons.transformers.c) p0Var.f40098l.get());
        k0Var.n2 = (in.swiggy.android.feature.landing.croutonbanner.b) w1Var.C9.get();
        g1 g1Var = p0Var.f40089c;
        k0Var.r2 = (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get();
        k0Var.s2 = (dagger.b) p0Var.f40099m.f27364a;
        k0Var.t2 = (dagger.b) p0Var.n.f27364a;
        k0Var.u2 = (dagger.b) p0Var.p.f27364a;
        k0Var.v2 = (in.swiggy.android.landingkit.b) w1Var.eb.get();
        k0Var.w2 = (IMroCartService) w1Var.p0.get();
        k0Var.x2 = dagger.internal.b.a(p0Var.e2);
        k0Var.y2 = dagger.internal.b.a(p0Var.H4);
        k0Var.z2 = (io.reactivex.processors.b) p0Var.D.get();
        k0Var.B2 = (in.swiggy.android.discovery.timetracker.a) w1Var.oa.get();
        k0Var.C2 = (dagger.b) w1Var.wb.f27364a;
        k0Var.D2 = (in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c) p0Var.a5.get();
        k0Var.E2 = (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get();
        k0Var.F2 = (io.reactivex.processors.c) w1Var.X8.get();
        k0Var.H2 = dagger.internal.b.a(p0Var.c5);
        k0Var.I2 = (in.swiggy.android.dish.impl.a) p0Var.x2.get();
        k0Var.J2 = dagger.internal.b.a(p0Var.h2);
        k0Var.K2 = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
        k0Var.l4 = dagger.internal.b.a(p0Var.S4);
        k0Var.o4 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
        k0Var.p4 = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        k0Var.q4 = (in.swiggy.android.splashcommon.b) g1Var.y1.get();
        k0Var.r4 = new in.swiggy.android.apputils.usecase.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
        k0Var.s4 = (in.swiggy.android.fragments.p004dynamicwidget.k) w1Var.c8.get();
        k0Var.u4 = (in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a) p0Var.d5.get();
        dagger.internal.b.a(w1Var.jb);
        k0Var.v4 = dagger.internal.b.a(w1Var.kb);
        k0Var.w4 = (c) g1Var.S.get();
        k0Var.y4 = dagger.internal.b.a(w1Var.ib);
        k0Var.z4 = dagger.internal.b.a(w1Var.hb);
        k0Var.A4 = dagger.internal.b.a(w1Var.gb);
        k0Var.B4 = (in.swiggy.android.swiggylocation.base.a) w1Var.f40468m.get();
        k0Var.L4 = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        k0Var.G2 = (in.swiggy.android.commonapp_kit.feature.header.location.a) p0Var.f5.get();
        k0Var.h5 = (in.swiggy.android.repositories.listing.d) w1Var.G7.get();
        k0Var.j5 = (in.swiggy.android.apputils.relevance.a) p0Var.g5.get();
        k0Var.k5 = dagger.internal.b.a(p0Var.l5);
        k0Var.l5 = dagger.internal.b.a(p0Var.m5);
        k0Var.r5 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        k0Var.s5 = (in.swiggy.android.giftingCart.d) g1Var.C0.get();
        k0Var.t5 = dagger.internal.b.a(g1Var.U1);
        k0Var.u5 = (in.swiggy.android.apputils.c0) w1Var.s3.get();
        k0Var.v5 = new in.swiggy.android.dochatbot.databinding.b(dagger.internal.b.a(w1Var.f40464i));
        k0Var.w5 = (ICartServiceProvider) g1Var.T.get();
        k0Var.x5 = (in.swiggy.android.repositories.cart.interfaces.f) w1Var.X1.get();
        k0Var.y5 = dagger.internal.b.a(g1Var.e1);
        k0Var.z5 = dagger.internal.b.a(w1Var.a2);
        k0Var.A5 = dagger.internal.b.a(w1Var.W1);
        k0Var.B5 = (in.swiggy.android.mndutils.interfaces.p) g1Var.W.get();
    }

    public static void c(p0 p0Var, in.swiggy.android.widget.item.meals.d dVar) {
        dVar.f74521e = p0Var.g();
        dVar.f74522f = (in.swiggy.android.dish.impl.a) p0Var.x2.get();
        w1 w1Var = p0Var.b;
        dVar.f74523g = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        dVar.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        dVar.f74525i = (IFeatureFlags) w1Var.f40463h.get();
        dVar.f74526j = (SharedPreferences) w1Var.f40459d.get();
        dVar.f74527k = (in.swiggy.android.apputils.c0) w1Var.s3.get();
        dVar.f74520d = (in.swiggy.android.dishkit.interfaces.a) p0Var.y2.get();
        dVar.f74528l = (in.swiggy.android.listingkit.handlers.c) p0Var.Y.get();
    }

    public final in.swiggy.android.feature.listing.factories.c d() {
        in.swiggy.android.listingkit.interfaces.e eVar = (in.swiggy.android.listingkit.interfaces.e) this.L2.get();
        dagger.b bVar = (dagger.b) this.M2.f27364a;
        dagger.b bVar2 = (dagger.b) this.O2.f27364a;
        dagger.b bVar3 = (dagger.b) this.P2.f27364a;
        dagger.b bVar4 = (dagger.b) this.Q2.f27364a;
        String str = (String) this.q.get();
        w1 w1Var = this.b;
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.commonsui.view.fonts.d dVar = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        in.swiggy.android.mvvm.e eVar2 = (in.swiggy.android.mvvm.e) w1Var.G5.get();
        in.swiggy.android.mvvm.e eVar3 = (in.swiggy.android.mvvm.e) w1Var.G5.get();
        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        in.swiggy.android.repositories.interfaces.a aVar2 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        g1 g1Var = this.f40089c;
        in.swiggy.android.feature.listing.factories.c cVar2 = new in.swiggy.android.feature.listing.factories.c(eVar, bVar, bVar2, bVar3, bVar4, str, kVar, dVar, aVar, eVar2, eVar3, cVar, aVar2, (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.mndutils.interfaces.p) g1Var.W.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) this.W1.get(), (String) this.s.get(), (String) this.R2.get(), (dagger.b) this.K3.f27364a, (dagger.b) this.L3.f27364a, (dagger.b) this.O3.f27364a, (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (MutableLiveData) this.c0.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) this.I3.f27364a, (dagger.b) this.J3.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) this.P3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) this.Q3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(g(), (dagger.b) this.R3.f27364a, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.H3.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.gridsectionfactory.view.a) this.f2.get(), dagger.internal.b.a(w1Var.E3), dagger.internal.b.a(w1Var.La), (SharedPreferences) w1Var.I.get())), ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) this.S3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) this.T3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) this.U3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) this.Y3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) this.Z3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) this.a4.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (dagger.b) this.b4.f27364a, (dagger.b) this.c4.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) this.d4.f27364a, (dagger.b) this.e4.f27364a)), dagger.internal.b.a(this.f4), (dagger.b) this.g4.f27364a, (dagger.b) this.h4.f27364a, (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) this.i4.f27364a)), new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), new in.swiggy.android.listingkit.utils.f(n()));
        cVar2.W = (in.swiggy.android.apputils.d0) w1Var.l3.get();
        return cVar2;
    }

    public final in.swiggy.android.dodineoutwidgets.factories.b e() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dodineoutwidgets.factories.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f40089c.X.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), new in.swiggy.android.web.intentChooser.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())), (String) this.q.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get());
    }

    public final in.swiggy.android.dodineoutwidgets.factories.p f() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dodineoutwidgets.factories.p((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f40089c.X.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), new in.swiggy.android.web.intentChooser.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())));
    }

    public final in.swiggy.android.dynamicwidget.common.theme.d g() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
    }

    public final in.swiggy.android.tejas.feature.crosspollination.repository.b h() {
        return new in.swiggy.android.tejas.feature.crosspollination.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.g((Retrofit) this.b.G3.get()));
    }

    public final void i() {
        w1 w1Var = this.b;
        g1 g1Var = this.f40089c;
        p0 p0Var = this.f40090d;
        o0 o0Var = new o0(w1Var, g1Var, p0Var, 90, 0);
        int i2 = 0;
        o0 o0Var2 = new o0(w1Var, g1Var, p0Var, 96, i2);
        o0 o0Var3 = new o0(w1Var, g1Var, p0Var, 97, i2);
        o0 o0Var4 = new o0(w1Var, g1Var, p0Var, 98, i2);
        o0 o0Var5 = new o0(w1Var, g1Var, p0Var, 99, i2);
        this.O4 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.w, w1Var.N, w1Var.t, this.f2, this.H4, g1Var.X, this.I2, this.E, this.H3, o0Var, this.I4, w1Var.E3, w1Var.I, o0Var2, w1Var.Y, w1Var.v, o0Var3, o0Var4, o0Var5, this.M3, w1Var.f40463h, 2));
        this.P4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.U7, w1Var.Ka, w1Var.La, this.X2, g1Var.X, 0));
        this.Q4 = m0.l(w1Var, g1Var, p0Var, 101);
        this.R4 = m0.l(w1Var, g1Var, p0Var, 102);
        this.S4 = m0.l(w1Var, g1Var, p0Var, 100);
        int i3 = 0;
        this.T4 = new o0(w1Var, g1Var, p0Var, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE, i3);
        this.U4 = in.swiggy.android.compose.screen.host.o6.i(w1Var.N, w1Var.K7, w1Var.L7);
        this.V4 = k0.n(w1Var.r, w1Var.f40463h);
        dagger.internal.c cVarG = in.swiggy.android.compose.screen.host.o6.g(w1Var.N, w1Var.Y, w1Var.K7, w1Var.L7);
        o0 o0Var6 = new o0(w1Var, g1Var, p0Var, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE, i3);
        this.W4 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(w1Var.K7, w1Var.L7, w1Var.E3, w1Var.f40459d, w1Var.La, w1Var.I, this.H3, this.T4, w1Var.Y, w1Var.H7, w1Var.f40465j, this.N3, this.q3, this.U4, this.V4, cVarG, w1Var.t, o0Var6, w1Var.f40463h, this.Y, this.N2, 3));
        this.X4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(new o0(w1Var, g1Var, p0Var, PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE, 0), w1Var.f40463h, 27));
        dagger.internal.c cVarA = k0.a(w1Var.N);
        this.Y4 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(w1Var.N, g1Var.X, w1Var.u5, w1Var.s, w1Var.K7, w1Var.L7, w1Var.f40459d, w1Var.l3, this.F, w1Var.Y, this.X4, cVarA, w1Var.f40463h, this.N2, 4));
        int i4 = 0;
        dagger.internal.a.a(this.H4, dagger.internal.b.b(new o0(w1Var, g1Var, p0Var, 85, i4)));
        this.Z4 = m0.l(w1Var, g1Var, p0Var, PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE);
        this.a5 = m0.l(w1Var, g1Var, p0Var, PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE);
        this.b5 = dagger.internal.b.b(new o0(w1Var, g1Var, p0Var, 109, i4));
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        CollectionFragment collectionFragment = (CollectionFragment) obj;
        g1 g1Var = this.f40089c;
        collectionFragment.O = (dagger.android.c) g1Var.K.get();
        collectionFragment.Q = this.n5;
        w1 w1Var = this.b;
        collectionFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        collectionFragment.Y = dagger.internal.b.a(w1Var.E2);
        collectionFragment.c1 = (in.swiggy.android.discovery.services.a) this.o5.get();
        collectionFragment.e1 = (in.swiggy.android.mndutils.interfaces.p) g1Var.W.get();
        collectionFragment.g1 = (in.swiggy.android.fragmentservices.impl.e) this.p5.get();
        collectionFragment.p1 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
        collectionFragment.x1 = (in.swiggy.android.discovery.contextualtrigger.triggers.l) w1Var.X9.get();
        collectionFragment.y1 = dagger.internal.b.a(this.q5);
        collectionFragment.A1 = (in.swiggy.android.searchresults.f) this.r5.get();
        collectionFragment.C1 = dagger.internal.b.a(w1Var.G);
        collectionFragment.T1 = dagger.internal.b.a(w1Var.r9);
        collectionFragment.U1 = dagger.internal.b.a(g1Var.e1);
        collectionFragment.V1 = Optional.of(new in.swiggy.android.floatingcta.i());
        collectionFragment.W1 = (in.swiggy.android.foodcart.overlay.a) w1Var.nb.get();
        collectionFragment.X1 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        collectionFragment.Y1 = (in.swiggy.android.navigation.a) g1Var.U.get();
        collectionFragment.Z1 = dagger.internal.b.a(w1Var.f40461f);
        collectionFragment.a2 = new in.swiggy.android.partialcart.o((in.swiggy.android.repositories.cart.interfaces.f) w1Var.X1.get(), (ICartServiceProvider) g1Var.T.get(), (IMroCartService) w1Var.p0.get());
        collectionFragment.b2 = (ICartPageLifecycleObserver) w1Var.ob.get();
        collectionFragment.c2 = dagger.internal.b.a(w1Var.l3);
        collectionFragment.C0 = (in.swiggy.android.feature.landing.service.g) this.t5.get();
    }

    public final void j() {
        w1 w1Var = this.b;
        dagger.internal.e eVar = w1Var.t;
        v1 v1Var = w1Var.r;
        dagger.internal.a aVar = w1Var.N;
        dagger.internal.e eVar2 = w1Var.f40466k;
        dagger.internal.e eVar3 = w1Var.f40459d;
        dagger.internal.e eVar4 = w1Var.G7;
        dagger.internal.a aVar2 = w1Var.Z;
        v1 v1Var2 = w1Var.K7;
        v1 v1Var3 = w1Var.L7;
        g1 g1Var = this.f40089c;
        this.D3 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(eVar, v1Var, aVar, eVar2, eVar3, eVar4, aVar2, v1Var2, v1Var3, g1Var.X, this.W1, w1Var.f40463h, this.q3, w1Var.s3, w1Var.f40465j, this.v3, this.B3, this.C3, 6));
        this.E3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(this.a2, w1Var.o, g1Var.X, w1Var.r9, this.W1, this.v3, this.q3, w1Var.f40463h, this.C3, g1Var.g1, 4));
        p0 p0Var = this.f40090d;
        o0 o0Var = new o0(w1Var, g1Var, p0Var, 69, 0);
        this.F3 = dagger.internal.c.a(new in.swiggy.android.accounts.viewmodel.n(w1Var.t, w1Var.y9, w1Var.f40463h, this.a2, w1Var.o, g1Var.X, this.W1, w1Var.K7, w1Var.L7, w1Var.x9, w1Var.r, w1Var.N, w1Var.Q, w1Var.f40459d, g1Var.W, this.q3, this.D, w1Var.ab, this.F, o0Var, 3));
        int i2 = 0;
        this.G3 = new o0(w1Var, g1Var, p0Var, 71, i2);
        this.H3 = new o0(w1Var, g1Var, p0Var, 70, i2);
        o0 o0Var2 = new o0(w1Var, g1Var, p0Var, 55, i2);
        this.I3 = dagger.internal.c.a(new in.swiggy.android.mxn.grid.basevm.g(this.S2, this.T2, this.J, this.U2, this.V2, this.Z2, this.c3, this.d3, this.e3, this.f3, this.g3, this.h3, w1Var.f40459d, w1Var.f40465j, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.Ta, w1Var.f40466k, this.k3, w1Var.E3, this.l3, this.n3, g1Var.X, w1Var.I, w1Var.f40463h, this.b3, o0Var2, w1Var.l3, this.Y, w1Var.H7));
        dagger.internal.c cVarH = com.swiggy.assure.v1.x0.h(this.x1);
        this.J3 = cVarH;
        this.K3 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(w1Var.G5, w1Var.N, w1Var.Qa, w1Var.s, w1Var.f40467l, w1Var.u5, this.W1, this.M2, g1Var.X, g1Var.W, this.I3, cVarH, w1Var.f40463h, w1Var.r, w1Var.t));
        this.L3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.x1, this.I2, g1Var.g1, this.Y, w1Var.L9, 12));
        dagger.internal.c cVarA = dagger.internal.c.a(dagger.internal.d.a());
        int i3 = 0;
        o0 o0Var3 = new o0(w1Var, g1Var, p0Var, 72, i3);
        this.M3 = o0Var3;
        o0 o0Var4 = new o0(w1Var, g1Var, p0Var, 73, i3);
        this.N3 = o0Var4;
        this.O3 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.I3, cVarA, w1Var.q9, w1Var.U7, w1Var.f40463h, w1Var.W7, w1Var.L7, w1Var.K7, w1Var.f40467l, w1Var.La, w1Var.s, w1Var.Qa, w1Var.s3, w1Var.f40465j, o0Var3, o0Var4, w1Var.Y, this.I2, this.Y, this.N2, g1Var.g1, 1));
        this.P3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, this.f2, w1Var.N, w1Var.r, g1Var.X, w1Var.H7, w1Var.K7, w1Var.Ca, w1Var.f40463h, this.H3, w1Var.I, w1Var.La, this.Y, 1));
        o0 o0Var5 = new o0(w1Var, g1Var, p0Var, 74, 0);
        this.Q3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, w1Var.K7, w1Var.N, g1Var.X, w1Var.I, w1Var.Y, w1Var.La, w1Var.t, this.H3, this.f2, o0Var5, this.Y, this.N2, 2));
        dagger.internal.a aVar3 = w1Var.N;
        v1 v1Var4 = w1Var.r;
        this.R3 = in.swiggy.android.compose.screen.host.o6.e(aVar3, this.E, this.N2, this.Y, v1Var4);
        this.S3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.K7, w1Var.t, g1Var.X, w1Var.E3, w1Var.I, w1Var.N, w1Var.H7, this.H3, this.f2, w1Var.f40463h, this.Y, this.N2, 3));
        v1 v1Var5 = w1Var.K7;
        this.T3 = com.swiggy.assure.v1.x0.f(w1Var.N, w1Var.t, w1Var.H7, v1Var5);
        v1 v1Var6 = w1Var.K7;
        this.U3 = in.swiggy.android.compose.screen.host.o6.f(w1Var.N, w1Var.t, g1Var.X, v1Var6, w1Var.r);
        int i4 = 0;
        o0 o0Var6 = new o0(w1Var, g1Var, p0Var, 75, i4);
        this.V3 = o0Var6;
        o0 o0Var7 = new o0(w1Var, g1Var, p0Var, 76, i4);
        this.W3 = o0Var7;
        this.X3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(o0Var6, o0Var7, w1Var.r, 18));
    }

    public final void k() {
        dagger.internal.c cVar = this.X3;
        w1 w1Var = this.b;
        this.Y3 = com.swiggy.assure.v1.x0.g(cVar, w1Var.r);
        this.Z3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(this.V3, this.W3, w1Var.N, 17));
        this.a4 = in.swiggy.android.compose.screen.host.o6.d(w1Var.N);
        g1 g1Var = this.f40089c;
        this.b4 = in.swiggy.android.compose.screen.host.o6.l(g1Var.X);
        this.c4 = in.swiggy.android.compose.screen.host.o6.l(g1Var.X);
        int i2 = 8;
        this.d4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, g1Var.W, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, i2));
        this.e4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, g1Var.W, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, i2));
        p0 p0Var = this.f40090d;
        this.f4 = new o0(w1Var, g1Var, p0Var, 77, 0);
        this.g4 = dagger.internal.c.a(dagger.internal.d.a());
        this.h4 = com.swiggy.assure.v1.x0.i(w1Var.r, w1Var.N, this.Y);
        this.i4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.K7, w1Var.E3, w1Var.N, g1Var.X, w1Var.I, this.Y, 9));
        this.j4 = m0.l(w1Var, g1Var, p0Var, 46);
        this.k4 = m0.l(w1Var, g1Var, p0Var, 79);
        this.l4 = m0.l(w1Var, g1Var, p0Var, 80);
        this.m4 = dagger.internal.c.a(dagger.internal.d.a());
        this.n4 = dagger.internal.c.a(dagger.internal.d.a());
        this.o4 = dagger.internal.c.a(dagger.internal.d.a());
        this.p4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, w1Var.N, w1Var.r, g1Var.X, w1Var.f40463h, this.F, 17));
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.t, w1Var.f40463h, w1Var.r, w1Var.H5, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.s, w1Var.f40467l, w1Var.o, 0));
        dagger.internal.e eVar = w1Var.t;
        dagger.internal.a aVar = w1Var.N;
        dagger.internal.e eVar2 = g1Var.e1;
        dagger.internal.e eVar3 = g1Var.X;
        v1 v1Var = w1Var.r;
        this.q4 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(eVar, aVar, cVarA, eVar2, eVar3, v1Var, g1Var.T, w1Var.f40466k, w1Var.f40459d, w1Var.f40463h, w1Var.H5, v1Var, w1Var.L7, w1Var.K7, w1Var.s, w1Var.f40467l, this.F, this.y2, 0));
        this.r4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.r, w1Var.t, this.x2, w1Var.f40459d, w1Var.N, w1Var.f40467l, w1Var.s, w1Var.f40463h, w1Var.o, 0));
        this.s4 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(w1Var.r, w1Var.t, w1Var.p0, w1Var.N, g1Var.p1, 8));
        int i3 = 0;
        o0 o0Var = new o0(w1Var, g1Var, p0Var, 81, i3);
        o0 o0Var2 = new o0(w1Var, g1Var, p0Var, 82, i3);
        this.t4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(g1Var.X, g1Var.p1, o0Var, this.r3, w1Var.I5, w1Var.f40463h, w1Var.K7, w1Var.L7, w1Var.f40467l, w1Var.s, o0Var2, w1Var.s3, this.F, this.Y, this.y2, 0));
    }

    public final void l(in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar) {
        w1 w1Var = this.b;
        bVar.f69362c = dagger.internal.b.a(w1Var.L7);
        bVar.f69363d = dagger.internal.b.a(w1Var.K7);
        bVar.f69364e = dagger.internal.b.a(w1Var.E3);
        bVar.f69365f = dagger.internal.b.a(this.f40089c.X);
        bVar.f69366g = dagger.internal.b.a(w1Var.I);
        bVar.f69368i = dagger.internal.b.a(w1Var.N);
        bVar.f69369j = dagger.internal.b.a(w1Var.Y);
    }

    public final void m(in.swiggy.android.widget.grid.rxcards.factory.b bVar) {
        w1 w1Var = this.b;
        bVar.f72945g = dagger.internal.b.a(this.v3);
        bVar.f72946h = new in.swiggy.android.mxn.feature.dynamicwidget.g((in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.dynamicwidget.common.d) this.x.get(), (in.swiggy.android.dynamicwidget.common.b) this.y.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) this.C.get(), (in.swiggy.android.tejas.feature.dynamicwidget.network.a) this.z.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.mxn.feature.dynamicwidget.h) this.B.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) this.f40089c.X.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) w1Var.o9.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) w1Var.p9.get(), (IFeatureFlags) w1Var.f40463h.get());
    }

    public final in.swiggy.android.listingkit.utils.h n() {
        return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final Map o() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(18);
        in.swiggy.android.dovoucher.factory.a aVar = new in.swiggy.android.dovoucher.factory.a(0);
        aVar.b = (dagger.b) this.p3.f27364a;
        in.swiggy.android.widget.griddishfirst.b bVarN = in.swiggy.android.compose.screen.host.o6.n(n0VarA, GridSkuCollectionsSection.class, aVar);
        bVarN.f73057c = (dagger.b) this.t3.f27364a;
        w1 w1Var = this.b;
        bVarN.f73058d = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        bVarN.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        n0VarA.b(GridDishFirstSection.class, bVarN);
        in.swiggy.android.widget.grid.meals.b bVar = new in.swiggy.android.widget.grid.meals.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
        bVar.f72382c = (dagger.b) this.u3.f27364a;
        in.swiggy.android.dovoucher.factory.a aVarV = l0.v(n0VarA, GridMealsSection.class, bVar);
        aVarV.b = (dagger.b) this.w3.f27364a;
        in.swiggy.android.widget.grid.rxcards.similar.a aVarW = l0.w(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.restaurants.a.class, aVarV);
        aVarW.b = (dagger.b) this.x3.f27364a;
        aVarW.f73018c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarW.f73019d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarW.f73020e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        in.swiggy.android.widget.grid.rxcards.favourite.a aVarA = m0.A(n0VarA, GridSimilarRestaurantSection.class, aVarW);
        aVarA.f72949a = (dagger.b) this.D3.f27364a;
        aVarA.b = (dagger.b) this.E3.f27364a;
        aVarA.f72950c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarA.f72951d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarA.f72952e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVarA.f72953f = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        aVarA.f72954g = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVarA.f72955h = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVarA.f72956i = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        aVarA.f72957j = (SharedPreferences) w1Var.f40459d.get();
        in.swiggy.android.dovoucher.factory.a aVarJ = com.swiggy.assure.v1.x0.j(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class, aVarA);
        aVarJ.b = (dagger.b) this.F3.f27364a;
        n0VarA.b(GridGenericDinersoneRestaurantSection.class, aVarJ);
        n0VarA.b(in.swiggy.android.tejas.commons.instamart.grid.models.a.class, new in.swiggy.android.widget.grid.meals.b(da.c(w1Var), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.H3.get()));
        n0VarA.b(GridCategoryCollectionSection.class, new in.swiggy.android.widget.instamart.grid.factory.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.H3.get()));
        n0VarA.b(CompositeCardSection.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.H3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), da.c(w1Var)));
        n0VarA.b(in.swiggy.android.tejas.im.multicategory.models.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.H3.get(), 0));
        g1 g1Var = this.f40089c;
        n0VarA.b(in.swiggy.android.tejas.im.topPicks.c.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.H3.get(), n()));
        n0VarA.b(in.swiggy.android.tejas.im.valuePerception.a.class, new in.swiggy.android.widget.instamart.grid.factory.d((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), w1Var.n0(), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.H3.get(), n()));
        n0VarA.b(in.swiggy.android.tejas.im.prebook.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.H3.get(), 1));
        n0VarA.b(in.swiggy.android.tejas.im.reels.models.b.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.component.reels.c) w1Var.bb.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.H3.get(), (in.swiggy.android.instamart.repository.d) w1Var.cb.get()));
        n0VarA.b(in.swiggy.android.tejas.im.dynamicItemCard.a.class, new in.swiggy.android.widget.grid.rxcards.similar.a(g(), da.c(w1Var), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.H3.get(), (dagger.b) this.E.f27364a));
        n0VarA.b(in.swiggy.android.feature.home.bookinghud.b.class, new in.swiggy.android.feature.home.bookinghud.e());
        n0VarA.b(DineoutRestaurantSection.class, new in.swiggy.android.dodineoutwidgets.factories.l((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), new in.swiggy.android.web.intentChooser.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())), (in.swiggy.android.apputils.d0) w1Var.l3.get()));
        return n0VarA.a();
    }

    public final Map p() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(17);
        n0VarA.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
        n0VarA.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
        n0VarA.b(in.swiggy.android.dodineoutwidgets.di.a.class, in.swiggy.android.dagger.gifting.a.e());
        n0VarA.b(x6.class, i9.g());
        return n0VarA.a();
    }

    public final ImmutableMap q() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(9);
        dagger.b bVar = (dagger.b) this.x4.f27364a;
        dagger.internal.e eVar = this.q;
        n0VarA.b(TextBannerEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a(bVar, (String) eVar.get(), 2));
        n0VarA.b(DinersoneRestaurantEntity.class, new in.swiggy.android.widget_item_ticket_info.factories.b((dagger.b) this.y4.f27364a, (String) eVar.get(), (in.swiggy.android.listingkit.interfaces.e) this.t.get()));
        dagger.b bVar2 = (dagger.b) this.z4.f27364a;
        w1 w1Var = this.b;
        n0VarA.b(in.swiggy.android.tejas.feature.floatingprogressbutton.model.c.class, new in.swiggy.android.widget_item_floating_progress_button.factories.a(bVar2, (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (String) eVar.get()));
        n0VarA.b(BookingDataEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) this.B4.f27364a, (String) eVar.get(), 0));
        n0VarA.b(in.swiggy.android.tejas.feature.container.model.a.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) this.C4.f27364a, (String) eVar.get(), 1));
        n0VarA.b(EntityTileListingCardEntity.class, new in.swiggy.android.widget_item_entity_tile.factories.b((in.swiggy.android.apputils.d0) w1Var.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) this.G.f27364a, (dagger.b) this.I.f27364a, (dagger.b) this.H.f27364a, (String) eVar.get()));
        n0VarA.b(DineoutRestaurantBigTileEntity.class, e());
        n0VarA.b(DineoutRestaurantCollectionEntity.class, new in.swiggy.android.dodineoutwidgets.factories.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f40089c.X.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), e(), f()));
        n0VarA.b(DineoutRestaurantSmallTileEntity.class, f());
        return n0VarA.a();
    }

    public final ImmutableMap r() {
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

    public final in.swiggy.android.discovery.models.d s() {
        return in.swiggy.android.feature.collection.module.a.n((IFeatureFlags) this.b.f40463h.get());
    }

    public final in.swiggy.android.itemcollection.quicks.analytics.a t() {
        return new in.swiggy.android.itemcollection.quicks.analytics.a((String) this.q.get(), dagger.internal.b.a(this.b.N), (String) this.q.get());
    }

    public final in.swiggy.android.mxn.feature.reels.analytics.b u() {
        return new in.swiggy.android.mxn.feature.reels.analytics.b((in.swiggy.android.analytics.interfaces.a) this.b.N.get(), (String) this.q.get());
    }

    public final in.swiggy.android.tejas.feature.relevance.c v() {
        w1 w1Var = this.b;
        return new in.swiggy.android.tejas.feature.relevance.c(in.swiggy.android.launchApi.aggregated.b.A((Retrofit) w1Var.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
    }

    public final in.swiggy.android.widget.grid.rxcards.items.factories.b w() {
        in.swiggy.android.widget.grid.rxcards.items.factories.b bVar = new in.swiggy.android.widget.grid.rxcards.items.factories.b(1);
        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar = (in.swiggy.android.widget.grid.rxcards.dependencies.a) this.v3.get();
        aVar.getClass();
        bVar.b = aVar;
        return bVar;
    }

    public final Set x() {
        in.swiggy.android.viewmodelfactoryutils.e eVar = (in.swiggy.android.viewmodelfactoryutils.e) this.K2.get();
        in.swiggy.android.viewmodelfactoryutils.e eVar2 = (in.swiggy.android.viewmodelfactoryutils.e) this.j4.get();
        in.swiggy.android.viewmodelfactoryutils.e eVar3 = (in.swiggy.android.viewmodelfactoryutils.e) this.w4.get();
        in.swiggy.android.widget.grid.rxcards.factory.b bVar = new in.swiggy.android.widget.grid.rxcards.factory.b((in.swiggy.android.listingkit.interfaces.e) this.y3.get(), (in.swiggy.android.listingkit.interfaces.e) this.z3.get(), (in.swiggy.android.listingkit.handlers.c) this.Y.get(), (String) this.q.get(), (io.reactivex.internal.disposables.a) this.W1.get(), ((Boolean) this.f40089c.g1.get()).booleanValue(), (IFeatureFlags) this.b.f40463h.get());
        m(bVar);
        return ImmutableSet.s(eVar, eVar2, eVar3, bVar);
    }

    public final Set y() {
        return ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]);
    }

    public final in.swiggy.android.feature.listing.factories.f z() {
        in.swiggy.android.listingkit.interfaces.e eVar = (in.swiggy.android.listingkit.interfaces.e) this.t.get();
        in.swiggy.android.listingkit.interfaces.e eVar2 = (in.swiggy.android.listingkit.interfaces.e) this.u.get();
        in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) this.f40089c.X.get();
        w1 w1Var = this.b;
        in.swiggy.android.feature.listing.factories.f fVar = new in.swiggy.android.feature.listing.factories.f(eVar, eVar2, kVar, (in.swiggy.android.mvvm.e) w1Var.G5.get(), dagger.internal.b.a(w1Var.H7), dagger.internal.b.a(w1Var.Y), (String) this.q.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) this.v.f27364a, (dagger.b) this.J.f27364a, (dagger.b) this.I.f27364a, (dagger.b) this.K.f27364a, (dagger.b) this.L.f27364a, (dagger.b) this.N.f27364a, (dagger.b) this.O.f27364a, (dagger.b) this.P.f27364a, (dagger.b) this.A0.f27364a, (dagger.b) this.C0.f27364a, (dagger.b) this.c1.f27364a, (dagger.b) this.e1.f27364a, (dagger.b) this.g1.f27364a, (dagger.b) this.p1.f27364a, (dagger.b) this.y1.f27364a, (dagger.b) this.A1.f27364a, (dagger.b) this.C1.f27364a, (dagger.b) this.T1.f27364a, (dagger.b) this.U1.f27364a, (dagger.b) this.V1.f27364a, (dagger.b) this.X1.f27364a, (dagger.b) this.Y1.f27364a, (dagger.b) this.Z1.f27364a, (dagger.b) this.b2.f27364a, (dagger.b) this.c2.f27364a, (dagger.b) this.d2.f27364a, (dagger.b) this.i2.f27364a, (dagger.b) this.j2.f27364a, (dagger.b) this.k2.f27364a, (dagger.b) this.l2.f27364a, (dagger.b) this.m2.f27364a, (dagger.b) this.o2.f27364a, (dagger.b) this.p2.f27364a, (dagger.b) this.q2.f27364a, (dagger.b) this.r2.f27364a, (dagger.b) this.v2.f27364a, (dagger.b) this.A2.f27364a, (dagger.b) this.B2.f27364a, (dagger.b) this.C2.f27364a, dagger.internal.b.a(w1Var.U7), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (dagger.b) this.E2.f27364a, (dagger.b) this.F2.f27364a, (dagger.b) this.G2.f27364a, (dagger.b) this.H2.f27364a);
        fVar.f0 = (in.swiggy.android.mxn.grid.nativemxn.j) this.I2.get();
        fVar.d0 = (in.swiggy.android.listingkit.handlers.a) this.F.get();
        fVar.e0 = (in.swiggy.android.listingkit.handlers.c) this.Y.get();
        return fVar;
    }
}
