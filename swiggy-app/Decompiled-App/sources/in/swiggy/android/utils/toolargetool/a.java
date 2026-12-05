package in.swiggy.android.utils.toolargetool;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.commons.utils.w;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f68095a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f68096c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f68097d;

    public a(in.swiggy.android.mxn_common.helpers.b bVar, in.swiggy.android.analytics.newrelic.b bVar2) {
        this.f68095a = bVar2;
        this.b = new b(bVar, bVar2);
    }

    public final void a(Activity activity) {
        try {
            Bundle bundle = (Bundle) this.f68096c.remove(activity);
            if (bundle == null || in.swiggy.android.notificationkit.processors.b.K(bundle).b <= 50000) {
                return;
            }
            activity.getClass();
            String str = activity.getClass().getSimpleName() + ".onSaveInstanceState wrote: " + d.i(bundle);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("fragment_too_large_event", str);
            this.f68095a.a("too_large_event", linkedHashMap);
            w.e("ActivitySavedStateLogge", String.valueOf(m.r().c(linkedHashMap)));
        } catch (RuntimeException e2) {
            w.l("ActivitySavedStateLogge", e2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        b bVar;
        activity.getClass();
        if (!(activity instanceof FragmentActivity) || (bVar = this.b) == null) {
            return;
        }
        ((FragmentActivity) activity).getSupportFragmentManager().registerFragmentLifecycleCallbacks(bVar, true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        activity.getClass();
        a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
        if (this.f68097d) {
            this.f68096c.put(activity, bundle);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
        a(activity);
    }
}
