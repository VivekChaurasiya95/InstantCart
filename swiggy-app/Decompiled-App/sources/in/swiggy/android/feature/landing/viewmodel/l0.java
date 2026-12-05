package in.swiggy.android.feature.landing.viewmodel;

import android.content.SharedPreferences;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;

/* JADX INFO: loaded from: classes.dex */
public final class l0 implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49404a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f49405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f49406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f49407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f49408f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f49409g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f49410h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f49411i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f49412j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f49413k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f49414l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f49415m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;
    public final dagger.internal.e p;
    public final dagger.internal.e q;
    public final dagger.internal.e r;
    public final dagger.internal.e s;
    public final dagger.internal.e t;
    public final dagger.internal.e u;
    public final dagger.internal.e v;

    public /* synthetic */ l0(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.e eVar9, dagger.internal.e eVar10, dagger.internal.e eVar11, dagger.internal.e eVar12, dagger.internal.e eVar13, dagger.internal.e eVar14, dagger.internal.e eVar15, dagger.internal.e eVar16, dagger.internal.e eVar17, dagger.internal.e eVar18, dagger.internal.e eVar19, dagger.internal.e eVar20, dagger.internal.e eVar21, int i2) {
        this.f49404a = i2;
        this.b = eVar;
        this.f49405c = eVar2;
        this.f49406d = eVar3;
        this.f49407e = eVar4;
        this.f49408f = eVar5;
        this.f49409g = eVar6;
        this.f49410h = eVar7;
        this.f49411i = eVar8;
        this.f49412j = eVar9;
        this.f49413k = eVar10;
        this.f49414l = eVar11;
        this.f49415m = eVar12;
        this.n = eVar13;
        this.o = eVar14;
        this.p = eVar15;
        this.q = eVar16;
        this.r = eVar17;
        this.s = eVar18;
        this.t = eVar19;
        this.u = eVar20;
        this.v = eVar21;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f49404a;
        dagger.internal.e eVar = this.v;
        dagger.internal.e eVar2 = this.u;
        dagger.internal.e eVar3 = this.t;
        dagger.internal.e eVar4 = this.s;
        dagger.internal.e eVar5 = this.r;
        dagger.internal.e eVar6 = this.q;
        dagger.internal.e eVar7 = this.p;
        dagger.internal.e eVar8 = this.o;
        dagger.internal.e eVar9 = this.n;
        dagger.internal.e eVar10 = this.f49415m;
        dagger.internal.e eVar11 = this.f49414l;
        dagger.internal.e eVar12 = this.f49413k;
        dagger.internal.e eVar13 = this.f49412j;
        dagger.internal.e eVar14 = this.f49411i;
        dagger.internal.e eVar15 = this.f49410h;
        dagger.internal.e eVar16 = this.f49409g;
        dagger.internal.e eVar17 = this.f49408f;
        dagger.internal.e eVar18 = this.f49407e;
        dagger.internal.e eVar19 = this.f49406d;
        dagger.internal.e eVar20 = this.f49405c;
        dagger.internal.e eVar21 = this.b;
        switch (i2) {
            case 0:
                k0 k0Var = (k0) obj;
                k0Var.f49391i = dagger.internal.b.a(eVar21);
                k0Var.f49392j = (IMroCartService) eVar20.get();
                k0Var.f49393k = (ICartServiceProvider) eVar19.get();
                k0Var.f49394l = dagger.internal.b.a(eVar18);
                k0Var.f49395m = (in.swiggy.android.commons.utils.a) eVar17.get();
                k0Var.n = dagger.internal.b.a(eVar16);
                k0Var.o = dagger.internal.b.a(eVar15);
                k0Var.p = dagger.internal.b.a(eVar14);
                k0Var.q = dagger.internal.b.a(eVar13);
                k0Var.r = dagger.internal.b.a(eVar12);
                k0Var.s = dagger.internal.b.a(eVar11);
                k0Var.t = dagger.internal.b.a(eVar10);
                k0Var.u = dagger.internal.b.a(eVar9);
                k0Var.v = (in.swiggy.android.interfaces.b) eVar8.get();
                k0Var.w = dagger.internal.b.a(eVar7);
                k0Var.x = dagger.internal.b.a(eVar6);
                k0Var.y = (in.swiggy.android.commoninterfaces.f) eVar5.get();
                k0Var.z = (in.swiggy.android.repositories.interfaces.a) eVar4.get();
                k0Var.A = (in.swiggy.android.commonsui.utils.dls.i) eVar3.get();
                k0Var.B = (in.swiggy.android.commonsui.utils.dls.j) eVar2.get();
                k0Var.C = dagger.internal.b.a(eVar);
                break;
            default:
                in.swiggy.android.nux.loginsignup.g gVar = (in.swiggy.android.nux.loginsignup.g) obj;
                gVar.f30499g = (in.swiggy.koordinates.compass.core.b) eVar21.get();
                gVar.f30500h = (in.swiggy.android.compass.defaulting.d) eVar19.get();
                gVar.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) eVar17.get();
                gVar.f30502j = (in.swiggy.android.repositories.interfaces.a) eVar16.get();
                gVar.f30503k = (SharedPreferences) eVar15.get();
                gVar.f30504l = (in.swiggy.android.mvvm.services.k) eVar14.get();
                gVar.f30505m = (in.swiggy.android.mvvm.services.k) eVar13.get();
                gVar.n = (in.swiggy.android.analytics.interfaces.a) eVar12.get();
                gVar.o = (in.swiggy.android.commons.utils.contextservice.c) eVar11.get();
                gVar.p = (in.swiggy.android.commons.utils.contextservice.c) eVar10.get();
                gVar.q = (in.swiggy.android.repositories.interfaces.b) eVar9.get();
                gVar.r = (in.swiggy.android.analytics.impl.a) eVar8.get();
                gVar.s = (in.swiggy.android.analytics.newrelic.b) eVar7.get();
                gVar.t = (in.swiggy.android.commonsui.view.fonts.d) eVar6.get();
                gVar.I = (in.swiggy.android.tejas.feature.referee.b) eVar5.get();
                gVar.J = (in.swiggy.android.tejas.feature.giftreveal.b) eVar4.get();
                gVar.K = (io.reactivex.processors.a) eVar2.get();
                gVar.L = (in.swiggy.android.systemcheck.g) eVar.get();
                break;
        }
    }
}
