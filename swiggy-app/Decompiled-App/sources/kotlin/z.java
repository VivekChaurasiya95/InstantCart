package kotlin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class z implements Comparable {

    @NotNull
    public static final y b = new y(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final short f87601a;

    public /* synthetic */ z(short s) {
        this.f87601a = s;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return Intrinsics.f(this.f87601a & 65535, ((z) obj).f87601a & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z) {
            return this.f87601a == ((z) obj).f87601a;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.f87601a);
    }

    public final String toString() {
        return String.valueOf(this.f87601a & 65535);
    }
}
