package com.google.android.exoplayer2.metadata.id3;

import androidx.appcompat.widget.a1;
import com.google.android.exoplayer2.extractor.mp3.d;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.c;
import com.google.android.exoplayer2.util.x;
import com.google.android.play.core.splitinstall.l;
import com.google.common.base.n;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f18012e = new d(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f18013d;

    public b(d dVar) {
        this.f18013d = dVar;
    }

    public static int A0(int i2, com.bumptech.glide.util.a aVar) {
        byte[] bArr = aVar.f15602a;
        int i3 = aVar.b;
        int i4 = i3;
        while (true) {
            int i5 = i4 + 1;
            if (i5 >= i3 + i2) {
                return i2;
            }
            if ((bArr[i4] & 255) == 255 && bArr[i5] == 0) {
                System.arraycopy(bArr, i4 + 2, bArr, i5, (i2 - (i4 - i3)) - 2);
                i2--;
            }
            i4 = i5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007a A[PHI: r3
  0x007a: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0087, B:33:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    public static boolean B0(com.bumptech.glide.util.a aVar, int i2, int i3, boolean z) {
        int iS;
        long jS;
        int iV;
        int i4;
        int i5 = aVar.b;
        while (true) {
            try {
                boolean z2 = true;
                if (aVar.a() < i3) {
                    aVar.A(i5);
                    return true;
                }
                if (i2 >= 3) {
                    iS = aVar.d();
                    jS = aVar.r();
                    iV = aVar.v();
                } else {
                    iS = aVar.s();
                    jS = aVar.s();
                    iV = 0;
                }
                if (iS == 0 && jS == 0 && iV == 0) {
                    aVar.A(i5);
                    return true;
                }
                if (i2 == 4 && !z) {
                    if ((8421504 & jS) != 0) {
                        aVar.A(i5);
                        return false;
                    }
                    jS = (((jS >> 24) & 255) << 21) | (jS & 255) | (((jS >> 8) & 255) << 7) | (((jS >> 16) & 255) << 14);
                }
                if (i2 == 4) {
                    i4 = (iV & 64) != 0 ? 1 : 0;
                    if ((iV & 1) == 0) {
                        z2 = false;
                    }
                } else if (i2 == 3) {
                    i4 = (iV & 32) != 0 ? 1 : 0;
                    if ((iV & 128) == 0) {
                        z2 = false;
                    }
                } else {
                    i4 = 0;
                    z2 = false;
                }
                if (z2) {
                    i4 += 4;
                }
                if (jS < i4) {
                    aVar.A(i5);
                    return false;
                }
                if (aVar.a() < jS) {
                    aVar.A(i5);
                    return false;
                }
                aVar.B((int) jS);
            } catch (Throwable th) {
                aVar.A(i5);
                throw th;
            }
        }
    }

    public static ApicFrame i0(com.bumptech.glide.util.a aVar, int i2, int i3) {
        int iZ0;
        String strF;
        int iQ = aVar.q();
        String strW0 = w0(iQ);
        int i4 = i2 - 1;
        byte[] bArr = new byte[i4];
        aVar.c(0, bArr, i4);
        if (i3 == 2) {
            String strValueOf = String.valueOf(n.f(new String(bArr, 0, 3, "ISO-8859-1")));
            strF = strValueOf.length() != 0 ? "image/".concat(strValueOf) : new String("image/");
            if ("image/jpg".equals(strF)) {
                strF = "image/jpeg";
            }
            iZ0 = 2;
        } else {
            iZ0 = z0(0, bArr);
            strF = n.f(new String(bArr, 0, iZ0, "ISO-8859-1"));
            if (strF.indexOf(47) == -1) {
                strF = strF.length() != 0 ? "image/".concat(strF) : new String("image/");
            }
        }
        int i5 = bArr[iZ0 + 1] & 255;
        int i6 = iZ0 + 2;
        int iY0 = y0(i6, bArr, iQ);
        String str = new String(bArr, i6, iY0 - i6, strW0);
        int iV0 = v0(iQ) + iY0;
        return new ApicFrame(i5, strF, str, i4 <= iV0 ? x.f19763f : Arrays.copyOfRange(bArr, iV0, i4));
    }

    public static ChapterFrame j0(com.bumptech.glide.util.a aVar, int i2, int i3, boolean z, int i4, d dVar) throws Throwable {
        int i5 = aVar.b;
        int iZ0 = z0(i5, aVar.f15602a);
        String str = new String(aVar.f15602a, i5, iZ0 - i5, "ISO-8859-1");
        aVar.A(iZ0 + 1);
        int iD = aVar.d();
        int iD2 = aVar.d();
        long jR = aVar.r();
        if (jR == 4294967295L) {
            jR = -1;
        }
        long jR2 = aVar.r();
        long j2 = jR2 == 4294967295L ? -1L : jR2;
        ArrayList arrayList = new ArrayList();
        int i6 = i5 + i2;
        while (aVar.b < i6) {
            Id3Frame id3FrameM0 = m0(i3, aVar, z, i4, dVar);
            if (id3FrameM0 != null) {
                arrayList.add(id3FrameM0);
            }
        }
        return new ChapterFrame(str, iD, iD2, jR, j2, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    public static ChapterTocFrame k0(com.bumptech.glide.util.a aVar, int i2, int i3, boolean z, int i4, d dVar) throws Throwable {
        int i5 = aVar.b;
        int iZ0 = z0(i5, aVar.f15602a);
        String str = new String(aVar.f15602a, i5, iZ0 - i5, "ISO-8859-1");
        aVar.A(iZ0 + 1);
        int iQ = aVar.q();
        boolean z2 = (iQ & 2) != 0;
        boolean z3 = (iQ & 1) != 0;
        int iQ2 = aVar.q();
        String[] strArr = new String[iQ2];
        for (int i6 = 0; i6 < iQ2; i6++) {
            int i7 = aVar.b;
            int iZ1 = z0(i7, aVar.f15602a);
            strArr[i6] = new String(aVar.f15602a, i7, iZ1 - i7, "ISO-8859-1");
            aVar.A(iZ1 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i8 = i5 + i2;
        while (aVar.b < i8) {
            Id3Frame id3FrameM0 = m0(i3, aVar, z, i4, dVar);
            if (id3FrameM0 != null) {
                arrayList.add(id3FrameM0);
            }
        }
        return new ChapterTocFrame(str, z2, z3, strArr, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    public static CommentFrame l0(int i2, com.bumptech.glide.util.a aVar) {
        if (i2 < 4) {
            return null;
        }
        int iQ = aVar.q();
        String strW0 = w0(iQ);
        byte[] bArr = new byte[3];
        aVar.c(0, bArr, 3);
        String str = new String(bArr, 0, 3);
        int i3 = i2 - 4;
        byte[] bArr2 = new byte[i3];
        aVar.c(0, bArr2, i3);
        int iY0 = y0(0, bArr2, iQ);
        String str2 = new String(bArr2, 0, iY0, strW0);
        int iV0 = v0(iQ) + iY0;
        return new CommentFrame(str, str2, q0(strW0, bArr2, iV0, y0(iV0, bArr2, iQ)));
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0148 A[Catch: all -> 0x0143, UnsupportedEncodingException -> 0x024e, TryCatch #0 {all -> 0x0143, blocks: (B:107:0x013b, B:185:0x0224, B:188:0x024e, B:112:0x0148, B:119:0x015d, B:121:0x0164, B:129:0x017d, B:138:0x0192, B:149:0x01aa, B:156:0x01bb, B:175:0x01f8, B:182:0x020d, B:183:0x0212), top: B:196:0x012d }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0151  */
    /* JADX WARN: Code duplicated, block: B:120:0x0162 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x0164 A[Catch: all -> 0x0143, UnsupportedEncodingException -> 0x024e, TryCatch #0 {all -> 0x0143, blocks: (B:107:0x013b, B:185:0x0224, B:188:0x024e, B:112:0x0148, B:119:0x015d, B:121:0x0164, B:129:0x017d, B:138:0x0192, B:149:0x01aa, B:156:0x01bb, B:175:0x01f8, B:182:0x020d, B:183:0x0212), top: B:196:0x012d }] */
    /* JADX WARN: Code duplicated, block: B:122:0x016d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0173  */
    /* JADX WARN: Code duplicated, block: B:130:0x0182  */
    /* JADX WARN: Code duplicated, block: B:132:0x0186  */
    /* JADX WARN: Code duplicated, block: B:139:0x0197  */
    /* JADX WARN: Code duplicated, block: B:141:0x019b  */
    /* JADX WARN: Code duplicated, block: B:142:0x019d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:145:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:146:0x01a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:150:0x01af  */
    /* JADX WARN: Code duplicated, block: B:151:0x01b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:159:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:169:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:171:0x01e8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:176:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:178:0x0205  */
    /* JADX WARN: Code duplicated, block: B:183:0x0212 A[Catch: all -> 0x0143, UnsupportedEncodingException -> 0x024e, TryCatch #0 {all -> 0x0143, blocks: (B:107:0x013b, B:185:0x0224, B:188:0x024e, B:112:0x0148, B:119:0x015d, B:121:0x0164, B:129:0x017d, B:138:0x0192, B:149:0x01aa, B:156:0x01bb, B:175:0x01f8, B:182:0x020d, B:183:0x0212), top: B:196:0x012d }] */
    public static Id3Frame m0(int i2, com.bumptech.glide.util.a aVar, boolean z, int i3, d dVar) throws Throwable {
        int iT;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i4;
        Id3Frame binaryFrame;
        Id3Frame id3FrameL0;
        boolean z7;
        int i5 = i2;
        com.bumptech.glide.util.a aVar2 = aVar;
        int iQ = aVar2.q();
        int iQ2 = aVar2.q();
        int iQ3 = aVar2.q();
        int iQ4 = i5 >= 3 ? aVar2.q() : 0;
        if (i5 == 4) {
            iT = aVar2.t();
            if (!z) {
                iT = (((iT >> 24) & 255) << 21) | (iT & 255) | (((iT >> 8) & 255) << 7) | (((iT >> 16) & 255) << 14);
            }
        } else {
            iT = i5 == 3 ? aVar2.t() : aVar2.s();
        }
        int iV = i5 >= 3 ? aVar2.v() : 0;
        if (iQ == 0 && iQ2 == 0 && iQ3 == 0 && iQ4 == 0 && iT == 0 && iV == 0) {
            aVar2.A(aVar2.f15603c);
            return null;
        }
        int i6 = aVar2.b + iT;
        if (i6 > aVar2.f15603c) {
            LogInstrumentation.w("Id3Decoder", "Frame size exceeds remaining tag data");
            aVar2.A(aVar2.f15603c);
            return null;
        }
        if (dVar != null) {
            switch (dVar.f17355a) {
                case 0:
                    if ((iQ == 67 && iQ2 == 79 && iQ3 == 77 && (iQ4 == 77 || i5 == 2)) || (iQ == 77 && iQ2 == 76 && iQ3 == 76 && (iQ4 == 84 || i5 == 2))) {
                        z7 = true;
                        break;
                    }
                default:
                    z7 = false;
                    break;
            }
            if (!z7) {
                aVar2.A(i6);
                return null;
            }
        }
        if (i5 == 3) {
            z3 = (iV & 128) != 0;
            boolean z8 = (iV & 64) != 0;
            z2 = (iV & 32) != 0;
            z5 = z8;
            z6 = false;
            z4 = z3;
        } else if (i5 == 4) {
            boolean z9 = (iV & 64) != 0;
            boolean z10 = (iV & 8) != 0;
            z5 = (iV & 4) != 0;
            z6 = (iV & 2) != 0;
            boolean z11 = z10;
            z4 = (iV & 1) != 0;
            z2 = z9;
            z3 = z11;
        } else {
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
        }
        if (z3 || z5) {
            LogInstrumentation.w("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            aVar2.A(i6);
            return null;
        }
        if (z2) {
            iT--;
            aVar2.B(1);
        }
        if (z4) {
            iT -= 4;
            aVar2.B(4);
        }
        if (z6) {
            iT = A0(iT, aVar2);
        }
        int i7 = 84;
        try {
            try {
                if (iQ != 84) {
                    if (iQ == i7) {
                        id3FrameL0 = r0(iT, aVar2, x0(i5, iQ, iQ2, iQ3, iQ4));
                    } else if (iQ != 87 && iQ2 == 88 && iQ3 == 88 && (i5 == 2 || iQ4 == 88)) {
                        id3FrameL0 = u0(iT, aVar2);
                    } else if (iQ == 87) {
                        id3FrameL0 = t0(iT, aVar2, x0(i5, iQ, iQ2, iQ3, iQ4));
                    } else if (iQ != 80 && iQ2 == 82 && iQ3 == 73 && iQ4 == 86) {
                        id3FrameL0 = p0(iT, aVar2);
                    } else if (iQ != 71 && iQ2 == 69 && iQ3 == 79 && (iQ4 == 66 || i5 == 2)) {
                        id3FrameL0 = n0(iT, aVar2);
                    } else if (i5 == 2) {
                        if (iQ != 80 && iQ2 == 73 && iQ3 == 67) {
                            id3FrameL0 = i0(aVar2, iT, i5);
                        } else if (iQ != 67 && iQ2 == 79 && iQ3 == 77 && (iQ4 == 77 || i5 == 2)) {
                            id3FrameL0 = l0(iT, aVar2);
                        } else if (iQ != 67 && iQ2 == 72 && iQ3 == 65 && iQ4 == 80) {
                            i4 = iT;
                            try {
                                binaryFrame = j0(aVar2, i4, i5, z, i3, dVar);
                                i5 = i2;
                                aVar2 = aVar;
                            } catch (UnsupportedEncodingException unused) {
                                aVar2 = aVar;
                                LogInstrumentation.w("Id3Decoder", "Unsupported character encoding");
                                aVar2.A(i6);
                                return null;
                            } catch (Throwable th) {
                                th = th;
                                aVar2 = aVar;
                                aVar2.A(i6);
                                throw th;
                            }
                        } else {
                            i4 = iT;
                            if (iQ != 67 && iQ2 == 84 && iQ3 == 79 && iQ4 == 67) {
                                i5 = i2;
                                aVar2 = aVar;
                                binaryFrame = k0(aVar2, i4, i5, z, i3, dVar);
                            } else {
                                i5 = i2;
                                aVar2 = aVar;
                                if (iQ != 77 && iQ2 == 76 && iQ3 == 76 && iQ4 == 84) {
                                    binaryFrame = o0(i4, aVar2);
                                } else {
                                    String strX0 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                    byte[] bArr = new byte[i4];
                                    aVar2.c(0, bArr, i4);
                                    binaryFrame = new BinaryFrame(strX0, bArr);
                                }
                            }
                        }
                    } else if (iQ != 65 && iQ2 == 80 && iQ3 == 73 && iQ4 == 67) {
                        id3FrameL0 = i0(aVar2, iT, i5);
                    } else {
                        if (iQ != 67) {
                        }
                        if (iQ != 67) {
                            i4 = iT;
                            if (iQ != 67) {
                                i5 = i2;
                                aVar2 = aVar;
                                if (iQ != 77) {
                                    String strX1 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                    byte[] bArr2 = new byte[i4];
                                    aVar2.c(0, bArr2, i4);
                                    binaryFrame = new BinaryFrame(strX1, bArr2);
                                } else {
                                    String strX2 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                    byte[] bArr3 = new byte[i4];
                                    aVar2.c(0, bArr3, i4);
                                    binaryFrame = new BinaryFrame(strX2, bArr3);
                                }
                            } else {
                                i5 = i2;
                                aVar2 = aVar;
                                if (iQ != 77) {
                                    String strX3 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                    byte[] bArr4 = new byte[i4];
                                    aVar2.c(0, bArr4, i4);
                                    binaryFrame = new BinaryFrame(strX3, bArr4);
                                } else {
                                    String strX4 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                    byte[] bArr5 = new byte[i4];
                                    aVar2.c(0, bArr5, i4);
                                    binaryFrame = new BinaryFrame(strX4, bArr5);
                                }
                            }
                        } else {
                            i4 = iT;
                            if (iQ != 67) {
                                i5 = i2;
                                aVar2 = aVar;
                                if (iQ != 77) {
                                    String strX5 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                    byte[] bArr6 = new byte[i4];
                                    aVar2.c(0, bArr6, i4);
                                    binaryFrame = new BinaryFrame(strX5, bArr6);
                                } else {
                                    String strX6 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                    byte[] bArr7 = new byte[i4];
                                    aVar2.c(0, bArr7, i4);
                                    binaryFrame = new BinaryFrame(strX6, bArr7);
                                }
                            } else {
                                i5 = i2;
                                aVar2 = aVar;
                                if (iQ != 77) {
                                    String strX7 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                    byte[] bArr8 = new byte[i4];
                                    aVar2.c(0, bArr8, i4);
                                    binaryFrame = new BinaryFrame(strX7, bArr8);
                                } else {
                                    String strX8 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                    byte[] bArr9 = new byte[i4];
                                    aVar2.c(0, bArr9, i4);
                                    binaryFrame = new BinaryFrame(strX8, bArr9);
                                }
                            }
                        }
                    }
                    binaryFrame = id3FrameL0;
                    i4 = iT;
                } else {
                    if (iQ2 == 88 && iQ3 == 88 && (i5 == 2 || iQ4 == 88)) {
                        id3FrameL0 = s0(iT, aVar2);
                    } else {
                        i7 = 84;
                        if (iQ == i7) {
                            id3FrameL0 = r0(iT, aVar2, x0(i5, iQ, iQ2, iQ3, iQ4));
                        } else if (iQ != 87) {
                            if (iQ == 87) {
                                id3FrameL0 = t0(iT, aVar2, x0(i5, iQ, iQ2, iQ3, iQ4));
                            } else if (iQ != 80) {
                                if (iQ != 71) {
                                    if (i5 == 2) {
                                        if (iQ != 80) {
                                        }
                                        if (iQ != 67) {
                                        }
                                        if (iQ != 67) {
                                            i4 = iT;
                                            if (iQ != 67) {
                                                i5 = i2;
                                                aVar2 = aVar;
                                                if (iQ != 77) {
                                                    String strX9 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                    byte[] bArr10 = new byte[i4];
                                                    aVar2.c(0, bArr10, i4);
                                                    binaryFrame = new BinaryFrame(strX9, bArr10);
                                                } else {
                                                    String strX10 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                    byte[] bArr11 = new byte[i4];
                                                    aVar2.c(0, bArr11, i4);
                                                    binaryFrame = new BinaryFrame(strX10, bArr11);
                                                }
                                            } else {
                                                i5 = i2;
                                                aVar2 = aVar;
                                                if (iQ != 77) {
                                                    String strX11 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                    byte[] bArr12 = new byte[i4];
                                                    aVar2.c(0, bArr12, i4);
                                                    binaryFrame = new BinaryFrame(strX11, bArr12);
                                                } else {
                                                    String strX12 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                    byte[] bArr13 = new byte[i4];
                                                    aVar2.c(0, bArr13, i4);
                                                    binaryFrame = new BinaryFrame(strX12, bArr13);
                                                }
                                            }
                                        } else {
                                            i4 = iT;
                                            if (iQ != 67) {
                                                i5 = i2;
                                                aVar2 = aVar;
                                                if (iQ != 77) {
                                                    String strX13 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                    byte[] bArr14 = new byte[i4];
                                                    aVar2.c(0, bArr14, i4);
                                                    binaryFrame = new BinaryFrame(strX13, bArr14);
                                                } else {
                                                    String strX14 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                    byte[] bArr15 = new byte[i4];
                                                    aVar2.c(0, bArr15, i4);
                                                    binaryFrame = new BinaryFrame(strX14, bArr15);
                                                }
                                            } else {
                                                i5 = i2;
                                                aVar2 = aVar;
                                                if (iQ != 77) {
                                                    String strX15 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                    byte[] bArr16 = new byte[i4];
                                                    aVar2.c(0, bArr16, i4);
                                                    binaryFrame = new BinaryFrame(strX15, bArr16);
                                                } else {
                                                    String strX16 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                    byte[] bArr17 = new byte[i4];
                                                    aVar2.c(0, bArr17, i4);
                                                    binaryFrame = new BinaryFrame(strX16, bArr17);
                                                }
                                            }
                                        }
                                    } else {
                                        if (iQ != 65) {
                                        }
                                        if (iQ != 67) {
                                        }
                                        if (iQ != 67) {
                                            i4 = iT;
                                            if (iQ != 67) {
                                                i5 = i2;
                                                aVar2 = aVar;
                                                if (iQ != 77) {
                                                    String strX17 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                    byte[] bArr18 = new byte[i4];
                                                    aVar2.c(0, bArr18, i4);
                                                    binaryFrame = new BinaryFrame(strX17, bArr18);
                                                } else {
                                                    String strX18 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                    byte[] bArr19 = new byte[i4];
                                                    aVar2.c(0, bArr19, i4);
                                                    binaryFrame = new BinaryFrame(strX18, bArr19);
                                                }
                                            } else {
                                                i5 = i2;
                                                aVar2 = aVar;
                                                if (iQ != 77) {
                                                    String strX19 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                    byte[] bArr110 = new byte[i4];
                                                    aVar2.c(0, bArr110, i4);
                                                    binaryFrame = new BinaryFrame(strX19, bArr110);
                                                } else {
                                                    String strX110 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                    byte[] bArr111 = new byte[i4];
                                                    aVar2.c(0, bArr111, i4);
                                                    binaryFrame = new BinaryFrame(strX110, bArr111);
                                                }
                                            }
                                        } else {
                                            i4 = iT;
                                            if (iQ != 67) {
                                                i5 = i2;
                                                aVar2 = aVar;
                                                if (iQ != 77) {
                                                    String strX111 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                    byte[] bArr112 = new byte[i4];
                                                    aVar2.c(0, bArr112, i4);
                                                    binaryFrame = new BinaryFrame(strX111, bArr112);
                                                } else {
                                                    String strX112 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                    byte[] bArr113 = new byte[i4];
                                                    aVar2.c(0, bArr113, i4);
                                                    binaryFrame = new BinaryFrame(strX112, bArr113);
                                                }
                                            } else {
                                                i5 = i2;
                                                aVar2 = aVar;
                                                if (iQ != 77) {
                                                    String strX113 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                    byte[] bArr114 = new byte[i4];
                                                    aVar2.c(0, bArr114, i4);
                                                    binaryFrame = new BinaryFrame(strX113, bArr114);
                                                } else {
                                                    String strX114 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                    byte[] bArr115 = new byte[i4];
                                                    aVar2.c(0, bArr115, i4);
                                                    binaryFrame = new BinaryFrame(strX114, bArr115);
                                                }
                                            }
                                        }
                                    }
                                } else if (i5 == 2) {
                                    if (iQ != 80) {
                                    }
                                    if (iQ != 67) {
                                    }
                                    if (iQ != 67) {
                                        i4 = iT;
                                        if (iQ != 67) {
                                            i5 = i2;
                                            aVar2 = aVar;
                                            if (iQ != 77) {
                                                String strX115 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr116 = new byte[i4];
                                                aVar2.c(0, bArr116, i4);
                                                binaryFrame = new BinaryFrame(strX115, bArr116);
                                            } else {
                                                String strX116 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr117 = new byte[i4];
                                                aVar2.c(0, bArr117, i4);
                                                binaryFrame = new BinaryFrame(strX116, bArr117);
                                            }
                                        } else {
                                            i5 = i2;
                                            aVar2 = aVar;
                                            if (iQ != 77) {
                                                String strX117 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr118 = new byte[i4];
                                                aVar2.c(0, bArr118, i4);
                                                binaryFrame = new BinaryFrame(strX117, bArr118);
                                            } else {
                                                String strX118 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr119 = new byte[i4];
                                                aVar2.c(0, bArr119, i4);
                                                binaryFrame = new BinaryFrame(strX118, bArr119);
                                            }
                                        }
                                    } else {
                                        i4 = iT;
                                        if (iQ != 67) {
                                            i5 = i2;
                                            aVar2 = aVar;
                                            if (iQ != 77) {
                                                String strX119 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr1110 = new byte[i4];
                                                aVar2.c(0, bArr1110, i4);
                                                binaryFrame = new BinaryFrame(strX119, bArr1110);
                                            } else {
                                                String strX1110 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr1111 = new byte[i4];
                                                aVar2.c(0, bArr1111, i4);
                                                binaryFrame = new BinaryFrame(strX1110, bArr1111);
                                            }
                                        } else {
                                            i5 = i2;
                                            aVar2 = aVar;
                                            if (iQ != 77) {
                                                String strX1111 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr1112 = new byte[i4];
                                                aVar2.c(0, bArr1112, i4);
                                                binaryFrame = new BinaryFrame(strX1111, bArr1112);
                                            } else {
                                                String strX1112 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr1113 = new byte[i4];
                                                aVar2.c(0, bArr1113, i4);
                                                binaryFrame = new BinaryFrame(strX1112, bArr1113);
                                            }
                                        }
                                    }
                                } else {
                                    if (iQ != 65) {
                                    }
                                    if (iQ != 67) {
                                    }
                                    if (iQ != 67) {
                                        i4 = iT;
                                        if (iQ != 67) {
                                            i5 = i2;
                                            aVar2 = aVar;
                                            if (iQ != 77) {
                                                String strX1113 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr1114 = new byte[i4];
                                                aVar2.c(0, bArr1114, i4);
                                                binaryFrame = new BinaryFrame(strX1113, bArr1114);
                                            } else {
                                                String strX1114 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr1115 = new byte[i4];
                                                aVar2.c(0, bArr1115, i4);
                                                binaryFrame = new BinaryFrame(strX1114, bArr1115);
                                            }
                                        } else {
                                            i5 = i2;
                                            aVar2 = aVar;
                                            if (iQ != 77) {
                                                String strX1115 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr1116 = new byte[i4];
                                                aVar2.c(0, bArr1116, i4);
                                                binaryFrame = new BinaryFrame(strX1115, bArr1116);
                                            } else {
                                                String strX1116 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr1117 = new byte[i4];
                                                aVar2.c(0, bArr1117, i4);
                                                binaryFrame = new BinaryFrame(strX1116, bArr1117);
                                            }
                                        }
                                    } else {
                                        i4 = iT;
                                        if (iQ != 67) {
                                            i5 = i2;
                                            aVar2 = aVar;
                                            if (iQ != 77) {
                                                String strX1117 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr1118 = new byte[i4];
                                                aVar2.c(0, bArr1118, i4);
                                                binaryFrame = new BinaryFrame(strX1117, bArr1118);
                                            } else {
                                                String strX1118 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr1119 = new byte[i4];
                                                aVar2.c(0, bArr1119, i4);
                                                binaryFrame = new BinaryFrame(strX1118, bArr1119);
                                            }
                                        } else {
                                            i5 = i2;
                                            aVar2 = aVar;
                                            if (iQ != 77) {
                                                String strX1119 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr11110 = new byte[i4];
                                                aVar2.c(0, bArr11110, i4);
                                                binaryFrame = new BinaryFrame(strX1119, bArr11110);
                                            } else {
                                                String strX11110 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr11111 = new byte[i4];
                                                aVar2.c(0, bArr11111, i4);
                                                binaryFrame = new BinaryFrame(strX11110, bArr11111);
                                            }
                                        }
                                    }
                                }
                            } else if (iQ != 71) {
                                if (i5 == 2) {
                                    if (iQ != 80) {
                                    }
                                    if (iQ != 67) {
                                    }
                                    if (iQ != 67) {
                                        i4 = iT;
                                        if (iQ != 67) {
                                            i5 = i2;
                                            aVar2 = aVar;
                                            if (iQ != 77) {
                                                String strX11111 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr11112 = new byte[i4];
                                                aVar2.c(0, bArr11112, i4);
                                                binaryFrame = new BinaryFrame(strX11111, bArr11112);
                                            } else {
                                                String strX11112 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr11113 = new byte[i4];
                                                aVar2.c(0, bArr11113, i4);
                                                binaryFrame = new BinaryFrame(strX11112, bArr11113);
                                            }
                                        } else {
                                            i5 = i2;
                                            aVar2 = aVar;
                                            if (iQ != 77) {
                                                String strX11113 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr11114 = new byte[i4];
                                                aVar2.c(0, bArr11114, i4);
                                                binaryFrame = new BinaryFrame(strX11113, bArr11114);
                                            } else {
                                                String strX11114 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr11115 = new byte[i4];
                                                aVar2.c(0, bArr11115, i4);
                                                binaryFrame = new BinaryFrame(strX11114, bArr11115);
                                            }
                                        }
                                    } else {
                                        i4 = iT;
                                        if (iQ != 67) {
                                            i5 = i2;
                                            aVar2 = aVar;
                                            if (iQ != 77) {
                                                String strX11115 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr11116 = new byte[i4];
                                                aVar2.c(0, bArr11116, i4);
                                                binaryFrame = new BinaryFrame(strX11115, bArr11116);
                                            } else {
                                                String strX11116 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr11117 = new byte[i4];
                                                aVar2.c(0, bArr11117, i4);
                                                binaryFrame = new BinaryFrame(strX11116, bArr11117);
                                            }
                                        } else {
                                            i5 = i2;
                                            aVar2 = aVar;
                                            if (iQ != 77) {
                                                String strX11117 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr11118 = new byte[i4];
                                                aVar2.c(0, bArr11118, i4);
                                                binaryFrame = new BinaryFrame(strX11117, bArr11118);
                                            } else {
                                                String strX11118 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr11119 = new byte[i4];
                                                aVar2.c(0, bArr11119, i4);
                                                binaryFrame = new BinaryFrame(strX11118, bArr11119);
                                            }
                                        }
                                    }
                                } else {
                                    if (iQ != 65) {
                                    }
                                    if (iQ != 67) {
                                    }
                                    if (iQ != 67) {
                                        i4 = iT;
                                        if (iQ != 67) {
                                            i5 = i2;
                                            aVar2 = aVar;
                                            if (iQ != 77) {
                                                String strX11119 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr111110 = new byte[i4];
                                                aVar2.c(0, bArr111110, i4);
                                                binaryFrame = new BinaryFrame(strX11119, bArr111110);
                                            } else {
                                                String strX111110 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr111111 = new byte[i4];
                                                aVar2.c(0, bArr111111, i4);
                                                binaryFrame = new BinaryFrame(strX111110, bArr111111);
                                            }
                                        } else {
                                            i5 = i2;
                                            aVar2 = aVar;
                                            if (iQ != 77) {
                                                String strX111111 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr111112 = new byte[i4];
                                                aVar2.c(0, bArr111112, i4);
                                                binaryFrame = new BinaryFrame(strX111111, bArr111112);
                                            } else {
                                                String strX111112 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr111113 = new byte[i4];
                                                aVar2.c(0, bArr111113, i4);
                                                binaryFrame = new BinaryFrame(strX111112, bArr111113);
                                            }
                                        }
                                    } else {
                                        i4 = iT;
                                        if (iQ != 67) {
                                            i5 = i2;
                                            aVar2 = aVar;
                                            if (iQ != 77) {
                                                String strX111113 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr111114 = new byte[i4];
                                                aVar2.c(0, bArr111114, i4);
                                                binaryFrame = new BinaryFrame(strX111113, bArr111114);
                                            } else {
                                                String strX111114 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr111115 = new byte[i4];
                                                aVar2.c(0, bArr111115, i4);
                                                binaryFrame = new BinaryFrame(strX111114, bArr111115);
                                            }
                                        } else {
                                            i5 = i2;
                                            aVar2 = aVar;
                                            if (iQ != 77) {
                                                String strX111115 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr111116 = new byte[i4];
                                                aVar2.c(0, bArr111116, i4);
                                                binaryFrame = new BinaryFrame(strX111115, bArr111116);
                                            } else {
                                                String strX111116 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr111117 = new byte[i4];
                                                aVar2.c(0, bArr111117, i4);
                                                binaryFrame = new BinaryFrame(strX111116, bArr111117);
                                            }
                                        }
                                    }
                                }
                            } else if (i5 == 2) {
                                if (iQ != 80) {
                                }
                                if (iQ != 67) {
                                }
                                if (iQ != 67) {
                                    i4 = iT;
                                    if (iQ != 67) {
                                        i5 = i2;
                                        aVar2 = aVar;
                                        if (iQ != 77) {
                                            String strX111117 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr111118 = new byte[i4];
                                            aVar2.c(0, bArr111118, i4);
                                            binaryFrame = new BinaryFrame(strX111117, bArr111118);
                                        } else {
                                            String strX111118 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr111119 = new byte[i4];
                                            aVar2.c(0, bArr111119, i4);
                                            binaryFrame = new BinaryFrame(strX111118, bArr111119);
                                        }
                                    } else {
                                        i5 = i2;
                                        aVar2 = aVar;
                                        if (iQ != 77) {
                                            String strX111119 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr1111110 = new byte[i4];
                                            aVar2.c(0, bArr1111110, i4);
                                            binaryFrame = new BinaryFrame(strX111119, bArr1111110);
                                        } else {
                                            String strX1111110 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr1111111 = new byte[i4];
                                            aVar2.c(0, bArr1111111, i4);
                                            binaryFrame = new BinaryFrame(strX1111110, bArr1111111);
                                        }
                                    }
                                } else {
                                    i4 = iT;
                                    if (iQ != 67) {
                                        i5 = i2;
                                        aVar2 = aVar;
                                        if (iQ != 77) {
                                            String strX1111111 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr1111112 = new byte[i4];
                                            aVar2.c(0, bArr1111112, i4);
                                            binaryFrame = new BinaryFrame(strX1111111, bArr1111112);
                                        } else {
                                            String strX1111112 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr1111113 = new byte[i4];
                                            aVar2.c(0, bArr1111113, i4);
                                            binaryFrame = new BinaryFrame(strX1111112, bArr1111113);
                                        }
                                    } else {
                                        i5 = i2;
                                        aVar2 = aVar;
                                        if (iQ != 77) {
                                            String strX1111113 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr1111114 = new byte[i4];
                                            aVar2.c(0, bArr1111114, i4);
                                            binaryFrame = new BinaryFrame(strX1111113, bArr1111114);
                                        } else {
                                            String strX1111114 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr1111115 = new byte[i4];
                                            aVar2.c(0, bArr1111115, i4);
                                            binaryFrame = new BinaryFrame(strX1111114, bArr1111115);
                                        }
                                    }
                                }
                            } else {
                                if (iQ != 65) {
                                }
                                if (iQ != 67) {
                                }
                                if (iQ != 67) {
                                    i4 = iT;
                                    if (iQ != 67) {
                                        i5 = i2;
                                        aVar2 = aVar;
                                        if (iQ != 77) {
                                            String strX1111115 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr1111116 = new byte[i4];
                                            aVar2.c(0, bArr1111116, i4);
                                            binaryFrame = new BinaryFrame(strX1111115, bArr1111116);
                                        } else {
                                            String strX1111116 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr1111117 = new byte[i4];
                                            aVar2.c(0, bArr1111117, i4);
                                            binaryFrame = new BinaryFrame(strX1111116, bArr1111117);
                                        }
                                    } else {
                                        i5 = i2;
                                        aVar2 = aVar;
                                        if (iQ != 77) {
                                            String strX1111117 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr1111118 = new byte[i4];
                                            aVar2.c(0, bArr1111118, i4);
                                            binaryFrame = new BinaryFrame(strX1111117, bArr1111118);
                                        } else {
                                            String strX1111118 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr1111119 = new byte[i4];
                                            aVar2.c(0, bArr1111119, i4);
                                            binaryFrame = new BinaryFrame(strX1111118, bArr1111119);
                                        }
                                    }
                                } else {
                                    i4 = iT;
                                    if (iQ != 67) {
                                        i5 = i2;
                                        aVar2 = aVar;
                                        if (iQ != 77) {
                                            String strX1111119 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr11111110 = new byte[i4];
                                            aVar2.c(0, bArr11111110, i4);
                                            binaryFrame = new BinaryFrame(strX1111119, bArr11111110);
                                        } else {
                                            String strX11111110 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr11111111 = new byte[i4];
                                            aVar2.c(0, bArr11111111, i4);
                                            binaryFrame = new BinaryFrame(strX11111110, bArr11111111);
                                        }
                                    } else {
                                        i5 = i2;
                                        aVar2 = aVar;
                                        if (iQ != 77) {
                                            String strX11111111 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr11111112 = new byte[i4];
                                            aVar2.c(0, bArr11111112, i4);
                                            binaryFrame = new BinaryFrame(strX11111111, bArr11111112);
                                        } else {
                                            String strX11111112 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr11111113 = new byte[i4];
                                            aVar2.c(0, bArr11111113, i4);
                                            binaryFrame = new BinaryFrame(strX11111112, bArr11111113);
                                        }
                                    }
                                }
                            }
                        } else if (iQ == 87) {
                            id3FrameL0 = t0(iT, aVar2, x0(i5, iQ, iQ2, iQ3, iQ4));
                        } else if (iQ != 80) {
                            if (iQ != 71) {
                                if (i5 == 2) {
                                    if (iQ != 80) {
                                    }
                                    if (iQ != 67) {
                                    }
                                    if (iQ != 67) {
                                        i4 = iT;
                                        if (iQ != 67) {
                                            i5 = i2;
                                            aVar2 = aVar;
                                            if (iQ != 77) {
                                                String strX11111113 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr11111114 = new byte[i4];
                                                aVar2.c(0, bArr11111114, i4);
                                                binaryFrame = new BinaryFrame(strX11111113, bArr11111114);
                                            } else {
                                                String strX11111114 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr11111115 = new byte[i4];
                                                aVar2.c(0, bArr11111115, i4);
                                                binaryFrame = new BinaryFrame(strX11111114, bArr11111115);
                                            }
                                        } else {
                                            i5 = i2;
                                            aVar2 = aVar;
                                            if (iQ != 77) {
                                                String strX11111115 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr11111116 = new byte[i4];
                                                aVar2.c(0, bArr11111116, i4);
                                                binaryFrame = new BinaryFrame(strX11111115, bArr11111116);
                                            } else {
                                                String strX11111116 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr11111117 = new byte[i4];
                                                aVar2.c(0, bArr11111117, i4);
                                                binaryFrame = new BinaryFrame(strX11111116, bArr11111117);
                                            }
                                        }
                                    } else {
                                        i4 = iT;
                                        if (iQ != 67) {
                                            i5 = i2;
                                            aVar2 = aVar;
                                            if (iQ != 77) {
                                                String strX11111117 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr11111118 = new byte[i4];
                                                aVar2.c(0, bArr11111118, i4);
                                                binaryFrame = new BinaryFrame(strX11111117, bArr11111118);
                                            } else {
                                                String strX11111118 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr11111119 = new byte[i4];
                                                aVar2.c(0, bArr11111119, i4);
                                                binaryFrame = new BinaryFrame(strX11111118, bArr11111119);
                                            }
                                        } else {
                                            i5 = i2;
                                            aVar2 = aVar;
                                            if (iQ != 77) {
                                                String strX11111119 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr111111110 = new byte[i4];
                                                aVar2.c(0, bArr111111110, i4);
                                                binaryFrame = new BinaryFrame(strX11111119, bArr111111110);
                                            } else {
                                                String strX111111110 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr111111111 = new byte[i4];
                                                aVar2.c(0, bArr111111111, i4);
                                                binaryFrame = new BinaryFrame(strX111111110, bArr111111111);
                                            }
                                        }
                                    }
                                } else {
                                    if (iQ != 65) {
                                    }
                                    if (iQ != 67) {
                                    }
                                    if (iQ != 67) {
                                        i4 = iT;
                                        if (iQ != 67) {
                                            i5 = i2;
                                            aVar2 = aVar;
                                            if (iQ != 77) {
                                                String strX111111111 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr111111112 = new byte[i4];
                                                aVar2.c(0, bArr111111112, i4);
                                                binaryFrame = new BinaryFrame(strX111111111, bArr111111112);
                                            } else {
                                                String strX111111112 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr111111113 = new byte[i4];
                                                aVar2.c(0, bArr111111113, i4);
                                                binaryFrame = new BinaryFrame(strX111111112, bArr111111113);
                                            }
                                        } else {
                                            i5 = i2;
                                            aVar2 = aVar;
                                            if (iQ != 77) {
                                                String strX111111113 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr111111114 = new byte[i4];
                                                aVar2.c(0, bArr111111114, i4);
                                                binaryFrame = new BinaryFrame(strX111111113, bArr111111114);
                                            } else {
                                                String strX111111114 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr111111115 = new byte[i4];
                                                aVar2.c(0, bArr111111115, i4);
                                                binaryFrame = new BinaryFrame(strX111111114, bArr111111115);
                                            }
                                        }
                                    } else {
                                        i4 = iT;
                                        if (iQ != 67) {
                                            i5 = i2;
                                            aVar2 = aVar;
                                            if (iQ != 77) {
                                                String strX111111115 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr111111116 = new byte[i4];
                                                aVar2.c(0, bArr111111116, i4);
                                                binaryFrame = new BinaryFrame(strX111111115, bArr111111116);
                                            } else {
                                                String strX111111116 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr111111117 = new byte[i4];
                                                aVar2.c(0, bArr111111117, i4);
                                                binaryFrame = new BinaryFrame(strX111111116, bArr111111117);
                                            }
                                        } else {
                                            i5 = i2;
                                            aVar2 = aVar;
                                            if (iQ != 77) {
                                                String strX111111117 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr111111118 = new byte[i4];
                                                aVar2.c(0, bArr111111118, i4);
                                                binaryFrame = new BinaryFrame(strX111111117, bArr111111118);
                                            } else {
                                                String strX111111118 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                                byte[] bArr111111119 = new byte[i4];
                                                aVar2.c(0, bArr111111119, i4);
                                                binaryFrame = new BinaryFrame(strX111111118, bArr111111119);
                                            }
                                        }
                                    }
                                }
                            } else if (i5 == 2) {
                                if (iQ != 80) {
                                }
                                if (iQ != 67) {
                                }
                                if (iQ != 67) {
                                    i4 = iT;
                                    if (iQ != 67) {
                                        i5 = i2;
                                        aVar2 = aVar;
                                        if (iQ != 77) {
                                            String strX111111119 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr1111111110 = new byte[i4];
                                            aVar2.c(0, bArr1111111110, i4);
                                            binaryFrame = new BinaryFrame(strX111111119, bArr1111111110);
                                        } else {
                                            String strX1111111110 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr1111111111 = new byte[i4];
                                            aVar2.c(0, bArr1111111111, i4);
                                            binaryFrame = new BinaryFrame(strX1111111110, bArr1111111111);
                                        }
                                    } else {
                                        i5 = i2;
                                        aVar2 = aVar;
                                        if (iQ != 77) {
                                            String strX1111111111 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr1111111112 = new byte[i4];
                                            aVar2.c(0, bArr1111111112, i4);
                                            binaryFrame = new BinaryFrame(strX1111111111, bArr1111111112);
                                        } else {
                                            String strX1111111112 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr1111111113 = new byte[i4];
                                            aVar2.c(0, bArr1111111113, i4);
                                            binaryFrame = new BinaryFrame(strX1111111112, bArr1111111113);
                                        }
                                    }
                                } else {
                                    i4 = iT;
                                    if (iQ != 67) {
                                        i5 = i2;
                                        aVar2 = aVar;
                                        if (iQ != 77) {
                                            String strX1111111113 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr1111111114 = new byte[i4];
                                            aVar2.c(0, bArr1111111114, i4);
                                            binaryFrame = new BinaryFrame(strX1111111113, bArr1111111114);
                                        } else {
                                            String strX1111111114 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr1111111115 = new byte[i4];
                                            aVar2.c(0, bArr1111111115, i4);
                                            binaryFrame = new BinaryFrame(strX1111111114, bArr1111111115);
                                        }
                                    } else {
                                        i5 = i2;
                                        aVar2 = aVar;
                                        if (iQ != 77) {
                                            String strX1111111115 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr1111111116 = new byte[i4];
                                            aVar2.c(0, bArr1111111116, i4);
                                            binaryFrame = new BinaryFrame(strX1111111115, bArr1111111116);
                                        } else {
                                            String strX1111111116 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr1111111117 = new byte[i4];
                                            aVar2.c(0, bArr1111111117, i4);
                                            binaryFrame = new BinaryFrame(strX1111111116, bArr1111111117);
                                        }
                                    }
                                }
                            } else {
                                if (iQ != 65) {
                                }
                                if (iQ != 67) {
                                }
                                if (iQ != 67) {
                                    i4 = iT;
                                    if (iQ != 67) {
                                        i5 = i2;
                                        aVar2 = aVar;
                                        if (iQ != 77) {
                                            String strX1111111117 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr1111111118 = new byte[i4];
                                            aVar2.c(0, bArr1111111118, i4);
                                            binaryFrame = new BinaryFrame(strX1111111117, bArr1111111118);
                                        } else {
                                            String strX1111111118 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr1111111119 = new byte[i4];
                                            aVar2.c(0, bArr1111111119, i4);
                                            binaryFrame = new BinaryFrame(strX1111111118, bArr1111111119);
                                        }
                                    } else {
                                        i5 = i2;
                                        aVar2 = aVar;
                                        if (iQ != 77) {
                                            String strX1111111119 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr11111111110 = new byte[i4];
                                            aVar2.c(0, bArr11111111110, i4);
                                            binaryFrame = new BinaryFrame(strX1111111119, bArr11111111110);
                                        } else {
                                            String strX11111111110 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr11111111111 = new byte[i4];
                                            aVar2.c(0, bArr11111111111, i4);
                                            binaryFrame = new BinaryFrame(strX11111111110, bArr11111111111);
                                        }
                                    }
                                } else {
                                    i4 = iT;
                                    if (iQ != 67) {
                                        i5 = i2;
                                        aVar2 = aVar;
                                        if (iQ != 77) {
                                            String strX11111111111 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr11111111112 = new byte[i4];
                                            aVar2.c(0, bArr11111111112, i4);
                                            binaryFrame = new BinaryFrame(strX11111111111, bArr11111111112);
                                        } else {
                                            String strX11111111112 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr11111111113 = new byte[i4];
                                            aVar2.c(0, bArr11111111113, i4);
                                            binaryFrame = new BinaryFrame(strX11111111112, bArr11111111113);
                                        }
                                    } else {
                                        i5 = i2;
                                        aVar2 = aVar;
                                        if (iQ != 77) {
                                            String strX11111111113 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr11111111114 = new byte[i4];
                                            aVar2.c(0, bArr11111111114, i4);
                                            binaryFrame = new BinaryFrame(strX11111111113, bArr11111111114);
                                        } else {
                                            String strX11111111114 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr11111111115 = new byte[i4];
                                            aVar2.c(0, bArr11111111115, i4);
                                            binaryFrame = new BinaryFrame(strX11111111114, bArr11111111115);
                                        }
                                    }
                                }
                            }
                        } else if (iQ != 71) {
                            if (i5 == 2) {
                                if (iQ != 80) {
                                }
                                if (iQ != 67) {
                                }
                                if (iQ != 67) {
                                    i4 = iT;
                                    if (iQ != 67) {
                                        i5 = i2;
                                        aVar2 = aVar;
                                        if (iQ != 77) {
                                            String strX11111111115 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr11111111116 = new byte[i4];
                                            aVar2.c(0, bArr11111111116, i4);
                                            binaryFrame = new BinaryFrame(strX11111111115, bArr11111111116);
                                        } else {
                                            String strX11111111116 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr11111111117 = new byte[i4];
                                            aVar2.c(0, bArr11111111117, i4);
                                            binaryFrame = new BinaryFrame(strX11111111116, bArr11111111117);
                                        }
                                    } else {
                                        i5 = i2;
                                        aVar2 = aVar;
                                        if (iQ != 77) {
                                            String strX11111111117 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr11111111118 = new byte[i4];
                                            aVar2.c(0, bArr11111111118, i4);
                                            binaryFrame = new BinaryFrame(strX11111111117, bArr11111111118);
                                        } else {
                                            String strX11111111118 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr11111111119 = new byte[i4];
                                            aVar2.c(0, bArr11111111119, i4);
                                            binaryFrame = new BinaryFrame(strX11111111118, bArr11111111119);
                                        }
                                    }
                                } else {
                                    i4 = iT;
                                    if (iQ != 67) {
                                        i5 = i2;
                                        aVar2 = aVar;
                                        if (iQ != 77) {
                                            String strX11111111119 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr111111111110 = new byte[i4];
                                            aVar2.c(0, bArr111111111110, i4);
                                            binaryFrame = new BinaryFrame(strX11111111119, bArr111111111110);
                                        } else {
                                            String strX111111111110 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr111111111111 = new byte[i4];
                                            aVar2.c(0, bArr111111111111, i4);
                                            binaryFrame = new BinaryFrame(strX111111111110, bArr111111111111);
                                        }
                                    } else {
                                        i5 = i2;
                                        aVar2 = aVar;
                                        if (iQ != 77) {
                                            String strX111111111111 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr111111111112 = new byte[i4];
                                            aVar2.c(0, bArr111111111112, i4);
                                            binaryFrame = new BinaryFrame(strX111111111111, bArr111111111112);
                                        } else {
                                            String strX111111111112 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr111111111113 = new byte[i4];
                                            aVar2.c(0, bArr111111111113, i4);
                                            binaryFrame = new BinaryFrame(strX111111111112, bArr111111111113);
                                        }
                                    }
                                }
                            } else {
                                if (iQ != 65) {
                                }
                                if (iQ != 67) {
                                }
                                if (iQ != 67) {
                                    i4 = iT;
                                    if (iQ != 67) {
                                        i5 = i2;
                                        aVar2 = aVar;
                                        if (iQ != 77) {
                                            String strX111111111113 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr111111111114 = new byte[i4];
                                            aVar2.c(0, bArr111111111114, i4);
                                            binaryFrame = new BinaryFrame(strX111111111113, bArr111111111114);
                                        } else {
                                            String strX111111111114 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr111111111115 = new byte[i4];
                                            aVar2.c(0, bArr111111111115, i4);
                                            binaryFrame = new BinaryFrame(strX111111111114, bArr111111111115);
                                        }
                                    } else {
                                        i5 = i2;
                                        aVar2 = aVar;
                                        if (iQ != 77) {
                                            String strX111111111115 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr111111111116 = new byte[i4];
                                            aVar2.c(0, bArr111111111116, i4);
                                            binaryFrame = new BinaryFrame(strX111111111115, bArr111111111116);
                                        } else {
                                            String strX111111111116 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr111111111117 = new byte[i4];
                                            aVar2.c(0, bArr111111111117, i4);
                                            binaryFrame = new BinaryFrame(strX111111111116, bArr111111111117);
                                        }
                                    }
                                } else {
                                    i4 = iT;
                                    if (iQ != 67) {
                                        i5 = i2;
                                        aVar2 = aVar;
                                        if (iQ != 77) {
                                            String strX111111111117 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr111111111118 = new byte[i4];
                                            aVar2.c(0, bArr111111111118, i4);
                                            binaryFrame = new BinaryFrame(strX111111111117, bArr111111111118);
                                        } else {
                                            String strX111111111118 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr111111111119 = new byte[i4];
                                            aVar2.c(0, bArr111111111119, i4);
                                            binaryFrame = new BinaryFrame(strX111111111118, bArr111111111119);
                                        }
                                    } else {
                                        i5 = i2;
                                        aVar2 = aVar;
                                        if (iQ != 77) {
                                            String strX111111111119 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr1111111111110 = new byte[i4];
                                            aVar2.c(0, bArr1111111111110, i4);
                                            binaryFrame = new BinaryFrame(strX111111111119, bArr1111111111110);
                                        } else {
                                            String strX1111111111110 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                            byte[] bArr1111111111111 = new byte[i4];
                                            aVar2.c(0, bArr1111111111111, i4);
                                            binaryFrame = new BinaryFrame(strX1111111111110, bArr1111111111111);
                                        }
                                    }
                                }
                            }
                        } else if (i5 == 2) {
                            if (iQ != 80) {
                            }
                            if (iQ != 67) {
                            }
                            if (iQ != 67) {
                                i4 = iT;
                                if (iQ != 67) {
                                    i5 = i2;
                                    aVar2 = aVar;
                                    if (iQ != 77) {
                                        String strX1111111111111 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                        byte[] bArr1111111111112 = new byte[i4];
                                        aVar2.c(0, bArr1111111111112, i4);
                                        binaryFrame = new BinaryFrame(strX1111111111111, bArr1111111111112);
                                    } else {
                                        String strX1111111111112 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                        byte[] bArr1111111111113 = new byte[i4];
                                        aVar2.c(0, bArr1111111111113, i4);
                                        binaryFrame = new BinaryFrame(strX1111111111112, bArr1111111111113);
                                    }
                                } else {
                                    i5 = i2;
                                    aVar2 = aVar;
                                    if (iQ != 77) {
                                        String strX1111111111113 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                        byte[] bArr1111111111114 = new byte[i4];
                                        aVar2.c(0, bArr1111111111114, i4);
                                        binaryFrame = new BinaryFrame(strX1111111111113, bArr1111111111114);
                                    } else {
                                        String strX1111111111114 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                        byte[] bArr1111111111115 = new byte[i4];
                                        aVar2.c(0, bArr1111111111115, i4);
                                        binaryFrame = new BinaryFrame(strX1111111111114, bArr1111111111115);
                                    }
                                }
                            } else {
                                i4 = iT;
                                if (iQ != 67) {
                                    i5 = i2;
                                    aVar2 = aVar;
                                    if (iQ != 77) {
                                        String strX1111111111115 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                        byte[] bArr1111111111116 = new byte[i4];
                                        aVar2.c(0, bArr1111111111116, i4);
                                        binaryFrame = new BinaryFrame(strX1111111111115, bArr1111111111116);
                                    } else {
                                        String strX1111111111116 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                        byte[] bArr1111111111117 = new byte[i4];
                                        aVar2.c(0, bArr1111111111117, i4);
                                        binaryFrame = new BinaryFrame(strX1111111111116, bArr1111111111117);
                                    }
                                } else {
                                    i5 = i2;
                                    aVar2 = aVar;
                                    if (iQ != 77) {
                                        String strX1111111111117 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                        byte[] bArr1111111111118 = new byte[i4];
                                        aVar2.c(0, bArr1111111111118, i4);
                                        binaryFrame = new BinaryFrame(strX1111111111117, bArr1111111111118);
                                    } else {
                                        String strX1111111111118 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                        byte[] bArr1111111111119 = new byte[i4];
                                        aVar2.c(0, bArr1111111111119, i4);
                                        binaryFrame = new BinaryFrame(strX1111111111118, bArr1111111111119);
                                    }
                                }
                            }
                        } else {
                            if (iQ != 65) {
                            }
                            if (iQ != 67) {
                            }
                            if (iQ != 67) {
                                i4 = iT;
                                if (iQ != 67) {
                                    i5 = i2;
                                    aVar2 = aVar;
                                    if (iQ != 77) {
                                        String strX1111111111119 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                        byte[] bArr11111111111110 = new byte[i4];
                                        aVar2.c(0, bArr11111111111110, i4);
                                        binaryFrame = new BinaryFrame(strX1111111111119, bArr11111111111110);
                                    } else {
                                        String strX11111111111110 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                        byte[] bArr11111111111111 = new byte[i4];
                                        aVar2.c(0, bArr11111111111111, i4);
                                        binaryFrame = new BinaryFrame(strX11111111111110, bArr11111111111111);
                                    }
                                } else {
                                    i5 = i2;
                                    aVar2 = aVar;
                                    if (iQ != 77) {
                                        String strX11111111111111 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                        byte[] bArr11111111111112 = new byte[i4];
                                        aVar2.c(0, bArr11111111111112, i4);
                                        binaryFrame = new BinaryFrame(strX11111111111111, bArr11111111111112);
                                    } else {
                                        String strX11111111111112 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                        byte[] bArr11111111111113 = new byte[i4];
                                        aVar2.c(0, bArr11111111111113, i4);
                                        binaryFrame = new BinaryFrame(strX11111111111112, bArr11111111111113);
                                    }
                                }
                            } else {
                                i4 = iT;
                                if (iQ != 67) {
                                    i5 = i2;
                                    aVar2 = aVar;
                                    if (iQ != 77) {
                                        String strX11111111111113 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                        byte[] bArr11111111111114 = new byte[i4];
                                        aVar2.c(0, bArr11111111111114, i4);
                                        binaryFrame = new BinaryFrame(strX11111111111113, bArr11111111111114);
                                    } else {
                                        String strX11111111111114 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                        byte[] bArr11111111111115 = new byte[i4];
                                        aVar2.c(0, bArr11111111111115, i4);
                                        binaryFrame = new BinaryFrame(strX11111111111114, bArr11111111111115);
                                    }
                                } else {
                                    i5 = i2;
                                    aVar2 = aVar;
                                    if (iQ != 77) {
                                        String strX11111111111115 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                        byte[] bArr11111111111116 = new byte[i4];
                                        aVar2.c(0, bArr11111111111116, i4);
                                        binaryFrame = new BinaryFrame(strX11111111111115, bArr11111111111116);
                                    } else {
                                        String strX11111111111116 = x0(i5, iQ, iQ2, iQ3, iQ4);
                                        byte[] bArr11111111111117 = new byte[i4];
                                        aVar2.c(0, bArr11111111111117, i4);
                                        binaryFrame = new BinaryFrame(strX11111111111116, bArr11111111111117);
                                    }
                                }
                            }
                        }
                    }
                    binaryFrame = id3FrameL0;
                    i4 = iT;
                }
                if (binaryFrame == null) {
                    String strX20 = x0(i5, iQ, iQ2, iQ3, iQ4);
                    StringBuilder sb = new StringBuilder(strX20.length() + 50);
                    sb.append("Failed to decode frame: id=");
                    sb.append(strX20);
                    sb.append(", frameSize=");
                    sb.append(i4);
                    LogInstrumentation.w("Id3Decoder", sb.toString());
                }
                aVar2.A(i6);
                return binaryFrame;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (UnsupportedEncodingException unused2) {
        }
    }

    public static GeobFrame n0(int i2, com.bumptech.glide.util.a aVar) {
        int iQ = aVar.q();
        String strW0 = w0(iQ);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        aVar.c(0, bArr, i3);
        int iZ0 = z0(0, bArr);
        String str = new String(bArr, 0, iZ0, "ISO-8859-1");
        int i4 = iZ0 + 1;
        int iY0 = y0(i4, bArr, iQ);
        String strQ0 = q0(strW0, bArr, i4, iY0);
        int iV0 = v0(iQ) + iY0;
        int iY1 = y0(iV0, bArr, iQ);
        String strQ1 = q0(strW0, bArr, iV0, iY1);
        int iV1 = v0(iQ) + iY1;
        return new GeobFrame(str, strQ0, strQ1, i3 <= iV1 ? x.f19763f : Arrays.copyOfRange(bArr, iV1, i3));
    }

    public static MlltFrame o0(int i2, com.bumptech.glide.util.a aVar) {
        int iV = aVar.v();
        int iS = aVar.s();
        int iS2 = aVar.s();
        int iQ = aVar.q();
        int iQ2 = aVar.q();
        com.google.android.exoplayer2.extractor.x xVar = new com.google.android.exoplayer2.extractor.x();
        xVar.n(aVar.f15603c, aVar.f15602a);
        xVar.o(aVar.b * 8);
        int i3 = ((i2 - 10) * 8) / (iQ + iQ2);
        int[] iArr = new int[i3];
        int[] iArr2 = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = xVar.i(iQ);
            int i6 = xVar.i(iQ2);
            iArr[i4] = i5;
            iArr2[i4] = i6;
        }
        return new MlltFrame(iV, iArr, iS, iArr2, iS2);
    }

    public static PrivFrame p0(int i2, com.bumptech.glide.util.a aVar) {
        byte[] bArr = new byte[i2];
        aVar.c(0, bArr, i2);
        int iZ0 = z0(0, bArr);
        String str = new String(bArr, 0, iZ0, "ISO-8859-1");
        int i3 = iZ0 + 1;
        return new PrivFrame(str, i2 <= i3 ? x.f19763f : Arrays.copyOfRange(bArr, i3, i2));
    }

    public static String q0(String str, byte[] bArr, int i2, int i3) {
        return (i3 <= i2 || i3 > bArr.length) ? "" : new String(bArr, i2, i3 - i2, str);
    }

    public static TextInformationFrame r0(int i2, com.bumptech.glide.util.a aVar, String str) {
        if (i2 < 1) {
            return null;
        }
        int iQ = aVar.q();
        String strW0 = w0(iQ);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        aVar.c(0, bArr, i3);
        return new TextInformationFrame(str, null, new String(bArr, 0, y0(0, bArr, iQ), strW0));
    }

    public static TextInformationFrame s0(int i2, com.bumptech.glide.util.a aVar) {
        if (i2 < 1) {
            return null;
        }
        int iQ = aVar.q();
        String strW0 = w0(iQ);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        aVar.c(0, bArr, i3);
        int iY0 = y0(0, bArr, iQ);
        String str = new String(bArr, 0, iY0, strW0);
        int iV0 = v0(iQ) + iY0;
        return new TextInformationFrame("TXXX", str, q0(strW0, bArr, iV0, y0(iV0, bArr, iQ)));
    }

    public static UrlLinkFrame t0(int i2, com.bumptech.glide.util.a aVar, String str) {
        byte[] bArr = new byte[i2];
        aVar.c(0, bArr, i2);
        return new UrlLinkFrame(str, null, new String(bArr, 0, z0(0, bArr), "ISO-8859-1"));
    }

    public static UrlLinkFrame u0(int i2, com.bumptech.glide.util.a aVar) {
        if (i2 < 1) {
            return null;
        }
        int iQ = aVar.q();
        String strW0 = w0(iQ);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        aVar.c(0, bArr, i3);
        int iY0 = y0(0, bArr, iQ);
        String str = new String(bArr, 0, iY0, strW0);
        int iV0 = v0(iQ) + iY0;
        return new UrlLinkFrame("WXXX", str, q0("ISO-8859-1", bArr, iV0, z0(iV0, bArr)));
    }

    public static int v0(int i2) {
        return (i2 == 0 || i2 == 3) ? 1 : 2;
    }

    public static String w0(int i2) {
        if (i2 == 1) {
            return "UTF-16";
        }
        if (i2 != 2) {
            return i2 != 3 ? "ISO-8859-1" : "UTF-8";
        }
        return "UTF-16BE";
    }

    public static String x0(int i2, int i3, int i4, int i5, int i6) {
        return i2 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6));
    }

    public static int y0(int i2, byte[] bArr, int i3) {
        int iZ0 = z0(i2, bArr);
        if (i3 == 0 || i3 == 3) {
            return iZ0;
        }
        while (iZ0 < bArr.length - 1) {
            if ((iZ0 - i2) % 2 == 0 && bArr[iZ0 + 1] == 0) {
                return iZ0;
            }
            iZ0 = z0(iZ0 + 1, bArr);
        }
        return bArr.length;
    }

    public static int z0(int i2, byte[] bArr) {
        while (i2 < bArr.length) {
            if (bArr[i2] == 0) {
                return i2;
            }
            i2++;
        }
        return bArr.length;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    /* JADX WARN: Code duplicated, block: B:38:0x00aa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00de  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00d8 A[SYNTHETIC] */
    public final Metadata h0(int i2, byte[] bArr) {
        boolean z;
        a aVar;
        int i3;
        int i4;
        int iA0;
        Id3Frame id3FrameM0;
        ArrayList arrayList = new ArrayList();
        com.bumptech.glide.util.a aVar2 = new com.bumptech.glide.util.a(bArr, i2);
        boolean z2 = false;
        if (aVar2.a() < 10) {
            LogInstrumentation.w("Id3Decoder", "Data too short to be an ID3 tag");
        } else {
            int iS = aVar2.s();
            if (iS == 4801587) {
                int iQ = aVar2.q();
                aVar2.B(1);
                int iQ2 = aVar2.q();
                int iP = aVar2.p();
                if (iQ != 2) {
                    if (iQ == 3) {
                        if ((iQ2 & 64) != 0) {
                            int iD = aVar2.d();
                            aVar2.B(iD);
                            iP -= iD + 4;
                        }
                    } else if (iQ == 4) {
                        if ((iQ2 & 64) != 0) {
                            int iP2 = aVar2.p();
                            aVar2.B(iP2 - 4);
                            iP -= iP2;
                        }
                        if ((iQ2 & 16) != 0) {
                            iP -= 10;
                        }
                    } else {
                        a1.s(57, iQ, "Skipped ID3 tag with unsupported majorVersion=", "Id3Decoder");
                    }
                    if (iQ < 4) {
                        z = false;
                    } else {
                        z = false;
                    }
                    aVar = new a(iQ, z, iP);
                } else if ((iQ2 & 64) != 0) {
                    LogInstrumentation.w("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                } else {
                    if (iQ < 4 || (iQ2 & 128) == 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    aVar = new a(iQ, z, iP);
                }
                if (aVar == null) {
                    return null;
                }
                i3 = aVar.f18010a;
                int i5 = aVar2.b;
                i4 = i3 == 2 ? 6 : 10;
                iA0 = aVar.b;
                if (aVar.f18011c) {
                    iA0 = A0(iA0, aVar2);
                }
                aVar2.z(i5 + iA0);
                if (!B0(aVar2, i3, i4, false)) {
                    if (i3 == 4 || !B0(aVar2, 4, i4, true)) {
                        a1.s(56, i3, "Failed to validate ID3 tag with majorVersion=", "Id3Decoder");
                        return null;
                    }
                    z2 = true;
                }
                while (aVar2.a() >= i4) {
                    id3FrameM0 = m0(i3, aVar2, z2, i4, this.f18013d);
                    if (id3FrameM0 != null) {
                        arrayList.add(id3FrameM0);
                    }
                }
                return new Metadata(arrayList);
            }
            String str = String.format("%06X", Integer.valueOf(iS));
            LogInstrumentation.w("Id3Decoder", str.length() != 0 ? "Unexpected first three bytes of ID3 tag header: 0x".concat(str) : new String("Unexpected first three bytes of ID3 tag header: 0x"));
        }
        aVar = null;
        if (aVar == null) {
            return null;
        }
        i3 = aVar.f18010a;
        int i6 = aVar2.b;
        if (i3 == 2) {
        }
        iA0 = aVar.b;
        if (aVar.f18011c) {
            iA0 = A0(iA0, aVar2);
        }
        aVar2.z(i6 + iA0);
        if (!B0(aVar2, i3, i4, false)) {
            if (i3 == 4) {
            }
            a1.s(56, i3, "Failed to validate ID3 tag with majorVersion=", "Id3Decoder");
            return null;
        }
        while (aVar2.a() >= i4) {
            id3FrameM0 = m0(i3, aVar2, z2, i4, this.f18013d);
            if (id3FrameM0 != null) {
                arrayList.add(id3FrameM0);
            }
        }
        return new Metadata(arrayList);
    }

    @Override // com.google.android.play.core.splitinstall.l
    public final Metadata l(c cVar, ByteBuffer byteBuffer) {
        return h0(byteBuffer.limit(), byteBuffer.array());
    }
}
