package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer$InsufficientCapacityException;
import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.e1;
import com.google.android.exoplayer2.util.x;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n extends com.google.android.exoplayer2.e {
    public static final byte[] l2 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    public o0 A;
    public h A0;
    public boolean A1;
    public o0 B;
    public i.c C;
    public long C0;
    public boolean C1;
    public i.c D;
    public MediaCrypto E;
    public boolean F;
    public final long G;
    public float H;
    public float I;
    public k J;
    public o0 K;
    public MediaFormat L;
    public boolean M;
    public float N;
    public ArrayDeque O;
    public MediaCodecRenderer$DecoderInitializationException P;
    public l Q;
    public int R;
    public boolean S;
    public boolean T;
    public boolean T1;
    public boolean U;
    public int U1;
    public boolean V;
    public int V1;
    public boolean W;
    public int W1;
    public boolean X;
    public boolean X1;
    public boolean Y;
    public boolean Y1;
    public boolean Z;
    public boolean Z1;
    public long a2;
    public long b2;
    public boolean c0;
    public int c1;
    public boolean c2;
    public boolean d2;
    public int e1;
    public boolean e2;
    public boolean f2;
    public ByteBuffer g1;
    public ExoPlaybackException g2;
    public com.google.android.exoplayer2.decoder.d h2;
    public long i2;
    public long j2;
    public int k2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final j f17947m;
    public final o n;
    public final boolean o;
    public final float p;
    public boolean p0;
    public boolean p1;
    public final com.google.android.exoplayer2.decoder.e q;
    public final com.google.android.exoplayer2.decoder.e r;
    public final com.google.android.exoplayer2.decoder.e s;
    public final g t;
    public final androidx.activity.result.i u;
    public final ArrayList v;
    public final MediaCodec.BufferInfo w;
    public final long[] x;
    public boolean x1;
    public final long[] y;
    public boolean y1;
    public final long[] z;

    public n(int i2, j jVar, boolean z, float f2) {
        super(i2);
        this.f17947m = jVar;
        this.n = o.b;
        this.o = z;
        this.p = f2;
        this.q = new com.google.android.exoplayer2.decoder.e(0);
        this.r = new com.google.android.exoplayer2.decoder.e(0);
        this.s = new com.google.android.exoplayer2.decoder.e(2);
        g gVar = new g(2);
        gVar.f17933k = 32;
        this.t = gVar;
        this.u = new androidx.activity.result.i();
        this.v = new ArrayList();
        this.w = new MediaCodec.BufferInfo();
        this.H = 1.0f;
        this.I = 1.0f;
        this.G = -9223372036854775807L;
        this.x = new long[10];
        this.y = new long[10];
        this.z = new long[10];
        this.i2 = -9223372036854775807L;
        this.j2 = -9223372036854775807L;
        gVar.h(0);
        gVar.f17156d.order(ByteOrder.nativeOrder());
        this.N = -1.0f;
        this.R = 0;
        this.U1 = 0;
        this.c1 = -1;
        this.e1 = -1;
        this.C0 = -9223372036854775807L;
        this.a2 = -9223372036854775807L;
        this.b2 = -9223372036854775807L;
        this.V1 = 0;
        this.W1 = 0;
    }

    public abstract com.google.android.exoplayer2.decoder.g A(l lVar, o0 o0Var, o0 o0Var2);

    public MediaCodecDecoderException B(IllegalStateException illegalStateException, l lVar) {
        return new MediaCodecDecoderException(illegalStateException, lVar);
    }

    public final void C() {
        this.C1 = false;
        this.t.e();
        this.s.e();
        this.A1 = false;
        this.y1 = false;
    }

    public final boolean D() throws ExoPlaybackException {
        if (!this.X1) {
            l0();
            return true;
        }
        this.V1 = 1;
        if (this.T || this.V) {
            this.W1 = 3;
            return false;
        }
        this.W1 = 2;
        return true;
    }

    public final boolean E(long j2, long j3) throws ExoPlaybackException {
        boolean z;
        MediaCodec.BufferInfo bufferInfo;
        boolean zA0;
        int iT;
        boolean z2;
        int i2 = this.e1;
        MediaCodec.BufferInfo bufferInfo2 = this.w;
        if (i2 < 0) {
            if (this.W && this.Y1) {
                try {
                    iT = this.J.t(bufferInfo2);
                } catch (IllegalStateException unused) {
                    Z();
                    if (this.d2) {
                        c0();
                    }
                }
            } else {
                iT = this.J.t(bufferInfo2);
            }
            if (iT < 0) {
                if (iT != -2) {
                    if (this.p0 && (this.c2 || this.V1 == 2)) {
                        Z();
                        return false;
                    }
                    return false;
                }
                this.Z1 = true;
                MediaFormat mediaFormatA = this.J.a();
                if (this.R != 0 && mediaFormatA.getInteger(ComposeSessionReplayConstants.CSS.WIDTH) == 32 && mediaFormatA.getInteger(ComposeSessionReplayConstants.CSS.HEIGHT) == 32) {
                    this.c0 = true;
                    return true;
                }
                if (this.Y) {
                    mediaFormatA.setInteger("channel-count", 1);
                }
                this.L = mediaFormatA;
                this.M = true;
                return true;
            }
            if (this.c0) {
                this.c0 = false;
                this.J.x(iT, false);
                return true;
            }
            if (bufferInfo2.size == 0 && (bufferInfo2.flags & 4) != 0) {
                Z();
                return false;
            }
            this.e1 = iT;
            ByteBuffer byteBufferC = this.J.C(iT);
            this.g1 = byteBufferC;
            if (byteBufferC != null) {
                byteBufferC.position(bufferInfo2.offset);
                this.g1.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            if (this.X && bufferInfo2.presentationTimeUs == 0 && (bufferInfo2.flags & 4) != 0) {
                long j4 = this.a2;
                if (j4 != -9223372036854775807L) {
                    bufferInfo2.presentationTimeUs = j4;
                }
            }
            long j5 = bufferInfo2.presentationTimeUs;
            ArrayList arrayList = this.v;
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    z2 = false;
                    break;
                }
                if (((Long) arrayList.get(i3)).longValue() == j5) {
                    arrayList.remove(i3);
                    z2 = true;
                    break;
                }
                i3++;
            }
            this.p1 = z2;
            long j6 = this.b2;
            long j7 = bufferInfo2.presentationTimeUs;
            this.x1 = j6 == j7;
            m0(j7);
        }
        if (this.W && this.Y1) {
            try {
                z = false;
                bufferInfo = bufferInfo2;
                try {
                    zA0 = a0(j2, j3, this.J, this.g1, this.e1, bufferInfo2.flags, 1, bufferInfo2.presentationTimeUs, this.p1, this.x1, this.B);
                } catch (IllegalStateException unused2) {
                    Z();
                    if (!this.d2) {
                        return z;
                    }
                    c0();
                    return z;
                }
            } catch (IllegalStateException unused3) {
                z = false;
            }
        } else {
            z = false;
            bufferInfo = bufferInfo2;
            zA0 = a0(j2, j3, this.J, this.g1, this.e1, bufferInfo.flags, 1, bufferInfo.presentationTimeUs, this.p1, this.x1, this.B);
        }
        if (!zA0) {
            return z;
        }
        W(bufferInfo.presentationTimeUs);
        boolean z3 = (bufferInfo.flags & 4) != 0 ? true : z;
        this.e1 = -1;
        this.g1 = null;
        if (!z3) {
            return r15;
        }
        Z();
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0188  */
    /* JADX WARN: Code duplicated, block: B:106:0x0190  */
    /* JADX WARN: Code duplicated, block: B:108:0x019a  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:114:0x01af A[LOOP:2: B:113:0x01ad->B:114:0x01af, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:117:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:118:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:120:0x0210  */
    /* JADX WARN: Code duplicated, block: B:123:0x0219  */
    /* JADX WARN: Code duplicated, block: B:126:0x0226  */
    /* JADX WARN: Code duplicated, block: B:129:0x0243  */
    /* JADX WARN: Code duplicated, block: B:132:0x024f A[Catch: CryptoException -> 0x0254, TRY_ENTER, TryCatch #2 {CryptoException -> 0x0254, blocks: (B:132:0x024f, B:136:0x0256), top: B:150:0x024d }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0256 A[Catch: CryptoException -> 0x0254, TRY_LEAVE, TryCatch #2 {CryptoException -> 0x0254, blocks: (B:132:0x024f, B:136:0x0256), top: B:150:0x024d }] */
    /* JADX WARN: Code duplicated, block: B:146:0x00da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x017c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x0179 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0051  */
    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0071  */
    /* JADX WARN: Code duplicated, block: B:32:0x007c A[LOOP:0: B:30:0x0072->B:32:0x007c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00de  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e0 A[Catch: CryptoException -> 0x00f2, TRY_LEAVE, TryCatch #0 {CryptoException -> 0x00f2, blocks: (B:58:0x00da, B:61:0x00e0), top: B:146:0x00da }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0102  */
    /* JADX WARN: Code duplicated, block: B:74:0x0116  */
    /* JADX WARN: Code duplicated, block: B:76:0x011e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0120  */
    /* JADX WARN: Code duplicated, block: B:78:0x0124  */
    /* JADX WARN: Code duplicated, block: B:80:0x0128  */
    /* JADX WARN: Code duplicated, block: B:84:0x013b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x0149  */
    /* JADX WARN: Code duplicated, block: B:90:0x0152  */
    /* JADX WARN: Code duplicated, block: B:91:0x0154  */
    /* JADX WARN: Code duplicated, block: B:94:0x0172 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0174  */
    /* JADX WARN: Code duplicated, block: B:97:0x0178  */
    public final boolean F() throws ExoPlaybackException {
        com.google.android.exoplayer2.decoder.b bVar;
        int iPosition;
        in.swiggy.android.widget.compact.item.compose.factory.j jVar;
        int iS;
        boolean zC;
        long jMax;
        h hVar;
        k kVar;
        int i2;
        o0 o0Var;
        ByteBuffer byteBuffer;
        int i3;
        int i4;
        int iD;
        ByteBuffer byteBuffer2;
        int iPosition2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        k kVar2 = this.J;
        if (kVar2 != null && this.V1 != 2 && !this.c2) {
            int i10 = this.c1;
            com.google.android.exoplayer2.decoder.e eVar = this.r;
            if (i10 < 0) {
                int iS2 = kVar2.s();
                this.c1 = iS2;
                if (iS2 >= 0) {
                    eVar.f17156d = this.J.f(iS2);
                    eVar.e();
                    if (this.V1 == 1) {
                        if (!this.p0) {
                            this.Y1 = true;
                            this.J.u(this.c1, 0, 4, 0L);
                            this.c1 = -1;
                            eVar.f17156d = null;
                        }
                        this.V1 = 2;
                        return false;
                    }
                    if (this.Z) {
                        this.Z = false;
                        eVar.f17156d.put(l2);
                        this.J.u(this.c1, 38, 0, 0L);
                        this.c1 = -1;
                        eVar.f17156d = null;
                        this.X1 = true;
                        return true;
                    }
                    if (this.U1 == 1) {
                        for (i9 = 0; i9 < this.K.n.size(); i9++) {
                            eVar.f17156d.put((byte[]) this.K.n.get(i9));
                        }
                        this.U1 = 2;
                    }
                    ByteBuffer byteBuffer3 = eVar.f17156d;
                    bVar = eVar.f17155c;
                    iPosition = byteBuffer3.position();
                    jVar = this.b;
                    jVar.i();
                    try {
                        iS = s(jVar, eVar, 0);
                        if (i()) {
                            this.b2 = this.a2;
                        }
                        if (iS != -3) {
                            if (iS == -5) {
                                if (this.U1 == 2) {
                                    eVar.e();
                                    this.U1 = 1;
                                }
                                U(jVar);
                                return true;
                            }
                            if (eVar.c(4)) {
                                if (!this.X1 || eVar.c(1)) {
                                    zC = eVar.c(1073741824);
                                    if (zC) {
                                        if (iPosition == 0) {
                                            bVar.getClass();
                                        } else {
                                            if (bVar.f17137d == null) {
                                                int[] iArr = new int[1];
                                                bVar.f17137d = iArr;
                                                bVar.f17142i.numBytesOfClearData = iArr;
                                            }
                                            int[] iArr2 = bVar.f17137d;
                                            iArr2[0] = iArr2[0] + iPosition;
                                        }
                                    }
                                    if (this.S && !zC) {
                                        byteBuffer2 = eVar.f17156d;
                                        iPosition2 = byteBuffer2.position();
                                        i5 = 0;
                                        i6 = 0;
                                        while (true) {
                                            i7 = i5 + 1;
                                            if (i7 >= iPosition2) {
                                                byteBuffer2.clear();
                                                break;
                                            }
                                            i8 = byteBuffer2.get(i5) & 255;
                                            if (i6 == 3) {
                                                if (i8 == 1 && (byteBuffer2.get(i7) & 31) == 7) {
                                                    ByteBuffer byteBufferDuplicate = byteBuffer2.duplicate();
                                                    byteBufferDuplicate.position(i5 - 3);
                                                    byteBufferDuplicate.limit(iPosition2);
                                                    byteBuffer2.position(0);
                                                    byteBuffer2.put(byteBufferDuplicate);
                                                    break;
                                                }
                                            } else if (i8 == 0) {
                                                i6++;
                                            }
                                            if (i8 != 0) {
                                                i6 = 0;
                                            }
                                            i5 = i7;
                                        }
                                        if (eVar.f17156d.position() != 0) {
                                            this.S = false;
                                        }
                                    }
                                    jMax = eVar.f17158f;
                                    hVar = this.A0;
                                    if (hVar != null) {
                                        o0Var = this.A;
                                        if (hVar.b == 0) {
                                            hVar.f17934a = jMax;
                                        }
                                        if (!hVar.f17935c) {
                                            byteBuffer = eVar.f17156d;
                                            byteBuffer.getClass();
                                            i4 = 0;
                                            for (i3 = 0; i3 < 4; i3++) {
                                                i4 = (i4 << 8) | (byteBuffer.get(i3) & 255);
                                            }
                                            iD = com.google.android.exoplayer2.audio.c.d(i4);
                                            if (iD == -1) {
                                                hVar.f17935c = true;
                                                hVar.b = 0L;
                                                hVar.f17934a = eVar.f17158f;
                                                LogInstrumentation.w("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
                                                jMax = eVar.f17158f;
                                            } else {
                                                jMax = Math.max(0L, ((hVar.b - 529) * Constants.Network.MAX_PAYLOAD_SIZE) / o0Var.z) + hVar.f17934a;
                                                hVar.b += (long) iD;
                                            }
                                        }
                                        long j2 = this.a2;
                                        h hVar2 = this.A0;
                                        o0 o0Var2 = this.A;
                                        hVar2.getClass();
                                        this.a2 = Math.max(j2, Math.max(0L, ((hVar2.b - 529) * Constants.Network.MAX_PAYLOAD_SIZE) / o0Var2.z) + hVar2.f17934a);
                                    }
                                    if (eVar.c(Integer.MIN_VALUE)) {
                                        this.v.add(Long.valueOf(jMax));
                                    }
                                    if (this.e2) {
                                        this.u.a(jMax, this.A);
                                        this.e2 = false;
                                    }
                                    this.a2 = Math.max(this.a2, jMax);
                                    eVar.i();
                                    if (eVar.c(268435456)) {
                                        N(eVar);
                                    }
                                    Y(eVar);
                                    kVar = this.J;
                                    i2 = this.c1;
                                    try {
                                        if (zC) {
                                            kVar.z(i2, bVar, jMax);
                                        } else {
                                            kVar.u(i2, eVar.f17156d.limit(), 0, jMax);
                                        }
                                        this.c1 = -1;
                                        eVar.f17156d = null;
                                        this.X1 = true;
                                        this.U1 = 0;
                                        this.h2.f17145c++;
                                        return true;
                                    } catch (MediaCodec.CryptoException e2) {
                                        throw f(e2, this.A, false, x.q(e2.getErrorCode()));
                                    }
                                }
                                eVar.e();
                                if (this.U1 == 2) {
                                    this.U1 = 1;
                                    return true;
                                }
                                return true;
                            }
                            if (this.U1 == 2) {
                                eVar.e();
                                this.U1 = 1;
                            }
                            this.c2 = true;
                            if (!this.X1) {
                                Z();
                                return false;
                            }
                            try {
                                if (this.p0) {
                                    this.Y1 = true;
                                    this.J.u(this.c1, 0, 4, 0L);
                                    this.c1 = -1;
                                    eVar.f17156d = null;
                                    return false;
                                }
                            } catch (MediaCodec.CryptoException e3) {
                                throw f(e3, this.A, false, x.q(e3.getErrorCode()));
                            }
                        }
                    } catch (DecoderInputBuffer$InsufficientCapacityException e4) {
                        R(e4);
                        b0(0);
                        G();
                        return true;
                    }
                }
            } else {
                if (this.V1 == 1) {
                    if (!this.p0) {
                        this.Y1 = true;
                        this.J.u(this.c1, 0, 4, 0L);
                        this.c1 = -1;
                        eVar.f17156d = null;
                    }
                    this.V1 = 2;
                    return false;
                }
                if (this.Z) {
                    this.Z = false;
                    eVar.f17156d.put(l2);
                    this.J.u(this.c1, 38, 0, 0L);
                    this.c1 = -1;
                    eVar.f17156d = null;
                    this.X1 = true;
                    return true;
                }
                if (this.U1 == 1) {
                    while (i9 < this.K.n.size()) {
                        eVar.f17156d.put((byte[]) this.K.n.get(i9));
                    }
                    this.U1 = 2;
                }
                ByteBuffer byteBuffer4 = eVar.f17156d;
                bVar = eVar.f17155c;
                iPosition = byteBuffer4.position();
                jVar = this.b;
                jVar.i();
                iS = s(jVar, eVar, 0);
                if (i()) {
                    this.b2 = this.a2;
                }
                if (iS != -3) {
                    if (iS == -5) {
                        if (this.U1 == 2) {
                            eVar.e();
                            this.U1 = 1;
                        }
                        U(jVar);
                        return true;
                    }
                    if (eVar.c(4)) {
                        if (this.X1) {
                            zC = eVar.c(1073741824);
                            if (zC) {
                                if (iPosition == 0) {
                                    bVar.getClass();
                                } else {
                                    if (bVar.f17137d == null) {
                                        int[] iArr3 = new int[1];
                                        bVar.f17137d = iArr3;
                                        bVar.f17142i.numBytesOfClearData = iArr3;
                                    }
                                    int[] iArr4 = bVar.f17137d;
                                    iArr4[0] = iArr4[0] + iPosition;
                                }
                            }
                            if (this.S) {
                                byteBuffer2 = eVar.f17156d;
                                iPosition2 = byteBuffer2.position();
                                i5 = 0;
                                i6 = 0;
                                while (true) {
                                    i7 = i5 + 1;
                                    if (i7 >= iPosition2) {
                                        byteBuffer2.clear();
                                        break;
                                    }
                                    i8 = byteBuffer2.get(i5) & 255;
                                    if (i6 == 3) {
                                        if (i8 == 1) {
                                            ByteBuffer byteBufferDuplicate2 = byteBuffer2.duplicate();
                                            byteBufferDuplicate2.position(i5 - 3);
                                            byteBufferDuplicate2.limit(iPosition2);
                                            byteBuffer2.position(0);
                                            byteBuffer2.put(byteBufferDuplicate2);
                                            break;
                                        }
                                    } else if (i8 == 0) {
                                        i6++;
                                    }
                                    if (i8 != 0) {
                                        i6 = 0;
                                    }
                                    i5 = i7;
                                }
                                if (eVar.f17156d.position() != 0) {
                                    this.S = false;
                                }
                            }
                            jMax = eVar.f17158f;
                            hVar = this.A0;
                            if (hVar != null) {
                                o0Var = this.A;
                                if (hVar.b == 0) {
                                    hVar.f17934a = jMax;
                                }
                                if (!hVar.f17935c) {
                                    byteBuffer = eVar.f17156d;
                                    byteBuffer.getClass();
                                    i4 = 0;
                                    while (i3 < 4) {
                                        i4 = (i4 << 8) | (byteBuffer.get(i3) & 255);
                                    }
                                    iD = com.google.android.exoplayer2.audio.c.d(i4);
                                    if (iD == -1) {
                                        hVar.f17935c = true;
                                        hVar.b = 0L;
                                        hVar.f17934a = eVar.f17158f;
                                        LogInstrumentation.w("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
                                        jMax = eVar.f17158f;
                                    } else {
                                        jMax = Math.max(0L, ((hVar.b - 529) * Constants.Network.MAX_PAYLOAD_SIZE) / o0Var.z) + hVar.f17934a;
                                        hVar.b += (long) iD;
                                    }
                                }
                                long j3 = this.a2;
                                h hVar3 = this.A0;
                                o0 o0Var3 = this.A;
                                hVar3.getClass();
                                this.a2 = Math.max(j3, Math.max(0L, ((hVar3.b - 529) * Constants.Network.MAX_PAYLOAD_SIZE) / o0Var3.z) + hVar3.f17934a);
                            }
                            if (eVar.c(Integer.MIN_VALUE)) {
                                this.v.add(Long.valueOf(jMax));
                            }
                            if (this.e2) {
                                this.u.a(jMax, this.A);
                                this.e2 = false;
                            }
                            this.a2 = Math.max(this.a2, jMax);
                            eVar.i();
                            if (eVar.c(268435456)) {
                                N(eVar);
                            }
                            Y(eVar);
                            kVar = this.J;
                            i2 = this.c1;
                            if (zC) {
                                kVar.z(i2, bVar, jMax);
                            } else {
                                kVar.u(i2, eVar.f17156d.limit(), 0, jMax);
                            }
                            this.c1 = -1;
                            eVar.f17156d = null;
                            this.X1 = true;
                            this.U1 = 0;
                            this.h2.f17145c++;
                            return true;
                        }
                        zC = eVar.c(1073741824);
                        if (zC) {
                            if (iPosition == 0) {
                                bVar.getClass();
                            } else {
                                if (bVar.f17137d == null) {
                                    int[] iArr5 = new int[1];
                                    bVar.f17137d = iArr5;
                                    bVar.f17142i.numBytesOfClearData = iArr5;
                                }
                                int[] iArr6 = bVar.f17137d;
                                iArr6[0] = iArr6[0] + iPosition;
                            }
                        }
                        if (this.S) {
                            byteBuffer2 = eVar.f17156d;
                            iPosition2 = byteBuffer2.position();
                            i5 = 0;
                            i6 = 0;
                            while (true) {
                                i7 = i5 + 1;
                                if (i7 >= iPosition2) {
                                    byteBuffer2.clear();
                                    break;
                                }
                                i8 = byteBuffer2.get(i5) & 255;
                                if (i6 == 3) {
                                    if (i8 == 1) {
                                        ByteBuffer byteBufferDuplicate3 = byteBuffer2.duplicate();
                                        byteBufferDuplicate3.position(i5 - 3);
                                        byteBufferDuplicate3.limit(iPosition2);
                                        byteBuffer2.position(0);
                                        byteBuffer2.put(byteBufferDuplicate3);
                                        break;
                                    }
                                } else if (i8 == 0) {
                                    i6++;
                                }
                                if (i8 != 0) {
                                    i6 = 0;
                                }
                                i5 = i7;
                            }
                            if (eVar.f17156d.position() != 0) {
                                this.S = false;
                            }
                        }
                        jMax = eVar.f17158f;
                        hVar = this.A0;
                        if (hVar != null) {
                            o0Var = this.A;
                            if (hVar.b == 0) {
                                hVar.f17934a = jMax;
                            }
                            if (!hVar.f17935c) {
                                byteBuffer = eVar.f17156d;
                                byteBuffer.getClass();
                                i4 = 0;
                                while (i3 < 4) {
                                    i4 = (i4 << 8) | (byteBuffer.get(i3) & 255);
                                }
                                iD = com.google.android.exoplayer2.audio.c.d(i4);
                                if (iD == -1) {
                                    hVar.f17935c = true;
                                    hVar.b = 0L;
                                    hVar.f17934a = eVar.f17158f;
                                    LogInstrumentation.w("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
                                    jMax = eVar.f17158f;
                                } else {
                                    jMax = Math.max(0L, ((hVar.b - 529) * Constants.Network.MAX_PAYLOAD_SIZE) / o0Var.z) + hVar.f17934a;
                                    hVar.b += (long) iD;
                                }
                            }
                            long j4 = this.a2;
                            h hVar4 = this.A0;
                            o0 o0Var4 = this.A;
                            hVar4.getClass();
                            this.a2 = Math.max(j4, Math.max(0L, ((hVar4.b - 529) * Constants.Network.MAX_PAYLOAD_SIZE) / o0Var4.z) + hVar4.f17934a);
                        }
                        if (eVar.c(Integer.MIN_VALUE)) {
                            this.v.add(Long.valueOf(jMax));
                        }
                        if (this.e2) {
                            this.u.a(jMax, this.A);
                            this.e2 = false;
                        }
                        this.a2 = Math.max(this.a2, jMax);
                        eVar.i();
                        if (eVar.c(268435456)) {
                            N(eVar);
                        }
                        Y(eVar);
                        kVar = this.J;
                        i2 = this.c1;
                        if (zC) {
                            kVar.z(i2, bVar, jMax);
                        } else {
                            kVar.u(i2, eVar.f17156d.limit(), 0, jMax);
                        }
                        this.c1 = -1;
                        eVar.f17156d = null;
                        this.X1 = true;
                        this.U1 = 0;
                        this.h2.f17145c++;
                        return true;
                        return true;
                    }
                    if (this.U1 == 2) {
                        eVar.e();
                        this.U1 = 1;
                    }
                    this.c2 = true;
                    if (!this.X1) {
                        Z();
                        return false;
                    }
                    if (this.p0) {
                        this.Y1 = true;
                        this.J.u(this.c1, 0, 4, 0L);
                        this.c1 = -1;
                        eVar.f17156d = null;
                        return false;
                    }
                }
            }
        }
        return false;
    }

    public final void G() {
        try {
            this.J.flush();
        } finally {
            e0();
        }
    }

    public final boolean H() {
        if (this.J == null) {
            return false;
        }
        if (this.W1 == 3 || this.T || ((this.U && !this.Z1) || (this.V && this.Y1))) {
            c0();
            return true;
        }
        G();
        return false;
    }

    public final List I(boolean z) {
        o0 o0Var = this.A;
        o oVar = this.n;
        ArrayList arrayListL = L(oVar, o0Var, z);
        if (!arrayListL.isEmpty() || !z) {
            return arrayListL;
        }
        ArrayList arrayListL2 = L(oVar, this.A, false);
        if (!arrayListL2.isEmpty()) {
            String str = this.A.f18089l;
            String strValueOf = String.valueOf(arrayListL2);
            StringBuilder sb = new StringBuilder(strValueOf.length() + com.appsflyer.internal.k.b(99, str));
            sb.append("Drm session requires secure decoder for ");
            sb.append(str);
            sb.append(", but no secure decoder available. Trying to proceed with ");
            sb.append(strValueOf);
            sb.append(CLConstants.DOT_SALT_DELIMETER);
            LogInstrumentation.w("MediaCodecRenderer", sb.toString());
        }
        return arrayListL2;
    }

    public boolean J() {
        return false;
    }

    public abstract float K(float f2, o0[] o0VarArr);

    public abstract ArrayList L(o oVar, o0 o0Var, boolean z);

    public abstract i M(l lVar, o0 o0Var, MediaCrypto mediaCrypto, float f2);

    public void N(com.google.android.exoplayer2.decoder.e eVar) {
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:31:0x009d  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:91:0x016a  */
    public final void O(l lVar, MediaCrypto mediaCrypto) {
        float fK;
        int i2;
        boolean z;
        boolean z2;
        String str = lVar.f17940a;
        int i3 = x.f19759a;
        if (i3 < 23) {
            fK = -1.0f;
        } else {
            float f2 = this.I;
            o0[] o0VarArr = this.f17184h;
            o0VarArr.getClass();
            fK = K(f2, o0VarArr);
        }
        float f3 = fK > this.p ? fK : -1.0f;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        i iVarM = M(lVar, this.A, mediaCrypto, f3);
        if (i3 >= 31) {
            com.google.android.exoplayer2.analytics.x xVar = this.f17181e;
            xVar.getClass();
            m.a(iVarM, xVar);
        }
        try {
            String strValueOf = String.valueOf(str);
            com.google.android.exoplayer2.util.c.b(strValueOf.length() != 0 ? "createCodec:".concat(strValueOf) : new String("createCodec:"));
            this.J = this.f17947m.A(iVarM);
            com.google.android.exoplayer2.util.c.m();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.Q = lVar;
            this.N = f3;
            this.K = this.A;
            if (i3 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
                String str2 = x.f19761d;
                if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                    i2 = 2;
                } else if (i3 < 24) {
                    i2 = 0;
                } else {
                    i2 = 0;
                }
            } else if (i3 < 24 || !("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str))) {
                i2 = 0;
            } else {
                String str3 = x.b;
                if ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
            }
            this.R = i2;
            this.S = i3 < 21 && this.K.n.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
            this.T = i3 < 18 || (i3 == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (i3 == 19 && x.f19761d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
            this.U = i3 == 29 && "c2.android.aac.decoder".equals(str);
            if (i3 > 23 || !"OMX.google.vorbis.decoder".equals(str)) {
                if (i3 <= 19) {
                    String str4 = x.b;
                    z = ("hb2000".equals(str4) || "stvm8".equals(str4)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str));
                }
            }
            this.V = z;
            this.W = i3 == 21 && "OMX.google.aac.decoder".equals(str);
            if (i3 < 21 && "OMX.SEC.mp3.dec".equals(str) && "samsung".equals(x.f19760c)) {
                String str5 = x.b;
                if (str5.startsWith("baffin") || str5.startsWith("grand") || str5.startsWith("fortuna") || str5.startsWith("gprimelte") || str5.startsWith("j2y18lte") || str5.startsWith("ms01")) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            this.X = z2;
            this.Y = i3 <= 18 && this.K.y == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
            this.p0 = (i3 <= 25 && "OMX.rk.video_decoder.avc".equals(str)) || (i3 <= 17 && "OMX.allwinner.video.decoder.avc".equals(str)) || ((i3 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str))) || (("Amazon".equals(x.f19760c) && "AFTS".equals(x.f19761d) && lVar.f17944f) || J()));
            this.J.getClass();
            if ("c2.android.mp3.decoder".equals(str)) {
                this.A0 = new h();
            }
            if (this.f17182f == 2) {
                this.C0 = SystemClock.elapsedRealtime() + 1000;
            }
            this.h2.f17144a++;
            S(jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime, str);
        } catch (Throwable th) {
            com.google.android.exoplayer2.util.c.m();
            throw th;
        }
    }

    public final void P() {
        o0 o0Var;
        if (this.J != null || this.y1 || (o0Var = this.A) == null) {
            return;
        }
        if (this.D == null && i0(o0Var)) {
            o0 o0Var2 = this.A;
            C();
            String str = o0Var2.f18089l;
            boolean zEquals = "audio/mp4a-latm".equals(str);
            g gVar = this.t;
            if (zEquals || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                gVar.getClass();
                gVar.f17933k = 32;
            } else {
                gVar.getClass();
                gVar.f17933k = 1;
            }
            this.y1 = true;
            return;
        }
        g0(this.D);
        String str2 = this.A.f18089l;
        if (this.C != null) {
            if (this.E == null && this.C.B() == null) {
                return;
            }
            if (com.google.android.exoplayer2.drm.h.f17177a) {
                int iF = this.C.F();
                if (iF == 1) {
                    DrmSession$DrmSessionException drmSession$DrmSessionExceptionB = this.C.B();
                    drmSession$DrmSessionExceptionB.getClass();
                    throw f(drmSession$DrmSessionExceptionB, this.A, false, drmSession$DrmSessionExceptionB.f17173a);
                }
                if (iF != 4) {
                    return;
                }
            }
        }
        try {
            Q(this.E, this.F);
        } catch (MediaCodecRenderer$DecoderInitializationException e2) {
            throw f(e2, this.A, false, 4001);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00db  */
    /* JADX WARN: Code duplicated, block: B:37:0x00df  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:63:0x011f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0053 A[SYNTHETIC] */
    public final void Q(MediaCrypto mediaCrypto, boolean z) throws MediaCodecRenderer$DecoderInitializationException {
        MediaCodecRenderer$DecoderInitializationException mediaCodecRenderer$DecoderInitializationException;
        String str;
        MediaCodecRenderer$DecoderInitializationException mediaCodecRenderer$DecoderInitializationException2;
        String diagnosticInfo;
        if (this.O == null) {
            try {
                List listI = I(z);
                ArrayDeque arrayDeque = new ArrayDeque();
                this.O = arrayDeque;
                if (this.o) {
                    arrayDeque.addAll(listI);
                } else {
                    ArrayList arrayList = (ArrayList) listI;
                    if (!arrayList.isEmpty()) {
                        this.O.add((l) arrayList.get(0));
                    }
                }
                this.P = null;
            } catch (MediaCodecUtil$DecoderQueryException e2) {
                throw new MediaCodecRenderer$DecoderInitializationException(this.A, e2, z, -49998);
            }
        }
        if (this.O.isEmpty()) {
            throw new MediaCodecRenderer$DecoderInitializationException(this.A, null, z, -49999);
        }
        l lVar = (l) this.O.peekFirst();
        while (this.J == null) {
            l lVar2 = (l) this.O.peekFirst();
            if (!h0(lVar2)) {
                return;
            }
            try {
                O(lVar2, mediaCrypto);
            } catch (Exception e3) {
                if (lVar2 != lVar) {
                    throw e3;
                }
                try {
                    LogInstrumentation.w("MediaCodecRenderer", "Preferred decoder instantiation failed. Sleeping for 50ms then retrying.");
                    Thread.sleep(50L);
                    O(lVar2, mediaCrypto);
                } catch (Exception e4) {
                    String strValueOf = String.valueOf(lVar2);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 30);
                    sb.append("Failed to initialize decoder: ");
                    sb.append(strValueOf);
                    com.google.android.exoplayer2.util.b.r("MediaCodecRenderer", sb.toString(), e4);
                    this.O.removeFirst();
                    o0 o0Var = this.A;
                    String str2 = lVar2.f17940a;
                    String strValueOf2 = String.valueOf(o0Var);
                    StringBuilder sb2 = new StringBuilder(strValueOf2.length() + com.appsflyer.internal.k.b(23, str2));
                    sb2.append("Decoder init failed: ");
                    sb2.append(str2);
                    sb2.append(", ");
                    sb2.append(strValueOf2);
                    String string = sb2.toString();
                    String str3 = o0Var.f18089l;
                    if (x.f19759a >= 21) {
                        if (e4 instanceof MediaCodec.CodecException) {
                            diagnosticInfo = ((MediaCodec.CodecException) e4).getDiagnosticInfo();
                        } else {
                            diagnosticInfo = null;
                        }
                        str = diagnosticInfo;
                    } else {
                        str = null;
                    }
                    mediaCodecRenderer$DecoderInitializationException = new MediaCodecRenderer$DecoderInitializationException(string, e4, str3, z, lVar2, str);
                    R(mediaCodecRenderer$DecoderInitializationException);
                    mediaCodecRenderer$DecoderInitializationException2 = this.P;
                    if (mediaCodecRenderer$DecoderInitializationException2 == null) {
                        this.P = mediaCodecRenderer$DecoderInitializationException;
                    } else {
                        this.P = new MediaCodecRenderer$DecoderInitializationException(mediaCodecRenderer$DecoderInitializationException2.getMessage(), mediaCodecRenderer$DecoderInitializationException2.getCause(), mediaCodecRenderer$DecoderInitializationException2.f17898a, mediaCodecRenderer$DecoderInitializationException2.b, mediaCodecRenderer$DecoderInitializationException2.f17899c, mediaCodecRenderer$DecoderInitializationException2.f17900d);
                    }
                    if (!this.O.isEmpty()) {
                        throw this.P;
                    }
                }
                String strValueOf3 = String.valueOf(lVar2);
                StringBuilder sb3 = new StringBuilder(strValueOf3.length() + 30);
                sb3.append("Failed to initialize decoder: ");
                sb3.append(strValueOf3);
                com.google.android.exoplayer2.util.b.r("MediaCodecRenderer", sb3.toString(), e4);
                this.O.removeFirst();
                o0 o0Var2 = this.A;
                String str4 = lVar2.f17940a;
                String strValueOf4 = String.valueOf(o0Var2);
                StringBuilder sb4 = new StringBuilder(strValueOf4.length() + com.appsflyer.internal.k.b(23, str4));
                sb4.append("Decoder init failed: ");
                sb4.append(str4);
                sb4.append(", ");
                sb4.append(strValueOf4);
                String string2 = sb4.toString();
                String str5 = o0Var2.f18089l;
                if (x.f19759a >= 21) {
                    if (e4 instanceof MediaCodec.CodecException) {
                        diagnosticInfo = ((MediaCodec.CodecException) e4).getDiagnosticInfo();
                    } else {
                        diagnosticInfo = null;
                    }
                    str = diagnosticInfo;
                } else {
                    str = null;
                }
                mediaCodecRenderer$DecoderInitializationException = new MediaCodecRenderer$DecoderInitializationException(string2, e4, str5, z, lVar2, str);
                R(mediaCodecRenderer$DecoderInitializationException);
                mediaCodecRenderer$DecoderInitializationException2 = this.P;
                if (mediaCodecRenderer$DecoderInitializationException2 == null) {
                    this.P = mediaCodecRenderer$DecoderInitializationException;
                } else {
                    this.P = new MediaCodecRenderer$DecoderInitializationException(mediaCodecRenderer$DecoderInitializationException2.getMessage(), mediaCodecRenderer$DecoderInitializationException2.getCause(), mediaCodecRenderer$DecoderInitializationException2.f17898a, mediaCodecRenderer$DecoderInitializationException2.b, mediaCodecRenderer$DecoderInitializationException2.f17899c, mediaCodecRenderer$DecoderInitializationException2.f17900d);
                }
                if (!this.O.isEmpty()) {
                    throw this.P;
                }
            }
        }
        this.O = null;
    }

    public abstract void R(Exception exc);

    public abstract void S(long j2, long j3, String str);

    public abstract void T(String str);

    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x0072  */
    public com.google.android.exoplayer2.decoder.g U(in.swiggy.android.widget.compact.item.compose.factory.j jVar) {
        boolean z = true;
        this.e2 = true;
        o0 o0Var = (o0) jVar.f69688c;
        o0Var.getClass();
        int i2 = 0;
        if (o0Var.f18089l == null) {
            throw f(new IllegalArgumentException(), o0Var, false, 4005);
        }
        i.c cVar = (i.c) jVar.b;
        i.c cVar2 = this.D;
        this.D = cVar;
        this.A = o0Var;
        if (this.y1) {
            this.C1 = true;
            return null;
        }
        k kVar = this.J;
        if (kVar == null) {
            this.O = null;
            P();
            return null;
        }
        l lVar = this.Q;
        o0 o0Var2 = this.K;
        i.c cVar3 = this.C;
        if (cVar3 != cVar) {
            if (cVar != null && cVar3 != null && x.f19759a >= 23) {
                UUID uuid = com.google.android.exoplayer2.h.f17826e;
                if (!uuid.equals(cVar3.E())) {
                    uuid.equals(cVar.E());
                }
            }
            if (this.X1) {
                this.V1 = 1;
                this.W1 = 3;
            } else {
                c0();
                P();
            }
            return new com.google.android.exoplayer2.decoder.g(lVar.f17940a, o0Var2, o0Var, 0, 128);
        }
        boolean z2 = this.D != this.C;
        com.google.android.exoplayer2.util.c.i(!z2 || x.f19759a >= 23);
        com.google.android.exoplayer2.decoder.g gVarA = A(lVar, o0Var2, o0Var);
        int i3 = gVarA.f17164d;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        kotlinx.io.a.z();
                        return null;
                    }
                    if (k0(o0Var)) {
                        this.K = o0Var;
                        if (z2 && !D()) {
                            i2 = 2;
                        }
                    } else {
                        i2 = 16;
                    }
                } else if (k0(o0Var)) {
                    this.T1 = true;
                    this.U1 = 1;
                    int i4 = this.R;
                    if (i4 != 2 && (i4 != 1 || o0Var.q != o0Var2.q || o0Var.r != o0Var2.r)) {
                        z = false;
                    }
                    this.Z = z;
                    this.K = o0Var;
                    if (z2 && !D()) {
                        i2 = 2;
                    }
                } else {
                    i2 = 16;
                }
            } else if (k0(o0Var)) {
                this.K = o0Var;
                if (z2) {
                    if (!D()) {
                        i2 = 2;
                    }
                } else if (this.X1) {
                    this.V1 = 1;
                    if (this.T || this.V) {
                        this.W1 = 3;
                        i2 = 2;
                    } else {
                        this.W1 = 1;
                    }
                }
            } else {
                i2 = 16;
            }
        } else if (this.X1) {
            this.V1 = 1;
            this.W1 = 3;
        } else {
            c0();
            P();
        }
        if (i3 == 0 || (this.J == kVar && this.W1 != 3)) {
            return gVarA;
        }
        return new com.google.android.exoplayer2.decoder.g(lVar.f17940a, o0Var2, o0Var, 0, i2);
    }

    public abstract void V(o0 o0Var, MediaFormat mediaFormat);

    public void W(long j2) {
        while (true) {
            int i2 = this.k2;
            if (i2 == 0) {
                return;
            }
            long[] jArr = this.z;
            if (j2 < jArr[0]) {
                return;
            }
            long[] jArr2 = this.x;
            this.i2 = jArr2[0];
            long[] jArr3 = this.y;
            this.j2 = jArr3[0];
            int i3 = i2 - 1;
            this.k2 = i3;
            System.arraycopy(jArr2, 1, jArr2, 0, i3);
            System.arraycopy(jArr3, 1, jArr3, 0, this.k2);
            System.arraycopy(jArr, 1, jArr, 0, this.k2);
            X();
        }
    }

    public abstract void X();

    public abstract void Y(com.google.android.exoplayer2.decoder.e eVar);

    public final void Z() throws ExoPlaybackException {
        int i2 = this.W1;
        if (i2 == 1) {
            G();
            return;
        }
        if (i2 == 2) {
            G();
            l0();
        } else if (i2 != 3) {
            this.d2 = true;
            d0();
        } else {
            c0();
            P();
        }
    }

    public abstract boolean a0(long j2, long j3, k kVar, ByteBuffer byteBuffer, int i2, int i3, int i4, long j4, boolean z, boolean z2, o0 o0Var);

    public final boolean b0(int i2) throws ExoPlaybackException {
        in.swiggy.android.widget.compact.item.compose.factory.j jVar = this.b;
        jVar.i();
        com.google.android.exoplayer2.decoder.e eVar = this.q;
        eVar.e();
        int iS = s(jVar, eVar, i2 | 4);
        if (iS == -5) {
            U(jVar);
            return true;
        }
        if (iS != -4 || !eVar.c(4)) {
            return false;
        }
        this.c2 = true;
        Z();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c0() {
        try {
            k kVar = this.J;
            if (kVar != null) {
                kVar.release();
                this.h2.b++;
                T(this.Q.f17940a);
            }
            this.J = null;
            try {
                MediaCrypto mediaCrypto = this.E;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.E = null;
                g0(null);
                f0();
            }
        } catch (Throwable th) {
            this.J = null;
            try {
                MediaCrypto mediaCrypto2 = this.E;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
                this.E = null;
                g0(null);
                f0();
            }
        }
    }

    public void d0() {
    }

    public void e0() {
        this.c1 = -1;
        this.r.f17156d = null;
        this.e1 = -1;
        this.g1 = null;
        this.C0 = -9223372036854775807L;
        this.Y1 = false;
        this.X1 = false;
        this.Z = false;
        this.c0 = false;
        this.p1 = false;
        this.x1 = false;
        this.v.clear();
        this.a2 = -9223372036854775807L;
        this.b2 = -9223372036854775807L;
        h hVar = this.A0;
        if (hVar != null) {
            hVar.f17934a = 0L;
            hVar.b = 0L;
            hVar.f17935c = false;
        }
        this.V1 = 0;
        this.W1 = 0;
        this.U1 = this.T1 ? 1 : 0;
    }

    public final void f0() {
        e0();
        this.g2 = null;
        this.A0 = null;
        this.O = null;
        this.Q = null;
        this.K = null;
        this.L = null;
        this.M = false;
        this.Z1 = false;
        this.N = -1.0f;
        this.R = 0;
        this.S = false;
        this.T = false;
        this.U = false;
        this.V = false;
        this.W = false;
        this.X = false;
        this.Y = false;
        this.p0 = false;
        this.T1 = false;
        this.U1 = 0;
        this.F = false;
    }

    public final void g0(i.c cVar) {
        i.c cVar2 = this.C;
        this.C = cVar;
    }

    public boolean h0(l lVar) {
        return true;
    }

    public boolean i0(o0 o0Var) {
        return false;
    }

    @Override // com.google.android.exoplayer2.e
    public boolean j() {
        return this.d2;
    }

    public abstract int j0(o oVar, o0 o0Var);

    @Override // com.google.android.exoplayer2.e
    public boolean k() {
        boolean zIsReady;
        if (this.A != null) {
            if (i()) {
                zIsReady = this.f17187k;
            } else {
                e1 e1Var = this.f17183g;
                e1Var.getClass();
                zIsReady = e1Var.isReady();
            }
            if (!zIsReady) {
                if ((this.e1 >= 0) || (this.C0 != -9223372036854775807L && SystemClock.elapsedRealtime() < this.C0)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean k0(o0 o0Var) {
        if (x.f19759a >= 23 && this.J != null && this.W1 != 3 && this.f17182f != 0) {
            float f2 = this.I;
            o0[] o0VarArr = this.f17184h;
            o0VarArr.getClass();
            float fK = K(f2, o0VarArr);
            float f3 = this.N;
            if (f3 != fK) {
                if (fK == -1.0f) {
                    if (this.X1) {
                        this.V1 = 1;
                        this.W1 = 3;
                        return false;
                    }
                    c0();
                    P();
                    return false;
                }
                if (f3 != -1.0f || fK > this.p) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", fK);
                    this.J.n(bundle);
                    this.N = fK;
                }
            }
        }
        return true;
    }

    public final void l0() throws ExoPlaybackException {
        try {
            MediaCrypto mediaCrypto = this.E;
            this.D.A().getClass();
            mediaCrypto.setMediaDrmSession(null);
            g0(this.D);
            this.V1 = 0;
            this.W1 = 0;
        } catch (MediaCryptoException e2) {
            throw f(e2, this.A, false, 6006);
        }
    }

    public final void m0(long j2) {
        Object objS;
        Object objT;
        androidx.activity.result.i iVar = this.u;
        synchronized (iVar) {
            objS = iVar.s(j2, true);
        }
        o0 o0Var = (o0) objS;
        if (o0Var == null && this.M) {
            androidx.activity.result.i iVar2 = this.u;
            synchronized (iVar2) {
                objT = iVar2.b == 0 ? null : iVar2.t();
            }
            o0Var = (o0) objT;
        }
        if (o0Var != null) {
            this.B = o0Var;
        } else if (!this.M || this.B == null) {
            return;
        }
        V(this.B, this.L);
        this.M = false;
    }

    @Override // com.google.android.exoplayer2.e
    public void n(long j2, boolean z) {
        int i2;
        this.c2 = false;
        this.d2 = false;
        this.f2 = false;
        if (this.y1) {
            this.t.e();
            this.s.e();
            this.A1 = false;
        } else if (H()) {
            P();
        }
        androidx.activity.result.i iVar = this.u;
        synchronized (iVar) {
            i2 = iVar.b;
        }
        if (i2 > 0) {
            this.e2 = true;
        }
        this.u.g();
        int i3 = this.k2;
        if (i3 != 0) {
            int i4 = i3 - 1;
            this.j2 = this.y[i4];
            this.i2 = this.x[i4];
            this.k2 = 0;
        }
    }

    @Override // com.google.android.exoplayer2.e
    public final void r(o0[] o0VarArr, long j2, long j3) {
        if (this.j2 == -9223372036854775807L) {
            com.google.android.exoplayer2.util.c.i(this.i2 == -9223372036854775807L);
            this.i2 = j2;
            this.j2 = j3;
            return;
        }
        int i2 = this.k2;
        long[] jArr = this.y;
        if (i2 == jArr.length) {
            long j4 = jArr[i2 - 1];
            StringBuilder sb = new StringBuilder(65);
            sb.append("Too many stream changes, so dropping offset: ");
            sb.append(j4);
            LogInstrumentation.w("MediaCodecRenderer", sb.toString());
        } else {
            this.k2 = i2 + 1;
        }
        int i3 = this.k2 - 1;
        this.x[i3] = j2;
        jArr[i3] = j3;
        this.z[i3] = this.a2;
    }

    @Override // com.google.android.exoplayer2.e
    public final void t(long j2, long j3) throws ExoPlaybackException {
        boolean z = false;
        if (this.f2) {
            this.f2 = false;
            Z();
        }
        ExoPlaybackException exoPlaybackException = this.g2;
        if (exoPlaybackException != null) {
            this.g2 = null;
            throw exoPlaybackException;
        }
        try {
            if (this.d2) {
                d0();
                return;
            }
            if (this.A != null || b0(2)) {
                P();
                if (this.y1) {
                    com.google.android.exoplayer2.util.c.b("bypassRender");
                    while (z(j2, j3)) {
                    }
                    com.google.android.exoplayer2.util.c.m();
                } else if (this.J != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    com.google.android.exoplayer2.util.c.b("drainAndFeed");
                    while (E(j2, j3)) {
                        long j4 = this.G;
                        if (!(j4 == -9223372036854775807L || SystemClock.elapsedRealtime() - jElapsedRealtime < j4)) {
                            break;
                        }
                    }
                    while (F()) {
                        long j5 = this.G;
                        if (!(j5 == -9223372036854775807L || SystemClock.elapsedRealtime() - jElapsedRealtime < j5)) {
                            break;
                        }
                    }
                    com.google.android.exoplayer2.util.c.m();
                } else {
                    com.google.android.exoplayer2.decoder.d dVar = this.h2;
                    int i2 = dVar.f17146d;
                    e1 e1Var = this.f17183g;
                    e1Var.getClass();
                    dVar.f17146d = i2 + e1Var.l(j2 - this.f17185i);
                    b0(1);
                }
                synchronized (this.h2) {
                }
            }
        } catch (IllegalStateException e2) {
            int i3 = x.f19759a;
            if (i3 < 21 || !(e2 instanceof MediaCodec.CodecException)) {
                StackTraceElement[] stackTrace = e2.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e2;
                }
            }
            R(e2);
            if (i3 >= 21) {
                if (e2 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e2).isRecoverable() : false) {
                    z = true;
                }
            }
            if (z) {
                c0();
            }
            throw f(B(e2, this.Q), this.A, z, 4003);
        }
    }

    @Override // com.google.android.exoplayer2.e
    public void w(float f2, float f3) {
        this.H = f2;
        this.I = f3;
        k0(this.K);
    }

    @Override // com.google.android.exoplayer2.e
    public final int x(o0 o0Var) throws ExoPlaybackException {
        try {
            return j0(this.n, o0Var);
        } catch (MediaCodecUtil$DecoderQueryException e2) {
            throw f(e2, o0Var, false, 4002);
        }
    }

    @Override // com.google.android.exoplayer2.e
    public final int y() {
        return 8;
    }

    public final boolean z(long j2, long j3) {
        g gVar;
        com.google.android.exoplayer2.util.c.i(!this.d2);
        g gVar2 = this.t;
        int i2 = gVar2.f17932j;
        if (i2 > 0) {
            gVar = gVar2;
            if (!a0(j2, j3, null, gVar2.f17156d, this.e1, 0, i2, gVar2.f17158f, gVar2.c(Integer.MIN_VALUE), gVar2.c(4), this.B)) {
                return false;
            }
            W(gVar.f17931i);
            gVar.e();
        } else {
            gVar = gVar2;
        }
        if (this.c2) {
            this.d2 = true;
            return false;
        }
        boolean z = this.A1;
        com.google.android.exoplayer2.decoder.e eVar = this.s;
        if (z) {
            com.google.android.exoplayer2.util.c.i(gVar.j(eVar));
            this.A1 = false;
        }
        if (this.C1) {
            if (gVar.f17932j > 0) {
                return true;
            }
            C();
            this.C1 = false;
            P();
            if (!this.y1) {
                return false;
            }
        }
        com.google.android.exoplayer2.util.c.i(!this.c2);
        in.swiggy.android.widget.compact.item.compose.factory.j jVar = this.b;
        jVar.i();
        eVar.e();
        while (true) {
            eVar.e();
            int iS = s(jVar, eVar, 0);
            if (iS == -5) {
                U(jVar);
                break;
            }
            if (iS != -4) {
                if (iS == -3) {
                    break;
                }
                kotlinx.io.a.z();
                return false;
            }
            if (eVar.c(4)) {
                this.c2 = true;
                break;
            }
            if (this.e2) {
                o0 o0Var = this.A;
                o0Var.getClass();
                this.B = o0Var;
                V(o0Var, null);
                this.e2 = false;
            }
            eVar.i();
            if (!gVar.j(eVar)) {
                this.A1 = true;
                break;
            }
        }
        if (gVar.f17932j > 0) {
            gVar.i();
        }
        return gVar.f17932j > 0 || this.c2 || this.C1;
    }
}
