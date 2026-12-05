package androidx.compose.ui.platform;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8079a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ l(int i2, Function0 function0) {
        this.f8079a = i2;
        this.b = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f8079a;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                Class cls = u.u2;
                function0.invoke();
                break;
            case 1:
                function0.invoke();
                break;
            case 2:
                try {
                    function0.invoke();
                } catch (Throwable th) {
                    in.swiggy.android.commons.utils.w.l("NewrelicPerformanceUtils", th);
                    return;
                }
                break;
            case 3:
                try {
                    function0.invoke();
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l("SystemThemeTracker", e2);
                    return;
                }
                break;
            default:
                function0.invoke();
                break;
        }
    }
}
