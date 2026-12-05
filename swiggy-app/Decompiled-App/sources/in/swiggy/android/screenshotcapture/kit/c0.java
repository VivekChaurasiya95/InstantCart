package in.swiggy.android.screenshotcapture.kit;

import android.view.View;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f63332a;

    static {
        Set setSynchronizedSet = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        setSynchronizedSet.getClass();
        f63332a = setSynchronizedSet;
    }

    public static void a(View view) {
        if (view == null) {
            return;
        }
        f63332a.remove(view);
    }

    public static void b(View view) {
        if (view == null) {
            return;
        }
        f63332a.add(view);
    }
}
