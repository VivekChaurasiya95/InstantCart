package in.swiggy.android.discovery.tabs.transformers;

import in.swiggy.android.deeplinks.resolver.DashWebLinkResolver;
import in.swiggy.android.deeplinks.resolver.DiscoveryScreenResolver;
import in.swiggy.android.discovery.tabs.c;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42620a = 0;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f42621c;

    public a(dagger.a aVar, dagger.a aVar2) {
        aVar.getClass();
        aVar2.getClass();
        this.b = aVar;
        this.f42621c = aVar2;
    }

    public a(DashWebLinkResolver dashWebLinkResolver, c cVar) {
        cVar.getClass();
        this.b = dashWebLinkResolver;
        this.f42621c = cVar;
    }

    public a(DiscoveryScreenResolver discoveryScreenResolver, c cVar) {
        cVar.getClass();
        this.b = discoveryScreenResolver;
        this.f42621c = cVar;
    }
}
