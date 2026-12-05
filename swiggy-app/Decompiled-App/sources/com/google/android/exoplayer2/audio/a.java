package com.google.android.exoplayer2.audio;

import androidx.appcompat.widget.a1;
import com.google.android.exoplayer2.ParserException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.squareup.wire.internal.MathMethodsKt;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f16931a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    public static final int[] b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f16932c = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, Barcode.FORMAT_PDF417};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f16933d = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f16934e = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f16935f = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, Barcode.FORMAT_PDF417, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    public static byte[] a(int i2, int i3) {
        int i4 = -1;
        for (int i5 = 0; i5 < 13; i5++) {
            if (i2 == f16931a[i5]) {
                i4 = i5;
            }
        }
        int i6 = -1;
        for (int i7 = 0; i7 < 16; i7++) {
            if (i3 == b[i7]) {
                i6 = i7;
            }
        }
        if (i2 != -1 && i6 != -1) {
            return b(2, i4, i6);
        }
        StringBuilder sb = new StringBuilder(67);
        sb.append("Invalid sample rate or number of channels: ");
        sb.append(i2);
        sb.append(", ");
        sb.append(i3);
        throw new IllegalArgumentException(sb.toString());
    }

    public static byte[] b(int i2, int i3, int i4) {
        return new byte[]{(byte) (((i2 << 3) & 248) | ((i3 >> 1) & 7)), (byte) (((i3 << 7) & 128) | ((i4 << 3) & 120))};
    }

    public static ArrayList c(byte[] bArr) {
        long j2 = (((long) (((bArr[11] & 255) << 8) | (bArr[10] & 255))) * MathMethodsKt.NANOS_PER_SECOND) / 48000;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j2).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    public static void d(int i2, com.bumptech.glide.util.a aVar) {
        aVar.x(7);
        byte[] bArr = aVar.f15602a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i2 >> 16) & 255);
        bArr[5] = (byte) ((i2 >> 8) & 255);
        bArr[6] = (byte) (i2 & 255);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0090  */
    public static d e(com.google.android.exoplayer2.extractor.x xVar) {
        int i2;
        int i3;
        int i4 = xVar.i(16);
        int i5 = xVar.i(16);
        if (i5 == 65535) {
            i5 = xVar.i(24);
            i2 = 7;
        } else {
            i2 = 4;
        }
        int i6 = i5 + i2;
        if (i4 == 44097) {
            i6 += 2;
        }
        if (xVar.i(2) == 3) {
            do {
                xVar.i(2);
            } while (xVar.h());
        }
        int i7 = xVar.i(10);
        if (xVar.h() && xVar.i(3) > 0) {
            xVar.r(2);
        }
        int i8 = xVar.h() ? 48000 : 44100;
        int i9 = xVar.i(4);
        int[] iArr = f16932c;
        if (i8 == 44100 && i9 == 13) {
            i3 = iArr[i9];
        } else if (i8 != 48000 || i9 >= 14) {
            i3 = 0;
        } else {
            int i10 = iArr[i9];
            int i11 = i7 % 5;
            if (i11 == 1) {
                if (i9 != 3 || i9 == 8) {
                    i3 = i10 + 1;
                } else {
                    i3 = i10;
                }
            } else if (i11 != 2) {
                if (i11 == 3) {
                    if (i9 != 3) {
                    }
                    i3 = i10 + 1;
                } else if (i11 == 4 && (i9 == 3 || i9 == 8 || i9 == 11)) {
                    i3 = i10 + 1;
                } else {
                    i3 = i10;
                }
            } else if (i9 == 8 || i9 == 11) {
                i3 = i10 + 1;
            } else {
                i3 = i10;
            }
        }
        return new d(i8, i6, i3);
    }

    public static in.swiggy.android.mxn.grid.helpers.i f(com.google.android.exoplayer2.extractor.x xVar, boolean z) {
        int i2;
        int i3;
        int i4 = xVar.i(5);
        if (i4 == 31) {
            i4 = xVar.i(6) + 32;
        }
        int i5 = xVar.i(4);
        int[] iArr = f16931a;
        if (i5 == 15) {
            i2 = xVar.i(24);
        } else {
            if (i5 >= 13) {
                throw ParserException.a(null, null);
            }
            i2 = iArr[i5];
        }
        int i6 = xVar.i(4);
        String strI = a1.i(19, i4, "mp4a.40.");
        if (i4 == 5 || i4 == 29) {
            int i7 = xVar.i(4);
            if (i7 == 15) {
                i3 = xVar.i(24);
            } else {
                if (i7 >= 13) {
                    throw ParserException.a(null, null);
                }
                i3 = iArr[i7];
            }
            i2 = i3;
            int i8 = xVar.i(5);
            if (i8 == 31) {
                i8 = xVar.i(6) + 32;
            }
            i4 = i8;
            if (i4 == 22) {
                i6 = xVar.i(4);
            }
        }
        if (z) {
            if (i4 != 1 && i4 != 2 && i4 != 3 && i4 != 4 && i4 != 6 && i4 != 7 && i4 != 17) {
                switch (i4) {
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        StringBuilder sb = new StringBuilder(42);
                        sb.append("Unsupported audio object type: ");
                        sb.append(i4);
                        throw ParserException.c(sb.toString());
                }
            }
            if (xVar.h()) {
                LogInstrumentation.w("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (xVar.h()) {
                xVar.r(14);
            }
            boolean zH = xVar.h();
            if (i6 == 0) {
                androidx.work.impl.model.p.k();
                return null;
            }
            if (i4 == 6 || i4 == 20) {
                xVar.r(3);
            }
            if (zH) {
                if (i4 == 22) {
                    xVar.r(16);
                }
                if (i4 == 17 || i4 == 19 || i4 == 20 || i4 == 23) {
                    xVar.r(3);
                }
                xVar.r(1);
            }
            switch (i4) {
                case 17:
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                case 20:
                case 21:
                case 22:
                case 23:
                    int i9 = xVar.i(2);
                    if (i9 == 2 || i9 == 3) {
                        StringBuilder sb2 = new StringBuilder(33);
                        sb2.append("Unsupported epConfig: ");
                        sb2.append(i9);
                        throw ParserException.c(sb2.toString());
                    }
                    break;
            }
        }
        int i10 = b[i6];
        if (i10 != -1) {
            return new in.swiggy.android.mxn.grid.helpers.i(i2, i10, strI);
        }
        throw ParserException.a(null, null);
    }
}
