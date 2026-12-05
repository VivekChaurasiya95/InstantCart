package androidx.compose.ui.platform;

import android.view.MotionEvent;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b2 f8003a = new b2();

    public final boolean a(@NotNull MotionEvent motionEvent, int i2) {
        return (Float.floatToRawIntBits(motionEvent.getRawX(i2)) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(motionEvent.getRawY(i2)) & Integer.MAX_VALUE) < 2139095040;
    }
}
