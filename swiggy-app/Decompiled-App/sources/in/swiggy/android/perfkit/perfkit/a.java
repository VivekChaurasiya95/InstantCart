package in.swiggy.android.perfkit.perfkit;

import android.app.Activity;
import android.content.Context;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.ForceUpdateActivity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f61941a;
    public final dagger.a b;

    public a(Context context, dagger.a aVar, dagger.a aVar2) {
        context.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.f61941a = aVar;
        this.b = aVar2;
    }

    public final void a(Context context, String str) {
        Activity activity;
        context.getClass();
        String value = ((IFeatureFlags) this.f61941a.get()).getValue("enable_new_app_update_popup_flow");
        boolean z = value != null && Boolean.parseBoolean(value);
        d0 d0VarA = in.swiggy.android.commons.utils.f.a();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        Activity activity2 = null;
        n.w(d0VarA, kotlinx.coroutines.scheduling.d.f88225a, null, new EarlyCrashRecoveryHandler$clearDefaultSharedPref$1(context, null), 2);
        Context applicationContext = context.getApplicationContext();
        CommonAppApplication commonAppApplication = applicationContext instanceof CommonAppApplication ? (CommonAppApplication) applicationContext : null;
        if (commonAppApplication != null && (activity = (Activity) commonAppApplication.Q.get()) != null && commonAppApplication.S && !activity.isFinishing() && !activity.isDestroyed()) {
            activity2 = activity;
        }
        if (activity2 == null) {
            w.e("AppStartUpTracer", "Skipping early-crash recovery popup: no foreground activity");
        } else {
            String str2 = ForceUpdateActivity.x;
            _COROUTINE.a.w(activity2, str, z);
        }
    }

    public final void b(String str) {
        d0 d0VarA = in.swiggy.android.commons.utils.f.a();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        n.w(d0VarA, kotlinx.coroutines.scheduling.d.f88225a, null, new EarlyCrashRecoveryHandler$sendCrashEvent$1(this, str, null), 2);
    }
}
