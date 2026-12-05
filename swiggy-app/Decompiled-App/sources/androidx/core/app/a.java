package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import com.amazon.android.apay.commonlibrary.commonlib.manager.AppConfigManager;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9587a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ a(Activity activity, int i2) {
        this.f9587a = i2;
        this.b = activity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        ?? r5;
        ?? r4;
        int i2 = this.f9587a;
        Activity activity = this.b;
        switch (i2) {
            case 0:
                if (activity.isFinishing()) {
                    return;
                }
                Handler handler = f.f9619g;
                Method method = f.f9618f;
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 28) {
                    activity.recreate();
                    return;
                }
                Application application = 27;
                e eVar = 26;
                if (((i3 != 26 && i3 != 27) || method != null) && (f.f9617e != null || f.f9616d != null)) {
                    try {
                        Object obj2 = f.f9615c.get(activity);
                        if (obj2 != null && (obj = f.b.get(activity)) != null) {
                            application = activity.getApplication();
                            eVar = new e(activity);
                            application.registerActivityLifecycleCallbacks(eVar);
                            int i4 = 1;
                            handler.post(new com.google.common.util.concurrent.h(i4, eVar, obj2));
                            if (i3 != 26 && i3 != 27) {
                                i4 = 0;
                            }
                            int i5 = 2;
                            try {
                                if (i4 != 0) {
                                    try {
                                        Boolean bool = Boolean.FALSE;
                                        method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                    } catch (Throwable th) {
                                        th = th;
                                        r4 = application;
                                        r5 = eVar;
                                        handler.post(new androidx.camera.core.impl.utils.futures.j(i5, (Object) r4, (Object) r5));
                                        throw th;
                                    }
                                } else {
                                    activity.recreate();
                                }
                                handler.post(new androidx.camera.core.impl.utils.futures.j(i5, application, eVar));
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                r4 = application;
                                r5 = eVar;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                activity.recreate();
                return;
            default:
                AppConfigManager appConfigManager = new AppConfigManager();
                Context applicationContext = activity.getApplicationContext();
                applicationContext.getClass();
                appConfigManager.createArcusConnection(applicationContext, com.amazon.android.amazonpay.api.a.b);
                return;
        }
    }
}
