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
public final class r0 implements dagger.android.b {
    public final dagger.internal.e A;
    public final dagger.internal.c A0;
    public final dagger.internal.e A1;
    public final dagger.internal.c A2;
    public dagger.internal.c A3;
    public final dagger.internal.e A4;
    public o0 A5;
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
    public final dagger.internal.c C4;
    public dagger.internal.c C5;
    public final dagger.internal.e D;
    public final o0 D2;
    public dagger.internal.c D3;
    public final dagger.internal.c D4;
    public dagger.internal.c D5;
    public final dagger.internal.c E;
    public final o0 E2;
    public dagger.internal.c E3;
    public final dagger.internal.c E4;
    public o0 E5;
    public final dagger.internal.c F;
    public final dagger.internal.c F2;
    public dagger.internal.c F3;
    public final dagger.internal.c F4;
    public o0 F5;
    public final o0 G;
    public final dagger.internal.c G2;
    public dagger.internal.c G3;
    public final dagger.internal.c G4;
    public dagger.internal.c G5;
    public final dagger.internal.c H;
    public final dagger.internal.c H2;
    public dagger.internal.c H3;
    public final dagger.internal.e H4;
    public dagger.internal.e H5;
    public final dagger.internal.c I;
    public final dagger.internal.c I2;
    public dagger.internal.c I3;
    public final dagger.internal.e I4;
    public dagger.internal.e I5;
    public final o0 J;
    public final dagger.internal.c J2;
    public dagger.internal.c J3;
    public final dagger.internal.e J4;
    public o0 J5;
    public final o0 K;
    public final dagger.internal.c K2;
    public dagger.internal.e K3;
    public final dagger.internal.a K4;
    public dagger.internal.e K5;
    public final o0 L;
    public final dagger.internal.c L2;
    public dagger.internal.c L3;
    public final o0 L4;
    public dagger.internal.e L5;
    public final o0 M;
    public final o0 M2;
    public dagger.internal.c M3;
    public final dagger.internal.c M4;
    public o0 M5;
    public final o0 N;
    public final dagger.internal.c N2;
    public dagger.internal.c N3;
    public final o0 N4;
    public dagger.internal.c N5;
    public final dagger.internal.c O;
    public final dagger.internal.c O2;
    public dagger.internal.c O3;
    public final o0 O4;
    public o0 O5;
    public final dagger.internal.c P;
    public final dagger.internal.c P2;
    public dagger.internal.c P3;
    public final o0 P4;
    public dagger.internal.e P5;
    public final dagger.internal.c Q;
    public final o0 Q2;
    public dagger.internal.c Q3;
    public final o0 Q4;
    public o0 Q5;
    public final dagger.internal.c R;
    public final dagger.internal.e R2;
    public dagger.internal.c R3;
    public o0 R4;
    public dagger.internal.e R5;
    public final dagger.internal.c S;
    public final dagger.internal.e S2;
    public dagger.internal.c S3;
    public dagger.internal.c S4;
    public o0 S5;
    public final dagger.internal.c T;
    public final dagger.internal.c T1;
    public final dagger.internal.e T2;
    public dagger.internal.c T3;
    public dagger.internal.c T4;
    public dagger.internal.e T5;
    public final dagger.internal.c U;
    public final dagger.internal.e U1;
    public final dagger.internal.e U2;
    public dagger.internal.c U3;
    public o0 U4;
    public dagger.internal.e U5;
    public final dagger.internal.c V;
    public final dagger.internal.e V1;
    public final o0 V2;
    public dagger.internal.c V3;
    public dagger.internal.c V4;
    public dagger.internal.e V5;
    public final o0 W;
    public final dagger.internal.c W1;
    public final dagger.internal.e W2;
    public dagger.internal.c W3;
    public dagger.internal.c W4;
    public dagger.internal.e W5;
    public final dagger.internal.c X;
    public final dagger.internal.c X1;
    public final o0 X2;
    public dagger.internal.c X3;
    public dagger.internal.c X4;
    public o0 X5;
    public final dagger.internal.c Y;
    public final o0 Y1;
    public final o0 Y2;
    public dagger.internal.c Y3;
    public dagger.internal.c Y4;
    public dagger.internal.e Y5;
    public final dagger.internal.c Z;
    public final dagger.internal.c Z1;
    public final dagger.internal.e Z2;
    public dagger.internal.c Z3;
    public dagger.internal.c Z4;
    public final dagger.internal.e Z5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DiscoveryFragment f40211a;
    public final dagger.internal.c a2;
    public final o0 a3;
    public dagger.internal.c a4;
    public dagger.internal.c a5;
    public final o0 a6;
    public final w1 b;
    public final dagger.internal.c b2;
    public final dagger.internal.e b3;
    public dagger.internal.c b4;
    public dagger.internal.e b5;
    public final o0 b6;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g1 f40212c;
    public final dagger.internal.c c0;
    public final dagger.internal.c c1;
    public final dagger.internal.c c2;
    public final dagger.internal.e c3;
    public dagger.internal.c c4;
    public dagger.internal.c c5;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r0 f40213d = this;
    public final dagger.internal.c d2;
    public final o0 d3;
    public dagger.internal.a d4;
    public dagger.internal.c d5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f40214e;
    public final dagger.internal.c e1;
    public final o0 e2;
    public final o0 e3;
    public o0 e4;
    public dagger.internal.c e5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o0 f40215f;
    public final dagger.internal.c f2;
    public final o0 f3;
    public o0 f4;
    public dagger.internal.c f5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f40216g;
    public final o0 g1;
    public final o0 g2;
    public final o0 g3;
    public dagger.internal.c g4;
    public o0 g5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f40217h;
    public final dagger.internal.c h2;
    public final dagger.internal.c h3;
    public dagger.internal.c h4;
    public dagger.internal.c h5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f40218i;
    public final dagger.internal.c i2;
    public final dagger.internal.c i3;
    public dagger.internal.c i4;
    public dagger.internal.c i5;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f40219j;
    public final o0 j2;
    public final dagger.internal.c j3;
    public dagger.internal.c j4;
    public dagger.internal.c j5;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f40220k;
    public final dagger.internal.c k2;
    public final dagger.internal.c k3;
    public dagger.internal.c k4;
    public dagger.internal.c k5;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f40221l;
    public final dagger.internal.c l2;
    public final dagger.internal.c l3;
    public o0 l4;
    public dagger.internal.e l5;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f40222m;
    public final dagger.internal.c m2;
    public final dagger.internal.c m3;
    public dagger.internal.c m4;
    public dagger.internal.c m5;
    public final dagger.internal.e n;
    public final o0 n2;
    public final dagger.internal.e n3;
    public dagger.internal.c n4;
    public dagger.internal.c n5;
    public final dagger.internal.e o;
    public final o0 o2;
    public final dagger.internal.c o3;
    public dagger.internal.c o4;
    public dagger.internal.c o5;
    public final dagger.internal.e p;
    public final dagger.internal.c p0;
    public final dagger.internal.e p1;
    public final dagger.internal.c p2;
    public final dagger.internal.c p3;
    public dagger.internal.c p4;
    public dagger.internal.c p5;
    public final dagger.internal.e q;
    public final dagger.internal.c q2;
    public final o0 q3;
    public dagger.internal.e q4;
    public dagger.internal.c q5;
    public final dagger.internal.e r;
    public final dagger.internal.c r2;
    public final dagger.internal.e r3;
    public o0 r4;
    public dagger.internal.c r5;
    public final o0 s;
    public final dagger.internal.c s2;
    public final dagger.internal.e s3;
    public dagger.internal.c s4;
    public o0 s5;
    public final o0 t;
    public final o0 t2;
    public final dagger.internal.e t3;
    public dagger.internal.c t4;
    public o0 t5;
    public final dagger.internal.e u;
    public final o0 u2;
    public final dagger.internal.e u3;
    public dagger.internal.c u4;
    public o0 u5;
    public final dagger.internal.c v;
    public final dagger.internal.c v2;
    public final dagger.internal.c v3;
    public dagger.internal.c v4;
    public o0 v5;
    public final dagger.internal.e w;
    public final dagger.internal.e w2;
    public final dagger.internal.c w3;
    public final dagger.internal.c w4;
    public o0 w5;
    public final dagger.internal.c x;
    public final dagger.internal.e x1;
    public final dagger.internal.c x2;
    public final dagger.internal.c x3;
    public final dagger.internal.c x4;
    public dagger.internal.c x5;
    public final dagger.internal.c y;
    public final dagger.internal.c y1;
    public final dagger.internal.c y2;
    public final dagger.internal.e y3;
    public final dagger.internal.c y4;
    public dagger.internal.c y5;
    public final dagger.internal.c z;
    public final dagger.internal.c z2;
    public final dagger.internal.c z3;
    public final dagger.internal.c z4;
    public o0 z5;

