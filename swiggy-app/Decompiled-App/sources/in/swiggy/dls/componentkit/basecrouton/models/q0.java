package in.swiggy.dls.componentkit.basecrouton.models;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class q0 extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f80130a;

    public q0(List list) {
        list.getClass();
        this.f80130a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q0) && Intrinsics.e(this.f80130a, ((q0) obj).f80130a);
    }

    public final int hashCode() {
        return this.f80130a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("MultiText(segments=", ")", this.f80130a);
    }
}
