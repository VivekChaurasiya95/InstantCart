package com.moengage.core.internal;

import android.app.Activity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24150a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ k(Activity activity) {
        this.f24150a = 0;
        this.b = activity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24150a;
        Activity activity = this.b;
        switch (i2) {
            case 0:
                return "Core_CouponCodeHandler showDialogIfRequired() :  Activity " + activity.getClass().getName() + " is excluded from showing coupon dialog";
            case 1:
                return "Core_ActivityLifeCycleObserver onActivityResumed() : ".concat(activity.getClass().getSimpleName());
            case 2:
                return "Core_ActivityLifeCycleObserver onActivityDestroyed() : ".concat(activity.getClass().getSimpleName());
            case 3:
                return "Core_ActivityLifeCycleObserver onActivityPaused() : ".concat(activity.getClass().getSimpleName());
            case 4:
                return "Core_ActivityLifeCycleObserver onActivityCreated() : ".concat(activity.getClass().getSimpleName());
            case 5:
                return "Core_ActivityLifeCycleObserver onActivityStopped() : ".concat(activity.getClass().getSimpleName());
            case 6:
                return "Core_ActivityLifeCycleObserver onActivityStarted() : ".concat(activity.getClass().getSimpleName());
            case 7:
                return "Core_ActivityLifecycleHandler onDestroyed() : Activity Destroyed: ".concat(activity.getClass().getName());
            case 8:
                return "Core_ActivityLifecycleHandler onStop() : Activity Stopped: ".concat(activity.getClass().getName());
            case 9:
                return "Core_ActivityLifecycleHandler onCreate() : Activity Created: ".concat(activity.getClass().getName());
            case 10:
                return "Core_ActivityLifecycleHandler onStart() :  Activity Start: ".concat(activity.getClass().getName());
            case 11:
                return "Core_GlobalActivityLifecycleObserver onActivityResumed(): ".concat(activity.getClass().getSimpleName());
            case 12:
                return "Core_GlobalActivityLifecycleObserver onActivityDestroyed(): ".concat(activity.getClass().getSimpleName());
            case 13:
                return "Core_GlobalActivityLifecycleObserver onActivityCreated(): ".concat(activity.getClass().getSimpleName());
            case 14:
                return "Core_GlobalActivityLifecycleObserver onActivityStopped(): ".concat(activity.getClass().getSimpleName());
            default:
                return "Core_GlobalActivityLifecycleObserver onActivityStarted(): ".concat(activity.getClass().getSimpleName());
        }
    }

    public /* synthetic */ k(Object obj, Activity activity, int i2) {
        this.f24150a = i2;
        this.b = activity;
    }
}
