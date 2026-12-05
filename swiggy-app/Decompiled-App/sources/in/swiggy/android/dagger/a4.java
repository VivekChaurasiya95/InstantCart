package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import android.os.Handler;
import androidx.lifecycle.MutableLiveData;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.irctc.fragment.IrctcFragment;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.GridGenericDinersoneRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BalanceSummaryWidgetEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GridSkuCollectionsSection;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.CompositeCardSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridCategoryCollectionSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMealsSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.widgets.model.NudgeListingCardEntity;
import in.swiggy.android.tejas.im.clustercard.data.ClusterCardContainerEntity;
import in.swiggy.android.tejas.im.itemscard.data.ItemsCollectionCardEntity;
import in.swiggy.android.tejas.im.stackedDiscovery.data.StackedDiscoveryWidgetEntity;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class a4 implements dagger.android.b {
    public final f3 A;
    public final dagger.internal.c A0;
    public final dagger.internal.c A1;
    public final dagger.internal.c A2;
    public final f3 A3;
    public dagger.internal.e A4;
    public final f3 B;
    public final dagger.internal.c B2;
    public final f3 B3;
    public dagger.internal.e B4;
    public final f3 C;
    public final dagger.internal.c C0;
    public final dagger.internal.c C1;
    public final dagger.internal.c C2;
    public final f3 C3;
    public dagger.internal.e C4;
    public final dagger.internal.e D;
    public final dagger.internal.c D2;
    public dagger.internal.c D3;
    public dagger.internal.a D4;
    public final dagger.internal.c E;
    public final f3 E2;
    public dagger.internal.c E3;
    public f3 E4;
    public final dagger.internal.e F;
    public final dagger.internal.c F2;
    public dagger.internal.c F3;
    public dagger.internal.e F4;
    public final dagger.internal.c G;
    public final dagger.internal.c G2;
    public f3 G3;
    public dagger.internal.e G4;
    public final dagger.internal.c H;
    public final dagger.internal.c H2;
    public f3 H3;
    public f3 H4;
    public final dagger.internal.c I;
    public final dagger.internal.c I2;
    public dagger.internal.c I3;
    public f3 I4;
    public final dagger.internal.c J;
    public final f3 J2;
    public dagger.internal.c J3;
    public dagger.internal.c J4;
    public final dagger.internal.c K;
    public final dagger.internal.e K2;
    public dagger.internal.c K3;
    public f3 K4;
    public final dagger.internal.c L;
    public final dagger.internal.e L2;
    public dagger.internal.c L3;
    public f3 L4;
    public final dagger.internal.e M;
    public final dagger.internal.c M2;
    public f3 M3;
    public f3 M4;
    public final dagger.internal.c N;
    public final dagger.internal.e N2;
    public f3 N3;
    public f3 N4;
    public final dagger.internal.c O;
    public final dagger.internal.c O2;
    public dagger.internal.c O3;
    public f3 O4;
    public final dagger.internal.c P;
    public final dagger.internal.c P2;
    public dagger.internal.c P3;
    public dagger.internal.c P4;
    public final dagger.internal.c Q;
    public final dagger.internal.c Q2;
    public dagger.internal.c Q3;
    public dagger.internal.c Q4;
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
    public dagger.internal.e T4;
    public final dagger.internal.c U;
    public final dagger.internal.c U1;
    public final dagger.internal.c U2;
    public dagger.internal.c U3;
    public f3 U4;
    public final dagger.internal.c V;
    public final dagger.internal.c V1;
    public final dagger.internal.c V2;
    public f3 V3;
    public dagger.internal.c V4;
    public final dagger.internal.c W;
    public final dagger.internal.e W1;
    public final dagger.internal.c W2;
    public f3 W3;
    public dagger.internal.c W4;
    public final dagger.internal.c X;
    public final dagger.internal.c X1;
    public final f3 X2;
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
    public dagger.internal.c Z4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IrctcFragment f39309a;
    public final f3 a2;
    public final dagger.internal.c a3;
    public dagger.internal.c a4;
    public dagger.internal.c a5;
    public final w1 b;
    public final dagger.internal.c b2;
    public final dagger.internal.c b3;
    public dagger.internal.c b4;
    public dagger.internal.e b5;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z3 f39310c;
    public final dagger.internal.e c0;
    public final dagger.internal.c c1;
    public final dagger.internal.c c2;
    public final dagger.internal.c c3;
    public dagger.internal.c c4;
    public dagger.internal.e c5;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a4 f39311d = this;
    public final dagger.internal.c d2;
    public final dagger.internal.c d3;
    public dagger.internal.c d4;
    public dagger.internal.e d5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.c f39312e;
    public final dagger.internal.c e1;
    public final dagger.internal.a e2;
    public final dagger.internal.c e3;
    public dagger.internal.c e4;
    public f3 e5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f3 f39313f;
    public final f3 f2;
    public final dagger.internal.c f3;
    public f3 f4;
    public f3 f5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.c f39314g;
    public final dagger.internal.c g1;
    public final f3 g2;
    public final dagger.internal.c g3;
    public dagger.internal.c g4;
    public dagger.internal.e g5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.c f39315h;
    public final f3 h2;
    public final dagger.internal.c h3;
    public dagger.internal.c h4;
    public f3 h5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.c f39316i;
    public final dagger.internal.c i2;
    public final dagger.internal.e i3;
    public dagger.internal.c i4;
    public final dagger.internal.e i5;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f39317j;
    public final dagger.internal.c j2;
    public final dagger.internal.e j3;
    public dagger.internal.e j4;
    public final dagger.internal.e j5;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f39318k;
    public final dagger.internal.c k2;
    public final dagger.internal.c k3;
    public dagger.internal.e k4;
    public final dagger.internal.c k5;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f39319l;
    public final dagger.internal.c l2;
    public final dagger.internal.c l3;
    public dagger.internal.e l4;
    public final dagger.internal.c l5;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.c f39320m;
    public final dagger.internal.c m2;
    public final f3 m3;
    public dagger.internal.c m4;
    public final f3 m5;
    public final dagger.internal.c n;
    public final f3 n2;
    public final dagger.internal.c n3;
    public dagger.internal.c n4;
    public final dagger.internal.e n5;
    public final f3 o;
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
    public final dagger.internal.e q5;
    public final dagger.internal.e r;
    public final dagger.internal.c r2;
    public final f3 r3;
    public dagger.internal.c r4;
    public final dagger.internal.e r5;
    public final dagger.internal.e s;
    public final dagger.internal.c s2;
    public final f3 s3;
    public dagger.internal.c s4;
    public final dagger.internal.e t;
    public final dagger.internal.e t2;
    public final dagger.internal.c t3;
    public f3 t4;
    public final dagger.internal.e u;
    public final f3 u2;
    public final dagger.internal.c u3;
    public f3 u4;
    public final dagger.internal.c v;
    public final dagger.internal.c v2;
    public final f3 v3;
    public dagger.internal.c v4;
    public final f3 w;
    public final dagger.internal.c w2;
    public final dagger.internal.c w3;
    public f3 w4;
    public final f3 x;
    public final dagger.internal.e x1;
    public final f3 x2;
    public final dagger.internal.c x3;
    public dagger.internal.c x4;
    public final f3 y;
    public final dagger.internal.c y1;
    public final dagger.internal.e y2;
    public final dagger.internal.e y3;
    public dagger.internal.e y4;
    public final f3 z;
    public final dagger.internal.e z2;
    public final dagger.internal.e z3;
    public dagger.internal.e z4;

    public a4(w1 w1Var, z3 z3Var, IrctcFragment irctcFragment) {
        this.b = w1Var;
        this.f39310c = z3Var;
        this.f39309a = irctcFragment;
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
        this.f39312e = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(eVar, v1Var, eVar2, v1Var2, eVar3, eVar4, eVar5, v1Var3, v1Var3, aVar, eVar6, eVar6, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, w1Var.L, w1Var.x5, w1Var.g1, w1Var.H5, w1Var.J7, w1Var.y1, w1Var.Y1, 2));
        this.f39313f = new f3(w1Var, z3Var, this, 1, 8);
        v1 v1Var4 = w1Var.r;
        this.f39314g = l0.B(w1Var.t, w1Var.f40463h, v1Var4, w1Var.f40467l);
        this.f39315h = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.v8, 19));
        this.f39316i = dagger.internal.c.a(new in.swiggy.android.feature.featureFlags.v2.usecase.c(w1Var.f40465j, w1Var.t));
        int i2 = 8;
        this.f39317j = dagger.internal.f.a(new f3(w1Var, z3Var, this, 2, i2));
        this.f39318k = dagger.internal.f.a(new f3(w1Var, z3Var, this, 3, i2));
        this.f39319l = dagger.internal.f.a(new f3(w1Var, z3Var, this, 4, i2));
        this.f39320m = dagger.internal.c.a(new in.swiggy.android.feature.landing.viewmodel.l0(w1Var.r, w1Var.p0, z3Var.f40695k, w1Var.N, w1Var.f40467l, z3Var.f40692h, w1Var.t, w1Var.f40466k, w1Var.f40459d, w1Var.H5, w1Var.J6, w1Var.u9, w1Var.s, w1Var.G5, z3Var.f40697m, w1Var.f40463h, z3Var.f40696l, w1Var.o, w1Var.L7, w1Var.K7, w1Var.v9, 0));
        this.n = dagger.internal.c.a(new in.swiggy.android.accounts.servicelines.t(w1Var.N, z3Var.f40692h, dagger.internal.c.a(dagger.internal.d.a()), w1Var.t, w1Var.o, w1Var.L8, w1Var.f40465j, 2));
        int i3 = 8;
        this.o = new f3(w1Var, z3Var, this, 5, i3);
        this.p = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.t(dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.P7, w1Var.L9, this.o, w1Var.v, m0.w(w1Var, z3Var, this, 6), w1Var.p0, w1Var.r, new f3(w1Var, z3Var, this, 7, i3), w1Var.f40465j, w1Var.f40463h, 3)), 4));
        this.q = m0.w(w1Var, z3Var, this, 11);
        this.r = m0.w(w1Var, z3Var, this, 12);
        this.s = m0.w(w1Var, z3Var, this, 13);
        this.t = m0.w(w1Var, z3Var, this, 10);
        this.u = m0.w(w1Var, z3Var, this, 14);
        this.v = m0.d(w1Var.N, w1Var.t, m0.w(w1Var, z3Var, this, 15), w1Var.r);
        int i4 = 8;
        this.w = new f3(w1Var, z3Var, this, 16, i4);
        this.x = new f3(w1Var, z3Var, this, 17, i4);
        this.y = new f3(w1Var, z3Var, this, 18, i4);
        this.z = new f3(w1Var, z3Var, this, 19, i4);
        this.A = new f3(w1Var, z3Var, this, 20, i4);
        this.B = new f3(w1Var, z3Var, this, 21, i4);
        this.C = new f3(w1Var, z3Var, this, 22, i4);
        dagger.internal.e eVarW = m0.w(w1Var, z3Var, this, 23);
        this.D = eVarW;
        this.E = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.x, this.y, w1Var.L7, z3Var.f40692h, this.z, w1Var.U7, w1Var.f40465j, this.A, this.B, this.C, eVarW, w1Var.W7, w1Var.o9, w1Var.p9, w1Var.f40463h, 1));
        dagger.internal.e eVarW2 = m0.w(w1Var, z3Var, this, 24);
        this.F = eVarW2;
        int i5 = 3;
        this.G = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.w, this.E, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, z3Var.f40692h, w1Var.l3, eVarW2, i5));
        this.H = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.w, this.E, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, z3Var.f40692h, w1Var.l3, this.F, i5));
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.w, this.E, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, z3Var.f40692h, w1Var.l3, this.F, i5));
        this.I = cVarA;
        this.J = in.swiggy.android.compose.screen.host.o6.j(l0.r(w1Var.l3, w1Var.N, this.G, this.H, cVarA));
        this.K = dagger.internal.c.a(dagger.internal.d.a());
        this.L = k0.e(w1Var.N, w1Var.r, w1Var.f40463h);
        dagger.internal.e eVarW3 = m0.w(w1Var, z3Var, this, 25);
        this.M = eVarW3;
        this.N = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.r, w1Var.K7, w1Var.L7, z3Var.f40692h, w1Var.N, w1Var.t, eVarW3, w1Var.l3, 3));
        v1 v1Var5 = w1Var.K7;
        v1 v1Var6 = w1Var.L7;
        this.O = m0.f(w1Var.N, z3Var.f40692h, v1Var5, v1Var6);
        this.P = k0.c(w1Var.N, w1Var.t);
        this.Q = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.R = l0.q(w1Var.r, w1Var.N);
        this.S = in.swiggy.android.compose.screen.host.o6.z(w1Var.N, w1Var.r, w1Var.t);
        this.T = k0.l(w1Var.r, w1Var.N);
        this.U = k0.m(w1Var.r, w1Var.N, w1Var.t);
        this.V = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.W = m0.g(w1Var.N, w1Var.r, w1Var.u5);
        this.X = l0.z(w1Var.N, w1Var.r);
        this.Y = m0.w(w1Var, z3Var, this, 26);
        this.Z = m0.w(w1Var, z3Var, this, 27);
        this.c0 = m0.w(w1Var, z3Var, this, 28);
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
        dagger.internal.e eVarW4 = m0.w(w1Var, z3Var, this, 29);
        this.x1 = eVarW4;
        this.y1 = m0.c(w1Var.N, z3Var.f40692h, eVarW4);
        this.A1 = k0.u(w1Var.N, z3Var.f40692h);
        v1 v1Var17 = w1Var.u5;
        this.C1 = l0.e(w1Var.N, z3Var.f40692h, v1Var17, w1Var.r);
        v1 v1Var18 = w1Var.u5;
        this.T1 = l0.e(w1Var.N, z3Var.f40692h, v1Var18, w1Var.r);
        this.U1 = in.swiggy.android.compose.screen.host.o6.h(w1Var.N, w1Var.r, z3Var.f40692h);
        this.V1 = l0.f(w1Var.N, w1Var.r);
        dagger.internal.e eVarW5 = m0.w(w1Var, z3Var, this, 30);
        this.W1 = eVarW5;
        this.X1 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.r, this.x1, z3Var.f40692h, eVarW5, 4));
        this.Y1 = k0.d(w1Var.N, w1Var.t, w1Var.u5, w1Var.r);
        this.Z1 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.f40460e, w1Var.r, w1Var.U7, z3Var.f40692h, 12));
        f3 f3Var = new f3(w1Var, z3Var, this, 31, 8);
        this.a2 = f3Var;
        this.b2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, f3Var, this.F, 5));
        this.c2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.a2, this.F, z3Var.f40692h, w1Var.Q, 2));
        this.d2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.a2, this.F, 5));
        dagger.internal.a aVar5 = new dagger.internal.a();
        this.e2 = aVar5;
        int i6 = 8;
        this.f2 = new f3(w1Var, z3Var, this, 33, i6);
        this.g2 = new f3(w1Var, z3Var, this, 34, i6);
        f3 f3Var2 = new f3(w1Var, z3Var, this, 32, i6);
        this.h2 = f3Var2;
        this.i2 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.a2, this.F, w1Var.K7, aVar5, w1Var.H7, f3Var2));
        this.j2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, w1Var.t, w1Var.u5, w1Var.N, z3Var.f40692h, w1Var.f40463h, 18));
        v1 v1Var19 = w1Var.r;
        this.k2 = m0.e(w1Var.N, w1Var.t, z3Var.f40692h, v1Var19, w1Var.u5);
        v1 v1Var20 = w1Var.r;
        this.l2 = l0.d(w1Var.N, w1Var.t, z3Var.f40692h, v1Var20, w1Var.u5);
        this.m2 = k0.k(dagger.internal.f.a(new f3(w1Var, z3Var, this, 35, 8)), w1Var.o, w1Var.r, w1Var.N, z3Var.f40692h);
        f3 f3Var3 = new f3(w1Var, z3Var, this, 36, 8);
        this.n2 = f3Var3;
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
        this.o2 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar19, v1Var21, eVar20, v1Var22, eVar21, eVar22, eVar23, v1Var23, v1Var23, aVar6, eVar24, eVar24, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, z3Var.f40692h, f3Var3, w1Var.Y, 1));
        this.p2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.K7, w1Var.L7, w1Var.N, w1Var.r, w1Var.U7, 11));
        this.q2 = l0.m(z3Var.f40692h, w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d);
        this.r2 = k0.t(w1Var.N);
        this.s2 = k0.z(w1Var.r, w1Var.t);
        this.t2 = m0.w(w1Var, z3Var, this, 38);
        this.u2 = new f3(w1Var, z3Var, this, 37, 8);
        dagger.internal.c cVarA2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.f40467l, w1Var.N, w1Var.f40466k, w1Var.r, w1Var.f40463h, w1Var.Y, w1Var.f40459d, w1Var.K7, w1Var.L7, w1Var.o, w1Var.f40465j, w1Var.s3, 1));
        this.v2 = cVarA2;
        this.w2 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(this.q, (dagger.internal.e) w1Var.r, w1Var.t, (dagger.internal.e) w1Var.N, z3Var.f40692h, (dagger.internal.e) this.s2, (dagger.internal.e) this.u2, cVarA2, w1Var.f40466k, (dagger.internal.e) w1Var.Z, w1Var.f40463h, this.F));
        this.x2 = new f3(w1Var, z3Var, this, 39, 8);
        this.y2 = m0.w(w1Var, z3Var, this, 40);
        dagger.internal.e eVarW6 = m0.w(w1Var, z3Var, this, 41);
        this.z2 = eVarW6;
        this.A2 = l0.o(z3Var.f40692h, w1Var.r, w1Var.N, this.y2, eVarW6);
        dagger.internal.e eVarW7 = m0.w(w1Var, z3Var, this, 42);
        v1 v1Var24 = w1Var.r;
        f3 f3Var4 = this.x2;
        dagger.internal.e eVar25 = w1Var.t;
        dagger.internal.e eVar26 = w1Var.r9;
        dagger.internal.e eVar27 = this.W1;
        this.B2 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(v1Var24, f3Var4, eVar25, eVar26, eVar27, w1Var.o, z3Var.f40692h, eVar27, this.A2, z3Var.f40695k, eVarW7, w1Var.N, w1Var.j9, this.F, 1));
        this.C2 = l0.c(w1Var.N, w1Var.Y, w1Var.H7);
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
        this.D2 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar28, v1Var25, eVar29, v1Var26, eVar30, eVar31, eVar32, v1Var27, v1Var27, aVar7, eVar33, eVar33, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, z3Var.f40692h, this.n2, w1Var.Y, 1));
        this.E2 = new f3(w1Var, z3Var, this, 43, 8);
        dagger.internal.c cVarT = l0.t(w1Var.L7, w1Var.K7, z3Var.f40695k);
        dagger.internal.a aVar8 = w1Var.N;
        this.F2 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(aVar8, z3Var.f40692h, this.E, this.E2, cVarT, this.e2, w1Var.s9, w1Var.f40466k, w1Var.f40465j, w1Var.l3, this.W1, w1Var.u5, aVar8, w1Var.t9, w1Var.f40459d));
        this.G2 = l0.b(w1Var.N, z3Var.f40692h);
        this.H2 = m0.b(w1Var.N, z3Var.f40692h);
        this.I2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, this.M, z3Var.f40692h, w1Var.f40459d, w1Var.t, w1Var.r, 6));
        int i7 = 8;
        this.J2 = new f3(w1Var, z3Var, this, 44, i7);
        this.K2 = dagger.internal.b.b(new f3(w1Var, z3Var, this, 9, i7));
        this.L2 = m0.w(w1Var, z3Var, this, 46);
        this.M2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.x1, this.J2, z3Var.n, this.Y, w1Var.L9, 12));
        dagger.internal.e eVarW8 = m0.w(w1Var, z3Var, this, 47);
        this.N2 = eVarW8;
        int i8 = 2;
        this.O2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.x1, this.J2, z3Var.n, this.Y, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.F, eVarW8, i8));
        this.P2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.x1, this.J2, z3Var.n, this.Y, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.F, this.N2, i8));
        this.Q2 = dagger.internal.c.a(dagger.internal.d.a());
        this.R2 = m0.w(w1Var, z3Var, this, 48);
        this.S2 = k0.h(in.swiggy.android.compose.screen.host.o6.k(this.p2, w1Var.N, w1Var.f40459d, z3Var.f40692h), w1Var.r);
        this.T2 = k0.f(this.c2);
        this.U2 = l0.j(w1Var.t);
        this.V2 = l0.p(w1Var.G5);
        this.W2 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.x1, w1Var.U7, w1Var.Ra, w1Var.f40463h, w1Var.r, w1Var.W7, w1Var.Sa, w1Var.K7, w1Var.L7, this.Y, 2));
        f3 f3Var5 = new f3(w1Var, z3Var, this, 49, 8);
        this.X2 = f3Var5;
        dagger.internal.c cVarA3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, f3Var5, this.x1, w1Var.f40465j, w1Var.Sa, w1Var.f40463h, 15));
        this.Y2 = cVarA3;
        this.Z2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.N, w1Var.r, w1Var.f40465j, w1Var.f40459d, w1Var.f40466k, this.W2, cVarA3, new f3(w1Var, z3Var, this, 50, 8), w1Var.Ra, w1Var.f40463h));
        this.a3 = k0.o(w1Var.l3, this.D, w1Var.s9, w1Var.n9);
        dagger.internal.c cVarI = k0.i(w1Var.m7);
        this.b3 = cVarI;
        this.c3 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.w, this.W2, this.Y2, this.a3, this.E, w1Var.K7, z3Var.f40691g, w1Var.L7, cVarI, w1Var.s3));
        this.d3 = dagger.internal.c.a(dagger.internal.d.a());
        this.e3 = l0.h(k0.y(w1Var.s9, w1Var.n9, w1Var.l3), this.D);
        this.f3 = k0.g(k0.j(w1Var.s9, w1Var.n9, w1Var.l3), this.D);
        this.g3 = l0.A(this.Y);
        this.h3 = k0.C(this.B2);
        this.i3 = m0.w(w1Var, z3Var, this, 51);
        dagger.internal.e eVarW9 = m0.w(w1Var, z3Var, this, 52);
        this.j3 = eVarW9;
        this.k3 = k0.w(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.t, w1Var.r, w1Var.f40459d, w1Var.Y, w1Var.f40467l, this.i3, eVarW9, 8)));
        this.l3 = k0.b(w1Var.N, l0.k(w1Var.f40463h, l0.u(w1Var.K7, w1Var.L7, w1Var.r, w1Var.N)), this.Y);
        this.m3 = new f3(w1Var, z3Var, this, 53, 8);
        this.n3 = l0.i(in.swiggy.android.compose.screen.host.o6.A(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.r, w1Var.t, this.m3, w1Var.Fa, w1Var.Va, m0.h(w1Var.K7, w1Var.y9, w1Var.L7, w1Var.r, w1Var.f40459d), z3Var.q))), w1Var.K7, w1Var.L7, w1Var.N);
        this.o3 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, z3Var.f40692h, w1Var.o, w1Var.l3, 1));
        this.p3 = l0.g(this.o3, dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, z3Var.f40692h, w1Var.o, w1Var.l3, 0)));
        dagger.internal.c cVarX = k0.x(w1Var.t);
        this.q3 = cVarX;
        int i9 = 8;
        f3 f3Var6 = new f3(w1Var, z3Var, this, 55, i9);
        f3 f3Var7 = new f3(w1Var, z3Var, this, 56, i9);
        f3 f3Var8 = new f3(w1Var, z3Var, this, 57, i9);
        this.r3 = f3Var8;
        f3 f3Var9 = new f3(w1Var, z3Var, this, 58, i9);
        this.s3 = f3Var9;
        this.t3 = dagger.internal.c.a(new in.swiggy.android.widget.griddishfirst.f(w1Var.L9, w1Var.r, w1Var.f40463h, w1Var.L7, w1Var.K7, z3Var.f40695k, w1Var.o, z3Var.f40692h, this.W1, w1Var.f40466k, w1Var.f40459d, w1Var.u5, w1Var.f40467l, w1Var.s, this.y2, w1Var.s3, cVarX, f3Var6, f3Var7, f3Var8, f3Var9, this.y, this.C, this.z, w1Var.f40465j, this.B, w1Var.o9, w1Var.p9, w1Var.H5, z3Var.f40697m, this.z2, this.Y, this.F, new f3(w1Var, z3Var, this, 59, i9)));
        this.u3 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.l3, this.E2, this.q3, z3Var.f40697m, 1));
        int i10 = 8;
        this.v3 = new f3(w1Var, z3Var, this, 61, i10);
        this.w3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.t, w1Var.r, w1Var.N, z3Var.f40692h, w1Var.f40466k, w1Var.f40459d, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.q3, new f3(w1Var, z3Var, this, 60, i10), 5));
        this.x3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.f40466k, w1Var.f40459d, w1Var.t, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.q3, new f3(w1Var, z3Var, this, 62, 8), 6));
        this.y3 = m0.w(w1Var, z3Var, this, 65);
        this.z3 = m0.w(w1Var, z3Var, this, 66);
        int i11 = 8;
        this.A3 = new f3(w1Var, z3Var, this, 64, i11);
        this.B3 = new f3(w1Var, z3Var, this, 63, i11);
        this.C3 = new f3(w1Var, z3Var, this, 67, i11);
        j();
        dagger.internal.c cVar25 = this.X3;
        w1 w1Var2 = this.b;
        this.Y3 = com.swiggy.assure.v1.x0.g(cVar25, w1Var2.r);
        this.Z3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(this.V3, this.W3, w1Var2.N, 17));
        this.a4 = in.swiggy.android.compose.screen.host.o6.d(w1Var2.N);
        z3 z3Var2 = this.f39310c;
        this.b4 = in.swiggy.android.compose.screen.host.o6.l(z3Var2.f40692h);
        this.c4 = in.swiggy.android.compose.screen.host.o6.l(z3Var2.f40692h);
        int i12 = 8;
        this.d4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var2.u5, z3Var2.f40691g, w1Var2.N, w1Var2.K7, w1Var2.L7, w1Var2.r, i12));
        this.e4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var2.u5, z3Var2.f40691g, w1Var2.N, w1Var2.K7, w1Var2.L7, w1Var2.r, i12));
        a4 a4Var = this.f39311d;
        this.f4 = new f3(w1Var2, z3Var2, a4Var, 76, 8);
        this.g4 = dagger.internal.c.a(dagger.internal.d.a());
        this.h4 = com.swiggy.assure.v1.x0.i(w1Var2.r, w1Var2.N, this.Y);
        this.i4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var2.K7, w1Var2.E3, w1Var2.N, z3Var2.f40692h, w1Var2.I, this.Y, 9));
        this.j4 = dagger.internal.b.b(new f3(w1Var2, z3Var2, a4Var, 45, 8));
        this.k4 = m0.w(w1Var2, z3Var2, a4Var, 78);
        this.l4 = m0.w(w1Var2, z3Var2, a4Var, 79);
        this.m4 = dagger.internal.c.a(dagger.internal.d.a());
        this.n4 = dagger.internal.c.a(dagger.internal.d.a());
        this.o4 = dagger.internal.c.a(dagger.internal.d.a());
        this.p4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var2.u5, w1Var2.N, w1Var2.r, z3Var2.f40692h, w1Var2.f40463h, this.F, 17));
        dagger.internal.c cVarA4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var2.t, w1Var2.f40463h, w1Var2.r, w1Var2.H5, w1Var2.N, w1Var2.f40466k, w1Var2.f40459d, w1Var2.s, w1Var2.f40467l, w1Var2.o, 0));
        dagger.internal.e eVar34 = w1Var2.t;
        dagger.internal.a aVar9 = w1Var2.N;
        dagger.internal.e eVar35 = z3Var2.f40697m;
        dagger.internal.e eVar36 = z3Var2.f40692h;
        v1 v1Var28 = w1Var2.r;
        this.q4 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(eVar34, aVar9, cVarA4, eVar35, eVar36, v1Var28, z3Var2.f40695k, w1Var2.f40466k, w1Var2.f40459d, w1Var2.f40463h, w1Var2.H5, v1Var28, w1Var2.L7, w1Var2.K7, w1Var2.s, w1Var2.f40467l, this.F, this.z2, 0));
        this.r4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var2.r, w1Var2.t, this.y2, w1Var2.f40459d, w1Var2.N, w1Var2.f40467l, w1Var2.s, w1Var2.f40463h, w1Var2.o, 0));
        this.s4 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(w1Var2.r, w1Var2.t, w1Var2.p0, w1Var2.N, z3Var2.r, 8));
        int i13 = 8;
        this.t4 = new f3(w1Var2, z3Var2, a4Var, 80, i13);
        this.u4 = new f3(w1Var2, z3Var2, a4Var, 81, i13);
        h();
        i();
        int i14 = 8;
        this.i5 = dagger.internal.b.b(new f3(w1Var, z3Var, this, 113, i14));
        this.j5 = m0.w(w1Var, z3Var, this, 112);
        dagger.internal.c cVar26 = m6.f40001a;
        this.k5 = cVar26;
        this.l5 = cVar26;
        this.m5 = new f3(w1Var, z3Var, this, 0, i14);
        this.n5 = m0.w(w1Var, z3Var, this, 115);
        this.o5 = m0.w(w1Var, z3Var, this, 116);
        this.p5 = m0.w(w1Var, z3Var, this, 117);
        this.q5 = m0.w(w1Var, z3Var, this, Ed448PrivateKeyParameters.SIGNATURE_SIZE);
        this.r5 = m0.w(w1Var, z3Var, this, 118);
    }

    public static void b(a4 a4Var, in.swiggy.android.feature.listing.factories.c cVar) {
        cVar.W = (in.swiggy.android.apputils.d0) a4Var.b.l3.get();
    }

    public static void c(a4 a4Var, in.swiggy.android.irctc.fragment.d dVar) {
        w1 w1Var = a4Var.b;
        dVar.f30499g = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
        w1Var.B();
        dVar.f30500h = (in.swiggy.android.compass.defaulting.d) w1Var.x1.get();
        dVar.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) w1Var.I5.get();
        dVar.f30502j = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        dVar.f30503k = (SharedPreferences) w1Var.f40459d.get();
        dVar.f30504l = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        dVar.f30505m = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        dVar.n = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        dVar.o = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        dVar.p = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        dVar.q = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        dVar.r = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
        dVar.s = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        dVar.t = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
        dVar.v = w1Var.u();
        dVar.w = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        dVar.x = (dagger.b) a4Var.f39312e.f27364a;
        dVar.y = (in.swiggy.android.ratingkit.a) a4Var.f39313f.get();
        dVar.z = (in.swiggy.android.lottieloader.k) w1Var.M2.get();
        dVar.A = (dagger.b) a4Var.f39314g.f27364a;
        dVar.B = (dagger.b) a4Var.f39315h.f27364a;
        dVar.C = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        dVar.D = (dagger.b) w1Var.F7.f27364a;
        dVar.E = (dagger.b) a4Var.f39316i.f27364a;
        dVar.F = (IFeatureFlags) w1Var.f40463h.get();
        dVar.m2 = new in.swiggy.android.tejas.feature.landing.a(new in.swiggy.android.tejas.feature.landing.d(in.swiggy.android.config.e.l((Retrofit) w1Var.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get()), (in.swiggy.android.tejas.commons.transformers.c) a4Var.f39317j.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) a4Var.f39318k.get(), (in.swiggy.android.tejas.commons.transformers.c) a4Var.f39319l.get());
        dVar.n2 = (in.swiggy.android.feature.landing.croutonbanner.b) w1Var.C9.get();
        z3 z3Var = a4Var.f39310c;
        dVar.r2 = (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get();
        dVar.s2 = (dagger.b) a4Var.f39320m.f27364a;
        dVar.t2 = (dagger.b) a4Var.n.f27364a;
        dVar.u2 = (dagger.b) a4Var.p.f27364a;
        dVar.v2 = (in.swiggy.android.landingkit.b) w1Var.eb.get();
        dVar.w2 = (IMroCartService) w1Var.p0.get();
        dVar.x2 = dagger.internal.b.a(a4Var.e2);
        dVar.y2 = dagger.internal.b.a(a4Var.D4);
        dVar.z2 = (io.reactivex.processors.b) a4Var.D.get();
        dVar.B2 = (in.swiggy.android.discovery.timetracker.a) w1Var.oa.get();
        dVar.C2 = (dagger.b) w1Var.wb.f27364a;
        dVar.D2 = (in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c) a4Var.c5.get();
        dVar.E2 = (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get();
        dVar.F2 = (io.reactivex.processors.c) w1Var.X8.get();
        dVar.H2 = dagger.internal.b.a(a4Var.e5);
        dVar.I2 = (in.swiggy.android.dish.impl.a) a4Var.y2.get();
        dVar.J2 = dagger.internal.b.a(a4Var.h2);
        dVar.K2 = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
        dVar.l4 = dagger.internal.b.a(a4Var.T4);
        dVar.o4 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
        dVar.p4 = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        dVar.q4 = (in.swiggy.android.splashcommon.b) z3Var.t.get();
        dVar.r4 = new in.swiggy.android.apputils.usecase.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
        dVar.s4 = (in.swiggy.android.fragments.p004dynamicwidget.k) w1Var.c8.get();
        dVar.u4 = (in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a) a4Var.f5.get();
        dagger.internal.b.a(w1Var.jb);
        dVar.v4 = dagger.internal.b.a(w1Var.kb);
        dVar.w4 = (c) z3Var.f40694j.get();
        dVar.y4 = dagger.internal.b.a(w1Var.ib);
        dVar.z4 = dagger.internal.b.a(w1Var.hb);
        dVar.A4 = dagger.internal.b.a(w1Var.gb);
        dVar.B4 = (in.swiggy.android.swiggylocation.base.a) w1Var.f40468m.get();
        dVar.L4 = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        dVar.G2 = (in.swiggy.android.commonapp_kit.feature.header.location.a) a4Var.g5.get();
        dVar.h5 = (in.swiggy.android.repositories.listing.d) w1Var.G7.get();
        dVar.j5 = (in.swiggy.android.apputils.relevance.a) a4Var.h5.get();
        dVar.k5 = dagger.internal.b.a(a4Var.k5);
        dVar.l5 = dagger.internal.b.a(a4Var.l5);
        dVar.r5 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        dVar.s5 = (in.swiggy.android.giftingCart.d) z3Var.q.get();
        dVar.t5 = dagger.internal.b.a(z3Var.L);
        dVar.u5 = (in.swiggy.android.apputils.c0) w1Var.s3.get();
        dVar.v5 = new in.swiggy.android.dochatbot.databinding.b(dagger.internal.b.a(w1Var.f40464i));
        dVar.w5 = (ICartServiceProvider) z3Var.f40695k.get();
        dVar.x5 = (in.swiggy.android.repositories.cart.interfaces.f) w1Var.X1.get();
        dVar.y5 = dagger.internal.b.a(z3Var.f40697m);
        dVar.z5 = dagger.internal.b.a(w1Var.a2);
        dVar.A5 = dagger.internal.b.a(w1Var.W1);
        dVar.B5 = (in.swiggy.android.mndutils.interfaces.p) z3Var.f40691g.get();
        dVar.M7 = new in.swiggy.android.tejas.feature.address.v2.usecase.d(w1Var.d());
        dVar.N7 = (in.swiggy.android.tejas.feature.irctc.a) w1Var.Z1.get();
        dVar.O7 = (ICartOperationsService) w1Var.A0.get();
        dVar.P7 = dagger.internal.b.a(w1Var.Fb);
        dVar.m8 = new in.swiggy.android.discovery.usecases.e((in.swiggy.android.mndutils.h) w1Var.q9.get(), a4Var.x(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) a4Var.q.get(), (Handler) a4Var.t2.get());
        dVar.q8 = (dagger.b) a4Var.v2.f27364a;
        dVar.r8 = dagger.internal.b.a(w1Var.P);
    }

    public static void d(a4 a4Var, in.swiggy.android.widget.item.meals.d dVar) {
        dVar.f74521e = a4Var.f();
        dVar.f74522f = (in.swiggy.android.dish.impl.a) a4Var.y2.get();
        w1 w1Var = a4Var.b;
        dVar.f74523g = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        dVar.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        dVar.f74525i = (IFeatureFlags) w1Var.f40463h.get();
        dVar.f74526j = (SharedPreferences) w1Var.f40459d.get();
        dVar.f74527k = (in.swiggy.android.apputils.c0) w1Var.s3.get();
        dVar.f74520d = (in.swiggy.android.dishkit.interfaces.a) a4Var.z2.get();
        dVar.f74528l = (in.swiggy.android.listingkit.handlers.c) a4Var.Y.get();
    }

    public static void e(a4 a4Var, in.swiggy.android.feature.listing.factories.f fVar) {
        fVar.f0 = (in.swiggy.android.mxn.grid.nativemxn.j) a4Var.J2.get();
        fVar.d0 = (in.swiggy.android.listingkit.handlers.a) a4Var.F.get();
        fVar.e0 = (in.swiggy.android.listingkit.handlers.c) a4Var.Y.get();
    }

    public final Set A() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) this.a4.f27364a));
    }

    public final Set B() {
        in.swiggy.android.dynamicwidget.common.theme.d dVarF = f();
        dagger.b bVar = (dagger.b) this.R3.f27364a;
        in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.H3.get();
        in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) this.f39310c.f40692h.get();
        in.swiggy.android.gridsectionfactory.view.a aVar2 = (in.swiggy.android.gridsectionfactory.view.a) this.f2.get();
        w1 w1Var = this.b;
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(dVarF, bVar, aVar, kVar, aVar2, dagger.internal.b.a(w1Var.E3), dagger.internal.b.a(w1Var.La), (SharedPreferences) w1Var.I.get()));
    }

    public final Set C() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) this.Z3.f27364a));
    }

    public final Set D() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) this.T3.f27364a));
    }

    public final Set E() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) this.Q3.f27364a));
    }

    public final Set F() {
        w1 w1Var = this.b;
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (dagger.b) this.b4.f27364a, (dagger.b) this.c4.f27364a));
    }

    public final Set G() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) this.S3.f27364a));
    }

    public final Set H() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) this.d4.f27364a, (dagger.b) this.e4.f27364a));
    }

    public final Set I() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) this.Y3.f27364a));
    }

    public final Set J() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) this.i4.f27364a));
    }

    public final Set K() {
        in.swiggy.android.viewmodelfactoryutils.e eVar = (in.swiggy.android.viewmodelfactoryutils.e) this.K2.get();
        in.swiggy.android.viewmodelfactoryutils.e eVar2 = (in.swiggy.android.viewmodelfactoryutils.e) this.j4.get();
        in.swiggy.android.viewmodelfactoryutils.e eVar3 = (in.swiggy.android.viewmodelfactoryutils.e) this.y4.get();
        in.swiggy.android.widget.grid.rxcards.factory.b bVar = new in.swiggy.android.widget.grid.rxcards.factory.b((in.swiggy.android.listingkit.interfaces.e) this.y3.get(), (in.swiggy.android.listingkit.interfaces.e) this.z3.get(), (in.swiggy.android.listingkit.handlers.c) this.Y.get(), (String) this.q.get(), (io.reactivex.internal.disposables.a) this.W1.get(), ((Boolean) this.f39310c.n.get()).booleanValue(), (IFeatureFlags) this.b.f40463h.get());
        l(bVar);
        return ImmutableSet.s(eVar, eVar2, eVar3, bVar);
    }

    public final Set L() {
        return ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]);
    }

    public final in.swiggy.android.perfmetrics.l M() {
        return new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final in.swiggy.android.dynamicwidget.common.theme.d f() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
    }

    public final in.swiggy.android.tejas.feature.crosspollination.repository.b g() {
        return new in.swiggy.android.tejas.feature.crosspollination.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.g((Retrofit) this.b.G3.get()));
    }

    public final void h() {
        z3 z3Var = this.f39310c;
        dagger.internal.e eVar = z3Var.f40692h;
        dagger.internal.e eVar2 = z3Var.r;
        f3 f3Var = this.t4;
        w1 w1Var = this.b;
        this.v4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(eVar, eVar2, f3Var, this.r3, w1Var.I5, w1Var.f40463h, w1Var.K7, w1Var.L7, w1Var.f40467l, w1Var.s, this.u4, w1Var.s3, this.F, this.Y, this.z2, 0));
        a4 a4Var = this.f39311d;
        this.w4 = new f3(w1Var, z3Var, a4Var, 82, 8);
        dagger.internal.e eVarW = m0.w(w1Var, z3Var, a4Var, 83);
        this.x4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.r, w1Var.t, w1Var.f40459d, w1Var.H5, w1Var.N, w1Var.u5, w1Var.o, w1Var.f40466k, this.y2, this.a2, this.w4, this.F, eVarW, 0));
        int i2 = 8;
        this.y4 = dagger.internal.b.b(new f3(w1Var, z3Var, a4Var, 77, i2));
        dagger.internal.a.a(this.e2, new f3(w1Var, z3Var, a4Var, 8, i2));
        this.z4 = m0.w(w1Var, z3Var, a4Var, 85);
        this.A4 = m0.w(w1Var, z3Var, a4Var, 86);
        this.B4 = m0.w(w1Var, z3Var, a4Var, 87);
        this.C4 = m0.w(w1Var, z3Var, a4Var, 88);
        this.D4 = new dagger.internal.a();
        this.E4 = new f3(w1Var, z3Var, a4Var, 90, i2);
        this.F4 = dagger.internal.f.a(new f3(w1Var, z3Var, a4Var, 93, i2));
        this.G4 = dagger.internal.f.a(new f3(w1Var, z3Var, a4Var, 94, i2));
        this.H4 = new f3(w1Var, z3Var, a4Var, 92, i2);
        this.I4 = new f3(w1Var, z3Var, a4Var, 91, i2);
        this.J4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.E4, z3Var.f40692h, w1Var.f40463h, w1Var.Ja, this.I4, z3Var.f40691g, dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.L7, w1Var.o, w1Var.K7, k0.p(w1Var.r, w1Var.f40467l))), this.H3, this.Y, 5));
        int i3 = 8;
        this.K4 = new f3(w1Var, z3Var, a4Var, 89, i3);
        this.L4 = new f3(w1Var, z3Var, a4Var, 95, i3);
        this.M4 = new f3(w1Var, z3Var, a4Var, 96, i3);
        this.N4 = new f3(w1Var, z3Var, a4Var, 97, i3);
        this.O4 = new f3(w1Var, z3Var, a4Var, 98, i3);
    }

    public final void i() {
        w1 w1Var = this.b;
        dagger.internal.a aVar = w1Var.N;
        dagger.internal.e eVar = w1Var.t;
        dagger.internal.a aVar2 = this.D4;
        z3 z3Var = this.f39310c;
        this.P4 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.w, aVar, eVar, this.f2, aVar2, z3Var.f40692h, this.J2, this.E, this.H3, this.K4, this.E4, w1Var.E3, w1Var.I, this.L4, w1Var.Y, w1Var.v, this.M4, this.N4, this.O4, this.M3, w1Var.f40463h, 2));
        this.Q4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.U7, w1Var.Ka, w1Var.La, this.X2, z3Var.f40692h, 0));
        int i2 = 8;
        a4 a4Var = this.f39311d;
        this.R4 = dagger.internal.b.b(new f3(w1Var, z3Var, a4Var, 100, i2));
        this.S4 = m0.w(w1Var, z3Var, a4Var, 101);
        this.T4 = m0.w(w1Var, z3Var, a4Var, 99);
        this.U4 = new f3(w1Var, z3Var, a4Var, 102, i2);
        this.V4 = in.swiggy.android.compose.screen.host.o6.i(w1Var.N, w1Var.K7, w1Var.L7);
        this.W4 = k0.n(w1Var.r, w1Var.f40463h);
        dagger.internal.c cVarG = in.swiggy.android.compose.screen.host.o6.g(w1Var.N, w1Var.Y, w1Var.K7, w1Var.L7);
        f3 f3Var = new f3(w1Var, z3Var, a4Var, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE, 8);
        this.X4 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(w1Var.K7, w1Var.L7, w1Var.E3, w1Var.f40459d, w1Var.La, w1Var.I, this.H3, this.U4, w1Var.Y, w1Var.H7, w1Var.f40465j, this.N3, this.q3, this.V4, this.W4, cVarG, w1Var.t, f3Var, w1Var.f40463h, this.Y, this.N2, 3));
        this.Y4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(new f3(w1Var, z3Var, a4Var, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE, 8), w1Var.f40463h, 27));
        dagger.internal.c cVarA = k0.a(w1Var.N);
        this.Z4 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(w1Var.N, z3Var.f40692h, w1Var.u5, w1Var.s, w1Var.K7, w1Var.L7, w1Var.f40459d, w1Var.l3, this.F, w1Var.Y, this.Y4, cVarA, w1Var.f40463h, this.N2, 4));
        this.a5 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.l3, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, z3Var.f40692h, w1Var.U7, 2));
        int i3 = 8;
        dagger.internal.a.a(this.D4, dagger.internal.b.b(new f3(w1Var, z3Var, a4Var, 84, i3)));
        this.b5 = m0.w(w1Var, z3Var, a4Var, PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE);
        this.c5 = m0.w(w1Var, z3Var, a4Var, PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE);
        this.d5 = dagger.internal.b.b(new f3(w1Var, z3Var, a4Var, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, i3));
        this.e5 = new f3(w1Var, z3Var, a4Var, PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE, i3);
        this.f5 = new f3(w1Var, z3Var, a4Var, 109, i3);
        this.g5 = m0.w(w1Var, z3Var, a4Var, 110);
        this.h5 = new f3(w1Var, z3Var, a4Var, 111, i3);
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        IrctcFragment irctcFragment = (IrctcFragment) obj;
        z3 z3Var = this.f39310c;
        irctcFragment.O = (dagger.android.c) ((v3) z3Var.K).get();
        irctcFragment.Q = this.m5;
        w1 w1Var = this.b;
        irctcFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        irctcFragment.Y = dagger.internal.b.a(w1Var.E2);
        irctcFragment.c0 = (in.swiggy.android.feature.landing.service.g) this.q5.get();
        irctcFragment.p0 = (in.swiggy.android.discovery.services.a) this.r5.get();
        irctcFragment.A0 = (in.swiggy.android.mndutils.interfaces.p) z3Var.f40691g.get();
        irctcFragment.C0 = in.swiggy.android.config.e.f(ImmutableSet.u(in.swiggy.android.tejas.dinersone.feature.dineout.a.h((in.swiggy.android.repositories.interfaces.a) w1Var.o.get()), in.swiggy.android.widget.grid.rxcards.view.di.a.m(), in.swiggy.android.widget.grid.rxcards.view.di.a.g(), in.swiggy.android.tejas.feature.trackv3.b.f(), in.swiggy.android.tejas.feature.trackv3.b.m(), in.swiggy.android.tejas.feature.trackv3.b.g(), in.swiggy.android.widget.grid.rxcards.view.di.a.h(), in.swiggy.android.tejas.feature.trackv3.b.c(), in.swiggy.android.widget.grid.rxcards.view.di.a.c(), in.swiggy.android.tejas.dinersone.feature.dineout.a.d(), in.swiggy.android.widget.grid.rxcards.view.di.a.p(), in.swiggy.android.tejas.feature.trackv3.b.r(), in.swiggy.android.widget.grid.rxcards.view.di.a.o(), in.swiggy.android.widget.grid.rxcards.view.di.a.d(), in.swiggy.android.widget.list.unserviceable.restaurant.di.a.a(), in.swiggy.android.tejas.feature.trackv3.b.i(), in.swiggy.android.widget.grid.rxcards.view.di.a.k(), in.swiggy.android.tejas.feature.trackv3.b.h((in.swiggy.android.repositories.interfaces.a) w1Var.o.get()), in.swiggy.android.widget.grid.rxcards.view.di.a.j(), in.swiggy.android.widget.grid.rxcards.view.di.a.i(), in.swiggy.android.tejas.feature.trackv3.b.j(), in.swiggy.android.feature.suggester.fragment.a.c()));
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
        z3 z3Var = this.f39310c;
        this.D3 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(eVar, v1Var, aVar, eVar2, eVar3, eVar4, aVar2, v1Var2, v1Var3, z3Var.f40692h, this.W1, w1Var.f40463h, this.q3, w1Var.s3, w1Var.f40465j, this.v3, this.B3, this.C3, 6));
        this.E3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(this.a2, w1Var.o, z3Var.f40692h, w1Var.r9, this.W1, this.v3, this.q3, w1Var.f40463h, this.C3, z3Var.n, 4));
        a4 a4Var = this.f39311d;
        f3 f3Var = new f3(w1Var, z3Var, a4Var, 68, 8);
        this.F3 = dagger.internal.c.a(new in.swiggy.android.accounts.viewmodel.n(w1Var.t, w1Var.y9, w1Var.f40463h, this.a2, w1Var.o, z3Var.f40692h, this.W1, w1Var.K7, w1Var.L7, w1Var.x9, w1Var.r, w1Var.N, w1Var.Q, w1Var.f40459d, z3Var.f40691g, this.q3, this.D, w1Var.ab, this.F, f3Var, 3));
        int i2 = 8;
        this.G3 = new f3(w1Var, z3Var, a4Var, 70, i2);
        this.H3 = new f3(w1Var, z3Var, a4Var, 69, i2);
        f3 f3Var2 = new f3(w1Var, z3Var, a4Var, 54, i2);
        this.I3 = dagger.internal.c.a(new in.swiggy.android.mxn.grid.basevm.g(this.S2, this.T2, this.J, this.U2, this.V2, this.Z2, this.c3, this.d3, this.e3, this.f3, this.g3, this.h3, w1Var.f40459d, w1Var.f40465j, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.Ta, w1Var.f40466k, this.k3, w1Var.E3, this.l3, this.n3, z3Var.f40692h, w1Var.I, w1Var.f40463h, this.b3, f3Var2, w1Var.l3, this.Y, w1Var.H7));
        dagger.internal.c cVarH = com.swiggy.assure.v1.x0.h(this.x1);
        this.J3 = cVarH;
        this.K3 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(w1Var.G5, w1Var.N, w1Var.Qa, w1Var.s, w1Var.f40467l, w1Var.u5, this.W1, this.M2, z3Var.f40692h, z3Var.f40691g, this.I3, cVarH, w1Var.f40463h, w1Var.r, w1Var.t));
        this.L3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.x1, this.J2, z3Var.n, this.Y, w1Var.L9, 12));
        dagger.internal.c cVarA = dagger.internal.c.a(dagger.internal.d.a());
        int i3 = 8;
        f3 f3Var3 = new f3(w1Var, z3Var, a4Var, 71, i3);
        this.M3 = f3Var3;
        f3 f3Var4 = new f3(w1Var, z3Var, a4Var, 72, i3);
        this.N3 = f3Var4;
        this.O3 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.I3, cVarA, w1Var.q9, w1Var.U7, w1Var.f40463h, w1Var.W7, w1Var.L7, w1Var.K7, w1Var.f40467l, w1Var.La, w1Var.s, w1Var.Qa, w1Var.s3, w1Var.f40465j, f3Var3, f3Var4, w1Var.Y, this.J2, this.Y, this.N2, z3Var.n, 1));
        this.P3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, this.f2, w1Var.N, w1Var.r, z3Var.f40692h, w1Var.H7, w1Var.K7, w1Var.Ca, w1Var.f40463h, this.H3, w1Var.I, w1Var.La, this.Y, 1));
        f3 f3Var5 = new f3(w1Var, z3Var, a4Var, 73, 8);
        this.Q3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, w1Var.K7, w1Var.N, z3Var.f40692h, w1Var.I, w1Var.Y, w1Var.La, w1Var.t, this.H3, this.f2, f3Var5, this.Y, this.N2, 2));
        dagger.internal.a aVar3 = w1Var.N;
        v1 v1Var4 = w1Var.r;
        this.R3 = in.swiggy.android.compose.screen.host.o6.e(aVar3, this.E, this.N2, this.Y, v1Var4);
        this.S3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.K7, w1Var.t, z3Var.f40692h, w1Var.E3, w1Var.I, w1Var.N, w1Var.H7, this.H3, this.f2, w1Var.f40463h, this.Y, this.N2, 3));
        v1 v1Var5 = w1Var.K7;
        this.T3 = com.swiggy.assure.v1.x0.f(w1Var.N, w1Var.t, w1Var.H7, v1Var5);
        v1 v1Var6 = w1Var.K7;
        this.U3 = in.swiggy.android.compose.screen.host.o6.f(w1Var.N, w1Var.t, z3Var.f40692h, v1Var6, w1Var.r);
        int i4 = 8;
        f3 f3Var6 = new f3(w1Var, z3Var, a4Var, 74, i4);
        this.V3 = f3Var6;
        f3 f3Var7 = new f3(w1Var, z3Var, a4Var, 75, i4);
        this.W3 = f3Var7;
        this.X3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(f3Var6, f3Var7, w1Var.r, 18));
    }

    public final void k(in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar) {
        w1 w1Var = this.b;
        bVar.f69362c = dagger.internal.b.a(w1Var.L7);
        bVar.f69363d = dagger.internal.b.a(w1Var.K7);
        bVar.f69364e = dagger.internal.b.a(w1Var.E3);
        bVar.f69365f = dagger.internal.b.a(this.f39310c.f40692h);
        bVar.f69366g = dagger.internal.b.a(w1Var.I);
        bVar.f69368i = dagger.internal.b.a(w1Var.N);
        bVar.f69369j = dagger.internal.b.a(w1Var.Y);
    }

    public final void l(in.swiggy.android.widget.grid.rxcards.factory.b bVar) {
        w1 w1Var = this.b;
        bVar.f72945g = dagger.internal.b.a(this.v3);
        bVar.f72946h = new in.swiggy.android.mxn.feature.dynamicwidget.g((in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.dynamicwidget.common.d) this.x.get(), (in.swiggy.android.dynamicwidget.common.b) this.y.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) this.C.get(), (in.swiggy.android.tejas.feature.dynamicwidget.network.a) this.z.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.mxn.feature.dynamicwidget.h) this.B.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) this.f39310c.f40692h.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) w1Var.o9.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) w1Var.p9.get(), (IFeatureFlags) w1Var.f40463h.get());
    }

    public final in.swiggy.android.listingkit.utils.h m() {
        return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final in.swiggy.android.instamart.alerts.b n() {
        return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final Map o() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(17);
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
        z3 z3Var = this.f39310c;
        n0VarA.b(in.swiggy.android.tejas.im.topPicks.c.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.H3.get(), m()));
        n0VarA.b(in.swiggy.android.tejas.im.valuePerception.a.class, new in.swiggy.android.widget.instamart.grid.factory.d((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), w1Var.n0(), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.H3.get(), m()));
        n0VarA.b(in.swiggy.android.tejas.im.prebook.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.H3.get(), 1));
        n0VarA.b(in.swiggy.android.tejas.im.reels.models.b.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.component.reels.c) w1Var.bb.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.H3.get(), (in.swiggy.android.instamart.repository.d) w1Var.cb.get()));
        n0VarA.b(in.swiggy.android.tejas.im.dynamicItemCard.a.class, new in.swiggy.android.widget.grid.rxcards.similar.a(f(), da.c(w1Var), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.H3.get(), (dagger.b) this.E.f27364a));
        n0VarA.b(in.swiggy.android.feature.home.bookinghud.b.class, new in.swiggy.android.feature.home.bookinghud.e());
        return n0VarA.a();
    }

    public final Map p() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(16);
        n0VarA.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
        n0VarA.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
        n0VarA.b(x6.class, i9.g());
        return n0VarA.a();
    }

    public final Map q() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(17);
        in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a aVar = new in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a();
        w1 w1Var = this.b;
        aVar.f79388a = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVar.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVar.f79389c = (IFeatureFlags) w1Var.f40463h.get();
        aVar.f79390d = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
        aVar.f79391e = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        z3 z3Var = this.f39310c;
        aVar.f79392f = (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get();
        dagger.internal.e eVar = this.W1;
        aVar.f79394h = (io.reactivex.internal.disposables.a) eVar.get();
        aVar.f79395i = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVar.f79396j = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVar.f79397k = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVar.f79398l = (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get();
        aVar.f79399m = (io.reactivex.processors.b) this.D.get();
        aVar.n = dagger.internal.b.a(w1Var.y9);
        aVar.o = (in.swiggy.android.mndutils.interfaces.p) z3Var.f40691g.get();
        aVar.p = (SharedPreferences) w1Var.f40459d.get();
        aVar.f79393g = (in.swiggy.android.listingkit.handlers.a) this.F.get();
        n0VarA.b(DinersoneRestaurantEntity.class, aVar);
        n0VarA.b(LabelEntity.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), in.swiggy.android.tejas.feature.trackv3.b.x((String) this.q.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
        n0VarA.b(in.swiggy.android.tejas.feature.listing.collection.model.d.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), dagger.internal.b.a(this.e2), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
        n0VarA.b(in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.handlers.b) this.z4.get()));
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        in.swiggy.android.menucommons.datamodel.h1 h1Var = (in.swiggy.android.menucommons.datamodel.h1) z3Var.r.get();
        dagger.internal.e eVar2 = this.j3;
        n0VarA.b(in.swiggy.android.tejas.feature.menu.restlicense.model.b.class, new in.swiggy.android.widget.list.expandable.cta.factory.a(kVar, cVar, h1Var, (in.swiggy.android.menu.impl.a) eVar2.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), dagger.internal.b.a(this.h2)));
        n0VarA.b(in.swiggy.android.tejas.feature.menu.restaddress.model.b.class, new in.swiggy.android.widgetlist.menufooter.factory.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.menu.impl.a) eVar2.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get()));
        in.swiggy.android.widget.multisizemxn.a aVar2 = new in.swiggy.android.widget.multisizemxn.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get(), (in.swiggy.android.mndutils.interfaces.p) z3Var.f40691g.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), m());
        aVar2.s = (io.reactivex.d) this.x1.get();
        aVar2.t = (io.reactivex.internal.disposables.a) eVar.get();
        aVar2.u = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
        dagger.internal.e eVar3 = this.c0;
        aVar2.v = (MutableLiveData) eVar3.get();
        aVar2.w = (MutableLiveData) this.A4.get();
        aVar2.x = (in.swiggy.android.mndutils.h) w1Var.q9.get();
        aVar2.y = x();
        aVar2.z = (BusinessLine) this.B4.get();
        aVar2.A = (in.swiggy.android.apputils.d0) w1Var.l3.get();
        aVar2.B = (dagger.b) this.E.f27364a;
        dagger.internal.e eVar4 = this.Y;
        aVar2.q = (in.swiggy.android.listingkit.handlers.c) eVar4.get();
        aVar2.r = (in.swiggy.android.listingkit.interfaces.v) this.C4.get();
        n0VarA.b(in.swiggy.android.tejas.feature.home.model.staggeredgrid.d.class, aVar2);
        in.swiggy.android.widget.clustercard.j jVar = new in.swiggy.android.widget.clustercard.j((dagger.b) this.P4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get());
        jVar.f69456e = dagger.internal.b.a(w1Var.L7);
        jVar.f69457f = dagger.internal.b.a(w1Var.K7);
        n0VarA.b(ClusterCardContainerEntity.class, jVar);
        in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) this.J4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
        k(bVar);
        n0VarA.b(ItemsCollectionCardEntity.class, bVar);
        in.swiggy.android.feature.progressivebanner.b bVar2 = new in.swiggy.android.feature.progressivebanner.b((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get());
        bVar2.f49873f = (in.swiggy.android.listingkit.handlers.c) eVar4.get();
        n0VarA.b(in.swiggy.android.tejas.feature.home.model.progressivebanner.c.class, bVar2);
        in.swiggy.android.clusterwidget.factory.a aVarX = m0.x(n0VarA, in.swiggy.android.tejas.feature.home.model.progressivebanner.e.class, new in.swiggy.android.feature.progressivebanner.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (io.reactivex.internal.disposables.a) eVar.get(), (io.reactivex.processors.a) w1Var.Y8.get(), (MutableLiveData) eVar3.get()));
        aVarX.f31177a = (dagger.b) this.Q4.f27364a;
        aVarX.b = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVarX.f31178c = (IFeatureFlags) w1Var.f40463h.get();
        aVarX.f31179d = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVarX.f31180e = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarX.f31181f = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarX.f31182g = dagger.internal.b.a(this.T4);
        aVarX.f31183h = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVarX.f31184i = (BusinessLine) this.B4.get();
        aVarX.f31185j = dagger.internal.b.a(w1Var.f40459d);
        aVarX.f31187l = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        aVarX.f31186k = (in.swiggy.android.listingkit.handlers.c) eVar4.get();
        n0VarA.b(in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b.class, aVarX);
        in.swiggy.android.widget.primaryfilters.a aVar3 = new in.swiggy.android.widget.primaryfilters.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (SharedPreferences) w1Var.f40459d.get());
        aVar3.f76407h = (in.swiggy.android.listingkit.handlers.c) eVar4.get();
        n0VarA.b(in.swiggy.android.tejas.feature.home.model.primaryfilter.d.class, aVar3);
        in.swiggy.android.feature.progressivebanner.b bVar3 = new in.swiggy.android.feature.progressivebanner.b((dagger.b) this.X4.f27364a);
        bVar3.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        bVar3.f49870c = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        bVar3.f49872e = (in.swiggy.android.mndutils.interfaces.p) z3Var.f40691g.get();
        bVar3.f49873f = (in.swiggy.android.listingkit.interfaces.k) z3Var.f40692h.get();
        n0VarA.b(StackedDiscoveryWidgetEntity.class, bVar3);
        in.swiggy.android.widget.inlineFilters.utils.b bVar4 = new in.swiggy.android.widget.inlineFilters.utils.b((dagger.b) this.Z4.f27364a);
        bVar4.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        bVar4.f73570c = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.dodineoutwidgets.factories.a aVarV = n0.v(n0VarA, in.swiggy.android.tejas.instamart.inlineFilters.data.b.class, bVar4);
        aVarV.b = (dagger.b) this.a5.f27364a;
        in.swiggy.android.dodineoutwidgets.factories.a aVarY = m0.y(n0VarA, NudgeListingCardEntity.class, aVarV);
        aVarY.b = (dagger.b) this.O.f27364a;
        n0VarA.b(BalanceSummaryWidgetEntity.class, aVarY);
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

    public final in.swiggy.android.itemcollection.quicks.analytics.a s() {
        return new in.swiggy.android.itemcollection.quicks.analytics.a((String) this.q.get(), dagger.internal.b.a(this.b.N), (String) this.q.get());
    }

    public final in.swiggy.android.tejas.feature.relevance.c t() {
        w1 w1Var = this.b;
        return new in.swiggy.android.tejas.feature.relevance.c(in.swiggy.android.launchApi.aggregated.b.A((Retrofit) w1Var.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
    }

    public final in.swiggy.android.widget.compact.item.compose.factory.j u() {
        return new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) this.b.f40463h.get());
    }

    public final in.swiggy.android.widget.grid.rxcards.items.factories.b v() {
        in.swiggy.android.widget.grid.rxcards.items.factories.b bVar = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar = (in.swiggy.android.widget.grid.rxcards.dependencies.a) this.v3.get();
        aVar.getClass();
        bVar.b = aVar;
        return bVar;
    }

    public final in.swiggy.android.widget.grid.rxcards.items.factories.b w() {
        in.swiggy.android.widget.grid.rxcards.items.factories.b bVar = new in.swiggy.android.widget.grid.rxcards.items.factories.b(1);
        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar = (in.swiggy.android.widget.grid.rxcards.dependencies.a) this.v3.get();
        aVar.getClass();
        bVar.b = aVar;
        return bVar;
    }

    public final in.swiggy.android.mndutils.n x() {
        w1 w1Var = this.b;
        return new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (SharedPreferences) w1Var.f40459d.get());
    }

    public final Set y() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) this.U3.f27364a));
    }

    public final Set z() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) this.P3.f27364a));
    }
}
