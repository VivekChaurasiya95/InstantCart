package androidx.core.view;

import android.os.Build;
import android.view.DisplayCutout;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DisplayCutout f9955a;

    public k(DisplayCutout displayCutout) {
        this.f9955a = displayCutout;
    }

    public final androidx.core.graphics.c a() {
        return Build.VERSION.SDK_INT >= 30 ? androidx.core.graphics.c.d(i.b(this.f9955a)) : androidx.core.graphics.c.f9750e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        return this.f9955a.equals(((k) obj).f9955a);
    }

    public final int hashCode() {
        return this.f9955a.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f9955a + "}";
    }
}
