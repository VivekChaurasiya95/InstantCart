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
import in.swiggy.android.dodigitalmenu.ui.fragment.DoDigitalMenuFragment;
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
import in.swiggy.android.tejas.commons.widgets.model.NudgeListingCardEntity;
import in.swiggy.android.tejas.im.clustercard.data.ClusterCardContainerEntity;
import in.swiggy.android.tejas.im.itemscard.data.ItemsCollectionCardEntity;
import in.swiggy.android.tejas.im.stackedDiscovery.data.StackedDiscoveryWidgetEntity;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;

/* JADX INFO: loaded from: classes4.dex */
public final class g2 implements dagger.android.b {
    public final f2 A;
    public final dagger.internal.e A0;
    public final dagger.internal.c A1;
    public final dagger.internal.c A2;
    public dagger.internal.c A3;
    public dagger.internal.c A4;
    public final dagger.internal.e A5;
    public final f2 B;
    public final dagger.internal.c B2;
    public dagger.internal.c B3;
    public dagger.internal.c B4;
    public final f2 B5;
    public final f2 C;
    public final dagger.internal.e C0;
    public final dagger.internal.c C1;
    public final dagger.internal.c C2;
    public dagger.internal.c C3;
    public dagger.internal.c C4;
    public final dagger.internal.e C5;
    public final dagger.internal.c D;
    public final dagger.internal.c D2;
    public dagger.internal.c D3;
    public dagger.internal.c D4;
    public final f2 E;
    public final dagger.internal.c E2;
    public dagger.internal.c E3;
    public dagger.internal.c E4;
    public final dagger.internal.e F;
    public final dagger.internal.c F2;
    public dagger.internal.c F3;
    public dagger.internal.c F4;
    public final dagger.internal.e G;
    public final dagger.internal.c G2;
    public f2 G3;
    public dagger.internal.c G4;
    public final f2 H;
    public final dagger.internal.c H2;
    public dagger.internal.c H3;
    public dagger.internal.c H4;
    public final f2 I;
    public final dagger.internal.c I2;
    public dagger.internal.c I3;
    public dagger.internal.c I4;
    public final dagger.internal.c J;
    public final dagger.internal.c J2;
    public dagger.internal.e J3;
    public dagger.internal.c J4;
    public final f2 K;
    public final dagger.internal.c K2;
    public dagger.internal.c K3;
    public dagger.internal.c K4;
    public final dagger.internal.c L;
    public final dagger.internal.c L2;
    public dagger.internal.c L3;
    public dagger.internal.c L4;
    public final f2 M;
    public final dagger.internal.c M2;
    public dagger.internal.c M3;
    public dagger.internal.c M4;
    public final dagger.internal.c N;
    public final dagger.internal.c N2;
    public dagger.internal.c N3;
    public dagger.internal.c N4;
    public final dagger.internal.e O;
    public final dagger.internal.c O2;
    public dagger.internal.c O3;
    public dagger.internal.c O4;
    public final dagger.internal.e P;
    public final dagger.internal.c P2;
    public dagger.internal.e P3;
    public dagger.internal.c P4;
    public final dagger.internal.e Q;
    public final dagger.internal.c Q2;
    public dagger.internal.c Q3;
    public dagger.internal.a Q4;
    public final dagger.internal.e R;
    public final dagger.internal.c R2;
    public dagger.internal.e R3;
    public f2 R4;
    public final f2 S;
    public final f2 S2;
    public dagger.internal.e S3;
    public f2 S4;
    public final f2 T;
    public final dagger.internal.e T1;
    public final dagger.internal.c T2;
    public dagger.internal.e T3;
    public dagger.internal.c T4;
    public final f2 U;
    public final dagger.internal.e U1;
    public final dagger.internal.c U2;
    public dagger.internal.c U3;
    public dagger.internal.c U4;
    public final dagger.internal.c V;
    public final dagger.internal.e V1;
    public final dagger.internal.c V2;
    public dagger.internal.c V3;
    public dagger.internal.c V4;
    public final dagger.internal.c W;
    public final dagger.internal.e W1;
    public final dagger.internal.c W2;
    public dagger.internal.c W3;
    public dagger.internal.c W4;
    public final dagger.internal.c X;
    public final dagger.internal.e X1;
    public final dagger.internal.c X2;
    public dagger.internal.c X3;
    public dagger.internal.c X4;
    public final dagger.internal.c Y;
    public final dagger.internal.e Y1;
    public final dagger.internal.c Y2;
    public dagger.internal.c Y3;
    public f2 Y4;
    public final f2 Z;
    public final dagger.internal.c Z1;
    public final dagger.internal.c Z2;
    public dagger.internal.c Z3;
    public dagger.internal.c Z4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoDigitalMenuFragment f39630a;
    public final dagger.internal.c a2;
    public final dagger.internal.c a3;
    public dagger.internal.c a4;
    public dagger.internal.c a5;
    public final w1 b;
    public final dagger.internal.c b2;
    public final dagger.internal.c b3;
    public dagger.internal.c b4;
    public dagger.internal.c b5;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e2 f39631c;
    public final dagger.internal.e c0;
    public final dagger.internal.c c1;
    public final dagger.internal.c c2;
    public final dagger.internal.c c3;
    public dagger.internal.c c4;
    public dagger.internal.c c5;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g2 f39632d = this;
    public final dagger.internal.c d2;
    public final f2 d3;
    public f2 d4;
    public dagger.internal.e d5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f39633e;
    public final dagger.internal.c e1;
    public final dagger.internal.e e2;
    public final dagger.internal.c e3;
    public dagger.internal.e e4;
    public f2 e5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f39634f;
    public final dagger.internal.e f2;
    public final f2 f3;
    public dagger.internal.e f4;
    public dagger.internal.c f5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f39635g;
    public final dagger.internal.c g1;
    public final dagger.internal.e g2;
    public final dagger.internal.c g3;
    public dagger.internal.e g4;
    public dagger.internal.c g5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f39636h;
    public final dagger.internal.c h2;
    public final dagger.internal.c h3;
    public dagger.internal.e h4;
    public dagger.internal.c h5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f39637i;
    public final dagger.internal.c i2;
    public final f2 i3;
    public dagger.internal.e i4;
    public dagger.internal.c i5;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f39638j;
    public final dagger.internal.c j2;
    public final dagger.internal.c j3;
    public dagger.internal.e j4;
    public dagger.internal.c j5;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f39639k;
    public final f2 k2;
    public final dagger.internal.c k3;
    public dagger.internal.c k4;
    public dagger.internal.c k5;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f39640l;
    public final f2 l2;
    public final dagger.internal.c l3;
    public dagger.internal.c l4;
    public dagger.internal.c l5;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f39641m;
    public final dagger.internal.c m2;
    public final dagger.internal.c m3;
    public dagger.internal.c m4;
    public dagger.internal.e m5;
    public final dagger.internal.e n;
    public final f2 n2;
    public final dagger.internal.c n3;
    public dagger.internal.c n4;
    public dagger.internal.c n5;
    public final dagger.internal.e o;
    public final dagger.internal.e o2;
    public final dagger.internal.c o3;
    public dagger.internal.c o4;
    public dagger.internal.c o5;
    public final f2 p;
    public final dagger.internal.c p0;
    public final dagger.internal.c p1;
    public final dagger.internal.e p2;
    public final dagger.internal.c p3;
    public dagger.internal.c p4;
    public dagger.internal.c p5;
    public final f2 q;
    public final dagger.internal.c q2;
    public final dagger.internal.c q3;
    public dagger.internal.c q4;
    public dagger.internal.c q5;
    public final f2 r;
    public final dagger.internal.e r2;
    public final dagger.internal.c r3;
    public dagger.internal.c r4;
    public dagger.internal.e r5;
    public final f2 s;
    public final dagger.internal.c s2;
    public final dagger.internal.c s3;
    public dagger.internal.c s4;
    public dagger.internal.e s5;
    public final dagger.internal.c t;
    public final dagger.internal.c t2;
    public dagger.internal.c t3;
    public dagger.internal.c t4;
    public dagger.internal.e t5;
    public final dagger.internal.e u;
    public final dagger.internal.c u2;
    public dagger.internal.c u3;
    public dagger.internal.c u4;
    public dagger.internal.e u5;
    public final dagger.internal.e v;
    public final dagger.internal.c v2;
    public dagger.internal.c v3;
    public dagger.internal.c v4;
    public dagger.internal.e v5;
    public final f2 w;
    public final dagger.internal.e w2;
    public dagger.internal.c w3;
    public dagger.internal.c w4;
    public dagger.internal.e w5;
    public final f2 x;
    public final f2 x1;
    public final dagger.internal.e x2;
    public f2 x3;
    public dagger.internal.e x4;
    public dagger.internal.e x5;
    public final dagger.internal.a y;
    public final dagger.internal.e y1;
    public final dagger.internal.c y2;
    public f2 y3;
    public dagger.internal.c y4;
    public final dagger.internal.e y5;
    public final f2 z;
    public final dagger.internal.c z2;
    public dagger.internal.c z3;
    public dagger.internal.c z4;
    public final dagger.internal.e z5;

