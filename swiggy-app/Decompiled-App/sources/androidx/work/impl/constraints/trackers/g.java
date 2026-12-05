package androidx.work.impl.constraints.trackers;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import androidx.work.r;
import com.bumptech.glide.manager.p;
import com.bumptech.glide.util.n;

/* JADX INFO: loaded from: classes.dex */
public final class g extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12563a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i2) {
        this.f12563a = i2;
        this.b = obj;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        switch (this.f12563a) {
            case 1:
                n.f().post(new p(this, true));
                break;
            default:
                super.onAvailable(network);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        switch (this.f12563a) {
            case 0:
                network.getClass();
                networkCapabilities.getClass();
                r.e().a(i.f12566a, "Network capabilities changed: " + networkCapabilities);
                h hVar = (h) this.b;
                hVar.b(Build.VERSION.SDK_INT >= 28 ? new androidx.work.impl.constraints.f(networkCapabilities.hasCapability(12), networkCapabilities.hasCapability(16), !networkCapabilities.hasCapability(11), networkCapabilities.hasCapability(18)) : i.a(hVar.f12564f));
                break;
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        switch (this.f12563a) {
            case 0:
                network.getClass();
                r.e().a(i.f12566a, "Network connection lost");
                h hVar = (h) this.b;
                hVar.b(i.a(hVar.f12564f));
                break;
            default:
                n.f().post(new p(this, false));
                break;
        }
    }
}
