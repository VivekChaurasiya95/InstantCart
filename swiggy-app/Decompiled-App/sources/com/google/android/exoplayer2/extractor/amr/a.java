package com.google.android.exoplayer2.extractor.amr;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.extractor.j;
import com.google.android.exoplayer2.extractor.k;
import com.google.android.exoplayer2.extractor.l;
import com.google.android.exoplayer2.extractor.m;
import com.google.android.exoplayer2.extractor.n;
import com.google.android.exoplayer2.extractor.s;
import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.util.c;
import com.google.android.exoplayer2.util.x;
import com.google.common.base.i;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements j {
    public static final int[] n = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] o;
    public static final byte[] p;
    public static final byte[] q;
    public static final int r;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f17221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f17224f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17226h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f17227i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public l f17228j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public v f17229k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public s f17230l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f17231m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f17220a = new byte[1];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17225g = -1;

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        o = iArr;
        int i2 = x.f19759a;
        Charset charset = i.f22913c;
        p = "#!AMR\n".getBytes(charset);
        q = "#!AMR-WB\n".getBytes(charset);
        r = iArr[8];
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void a(long j2, long j3) {
        this.f17221c = 0L;
        this.f17222d = 0;
        this.f17223e = 0;
        if (j2 != 0) {
            s sVar = this.f17230l;
            if (sVar instanceof com.google.android.exoplayer2.extractor.mp3.a) {
                com.google.android.exoplayer2.extractor.mp3.a aVar = (com.google.android.exoplayer2.extractor.mp3.a) sVar;
                this.f17227i = (Math.max(0L, j2 - aVar.b) * 8000000) / ((long) aVar.f17350e);
                return;
            }
        }
        this.f17227i = 0L;
    }

    public final int b(k kVar) throws ParserException {
        boolean z;
        kVar.l();
        byte[] bArr = this.f17220a;
        kVar.n(0, bArr, 1);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            StringBuilder sb = new StringBuilder(42);
            sb.append("Invalid padding bits for frame header ");
            sb.append((int) b);
            throw ParserException.a(sb.toString(), null);
        }
        int i2 = (b >> 3) & 15;
        if (i2 >= 0 && i2 <= 15 && (((z = this.b) && (i2 < 10 || i2 > 13)) || (!z && (i2 < 12 || i2 > 14)))) {
            return z ? o[i2] : n[i2];
        }
        String str = this.b ? "WB" : "NB";
        StringBuilder sb2 = new StringBuilder(str.length() + 35);
        sb2.append("Illegal AMR ");
        sb2.append(str);
        sb2.append(" frame type ");
        sb2.append(i2);
        throw ParserException.a(sb2.toString(), null);
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final boolean c(k kVar) {
        return e(kVar);
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void d(l lVar) {
        this.f17228j = lVar;
        this.f17229k = lVar.y(0, 1);
        lVar.x();
    }

    public final boolean e(k kVar) {
        kVar.l();
        byte[] bArr = p;
        byte[] bArr2 = new byte[bArr.length];
        kVar.n(0, bArr2, bArr.length);
        if (Arrays.equals(bArr2, bArr)) {
            this.b = false;
            kVar.w(bArr.length);
            return true;
        }
        kVar.l();
        byte[] bArr3 = q;
        byte[] bArr4 = new byte[bArr3.length];
        kVar.n(0, bArr4, bArr3.length);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.b = true;
        kVar.w(bArr3.length);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0078  */
    /* JADX WARN: Code duplicated, block: B:34:0x0081  */
    @Override // com.google.android.exoplayer2.extractor.j
    public final int f(k kVar, m mVar) throws ParserException {
        int iA;
        int i2;
        c.j(this.f17229k);
        int i3 = x.f19759a;
        if (((g) kVar).f17291d == 0 && !e(kVar)) {
            throw ParserException.a("Could not find AMR header.", null);
        }
        if (!this.f17231m) {
            this.f17231m = true;
            boolean z = this.b;
            String str = z ? "audio/amr-wb" : "audio/3gpp";
            int i4 = z ? 16000 : 8000;
            v vVar = this.f17229k;
            n0 n0Var = new n0();
            n0Var.f18067k = str;
            n0Var.f18068l = r;
            n0Var.x = 1;
            n0Var.y = i4;
            vVar.b(new o0(n0Var));
        }
        int i5 = -1;
        if (this.f17223e == 0) {
            try {
                int iB = b(kVar);
                this.f17222d = iB;
                this.f17223e = iB;
                if (this.f17225g == -1) {
                    this.f17225g = iB;
                }
                if (this.f17225g == iB) {
                    this.f17226h++;
                }
                iA = this.f17229k.a(kVar, this.f17223e, true);
                if (iA != -1) {
                    i2 = this.f17223e - iA;
                    this.f17223e = i2;
                    i5 = 0;
                    if (i2 <= 0) {
                        this.f17229k.e(this.f17221c + this.f17227i, 1, this.f17222d, 0, null);
                        this.f17221c += 20000;
                    }
                }
            } catch (EOFException unused) {
            }
        } else {
            iA = this.f17229k.a(kVar, this.f17223e, true);
            if (iA != -1) {
                i2 = this.f17223e - iA;
                this.f17223e = i2;
                i5 = 0;
                if (i2 <= 0) {
                    this.f17229k.e(this.f17221c + this.f17227i, 1, this.f17222d, 0, null);
                    this.f17221c += 20000;
                }
            }
        }
        if (!this.f17224f) {
            n nVar = new n(-9223372036854775807L);
            this.f17230l = nVar;
            this.f17228j.v(nVar);
            this.f17224f = true;
        }
        return i5;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void release() {
    }
}