    public g2(w1 w1Var, e2 e2Var, DoDigitalMenuFragment doDigitalMenuFragment) {
        this.b = w1Var;
        this.f39631c = e2Var;
        this.f39630a = doDigitalMenuFragment;
        this.f39633e = m0.q(w1Var, e2Var, this, 1);
        this.f39634f = m0.q(w1Var, e2Var, this, 2);
        this.f39635g = m0.q(w1Var, e2Var, this, 3);
        this.f39636h = m0.q(w1Var, e2Var, this, 6);
        this.f39637i = m0.q(w1Var, e2Var, this, 5);
        this.f39638j = m0.q(w1Var, e2Var, this, 8);
        this.f39639k = m0.q(w1Var, e2Var, this, 7);
        this.f39640l = m0.q(w1Var, e2Var, this, 9);
        this.f39641m = m0.q(w1Var, e2Var, this, 10);
        this.n = m0.q(w1Var, e2Var, this, 11);
        this.o = m0.q(w1Var, e2Var, this, 12);
        f2 f2Var = new f2(w1Var, e2Var, this, 13);
        f2 f2Var2 = new f2(w1Var, e2Var, this, 14);
        this.p = f2Var2;
        f2 f2Var3 = new f2(w1Var, e2Var, this, 15);
        this.q = f2Var3;
        f2 f2Var4 = new f2(w1Var, e2Var, this, 16);
        f2 f2Var5 = new f2(w1Var, e2Var, this, 17);
        this.r = f2Var5;
        f2 f2Var6 = new f2(w1Var, e2Var, this, 18);
        this.s = f2Var6;
        this.t = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(f2Var, f2Var2, w1Var.L7, this.f39637i, f2Var3, w1Var.U7, w1Var.f40465j, f2Var4, f2Var5, f2Var6, this.f39638j, w1Var.W7, w1Var.o9, w1Var.p9, w1Var.f40463h, 1));
        this.u = m0.q(w1Var, e2Var, this, 19);
        this.v = m0.q(w1Var, e2Var, this, 20);
        this.w = new f2(w1Var, e2Var, this, 21);
        this.x = new f2(w1Var, e2Var, this, 22);
        this.y = new dagger.internal.a();
        this.z = new f2(w1Var, e2Var, this, 23);
        this.A = new f2(w1Var, e2Var, this, 25);
        this.B = new f2(w1Var, e2Var, this, 26);
        this.C = new f2(w1Var, e2Var, this, 24);
        this.D = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.K7, w1Var.E3, w1Var.N, this.f39637i, w1Var.I, this.u, 9));
        this.E = new f2(w1Var, e2Var, this, 28);
        this.F = dagger.internal.f.a(new f2(w1Var, e2Var, this, 31));
        this.G = dagger.internal.f.a(new f2(w1Var, e2Var, this, 32));
        this.H = new f2(w1Var, e2Var, this, 30);
        this.I = new f2(w1Var, e2Var, this, 29);
        this.J = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.E, this.f39637i, w1Var.f40463h, w1Var.Ja, this.I, this.f39636h, dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.L7, w1Var.o, w1Var.K7, k0.p(w1Var.r, w1Var.f40467l))), this.C, this.u, 5));
        f2 f2Var7 = new f2(w1Var, e2Var, this, 27);
        f2 f2Var8 = new f2(w1Var, e2Var, this, 33);
        f2 f2Var9 = new f2(w1Var, e2Var, this, 34);
        f2 f2Var10 = new f2(w1Var, e2Var, this, 35);
        f2 f2Var11 = new f2(w1Var, e2Var, this, 36);
        f2 f2Var12 = new f2(w1Var, e2Var, this, 37);
        this.K = f2Var12;
        this.L = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.w, w1Var.N, w1Var.t, this.x, this.y, this.f39637i, this.z, this.t, this.C, f2Var7, this.E, w1Var.E3, w1Var.I, f2Var8, w1Var.Y, w1Var.v, f2Var9, f2Var10, f2Var11, f2Var12, w1Var.f40463h, 2));
        f2 f2Var13 = new f2(w1Var, e2Var, this, 38);
        this.M = f2Var13;
        this.N = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.U7, w1Var.Ka, w1Var.La, f2Var13, this.f39637i, 0));
        this.O = m0.q(w1Var, e2Var, this, 40);
        this.P = m0.q(w1Var, e2Var, this, 41);
        this.Q = m0.q(w1Var, e2Var, this, 42);
        this.R = m0.q(w1Var, e2Var, this, 43);
        this.S = new f2(w1Var, e2Var, this, 39);
        this.T = new f2(w1Var, e2Var, this, 44);
        this.U = new f2(w1Var, e2Var, this, 45);
        this.V = k0.x(w1Var.t);
        this.W = in.swiggy.android.compose.screen.host.o6.i(w1Var.N, w1Var.K7, w1Var.L7);
        this.X = k0.n(w1Var.r, w1Var.f40463h);
        this.Y = in.swiggy.android.compose.screen.host.o6.g(w1Var.N, w1Var.Y, w1Var.K7, w1Var.L7);
        this.Z = new f2(w1Var, e2Var, this, 46);
        dagger.internal.e eVarQ = m0.q(w1Var, e2Var, this, 47);
        this.c0 = eVarQ;
        this.p0 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(w1Var.K7, w1Var.L7, w1Var.E3, w1Var.f40459d, w1Var.La, w1Var.I, this.C, this.T, w1Var.Y, w1Var.H7, w1Var.f40465j, this.U, this.V, this.W, this.X, this.Y, w1Var.t, this.Z, w1Var.f40463h, this.u, eVarQ, 3));
        this.A0 = m0.q(w1Var, e2Var, this, 49);
        this.C0 = m0.q(w1Var, e2Var, this, 48);
        this.c1 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.k(new f2(w1Var, e2Var, this, 50), w1Var.f40463h, 27));
        this.e1 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(w1Var.N, this.f39637i, w1Var.u5, w1Var.s, w1Var.K7, w1Var.L7, w1Var.f40459d, w1Var.l3, this.C0, w1Var.Y, this.c1, k0.a(w1Var.N), w1Var.f40463h, this.c0, 4));
        this.g1 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.l3, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, this.f39637i, w1Var.U7, 2));
        v1 v1Var = w1Var.K7;
        v1 v1Var2 = w1Var.L7;
        this.p1 = m0.f(w1Var.N, this.f39637i, v1Var, v1Var2);
        this.x1 = new f2(w1Var, e2Var, this, 53);
        dagger.internal.e eVarQ2 = m0.q(w1Var, e2Var, this, 54);
        this.y1 = eVarQ2;
        this.A1 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.K7, w1Var.L7, this.x1, eVarQ2, this.f39637i, w1Var.f40459d, w1Var.o, w1Var.N, w1Var.t, w1Var.r, w1Var.l3, this.f39636h, 2));
        this.C1 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.K7, w1Var.L7, this.f39637i, w1Var.N, 4));
        this.T1 = dagger.internal.b.b(new f2(w1Var, e2Var, this, 52));
        this.U1 = m0.q(w1Var, e2Var, this, 57);
        this.V1 = m0.q(w1Var, e2Var, this, 58);
        this.W1 = m0.q(w1Var, e2Var, this, 56);
        this.X1 = m0.q(w1Var, e2Var, this, 59);
        this.Y1 = m0.q(w1Var, e2Var, this, 60);
        this.Z1 = dagger.internal.c.a(dagger.internal.d.a());
        this.a2 = dagger.internal.c.a(dagger.internal.d.a());
        this.b2 = dagger.internal.c.a(dagger.internal.d.a());
        this.c2 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.u5, w1Var.N, w1Var.r, this.f39637i, w1Var.f40463h, this.C0, 17));
        this.d2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.t, w1Var.f40463h, w1Var.r, w1Var.H5, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.s, w1Var.f40467l, w1Var.o, 0));
        this.e2 = m0.q(w1Var, e2Var, this, 62);
        this.f2 = m0.q(w1Var, e2Var, this, 63);
        dagger.internal.e eVarQ3 = m0.q(w1Var, e2Var, this, 61);
        this.g2 = eVarQ3;
        dagger.internal.e eVar = w1Var.t;
        dagger.internal.a aVar = w1Var.N;
        dagger.internal.c cVar = this.d2;
        dagger.internal.e eVar2 = e2Var.F;
        dagger.internal.e eVar3 = this.f39637i;
        v1 v1Var3 = w1Var.r;
        this.h2 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(eVar, aVar, cVar, eVar2, eVar3, v1Var3, e2Var.E, w1Var.f40466k, w1Var.f40459d, w1Var.f40463h, w1Var.H5, v1Var3, w1Var.L7, w1Var.K7, w1Var.s, w1Var.f40467l, this.C0, eVarQ3, 0));
        this.i2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.r, w1Var.t, this.e2, w1Var.f40459d, w1Var.N, w1Var.f40467l, w1Var.s, w1Var.f40463h, w1Var.o, 0));
        this.j2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(w1Var.r, w1Var.t, w1Var.p0, w1Var.N, this.V1, 8));
        f2 f2Var14 = new f2(w1Var, e2Var, this, 64);
        f2 f2Var15 = new f2(w1Var, e2Var, this, 65);
        this.k2 = f2Var15;
        this.l2 = new f2(w1Var, e2Var, this, 67);
        this.m2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.f39637i, this.V1, f2Var14, f2Var15, w1Var.I5, w1Var.f40463h, w1Var.K7, w1Var.L7, w1Var.f40467l, w1Var.s, new f2(w1Var, e2Var, this, 66), w1Var.s3, this.C0, this.u, this.g2, 0));
        this.n2 = new f2(w1Var, e2Var, this, 68);
        this.o2 = m0.q(w1Var, e2Var, this, 69);
        dagger.internal.e eVarQ4 = m0.q(w1Var, e2Var, this, 70);
        this.p2 = eVarQ4;
        this.q2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.r, w1Var.t, w1Var.f40459d, w1Var.H5, w1Var.N, w1Var.u5, w1Var.o, w1Var.f40466k, this.e2, this.n2, this.o2, this.C0, eVarQ4, 0));
        this.r2 = m0.q(w1Var, e2Var, this, 72);
        this.s2 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.f39639k, this.z, e2Var.G, this.u, w1Var.L9, 12));
        this.t2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.f39639k, this.z, e2Var.G, this.u, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.C0, this.c0, 2));
        this.u2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.e0(this.f39639k, this.z, e2Var.G, this.u, w1Var.K7, w1Var.l3, w1Var.L9, w1Var.Oa, w1Var.Pa, w1Var.U7, w1Var.W7, w1Var.La, w1Var.Ka, this.C0, this.c0, 2));
        this.v2 = dagger.internal.c.a(dagger.internal.d.a());
        this.w2 = m0.q(w1Var, e2Var, this, 73);
        this.x2 = m0.q(w1Var, e2Var, this, 74);
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.l3, w1Var.K7, w1Var.L7, w1Var.N, w1Var.r, w1Var.U7, 11));
        this.y2 = cVarA;
        this.z2 = k0.h(in.swiggy.android.compose.screen.host.o6.k(cVarA, w1Var.N, w1Var.f40459d, this.f39637i), w1Var.r);
        dagger.internal.c cVarA2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.n2, this.C0, this.f39637i, w1Var.Q, 2));
        this.A2 = cVarA2;
        this.B2 = k0.f(cVarA2);
        this.C2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.w, this.t, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, this.f39637i, w1Var.l3, this.C0, 3));
        this.D2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.w, this.t, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, this.f39637i, w1Var.l3, this.C0, 3));
        dagger.internal.c cVarA3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.w, this.t, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, this.f39637i, w1Var.l3, this.C0, 3));
        this.E2 = cVarA3;
        this.F2 = in.swiggy.android.compose.screen.host.o6.j(l0.r(w1Var.l3, w1Var.N, this.C2, this.D2, cVarA3));
        this.G2 = l0.j(w1Var.t);
        this.H2 = l0.p(w1Var.G5);
        this.I2 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.f39639k, w1Var.U7, w1Var.Ra, w1Var.f40463h, w1Var.r, w1Var.W7, w1Var.Sa, w1Var.K7, w1Var.L7, this.u, 2));
        dagger.internal.c cVarA4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, this.M, this.f39639k, w1Var.f40465j, w1Var.Sa, w1Var.f40463h, 15));
        this.J2 = cVarA4;
        this.K2 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(w1Var.N, w1Var.r, w1Var.f40465j, w1Var.f40459d, w1Var.f40466k, this.I2, cVarA4, new f2(w1Var, e2Var, this, 75), w1Var.Ra, w1Var.f40463h));
        this.L2 = k0.o(w1Var.l3, this.f39638j, w1Var.s9, w1Var.n9);
        dagger.internal.c cVarI = k0.i(w1Var.m7);
        this.M2 = cVarI;
        this.N2 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.l3, this.w, this.I2, this.J2, this.L2, this.t, w1Var.K7, this.f39636h, w1Var.L7, cVarI, w1Var.s3));
        this.O2 = dagger.internal.c.a(dagger.internal.d.a());
        this.P2 = l0.h(k0.y(w1Var.s9, w1Var.n9, w1Var.l3), this.f39638j);
        this.Q2 = k0.g(k0.j(w1Var.s9, w1Var.n9, w1Var.l3), this.f39638j);
        this.R2 = l0.A(this.u);
        this.S2 = new f2(w1Var, e2Var, this, 76);
        this.T2 = l0.o(this.f39637i, w1Var.r, w1Var.N, this.e2, this.g2);
        dagger.internal.e eVarQ5 = m0.q(w1Var, e2Var, this, 77);
        v1 v1Var4 = w1Var.r;
        f2 f2Var16 = this.S2;
        dagger.internal.e eVar4 = w1Var.t;
        dagger.internal.e eVar5 = w1Var.r9;
        dagger.internal.e eVar6 = this.f39640l;
        dagger.internal.c cVarA5 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(v1Var4, f2Var16, eVar4, eVar5, eVar6, w1Var.o, this.f39637i, eVar6, this.T2, e2Var.E, eVarQ5, w1Var.N, w1Var.j9, this.C0, 1));
        this.U2 = cVarA5;
        this.V2 = k0.C(cVarA5);
        dagger.internal.c cVarA6 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.t, w1Var.r, w1Var.f40459d, w1Var.Y, w1Var.f40467l, m0.q(w1Var, e2Var, this, 78), this.f2, 8));
        this.W2 = cVarA6;
        this.X2 = k0.w(cVarA6);
        this.Y2 = k0.b(w1Var.N, l0.k(w1Var.f40463h, l0.u(w1Var.K7, w1Var.L7, w1Var.r, w1Var.N)), this.u);
        this.Z2 = l0.i(in.swiggy.android.compose.screen.host.o6.A(dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.N, w1Var.r, w1Var.t, this.B, w1Var.Fa, w1Var.Va, m0.h(w1Var.K7, w1Var.y9, w1Var.L7, w1Var.r, w1Var.f40459d), e2Var.J))), w1Var.K7, w1Var.L7, w1Var.N);
        this.a3 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, this.f39637i, w1Var.o, w1Var.l3, 1));
        this.b3 = l0.g(this.a3, dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(w1Var.r, w1Var.ub, w1Var.qb, w1Var.N, w1Var.Q, w1Var.K7, w1Var.L7, w1Var.t, this.f39637i, w1Var.o, w1Var.l3, 0)));
        this.c3 = dagger.internal.c.a(new in.swiggy.android.widget.griddishfirst.f(w1Var.L9, w1Var.r, w1Var.f40463h, w1Var.L7, w1Var.K7, e2Var.E, w1Var.o, this.f39637i, this.f39640l, w1Var.f40466k, w1Var.f40459d, w1Var.u5, w1Var.f40467l, w1Var.s, this.e2, w1Var.s3, this.V, new f2(w1Var, e2Var, this, 80), new f2(w1Var, e2Var, this, 81), this.k2, this.l2, this.p, this.s, this.q, w1Var.f40465j, this.r, w1Var.o9, w1Var.p9, w1Var.H5, e2Var.F, this.g2, this.u, this.C0, new f2(w1Var, e2Var, this, 82)));
        f2 f2Var17 = new f2(w1Var, e2Var, this, 83);
        this.d3 = f2Var17;
        this.e3 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.l3, f2Var17, this.V, e2Var.F, 1));
        this.f3 = new f2(w1Var, e2Var, this, 85);
        this.g3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.t, w1Var.r, w1Var.N, this.f39637i, w1Var.f40466k, w1Var.f40459d, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.V, new f2(w1Var, e2Var, this, 84), 5));
        this.h3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(w1Var.f40466k, w1Var.f40459d, w1Var.t, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.f40463h, this.V, new f2(w1Var, e2Var, this, 86), 6));
        dagger.internal.c cVar2 = m6.f40001a;
        f2 f2Var18 = new f2(w1Var, e2Var, this, 87);
        this.i3 = f2Var18;
        this.j3 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(w1Var.t, w1Var.r, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.G7, w1Var.Z, w1Var.K7, w1Var.L7, this.f39637i, this.f39640l, w1Var.f40463h, this.V, w1Var.s3, w1Var.f40465j, this.f3, cVar2, f2Var18, 6));
        this.k3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.j0(this.n2, w1Var.o, this.f39637i, w1Var.r9, this.f39640l, this.f3, this.V, w1Var.f40463h, this.i3, e2Var.G, 4));
        this.l3 = dagger.internal.c.a(new in.swiggy.android.accounts.viewmodel.n(w1Var.t, w1Var.y9, w1Var.f40463h, this.n2, w1Var.o, this.f39637i, this.f39640l, w1Var.K7, w1Var.L7, w1Var.x9, w1Var.r, w1Var.N, w1Var.Q, w1Var.f40459d, this.f39636h, this.V, this.f39638j, w1Var.ab, this.C0, new f2(w1Var, e2Var, this, 88), 3));
        this.m3 = dagger.internal.c.a(new in.swiggy.android.mxn.grid.basevm.g(this.z2, this.B2, this.F2, this.G2, this.H2, this.K2, this.N2, this.O2, this.P2, this.Q2, this.R2, this.V2, w1Var.f40459d, w1Var.f40465j, w1Var.Z, w1Var.K7, w1Var.L7, w1Var.Ta, w1Var.f40466k, this.X2, w1Var.E3, this.Y2, this.Z2, this.f39637i, w1Var.I, w1Var.f40463h, this.M2, new f2(w1Var, e2Var, this, 79), w1Var.l3, this.u, w1Var.H7));
        dagger.internal.c cVarH = com.swiggy.assure.v1.x0.h(this.f39639k);
        this.n3 = cVarH;
        this.o3 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(w1Var.G5, w1Var.N, w1Var.Qa, w1Var.s, w1Var.f40467l, w1Var.u5, this.f39640l, this.s2, this.f39637i, this.f39636h, this.m3, cVarH, w1Var.f40463h, w1Var.r, w1Var.t));
        this.p3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(this.f39639k, this.z, e2Var.G, this.u, w1Var.L9, 12));
        this.q3 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(this.m3, dagger.internal.c.a(dagger.internal.d.a()), w1Var.q9, w1Var.U7, w1Var.f40463h, w1Var.W7, w1Var.L7, w1Var.K7, w1Var.f40467l, w1Var.La, w1Var.s, w1Var.Qa, w1Var.s3, w1Var.f40465j, this.K, this.U, w1Var.Y, this.z, this.u, this.c0, e2Var.G, 1));
        this.r3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, this.x, w1Var.N, w1Var.r, this.f39637i, w1Var.H7, w1Var.K7, w1Var.Ca, w1Var.f40463h, this.C, w1Var.I, w1Var.La, this.u, 1));
        this.s3 = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.w(w1Var.E3, w1Var.K7, w1Var.N, this.f39637i, w1Var.I, w1Var.Y, w1Var.La, w1Var.t, this.C, this.x, new f2(w1Var, e2Var, this, 89), this.u, this.c0, 2));
        w1 w1Var2 = this.b;
        dagger.internal.a aVar2 = w1Var2.N;
        v1 v1Var5 = w1Var2.r;
        this.t3 = in.swiggy.android.compose.screen.host.o6.e(aVar2, this.t, this.c0, this.u, v1Var5);
        this.u3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var2.K7, w1Var2.t, this.f39637i, w1Var2.E3, w1Var2.I, w1Var2.N, w1Var2.H7, this.C, this.x, w1Var2.f40463h, this.u, this.c0, 3));
        v1 v1Var6 = w1Var2.K7;
        this.v3 = com.swiggy.assure.v1.x0.f(w1Var2.N, w1Var2.t, w1Var2.H7, v1Var6);
        v1 v1Var7 = w1Var2.K7;
        this.w3 = in.swiggy.android.compose.screen.host.o6.f(w1Var2.N, w1Var2.t, this.f39637i, v1Var7, w1Var2.r);
        e2 e2Var2 = this.f39631c;
        g2 g2Var = this.f39632d;
        f2 f2Var19 = new f2(w1Var2, e2Var2, g2Var, 90);
        this.x3 = f2Var19;
        f2 f2Var20 = new f2(w1Var2, e2Var2, g2Var, 91);
        this.y3 = f2Var20;
        this.z3 = com.swiggy.assure.v1.x0.g(dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(f2Var19, f2Var20, w1Var2.r, 18)), w1Var2.r);
        this.A3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(this.x3, this.y3, w1Var2.N, 17));
        this.B3 = in.swiggy.android.compose.screen.host.o6.d(w1Var2.N);
        this.C3 = in.swiggy.android.compose.screen.host.o6.l(this.f39637i);
        this.D3 = in.swiggy.android.compose.screen.host.o6.l(this.f39637i);
        this.E3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var2.u5, this.f39636h, w1Var2.N, w1Var2.K7, w1Var2.L7, w1Var2.r, 8));
        this.F3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var2.u5, this.f39636h, w1Var2.N, w1Var2.K7, w1Var2.L7, w1Var2.r, 8));
        this.G3 = new f2(w1Var2, e2Var2, g2Var, 92);
        this.H3 = dagger.internal.c.a(dagger.internal.d.a());
        this.I3 = com.swiggy.assure.v1.x0.i(w1Var2.r, w1Var2.N, this.u);
        this.J3 = m0.q(w1Var2, e2Var2, g2Var, 71);
        this.K3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(this.f39637i, w1Var2.N, w1Var2.t, 22));
        this.L3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var2.r, w1Var2.f40466k, w1Var2.t, this.f2, w1Var2.N, this.V1, this.C0, 6));
        this.M3 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.c(w1Var2.N, w1Var2.r, w1Var2.t, w1Var2.f40467l, this.C0, 7));
        this.N3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var2.t, w1Var2.K7, w1Var2.L7, w1Var2.N, w1Var2.R8, this.f39637i, 5));
        this.O3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(w1Var2.K7, w1Var2.L7, w1Var2.N, 21));
        this.P3 = dagger.internal.b.b(new f2(w1Var2, e2Var2, g2Var, 55));
        m();
        j();
        k();
        l();
        this.y5 = dagger.internal.b.b(new f2(w1Var, e2Var, this, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU));
        this.z5 = m0.q(w1Var, e2Var, this, 118);
        this.A5 = m0.q(w1Var, e2Var, this, 117);
        this.B5 = new f2(w1Var, e2Var, this, 0);
        this.C5 = m0.q(w1Var, e2Var, this, 124);
    }

    public static void a(g2 g2Var, in.swiggy.android.dodigitalmenu.viewmodel.e0 e0Var) {
        w1 w1Var = g2Var.b;
        e0Var.r = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        e0Var.s = (in.swiggy.android.listingkit.interfaces.k) g2Var.f39637i.get();
        e0Var.t = (in.swiggy.android.mndutils.interfaces.p) g2Var.f39636h.get();
        e2 e2Var = g2Var.f39631c;
        e0Var.u = (in.swiggy.android.dodigitalmenu.viewmodel.m) e2Var.v.get();
        e0Var.v = (in.swiggy.android.docart.cart.d) e2Var.y.get();
        e0Var.w = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        e0Var.x = new in.swiggy.android.doutils.viewmodels.a();
        e0Var.y = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        e0Var.z = (IFeatureFlags) w1Var.f40463h.get();
        e0Var.A = (in.swiggy.android.apputils.f) w1Var.H5.get();
        e0Var.B = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        e0Var.C = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        e0Var.D = (in.swiggy.android.dodigitalmenu.curation.f) g2Var.A5.get();
        e0Var.E = (in.swiggy.android.dodigitalmenu.curation.r) g2Var.z5.get();
        e0Var.F = (in.swiggy.android.dodigitalmenu.mapper.c) w1Var.Ub.get();
        e0Var.G = (in.swiggy.android.dodigitalmenu.delegates.a) g2Var.A0.get();
        e0Var.e3 = dagger.internal.b.a(g2Var.Q4);
        e0Var.f3 = dagger.internal.b.a(g2Var.S4);
        e0Var.g3 = (in.swiggy.android.menucommons.datamodel.h1) g2Var.V1.get();
    }

    public final in.swiggy.android.discovery.navigation.a b() {
        return new in.swiggy.android.discovery.navigation.a((in.swiggy.android.mndutils.interfaces.p) this.f39636h.get());
    }

    public final in.swiggy.android.dodigitalmenu.usecase.f c() {
        e2 e2Var = this.f39631c;
        return new in.swiggy.android.dodigitalmenu.usecase.f(e2Var.a(), (dagger.b) this.h2.f27364a, (in.swiggy.android.dodigitalmenu.crosssell.b) e2Var.K.get(), dagger.internal.b.a(this.Q4), (in.swiggy.android.menucommons.datamodel.h1) this.V1.get(), (BusinessLine) this.o.get(), (in.swiggy.android.docart.cart.d) e2Var.y.get(), (in.swiggy.android.analytics.interfaces.a) this.b.N.get());
    }

    public final in.swiggy.android.dodigitalmenu.mapper.e d() {
        return new in.swiggy.android.dodigitalmenu.mapper.e((in.swiggy.android.viewmodelfactoryutils.l) this.Q4.get(), (in.swiggy.android.listingkit.widgets.c) this.y.get(), (in.swiggy.android.menucommons.datamodel.h1) this.V1.get(), (in.swiggy.android.menucommons.intefaces.c) this.s5.get(), (BusinessLine) this.o.get(), (in.swiggy.android.dodigitalmenu.mapper.c) this.b.Ub.get(), (dagger.b) this.N3.f27364a);
    }

    public final in.swiggy.android.dodineoutwidgets.factories.b e() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dodineoutwidgets.factories.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f39637i.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), new in.swiggy.android.web.intentChooser.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())), (String) this.f39635g.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get());
    }

    public final in.swiggy.android.dodineoutwidgets.factories.p f() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dodineoutwidgets.factories.p((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) this.f39637i.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), new in.swiggy.android.web.intentChooser.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())));
    }

    public final in.swiggy.android.viewmodelfactories.c g() {
        in.swiggy.android.listingkit.interfaces.e eVar = (in.swiggy.android.listingkit.interfaces.e) this.X1.get();
        in.swiggy.android.listingkit.interfaces.e eVar2 = (in.swiggy.android.listingkit.interfaces.e) this.Y1.get();
        dagger.b bVar = (dagger.b) this.Z1.f27364a;
        dagger.b bVar2 = (dagger.b) this.a2.f27364a;
        dagger.b bVar3 = (dagger.b) this.b2.f27364a;
        dagger.b bVar4 = (dagger.b) this.c2.f27364a;
        dagger.b bVar5 = (dagger.b) this.h2.f27364a;
        io.reactivex.internal.disposables.a aVar = (io.reactivex.internal.disposables.a) this.f39640l.get();
        dagger.b bVar6 = (dagger.b) this.i2.f27364a;
        dagger.b bVar7 = (dagger.b) this.j2.f27364a;
        dagger.b bVar8 = (dagger.b) this.m2.f27364a;
        dagger.b bVar9 = (dagger.b) this.q2.f27364a;
        ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) this.f39631c.E.get();
        w1 w1Var = this.b;
        in.swiggy.android.viewmodelfactories.c cVar = new in.swiggy.android.viewmodelfactories.c(eVar, eVar2, bVar, bVar2, bVar3, bVar4, bVar5, aVar, bVar6, bVar7, bVar8, bVar9, iCartServiceProvider, (IFeatureFlags) w1Var.f40463h.get());
        dagger.internal.b.a(w1Var.l3);
        return cVar;
    }

    public final in.swiggy.android.dynamicwidget.common.theme.d h() {
        w1 w1Var = this.b;
        return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
    }

    public final in.swiggy.android.dodigitalmenu.usecase.l i() {
        return new in.swiggy.android.dodigitalmenu.usecase.l(this.f39631c.a());
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        DoDigitalMenuFragment doDigitalMenuFragment = (DoDigitalMenuFragment) obj;
        e2 e2Var = this.f39631c;
        doDigitalMenuFragment.O = (dagger.android.c) e2Var.f39522k.get();
        doDigitalMenuFragment.Q = this.B5;
        w1 w1Var = this.b;
        doDigitalMenuFragment.X = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        doDigitalMenuFragment.Y = dagger.internal.b.a(w1Var.E2);
        doDigitalMenuFragment.V1 = e2Var.n;
        doDigitalMenuFragment.W1 = (in.swiggy.android.dodigitalmenu.navigator.d) this.t5.get();
        doDigitalMenuFragment.X1 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
        doDigitalMenuFragment.Y1 = (in.swiggy.android.discovery.services.a) this.C5.get();
        doDigitalMenuFragment.Z1 = (in.swiggy.android.dish.impl.a) this.e2.get();
        doDigitalMenuFragment.a2 = (in.swiggy.android.menu.impl.a) this.f2.get();
        doDigitalMenuFragment.c2 = dagger.internal.b.a(w1Var.R8);
        doDigitalMenuFragment.f2 = (in.swiggy.android.cartkit.interfaces.a) e2Var.F.get();
        doDigitalMenuFragment.b2 = (in.swiggy.android.dish.impl.c) this.p2.get();
    }

    public final void j() {
        w1 w1Var = this.b;
        e2 e2Var = this.f39631c;
        g2 g2Var = this.f39632d;
        this.j4 = dagger.internal.b.b(new f2(w1Var, e2Var, g2Var, PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE));
        this.k4 = m0.d(w1Var.N, w1Var.t, m0.q(w1Var, e2Var, g2Var, PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE), w1Var.r);
        this.l4 = dagger.internal.c.a(dagger.internal.d.a());
        this.m4 = k0.e(w1Var.N, w1Var.r, w1Var.f40463h);
        this.n4 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.r, w1Var.K7, w1Var.L7, this.f39637i, w1Var.N, w1Var.t, this.y1, w1Var.l3, 3));
        this.o4 = k0.c(w1Var.N, w1Var.t);
        this.p4 = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.q4 = l0.q(w1Var.r, w1Var.N);
        this.r4 = in.swiggy.android.compose.screen.host.o6.z(w1Var.N, w1Var.r, w1Var.t);
        this.s4 = k0.l(w1Var.r, w1Var.N);
        this.t4 = k0.m(w1Var.r, w1Var.N, w1Var.t);
        this.u4 = l0.s(w1Var.r, w1Var.N, w1Var.K7, w1Var.L7);
        this.v4 = m0.g(w1Var.N, w1Var.r, w1Var.u5);
        this.w4 = l0.z(w1Var.N, w1Var.r);
        this.x4 = m0.q(w1Var, e2Var, g2Var, PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE);
        dagger.internal.c cVarV = k0.v(w1Var.N, w1Var.r);
        this.y4 = cVarV;
        dagger.internal.c cVar = this.p4;
        dagger.internal.c cVar2 = this.q4;
        dagger.internal.c cVar3 = this.r4;
        dagger.internal.c cVar4 = this.s4;
        dagger.internal.c cVar5 = this.t4;
        dagger.internal.c cVar6 = this.u4;
        dagger.internal.c cVar7 = this.v4;
        dagger.internal.c cVar8 = this.w4;
        v1 v1Var = w1Var.r;
        dagger.internal.e eVar = w1Var.f40459d;
        dagger.internal.a aVar = w1Var.N;
        v1 v1Var2 = w1Var.K7;
        v1 v1Var3 = w1Var.L7;
        dagger.internal.e eVar2 = w1Var.g3;
        dagger.internal.e eVar3 = w1Var.s3;
        dagger.internal.e eVar4 = w1Var.f40463h;
        this.z4 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, v1Var, eVar, aVar, v1Var2, v1Var3, eVar2, eVar3, eVar4, this.u, this.x4, this.f39641m, cVarV, w1Var.G7, eVar4, w1Var.f40467l));
        dagger.internal.c cVar9 = this.p4;
        dagger.internal.c cVar10 = this.q4;
        dagger.internal.c cVar11 = this.r4;
        dagger.internal.c cVar12 = this.s4;
        dagger.internal.c cVar13 = this.t4;
        dagger.internal.c cVar14 = this.u4;
        dagger.internal.c cVar15 = this.v4;
        dagger.internal.c cVar16 = this.w4;
        v1 v1Var4 = w1Var.r;
        dagger.internal.e eVar5 = w1Var.f40459d;
        dagger.internal.a aVar2 = w1Var.N;
        v1 v1Var5 = w1Var.K7;
        v1 v1Var6 = w1Var.L7;
        dagger.internal.e eVar6 = w1Var.g3;
        dagger.internal.e eVar7 = w1Var.s3;
        dagger.internal.e eVar8 = w1Var.f40463h;
        this.A4 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar9, cVar10, cVar11, cVar12, cVar13, cVar14, cVar15, cVar16, v1Var4, eVar5, aVar2, v1Var5, v1Var6, eVar6, eVar7, eVar8, this.x4, this.f39641m, this.y4, w1Var.G7, eVar8, w1Var.f40467l, aVar2, 0));
        dagger.internal.c cVar17 = this.p4;
        dagger.internal.c cVar18 = this.q4;
        dagger.internal.c cVar19 = this.r4;
        dagger.internal.c cVar20 = this.s4;
        dagger.internal.c cVar21 = this.t4;
        dagger.internal.c cVar22 = this.u4;
        dagger.internal.c cVar23 = this.v4;
        dagger.internal.c cVar24 = this.w4;
        v1 v1Var7 = w1Var.r;
        dagger.internal.e eVar9 = w1Var.f40459d;
        dagger.internal.a aVar3 = w1Var.N;
        v1 v1Var8 = w1Var.K7;
        v1 v1Var9 = w1Var.L7;
        dagger.internal.e eVar10 = w1Var.g3;
        dagger.internal.e eVar11 = w1Var.s3;
        dagger.internal.e eVar12 = w1Var.f40463h;
        this.B4 = dagger.internal.c.a(new in.swiggy.android.discovery.viewmodels.s(cVar17, cVar18, cVar19, cVar20, cVar21, cVar22, cVar23, cVar24, v1Var7, eVar9, aVar3, v1Var8, v1Var9, eVar10, eVar11, eVar12, this.x4, this.f39641m, this.y4, w1Var.G7, eVar12, w1Var.f40467l, aVar3, 1));
        v1 v1Var10 = w1Var.r;
        dagger.internal.e eVar13 = w1Var.t;
        v1 v1Var11 = w1Var.l3;
        dagger.internal.e eVar14 = this.C0;
        this.C4 = l0.n(eVar13, eVar14, v1Var10, v1Var11);
        this.D4 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(this.p4, this.q4, this.r4, this.s4, this.t4, this.u4, this.v4, this.w4, w1Var.r, w1Var.f40459d, w1Var.N, w1Var.K7, w1Var.L7, w1Var.g3, w1Var.s3, w1Var.f40463h, this.u, this.x4, 1));
        this.E4 = l0.l(w1Var.t, eVar14, w1Var.r);
        dagger.internal.a aVar4 = w1Var.N;
        dagger.internal.e eVar15 = this.f39639k;
        dagger.internal.e eVar16 = this.f39637i;
        this.F4 = m0.c(aVar4, eVar16, eVar15);
        this.G4 = k0.u(w1Var.N, eVar16);
    }

    public final void k() {
        w1 w1Var = this.b;
        v1 v1Var = w1Var.u5;
        dagger.internal.a aVar = w1Var.N;
        v1 v1Var2 = w1Var.r;
        dagger.internal.e eVar = this.f39637i;
        this.H4 = l0.e(aVar, eVar, v1Var, v1Var2);
        this.I4 = l0.e(w1Var.N, eVar, w1Var.u5, w1Var.r);
        this.J4 = in.swiggy.android.compose.screen.host.o6.h(w1Var.N, w1Var.r, eVar);
        this.K4 = l0.f(w1Var.N, w1Var.r);
        this.L4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.r, this.f39639k, this.f39637i, this.f39640l, 4));
        this.M4 = k0.d(w1Var.N, w1Var.t, w1Var.u5, w1Var.r);
        this.N4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, w1Var.t, w1Var.f40460e, w1Var.r, w1Var.U7, this.f39637i, 12));
        this.O4 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.n2, this.C0, 5));
        this.P4 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.v(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.n2, this.C0, 5));
        dagger.internal.a aVar2 = new dagger.internal.a();
        this.Q4 = aVar2;
        e2 e2Var = this.f39631c;
        g2 g2Var = this.f39632d;
        this.R4 = new f2(w1Var, e2Var, g2Var, 109);
        f2 f2Var = new f2(w1Var, e2Var, g2Var, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE);
        this.S4 = f2Var;
        this.T4 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(w1Var.l3, w1Var.r, w1Var.t, w1Var.u5, w1Var.N, w1Var.f40463h, this.n2, this.C0, w1Var.K7, aVar2, w1Var.H7, f2Var));
        this.U4 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.r, w1Var.t, w1Var.u5, w1Var.N, this.f39637i, w1Var.f40463h, 18));
        v1 v1Var3 = w1Var.r;
        this.V4 = m0.e(w1Var.N, w1Var.t, eVar, v1Var3, w1Var.u5);
        v1 v1Var4 = w1Var.r;
        this.W4 = l0.d(w1Var.N, w1Var.t, eVar, v1Var4, w1Var.u5);
        this.X4 = k0.k(dagger.internal.f.a(new f2(w1Var, e2Var, g2Var, 110)), w1Var.o, w1Var.r, w1Var.N, eVar);
        f2 f2Var2 = new f2(w1Var, e2Var, g2Var, 111);
        this.Y4 = f2Var2;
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
        this.Z4 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar2, v1Var5, eVar3, v1Var6, eVar4, eVar5, eVar6, v1Var7, v1Var7, aVar3, eVar7, eVar7, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, this.f39637i, f2Var2, w1Var.Y, 1));
        this.a5 = l0.m(eVar, w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d);
        this.b5 = k0.t(w1Var.N);
        this.c5 = k0.z(w1Var.r, w1Var.t);
        this.d5 = m0.q(w1Var, e2Var, g2Var, 113);
    }

    public final void l() {
        w1 w1Var = this.b;
        e2 e2Var = this.f39631c;
        g2 g2Var = this.f39632d;
        this.e5 = new f2(w1Var, e2Var, g2Var, 112);
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.n(w1Var.f40467l, w1Var.N, w1Var.f40466k, w1Var.r, w1Var.f40463h, w1Var.Y, w1Var.f40459d, w1Var.K7, w1Var.L7, w1Var.o, w1Var.f40465j, w1Var.s3, 1));
        this.f5 = dagger.internal.c.a(new in.swiggy.android.irctc.header.c(this.f39635g, (dagger.internal.e) w1Var.r, w1Var.t, (dagger.internal.e) w1Var.N, this.f39637i, (dagger.internal.e) this.c5, (dagger.internal.e) this.e5, cVarA, w1Var.f40466k, (dagger.internal.e) w1Var.Z, w1Var.f40463h, this.C0));
        this.g5 = l0.c(w1Var.N, w1Var.Y, w1Var.H7);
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
        this.h5 = dagger.internal.c.a(new in.swiggy.android.feature.collection.d(eVar, v1Var, eVar2, v1Var2, eVar3, eVar4, eVar5, v1Var3, v1Var3, aVar, eVar6, eVar6, w1Var.f40466k, w1Var.Q, w1Var.f40465j, w1Var.u5, this.f39637i, this.Y4, w1Var.Y, 1));
        dagger.internal.c cVarT = l0.t(w1Var.L7, w1Var.K7, e2Var.E);
        dagger.internal.a aVar2 = w1Var.N;
        this.i5 = dagger.internal.c.a(new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.e(aVar2, this.f39637i, this.t, this.d3, cVarT, this.Q4, w1Var.s9, w1Var.f40466k, w1Var.f40465j, w1Var.l3, this.f39640l, w1Var.u5, aVar2, w1Var.t9, w1Var.f40459d));
        dagger.internal.a aVar3 = w1Var.N;
        dagger.internal.e eVar7 = this.f39637i;
        this.j5 = l0.b(aVar3, eVar7);
        this.k5 = m0.b(w1Var.N, eVar7);
        this.l5 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(w1Var.N, this.y1, this.f39637i, w1Var.f40459d, w1Var.t, w1Var.r, 6));
        this.m5 = dagger.internal.b.b(new f2(w1Var, e2Var, g2Var, 101));
        this.n5 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.p(eVar7, w1Var.N, w1Var.r, 29));
        this.o5 = dagger.internal.c.a(new in.swiggy.android.viewmodels.i(w1Var.K7, w1Var.L7, this.f39637i, w1Var.N, 3));
        this.p5 = dagger.internal.c.a(new in.swiggy.android.dovoucher.viewmodels.g(this.g1, w1Var.Q, w1Var.L7, w1Var.K7, this.f39637i, w1Var.N, w1Var.t, w1Var.u5, w1Var.r, w1Var.s, w1Var.f40465j, 3));
        this.q5 = dagger.internal.c.a(new in.swiggy.android.dash.timeline.list.viewModel.h(w1Var.K7, w1Var.L7, w1Var.t, w1Var.r, w1Var.f40459d, this.Q4, this.z, 7));
        dagger.internal.a.a(this.Q4, dagger.internal.b.b(new f2(w1Var, e2Var, g2Var, 51)));
        this.r5 = m0.q(w1Var, e2Var, g2Var, Ed448PrivateKeyParameters.SIGNATURE_SIZE);
        dagger.internal.a.a(this.y, dagger.internal.b.b(new f2(w1Var, e2Var, g2Var, 4)));
        this.s5 = m0.q(w1Var, e2Var, g2Var, 115);
        this.t5 = m0.q(w1Var, e2Var, g2Var, 116);
        this.u5 = m0.q(w1Var, e2Var, g2Var, 119);
        this.v5 = m0.q(w1Var, e2Var, g2Var, 121);
        this.w5 = m0.q(w1Var, e2Var, g2Var, 120);
        this.x5 = m0.q(w1Var, e2Var, g2Var, ModuleDescriptor.MODULE_VERSION);
    }

    public final void m() {
        w1 w1Var = this.b;
        this.Q3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.r, w1Var.t, w1Var.f40466k, this.C0, 17));
        e2 e2Var = this.f39631c;
        g2 g2Var = this.f39632d;
        this.R3 = dagger.internal.b.b(new f2(w1Var, e2Var, g2Var, 93));
        this.S3 = dagger.internal.b.b(new f2(w1Var, e2Var, g2Var, 94));
        this.T3 = dagger.internal.b.b(new f2(w1Var, e2Var, g2Var, 95));
        dagger.internal.e eVarQ = m0.q(w1Var, e2Var, g2Var, 97);
        this.U3 = dagger.internal.c.a(new in.swiggy.android.dish.crosssell.e(w1Var.r, w1Var.p0, w1Var.A0, w1Var.f40466k, w1Var.N, w1Var.t, w1Var.v, w1Var.f40459d, w1Var.o, eVarQ, w1Var.Z, this.f2, w1Var.p3, this.V1, w1Var.H3, w1Var.K7, w1Var.L7, w1Var.f40468m, 4));
        this.V3 = dagger.internal.c.a(new in.swiggy.android.dish.toppicks.b(w1Var.p0, 7));
        this.W3 = dagger.internal.c.a(new in.swiggy.android.clusterwidget.l(this.f2, w1Var.r, w1Var.N, w1Var.f40459d, this.n2, w1Var.t, 10));
        dagger.internal.e eVarQ2 = m0.q(w1Var, e2Var, g2Var, 98);
        this.X3 = dagger.internal.c.a(new in.swiggy.android.menu.header.i0(w1Var.r, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.I5, this.V1, w1Var.o, w1Var.t, this.U3, w1Var.r9, this.V3, this.W3, this.f2, this.n2, w1Var.p0, w1Var.f40463h, w1Var.U7, w1Var.P, w1Var.s3, this.C0, eVarQ2, 0));
        this.Y3 = dagger.internal.c.a(new in.swiggy.android.discovery.splitpage.n(w1Var.L7, w1Var.K7, w1Var.t, w1Var.r, 18));
        dagger.internal.c cVarA = dagger.internal.c.a(new in.swiggy.android.dish.dishviewmodels.q0(this.f39640l, w1Var.t, w1Var.r, this.f39636h, this.W2, this.n3, w1Var.s, this.z, w1Var.f40467l, 4));
        this.Z3 = cVarA;
        this.a4 = dagger.internal.c.a(new in.swiggy.android.menu.header.m0(w1Var.r, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.I5, this.V1, w1Var.o, w1Var.t, this.U3, this.Y3, w1Var.r9, this.V3, this.f2, this.n2, w1Var.p0, w1Var.f40463h, cVarA, w1Var.P, w1Var.s3, w1Var.L7, this.l2, this.p, this.s, this.q, w1Var.f40465j, this.r, w1Var.o9, this.f39637i, w1Var.p9, this.C0, 0));
        this.b4 = dagger.internal.c.a(new in.swiggy.android.menu.header.m0(w1Var.r, w1Var.N, w1Var.f40466k, w1Var.f40459d, w1Var.I5, this.V1, w1Var.o, w1Var.t, this.U3, this.Y3, w1Var.r9, this.V3, this.f2, this.n2, w1Var.p0, w1Var.f40463h, this.Z3, w1Var.P, w1Var.s3, w1Var.L7, this.l2, this.p, this.s, this.q, w1Var.f40465j, this.r, w1Var.o9, this.f39637i, w1Var.p9, this.C0, 0));
        this.c4 = dagger.internal.c.a(new in.swiggy.android.menupage.widgetviewmodel.l(w1Var.f40467l, w1Var.K7, w1Var.L7, w1Var.r, w1Var.t, w1Var.N, w1Var.f40466k, w1Var.f40463h, w1Var.f40459d, w1Var.I5, w1Var.s3, this.C0, this.u, this.f2, 0));
        this.d4 = new f2(w1Var, e2Var, g2Var, 99);
        this.e4 = m0.q(w1Var, e2Var, g2Var, 100);
        this.f4 = dagger.internal.b.b(new f2(w1Var, e2Var, g2Var, 96));
        this.g4 = m0.q(w1Var, e2Var, g2Var, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE);
        this.h4 = m0.q(w1Var, e2Var, g2Var, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
        this.i4 = m0.q(w1Var, e2Var, g2Var, 102);
    }

    public final void n(in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar) {
        w1 w1Var = this.b;
        bVar.f69362c = dagger.internal.b.a(w1Var.L7);
        bVar.f69363d = dagger.internal.b.a(w1Var.K7);
        bVar.f69364e = dagger.internal.b.a(w1Var.E3);
        bVar.f69365f = dagger.internal.b.a(this.f39637i);
        bVar.f69366g = dagger.internal.b.a(w1Var.I);
        bVar.f69368i = dagger.internal.b.a(w1Var.N);
        bVar.f69369j = dagger.internal.b.a(w1Var.Y);
    }

    public final in.swiggy.android.listingkit.utils.h o() {
        return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final in.swiggy.android.instamart.transformers.a p() {
        return new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final in.swiggy.android.widget.instamart.item.dependencies.a q() {
        w1 w1Var = this.b;
        return new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), this.A, (IFeatureFlags) w1Var.f40463h.get(), dagger.internal.b.a(w1Var.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), this.u, w1Var.P0(), (in.swiggy.android.analytics.impl.a) w1Var.Q.get(), w1Var.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), dagger.internal.b.a(w1Var.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) this.B.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), w1Var.n0(), w1Var.H(), w1Var.J0(), (in.swiggy.android.imCart.u) w1Var.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) this.f39637i.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var.y9.get(), w1Var.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get());
    }

    public final in.swiggy.android.instamart.transformers.b r() {
        return new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) this.F.get(), (in.swiggy.android.analytics.newrelic.b) this.b.f40465j.get());
    }

    public final Map s() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(18);
        in.swiggy.android.dovoucher.factory.a aVar = new in.swiggy.android.dovoucher.factory.a(0);
        aVar.b = (dagger.b) this.b3.f27364a;
        in.swiggy.android.widget.griddishfirst.b bVarN = in.swiggy.android.compose.screen.host.o6.n(n0VarA, GridSkuCollectionsSection.class, aVar);
        bVarN.f73057c = (dagger.b) this.c3.f27364a;
        w1 w1Var = this.b;
        bVarN.f73058d = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        bVarN.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        n0VarA.b(GridDishFirstSection.class, bVarN);
        in.swiggy.android.widget.grid.meals.b bVar = new in.swiggy.android.widget.grid.meals.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
        bVar.f72382c = (dagger.b) this.e3.f27364a;
        in.swiggy.android.dovoucher.factory.a aVarV = l0.v(n0VarA, GridMealsSection.class, bVar);
        aVarV.b = (dagger.b) this.g3.f27364a;
        in.swiggy.android.widget.grid.rxcards.similar.a aVarW = l0.w(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.restaurants.a.class, aVarV);
        aVarW.b = (dagger.b) this.h3.f27364a;
        aVarW.f73018c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarW.f73019d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarW.f73020e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        in.swiggy.android.widget.grid.rxcards.favourite.a aVarA = m0.A(n0VarA, GridSimilarRestaurantSection.class, aVarW);
        aVarA.f72949a = (dagger.b) this.j3.f27364a;
        aVarA.b = (dagger.b) this.k3.f27364a;
        aVarA.f72950c = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarA.f72951d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarA.f72952e = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVarA.f72953f = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
        aVarA.f72954g = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVarA.f72955h = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVarA.f72956i = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        aVarA.f72957j = (SharedPreferences) w1Var.f40459d.get();
        in.swiggy.android.dovoucher.factory.a aVarJ = com.swiggy.assure.v1.x0.j(n0VarA, in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class, aVarA);
        aVarJ.b = (dagger.b) this.l3.f27364a;
        n0VarA.b(GridGenericDinersoneRestaurantSection.class, aVarJ);
        in.swiggy.android.mvvm.h hVarC = da.c(w1Var);
        f2 f2Var = this.C;
        n0VarA.b(in.swiggy.android.tejas.commons.instamart.grid.models.a.class, new in.swiggy.android.widget.grid.meals.b(hVarC, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) f2Var.get()));
        n0VarA.b(GridCategoryCollectionSection.class, new in.swiggy.android.widget.instamart.grid.factory.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) f2Var.get()));
        n0VarA.b(CompositeCardSection.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) f2Var.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), da.c(w1Var)));
        n0VarA.b(in.swiggy.android.tejas.im.multicategory.models.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) f2Var.get(), 0));
        dagger.internal.e eVar = this.f39637i;
        n0VarA.b(in.swiggy.android.tejas.im.topPicks.c.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.listingkit.interfaces.k) eVar.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) f2Var.get(), o()));
        n0VarA.b(in.swiggy.android.tejas.im.valuePerception.a.class, new in.swiggy.android.widget.instamart.grid.factory.d((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), w1Var.n0(), dagger.internal.b.a(w1Var.Y), (in.swiggy.android.listingkit.interfaces.k) eVar.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) f2Var.get(), o()));
        n0VarA.b(in.swiggy.android.tejas.im.prebook.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) f2Var.get(), 1));
        n0VarA.b(in.swiggy.android.tejas.im.reels.models.b.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.component.reels.c) w1Var.bb.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) f2Var.get(), (in.swiggy.android.instamart.repository.d) w1Var.cb.get()));
        n0VarA.b(in.swiggy.android.tejas.im.dynamicItemCard.a.class, new in.swiggy.android.widget.grid.rxcards.similar.a(h(), da.c(w1Var), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) f2Var.get(), (dagger.b) this.t.f27364a));
        n0VarA.b(in.swiggy.android.feature.home.bookinghud.b.class, new in.swiggy.android.feature.home.bookinghud.e());
        n0VarA.b(DineoutRestaurantSection.class, new in.swiggy.android.dodineoutwidgets.factories.l((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) eVar.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var.x9.get(), new in.swiggy.android.web.intentChooser.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get())), (in.swiggy.android.apputils.d0) w1Var.l3.get()));
        return n0VarA.a();
    }

    public final Map t() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(16);
        n0VarA.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
        n0VarA.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
        n0VarA.b(in.swiggy.android.dodineoutwidgets.di.a.class, in.swiggy.android.dagger.gifting.a.e());
        return n0VarA.a();
    }

    public final Map u() {
        com.google.common.collect.n0 n0VarA = ImmutableMap.a(17);
        w1 w1Var = this.b;
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        dagger.internal.e eVar = this.f39637i;
        in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) eVar.get();
        dagger.internal.e eVar2 = this.f39636h;
        in.swiggy.android.widget.multisizemxn.a aVar2 = new in.swiggy.android.widget.multisizemxn.a(kVar, aVar, cVar, kVar2, (in.swiggy.android.mndutils.interfaces.p) eVar2.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get()), o());
        aVar2.s = (io.reactivex.d) this.f39639k.get();
        dagger.internal.e eVar3 = this.f39640l;
        aVar2.t = (io.reactivex.internal.disposables.a) eVar3.get();
        aVar2.u = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
        dagger.internal.e eVar4 = this.f39641m;
        aVar2.v = (MutableLiveData) eVar4.get();
        aVar2.w = (MutableLiveData) this.n.get();
        aVar2.x = (in.swiggy.android.mndutils.h) w1Var.q9.get();
        aVar2.y = new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (SharedPreferences) w1Var.f40459d.get());
        dagger.internal.e eVar5 = this.o;
        aVar2.z = (BusinessLine) eVar5.get();
        aVar2.A = (in.swiggy.android.apputils.d0) w1Var.l3.get();
        aVar2.B = (dagger.b) this.t.f27364a;
        dagger.internal.e eVar6 = this.u;
        aVar2.q = (in.swiggy.android.listingkit.handlers.c) eVar6.get();
        aVar2.r = (in.swiggy.android.listingkit.interfaces.v) this.v.get();
        n0VarA.b(in.swiggy.android.tejas.feature.home.model.staggeredgrid.d.class, aVar2);
        in.swiggy.android.widget.clustercard.j jVar = new in.swiggy.android.widget.clustercard.j((dagger.b) this.L.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.d0) w1Var.l3.get());
        jVar.f69456e = dagger.internal.b.a(w1Var.L7);
        jVar.f69457f = dagger.internal.b.a(w1Var.K7);
        n0VarA.b(ClusterCardContainerEntity.class, jVar);
        in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) this.J.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
        n(bVar);
        n0VarA.b(ItemsCollectionCardEntity.class, bVar);
        in.swiggy.android.feature.progressivebanner.b bVar2 = new in.swiggy.android.feature.progressivebanner.b((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get());
        bVar2.f49873f = (in.swiggy.android.listingkit.handlers.c) eVar6.get();
        n0VarA.b(in.swiggy.android.tejas.feature.home.model.progressivebanner.c.class, bVar2);
        in.swiggy.android.clusterwidget.factory.a aVarX = m0.x(n0VarA, in.swiggy.android.tejas.feature.home.model.progressivebanner.e.class, new in.swiggy.android.feature.progressivebanner.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) eVar.get(), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.cappingsdk.b) w1Var.U7.get(), (io.reactivex.internal.disposables.a) eVar3.get(), (io.reactivex.processors.a) w1Var.Y8.get(), (MutableLiveData) eVar4.get()));
        aVarX.f31177a = (dagger.b) this.N.f27364a;
        aVarX.b = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
        aVarX.f31178c = (IFeatureFlags) w1Var.f40463h.get();
        aVarX.f31179d = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
        aVarX.f31180e = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        aVarX.f31181f = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        aVarX.f31182g = dagger.internal.b.a(this.S);
        aVarX.f31183h = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        aVarX.f31184i = (BusinessLine) eVar5.get();
        aVarX.f31185j = dagger.internal.b.a(w1Var.f40459d);
        aVarX.f31187l = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        aVarX.f31186k = (in.swiggy.android.listingkit.handlers.c) eVar6.get();
        n0VarA.b(in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b.class, aVarX);
        in.swiggy.android.widget.primaryfilters.a aVar3 = new in.swiggy.android.widget.primaryfilters.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (SharedPreferences) w1Var.f40459d.get());
        aVar3.f76407h = (in.swiggy.android.listingkit.handlers.c) eVar6.get();
        n0VarA.b(in.swiggy.android.tejas.feature.home.model.primaryfilter.d.class, aVar3);
        in.swiggy.android.feature.progressivebanner.b bVar3 = new in.swiggy.android.feature.progressivebanner.b((dagger.b) this.p0.f27364a);
        bVar3.b = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        bVar3.f49870c = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        bVar3.f49872e = (in.swiggy.android.mndutils.interfaces.p) eVar2.get();
        bVar3.f49873f = (in.swiggy.android.listingkit.interfaces.k) eVar.get();
        n0VarA.b(StackedDiscoveryWidgetEntity.class, bVar3);
        in.swiggy.android.widget.inlineFilters.utils.b bVar4 = new in.swiggy.android.widget.inlineFilters.utils.b((dagger.b) this.e1.f27364a);
        bVar4.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        bVar4.f73570c = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.dodineoutwidgets.factories.a aVarV = n0.v(n0VarA, in.swiggy.android.tejas.instamart.inlineFilters.data.b.class, bVar4);
        aVarV.b = (dagger.b) this.g1.f27364a;
        in.swiggy.android.dodineoutwidgets.factories.a aVarY = m0.y(n0VarA, NudgeListingCardEntity.class, aVarV);
        aVarY.b = (dagger.b) this.p1.f27364a;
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
        aVar4.f79399m = (io.reactivex.processors.b) this.f39638j.get();
        aVar4.n = dagger.internal.b.a(w1Var.y9);
        aVar4.o = (in.swiggy.android.mndutils.interfaces.p) eVar2.get();
        aVar4.p = (SharedPreferences) w1Var.f40459d.get();
        aVar4.f79393g = (in.swiggy.android.listingkit.handlers.a) this.C0.get();
        n0VarA.b(DinersoneRestaurantEntity.class, aVar4);
        n0VarA.b(LabelEntity.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), in.swiggy.android.tejas.feature.trackv3.b.x((String) this.f39635g.get()), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) eVar.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
        n0VarA.b(in.swiggy.android.tejas.feature.listing.collection.model.d.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), dagger.internal.b.a(this.Q4), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) eVar.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get()));
        n0VarA.b(in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) eVar.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.handlers.b) this.r5.get()));
        in.swiggy.android.mvvm.services.k kVar3 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        in.swiggy.android.menucommons.datamodel.h1 h1Var = (in.swiggy.android.menucommons.datamodel.h1) this.V1.get();
        dagger.internal.e eVar7 = this.f2;
        n0VarA.b(in.swiggy.android.tejas.feature.menu.restlicense.model.b.class, new in.swiggy.android.widget.list.expandable.cta.factory.a(kVar3, cVar2, h1Var, (in.swiggy.android.menu.impl.a) eVar7.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), dagger.internal.b.a(this.S4)));
        n0VarA.b(in.swiggy.android.tejas.feature.menu.restaddress.model.b.class, new in.swiggy.android.widgetlist.menufooter.factory.a((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.menu.impl.a) eVar7.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get()));
        return n0VarA.a();
    }

    public final Set v() {
        in.swiggy.android.dynamicwidget.common.theme.d dVarH = h();
        dagger.b bVar = (dagger.b) this.t3.f27364a;
        in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.C.get();
        in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) this.f39637i.get();
        in.swiggy.android.gridsectionfactory.view.a aVar2 = (in.swiggy.android.gridsectionfactory.view.a) this.x.get();
        w1 w1Var = this.b;
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(dVarH, bVar, aVar, kVar, aVar2, dagger.internal.b.a(w1Var.E3), dagger.internal.b.a(w1Var.La), (SharedPreferences) w1Var.I.get()));
    }

    public final Set w() {
        w1 w1Var = this.b;
        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (dagger.b) this.C3.f27364a, (dagger.b) this.D3.f27364a));
    }

    public final in.swiggy.android.dodigitalmenu.usecase.l x() {
        return new in.swiggy.android.dodigitalmenu.usecase.l(this.f39631c.a());
    }
}
