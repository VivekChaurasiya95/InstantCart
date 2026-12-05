package androidx.camera.view;

import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.camera.core.s0;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Window f2016a;
    public m b;

    /* JADX INFO: Access modifiers changed from: private */
    public float getBrightness() {
        Window window = this.f2016a;
        if (window != null) {
            return window.getAttributes().screenBrightness;
        }
        in.swiggy.android.instamart_widgets.di.b.u("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
        return Float.NaN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBrightness(float f2) {
        if (this.f2016a == null) {
            in.swiggy.android.instamart_widgets.di.b.u("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
            return;
        }
        if (Float.isNaN(f2)) {
            in.swiggy.android.instamart_widgets.di.b.u("ScreenFlashView", "setBrightness: value is NaN!");
            return;
        }
        WindowManager.LayoutParams attributes = this.f2016a.getAttributes();
        attributes.screenBrightness = f2;
        this.f2016a.setAttributes(attributes);
        in.swiggy.android.instamart_widgets.di.b.s("ScreenFlashView", "Brightness set to " + attributes.screenBrightness);
    }

    private void setScreenFlashUiInfo(s0 s0Var) {
        in.swiggy.android.instamart_widgets.di.b.s("ScreenFlashView", "setScreenFlashUiInfo: mCameraController is null!");
    }

    public s0 getScreenFlash() {
        return this.b;
    }

    public long getVisibilityRampUpAnimationDurationMillis() {
        return 1000L;
    }

    public void setController(a aVar) {
        in.swiggy.android.nux.fragments.b.v();
    }

    public void setScreenFlashWindow(Window window) {
        in.swiggy.android.nux.fragments.b.v();
        if (this.f2016a != window) {
            this.b = window == null ? null : new m(this);
        }
        this.f2016a = window;
        setScreenFlashUiInfo(getScreenFlash());
    }
}
