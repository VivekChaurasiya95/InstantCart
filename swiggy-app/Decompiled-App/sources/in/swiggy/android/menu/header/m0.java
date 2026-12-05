package in.swiggy.android.menu.header;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dagger.v1;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.repositories.cart.services.IMroCartService;

/* JADX INFO: loaded from: classes6.dex */
public final class m0 implements dagger.b {
    public final dagger.internal.e A;
    public final dagger.internal.e B;
    public final dagger.internal.e C;
    public final dagger.internal.e D;
    public final dagger.internal.e E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55932a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f55933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f55934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f55935e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f55936f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f55937g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f55938h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f55939i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f55940j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f55941k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f55942l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f55943m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;
    public final dagger.internal.e p;
    public final dagger.internal.e q;
    public final dagger.internal.e r;
    public final dagger.internal.e s;
    public final dagger.internal.e t;
    public final dagger.internal.e u;
    public final dagger.internal.e v;
    public final dagger.internal.e w;
    public final dagger.internal.e x;
    public final dagger.internal.e y;
    public final dagger.internal.e z;

    public /* synthetic */ m0(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.e eVar9, dagger.internal.e eVar10, dagger.internal.e eVar11, dagger.internal.e eVar12, dagger.internal.e eVar13, dagger.internal.e eVar14, dagger.internal.e eVar15, dagger.internal.e eVar16, dagger.internal.e eVar17, dagger.internal.e eVar18, dagger.internal.e eVar19, dagger.internal.e eVar20, dagger.internal.e eVar21, dagger.internal.e eVar22, dagger.internal.e eVar23, dagger.internal.e eVar24, dagger.internal.e eVar25, dagger.internal.e eVar26, v1 v1Var, dagger.internal.e eVar27, dagger.internal.e eVar28, dagger.internal.e eVar29, int i2) {
        this.f55932a = i2;
        this.b = eVar;
        this.f55933c = eVar2;
        this.f55934d = eVar3;
        this.f55935e = eVar4;
        this.f55936f = eVar5;
        this.f55937g = eVar6;
        this.f55938h = eVar7;
        this.f55939i = eVar8;
        this.f55940j = eVar9;
        this.f55941k = eVar10;
        this.f55942l = eVar11;
        this.f55943m = eVar12;
        this.n = eVar13;
        this.o = eVar14;
        this.p = eVar15;
        this.q = eVar16;
        this.r = eVar17;
        this.s = eVar18;
        this.t = eVar19;
        this.u = eVar20;
        this.v = eVar21;
        this.w = eVar22;
        this.x = eVar23;
        this.y = eVar24;
        this.z = eVar25;
        this.A = eVar26;
        this.B = v1Var;
        this.C = eVar27;
        this.D = eVar28;
        this.E = eVar29;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f55932a;
        dagger.internal.e eVar = this.w;
        dagger.internal.e eVar2 = this.v;
        dagger.internal.e eVar3 = this.u;
        dagger.internal.e eVar4 = this.t;
        dagger.internal.e eVar5 = this.s;
        dagger.internal.e eVar6 = this.r;
        dagger.internal.e eVar7 = this.q;
        dagger.internal.e eVar8 = this.p;
        dagger.internal.e eVar9 = this.o;
        dagger.internal.e eVar10 = this.n;
        dagger.internal.e eVar11 = this.f55943m;
        dagger.internal.e eVar12 = this.f55942l;
        dagger.internal.e eVar13 = this.f55941k;
        dagger.internal.e eVar14 = this.f55940j;
        dagger.internal.e eVar15 = this.f55939i;
        dagger.internal.e eVar16 = this.f55938h;
        dagger.internal.e eVar17 = this.f55937g;
        dagger.internal.e eVar18 = this.f55936f;
        dagger.internal.e eVar19 = this.f55935e;
        dagger.internal.e eVar20 = this.f55934d;
        dagger.internal.e eVar21 = this.f55933c;
        dagger.internal.e eVar22 = this.b;
        switch (i2) {
            case 0:
                l0 l0Var = (l0) obj;
                l0Var.p = (in.swiggy.android.mvvm.services.k) eVar22.get();
                l0Var.q = (in.swiggy.android.analytics.interfaces.a) eVar21.get();
                l0Var.r = (in.swiggy.android.repositories.interfaces.b) eVar20.get();
                l0Var.s = (SharedPreferences) eVar19.get();
                l0Var.t = (in.swiggy.android.repositories.saveablecontexts.d) eVar18.get();
                l0Var.v = (h1) eVar17.get();
                l0Var.w = (in.swiggy.android.repositories.interfaces.a) eVar16.get();
                l0Var.x = (in.swiggy.android.commons.utils.contextservice.c) eVar15.get();
                l0Var.y = (dagger.b) eVar14.get();
                l0Var.z = (dagger.b) eVar13.get();
                l0Var.A = (in.swiggy.android.widget.restaurant.commons.services.i) eVar12.get();
                l0Var.B = (dagger.b) eVar11.get();
                l0Var.C = (in.swiggy.android.menu.impl.a) eVar10.get();
                l0Var.D = (in.swiggy.android.apputils.configurablerating.b) eVar9.get();
                l0Var.E = (IMroCartService) eVar8.get();
                l0Var.F = (IFeatureFlags) eVar7.get();
                l0Var.G = (dagger.b) eVar6.get();
                l0Var.H = dagger.internal.b.a(eVar5);
                l0Var.I = dagger.internal.b.a(eVar4);
                l0Var.L = (in.swiggy.android.commonsui.utils.dls.i) eVar3.get();
                l0Var.M = dagger.internal.b.a(eVar2);
                l0Var.N = dagger.internal.b.a(eVar);
                l0Var.O = dagger.internal.b.a(this.x);
                l0Var.P = dagger.internal.b.a(this.y);
                l0Var.Q = dagger.internal.b.a(this.z);
                l0Var.R = dagger.internal.b.a(this.A);
                l0Var.S = dagger.internal.b.a(this.B);
                l0Var.T = (in.swiggy.android.listingkit.interfaces.k) this.C.get();
                l0Var.U = dagger.internal.b.a(this.D);
                l0Var.u = (in.swiggy.android.listingkit.handlers.a) this.E.get();
                break;
            default:
                in.swiggy.android.searchsuggestion.g0 g0Var = (in.swiggy.android.searchsuggestion.g0) obj;
                g0Var.f63525f = (in.swiggy.android.analytics.newrelic.b) eVar22.get();
                g0Var.f63526g = (FilterUiType) eVar21.get();
                g0Var.f63527h = (in.swiggy.android.mvvm.services.k) eVar20.get();
                g0Var.f63528i = (io.reactivex.processors.c) eVar19.get();
                g0Var.A = (in.swiggy.android.tejas.feature.search.c) eVar18.get();
                g0Var.B = (in.swiggy.android.instamart.repository.h) eVar17.get();
                g0Var.C = (in.swiggy.android.commons.utils.a) eVar16.get();
                g0Var.D = (in.swiggy.android.commons.utils.contextservice.c) eVar15.get();
                g0Var.E = (in.swiggy.koordinates.compass.core.b) eVar14.get();
                g0Var.F = dagger.internal.b.a(eVar13);
                g0Var.G = (SharedPreferences) eVar12.get();
                g0Var.H = (in.swiggy.android.analytics.interfaces.a) eVar10.get();
                g0Var.I = dagger.internal.b.a(eVar9);
                g0Var.J = dagger.internal.b.a(eVar8);
                dagger.internal.b.a(eVar7);
                g0Var.K = dagger.internal.b.a(eVar6);
                g0Var.L = (dagger.b) eVar5.get();
                g0Var.X = (in.swiggy.android.lottieloader.k) eVar2.get();
                g0Var.Y = (IFeatureFlags) eVar.get();
                g0Var.c0 = (dagger.b) this.y.get();
                g0Var.p0 = dagger.internal.b.a(this.z);
                g0Var.A0 = dagger.internal.b.a(this.A);
                g0Var.C0 = dagger.internal.b.a(this.B);
                g0Var.c1 = dagger.internal.b.a(this.C);
                g0Var.e1 = (in.swiggy.android.analytics.impl.a) this.E.get();
                break;
        }
    }
}
