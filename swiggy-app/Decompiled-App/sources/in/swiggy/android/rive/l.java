package in.swiggy.android.rive;

import app.rive.runtime.kotlin.RiveAnimationView;
import app.rive.runtime.kotlin.controllers.RiveFileController;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62931a;
    public final /* synthetic */ RiveAnimationView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f62932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f62933d;

    public /* synthetic */ l(RiveAnimationView riveAnimationView, String str, float f2, int i2) {
        this.f62931a = i2;
        this.b = riveAnimationView;
        this.f62932c = str;
        this.f62933d = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f62931a;
        RiveAnimationView riveAnimationView = this.b;
        switch (i2) {
            case 0:
                String str = this.f62932c;
                boolean zV = in.swiggy.android.swiggylynx.utils.f.v(riveAnimationView, str);
                float f2 = this.f62933d;
                if (zV) {
                    try {
                        RiveFileController.setNumberState$default(riveAnimationView.getController(), str, "tilt_input", f2, null, 8, null);
                        break;
                    } catch (Exception unused) {
                    }
                }
                riveAnimationView.postDelayed(new l(riveAnimationView, str, f2, 1), 150L);
                break;
            default:
                float f3 = this.f62933d;
                String str2 = this.f62932c;
                if (in.swiggy.android.swiggylynx.utils.f.v(riveAnimationView, str2) && in.swiggy.android.swiggylynx.utils.f.v(riveAnimationView, str2)) {
                    try {
                        RiveFileController.setNumberState$default(riveAnimationView.getController(), str2, "tilt_input", f3, null, 8, null);
                    } catch (Exception unused2) {
                        return;
                    }
                    break;
                }
                break;
        }
    }
}
