package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import androidx.lifecycle.MutableLiveData;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dochatbot.ui.ChatBotScreenFragment;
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
public final class f1 implements dagger.android.b {
    public final o0 A;
    public final dagger.internal.c A0;
    public final dagger.internal.c A1;
    public final o0 A2;
    public final o0 A3;
    public dagger.internal.e A4;
    public final o0 B;
    public final dagger.internal.c B2;
    public final dagger.internal.c B3;
    public dagger.internal.e B4;
    public final dagger.internal.e C;
    public final dagger.internal.c C0;
    public final dagger.internal.c C1;
    public final dagger.internal.c C2;
    public final dagger.internal.c C3;
    public dagger.internal.e C4;
    public final dagger.internal.c D;
    public final dagger.internal.c D2;
    public final dagger.internal.c D3;
    public dagger.internal.e D4;
    public final dagger.internal.e E;
    public final dagger.internal.c E2;
    public final o0 E3;
    public o0 E4;
    public final dagger.internal.c F;
    public final dagger.internal.e F2;
    public o0 F3;
    public o0 F4;
    public final dagger.internal.c G;
    public final dagger.internal.e G2;
    public dagger.internal.c G3;
    public dagger.internal.c G4;
    public final dagger.internal.c H;
    public final dagger.internal.c H2;
    public dagger.internal.c H3;
    public dagger.internal.c H4;
    public final dagger.internal.c I;
    public final dagger.internal.e I2;
    public dagger.internal.c I3;
    public dagger.internal.c I4;
    public final dagger.internal.c J;
    public final dagger.internal.c J2;
    public dagger.internal.c J3;
    public dagger.internal.c J4;
    public final dagger.internal.c K;
    public final dagger.internal.c K2;
    public o0 K3;
    public dagger.internal.c K4;
    public final dagger.internal.e L;
    public final dagger.internal.c L2;
    public o0 L3;
    public dagger.internal.c L4;
    public final dagger.internal.c M;
    public final dagger.internal.e M2;
    public dagger.internal.c M3;
    public dagger.internal.e M4;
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
    public dagger.internal.c Q3;
    public dagger.internal.c Q4;
    public final dagger.internal.c R;
    public final dagger.internal.c R2;
    public dagger.internal.c R3;
    public dagger.internal.c R4;
    public final dagger.internal.c S;
    public final o0 S2;
    public dagger.internal.c S3;
    public o0 S4;
    public final dagger.internal.c T;
    public final dagger.internal.c T1;
    public final dagger.internal.c T2;
    public o0 T3;
    public o0 T4;
    public final dagger.internal.c U;
    public final dagger.internal.c U1;
    public final dagger.internal.c U2;
    public o0 U3;
    public dagger.internal.e U4;
    public final dagger.internal.c V;
    public final dagger.internal.c V1;
    public final dagger.internal.c V2;
    public dagger.internal.c V3;
    public dagger.internal.e V4;
    public final dagger.internal.c W;
    public final dagger.internal.c W1;
    public final dagger.internal.c W2;
    public dagger.internal.c W3;
    public dagger.internal.c W4;
    public final dagger.internal.e X;
    public final dagger.internal.c X1;
    public final dagger.internal.c X2;
    public dagger.internal.c X3;
    public dagger.internal.c X4;
    public final dagger.internal.e Y;
    public final o0 Y1;
    public final dagger.internal.c Y2;
    public dagger.internal.c Y3;
    public dagger.internal.c Y4;
    public final dagger.internal.e Z;
    public final dagger.internal.c Z1;
    public final dagger.internal.c Z2;
    public dagger.internal.c Z3;
    public dagger.internal.c Z4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ChatBotScreenFragment f39576a;
    public final dagger.internal.c a2;
    public final dagger.internal.c a3;
    public dagger.internal.c a4;
    public dagger.internal.e a5;
    public final w1 b;
    public final dagger.internal.c b2;
    public final dagger.internal.c b3;
    public dagger.internal.c b4;
    public dagger.internal.c b5;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f39577c;
    public final dagger.internal.c c0;
    public final dagger.internal.c c1;
    public final dagger.internal.a c2;
    public final dagger.internal.c c3;
    public o0 c4;
    public dagger.internal.c c5;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f1 f39578d = this;
    public final o0 d2;
    public final dagger.internal.e d3;
    public dagger.internal.c d4;
    public dagger.internal.e d5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f39579e;
    public final dagger.internal.c e1;
    public final o0 e2;
    public final dagger.internal.e e3;
    public dagger.internal.c e4;
    public dagger.internal.e e5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f39580f;
    public final dagger.internal.c f2;
    public final dagger.internal.c f3;
    public dagger.internal.c f4;
    public dagger.internal.c f5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f39581g;
    public final dagger.internal.c g1;
    public final dagger.internal.c g2;
    public final dagger.internal.c g3;
    public dagger.internal.e g4;
    public dagger.internal.c g5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f39582h;
    public final dagger.internal.c h2;
    public final o0 h3;
    public dagger.internal.e h4;
    public dagger.internal.c h5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final o0 f39583i;
    public final dagger.internal.c i2;
    public final dagger.internal.c i3;
    public dagger.internal.e i4;
    public dagger.internal.c i5;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f39584j;
    public final dagger.internal.c j2;
    public final dagger.internal.c j3;
    public dagger.internal.e j4;
    public dagger.internal.c j5;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final o0 f39585k;
    public final o0 k2;
    public final dagger.internal.c k3;
    public dagger.internal.a k4;
    public o0 k5;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final o0 f39586l;
    public final dagger.internal.c l2;
    public final dagger.internal.c l3;
    public o0 l4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f39587m;
    public final dagger.internal.c m2;
    public final o0 m3;
    public dagger.internal.e m4;
    public final dagger.internal.e n;
    public final dagger.internal.c n2;
    public final o0 n3;
    public dagger.internal.e n4;
    public final dagger.internal.e o;
    public final dagger.internal.c o2;
    public final o0 o3;
    public o0 o4;
    public final dagger.internal.e p;
    public final dagger.internal.c p0;
    public final dagger.internal.e p1;
    public final dagger.internal.c p2;
    public final o0 p3;
    public o0 p4;
    public final dagger.internal.e q;
    public final dagger.internal.e q2;
    public final dagger.internal.e q3;
    public dagger.internal.c q4;
    public final dagger.internal.e r;
    public final o0 r2;
    public final dagger.internal.e r3;
    public dagger.internal.c r4;
    public final dagger.internal.e s;
    public final dagger.internal.c s2;
    public final dagger.internal.c s3;
    public o0 s4;
    public final dagger.internal.e t;
    public final o0 t2;
    public final dagger.internal.c t3;
    public o0 t4;
    public final dagger.internal.c u;
    public final dagger.internal.e u2;
    public final o0 u3;
    public o0 u4;
    public final o0 v;
    public final dagger.internal.e v2;
    public final dagger.internal.c v3;
    public o0 v4;
    public final o0 w;
    public final dagger.internal.c w2;
    public final dagger.internal.c w3;
    public o0 w4;
    public final o0 x;
    public final dagger.internal.c x1;
    public final dagger.internal.c x2;
    public final dagger.internal.e x3;
    public dagger.internal.c x4;
    public final o0 y;
    public final dagger.internal.c y1;
    public final dagger.internal.c y2;
    public final dagger.internal.e y3;
    public dagger.internal.c y4;
    public final o0 z;
    public final dagger.internal.c z2;
    public final o0 z3;
    public dagger.internal.e z4;

