package androidx.compose.foundation.text.selection;

import androidx.compose.animation.core.x1;

/* JADX INFO: loaded from: classes.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.animation.core.l f5151a = new androidx.compose.animation.core.l(Float.NaN, Float.NaN);
    public static final x1 b = new x1(new androidx.compose.foundation.text.v0(6), new androidx.compose.foundation.text.v0(7));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f5152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.compose.animation.core.x0 f5153d;

    static {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.01f)) << 32) | (((long) Float.floatToRawIntBits(0.01f)) & 4294967295L);
        f5152c = jFloatToRawIntBits;
        f5153d = new androidx.compose.animation.core.x0(new androidx.compose.ui.geometry.b(jFloatToRawIntBits));
    }
}
