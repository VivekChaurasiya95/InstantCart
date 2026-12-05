package in.swiggy.android.screenshotcapture.internal.upload;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63288a;
    public final g b;

    public c(String str, g gVar) {
        str.getClass();
        gVar.getClass();
        this.f63288a = str;
        this.b = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f63288a, cVar.f63288a) && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f63288a.hashCode() * 31);
    }

    public final String toString() {
        return "S3Result(screenshotId=" + this.f63288a + ", outcome=" + this.b + ")";
    }
}
