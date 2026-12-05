package androidx.core.app;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Bundle;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class a1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f9589d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static z0 f9592g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9593a;
    public final NotificationManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f9588c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static HashSet f9590e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f9591f = new Object();

    public a1(Context context) {
        this.f9593a = context;
        this.b = (NotificationManager) context.getSystemService("notification");
    }

    public final void a(int i2, Notification notification) {
        Bundle bundleB = g.b(notification);
        if (bundleB == null || !bundleB.getBoolean("android.support.useSideChannel")) {
            this.b.notify(null, i2, notification);
            return;
        }
        w0 w0Var = new w0(this.f9593a.getPackageName(), i2, notification);
        synchronized (f9591f) {
            try {
                if (f9592g == null) {
                    f9592g = new z0(this.f9593a.getApplicationContext());
                }
                f9592g.b(w0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.b.cancel(null, i2);
    }
}
