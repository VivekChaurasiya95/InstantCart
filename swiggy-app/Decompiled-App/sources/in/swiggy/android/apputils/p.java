package in.swiggy.android.apputils;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.mediacodec.l f30379a;
    public final boolean b;

    public p(com.google.android.exoplayer2.mediacodec.l lVar, boolean z) {
        this.f30379a = lVar;
        this.b = z;
    }

    public final boolean a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f30379a, pVar.f30379a) && this.b == pVar.b;
    }

    public final int hashCode() {
        com.google.android.exoplayer2.mediacodec.l lVar = this.f30379a;
        return Boolean.hashCode(this.b) + ((lVar == null ? 0 : lVar.hashCode()) * 31);
    }

    public final String toString() {
        return "CachedDecoderSupport(decoder=" + this.f30379a + ", isSupported=" + this.b + ")";
    }
}
