package com.google.android.exoplayer2.extractor.mp4;

import android.util.Pair;
import androidx.appcompat.widget.a1;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.t;
import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.extractor.w;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.metadata.mp4.SlowMotionData;
import com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.util.x;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements com.google.android.exoplayer2.extractor.j, com.google.android.exoplayer2.extractor.s {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17428i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f17429j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17430k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.bumptech.glide.util.a f17431l;
    public int n;
    public int o;
    public int p;
    public com.google.android.exoplayer2.extractor.l q;
    public k[] r;
    public long[][] s;
    public int t;
    public long u;
    public int v;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17427h = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f17425f = new n();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f17426g = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17423d = new com.bumptech.glide.util.a(16);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayDeque f17424e = new ArrayDeque();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17421a = new com.bumptech.glide.util.a(com.google.android.exoplayer2.util.b.f19695a);
    public final com.bumptech.glide.util.a b = new com.bumptech.glide.util.a(4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17422c = new com.bumptech.glide.util.a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f17432m = -1;

    public l(int i2) {
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void a(long j2, long j3) {
        this.f17424e.clear();
        this.f17430k = 0;
        this.f17432m = -1;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        if (j2 == 0) {
            if (this.f17427h != 3) {
                this.f17427h = 0;
                this.f17430k = 0;
                return;
            } else {
                n nVar = this.f17425f;
                nVar.f17436a.clear();
                nVar.b = 0;
                this.f17426g.clear();
                return;
            }
        }
        k[] kVarArr = this.r;
        if (kVarArr != null) {
            for (k kVar : kVarArr) {
                s sVar = kVar.b;
                int iE = x.e(sVar.f17469f, j3, false);
                while (true) {
                    if (iE < 0) {
                        iE = -1;
                        break;
                    } else if ((sVar.f17470g[iE] & 1) != 0) {
                        break;
                    } else {
                        iE--;
                    }
                }
                if (iE == -1) {
                    iE = sVar.a(j3);
                }
                kVar.f17420e = iE;
                w wVar = kVar.f17419d;
                if (wVar != null) {
                    wVar.b = false;
                    wVar.f17775c = 0;
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final boolean c(com.google.android.exoplayer2.extractor.k kVar) {
        return o.a(kVar, false, false);
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void d(com.google.android.exoplayer2.extractor.l lVar) {
        this.q = lVar;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x0079  */
    /* JADX WARN: Code duplicated, block: B:38:0x008e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0097 A[LOOP:2: B:37:0x008c->B:41:0x0097, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x009d  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c1 A[LOOP:3: B:51:0x00b7->B:55:0x00c1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e3 A[EDGE_INSN: B:73:0x00e3->B:65:0x00e3 BREAK  A[LOOP:1: B:32:0x0070->B:64:0x00de], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00bf A[EDGE_INSN: B:81:0x00bf->B:54:0x00bf BREAK  A[LOOP:3: B:51:0x00b7->B:55:0x00c1], SYNTHETIC] */
    @Override // com.google.android.exoplayer2.extractor.s
    public final com.google.android.exoplayer2.extractor.r e(long j2) {
        long j3;
        long j4;
        long j5;
        int i2;
        long jMin;
        k[] kVarArr;
        int i3;
        s sVar;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int iE;
        int iA;
        int iE2;
        int iA2;
        k[] kVarArr2 = this.r;
        kVarArr2.getClass();
        int length = kVarArr2.length;
        t tVar = t.f17534c;
        if (length == 0) {
            return new com.google.android.exoplayer2.extractor.r(tVar, tVar);
        }
        int i4 = this.t;
        boolean z = false;
        int i5 = -1;
        long jMin2 = -1;
        if (i4 != -1) {
            s sVar2 = this.r[i4].b;
            long[] jArr3 = sVar2.f17469f;
            int iE3 = x.e(jArr3, j2, false);
            while (true) {
                if (iE3 < 0) {
                    iE3 = -1;
                    break;
                }
                if ((sVar2.f17470g[iE3] & 1) != 0) {
                    break;
                }
                iE3--;
            }
            if (iE3 == -1) {
                iE3 = sVar2.a(j2);
            }
            long[] jArr4 = sVar2.f17466c;
            if (iE3 == -1) {
                return new com.google.android.exoplayer2.extractor.r(tVar, tVar);
            }
            j4 = jArr3[iE3];
            j3 = jArr4[iE3];
            if (j4 < j2 && iE3 < sVar2.b - 1 && (iA2 = sVar2.a(j2)) != -1 && iA2 != iE3) {
                j5 = jArr3[iA2];
                jMin2 = jArr4[iA2];
            }
            i2 = 0;
            jMin = j3;
            while (true) {
                kVarArr = this.r;
                if (i2 < kVarArr.length) {
                    break;
                }
                if (i2 != this.t) {
                    sVar = kVarArr[i2].b;
                    jArr = sVar.f17466c;
                    iArr = sVar.f17470g;
                    jArr2 = sVar.f17469f;
                    iE = x.e(jArr2, j4, z);
                    while (true) {
                        if (iE >= 0) {
                            iA = i5;
                            break;
                        }
                        if ((iArr[iE] & 1) != 0) {
                            iA = iE;
                            break;
                        }
                        iE--;
                    }
                    if (iA == i5) {
                        iA = sVar.a(j4);
                    }
                    if (iA == i5) {
                        jMin = Math.min(jArr[iA], jMin);
                    }
                    if (j5 != -9223372036854775807L) {
                        iE2 = x.e(jArr2, j5, false);
                        while (true) {
                            if (iE2 >= 0) {
                                iE2 = -1;
                                break;
                            }
                            if ((iArr[iE2] & 1) != 0) {
                                break;
                            }
                            iE2--;
                        }
                        i3 = -1;
                        if (iE2 == -1) {
                            iE2 = sVar.a(j5);
                        }
                        if (iE2 == -1) {
                            jMin2 = Math.min(jArr[iE2], jMin2);
                        }
                    } else {
                        i3 = -1;
                    }
                } else {
                    i3 = i5;
                }
                i2++;
                i5 = i3;
                z = false;
            }
            t tVar2 = new t(j4, jMin);
            return j5 == -9223372036854775807L ? new com.google.android.exoplayer2.extractor.r(tVar2, tVar2) : new com.google.android.exoplayer2.extractor.r(tVar2, new t(j5, jMin2));
        }
        j3 = Long.MAX_VALUE;
        j4 = j2;
        j5 = -9223372036854775807L;
        i2 = 0;
        jMin = j3;
        while (true) {
            kVarArr = this.r;
            if (i2 < kVarArr.length) {
                break;
                break;
            }
            if (i2 != this.t) {
                sVar = kVarArr[i2].b;
                jArr = sVar.f17466c;
                iArr = sVar.f17470g;
                jArr2 = sVar.f17469f;
                iE = x.e(jArr2, j4, z);
                while (true) {
                    if (iE >= 0) {
                        iA = i5;
                        break;
                    }
                    if ((iArr[iE] & 1) != 0) {
                        iA = iE;
                        break;
                    }
                    iE--;
                }
                if (iA == i5) {
                    iA = sVar.a(j4);
                }
                if (iA == i5) {
                    jMin = Math.min(jArr[iA], jMin);
                }
                if (j5 != -9223372036854775807L) {
                    iE2 = x.e(jArr2, j5, false);
                    while (true) {
                        if (iE2 >= 0) {
                            iE2 = -1;
                            break;
                        }
                        if ((iArr[iE2] & 1) != 0) {
                            break;
                            break;
                        }
                        iE2--;
                    }
                    i3 = -1;
                    if (iE2 == -1) {
                        iE2 = sVar.a(j5);
                    }
                    if (iE2 == -1) {
                        jMin2 = Math.min(jArr[iE2], jMin2);
                    }
                } else {
                    i3 = -1;
                }
            } else {
                i3 = i5;
            }
            i2++;
            i5 = i3;
            z = false;
        }
        t tVar3 = new t(j4, jMin);
        if (j5 == -9223372036854775807L) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:328:0x0111 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:379:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:381:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:384:0x0158 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fd  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.exoplayer2.extractor.j
    public final int f(com.google.android.exoplayer2.extractor.k kVar, com.google.android.exoplayer2.extractor.m mVar) {
        int i2;
        byte b;
        char c2;
        int i3;
        ArrayList arrayList;
        List listZ;
        int i4;
        List listZ2;
        boolean z;
        a aVar;
        while (true) {
            int i5 = this.f17427h;
            ArrayDeque arrayDeque = this.f17424e;
            com.bumptech.glide.util.a aVar2 = this.f17422c;
            int i6 = 4;
            if (i5 != 0) {
                int i7 = 2;
                if (i5 != 1) {
                    if (i5 == 2) {
                        long position = kVar.getPosition();
                        if (this.f17432m == -1) {
                            int i8 = -1;
                            int i9 = -1;
                            boolean z2 = true;
                            boolean z3 = true;
                            int i10 = 0;
                            long j2 = Long.MAX_VALUE;
                            long j3 = Long.MAX_VALUE;
                            long j4 = Long.MAX_VALUE;
                            while (true) {
                                k[] kVarArr = this.r;
                                int i11 = x.f19759a;
                                if (i10 >= kVarArr.length) {
                                    break;
                                }
                                k kVar2 = kVarArr[i10];
                                int i12 = kVar2.f17420e;
                                s sVar = kVar2.b;
                                if (i12 != sVar.b) {
                                    long j5 = sVar.f17466c[i12];
                                    long j6 = this.s[i10][i12];
                                    long j7 = j5 - position;
                                    boolean z4 = j7 < 0 || j7 >= 262144;
                                    if ((!z4 && z3) || (z4 == z3 && j7 < j4)) {
                                        z3 = z4;
                                        i9 = i10;
                                        j4 = j7;
                                        j3 = j6;
                                    }
                                    if (j6 < j2) {
                                        z2 = z4;
                                        i8 = i10;
                                        j2 = j6;
                                    }
                                }
                                i10++;
                            }
                            if (j2 == Long.MAX_VALUE || !z2 || j3 < j2 + 10485760) {
                                i8 = i9;
                            }
                            this.f17432m = i8;
                            if (i8 == -1) {
                                return -1;
                            }
                        }
                        k[] kVarArr2 = this.r;
                        int i13 = x.f19759a;
                        k kVar3 = kVarArr2[this.f17432m];
                        v vVar = kVar3.f17418c;
                        p pVar = kVar3.f17417a;
                        s sVar2 = kVar3.b;
                        int i14 = kVar3.f17420e;
                        long j8 = sVar2.f17466c[i14];
                        int i15 = sVar2.f17467d[i14];
                        w wVar = kVar3.f17419d;
                        long j9 = (j8 - position) + ((long) this.n);
                        if (j9 < 0 || j9 >= 262144) {
                            mVar.f17312a = j8;
                            return 1;
                        }
                        if (pVar.f17444g == 1) {
                            j9 += 8;
                            i15 -= 8;
                        }
                        kVar.w((int) j9);
                        int i16 = pVar.f17447j;
                        if (i16 == 0) {
                            if ("audio/ac4".equals(pVar.f17443f.f18089l)) {
                                if (this.o == 0) {
                                    com.google.android.exoplayer2.audio.a.d(i15, aVar2);
                                    vVar.c(7, aVar2);
                                    this.o += 7;
                                }
                                i15 += 7;
                            } else if (wVar != null) {
                                wVar.c(kVar);
                            }
                            while (true) {
                                int i17 = this.o;
                                if (i17 >= i15) {
                                    break;
                                }
                                int iA = vVar.a(kVar, i15 - i17, false);
                                this.n += iA;
                                this.o += iA;
                                this.p -= iA;
                            }
                        } else {
                            com.bumptech.glide.util.a aVar3 = this.b;
                            byte[] bArr = aVar3.f15602a;
                            bArr[0] = 0;
                            bArr[1] = 0;
                            bArr[2] = 0;
                            int i18 = 4 - i16;
                            while (this.o < i15) {
                                int i19 = this.p;
                                if (i19 == 0) {
                                    kVar.readFully(bArr, i18, i16);
                                    this.n += i16;
                                    aVar3.A(0);
                                    int iD = aVar3.d();
                                    if (iD < 0) {
                                        throw ParserException.a("Invalid NAL length", null);
                                    }
                                    this.p = iD;
                                    com.bumptech.glide.util.a aVar4 = this.f17421a;
                                    aVar4.A(0);
                                    vVar.c(4, aVar4);
                                    this.o += 4;
                                    i15 += i18;
                                } else {
                                    int iA2 = vVar.a(kVar, i19, false);
                                    this.n += iA2;
                                    this.o += iA2;
                                    this.p -= iA2;
                                }
                            }
                        }
                        int i20 = i15;
                        long j10 = sVar2.f17469f[i14];
                        int i21 = sVar2.f17470g[i14];
                        if (wVar != null) {
                            wVar.b(vVar, j10, i21, i20, 0, null);
                            if (i14 + 1 == sVar2.b) {
                                wVar.a(vVar, null);
                            }
                        } else {
                            vVar.e(j10, i21, i20, 0, null);
                        }
                        kVar3.f17420e++;
                        this.f17432m = -1;
                        this.n = 0;
                        this.o = 0;
                        this.p = 0;
                        return 0;
                    }
                    if (i5 != 3) {
                        kotlinx.io.a.z();
                        return 0;
                    }
                    n nVar = this.f17425f;
                    ArrayList arrayList2 = nVar.f17436a;
                    int i22 = nVar.b;
                    if (i22 != 0) {
                        if (i22 != 1) {
                            int i23 = 8;
                            short s = 2816;
                            short s2 = 2192;
                            if (i22 == 2) {
                                long length = kVar.getLength();
                                int i24 = nVar.f17437c - 20;
                                com.bumptech.glide.util.a aVar5 = new com.bumptech.glide.util.a(i24);
                                kVar.readFully(aVar5.f15602a, 0, i24);
                                int i25 = 0;
                                while (i25 < i24 / 12) {
                                    aVar5.B(i7);
                                    byte[] bArr2 = aVar5.f15602a;
                                    int i26 = aVar5.b;
                                    int i27 = i7;
                                    int i28 = i26 + 1;
                                    aVar5.b = i28;
                                    int i29 = bArr2[i26] & 255;
                                    aVar5.b = i26 + 2;
                                    short s3 = (short) (((bArr2[i28] & 255) << 8) | i29);
                                    if (s3 != s2 && s3 != s) {
                                        if (s3 != 2817) {
                                            if (s3 != 2819 && s3 != 2820) {
                                                aVar5.B(i23);
                                            }
                                            i25++;
                                            i7 = i27;
                                            s2 = 2192;
                                            s = 2816;
                                            i23 = 8;
                                        }
                                        arrayList2.add(new m((length - ((long) nVar.f17437c)) - ((long) aVar5.f()), aVar5.f()));
                                        i25++;
                                        i7 = i27;
                                        s2 = 2192;
                                        s = 2816;
                                        i23 = 8;
                                    }
                                    arrayList2.add(new m((length - ((long) nVar.f17437c)) - ((long) aVar5.f()), aVar5.f()));
                                    i25++;
                                    i7 = i27;
                                    s2 = 2192;
                                    s = 2816;
                                    i23 = 8;
                                }
                                if (arrayList2.isEmpty()) {
                                    mVar.f17312a = 0L;
                                } else {
                                    nVar.b = 3;
                                    mVar.f17312a = ((m) arrayList2.get(0)).f17433a;
                                }
                            } else {
                                if (i22 != 3) {
                                    kotlinx.io.a.z();
                                    return 0;
                                }
                                long position2 = kVar.getPosition();
                                int length2 = (int) ((kVar.getLength() - kVar.getPosition()) - ((long) nVar.f17437c));
                                com.bumptech.glide.util.a aVar6 = new com.bumptech.glide.util.a(length2);
                                kVar.readFully(aVar6.f15602a, 0, length2);
                                int i30 = 0;
                                while (i30 < arrayList2.size()) {
                                    m mVar2 = (m) arrayList2.get(i30);
                                    aVar6.A((int) (mVar2.f17433a - position2));
                                    aVar6.B(i6);
                                    int iF = aVar6.f();
                                    Charset charset = com.google.common.base.i.f22913c;
                                    String strO = aVar6.o(iF, charset);
                                    switch (strO.hashCode()) {
                                        case -1711564334:
                                            if (strO.equals("SlowMotion_Data")) {
                                                b = 0;
                                            }
                                            switch (b) {
                                                case 0:
                                                    c2 = 2192;
                                                    break;
                                                case 1:
                                                    c2 = 2819;
                                                    break;
                                                case 2:
                                                    c2 = 2816;
                                                    break;
                                                case 3:
                                                    c2 = 2820;
                                                    break;
                                                case 4:
                                                    c2 = 2817;
                                                    break;
                                                default:
                                                    throw ParserException.a("Invalid SEF name", null);
                                            }
                                            i3 = mVar2.b - (iF + 8);
                                            if (c2 != 2192) {
                                                arrayList = new ArrayList();
                                                listZ = n.f17435e.z(aVar6.o(i3, charset));
                                                for (i4 = 0; i4 < listZ.size(); i4++) {
                                                    listZ2 = n.f17434d.z((CharSequence) listZ.get(i4));
                                                    if (listZ2.size() == 3) {
                                                        throw ParserException.a(null, null);
                                                    }
                                                    try {
                                                        arrayList.add(new SlowMotionData.Segment(1 << (Integer.parseInt((String) listZ2.get(2)) - 1), Long.parseLong((String) listZ2.get(0)), Long.parseLong((String) listZ2.get(1))));
                                                    } catch (NumberFormatException e2) {
                                                        throw ParserException.a(null, e2);
                                                    }
                                                }
                                                this.f17426g.add(new SlowMotionData(arrayList));
                                            } else if (c2 != 2816 && c2 != 2817 && c2 != 2819 && c2 != 2820) {
                                                kotlinx.io.a.z();
                                                return 0;
                                            }
                                            i30++;
                                            i6 = 4;
                                            break;
                                        case -1332107749:
                                            if (strO.equals("Super_SlowMotion_Edit_Data")) {
                                                b = 1;
                                            }
                                            switch (b) {
                                                case 0:
                                                    c2 = 2192;
                                                    break;
                                                case 1:
                                                    c2 = 2819;
                                                    break;
                                                case 2:
                                                    c2 = 2816;
                                                    break;
                                                case 3:
                                                    c2 = 2820;
                                                    break;
                                                case 4:
                                                    c2 = 2817;
                                                    break;
                                                default:
                                                    throw ParserException.a("Invalid SEF name", null);
                                            }
                                            i3 = mVar2.b - (iF + 8);
                                            if (c2 != 2192) {
                                                arrayList = new ArrayList();
                                                listZ = n.f17435e.z(aVar6.o(i3, charset));
                                                while (i4 < listZ.size()) {
                                                    listZ2 = n.f17434d.z((CharSequence) listZ.get(i4));
                                                    if (listZ2.size() == 3) {
                                                        throw ParserException.a(null, null);
                                                    }
                                                    arrayList.add(new SlowMotionData.Segment(1 << (Integer.parseInt((String) listZ2.get(2)) - 1), Long.parseLong((String) listZ2.get(0)), Long.parseLong((String) listZ2.get(1))));
                                                }
                                                this.f17426g.add(new SlowMotionData(arrayList));
                                            } else if (c2 != 2816) {
                                                continue;
                                            }
                                            i30++;
                                            i6 = 4;
                                            break;
                                        case -1251387154:
                                            if (strO.equals("Super_SlowMotion_Data")) {
                                                b = 2;
                                            }
                                            switch (b) {
                                                case 0:
                                                    c2 = 2192;
                                                    break;
                                                case 1:
                                                    c2 = 2819;
                                                    break;
                                                case 2:
                                                    c2 = 2816;
                                                    break;
                                                case 3:
                                                    c2 = 2820;
                                                    break;
                                                case 4:
                                                    c2 = 2817;
                                                    break;
                                                default:
                                                    throw ParserException.a("Invalid SEF name", null);
                                            }
                                            i3 = mVar2.b - (iF + 8);
                                            if (c2 != 2192) {
                                                arrayList = new ArrayList();
                                                listZ = n.f17435e.z(aVar6.o(i3, charset));
                                                while (i4 < listZ.size()) {
                                                    listZ2 = n.f17434d.z((CharSequence) listZ.get(i4));
                                                    if (listZ2.size() == 3) {
                                                        throw ParserException.a(null, null);
                                                    }
                                                    arrayList.add(new SlowMotionData.Segment(1 << (Integer.parseInt((String) listZ2.get(2)) - 1), Long.parseLong((String) listZ2.get(0)), Long.parseLong((String) listZ2.get(1))));
                                                }
                                                this.f17426g.add(new SlowMotionData(arrayList));
                                            } else if (c2 != 2816) {
                                                continue;
                                            }
                                            i30++;
                                            i6 = 4;
                                            break;
                                        case -830665521:
                                            if (strO.equals("Super_SlowMotion_Deflickering_On")) {
                                                b = 3;
                                            }
                                            switch (b) {
                                                case 0:
                                                    c2 = 2192;
                                                    break;
                                                case 1:
                                                    c2 = 2819;
                                                    break;
                                                case 2:
                                                    c2 = 2816;
                                                    break;
                                                case 3:
                                                    c2 = 2820;
                                                    break;
                                                case 4:
                                                    c2 = 2817;
                                                    break;
                                                default:
                                                    throw ParserException.a("Invalid SEF name", null);
                                            }
                                            i3 = mVar2.b - (iF + 8);
                                            if (c2 != 2192) {
                                                arrayList = new ArrayList();
                                                listZ = n.f17435e.z(aVar6.o(i3, charset));
                                                while (i4 < listZ.size()) {
                                                    listZ2 = n.f17434d.z((CharSequence) listZ.get(i4));
                                                    if (listZ2.size() == 3) {
                                                        throw ParserException.a(null, null);
                                                    }
                                                    arrayList.add(new SlowMotionData.Segment(1 << (Integer.parseInt((String) listZ2.get(2)) - 1), Long.parseLong((String) listZ2.get(0)), Long.parseLong((String) listZ2.get(1))));
                                                }
                                                this.f17426g.add(new SlowMotionData(arrayList));
                                            } else if (c2 != 2816) {
                                                continue;
                                            }
                                            i30++;
                                            i6 = 4;
                                            break;
                                        case 1760745220:
                                            if (strO.equals("Super_SlowMotion_BGM")) {
                                                b = 4;
                                            }
                                            switch (b) {
                                                case 0:
                                                    c2 = 2192;
                                                    break;
                                                case 1:
                                                    c2 = 2819;
                                                    break;
                                                case 2:
                                                    c2 = 2816;
                                                    break;
                                                case 3:
                                                    c2 = 2820;
                                                    break;
                                                case 4:
                                                    c2 = 2817;
                                                    break;
                                                default:
                                                    throw ParserException.a("Invalid SEF name", null);
                                            }
                                            i3 = mVar2.b - (iF + 8);
                                            if (c2 != 2192) {
                                                arrayList = new ArrayList();
                                                listZ = n.f17435e.z(aVar6.o(i3, charset));
                                                while (i4 < listZ.size()) {
                                                    listZ2 = n.f17434d.z((CharSequence) listZ.get(i4));
                                                    if (listZ2.size() == 3) {
                                                        throw ParserException.a(null, null);
                                                    }
                                                    arrayList.add(new SlowMotionData.Segment(1 << (Integer.parseInt((String) listZ2.get(2)) - 1), Long.parseLong((String) listZ2.get(0)), Long.parseLong((String) listZ2.get(1))));
                                                }
                                                this.f17426g.add(new SlowMotionData(arrayList));
                                            } else if (c2 != 2816) {
                                                continue;
                                            }
                                            i30++;
                                            i6 = 4;
                                            break;
                                    }
                                    b = -1;
                                    switch (b) {
                                        case 0:
                                            c2 = 2192;
                                            break;
                                        case 1:
                                            c2 = 2819;
                                            break;
                                        case 2:
                                            c2 = 2816;
                                            break;
                                        case 3:
                                            c2 = 2820;
                                            break;
                                        case 4:
                                            c2 = 2817;
                                            break;
                                        default:
                                            throw ParserException.a("Invalid SEF name", null);
                                    }
                                    i3 = mVar2.b - (iF + 8);
                                    if (c2 != 2192) {
                                        arrayList = new ArrayList();
                                        listZ = n.f17435e.z(aVar6.o(i3, charset));
                                        while (i4 < listZ.size()) {
                                            listZ2 = n.f17434d.z((CharSequence) listZ.get(i4));
                                            if (listZ2.size() == 3) {
                                                throw ParserException.a(null, null);
                                            }
                                            arrayList.add(new SlowMotionData.Segment(1 << (Integer.parseInt((String) listZ2.get(2)) - 1), Long.parseLong((String) listZ2.get(0)), Long.parseLong((String) listZ2.get(1))));
                                        }
                                        this.f17426g.add(new SlowMotionData(arrayList));
                                    } else if (c2 != 2816) {
                                        continue;
                                    }
                                    i30++;
                                    i6 = 4;
                                }
                                mVar.f17312a = 0L;
                            }
                        } else {
                            com.bumptech.glide.util.a aVar7 = new com.bumptech.glide.util.a(8);
                            kVar.readFully(aVar7.f15602a, 0, 8);
                            nVar.f17437c = aVar7.f() + 8;
                            if (aVar7.d() != 1397048916) {
                                mVar.f17312a = 0L;
                            } else {
                                mVar.f17312a = kVar.getPosition() - ((long) (nVar.f17437c - 12));
                                nVar.b = 2;
                            }
                        }
                        i2 = 1;
                    } else {
                        long length3 = kVar.getLength();
                        mVar.f17312a = (length3 == -1 || length3 < 8) ? 0L : length3 - 8;
                        i2 = 1;
                        nVar.b = 1;
                    }
                    if (mVar.f17312a != 0) {
                        return i2;
                    }
                    this.f17427h = 0;
                    this.f17430k = 0;
                    return i2;
                }
                long j11 = this.f17429j - ((long) this.f17430k);
                long position3 = kVar.getPosition() + j11;
                com.bumptech.glide.util.a aVar8 = this.f17431l;
                if (aVar8 != null) {
                    kVar.readFully(aVar8.f15602a, this.f17430k, (int) j11);
                    if (this.f17428i == 1718909296) {
                        aVar8.A(8);
                        int iD2 = aVar8.d();
                        int i31 = iD2 != 1751476579 ? iD2 != 1903435808 ? 0 : 1 : 2;
                        if (i31 == 0) {
                            aVar8.B(4);
                            do {
                                if (aVar8.a() <= 0) {
                                    i31 = 0;
                                    break;
                                }
                                int iD3 = aVar8.d();
                                i31 = iD3 != 1751476579 ? iD3 != 1903435808 ? 0 : 1 : 2;
                            } while (i31 == 0);
                        }
                        this.v = i31;
                    } else if (!arrayDeque.isEmpty()) {
                        ((a) arrayDeque.peek()).f17377d.add(new b(this.f17428i, aVar8));
                    }
                } else {
                    if (j11 < 262144) {
                        kVar.w((int) j11);
                    } else {
                        mVar.f17312a = kVar.getPosition() + j11;
                        z = true;
                    }
                    j(position3);
                    if (z && this.f17427h != 2) {
                        return 1;
                    }
                }
                z = false;
                j(position3);
                if (z) {
                    continue;
                }
            } else {
                int i32 = this.f17430k;
                com.bumptech.glide.util.a aVar9 = this.f17423d;
                if (i32 == 0) {
                    if (!kVar.m(aVar9.f15602a, 0, 8, true)) {
                        return -1;
                    }
                    this.f17430k = 8;
                    aVar9.A(0);
                    this.f17429j = aVar9.r();
                    this.f17428i = aVar9.d();
                }
                long j12 = this.f17429j;
                if (j12 == 1) {
                    kVar.readFully(aVar9.f15602a, 8, 8);
                    this.f17430k += 8;
                    this.f17429j = aVar9.u();
                } else if (j12 == 0) {
                    long length4 = kVar.getLength();
                    if (length4 == -1 && (aVar = (a) arrayDeque.peek()) != null) {
                        length4 = aVar.f17376c;
                    }
                    if (length4 != -1) {
                        this.f17429j = (length4 - kVar.getPosition()) + ((long) this.f17430k);
                    }
                }
                long j13 = this.f17429j;
                int i33 = this.f17430k;
                if (j13 < i33) {
                    throw ParserException.c("Atom size less than header length (unsupported).");
                }
                int i34 = this.f17428i;
                if (i34 == 1836019574 || i34 == 1953653099 || i34 == 1835297121 || i34 == 1835626086 || i34 == 1937007212 || i34 == 1701082227 || i34 == 1835365473) {
                    long position4 = kVar.getPosition();
                    long j14 = this.f17429j;
                    long j15 = this.f17430k;
                    long j16 = (position4 + j14) - j15;
                    if (j14 != j15 && this.f17428i == 1835365473) {
                        aVar2.x(8);
                        kVar.n(0, aVar2.f15602a, 8);
                        byte[] bArr3 = e.f17388a;
                        int i35 = aVar2.b;
                        aVar2.B(4);
                        if (aVar2.d() != 1751411826) {
                            i35 += 4;
                        }
                        aVar2.A(i35);
                        kVar.w(aVar2.b);
                        kVar.l();
                    }
                    arrayDeque.push(new a(this.f17428i, j16));
                    if (this.f17429j == this.f17430k) {
                        j(j16);
                    } else {
                        this.f17427h = 0;
                        this.f17430k = 0;
                    }
                } else if (i34 == 1835296868 || i34 == 1836476516 || i34 == 1751411826 || i34 == 1937011556 || i34 == 1937011827 || i34 == 1937011571 || i34 == 1668576371 || i34 == 1701606260 || i34 == 1937011555 || i34 == 1937011578 || i34 == 1937013298 || i34 == 1937007471 || i34 == 1668232756 || i34 == 1953196132 || i34 == 1718909296 || i34 == 1969517665 || i34 == 1801812339 || i34 == 1768715124) {
                    com.google.android.exoplayer2.util.c.i(i33 == 8);
                    com.google.android.exoplayer2.util.c.i(this.f17429j <= 2147483647L);
                    com.bumptech.glide.util.a aVar10 = new com.bumptech.glide.util.a((int) this.f17429j);
                    System.arraycopy(aVar9.f15602a, 0, aVar10.f15602a, 0, 8);
                    this.f17431l = aVar10;
                    this.f17427h = 1;
                } else {
                    kVar.getPosition();
                    this.f17431l = null;
                    this.f17427h = 1;
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final boolean h() {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final long i() {
        return this.u;
    }

    /* JADX WARN: Code duplicated, block: B:159:0x02aa A[Catch: all -> 0x00fc, TryCatch #0 {all -> 0x00fc, blocks: (B:38:0x00c4, B:40:0x00ca, B:42:0x00d0, B:45:0x00d8, B:46:0x00df, B:51:0x00f5, B:56:0x0104, B:59:0x0110, B:62:0x011e, B:65:0x012b, B:68:0x0135, B:71:0x0141, B:74:0x014d, B:77:0x0159, B:80:0x0165, B:83:0x0172, B:86:0x017f, B:89:0x018d, B:92:0x019c, B:95:0x01a9, B:99:0x01ba, B:101:0x01be, B:103:0x01d3, B:106:0x01df, B:110:0x01ee, B:118:0x0204, B:157:0x029e, B:159:0x02aa, B:161:0x02b5, B:160:0x02af, B:125:0x022e, B:138:0x0250, B:141:0x025c, B:144:0x0268, B:147:0x0274, B:150:0x0280, B:153:0x028c, B:156:0x0296, B:163:0x02bd, B:164:0x02c5), top: B:337:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x02af A[Catch: all -> 0x00fc, TryCatch #0 {all -> 0x00fc, blocks: (B:38:0x00c4, B:40:0x00ca, B:42:0x00d0, B:45:0x00d8, B:46:0x00df, B:51:0x00f5, B:56:0x0104, B:59:0x0110, B:62:0x011e, B:65:0x012b, B:68:0x0135, B:71:0x0141, B:74:0x014d, B:77:0x0159, B:80:0x0165, B:83:0x0172, B:86:0x017f, B:89:0x018d, B:92:0x019c, B:95:0x01a9, B:99:0x01ba, B:101:0x01be, B:103:0x01d3, B:106:0x01df, B:110:0x01ee, B:118:0x0204, B:157:0x029e, B:159:0x02aa, B:161:0x02b5, B:160:0x02af, B:125:0x022e, B:138:0x0250, B:141:0x025c, B:144:0x0268, B:147:0x0274, B:150:0x0280, B:153:0x028c, B:156:0x0296, B:163:0x02bd, B:164:0x02c5), top: B:337:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:238:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:275:0x0573 A[PHI: r1
  0x0573: PHI (r1v11 com.google.android.exoplayer2.metadata.Metadata) = 
  (r1v4 com.google.android.exoplayer2.metadata.Metadata)
  (r1v4 com.google.android.exoplayer2.metadata.Metadata)
  (r1v6 com.google.android.exoplayer2.metadata.Metadata)
  (r1v4 com.google.android.exoplayer2.metadata.Metadata)
 binds: [B:277:0x0577, B:278:0x0579, B:378:0x0573, B:273:0x056c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:297:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d5  */
    public final void j(long j2) {
        ArrayDeque arrayDeque;
        int i2;
        Metadata metadata;
        Metadata metadata2;
        Metadata metadata3;
        a aVar;
        com.google.android.exoplayer2.extractor.p pVar;
        Metadata metadata4;
        int i3;
        Metadata metadata5;
        Metadata.Entry[] entryArr;
        Metadata metadata6;
        int i4;
        int i5;
        Metadata metadata7;
        a aVar2;
        MdtaMetadataEntry mdtaMetadataEntry;
        ArrayDeque arrayDeque2;
        int i6;
        ArrayDeque arrayDeque3;
        int i7;
        Id3Frame id3FrameD;
        String strB;
        String str;
        String str2;
        while (true) {
            ArrayDeque arrayDeque4 = this.f17424e;
            if (arrayDeque4.isEmpty() || ((a) arrayDeque4.peek()).f17376c != j2) {
                break;
            }
            a aVar3 = (a) arrayDeque4.pop();
            if (aVar3.b == 1836019574) {
                ArrayList arrayList = new ArrayList();
                boolean z = this.v == 1;
                com.google.android.exoplayer2.extractor.p pVar2 = new com.google.android.exoplayer2.extractor.p();
                b bVarF = aVar3.f(1969517665);
                int i8 = 1751411826;
                int i9 = 4;
                int i10 = 1768715124;
                int i11 = 1835365473;
                int i12 = 8;
                if (bVarF != null) {
                    byte[] bArr = e.f17388a;
                    com.bumptech.glide.util.a aVar4 = bVarF.f17379c;
                    aVar4.A(8);
                    Metadata metadata8 = null;
                    Metadata metadata9 = null;
                    while (aVar4.a() >= i12) {
                        int i13 = aVar4.b;
                        int iD = aVar4.d();
                        int iD2 = aVar4.d();
                        if (iD2 == i11) {
                            aVar4.A(i13);
                            int i14 = i13 + iD;
                            aVar4.B(i12);
                            int i15 = aVar4.b;
                            aVar4.B(i9);
                            if (aVar4.d() != i8) {
                                i15 += 4;
                            }
                            aVar4.A(i15);
                            while (true) {
                                int i16 = aVar4.b;
                                if (i16 < i14) {
                                    int iD3 = aVar4.d();
                                    if (aVar4.d() == i10) {
                                        aVar4.A(i16);
                                        int i17 = i16 + iD3;
                                        aVar4.B(i12);
                                        ArrayList arrayList2 = new ArrayList();
                                        while (true) {
                                            int i18 = aVar4.b;
                                            if (i18 >= i17) {
                                                break;
                                            }
                                            int iD4 = aVar4.d() + i18;
                                            int iD5 = aVar4.d();
                                            int i19 = i12;
                                            int i20 = (iD5 >> 24) & 255;
                                            if (i20 == 169 || i20 == 253) {
                                                arrayDeque3 = arrayDeque4;
                                                i7 = i17;
                                                int i21 = 16777215 & iD5;
                                                if (i21 == 6516084) {
                                                    id3FrameD = j.a(iD5, aVar4);
                                                } else if (i21 == 7233901 || i21 == 7631467) {
                                                    id3FrameD = j.d(iD5, aVar4, "TIT2");
                                                } else if (i21 == 6516589 || i21 == 7828084) {
                                                    id3FrameD = j.d(iD5, aVar4, "TCOM");
                                                } else if (i21 == 6578553) {
                                                    id3FrameD = j.d(iD5, aVar4, "TDRC");
                                                } else if (i21 == 4280916) {
                                                    id3FrameD = j.d(iD5, aVar4, "TPE1");
                                                } else if (i21 == 7630703) {
                                                    id3FrameD = j.d(iD5, aVar4, "TSSE");
                                                } else if (i21 == 6384738) {
                                                    id3FrameD = j.d(iD5, aVar4, "TALB");
                                                } else if (i21 == 7108978) {
                                                    id3FrameD = j.d(iD5, aVar4, "USLT");
                                                } else if (i21 == 6776174) {
                                                    id3FrameD = j.d(iD5, aVar4, "TCON");
                                                } else if (i21 == 6779504) {
                                                    id3FrameD = j.d(iD5, aVar4, "TIT1");
                                                } else {
                                                    strB = com.google.android.exoplayer2.decoder.a.b(iD5);
                                                    if (strB.length() != 0) {
                                                        str = "Skipped unknown metadata entry: ".concat(strB);
                                                    } else {
                                                        str = new String("Skipped unknown metadata entry: ");
                                                    }
                                                    LogInstrumentation.d("MetadataUtil", str);
                                                    aVar4.A(iD4);
                                                    id3FrameD = null;
                                                }
                                                aVar4.A(iD4);
                                            } else {
                                                if (iD5 == 1735291493) {
                                                    try {
                                                        int iF = j.f(aVar4);
                                                        if (iF > 0) {
                                                            String[] strArr = j.f17416a;
                                                            if (iF <= 192) {
                                                                str2 = strArr[iF - 1];
                                                            } else {
                                                                str2 = null;
                                                            }
                                                        } else {
                                                            str2 = null;
                                                        }
                                                        if (str2 != null) {
                                                            id3FrameD = new TextInformationFrame("TCON", null, str2);
                                                        } else {
                                                            LogInstrumentation.w("MetadataUtil", "Failed to parse standard genre code");
                                                            id3FrameD = null;
                                                        }
                                                    } catch (Throwable th) {
                                                        aVar4.A(iD4);
                                                        throw th;
                                                    }
                                                } else if (iD5 == 1684632427) {
                                                    id3FrameD = j.c(iD5, aVar4, "TPOS");
                                                } else if (iD5 == 1953655662) {
                                                    id3FrameD = j.c(iD5, aVar4, "TRCK");
                                                } else if (iD5 == 1953329263) {
                                                    id3FrameD = j.e(iD5, "TBPM", aVar4, true, false);
                                                } else if (iD5 == 1668311404) {
                                                    id3FrameD = j.e(iD5, "TCMP", aVar4, true, true);
                                                } else if (iD5 == 1668249202) {
                                                    id3FrameD = j.b(aVar4);
                                                } else if (iD5 == 1631670868) {
                                                    id3FrameD = j.d(iD5, aVar4, "TPE2");
                                                } else if (iD5 == 1936682605) {
                                                    id3FrameD = j.d(iD5, aVar4, "TSOT");
                                                } else if (iD5 == 1936679276) {
                                                    id3FrameD = j.d(iD5, aVar4, "TSO2");
                                                } else if (iD5 == 1936679282) {
                                                    id3FrameD = j.d(iD5, aVar4, "TSOA");
                                                } else if (iD5 == 1936679265) {
                                                    id3FrameD = j.d(iD5, aVar4, "TSOP");
                                                } else if (iD5 == 1936679791) {
                                                    id3FrameD = j.d(iD5, aVar4, "TSOC");
                                                } else if (iD5 == 1920233063) {
                                                    id3FrameD = j.e(iD5, "ITUNESADVISORY", aVar4, false, false);
                                                } else if (iD5 == 1885823344) {
                                                    id3FrameD = j.e(iD5, "ITUNESGAPLESS", aVar4, false, true);
                                                } else if (iD5 == 1936683886) {
                                                    id3FrameD = j.d(iD5, aVar4, "TVSHOWSORT");
                                                } else if (iD5 == 1953919848) {
                                                    id3FrameD = j.d(iD5, aVar4, "TVSHOW");
                                                } else if (iD5 == 757935405) {
                                                    String strM = null;
                                                    String strM2 = null;
                                                    int i22 = -1;
                                                    int i23 = -1;
                                                    while (true) {
                                                        int i24 = aVar4.b;
                                                        if (i24 >= iD4) {
                                                            break;
                                                        }
                                                        int iD6 = aVar4.d();
                                                        ArrayDeque arrayDeque5 = arrayDeque4;
                                                        int iD7 = aVar4.d();
                                                        int i25 = i17;
                                                        aVar4.B(4);
                                                        if (iD7 == 1835360622) {
                                                            strM = aVar4.m(iD6 - 12);
                                                        } else if (iD7 == 1851878757) {
                                                            strM2 = aVar4.m(iD6 - 12);
                                                        } else {
                                                            if (iD7 == 1684108385) {
                                                                i22 = i24;
                                                                i23 = iD6;
                                                            }
                                                            aVar4.B(iD6 - 12);
                                                        }
                                                        arrayDeque4 = arrayDeque5;
                                                        i17 = i25;
                                                    }
                                                    arrayDeque3 = arrayDeque4;
                                                    i7 = i17;
                                                    if (strM == null || strM2 == null || i22 == -1) {
                                                        id3FrameD = null;
                                                    } else {
                                                        aVar4.A(i22);
                                                        aVar4.B(16);
                                                        id3FrameD = new InternalFrame(strM, strM2, aVar4.m(i23 - 16));
                                                    }
                                                    aVar4.A(iD4);
                                                } else {
                                                    arrayDeque3 = arrayDeque4;
                                                    i7 = i17;
                                                    strB = com.google.android.exoplayer2.decoder.a.b(iD5);
                                                    if (strB.length() != 0) {
                                                        str = "Skipped unknown metadata entry: ".concat(strB);
                                                    } else {
                                                        str = new String("Skipped unknown metadata entry: ");
                                                    }
                                                    LogInstrumentation.d("MetadataUtil", str);
                                                    aVar4.A(iD4);
                                                    id3FrameD = null;
                                                }
                                                aVar4.A(iD4);
                                                arrayDeque3 = arrayDeque4;
                                                i7 = i17;
                                            }
                                            if (id3FrameD != null) {
                                                arrayList2.add(id3FrameD);
                                            }
                                            i12 = i19;
                                            arrayDeque4 = arrayDeque3;
                                            i17 = i7;
                                        }
                                        arrayDeque2 = arrayDeque4;
                                        i6 = i12;
                                        if (!arrayList2.isEmpty()) {
                                            metadata8 = new Metadata(arrayList2);
                                            break;
                                        }
                                    } else {
                                        aVar4.A(i16 + iD3);
                                        i10 = 1768715124;
                                    }
                                } else {
                                    arrayDeque2 = arrayDeque4;
                                    i6 = i12;
                                }
                                metadata8 = null;
                                break;
                            }
                        } else {
                            arrayDeque2 = arrayDeque4;
                            i6 = i12;
                            if (iD2 == 1936553057) {
                                aVar4.A(i13);
                                int i26 = i13 + iD;
                                aVar4.B(12);
                                while (true) {
                                    int i27 = aVar4.b;
                                    if (i27 < i26) {
                                        int iD8 = aVar4.d();
                                        if (aVar4.d() != 1935766900) {
                                            aVar4.A(i27 + iD8);
                                        } else if (iD8 >= 14) {
                                            aVar4.B(5);
                                            int iQ = aVar4.q();
                                            if (iQ == 12 || iQ == 13) {
                                                float f2 = iQ == 12 ? 240.0f : 120.0f;
                                                aVar4.B(1);
                                                metadata9 = new Metadata(new SmtaMetadataEntry(f2, aVar4.q()));
                                                break;
                                            }
                                        }
                                    }
                                    metadata9 = null;
                                    break;
                                }
                            }
                        }
                        aVar4.A(i13 + iD);
                        i12 = i6;
                        arrayDeque4 = arrayDeque2;
                        i11 = 1835365473;
                        i8 = 1751411826;
                        i9 = 4;
                        i10 = 1768715124;
                    }
                    arrayDeque = arrayDeque4;
                    i2 = i12;
                    Pair pairCreate = Pair.create(metadata8, metadata9);
                    metadata2 = (Metadata) pairCreate.first;
                    metadata = (Metadata) pairCreate.second;
                    if (metadata2 != null) {
                        pVar2.b(metadata2);
                    }
                    i11 = 1835365473;
                } else {
                    arrayDeque = arrayDeque4;
                    i2 = 8;
                    metadata = null;
                    metadata2 = null;
                }
                a aVarE = aVar3.e(i11);
                if (aVarE != null) {
                    byte[] bArr2 = e.f17388a;
                    b bVarF2 = aVarE.f(1751411826);
                    b bVarF3 = aVarE.f(1801812339);
                    b bVarF4 = aVarE.f(1768715124);
                    if (bVarF2 == null || bVarF3 == null || bVarF4 == null) {
                        metadata3 = metadata2;
                        aVar = aVar3;
                        pVar = pVar2;
                        metadata4 = null;
                    } else {
                        com.bumptech.glide.util.a aVar5 = bVarF2.f17379c;
                        aVar5.A(16);
                        if (aVar5.d() != 1835299937) {
                            metadata3 = metadata2;
                            aVar = aVar3;
                            pVar = pVar2;
                        } else {
                            com.bumptech.glide.util.a aVar6 = bVarF3.f17379c;
                            aVar6.A(12);
                            int iD9 = aVar6.d();
                            String[] strArr2 = new String[iD9];
                            for (int i28 = 0; i28 < iD9; i28++) {
                                int iD10 = aVar6.d();
                                aVar6.B(4);
                                strArr2[i28] = aVar6.o(iD10 - 8, com.google.common.base.i.f22913c);
                            }
                            com.bumptech.glide.util.a aVar7 = bVarF4.f17379c;
                            int i29 = i2;
                            aVar7.A(i29);
                            ArrayList arrayList3 = new ArrayList();
                            while (aVar7.a() > i29) {
                                int i30 = aVar7.b;
                                int iD11 = aVar7.d();
                                int iD12 = aVar7.d() - 1;
                                if (iD12 < 0 || iD12 >= iD9) {
                                    metadata7 = metadata2;
                                    aVar2 = aVar3;
                                    pVar2 = pVar2;
                                    a1.s(52, iD12, "Skipped metadata with unknown key index: ", "AtomParsers");
                                } else {
                                    String str3 = strArr2[iD12];
                                    int i31 = i30 + iD11;
                                    while (true) {
                                        int i32 = aVar7.b;
                                        if (i32 >= i31) {
                                            metadata7 = metadata2;
                                            aVar2 = aVar3;
                                            mdtaMetadataEntry = null;
                                            break;
                                        }
                                        int iD13 = aVar7.d();
                                        metadata7 = metadata2;
                                        aVar2 = aVar3;
                                        if (aVar7.d() == 1684108385) {
                                            int iD14 = aVar7.d();
                                            int iD15 = aVar7.d();
                                            int i33 = iD13 - 16;
                                            byte[] bArr3 = new byte[i33];
                                            aVar7.c(0, bArr3, i33);
                                            mdtaMetadataEntry = new MdtaMetadataEntry(str3, bArr3, iD15, iD14);
                                            break;
                                        }
                                        aVar7.A(i32 + iD13);
                                        metadata2 = metadata7;
                                        aVar3 = aVar2;
                                    }
                                    if (mdtaMetadataEntry != null) {
                                        arrayList3.add(mdtaMetadataEntry);
                                    }
                                }
                                aVar7.A(i30 + iD11);
                                metadata2 = metadata7;
                                aVar3 = aVar2;
                                pVar2 = pVar2;
                                i29 = 8;
                            }
                            metadata3 = metadata2;
                            aVar = aVar3;
                            pVar = pVar2;
                            if (!arrayList3.isEmpty()) {
                                metadata4 = new Metadata(arrayList3);
                            }
                        }
                        metadata4 = null;
                    }
                } else {
                    metadata3 = metadata2;
                    aVar = aVar3;
                    pVar = pVar2;
                    metadata4 = null;
                }
                com.google.android.exoplayer2.extractor.p pVar3 = pVar;
                ArrayList arrayListE = e.e(aVar, pVar3, -9223372036854775807L, null, false, z, new com.google.android.exoplayer2.p(2));
                com.google.android.exoplayer2.extractor.l lVar = this.q;
                lVar.getClass();
                int size = arrayListE.size();
                int size2 = -1;
                int i34 = 0;
                long j3 = -9223372036854775807L;
                while (i34 < size) {
                    s sVar = (s) arrayListE.get(i34);
                    if (sVar.b == 0) {
                        metadata5 = metadata;
                        metadata6 = metadata4;
                    } else {
                        p pVar4 = sVar.f17465a;
                        long j4 = pVar4.f17442e;
                        o0 o0Var = pVar4.f17443f;
                        int i35 = pVar4.b;
                        if (j4 == -9223372036854775807L) {
                            j4 = sVar.f17471h;
                        }
                        long jMax = Math.max(j3, j4);
                        k kVar = new k(pVar4, sVar, lVar.y(i34, i35));
                        boolean zEquals = "audio/true-hd".equals(o0Var.f18089l);
                        int i36 = sVar.f17468e;
                        int i37 = zEquals ? i36 * 16 : i36 + 30;
                        n0 n0VarA = o0Var.a();
                        n0VarA.f18068l = i37;
                        if (i35 != 2 || j4 <= 0) {
                            i3 = 1;
                        } else {
                            int i38 = sVar.b;
                            i3 = 1;
                            if (i38 > 1) {
                                n0VarA.r = i38 / (j4 / 1000000.0f);
                            }
                        }
                        if (i35 == i3 && (i4 = pVar3.f17522a) != -1 && (i5 = pVar3.b) != -1) {
                            n0VarA.A = i4;
                            n0VarA.B = i5;
                        }
                        ArrayList arrayList4 = this.f17426g;
                        Metadata[] metadataArr = {metadata, arrayList4.isEmpty() ? null : new Metadata(arrayList4)};
                        Metadata metadata10 = new Metadata(new Metadata.Entry[0]);
                        if (i35 != 1) {
                            if (i35 != 2 || metadata4 == null) {
                                metadata5 = metadata;
                                break;
                            }
                            int i39 = 0;
                            while (true) {
                                Metadata.Entry[] entryArr2 = metadata4.f17953a;
                                if (i39 >= entryArr2.length) {
                                    metadata5 = metadata;
                                    break;
                                }
                                Metadata.Entry entry = entryArr2[i39];
                                if (entry instanceof MdtaMetadataEntry) {
                                    MdtaMetadataEntry mdtaMetadataEntry2 = (MdtaMetadataEntry) entry;
                                    metadata5 = metadata;
                                    if ("com.android.capture.fps".equals(mdtaMetadataEntry2.f18014a)) {
                                        metadata10 = new Metadata(mdtaMetadataEntry2);
                                        break;
                                    }
                                } else {
                                    metadata5 = metadata;
                                }
                                i39++;
                                metadata = metadata5;
                            }
                        } else if (metadata3 == null) {
                            metadata5 = metadata;
                            break;
                        } else {
                            metadata5 = metadata;
                            metadata10 = metadata3;
                        }
                        int i40 = 0;
                        while (true) {
                            entryArr = metadata10.f17953a;
                            if (i40 >= 2) {
                                break;
                            }
                            Metadata metadata11 = metadataArr[i40];
                            if (metadata11 != null) {
                                Metadata.Entry[] entryArr3 = metadata11.f17953a;
                                if (entryArr3.length != 0) {
                                    int i41 = x.f19759a;
                                    Object[] objArrCopyOf = Arrays.copyOf(entryArr, entryArr.length + entryArr3.length);
                                    System.arraycopy(entryArr3, 0, objArrCopyOf, entryArr.length, entryArr3.length);
                                    metadata10 = new Metadata((Metadata.Entry[]) objArrCopyOf);
                                }
                            }
                            i40++;
                            metadata4 = metadata4;
                        }
                        metadata6 = metadata4;
                        if (entryArr.length > 0) {
                            n0VarA.f18065i = metadata10;
                        }
                        kVar.f17418c.b(new o0(n0VarA));
                        if (i35 == 2 && size2 == -1) {
                            size2 = arrayList.size();
                        }
                        arrayList.add(kVar);
                        j3 = jMax;
                    }
                    i34++;
                    arrayListE = arrayListE;
                    size = size;
                    metadata = metadata5;
                    metadata4 = metadata6;
                }
                long j5 = 0;
                this.t = size2;
                this.u = j3;
                k[] kVarArr = (k[]) arrayList.toArray(new k[0]);
                this.r = kVarArr;
                long[][] jArr = new long[kVarArr.length][];
                int[] iArr = new int[kVarArr.length];
                long[] jArr2 = new long[kVarArr.length];
                boolean[] zArr = new boolean[kVarArr.length];
                for (int i42 = 0; i42 < kVarArr.length; i42++) {
                    jArr[i42] = new long[kVarArr[i42].b.b];
                    jArr2[i42] = kVarArr[i42].b.f17469f[0];
                }
                int i43 = 0;
                while (i43 < kVarArr.length) {
                    long j6 = Long.MAX_VALUE;
                    int i44 = -1;
                    for (int i45 = 0; i45 < kVarArr.length; i45++) {
                        if (!zArr[i45]) {
                            long j7 = jArr2[i45];
                            if (j7 <= j6) {
                                i44 = i45;
                                j6 = j7;
                            }
                        }
                    }
                    int i46 = iArr[i44];
                    long[] jArr3 = jArr[i44];
                    jArr3[i46] = j5;
                    s sVar2 = kVarArr[i44].b;
                    j5 += (long) sVar2.f17467d[i46];
                    int i47 = i46 + 1;
                    iArr[i44] = i47;
                    if (i47 < jArr3.length) {
                        jArr2[i44] = sVar2.f17469f[i47];
                    } else {
                        zArr[i44] = true;
                        i43++;
                    }
                }
                this.s = jArr;
                lVar.x();
                lVar.v(this);
                arrayDeque.clear();
                this.f17427h = 2;
            } else if (!arrayDeque4.isEmpty()) {
                ((a) arrayDeque4.peek()).f17378e.add(aVar3);
            }
        }
        if (this.f17427h != 2) {
            this.f17427h = 0;
            this.f17430k = 0;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void release() {
    }
}
