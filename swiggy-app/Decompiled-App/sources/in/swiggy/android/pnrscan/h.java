package in.swiggy.android.pnrscan;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class h {

    @NotNull
    public static final g Companion = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f62188a;

    public /* synthetic */ h(int i2, String str) {
        if ((i2 & 1) == 0) {
            this.f62188a = null;
        } else {
            this.f62188a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Intrinsics.e(this.f62188a, ((h) obj).f62188a);
    }

    public final int hashCode() {
        String str = this.f62188a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("IrctcPnrScanResponsePayload(pnr=", this.f62188a, ")");
    }

    public h(String str) {
        this.f62188a = str;
    }
}
