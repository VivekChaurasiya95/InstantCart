package kotlin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements Comparable {

    @NotNull
    public static final r b = new r(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f87504a;

    public /* synthetic */ s(int i2) {
        this.f87504a = i2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Intrinsics.f(this.f87504a ^ Integer.MIN_VALUE, ((s) obj).f87504a ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s) {
            return this.f87504a == ((s) obj).f87504a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f87504a);
    }

    public final String toString() {
        return String.valueOf(((long) this.f87504a) & 4294967295L);
    }
}
