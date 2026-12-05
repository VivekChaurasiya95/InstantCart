package coil3.network;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final b b = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f13718a;

    public b() {
        this.f13718a = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return Intrinsics.e(this.f13718a, ((b) obj).f13718a);
        }
        return false;
    }

    public final int hashCode() {
        m mVar = this.f13718a;
        if (mVar != null) {
            return mVar.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "WriteResult(response=" + this.f13718a + ")";
    }

    public b(m mVar) {
        this.f13718a = mVar;
    }
}
