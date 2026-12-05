package in.swiggy.android.screenshotcapture.kit;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class u {
    public static ScreenshotState a(String str) {
        Object next;
        Iterator<E> it = ScreenshotState.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((ScreenshotState) next).name(), str));
        ScreenshotState screenshotState = (ScreenshotState) next;
        return screenshotState == null ? ScreenshotState.PENDING : screenshotState;
    }
}
