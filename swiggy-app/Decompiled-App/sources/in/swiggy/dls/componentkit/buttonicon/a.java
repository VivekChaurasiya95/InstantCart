package in.swiggy.dls.componentkit.buttonicon;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f80246a;

    public a(Drawable drawable) {
        this.f80246a = drawable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f80246a, ((a) obj).f80246a);
    }

    public final int hashCode() {
        Drawable drawable = this.f80246a;
        if (drawable == null) {
            return 0;
        }
        return drawable.hashCode();
    }

    public final String toString() {
        return "Image(image=" + this.f80246a + ")";
    }
}
