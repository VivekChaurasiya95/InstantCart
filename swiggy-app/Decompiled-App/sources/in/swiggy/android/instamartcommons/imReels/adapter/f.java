package in.swiggy.android.instamartcommons.imReels.adapter;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.instamartcommons.imReels.model.a f55136a;

    public f(in.swiggy.android.instamartcommons.imReels.model.a aVar) {
        aVar.getClass();
        this.f55136a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Intrinsics.e(this.f55136a, ((f) obj).f55136a);
    }

    public final int hashCode() {
        return this.f55136a.hashCode();
    }

    public final String toString() {
        return "Video(data=" + this.f55136a + ")";
    }
}
