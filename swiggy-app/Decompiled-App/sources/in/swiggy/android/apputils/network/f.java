package in.swiggy.android.apputils.network;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f30374a = new AtomicBoolean(false);
    public static final q0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static ConnectivityManager f30375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q0 f30376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f30377e;

    static {
        q0 q0VarA = i.a(c.f30373a);
        b = q0VarA;
        f30376d = q0VarA;
        f30377e = new e();
    }

    public static final void a() {
        ConnectivityManager connectivityManager = f30375c;
        if (connectivityManager != null) {
            d dVarC = c(connectivityManager);
            q0 q0Var = b;
            q0Var.getClass();
            q0Var.l(null, dVarC);
        }
    }

    public static d b() {
        ConnectivityManager connectivityManager = f30375c;
        q0 q0Var = b;
        if (connectivityManager != null) {
            d dVarC = c(connectivityManager);
            q0Var.getClass();
            q0Var.l(null, dVarC);
        }
        return (d) q0Var.getValue();
    }

    public static d c(ConnectivityManager connectivityManager) {
        NetworkCapabilities networkCapabilities;
        try {
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null) {
                boolean zHasCapability = networkCapabilities.hasCapability(12);
                boolean z = true;
                if (!networkCapabilities.hasTransport(1) && !networkCapabilities.hasTransport(0) && !networkCapabilities.hasTransport(3) && !networkCapabilities.hasTransport(4) && (Build.VERSION.SDK_INT < 26 || !networkCapabilities.hasTransport(2))) {
                    z = false;
                }
                if (zHasCapability && z) {
                    return a.f30371a;
                }
            }
            return b.f30372a;
        } catch (Exception e2) {
            w.l("NetworkStateMonitor", e2);
            return c.f30373a;
        }
    }

    public static boolean d(IFeatureFlags iFeatureFlags) {
        return com.airbnb.lottie.compose.a.C(iFeatureFlags, "auto_network_retry_kill_switch", false);
    }
}
