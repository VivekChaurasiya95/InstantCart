package in.swiggy.android.utils;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static h f68024g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f68025a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f68026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Handler f68027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CopyOnWriteArrayList f68028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public defpackage.i f68029f;

    public static h a() {
        h hVar = f68024g;
        if (hVar != null) {
            return hVar;
        }
        defpackage.e.f("AppResume is not initialised - invoke at least once with parameterised init/get");
        return null;
    }

    public static h b(Context context) {
        h hVar = f68024g;
        if (hVar != null) {
            return hVar;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof Application) {
            c((Application) applicationContext);
        }
        defpackage.e.f("AppResume is not initialised and cannot obtain the Application object");
        return null;
    }

    public static void c(Application application) {
        if (f68024g == null) {
            h hVar = new h();
            hVar.f68025a = false;
            hVar.b = false;
            hVar.f68026c = true;
            hVar.f68027d = new Handler();
            hVar.f68028e = new CopyOnWriteArrayList();
            f68024g = hVar;
            application.registerActivityLifecycleCallbacks(hVar);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Handler handler = this.f68027d;
        this.f68026c = true;
        defpackage.i iVar = this.f68029f;
        if (iVar != null) {
            handler.removeCallbacks(iVar);
        }
        defpackage.i iVar2 = new defpackage.i(this, 23);
        this.f68029f = iVar2;
        handler.postDelayed(iVar2, 500L);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreCreated(Activity activity, Bundle bundle) {
        if (this.f68025a) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            androidx.work.impl.utils.a.h(activity.getApplication());
        }
        this.f68025a = true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        this.f68026c = false;
        boolean z = this.b;
        this.b = true;
        defpackage.i iVar = this.f68029f;
        if (iVar != null) {
            this.f68027d.removeCallbacks(iVar);
        }
        if (z) {
            return;
        }
        Iterator it = this.f68028e.iterator();
        while (it.hasNext()) {
            try {
                ((g) it.next()).b();
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
