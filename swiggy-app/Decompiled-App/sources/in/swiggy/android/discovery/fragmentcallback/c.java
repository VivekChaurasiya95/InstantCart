package in.swiggy.android.discovery.fragmentcallback;

import in.swiggy.android.commonapp.databinding.z0;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.usecases.q;
import in.swiggy.android.discovery_kit.CollectionType;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DiscoveryFragment f41943a;
    public final q b;

    public c(DiscoveryFragment discoveryFragment, q qVar) {
        discoveryFragment.getClass();
        qVar.getClass();
        this.f41943a = discoveryFragment;
        this.b = qVar;
    }

    @Override // in.swiggy.android.discovery.fragmentcallback.f
    public final void a() {
        q qVar = this.b;
        if (qVar.g() == CollectionType.QUICKS || qVar.g() == CollectionType.QUICKS_OFFERZONE) {
            return;
        }
        DiscoveryFragment discoveryFragment = this.f41943a;
        ((z0) discoveryFragment.t1()).y.o(new a(discoveryFragment, 0));
    }
}
