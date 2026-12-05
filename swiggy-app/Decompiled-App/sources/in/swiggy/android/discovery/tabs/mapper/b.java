package in.swiggy.android.discovery.tabs.mapper;

import android.os.Bundle;
import in.swiggy.android.dash.tracking.cards.viewmodels.l;
import in.swiggy.android.deeplinks.resolver.DiscoveryScreenResolver;
import in.swiggy.android.discovery.f;
import in.swiggy.android.perfmetrics.g;
import in.swiggy.android.perfmetrics.h;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.discovery.tabs.mapper.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.instamart.deeplink.a f42618a;
    public final DiscoveryScreenResolver b;

    public b(in.swiggy.android.instamart.deeplink.a aVar, DiscoveryScreenResolver discoveryScreenResolver) {
        aVar.getClass();
        this.f42618a = aVar;
        this.b = discoveryScreenResolver;
    }

    @Override // in.swiggy.android.discovery.tabs.mapper.interfaces.a
    public final boolean a(String str) {
        return this.b.resolve(this.f42618a.g(str));
    }

    @Override // in.swiggy.android.discovery.tabs.mapper.interfaces.a
    public final Bundle b(String str) {
        str.getClass();
        Bundle bundle = new Bundle();
        in.swiggy.android.discovery.b.K(str, bundle, false);
        return bundle;
    }

    @Override // in.swiggy.android.discovery.tabs.mapper.interfaces.a
    public final Function0 c(String str) {
        str.getClass();
        String strConcat = "discovery-fragment-".concat(f.b(str));
        in.swiggy.android.perfmetrics.b bVar = h.f62120a;
        h.b(new g("", strConcat));
        return new l(16, this, str);
    }
}
