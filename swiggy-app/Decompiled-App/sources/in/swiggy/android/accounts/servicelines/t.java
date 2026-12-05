package in.swiggy.android.accounts.servicelines;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dagger.v1;
import in.swiggy.android.dagger.y2;
import in.swiggy.android.feature.landing.viewmodel.z;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29678a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f29679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f29680d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f29681e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f29682f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f29683g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.c f29684h;

    public t(v1 v1Var, dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, v1 v1Var2, dagger.internal.e eVar4, dagger.internal.c cVar) {
        this.f29678a = 1;
        this.b = v1Var;
        this.f29679c = eVar;
        this.f29680d = eVar2;
        this.f29681e = eVar3;
        this.f29682f = v1Var2;
        this.f29683g = eVar4;
        this.f29684h = cVar;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f29678a;
        dagger.internal.e eVar = this.f29682f;
        dagger.internal.c cVar = this.f29684h;
        dagger.internal.e eVar2 = this.f29681e;
        dagger.internal.e eVar3 = this.f29680d;
        dagger.internal.e eVar4 = this.f29679c;
        dagger.internal.e eVar5 = this.f29683g;
        dagger.internal.e eVar6 = this.b;
        switch (i2) {
            case 0:
                s sVar = (s) obj;
                sVar.f29668d = (dagger.b) eVar6.get();
                sVar.f29669e = (dagger.b) eVar4.get();
                sVar.f29670f = (dagger.b) cVar.f27364a;
                sVar.f29671g = (in.swiggy.android.analytics.interfaces.a) eVar3.get();
                sVar.f29672h = (in.swiggy.android.analytics_sdk.a) eVar2.get();
                sVar.f29673i = (IFeatureFlags) eVar.get();
                break;
            case 1:
                in.swiggy.android.dash.timeline.list.viewModel.j jVar = (in.swiggy.android.dash.timeline.list.viewModel.j) obj;
                jVar.f40978a = (in.swiggy.android.mvvm.services.k) eVar6.get();
                jVar.b = (in.swiggy.android.commons.utils.contextservice.c) eVar3.get();
                jVar.f40979c = (in.swiggy.android.commonsFeature.utils.a) eVar2.get();
                jVar.f40980d = (in.swiggy.android.commonsui.view.fonts.d) eVar.get();
                jVar.J = (in.swiggy.android.dash.timeline.k) eVar5.get();
                jVar.K = (dagger.b) cVar.f27364a;
                break;
            case 2:
                z zVar = (z) obj;
                zVar.f49468g = (in.swiggy.android.analytics.interfaces.a) eVar6.get();
                zVar.f49469h = (dagger.b) cVar.f27364a;
                zVar.f49470i = (in.swiggy.android.repositories.interfaces.a) eVar2.get();
                zVar.f49471j = (in.swiggy.android.analytics.gtm.d) eVar.get();
                zVar.f49472k = (in.swiggy.android.analytics.newrelic.b) eVar5.get();
                break;
            default:
                in.swiggy.android.searchlanding.recents.e eVar7 = (in.swiggy.android.searchlanding.recents.e) obj;
                eVar7.f63742c = (in.swiggy.android.analytics.interfaces.a) eVar6.get();
                eVar7.f63746g = (in.swiggy.android.searchlandingkit.repository.a) ((y2) eVar5).get();
                eVar7.f63747h = (IFeatureFlags) eVar4.get();
                eVar7.f63748i = (in.swiggy.android.mvvm.services.k) eVar3.get();
                eVar7.f63749j = (dagger.b) cVar.f27364a;
                eVar7.f63750k = (in.swiggy.android.searchlanding.q) eVar.get();
                break;
        }
    }

    public /* synthetic */ t(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.c cVar, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, int i2) {
        this.f29678a = i2;
        this.b = eVar;
        this.f29679c = eVar2;
        this.f29684h = cVar;
        this.f29680d = eVar3;
        this.f29681e = eVar4;
        this.f29682f = eVar5;
        this.f29683g = eVar6;
    }

    public t(dagger.internal.a aVar, y2 y2Var, dagger.internal.e eVar, v1 v1Var, dagger.internal.e eVar2, dagger.internal.c cVar, dagger.internal.e eVar3) {
        this.f29678a = 3;
        this.b = aVar;
        this.f29683g = y2Var;
        this.f29679c = eVar;
        this.f29680d = v1Var;
        this.f29681e = eVar2;
        this.f29684h = cVar;
        this.f29682f = eVar3;
    }
}
