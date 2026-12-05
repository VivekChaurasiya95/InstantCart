package in.swiggy.android.screenshotcapture.internal.upload;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f63289a;
    public final String b;

    public d(int i2, Integer num) {
        num = (i2 & 1) != 0 ? null : num;
        String str = (i2 & 2) == 0 ? "missing_presigned_url" : null;
        this.f63289a = num;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f63289a, dVar.f63289a) && Intrinsics.e(this.b, dVar.b);
    }

    public final int hashCode() {
        Integer num = this.f63289a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "NonRetryable(code=" + this.f63289a + ", reason=" + this.b + ")";
    }
}
