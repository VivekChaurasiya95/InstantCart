package androidx.transition;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import androidx.appcompat.widget.q2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0 f12095a;
    public static final q2 b;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f12095a = new h0();
        } else {
            f12095a = new g0();
        }
        b = new q2(Float.class, "translationAlpha", 6);
        new q2(Rect.class, "clipBounds", 7);
    }

    public static void a(View view, int i2, int i3, int i4, int i5) {
        f12095a.H(view, i2, i3, i4, i5);
    }

    public static void b(View view, int i2) {
        f12095a.I(view, i2);
    }
}
