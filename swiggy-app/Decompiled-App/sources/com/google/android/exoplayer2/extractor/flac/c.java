package com.google.android.exoplayer2.extractor.flac;

import androidx.camera.core.b0;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.extractor.j;
import com.google.android.exoplayer2.extractor.k;
import com.google.android.exoplayer2.extractor.l;
import com.google.android.exoplayer2.extractor.m;
import com.google.android.exoplayer2.extractor.n;
import com.google.android.exoplayer2.extractor.o;
import com.google.android.exoplayer2.extractor.s;
import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.extractor.x;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.gms.ads.y;
import com.google.common.collect.ImmutableList;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Constants;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l f17255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public v f17256f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Metadata f17258h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o f17259i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f17260j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17261k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f17262l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f17263m;
    public long n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f17252a = new byte[42];
    public final com.bumptech.glide.util.a b = new com.bumptech.glide.util.a(new byte[MessageValidator.MAX_MESSAGE_LEN], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f17253c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f17254d = new m();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17257g = 0;

    @Override // com.google.android.exoplayer2.extractor.j
    public final void a(long j2, long j3) {
        if (j2 == 0) {
            this.f17257g = 0;
        } else {
            b bVar = this.f17262l;
            if (bVar != null) {
                bVar.d(j3);
            }
        }
        this.n = j3 != 0 ? -1L : 0L;
        this.f17263m = 0;
        this.b.x(0);
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final boolean c(k kVar) {
        y.P(kVar, false);
        byte[] bArr = new byte[4];
        ((g) kVar).i(bArr, 0, 4, false);
        return ((((long) bArr[3]) & 255) | ((((((long) bArr[0]) & 255) << 24) | ((((long) bArr[1]) & 255) << 16)) | ((((long) bArr[2]) & 255) << 8))) == 1716281667;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void d(l lVar) {
        this.f17255e = lVar;
        this.f17256f = lVar.y(0, 1);
        lVar.x();
    }

    /* JADX WARN: Code duplicated, block: B:138:0x0301  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5, types: [boolean, int] */
    @Override // com.google.android.exoplayer2.extractor.j
    public final int f(k kVar, m mVar) throws ParserException, EOFException, InterruptedIOException {
        int i2;
        int i3;
        Metadata metadata;
        o oVar;
        Metadata metadata2;
        s nVar;
        long j2;
        long j3;
        boolean zK;
        int i4 = this.f17257g;
        boolean z = true;
        if (i4 == 0) {
            boolean z2 = !this.f17253c;
            ((g) kVar).f17293f = 0;
            g gVar = (g) kVar;
            long jP = gVar.p();
            Metadata metadataP = y.P(kVar, z2);
            gVar.w((int) (gVar.p() - jP));
            this.f17258h = metadataP;
            this.f17257g = 1;
            return 0;
        }
        byte[] bArr = this.f17252a;
        if (i4 == 1) {
            ((g) kVar).i(bArr, 0, bArr.length, false);
            ((g) kVar).f17293f = 0;
            this.f17257g = 2;
            return 0;
        }
        int i5 = 24;
        int i6 = 3;
        if (i4 == 2) {
            byte[] bArr2 = new byte[4];
            ((g) kVar).m(bArr2, 0, 4, false);
            if (((((long) bArr2[3]) & 255) | ((((long) bArr2[0]) & 255) << 24) | ((((long) bArr2[1]) & 255) << 16) | ((((long) bArr2[2]) & 255) << 8)) != 1716281667) {
                throw ParserException.a("Failed to read FLAC stream marker.", null);
            }
            this.f17257g = 3;
            return 0;
        }
        int i7 = 7;
        if (i4 == 3) {
            ?? r15 = 0;
            o oVar2 = this.f17259i;
            boolean z3 = false;
            while (!z3) {
                ((g) kVar).f17293f = r15;
                byte[] bArr3 = new byte[4];
                x xVar = new x(bArr3, 4);
                g gVar2 = (g) kVar;
                gVar2.i(bArr3, r15, 4, r15);
                boolean zH = xVar.h();
                int i8 = xVar.i(i7);
                int i9 = xVar.i(i5) + 4;
                if (i8 == 0) {
                    byte[] bArr4 = new byte[38];
                    gVar2.m(bArr4, r15, 38, r15);
                    oVar2 = new o(bArr4, 4);
                    i2 = i5;
                    i3 = i6;
                } else {
                    if (oVar2 == null) {
                        kotlinx.io.a.w();
                        return 0;
                    }
                    Metadata metadata3 = oVar2.f17484l;
                    if (i8 == i6) {
                        com.bumptech.glide.util.a aVar = new com.bumptech.glide.util.a(i9);
                        gVar2.m(aVar.f15602a, r15, i9, r15);
                        i2 = i5;
                        oVar = new o(oVar2.f17474a, oVar2.b, oVar2.f17475c, oVar2.f17476d, oVar2.f17477e, oVar2.f17479g, oVar2.f17480h, oVar2.f17482j, y.Q(aVar), oVar2.f17484l);
                        i3 = i6;
                    } else {
                        i2 = i5;
                        if (i8 == 4) {
                            com.bumptech.glide.util.a aVar2 = new com.bumptech.glide.util.a(i9);
                            gVar2.m(aVar2.f15602a, 0, i9, false);
                            aVar2.B(4);
                            Metadata metadataA = com.google.android.exoplayer2.extractor.y.a(Arrays.asList((String[]) com.google.android.exoplayer2.extractor.y.b(aVar2, false, false).b));
                            if (metadata3 == null) {
                                metadata2 = metadataA;
                            } else if (metadataA == null) {
                                metadata2 = metadata3;
                            } else {
                                Metadata.Entry[] entryArr = metadataA.f17953a;
                                if (entryArr.length == 0) {
                                    metadata2 = metadata3;
                                } else {
                                    Metadata.Entry[] entryArr2 = metadata3.f17953a;
                                    int i10 = com.google.android.exoplayer2.util.x.f19759a;
                                    Object[] objArrCopyOf = Arrays.copyOf(entryArr2, entryArr2.length + entryArr.length);
                                    System.arraycopy(entryArr, 0, objArrCopyOf, entryArr2.length, entryArr.length);
                                    metadata2 = new Metadata((Metadata.Entry[]) objArrCopyOf);
                                }
                            }
                            oVar = new o(oVar2.f17474a, oVar2.b, oVar2.f17475c, oVar2.f17476d, oVar2.f17477e, oVar2.f17479g, oVar2.f17480h, oVar2.f17482j, oVar2.f17483k, metadata2);
                            i3 = i6;
                        } else {
                            int i11 = i6;
                            if (i8 == 6) {
                                com.bumptech.glide.util.a aVar3 = new com.bumptech.glide.util.a(i9);
                                gVar2.m(aVar3.f15602a, 0, i9, false);
                                aVar3.B(4);
                                Metadata metadata4 = new Metadata(ImmutableList.o(PictureFrame.a(aVar3)));
                                if (metadata3 == null) {
                                    metadata = metadata4;
                                } else {
                                    Metadata.Entry[] entryArr3 = metadata4.f17953a;
                                    if (entryArr3.length == 0) {
                                        metadata = metadata3;
                                    } else {
                                        Metadata.Entry[] entryArr4 = metadata3.f17953a;
                                        int i12 = com.google.android.exoplayer2.util.x.f19759a;
                                        Object[] objArrCopyOf2 = Arrays.copyOf(entryArr4, entryArr4.length + entryArr3.length);
                                        System.arraycopy(entryArr3, 0, objArrCopyOf2, entryArr4.length, entryArr3.length);
                                        metadata4 = new Metadata((Metadata.Entry[]) objArrCopyOf2);
                                        metadata = metadata4;
                                    }
                                }
                                i3 = i11;
                                oVar = new o(oVar2.f17474a, oVar2.b, oVar2.f17475c, oVar2.f17476d, oVar2.f17477e, oVar2.f17479g, oVar2.f17480h, oVar2.f17482j, oVar2.f17483k, metadata);
                            } else {
                                i3 = i11;
                                gVar2.w(i9);
                            }
                        }
                    }
                    oVar2 = oVar;
                }
                int i13 = com.google.android.exoplayer2.util.x.f19759a;
                this.f17259i = oVar2;
                i6 = i3;
                z3 = zH;
                i5 = i2;
                i7 = 7;
                r15 = 0;
            }
            this.f17259i.getClass();
            this.f17260j = Math.max(this.f17259i.f17475c, 6);
            v vVar = this.f17256f;
            int i14 = com.google.android.exoplayer2.util.x.f19759a;
            vVar.b(this.f17259i.c(bArr, this.f17258h));
            this.f17257g = 4;
            return 0;
        }
        long j4 = 0;
        if (i4 == 4) {
            ((g) kVar).f17293f = 0;
            byte[] bArr5 = new byte[2];
            g gVar3 = (g) kVar;
            gVar3.i(bArr5, 0, 2, false);
            int i15 = (bArr5[1] & 255) | ((bArr5[0] & 255) << 8);
            if ((i15 >> 2) != 16382) {
                gVar3.f17293f = 0;
                throw ParserException.a("First frame does not start with sync code.", null);
            }
            gVar3.f17293f = 0;
            this.f17261k = i15;
            l lVar = this.f17255e;
            int i16 = com.google.android.exoplayer2.util.x.f19759a;
            long j5 = gVar3.f17291d;
            long j6 = gVar3.f17290c;
            this.f17259i.getClass();
            o oVar3 = this.f17259i;
            if (oVar3.f17483k != null) {
                nVar = new n(oVar3, j5);
            } else if (j6 == -1 || oVar3.f17482j <= 0) {
                nVar = new n(oVar3.b());
            } else {
                int i17 = this.f17261k;
                int i18 = oVar3.f17475c;
                b0 b0Var = new b0(oVar3, 23);
                a aVar4 = new a(oVar3, i17);
                long jB = oVar3.b();
                long j7 = oVar3.f17482j;
                int i19 = oVar3.f17476d;
                if (i19 > 0) {
                    j2 = ((((long) i19) + ((long) i18)) / 2) + 1;
                } else {
                    int i20 = oVar3.f17474a;
                    j2 = (((((i20 != oVar3.b || i20 <= 0) ? 4096L : i20) * ((long) oVar3.f17479g)) * ((long) oVar3.f17480h)) / 8) + 64;
                }
                b bVar = new b(b0Var, aVar4, jB, j7, j5, j6, j2, Math.max(6, i18));
                this.f17262l = bVar;
                nVar = bVar.f17249a;
            }
            lVar.v(nVar);
            this.f17257g = 5;
            return 0;
        }
        if (i4 != 5) {
            kotlinx.io.a.z();
            return 0;
        }
        this.f17256f.getClass();
        this.f17259i.getClass();
        b bVar2 = this.f17262l;
        if (bVar2 != null && bVar2.f17250c != null) {
            return bVar2.b(kVar, mVar);
        }
        if (this.n == -1) {
            o oVar4 = this.f17259i;
            ((g) kVar).f17293f = 0;
            g gVar4 = (g) kVar;
            gVar4.b(1, false);
            byte[] bArr6 = new byte[1];
            gVar4.i(bArr6, 0, 1, false);
            boolean z4 = (bArr6[0] & 1) == 1;
            gVar4.b(2, false);
            i7 = z4 ? 7 : 6;
            com.bumptech.glide.util.a aVar5 = new com.bumptech.glide.util.a(i7);
            byte[] bArr7 = aVar5.f15602a;
            int i21 = 0;
            while (i21 < i7) {
                int iS = gVar4.s(i21, bArr7, i7 - i21);
                if (iS == -1) {
                    break;
                }
                i21 += iS;
            }
            aVar5.z(i21);
            gVar4.f17293f = 0;
            try {
                long jW = aVar5.w();
                if (!z4) {
                    jW *= (long) oVar4.b;
                }
                j4 = jW;
            } catch (NumberFormatException unused) {
                z = false;
            }
            long j8 = j4;
            if (!z) {
                throw ParserException.a(null, null);
            }
            this.n = j8;
        } else {
            com.bumptech.glide.util.a aVar6 = this.b;
            int i22 = aVar6.f15603c;
            if (i22 < 32768) {
                int i23 = ((g) kVar).read(aVar6.f15602a, i22, MessageValidator.MAX_MESSAGE_LEN - i22);
                z = i23 == -1;
                if (!z) {
                    aVar6.z(i22 + i23);
                } else if (aVar6.a() == 0) {
                    long j9 = this.n * Constants.Network.MAX_PAYLOAD_SIZE;
                    o oVar5 = this.f17259i;
                    int i24 = com.google.android.exoplayer2.util.x.f19759a;
                    this.f17256f.e(j9 / ((long) oVar5.f17477e), 1, this.f17263m, 0, null);
                    return -1;
                }
            } else {
                z = false;
            }
            int i25 = aVar6.b;
            int i26 = this.f17263m;
            int i27 = this.f17260j;
            if (i26 < i27) {
                aVar6.B(Math.min(i27 - i26, aVar6.a()));
            }
            this.f17259i.getClass();
            int i28 = aVar6.b;
            while (true) {
                int i29 = aVar6.f15603c - 16;
                m mVar2 = this.f17254d;
                if (i28 > i29) {
                    if (z) {
                        while (true) {
                            int i30 = aVar6.f15603c;
                            if (i28 <= i30 - this.f17260j) {
                                aVar6.A(i28);
                                try {
                                    zK = in.swiggy.android.instamart_widgets.di.a.k(aVar6, this.f17259i, this.f17261k, mVar2);
                                } catch (IndexOutOfBoundsException unused2) {
                                    zK = false;
                                }
                                if (aVar6.b > aVar6.f15603c) {
                                    zK = false;
                                }
                                if (zK) {
                                    aVar6.A(i28);
                                    j3 = mVar2.f17312a;
                                    break;
                                }
                                i28++;
                            } else {
                                aVar6.A(i30);
                            }
                        }
                    } else {
                        aVar6.A(i28);
                    }
                    j3 = -1;
                    break;
                }
                aVar6.A(i28);
                if (in.swiggy.android.instamart_widgets.di.a.k(aVar6, this.f17259i, this.f17261k, mVar2)) {
                    aVar6.A(i28);
                    j3 = mVar2.f17312a;
                    break;
                }
                i28++;
            }
            int i31 = aVar6.b - i25;
            aVar6.A(i25);
            this.f17256f.c(i31, aVar6);
            int i32 = this.f17263m + i31;
            this.f17263m = i32;
            if (j3 != -1) {
                long j10 = this.n * Constants.Network.MAX_PAYLOAD_SIZE;
                o oVar6 = this.f17259i;
                int i33 = com.google.android.exoplayer2.util.x.f19759a;
                this.f17256f.e(j10 / ((long) oVar6.f17477e), 1, i32, 0, null);
                this.f17263m = 0;
                this.n = j3;
            }
            if (aVar6.a() < 16) {
                int iA = aVar6.a();
                byte[] bArr8 = aVar6.f15602a;
                System.arraycopy(bArr8, aVar6.b, bArr8, 0, iA);
                aVar6.A(0);
                aVar6.z(iA);
            }
        }
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void release() {
    }
}
