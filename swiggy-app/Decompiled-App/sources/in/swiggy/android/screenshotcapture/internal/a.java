package in.swiggy.android.screenshotcapture.internal;

import android.app.Application;
import com.google.android.gms.analytics.g;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference f62997a;
    public final CopyOnWriteArrayList b;

    public a(Application application) {
        application.getClass();
        this.f62997a = new WeakReference(null);
        this.b = new CopyOnWriteArrayList();
        application.registerActivityLifecycleCallbacks(new g(this, 1));
    }
}
