package in.swiggy.dls.componentkit.menuitem;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class r extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f81125a;

    public r(Drawable drawable) {
        drawable.getClass();
        this.f81125a = drawable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && Intrinsics.e(this.f81125a, ((r) obj).f81125a);
    }

    public final int hashCode() {
        return this.f81125a.hashCode();
    }

    public final String toString() {
        return "LocalAsset(drawable=" + this.f81125a + ")";
    }
}
