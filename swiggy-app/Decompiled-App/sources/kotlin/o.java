package kotlin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements Comparable {

    @NotNull
    public static final n b = new n(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f87467a;

    public /* synthetic */ o(byte b2) {
        this.f87467a = b2;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return Intrinsics.f(this.f87467a & 255, ((o) obj).f87467a & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.f87467a == ((o) obj).f87467a;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.f87467a);
    }

    public final String toString() {
        return String.valueOf(this.f87467a & 255);
    }
}
