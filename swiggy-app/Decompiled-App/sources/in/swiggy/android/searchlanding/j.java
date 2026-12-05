package in.swiggy.android.searchlanding;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class j extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f63699a;

    public j(Drawable drawable) {
        drawable.getClass();
        this.f63699a = drawable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && Intrinsics.e(this.f63699a, ((j) obj).f63699a);
    }

    public final int hashCode() {
        return this.f63699a.hashCode();
    }

    public final String toString() {
        return "Show(drawable=" + this.f63699a + ")";
    }
}
