package j$.util;

import j$.sun.nio.cs.c;
import j$.time.g;
import java.util.Arrays;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public class Base64 {

    /* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
    public static class Decoder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int[] f87213a;
        public static final int[] b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Decoder f87214c;

        static {
            int[] iArr = new int[256];
            f87213a = iArr;
            Arrays.fill(iArr, -1);
            for (int i2 = 0; i2 < 64; i2++) {
                f87213a[Encoder.b[i2]] = i2;
            }
            f87213a[61] = -2;
            int[] iArr2 = new int[256];
            b = iArr2;
            Arrays.fill(iArr2, -1);
            for (int i3 = 0; i3 < 64; i3++) {
                b[Encoder.f87215c[i3]] = i3;
            }
            b[61] = -2;
            f87214c = new Decoder();
        }

        /* JADX WARN: Code restructure failed: missing block: B:45:0x00bf, code lost:
        
            if (r9 != 18) goto L56;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public byte[] decode(String str) {
            int i2;
            int i3;
            int i4;
            char c2;
            byte[] bytes = str.getBytes(c.f86956a);
            int length = bytes.length;
            char c3 = 2;
            if (length == 0) {
                i3 = 0;
            } else {
                if (length < 2) {
                    throw new IllegalArgumentException("Input byte[] should at least have 2 bytes for base64 bytes");
                }
                if (bytes[length - 1] == 61) {
                    i2 = bytes[length + (-2)] == 61 ? 2 : 1;
                } else {
                    i2 = 0;
                }
                if (i2 == 0 && (i4 = length & 3) != 0) {
                    i2 = 4 - i4;
                }
                i3 = (((length + 3) / 4) * 3) - i2;
            }
            byte[] bArr = new byte[i3];
            int length2 = bytes.length;
            int i5 = 18;
            int i6 = 18;
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            while (i7 < length2) {
                int[] iArr = f87213a;
                if (i6 == i5 && i7 + 4 < length2) {
                    int i10 = ((length2 - i7) & (-4)) + i7;
                    while (true) {
                        if (i7 >= i10) {
                            c2 = c3;
                            break;
                        }
                        int i11 = iArr[bytes[i7] & 255];
                        c2 = c3;
                        int i12 = iArr[bytes[i7 + 1] & 255];
                        int i13 = iArr[bytes[i7 + 2] & 255];
                        int i14 = i7 + 4;
                        int i15 = iArr[bytes[i7 + 3] & 255];
                        if ((i11 | i12 | i13 | i15) < 0) {
                            break;
                        }
                        int i16 = (i11 << 18) | (i12 << 12) | (i13 << 6) | i15;
                        bArr[i8] = (byte) (i16 >> 16);
                        int i17 = i8 + 2;
                        bArr[i8 + 1] = (byte) (i16 >> 8);
                        i8 += 3;
                        bArr[i17] = (byte) i16;
                        c3 = c2;
                        i7 = i14;
                    }
                    if (i7 < length2) {
                        break;
                    }
                    break;
                }
                c2 = c3;
                int i18 = i7 + 1;
                byte b2 = bytes[i7];
                int i19 = iArr[b2 & 255];
                if (i19 >= 0) {
                    int i20 = (i19 << i6) | i9;
                    i6 -= 6;
                    if (i6 < 0) {
                        bArr[i8] = (byte) (i20 >> 16);
                        int i21 = i8 + 2;
                        bArr[i8 + 1] = (byte) (i20 >> 8);
                        i8 += 3;
                        bArr[i21] = (byte) i20;
                        i6 = 18;
                        i9 = 0;
                    } else {
                        i9 = i20;
                    }
                    i7 = i18;
                    i5 = 18;
                    c3 = c2;
                } else {
                    if (i19 != -2) {
                        throw new IllegalArgumentException("Illegal base64 character " + Integer.toString(b2, 16));
                    }
                    if (i6 == 6) {
                        if (i18 != length2) {
                            i7 += 2;
                            if (bytes[i18] == 61) {
                            }
                        }
                        throw new IllegalArgumentException("Input byte array has wrong 4-byte ending unit");
                    }
                    i7 = i18;
                }
            }
            if (i6 == 6) {
                bArr[i8] = (byte) (i9 >> 16);
                i8++;
            } else if (i6 == 0) {
                int i22 = i8 + 1;
                bArr[i8] = (byte) (i9 >> 16);
                i8 += 2;
                bArr[i22] = (byte) (i9 >> 8);
            } else if (i6 == 12) {
                throw new IllegalArgumentException("Last unit does not have enough valid bits");
            }
            if (i7 >= length2) {
                return i8 != i3 ? Arrays.copyOf(bArr, i8) : bArr;
            }
            g.k("Input byte array has incorrect ending byte at ", i7);
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
    public static class Encoder {
        public static final char[] b = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', IOUtils.DIR_SEPARATOR_UNIX};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final char[] f87215c = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '-', '_'};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Encoder f87216d = new Encoder(true);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f87217a;

        public Encoder(boolean z) {
            this.f87217a = z;
        }

        public String encodeToString(byte[] bArr) {
            int i2;
            int length = bArr.length;
            boolean z = this.f87217a;
            if (z) {
                i2 = ((length + 2) / 3) * 4;
            } else {
                int i3 = length % 3;
                i2 = ((length / 3) * 4) + (i3 == 0 ? 0 : i3 + 1);
            }
            byte[] bArrCopyOf = new byte[i2];
            int length2 = bArr.length;
            int i4 = (length2 / 3) * 3;
            int i5 = 0;
            int i6 = 0;
            while (true) {
                char[] cArr = b;
                if (i5 >= i4) {
                    if (i5 < length2) {
                        int i7 = i5 + 1;
                        int i8 = bArr[i5] & 255;
                        int i9 = i6 + 1;
                        bArrCopyOf[i6] = (byte) cArr[i8 >> 2];
                        if (i7 == length2) {
                            int i10 = i6 + 2;
                            bArrCopyOf[i9] = (byte) cArr[(i8 << 4) & 63];
                            if (z) {
                                int i11 = i6 + 3;
                                bArrCopyOf[i10] = 61;
                                i6 += 4;
                                bArrCopyOf[i11] = 61;
                            } else {
                                i6 = i10;
                            }
                        } else {
                            int i12 = bArr[i7] & 255;
                            bArrCopyOf[i9] = (byte) cArr[((i8 << 4) & 63) | (i12 >> 4)];
                            int i13 = i6 + 3;
                            bArrCopyOf[i6 + 2] = (byte) cArr[(i12 << 2) & 63];
                            if (z) {
                                i6 += 4;
                                bArrCopyOf[i13] = 61;
                            } else {
                                i6 = i13;
                            }
                        }
                    }
                    if (i6 != i2) {
                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, i6);
                    }
                    return new String(bArrCopyOf, 0, 0, bArrCopyOf.length);
                }
                int iMin = Math.min(i5 + i4, i4);
                int i14 = i5;
                int i15 = i6;
                while (i14 < iMin) {
                    int i16 = i14 + 2;
                    int i17 = ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14] & 255) << 16);
                    i14 += 3;
                    int i18 = i17 | (bArr[i16] & 255);
                    bArrCopyOf[i15] = (byte) cArr[(i18 >>> 18) & 63];
                    bArrCopyOf[i15 + 1] = (byte) cArr[(i18 >>> 12) & 63];
                    int i19 = i15 + 3;
                    bArrCopyOf[i15 + 2] = (byte) cArr[(i18 >>> 6) & 63];
                    i15 += 4;
                    bArrCopyOf[i19] = (byte) cArr[i18 & 63];
                }
                int i20 = ((iMin - i5) / 3) * 4;
                i6 += i20;
                if (i20 == -1 && iMin < length2) {
                    throw null;
                }
                i5 = iMin;
            }
        }

        public Encoder withoutPadding() {
            return !this.f87217a ? this : new Encoder(false);
        }
    }

    public static Decoder getDecoder() {
        return Decoder.f87214c;
    }

    public static Encoder getEncoder() {
        return Encoder.f87216d;
    }
}
