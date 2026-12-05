package in.swiggy.android.commonsui.utils;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends in.swiggy.android.menupage.fragment.g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Throwable f32553d;

    public c(Throwable th) {
        this.f32553d = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f32553d, ((c) obj).f32553d);
    }

    public final int hashCode() {
        Throwable th = this.f32553d;
        if (th == null) {
            return 0;
        }
        return th.hashCode();
    }

    public final String toString() {
        return "Failure(exception=" + this.f32553d + ")";
    }
}
