package com.google.android.exoplayer2.source.hls;

import androidx.appcompat.widget.a1;
import com.google.android.exoplayer2.extractor.u;
import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.util.x;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.EOFException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements v {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o0 f18489f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final o0 f18490g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f18491a;
    public final o0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o0 f18492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f18493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f18494e;

    static {
        n0 n0Var = new n0();
        n0Var.f18067k = "application/id3";
        f18489f = new o0(n0Var);
        n0 n0Var2 = new n0();
        n0Var2.f18067k = "application/x-emsg";
        f18490g = new o0(n0Var2);
    }

    public p(v vVar, int i2) {
        this.f18491a = vVar;
        if (i2 == 1) {
            this.b = f18489f;
        } else {
            if (i2 != 3) {
                com.google.gson.internal.c.t(a1.i(33, i2, "Unknown metadataType: "));
                throw null;
            }
            this.b = f18490g;
        }
        this.f18493d = new byte[0];
        this.f18494e = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.v
    public final int a(com.google.android.exoplayer2.upstream.g gVar, int i2, boolean z) throws EOFException {
        int i3 = this.f18494e + i2;
        byte[] bArr = this.f18493d;
        if (bArr.length < i3) {
            this.f18493d = Arrays.copyOf(bArr, (i3 / 2) + i3);
        }
        int i4 = gVar.read(this.f18493d, this.f18494e, i2);
        if (i4 != -1) {
            this.f18494e += i4;
            return i4;
        }
        if (z) {
            return -1;
        }
        kotlinx.io.a.o();
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.v
    public final void b(o0 o0Var) {
        this.f18492c = o0Var;
        this.f18491a.b(this.b);
    }

    @Override // com.google.android.exoplayer2.extractor.v
    public final void c(int i2, com.bumptech.glide.util.a aVar) {
        int i3 = this.f18494e + i2;
        byte[] bArr = this.f18493d;
        if (bArr.length < i3) {
            this.f18493d = Arrays.copyOf(bArr, (i3 / 2) + i3);
        }
        aVar.c(this.f18494e, this.f18493d, i2);
        this.f18494e += i2;
    }

    @Override // com.google.android.exoplayer2.extractor.v
    public final void e(long j2, int i2, int i3, int i4, u uVar) {
        this.f18492c.getClass();
        int i5 = this.f18494e - i4;
        com.bumptech.glide.util.a aVar = new com.bumptech.glide.util.a(Arrays.copyOfRange(this.f18493d, i5 - i3, i5));
        byte[] bArr = this.f18493d;
        System.arraycopy(bArr, i5, bArr, 0, i4);
        this.f18494e = i4;
        String str = this.f18492c.f18089l;
        o0 o0Var = this.b;
        String str2 = o0Var.f18089l;
        String str3 = o0Var.f18089l;
        if (!x.a(str, str2)) {
            if (!"application/x-emsg".equals(this.f18492c.f18089l)) {
                String strValueOf = String.valueOf(this.f18492c.f18089l);
                LogInstrumentation.w("HlsSampleStreamWrapper", strValueOf.length() != 0 ? "Ignoring sample for unsupported format: ".concat(strValueOf) : new String("Ignoring sample for unsupported format: "));
                return;
            }
            EventMessage eventMessageH0 = com.google.android.exoplayer2.metadata.emsg.a.h0(aVar);
            o0 o0VarR = eventMessageH0.r();
            if (o0VarR == null || !x.a(str3, o0VarR.f18089l)) {
                LogInstrumentation.w("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + eventMessageH0.r());
                return;
            }
            byte[] bArrQ1 = eventMessageH0.q1();
            bArrQ1.getClass();
            aVar = new com.bumptech.glide.util.a(bArrQ1);
        }
        int iA = aVar.a();
        v vVar = this.f18491a;
        vVar.c(iA, aVar);
        vVar.e(j2, i2, iA, i4, uVar);
    }
}
