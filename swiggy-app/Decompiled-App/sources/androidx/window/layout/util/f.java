package androidx.window.layout.util;

import android.content.ContextWrapper;
import android.graphics.Rect;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements e, g {
    public static final f b = new f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f12330c = new f();

    @Override // androidx.window.layout.util.g
    public androidx.window.layout.a a(ContextWrapper contextWrapper, e eVar) {
        eVar.getClass();
        WindowManager windowManager = contextWrapper.isUiContext() ? (WindowManager) contextWrapper.getSystemService(WindowManager.class) : (WindowManager) contextWrapper.getApplicationContext().getSystemService(WindowManager.class);
        Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
        bounds.getClass();
        return new androidx.window.layout.a(bounds, windowManager.getCurrentWindowMetrics().getDensity());
    }

    @Override // androidx.window.layout.util.e
    public float c(ContextWrapper contextWrapper) {
        return ((WindowManager) contextWrapper.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getDensity();
    }
}
