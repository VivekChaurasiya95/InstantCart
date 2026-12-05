package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.h0;
import com.google.android.exoplayer2.extractor.j;
import com.google.android.exoplayer2.extractor.k;
import com.google.android.exoplayer2.extractor.l;
import com.google.android.exoplayer2.extractor.m;
import com.google.android.exoplayer2.extractor.p;
import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.util.x;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.mvvm.home.e1;
import java.io.EOFException;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17356a;
    public final com.bumptech.glide.util.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h0 f17357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f17358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e1 f17359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.exoplayer2.extractor.i f17360f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public l f17361g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public v f17362h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public v f17363i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f17364j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Metadata f17365k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f17366l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f17367m;
    public long n;
    public int o;
    public g p;
    public boolean q;
    public boolean r;
    public long s;

    public e(long j2) {
        this.f17356a = j2;
        this.b = new com.bumptech.glide.util.a(10);
        this.f17357c = new h0();
        this.f17358d = new p();
        this.f17366l = -9223372036854775807L;
        this.f17359e = new e1(22);
        com.google.android.exoplayer2.extractor.i iVar = new com.google.android.exoplayer2.extractor.i();
        this.f17360f = iVar;
        this.f17363i = iVar;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void a(long j2, long j3) {
        this.f17364j = 0;
        this.f17366l = -9223372036854775807L;
        this.f17367m = 0L;
        this.o = 0;
        this.s = j3;
        g gVar = this.p;
        if (!(gVar instanceof b) || ((b) gVar).a(j3)) {
            return;
        }
        this.r = true;
        this.f17363i = this.f17360f;
    }

    public final a b(k kVar, boolean z) {
        com.bumptech.glide.util.a aVar = this.b;
        kVar.n(0, aVar.f15602a, 4);
        aVar.A(0);
        int iD = aVar.d();
        h0 h0Var = this.f17357c;
        h0Var.a(iD);
        return new a(kVar.getLength(), kVar.getPosition(), h0Var.f16981e, h0Var.b, z);
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final boolean c(k kVar) {
        return g(kVar, true);
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void d(l lVar) {
        this.f17361g = lVar;
        v vVarY = lVar.y(0, 1);
        this.f17362h = vVarY;
        this.f17363i = vVarY;
        this.f17361g.x();
    }

    public final boolean e(k kVar) {
        g gVar = this.p;
        if (gVar != null) {
            long jG = gVar.g();
            if (jG == -1 || kVar.p() <= jG - 4) {
            }
            return true;
        }
        try {
            return !kVar.i(this.b.f15602a, 0, 4, true);
        } catch (EOFException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0256  */
    /* JADX WARN: Code duplicated, block: B:105:0x025c  */
    /* JADX WARN: Code duplicated, block: B:109:0x0268  */
    /* JADX WARN: Code duplicated, block: B:111:0x026e  */
    /* JADX WARN: Code duplicated, block: B:113:0x0274  */
    /* JADX WARN: Code duplicated, block: B:117:0x028e A[EDGE_INSN: B:117:0x028e->B:118:0x0293 BREAK  A[LOOP:1: B:110:0x026c->B:116:0x028b]] */
    /* JADX WARN: Code duplicated, block: B:11:0x0046 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x02a7 A[LOOP:2: B:119:0x02a5->B:120:0x02a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:122:0x02cb A[LOOP:0: B:104:0x025a->B:122:0x02cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:123:0x02ce A[EDGE_INSN: B:123:0x02ce->B:124:0x02d0 BREAK  A[LOOP:0: B:104:0x025a->B:122:0x02cb]] */
    /* JADX WARN: Code duplicated, block: B:126:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:127:0x02df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:129:0x02e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:12:0x0048  */
    /* JADX WARN: Code duplicated, block: B:131:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:133:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:134:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:136:0x0330  */
    /* JADX WARN: Code duplicated, block: B:138:0x033e  */
    /* JADX WARN: Code duplicated, block: B:13:0x004a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x0347  */
    /* JADX WARN: Code duplicated, block: B:143:0x0353  */
    /* JADX WARN: Code duplicated, block: B:146:0x0361  */
    /* JADX WARN: Code duplicated, block: B:15:0x004d  */
    /* JADX WARN: Code duplicated, block: B:165:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:168:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:171:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:172:0x0400  */
    /* JADX WARN: Code duplicated, block: B:175:0x0408  */
    /* JADX WARN: Code duplicated, block: B:185:0x02ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x0262 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x0280 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x028e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x028b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x0060  */
    /* JADX WARN: Code duplicated, block: B:190:0x028b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x006c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0072  */
    /* JADX WARN: Code duplicated, block: B:26:0x007b  */
    /* JADX WARN: Code duplicated, block: B:27:0x007d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0088  */
    /* JADX WARN: Code duplicated, block: B:64:0x0161 A[PHI: r8 r33
  0x0161: PHI (r8v8 com.google.android.exoplayer2.audio.h0) = 
  (r8v6 com.google.android.exoplayer2.audio.h0)
  (r8v6 com.google.android.exoplayer2.audio.h0)
  (r8v6 com.google.android.exoplayer2.audio.h0)
  (r8v11 com.google.android.exoplayer2.audio.h0)
 binds: [B:95:0x0237, B:97:0x023d, B:99:0x0242, B:63:0x015c] A[DONT_GENERATE, DONT_INLINE]
  0x0161: PHI (r33v10 com.google.android.exoplayer2.extractor.mp3.g) = 
  (r33v1 com.google.android.exoplayer2.extractor.mp3.g)
  (r33v1 com.google.android.exoplayer2.extractor.mp3.g)
  (r33v1 com.google.android.exoplayer2.extractor.mp3.g)
  (r33v14 com.google.android.exoplayer2.extractor.mp3.g)
 binds: [B:95:0x0237, B:97:0x023d, B:99:0x0242, B:63:0x015c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x018c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0203  */
    /* JADX WARN: Code duplicated, block: B:85:0x0207  */
    /* JADX WARN: Code duplicated, block: B:92:0x022c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x022e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0239  */
    /* JADX WARN: Code duplicated, block: B:9:0x0025  */
    @Override // com.google.android.exoplayer2.extractor.j
    public final int f(k kVar, m mVar) throws Throwable {
        h0 h0Var;
        int i2;
        int i3;
        long j2;
        g gVar;
        com.bumptech.glide.util.a aVar;
        Throwable th;
        long j3;
        long j4;
        long j5;
        int iA;
        int i4;
        int iD;
        com.bumptech.glide.util.a aVar2;
        int i5;
        int i6;
        int i7;
        int iD2;
        p pVar;
        com.google.android.exoplayer2.extractor.g gVar2;
        int iD3;
        g gVarB;
        int i8;
        int i9;
        int iT;
        Metadata metadata;
        long j6;
        c cVar;
        g gVarB2;
        Metadata.Entry[] entryArr;
        int length;
        int i10;
        Metadata.Entry entry;
        MlltFrame mlltFrame;
        int[] iArr;
        long jD;
        int length2;
        long[] jArr;
        long[] jArr2;
        long j7;
        long j8;
        int i11;
        Metadata.Entry[] entryArr2;
        int length3;
        int i12;
        Metadata.Entry entry2;
        TextInformationFrame textInformationFrame;
        int iQ;
        e eVar = this;
        k kVar2 = kVar;
        com.google.android.exoplayer2.util.c.j(eVar.f17362h);
        int i13 = x.f19759a;
        int i14 = eVar.f17364j;
        h0 h0Var2 = eVar.f17357c;
        if (i14 == 0) {
            try {
                eVar.g(kVar2, false);
                gVar = eVar.p;
                aVar = eVar.b;
                if (gVar == null) {
                    aVar2 = new com.bumptech.glide.util.a(h0Var2.b);
                    byte[] bArr = aVar2.f15602a;
                    j2 = Constants.Network.MAX_PAYLOAD_SIZE;
                    ((com.google.android.exoplayer2.extractor.g) kVar2).i(bArr, 0, h0Var2.b, false);
                    i5 = h0Var2.f16978a & 1;
                    i6 = h0Var2.f16980d;
                    i7 = 21;
                    th = null;
                    if (i5 != 0) {
                        if (i6 != 1) {
                            i7 = 36;
                        }
                    } else if (i6 == 1) {
                        i7 = 13;
                    }
                    j3 = 0;
                    if (aVar2.f15603c >= i7 + 4) {
                        aVar2.A(i7);
                        iD2 = aVar2.d();
                        if (iD2 != 1483304551 && iD2 != 1231971951) {
                            if (aVar2.f15603c >= 40) {
                                aVar2.A(36);
                                if (aVar2.d() == 1447187017) {
                                    iD2 = 1447187017;
                                } else {
                                    iD2 = 0;
                                }
                            } else {
                                iD2 = 0;
                            }
                        }
                    } else if (aVar2.f15603c >= 40) {
                        aVar2.A(36);
                        if (aVar2.d() == 1447187017) {
                            iD2 = 1447187017;
                        } else {
                            iD2 = 0;
                        }
                    } else {
                        iD2 = 0;
                    }
                    pVar = eVar.f17358d;
                    if (iD2 != 1483304551 || iD2 == 1231971951) {
                        h0Var = h0Var2;
                        gVar2 = (com.google.android.exoplayer2.extractor.g) kVar;
                        long j9 = gVar2.f17290c;
                        long j10 = gVar2.f17291d;
                        int i15 = h0Var.f16982f;
                        int i16 = h0Var.f16979c;
                        iD3 = aVar2.d();
                        if ((iD3 & 1) == 1 || (iT = aVar2.t()) == 0) {
                            gVarB = null;
                        } else {
                            long J = x.J(iT, ((long) i15) * Constants.Network.MAX_PAYLOAD_SIZE, i16);
                            if ((iD3 & 6) != 6) {
                                gVarB = new i(j10, h0Var.b, J, -1L, null);
                            } else {
                                long jR = aVar2.r();
                                long[] jArr3 = new long[100];
                                for (int i17 = 0; i17 < 100; i17++) {
                                    jArr3[i17] = aVar2.q();
                                }
                                if (j9 != -1) {
                                    long j11 = j10 + jR;
                                    if (j9 != j11) {
                                        StringBuilder sb = new StringBuilder(67);
                                        sb.append("XING data size mismatch: ");
                                        sb.append(j9);
                                        sb.append(", ");
                                        sb.append(j11);
                                        LogInstrumentation.w("XingSeeker", sb.toString());
                                    }
                                }
                                gVarB = new i(j10, h0Var.b, J, jR, jArr3);
                            }
                        }
                        if (gVarB != null && (pVar.f17522a == -1 || pVar.b == -1)) {
                            gVar2.f17293f = 0;
                            gVar2.b(i7 + 141, false);
                            gVar2.i(aVar.f15602a, 0, 3, false);
                            aVar.A(0);
                            int iS = aVar.s();
                            i8 = iS >> 12;
                            i9 = iS & 4095;
                            if (i8 <= 0 || i9 > 0) {
                                pVar.f17522a = i8;
                                pVar.b = i9;
                            }
                        }
                        gVar2.w(h0Var.b);
                        if (gVarB == null && !gVarB.h() && iD2 == 1231971951) {
                            eVar = this;
                            kVar2 = kVar;
                            gVarB = eVar.b(kVar2, false);
                        } else {
                            eVar = this;
                            kVar2 = kVar;
                        }
                    } else if (iD2 == 1447187017) {
                        com.google.android.exoplayer2.extractor.g gVar3 = (com.google.android.exoplayer2.extractor.g) kVar2;
                        long j12 = gVar3.f17290c;
                        long j13 = gVar3.f17291d;
                        aVar2.B(10);
                        int iD4 = aVar2.d();
                        if (iD4 > 0) {
                            int i18 = h0Var2.f16979c;
                            long J2 = x.J(iD4, ((long) (i18 >= 32000 ? 1152 : 576)) * Constants.Network.MAX_PAYLOAD_SIZE, i18);
                            int iV = aVar2.v();
                            int iV2 = aVar2.v();
                            int iV3 = aVar2.v();
                            aVar2.B(2);
                            h0Var = h0Var2;
                            int i19 = iV3;
                            long j14 = j13 + ((long) h0Var.b);
                            long[] jArr4 = new long[iV];
                            long[] jArr5 = new long[iV];
                            long j15 = j13;
                            int i20 = 0;
                            while (true) {
                                if (i20 >= iV) {
                                    if (j12 != -1 && j12 != j15) {
                                        StringBuilder sb2 = new StringBuilder(67);
                                        sb2.append("VBRI data size mismatch: ");
                                        sb2.append(j12);
                                        sb2.append(", ");
                                        sb2.append(j15);
                                        LogInstrumentation.w("VbriSeeker", sb2.toString());
                                    }
                                    gVarB = new h(jArr4, jArr5, J2, j15);
                                    break;
                                }
                                jArr4[i20] = (((long) i20) * J2) / ((long) iV);
                                jArr5[i20] = Math.max(j15, j14);
                                int i21 = i19;
                                if (i21 == 1) {
                                    iQ = aVar2.q();
                                } else if (i21 == 2) {
                                    iQ = aVar2.v();
                                } else if (i21 == 3) {
                                    iQ = aVar2.s();
                                } else {
                                    if (i21 != 4) {
                                        gVarB = null;
                                        break;
                                    }
                                    iQ = aVar2.t();
                                }
                                i19 = i21;
                                j15 += (long) (iQ * iV2);
                                i20++;
                            }
                        } else {
                            gVarB = null;
                            h0Var = h0Var2;
                        }
                        gVar3.w(h0Var.b);
                        eVar = this;
                        kVar2 = kVar;
                    } else {
                        h0Var = h0Var2;
                        ((com.google.android.exoplayer2.extractor.g) kVar).f17293f = 0;
                        eVar = this;
                        kVar2 = kVar;
                        gVarB = null;
                    }
                    metadata = eVar.f17365k;
                    com.google.android.exoplayer2.extractor.g gVar4 = (com.google.android.exoplayer2.extractor.g) kVar2;
                    j6 = gVar4.f17291d;
                    if (metadata != null) {
                        cVar = null;
                        break;
                    }
                    entryArr = metadata.f17953a;
                    length = entryArr.length;
                    i10 = 0;
                    while (true) {
                        if (i10 < length) {
                            cVar = null;
                            break;
                        }
                        entry = entryArr[i10];
                        if (entry instanceof MlltFrame) {
                            mlltFrame = (MlltFrame) entry;
                            iArr = mlltFrame.f18005e;
                            if (metadata != null) {
                                jD = -9223372036854775807L;
                                break;
                            }
                            entryArr2 = metadata.f17953a;
                            length3 = entryArr2.length;
                            i12 = 0;
                            while (true) {
                                if (i12 < length3) {
                                    jD = -9223372036854775807L;
                                    break;
                                }
                                entry2 = entryArr2[i12];
                                if (entry2 instanceof TextInformationFrame) {
                                    textInformationFrame = (TextInformationFrame) entry2;
                                    if (textInformationFrame.f18000a.equals("TLEN")) {
                                        jD = x.D(Long.parseLong(textInformationFrame.f18008c));
                                        break;
                                    }
                                }
                                i12++;
                            }
                            length2 = iArr.length;
                            int i22 = length2 + 1;
                            jArr = new long[i22];
                            jArr2 = new long[i22];
                            jArr[0] = j6;
                            jArr2[0] = 0;
                            j7 = j6;
                            j8 = 0;
                            i11 = 1;
                            while (i11 <= length2) {
                                int i23 = i11 - 1;
                                int i24 = i11;
                                j7 += (long) (mlltFrame.f18003c + iArr[i23]);
                                j8 += (long) (mlltFrame.f18004d + mlltFrame.f18006f[i23]);
                                jArr[i24] = j7;
                                jArr2[i24] = j8;
                                i11 = i24 + 1;
                            }
                            cVar = new c(jD, jArr, jArr2);
                            break;
                        }
                        i10++;
                    }
                    if (eVar.q) {
                        gVarB2 = new f(-9223372036854775807L);
                    } else {
                        if (cVar != null) {
                            gVarB = cVar;
                        } else if (gVarB == null) {
                            gVarB = null;
                        }
                        if (gVarB != null) {
                            gVarB.h();
                            gVarB2 = gVarB;
                        } else {
                            gVarB2 = eVar.b(kVar2, false);
                        }
                    }
                    eVar.p = gVarB2;
                    eVar.f17361g.v(gVarB2);
                    v vVar = eVar.f17363i;
                    n0 n0Var = new n0();
                    n0Var.f18067k = (String) h0Var.f16983g;
                    n0Var.f18068l = 4096;
                    n0Var.x = h0Var.f16980d;
                    n0Var.y = h0Var.f16979c;
                    n0Var.A = pVar.f17522a;
                    n0Var.B = pVar.b;
                    n0Var.f18065i = eVar.f17365k;
                    vVar.b(new o0(n0Var));
                    eVar.n = gVar4.f17291d;
                } else {
                    h0Var = h0Var2;
                    th = null;
                    j2 = Constants.Network.MAX_PAYLOAD_SIZE;
                    j3 = 0;
                    j4 = eVar.n;
                    if (j4 != 0) {
                        j5 = ((com.google.android.exoplayer2.extractor.g) kVar2).f17291d;
                        if (j5 < j4) {
                            ((com.google.android.exoplayer2.extractor.g) kVar2).w((int) (j4 - j5));
                        }
                    }
                }
                if (eVar.o == 0) {
                    ((com.google.android.exoplayer2.extractor.g) kVar2).f17293f = 0;
                    if (e(kVar)) {
                        i2 = -1;
                        i3 = -1;
                    } else {
                        aVar.A(0);
                        iD = aVar.d();
                        if (((-128000) & iD) == (((long) eVar.f17364j) & (-128000)) || com.google.android.exoplayer2.audio.c.b(iD) == -1) {
                            ((com.google.android.exoplayer2.extractor.g) kVar2).w(1);
                            eVar.f17364j = 0;
                        } else {
                            h0Var.a(iD);
                            if (eVar.f17366l == -9223372036854775807L) {
                                eVar.f17366l = eVar.p.b(((com.google.android.exoplayer2.extractor.g) kVar2).f17291d);
                                long j16 = eVar.f17356a;
                                if (j16 != -9223372036854775807L) {
                                    eVar.f17366l = (j16 - eVar.p.b(j3)) + eVar.f17366l;
                                }
                            }
                            eVar.o = h0Var.b;
                            g gVar5 = eVar.p;
                            if (gVar5 instanceof b) {
                                b bVar = (b) gVar5;
                                if (!bVar.a((((eVar.f17367m + ((long) h0Var.f16982f)) * j2) / ((long) h0Var.f16979c)) + eVar.f17366l)) {
                                    throw th;
                                }
                                if (eVar.r && bVar.a(eVar.s)) {
                                    eVar.r = false;
                                    eVar.f17363i = eVar.f17362h;
                                }
                            }
                            iA = eVar.f17363i.a(kVar2, eVar.o, true);
                            if (iA == -1) {
                                i2 = -1;
                                i3 = -1;
                            } else {
                                i4 = eVar.o - iA;
                                eVar.o = i4;
                                if (i4 <= 0) {
                                    eVar.f17363i.e(((eVar.f17367m * j2) / ((long) h0Var.f16979c)) + eVar.f17366l, 1, h0Var.b, 0, null);
                                    eVar.f17367m += (long) h0Var.f16982f;
                                    eVar.o = 0;
                                    i3 = 0;
                                    i2 = -1;
                                }
                            }
                        }
                        i2 = -1;
                        i3 = 0;
                    }
                } else {
                    iA = eVar.f17363i.a(kVar2, eVar.o, true);
                    if (iA == -1) {
                        i2 = -1;
                        i3 = -1;
                    } else {
                        i4 = eVar.o - iA;
                        eVar.o = i4;
                        if (i4 <= 0) {
                            i2 = -1;
                            i3 = 0;
                        } else {
                            eVar.f17363i.e(((eVar.f17367m * j2) / ((long) h0Var.f16979c)) + eVar.f17366l, 1, h0Var.b, 0, null);
                            eVar.f17367m += (long) h0Var.f16982f;
                            eVar.o = 0;
                            i3 = 0;
                            i2 = -1;
                        }
                    }
                }
            } catch (EOFException unused) {
                h0Var = h0Var2;
                i2 = -1;
                i3 = -1;
                j2 = Constants.Network.MAX_PAYLOAD_SIZE;
            }
        } else {
            gVar = eVar.p;
            aVar = eVar.b;
            if (gVar == null) {
                aVar2 = new com.bumptech.glide.util.a(h0Var2.b);
                byte[] bArr2 = aVar2.f15602a;
                j2 = Constants.Network.MAX_PAYLOAD_SIZE;
                ((com.google.android.exoplayer2.extractor.g) kVar2).i(bArr2, 0, h0Var2.b, false);
                i5 = h0Var2.f16978a & 1;
                i6 = h0Var2.f16980d;
                i7 = 21;
                th = null;
                if (i5 != 0) {
                    if (i6 != 1) {
                        i7 = 36;
                    }
                } else if (i6 == 1) {
                    i7 = 13;
                }
                j3 = 0;
                if (aVar2.f15603c >= i7 + 4) {
                    aVar2.A(i7);
                    iD2 = aVar2.d();
                    if (iD2 != 1483304551) {
                        if (aVar2.f15603c >= 40) {
                            aVar2.A(36);
                            if (aVar2.d() == 1447187017) {
                                iD2 = 1447187017;
                            } else {
                                iD2 = 0;
                            }
                        } else {
                            iD2 = 0;
                        }
                    }
                } else if (aVar2.f15603c >= 40) {
                    aVar2.A(36);
                    if (aVar2.d() == 1447187017) {
                        iD2 = 1447187017;
                    } else {
                        iD2 = 0;
                    }
                } else {
                    iD2 = 0;
                }
                pVar = eVar.f17358d;
                if (iD2 != 1483304551) {
                    h0Var = h0Var2;
                    gVar2 = (com.google.android.exoplayer2.extractor.g) kVar;
                    long j17 = gVar2.f17290c;
                    long j18 = gVar2.f17291d;
                    int i110 = h0Var.f16982f;
                    int i111 = h0Var.f16979c;
                    iD3 = aVar2.d();
                    if ((iD3 & 1) == 1) {
                        gVarB = null;
                    } else {
                        gVarB = null;
                    }
                    if (gVarB != null) {
                        gVar2.f17293f = 0;
                        gVar2.b(i7 + 141, false);
                        gVar2.i(aVar.f15602a, 0, 3, false);
                        aVar.A(0);
                        int iS2 = aVar.s();
                        i8 = iS2 >> 12;
                        i9 = iS2 & 4095;
                        if (i8 <= 0) {
                            pVar.f17522a = i8;
                            pVar.b = i9;
                        } else {
                            pVar.f17522a = i8;
                            pVar.b = i9;
                        }
                    }
                    gVar2.w(h0Var.b);
                    if (gVarB == null) {
                        eVar = this;
                        kVar2 = kVar;
                    } else {
                        eVar = this;
                        kVar2 = kVar;
                    }
                } else {
                    h0Var = h0Var2;
                    gVar2 = (com.google.android.exoplayer2.extractor.g) kVar;
                    long j19 = gVar2.f17290c;
                    long j110 = gVar2.f17291d;
                    int i112 = h0Var.f16982f;
                    int i113 = h0Var.f16979c;
                    iD3 = aVar2.d();
                    if ((iD3 & 1) == 1) {
                        gVarB = null;
                    } else {
                        gVarB = null;
                    }
                    if (gVarB != null) {
                        gVar2.f17293f = 0;
                        gVar2.b(i7 + 141, false);
                        gVar2.i(aVar.f15602a, 0, 3, false);
                        aVar.A(0);
                        int iS3 = aVar.s();
                        i8 = iS3 >> 12;
                        i9 = iS3 & 4095;
                        if (i8 <= 0) {
                            pVar.f17522a = i8;
                            pVar.b = i9;
                        } else {
                            pVar.f17522a = i8;
                            pVar.b = i9;
                        }
                    }
                    gVar2.w(h0Var.b);
                    if (gVarB == null) {
                        eVar = this;
                        kVar2 = kVar;
                    } else {
                        eVar = this;
                        kVar2 = kVar;
                    }
                }
                metadata = eVar.f17365k;
                com.google.android.exoplayer2.extractor.g gVar6 = (com.google.android.exoplayer2.extractor.g) kVar2;
                j6 = gVar6.f17291d;
                if (metadata != null) {
                    cVar = null;
                    break;
                }
                entryArr = metadata.f17953a;
                length = entryArr.length;
                i10 = 0;
                while (true) {
                    if (i10 < length) {
                        cVar = null;
                        break;
                    }
                    entry = entryArr[i10];
                    if (entry instanceof MlltFrame) {
                        mlltFrame = (MlltFrame) entry;
                        iArr = mlltFrame.f18005e;
                        if (metadata != null) {
                            jD = -9223372036854775807L;
                            break;
                        }
                        entryArr2 = metadata.f17953a;
                        length3 = entryArr2.length;
                        i12 = 0;
                        while (true) {
                            if (i12 < length3) {
                                jD = -9223372036854775807L;
                                break;
                            }
                            entry2 = entryArr2[i12];
                            if (entry2 instanceof TextInformationFrame) {
                                textInformationFrame = (TextInformationFrame) entry2;
                                if (textInformationFrame.f18000a.equals("TLEN")) {
                                    jD = x.D(Long.parseLong(textInformationFrame.f18008c));
                                    break;
                                }
                            }
                            i12++;
                        }
                        length2 = iArr.length;
                        int i25 = length2 + 1;
                        jArr = new long[i25];
                        jArr2 = new long[i25];
                        jArr[0] = j6;
                        jArr2[0] = 0;
                        j7 = j6;
                        j8 = 0;
                        i11 = 1;
                        while (i11 <= length2) {
                            int i26 = i11 - 1;
                            int i27 = i11;
                            j7 += (long) (mlltFrame.f18003c + iArr[i26]);
                            j8 += (long) (mlltFrame.f18004d + mlltFrame.f18006f[i26]);
                            jArr[i27] = j7;
                            jArr2[i27] = j8;
                            i11 = i27 + 1;
                        }
                        cVar = new c(jD, jArr, jArr2);
                        break;
                    }
                    i10++;
                }
                if (eVar.q) {
                    gVarB2 = new f(-9223372036854775807L);
                } else {
                    if (cVar != null) {
                        gVarB = cVar;
                    } else if (gVarB == null) {
                        gVarB = null;
                    }
                    if (gVarB != null) {
                        gVarB.h();
                        gVarB2 = gVarB;
                    } else {
                        gVarB2 = eVar.b(kVar2, false);
                    }
                }
                eVar.p = gVarB2;
                eVar.f17361g.v(gVarB2);
                v vVar2 = eVar.f17363i;
                n0 n0Var2 = new n0();
                n0Var2.f18067k = (String) h0Var.f16983g;
                n0Var2.f18068l = 4096;
                n0Var2.x = h0Var.f16980d;
                n0Var2.y = h0Var.f16979c;
                n0Var2.A = pVar.f17522a;
                n0Var2.B = pVar.b;
                n0Var2.f18065i = eVar.f17365k;
                vVar2.b(new o0(n0Var2));
                eVar.n = gVar6.f17291d;
            } else {
                h0Var = h0Var2;
                th = null;
                j2 = Constants.Network.MAX_PAYLOAD_SIZE;
                j3 = 0;
                j4 = eVar.n;
                if (j4 != 0) {
                    j5 = ((com.google.android.exoplayer2.extractor.g) kVar2).f17291d;
                    if (j5 < j4) {
                        ((com.google.android.exoplayer2.extractor.g) kVar2).w((int) (j4 - j5));
                    }
                }
            }
            if (eVar.o == 0) {
                ((com.google.android.exoplayer2.extractor.g) kVar2).f17293f = 0;
                if (e(kVar)) {
                    i2 = -1;
                    i3 = -1;
                } else {
                    aVar.A(0);
                    iD = aVar.d();
                    if (((-128000) & iD) == (((long) eVar.f17364j) & (-128000))) {
                    }
                    ((com.google.android.exoplayer2.extractor.g) kVar2).w(1);
                    eVar.f17364j = 0;
                    i2 = -1;
                    i3 = 0;
                }
            } else {
                iA = eVar.f17363i.a(kVar2, eVar.o, true);
                if (iA == -1) {
                    i2 = -1;
                    i3 = -1;
                } else {
                    i4 = eVar.o - iA;
                    eVar.o = i4;
                    if (i4 <= 0) {
                        i2 = -1;
                        i3 = 0;
                    } else {
                        eVar.f17363i.e(((eVar.f17367m * j2) / ((long) h0Var.f16979c)) + eVar.f17366l, 1, h0Var.b, 0, null);
                        eVar.f17367m += (long) h0Var.f16982f;
                        eVar.o = 0;
                        i3 = 0;
                        i2 = -1;
                    }
                }
            }
        }
        if (i3 == i2) {
            g gVar7 = eVar.p;
            if (gVar7 instanceof b) {
                if (gVar7.i() != ((eVar.f17367m * j2) / ((long) h0Var.f16979c)) + eVar.f17366l) {
                    g gVar8 = eVar.p;
                    ((b) gVar8).getClass();
                    eVar.f17361g.v(gVar8);
                }
            }
        }
        return i3;
    }

    public final boolean g(k kVar, boolean z) throws ParserException, EOFException {
        int iP;
        int i2;
        int iB;
        int i3 = z ? MessageValidator.MAX_MESSAGE_LEN : 131072;
        kVar.l();
        if (kVar.getPosition() == 0) {
            com.bumptech.glide.util.a aVar = (com.bumptech.glide.util.a) this.f17359e.f57568a;
            Metadata metadataH0 = null;
            int i4 = 0;
            while (true) {
                try {
                    kVar.n(0, aVar.f15602a, 10);
                    aVar.A(0);
                    if (aVar.s() != 4801587) {
                        break;
                    }
                    aVar.B(3);
                    int iP2 = aVar.p();
                    int i5 = iP2 + 10;
                    if (metadataH0 == null) {
                        byte[] bArr = new byte[i5];
                        System.arraycopy(aVar.f15602a, 0, bArr, 0, 10);
                        kVar.n(10, bArr, iP2);
                        metadataH0 = new com.google.android.exoplayer2.metadata.id3.b(null).h0(i5, bArr);
                    } else {
                        kVar.r(iP2);
                    }
                    i4 += i5;
                } catch (EOFException unused) {
                }
            }
            kVar.l();
            kVar.r(i4);
            this.f17365k = metadataH0;
            if (metadataH0 != null) {
                this.f17358d.b(metadataH0);
            }
            iP = (int) kVar.p();
            if (!z) {
                kVar.w(iP);
            }
            i2 = 0;
        } else {
            iP = 0;
            i2 = 0;
        }
        int i6 = i2;
        int i7 = i6;
        while (true) {
            if (e(kVar)) {
                if (i6 > 0) {
                    break;
                }
                kotlinx.io.a.o();
                return false;
            }
            com.bumptech.glide.util.a aVar2 = this.b;
            aVar2.A(0);
            int iD = aVar2.d();
            if ((i2 == 0 || ((-128000) & iD) == (((long) i2) & (-128000))) && (iB = com.google.android.exoplayer2.audio.c.b(iD)) != -1) {
                i6++;
                if (i6 != 1) {
                    if (i6 == 4) {
                        break;
                    }
                } else {
                    this.f17357c.a(iD);
                    i2 = iD;
                }
                kVar.r(iB - 4);
            } else {
                int i8 = i7 + 1;
                if (i7 == i3) {
                    if (z) {
                        return false;
                    }
                    throw ParserException.a("Searched too many bytes.", null);
                }
                if (z) {
                    kVar.l();
                    kVar.r(iP + i8);
                } else {
                    kVar.w(1);
                }
                i6 = 0;
                i7 = i8;
                i2 = 0;
            }
        }
        if (z) {
            kVar.w(iP + i7);
        } else {
            kVar.l();
        }
        this.f17364j = i2;
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void release() {
    }

    public e(int i2) {
        this(-9223372036854775807L);
    }
}
