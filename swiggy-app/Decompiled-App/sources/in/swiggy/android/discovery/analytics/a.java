package in.swiggy.android.discovery.analytics;

import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f41631a;
    public final WeakReference b;

    public a(DiscoveryFragment discoveryFragment, String str) {
        discoveryFragment.getClass();
        str.getClass();
        this.f41631a = str;
        this.b = new WeakReference(discoveryFragment);
    }
}
