package in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.resolver.DiscoveryScreenResolver;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;

/* JADX INFO: loaded from: classes.dex */
public final class c implements in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DiscoveryScreenResolver f41829a;
    public final in.swiggy.android.apputils.bottombar.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.deeplink.interfaces.b f41830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IFeatureFlags f41831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b f41832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.a f41833f;

    public c(DiscoveryScreenResolver discoveryScreenResolver, in.swiggy.android.apputils.bottombar.d dVar, in.swiggy.android.deeplink.interfaces.b bVar, IFeatureFlags iFeatureFlags, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar2, dagger.a aVar) {
        dVar.getClass();
        bVar.getClass();
        iFeatureFlags.getClass();
        bVar2.getClass();
        aVar.getClass();
        this.f41829a = discoveryScreenResolver;
        this.b = dVar;
        this.f41830c = bVar;
        this.f41831d = iFeatureFlags;
        this.f41832e = bVar2;
        this.f41833f = aVar;
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.a
    public final boolean a(String str) {
        str.getClass();
        return this.f41829a.resolve(str);
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.a
    public final String b(String str) {
        str.getClass();
        for (BottomBarInfo bottomBarInfo : this.b.b()) {
            String link = bottomBarInfo.getCta().getLink();
            if (link == null) {
                link = "";
            }
            if (in.swiggy.android.widget.grid.meals.view.di.a.r(((in.swiggy.android.deeplinks.a) this.f41830c).e(link), str, this.f41831d, this.f41832e, this.f41833f)) {
                String link2 = bottomBarInfo.getCta().getLink();
                return link2 == null ? "" : link2;
            }
        }
        return null;
    }
}
