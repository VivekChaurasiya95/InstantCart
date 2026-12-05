package androidx.lifecycle.viewmodel.navigation3;

import android.app.Activity;
import android.app.Application;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10883a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ b(Activity activity) {
        this.f10883a = 0;
        this.b = activity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f10883a;
        Activity activity = this.b;
        switch (i2) {
            case 0:
                return Boolean.valueOf(ViewModelStoreNavEntryDecoratorDefaults.removeViewModelStoreOnPop$lambda$0$0(activity));
            case 1:
                return "Core_ActivityLifeCycleObserver onActivitySaveInstanceState() : ".concat(activity.getClass().getSimpleName());
            default:
                return "Core_GlobalActivityLifecycleObserver onActivitySaveInstanceState(): ".concat(activity.getClass().getSimpleName());
        }
    }

    public /* synthetic */ b(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks, Activity activity, int i2) {
        this.f10883a = i2;
        this.b = activity;
    }
}
