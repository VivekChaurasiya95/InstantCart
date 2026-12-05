package kotlinx.coroutines.channels;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f87761a;

    public f(Throwable th) {
        this.f87761a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return Intrinsics.e(this.f87761a, ((f) obj).f87761a);
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f87761a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // kotlinx.coroutines.channels.g
    public final String toString() {
        return "Closed(" + this.f87761a + ')';
    }
}
