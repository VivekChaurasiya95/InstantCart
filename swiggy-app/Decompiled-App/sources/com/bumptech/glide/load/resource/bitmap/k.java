package com.bumptech.glide.load.resource.bitmap;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class k implements com.bumptech.glide.load.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f15411a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));
    public static final int[] b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    public static int e(j jVar, com.bumptech.glide.load.engine.bitmap_recycle.h hVar) {
        try {
            int i2 = jVar.i();
            if ((i2 & 65496) == 65496 || i2 == 19789 || i2 == 18761) {
                int iG = g(jVar);
                if (iG != -1) {
                    byte[] bArr = (byte[]) hVar.c(iG, byte[].class);
                    try {
                        return h(jVar, bArr, iG);
                    } finally {
                        hVar.g(bArr);
                    }
                }
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    LogInstrumentation.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
                    return -1;
                }
            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                LogInstrumentation.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + i2);
                return -1;
            }
        } catch (DefaultImageHeaderParser$Reader$EndOfFileException unused) {
        }
        return -1;
    }

    public static ImageHeaderParser$ImageType f(j jVar) {
        try {
            int i2 = jVar.i();
            if (i2 == 65496) {
                return ImageHeaderParser$ImageType.JPEG;
            }
            int iQ = (i2 << 8) | jVar.q();
            if (iQ == 4671814) {
                return ImageHeaderParser$ImageType.GIF;
            }
            int iQ2 = (iQ << 8) | jVar.q();
            if (iQ2 == -1991225785) {
                jVar.skip(21L);
                try {
                    return jVar.q() >= 3 ? ImageHeaderParser$ImageType.PNG_A : ImageHeaderParser$ImageType.PNG;
                } catch (DefaultImageHeaderParser$Reader$EndOfFileException unused) {
                    return ImageHeaderParser$ImageType.PNG;
                }
            }
            if (iQ2 == 1380533830) {
                jVar.skip(4L);
                if (((jVar.i() << 16) | jVar.i()) != 1464156752) {
                    return ImageHeaderParser$ImageType.UNKNOWN;
                }
                int i3 = (jVar.i() << 16) | jVar.i();
                if ((i3 & (-256)) != 1448097792) {
                    return ImageHeaderParser$ImageType.UNKNOWN;
                }
                int i4 = i3 & 255;
                if (i4 != 88) {
                    if (i4 != 76) {
                        return ImageHeaderParser$ImageType.WEBP;
                    }
                    jVar.skip(4L);
                    return (jVar.q() & 8) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
                }
                jVar.skip(4L);
                short sQ = jVar.q();
                if ((sQ & 2) != 0) {
                    return ImageHeaderParser$ImageType.ANIMATED_WEBP;
                }
                return (sQ & 16) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
            }
            if (((jVar.i() << 16) | jVar.i()) != 1718909296) {
                return ImageHeaderParser$ImageType.UNKNOWN;
            }
            int i5 = (jVar.i() << 16) | jVar.i();
            if (i5 == 1635150195) {
                return ImageHeaderParser$ImageType.ANIMATED_AVIF;
            }
            int i6 = 0;
            boolean z = i5 == 1635150182;
            jVar.skip(4L);
            int i7 = iQ2 - 16;
            if (i7 % 4 == 0) {
                while (i6 < 5 && i7 > 0) {
                    int i8 = (jVar.i() << 16) | jVar.i();
                    if (i8 == 1635150195) {
                        return ImageHeaderParser$ImageType.ANIMATED_AVIF;
                    }
                    if (i8 == 1635150182) {
                        z = true;
                    }
                    i6++;
                    i7 -= 4;
                }
            }
            return z ? ImageHeaderParser$ImageType.AVIF : ImageHeaderParser$ImageType.UNKNOWN;
        } catch (DefaultImageHeaderParser$Reader$EndOfFileException unused2) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
    }

    public static int g(j jVar) {
        short sQ;
        int i2;
        long j2;
        long jSkip;
        do {
            short sQ2 = jVar.q();
            if (sQ2 == 255) {
                sQ = jVar.q();
                if (sQ != 218) {
                    if (sQ != 217) {
                        i2 = jVar.i() - 2;
                        if (sQ == 225) {
                            return i2;
                        }
                        j2 = i2;
                        jSkip = jVar.skip(j2);
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        LogInstrumentation.d("DfltImageHeaderParser", "Found MARKER_EOI in exif segment");
                        return -1;
                    }
                }
            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                LogInstrumentation.d("DfltImageHeaderParser", "Unknown segmentId=" + ((int) sQ2));
                return -1;
            }
            return -1;
        } while (jSkip == j2);
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            StringBuilder sbU = defpackage.w.u("Unable to skip enough data, type: ", ", wanted to skip: ", sQ, i2, ", but actually skipped: ");
            sbU.append(jSkip);
            LogInstrumentation.d("DfltImageHeaderParser", sbU.toString());
        }
        return -1;
    }

    public static int h(j jVar, byte[] bArr, int i2) {
        ByteOrder byteOrder;
        int iM = jVar.m(i2, bArr);
        if (iM == i2) {
            byte[] bArr2 = f15411a;
            boolean z = bArr != null && i2 > bArr2.length;
            if (z) {
                for (int i3 = 0; i3 < bArr2.length; i3++) {
                    if (bArr[i3] != bArr2[i3]) {
                        z = false;
                        break;
                    }
                }
            }
            if (z) {
                com.google.android.gms.auth.api.signin.internal.h hVar = new com.google.android.gms.auth.api.signin.internal.h(bArr, i2);
                short sN = hVar.N(6);
                if (sN != 18761) {
                    if (sN != 19789 && Log.isLoggable("DfltImageHeaderParser", 3)) {
                        LogInstrumentation.d("DfltImageHeaderParser", "Unknown endianness = " + ((int) sN));
                    }
                    byteOrder = ByteOrder.BIG_ENDIAN;
                } else {
                    byteOrder = ByteOrder.LITTLE_ENDIAN;
                }
                hVar.a0(byteOrder);
                int iO = hVar.O(10);
                short sN2 = hVar.N(iO + 6);
                for (int i4 = 0; i4 < sN2; i4++) {
                    int i5 = (i4 * 12) + iO + 8;
                    short sN3 = hVar.N(i5);
                    if (sN3 == 274) {
                        short sN4 = hVar.N(i5 + 2);
                        if (sN4 >= 1 && sN4 <= 12) {
                            int iO2 = hVar.O(i5 + 4);
                            if (iO2 >= 0) {
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    StringBuilder sbU = defpackage.w.u("Got tagIndex=", " tagType=", i4, sN3, " formatCode=");
                                    sbU.append((int) sN4);
                                    sbU.append(" componentCount=");
                                    sbU.append(iO2);
                                    LogInstrumentation.d("DfltImageHeaderParser", sbU.toString());
                                }
                                int i6 = iO2 + b[sN4];
                                if (i6 <= 4) {
                                    int i7 = i5 + 8;
                                    if (i7 >= 0 && i7 <= hVar.S()) {
                                        if (i6 >= 0 && i6 + i7 <= hVar.S()) {
                                            return hVar.N(i7);
                                        }
                                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                            LogInstrumentation.d("DfltImageHeaderParser", "Illegal number of bytes for TI tag data tagType=" + ((int) sN3));
                                        }
                                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                        LogInstrumentation.d("DfltImageHeaderParser", "Illegal tagValueOffset=" + i7 + " tagType=" + ((int) sN3));
                                    }
                                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    LogInstrumentation.d("DfltImageHeaderParser", "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) sN4));
                                }
                            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                LogInstrumentation.d("DfltImageHeaderParser", "Negative tiff component count");
                            }
                        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            LogInstrumentation.d("DfltImageHeaderParser", "Got invalid format code = " + ((int) sN4));
                        }
                    }
                }
            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                LogInstrumentation.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
            }
        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            LogInstrumentation.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i2 + ", actually read: " + iM);
            return -1;
        }
        return -1;
    }

    @Override // com.bumptech.glide.load.c
    public final int a(InputStream inputStream, com.bumptech.glide.load.engine.bitmap_recycle.h hVar) {
        androidx.appcompat.app.w wVar = new androidx.appcompat.app.w(inputStream);
        com.bumptech.glide.e.h(hVar, "Argument must not be null");
        return e(wVar, hVar);
    }

    @Override // com.bumptech.glide.load.c
    public final ImageHeaderParser$ImageType b(ByteBuffer byteBuffer) {
        com.bumptech.glide.e.h(byteBuffer, "Argument must not be null");
        return f(new com.airbnb.lottie.network.d(byteBuffer));
    }

    @Override // com.bumptech.glide.load.c
    public final int c(ByteBuffer byteBuffer, com.bumptech.glide.load.engine.bitmap_recycle.h hVar) {
        com.airbnb.lottie.network.d dVar = new com.airbnb.lottie.network.d(byteBuffer);
        com.bumptech.glide.e.h(hVar, "Argument must not be null");
        return e(dVar, hVar);
    }

    @Override // com.bumptech.glide.load.c
    public final ImageHeaderParser$ImageType d(InputStream inputStream) {
        return f(new androidx.appcompat.app.w(inputStream));
    }
}
