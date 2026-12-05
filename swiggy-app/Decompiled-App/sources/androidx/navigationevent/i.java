package androidx.navigationevent;

import android.os.Build;
import android.window.BackEvent;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i {
    public static final b a(BackEvent backEvent) {
        backEvent.getClass();
        return new b(backEvent.getProgress(), backEvent.getTouchX(), backEvent.getTouchY(), backEvent.getSwipeEdge(), Build.VERSION.SDK_INT >= 36 ? backEvent.getFrameTimeMillis() : 0L);
    }
}
