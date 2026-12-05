package androidx.compose.foundation;

import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes3.dex */
public abstract class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f4307a = ViewConfiguration.getScrollFriction();
    public static final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final double f4308c;

    static {
        double dLog = Math.log(0.78d) / Math.log(0.9d);
        b = dLog;
        f4308c = dLog - 1.0d;
    }
}
