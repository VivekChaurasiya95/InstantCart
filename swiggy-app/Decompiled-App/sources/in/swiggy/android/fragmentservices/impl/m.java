package in.swiggy.android.fragmentservices.impl;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dagger.f3;
import in.swiggy.android.dagger.v1;
import java.util.Optional;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class m implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51583a = 1;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f51584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f51585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f51586e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f51587f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f51588g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f51589h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f51590i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f51591j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f51592k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f51593l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f51594m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;
    public final dagger.internal.e p;
    public final dagger.internal.e q;
    public final dagger.internal.e r;
    public final dagger.internal.e s;
    public final dagger.internal.e t;

    public m(dagger.internal.e eVar, dagger.internal.e eVar2, v1 v1Var, v1 v1Var2, dagger.internal.e eVar3, v1 v1Var3, dagger.internal.a aVar, v1 v1Var4, dagger.internal.a aVar2, dagger.internal.e eVar4, v1 v1Var5, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.e eVar5, dagger.internal.c cVar3, dagger.internal.a aVar3, dagger.internal.e eVar6, dagger.internal.e eVar7, f3 f3Var) {
        this.b = eVar;
        this.f51584c = eVar2;
        this.f51585d = v1Var;
        this.f51586e = v1Var2;
        this.f51587f = eVar3;
        this.f51588g = v1Var3;
        this.f51589h = aVar;
        this.s = v1Var4;
        this.f51590i = aVar2;
        this.f51591j = eVar4;
        this.f51592k = v1Var5;
        this.f51593l = cVar;
        this.f51594m = cVar2;
        this.n = eVar5;
        this.o = cVar3;
        this.p = aVar3;
        this.q = eVar6;
        this.r = eVar7;
        this.t = f3Var;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f51583a;
        dagger.internal.e eVar = this.t;
        dagger.internal.e eVar2 = this.s;
        dagger.internal.e eVar3 = this.r;
        dagger.internal.e eVar4 = this.q;
        dagger.internal.e eVar5 = this.p;
        dagger.internal.e eVar6 = this.o;
        dagger.internal.e eVar7 = this.n;
        dagger.internal.e eVar8 = this.f51594m;
        dagger.internal.e eVar9 = this.f51593l;
        dagger.internal.e eVar10 = this.f51592k;
        dagger.internal.e eVar11 = this.f51591j;
        dagger.internal.e eVar12 = this.f51590i;
        dagger.internal.e eVar13 = this.f51589h;
        dagger.internal.e eVar14 = this.f51588g;
        dagger.internal.e eVar15 = this.f51587f;
        dagger.internal.e eVar16 = this.f51586e;
        dagger.internal.e eVar17 = this.f51585d;
        dagger.internal.e eVar18 = this.f51584c;
        dagger.internal.e eVar19 = this.b;
        switch (i2) {
            case 0:
                l lVar = (l) obj;
                lVar.b = (in.swiggy.android.analytics.newrelic.b) eVar19.get();
                lVar.f12630c = (IFeatureFlags) eVar18.get();
                lVar.f12631d = (in.swiggy.android.commons.utils.a) eVar17.get();
                lVar.f51576g = (in.swiggy.android.commonsui.view.fonts.d) eVar16.get();
                lVar.f51577h = (in.swiggy.android.commons.utils.contextservice.c) eVar15.get();
                lVar.f51578i = (in.swiggy.android.mvvm.services.k) eVar14.get();
                lVar.f51579j = (in.swiggy.android.commoninterfaces.a) ((v1) eVar2).get();
                lVar.f51580k = (in.swiggy.android.commonapp.worker.a) eVar10.get();
                lVar.f51581l = (dagger.b) eVar9.get();
                lVar.f51582m = (dagger.b) eVar8.get();
                lVar.n = (dagger.b) eVar6.get();
                lVar.o = (in.swiggy.android.deeplink.c) eVar5.get();
                lVar.p = (in.swiggy.android.feature.search.modular.provider.a) eVar4.get();
                lVar.q = (IFeatureFlags) eVar3.get();
                lVar.r = (Optional) ((f3) eVar).get();
                break;
            default:
                in.swiggy.android.imOverlay.multivariant.viewmodel.m mVar = (in.swiggy.android.imOverlay.multivariant.viewmodel.m) obj;
                mVar.f52637m = dagger.internal.b.a(eVar19);
                mVar.n = dagger.internal.b.a(eVar18);
                mVar.o = dagger.internal.b.a(eVar17);
                mVar.p = dagger.internal.b.a(eVar16);
                mVar.q = dagger.internal.b.a(eVar15);
                mVar.r = dagger.internal.b.a(eVar14);
                dagger.internal.b.a(eVar13);
                mVar.s = dagger.internal.b.a(eVar12);
                mVar.t = (Set) eVar11.get();
                mVar.u = (Set) eVar10.get();
                mVar.v = (Set) eVar9.get();
                mVar.w = (Set) eVar8.get();
                mVar.x = dagger.internal.b.a(eVar7);
                mVar.y = dagger.internal.b.a(eVar6);
                mVar.z = dagger.internal.b.a(eVar5);
                mVar.A = dagger.internal.b.a(eVar4);
                mVar.B = dagger.internal.b.a(eVar3);
                mVar.C = dagger.internal.b.a(eVar2);
                mVar.D = dagger.internal.b.a((f3) eVar);
                break;
        }
    }

    public m(dagger.internal.a aVar, dagger.internal.e eVar, dagger.internal.e eVar2, f3 f3Var, f3 f3Var2, v1 v1Var, f3 f3Var3, f3 f3Var4, f3 f3Var5, f3 f3Var6, f3 f3Var7, f3 f3Var8, dagger.internal.e eVar3, dagger.internal.e eVar4, v1 v1Var2, v1 v1Var3, dagger.internal.e eVar5, dagger.internal.e eVar6, f3 f3Var9) {
        this.b = aVar;
        this.f51584c = eVar;
        this.f51585d = eVar2;
        this.f51586e = f3Var;
        this.f51587f = f3Var2;
        this.f51588g = v1Var;
        this.f51589h = f3Var3;
        this.f51590i = f3Var4;
        this.f51591j = f3Var5;
        this.f51592k = f3Var6;
        this.f51593l = f3Var7;
        this.f51594m = f3Var8;
        this.n = eVar3;
        this.o = eVar4;
        this.p = v1Var2;
        this.q = v1Var3;
        this.r = eVar5;
        this.s = eVar6;
        this.t = f3Var9;
    }
}
