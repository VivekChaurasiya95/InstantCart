package in.swiggy.android.irctc.header;

import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.searchsuggestion.t;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55303a = 0;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f55304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f55305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f55306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f55307f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f55308g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f55309h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f55310i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f55311j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f55312k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f55313l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f55314m;

    public c(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.c cVar, dagger.internal.e eVar8, dagger.internal.e eVar9, dagger.internal.e eVar10, dagger.internal.e eVar11) {
        this.b = eVar;
        this.f55304c = eVar2;
        this.f55305d = eVar3;
        this.f55306e = eVar4;
        this.f55307f = eVar5;
        this.f55308g = eVar6;
        this.f55309h = eVar7;
        this.f55314m = cVar;
        this.f55310i = eVar8;
        this.f55311j = eVar9;
        this.f55312k = eVar10;
        this.f55313l = eVar11;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f55303a;
        dagger.internal.e eVar = this.f55313l;
        dagger.internal.e eVar2 = this.f55312k;
        dagger.internal.e eVar3 = this.f55314m;
        dagger.internal.e eVar4 = this.f55311j;
        dagger.internal.e eVar5 = this.f55310i;
        dagger.internal.e eVar6 = this.f55309h;
        dagger.internal.e eVar7 = this.f55308g;
        dagger.internal.e eVar8 = this.f55307f;
        dagger.internal.e eVar9 = this.f55306e;
        dagger.internal.e eVar10 = this.f55305d;
        dagger.internal.e eVar11 = this.f55304c;
        dagger.internal.e eVar12 = this.b;
        switch (i2) {
            case 0:
                b bVar = (b) obj;
                bVar.b = (String) eVar12.get();
                bVar.f55292c = (k) eVar11.get();
                bVar.f55293d = (in.swiggy.android.commons.utils.contextservice.c) eVar10.get();
                bVar.f55294e = (in.swiggy.android.analytics.interfaces.a) eVar9.get();
                bVar.f55295f = (dagger.b) eVar7.get();
                bVar.f55296g = (in.swiggy.android.discovery.usecases.e) eVar6.get();
                bVar.f55297h = (dagger.b) ((dagger.internal.c) eVar3).f27364a;
                bVar.f55298i = (in.swiggy.android.discovery.pageskeleton.datamanager.b) eVar4.get();
                bVar.f55299j = (IFeatureFlags) eVar2.get();
                bVar.f55300k = (in.swiggy.android.listingkit.handlers.a) eVar.get();
                break;
            default:
                t tVar = (t) obj;
                tVar.f58709h = (d0) eVar12.get();
                tVar.f58710i = (k) eVar11.get();
                tVar.f58711j = (in.swiggy.android.commons.utils.contextservice.c) eVar10.get();
                tVar.f58712k = (in.swiggy.android.analytics.interfaces.a) eVar8.get();
                tVar.f58713l = (IFeatureFlags) eVar7.get();
                tVar.f58714m = (in.swiggy.android.apputils.configurablerating.b) eVar6.get();
                tVar.n = (in.swiggy.android.listingkit.handlers.a) eVar5.get();
                tVar.C2 = (j) eVar4.get();
                tVar.D2 = dagger.internal.b.a((dagger.internal.a) eVar3);
                tVar.E2 = dagger.internal.b.a(eVar);
                break;
        }
    }

    public c(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, dagger.internal.e eVar4, dagger.internal.e eVar5, dagger.internal.e eVar6, dagger.internal.e eVar7, dagger.internal.e eVar8, dagger.internal.e eVar9, dagger.internal.a aVar, dagger.internal.e eVar10, dagger.internal.e eVar11) {
        this.b = eVar;
        this.f55304c = eVar2;
        this.f55305d = eVar3;
        this.f55306e = eVar4;
        this.f55307f = eVar5;
        this.f55308g = eVar6;
        this.f55309h = eVar7;
        this.f55310i = eVar8;
        this.f55311j = eVar9;
        this.f55314m = aVar;
        this.f55312k = eVar10;
        this.f55313l = eVar11;
    }
}
