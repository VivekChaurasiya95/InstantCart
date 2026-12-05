package com.google.android.exoplayer2.extractor.ogg;

import androidx.compose.animation.core.d2;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.k;
import com.google.android.exoplayer2.extractor.l;
import com.google.android.exoplayer2.extractor.m;
import com.google.android.exoplayer2.extractor.s;
import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.extractor.y;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.util.x;
import com.newrelic.agent.android.util.Constants;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements com.google.android.exoplayer2.extractor.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f17497a;
    public i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17498c;

    @Override // com.google.android.exoplayer2.extractor.j
    public final void a(long j2, long j3) {
        i iVar = this.b;
        if (iVar != null) {
            e eVar = iVar.f17509a;
            f fVar = eVar.f17499a;
            fVar.f17503a = 0;
            fVar.b = 0L;
            fVar.f17504c = 0;
            fVar.f17505d = 0;
            fVar.f17506e = 0;
            eVar.b.x(0);
            eVar.f17500c = -1;
            eVar.f17502e = false;
            if (j2 == 0) {
                iVar.d(!iVar.f17519l);
                return;
            }
            if (iVar.f17515h != 0) {
                long j4 = (((long) iVar.f17516i) * j3) / Constants.Network.MAX_PAYLOAD_SIZE;
                iVar.f17512e = j4;
                g gVar = iVar.f17511d;
                int i2 = x.f19759a;
                gVar.B(j4);
                iVar.f17515h = 2;
            }
        }
    }

    public final boolean b(k kVar) {
        boolean zC;
        f fVar = new f();
        if (fVar.a(kVar, true) && (fVar.f17503a & 2) == 2) {
            int iMin = Math.min(fVar.f17506e, 8);
            com.bumptech.glide.util.a aVar = new com.bumptech.glide.util.a(iMin);
            kVar.n(0, aVar.f15602a, iMin);
            aVar.A(0);
            if (aVar.a() >= 5 && aVar.q() == 127 && aVar.r() == 1179402563) {
                this.b = new c();
                return true;
            }
            aVar.A(0);
            try {
                zC = y.c(1, aVar, true);
            } catch (ParserException unused) {
                zC = false;
            }
            if (zC) {
                this.b = new j();
            } else {
                aVar.A(0);
                if (h.e(aVar, h.n)) {
                    this.b = new h();
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final boolean c(k kVar) {
        try {
            return b(kVar);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void d(l lVar) {
        this.f17497a = lVar;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x016b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x016c  */
    @Override // com.google.android.exoplayer2.extractor.j
    public final int f(k kVar, m mVar) throws ParserException, EOFException, InterruptedIOException {
        byte[] bArr;
        com.google.android.exoplayer2.util.c.j(this.f17497a);
        if (this.b == null) {
            if (!b(kVar)) {
                throw ParserException.a("Failed to determine bitstream type", null);
            }
            ((com.google.android.exoplayer2.extractor.g) kVar).f17293f = 0;
        }
        if (!this.f17498c) {
            v vVarY = this.f17497a.y(0, 1);
            this.f17497a.x();
            i iVar = this.b;
            iVar.f17510c = this.f17497a;
            iVar.b = vVarY;
            iVar.d(true);
            this.f17498c = true;
        }
        i iVar2 = this.b;
        e eVar = iVar2.f17509a;
        com.google.android.exoplayer2.util.c.j(iVar2.b);
        int i2 = x.f19759a;
        int i3 = iVar2.f17515h;
        if (i3 != 0) {
            if (i3 == 1) {
                ((com.google.android.exoplayer2.extractor.g) kVar).w((int) iVar2.f17513f);
                iVar2.f17515h = 2;
                return 0;
            }
            if (i3 != 2) {
                if (i3 == 3) {
                    return -1;
                }
                kotlinx.io.a.z();
                return 0;
            }
            long jY = iVar2.f17511d.y(kVar);
            if (jY >= 0) {
                mVar.f17312a = jY;
                return 1;
            }
            if (jY < -1) {
                iVar2.a(-(jY + 2));
            }
            if (!iVar2.f17519l) {
                s sVarU = iVar2.f17511d.u();
                com.google.android.exoplayer2.util.c.j(sVarU);
                iVar2.f17510c.v(sVarU);
                iVar2.f17519l = true;
            }
            if (iVar2.f17518k <= 0 && !eVar.b(kVar)) {
                iVar2.f17515h = 3;
                return -1;
            }
            iVar2.f17518k = 0L;
            com.bumptech.glide.util.a aVar = eVar.b;
            long jB = iVar2.b(aVar);
            if (jB >= 0) {
                long j2 = iVar2.f17514g;
                if (j2 + jB >= iVar2.f17512e) {
                    long j3 = (j2 * Constants.Network.MAX_PAYLOAD_SIZE) / ((long) iVar2.f17516i);
                    iVar2.b.c(aVar.f15603c, aVar);
                    iVar2.b.e(j3, 1, aVar.f15603c, 0, null);
                    iVar2.f17512e = -1L;
                }
            }
            iVar2.f17514g += jB;
            return 0;
        }
        while (true) {
            boolean zB = eVar.b(kVar);
            com.bumptech.glide.util.a aVar2 = eVar.b;
            if (!zB) {
                iVar2.f17515h = 3;
                return -1;
            }
            long j4 = ((com.google.android.exoplayer2.extractor.g) kVar).f17291d;
            long j5 = iVar2.f17513f;
            iVar2.f17518k = j4 - j5;
            if (!iVar2.c(aVar2, j5, iVar2.f17517j)) {
                o0 o0Var = (o0) iVar2.f17517j.f23455a;
                iVar2.f17516i = o0Var.z;
                if (!iVar2.f17520m) {
                    iVar2.b.b(o0Var);
                    iVar2.f17520m = true;
                }
                d2 d2Var = (d2) iVar2.f17517j.b;
                if (d2Var == null) {
                    long j6 = ((com.google.android.exoplayer2.extractor.g) kVar).f17290c;
                    if (j6 == -1) {
                        iVar2.f17511d = new in.swiggy.android.discovery.sheets.a(24);
                    } else {
                        f fVar = eVar.f17499a;
                        iVar2.f17511d = new b(iVar2, iVar2.f17513f, j6, fVar.f17505d + fVar.f17506e, fVar.b, (fVar.f17503a & 4) != 0);
                    }
                    iVar2.f17515h = 2;
                    bArr = aVar2.f15602a;
                    if (bArr.length == 65025) {
                        return 0;
                    }
                    aVar2.y(aVar2.f15603c, Arrays.copyOf(bArr, Math.max(65025, aVar2.f15603c)));
                    return 0;
                }
                iVar2.f17511d = d2Var;
                iVar2.f17515h = 2;
                bArr = aVar2.f15602a;
                if (bArr.length == 65025) {
                    return 0;
                }
                aVar2.y(aVar2.f15603c, Arrays.copyOf(bArr, Math.max(65025, aVar2.f15603c)));
                return 0;
            }
            iVar2.f17513f = ((com.google.android.exoplayer2.extractor.g) kVar).f17291d;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void release() {
    }
}
