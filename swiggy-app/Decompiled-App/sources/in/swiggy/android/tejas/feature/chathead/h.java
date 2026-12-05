package in.swiggy.android.tejas.feature.chathead;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends f {
    private final Throwable data;

    public h(Throwable th) {
        super(0);
        this.data = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Intrinsics.e(this.data, ((h) obj).data);
    }

    public final int hashCode() {
        Throwable th = this.data;
        if (th == null) {
            return 0;
        }
        return th.hashCode();
    }

    public final String toString() {
        return "OnJobComplete(data=" + this.data + ")";
    }
}
