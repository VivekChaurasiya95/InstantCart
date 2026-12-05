package com.google.android.exoplayer2.audio;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.gestures.n1;
import com.google.android.exoplayer2.j1;
import com.google.android.exoplayer2.o0;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.util.Constants;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.payu.threedsui.constants.UIConstant;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 {
    public int A;
    public long B;
    public long C;
    public long D;
    public long E;
    public int F;
    public boolean G;
    public boolean H;
    public long I;
    public float J;
    public k[] K;
    public ByteBuffer[] L;
    public ByteBuffer M;
    public int N;
    public ByteBuffer O;
    public byte[] P;
    public int Q;
    public int R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public int W;
    public t X;
    public boolean Y;
    public long Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f16958a;
    public boolean a0;
    public final io.ktor.client.plugins.api.c b;
    public boolean b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f16959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v f16960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m0 f16961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k[] f16962f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k[] f16963g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ConditionVariable f16964h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s f16965i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayDeque f16966j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f16967k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f16968l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c0 f16969m;
    public final n1 n;
    public final n1 o;
    public final e0 p;
    public com.google.android.exoplayer2.analytics.x q;
    public com.google.android.gms.auth.api.signin.internal.h r;
    public y s;
    public y t;
    public AudioTrack u;
    public g v;
    public z w;
    public z x;
    public j1 y;
    public ByteBuffer z;

    public d0(in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar) {
        this.f16958a = (i) aVar.b;
        io.ktor.client.plugins.api.c cVar = (io.ktor.client.plugins.api.c) aVar.f73383c;
        this.b = cVar;
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        this.f16959c = false;
        this.f16967k = false;
        this.f16968l = 0;
        this.p = (e0) aVar.f73384d;
        this.f16964h = new ConditionVariable(true);
        this.f16965i = new s(new com.airbnb.lottie.network.d(this, 21));
        v vVar = new v();
        this.f16960d = vVar;
        m0 m0Var = new m0();
        m0Var.f17033m = com.google.android.exoplayer2.util.x.f19763f;
        this.f16961e = m0Var;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new i0(), vVar, m0Var);
        Collections.addAll(arrayList, (k[]) cVar.b);
        this.f16962f = (k[]) arrayList.toArray(new k[0]);
        this.f16963g = new k[]{new f0()};
        this.J = 1.0f;
        this.v = g.f16972g;
        this.W = 0;
        this.X = new t();
        j1 j1Var = j1.f17873d;
        this.x = new z(j1Var, false, 0L, 0L);
        this.y = j1Var;
        this.R = -1;
        this.K = new k[0];
        this.L = new ByteBuffer[0];
        this.f16966j = new ArrayDeque();
        this.n = new n1();
        this.o = new n1();
    }

    public static AudioFormat e(int i2, int i3, int i4) {
        return new AudioFormat.Builder().setSampleRate(i2).setChannelMask(i3).setEncoding(i4).build();
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00af  */
    public static Pair f(o0 o0Var, i iVar) {
        int i2;
        String str = o0Var.f18089l;
        str.getClass();
        int iC = com.google.android.exoplayer2.util.m.c(str, o0Var.f18086i);
        int i3 = 6;
        if (iC == 5 || iC == 6 || iC == 18 || iC == 17 || iC == 7 || iC == 8 || iC == 14) {
            if (iC == 18 && Arrays.binarySearch(iVar.f16987a, 18) < 0) {
                iC = 6;
            } else if (iC == 8 && Arrays.binarySearch(iVar.f16987a, 8) < 0) {
                iC = 7;
            }
            if (Arrays.binarySearch(iVar.f16987a, iC) < 0) {
                return null;
            }
            if (iC != 18) {
                i2 = o0Var.y;
                if (i2 <= iVar.b) {
                }
            } else if (com.google.android.exoplayer2.util.x.f19759a >= 29) {
                int i4 = o0Var.z;
                AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(1).setContentType(3).build();
                i2 = 8;
                while (true) {
                    if (i2 <= 0) {
                        i2 = 0;
                        break;
                    }
                    if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(18).setSampleRate(i4).setChannelMask(com.google.android.exoplayer2.util.x.n(i2)).build(), audioAttributesBuild)) {
                        break;
                    }
                    i2--;
                }
                if (i2 == 0) {
                    LogInstrumentation.w("DefaultAudioSink", "E-AC3 JOC encoding supported but no channel count supported");
                    return null;
                }
            } else {
                i2 = 6;
            }
            int i5 = com.google.android.exoplayer2.util.x.f19759a;
            if (i5 > 28) {
                i3 = i2;
            } else if (i2 == 7) {
                i3 = 8;
            } else if (i2 != 3 && i2 != 4 && i2 != 5) {
                i3 = i2;
            }
            if (i5 <= 26 && "fugu".equals(com.google.android.exoplayer2.util.x.b) && i3 == 1) {
                i3 = 2;
            }
            int iN = com.google.android.exoplayer2.util.x.n(i3);
            if (iN != 0) {
                return Pair.create(Integer.valueOf(iC), Integer.valueOf(iN));
            }
        }
        return null;
    }

    public static boolean o(AudioTrack audioTrack) {
        return com.google.android.exoplayer2.util.x.f19759a >= 29 && audioTrack.isOffloadedPlayback();
    }

    public final void a(long j2) {
        j1 j1Var;
        boolean z;
        boolean zU = u();
        io.ktor.client.plugins.api.c cVar = this.b;
        if (zU) {
            j1Var = h().f17079a;
            l0 l0Var = (l0) cVar.f85984d;
            float f2 = j1Var.f17874a;
            if (l0Var.f17014c != f2) {
                l0Var.f17014c = f2;
                l0Var.f17020i = true;
            }
            float f3 = j1Var.b;
            if (l0Var.f17015d != f3) {
                l0Var.f17015d = f3;
                l0Var.f17020i = true;
            }
        } else {
            j1Var = j1.f17873d;
        }
        j1 j1Var2 = j1Var;
        int i2 = 0;
        if (u()) {
            boolean z2 = h().b;
            ((j0) cVar.f85983c).f16996m = z2;
            z = z2;
        } else {
            z = false;
        }
        this.f16966j.add(new z(j1Var2, z, Math.max(0L, j2), (j() * Constants.Network.MAX_PAYLOAD_SIZE) / ((long) this.t.f17074e)));
        k[] kVarArr = this.t.f17078i;
        ArrayList arrayList = new ArrayList();
        for (k kVar : kVarArr) {
            if (kVar.a()) {
                arrayList.add(kVar);
            } else {
                kVar.flush();
            }
        }
        int size = arrayList.size();
        this.K = (k[]) arrayList.toArray(new k[size]);
        this.L = new ByteBuffer[size];
        while (true) {
            k[] kVarArr2 = this.K;
            if (i2 >= kVarArr2.length) {
                break;
            }
            k kVar2 = kVarArr2[i2];
            kVar2.flush();
            this.L[i2] = kVar2.b();
            i2++;
        }
        com.google.android.gms.auth.api.signin.internal.h hVar = this.r;
        if (hVar != null) {
            in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = ((g0) hVar.b).n2;
            Handler handler = (Handler) jVar.b;
            if (handler != null) {
                handler.post(new androidx.camera.camera2.interop.a(jVar, z, 2));
            }
        }
    }

    public final void b(o0 o0Var, int[] iArr) throws AudioSink$ConfigurationException {
        k[] kVarArr;
        int iU;
        int iIntValue;
        int iC;
        int i2;
        int i3;
        int i4;
        int i5;
        int[] iArr2;
        String str = o0Var.f18089l;
        int i6 = o0Var.z;
        int i7 = o0Var.y;
        int i8 = o0Var.A;
        if ("audio/raw".equals(str)) {
            com.google.android.exoplayer2.util.c.e(com.google.android.exoplayer2.util.x.B(i8));
            int iU2 = com.google.android.exoplayer2.util.x.u(i8, i7);
            k[] kVarArr2 = (this.f16959c && (i8 == 536870912 || i8 == 805306368 || i8 == 4)) ? this.f16963g : this.f16962f;
            int i9 = o0Var.B;
            int i10 = o0Var.C;
            m0 m0Var = this.f16961e;
            m0Var.f17029i = i9;
            m0Var.f17030j = i10;
            if (com.google.android.exoplayer2.util.x.f19759a < 21 && i7 == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i11 = 0; i11 < 6; i11++) {
                    iArr2[i11] = i11;
                }
            } else {
                iArr2 = iArr;
            }
            this.f16960d.f17067i = iArr2;
            j jVar = new j(i6, i7, i8);
            for (k kVar : kVarArr2) {
                try {
                    j jVarD = kVar.d(jVar);
                    if (kVar.a()) {
                        jVar = jVarD;
                    }
                } catch (AudioProcessor$UnhandledAudioFormatException e2) {
                    throw new AudioSink$ConfigurationException(e2, o0Var);
                }
            }
            int i12 = jVar.f16990c;
            int i13 = jVar.b;
            i3 = jVar.f16989a;
            int iN = com.google.android.exoplayer2.util.x.n(i13);
            iU = com.google.android.exoplayer2.util.x.u(i12, i13);
            i4 = iU2;
            iC = i12;
            kVarArr = kVarArr2;
            iIntValue = iN;
            i2 = 0;
        } else {
            kVarArr = new k[0];
            iU = -1;
            if (v(o0Var, this.v)) {
                String str2 = o0Var.f18089l;
                str2.getClass();
                iC = com.google.android.exoplayer2.util.m.c(str2, o0Var.f18086i);
                iIntValue = com.google.android.exoplayer2.util.x.n(i7);
                i2 = 1;
            } else {
                Pair pairF = f(o0Var, this.f16958a);
                if (pairF == null) {
                    String strValueOf = String.valueOf(o0Var);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 37);
                    sb.append("Unable to configure passthrough for: ");
                    sb.append(strValueOf);
                    throw new AudioSink$ConfigurationException(sb.toString(), o0Var);
                }
                int iIntValue2 = ((Integer) pairF.first).intValue();
                iIntValue = ((Integer) pairF.second).intValue();
                iC = iIntValue2;
                i2 = 2;
            }
            i3 = i6;
            i4 = iU;
        }
        int minBufferSize = AudioTrack.getMinBufferSize(i3, iIntValue, iC);
        com.google.android.exoplayer2.util.c.i(minBufferSize != -2);
        double d2 = this.f16967k ? 8.0d : 1.0d;
        this.p.getClass();
        if (i2 == 0) {
            iIntValue = iIntValue;
            long j2 = i3;
            long j3 = iU;
            i5 = com.google.android.exoplayer2.util.x.i(minBufferSize * 4, com.google.common.primitives.a.b(((250000 * j2) * j3) / Constants.Network.MAX_PAYLOAD_SIZE), com.google.common.primitives.a.b(((750000 * j2) * j3) / Constants.Network.MAX_PAYLOAD_SIZE));
        } else if (i2 == 1) {
            i5 = com.google.common.primitives.a.b((((long) e0.a(iC)) * 50000000) / Constants.Network.MAX_PAYLOAD_SIZE);
        } else {
            if (i2 != 2) {
                kotlinx.io.a.w();
                return;
            }
            i5 = com.google.common.primitives.a.b((((long) (iC == 5 ? 500000 : 250000)) * ((long) e0.a(iC))) / Constants.Network.MAX_PAYLOAD_SIZE);
        }
        int iMax = (((Math.max(minBufferSize, (int) (((double) i5) * d2)) + iU) - 1) / iU) * iU;
        if (iC == 0) {
            String strValueOf2 = String.valueOf(o0Var);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 48);
            sb2.append("Invalid output encoding (mode=");
            sb2.append(i2);
            sb2.append(") for: ");
            sb2.append(strValueOf2);
            throw new AudioSink$ConfigurationException(sb2.toString(), o0Var);
        }
        if (iIntValue == 0) {
            String strValueOf3 = String.valueOf(o0Var);
            StringBuilder sb3 = new StringBuilder(strValueOf3.length() + 54);
            sb3.append("Invalid output channel config (mode=");
            sb3.append(i2);
            sb3.append(") for: ");
            sb3.append(strValueOf3);
            throw new AudioSink$ConfigurationException(sb3.toString(), o0Var);
        }
        this.a0 = false;
        y yVar = new y(o0Var, i4, i2, iU, i3, iIntValue, iC, iMax, kVarArr);
        if (n()) {
            this.s = yVar;
        } else {
            this.t = yVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    /* JADX WARN: Code duplicated, block: B:15:0x0029  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0029 -> B:5:0x0009). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final boolean c() {
        /*
            r9 = this;
            int r0 = r9.R
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 != r3) goto Lb
            r9.R = r2
        L9:
            r0 = r1
            goto Lc
        Lb:
            r0 = r2
        Lc:
            int r4 = r9.R
            com.google.android.exoplayer2.audio.k[] r5 = r9.K
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L2f
            r4 = r5[r4]
            if (r0 == 0) goto L1f
            r4.e()
        L1f:
            r9.q(r7)
            boolean r0 = r4.f()
            if (r0 != 0) goto L29
            goto L3a
        L29:
            int r0 = r9.R
            int r0 = r0 + r1
            r9.R = r0
            goto L9
        L2f:
            java.nio.ByteBuffer r0 = r9.O
            if (r0 == 0) goto L3b
            r9.w(r0, r7)
            java.nio.ByteBuffer r0 = r9.O
            if (r0 == 0) goto L3b
        L3a:
            return r2
        L3b:
            r9.R = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.d0.c():boolean");
    }

    public final void d() {
        if (n()) {
            this.B = 0L;
            this.C = 0L;
            this.D = 0L;
            this.E = 0L;
            this.b0 = false;
            this.F = 0;
            this.x = new z(h().f17079a, h().b, 0L, 0L);
            this.I = 0L;
            this.w = null;
            this.f16966j.clear();
            this.M = null;
            this.N = 0;
            this.O = null;
            this.T = false;
            this.S = false;
            this.R = -1;
            this.z = null;
            this.A = 0;
            this.f16961e.o = 0L;
            int i2 = 0;
            while (true) {
                k[] kVarArr = this.K;
                if (i2 >= kVarArr.length) {
                    break;
                }
                k kVar = kVarArr[i2];
                kVar.flush();
                this.L[i2] = kVar.b();
                i2++;
            }
            s sVar = this.f16965i;
            AudioTrack audioTrack = sVar.f17050c;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 3) {
                this.u.pause();
            }
            if (o(this.u)) {
                c0 c0Var = this.f16969m;
                c0Var.getClass();
                c0Var.a(this.u);
            }
            AudioTrack audioTrack2 = this.u;
            this.u = null;
            if (com.google.android.exoplayer2.util.x.f19759a < 21 && !this.V) {
                this.W = 0;
            }
            y yVar = this.s;
            if (yVar != null) {
                this.t = yVar;
                this.s = null;
            }
            sVar.f17059l = 0L;
            sVar.w = 0;
            sVar.v = 0;
            sVar.f17060m = 0L;
            sVar.C = 0L;
            sVar.F = 0L;
            sVar.f17058k = false;
            sVar.f17050c = null;
            sVar.f17053f = null;
            this.f16964h.close();
            new w(this, audioTrack2).start();
        }
        this.o.b = null;
        this.n.b = null;
    }

    public final int g(o0 o0Var) {
        String str = o0Var.f18089l;
        int i2 = o0Var.A;
        if ("audio/raw".equals(str)) {
            if (!com.google.android.exoplayer2.util.x.B(i2)) {
                a1.s(33, i2, "Invalid PCM encoding: ", "DefaultAudioSink");
                return 0;
            }
            if (i2 != 2 && (!this.f16959c || i2 != 4)) {
                return 1;
            }
        } else if ((this.a0 || !v(o0Var, this.v)) && f(o0Var, this.f16958a) == null) {
            return 0;
        }
        return 2;
    }

    public final z h() {
        z zVar = this.w;
        if (zVar != null) {
            return zVar;
        }
        ArrayDeque arrayDeque = this.f16966j;
        return !arrayDeque.isEmpty() ? (z) arrayDeque.getLast() : this.x;
    }

    public final long i() {
        y yVar = this.t;
        return yVar.f17072c == 0 ? this.B / ((long) yVar.b) : this.C;
    }

    public final long j() {
        y yVar = this.t;
        return yVar.f17072c == 0 ? this.D / ((long) yVar.f17073d) : this.E;
    }

    /* JADX WARN: Code duplicated, block: B:151:0x02df  */
    /* JADX WARN: Code duplicated, block: B:154:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:157:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:165:0x0346  */
    /* JADX WARN: Code duplicated, block: B:168:0x034e  */
    /* JADX WARN: Code duplicated, block: B:175:0x0370  */
    /* JADX WARN: Code duplicated, block: B:176:0x037b  */
    /* JADX WARN: Code duplicated, block: B:180:0x0393  */
    /* JADX WARN: Code duplicated, block: B:182:0x0399  */
    /* JADX WARN: Code duplicated, block: B:192:0x008b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:73:0x0145  */
    /* JADX WARN: Code duplicated, block: B:76:0x014a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0152  */
    /* JADX WARN: Code duplicated, block: B:79:0x0154  */
    /* JADX WARN: Code duplicated, block: B:83:0x0160  */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02dc, code lost:
    
        if (r13 == 0) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00f9, code lost:
    
        if (r10.a() == 0) goto L12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v20, types: [int] */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k(ByteBuffer byteBuffer, long j2, int i2) throws Exception {
        boolean zN;
        boolean z;
        s sVar;
        int playState;
        boolean z2;
        int i3;
        boolean z3;
        y yVar;
        boolean z4;
        long jI;
        com.google.android.gms.auth.api.signin.internal.h hVar;
        int i4;
        byte b;
        int i5;
        byte b2;
        ?? r13;
        int i6;
        int i7;
        ByteBuffer byteBuffer2 = this.M;
        boolean z5 = false;
        com.google.android.exoplayer2.util.c.e(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.s == null) {
            zN = n();
            n1 n1Var = this.n;
            if (!zN) {
                try {
                    m();
                } catch (AudioSink$InitializationException e2) {
                    if (e2.f16929a) {
                        throw e2;
                    }
                    n1Var.L(e2);
                    return false;
                }
            }
            n1Var.b = null;
            z = this.H;
            sVar = this.f16965i;
            if (z) {
                this.I = Math.max(0L, j2);
                this.G = false;
                this.H = false;
                if (this.f16967k && com.google.android.exoplayer2.util.x.f19759a >= 23) {
                    t(this.y);
                }
                a(j2);
                if (this.U) {
                    this.U = true;
                    if (n()) {
                        r rVar = sVar.f17053f;
                        rVar.getClass();
                        rVar.a();
                        this.u.play();
                    }
                }
            }
            long j3 = j();
            AudioTrack audioTrack = sVar.f17050c;
            audioTrack.getClass();
            playState = audioTrack.getPlayState();
            if (sVar.f17055h) {
                if (playState == 2) {
                    sVar.p = false;
                    return false;
                }
                if (playState == 1) {
                }
            }
            z2 = sVar.p;
            boolean zB = sVar.b(j3);
            sVar.p = zB;
            if (z2 || zB || playState == 1) {
                i3 = 2;
            } else {
                com.airbnb.lottie.network.d dVar = sVar.f17049a;
                int i8 = sVar.f17052e;
                long jO = com.google.android.exoplayer2.util.x.O(sVar.f17056i);
                d0 d0Var = (d0) dVar.b;
                if (d0Var.r != null) {
                    i3 = 2;
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - d0Var.Z;
                    in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = ((g0) d0Var.r.b).n2;
                    Handler handler = (Handler) jVar.b;
                    if (handler != null) {
                        handler.post(new l(jVar, i8, jO, jElapsedRealtime, 0));
                    }
                } else {
                    i3 = 2;
                }
            }
            if (this.M == null) {
                if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                com.google.android.exoplayer2.util.c.e(z3);
                if (byteBuffer.hasRemaining()) {
                    yVar = this.t;
                    if (yVar.f17072c == 0 && this.F == 0) {
                        int i9 = yVar.f17076g;
                        char c2 = 16;
                        switch (i9) {
                            case 5:
                            case 6:
                            case 18:
                                z4 = false;
                                r13 = ((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10 ? c.f16942a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256 : 1536;
                                this.F = r13;
                                break;
                            case 7:
                            case 8:
                                z4 = false;
                                int iPosition = byteBuffer.position();
                                byte b3 = byteBuffer.get(iPosition);
                                if (b3 != -2) {
                                    if (b3 == -1) {
                                        i4 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                                        b2 = byteBuffer.get(iPosition + 7);
                                    } else if (b3 != 31) {
                                        i4 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                                        b = byteBuffer.get(iPosition + 5);
                                    } else {
                                        i4 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                                        b2 = byteBuffer.get(iPosition + 6);
                                    }
                                    i5 = b2 & 60;
                                    r13 = (((i5 >> i3) | i4) + 1) * 32;
                                    this.F = r13;
                                } else {
                                    i4 = (byteBuffer.get(iPosition + 5) & 1) << 6;
                                    b = byteBuffer.get(iPosition + 4);
                                }
                                i5 = b & 252;
                                r13 = (((i5 >> i3) | i4) + 1) * 32;
                                this.F = r13;
                                break;
                            case 9:
                                z4 = false;
                                int iPosition2 = byteBuffer.position();
                                int i10 = com.google.android.exoplayer2.util.x.f19759a;
                                int iReverseBytes = byteBuffer.getInt(iPosition2);
                                if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                    iReverseBytes = Integer.reverseBytes(iReverseBytes);
                                }
                                int iD = c.d(iReverseBytes);
                                if (iD == -1) {
                                    kotlinx.io.a.w();
                                    return false;
                                }
                                r13 = iD;
                                this.F = r13;
                                break;
                                break;
                            case 10:
                            case 16:
                                z4 = false;
                                r13 = 1024;
                                this.F = r13;
                                break;
                            case 11:
                            case 12:
                                z4 = false;
                                r13 = 2048;
                                this.F = r13;
                                break;
                            case 13:
                            default:
                                defpackage.e.f(a1.i(38, i9, "Unexpected audio encoding: "));
                                return false;
                            case 14:
                                int iPosition3 = byteBuffer.position();
                                int iLimit = byteBuffer.limit() - 10;
                                int i11 = iPosition3;
                                while (true) {
                                    if (i11 <= iLimit) {
                                        int i12 = com.google.android.exoplayer2.util.x.f19759a;
                                        int iReverseBytes2 = byteBuffer.getInt(i11 + 4);
                                        char c3 = c2;
                                        z4 = z5;
                                        if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                            iReverseBytes2 = Integer.reverseBytes(iReverseBytes2);
                                        }
                                        if ((iReverseBytes2 & (-2)) == -126718022) {
                                            i6 = i11 - iPosition3;
                                        } else {
                                            i11++;
                                            c2 = c3;
                                            z5 = z4;
                                        }
                                    } else {
                                        z4 = z5;
                                        i6 = -1;
                                    }
                                }
                                if (i6 == -1) {
                                    r13 = z4;
                                } else {
                                    r13 = (40 << ((byteBuffer.get((byteBuffer.position() + i6) + ((byteBuffer.get((byteBuffer.position() + i6) + 7) & 255) == 187 ? true : z4 ? 9 : 8)) >> 4) & 7)) * 16;
                                }
                                this.F = r13;
                                break;
                            case 15:
                                i7 = 512;
                                z4 = false;
                                r13 = i7;
                                this.F = r13;
                                break;
                            case 17:
                                byte[] bArr = new byte[16];
                                int iPosition4 = byteBuffer.position();
                                byteBuffer.get(bArr);
                                byteBuffer.position(iPosition4);
                                i7 = a.e(new com.google.android.exoplayer2.extractor.x(bArr, 16)).f16957c;
                                z4 = false;
                                r13 = i7;
                                this.F = r13;
                                break;
                        }
                    } else {
                        z4 = false;
                    }
                    if (this.w != null) {
                        if (!c()) {
                            return z4;
                        }
                        a(j2);
                        this.w = null;
                    }
                    jI = (((i() - this.f16961e.o) * Constants.Network.MAX_PAYLOAD_SIZE) / ((long) this.t.f17071a.z)) + this.I;
                    if (!this.G && Math.abs(jI - j2) > 200000) {
                        com.google.android.gms.auth.api.signin.internal.h hVar2 = this.r;
                        StringBuilder sb = new StringBuilder(PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE);
                        sb.append("Unexpected audio track timestamp discontinuity: expected ");
                        sb.append(jI);
                        sb.append(", got ");
                        sb.append(j2);
                        hVar2.X(new AudioSink$UnexpectedDiscontinuityException(sb.toString()));
                        this.G = true;
                    }
                    if (this.G) {
                        if (!c()) {
                            return z4;
                        }
                        long j4 = j2 - jI;
                        this.I += j4;
                        this.G = z4;
                        a(j2);
                        hVar = this.r;
                        if (hVar != null && j4 != 0) {
                            ((g0) hVar.b).u2 = true;
                        }
                    }
                    if (this.t.f17072c == 0) {
                        this.B += (long) byteBuffer.remaining();
                    } else {
                        this.C += (long) (this.F * i2);
                    }
                    this.M = byteBuffer;
                    this.N = i2;
                }
                return true;
            }
            q(j2);
            if (!this.M.hasRemaining()) {
                this.M = null;
                this.N = 0;
                return true;
            }
            long j5 = j();
            if (sVar.y != -9223372036854775807L || j5 <= 0 || SystemClock.elapsedRealtime() - sVar.y < 200) {
                return false;
            }
            LogInstrumentation.w("DefaultAudioSink", "Resetting stalled audio track");
            d();
            return true;
        }
        if (c()) {
            y yVar2 = this.s;
            y yVar3 = this.t;
            yVar2.getClass();
            if (yVar3.f17072c == yVar2.f17072c && yVar3.f17076g == yVar2.f17076g && yVar3.f17074e == yVar2.f17074e && yVar3.f17075f == yVar2.f17075f && yVar3.f17073d == yVar2.f17073d) {
                this.t = this.s;
                this.s = null;
                if (o(this.u) && this.f16968l != 3) {
                    this.u.setOffloadEndOfStream();
                    AudioTrack audioTrack2 = this.u;
                    o0 o0Var = this.t.f17071a;
                    audioTrack2.setOffloadDelayPadding(o0Var.B, o0Var.C);
                    this.b0 = true;
                }
            } else {
                p();
                if (!l()) {
                    d();
                }
            }
            a(j2);
            zN = n();
            n1 n1Var2 = this.n;
            if (!zN) {
                m();
            }
            n1Var2.b = null;
            z = this.H;
            sVar = this.f16965i;
            if (z) {
                this.I = Math.max(0L, j2);
                this.G = false;
                this.H = false;
                if (this.f16967k) {
                    t(this.y);
                }
                a(j2);
                if (this.U) {
                    this.U = true;
                    if (n()) {
                        r rVar2 = sVar.f17053f;
                        rVar2.getClass();
                        rVar2.a();
                        this.u.play();
                    }
                }
            }
            long j6 = j();
            AudioTrack audioTrack3 = sVar.f17050c;
            audioTrack3.getClass();
            playState = audioTrack3.getPlayState();
            if (sVar.f17055h) {
                if (playState == 2) {
                    sVar.p = false;
                    return false;
                }
                if (playState == 1) {
                }
            }
            z2 = sVar.p;
            boolean zB2 = sVar.b(j6);
            sVar.p = zB2;
            if (z2) {
                i3 = 2;
            } else {
                i3 = 2;
            }
            if (this.M == null) {
                if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                com.google.android.exoplayer2.util.c.e(z3);
                if (byteBuffer.hasRemaining()) {
                    yVar = this.t;
                    if (yVar.f17072c == 0) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    if (this.w != null) {
                        if (!c()) {
                            return z4;
                        }
                        a(j2);
                        this.w = null;
                    }
                    jI = (((i() - this.f16961e.o) * Constants.Network.MAX_PAYLOAD_SIZE) / ((long) this.t.f17071a.z)) + this.I;
                    if (!this.G) {
                        com.google.android.gms.auth.api.signin.internal.h hVar3 = this.r;
                        StringBuilder sb2 = new StringBuilder(PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE);
                        sb2.append("Unexpected audio track timestamp discontinuity: expected ");
                        sb2.append(jI);
                        sb2.append(", got ");
                        sb2.append(j2);
                        hVar3.X(new AudioSink$UnexpectedDiscontinuityException(sb2.toString()));
                        this.G = true;
                    }
                    if (this.G) {
                        if (!c()) {
                            return z4;
                        }
                        long j7 = j2 - jI;
                        this.I += j7;
                        this.G = z4;
                        a(j2);
                        hVar = this.r;
                        if (hVar != null) {
                            ((g0) hVar.b).u2 = true;
                        }
                    }
                    if (this.t.f17072c == 0) {
                        this.B += (long) byteBuffer.remaining();
                    } else {
                        this.C += (long) (this.F * i2);
                    }
                    this.M = byteBuffer;
                    this.N = i2;
                }
                return true;
            }
            q(j2);
            if (!this.M.hasRemaining()) {
                this.M = null;
                this.N = 0;
                return true;
            }
            long j8 = j();
            if (sVar.y != -9223372036854775807L) {
            }
            return false;
        }
        return false;
    }

    public final boolean l() {
        return n() && this.f16965i.b(j());
    }

    /* JADX WARN: Code duplicated, block: B:69:0x013b  */
    /* JADX WARN: Code duplicated, block: B:77:? A[SYNTHETIC] */
    public final void m() throws AudioSink$InitializationException {
        AudioTrack audioTrackA;
        com.google.android.exoplayer2.analytics.x xVar;
        this.f16964h.block();
        try {
            y yVar = this.t;
            yVar.getClass();
            try {
                audioTrackA = yVar.a(this.Y, this.v, this.W);
            } catch (AudioSink$InitializationException e2) {
                com.google.android.gms.auth.api.signin.internal.h hVar = this.r;
                if (hVar != null) {
                    hVar.X(e2);
                }
                throw e2;
            }
        } catch (AudioSink$InitializationException e3) {
            y yVar2 = this.t;
            if (yVar2.f17077h > 1000000) {
                y yVar3 = new y(yVar2.f17071a, yVar2.b, yVar2.f17072c, yVar2.f17073d, yVar2.f17074e, yVar2.f17075f, yVar2.f17076g, 1000000, yVar2.f17078i);
                try {
                    try {
                        audioTrackA = yVar3.a(this.Y, this.v, this.W);
                        this.t = yVar3;
                    } catch (AudioSink$InitializationException e4) {
                        com.google.android.gms.auth.api.signin.internal.h hVar2 = this.r;
                        if (hVar2 != null) {
                            hVar2.X(e4);
                        }
                        throw e4;
                    }
                } catch (AudioSink$InitializationException e5) {
                    e3.addSuppressed(e5);
                    if (this.t.f17072c == 1) {
                        throw e3;
                    }
                    this.a0 = true;
                    throw e3;
                }
            }
            if (this.t.f17072c == 1) {
                throw e3;
            }
            this.a0 = true;
            throw e3;
        }
        this.u = audioTrackA;
        if (o(audioTrackA)) {
            AudioTrack audioTrack = this.u;
            if (this.f16969m == null) {
                this.f16969m = new c0(this);
            }
            c0 c0Var = this.f16969m;
            final Handler handler = c0Var.f16954a;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new Executor() { // from class: com.google.android.exoplayer2.audio.a0
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    handler.post(runnable);
                }
            }, c0Var.b);
            if (this.f16968l != 3) {
                AudioTrack audioTrack2 = this.u;
                o0 o0Var = this.t.f17071a;
                audioTrack2.setOffloadDelayPadding(o0Var.B, o0Var.C);
            }
        }
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        if (i2 >= 31 && (xVar = this.q) != null) {
            x.a(this.u, xVar);
        }
        this.W = this.u.getAudioSessionId();
        AudioTrack audioTrack3 = this.u;
        y yVar4 = this.t;
        boolean z = yVar4.f17072c == 2;
        int i3 = yVar4.f17076g;
        int i4 = yVar4.f17073d;
        int i5 = yVar4.f17077h;
        s sVar = this.f16965i;
        sVar.f17050c = audioTrack3;
        sVar.f17051d = i4;
        sVar.f17052e = i5;
        sVar.f17053f = new r(audioTrack3);
        sVar.f17054g = audioTrack3.getSampleRate();
        sVar.f17055h = z && i2 < 23 && (i3 == 5 || i3 == 6);
        boolean zB = com.google.android.exoplayer2.util.x.B(i3);
        sVar.q = zB;
        sVar.f17056i = zB ? (((long) (i5 / i4)) * Constants.Network.MAX_PAYLOAD_SIZE) / ((long) sVar.f17054g) : -9223372036854775807L;
        sVar.s = 0L;
        sVar.t = 0L;
        sVar.u = 0L;
        sVar.p = false;
        sVar.x = -9223372036854775807L;
        sVar.y = -9223372036854775807L;
        sVar.r = 0L;
        sVar.o = 0L;
        sVar.f17057j = 1.0f;
        if (n()) {
            AudioTrack audioTrack4 = this.u;
            float f2 = this.J;
            if (i2 >= 21) {
                audioTrack4.setVolume(f2);
            } else {
                audioTrack4.setStereoVolume(f2, f2);
            }
        }
        this.X.getClass();
        this.H = true;
    }

    public final boolean n() {
        return this.u != null;
    }

    public final void p() {
        if (this.T) {
            return;
        }
        this.T = true;
        long j2 = j();
        s sVar = this.f16965i;
        sVar.z = sVar.a();
        sVar.x = SystemClock.elapsedRealtime() * 1000;
        sVar.A = j2;
        this.u.stop();
        this.A = 0;
    }

    public final void q(long j2) throws Exception {
        ByteBuffer byteBuffer;
        int length = this.K.length;
        int i2 = length;
        while (i2 >= 0) {
            if (i2 > 0) {
                byteBuffer = this.L[i2 - 1];
            } else {
                byteBuffer = this.M;
                if (byteBuffer == null) {
                    byteBuffer = k.f16997a;
                }
            }
            if (i2 == length) {
                w(byteBuffer, j2);
            } else {
                k kVar = this.K[i2];
                if (i2 > this.R) {
                    kVar.c(byteBuffer);
                }
                ByteBuffer byteBufferB = kVar.b();
                this.L[i2] = byteBufferB;
                if (byteBufferB.hasRemaining()) {
                    i2++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i2--;
            }
        }
    }

    public final void r() {
        d();
        for (k kVar : this.f16962f) {
            kVar.reset();
        }
        for (k kVar2 : this.f16963g) {
            kVar2.reset();
        }
        this.U = false;
        this.a0 = false;
    }

    public final void s(j1 j1Var, boolean z) {
        z zVarH = h();
        if (j1Var.equals(zVarH.f17079a) && z == zVarH.b) {
            return;
        }
        z zVar = new z(j1Var, z, -9223372036854775807L, -9223372036854775807L);
        if (n()) {
            this.w = zVar;
        } else {
            this.x = zVar;
        }
    }

    public final void t(j1 j1Var) {
        if (n()) {
            try {
                this.u.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(j1Var.f17874a).setPitch(j1Var.b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e2) {
                com.google.android.exoplayer2.util.b.r("DefaultAudioSink", "Failed to set playback params", e2);
            }
            j1Var = new j1(this.u.getPlaybackParams().getSpeed(), this.u.getPlaybackParams().getPitch());
            float f2 = j1Var.f17874a;
            s sVar = this.f16965i;
            sVar.f17057j = f2;
            r rVar = sVar.f17053f;
            if (rVar != null) {
                rVar.a();
            }
        }
        this.y = j1Var;
    }

    public final boolean u() {
        if (this.Y || !"audio/raw".equals(this.t.f17071a.f18089l)) {
            return false;
        }
        int i2 = this.t.f17071a.A;
        if (!this.f16959c) {
            return true;
        }
        int i3 = com.google.android.exoplayer2.util.x.f19759a;
        return (i2 == 536870912 || i2 == 805306368 || i2 == 4) ? false : true;
    }

    public final boolean v(o0 o0Var, g gVar) {
        int i2;
        int iN;
        int playbackOffloadSupport;
        int i3 = com.google.android.exoplayer2.util.x.f19759a;
        if (i3 >= 29 && (i2 = this.f16968l) != 0) {
            String str = o0Var.f18089l;
            str.getClass();
            int iC = com.google.android.exoplayer2.util.m.c(str, o0Var.f18086i);
            if (iC == 0 || (iN = com.google.android.exoplayer2.util.x.n(o0Var.y)) == 0) {
                return false;
            }
            AudioFormat audioFormatE = e(o0Var.z, iN, iC);
            AudioAttributes audioAttributesA = gVar.a();
            if (i3 >= 31) {
                playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormatE, audioAttributesA);
            } else if (AudioManager.isOffloadedPlaybackSupported(audioFormatE, audioAttributesA)) {
                playbackOffloadSupport = (i3 == 30 && com.google.android.exoplayer2.util.x.f19761d.startsWith("Pixel")) ? 2 : 1;
            } else {
                playbackOffloadSupport = 0;
            }
            if (playbackOffloadSupport != 0) {
                if (playbackOffloadSupport == 1) {
                    return ((o0Var.B != 0 || o0Var.C != 0) && (i2 == 1)) ? false : true;
                }
                if (playbackOffloadSupport == 2) {
                    return true;
                }
                kotlinx.io.a.z();
                return false;
            }
        }
        return false;
    }

    public final void w(ByteBuffer byteBuffer, long j2) throws Exception {
        ByteBuffer byteBuffer2;
        int iWrite;
        int iWrite2;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer3 = this.O;
            if (byteBuffer3 != null) {
                com.google.android.exoplayer2.util.c.e(byteBuffer3 == byteBuffer);
            } else {
                this.O = byteBuffer;
                if (com.google.android.exoplayer2.util.x.f19759a < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.P;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.P = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.P, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.Q = 0;
                }
            }
            int iRemaining2 = byteBuffer.remaining();
            int i2 = com.google.android.exoplayer2.util.x.f19759a;
            s sVar = this.f16965i;
            if (i2 < 21) {
                int iA = sVar.f17052e - ((int) (this.D - (sVar.a() * ((long) sVar.f17051d))));
                if (iA > 0) {
                    iWrite = this.u.write(this.P, this.Q, Math.min(iRemaining2, iA));
                    if (iWrite > 0) {
                        this.Q += iWrite;
                        byteBuffer.position(byteBuffer.position() + iWrite);
                    }
                } else {
                    iWrite = 0;
                }
                byteBuffer2 = byteBuffer;
            } else if (this.Y) {
                com.google.android.exoplayer2.util.c.i(j2 != -9223372036854775807L);
                AudioTrack audioTrack = this.u;
                if (i2 >= 26) {
                    byteBuffer2 = byteBuffer;
                    iWrite2 = audioTrack.write(byteBuffer2, iRemaining2, 1, 1000 * j2);
                } else {
                    byteBuffer2 = byteBuffer;
                    if (this.z == null) {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
                        this.z = byteBufferAllocate;
                        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
                        this.z.putInt(1431633921);
                    }
                    if (this.A == 0) {
                        this.z.putInt(4, iRemaining2);
                        this.z.putLong(8, j2 * 1000);
                        this.z.position(0);
                        this.A = iRemaining2;
                    }
                    int iRemaining3 = this.z.remaining();
                    if (iRemaining3 > 0) {
                        iWrite = audioTrack.write(this.z, iRemaining3, 1);
                        if (iWrite < 0) {
                            this.A = 0;
                        } else if (iWrite < iRemaining3) {
                            iWrite = 0;
                        }
                    }
                    iWrite2 = audioTrack.write(byteBuffer2, iRemaining2, 1);
                    if (iWrite2 < 0) {
                        this.A = 0;
                    } else {
                        this.A -= iWrite2;
                    }
                }
                iWrite = iWrite2;
            } else {
                byteBuffer2 = byteBuffer;
                iWrite = this.u.write(byteBuffer2, iRemaining2, 1);
            }
            this.Z = SystemClock.elapsedRealtime();
            n1 n1Var = this.o;
            if (iWrite < 0) {
                boolean z = (i2 >= 24 && iWrite == -6) || iWrite == -32;
                if (z && this.t.f17072c == 1) {
                    this.a0 = true;
                }
                AudioSink$WriteException audioSink$WriteException = new AudioSink$WriteException(iWrite, this.t.f17071a, z);
                com.google.android.gms.auth.api.signin.internal.h hVar = this.r;
                if (hVar != null) {
                    hVar.X(audioSink$WriteException);
                }
                if (audioSink$WriteException.f16930a) {
                    throw audioSink$WriteException;
                }
                n1Var.L(audioSink$WriteException);
                return;
            }
            n1Var.b = null;
            if (o(this.u)) {
                long j3 = this.E;
                if (j3 > 0) {
                    this.b0 = false;
                }
                if (this.U && this.r != null && iWrite < iRemaining2 && !this.b0) {
                    long jO = com.google.android.exoplayer2.util.x.O(((j3 - sVar.a()) * Constants.Network.MAX_PAYLOAD_SIZE) / ((long) sVar.f17054g));
                    com.google.android.exoplayer2.f0 f0Var = ((g0) this.r.b).w2;
                    if (f0Var != null && jO >= UIConstant.DOUBLE_CLICK_TIME_INTERVAL) {
                        f0Var.f17813a.G = true;
                    }
                }
            }
            int i3 = this.t.f17072c;
            if (i3 == 0) {
                this.D += (long) iWrite;
            }
            if (iWrite == iRemaining2) {
                if (i3 != 0) {
                    com.google.android.exoplayer2.util.c.i(byteBuffer2 == this.M);
                    this.E += (long) (this.F * this.N);
                }
                this.O = null;
            }
        }
    }
}
