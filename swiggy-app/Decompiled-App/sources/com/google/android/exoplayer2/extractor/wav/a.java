package com.google.android.exoplayer2.extractor.wav;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.k;
import com.google.android.exoplayer2.extractor.l;
import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.util.x;
import com.newrelic.agent.android.util.Constants;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.tejas.r;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f17780m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, r.ERROR_CODE_REQUEST_TIMEOUT, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f17781a;
    public final v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.exoplayer2.audio.b f17782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f17784e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17785f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f17786g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o0 f17787h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17788i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f17789j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17790k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f17791l;

    public a(l lVar, v vVar, com.google.android.exoplayer2.audio.b bVar) throws ParserException {
        this.f17781a = lVar;
        this.b = vVar;
        this.f17782c = bVar;
        int i2 = bVar.b;
        int iMax = Math.max(1, i2 / 10);
        this.f17786g = iMax;
        byte[] bArr = (byte[]) bVar.f16940e;
        int length = bArr.length;
        byte b = bArr[0];
        byte b2 = bArr[1];
        int i3 = ((bArr[3] & 255) << 8) | (bArr[2] & 255);
        this.f17783d = i3;
        int i4 = bVar.f16937a;
        int i5 = bVar.f16938c;
        int i6 = (((i5 - (i4 * 4)) * 8) / (bVar.f16939d * i4)) + 1;
        if (i3 != i6) {
            StringBuilder sb = new StringBuilder(56);
            sb.append("Expected frames per block: ");
            sb.append(i6);
            sb.append("; got: ");
            sb.append(i3);
            throw ParserException.a(sb.toString(), null);
        }
        int iF = x.f(iMax, i3);
        this.f17784e = new byte[iF * i5];
        this.f17785f = new com.bumptech.glide.util.a(i3 * 2 * i4 * iF);
        int i7 = ((i5 * i2) * 8) / i3;
        n0 n0Var = new n0();
        n0Var.f18067k = "audio/raw";
        n0Var.f18062f = i7;
        n0Var.f18063g = i7;
        n0Var.f18068l = iMax * 2 * i4;
        n0Var.x = i4;
        n0Var.y = i2;
        n0Var.z = 2;
        this.f17787h = new o0(n0Var);
    }

    @Override // com.google.android.exoplayer2.extractor.wav.b
    public final void a(int i2, long j2) {
        this.f17781a.v(new e(this.f17782c, this.f17783d, i2, j2));
        this.b.b(this.f17787h);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:31:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:37:0x0135  */
    /* JADX WARN: Code duplicated, block: B:43:0x0045 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x010b A[EDGE_INSN: B:47:0x010b->B:35:0x010b BREAK  A[LOOP:1: B:17:0x004b->B:34:0x0101], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003c -> B:4:0x0020). Please report as a decompilation issue!!! */
    @Override // com.google.android.exoplayer2.extractor.wav.b
    public final boolean b(k kVar, long j2) {
        byte[] bArr;
        int i2;
        int i3;
        int i4;
        com.bumptech.glide.util.a aVar;
        int i5;
        int i6;
        int i7;
        byte[] bArr2;
        int i8;
        int i9;
        int i10;
        int iMin;
        int[] iArr;
        int i11;
        int i12;
        int i13;
        byte b;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20 = this.f17790k;
        com.google.android.exoplayer2.audio.b bVar = this.f17782c;
        int i21 = i20 / (bVar.f16937a * 2);
        int i22 = this.f17786g;
        int i23 = this.f17783d;
        int iF = x.f(i22 - i21, i23);
        int i24 = bVar.f16938c;
        int i25 = iF * i24;
        boolean z = j2 == 0;
        while (true) {
            bArr = this.f17784e;
            if (z && (i18 = this.f17788i) < i25) {
                i19 = kVar.read(bArr, this.f17788i, (int) Math.min(i25 - i18, j2));
                if (i19 == -1) {
                    break;
                }
                this.f17788i += i19;
                bArr = this.f17784e;
                if (z) {
                }
            }
            i2 = this.f17788i / i24;
            if (i2 > 0) {
                i4 = 0;
                while (true) {
                    aVar = this.f17785f;
                    if (i4 < i2) {
                        break;
                    }
                    i6 = 0;
                    while (true) {
                        i7 = bVar.f16937a;
                        if (i6 < i7) {
                            bArr2 = aVar.f15602a;
                            int i26 = (i6 * 4) + (i4 * i24);
                            i8 = (i7 * 4) + i26;
                            i9 = (i24 / i7) - 4;
                            i10 = (short) ((bArr[i26] & 255) | ((bArr[i26 + 1] & 255) << 8));
                            int i27 = i2;
                            iMin = Math.min(bArr[i26 + 2] & 255, 88);
                            iArr = n;
                            i11 = iArr[iMin];
                            i12 = ((i4 * i23 * i7) + i6) * 2;
                            bArr2[i12] = (byte) (i10 & 255);
                            bArr2[i12 + 1] = (byte) (i10 >> 8);
                            int i28 = i4;
                            i13 = 0;
                            while (i13 < i9 * 2) {
                                b = bArr[((i13 / 8) * i7 * 4) + i8 + ((i13 / 2) % 4)];
                                i14 = i13;
                                i15 = b & 255;
                                if (i14 % 2 == 0) {
                                    i16 = b & 15;
                                } else {
                                    i16 = i15 >> 4;
                                }
                                i17 = ((((i16 & 7) * 2) + 1) * i11) >> 3;
                                if ((i16 & 8) != 0) {
                                    i17 = -i17;
                                }
                                i10 = x.i(i10 + i17, -32768, 32767);
                                i12 = (i7 * 2) + i12;
                                bArr2[i12] = (byte) (i10 & 255);
                                bArr2[i12 + 1] = (byte) (i10 >> 8);
                                iMin = x.i(iMin + f17780m[i16], 0, 88);
                                i11 = iArr[iMin];
                                i13 = i14 + 1;
                            }
                            i6++;
                            i2 = i27;
                            i4 = i28;
                        }
                    }
                    i4++;
                }
                int i29 = i2;
                int i30 = i23 * i29 * 2 * bVar.f16937a;
                aVar.A(0);
                aVar.z(i30);
                this.f17788i -= i29 * i24;
                int i31 = aVar.f15603c;
                this.b.c(i31, aVar);
                i5 = this.f17790k + i31;
                this.f17790k = i5;
                if (i5 / (bVar.f16937a * 2) >= i22) {
                    d(i22);
                }
            }
            if (z && (i3 = this.f17790k / (bVar.f16937a * 2)) > 0) {
                d(i3);
            }
            return z;
        }
        while (true) {
            bArr = this.f17784e;
            if (z) {
            }
            i2 = this.f17788i / i24;
            if (i2 > 0) {
                i4 = 0;
                while (true) {
                    aVar = this.f17785f;
                    if (i4 < i2) {
                        break;
                        break;
                    }
                    i6 = 0;
                    while (true) {
                        i7 = bVar.f16937a;
                        if (i6 < i7) {
                            bArr2 = aVar.f15602a;
                            int i210 = (i6 * 4) + (i4 * i24);
                            i8 = (i7 * 4) + i210;
                            i9 = (i24 / i7) - 4;
                            i10 = (short) ((bArr[i210] & 255) | ((bArr[i210 + 1] & 255) << 8));
                            int i211 = i2;
                            iMin = Math.min(bArr[i210 + 2] & 255, 88);
                            iArr = n;
                            i11 = iArr[iMin];
                            i12 = ((i4 * i23 * i7) + i6) * 2;
                            bArr2[i12] = (byte) (i10 & 255);
                            bArr2[i12 + 1] = (byte) (i10 >> 8);
                            int i212 = i4;
                            i13 = 0;
                            while (i13 < i9 * 2) {
                                b = bArr[((i13 / 8) * i7 * 4) + i8 + ((i13 / 2) % 4)];
                                i14 = i13;
                                i15 = b & 255;
                                if (i14 % 2 == 0) {
                                    i16 = b & 15;
                                } else {
                                    i16 = i15 >> 4;
                                }
                                i17 = ((((i16 & 7) * 2) + 1) * i11) >> 3;
                                if ((i16 & 8) != 0) {
                                    i17 = -i17;
                                }
                                i10 = x.i(i10 + i17, -32768, 32767);
                                i12 = (i7 * 2) + i12;
                                bArr2[i12] = (byte) (i10 & 255);
                                bArr2[i12 + 1] = (byte) (i10 >> 8);
                                iMin = x.i(iMin + f17780m[i16], 0, 88);
                                i11 = iArr[iMin];
                                i13 = i14 + 1;
                            }
                            i6++;
                            i2 = i211;
                            i4 = i212;
                        }
                    }
                    i4++;
                }
                int i213 = i2;
                int i32 = i23 * i213 * 2 * bVar.f16937a;
                aVar.A(0);
                aVar.z(i32);
                this.f17788i -= i213 * i24;
                int i33 = aVar.f15603c;
                this.b.c(i33, aVar);
                i5 = this.f17790k + i33;
                this.f17790k = i5;
                if (i5 / (bVar.f16937a * 2) >= i22) {
                    d(i22);
                }
            }
            if (z) {
                d(i3);
            }
            return z;
            this.f17788i += i19;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.wav.b
    public final void c(long j2) {
        this.f17788i = 0;
        this.f17789j = j2;
        this.f17790k = 0;
        this.f17791l = 0L;
    }

    public final void d(int i2) {
        long j2 = this.f17789j;
        long j3 = this.f17791l;
        com.google.android.exoplayer2.audio.b bVar = this.f17782c;
        long J = j2 + x.J(j3, Constants.Network.MAX_PAYLOAD_SIZE, bVar.b);
        int i3 = i2 * 2 * bVar.f16937a;
        this.b.e(J, 1, i3, this.f17790k - i3, null);
        this.f17791l += (long) i2;
        this.f17790k -= i3;
    }
}
