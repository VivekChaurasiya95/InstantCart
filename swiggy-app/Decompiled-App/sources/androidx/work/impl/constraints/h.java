package androidx.work.impl.constraints;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import androidx.work.r;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f12545a = new h();
    public static final Object b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f12546c = new LinkedHashMap();

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        List<Map.Entry> listE0;
        network.getClass();
        networkCapabilities.getClass();
        r.e().a(l.f12551a, "NetworkRequestConstraintController onCapabilitiesChanged callback");
        synchronized (b) {
            listE0 = CollectionsKt.E0(f12546c.entrySet());
        }
        for (Map.Entry entry : listE0) {
            ((Function1) entry.getValue()).invoke(((NetworkRequest) entry.getKey()).canBeSatisfiedBy(networkCapabilities) ? a.f12530a : new b(7));
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        List listE0;
        network.getClass();
        r.e().a(l.f12551a, "NetworkRequestConstraintController onLost callback");
        synchronized (b) {
            listE0 = CollectionsKt.E0(f12546c.values());
        }
        Iterator it = listE0.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(new b(7));
        }
    }
}
