package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import androidx.lifecycle.MutableLiveData;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DineoutRestaurantSection;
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
import in.swiggy.android.widget.grid.rxcards.RxWidgetType;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class d3 implements dagger.android.b {
    public final dagger.internal.e A;
    public final dagger.internal.c A0;
    public final dagger.internal.e A1;
    public final dagger.internal.c A2;
    public final dagger.internal.c A3;
    public final dagger.internal.e A4;
    public dagger.internal.c A5;
    public final dagger.internal.e B;
    public final dagger.internal.c B2;
    public dagger.internal.c B3;
    public final dagger.internal.e B4;
    public o0 B5;
    public final dagger.internal.e C;
    public final dagger.internal.c C0;
    public final dagger.internal.c C1;
    public final dagger.internal.c C2;
    public dagger.internal.c C3;
    public final dagger.internal.e C4;
    public dagger.internal.e C5;
    public final dagger.internal.e D;
    public final dagger.internal.c D2;
    public dagger.internal.e D3;
    public final dagger.internal.a D4;
    public o0 D5;
    public final dagger.internal.c E;
    public final dagger.internal.c E2;
    public dagger.internal.c E3;
    public final o0 E4;
    public dagger.internal.e E5;
    public final dagger.internal.c F;
    public final o0 F2;
    public dagger.internal.c F3;
    public final dagger.internal.c F4;
    public o0 F5;
    public final o0 G;
    public final o0 G2;
    public dagger.internal.c G3;
    public final o0 G4;
    public dagger.internal.e G5;
    public final dagger.internal.c H;
    public final dagger.internal.c H2;
    public dagger.internal.c H3;
    public final dagger.internal.c H4;
    public dagger.internal.e H5;
    public final dagger.internal.c I;
    public final dagger.internal.c I2;
    public dagger.internal.c I3;
    public final dagger.internal.c I4;
    public dagger.internal.e I5;
    public final o0 J;
    public final dagger.internal.c J2;
    public dagger.internal.c J3;
    public final o0 J4;
    public dagger.internal.e J5;
    public final o0 K;
    public final dagger.internal.c K2;
    public dagger.internal.c K3;
    public final dagger.internal.c K4;
    public o0 K5;
    public final o0 L;
    public final dagger.internal.c L2;
    public dagger.internal.c L3;
    public final dagger.internal.c L4;
    public dagger.internal.e L5;
    public final o0 M;
    public final dagger.internal.c M2;
    public dagger.internal.c M3;
    public final dagger.internal.c M4;
    public dagger.internal.e M5;
    public final o0 N;
    public final dagger.internal.c N2;
    public dagger.internal.c N3;
    public final o0 N4;
    public o0 N5;
    public final dagger.internal.c O;
    public final o0 O2;
    public dagger.internal.c O3;
    public dagger.internal.c O4;
    public o0 O5;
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
    public dagger.internal.e S4;
    public final dagger.internal.c T;
    public final dagger.internal.c T1;
    public final dagger.internal.e T2;
    public dagger.internal.c T3;
    public dagger.internal.c T4;
    public final dagger.internal.c U;
    public final dagger.internal.e U1;
    public final o0 U2;
    public dagger.internal.c U3;
    public dagger.internal.c U4;
    public final dagger.internal.c V;
    public final dagger.internal.e V1;
    public final o0 V2;
    public dagger.internal.c V3;
    public dagger.internal.c V4;
    public final o0 W;
    public final dagger.internal.c W1;
    public final o0 W2;
    public dagger.internal.a W3;
    public dagger.internal.c W4;
    public final dagger.internal.c X;
    public final dagger.internal.c X1;
    public final o0 X2;
    public o0 X3;
    public o0 X4;
    public final dagger.internal.c Y;
    public final o0 Y1;
    public final o0 Y2;
    public o0 Y3;
    public dagger.internal.c Y4;
    public final dagger.internal.c Z;
    public final dagger.internal.c Z1;
    public final o0 Z2;
    public dagger.internal.c Z3;
    public dagger.internal.c Z4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DiscoveryFragment f39443a;
    public final o0 a2;
    public final dagger.internal.c a3;
    public dagger.internal.c a4;
    public dagger.internal.c a5;
    public final w1 b;
    public final o0 b2;
    public final dagger.internal.c b3;
    public dagger.internal.c b4;
    public dagger.internal.c b5;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m3 f39444c;
    public final dagger.internal.c c0;
    public final dagger.internal.c c1;
    public final dagger.internal.c c2;
    public final dagger.internal.c c3;
    public dagger.internal.c c4;
    public dagger.internal.e c5;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d3 f39445d = this;
    public final dagger.internal.c d2;
    public final dagger.internal.c d3;
    public dagger.internal.c d4;
    public dagger.internal.c d5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f39446e;
    public final dagger.internal.c e1;
    public final dagger.internal.c e2;
    public final dagger.internal.c e3;
    public o0 e4;
    public dagger.internal.c e5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o0 f39447f;
    public final dagger.internal.c f2;
    public final dagger.internal.c f3;
    public dagger.internal.c f4;
    public dagger.internal.c f5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f39448g;
    public final o0 g1;
    public final o0 g2;
    public final dagger.internal.e g3;
    public dagger.internal.c g4;
    public dagger.internal.c g5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f39449h;
    public final dagger.internal.c h2;
    public final dagger.internal.c h3;
    public dagger.internal.c h4;
    public dagger.internal.c h5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f39450i;
    public final o0 i2;
    public final dagger.internal.c i3;
    public dagger.internal.c i4;
    public dagger.internal.c i5;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f39451j;
    public final dagger.internal.c j2;
    public final o0 j3;
    public dagger.internal.e j4;
    public o0 j5;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f39452k;
    public final dagger.internal.c k2;
    public final dagger.internal.e k3;
    public o0 k4;
    public o0 k5;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f39453l;
    public final o0 l2;
    public final dagger.internal.e l3;
    public dagger.internal.c l4;
    public o0 l5;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f39454m;
    public final dagger.internal.c m2;
    public final dagger.internal.e m3;
    public dagger.internal.c m4;
    public o0 m5;
    public final dagger.internal.e n;
    public final dagger.internal.c n2;
    public final dagger.internal.e n3;
    public dagger.internal.c n4;
    public o0 n5;
    public final dagger.internal.e o;
    public final dagger.internal.c o2;
    public final dagger.internal.c o3;
    public dagger.internal.c o4;
    public dagger.internal.c o5;
    public final dagger.internal.e p;
    public final dagger.internal.c p0;
    public final dagger.internal.e p1;
    public final o0 p2;
    public final dagger.internal.c p3;
    public dagger.internal.c p4;
    public dagger.internal.c p5;
    public final dagger.internal.e q;
    public final o0 q2;
    public final dagger.internal.c q3;
    public dagger.internal.c q4;
    public dagger.internal.c q5;
    public final dagger.internal.e r;
    public final dagger.internal.c r2;
    public final dagger.internal.e r3;
    public dagger.internal.c r4;
    public dagger.internal.c r5;
    public final o0 s;
    public final dagger.internal.c s2;
    public final dagger.internal.c s3;
    public dagger.internal.c s4;
    public o0 s5;
    public final o0 t;
    public final dagger.internal.c t2;
    public final dagger.internal.c t3;
    public dagger.internal.e t4;
    public dagger.internal.c t5;
    public final dagger.internal.e u;
    public final dagger.internal.c u2;
    public final dagger.internal.c u3;
    public dagger.internal.e u4;
    public dagger.internal.e u5;
    public final dagger.internal.c v;
    public final o0 v2;
    public final dagger.internal.c v3;
    public final dagger.internal.c v4;
    public dagger.internal.e v5;
    public final dagger.internal.e w;
    public final o0 w2;
    public final dagger.internal.c w3;
    public final dagger.internal.c w4;
    public o0 w5;
    public final dagger.internal.c x;
    public final dagger.internal.e x1;
    public final dagger.internal.c x2;
    public final dagger.internal.c x3;
    public final dagger.internal.c x4;
    public dagger.internal.e x5;
    public final dagger.internal.c y;
    public final dagger.internal.c y1;
    public final dagger.internal.e y2;
    public final dagger.internal.c y3;
    public final dagger.internal.c y4;
    public dagger.internal.e y5;
    public final dagger.internal.c z;
    public final dagger.internal.c z2;
    public final dagger.internal.c z3;
    public final dagger.internal.c z4;
    public o0 z5;

    public d3(w1 w1Var, m3 m3Var, DiscoveryFragment discoveryFragment) {
        this.b = w1Var;
        this.f39444c = m3Var;
        this.f39443a = discoveryFragment;
        this.f39446e = m0.s(w1Var, m3Var, this, 1);
        int i2 = 28;
        this.f39447f = new o0(w1Var, m3Var, this, 2, i2);
        this.f39448g = m0.s(w1Var, m3Var, this, 3);
        this.f39449h = m0.s(w1Var, m3Var, this, 6);
        this.f39450i = m0.s(w1Var, m3Var, this, 7);
        this.f39451j = m0.s(w1Var, m3Var, this, 8);
        this.f39452k = m0.s(w1Var, m3Var, this, 9);
        this.f39453l = m0.s(w1Var, m3Var, this, 5);
        this.f39454m = m0.s(w1Var, m3Var, this, 4);
        this.n = m0.s(w1Var, m3Var, this, 10);
        this.o = m0.s(w1Var, m3Var, this, 13);
        this.p = m0.s(w1Var, m3Var, this, 12);
        this.q = m0.s(w1Var, m3Var, this, 15);
        this.r = m0.s(w1Var, m3Var, this, 14);
        this.s = new o0(w1Var, m3Var, this, 17, i2);
        this.t = new o0(w1Var, m3Var, this, 16, i2);
        dagger.internal.e eVarS = m0.s(w1Var, m3Var, this, 18);
        this.u = eVarS;
        this.v = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.r, this.t, m3Var.S3, eVarS, w1Var.L9, 12));
        dagger.internal.e eVarS2 = m0.s(w1Var, m3Var, this, 19);
        this.w = eVarS2;
        int i3 = 2;
        this.x = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.r, this.t, m3Var.S3, this.u, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, eVarS2, this.n, i3));
        this.y = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.r, this.t, m3Var.S3, this.u, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.w, this.n, 2));
        this.z = dagger.internal.c.a(dagger.internal.d.a());
        this.A = m0.s(w1Var, m3Var, this, 21);
        this.B = m0.s(w1Var, m3Var, this, 20);
        this.C = m0.s(w1Var, m3Var, this, 22);
        this.D = m0.s(w1Var, m3Var, this, 23);
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.K7, w1Var.L7, w1Var.N, w1Var.r, w1Var.U7, 11));
        this.E = cVarA;
        this.F = k0.h(in.swiggy.android.compose.screen.host.o6.k(cVarA, w1Var.N, w1Var.f40459d, m3Var.o2), w1Var.r);
        int i4 = 28;
        o0 o0Var = new o0(w1Var, m3Var, this, 24, i4);
        this.G = o0Var;
        dagger.internal.c cVarA2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, o0Var, this.w, m3Var.o2, w1Var.Q, 2));
        this.H = cVarA2;
        this.I = k0.f(cVarA2);
        this.J = new o0(w1Var, m3Var, this, 25, i4);
        o0 o0Var2 = new o0(w1Var, m3Var, this, 26, i4);
        o0 o0Var3 = new o0(w1Var, m3Var, this, 27, i4);
        this.K = o0Var3;
        o0 o0Var4 = new o0(w1Var, m3Var, this, 28, i4);
        this.L = o0Var4;
        o0 o0Var5 = new o0(w1Var, m3Var, this, 29, i4);
        o0 o0Var6 = new o0(w1Var, m3Var, this, 30, i4);
        this.M = o0Var6;
        o0 o0Var7 = new o0(w1Var, m3Var, this, 31, i4);
        this.N = o0Var7;
        int i5 = 1;
        dagger.internal.c cVarA3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(o0Var2, o0Var3, w1Var.L7, m3Var.o2, o0Var4, w1Var.U7, w1Var.f40465j, o0Var5, o0Var6, o0Var7, this.q, w1Var.W7, w1Var.o9, w1Var.p9, w1Var.f40463h, i5));
        this.O = cVarA3;
        this.P = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.J, cVarA3, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, m3Var.o2, w1Var.l3, this.w, 3));
        int i6 = 3;
        this.Q = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.J, this.O, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, m3Var.o2, w1Var.l3, this.w, i6));
        dagger.internal.c cVarA4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.J, this.O, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, m3Var.o2, w1Var.l3, this.w, i6));
        this.R = cVarA4;
        this.S = in.swiggy.android.compose.screen.host.o6.j(l0.r(w1Var.l3, w1Var.N, this.P, this.Q, cVarA4));
        this.T = l0.j(w1Var.t);
        this.U = l0.p(w1Var.G5);
        this.V = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.r, w1Var.U7, w1Var.Ra, w1Var.f40463h, w1Var.r, w1Var.W7, w1Var.Sa, w1Var.K7, w1Var.L7, this.u, 2));
        o0 o0Var8 = new o0(w1Var, m3Var, this, 32, 28);
        this.W = o0Var8;
        dagger.internal.c cVarA5 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, o0Var8, this.r, w1Var.f40465j, w1Var.Sa, w1Var.f40463h, 15));
        this.X = cVarA5;
        this.Y = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.N, w1Var.r, w1Var.f40465j, w1Var.f40459d, w1Var.f40466k, this.V, cVarA5, new o0(w1Var, m3Var, this, 33, 28), w1Var.Ra, w1Var.f40463h));
        this.Z = k0.o(w1Var.l3, this.q, w1Var.s9, w1Var.n9);
        dagger.internal.c cVarI = k0.i(w1Var.m7);
        this.c0 = cVarI;
        this.p0 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.J, this.V, this.X, this.Z, this.O, w1Var.K7, m3Var.n2, w1Var.L7, cVarI, w1Var.s3));
        this.A0 = dagger.internal.c.a(dagger.internal.d.a());
        this.C0 = l0.h(k0.y(w1Var.s9, w1Var.n9, w1Var.l3), this.q);
        this.c1 = k0.g(k0.j(w1Var.s9, w1Var.n9, w1Var.l3), this.q);
        this.e1 = l0.A(this.u);
        this.g1 = new o0(w1Var, m3Var, this, 34, 28);
        this.p1 = m0.s(w1Var, m3Var, this, 35);
        dagger.internal.e eVarS3 = m0.s(w1Var, m3Var, this, 36);
        this.x1 = eVarS3;
        this.y1 = l0.o(m3Var.o2, w1Var.r, w1Var.N, this.p1, eVarS3);
        dagger.internal.e eVarS4 = m0.s(w1Var, m3Var, this, 37);
        this.A1 = eVarS4;
        v1 v1Var = w1Var.r;
        o0 o0Var9 = this.g1;
        dagger.internal.e eVar = w1Var.t;
        dagger.internal.e eVar2 = w1Var.r9;
        dagger.internal.e eVar3 = this.B;
        dagger.internal.c cVarA6 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(v1Var, o0Var9, eVar, eVar2, eVar3, w1Var.o, m3Var.o2, eVar3, this.y1, m3Var.w2, eVarS4, w1Var.N, w1Var.j9, this.w, 1));
        this.C1 = cVarA6;
        this.T1 = k0.C(cVarA6);
        this.U1 = m0.s(w1Var, m3Var, this, 38);
        dagger.internal.e eVarS5 = m0.s(w1Var, m3Var, this, 39);
        this.V1 = eVarS5;
        this.W1 = k0.w(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.t, w1Var.r, w1Var.f40459d, w1Var.Y, w1Var.f40467l, this.U1, eVarS5, 8)));
        this.X1 = k0.b(w1Var.N, l0.k(w1Var.f40463h, l0.u(w1Var.K7, w1Var.L7, w1Var.r, w1Var.N)), this.u);
        this.Y1 = new o0(w1Var, m3Var, this, 40, 28);
        this.Z1 = l0.i(in.swiggy.android.compose.screen.host.o6.A(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.r, w1Var.t, this.Y1, w1Var.Fa, w1Var.Va, m0.h(w1Var.K7, w1Var.y9, w1Var.L7, w1Var.r, w1Var.f40459d), m3Var.V3))), w1Var.K7, w1Var.L7, w1Var.N);
        int i7 = 28;
        o0 o0Var10 = new o0(w1Var, m3Var, this, 42, i7);
        this.a2 = o0Var10;
        o0 o0Var11 = new o0(w1Var, m3Var, this, 43, i7);
        this.b2 = o0Var11;
        this.c2 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, o0Var10, o0Var11, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, m3Var.o2, w1Var.o, w1Var.l3, 1));
        this.d2 = l0.g(this.c2, dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, this.a2, this.b2, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, m3Var.o2, w1Var.o, w1Var.l3, 0)));
        dagger.internal.c cVarX = k0.x(w1Var.t);
        this.e2 = cVarX;
        int i8 = 28;
        this.f2 = dagger.internal.c.a(new in.swiggy.android.widget.griddishfirst.f(w1Var.L9, w1Var.r, w1Var.f40463h, w1Var.L7, w1Var.K7, m3Var.w2, w1Var.o, m3Var.o2, this.B, w1Var.f40466k, w1Var.f40459d, w1Var.u5, w1Var.f40467l, w1Var.s, this.p1, w1Var.s3, cVarX, new o0(w1Var, m3Var, this, 44, i8), new o0(w1Var, m3Var, this, 45, i8), new o0(w1Var, m3Var, this, 46, i8), new o0(w1Var, m3Var, this, 47, i8), this.K, this.N, this.L, w1Var.f40465j, this.M, w1Var.o9, w1Var.p9, w1Var.H5, m3Var.y2, this.x1, this.u, this.w, new o0(w1Var, m3Var, this, 48, i8)));
        o0 o0Var12 = new o0(w1Var, m3Var, this, 49, 28);
        this.g2 = o0Var12;
        this.h2 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.l3, o0Var12, this.e2, m3Var.y2, 1));
        int i9 = 28;
        this.i2 = new o0(w1Var, m3Var, this, 51, i9);
        this.j2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.t, w1Var.r, w1Var.N, m3Var.o2, w1Var.f40466k, w1Var.f40459d, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.e2, new o0(w1Var, m3Var, this, 50, i9), 5));
        this.k2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.f40466k, w1Var.f40459d, w1Var.t, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.e2, new o0(w1Var, m3Var, this, 52, 28), 6));
        dagger.internal.c cVar = m6.f40001a;
        o0 o0Var13 = new o0(w1Var, m3Var, this, 53, 28);
        this.l2 = o0Var13;
        this.m2 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(w1Var.t, w1Var.r, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.G7, w1Var.Z, w1Var.K7, w1Var.L7, m3Var.o2, this.B, w1Var.f40463h, this.e2, w1Var.s3, w1Var.f40465j, this.i2, cVar, o0Var13, 6));
        this.n2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(this.G, w1Var.o, m3Var.o2, w1Var.r9, this.B, this.i2, this.e2, w1Var.f40463h, this.l2, m3Var.S3, 4));
        this.o2 = dagger.internal.c.a(new in.swiggy.android.accounts.viewmodel.n(w1Var.t, w1Var.y9, w1Var.f40463h, this.G, w1Var.o, m3Var.o2, this.B, w1Var.K7, w1Var.L7, w1Var.x9, w1Var.r, w1Var.N, w1Var.Q, w1Var.f40459d, m3Var.n2, this.e2, this.q, w1Var.ab, this.w, new o0(w1Var, m3Var, this, 54, 28), 3));
        int i10 = 28;
        this.p2 = new o0(w1Var, m3Var, this, 56, i10);
        this.q2 = new o0(w1Var, m3Var, this, 55, i10);
        this.r2 = dagger.internal.c.a(new in.swiggy.android.mxn.grid.basevm.g(this.F, this.I, this.S, this.T, this.U, this.Y, this.p0, this.A0, this.C0, this.c1, this.e1, this.T1, w1Var.f40459d, w1Var.f40465j, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.Ta, w1Var.f40466k, this.W1, w1Var.E3, this.X1, this.Z1, m3Var.o2, w1Var.I, w1Var.f40463h, this.c0, new o0(w1Var, m3Var, this, 41, i10), w1Var.l3, this.u, w1Var.H7));
        dagger.internal.c cVarH = com.swiggy.assure.v1.x0.h(this.r);
        this.s2 = cVarH;
        this.t2 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(w1Var.G5, w1Var.N, w1Var.Qa, w1Var.s, w1Var.f40467l, w1Var.u5, this.B, this.v, m3Var.o2, m3Var.n2, this.r2, cVarH, w1Var.f40463h, w1Var.r, w1Var.t));
        this.u2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.r, this.t, m3Var.S3, this.u, w1Var.L9, 12));
        dagger.internal.c cVarA7 = dagger.internal.c.a(dagger.internal.d.a());
        int i11 = 28;
        o0 o0Var14 = new o0(w1Var, m3Var, this, 57, i11);
        this.v2 = o0Var14;
        o0 o0Var15 = new o0(w1Var, m3Var, this, 58, i11);
        this.w2 = o0Var15;
        this.x2 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.r2, cVarA7, w1Var.q9, w1Var.U7, w1Var.f40463h, w1Var.W7, w1Var.L7, w1Var.K7, w1Var.f40467l, w1Var.La, w1Var.s, w1Var.Qa, w1Var.s3, w1Var.f40465j, o0Var14, o0Var15, w1Var.Y, this.t, this.u, this.n, m3Var.S3, i5));
        this.y2 = m0.s(w1Var, m3Var, this, 59);
        this.z2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, this.s, w1Var.N, w1Var.r, m3Var.o2, w1Var.H7, w1Var.K7, w1Var.Ca, w1Var.f40463h, this.q2, w1Var.I, w1Var.La, this.u, 1));
        this.A2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, w1Var.K7, w1Var.N, m3Var.o2, w1Var.I, w1Var.Y, w1Var.La, w1Var.t, this.q2, this.s, new o0(w1Var, m3Var, this, 60, 28), this.u, this.n, 2));
        dagger.internal.a aVar = w1Var.N;
        v1 v1Var2 = w1Var.r;
        this.B2 = in.swiggy.android.compose.screen.host.o6.e(aVar, this.O, this.n, this.u, v1Var2);
        this.C2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.K7, w1Var.t, m3Var.o2, w1Var.E3, w1Var.I, w1Var.N, w1Var.H7, this.q2, this.s, w1Var.f40463h, this.u, this.n, 3));
        v1 v1Var3 = w1Var.K7;
        this.D2 = com.swiggy.assure.v1.x0.f(w1Var.N, w1Var.t, w1Var.H7, v1Var3);
        v1 v1Var4 = w1Var.K7;
        this.E2 = in.swiggy.android.compose.screen.host.o6.f(w1Var.N, w1Var.t, m3Var.o2, v1Var4, w1Var.r);
        int i12 = 28;
        o0 o0Var16 = new o0(w1Var, m3Var, this, 61, i12);
        this.F2 = o0Var16;
        o0 o0Var17 = new o0(w1Var, m3Var, this, 62, i12);
        this.G2 = o0Var17;
        this.H2 = com.swiggy.assure.v1.x0.g(dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(o0Var16, o0Var17, w1Var.r, 18)), w1Var.r);
        this.I2 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(this.F2, this.G2, w1Var.N, 17));
        this.J2 = in.swiggy.android.compose.screen.host.o6.d(w1Var.N);
        this.K2 = in.swiggy.android.compose.screen.host.o6.l(m3Var.o2);
        this.L2 = in.swiggy.android.compose.screen.host.o6.l(m3Var.o2);
        int i13 = 8;
        this.M2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, m3Var.n2, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, i13));
        this.N2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, m3Var.n2, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, i13));
        this.O2 = new o0(w1Var, m3Var, this, 63, 28);
        this.P2 = dagger.internal.c.a(dagger.internal.d.a());
        this.Q2 = com.swiggy.assure.v1.x0.i(w1Var.r, w1Var.N, this.u);
        this.R2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.K7, w1Var.E3, w1Var.N, m3Var.o2, w1Var.I, this.u, 9));
        int i14 = 28;
        this.S2 = new o0(w1Var, m3Var, this, 11, i14);
        this.T2 = m0.s(w1Var, m3Var, this, 64);
        this.U2 = new o0(w1Var, m3Var, this, 65, i14);
        this.V2 = new o0(w1Var, m3Var, this, 67, i14);
        this.W2 = new o0(w1Var, m3Var, this, 68, i14);
        this.X2 = new o0(w1Var, m3Var, this, 69, i14);
        this.Y2 = new o0(w1Var, m3Var, this, 70, i14);
        this.Z2 = new o0(w1Var, m3Var, this, 66, i14);
        this.a3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.v8, 19));
        this.b3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(w1Var.N, w1Var.za, w1Var.l3, 9));
        this.c3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, 29));
        this.d3 = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.L7, w1Var.o, w1Var.K7, k0.p(w1Var.r, w1Var.f40467l)));
        this.e3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, 8));
        this.f3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, 18));
        dagger.internal.e eVarS6 = m0.s(w1Var, m3Var, this, 71);
        this.g3 = eVarS6;
        this.h3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(eVarS6, w1Var.N, w1Var.l3, w1Var.f40463h, w1Var.Y, w1Var.t, w1Var.r, 2));
        this.i3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.t, w1Var.r, w1Var.N, w1Var.v, 0));
        this.j3 = new o0(w1Var, m3Var, this, 72, 28);
        this.k3 = m0.s(w1Var, m3Var, this, 77);
        this.l3 = m0.s(w1Var, m3Var, this, 76);
        this.m3 = m0.s(w1Var, m3Var, this, 75);
        this.n3 = m0.s(w1Var, m3Var, this, 78);
        this.o3 = m0.d(w1Var.N, w1Var.t, m0.s(w1Var, m3Var, this, 79), w1Var.r);
        this.p3 = dagger.internal.c.a(dagger.internal.d.a());
        this.q3 = k0.e(w1Var.N, w1Var.r, w1Var.f40463h);
        dagger.internal.e eVarS7 = m0.s(w1Var, m3Var, this, 80);
        this.r3 = eVarS7;
        this.s3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.r, w1Var.K7, w1Var.L7, m3Var.o2, w1Var.N, w1Var.t, eVarS7, w1Var.l3, 3));
        v1 v1Var5 = w1Var.K7;
        v1 v1Var6 = w1Var.L7;
        this.t3 = m0.f(w1Var.N, m3Var.o2, v1Var5, v1Var6);
        this.u3 = k0.c(w1Var.N, w1Var.t);
        this.v3 = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.w3 = l0.q(w1Var.r, w1Var.N);
        this.x3 = in.swiggy.android.compose.screen.host.o6.z(w1Var.N, w1Var.r, w1Var.t);
        this.y3 = k0.l(w1Var.r, w1Var.N);
        this.z3 = k0.m(w1Var.r, w1Var.N, w1Var.t);
        this.A3 = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        l();
        m();
        this.v4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(w1Var.N, w1Var.t, w1Var.r, 20));
        dagger.internal.e eVar4 = w1Var.v;
        v1 v1Var7 = w1Var.w7;
        dagger.internal.e eVar5 = w1Var.x1;
        v1 v1Var8 = w1Var.m3;
        dagger.internal.e eVar6 = w1Var.I5;
        dagger.internal.e eVar7 = w1Var.o;
        dagger.internal.e eVar8 = w1Var.f40459d;
        v1 v1Var9 = w1Var.r;
        dagger.internal.a aVar2 = w1Var.N;
        dagger.internal.e eVar9 = w1Var.t;
        this.w4 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(eVar4, v1Var7, eVar5, v1Var8, eVar6, eVar7, eVar8, v1Var9, v1Var9, aVar2, eVar9, eVar9, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, aVar2, m3Var.o2, 2));
        this.x4 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.r, w1Var.u5, w1Var.t, w1Var.K7, w1Var.Y, w1Var.N, m3Var.o2, 5));
        this.y4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.K7, m3Var.o2, w1Var.N, w1Var.Y, 27));
        this.z4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, w1Var.N, w1Var.r, m3Var.o2, w1Var.f40463h, this.w, 17));
        int i15 = 28;
        this.A4 = dagger.internal.b.b(new o0(w1Var, m3Var, this, 88, i15));
        this.B4 = m0.s(w1Var, m3Var, this, 91);
        this.C4 = m0.s(w1Var, m3Var, this, 92);
        this.D4 = new dagger.internal.a();
        o0 o0Var18 = new o0(w1Var, m3Var, this, 94, i15);
        this.E4 = o0Var18;
        this.F4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(o0Var18, m3Var.o2, w1Var.f40463h, w1Var.Ja, new o0(w1Var, m3Var, this, 95, i15), m3Var.n2, this.d3, this.q2, this.u, 5));
        int i16 = 28;
        o0 o0Var19 = new o0(w1Var, m3Var, this, 93, i16);
        o0 o0Var20 = new o0(w1Var, m3Var, this, 96, i16);
        o0 o0Var21 = new o0(w1Var, m3Var, this, 97, i16);
        o0 o0Var22 = new o0(w1Var, m3Var, this, 98, i16);
        o0 o0Var23 = new o0(w1Var, m3Var, this, 99, i16);
        this.G4 = o0Var23;
        this.H4 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.J, w1Var.N, w1Var.t, this.s, this.D4, m3Var.o2, this.t, this.O, this.q2, o0Var19, this.E4, w1Var.E3, w1Var.I, o0Var20, w1Var.Y, w1Var.v, o0Var21, o0Var22, o0Var23, this.v2, w1Var.f40463h, i3));
        this.I4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.U7, w1Var.Ka, w1Var.La, this.W, m3Var.o2, 0));
        this.J4 = new o0(w1Var, m3Var, this, 100, 28);
        this.K4 = in.swiggy.android.compose.screen.host.o6.i(w1Var.N, w1Var.K7, w1Var.L7);
        this.L4 = k0.n(w1Var.r, w1Var.f40463h);
        this.M4 = in.swiggy.android.compose.screen.host.o6.g(w1Var.N, w1Var.Y, w1Var.K7, w1Var.L7);
        this.N4 = new o0(w1Var, m3Var, this, 101, 28);
        j();
        k();
        w1 w1Var2 = this.b;
        m3 m3Var2 = this.f39444c;
        d3 d3Var = this.f39445d;
        this.y5 = dagger.internal.b.b(new o0(w1Var2, m3Var2, d3Var, 121, 28));
        int i17 = 28;
        this.z5 = new o0(w1Var2, m3Var2, d3Var, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU, i17);
        this.A5 = dagger.internal.c.a(new in.swiggy.android.dish.toppicks.b(w1Var2.Aa, 16));
        this.B5 = new o0(w1Var2, m3Var2, d3Var, 124, i17);
        this.C5 = m0.s(w1Var2, m3Var2, d3Var, 125);
        this.D5 = new o0(w1Var2, m3Var2, d3Var, 0, i17);
        this.E5 = m0.s(w1Var2, m3Var2, d3Var, 128);
        this.F5 = new o0(w1Var2, m3Var2, d3Var, 129, i17);
        this.G5 = m0.s(w1Var2, m3Var2, d3Var, 130);
        this.H5 = m0.s(w1Var2, m3Var2, d3Var, 131);
        this.I5 = m0.s(w1Var2, m3Var2, d3Var, 132);
        this.J5 = m0.s(w1Var2, m3Var2, d3Var, 127);
        this.K5 = new o0(w1Var2, m3Var2, d3Var, 126, i17);
        this.L5 = m0.s(w1Var2, m3Var2, d3Var, 133);
        this.M5 = m0.s(w1Var2, m3Var2, d3Var, 134);
        this.N5 = new o0(w1Var2, m3Var2, d3Var, 135, i17);
        this.O5 = new o0(w1Var2, m3Var2, d3Var, 136, i17);
    }

    public static void b(d3 d3Var, in.swiggy.android.feature.listing.factories.c cVar) {
        cVar.W = (in.swiggy.android.apputils.d0) d3Var.b.l3.get();
    }

    public static void c(d3 d3Var, in.swiggy.android.discovery.pageviewmodels.k kVar) {
        w1 w1Var = d3Var.b;
        kVar.r = w1Var.u();
        dagger.a aVarA = dagger.internal.b.a(d3Var.S2);
        in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        m3 m3Var = d3Var.f39444c;
        kVar.s = new in.swiggy.android.feature.home.bookinghud.h(aVarA, jVar, iVar, (in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (IFeatureFlags) w1Var.f40463h.get());
        kVar.t = (dagger.b) d3Var.o5.f27364a;
        kVar.u = (dagger.b) d3Var.p5.f27364a;
        kVar.v = dagger.internal.b.a(d3Var.q5);
        kVar.w = dagger.internal.b.a(d3Var.r5);
        kVar.x = (in.swiggy.android.dodineoutwidgets.viewmodels.h) m3Var.p2.get();
        kVar.y = dagger.internal.b.a(d3Var.s5);
        kVar.z = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        kVar.A = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        kVar.B = (in.swiggy.android.feature.header.e) w1Var.G9.get();
        kVar.C = k9.u(w1Var.f40457a);
        kVar.D = dagger.internal.b.a(w1Var.M2);
        kVar.E = dagger.internal.b.a(m3Var.o2);
        kVar.F = (in.swiggy.android.feature.landing.croutonbanner.b) w1Var.C9.get();
        kVar.G = (ICartServiceProvider) m3Var.w2.get();
        kVar.I = dagger.internal.b.a(w1Var.r);
        kVar.J = dagger.internal.b.a(w1Var.J6);
        kVar.K = (dagger.b) d3Var.t5.f27364a;
        kVar.L = (in.swiggy.android.dish.impl.a) d3Var.p1.get();
        kVar.M = (io.reactivex.internal.disposables.a) d3Var.B.get();
        kVar.N = (IFeatureFlags) w1Var.f40463h.get();
        kVar.O = (in.swiggy.android.discovery.backToTop.c) d3Var.v5.get();
        kVar.P = (in.swiggy.android.discovery.backToTop.a) d3Var.u5.get();
        kVar.Q = dagger.internal.b.a(w1Var.v);
        kVar.R = (io.reactivex.processors.b) d3Var.q.get();
        kVar.S = dagger.internal.b.a(w1Var.x1);
        kVar.T = dagger.internal.b.a(w1Var.u7);
        kVar.U = dagger.internal.b.a(w1Var.o);
        kVar.V = dagger.internal.b.a(w1Var.f40459d);
        dagger.internal.b.a(w1Var.y1);
        dagger.internal.b.a(w1Var.p1);
        dagger.internal.b.a(w1Var.m3);
        kVar.W = dagger.internal.b.a(d3Var.w5);
        kVar.X = (in.swiggy.android.feature.instamart.usecase.b) w1Var.sb.get();
        kVar.Y = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        kVar.Z = dagger.internal.b.a(w1Var.d9);
        kVar.c0 = dagger.internal.b.a(d3Var.y5);
        kVar.p0 = dagger.internal.b.a(d3Var.z5);
        kVar.A0 = (in.swiggy.android.discovery.timetracker.a) w1Var.oa.get();
        kVar.C0 = dagger.internal.b.a(w1Var.ta);
        kVar.c1 = (in.swiggy.android.overlay.handler.b) w1Var.J6.get();
        kVar.e1 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
        kVar.g1 = dagger.internal.b.a(d3Var.l5);
        kVar.p1 = dagger.internal.b.a(d3Var.A5);
        kVar.x1 = (in.swiggy.android.launchApi.consumers.b) w1Var.R9.get();
        kVar.i2 = dagger.internal.b.a(d3Var.B5);
        kVar.p2 = (in.swiggy.android.utils.w) w1Var.Y1.get();
        kVar.t2 = dagger.internal.b.a(d3Var.f39453l);
        kVar.u2 = new in.swiggy.android.apputils.usecase.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
        kVar.v2 = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
        kVar.w2 = (in.swiggy.android.apputils.d0) w1Var.l3.get();
        kVar.x2 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        kVar.y2 = (in.swiggy.android.mndutils.d) w1Var.fb.get();
        kVar.z2 = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        kVar.A2 = new in.swiggy.android.mxn.grid.viewmodels.utils.a((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
        kVar.B2 = new in.swiggy.android.widget.clustercard.kit.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
        kVar.C2 = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        kVar.D2 = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        kVar.E2 = (in.swiggy.android.commoninterfaces.d) w1Var.f40461f.get();
        kVar.F2 = (in.swiggy.android.nudgeFramework.d) w1Var.H3.get();
        kVar.G2 = (in.swiggy.android.swiggylocation.reverseGeocode.a) w1Var.p3.get();
        kVar.H2 = (dagger.b) m3Var.C2.f27364a;
        kVar.I2 = (in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get();
        kVar.J2 = dagger.internal.b.a(w1Var.i9);
        kVar.K2 = (in.swiggy.android.swiggylocation.base.a) w1Var.f40468m.get();
        kVar.N2 = dagger.internal.b.a(w1Var.ib);
        kVar.O2 = dagger.internal.b.a(w1Var.gb);
        kVar.P2 = dagger.internal.b.a(w1Var.kb);
        kVar.Q2 = dagger.internal.b.a(w1Var.hb);
        kVar.e3 = dagger.internal.b.a(d3Var.C5);
    }

    public static void d(d3 d3Var, in.swiggy.android.widget.item.meals.d dVar) {
        dVar.f74521e = d3Var.h();
        dVar.f74522f = (in.swiggy.android.dish.impl.a) d3Var.p1.get();
        w1 w1Var = d3Var.b;
        dVar.f74523g = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        dVar.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        dVar.f74525i = (IFeatureFlags) w1Var.f40463h.get();
        dVar.f74526j = (SharedPreferences) w1Var.f40459d.get();
        dVar.f74527k = (in.swiggy.android.apputils.c0) w1Var.s3.get();
        dVar.f74520d = (in.swiggy.android.dishkit.interfaces.a) d3Var.x1.get();
        dVar.f74528l = (in.swiggy.android.listingkit.handlers.c) d3Var.u.get();
    }

    public final Set A() {
        in.swiggy.android.dynamicwidget.common.theme.d dVarH = h();
        dagger.b bVar = (dagger.b) this.B2.f27364a;
        in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.q2.get();
        in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) this.f39444c.o2.get();
        in.swiggy.android.gridsectionfactory.view.a aVar2 = (in.swiggy.android.gridsectionfactory.view.a) this.s.get();
        w1 w1Var = this.b;
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(dVarH, bVar, aVar, kVar, aVar2, dagger.internal.b.a(w1Var.E3), dagger.internal.b.a(w1Var.La), (SharedPreferences) w1Var.I.get()));
    }

    public final Set B() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) this.I2.f27364a));
    }

    public final Set C() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) this.D2.f27364a));
    }

    public final Set D() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) this.A2.f27364a));
    }

    public final Set E() {
        w1 w1Var = this.b;
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (dagger.b) this.K2.f27364a, (dagger.b) this.L2.f27364a));
    }

    public final Set F() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) this.C2.f27364a));
    }

    public final Set G() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) this.M2.f27364a, (dagger.b) this.N2.f27364a));
    }

    public final Set H() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) this.H2.f27364a));
    }

    public final Set I() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) this.R2.f27364a));
    }

    public final in.swiggy.android.mxn.analytics.c e() {
        return new in.swiggy.android.mxn.analytics.c((String) this.o.get());
    }

    public final in.swiggy.android.dodineoutwidgets.factories.b f() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dodineoutwidgets.factories.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f39444c.o2.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), new in.swiggy.android.web.intentChooser.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())), (String) this.o.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get());
    }

    public final in.swiggy.android.dodineoutwidgets.factories.p g() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dodineoutwidgets.factories.p((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f39444c.o2.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), new in.swiggy.android.web.intentChooser.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())));
    }

    public final in.swiggy.android.dynamicwidget.common.theme.d h() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
    }

    public final in.swiggy.android.discovery.gifting.a i() {
        w1 w1Var = this.b;
        in.swiggy.android.tejas.feature.aggregratedEntity.b bVar = new in.swiggy.android.tejas.feature.aggregratedEntity.b(in.swiggy.android.launchApi.aggregated.b.e((Retrofit) w1Var.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
        m3 m3Var = this.f39444c;
        return new in.swiggy.android.discovery.gifting.a(bVar, (in.swiggy.android.tejas.commons.transformers.c) m3Var.g2.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) m3Var.h2.get(), (in.swiggy.android.tejas.commons.transformers.c) m3Var.k2.get());
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        DiscoveryFragment discoveryFragment = (DiscoveryFragment) obj;
        m3 m3Var = this.f39444c;
        discoveryFragment.O = (dagger.android.c) m3Var.C0.get();
        discoveryFragment.Q = this.D5;
        w1 w1Var = this.b;
        discoveryFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        discoveryFragment.Y = dagger.internal.b.a(w1Var.E2);
        discoveryFragment.C0 = dagger.internal.b.a(this.K5);
        discoveryFragment.c1 = (in.swiggy.android.commonapp.worker.a) w1Var.T1.get();
        discoveryFragment.e1 = dagger.internal.b.a(w1Var.f40459d);
        discoveryFragment.g1 = dagger.internal.b.a(w1Var.u5);
        Optional.of(new in.swiggy.android.commonapp.navigator.a(false));
        discoveryFragment.p1 = new in.swiggy.android.commonapp.navigator.e(5);
        discoveryFragment.x1 = dagger.internal.b.a(w1Var.b9);
        discoveryFragment.y1 = dagger.internal.b.a(this.g3);
        dagger.internal.b.a(this.V1);
        discoveryFragment.A1 = w1Var.y();
        discoveryFragment.C1 = dagger.internal.b.a(m3Var.n2);
        discoveryFragment.T1 = (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get();
        discoveryFragment.U1 = dagger.internal.b.a(m3Var.y2);
        discoveryFragment.V1 = (in.swiggy.android.discovery.usecases.q) this.f39446e.get();
        discoveryFragment.W1 = ImmutableMap.l("landing", (in.swiggy.android.discovery.fragmentcallback.f) this.L5.get(), "collection", (in.swiggy.android.discovery.fragmentcallback.f) this.M5.get());
        discoveryFragment.X1 = dagger.internal.b.a(this.N5);
        discoveryFragment.Y1 = dagger.internal.b.a(this.H5);
        discoveryFragment.Z1 = dagger.internal.b.a(w1Var.f40463h);
        discoveryFragment.a2 = dagger.internal.b.a(w1Var.sb);
        discoveryFragment.b2 = dagger.internal.b.a(w1Var.j3);
        discoveryFragment.c2 = dagger.internal.b.a(w1Var.Fa);
        discoveryFragment.d2 = dagger.internal.b.a(w1Var.r);
        discoveryFragment.e2 = dagger.internal.b.a(this.O5);
        discoveryFragment.f2 = dagger.internal.b.a(w1Var.f40465j);
        discoveryFragment.i2 = dagger.internal.b.a(w1Var.s2);
    }

    public final void j() {
        w1 w1Var = this.b;
        this.O4 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(w1Var.K7, w1Var.L7, w1Var.E3, w1Var.f40459d, w1Var.La, w1Var.I, this.q2, this.J4, w1Var.Y, w1Var.H7, w1Var.f40465j, this.w2, this.e2, this.K4, this.L4, this.M4, w1Var.t, this.N4, w1Var.f40463h, this.u, this.n, 3));
        m3 m3Var = this.f39444c;
        d3 d3Var = this.f39445d;
        this.P4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(new o0(w1Var, m3Var, d3Var, 102, 28), w1Var.f40463h, 27));
        dagger.internal.c cVarA = k0.a(w1Var.N);
        this.Q4 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(w1Var.N, m3Var.o2, w1Var.u5, w1Var.s, w1Var.K7, w1Var.L7, w1Var.f40459d, w1Var.l3, this.w, w1Var.Y, this.P4, cVarA, w1Var.f40463h, this.n, 4));
        this.R4 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.l3, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, m3Var.o2, w1Var.U7, 2));
        this.S4 = m0.s(w1Var, m3Var, d3Var, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE);
        dagger.internal.a.a(this.D4, dagger.internal.b.b(new o0(w1Var, m3Var, d3Var, 90, 28)));
        this.T4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.t, w1Var.N, 1));
        int i2 = 0;
        this.U4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.t, w1Var.N, i2));
        this.V4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(w1Var.t, w1Var.N, w1Var.r, i2));
        v1 v1Var = w1Var.r;
        dagger.internal.c cVarB = l0.B(w1Var.t, w1Var.f40463h, v1Var, w1Var.f40467l);
        this.W4 = cVarB;
        int i3 = 28;
        o0 o0Var = new o0(w1Var, m3Var, d3Var, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE, i3);
        this.X4 = o0Var;
        o0 o0Var2 = new o0(w1Var, m3Var, d3Var, PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE, i3);
        this.Y4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.t(this.W3, this.D4, this.i3, this.T4, this.U4, this.V4, cVarB, w1Var.r, w1Var.pb, o0Var, this.X2, w1Var.E3, w1Var.v, w1Var.G7, o0Var2, this.T2, w1Var.Y, this.d3, w1Var.o, w1Var.l3, this.g3, this.q2, w1Var.t, this.Y3, w1Var.N, this.G4, this.v2, this.n));
        this.Z4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.t, w1Var.r, this.g3, m3Var.n2, w1Var.o, this.u, 3));
        this.a5 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.r, w1Var.t, this.t, w1Var.Z, 22));
        this.b5 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, w1Var.t, w1Var.N, w1Var.K7, w1Var.L7, this.r, 13));
        this.c5 = dagger.internal.b.b(new o0(w1Var, m3Var, d3Var, 89, 28));
        this.d5 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.K7, w1Var.L7, m3Var.o2, w1Var.N, 4));
        this.e5 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(m3Var.o2, w1Var.N, w1Var.r, 29));
        this.f5 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.K7, w1Var.L7, m3Var.o2, w1Var.N, 3));
        this.g5 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(this.R4, w1Var.Q, w1Var.L7, w1Var.K7, m3Var.o2, w1Var.N, w1Var.t, w1Var.u5, w1Var.r, w1Var.s, w1Var.f40465j, 3));
        this.h5 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.K7, w1Var.L7, w1Var.t, w1Var.r, w1Var.f40459d, this.W3, this.t, 7));
    }

    public final void k() {
        dagger.internal.a aVar = this.W3;
        w1 w1Var = this.b;
        m3 m3Var = this.f39444c;
        d3 d3Var = this.f39445d;
        dagger.internal.a.a(aVar, new o0(w1Var, m3Var, d3Var, 73, 28));
        this.i5 = dagger.internal.c.a(new in.swiggy.android.dish.toppicks.b(w1Var.r, 17));
        int i2 = 28;
        this.j5 = new o0(w1Var, m3Var, d3Var, PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE, i2);
        this.k5 = new o0(w1Var, m3Var, d3Var, PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE, i2);
        this.l5 = new o0(w1Var, m3Var, d3Var, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, i2);
        this.m5 = new o0(w1Var, m3Var, d3Var, 109, i2);
        this.n5 = new o0(w1Var, m3Var, d3Var, 110, i2);
        o0 o0Var = new o0(w1Var, m3Var, d3Var, 111, i2);
        o0 o0Var2 = new o0(w1Var, m3Var, d3Var, 112, i2);
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.t(dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.P7, w1Var.L9, o0Var, w1Var.v, this.A, w1Var.p0, w1Var.r, o0Var2, w1Var.f40465j, w1Var.f40463h, 3)), 4));
        dagger.internal.e eVar = w1Var.s7;
        dagger.internal.e eVar2 = w1Var.C8;
        v1 v1Var = w1Var.W2;
        dagger.internal.e eVar3 = w1Var.f40465j;
        dagger.internal.e eVar4 = w1Var.Q;
        l3 l3Var = m3Var.j2;
        v1 v1Var2 = w1Var.pb;
        dagger.internal.e eVar5 = w1Var.s;
        dagger.internal.e eVar6 = w1Var.j9;
        dagger.internal.e eVar7 = w1Var.o;
        dagger.internal.a aVar2 = w1Var.f40464i;
        v1 v1Var3 = w1Var.r;
        dagger.internal.e eVar8 = w1Var.Y;
        dagger.internal.e eVar9 = w1Var.lb;
        dagger.internal.a aVar3 = this.W3;
        dagger.internal.c cVar = this.i5;
        o0 o0Var3 = this.j5;
        dagger.internal.e eVar10 = m3Var.n2;
        dagger.internal.e eVar11 = w1Var.f40459d;
        dagger.internal.e eVar12 = w1Var.Ga;
        o0 o0Var4 = this.k5;
        v1 v1Var4 = w1Var.f40467l;
        dagger.internal.e eVar13 = w1Var.G7;
        dagger.internal.a aVar4 = w1Var.N;
        o0 o0Var5 = this.l5;
        dagger.internal.e eVar14 = m3Var.Z1;
        dagger.internal.e eVar15 = w1Var.v;
        dagger.internal.e eVar16 = m3Var.C1;
        v1 v1Var5 = w1Var.La;
        v1 v1Var6 = w1Var.Ka;
        dagger.internal.a aVar5 = w1Var.Z;
        dagger.internal.e eVar17 = w1Var.P;
        o0 o0Var6 = this.m5;
        dagger.internal.e eVar18 = m3Var.V3;
        dagger.internal.e eVar19 = m3Var.c4;
        v1 v1Var7 = w1Var.za;
        o0 o0Var7 = this.n5;
        dagger.internal.e eVar20 = w1Var.rb;
        o0 o0Var8 = this.Y3;
        dagger.internal.e eVar21 = w1Var.Q2;
        v1 v1Var8 = w1Var.U2;
        dagger.internal.e eVar22 = m3Var.J3;
        dagger.internal.c cVar2 = this.W4;
        dagger.internal.e eVar23 = this.T2;
        o0 o0Var9 = this.U2;
        dagger.internal.e eVar24 = this.A1;
        this.o5 = dagger.internal.c.a(new in.swiggy.android.discovery.usecases.p0(eVar, eVar2, v1Var, eVar3, eVar23, eVar4, l3Var, o0Var9, v1Var2, eVar5, eVar6, eVar24, eVar7, aVar2, this.Z2, this.a3, this.b3, this.c3, this.d3, this.e3, this.f3, this.h3, this.i3, v1Var3, eVar8, eVar9, this.j3, aVar3, this.D4, cVar, o0Var3, eVar10, eVar11, eVar12, o0Var4, eVar24, v1Var4, eVar13, aVar4, o0Var5, this.Y2, eVar14, eVar15, eVar16, v1Var5, v1Var6, this.f39448g, aVar5, eVar17, o0Var6, eVar18, eVar19, v1Var7, o0Var7, eVar20, this.V2, o0Var8, eVar21, v1Var8, eVar22, cVar2, cVarA));
        this.p5 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(m3Var.z2, w1Var.K7, w1Var.L7, 1));
        int i3 = 28;
        this.q5 = dagger.internal.c.a(new in.swiggy.android.discovery.usecases.z(w1Var.f40461f, this.l4, w1Var.f40459d, w1Var.r, w1Var.v, w1Var.p3, m3Var.C1, w1Var.o, m3Var.o2, w1Var.K7, w1Var.L7, w1Var.d2, w1Var.x1, w1Var.A0, w1Var.f40463h, w1Var.Z, w1Var.t, new o0(w1Var, m3Var, d3Var, 113, i3), w1Var.N, new o0(w1Var, m3Var, d3Var, Ed448PrivateKeyParameters.SIGNATURE_SIZE, i3), w1Var.c8, new o0(w1Var, m3Var, d3Var, 115, i3), w1Var.N8, m3Var.U1, m3Var.d4, w1Var.sb, w1Var.s, w1Var.s3, new o0(w1Var, m3Var, d3Var, 116, i3)));
        this.r5 = dagger.internal.c.a(dagger.internal.d.a());
        this.s5 = new o0(w1Var, m3Var, d3Var, 117, 28);
        this.t5 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.f40466k, w1Var.Z, w1Var.n7, w1Var.f40463h, w1Var.t, w1Var.r, m3Var.o2, w1Var.N, 1));
        this.u5 = m0.s(w1Var, m3Var, d3Var, 119);
        this.v5 = m0.s(w1Var, m3Var, d3Var, 118);
        this.w5 = new o0(w1Var, m3Var, d3Var, 120, 28);
        this.x5 = m0.s(w1Var, m3Var, d3Var, ModuleDescriptor.MODULE_VERSION);
    }

    public final void l() {
        w1 w1Var = this.b;
        this.B3 = m0.g(w1Var.N, w1Var.r, w1Var.u5);
        this.C3 = l0.z(w1Var.N, w1Var.r);
        m3 m3Var = this.f39444c;
        d3 d3Var = this.f39445d;
        this.D3 = dagger.internal.b.b(new o0(w1Var, m3Var, d3Var, 81, 28));
        dagger.internal.c cVarV = k0.v(w1Var.N, w1Var.r);
        this.E3 = cVarV;
        dagger.internal.c cVar = this.B3;
        dagger.internal.c cVar2 = this.C3;
        v1 v1Var = w1Var.r;
        dagger.internal.e eVar = w1Var.f40459d;
        dagger.internal.a aVar = w1Var.N;
        v1 v1Var2 = w1Var.K7;
        v1 v1Var3 = w1Var.L7;
        dagger.internal.e eVar2 = w1Var.g3;
        dagger.internal.e eVar3 = w1Var.s3;
        dagger.internal.e eVar4 = w1Var.f40463h;
        this.F3 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(this.v3, this.w3, this.x3, this.y3, this.z3, this.A3, cVar, cVar2, v1Var, eVar, aVar, v1Var2, v1Var3, eVar2, eVar3, eVar4, this.u, this.D3, this.y2, cVarV, w1Var.G7, eVar4, w1Var.f40467l));
        dagger.internal.c cVar3 = this.B3;
        dagger.internal.c cVar4 = this.C3;
        v1 v1Var4 = w1Var.r;
        dagger.internal.e eVar5 = w1Var.f40459d;
        dagger.internal.a aVar2 = w1Var.N;
        v1 v1Var5 = w1Var.K7;
        v1 v1Var6 = w1Var.L7;
        dagger.internal.e eVar6 = w1Var.g3;
        dagger.internal.e eVar7 = w1Var.s3;
        dagger.internal.e eVar8 = w1Var.f40463h;
        this.G3 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(this.v3, this.w3, this.x3, this.y3, this.z3, this.A3, cVar3, cVar4, v1Var4, eVar5, aVar2, v1Var5, v1Var6, eVar6, eVar7, eVar8, this.D3, this.y2, this.E3, w1Var.G7, eVar8, w1Var.f40467l, aVar2, 0));
        dagger.internal.c cVar5 = this.B3;
        dagger.internal.c cVar6 = this.C3;
        v1 v1Var7 = w1Var.r;
        dagger.internal.e eVar9 = w1Var.f40459d;
        dagger.internal.a aVar3 = w1Var.N;
        v1 v1Var8 = w1Var.K7;
        v1 v1Var9 = w1Var.L7;
        dagger.internal.e eVar10 = w1Var.g3;
        dagger.internal.e eVar11 = w1Var.s3;
        dagger.internal.e eVar12 = w1Var.f40463h;
        this.H3 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(this.v3, this.w3, this.x3, this.y3, this.z3, this.A3, cVar5, cVar6, v1Var7, eVar9, aVar3, v1Var8, v1Var9, eVar10, eVar11, eVar12, this.D3, this.y2, this.E3, w1Var.G7, eVar12, w1Var.f40467l, aVar3, 1));
        v1 v1Var10 = w1Var.r;
        dagger.internal.e eVar13 = w1Var.t;
        v1 v1Var11 = w1Var.l3;
        dagger.internal.e eVar14 = this.w;
        this.I3 = l0.n(eVar13, eVar14, v1Var10, v1Var11);
        this.J3 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(this.v3, this.w3, this.x3, this.y3, this.z3, this.A3, this.B3, this.C3, w1Var.r, w1Var.f40459d, w1Var.N, w1Var.K7, w1Var.L7, w1Var.g3, w1Var.s3, w1Var.f40463h, this.u, this.D3, 1));
        this.K3 = l0.l(w1Var.t, eVar14, w1Var.r);
        this.L3 = m0.c(w1Var.N, m3Var.o2, this.r);
        this.M3 = k0.u(w1Var.N, m3Var.o2);
        v1 v1Var12 = w1Var.u5;
        this.N3 = l0.e(w1Var.N, m3Var.o2, v1Var12, w1Var.r);
        v1 v1Var13 = w1Var.u5;
        this.O3 = l0.e(w1Var.N, m3Var.o2, v1Var13, w1Var.r);
        this.P3 = in.swiggy.android.compose.screen.host.o6.h(w1Var.N, w1Var.r, m3Var.o2);
        this.Q3 = l0.f(w1Var.N, w1Var.r);
        this.R3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.r, this.r, m3Var.o2, this.B, 4));
        this.S3 = k0.d(w1Var.N, w1Var.t, w1Var.u5, w1Var.r);
        this.T3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.f40460e, w1Var.r, w1Var.U7, m3Var.o2, 12));
        int i2 = 5;
        this.U3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.G, this.w, i2));
        this.V3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.G, this.w, i2));
        dagger.internal.a aVar4 = new dagger.internal.a();
        this.W3 = aVar4;
        int i3 = 28;
        this.X3 = new o0(w1Var, m3Var, d3Var, 83, i3);
        o0 o0Var = new o0(w1Var, m3Var, d3Var, 82, i3);
        this.Y3 = o0Var;
        this.Z3 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.G, this.w, w1Var.K7, aVar4, w1Var.H7, o0Var));
    }

    public final void m() {
        w1 w1Var = this.b;
        v1 v1Var = w1Var.r;
        dagger.internal.e eVar = w1Var.t;
        v1 v1Var2 = w1Var.u5;
        dagger.internal.a aVar = w1Var.N;
        m3 m3Var = this.f39444c;
        this.a4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(v1Var, eVar, v1Var2, aVar, m3Var.o2, w1Var.f40463h, 18));
        v1 v1Var3 = w1Var.r;
        this.b4 = m0.e(w1Var.N, w1Var.t, m3Var.o2, v1Var3, w1Var.u5);
        v1 v1Var4 = w1Var.r;
        this.c4 = l0.d(w1Var.N, w1Var.t, m3Var.o2, v1Var4, w1Var.u5);
        d3 d3Var = this.f39445d;
        this.d4 = k0.k(dagger.internal.f.a(new o0(w1Var, m3Var, d3Var, 84, 28)), w1Var.o, w1Var.r, w1Var.N, m3Var.o2);
        o0 o0Var = new o0(w1Var, m3Var, d3Var, 85, 28);
        this.e4 = o0Var;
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
        int i2 = 1;
        this.f4 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar2, v1Var5, eVar3, v1Var6, eVar4, eVar5, eVar6, v1Var7, v1Var7, aVar2, eVar7, eVar7, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, m3Var.o2, o0Var, w1Var.Y, i2));
        this.g4 = l0.m(m3Var.o2, w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d);
        this.h4 = k0.t(w1Var.N);
        this.i4 = k0.z(w1Var.r, w1Var.t);
        this.j4 = m0.s(w1Var, m3Var, d3Var, 87);
        this.k4 = new o0(w1Var, m3Var, d3Var, 86, 28);
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.f40467l, w1Var.N, w1Var.f40466k, w1Var.r, w1Var.f40463h, w1Var.Y, w1Var.f40459d, w1Var.K7, w1Var.L7, w1Var.o, w1Var.f40465j, w1Var.s3, 1));
        this.l4 = cVarA;
        this.m4 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(this.o, (dagger.internal.e) w1Var.r, w1Var.t, (dagger.internal.e) w1Var.N, m3Var.o2, (dagger.internal.e) this.i4, (dagger.internal.e) this.k4, cVarA, w1Var.f40466k, (dagger.internal.e) w1Var.Z, w1Var.f40463h, this.w));
        this.n4 = l0.c(w1Var.N, w1Var.Y, w1Var.H7);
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
        this.o4 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar8, v1Var8, eVar9, v1Var9, eVar10, eVar11, eVar12, v1Var10, v1Var10, aVar3, eVar13, eVar13, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, m3Var.o2, this.e4, w1Var.Y, i2));
        dagger.internal.c cVarT = l0.t(w1Var.L7, w1Var.K7, m3Var.w2);
        dagger.internal.a aVar4 = w1Var.N;
        this.p4 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(aVar4, m3Var.o2, this.O, this.g2, cVarT, this.W3, w1Var.s9, w1Var.f40466k, w1Var.f40465j, w1Var.l3, this.B, w1Var.u5, aVar4, w1Var.t9, w1Var.f40459d));
        this.q4 = l0.b(w1Var.N, m3Var.o2);
        this.r4 = m0.b(w1Var.N, m3Var.o2);
        this.s4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, this.r3, m3Var.o2, w1Var.f40459d, w1Var.t, w1Var.r, 6));
        this.t4 = dagger.internal.b.b(new o0(w1Var, m3Var, d3Var, 74, 28));
        this.u4 = dagger.internal.b.b(this.S2);
    }

    public final void n(in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar) {
        w1 w1Var = this.b;
        bVar.f69362c = dagger.internal.b.a(w1Var.L7);
        bVar.f69363d = dagger.internal.b.a(w1Var.K7);
        bVar.f69364e = dagger.internal.b.a(w1Var.E3);
        bVar.f69365f = dagger.internal.b.a(this.f39444c.o2);
        bVar.f69366g = dagger.internal.b.a(w1Var.I);
        bVar.f69368i = dagger.internal.b.a(w1Var.N);
        bVar.f69369j = dagger.internal.b.a(w1Var.Y);
    }

    public final in.swiggy.android.listingkit.utils.f o() {
        return new in.swiggy.android.listingkit.utils.f(p());
    }

    public final in.swiggy.android.listingkit.utils.h p() {
        return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final in.swiggy.android.instamart.alerts.b q() {
        return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final Map r() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(18);
        in.swiggy.android.dovoucher.factory.a aVar = new in.swiggy.android.dovoucher.factory.a(0);
        aVar.b = (dagger.b) this.d2.f27364a;
        in.swiggy.android.widget.griddishfirst.b bVarN = in.swiggy.android.compose.screen.host.o6.n(n0VarA, GridSkuCollectionsSection.class, aVar);
        bVarN.f73057c = (dagger.b) this.f2.f27364a;
        w1 w1Var = this.b;
        bVarN.f73058d = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        bVarN.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        n0VarA.b(GridDishFirstSection.class, bVarN);
        in.swiggy.android.widget.grid.meals.b bVar = new in.swiggy.android.widget.grid.meals.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
        bVar.f72382c = (dagger.b) this.h2.f27364a;
        in.swiggy.android.dovoucher.factory.a aVarV = l0.v(n0VarA, GridMealsSection.class, bVar);
        aVarV.b = (dagger.b) this.j2.f27364a;
        in.swiggy.android.widget.grid.rxcards.similar.a aVarW = l0.w(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.restaurants.a.class, aVarV);
        aVarW.b = (dagger.b) this.k2.f27364a;
        aVarW.f73018c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarW.f73019d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarW.f73020e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        in.swiggy.android.widget.grid.rxcards.favourite.a aVarA = m0.A(n0VarA, GridSimilarRestaurantSection.class, aVarW);
        aVarA.f72949a = (dagger.b) this.m2.f27364a;
        aVarA.b = (dagger.b) this.n2.f27364a;
        aVarA.f72950c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarA.f72951d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarA.f72952e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVarA.f72953f = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        aVarA.f72954g = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVarA.f72955h = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVarA.f72956i = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        aVarA.f72957j = (SharedPreferences) w1Var.f40459d.get();
        in.swiggy.android.dovoucher.factory.a aVarJ = com.swiggy.assure.v1.x0.j(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class, aVarA);
        aVarJ.b = (dagger.b) this.o2.f27364a;
        n0VarA.b(GridGenericDinersoneRestaurantSection.class, aVarJ);
        in.swiggy.android.mvvm.h hVarC = da.c(w1Var);
        o0 o0Var = this.q2;
        n0VarA.b(in.swiggy.android.tejas.commons.instamart.grid.models.a.class, new in.swiggy.android.widget.grid.meals.b(hVarC, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get()));
        n0VarA.b(GridCategoryCollectionSection.class, new in.swiggy.android.widget.instamart.grid.factory.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get()));
        n0VarA.b(CompositeCardSection.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), da.c(w1Var)));
        n0VarA.b(in.swiggy.android.tejas.im.multicategory.models.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), 0));
        m3 m3Var = this.f39444c;
        n0VarA.b(in.swiggy.android.tejas.im.topPicks.c.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), p()));
        n0VarA.b(in.swiggy.android.tejas.im.valuePerception.a.class, new in.swiggy.android.widget.instamart.grid.factory.d((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), w1Var.n0(), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), p()));
        n0VarA.b(in.swiggy.android.tejas.im.prebook.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), 1));
        n0VarA.b(in.swiggy.android.tejas.im.reels.models.b.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.component.reels.c) w1Var.bb.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), (in.swiggy.android.instamart.repository.d) w1Var.cb.get()));
        n0VarA.b(in.swiggy.android.tejas.im.dynamicItemCard.a.class, new in.swiggy.android.widget.grid.rxcards.similar.a(h(), da.c(w1Var), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), (dagger.b) this.O.f27364a));
        n0VarA.b(in.swiggy.android.feature.home.bookinghud.b.class, new in.swiggy.android.feature.home.bookinghud.e());
        n0VarA.b(DineoutRestaurantSection.class, new in.swiggy.android.dodineoutwidgets.factories.l((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), new in.swiggy.android.web.intentChooser.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())), (in.swiggy.android.apputils.d0) w1Var.l3.get()));
        return n0VarA.a();
    }

    public final Map s() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(16);
        n0VarA.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
        n0VarA.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
        n0VarA.b(in.swiggy.android.dodineoutwidgets.di.a.class, in.swiggy.android.dagger.gifting.a.e());
        return n0VarA.a();
    }

    public final Map t() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(17);
        w1 w1Var = this.b;
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        m3 m3Var = this.f39444c;
        in.swiggy.android.widget.multisizemxn.a aVar2 = new in.swiggy.android.widget.multisizemxn.a(kVar, aVar, cVar, (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), p());
        aVar2.s = (io.reactivex.d) this.r.get();
        dagger.internal.e eVar = this.B;
        aVar2.t = (io.reactivex.internal.disposables.a) eVar.get();
        aVar2.u = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
        dagger.internal.e eVar2 = this.y2;
        aVar2.v = (MutableLiveData) eVar2.get();
        aVar2.w = (MutableLiveData) this.B4.get();
        aVar2.x = (in.swiggy.android.mndutils.h) w1Var.q9.get();
        aVar2.y = new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (SharedPreferences) w1Var.f40459d.get());
        dagger.internal.e eVar3 = this.f39449h;
        aVar2.z = (BusinessLine) eVar3.get();
        aVar2.A = (in.swiggy.android.apputils.d0) w1Var.l3.get();
        aVar2.B = (dagger.b) this.O.f27364a;
        dagger.internal.e eVar4 = this.u;
        aVar2.q = (in.swiggy.android.listingkit.handlers.c) eVar4.get();
        aVar2.r = (in.swiggy.android.listingkit.interfaces.v) this.C4.get();
        n0VarA.b(in.swiggy.android.tejas.feature.home.model.staggeredgrid.d.class, aVar2);
        in.swiggy.android.widget.clustercard.j jVar = new in.swiggy.android.widget.clustercard.j((dagger.b) this.H4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get());
        jVar.f69456e = dagger.internal.b.a(w1Var.L7);
        jVar.f69457f = dagger.internal.b.a(w1Var.K7);
        n0VarA.b(ClusterCardContainerEntity.class, jVar);
        in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) this.F4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
        n(bVar);
        n0VarA.b(ItemsCollectionCardEntity.class, bVar);
        in.swiggy.android.feature.progressivebanner.b bVar2 = new in.swiggy.android.feature.progressivebanner.b((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get());
        bVar2.f49873f = (in.swiggy.android.listingkit.handlers.c) eVar4.get();
        n0VarA.b(in.swiggy.android.tejas.feature.home.model.progressivebanner.c.class, bVar2);
        in.swiggy.android.clusterwidget.factory.a aVarX = m0.x(n0VarA, in.swiggy.android.tejas.feature.home.model.progressivebanner.e.class, new in.swiggy.android.feature.progressivebanner.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (io.reactivex.internal.disposables.a) eVar.get(), (io.reactivex.processors.a) w1Var.Y8.get(), (MutableLiveData) eVar2.get()));
        aVarX.f31177a = (dagger.b) this.I4.f27364a;
        aVarX.b = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVarX.f31178c = (IFeatureFlags) w1Var.f40463h.get();
        aVarX.f31179d = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVarX.f31180e = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarX.f31181f = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarX.f31182g = dagger.internal.b.a(this.f39453l);
        aVarX.f31183h = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVarX.f31184i = (BusinessLine) eVar3.get();
        aVarX.f31185j = dagger.internal.b.a(w1Var.f40459d);
        aVarX.f31187l = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        aVarX.f31186k = (in.swiggy.android.listingkit.handlers.c) eVar4.get();
        n0VarA.b(in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b.class, aVarX);
        in.swiggy.android.widget.primaryfilters.a aVar3 = new in.swiggy.android.widget.primaryfilters.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (SharedPreferences) w1Var.f40459d.get());
        aVar3.f76407h = (in.swiggy.android.listingkit.handlers.c) eVar4.get();
        n0VarA.b(in.swiggy.android.tejas.feature.home.model.primaryfilter.d.class, aVar3);
        in.swiggy.android.feature.progressivebanner.b bVar3 = new in.swiggy.android.feature.progressivebanner.b((dagger.b) this.O4.f27364a);
        bVar3.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        bVar3.f49870c = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        bVar3.f49872e = (in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get();
        bVar3.f49873f = (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get();
        n0VarA.b(StackedDiscoveryWidgetEntity.class, bVar3);
        in.swiggy.android.widget.inlineFilters.utils.b bVar4 = new in.swiggy.android.widget.inlineFilters.utils.b((dagger.b) this.Q4.f27364a);
        bVar4.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        bVar4.f73570c = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.dodineoutwidgets.factories.a aVarV = n0.v(n0VarA, in.swiggy.android.tejas.instamart.inlineFilters.data.b.class, bVar4);
        aVarV.b = (dagger.b) this.R4.f27364a;
        in.swiggy.android.dodineoutwidgets.factories.a aVarY = m0.y(n0VarA, NudgeListingCardEntity.class, aVarV);
        aVarY.b = (dagger.b) this.t3.f27364a;
        n0VarA.b(BalanceSummaryWidgetEntity.class, aVarY);
        in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a aVar4 = new in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a();
        aVar4.f79388a = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVar4.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVar4.f79389c = (IFeatureFlags) w1Var.f40463h.get();
        aVar4.f79390d = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
        aVar4.f79391e = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        aVar4.f79392f = (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get();
        aVar4.f79394h = (io.reactivex.internal.disposables.a) eVar.get();
        aVar4.f79395i = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVar4.f79396j = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVar4.f79397k = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVar4.f79398l = (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get();
        aVar4.f79399m = (io.reactivex.processors.b) this.q.get();
        aVar4.n = dagger.internal.b.a(w1Var.y9);
        aVar4.o = (in.swiggy.android.mndutils.interfaces.p) m3Var.n2.get();
        aVar4.p = (SharedPreferences) w1Var.f40459d.get();
        aVar4.f79393g = (in.swiggy.android.listingkit.handlers.a) this.w.get();
        n0VarA.b(DinersoneRestaurantEntity.class, aVar4);
        n0VarA.b(LabelEntity.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), in.swiggy.android.tejas.feature.trackv3.b.x((String) this.o.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
        n0VarA.b(in.swiggy.android.tejas.feature.listing.collection.model.d.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), dagger.internal.b.a(this.W3), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
        n0VarA.b(in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) m3Var.o2.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.handlers.b) this.S4.get()));
        in.swiggy.android.mvvm.services.k kVar2 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        in.swiggy.android.menucommons.datamodel.h1 h1Var = (in.swiggy.android.menucommons.datamodel.h1) m3Var.W3.get();
        dagger.internal.e eVar5 = this.V1;
        n0VarA.b(in.swiggy.android.tejas.feature.menu.restlicense.model.b.class, new in.swiggy.android.widget.list.expandable.cta.factory.a(kVar2, cVar2, h1Var, (in.swiggy.android.menu.impl.a) eVar5.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), dagger.internal.b.a(this.Y3)));
        n0VarA.b(in.swiggy.android.tejas.feature.menu.restaddress.model.b.class, new in.swiggy.android.widgetlist.menufooter.factory.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.menu.impl.a) eVar5.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get()));
        return n0VarA.a();
    }

    public final ImmutableMap u() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(8);
        RxWidgetType rxWidgetType = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
        in.swiggy.android.widget.grid.rxcards.items.factories.c cVar = new in.swiggy.android.widget.grid.rxcards.items.factories.c(0);
        d3 d3Var = this.f39445d;
        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d3Var.i2.get();
        aVar.getClass();
        cVar.b = aVar;
        n0VarA.b(rxWidgetType, cVar);
        RxWidgetType rxWidgetType2 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
        in.swiggy.android.widget.grid.rxcards.items.factories.c cVar2 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d3Var.i2.get();
        aVar2.getClass();
        cVar2.b = aVar2;
        n0VarA.b(rxWidgetType2, cVar2);
        k0.s(n0VarA, RxWidgetType.FAVOURITE_DLS_CHICLET);
        RxWidgetType rxWidgetType3 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
        in.swiggy.android.widget.grid.rxcards.items.factories.c cVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(3);
        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar3 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d3Var.i2.get();
        aVar3.getClass();
        cVar3.b = aVar3;
        n0VarA.b(rxWidgetType3, cVar3);
        RxWidgetType rxWidgetType4 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
        int i2 = 2;
        in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i2);
        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar4 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d3Var.i2.get();
        aVar4.getClass();
        cVar4.b = aVar4;
        n0VarA.b(rxWidgetType4, cVar4);
        in.swiggy.android.compose.screen.host.o6.v(n0VarA, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
        RxWidgetType rxWidgetType5 = RxWidgetType.FAVOURITE_ITEM;
        in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(1);
        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar5 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d3Var.i2.get();
        aVar5.getClass();
        cVar5.b = aVar5;
        n0VarA.b(rxWidgetType5, cVar5);
        return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) d3Var.i2.get(), n0VarA, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i2));
    }

    public final ImmutableMap v() {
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

    public final in.swiggy.android.widget.grid.rxcards.items.factories.b w() {
        in.swiggy.android.widget.grid.rxcards.items.factories.b bVar = new in.swiggy.android.widget.grid.rxcards.items.factories.b(1);
        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar = (in.swiggy.android.widget.grid.rxcards.dependencies.a) this.i2.get();
        aVar.getClass();
        bVar.b = aVar;
        return bVar;
    }

    public final Set x() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) this.E2.f27364a));
    }

    public final Set y() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) this.z2.f27364a));
    }

    public final Set z() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) this.J2.f27364a));
    }
}
