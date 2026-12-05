package kotlin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class v implements Comparable {

    @NotNull
    public static final u b = new u(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f87598a;

    public /* synthetic */ v(long j2) {
        this.f87598a = j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Intrinsics.g(this.f87598a ^ Long.MIN_VALUE, ((v) obj).f87598a ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v) {
            return this.f87598a == ((v) obj).f87598a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f87598a);
    }

    public final String toString() {
        return com.facebook.appevents.internal.e.Y(10, this.f87598a);
    }
}
