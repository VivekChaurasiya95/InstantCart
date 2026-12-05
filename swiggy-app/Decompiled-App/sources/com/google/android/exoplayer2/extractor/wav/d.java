package com.google.android.exoplayer2.extractor.wav;

import android.util.Pair;
import androidx.transition.h;
import com.caverock.androidsvg.n;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.extractor.j;
import com.google.android.exoplayer2.extractor.k;
import com.google.android.exoplayer2.extractor.l;
import com.google.android.exoplayer2.extractor.m;
import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.util.x;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f17799a;
    public v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f17801d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f17802e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17803f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f17804g;

    @Override // com.google.android.exoplayer2.extractor.j
    public final void a(long j2, long j3) {
        this.f17800c = j2 == 0 ? 0 : 4;
        b bVar = this.f17802e;
        if (bVar != null) {
            bVar.c(j3);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final boolean c(k kVar) {
        return h.v(kVar);
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void d(l lVar) {
        this.f17799a = lVar;
        this.b = lVar.y(0, 1);
        lVar.x();
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0182  */
    @Override // com.google.android.exoplayer2.extractor.j
    public final int f(k kVar, m mVar) throws ParserException, EOFException, InterruptedIOException {
        byte[] bArr;
        int i2;
        com.google.android.exoplayer2.util.c.j(this.b);
        int i3 = x.f19759a;
        int i4 = this.f17800c;
        int iT = 4;
        if (i4 == 0) {
            com.google.android.exoplayer2.util.c.i(((g) kVar).f17291d == 0);
            int i5 = this.f17803f;
            if (i5 != -1) {
                ((g) kVar).w(i5);
                this.f17800c = 4;
                return 0;
            }
            if (!h.v(kVar)) {
                throw ParserException.a("Unsupported or unrecognized wav file type.", null);
            }
            g gVar = (g) kVar;
            gVar.w((int) (gVar.p() - gVar.f17291d));
            this.f17800c = 1;
            return 0;
        }
        long jG = -1;
        if (i4 == 1) {
            com.bumptech.glide.util.a aVar = new com.bumptech.glide.util.a(8);
            n nVarC = n.c(kVar, aVar);
            if (nVarC.f15795a != 1685272116) {
                ((g) kVar).f17293f = 0;
            } else {
                g gVar2 = (g) kVar;
                gVar2.b(8, false);
                aVar.A(0);
                gVar2.i(aVar.f15602a, 0, 8, false);
                jG = aVar.g();
                gVar2.w(((int) nVarC.b) + 8);
            }
            this.f17801d = jG;
            this.f17800c = 2;
            return 0;
        }
        if (i4 != 2) {
            if (i4 != 3) {
                if (i4 != 4) {
                    kotlinx.io.a.z();
                    return 0;
                }
                com.google.android.exoplayer2.util.c.i(this.f17804g != -1);
                long j2 = this.f17804g - ((g) kVar).f17291d;
                b bVar = this.f17802e;
                bVar.getClass();
                return bVar.b(kVar, j2) ? -1 : 0;
            }
            ((g) kVar).f17293f = 0;
            n nVarT = h.T(1684108385, kVar, new com.bumptech.glide.util.a(8));
            g gVar3 = (g) kVar;
            gVar3.w(8);
            Pair pairCreate = Pair.create(Long.valueOf(gVar3.f17291d), Long.valueOf(nVarT.b));
            this.f17803f = ((Long) pairCreate.first).intValue();
            long jLongValue = ((Long) pairCreate.second).longValue();
            long j3 = this.f17801d;
            if (j3 != -1 && jLongValue == 4294967295L) {
                jLongValue = j3;
            }
            long j4 = ((long) this.f17803f) + jLongValue;
            this.f17804g = j4;
            long j5 = gVar3.f17290c;
            if (j5 != -1 && j4 > j5) {
                StringBuilder sb = new StringBuilder(69);
                sb.append("Data exceeds input length: ");
                sb.append(j4);
                sb.append(", ");
                sb.append(j5);
                LogInstrumentation.w("WavExtractor", sb.toString());
                this.f17804g = j5;
            }
            b bVar2 = this.f17802e;
            bVar2.getClass();
            bVar2.a(this.f17803f, this.f17804g);
            this.f17800c = 4;
            return 0;
        }
        com.bumptech.glide.util.a aVar2 = new com.bumptech.glide.util.a(16);
        long j6 = h.T(1718449184, kVar, aVar2).b;
        com.google.android.exoplayer2.util.c.i(j6 >= 16);
        g gVar4 = (g) kVar;
        gVar4.i(aVar2.f15602a, 0, 16, false);
        aVar2.A(0);
        int iJ = aVar2.j();
        int iJ2 = aVar2.j();
        int i6 = aVar2.i();
        aVar2.i();
        int iJ3 = aVar2.j();
        int iJ4 = aVar2.j();
        int i7 = ((int) j6) - 16;
        if (i7 > 0) {
            bArr = new byte[i7];
            gVar4.i(bArr, 0, i7, false);
        } else {
            bArr = x.f19763f;
        }
        gVar4.w((int) (gVar4.p() - gVar4.f17291d));
        com.google.android.exoplayer2.audio.b bVar3 = new com.google.android.exoplayer2.audio.b();
        bVar3.f16937a = iJ2;
        bVar3.b = i6;
        bVar3.f16938c = iJ3;
        bVar3.f16939d = iJ4;
        bVar3.f16940e = bArr;
        if (iJ == 17) {
            this.f17802e = new a(this.f17799a, this.b, bVar3);
        } else if (iJ == 6) {
            this.f17802e = new c(this.f17799a, this.b, bVar3, "audio/g711-alaw", -1);
        } else if (iJ == 7) {
            this.f17802e = new c(this.f17799a, this.b, bVar3, "audio/g711-mlaw", -1);
        } else {
            if (iJ == 1) {
                iT = x.t(iJ4);
                i2 = iT;
            } else {
                if (iJ != 3) {
                    if (iJ == 65534) {
                        iT = x.t(iJ4);
                        i2 = iT;
                    }
                } else if (iJ4 == 32) {
                    i2 = iT;
                }
                i2 = 0;
            }
            if (i2 == 0) {
                StringBuilder sb2 = new StringBuilder(40);
                sb2.append("Unsupported WAV format type: ");
                sb2.append(iJ);
                throw ParserException.c(sb2.toString());
            }
            this.f17802e = new c(this.f17799a, this.b, bVar3, "audio/raw", i2);
        }
        this.f17800c = 3;
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void release() {
    }
}
