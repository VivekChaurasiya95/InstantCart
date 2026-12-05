package in.swiggy.android.mxn.feature.dineout.featureAds.viewModel;

import android.content.SharedPreferences;
import com.google.android.exoplayer2.r;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.mndutils.interfaces.p;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58609a = 0;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f58610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f58611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f58612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f58613f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f58614g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f58615h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f58616i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f58617j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f58618k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f58619l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.c f58620m;
    public final dagger.internal.e n;
    public final dagger.internal.e o;
    public final dagger.internal.e p;

    public e(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.e eVar9, dagger.internal.e eVar10, dagger.internal.e eVar11, dagger.internal.c cVar, dagger.internal.e eVar12, dagger.internal.e eVar13, dagger.internal.e eVar14) {
        this.b = eVar;
        this.f58610c = eVar2;
        this.f58611d = eVar3;
        this.f58612e = eVar4;
        this.f58613f = eVar5;
        this.f58614g = eVar6;
        this.f58615h = eVar7;
        this.f58616i = eVar8;
        this.f58617j = eVar9;
        this.f58618k = eVar10;
        this.f58619l = eVar11;
        this.f58620m = cVar;
        this.n = eVar12;
        this.o = eVar13;
        this.p = eVar14;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f58609a;
        dagger.internal.e eVar = this.p;
        dagger.internal.e eVar2 = this.o;
        dagger.internal.e eVar3 = this.n;
        dagger.internal.c cVar = this.f58620m;
        dagger.internal.e eVar4 = this.f58619l;
        dagger.internal.e eVar5 = this.f58618k;
        dagger.internal.e eVar6 = this.f58617j;
        dagger.internal.e eVar7 = this.f58616i;
        dagger.internal.e eVar8 = this.f58615h;
        dagger.internal.e eVar9 = this.f58614g;
        dagger.internal.e eVar10 = this.f58613f;
        dagger.internal.e eVar11 = this.f58612e;
        dagger.internal.e eVar12 = this.f58611d;
        dagger.internal.e eVar13 = this.f58610c;
        dagger.internal.e eVar14 = this.b;
        switch (i2) {
            case 0:
                d dVar = (d) obj;
                dVar.f58608m = (in.swiggy.android.analytics.interfaces.a) eVar14.get();
                dVar.n = (k) eVar13.get();
                dVar.o = (dagger.b) eVar12.get();
                dVar.p = (in.swiggy.android.widget.item.meals.d) eVar11.get();
                dVar.q = (dagger.b) cVar.f27364a;
                dagger.internal.b.a(eVar10);
                dVar.r = (in.swiggy.android.repositories.interfaces.b) eVar8.get();
                dVar.s = (in.swiggy.android.analytics.newrelic.b) eVar7.get();
                dVar.t = (d0) eVar6.get();
                dVar.u = (io.reactivex.internal.disposables.a) eVar5.get();
                dVar.v = (in.swiggy.android.commonsui.view.fonts.d) eVar4.get();
                dVar.w = (in.swiggy.android.analytics.interfaces.a) eVar3.get();
                dVar.x = (r) eVar2.get();
                dVar.y = (SharedPreferences) eVar.get();
                break;
            default:
                in.swiggy.android.mxn.feature.menuv2.viewmodels.a aVar = (in.swiggy.android.mxn.feature.menuv2.viewmodels.a) obj;
                aVar.f59109g = (in.swiggy.android.mvvm.e) eVar14.get();
                aVar.f59110h = (in.swiggy.android.analytics.interfaces.a) eVar13.get();
                aVar.f59111i = (in.swiggy.android.viewmodelfactoryutils.b) eVar12.get();
                aVar.f59112j = (in.swiggy.android.differentialapps.b) eVar11.get();
                aVar.f59113k = (in.swiggy.android.commonsui.view.fonts.d) eVar9.get();
                aVar.f59114l = (io.reactivex.internal.disposables.a) eVar8.get();
                aVar.f59115m = (dagger.b) eVar7.get();
                aVar.n = (k) eVar6.get();
                aVar.o = (p) eVar5.get();
                aVar.p = (dagger.b) eVar4.get();
                aVar.q = (dagger.b) cVar.f27364a;
                aVar.r = (IFeatureFlags) eVar3.get();
                aVar.u = (in.swiggy.android.mvvm.services.k) eVar2.get();
                aVar.v = (in.swiggy.android.commons.utils.contextservice.c) eVar.get();
                break;
        }
    }

    public e(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.c cVar, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.e eVar9, dagger.internal.e eVar10, dagger.internal.e eVar11, dagger.internal.e eVar12, dagger.internal.e eVar13, dagger.internal.e eVar14) {
        this.b = eVar;
        this.f58610c = eVar2;
        this.f58611d = eVar3;
        this.f58612e = eVar4;
        this.f58620m = cVar;
        this.f58613f = eVar5;
        this.f58614g = eVar6;
        this.f58615h = eVar7;
        this.f58616i = eVar8;
        this.f58617j = eVar9;
        this.f58618k = eVar10;
        this.f58619l = eVar11;
        this.n = eVar12;
        this.o = eVar13;
        this.p = eVar14;
    }
}
