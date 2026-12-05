package androidx.compose.ui.platform;

import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r0 {
    public static float a(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHandwritingGestureLineMargin();
    }

    public static float b(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHandwritingSlop();
    }
}
