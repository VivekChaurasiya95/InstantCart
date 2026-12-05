package io.michaelrocks.paranoid;

/* JADX INFO: loaded from: classes8.dex */
public class RandomHelper {
    private RandomHelper() {
    }

    public static long next(long j2) {
        short s = (short) (j2 & 65535);
        short s2 = (short) ((j2 >>> 16) & 65535);
        short sRotl = (short) (rotl((short) (s + s2), 9) + s);
        short s3 = (short) (s2 ^ s);
        return ((((long) rotl(s3, 10)) | (((long) sRotl) << 16)) << 16) | ((long) ((short) (((short) (rotl(s, 13) ^ s3)) ^ (s3 << 5))));
    }

    private static short rotl(short s, int i2) {
        return (short) ((s >>> (32 - i2)) | (s << i2));
    }

    public static long seed(long j2) {
        long j3 = (j2 ^ (j2 >>> 33)) * 7109453100751455733L;
        return ((j3 ^ (j3 >>> 28)) * (-3808689974395783757L)) >>> 32;
    }
}
