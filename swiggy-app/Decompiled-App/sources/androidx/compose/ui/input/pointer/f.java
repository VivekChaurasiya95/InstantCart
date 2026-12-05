package androidx.compose.ui.input.pointer;

import org.bouncycastle.crypto.digests.Blake2xsDigest;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7519a;

    public /* synthetic */ f(long j2) {
        this.f7519a = j2;
    }

    public static final /* synthetic */ f a(long j2) {
        return new f(j2);
    }

    public static long b(long j2, long j3) {
        return ((j2 & 2147483647L) << 1) | 1 | (((long) ((((short) Float.intBitsToFloat((int) (j3 & 4294967295L))) & 65535) | (((short) Float.intBitsToFloat((int) (j3 >> 32))) << 16))) << 32);
    }

    public static final boolean c(long j2) {
        return (j2 & 1) != 0;
    }

    public static final long d(long j2) {
        int i2 = (int) (j2 >>> 32);
        float f2 = (short) (i2 >>> 16);
        return (((long) Float.floatToRawIntBits((short) (i2 & Blake2xsDigest.UNKNOWN_DIGEST_LENGTH))) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    public static final long e(long j2) {
        return (j2 >> 1) & 2147483647L;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f7519a == ((f) obj).f7519a;
        }
        return false;
    }

    public final /* synthetic */ long f() {
        return this.f7519a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f7519a);
    }

    public final String toString() {
        return "IndirectPointerEventData(packedValue=" + this.f7519a + ')';
    }
}
