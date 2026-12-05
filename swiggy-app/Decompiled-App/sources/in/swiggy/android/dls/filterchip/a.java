package in.swiggy.android.dls.filterchip;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f45020a;

    public a(Drawable drawable) {
        drawable.getClass();
        this.f45020a = drawable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f45020a, ((a) obj).f45020a);
    }

    public final int hashCode() {
        return this.f45020a.hashCode();
    }

    public final String toString() {
        return "Outlined(drawable=" + this.f45020a + ")";
    }
}
