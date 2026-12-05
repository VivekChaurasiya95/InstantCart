package androidx.work.impl.constraints;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.work.r;
import com.mixpanel.android.sessionreplay.logging.LogLevel;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f12539c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12540a;
    public final Object b;

    public d(Function1 function1) {
        this.f12540a = 0;
        this.b = function1;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        int i2 = this.f12540a;
        Object obj = this.b;
        switch (i2) {
            case 1:
                in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a.l((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a) obj, network, true);
                break;
            case 2:
                network.getClass();
                com.bumptech.glide.manager.a aVar = (com.bumptech.glide.manager.a) obj;
                NetworkCapabilities networkCapabilities = ((ConnectivityManager) aVar.f15497c).getNetworkCapabilities(network);
                aVar.f15496a = networkCapabilities != null ? networkCapabilities.hasCapability(12) : false;
                boolean zHasTransport = networkCapabilities != null ? networkCapabilities.hasTransport(1) : false;
                aVar.b = zHasTransport;
                ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.DEBUG, "Internet Connected: " + aVar.f15496a + ", Using WiFi: " + zHasTransport);
                break;
            default:
                super.onAvailable(network);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        switch (this.f12540a) {
            case 0:
                network.getClass();
                networkCapabilities.getClass();
                r.e().a(l.f12551a, "NetworkRequestConstraintController onCapabilitiesChanged callback");
                ((Function1) this.b).invoke(a.f12530a);
                break;
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        int i2 = this.f12540a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                network.getClass();
                r.e().a(l.f12551a, "NetworkRequestConstraintController onLost callback");
                ((Function1) obj).invoke(new b(7));
                break;
            case 1:
                in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a.l((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a) obj, network, false);
                break;
            default:
                network.getClass();
                com.bumptech.glide.manager.a aVar = (com.bumptech.glide.manager.a) obj;
                aVar.f15496a = false;
                aVar.b = false;
                ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.DEBUG, "Internet Connected: false, Using WiFi: false");
                break;
        }
    }

    public /* synthetic */ d(Object obj, int i2) {
        this.f12540a = i2;
        this.b = obj;
    }
}
