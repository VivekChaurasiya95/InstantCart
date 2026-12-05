package in.swiggy.android.widget.instamart.item.dependencies;

import android.content.SharedPreferences;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.commonsui.utils.w;
import in.swiggy.android.discovery.usecases.i1;
import in.swiggy.android.exoplayer.b;
import in.swiggy.android.imCart.u;
import in.swiggy.android.imCart.y;
import in.swiggy.android.mvvm.services.k;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    public final b A;
    public final javax.inject.a B;
    public final in.swiggy.android.repositories.interfaces.a C;
    public final c0 D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.pdp.a f74124a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final javax.inject.a f74125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IFeatureFlags f74126d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f74127e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f74128f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f74129g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k f74130h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SharedPreferences f74131i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.analytics.b f74132j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.k f74133k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final javax.inject.a f74134l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.instamart.usecase.c f74135m;
    public final in.swiggy.android.analytics.impl.a n;
    public final w o;
    public final in.swiggy.android.analytics.interfaces.a p;
    public final dagger.a q;
    public final in.swiggy.android.widget.instamart.item.kit.analytics.a r;
    public final in.swiggy.android.commonsui.exoplayerpool.c s;
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b t;
    public final y u;
    public final i1 v;
    public final y w;
    public final u x;
    public final in.swiggy.android.listingkit.interfaces.k y;
    public final in.swiggy.android.analytics.newrelic.b z;

    public a(in.swiggy.android.widget.instamart.item.kit.pdp.a aVar, c cVar, javax.inject.a aVar2, IFeatureFlags iFeatureFlags, dagger.a aVar3, j jVar, i iVar, k kVar, SharedPreferences sharedPreferences, in.swiggy.android.instamart.provider.a aVar4, in.swiggy.android.widget.instamart.item.kit.analytics.b bVar, in.swiggy.android.instamart.repository.k kVar2, javax.inject.a aVar5, in.swiggy.android.instamart.usecase.c cVar2, in.swiggy.android.analytics.impl.a aVar6, w wVar, in.swiggy.android.analytics.interfaces.a aVar7, dagger.a aVar8, in.swiggy.android.widget.instamart.item.kit.analytics.a aVar9, in.swiggy.android.commonsui.exoplayerpool.c cVar3, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar2, y yVar, i1 i1Var, y yVar2, u uVar, in.swiggy.android.listingkit.interfaces.k kVar3, in.swiggy.android.analytics.newrelic.b bVar3, b bVar4, javax.inject.a aVar10, in.swiggy.android.repositories.interfaces.a aVar11, c0 c0Var) {
        aVar.getClass();
        cVar.getClass();
        aVar2.getClass();
        iFeatureFlags.getClass();
        aVar3.getClass();
        jVar.getClass();
        iVar.getClass();
        kVar.getClass();
        sharedPreferences.getClass();
        aVar4.getClass();
        bVar.getClass();
        kVar2.getClass();
        aVar5.getClass();
        aVar6.getClass();
        aVar7.getClass();
        aVar8.getClass();
        aVar9.getClass();
        cVar3.getClass();
        bVar2.getClass();
        uVar.getClass();
        kVar3.getClass();
        bVar3.getClass();
        bVar4.getClass();
        aVar10.getClass();
        aVar11.getClass();
        c0Var.getClass();
        this.f74124a = aVar;
        this.b = cVar;
        this.f74125c = aVar2;
        this.f74126d = iFeatureFlags;
        this.f74127e = aVar3;
        this.f74128f = jVar;
        this.f74129g = iVar;
        this.f74130h = kVar;
        this.f74131i = sharedPreferences;
        this.f74132j = bVar;
        this.f74133k = kVar2;
        this.f74134l = aVar5;
        this.f74135m = cVar2;
        this.n = aVar6;
        this.o = wVar;
        this.p = aVar7;
        this.q = aVar8;
        this.r = aVar9;
        this.s = cVar3;
        this.t = bVar2;
        this.u = yVar;
        this.v = i1Var;
        this.w = yVar2;
        this.x = uVar;
        this.y = kVar3;
        this.z = bVar3;
        this.A = bVar4;
        this.B = aVar10;
        this.C = aVar11;
        this.D = c0Var;
    }

    public final in.swiggy.android.listingkit.handlers.c a() {
        return (in.swiggy.android.listingkit.handlers.c) this.f74134l.get();
    }
}
