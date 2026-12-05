package androidx.work.multiprocess;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public class RemoteWorkManagerService extends Service {
    public static final String b = androidx.work.r.g("RemoteWorkManagerService");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f12859a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        androidx.work.r.e().f(b, "Binding to RemoteWorkManager");
        return this.f12859a;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.f12859a = new u(this);
    }
}