    public r0(w1 w1Var, g1 g1Var, DiscoveryFragment discoveryFragment) {
        this.b = w1Var;
        this.f40212c = g1Var;
        this.f40211a = discoveryFragment;
        this.f40214e = n0.f(w1Var, g1Var, this, 1);
        int i2 = 2;
        this.f40215f = new o0(w1Var, g1Var, this, 2, i2);
        this.f40216g = n0.f(w1Var, g1Var, this, 3);
        this.f40217h = n0.f(w1Var, g1Var, this, 6);
        this.f40218i = n0.f(w1Var, g1Var, this, 7);
        this.f40219j = n0.f(w1Var, g1Var, this, 8);
        this.f40220k = n0.f(w1Var, g1Var, this, 9);
        this.f40221l = n0.f(w1Var, g1Var, this, 5);
        this.f40222m = n0.f(w1Var, g1Var, this, 4);
        this.n = n0.f(w1Var, g1Var, this, 10);
        this.o = n0.f(w1Var, g1Var, this, 13);
        this.p = n0.f(w1Var, g1Var, this, 12);
        this.q = n0.f(w1Var, g1Var, this, 15);
        this.r = n0.f(w1Var, g1Var, this, 14);
        this.s = new o0(w1Var, g1Var, this, 17, i2);
        this.t = new o0(w1Var, g1Var, this, 16, i2);
        dagger.internal.e eVarF = n0.f(w1Var, g1Var, this, 18);
        this.u = eVarF;
        this.v = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.r, this.t, g1Var.g1, eVarF, w1Var.L9, 12));
        dagger.internal.e eVarF2 = n0.f(w1Var, g1Var, this, 19);
        this.w = eVarF2;
        this.x = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.r, this.t, g1Var.g1, this.u, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, eVarF2, this.n, 2));
        this.y = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.r, this.t, g1Var.g1, this.u, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.w, this.n, 2));
        this.z = dagger.internal.c.a(dagger.internal.d.a());
        this.A = n0.f(w1Var, g1Var, this, 21);
        this.B = n0.f(w1Var, g1Var, this, 20);
        this.C = n0.f(w1Var, g1Var, this, 22);
        this.D = n0.f(w1Var, g1Var, this, 23);
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.K7, w1Var.L7, w1Var.N, w1Var.r, w1Var.U7, 11));
        this.E = cVarA;
        this.F = k0.h(in.swiggy.android.compose.screen.host.o6.k(cVarA, w1Var.N, w1Var.f40459d, g1Var.X), w1Var.r);
        int i3 = 2;
        o0 o0Var = new o0(w1Var, g1Var, this, 24, i3);
        this.G = o0Var;
        dagger.internal.c cVarA2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, o0Var, this.w, g1Var.X, w1Var.Q, 2));
        this.H = cVarA2;
        this.I = k0.f(cVarA2);
        this.J = new o0(w1Var, g1Var, this, 25, i3);
        o0 o0Var2 = new o0(w1Var, g1Var, this, 26, i3);
        o0 o0Var3 = new o0(w1Var, g1Var, this, 27, i3);
        this.K = o0Var3;
        o0 o0Var4 = new o0(w1Var, g1Var, this, 28, i3);
        this.L = o0Var4;
        o0 o0Var5 = new o0(w1Var, g1Var, this, 29, i3);
        o0 o0Var6 = new o0(w1Var, g1Var, this, 30, i3);
        this.M = o0Var6;
        o0 o0Var7 = new o0(w1Var, g1Var, this, 31, i3);
        this.N = o0Var7;
        int i4 = 1;
        dagger.internal.c cVarA3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(o0Var2, o0Var3, w1Var.L7, g1Var.X, o0Var4, w1Var.U7, w1Var.f40465j, o0Var5, o0Var6, o0Var7, this.q, w1Var.W7, w1Var.o9, w1Var.p9, w1Var.f40463h, i4));
        this.O = cVarA3;
        this.P = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.J, cVarA3, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, g1Var.X, w1Var.l3, this.w, 3));
        int i5 = 3;
        this.Q = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.J, this.O, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, g1Var.X, w1Var.l3, this.w, i5));
        dagger.internal.c cVarA4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.J, this.O, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, g1Var.X, w1Var.l3, this.w, i5));
        this.R = cVarA4;
        this.S = in.swiggy.android.compose.screen.host.o6.j(l0.r(w1Var.l3, w1Var.N, this.P, this.Q, cVarA4));
        this.T = l0.j(w1Var.t);
        this.U = l0.p(w1Var.G5);
        this.V = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.r, w1Var.U7, w1Var.Ra, w1Var.f40463h, w1Var.r, w1Var.W7, w1Var.Sa, w1Var.K7, w1Var.L7, this.u, 2));
        o0 o0Var8 = new o0(w1Var, g1Var, this, 32, 2);
        this.W = o0Var8;
        dagger.internal.c cVarA5 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, o0Var8, this.r, w1Var.f40465j, w1Var.Sa, w1Var.f40463h, 15));
        this.X = cVarA5;
        this.Y = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.N, w1Var.r, w1Var.f40465j, w1Var.f40459d, w1Var.f40466k, this.V, cVarA5, new o0(w1Var, g1Var, this, 33, 2), w1Var.Ra, w1Var.f40463h));
        this.Z = k0.o(w1Var.l3, this.q, w1Var.s9, w1Var.n9);
        dagger.internal.c cVarI = k0.i(w1Var.m7);
        this.c0 = cVarI;
        this.p0 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.J, this.V, this.X, this.Z, this.O, w1Var.K7, g1Var.W, w1Var.L7, cVarI, w1Var.s3));
        this.A0 = dagger.internal.c.a(dagger.internal.d.a());
        this.C0 = l0.h(k0.y(w1Var.s9, w1Var.n9, w1Var.l3), this.q);
        this.c1 = k0.g(k0.j(w1Var.s9, w1Var.n9, w1Var.l3), this.q);
        this.e1 = l0.A(this.u);
        this.g1 = new o0(w1Var, g1Var, this, 34, 2);
        this.p1 = n0.f(w1Var, g1Var, this, 35);
        dagger.internal.e eVarF3 = n0.f(w1Var, g1Var, this, 36);
        this.x1 = eVarF3;
        this.y1 = l0.o(g1Var.X, w1Var.r, w1Var.N, this.p1, eVarF3);
        dagger.internal.e eVarF4 = n0.f(w1Var, g1Var, this, 37);
        this.A1 = eVarF4;
        v1 v1Var = w1Var.r;
        o0 o0Var9 = this.g1;
        dagger.internal.e eVar = w1Var.t;
        dagger.internal.e eVar2 = w1Var.r9;
        dagger.internal.e eVar3 = this.B;
        dagger.internal.c cVarA6 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(v1Var, o0Var9, eVar, eVar2, eVar3, w1Var.o, g1Var.X, eVar3, this.y1, g1Var.T, eVarF4, w1Var.N, w1Var.j9, this.w, 1));
        this.C1 = cVarA6;
        this.T1 = k0.C(cVarA6);
        this.U1 = n0.f(w1Var, g1Var, this, 38);
        dagger.internal.e eVarF5 = n0.f(w1Var, g1Var, this, 39);
        this.V1 = eVarF5;
        this.W1 = k0.w(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.t, w1Var.r, w1Var.f40459d, w1Var.Y, w1Var.f40467l, this.U1, eVarF5, 8)));
        this.X1 = k0.b(w1Var.N, l0.k(w1Var.f40463h, l0.u(w1Var.K7, w1Var.L7, w1Var.r, w1Var.N)), this.u);
        this.Y1 = new o0(w1Var, g1Var, this, 40, 2);
        this.Z1 = l0.i(in.swiggy.android.compose.screen.host.o6.A(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.r, w1Var.t, this.Y1, w1Var.Fa, w1Var.Va, m0.h(w1Var.K7, w1Var.y9, w1Var.L7, w1Var.r, w1Var.f40459d), g1Var.C0))), w1Var.K7, w1Var.L7, w1Var.N);
        this.a2 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, g1Var.X, w1Var.o, w1Var.l3, 1));
        this.b2 = l0.g(this.a2, dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, g1Var.X, w1Var.o, w1Var.l3, 0)));
        dagger.internal.c cVarX = k0.x(w1Var.t);
        this.c2 = cVarX;
        int i6 = 2;
        this.d2 = dagger.internal.c.a(new in.swiggy.android.widget.griddishfirst.f(w1Var.L9, w1Var.r, w1Var.f40463h, w1Var.L7, w1Var.K7, g1Var.T, w1Var.o, g1Var.X, this.B, w1Var.f40466k, w1Var.f40459d, w1Var.u5, w1Var.f40467l, w1Var.s, this.p1, w1Var.s3, cVarX, new o0(w1Var, g1Var, this, 42, i6), new o0(w1Var, g1Var, this, 43, i6), new o0(w1Var, g1Var, this, 44, i6), new o0(w1Var, g1Var, this, 45, i6), this.K, this.N, this.L, w1Var.f40465j, this.M, w1Var.o9, w1Var.p9, w1Var.H5, g1Var.e1, this.x1, this.u, this.w, new o0(w1Var, g1Var, this, 46, i6)));
        o0 o0Var10 = new o0(w1Var, g1Var, this, 47, 2);
        this.e2 = o0Var10;
        this.f2 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.l3, o0Var10, this.c2, g1Var.e1, 1));
        int i7 = 2;
        this.g2 = new o0(w1Var, g1Var, this, 49, i7);
        this.h2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.t, w1Var.r, w1Var.N, g1Var.X, w1Var.f40466k, w1Var.f40459d, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.c2, new o0(w1Var, g1Var, this, 48, i7), 5));
        this.i2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.f40466k, w1Var.f40459d, w1Var.t, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.c2, new o0(w1Var, g1Var, this, 50, 2), 6));
        dagger.internal.c cVar = m6.f40001a;
        o0 o0Var11 = new o0(w1Var, g1Var, this, 51, 2);
        this.j2 = o0Var11;
        this.k2 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(w1Var.t, w1Var.r, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.G7, w1Var.Z, w1Var.K7, w1Var.L7, g1Var.X, this.B, w1Var.f40463h, this.c2, w1Var.s3, w1Var.f40465j, this.g2, cVar, o0Var11, 6));
        this.l2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(this.G, w1Var.o, g1Var.X, w1Var.r9, this.B, this.g2, this.c2, w1Var.f40463h, this.j2, g1Var.g1, 4));
        this.m2 = dagger.internal.c.a(new in.swiggy.android.accounts.viewmodel.n(w1Var.t, w1Var.y9, w1Var.f40463h, this.G, w1Var.o, g1Var.X, this.B, w1Var.K7, w1Var.L7, w1Var.x9, w1Var.r, w1Var.N, w1Var.Q, w1Var.f40459d, g1Var.W, this.c2, this.q, w1Var.ab, this.w, new o0(w1Var, g1Var, this, 52, 2), 3));
        int i8 = 2;
        this.n2 = new o0(w1Var, g1Var, this, 54, i8);
        this.o2 = new o0(w1Var, g1Var, this, 53, i8);
        this.p2 = dagger.internal.c.a(new in.swiggy.android.mxn.grid.basevm.g(this.F, this.I, this.S, this.T, this.U, this.Y, this.p0, this.A0, this.C0, this.c1, this.e1, this.T1, w1Var.f40459d, w1Var.f40465j, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.Ta, w1Var.f40466k, this.W1, w1Var.E3, this.X1, this.Z1, g1Var.X, w1Var.I, w1Var.f40463h, this.c0, new o0(w1Var, g1Var, this, 41, i8), w1Var.l3, this.u, w1Var.H7));
        dagger.internal.c cVarH = com.swiggy.assure.v1.x0.h(this.r);
        this.q2 = cVarH;
        this.r2 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(w1Var.G5, w1Var.N, w1Var.Qa, w1Var.s, w1Var.f40467l, w1Var.u5, this.B, this.v, g1Var.X, g1Var.W, this.p2, cVarH, w1Var.f40463h, w1Var.r, w1Var.t));
        this.s2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.r, this.t, g1Var.g1, this.u, w1Var.L9, 12));
        dagger.internal.c cVarA7 = dagger.internal.c.a(dagger.internal.d.a());
        int i9 = 2;
        o0 o0Var12 = new o0(w1Var, g1Var, this, 55, i9);
        this.t2 = o0Var12;
        o0 o0Var13 = new o0(w1Var, g1Var, this, 56, i9);
        this.u2 = o0Var13;
        this.v2 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.p2, cVarA7, w1Var.q9, w1Var.U7, w1Var.f40463h, w1Var.W7, w1Var.L7, w1Var.K7, w1Var.f40467l, w1Var.La, w1Var.s, w1Var.Qa, w1Var.s3, w1Var.f40465j, o0Var12, o0Var13, w1Var.Y, this.t, this.u, this.n, g1Var.g1, i4));
        this.w2 = n0.f(w1Var, g1Var, this, 57);
        this.x2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, this.s, w1Var.N, w1Var.r, g1Var.X, w1Var.H7, w1Var.K7, w1Var.Ca, w1Var.f40463h, this.o2, w1Var.I, w1Var.La, this.u, 1));
        this.y2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, w1Var.K7, w1Var.N, g1Var.X, w1Var.I, w1Var.Y, w1Var.La, w1Var.t, this.o2, this.s, new o0(w1Var, g1Var, this, 58, 2), this.u, this.n, 2));
        dagger.internal.a aVar = w1Var.N;
        v1 v1Var2 = w1Var.r;
        this.z2 = in.swiggy.android.compose.screen.host.o6.e(aVar, this.O, this.n, this.u, v1Var2);
        this.A2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.K7, w1Var.t, g1Var.X, w1Var.E3, w1Var.I, w1Var.N, w1Var.H7, this.o2, this.s, w1Var.f40463h, this.u, this.n, 3));
        v1 v1Var3 = w1Var.K7;
        this.B2 = com.swiggy.assure.v1.x0.f(w1Var.N, w1Var.t, w1Var.H7, v1Var3);
        v1 v1Var4 = w1Var.K7;
        this.C2 = in.swiggy.android.compose.screen.host.o6.f(w1Var.N, w1Var.t, g1Var.X, v1Var4, w1Var.r);
        int i10 = 2;
        o0 o0Var14 = new o0(w1Var, g1Var, this, 59, i10);
        this.D2 = o0Var14;
        o0 o0Var15 = new o0(w1Var, g1Var, this, 60, i10);
        this.E2 = o0Var15;
        this.F2 = com.swiggy.assure.v1.x0.g(dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(o0Var14, o0Var15, w1Var.r, 18)), w1Var.r);
        this.G2 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(this.D2, this.E2, w1Var.N, 17));
        this.H2 = in.swiggy.android.compose.screen.host.o6.d(w1Var.N);
        this.I2 = in.swiggy.android.compose.screen.host.o6.l(g1Var.X);
        this.J2 = in.swiggy.android.compose.screen.host.o6.l(g1Var.X);
        int i11 = 8;
        this.K2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, g1Var.W, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, i11));
        this.L2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, g1Var.W, w1Var.N, w1Var.K7, w1Var.L7, w1Var.r, i11));
        this.M2 = new o0(w1Var, g1Var, this, 61, 2);
        this.N2 = dagger.internal.c.a(dagger.internal.d.a());
        this.O2 = com.swiggy.assure.v1.x0.i(w1Var.r, w1Var.N, this.u);
        this.P2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.K7, w1Var.E3, w1Var.N, g1Var.X, w1Var.I, this.u, 9));
        int i12 = 2;
        this.Q2 = new o0(w1Var, g1Var, this, 11, i12);
        this.R2 = n0.f(w1Var, g1Var, this, 62);
        this.S2 = dagger.internal.f.a(new o0(w1Var, g1Var, this, 65, i12));
        this.T2 = dagger.internal.f.a(new o0(w1Var, g1Var, this, 66, i12));
        this.U2 = dagger.internal.f.a(new o0(w1Var, g1Var, this, 64, i12));
        this.V2 = new o0(w1Var, g1Var, this, 63, i12);
        this.W2 = dagger.internal.f.a(new o0(w1Var, g1Var, this, 68, i12));
        this.X2 = new o0(w1Var, g1Var, this, 67, i12);
        this.Y2 = new o0(w1Var, g1Var, this, 70, i12);
        this.Z2 = dagger.internal.f.a(new o0(w1Var, g1Var, this, 72, i12));
        this.a3 = new o0(w1Var, g1Var, this, 71, i12);
        this.b3 = dagger.internal.f.a(new o0(w1Var, g1Var, this, 74, i12));
        this.c3 = dagger.internal.f.a(new o0(w1Var, g1Var, this, 75, i12));
        this.d3 = new o0(w1Var, g1Var, this, 73, i12);
        this.e3 = new o0(w1Var, g1Var, this, 77, i12);
        this.f3 = new o0(w1Var, g1Var, this, 76, i12);
        this.g3 = new o0(w1Var, g1Var, this, 69, i12);
        this.h3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.v8, 19));
        this.i3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(w1Var.N, w1Var.za, w1Var.l3, 9));
        this.j3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, 29));
        this.k3 = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.L7, w1Var.o, w1Var.K7, k0.p(w1Var.r, w1Var.f40467l)));
        this.l3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, 8));
        this.m3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, 18));
        dagger.internal.e eVarF6 = n0.f(w1Var, g1Var, this, 78);
        this.n3 = eVarF6;
        this.o3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(eVarF6, w1Var.N, w1Var.l3, w1Var.f40463h, w1Var.Y, w1Var.t, w1Var.r, 2));
        this.p3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.t, w1Var.r, w1Var.N, w1Var.v, 0));
        this.q3 = new o0(w1Var, g1Var, this, 79, 2);
        this.r3 = n0.f(w1Var, g1Var, this, 84);
        this.s3 = n0.f(w1Var, g1Var, this, 83);
        this.t3 = n0.f(w1Var, g1Var, this, 82);
        this.u3 = n0.f(w1Var, g1Var, this, 85);
        this.v3 = m0.d(w1Var.N, w1Var.t, n0.f(w1Var, g1Var, this, 86), w1Var.r);
        this.w3 = dagger.internal.c.a(dagger.internal.d.a());
        this.x3 = k0.e(w1Var.N, w1Var.r, w1Var.f40463h);
        dagger.internal.e eVarF7 = n0.f(w1Var, g1Var, this, 87);
        this.y3 = eVarF7;
        this.z3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.r, w1Var.K7, w1Var.L7, g1Var.X, w1Var.N, w1Var.t, eVarF7, w1Var.l3, 3));
        l();
        m();
        dagger.internal.c cVarT = l0.t(w1Var.L7, w1Var.K7, g1Var.T);
        dagger.internal.a aVar2 = w1Var.N;
        this.w4 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(aVar2, g1Var.X, this.O, this.e2, cVarT, this.d4, w1Var.s9, w1Var.f40466k, w1Var.f40465j, w1Var.l3, this.B, w1Var.u5, aVar2, w1Var.t9, w1Var.f40459d));
        this.x4 = l0.b(w1Var.N, g1Var.X);
        this.y4 = m0.b(w1Var.N, g1Var.X);
        this.z4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, this.y3, g1Var.X, w1Var.f40459d, w1Var.t, w1Var.r, 6));
        this.A4 = dagger.internal.b.b(new o0(w1Var, g1Var, this, 81, 2));
        this.B4 = dagger.internal.b.b(this.Q2);
        this.C4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(w1Var.N, w1Var.t, w1Var.r, 20));
        dagger.internal.e eVar4 = w1Var.v;
        v1 v1Var5 = w1Var.w7;
        dagger.internal.e eVar5 = w1Var.x1;
        v1 v1Var6 = w1Var.m3;
        dagger.internal.e eVar6 = w1Var.I5;
        dagger.internal.e eVar7 = w1Var.o;
        dagger.internal.e eVar8 = w1Var.f40459d;
        v1 v1Var7 = w1Var.r;
        dagger.internal.a aVar3 = w1Var.N;
        dagger.internal.e eVar9 = w1Var.t;
        this.D4 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(eVar4, v1Var5, eVar5, v1Var6, eVar6, eVar7, eVar8, v1Var7, v1Var7, aVar3, eVar9, eVar9, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, aVar3, g1Var.X, 2));
        this.E4 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.r, w1Var.u5, w1Var.t, w1Var.K7, w1Var.Y, w1Var.N, g1Var.X, 5));
        this.F4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.K7, g1Var.X, w1Var.N, w1Var.Y, 27));
        this.G4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, w1Var.N, w1Var.r, g1Var.X, w1Var.f40463h, this.w, 17));
        int i13 = 2;
        this.H4 = dagger.internal.b.b(new o0(w1Var, g1Var, this, 95, i13));
        this.I4 = n0.f(w1Var, g1Var, this, 98);
        this.J4 = n0.f(w1Var, g1Var, this, 99);
        this.K4 = new dagger.internal.a();
        o0 o0Var16 = new o0(w1Var, g1Var, this, 101, i13);
        this.L4 = o0Var16;
        this.M4 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(o0Var16, g1Var.X, w1Var.f40463h, w1Var.Ja, new o0(w1Var, g1Var, this, 102, i13), g1Var.W, this.k3, this.o2, this.u, 5));
        int i14 = 2;
        this.N4 = new o0(w1Var, g1Var, this, 100, i14);
        this.O4 = new o0(w1Var, g1Var, this, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE, i14);
        this.P4 = new o0(w1Var, g1Var, this, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE, i14);
        this.Q4 = new o0(w1Var, g1Var, this, PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE, i14);
        j();
        k();
        w1 w1Var2 = this.b;
        g1 g1Var2 = this.f40212c;
        r0 r0Var = this.f40213d;
        int i15 = 2;
        this.C5 = dagger.internal.c.a(new in.swiggy.android.discovery.usecases.z(w1Var2.f40461f, this.s4, w1Var2.f40459d, w1Var2.r, w1Var2.v, w1Var2.p3, g1Var2.y1, w1Var2.o, g1Var2.X, w1Var2.K7, w1Var2.L7, w1Var2.d2, w1Var2.x1, w1Var2.A0, w1Var2.f40463h, w1Var2.Z, w1Var2.t, this.z5, w1Var2.N, this.A5, w1Var2.c8, this.B5, w1Var2.N8, g1Var2.O, new o0(w1Var2, g1Var2, r0Var, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU, i15), w1Var2.sb, w1Var2.s, w1Var2.s3, new o0(w1Var2, g1Var2, r0Var, 124, i15)));
        this.D5 = dagger.internal.c.a(dagger.internal.d.a());
        int i16 = 2;
        this.E5 = new o0(w1Var2, g1Var2, r0Var, 126, i16);
        this.F5 = new o0(w1Var2, g1Var2, r0Var, 125, i16);
        this.G5 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var2.f40466k, w1Var2.Z, w1Var2.n7, w1Var2.f40463h, w1Var2.t, w1Var2.r, g1Var2.X, w1Var2.N, 1));
        this.H5 = n0.f(w1Var2, g1Var2, r0Var, 128);
        this.I5 = n0.f(w1Var2, g1Var2, r0Var, 127);
        int i17 = 2;
        this.J5 = new o0(w1Var2, g1Var2, r0Var, 129, i17);
        this.K5 = n0.f(w1Var2, g1Var2, r0Var, 131);
        this.L5 = n0.f(w1Var2, g1Var2, r0Var, 130);
        this.M5 = new o0(w1Var2, g1Var2, r0Var, 132, i17);
        this.N5 = dagger.internal.c.a(new in.swiggy.android.dish.toppicks.b(w1Var2.Aa, 16));
        this.O5 = new o0(w1Var2, g1Var2, r0Var, 133, i17);
        this.P5 = n0.f(w1Var2, g1Var2, r0Var, 134);
        this.Q5 = new o0(w1Var2, g1Var2, r0Var, 0, i17);
        this.R5 = n0.f(w1Var2, g1Var2, r0Var, 137);
        this.S5 = new o0(w1Var2, g1Var2, r0Var, 138, i17);
        this.T5 = n0.f(w1Var2, g1Var2, r0Var, 139);
        this.U5 = n0.f(w1Var2, g1Var2, r0Var, 140);
        this.V5 = n0.f(w1Var2, g1Var2, r0Var, 141);
        this.W5 = n0.f(w1Var2, g1Var2, r0Var, 136);
        this.X5 = new o0(w1Var2, g1Var2, r0Var, 135, i17);
        this.Y5 = n0.f(w1Var2, g1Var2, r0Var, 142);
        int i18 = 2;
        this.Z5 = dagger.internal.b.b(new o0(w1Var, g1Var, this, 143, i18));
        this.a6 = new o0(w1Var, g1Var, this, 144, i18);
        this.b6 = new o0(w1Var, g1Var, this, 145, i18);
    }

    public static void b(r0 r0Var, in.swiggy.android.feature.listing.factories.c cVar) {
        cVar.W = (in.swiggy.android.apputils.d0) r0Var.b.l3.get();
    }

    public static void c(r0 r0Var, in.swiggy.android.discovery.pageviewmodels.k kVar) {
        w1 w1Var = r0Var.b;
        kVar.r = w1Var.u();
        dagger.a aVarA = dagger.internal.b.a(r0Var.Q2);
        in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        g1 g1Var = r0Var.f40212c;
        kVar.s = new in.swiggy.android.feature.home.bookinghud.h(aVarA, jVar, iVar, (in.swiggy.android.mndutils.interfaces.p) g1Var.W.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (IFeatureFlags) w1Var.f40463h.get());
        kVar.t = (dagger.b) r0Var.x5.f27364a;
        kVar.u = (dagger.b) r0Var.y5.f27364a;
        kVar.v = dagger.internal.b.a(r0Var.C5);
        kVar.w = dagger.internal.b.a(r0Var.D5);
        kVar.x = (in.swiggy.android.dodineoutwidgets.viewmodels.h) g1Var.b2.get();
        kVar.y = dagger.internal.b.a(r0Var.F5);
        kVar.z = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        kVar.A = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        kVar.B = (in.swiggy.android.feature.header.e) w1Var.G9.get();
        kVar.C = k9.u(w1Var.f40457a);
        kVar.D = dagger.internal.b.a(w1Var.M2);
        kVar.E = dagger.internal.b.a(g1Var.X);
        kVar.F = (in.swiggy.android.feature.landing.croutonbanner.b) w1Var.C9.get();
        kVar.G = (ICartServiceProvider) g1Var.T.get();
        kVar.I = dagger.internal.b.a(w1Var.r);
        kVar.J = dagger.internal.b.a(w1Var.J6);
        kVar.K = (dagger.b) r0Var.G5.f27364a;
        kVar.L = (in.swiggy.android.dish.impl.a) r0Var.p1.get();
        kVar.M = (io.reactivex.internal.disposables.a) r0Var.B.get();
        kVar.N = (IFeatureFlags) w1Var.f40463h.get();
        kVar.O = (in.swiggy.android.discovery.backToTop.c) r0Var.I5.get();
        kVar.P = (in.swiggy.android.discovery.backToTop.a) r0Var.H5.get();
        kVar.Q = dagger.internal.b.a(w1Var.v);
        kVar.R = (io.reactivex.processors.b) r0Var.q.get();
        kVar.S = dagger.internal.b.a(w1Var.x1);
        kVar.T = dagger.internal.b.a(w1Var.u7);
        kVar.U = dagger.internal.b.a(w1Var.o);
        kVar.V = dagger.internal.b.a(w1Var.f40459d);
        dagger.internal.b.a(w1Var.y1);
        dagger.internal.b.a(w1Var.p1);
        dagger.internal.b.a(w1Var.m3);
        kVar.W = dagger.internal.b.a(r0Var.J5);
        kVar.X = (in.swiggy.android.feature.instamart.usecase.b) w1Var.sb.get();
        kVar.Y = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        kVar.Z = dagger.internal.b.a(w1Var.d9);
        kVar.c0 = dagger.internal.b.a(r0Var.L5);
        kVar.p0 = dagger.internal.b.a(r0Var.M5);
        kVar.A0 = (in.swiggy.android.discovery.timetracker.a) w1Var.oa.get();
        kVar.C0 = dagger.internal.b.a(w1Var.ta);
        kVar.c1 = (in.swiggy.android.overlay.handler.b) w1Var.J6.get();
        kVar.e1 = (in.swiggy.android.differentialapps.b) w1Var.s.get();
        kVar.g1 = dagger.internal.b.a(r0Var.u5);
        kVar.p1 = dagger.internal.b.a(r0Var.N5);
        kVar.x1 = (in.swiggy.android.launchApi.consumers.b) w1Var.R9.get();
        kVar.i2 = dagger.internal.b.a(r0Var.O5);
        kVar.p2 = (in.swiggy.android.utils.w) w1Var.Y1.get();
        kVar.t2 = dagger.internal.b.a(r0Var.f40221l);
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
        kVar.H2 = (dagger.b) w1Var.wb.f27364a;
        kVar.I2 = (in.swiggy.android.mndutils.interfaces.p) g1Var.W.get();
        kVar.J2 = dagger.internal.b.a(w1Var.i9);
        kVar.K2 = (in.swiggy.android.swiggylocation.base.a) w1Var.f40468m.get();
        kVar.N2 = dagger.internal.b.a(w1Var.ib);
        kVar.O2 = dagger.internal.b.a(w1Var.gb);
        kVar.P2 = dagger.internal.b.a(w1Var.kb);
        kVar.Q2 = dagger.internal.b.a(w1Var.hb);
        kVar.e3 = dagger.internal.b.a(r0Var.P5);
    }

    public static void d(r0 r0Var, in.swiggy.android.widget.item.meals.d dVar) {
        dVar.f74521e = r0Var.h();
        dVar.f74522f = (in.swiggy.android.dish.impl.a) r0Var.p1.get();
        w1 w1Var = r0Var.b;
        dVar.f74523g = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        dVar.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        dVar.f74525i = (IFeatureFlags) w1Var.f40463h.get();
        dVar.f74526j = (SharedPreferences) w1Var.f40459d.get();
        dVar.f74527k = (in.swiggy.android.apputils.c0) w1Var.s3.get();
        dVar.f74520d = (in.swiggy.android.dishkit.interfaces.a) r0Var.x1.get();
        dVar.f74528l = (in.swiggy.android.listingkit.handlers.c) r0Var.u.get();
    }

    public final Set A() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) this.C2.f27364a));
    }

    public final Set B() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) this.x2.f27364a));
    }

    public final Set C() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) this.H2.f27364a));
    }

    public final Set D() {
        in.swiggy.android.dynamicwidget.common.theme.d dVarH = h();
        dagger.b bVar = (dagger.b) this.z2.f27364a;
        in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.o2.get();
        in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) this.f40212c.X.get();
        in.swiggy.android.gridsectionfactory.view.a aVar2 = (in.swiggy.android.gridsectionfactory.view.a) this.s.get();
        w1 w1Var = this.b;
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(dVarH, bVar, aVar, kVar, aVar2, dagger.internal.b.a(w1Var.E3), dagger.internal.b.a(w1Var.La), (SharedPreferences) w1Var.I.get()));
    }

    public final Set E() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) this.G2.f27364a));
    }

    public final Set F() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) this.B2.f27364a));
    }

    public final Set G() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) this.y2.f27364a));
    }

    public final Set H() {
        w1 w1Var = this.b;
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (dagger.b) this.I2.f27364a, (dagger.b) this.J2.f27364a));
    }

    public final Set I() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) this.A2.f27364a));
    }

    public final Set J() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) this.K2.f27364a, (dagger.b) this.L2.f27364a));
    }

    public final Set K() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) this.F2.f27364a));
    }

    public final Set L() {
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) this.P2.f27364a));
    }

    public final in.swiggy.android.perfmetrics.l M() {
        return new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final in.swiggy.android.mxn.analytics.c e() {
        return new in.swiggy.android.mxn.analytics.c((String) this.o.get());
    }

    public final in.swiggy.android.dodineoutwidgets.factories.b f() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dodineoutwidgets.factories.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f40212c.X.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), new in.swiggy.android.web.intentChooser.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())), (String) this.o.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get());
    }

    public final in.swiggy.android.dodineoutwidgets.factories.p g() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dodineoutwidgets.factories.p((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f40212c.X.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), new in.swiggy.android.web.intentChooser.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())));
    }

    public final in.swiggy.android.dynamicwidget.common.theme.d h() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
    }

    public final in.swiggy.android.discovery.gifting.a i() {
        w1 w1Var = this.b;
        return new in.swiggy.android.discovery.gifting.a(new in.swiggy.android.tejas.feature.aggregratedEntity.b(in.swiggy.android.launchApi.aggregated.b.e((Retrofit) w1Var.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get()), (in.swiggy.android.tejas.commons.transformers.c) this.S2.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) this.T2.get(), (in.swiggy.android.tejas.commons.transformers.c) this.W2.get());
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        DiscoveryFragment discoveryFragment = (DiscoveryFragment) obj;
        g1 g1Var = this.f40212c;
        discoveryFragment.O = (dagger.android.c) g1Var.K.get();
        discoveryFragment.Q = this.Q5;
        w1 w1Var = this.b;
        discoveryFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        discoveryFragment.Y = dagger.internal.b.a(w1Var.E2);
        discoveryFragment.C0 = dagger.internal.b.a(this.X5);
        discoveryFragment.c1 = (in.swiggy.android.commonapp.worker.a) w1Var.T1.get();
        discoveryFragment.e1 = dagger.internal.b.a(w1Var.f40459d);
        discoveryFragment.g1 = dagger.internal.b.a(w1Var.u5);
        Optional.of(new in.swiggy.android.commonapp.navigator.a(false));
        discoveryFragment.p1 = new in.swiggy.android.commonapp.navigator.e(5);
        discoveryFragment.x1 = dagger.internal.b.a(w1Var.b9);
        discoveryFragment.y1 = dagger.internal.b.a(this.n3);
        dagger.internal.b.a(this.V1);
        discoveryFragment.A1 = w1Var.y();
        discoveryFragment.C1 = dagger.internal.b.a(g1Var.W);
        discoveryFragment.T1 = (in.swiggy.android.commoninterfaces.a) w1Var.f40458c.get();
        discoveryFragment.U1 = dagger.internal.b.a(g1Var.e1);
        discoveryFragment.V1 = (in.swiggy.android.discovery.usecases.q) this.f40214e.get();
        discoveryFragment.W1 = ImmutableMap.l("landing", (in.swiggy.android.discovery.fragmentcallback.f) this.Y5.get(), "collection", (in.swiggy.android.discovery.fragmentcallback.f) this.Z5.get());
        discoveryFragment.X1 = dagger.internal.b.a(this.a6);
        discoveryFragment.Y1 = dagger.internal.b.a(this.U5);
        discoveryFragment.Z1 = dagger.internal.b.a(w1Var.f40463h);
        discoveryFragment.a2 = dagger.internal.b.a(w1Var.sb);
        discoveryFragment.b2 = dagger.internal.b.a(w1Var.j3);
        discoveryFragment.c2 = dagger.internal.b.a(w1Var.Fa);
        discoveryFragment.d2 = dagger.internal.b.a(w1Var.r);
        discoveryFragment.e2 = dagger.internal.b.a(this.b6);
        discoveryFragment.f2 = dagger.internal.b.a(w1Var.f40465j);
        discoveryFragment.i2 = dagger.internal.b.a(w1Var.s2);
    }

    public final void j() {
        w1 w1Var = this.b;
        g1 g1Var = this.f40212c;
        r0 r0Var = this.f40213d;
        o0 o0Var = new o0(w1Var, g1Var, r0Var, PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE, 2);
        this.R4 = o0Var;
        this.S4 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.J, w1Var.N, w1Var.t, this.s, this.K4, g1Var.X, this.t, this.O, this.o2, this.N4, this.L4, w1Var.E3, w1Var.I, this.O4, w1Var.Y, w1Var.v, this.P4, this.Q4, o0Var, this.t2, w1Var.f40463h, 2));
        this.T4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.U7, w1Var.Ka, w1Var.La, this.W, g1Var.X, 0));
        int i2 = 2;
        this.U4 = new o0(w1Var, g1Var, r0Var, PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE, i2);
        this.V4 = in.swiggy.android.compose.screen.host.o6.i(w1Var.N, w1Var.K7, w1Var.L7);
        this.W4 = k0.n(w1Var.r, w1Var.f40463h);
        dagger.internal.c cVarG = in.swiggy.android.compose.screen.host.o6.g(w1Var.N, w1Var.Y, w1Var.K7, w1Var.L7);
        o0 o0Var2 = new o0(w1Var, g1Var, r0Var, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, i2);
        this.X4 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(w1Var.K7, w1Var.L7, w1Var.E3, w1Var.f40459d, w1Var.La, w1Var.I, this.o2, this.U4, w1Var.Y, w1Var.H7, w1Var.f40465j, this.u2, this.c2, this.V4, this.W4, cVarG, w1Var.t, o0Var2, w1Var.f40463h, this.u, this.n, 3));
        this.Y4 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(new o0(w1Var, g1Var, r0Var, 109, 2), w1Var.f40463h, 27));
        dagger.internal.c cVarA = k0.a(w1Var.N);
        this.Z4 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(w1Var.N, g1Var.X, w1Var.u5, w1Var.s, w1Var.K7, w1Var.L7, w1Var.f40459d, w1Var.l3, this.w, w1Var.Y, this.Y4, cVarA, w1Var.f40463h, this.n, 4));
        this.a5 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.l3, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, g1Var.X, w1Var.U7, 2));
        this.b5 = n0.f(w1Var, g1Var, r0Var, 110);
        int i3 = 2;
        dagger.internal.a.a(this.K4, dagger.internal.b.b(new o0(w1Var, g1Var, r0Var, 97, i3)));
        this.c5 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.t, w1Var.N, 1));
        int i4 = 0;
        this.d5 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(w1Var.t, w1Var.N, i4));
        this.e5 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(w1Var.t, w1Var.N, w1Var.r, i4));
        v1 v1Var = w1Var.r;
        dagger.internal.c cVarB = l0.B(w1Var.t, w1Var.f40463h, v1Var, w1Var.f40467l);
        this.f5 = cVarB;
        o0 o0Var3 = new o0(w1Var, g1Var, r0Var, 111, i3);
        this.g5 = o0Var3;
        o0 o0Var4 = new o0(w1Var, g1Var, r0Var, 112, i3);
        this.h5 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.t(this.d4, this.K4, this.p3, this.c5, this.d5, this.e5, cVarB, w1Var.r, w1Var.pb, o0Var3, this.d3, w1Var.E3, w1Var.v, w1Var.G7, o0Var4, this.R2, w1Var.Y, this.k3, w1Var.o, w1Var.l3, this.n3, this.o2, w1Var.t, this.f4, w1Var.N, this.R4, this.t2, this.n));
        this.i5 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.t, w1Var.r, this.n3, g1Var.W, w1Var.o, this.u, 3));
        this.j5 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.r, w1Var.t, this.t, w1Var.Z, 22));
    }

    public final void k() {
        w1 w1Var = this.b;
        this.k5 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, w1Var.t, w1Var.N, w1Var.K7, w1Var.L7, this.r, 13));
        g1 g1Var = this.f40212c;
        r0 r0Var = this.f40213d;
        this.l5 = dagger.internal.b.b(new o0(w1Var, g1Var, r0Var, 96, 2));
        this.m5 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.K7, w1Var.L7, g1Var.X, w1Var.N, 4));
        this.n5 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(g1Var.X, w1Var.N, w1Var.r, 29));
        this.o5 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.K7, w1Var.L7, g1Var.X, w1Var.N, 3));
        this.p5 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(this.a5, w1Var.Q, w1Var.L7, w1Var.K7, g1Var.X, w1Var.N, w1Var.t, w1Var.u5, w1Var.r, w1Var.s, w1Var.f40465j, 3));
        this.q5 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.K7, w1Var.L7, w1Var.t, w1Var.r, w1Var.f40459d, this.d4, this.t, 7));
        dagger.internal.a.a(this.d4, new o0(w1Var, g1Var, r0Var, 80, 2));
        this.r5 = dagger.internal.c.a(new in.swiggy.android.dish.toppicks.b(w1Var.r, 17));
        int i2 = 2;
        this.s5 = new o0(w1Var, g1Var, r0Var, 113, i2);
        this.t5 = new o0(w1Var, g1Var, r0Var, Ed448PrivateKeyParameters.SIGNATURE_SIZE, i2);
        this.u5 = new o0(w1Var, g1Var, r0Var, 115, i2);
        this.v5 = new o0(w1Var, g1Var, r0Var, 116, i2);
        this.w5 = new o0(w1Var, g1Var, r0Var, 117, i2);
        o0 o0Var = new o0(w1Var, g1Var, r0Var, 118, i2);
        o0 o0Var2 = new o0(w1Var, g1Var, r0Var, 119, i2);
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.t(dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.P7, w1Var.L9, o0Var, w1Var.v, this.A, w1Var.p0, w1Var.r, o0Var2, w1Var.f40465j, w1Var.f40463h, 3)), 4));
        dagger.internal.e eVar = w1Var.s7;
        dagger.internal.e eVar2 = w1Var.C8;
        v1 v1Var = w1Var.W2;
        dagger.internal.e eVar3 = w1Var.f40465j;
        dagger.internal.e eVar4 = w1Var.Q;
        v1 v1Var2 = w1Var.pb;
        dagger.internal.e eVar5 = w1Var.s;
        dagger.internal.e eVar6 = w1Var.j9;
        dagger.internal.e eVar7 = w1Var.o;
        dagger.internal.a aVar = w1Var.f40464i;
        v1 v1Var3 = w1Var.r;
        dagger.internal.e eVar8 = w1Var.Y;
        dagger.internal.e eVar9 = w1Var.lb;
        dagger.internal.a aVar2 = this.d4;
        dagger.internal.c cVar = this.r5;
        o0 o0Var3 = this.s5;
        dagger.internal.e eVar10 = g1Var.W;
        dagger.internal.e eVar11 = w1Var.f40459d;
        dagger.internal.e eVar12 = w1Var.Ga;
        o0 o0Var4 = this.t5;
        v1 v1Var4 = w1Var.f40467l;
        dagger.internal.e eVar13 = w1Var.G7;
        dagger.internal.a aVar3 = w1Var.N;
        o0 o0Var5 = this.u5;
        dagger.internal.e eVar14 = g1Var.Z1;
        dagger.internal.e eVar15 = w1Var.v;
        dagger.internal.e eVar16 = g1Var.y1;
        v1 v1Var5 = w1Var.La;
        v1 v1Var6 = w1Var.Ka;
        dagger.internal.a aVar4 = w1Var.Z;
        dagger.internal.e eVar17 = w1Var.P;
        o0 o0Var6 = this.v5;
        dagger.internal.e eVar18 = g1Var.C0;
        dagger.internal.e eVar19 = g1Var.U1;
        v1 v1Var7 = w1Var.za;
        o0 o0Var7 = this.w5;
        dagger.internal.e eVar20 = w1Var.rb;
        o0 o0Var8 = this.f4;
        dagger.internal.e eVar21 = w1Var.Q2;
        v1 v1Var8 = w1Var.U2;
        dagger.internal.e eVar22 = g1Var.a2;
        dagger.internal.c cVar2 = this.f5;
        dagger.internal.e eVar23 = this.R2;
        o0 o0Var9 = this.V2;
        o0 o0Var10 = this.X2;
        dagger.internal.e eVar24 = this.A1;
        this.x5 = dagger.internal.c.a(new in.swiggy.android.discovery.usecases.p0(eVar, eVar2, v1Var, eVar3, eVar23, eVar4, o0Var9, o0Var10, v1Var2, eVar5, eVar6, eVar24, eVar7, aVar, this.g3, this.h3, this.i3, this.j3, this.k3, this.l3, this.m3, this.o3, this.p3, v1Var3, eVar8, eVar9, this.q3, aVar2, this.K4, cVar, o0Var3, eVar10, eVar11, eVar12, o0Var4, eVar24, v1Var4, eVar13, aVar3, o0Var5, this.f3, eVar14, eVar15, eVar16, v1Var5, v1Var6, this.f40216g, aVar4, eVar17, o0Var6, eVar18, eVar19, v1Var7, o0Var7, eVar20, this.Y2, o0Var8, eVar21, v1Var8, eVar22, cVar2, cVarA));
        this.y5 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(dagger.internal.c.a(new in.swiggy.android.feature.landing.viewmodel.l0(w1Var.r, w1Var.p0, g1Var.T, w1Var.N, w1Var.f40467l, g1Var.X, w1Var.t, w1Var.f40466k, w1Var.f40459d, w1Var.H5, w1Var.J6, w1Var.u9, w1Var.s, w1Var.G5, g1Var.e1, w1Var.f40463h, g1Var.c1, w1Var.o, w1Var.L7, w1Var.K7, w1Var.v9, 0)), w1Var.K7, w1Var.L7, 1));
        int i3 = 2;
        this.z5 = new o0(w1Var, g1Var, r0Var, 120, i3);
        this.A5 = new o0(w1Var, g1Var, r0Var, 121, i3);
        this.B5 = new o0(w1Var, g1Var, r0Var, ModuleDescriptor.MODULE_VERSION, i3);
    }

    public final void l() {
        w1 w1Var = this.b;
        v1 v1Var = w1Var.K7;
        v1 v1Var2 = w1Var.L7;
        g1 g1Var = this.f40212c;
        this.A3 = m0.f(w1Var.N, g1Var.X, v1Var, v1Var2);
        this.B3 = k0.c(w1Var.N, w1Var.t);
        this.C3 = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.D3 = l0.q(w1Var.r, w1Var.N);
        this.E3 = in.swiggy.android.compose.screen.host.o6.z(w1Var.N, w1Var.r, w1Var.t);
        this.F3 = k0.l(w1Var.r, w1Var.N);
        this.G3 = k0.m(w1Var.r, w1Var.N, w1Var.t);
        this.H3 = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.I3 = m0.g(w1Var.N, w1Var.r, w1Var.u5);
        this.J3 = l0.z(w1Var.N, w1Var.r);
        this.K3 = dagger.internal.b.b(new o0(w1Var, g1Var, this.f40213d, 88, 2));
        dagger.internal.c cVarV = k0.v(w1Var.N, w1Var.r);
        this.L3 = cVarV;
        dagger.internal.c cVar = this.C3;
        dagger.internal.c cVar2 = this.D3;
        dagger.internal.c cVar3 = this.E3;
        dagger.internal.c cVar4 = this.F3;
        dagger.internal.c cVar5 = this.G3;
        dagger.internal.c cVar6 = this.H3;
        dagger.internal.c cVar7 = this.I3;
        dagger.internal.c cVar8 = this.J3;
        v1 v1Var3 = w1Var.r;
        dagger.internal.e eVar = w1Var.f40459d;
        dagger.internal.a aVar = w1Var.N;
        v1 v1Var4 = w1Var.K7;
        v1 v1Var5 = w1Var.L7;
        dagger.internal.e eVar2 = w1Var.g3;
        dagger.internal.e eVar3 = w1Var.s3;
        dagger.internal.e eVar4 = w1Var.f40463h;
        this.M3 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, v1Var3, eVar, aVar, v1Var4, v1Var5, eVar2, eVar3, eVar4, this.u, this.K3, this.w2, cVarV, w1Var.G7, eVar4, w1Var.f40467l));
        dagger.internal.c cVar9 = this.C3;
        dagger.internal.c cVar10 = this.D3;
        dagger.internal.c cVar11 = this.E3;
        dagger.internal.c cVar12 = this.F3;
        dagger.internal.c cVar13 = this.G3;
        dagger.internal.c cVar14 = this.H3;
        dagger.internal.c cVar15 = this.I3;
        dagger.internal.c cVar16 = this.J3;
        v1 v1Var6 = w1Var.r;
        dagger.internal.e eVar5 = w1Var.f40459d;
        dagger.internal.a aVar2 = w1Var.N;
        v1 v1Var7 = w1Var.K7;
        v1 v1Var8 = w1Var.L7;
        dagger.internal.e eVar6 = w1Var.g3;
        dagger.internal.e eVar7 = w1Var.s3;
        dagger.internal.e eVar8 = w1Var.f40463h;
        this.N3 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar9, cVar10, cVar11, cVar12, cVar13, cVar14, cVar15, cVar16, v1Var6, eVar5, aVar2, v1Var7, v1Var8, eVar6, eVar7, eVar8, this.K3, this.w2, this.L3, w1Var.G7, eVar8, w1Var.f40467l, aVar2, 0));
        dagger.internal.c cVar17 = this.C3;
        dagger.internal.c cVar18 = this.D3;
        dagger.internal.c cVar19 = this.E3;
        dagger.internal.c cVar20 = this.F3;
        dagger.internal.c cVar21 = this.G3;
        dagger.internal.c cVar22 = this.H3;
        dagger.internal.c cVar23 = this.I3;
        dagger.internal.c cVar24 = this.J3;
        v1 v1Var9 = w1Var.r;
        dagger.internal.e eVar9 = w1Var.f40459d;
        dagger.internal.a aVar3 = w1Var.N;
        v1 v1Var10 = w1Var.K7;
        v1 v1Var11 = w1Var.L7;
        dagger.internal.e eVar10 = w1Var.g3;
        dagger.internal.e eVar11 = w1Var.s3;
        dagger.internal.e eVar12 = w1Var.f40463h;
        this.O3 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar17, cVar18, cVar19, cVar20, cVar21, cVar22, cVar23, cVar24, v1Var9, eVar9, aVar3, v1Var10, v1Var11, eVar10, eVar11, eVar12, this.K3, this.w2, this.L3, w1Var.G7, eVar12, w1Var.f40467l, aVar3, 1));
        v1 v1Var12 = w1Var.r;
        dagger.internal.e eVar13 = w1Var.t;
        v1 v1Var13 = w1Var.l3;
        dagger.internal.e eVar14 = this.w;
        this.P3 = l0.n(eVar13, eVar14, v1Var12, v1Var13);
        this.Q3 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(this.C3, this.D3, this.E3, this.F3, this.G3, this.H3, this.I3, this.J3, w1Var.r, w1Var.f40459d, w1Var.N, w1Var.K7, w1Var.L7, w1Var.g3, w1Var.s3, w1Var.f40463h, this.u, this.K3, 1));
        this.R3 = l0.l(w1Var.t, eVar14, w1Var.r);
        this.S3 = m0.c(w1Var.N, g1Var.X, this.r);
        this.T3 = k0.u(w1Var.N, g1Var.X);
        v1 v1Var14 = w1Var.u5;
        this.U3 = l0.e(w1Var.N, g1Var.X, v1Var14, w1Var.r);
        v1 v1Var15 = w1Var.u5;
        this.V3 = l0.e(w1Var.N, g1Var.X, v1Var15, w1Var.r);
        this.W3 = in.swiggy.android.compose.screen.host.o6.h(w1Var.N, w1Var.r, g1Var.X);
        this.X3 = l0.f(w1Var.N, w1Var.r);
        this.Y3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.r, this.r, g1Var.X, this.B, 4));
    }

    public final void m() {
        w1 w1Var = this.b;
        this.Z3 = k0.d(w1Var.N, w1Var.t, w1Var.u5, w1Var.r);
        dagger.internal.a aVar = w1Var.N;
        dagger.internal.e eVar = w1Var.t;
        dagger.internal.c cVar = w1Var.f40460e;
        v1 v1Var = w1Var.r;
        v1 v1Var2 = w1Var.U7;
        g1 g1Var = this.f40212c;
        this.a4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(aVar, eVar, cVar, v1Var, v1Var2, g1Var.X, 12));
        int i2 = 5;
        this.b4 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.G, this.w, i2));
        this.c4 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.G, this.w, i2));
        dagger.internal.a aVar2 = new dagger.internal.a();
        this.d4 = aVar2;
        int i3 = 2;
        r0 r0Var = this.f40213d;
        this.e4 = new o0(w1Var, g1Var, r0Var, 90, i3);
        o0 o0Var = new o0(w1Var, g1Var, r0Var, 89, i3);
        this.f4 = o0Var;
        this.g4 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.G, this.w, w1Var.K7, aVar2, w1Var.H7, o0Var));
        this.h4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, w1Var.t, w1Var.u5, w1Var.N, g1Var.X, w1Var.f40463h, 18));
        v1 v1Var3 = w1Var.r;
        this.i4 = m0.e(w1Var.N, w1Var.t, g1Var.X, v1Var3, w1Var.u5);
        v1 v1Var4 = w1Var.r;
        this.j4 = l0.d(w1Var.N, w1Var.t, g1Var.X, v1Var4, w1Var.u5);
        this.k4 = k0.k(dagger.internal.f.a(new o0(w1Var, g1Var, r0Var, 91, 2)), w1Var.o, w1Var.r, w1Var.N, g1Var.X);
        o0 o0Var2 = new o0(w1Var, g1Var, r0Var, 92, 2);
        this.l4 = o0Var2;
        dagger.internal.e eVar2 = w1Var.v;
        v1 v1Var5 = w1Var.w7;
        dagger.internal.e eVar3 = w1Var.x1;
        v1 v1Var6 = w1Var.m3;
        dagger.internal.e eVar4 = w1Var.I5;
        dagger.internal.e eVar5 = w1Var.o;
        dagger.internal.e eVar6 = w1Var.f40459d;
        v1 v1Var7 = w1Var.r;
        dagger.internal.a aVar3 = w1Var.N;
        dagger.internal.e eVar7 = w1Var.t;
        this.m4 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar2, v1Var5, eVar3, v1Var6, eVar4, eVar5, eVar6, v1Var7, v1Var7, aVar3, eVar7, eVar7, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, g1Var.X, o0Var2, w1Var.Y, 1));
        this.n4 = l0.m(g1Var.X, w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d);
        this.o4 = k0.t(w1Var.N);
        this.p4 = k0.z(w1Var.r, w1Var.t);
        this.q4 = n0.f(w1Var, g1Var, r0Var, 94);
        this.r4 = new o0(w1Var, g1Var, r0Var, 93, 2);
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.f40467l, w1Var.N, w1Var.f40466k, w1Var.r, w1Var.f40463h, w1Var.Y, w1Var.f40459d, w1Var.K7, w1Var.L7, w1Var.o, w1Var.f40465j, w1Var.s3, 1));
        this.s4 = cVarA;
        this.t4 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(this.o, (dagger.internal.e) w1Var.r, w1Var.t, (dagger.internal.e) w1Var.N, g1Var.X, (dagger.internal.e) this.p4, (dagger.internal.e) this.r4, cVarA, w1Var.f40466k, (dagger.internal.e) w1Var.Z, w1Var.f40463h, this.w));
        this.u4 = l0.c(w1Var.N, w1Var.Y, w1Var.H7);
        dagger.internal.e eVar8 = w1Var.v;
        v1 v1Var8 = w1Var.w7;
        dagger.internal.e eVar9 = w1Var.x1;
        v1 v1Var9 = w1Var.m3;
        dagger.internal.e eVar10 = w1Var.I5;
        dagger.internal.e eVar11 = w1Var.o;
        dagger.internal.e eVar12 = w1Var.f40459d;
        v1 v1Var10 = w1Var.r;
        dagger.internal.a aVar4 = w1Var.N;
        dagger.internal.e eVar13 = w1Var.t;
        this.v4 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar8, v1Var8, eVar9, v1Var9, eVar10, eVar11, eVar12, v1Var10, v1Var10, aVar4, eVar13, eVar13, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, g1Var.X, this.l4, w1Var.Y, 1));
    }

    public final void n(in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar) {
        w1 w1Var = this.b;
        bVar.f69362c = dagger.internal.b.a(w1Var.L7);
        bVar.f69363d = dagger.internal.b.a(w1Var.K7);
        bVar.f69364e = dagger.internal.b.a(w1Var.E3);
        bVar.f69365f = dagger.internal.b.a(this.f40212c.X);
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
        aVar.b = (dagger.b) this.b2.f27364a;
        in.swiggy.android.widget.griddishfirst.b bVarN = in.swiggy.android.compose.screen.host.o6.n(n0VarA, GridSkuCollectionsSection.class, aVar);
        bVarN.f73057c = (dagger.b) this.d2.f27364a;
        w1 w1Var = this.b;
        bVarN.f73058d = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        bVarN.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        n0VarA.b(GridDishFirstSection.class, bVarN);
        in.swiggy.android.widget.grid.meals.b bVar = new in.swiggy.android.widget.grid.meals.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
        bVar.f72382c = (dagger.b) this.f2.f27364a;
        in.swiggy.android.dovoucher.factory.a aVarV = l0.v(n0VarA, GridMealsSection.class, bVar);
        aVarV.b = (dagger.b) this.h2.f27364a;
        in.swiggy.android.widget.grid.rxcards.similar.a aVarW = l0.w(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.restaurants.a.class, aVarV);
        aVarW.b = (dagger.b) this.i2.f27364a;
        aVarW.f73018c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarW.f73019d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarW.f73020e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        in.swiggy.android.widget.grid.rxcards.favourite.a aVarA = m0.A(n0VarA, GridSimilarRestaurantSection.class, aVarW);
        aVarA.f72949a = (dagger.b) this.k2.f27364a;
        aVarA.b = (dagger.b) this.l2.f27364a;
        aVarA.f72950c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarA.f72951d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarA.f72952e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVarA.f72953f = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        aVarA.f72954g = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVarA.f72955h = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVarA.f72956i = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        aVarA.f72957j = (SharedPreferences) w1Var.f40459d.get();
        in.swiggy.android.dovoucher.factory.a aVarJ = com.swiggy.assure.v1.x0.j(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class, aVarA);
        aVarJ.b = (dagger.b) this.m2.f27364a;
        n0VarA.b(GridGenericDinersoneRestaurantSection.class, aVarJ);
        in.swiggy.android.mvvm.h hVarC = da.c(w1Var);
        o0 o0Var = this.o2;
        n0VarA.b(in.swiggy.android.tejas.commons.instamart.grid.models.a.class, new in.swiggy.android.widget.grid.meals.b(hVarC, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get()));
        n0VarA.b(GridCategoryCollectionSection.class, new in.swiggy.android.widget.instamart.grid.factory.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get()));
        n0VarA.b(CompositeCardSection.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), da.c(w1Var)));
        n0VarA.b(in.swiggy.android.tejas.im.multicategory.models.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), 0));
        g1 g1Var = this.f40212c;
        n0VarA.b(in.swiggy.android.tejas.im.topPicks.c.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), p()));
        n0VarA.b(in.swiggy.android.tejas.im.valuePerception.a.class, new in.swiggy.android.widget.instamart.grid.factory.d((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), w1Var.n0(), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), p()));
        n0VarA.b(in.swiggy.android.tejas.im.prebook.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), 1));
        n0VarA.b(in.swiggy.android.tejas.im.reels.models.b.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.component.reels.c) w1Var.bb.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), (in.swiggy.android.instamart.repository.d) w1Var.cb.get()));
        n0VarA.b(in.swiggy.android.tejas.im.dynamicItemCard.a.class, new in.swiggy.android.widget.grid.rxcards.similar.a(h(), da.c(w1Var), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o0Var.get(), (dagger.b) this.O.f27364a));
        n0VarA.b(in.swiggy.android.feature.home.bookinghud.b.class, new in.swiggy.android.feature.home.bookinghud.e());
        n0VarA.b(DineoutRestaurantSection.class, new in.swiggy.android.dodineoutwidgets.factories.l((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), new in.swiggy.android.web.intentChooser.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())), (in.swiggy.android.apputils.d0) w1Var.l3.get()));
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
        g1 g1Var = this.f40212c;
        in.swiggy.android.widget.multisizemxn.a aVar2 = new in.swiggy.android.widget.multisizemxn.a(kVar, aVar, cVar, (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.mndutils.interfaces.p) g1Var.W.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), p());
        aVar2.s = (io.reactivex.d) this.r.get();
        dagger.internal.e eVar = this.B;
        aVar2.t = (io.reactivex.internal.disposables.a) eVar.get();
        aVar2.u = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
        dagger.internal.e eVar2 = this.w2;
        aVar2.v = (MutableLiveData) eVar2.get();
        aVar2.w = (MutableLiveData) this.I4.get();
        aVar2.x = (in.swiggy.android.mndutils.h) w1Var.q9.get();
        aVar2.y = new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (SharedPreferences) w1Var.f40459d.get());
        dagger.internal.e eVar3 = this.f40217h;
        aVar2.z = (BusinessLine) eVar3.get();
        aVar2.A = (in.swiggy.android.apputils.d0) w1Var.l3.get();
        aVar2.B = (dagger.b) this.O.f27364a;
        dagger.internal.e eVar4 = this.u;
        aVar2.q = (in.swiggy.android.listingkit.handlers.c) eVar4.get();
        aVar2.r = (in.swiggy.android.listingkit.interfaces.v) this.J4.get();
        n0VarA.b(in.swiggy.android.tejas.feature.home.model.staggeredgrid.d.class, aVar2);
        in.swiggy.android.widget.clustercard.j jVar = new in.swiggy.android.widget.clustercard.j((dagger.b) this.S4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get());
        jVar.f69456e = dagger.internal.b.a(w1Var.L7);
        jVar.f69457f = dagger.internal.b.a(w1Var.K7);
        n0VarA.b(ClusterCardContainerEntity.class, jVar);
        in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) this.M4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
        n(bVar);
        n0VarA.b(ItemsCollectionCardEntity.class, bVar);
        in.swiggy.android.feature.progressivebanner.b bVar2 = new in.swiggy.android.feature.progressivebanner.b((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get());
        bVar2.f49873f = (in.swiggy.android.listingkit.handlers.c) eVar4.get();
        n0VarA.b(in.swiggy.android.tejas.feature.home.model.progressivebanner.c.class, bVar2);
        in.swiggy.android.clusterwidget.factory.a aVarX = m0.x(n0VarA, in.swiggy.android.tejas.feature.home.model.progressivebanner.e.class, new in.swiggy.android.feature.progressivebanner.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (io.reactivex.internal.disposables.a) eVar.get(), (io.reactivex.processors.a) w1Var.Y8.get(), (MutableLiveData) eVar2.get()));
        aVarX.f31177a = (dagger.b) this.T4.f27364a;
        aVarX.b = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVarX.f31178c = (IFeatureFlags) w1Var.f40463h.get();
        aVarX.f31179d = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVarX.f31180e = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarX.f31181f = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarX.f31182g = dagger.internal.b.a(this.f40221l);
        aVarX.f31183h = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVarX.f31184i = (BusinessLine) eVar3.get();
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
        bVar3.f49872e = (in.swiggy.android.mndutils.interfaces.p) g1Var.W.get();
        bVar3.f49873f = (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get();
        n0VarA.b(StackedDiscoveryWidgetEntity.class, bVar3);
        in.swiggy.android.widget.inlineFilters.utils.b bVar4 = new in.swiggy.android.widget.inlineFilters.utils.b((dagger.b) this.Z4.f27364a);
        bVar4.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        bVar4.f73570c = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.dodineoutwidgets.factories.a aVarV = n0.v(n0VarA, in.swiggy.android.tejas.instamart.inlineFilters.data.b.class, bVar4);
        aVarV.b = (dagger.b) this.a5.f27364a;
        in.swiggy.android.dodineoutwidgets.factories.a aVarY = m0.y(n0VarA, NudgeListingCardEntity.class, aVarV);
        aVarY.b = (dagger.b) this.A3.f27364a;
        n0VarA.b(BalanceSummaryWidgetEntity.class, aVarY);
        in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a aVar4 = new in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a();
        aVar4.f79388a = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVar4.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVar4.f79389c = (IFeatureFlags) w1Var.f40463h.get();
        aVar4.f79390d = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
        aVar4.f79391e = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        aVar4.f79392f = (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get();
        aVar4.f79394h = (io.reactivex.internal.disposables.a) eVar.get();
        aVar4.f79395i = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVar4.f79396j = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVar4.f79397k = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVar4.f79398l = (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get();
        aVar4.f79399m = (io.reactivex.processors.b) this.q.get();
        aVar4.n = dagger.internal.b.a(w1Var.y9);
        aVar4.o = (in.swiggy.android.mndutils.interfaces.p) g1Var.W.get();
        aVar4.p = (SharedPreferences) w1Var.f40459d.get();
        aVar4.f79393g = (in.swiggy.android.listingkit.handlers.a) this.w.get();
        n0VarA.b(DinersoneRestaurantEntity.class, aVar4);
        n0VarA.b(LabelEntity.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), in.swiggy.android.tejas.feature.trackv3.b.x((String) this.o.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
        n0VarA.b(in.swiggy.android.tejas.feature.listing.collection.model.d.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), dagger.internal.b.a(this.d4), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
        n0VarA.b(in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) g1Var.X.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.handlers.b) this.b5.get()));
        in.swiggy.android.mvvm.services.k kVar2 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        in.swiggy.android.menucommons.datamodel.h1 h1Var = (in.swiggy.android.menucommons.datamodel.h1) g1Var.p1.get();
        dagger.internal.e eVar5 = this.V1;
        n0VarA.b(in.swiggy.android.tejas.feature.menu.restlicense.model.b.class, new in.swiggy.android.widget.list.expandable.cta.factory.a(kVar2, cVar2, h1Var, (in.swiggy.android.menu.impl.a) eVar5.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), dagger.internal.b.a(this.f4)));
        n0VarA.b(in.swiggy.android.tejas.feature.menu.restaddress.model.b.class, new in.swiggy.android.widgetlist.menufooter.factory.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.menu.impl.a) eVar5.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get()));
        return n0VarA.a();
    }

    public final ImmutableMap u() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(8);
        RxWidgetType rxWidgetType = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
        in.swiggy.android.widget.grid.rxcards.items.factories.c cVar = new in.swiggy.android.widget.grid.rxcards.items.factories.c(0);
        r0 r0Var = this.f40213d;
        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar = (in.swiggy.android.widget.grid.rxcards.dependencies.a) r0Var.g2.get();
        aVar.getClass();
        cVar.b = aVar;
        n0VarA.b(rxWidgetType, cVar);
        RxWidgetType rxWidgetType2 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
        in.swiggy.android.widget.grid.rxcards.items.factories.c cVar2 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) r0Var.g2.get();
        aVar2.getClass();
        cVar2.b = aVar2;
        n0VarA.b(rxWidgetType2, cVar2);
        k0.s(n0VarA, RxWidgetType.FAVOURITE_DLS_CHICLET);
        RxWidgetType rxWidgetType3 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
        in.swiggy.android.widget.grid.rxcards.items.factories.c cVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(3);
        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar3 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) r0Var.g2.get();
        aVar3.getClass();
        cVar3.b = aVar3;
        n0VarA.b(rxWidgetType3, cVar3);
        RxWidgetType rxWidgetType4 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
        int i2 = 2;
        in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i2);
        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar4 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) r0Var.g2.get();
        aVar4.getClass();
        cVar4.b = aVar4;
        n0VarA.b(rxWidgetType4, cVar4);
        in.swiggy.android.compose.screen.host.o6.v(n0VarA, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
        RxWidgetType rxWidgetType5 = RxWidgetType.FAVOURITE_ITEM;
        in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(1);
        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar5 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) r0Var.g2.get();
        aVar5.getClass();
        cVar5.b = aVar5;
        n0VarA.b(rxWidgetType5, cVar5);
        return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) r0Var.g2.get(), n0VarA, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i2));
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

    public final in.swiggy.android.widget.compact.item.compose.factory.j w() {
        return new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) this.b.f40463h.get());
    }

    public final in.swiggy.android.widget.grid.rxcards.items.factories.b x() {
        in.swiggy.android.widget.grid.rxcards.items.factories.b bVar = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar = (in.swiggy.android.widget.grid.rxcards.dependencies.a) this.g2.get();
        aVar.getClass();
        bVar.b = aVar;
        return bVar;
    }

    public final in.swiggy.android.widget.grid.rxcards.items.factories.b y() {
        in.swiggy.android.widget.grid.rxcards.items.factories.b bVar = new in.swiggy.android.widget.grid.rxcards.items.factories.b(1);
        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar = (in.swiggy.android.widget.grid.rxcards.dependencies.a) this.g2.get();
        aVar.getClass();
        bVar.b = aVar;
        return bVar;
    }

    public final in.swiggy.android.widget.compact.item.v2.compose.factory.j z() {
        return new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) this.b.f40463h.get());
    }
}
