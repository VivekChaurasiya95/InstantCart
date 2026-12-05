package com.google.android.exoplayer2.audio;

import android.content.Context;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.j1;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.u1;
import com.google.common.collect.ImmutableList;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.util.Constants;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class g0 extends com.google.android.exoplayer2.mediacodec.n implements com.google.android.exoplayer2.util.l {
    public final Context m2;
    public final in.swiggy.android.widget.compact.item.v2.compose.factory.j n2;
    public final d0 o2;
    public int p2;
    public boolean q2;
    public o0 r2;
    public long s2;
    public boolean t2;
    public boolean u2;
    public boolean v2;
    public com.google.android.exoplayer2.f0 w2;

    public g0(Context context, com.google.android.exoplayer2.mediacodec.j jVar, boolean z, Handler handler, com.google.android.exoplayer2.b0 b0Var, d0 d0Var) {
        super(1, jVar, z, 44100.0f);
        this.m2 = context.getApplicationContext();
        this.o2 = d0Var;
        this.n2 = new in.swiggy.android.widget.compact.item.v2.compose.factory.j(6, handler, b0Var);
        d0Var.r = new com.google.android.gms.auth.api.signin.internal.h(this, 26);
    }

    public static ImmutableList o0(com.google.android.exoplayer2.mediacodec.o oVar, o0 o0Var, boolean z, d0 d0Var) {
        String str = o0Var.f18089l;
        if (str == null) {
            return ImmutableList.m();
        }
        if (d0Var.g(o0Var) != 0) {
            List listE = com.google.android.exoplayer2.mediacodec.s.e("audio/raw", false, false);
            com.google.android.exoplayer2.mediacodec.l lVar = listE.isEmpty() ? null : (com.google.android.exoplayer2.mediacodec.l) listE.get(0);
            if (lVar != null) {
                return ImmutableList.o(lVar);
            }
        }
        oVar.getClass();
        List listE2 = com.google.android.exoplayer2.mediacodec.s.e(str, z, false);
        String strB = com.google.android.exoplayer2.mediacodec.s.b(o0Var);
        if (strB == null) {
            return ImmutableList.j(listE2);
        }
        List listE3 = com.google.android.exoplayer2.mediacodec.s.e(strB, z, false);
        int i2 = ImmutableList.b;
        com.google.common.collect.l0 l0Var = new com.google.common.collect.l0();
        l0Var.J(listE2);
        l0Var.J(listE3);
        return l0Var.K();
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final com.google.android.exoplayer2.decoder.g A(com.google.android.exoplayer2.mediacodec.l lVar, o0 o0Var, o0 o0Var2) {
        com.google.android.exoplayer2.decoder.g gVarB = lVar.b(o0Var, o0Var2);
        int i2 = gVarB.f17165e;
        if (n0(lVar, o0Var2) > this.p2) {
            i2 |= 64;
        }
        int i3 = i2;
        return new com.google.android.exoplayer2.decoder.g(lVar.f17940a, o0Var, o0Var2, i3 != 0 ? 0 : gVarB.f17164d, i3);
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final float K(float f2, o0[] o0VarArr) {
        int iMax = -1;
        for (o0 o0Var : o0VarArr) {
            int i2 = o0Var.z;
            if (i2 != -1) {
                iMax = Math.max(iMax, i2);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f2;
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final ArrayList L(com.google.android.exoplayer2.mediacodec.o oVar, o0 o0Var, boolean z) {
        return com.google.android.exoplayer2.mediacodec.s.g(o0(oVar, o0Var, z, this.o2), o0Var);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b1  */
    @Override // com.google.android.exoplayer2.mediacodec.n
    public final com.google.android.exoplayer2.mediacodec.i M(com.google.android.exoplayer2.mediacodec.l lVar, o0 o0Var, MediaCrypto mediaCrypto, float f2) {
        boolean z;
        o0[] o0VarArr = this.f17184h;
        o0VarArr.getClass();
        int iN0 = n0(lVar, o0Var);
        if (o0VarArr.length != 1) {
            for (o0 o0Var2 : o0VarArr) {
                if (lVar.b(o0Var, o0Var2).f17164d != 0) {
                    iN0 = Math.max(iN0, n0(lVar, o0Var2));
                }
            }
        }
        this.p2 = iN0;
        String str = lVar.f17940a;
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        if (i2 < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(com.google.android.exoplayer2.util.x.f19760c)) {
            String str2 = com.google.android.exoplayer2.util.x.b;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        this.q2 = z;
        String str3 = lVar.f17941c;
        int i3 = this.p2;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str3);
        int i4 = o0Var.y;
        String str4 = o0Var.f18089l;
        mediaFormat.setInteger("channel-count", i4);
        int i5 = o0Var.z;
        mediaFormat.setInteger("sample-rate", i5);
        com.google.android.exoplayer2.util.c.s(mediaFormat, o0Var.n);
        com.google.android.exoplayer2.util.c.r(mediaFormat, "max-input-size", i3);
        if (i2 >= 23) {
            mediaFormat.setInteger(HexAttribute.HEX_ATTR_THREAD_PRI, 0);
            if (f2 != -1.0f) {
                if (i2 == 23) {
                    String str5 = com.google.android.exoplayer2.util.x.f19761d;
                    if (!"ZTE B2017G".equals(str5) && !"AXON 7 mini".equals(str5)) {
                        mediaFormat.setFloat("operating-rate", f2);
                    }
                } else {
                    mediaFormat.setFloat("operating-rate", f2);
                }
            }
        }
        if (i2 <= 28 && "audio/ac4".equals(str4)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i2 >= 24) {
            int i6 = o0Var.y;
            n0 n0Var = new n0();
            n0Var.f18067k = "audio/raw";
            n0Var.x = i6;
            n0Var.y = i5;
            n0Var.z = 4;
            if (this.o2.g(new o0(n0Var)) == 2) {
                mediaFormat.setInteger("pcm-encoding", 4);
            }
        }
        if (i2 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        this.r2 = (!"audio/raw".equals(lVar.b) || "audio/raw".equals(str4)) ? null : o0Var;
        return new com.google.android.exoplayer2.mediacodec.i(lVar, mediaFormat, o0Var, null, mediaCrypto);
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final void R(Exception exc) {
        com.google.android.exoplayer2.util.b.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = this.n2;
        Handler handler = (Handler) jVar.b;
        if (handler != null) {
            handler.post(new n(jVar, exc, 0));
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final void S(long j2, long j3, String str) {
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = this.n2;
        Handler handler = (Handler) jVar.b;
        if (handler != null) {
            handler.post(new m(jVar, str, j2, j3, 0));
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final void T(String str) {
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = this.n2;
        Handler handler = (Handler) jVar.b;
        if (handler != null) {
            handler.post(new androidx.work.impl.utils.c(11, jVar, str));
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final com.google.android.exoplayer2.decoder.g U(in.swiggy.android.widget.compact.item.compose.factory.j jVar) {
        com.google.android.exoplayer2.decoder.g gVarU = super.U(jVar);
        o0 o0Var = (o0) jVar.f69688c;
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar2 = this.n2;
        Handler handler = (Handler) jVar2.b;
        if (handler != null) {
            handler.post(new androidx.camera.camera2.internal.compat.g(20, jVar2, o0Var, gVarU));
        }
        return gVarU;
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final void V(o0 o0Var, MediaFormat mediaFormat) throws ExoPlaybackException {
        int iT;
        o0 o0Var2 = this.r2;
        int[] iArr = null;
        if (o0Var2 != null) {
            o0Var = o0Var2;
        } else if (this.J != null) {
            String str = o0Var.f18089l;
            int i2 = o0Var.y;
            if ("audio/raw".equals(str)) {
                iT = o0Var.A;
            } else if (com.google.android.exoplayer2.util.x.f19759a < 24 || !mediaFormat.containsKey("pcm-encoding")) {
                iT = mediaFormat.containsKey("v-bits-per-sample") ? com.google.android.exoplayer2.util.x.t(mediaFormat.getInteger("v-bits-per-sample")) : 2;
            } else {
                iT = mediaFormat.getInteger("pcm-encoding");
            }
            n0 n0Var = new n0();
            n0Var.f18067k = "audio/raw";
            n0Var.z = iT;
            n0Var.A = o0Var.B;
            n0Var.B = o0Var.C;
            n0Var.x = mediaFormat.getInteger("channel-count");
            n0Var.y = mediaFormat.getInteger("sample-rate");
            o0Var = new o0(n0Var);
            if (this.q2 && o0Var.y == 6 && i2 < 6) {
                iArr = new int[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    iArr[i3] = i3;
                }
            }
        }
        try {
            this.o2.b(o0Var, iArr);
        } catch (AudioSink$ConfigurationException e2) {
            throw f(e2, e2.f16928a, false, 5001);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final void X() {
        this.o2.G = true;
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final void Y(com.google.android.exoplayer2.decoder.e eVar) {
        if (!this.t2 || eVar.c(Integer.MIN_VALUE)) {
            return;
        }
        if (Math.abs(eVar.f17158f - this.s2) > 500000) {
            this.s2 = eVar.f17158f;
        }
        this.t2 = false;
    }

    @Override // com.google.android.exoplayer2.util.l
    public final j1 a() {
        d0 d0Var = this.o2;
        return d0Var.f16967k ? d0Var.y : d0Var.h().f17079a;
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final boolean a0(long j2, long j3, com.google.android.exoplayer2.mediacodec.k kVar, ByteBuffer byteBuffer, int i2, int i3, int i4, long j4, boolean z, boolean z2, o0 o0Var) throws ExoPlaybackException {
        byteBuffer.getClass();
        if (this.r2 != null && (i3 & 2) != 0) {
            kVar.getClass();
            kVar.x(i2, false);
            return true;
        }
        d0 d0Var = this.o2;
        if (z) {
            if (kVar != null) {
                kVar.x(i2, false);
            }
            this.h2.f17148f += i4;
            d0Var.G = true;
            return true;
        }
        try {
            if (!d0Var.k(byteBuffer, j4, i4)) {
                return false;
            }
            if (kVar != null) {
                kVar.x(i2, false);
            }
            this.h2.f17147e += i4;
            return true;
        } catch (AudioSink$InitializationException e2) {
            throw f(e2, e2.b, e2.f16929a, 5001);
        } catch (AudioSink$WriteException e3) {
            throw f(e3, o0Var, e3.f16930a, 5002);
        }
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.q1
    public final void b(int i2, Object obj) {
        d0 d0Var = this.o2;
        if (i2 == 2) {
            float fFloatValue = ((Float) obj).floatValue();
            if (d0Var.J != fFloatValue) {
                d0Var.J = fFloatValue;
                if (d0Var.n()) {
                    int i3 = com.google.android.exoplayer2.util.x.f19759a;
                    AudioTrack audioTrack = d0Var.u;
                    float f2 = d0Var.J;
                    if (i3 >= 21) {
                        audioTrack.setVolume(f2);
                        return;
                    } else {
                        audioTrack.setStereoVolume(f2, f2);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i2 == 3) {
            g gVar = (g) obj;
            if (d0Var.v.equals(gVar)) {
                return;
            }
            d0Var.v = gVar;
            if (d0Var.Y) {
                return;
            }
            d0Var.d();
            return;
        }
        if (i2 == 6) {
            t tVar = (t) obj;
            if (d0Var.X.equals(tVar)) {
                return;
            }
            tVar.getClass();
            if (d0Var.u != null) {
                d0Var.X.getClass();
            }
            d0Var.X = tVar;
            return;
        }
        switch (i2) {
            case 9:
                d0Var.s(d0Var.h().f17079a, ((Boolean) obj).booleanValue());
                break;
            case 10:
                int iIntValue = ((Integer) obj).intValue();
                if (d0Var.W != iIntValue) {
                    d0Var.W = iIntValue;
                    d0Var.V = iIntValue != 0;
                    d0Var.d();
                }
                break;
            case 11:
                this.w2 = (com.google.android.exoplayer2.f0) obj;
                break;
        }
    }

    @Override // com.google.android.exoplayer2.util.l
    public final void c(j1 j1Var) {
        d0 d0Var = this.o2;
        d0Var.getClass();
        j1 j1Var2 = new j1(com.google.android.exoplayer2.util.x.h(j1Var.f17874a, 0.1f, 8.0f), com.google.android.exoplayer2.util.x.h(j1Var.b, 0.1f, 8.0f));
        if (!d0Var.f16967k || com.google.android.exoplayer2.util.x.f19759a < 23) {
            d0Var.s(j1Var2, d0Var.h().b);
        } else {
            d0Var.t(j1Var2);
        }
    }

    @Override // com.google.android.exoplayer2.util.l
    public final long d() {
        if (this.f17182f == 2) {
            p0();
        }
        return this.s2;
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final void d0() throws ExoPlaybackException {
        try {
            d0 d0Var = this.o2;
            if (!d0Var.S && d0Var.n() && d0Var.c()) {
                d0Var.p();
                d0Var.S = true;
            }
        } catch (AudioSink$WriteException e2) {
            throw f(e2, e2.b, e2.f16930a, 5002);
        }
    }

    @Override // com.google.android.exoplayer2.e
    public final com.google.android.exoplayer2.util.l g() {
        return this;
    }

    @Override // com.google.android.exoplayer2.e
    public final String h() {
        return "MediaCodecAudioRenderer";
    }

    @Override // com.google.android.exoplayer2.mediacodec.n
    public final boolean i0(o0 o0Var) {
        return this.o2.g(o0Var) != 0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.n, com.google.android.exoplayer2.e
    public final boolean j() {
        if (!this.d2) {
            return false;
        }
        d0 d0Var = this.o2;
        if (d0Var.n()) {
            return d0Var.S && !d0Var.l();
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0050, code lost:
    
        if ((r5.isEmpty() ? null : (com.google.android.exoplayer2.mediacodec.l) r5.get(0)) != null) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.mediacodec.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int j0(com.google.android.exoplayer2.mediacodec.o oVar, o0 o0Var) {
        boolean z;
        boolean z2 = true;
        int iE = com.google.android.exoplayer2.e.e(1, 0, 0);
        if (!com.google.android.exoplayer2.util.m.j(o0Var.f18089l)) {
            return com.google.android.exoplayer2.e.e(0, 0, 0);
        }
        int i2 = com.google.android.exoplayer2.util.x.f19759a >= 21 ? 32 : 0;
        int i3 = o0Var.E;
        boolean z3 = i3 != 0;
        boolean z4 = i3 == 0 || i3 == 2;
        int i4 = 8;
        d0 d0Var = this.o2;
        if (z4 && d0Var.g(o0Var) != 0) {
            if (z3) {
                List listE = com.google.android.exoplayer2.mediacodec.s.e("audio/raw", false, false);
            }
            return com.google.android.exoplayer2.e.e(4, 8, i2);
        }
        if (!"audio/raw".equals(o0Var.f18089l) || d0Var.g(o0Var) != 0) {
            int i5 = o0Var.y;
            int i6 = o0Var.z;
            n0 n0Var = new n0();
            n0Var.f18067k = "audio/raw";
            n0Var.x = i5;
            n0Var.y = i6;
            n0Var.z = 2;
            if (d0Var.g(new o0(n0Var)) != 0) {
                ImmutableList immutableListO0 = o0(oVar, o0Var, false, d0Var);
                if (!immutableListO0.isEmpty()) {
                    if (!z4) {
                        return com.google.android.exoplayer2.e.e(2, 0, 0);
                    }
                    com.google.android.exoplayer2.mediacodec.l lVar = (com.google.android.exoplayer2.mediacodec.l) immutableListO0.get(0);
                    boolean zC = lVar.c(o0Var);
                    if (!zC) {
                        int i7 = 1;
                        while (true) {
                            if (i7 >= immutableListO0.size()) {
                                z = true;
                                z2 = zC;
                                break;
                            }
                            com.google.android.exoplayer2.mediacodec.l lVar2 = (com.google.android.exoplayer2.mediacodec.l) immutableListO0.get(i7);
                            if (lVar2.c(o0Var)) {
                                z = false;
                                lVar = lVar2;
                                break;
                            }
                            i7++;
                        }
                    } else {
                        z = true;
                        z2 = zC;
                        break;
                    }
                    int i8 = z2 ? 4 : 3;
                    if (z2 && lVar.d(o0Var)) {
                        i4 = 16;
                    }
                    return i8 | i4 | i2 | (lVar.f17945g ? 64 : 0) | (z ? 128 : 0);
                }
            }
        }
        return iE;
    }

    @Override // com.google.android.exoplayer2.mediacodec.n, com.google.android.exoplayer2.e
    public final boolean k() {
        return this.o2.l() || super.k();
    }

    @Override // com.google.android.exoplayer2.e
    public final void l() {
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = this.n2;
        this.v2 = true;
        try {
            this.o2.d();
            try {
                this.A = null;
                this.i2 = -9223372036854775807L;
                this.j2 = -9223372036854775807L;
                this.k2 = 0;
                H();
            } finally {
                jVar.r(this.h2);
            }
        } catch (Throwable th) {
            try {
                this.A = null;
                this.i2 = -9223372036854775807L;
                this.j2 = -9223372036854775807L;
                this.k2 = 0;
                H();
                throw th;
            } finally {
                jVar.r(this.h2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.e
    public final void m(boolean z, boolean z2) {
        com.google.android.exoplayer2.decoder.d dVar = new com.google.android.exoplayer2.decoder.d();
        this.h2 = dVar;
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = this.n2;
        Handler handler = (Handler) jVar.b;
        Object[] objArr = 0;
        if (handler != null) {
            handler.post(new p(jVar, dVar, objArr == true ? 1 : 0));
        }
        u1 u1Var = this.f17179c;
        u1Var.getClass();
        boolean z3 = u1Var.f19324a;
        d0 d0Var = this.o2;
        if (z3) {
            d0Var.getClass();
            com.google.android.exoplayer2.util.c.i(com.google.android.exoplayer2.util.x.f19759a >= 21);
            com.google.android.exoplayer2.util.c.i(d0Var.V);
            if (!d0Var.Y) {
                d0Var.Y = true;
                d0Var.d();
            }
        } else if (d0Var.Y) {
            d0Var.Y = false;
            d0Var.d();
        }
        com.google.android.exoplayer2.analytics.x xVar = this.f17181e;
        xVar.getClass();
        d0Var.q = xVar;
    }

    @Override // com.google.android.exoplayer2.mediacodec.n, com.google.android.exoplayer2.e
    public final void n(long j2, boolean z) {
        super.n(j2, z);
        this.o2.d();
        this.s2 = j2;
        this.t2 = true;
        this.u2 = true;
    }

    public final int n0(com.google.android.exoplayer2.mediacodec.l lVar, o0 o0Var) {
        int i2;
        if (!"OMX.google.raw.decoder".equals(lVar.f17940a) || (i2 = com.google.android.exoplayer2.util.x.f19759a) >= 24 || (i2 == 23 && com.google.android.exoplayer2.util.x.C(this.m2))) {
            return o0Var.f18090m;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.e
    public final void o() {
        d0 d0Var = this.o2;
        try {
            try {
                C();
                c0();
                i.c cVar = this.D;
                if (cVar != null) {
                    cVar.I(null);
                }
                this.D = null;
                if (this.v2) {
                    this.v2 = false;
                    d0Var.r();
                }
            } catch (Throwable th) {
                i.c cVar2 = this.D;
                if (cVar2 != null) {
                    cVar2.I(null);
                }
                this.D = null;
                throw th;
            }
        } catch (Throwable th2) {
            if (this.v2) {
                this.v2 = false;
                d0Var.r();
            }
            throw th2;
        }
    }

    @Override // com.google.android.exoplayer2.e
    public final void p() {
        d0 d0Var = this.o2;
        d0Var.U = true;
        if (d0Var.n()) {
            r rVar = d0Var.f16965i.f17053f;
            rVar.getClass();
            rVar.a();
            d0Var.u.play();
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0147  */
    /* JADX WARN: Code duplicated, block: B:70:0x0153 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0155  */
    /* JADX WARN: Code duplicated, block: B:72:0x0161  */
    /* JADX WARN: Code duplicated, block: B:75:0x016d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0171  */
    /* JADX WARN: Code duplicated, block: B:79:0x017f  */
    /* JADX WARN: Code duplicated, block: B:80:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:83:0x0217  */
    /* JADX WARN: Code duplicated, block: B:85:0x0220  */
    /* JADX WARN: Code duplicated, block: B:95:0x0259 A[Catch: Exception -> 0x0274, TRY_LEAVE, TryCatch #0 {Exception -> 0x0274, blocks: (B:93:0x0234, B:95:0x0259), top: B:165:0x0234 }] */
    public final void p0() {
        long j2;
        long jMax;
        boolean z;
        d0 d0Var;
        io.ktor.client.plugins.api.c cVar;
        d0 d0Var2;
        long j3;
        long jA;
        io.ktor.client.plugins.api.c cVar2;
        long jR;
        long J;
        long j4;
        boolean timestamp;
        long j5;
        long j6;
        long j7;
        long j8;
        long j9;
        Method method;
        long jMax2;
        boolean zJ = j();
        d0 d0Var3 = this.o2;
        io.ktor.client.plugins.api.c cVar3 = d0Var3.b;
        if (!d0Var3.n() || d0Var3.H) {
            j2 = Long.MIN_VALUE;
            jMax = Long.MIN_VALUE;
        } else {
            s sVar = d0Var3.f16965i;
            d0 d0Var4 = (d0) sVar.f17049a.b;
            AudioTrack audioTrack = sVar.f17050c;
            audioTrack.getClass();
            j2 = Long.MIN_VALUE;
            if (audioTrack.getPlayState() == 3) {
                long[] jArr = sVar.b;
                j3 = 1000;
                long jA2 = (sVar.a() * Constants.Network.MAX_PAYLOAD_SIZE) / ((long) sVar.f17054g);
                if (jA2 == 0) {
                    z = zJ;
                    d0Var = d0Var3;
                    cVar = cVar3;
                    d0Var2 = d0Var4;
                } else {
                    d0Var2 = d0Var4;
                    long jNanoTime = System.nanoTime() / 1000;
                    if (jNanoTime - sVar.f17060m >= 30000) {
                        int i2 = sVar.v;
                        jArr[i2] = jA2 - jNanoTime;
                        sVar.v = (i2 + 1) % 10;
                        int i3 = sVar.w;
                        if (i3 < 10) {
                            sVar.w = i3 + 1;
                        }
                        sVar.f17060m = jNanoTime;
                        sVar.f17059l = 0L;
                        int i4 = 0;
                        while (true) {
                            int i5 = sVar.w;
                            if (i4 >= i5) {
                                break;
                            }
                            sVar.f17059l = (jArr[i4] / ((long) i5)) + sVar.f17059l;
                            i4++;
                        }
                    }
                    if (sVar.f17055h) {
                        z = zJ;
                        d0Var = d0Var3;
                        cVar = cVar3;
                    } else {
                        r rVar = sVar.f17053f;
                        rVar.getClass();
                        q qVar = rVar.f17044a;
                        if (qVar != null) {
                            AudioTimestamp audioTimestamp = (AudioTimestamp) qVar.f17043e;
                            j4 = 500000;
                            if (jNanoTime - rVar.f17047e >= rVar.f17046d) {
                                rVar.f17047e = jNanoTime;
                                timestamp = ((AudioTrack) qVar.f17042d).getTimestamp(audioTimestamp);
                                if (timestamp) {
                                    long j10 = audioTimestamp.framePosition;
                                    if (qVar.b > j10) {
                                        qVar.f17040a++;
                                    }
                                    qVar.b = j10;
                                    qVar.f17041c = j10 + (qVar.f17040a << 32);
                                }
                                int i6 = rVar.b;
                                if (i6 != 0) {
                                    if (i6 != 1) {
                                        if (i6 != 2) {
                                            if (i6 != 3) {
                                                if (i6 != 4) {
                                                    kotlinx.io.a.z();
                                                    return;
                                                }
                                            } else if (timestamp) {
                                                rVar.a();
                                            }
                                        } else if (!timestamp) {
                                            rVar.a();
                                        }
                                    } else if (!timestamp) {
                                        rVar.a();
                                    } else if (qVar.f17041c > rVar.f17048f) {
                                        rVar.b(2);
                                    }
                                } else if (timestamp) {
                                    if (audioTimestamp.nanoTime / 1000 >= rVar.f17045c) {
                                        rVar.f17048f = qVar.f17041c;
                                        rVar.b(1);
                                    }
                                } else if (jNanoTime - rVar.f17045c > 500000) {
                                    rVar.b(3);
                                }
                            }
                            if (timestamp) {
                                if (qVar != null) {
                                    j5 = 5000000;
                                    j6 = ((AudioTimestamp) qVar.f17043e).nanoTime / 1000;
                                } else {
                                    j5 = 5000000;
                                    j6 = -9223372036854775807L;
                                }
                                if (qVar != null) {
                                    j7 = qVar.f17041c;
                                } else {
                                    j7 = -1;
                                }
                                if (Math.abs(j6 - jNanoTime) > j5) {
                                    long jI = d0Var2.i();
                                    long j11 = d0Var2.j();
                                    z = zJ;
                                    StringBuilder sb = new StringBuilder(180);
                                    sb.append("Spurious audio timestamp (system clock mismatch): ");
                                    sb.append(j7);
                                    sb.append(", ");
                                    sb.append(j6);
                                    androidx.camera.camera2.internal.l.C(jNanoTime, ", ", ", ", sb);
                                    sb.append(jA2);
                                    androidx.camera.camera2.internal.l.C(jI, ", ", ", ", sb);
                                    sb.append(j11);
                                    LogInstrumentation.w("DefaultAudioSink", sb.toString());
                                    rVar.b(4);
                                    d0Var = d0Var3;
                                    cVar = cVar3;
                                    j8 = jNanoTime;
                                } else {
                                    z = zJ;
                                    j8 = jNanoTime;
                                    j9 = j7;
                                    if (Math.abs(((j7 * Constants.Network.MAX_PAYLOAD_SIZE) / ((long) sVar.f17054g)) - jA2) > j5) {
                                        long jI2 = d0Var2.i();
                                        long j12 = d0Var2.j();
                                        cVar = cVar3;
                                        d0Var = d0Var3;
                                        StringBuilder sb2 = new StringBuilder(182);
                                        sb2.append("Spurious audio timestamp (frame position mismatch): ");
                                        sb2.append(j9);
                                        sb2.append(", ");
                                        sb2.append(j6);
                                        androidx.camera.camera2.internal.l.C(j8, ", ", ", ", sb2);
                                        sb2.append(jA2);
                                        androidx.camera.camera2.internal.l.C(jI2, ", ", ", ", sb2);
                                        sb2.append(j12);
                                        LogInstrumentation.w("DefaultAudioSink", sb2.toString());
                                        rVar.b(4);
                                    } else {
                                        d0Var = d0Var3;
                                        cVar = cVar3;
                                        if (rVar.b == 4) {
                                            rVar.a();
                                        }
                                    }
                                }
                            } else {
                                z = zJ;
                                d0Var = d0Var3;
                                cVar = cVar3;
                                j8 = jNanoTime;
                                j5 = 5000000;
                            }
                            if (sVar.q && (method = sVar.n) != null && j8 - sVar.r >= j4) {
                                try {
                                    AudioTrack audioTrack2 = sVar.f17050c;
                                    audioTrack2.getClass();
                                    Integer num = (Integer) method.invoke(audioTrack2, null);
                                    int i7 = com.google.android.exoplayer2.util.x.f19759a;
                                    long jIntValue = (((long) num.intValue()) * 1000) - sVar.f17056i;
                                    sVar.o = jIntValue;
                                    jMax2 = Math.max(jIntValue, 0L);
                                    sVar.o = jMax2;
                                    if (jMax2 > j5) {
                                        StringBuilder sb3 = new StringBuilder(61);
                                        sb3.append("Ignoring impossibly large audio latency: ");
                                        sb3.append(jMax2);
                                        LogInstrumentation.w("DefaultAudioSink", sb3.toString());
                                        sVar.o = 0L;
                                    }
                                } catch (Exception unused) {
                                    sVar.n = null;
                                }
                                sVar.r = j8;
                            }
                        } else {
                            j4 = 500000;
                        }
                        timestamp = false;
                        if (timestamp) {
                            z = zJ;
                            d0Var = d0Var3;
                            cVar = cVar3;
                            j8 = jNanoTime;
                            j5 = 5000000;
                        } else {
                            if (qVar != null) {
                                j5 = 5000000;
                                j6 = ((AudioTimestamp) qVar.f17043e).nanoTime / 1000;
                            } else {
                                j5 = 5000000;
                                j6 = -9223372036854775807L;
                            }
                            if (qVar != null) {
                                j7 = qVar.f17041c;
                            } else {
                                j7 = -1;
                            }
                            if (Math.abs(j6 - jNanoTime) > j5) {
                                long jI3 = d0Var2.i();
                                long j13 = d0Var2.j();
                                z = zJ;
                                StringBuilder sb4 = new StringBuilder(180);
                                sb4.append("Spurious audio timestamp (system clock mismatch): ");
                                sb4.append(j7);
                                sb4.append(", ");
                                sb4.append(j6);
                                androidx.camera.camera2.internal.l.C(jNanoTime, ", ", ", ", sb4);
                                sb4.append(jA2);
                                androidx.camera.camera2.internal.l.C(jI3, ", ", ", ", sb4);
                                sb4.append(j13);
                                LogInstrumentation.w("DefaultAudioSink", sb4.toString());
                                rVar.b(4);
                                d0Var = d0Var3;
                                cVar = cVar3;
                                j8 = jNanoTime;
                            } else {
                                z = zJ;
                                j8 = jNanoTime;
                                j9 = j7;
                                if (Math.abs(((j7 * Constants.Network.MAX_PAYLOAD_SIZE) / ((long) sVar.f17054g)) - jA2) > j5) {
                                    long jI4 = d0Var2.i();
                                    long j14 = d0Var2.j();
                                    cVar = cVar3;
                                    d0Var = d0Var3;
                                    StringBuilder sb5 = new StringBuilder(182);
                                    sb5.append("Spurious audio timestamp (frame position mismatch): ");
                                    sb5.append(j9);
                                    sb5.append(", ");
                                    sb5.append(j6);
                                    androidx.camera.camera2.internal.l.C(j8, ", ", ", ", sb5);
                                    sb5.append(jA2);
                                    androidx.camera.camera2.internal.l.C(jI4, ", ", ", ", sb5);
                                    sb5.append(j14);
                                    LogInstrumentation.w("DefaultAudioSink", sb5.toString());
                                    rVar.b(4);
                                } else {
                                    d0Var = d0Var3;
                                    cVar = cVar3;
                                    if (rVar.b == 4) {
                                        rVar.a();
                                    }
                                }
                            }
                        }
                        if (sVar.q) {
                            AudioTrack audioTrack3 = sVar.f17050c;
                            audioTrack3.getClass();
                            Integer num2 = (Integer) method.invoke(audioTrack3, null);
                            int i8 = com.google.android.exoplayer2.util.x.f19759a;
                            long jIntValue2 = (((long) num2.intValue()) * 1000) - sVar.f17056i;
                            sVar.o = jIntValue2;
                            jMax2 = Math.max(jIntValue2, 0L);
                            sVar.o = jMax2;
                            if (jMax2 > j5) {
                                StringBuilder sb6 = new StringBuilder(61);
                                sb6.append("Ignoring impossibly large audio latency: ");
                                sb6.append(jMax2);
                                LogInstrumentation.w("DefaultAudioSink", sb6.toString());
                                sVar.o = 0L;
                            }
                            sVar.r = j8;
                        }
                    }
                }
            } else {
                z = zJ;
                d0Var = d0Var3;
                cVar = cVar3;
                d0Var2 = d0Var4;
                j3 = 1000;
            }
            long jNanoTime2 = System.nanoTime() / j3;
            r rVar2 = sVar.f17053f;
            rVar2.getClass();
            boolean z2 = rVar2.b == 2;
            if (z2) {
                q qVar2 = rVar2.f17044a;
                jA = com.google.android.exoplayer2.util.x.r(jNanoTime2 - (qVar2 != null ? ((AudioTimestamp) qVar2.f17043e).nanoTime / j3 : -9223372036854775807L), sVar.f17057j) + (((qVar2 != null ? qVar2.f17041c : -1L) * Constants.Network.MAX_PAYLOAD_SIZE) / ((long) sVar.f17054g));
            } else {
                jA = sVar.w == 0 ? (sVar.a() * Constants.Network.MAX_PAYLOAD_SIZE) / ((long) sVar.f17054g) : sVar.f17059l + jNanoTime2;
                if (!z) {
                    jA = Math.max(0L, jA - sVar.o);
                }
            }
            if (sVar.D != z2) {
                sVar.F = sVar.C;
                sVar.E = sVar.B;
            }
            long j15 = jNanoTime2 - sVar.F;
            if (j15 < Constants.Network.MAX_PAYLOAD_SIZE) {
                long jR2 = com.google.android.exoplayer2.util.x.r(j15, sVar.f17057j) + sVar.E;
                long j16 = (j15 * j3) / Constants.Network.MAX_PAYLOAD_SIZE;
                jA = (((j3 - j16) * jR2) + (jA * j16)) / j3;
            }
            if (!sVar.f17058k) {
                long j17 = sVar.B;
                if (jA > j17) {
                    sVar.f17058k = true;
                    long jCurrentTimeMillis = System.currentTimeMillis() - com.google.android.exoplayer2.util.x.O(com.google.android.exoplayer2.util.x.v(com.google.android.exoplayer2.util.x.O(jA - j17), sVar.f17057j));
                    com.google.android.gms.auth.api.signin.internal.h hVar = d0Var2.r;
                    if (hVar != null) {
                        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = ((g0) hVar.b).n2;
                        Handler handler = (Handler) jVar.b;
                        if (handler != null) {
                            handler.post(new o(jVar, jCurrentTimeMillis, 0));
                        }
                    }
                }
            }
            sVar.C = jNanoTime2;
            sVar.B = jA;
            sVar.D = z2;
            d0 d0Var5 = d0Var;
            long jMin = Math.min(jA, (d0Var5.j() * Constants.Network.MAX_PAYLOAD_SIZE) / ((long) d0Var5.t.f17074e));
            ArrayDeque arrayDeque = d0Var5.f16966j;
            while (!arrayDeque.isEmpty() && jMin >= ((z) arrayDeque.getFirst()).f17081d) {
                d0Var5.x = (z) arrayDeque.remove();
            }
            z zVar = d0Var5.x;
            long j18 = jMin - zVar.f17081d;
            if (zVar.f17079a.equals(j1.f17873d)) {
                jR = d0Var5.x.f17080c + j18;
                cVar2 = cVar;
            } else if (arrayDeque.isEmpty()) {
                cVar2 = cVar;
                l0 l0Var = (l0) cVar2.f85984d;
                if (l0Var.o >= FileUtils.ONE_KB) {
                    long j19 = l0Var.n;
                    k0 k0Var = l0Var.f17021j;
                    k0Var.getClass();
                    long j20 = j19 - ((long) ((k0Var.f17007k * k0Var.b) * 2));
                    int i9 = l0Var.f17019h.f16989a;
                    int i10 = l0Var.f17018g.f16989a;
                    long j21 = l0Var.o;
                    J = i9 == i10 ? com.google.android.exoplayer2.util.x.J(j18, j20, j21) : com.google.android.exoplayer2.util.x.J(j18, j20 * ((long) i9), j21 * ((long) i10));
                } else {
                    J = (long) (((double) l0Var.f17014c) * j18);
                }
                jR = J + d0Var5.x.f17080c;
            } else {
                cVar2 = cVar;
                z zVar2 = (z) arrayDeque.getFirst();
                jR = zVar2.f17080c - com.google.android.exoplayer2.util.x.r(zVar2.f17081d - jMin, d0Var5.x.f17079a.f17874a);
            }
            jMax = ((((j0) cVar2.f85983c).t * Constants.Network.MAX_PAYLOAD_SIZE) / ((long) d0Var5.t.f17074e)) + jR;
        }
        if (jMax != j2) {
            if (!this.u2) {
                jMax = Math.max(this.s2, jMax);
            }
            this.s2 = jMax;
            this.u2 = false;
        }
    }

    @Override // com.google.android.exoplayer2.e
    public final void q() {
        p0();
        d0 d0Var = this.o2;
        d0Var.U = false;
        if (d0Var.n()) {
            s sVar = d0Var.f16965i;
            sVar.f17059l = 0L;
            sVar.w = 0;
            sVar.v = 0;
            sVar.f17060m = 0L;
            sVar.C = 0L;
            sVar.F = 0L;
            sVar.f17058k = false;
            if (sVar.x == -9223372036854775807L) {
                r rVar = sVar.f17053f;
                rVar.getClass();
                rVar.a();
                d0Var.u.pause();
            }
        }
    }
}
