package in.swiggy.android.compose.navigation;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.l;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.channels.e f33835a = l.a(-2, 4, BufferOverflow.SUSPEND);
    public String b = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f33835a, cVar.f33835a) && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f33835a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "OwnerState(results=" + this.f33835a + ", pendingRequestId=" + this.b + ")";
    }
}
