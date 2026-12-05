package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class da extends fa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.error.s f34819a;

    public da(in.swiggy.android.tejas.commons.error.s sVar) {
        this.f34819a = sVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof da) && Intrinsics.e(this.f34819a, ((da) obj).f34819a);
    }

    public final int hashCode() {
        in.swiggy.android.tejas.commons.error.s sVar = this.f34819a;
        if (sVar == null) {
            return 0;
        }
        return sVar.hashCode();
    }

    public final String toString() {
        return "LoadFailed(error=" + this.f34819a + ")";
    }
}