    public f1(w1 w1Var, z zVar, ChatBotScreenFragment chatBotScreenFragment) {
        this.b = w1Var;
        this.f39577c = zVar;
        this.f39576a = chatBotScreenFragment;
        this.f39579e = m0.j(w1Var, zVar, this, 1);
        int i2 = 8;
        this.f39580f = dagger.internal.f.a(new o0(w1Var, zVar, this, 3, i2));
        this.f39581g = dagger.internal.f.a(new o0(w1Var, zVar, this, 4, i2));
        this.f39582h = dagger.internal.f.a(new o0(w1Var, zVar, this, 5, i2));
        this.f39583i = new o0(w1Var, zVar, this, 2, i2);
        this.f39584j = m0.j(w1Var, zVar, this, 6);
        this.f39585k = new o0(w1Var, zVar, this, 9, i2);
        this.f39586l = new o0(w1Var, zVar, this, 8, i2);
        this.f39587m = dagger.internal.b.b(new o0(w1Var, zVar, this, 7, i2));
        this.n = m0.j(w1Var, zVar, this, 13);
        this.o = m0.j(w1Var, zVar, this, 14);
        this.p = m0.j(w1Var, zVar, this, 12);
        this.q = m0.j(w1Var, zVar, this, 15);
        this.r = m0.j(w1Var, zVar, this, 18);
        this.s = m0.j(w1Var, zVar, this, 17);
        this.t = m0.j(w1Var, zVar, this, 16);
        this.u = m0.d(w1Var.N, w1Var.t, m0.j(w1Var, zVar, this, 19), w1Var.r);
        int i3 = 8;
        this.v = new o0(w1Var, zVar, this, 20, i3);
        this.w = new o0(w1Var, zVar, this, 21, i3);
        this.x = new o0(w1Var, zVar, this, 22, i3);
        this.y = new o0(w1Var, zVar, this, 23, i3);
        this.z = new o0(w1Var, zVar, this, 24, i3);
        this.A = new o0(w1Var, zVar, this, 25, i3);
        this.B = new o0(w1Var, zVar, this, 26, i3);
        dagger.internal.e eVarJ = m0.j(w1Var, zVar, this, 27);
        this.C = eVarJ;
        int i4 = 1;
        this.D = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.w, this.x, w1Var.L7, this.t, this.y, w1Var.U7, w1Var.f40465j, this.z, this.A, this.B, eVarJ, w1Var.W7, w1Var.o9, w1Var.p9, w1Var.f40463h, i4));
        dagger.internal.e eVarJ2 = m0.j(w1Var, zVar, this, 28);
        this.E = eVarJ2;
        int i5 = 3;
        this.F = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.v, this.D, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, this.t, w1Var.l3, eVarJ2, i5));
        this.G = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.v, this.D, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, this.t, w1Var.l3, this.E, i5));
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.v, this.D, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, this.t, w1Var.l3, this.E, i5));
        this.H = cVarA;
        this.I = in.swiggy.android.compose.screen.host.o6.j(l0.r(w1Var.l3, w1Var.N, this.F, this.G, cVarA));
        this.J = dagger.internal.c.a(dagger.internal.d.a());
        this.K = k0.e(w1Var.N, w1Var.r, w1Var.f40463h);
        dagger.internal.e eVarJ3 = m0.j(w1Var, zVar, this, 29);
        this.L = eVarJ3;
        this.M = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.r, w1Var.K7, w1Var.L7, this.t, w1Var.N, w1Var.t, eVarJ3, w1Var.l3, 3));
        v1 v1Var = w1Var.K7;
        v1 v1Var2 = w1Var.L7;
        this.N = m0.f(w1Var.N, this.t, v1Var, v1Var2);
        this.O = k0.c(w1Var.N, w1Var.t);
        this.P = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.Q = l0.q(w1Var.r, w1Var.N);
        this.R = in.swiggy.android.compose.screen.host.o6.z(w1Var.N, w1Var.r, w1Var.t);
        this.S = k0.l(w1Var.r, w1Var.N);
        this.T = k0.m(w1Var.r, w1Var.N, w1Var.t);
        this.U = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.V = m0.g(w1Var.N, w1Var.r, w1Var.u5);
        this.W = l0.z(w1Var.N, w1Var.r);
        this.X = m0.j(w1Var, zVar, this, 30);
        this.Y = m0.j(w1Var, zVar, this, 31);
        this.Z = m0.j(w1Var, zVar, this, 32);
        dagger.internal.c cVarV = k0.v(w1Var.N, w1Var.r);
        this.c0 = cVarV;
        dagger.internal.c cVar = this.P;
        dagger.internal.c cVar2 = this.Q;
        dagger.internal.c cVar3 = this.R;
        dagger.internal.c cVar4 = this.S;
        dagger.internal.c cVar5 = this.T;
        dagger.internal.c cVar6 = this.U;
        dagger.internal.c cVar7 = this.V;
        dagger.internal.c cVar8 = this.W;
        v1 v1Var3 = w1Var.r;
        dagger.internal.e eVar = w1Var.f40459d;
        dagger.internal.a aVar = w1Var.N;
        v1 v1Var4 = w1Var.K7;
        v1 v1Var5 = w1Var.L7;
        dagger.internal.e eVar2 = w1Var.g3;
        dagger.internal.e eVar3 = w1Var.s3;
        dagger.internal.e eVar4 = w1Var.f40463h;
        this.p0 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, v1Var3, eVar, aVar, v1Var4, v1Var5, eVar2, eVar3, eVar4, this.X, this.Y, this.Z, cVarV, w1Var.G7, eVar4, w1Var.f40467l));
        dagger.internal.c cVar9 = this.P;
        dagger.internal.c cVar10 = this.Q;
        dagger.internal.c cVar11 = this.R;
        dagger.internal.c cVar12 = this.S;
        dagger.internal.c cVar13 = this.T;
        dagger.internal.c cVar14 = this.U;
        dagger.internal.c cVar15 = this.V;
        dagger.internal.c cVar16 = this.W;
        v1 v1Var6 = w1Var.r;
        dagger.internal.e eVar5 = w1Var.f40459d;
        dagger.internal.a aVar2 = w1Var.N;
        v1 v1Var7 = w1Var.K7;
        v1 v1Var8 = w1Var.L7;
        dagger.internal.e eVar6 = w1Var.g3;
        dagger.internal.e eVar7 = w1Var.s3;
        dagger.internal.e eVar8 = w1Var.f40463h;
        this.A0 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar9, cVar10, cVar11, cVar12, cVar13, cVar14, cVar15, cVar16, v1Var6, eVar5, aVar2, v1Var7, v1Var8, eVar6, eVar7, eVar8, this.Y, this.Z, this.c0, w1Var.G7, eVar8, w1Var.f40467l, aVar2, 0));
        dagger.internal.c cVar17 = this.P;
        dagger.internal.c cVar18 = this.Q;
        dagger.internal.c cVar19 = this.R;
        dagger.internal.c cVar20 = this.S;
        dagger.internal.c cVar21 = this.T;
        dagger.internal.c cVar22 = this.U;
        dagger.internal.c cVar23 = this.V;
        dagger.internal.c cVar24 = this.W;
        v1 v1Var9 = w1Var.r;
        dagger.internal.e eVar9 = w1Var.f40459d;
        dagger.internal.a aVar3 = w1Var.N;
        v1 v1Var10 = w1Var.K7;
        v1 v1Var11 = w1Var.L7;
        dagger.internal.e eVar10 = w1Var.g3;
        dagger.internal.e eVar11 = w1Var.s3;
        dagger.internal.e eVar12 = w1Var.f40463h;
        this.C0 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar17, cVar18, cVar19, cVar20, cVar21, cVar22, cVar23, cVar24, v1Var9, eVar9, aVar3, v1Var10, v1Var11, eVar10, eVar11, eVar12, this.Y, this.Z, this.c0, w1Var.G7, eVar12, w1Var.f40467l, aVar3, 1));
        v1 v1Var12 = w1Var.r;
        this.c1 = l0.n(w1Var.t, this.E, v1Var12, w1Var.l3);
        this.e1 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, w1Var.r, w1Var.f40459d, w1Var.N, w1Var.K7, w1Var.L7, w1Var.g3, w1Var.s3, w1Var.f40463h, this.X, this.Y, 1));
        this.g1 = l0.l(w1Var.t, this.E, w1Var.r);
        dagger.internal.e eVarJ4 = m0.j(w1Var, zVar, this, 33);
        this.p1 = eVarJ4;
        this.x1 = m0.c(w1Var.N, this.t, eVarJ4);
        this.y1 = k0.u(w1Var.N, this.t);
        v1 v1Var13 = w1Var.u5;
        this.A1 = l0.e(w1Var.N, this.t, v1Var13, w1Var.r);
        v1 v1Var14 = w1Var.u5;
        this.C1 = l0.e(w1Var.N, this.t, v1Var14, w1Var.r);
        this.T1 = in.swiggy.android.compose.screen.host.o6.h(w1Var.N, w1Var.r, this.t);
        this.U1 = l0.f(w1Var.N, w1Var.r);
        this.V1 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.r, this.p1, this.t, this.f39579e, 4));
        this.W1 = k0.d(w1Var.N, w1Var.t, w1Var.u5, w1Var.r);
        this.X1 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.f40460e, w1Var.r, w1Var.U7, this.t, 12));
        o0 o0Var = new o0(w1Var, zVar, this, 34, 8);
        this.Y1 = o0Var;
        this.Z1 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, o0Var, this.E, 5));
        this.a2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.Y1, this.E, this.t, w1Var.Q, 2));
        this.b2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.Y1, this.E, 5));
        dagger.internal.a aVar4 = new dagger.internal.a();
        this.c2 = aVar4;
        int i6 = 8;
        this.d2 = new o0(w1Var, zVar, this, 36, i6);
        o0 o0Var2 = new o0(w1Var, zVar, this, 35, i6);
        this.e2 = o0Var2;
        this.f2 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.Y1, this.E, w1Var.K7, aVar4, w1Var.H7, o0Var2));
        this.g2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, w1Var.t, w1Var.u5, w1Var.N, this.t, w1Var.f40463h, 18));
        v1 v1Var15 = w1Var.r;
        this.h2 = m0.e(w1Var.N, w1Var.t, this.t, v1Var15, w1Var.u5);
        v1 v1Var16 = w1Var.r;
        this.i2 = l0.d(w1Var.N, w1Var.t, this.t, v1Var16, w1Var.u5);
        this.j2 = k0.k(dagger.internal.f.a(new o0(w1Var, zVar, this, 37, 8)), w1Var.o, w1Var.r, w1Var.N, this.t);
        o0 o0Var3 = new o0(w1Var, zVar, this, 38, 8);
        this.k2 = o0Var3;
        dagger.internal.e eVar13 = w1Var.v;
        v1 v1Var17 = w1Var.w7;
        dagger.internal.e eVar14 = w1Var.x1;
        v1 v1Var18 = w1Var.m3;
        dagger.internal.e eVar15 = w1Var.I5;
        dagger.internal.e eVar16 = w1Var.o;
        dagger.internal.e eVar17 = w1Var.f40459d;
        v1 v1Var19 = w1Var.r;
        dagger.internal.a aVar5 = w1Var.N;
        dagger.internal.e eVar18 = w1Var.t;
        this.l2 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar13, v1Var17, eVar14, v1Var18, eVar15, eVar16, eVar17, v1Var19, v1Var19, aVar5, eVar18, eVar18, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, this.t, o0Var3, w1Var.Y, 1));
        this.m2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.K7, w1Var.L7, w1Var.N, w1Var.r, w1Var.U7, 11));
        this.n2 = l0.m(this.t, w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d);
        this.o2 = k0.t(w1Var.N);
        this.p2 = k0.z(w1Var.r, w1Var.t);
        this.q2 = m0.j(w1Var, zVar, this, 40);
        this.r2 = new o0(w1Var, zVar, this, 39, 8);
        this.s2 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(this.f39584j, (dagger.internal.e) w1Var.r, w1Var.t, (dagger.internal.e) w1Var.N, this.t, (dagger.internal.e) this.p2, (dagger.internal.e) this.r2, dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.f40467l, w1Var.N, w1Var.f40466k, w1Var.r, w1Var.f40463h, w1Var.Y, w1Var.f40459d, w1Var.K7, w1Var.L7, w1Var.o, w1Var.f40465j, w1Var.s3, 1)), w1Var.f40466k, (dagger.internal.e) w1Var.Z, w1Var.f40463h, this.E));
        this.t2 = new o0(w1Var, zVar, this, 41, 8);
        this.u2 = m0.j(w1Var, zVar, this, 42);
        dagger.internal.e eVarJ5 = m0.j(w1Var, zVar, this, 43);
        this.v2 = eVarJ5;
        this.w2 = l0.o(this.t, w1Var.r, w1Var.N, this.u2, eVarJ5);
        dagger.internal.e eVarJ6 = m0.j(w1Var, zVar, this, 44);
        v1 v1Var20 = w1Var.r;
        o0 o0Var4 = this.t2;
        dagger.internal.e eVar19 = w1Var.t;
        dagger.internal.e eVar20 = w1Var.r9;
        dagger.internal.e eVar21 = this.f39579e;
        this.x2 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(v1Var20, o0Var4, eVar19, eVar20, eVar21, w1Var.o, this.t, eVar21, this.w2, zVar.f40660d, eVarJ6, w1Var.N, w1Var.j9, this.E, 1));
        this.y2 = l0.c(w1Var.N, w1Var.Y, w1Var.H7);
        dagger.internal.e eVar22 = w1Var.v;
        v1 v1Var21 = w1Var.w7;
        dagger.internal.e eVar23 = w1Var.x1;
        v1 v1Var22 = w1Var.m3;
        dagger.internal.e eVar24 = w1Var.I5;
        dagger.internal.e eVar25 = w1Var.o;
        dagger.internal.e eVar26 = w1Var.f40459d;
        v1 v1Var23 = w1Var.r;
        dagger.internal.a aVar6 = w1Var.N;
        dagger.internal.e eVar27 = w1Var.t;
        this.z2 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar22, v1Var21, eVar23, v1Var22, eVar24, eVar25, eVar26, v1Var23, v1Var23, aVar6, eVar27, eVar27, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, this.t, this.k2, w1Var.Y, i4));
        this.A2 = new o0(w1Var, zVar, this, 45, 8);
        dagger.internal.c cVarT = l0.t(w1Var.L7, w1Var.K7, zVar.f40660d);
        dagger.internal.a aVar7 = w1Var.N;
        this.B2 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(aVar7, this.t, this.D, this.A2, cVarT, this.c2, w1Var.s9, w1Var.f40466k, w1Var.f40465j, w1Var.l3, this.f39579e, w1Var.u5, aVar7, w1Var.t9, w1Var.f40459d));
        this.C2 = l0.b(w1Var.N, this.t);
        this.D2 = m0.b(w1Var.N, this.t);
        this.E2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, this.L, this.t, w1Var.f40459d, w1Var.t, w1Var.r, 6));
        this.F2 = dagger.internal.b.b(new o0(w1Var, zVar, this, 11, 8));
        this.G2 = m0.j(w1Var, zVar, this, 47);
        this.H2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.p1, this.f39586l, zVar.f40661e, this.X, w1Var.L9, 12));
        dagger.internal.e eVarJ7 = m0.j(w1Var, zVar, this, 48);
        this.I2 = eVarJ7;
        int i7 = 2;
        this.J2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.p1, this.f39586l, zVar.f40661e, this.X, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.E, eVarJ7, i7));
        this.K2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.p1, this.f39586l, zVar.f40661e, this.X, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.E, this.I2, i7));
        this.L2 = dagger.internal.c.a(dagger.internal.d.a());
        this.M2 = m0.j(w1Var, zVar, this, 49);
        this.N2 = k0.h(in.swiggy.android.compose.screen.host.o6.k(this.m2, w1Var.N, w1Var.f40459d, this.t), w1Var.r);
        this.O2 = k0.f(this.a2);
        this.P2 = l0.j(w1Var.t);
        this.Q2 = l0.p(w1Var.G5);
        this.R2 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.p1, w1Var.U7, w1Var.Ra, w1Var.f40463h, w1Var.r, w1Var.W7, w1Var.Sa, w1Var.K7, w1Var.L7, this.X, 2));
        o0 o0Var5 = new o0(w1Var, zVar, this, 50, 8);
        this.S2 = o0Var5;
        dagger.internal.c cVarA2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, o0Var5, this.p1, w1Var.f40465j, w1Var.Sa, w1Var.f40463h, 15));
        this.T2 = cVarA2;
        this.U2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.N, w1Var.r, w1Var.f40465j, w1Var.f40459d, w1Var.f40466k, this.R2, cVarA2, new o0(w1Var, zVar, this, 51, 8), w1Var.Ra, w1Var.f40463h));
        this.V2 = k0.o(w1Var.l3, this.C, w1Var.s9, w1Var.n9);
        dagger.internal.c cVarI = k0.i(w1Var.m7);
        this.W2 = cVarI;
        this.X2 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.v, this.R2, this.T2, this.V2, this.D, w1Var.K7, this.s, w1Var.L7, cVarI, w1Var.s3));
        this.Y2 = dagger.internal.c.a(dagger.internal.d.a());
        this.Z2 = l0.h(k0.y(w1Var.s9, w1Var.n9, w1Var.l3), this.C);
        this.a3 = k0.g(k0.j(w1Var.s9, w1Var.n9, w1Var.l3), this.C);
        this.b3 = l0.A(this.X);
        this.c3 = k0.C(this.x2);
        this.d3 = m0.j(w1Var, zVar, this, 52);
        dagger.internal.e eVarJ8 = m0.j(w1Var, zVar, this, 53);
        this.e3 = eVarJ8;
        this.f3 = k0.w(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.t, w1Var.r, w1Var.f40459d, w1Var.Y, w1Var.f40467l, this.d3, eVarJ8, 8)));
        this.g3 = k0.b(w1Var.N, l0.k(w1Var.f40463h, l0.u(w1Var.K7, w1Var.L7, w1Var.r, w1Var.N)), this.X);
        this.h3 = new o0(w1Var, zVar, this, 54, 8);
        this.i3 = l0.i(in.swiggy.android.compose.screen.host.o6.A(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.r, w1Var.t, this.h3, w1Var.Fa, w1Var.Va, m0.h(w1Var.K7, w1Var.y9, w1Var.L7, w1Var.r, w1Var.f40459d), zVar.f40665i))), w1Var.K7, w1Var.L7, w1Var.N);
        this.j3 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, this.t, w1Var.o, w1Var.l3, 1));
        this.k3 = l0.g(this.j3, dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, this.t, w1Var.o, w1Var.l3, 0)));
        this.l3 = k0.x(w1Var.t);
        int i8 = 8;
        this.m3 = new o0(w1Var, zVar, this, 56, i8);
        this.n3 = new o0(w1Var, zVar, this, 57, i8);
        this.o3 = new o0(w1Var, zVar, this, 58, i8);
        this.p3 = new o0(w1Var, zVar, this, 59, i8);
        this.q3 = m0.j(w1Var, zVar, this, 61);
        dagger.internal.e eVarJ9 = m0.j(w1Var, zVar, this, 60);
        this.r3 = eVarJ9;
        this.s3 = dagger.internal.c.a(new in.swiggy.android.widget.griddishfirst.f(w1Var.L9, w1Var.r, w1Var.f40463h, w1Var.L7, w1Var.K7, zVar.f40660d, w1Var.o, this.t, this.f39579e, w1Var.f40466k, w1Var.f40459d, w1Var.u5, w1Var.f40467l, w1Var.s, this.u2, w1Var.s3, this.l3, this.m3, this.n3, this.o3, this.p3, this.x, this.B, this.y, w1Var.f40465j, this.A, w1Var.o9, w1Var.p9, w1Var.H5, eVarJ9, this.v2, this.X, this.E, new o0(w1Var, zVar, this, 62, i8)));
        this.t3 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.l3, this.A2, this.l3, this.r3, 1));
        int i9 = 8;
        this.u3 = new o0(w1Var, zVar, this, 64, i9);
        this.v3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.t, w1Var.r, w1Var.N, this.t, w1Var.f40466k, w1Var.f40459d, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.l3, new o0(w1Var, zVar, this, 63, i9), 5));
        this.w3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.f40466k, w1Var.f40459d, w1Var.t, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.l3, new o0(w1Var, zVar, this, 65, 8), 6));
        this.x3 = m0.j(w1Var, zVar, this, 68);
        this.y3 = m0.j(w1Var, zVar, this, 69);
        int i10 = 8;
        this.z3 = new o0(w1Var, zVar, this, 67, i10);
        o0 o0Var6 = new o0(w1Var, zVar, this, 66, i10);
        o0 o0Var7 = new o0(w1Var, zVar, this, 70, i10);
        this.A3 = o0Var7;
        this.B3 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(w1Var.t, w1Var.r, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.G7, w1Var.Z, w1Var.K7, w1Var.L7, this.t, this.f39579e, w1Var.f40463h, this.l3, w1Var.s3, w1Var.f40465j, this.u3, o0Var6, o0Var7, 6));
        this.C3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(this.Y1, w1Var.o, this.t, w1Var.r9, this.f39579e, this.u3, this.l3, w1Var.f40463h, this.A3, zVar.f40661e, 4));
        this.D3 = dagger.internal.c.a(new in.swiggy.android.accounts.viewmodel.n(w1Var.t, w1Var.y9, w1Var.f40463h, this.Y1, w1Var.o, this.t, this.f39579e, w1Var.K7, w1Var.L7, w1Var.x9, w1Var.r, w1Var.N, w1Var.Q, w1Var.f40459d, this.s, this.l3, this.C, w1Var.ab, this.E, new o0(w1Var, zVar, this, 71, 8), 3));
        this.E3 = new o0(w1Var, zVar, this, 73, 8);
        w1 w1Var2 = this.b;
        z zVar2 = this.f39577c;
        f1 f1Var = this.f39578d;
        this.F3 = new o0(w1Var2, zVar2, f1Var, 72, 8);
        this.G3 = dagger.internal.c.a(new in.swiggy.android.mxn.grid.basevm.g(this.N2, this.O2, this.I, this.P2, this.Q2, this.U2, this.X2, this.Y2, this.Z2, this.a3, this.b3, this.c3, w1Var2.f40459d, w1Var2.f40465j, w1Var2.Z, w1Var2.K7, w1Var2.L7, w1Var2.Ta, w1Var2.f40466k, this.f3, w1Var2.E3, this.g3, this.i3, this.t, w1Var2.I, w1Var2.f40463h, this.W2, new o0(w1Var2, zVar2, f1Var, 55, 8), w1Var2.l3, this.X, w1Var2.H7));
        dagger.internal.c cVarH = com.swiggy.assure.v1.x0.h(this.p1);
        this.H3 = cVarH;
        this.I3 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(w1Var2.G5, w1Var2.N, w1Var2.Qa, w1Var2.s, w1Var2.f40467l, w1Var2.u5, this.f39579e, this.H2, this.t, this.s, this.G3, cVarH, w1Var2.f40463h, w1Var2.r, w1Var2.t));
        this.J3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.p1, this.f39586l, zVar2.f40661e, this.X, w1Var2.L9, 12));
        dagger.internal.c cVarA3 = dagger.internal.c.a(dagger.internal.d.a());
        int i11 = 8;
        o0 o0Var8 = new o0(w1Var2, zVar2, f1Var, 74, i11);
        this.K3 = o0Var8;
        o0 o0Var9 = new o0(w1Var2, zVar2, f1Var, 75, i11);
        this.L3 = o0Var9;
        this.M3 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.G3, cVarA3, w1Var2.q9, w1Var2.U7, w1Var2.f40463h, w1Var2.W7, w1Var2.L7, w1Var2.K7, w1Var2.f40467l, w1Var2.La, w1Var2.s, w1Var2.Qa, w1Var2.s3, w1Var2.f40465j, o0Var8, o0Var9, w1Var2.Y, this.f39586l, this.X, this.I2, zVar2.f40661e, 1));
        this.N3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var2.E3, this.f39585k, w1Var2.N, w1Var2.r, this.t, w1Var2.H7, w1Var2.K7, w1Var2.Ca, w1Var2.f40463h, this.F3, w1Var2.I, w1Var2.La, this.X, 1));
        this.O3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var2.E3, w1Var2.K7, w1Var2.N, this.t, w1Var2.I, w1Var2.Y, w1Var2.La, w1Var2.t, this.F3, this.f39585k, new o0(w1Var2, zVar2, f1Var, 76, 8), this.X, this.I2, 2));
        dagger.internal.a aVar8 = w1Var2.N;
        v1 v1Var24 = w1Var2.r;
        this.P3 = in.swiggy.android.compose.screen.host.o6.e(aVar8, this.D, this.I2, this.X, v1Var24);
        this.Q3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var2.K7, w1Var2.t, this.t, w1Var2.E3, w1Var2.I, w1Var2.N, w1Var2.H7, this.F3, this.f39585k, w1Var2.f40463h, this.X, this.I2, 3));
        v1 v1Var25 = w1Var2.K7;
        this.R3 = com.swiggy.assure.v1.x0.f(w1Var2.N, w1Var2.t, w1Var2.H7, v1Var25);
        v1 v1Var26 = w1Var2.K7;
        this.S3 = in.swiggy.android.compose.screen.host.o6.f(w1Var2.N, w1Var2.t, this.t, v1Var26, w1Var2.r);
        int i12 = 8;
        o0 o0Var10 = new o0(w1Var2, zVar2, f1Var, 77, i12);
        this.T3 = o0Var10;
        o0 o0Var11 = new o0(w1Var2, zVar2, f1Var, 78, i12);
        this.U3 = o0Var11;
        this.V3 = com.swiggy.assure.v1.x0.g(dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(o0Var10, o0Var11, w1Var2.r, 18)), w1Var2.r);
        this.W3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(this.T3, this.U3, w1Var2.N, 17));
        this.X3 = in.swiggy.android.compose.screen.host.o6.d(w1Var2.N);
        this.Y3 = in.swiggy.android.compose.screen.host.o6.l(this.t);
        this.Z3 = in.swiggy.android.compose.screen.host.o6.l(this.t);
        n();
        l();
        m();
    }

    public static void b(f1 f1Var, in.swiggy.android.feature.listing.factories.c cVar) {
        cVar.W = (in.swiggy.android.apputils.d0) f1Var.b.l3.get();
    }

    public static void c(f1 f1Var, in.swiggy.android.dochatbot.viewmodels.x xVar) {
        xVar.z = (in.swiggy.android.viewmodelfactoryutils.l) f1Var.c2.get();
        xVar.A = (in.swiggy.android.dochatbot.events.f) f1Var.d5.get();
        w1 w1Var = f1Var.b;
        xVar.C = (IFeatureFlags) w1Var.f40463h.get();
        xVar.D = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        xVar.E = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
    }

    public static void d(f1 f1Var, in.swiggy.android.donetwork.repositories.dochatbot.a aVar) {
        aVar.f47207e = (in.swiggy.android.tejas.commons.transformers.c) f1Var.f39582h.get();
    }

    public static void e(f1 f1Var, in.swiggy.android.widget.item.meals.d dVar) {
        dVar.f74521e = f1Var.i();
        dVar.f74522f = (in.swiggy.android.dish.impl.a) f1Var.u2.get();
        w1 w1Var = f1Var.b;
        dVar.f74523g = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        dVar.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        dVar.f74525i = (IFeatureFlags) w1Var.f40463h.get();
        dVar.f74526j = (SharedPreferences) w1Var.f40459d.get();
        dVar.f74527k = (in.swiggy.android.apputils.c0) w1Var.s3.get();
        dVar.f74520d = (in.swiggy.android.dishkit.interfaces.a) f1Var.v2.get();
        dVar.f74528l = (in.swiggy.android.listingkit.handlers.c) f1Var.X.get();
    }

    public static void f(f1 f1Var, in.swiggy.android.feature.listing.factories.f fVar) {
        fVar.f0 = (in.swiggy.android.mxn.grid.nativemxn.j) f1Var.f39586l.get();
        fVar.d0 = (in.swiggy.android.listingkit.handlers.a) f1Var.E.get();
        fVar.e0 = (in.swiggy.android.listingkit.handlers.c) f1Var.X.get();
    }

    public final Set A() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) this.R3.f27364a));
    }

    public final Set B() {
        w1 w1Var = this.b;
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (dagger.b) this.Y3.f27364a, (dagger.b) this.Z3.f27364a));
    }

    public final Set C() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) this.Q3.f27364a));
    }

    public final Set D() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) this.a4.f27364a, (dagger.b) this.b4.f27364a));
    }

    public final Set E() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) this.V3.f27364a));
    }

    public final Set F() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) this.f4.f27364a));
    }

    public final Set G() {
        in.swiggy.android.viewmodelfactoryutils.e eVar = (in.swiggy.android.viewmodelfactoryutils.e) this.F2.get();
        in.swiggy.android.viewmodelfactoryutils.e eVar2 = (in.swiggy.android.viewmodelfactoryutils.e) this.g4.get();
        in.swiggy.android.viewmodelfactoryutils.e eVar3 = (in.swiggy.android.viewmodelfactoryutils.e) this.a5.get();
        in.swiggy.android.viewmodelfactoryutils.e eVar4 = (in.swiggy.android.viewmodelfactoryutils.e) this.e5.get();
        in.swiggy.android.widget.grid.rxcards.factory.b bVar = new in.swiggy.android.widget.grid.rxcards.factory.b((in.swiggy.android.listingkit.interfaces.e) this.x3.get(), (in.swiggy.android.listingkit.interfaces.e) this.y3.get(), (in.swiggy.android.listingkit.handlers.c) this.X.get(), (String) this.f39584j.get(), (io.reactivex.internal.disposables.a) this.f39579e.get(), ((Boolean) this.f39577c.f40661e.get()).booleanValue(), (IFeatureFlags) this.b.f40463h.get());
        p(bVar);
        return ImmutableSet.t(eVar, eVar2, eVar3, eVar4, bVar);
    }

    public final Set H() {
        return ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]);
    }

    public final in.swiggy.android.dodineoutwidgets.factories.b g() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dodineoutwidgets.factories.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.t.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), new in.swiggy.android.web.intentChooser.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())), (String) this.f39584j.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get());
    }

    public final in.swiggy.android.dodineoutwidgets.factories.p h() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dodineoutwidgets.factories.p((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.t.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), new in.swiggy.android.web.intentChooser.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())));
    }

    public final in.swiggy.android.dynamicwidget.common.theme.d i() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        ChatBotScreenFragment chatBotScreenFragment = (ChatBotScreenFragment) obj;
        chatBotScreenFragment.O = (dagger.android.c) ((k) this.f39577c.f40668l).get();
        chatBotScreenFragment.Q = this.k5;
        w1 w1Var = this.b;
        chatBotScreenFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        chatBotScreenFragment.Y = dagger.internal.b.a(w1Var.E2);
        chatBotScreenFragment.c0 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
    }

    public final in.swiggy.android.tejas.feature.crosspollination.repository.b j() {
        return new in.swiggy.android.tejas.feature.crosspollination.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.g((Retrofit) this.b.G3.get()));
    }

    public final in.swiggy.android.donetwork.api.dochatbot.a k() {
        Retrofit retrofit = (Retrofit) this.b.Z2.get();
        retrofit.getClass();
        in.swiggy.android.donetwork.api.dochatbot.a aVar = (in.swiggy.android.donetwork.api.dochatbot.a) retrofit.create(in.swiggy.android.donetwork.api.dochatbot.a.class);
        com.facebook.appevents.internal.e.i(aVar);
        return aVar;
    }

    public final void l() {
        w1 w1Var = this.b;
        this.x4 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.v, w1Var.N, w1Var.t, this.f39585k, this.k4, this.t, this.f39586l, this.D, this.F3, this.s4, this.l4, w1Var.E3, w1Var.I, this.t4, w1Var.Y, w1Var.v, this.u4, this.v4, this.w4, this.K3, w1Var.f40463h, 2));
        this.y4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.U7, w1Var.Ka, w1Var.La, this.S2, this.t, 0));
        int i2 = 8;
        z zVar = this.f39577c;
        f1 f1Var = this.f39578d;
        this.z4 = dagger.internal.b.b(new o0(w1Var, zVar, f1Var, 96, i2));
        this.A4 = m0.j(w1Var, zVar, f1Var, 97);
        this.B4 = m0.j(w1Var, zVar, f1Var, 99);
        this.C4 = m0.j(w1Var, zVar, f1Var, 98);
        this.D4 = m0.j(w1Var, zVar, f1Var, 100);
        this.E4 = new o0(w1Var, zVar, f1Var, 95, i2);
        this.F4 = new o0(w1Var, zVar, f1Var, 101, i2);
        this.G4 = in.swiggy.android.compose.screen.host.o6.i(w1Var.N, w1Var.K7, w1Var.L7);
        this.H4 = k0.n(w1Var.r, w1Var.f40463h);
        dagger.internal.c cVarG = in.swiggy.android.compose.screen.host.o6.g(w1Var.N, w1Var.Y, w1Var.K7, w1Var.L7);
        o0 o0Var = new o0(w1Var, zVar, f1Var, 102, 8);
        this.I4 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(w1Var.K7, w1Var.L7, w1Var.E3, w1Var.f40459d, w1Var.La, w1Var.I, this.F3, this.F4, w1Var.Y, w1Var.H7, w1Var.f40465j, this.L3, this.l3, this.G4, this.H4, cVarG, w1Var.t, o0Var, w1Var.f40463h, this.X, this.I2, 3));
        this.J4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(new o0(w1Var, zVar, f1Var, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE, 8), w1Var.f40463h, 27));
        dagger.internal.c cVarA = k0.a(w1Var.N);
        this.K4 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(w1Var.N, this.t, w1Var.u5, w1Var.s, w1Var.K7, w1Var.L7, w1Var.f40459d, w1Var.l3, this.E, w1Var.Y, this.J4, cVarA, w1Var.f40463h, this.I2, 4));
        this.L4 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.l3, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, this.t, w1Var.U7, 2));
        this.M4 = m0.j(w1Var, zVar, f1Var, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
        dagger.internal.a.a(this.k4, dagger.internal.b.b(new o0(w1Var, zVar, f1Var, 81, 8)));
        this.N4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.t, w1Var.r, w1Var.N, w1Var.v, 0));
        this.O4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.t, w1Var.N, 1));
        int i3 = 0;
        this.P4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.t, w1Var.N, i3));
        this.Q4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(w1Var.t, w1Var.N, w1Var.r, i3));
    }

    public final void m() {
        w1 w1Var = this.b;
        v1 v1Var = w1Var.r;
        this.R4 = l0.B(w1Var.t, w1Var.f40463h, v1Var, w1Var.f40467l);
        int i2 = PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE;
        int i3 = 8;
        z zVar = this.f39577c;
        f1 f1Var = this.f39578d;
        this.S4 = new o0(w1Var, zVar, f1Var, i2, i3);
        this.T4 = new o0(w1Var, zVar, f1Var, PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE, i3);
        this.U4 = m0.j(w1Var, zVar, f1Var, PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE);
        dagger.internal.e eVarJ = m0.j(w1Var, zVar, f1Var, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE);
        this.V4 = eVarJ;
        this.W4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.t(this.c2, this.k4, this.N4, this.O4, this.P4, this.Q4, this.R4, w1Var.r, w1Var.pb, this.S4, this.o4, w1Var.E3, w1Var.v, w1Var.G7, this.T4, this.U4, w1Var.Y, this.q4, w1Var.o, w1Var.l3, eVarJ, this.F3, w1Var.t, this.e2, w1Var.N, this.w4, this.K3, this.I2));
        this.X4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.t, w1Var.r, this.V4, this.s, w1Var.o, this.X, 3));
        this.Y4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.r, w1Var.t, this.f39586l, w1Var.Z, 22));
        this.Z4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, w1Var.t, w1Var.N, w1Var.K7, w1Var.L7, this.p1, 13));
        this.a5 = dagger.internal.b.b(new o0(w1Var, zVar, f1Var, 80, 8));
        this.b5 = dagger.internal.c.a(new in.swiggy.android.dish.toppicks.b(w1Var.f40465j, 2));
        this.c5 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(w1Var.f40465j, w1Var.t, w1Var.r, 3));
        int i4 = 8;
        this.d5 = dagger.internal.b.b(new o0(w1Var, zVar, f1Var, 110, i4));
        this.e5 = dagger.internal.b.b(new o0(w1Var, zVar, f1Var, 109, i4));
        this.f5 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.K7, w1Var.L7, this.t, w1Var.N, 4));
        this.g5 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(this.t, w1Var.N, w1Var.r, 29));
        this.h5 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.K7, w1Var.L7, this.t, w1Var.N, 3));
        this.i5 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(this.L4, w1Var.Q, w1Var.L7, w1Var.K7, this.t, w1Var.N, w1Var.t, w1Var.u5, w1Var.r, w1Var.s, w1Var.f40465j, 3));
        this.j5 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.K7, w1Var.L7, w1Var.t, w1Var.r, w1Var.f40459d, this.c2, this.f39586l, 7));
        int i5 = 8;
        dagger.internal.a.a(this.c2, new o0(w1Var, zVar, f1Var, 10, i5));
        this.k5 = new o0(w1Var, zVar, f1Var, 0, i5);
    }

    public final void n() {
        w1 w1Var = this.b;
        int i2 = 8;
        this.a4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, this.s, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, i2));
        this.b4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, this.s, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, i2));
        z zVar = this.f39577c;
        f1 f1Var = this.f39578d;
        this.c4 = new o0(w1Var, zVar, f1Var, 79, 8);
        this.d4 = dagger.internal.c.a(dagger.internal.d.a());
        this.e4 = com.swiggy.assure.v1.x0.i(w1Var.r, w1Var.N, this.X);
        this.f4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.K7, w1Var.E3, w1Var.N, this.t, w1Var.I, this.X, 9));
        int i3 = 8;
        this.g4 = dagger.internal.b.b(new o0(w1Var, zVar, f1Var, 46, i3));
        this.h4 = m0.j(w1Var, zVar, f1Var, 82);
        this.i4 = m0.j(w1Var, zVar, f1Var, 83);
        this.j4 = m0.j(w1Var, zVar, f1Var, 84);
        this.k4 = new dagger.internal.a();
        this.l4 = new o0(w1Var, zVar, f1Var, 86, i3);
        this.m4 = dagger.internal.f.a(new o0(w1Var, zVar, f1Var, 89, i3));
        this.n4 = dagger.internal.f.a(new o0(w1Var, zVar, f1Var, 90, i3));
        this.o4 = new o0(w1Var, zVar, f1Var, 88, i3);
        this.p4 = new o0(w1Var, zVar, f1Var, 87, i3);
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.L7, w1Var.o, w1Var.K7, k0.p(w1Var.r, w1Var.f40467l)));
        this.q4 = cVarA;
        this.r4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.l4, this.t, w1Var.f40463h, w1Var.Ja, this.p4, this.s, cVarA, this.F3, this.X, 5));
        int i4 = 8;
        this.s4 = new o0(w1Var, zVar, f1Var, 85, i4);
        this.t4 = new o0(w1Var, zVar, f1Var, 91, i4);
        this.u4 = new o0(w1Var, zVar, f1Var, 92, i4);
        this.v4 = new o0(w1Var, zVar, f1Var, 93, i4);
        this.w4 = new o0(w1Var, zVar, f1Var, 94, i4);
    }

    public final void o(in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar) {
        w1 w1Var = this.b;
        bVar.f69362c = dagger.internal.b.a(w1Var.L7);
        bVar.f69363d = dagger.internal.b.a(w1Var.K7);
        bVar.f69364e = dagger.internal.b.a(w1Var.E3);
        bVar.f69365f = dagger.internal.b.a(this.t);
        bVar.f69366g = dagger.internal.b.a(w1Var.I);
        bVar.f69368i = dagger.internal.b.a(w1Var.N);
        bVar.f69369j = dagger.internal.b.a(w1Var.Y);
    }

    public final void p(in.swiggy.android.widget.grid.rxcards.factory.b bVar) {
        w1 w1Var = this.b;
        bVar.f72945g = dagger.internal.b.a(this.u3);
        bVar.f72946h = new in.swiggy.android.mxn.feature.dynamicwidget.g((in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.dynamicwidget.common.d) this.w.get(), (in.swiggy.android.dynamicwidget.common.b) this.x.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) this.B.get(), (in.swiggy.android.tejas.feature.dynamicwidget.network.a) this.y.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.mxn.feature.dynamicwidget.h) this.A.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) this.t.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) w1Var.o9.get(), (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) w1Var.p9.get(), (IFeatureFlags) w1Var.f40463h.get());
    }

    public final in.swiggy.android.listingkit.utils.h q() {
        return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final in.swiggy.android.instamart.alerts.b r() {
        return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final Map s() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(18);
        in.swiggy.android.dovoucher.factory.a aVar = new in.swiggy.android.dovoucher.factory.a(0);
        aVar.b = (dagger.b) this.k3.f27364a;
        in.swiggy.android.widget.griddishfirst.b bVarN = in.swiggy.android.compose.screen.host.o6.n(n0VarA, GridSkuCollectionsSection.class, aVar);
        bVarN.f73057c = (dagger.b) this.s3.f27364a;
        w1 w1Var = this.b;
        bVarN.f73058d = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        bVarN.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        n0VarA.b(GridDishFirstSection.class, bVarN);
        in.swiggy.android.widget.grid.meals.b bVar = new in.swiggy.android.widget.grid.meals.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
        bVar.f72382c = (dagger.b) this.t3.f27364a;
        in.swiggy.android.dovoucher.factory.a aVarV = l0.v(n0VarA, GridMealsSection.class, bVar);
        aVarV.b = (dagger.b) this.v3.f27364a;
        in.swiggy.android.widget.grid.rxcards.similar.a aVarW = l0.w(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.restaurants.a.class, aVarV);
        aVarW.b = (dagger.b) this.w3.f27364a;
        aVarW.f73018c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarW.f73019d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarW.f73020e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        in.swiggy.android.widget.grid.rxcards.favourite.a aVarA = m0.A(n0VarA, GridSimilarRestaurantSection.class, aVarW);
        aVarA.f72949a = (dagger.b) this.B3.f27364a;
        aVarA.b = (dagger.b) this.C3.f27364a;
        aVarA.f72950c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarA.f72951d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarA.f72952e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVarA.f72953f = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        aVarA.f72954g = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVarA.f72955h = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVarA.f72956i = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        aVarA.f72957j = (SharedPreferences) w1Var.f40459d.get();
        in.swiggy.android.dovoucher.factory.a aVarJ = com.swiggy.assure.v1.x0.j(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class, aVarA);
        aVarJ.b = (dagger.b) this.D3.f27364a;
        n0VarA.b(GridGenericDinersoneRestaurantSection.class, aVarJ);
        n0VarA.b(in.swiggy.android.tejas.commons.instamart.grid.models.a.class, new in.swiggy.android.widget.grid.meals.b(da.c(w1Var), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.F3.get()));
        n0VarA.b(GridCategoryCollectionSection.class, new in.swiggy.android.widget.instamart.grid.factory.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.F3.get()));
        n0VarA.b(CompositeCardSection.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.F3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), da.c(w1Var)));
        n0VarA.b(in.swiggy.android.tejas.im.multicategory.models.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.F3.get(), 0));
        dagger.internal.e eVar = this.t;
        n0VarA.b(in.swiggy.android.tejas.im.topPicks.c.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.listingkit.interfaces.k) eVar.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.F3.get(), q()));
        n0VarA.b(in.swiggy.android.tejas.im.valuePerception.a.class, new in.swiggy.android.widget.instamart.grid.factory.d((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), w1Var.n0(), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.listingkit.interfaces.k) eVar.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.F3.get(), q()));
        n0VarA.b(in.swiggy.android.tejas.im.prebook.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.F3.get(), 1));
        n0VarA.b(in.swiggy.android.tejas.im.reels.models.b.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.component.reels.c) w1Var.bb.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.F3.get(), (in.swiggy.android.instamart.repository.d) w1Var.cb.get()));
        n0VarA.b(in.swiggy.android.tejas.im.dynamicItemCard.a.class, new in.swiggy.android.widget.grid.rxcards.similar.a(i(), da.c(w1Var), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.F3.get(), (dagger.b) this.D.f27364a));
        n0VarA.b(in.swiggy.android.feature.home.bookinghud.b.class, new in.swiggy.android.feature.home.bookinghud.e());
        n0VarA.b(DineoutRestaurantSection.class, new in.swiggy.android.dodineoutwidgets.factories.l((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) eVar.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), new in.swiggy.android.web.intentChooser.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())), (in.swiggy.android.apputils.d0) w1Var.l3.get()));
        return n0VarA.a();
    }

    public final Map t() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(17);
        n0VarA.b(in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.dagger.gifting.a.k());
        n0VarA.b(x6.class, i9.g());
        n0VarA.b(in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.tejas.feature.trackv3.b.b());
        n0VarA.b(in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.rxcards.view.di.a.f());
        n0VarA.b(in.swiggy.android.widget.grid.meals.view.di.a.class, in.swiggy.android.tejas.feature.trackv3.b.n());
        n0VarA.b(in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.tejas.feature.trackv3.b.e());
        n0VarA.b(in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.a.b());
        n0VarA.b(in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class, in.swiggy.android.widget.grid.rxcards.view.di.a.e());
        n0VarA.b(in.swiggy.android.widget.instamart.grid.di.a.class, in.swiggy.android.widget.grid.rxcards.view.di.a.l());
        n0VarA.b(in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.feature.suggester.fragment.a.f());
        n0VarA.b(in.swiggy.android.instamart_widgets.di.b.class, in.swiggy.android.feature.suggester.fragment.a.g());
        n0VarA.b(in.swiggy.android.widget.list.label.di.a.class, in.swiggy.android.tejas.feature.trackv3.b.t());
        n0VarA.b(in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.grid.rxcards.view.di.a.q());
        n0VarA.b(in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.a.d());
        n0VarA.b(in.swiggy.android.widgetlist.menufooter.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.a.c());
        n0VarA.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
        n0VarA.b(in.swiggy.android.dodineoutwidgets.di.a.class, in.swiggy.android.dagger.gifting.a.e());
        return n0VarA.a();
    }

    public final ImmutableMap u() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(9);
        dagger.b bVar = (dagger.b) this.f5.f27364a;
        dagger.internal.e eVar = this.f39584j;
        n0VarA.b(TextBannerEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a(bVar, (String) eVar.get(), 2));
        n0VarA.b(DinersoneRestaurantEntity.class, new in.swiggy.android.widget_item_ticket_info.factories.b((dagger.b) this.g5.f27364a, (String) eVar.get(), (in.swiggy.android.listingkit.interfaces.e) this.p.get()));
        dagger.b bVar2 = (dagger.b) this.h5.f27364a;
        w1 w1Var = this.b;
        n0VarA.b(in.swiggy.android.tejas.feature.floatingprogressbutton.model.c.class, new in.swiggy.android.widget_item_floating_progress_button.factories.a(bVar2, (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (String) eVar.get()));
        n0VarA.b(BookingDataEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) this.i5.f27364a, (String) eVar.get(), 0));
        n0VarA.b(in.swiggy.android.tejas.feature.container.model.a.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) this.j5.f27364a, (String) eVar.get(), 1));
        n0VarA.b(EntityTileListingCardEntity.class, new in.swiggy.android.widget_item_entity_tile.factories.b((in.swiggy.android.apputils.d0) w1Var.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) this.F.f27364a, (dagger.b) this.H.f27364a, (dagger.b) this.G.f27364a, (String) eVar.get()));
        n0VarA.b(DineoutRestaurantBigTileEntity.class, g());
        n0VarA.b(DineoutRestaurantCollectionEntity.class, new in.swiggy.android.dodineoutwidgets.factories.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.t.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), g(), h()));
        n0VarA.b(DineoutRestaurantSmallTileEntity.class, h());
        return n0VarA.a();
    }

    public final Map v() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(17);
        w1 w1Var = this.b;
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        dagger.internal.e eVar = this.t;
        in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) eVar.get();
        dagger.internal.e eVar2 = this.s;
        in.swiggy.android.widget.multisizemxn.a aVar2 = new in.swiggy.android.widget.multisizemxn.a(kVar, aVar, cVar, kVar2, (in.swiggy.android.mndutils.interfaces.p) eVar2.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), q());
        aVar2.s = (io.reactivex.d) this.p1.get();
        dagger.internal.e eVar3 = this.f39579e;
        aVar2.t = (io.reactivex.internal.disposables.a) eVar3.get();
        aVar2.u = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
        dagger.internal.e eVar4 = this.Z;
        aVar2.v = (MutableLiveData) eVar4.get();
        aVar2.w = (MutableLiveData) this.h4.get();
        aVar2.x = (in.swiggy.android.mndutils.h) w1Var.q9.get();
        aVar2.y = new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (SharedPreferences) w1Var.f40459d.get());
        aVar2.z = (BusinessLine) this.i4.get();
        aVar2.A = (in.swiggy.android.apputils.d0) w1Var.l3.get();
        aVar2.B = (dagger.b) this.D.f27364a;
        dagger.internal.e eVar5 = this.X;
        aVar2.q = (in.swiggy.android.listingkit.handlers.c) eVar5.get();
        aVar2.r = (in.swiggy.android.listingkit.interfaces.v) this.j4.get();
        n0VarA.b(in.swiggy.android.tejas.feature.home.model.staggeredgrid.d.class, aVar2);
        in.swiggy.android.widget.clustercard.j jVar = new in.swiggy.android.widget.clustercard.j((dagger.b) this.x4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get());
        jVar.f69456e = dagger.internal.b.a(w1Var.L7);
        jVar.f69457f = dagger.internal.b.a(w1Var.K7);
        n0VarA.b(ClusterCardContainerEntity.class, jVar);
        in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) this.r4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
        o(bVar);
        n0VarA.b(ItemsCollectionCardEntity.class, bVar);
        in.swiggy.android.feature.progressivebanner.b bVar2 = new in.swiggy.android.feature.progressivebanner.b((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get());
        bVar2.f49873f = (in.swiggy.android.listingkit.handlers.c) eVar5.get();
        n0VarA.b(in.swiggy.android.tejas.feature.home.model.progressivebanner.c.class, bVar2);
        in.swiggy.android.clusterwidget.factory.a aVarX = m0.x(n0VarA, in.swiggy.android.tejas.feature.home.model.progressivebanner.e.class, new in.swiggy.android.feature.progressivebanner.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) eVar.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (io.reactivex.internal.disposables.a) eVar3.get(), (io.reactivex.processors.a) w1Var.Y8.get(), (MutableLiveData) eVar4.get()));
        aVarX.f31177a = (dagger.b) this.y4.f27364a;
        aVarX.b = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVarX.f31178c = (IFeatureFlags) w1Var.f40463h.get();
        aVarX.f31179d = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVarX.f31180e = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarX.f31181f = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarX.f31182g = dagger.internal.b.a(this.E4);
        aVarX.f31183h = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVarX.f31184i = (BusinessLine) this.i4.get();
        aVarX.f31185j = dagger.internal.b.a(w1Var.f40459d);
        aVarX.f31187l = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        aVarX.f31186k = (in.swiggy.android.listingkit.handlers.c) eVar5.get();
        n0VarA.b(in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b.class, aVarX);
        in.swiggy.android.widget.primaryfilters.a aVar3 = new in.swiggy.android.widget.primaryfilters.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (SharedPreferences) w1Var.f40459d.get());
        aVar3.f76407h = (in.swiggy.android.listingkit.handlers.c) eVar5.get();
        n0VarA.b(in.swiggy.android.tejas.feature.home.model.primaryfilter.d.class, aVar3);
        in.swiggy.android.feature.progressivebanner.b bVar3 = new in.swiggy.android.feature.progressivebanner.b((dagger.b) this.I4.f27364a);
        bVar3.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        bVar3.f49870c = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        bVar3.f49872e = (in.swiggy.android.mndutils.interfaces.p) eVar2.get();
        bVar3.f49873f = (in.swiggy.android.listingkit.interfaces.k) eVar.get();
        n0VarA.b(StackedDiscoveryWidgetEntity.class, bVar3);
        in.swiggy.android.widget.inlineFilters.utils.b bVar4 = new in.swiggy.android.widget.inlineFilters.utils.b((dagger.b) this.K4.f27364a);
        bVar4.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        bVar4.f73570c = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.dodineoutwidgets.factories.a aVarV = n0.v(n0VarA, in.swiggy.android.tejas.instamart.inlineFilters.data.b.class, bVar4);
        aVarV.b = (dagger.b) this.L4.f27364a;
        in.swiggy.android.dodineoutwidgets.factories.a aVarY = m0.y(n0VarA, NudgeListingCardEntity.class, aVarV);
        aVarY.b = (dagger.b) this.N.f27364a;
        n0VarA.b(BalanceSummaryWidgetEntity.class, aVarY);
        in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a aVar4 = new in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a();
        aVar4.f79388a = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVar4.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVar4.f79389c = (IFeatureFlags) w1Var.f40463h.get();
        aVar4.f79390d = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
        aVar4.f79391e = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        aVar4.f79392f = (in.swiggy.android.listingkit.interfaces.k) eVar.get();
        aVar4.f79394h = (io.reactivex.internal.disposables.a) eVar3.get();
        aVar4.f79395i = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVar4.f79396j = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVar4.f79397k = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVar4.f79398l = (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get();
        aVar4.f79399m = (io.reactivex.processors.b) this.C.get();
        aVar4.n = dagger.internal.b.a(w1Var.y9);
        aVar4.o = (in.swiggy.android.mndutils.interfaces.p) eVar2.get();
        aVar4.p = (SharedPreferences) w1Var.f40459d.get();
        aVar4.f79393g = (in.swiggy.android.listingkit.handlers.a) this.E.get();
        n0VarA.b(DinersoneRestaurantEntity.class, aVar4);
        n0VarA.b(LabelEntity.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), in.swiggy.android.tejas.feature.trackv3.b.x((String) this.f39584j.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) eVar.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
        n0VarA.b(in.swiggy.android.tejas.feature.listing.collection.model.d.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), dagger.internal.b.a(this.c2), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) eVar.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
        n0VarA.b(in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) eVar.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.handlers.b) this.M4.get()));
        in.swiggy.android.mvvm.services.k kVar3 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        in.swiggy.android.menucommons.datamodel.h1 h1Var = (in.swiggy.android.menucommons.datamodel.h1) this.f39577c.n.get();
        dagger.internal.e eVar6 = this.e3;
        n0VarA.b(in.swiggy.android.tejas.feature.menu.restlicense.model.b.class, new in.swiggy.android.widget.list.expandable.cta.factory.a(kVar3, cVar2, h1Var, (in.swiggy.android.menu.impl.a) eVar6.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), dagger.internal.b.a(this.e2)));
        n0VarA.b(in.swiggy.android.tejas.feature.menu.restaddress.model.b.class, new in.swiggy.android.widgetlist.menufooter.factory.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.menu.impl.a) eVar6.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get()));
        return n0VarA.a();
    }

    public final Set w() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) this.S3.f27364a));
    }

    public final Set x() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) this.X3.f27364a));
    }

    public final Set y() {
        in.swiggy.android.dynamicwidget.common.theme.d dVarI = i();
        dagger.b bVar = (dagger.b) this.P3.f27364a;
        in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.F3.get();
        in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) this.t.get();
        in.swiggy.android.gridsectionfactory.view.a aVar2 = (in.swiggy.android.gridsectionfactory.view.a) this.f39585k.get();
        w1 w1Var = this.b;
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(dVarI, bVar, aVar, kVar, aVar2, dagger.internal.b.a(w1Var.E3), dagger.internal.b.a(w1Var.La), (SharedPreferences) w1Var.I.get()));
    }

    public final Set z() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) this.W3.f27364a));
    }
}
