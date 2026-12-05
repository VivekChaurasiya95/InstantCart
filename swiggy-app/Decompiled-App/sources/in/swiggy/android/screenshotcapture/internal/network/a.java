package in.swiggy.android.screenshotcapture.internal.network;

import android.app.Application;
import android.net.ConnectivityManager;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConnectivityManager f63106a;

    public a(Application application) {
        application.getClass();
        Object systemService = application.getSystemService("connectivity");
        this.f63106a = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
    }
}
