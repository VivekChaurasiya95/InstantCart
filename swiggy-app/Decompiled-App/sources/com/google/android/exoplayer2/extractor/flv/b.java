package com.google.android.exoplayer2.extractor.flv;

import androidx.appcompat.widget.a1;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.extractor.i;
import com.google.android.exoplayer2.extractor.j;
import com.google.android.exoplayer2.extractor.k;
import com.google.android.exoplayer2.extractor.l;
import com.google.android.exoplayer2.extractor.m;
import com.google.android.exoplayer2.extractor.n;
import com.google.android.exoplayer2.extractor.q;
import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.extractor.x;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17268a = new com.bumptech.glide.util.a(4);
    public final com.bumptech.glide.util.a b = new com.bumptech.glide.util.a(9);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17269c = new com.bumptech.glide.util.a(11);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17270d = new com.bumptech.glide.util.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f17271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l f17272f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17273g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f17274h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f17275i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f17276j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17277k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f17278l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f17279m;
    public boolean n;
    public a o;
    public d p;

    public b() {
        c cVar = new c(new i(), 2);
        cVar.f17280c = -9223372036854775807L;
        cVar.f17281d = new long[0];
        cVar.f17282e = new long[0];
        this.f17271e = cVar;
        this.f17273g = 1;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void a(long j2, long j3) {
        if (j2 == 0) {
            this.f17273g = 1;
            this.f17274h = false;
        } else {
            this.f17273g = 3;
        }
        this.f17276j = 0;
    }

    public final com.bumptech.glide.util.a b(k kVar) {
        int i2 = this.f17278l;
        com.bumptech.glide.util.a aVar = this.f17270d;
        byte[] bArr = aVar.f15602a;
        if (i2 > bArr.length) {
            aVar.y(0, new byte[Math.max(bArr.length * 2, i2)]);
        } else {
            aVar.A(0);
        }
        aVar.z(this.f17278l);
        kVar.readFully(aVar.f15602a, 0, this.f17278l);
        return aVar;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final boolean c(k kVar) throws EOFException, InterruptedIOException {
        com.bumptech.glide.util.a aVar = this.f17268a;
        g gVar = (g) kVar;
        gVar.i(aVar.f15602a, 0, 3, false);
        aVar.A(0);
        if (aVar.s() == 4607062) {
            gVar.i(aVar.f15602a, 0, 2, false);
            aVar.A(0);
            if ((aVar.v() & AnalyticsEvent.EVENT_TYPE_LIMIT) == 0) {
                gVar.i(aVar.f15602a, 0, 4, false);
                aVar.A(0);
                int iD = aVar.d();
                gVar.f17293f = 0;
                gVar.b(iD, false);
                gVar.i(aVar.f15602a, 0, 4, false);
                aVar.A(0);
                if (aVar.d() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void d(l lVar) {
        this.f17272f = lVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0285  */
    /* JADX WARN: Code duplicated, block: B:102:0x028d  */
    /* JADX WARN: Code duplicated, block: B:139:0x0360  */
    /* JADX WARN: Code duplicated, block: B:145:0x0379  */
    /* JADX WARN: Code duplicated, block: B:146:0x037d  */
    /* JADX WARN: Code duplicated, block: B:184:0x0388 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0159  */
    /* JADX WARN: Code duplicated, block: B:59:0x0161  */
    /* JADX WARN: Code duplicated, block: B:94:0x0271  */
    @Override // com.google.android.exoplayer2.extractor.j
    public final int f(k kVar, m mVar) throws ParserException, EOFException, InterruptedIOException {
        long j2;
        long j3;
        int i2;
        long j4;
        boolean z;
        boolean z2;
        boolean z3;
        long j5;
        com.google.android.exoplayer2.util.c.j(this.f17272f);
        while (true) {
            int i3 = this.f17273g;
            if (i3 == 1) {
                com.bumptech.glide.util.a aVar = this.b;
                if (!((g) kVar).m(aVar.f15602a, 0, 9, true)) {
                    return -1;
                }
                aVar.A(0);
                aVar.B(4);
                int iQ = aVar.q();
                boolean z4 = (iQ & 4) != 0;
                boolean z5 = (iQ & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new a(this.f17272f.y(8, 1), 2);
                }
                if (z5 && this.p == null) {
                    this.p = new d(this.f17272f.y(9, 2));
                }
                this.f17272f.x();
                this.f17276j = aVar.d() - 5;
                this.f17273g = 2;
            } else if (i3 == 2) {
                ((g) kVar).w(this.f17276j);
                this.f17276j = 0;
                this.f17273g = 3;
            } else if (i3 == 3) {
                com.bumptech.glide.util.a aVar2 = this.f17269c;
                if (!((g) kVar).m(aVar2.f15602a, 0, 11, true)) {
                    return -1;
                }
                aVar2.A(0);
                this.f17277k = aVar2.q();
                this.f17278l = aVar2.s();
                this.f17279m = aVar2.s();
                this.f17279m = (((long) (aVar2.q() << 24)) | this.f17279m) * 1000;
                aVar2.B(3);
                this.f17273g = 4;
            } else {
                if (i3 != 4) {
                    kotlinx.io.a.z();
                    return 0;
                }
                boolean z6 = this.f17274h;
                c cVar = this.f17271e;
                if (z6) {
                    j2 = this.f17275i + this.f17279m;
                } else {
                    if (cVar.f17280c == -9223372036854775807L) {
                        j3 = 0;
                    } else {
                        j2 = this.f17279m;
                    }
                    i2 = this.f17277k;
                    if (i2 == 8 || this.o == null) {
                        int i4 = 4;
                        if (i2 == 9 || this.p == null) {
                            j4 = -9223372036854775807L;
                            if (i2 == 18 || this.n) {
                                ((g) kVar).w(this.f17278l);
                                z = false;
                                z2 = false;
                            } else {
                                com.bumptech.glide.util.a aVarB = b(kVar);
                                cVar.getClass();
                                if (aVarB.q() == 2 && "onMetaData".equals(c.y(aVarB)) && aVarB.a() != 0 && aVarB.q() == 8) {
                                    HashMap mapX = c.x(aVarB);
                                    Object obj = mapX.get("duration");
                                    if (obj instanceof Double) {
                                        double dDoubleValue = ((Double) obj).doubleValue();
                                        if (dDoubleValue > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                            cVar.f17280c = (long) (dDoubleValue * 1000000.0d);
                                        }
                                    }
                                    Object obj2 = mapX.get("keyframes");
                                    if (obj2 instanceof Map) {
                                        Map map = (Map) obj2;
                                        Object obj3 = map.get("filepositions");
                                        Object obj4 = map.get("times");
                                        if ((obj3 instanceof List) && (obj4 instanceof List)) {
                                            List list = (List) obj3;
                                            List list2 = (List) obj4;
                                            int size = list2.size();
                                            cVar.f17281d = new long[size];
                                            cVar.f17282e = new long[size];
                                            for (int i5 = 0; i5 < size; i5++) {
                                                Object obj5 = list.get(i5);
                                                Object obj6 = list2.get(i5);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    cVar.f17281d = new long[0];
                                                    cVar.f17282e = new long[0];
                                                    break;
                                                }
                                                cVar.f17281d[i5] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                                cVar.f17282e[i5] = ((Double) obj5).longValue();
                                            }
                                        }
                                    }
                                }
                                long j6 = cVar.f17280c;
                                if (j6 != -9223372036854775807L) {
                                    this.f17272f.v(new q(j6, cVar.f17282e, cVar.f17281d));
                                    this.n = true;
                                }
                                z2 = true;
                                z = false;
                            }
                        } else {
                            if (!this.n) {
                                this.f17272f.v(new n(-9223372036854775807L));
                                this.n = true;
                            }
                            d dVar = this.p;
                            com.bumptech.glide.util.a aVarB2 = b(kVar);
                            dVar.getClass();
                            int iQ2 = aVarB2.q();
                            int i6 = (iQ2 >> 4) & 15;
                            int i7 = iQ2 & 15;
                            if (i7 != 7) {
                                final String strI = a1.i(39, i7, "Video format not supported: ");
                                throw new ParserException(strI) { // from class: com.google.android.exoplayer2.extractor.flv.TagPayloadReader$UnsupportedFormatException
                                };
                            }
                            dVar.f17288h = i6;
                            if (i6 != 5) {
                                com.bumptech.glide.util.a aVar3 = dVar.f17283c;
                                v vVar = (v) dVar.b;
                                com.bumptech.glide.util.a aVar4 = dVar.f17284d;
                                int iQ3 = aVarB2.q();
                                byte[] bArr = aVarB2.f15602a;
                                int i8 = aVarB2.b;
                                j4 = -9223372036854775807L;
                                int i9 = i8 + 1;
                                aVarB2.b = i9;
                                int i10 = ((bArr[i8] & 255) << 24) >> 8;
                                int i11 = i8 + 2;
                                aVarB2.b = i11;
                                int i12 = ((bArr[i9] & 255) << 8) | i10;
                                aVarB2.b = i8 + 3;
                                long j7 = (((long) ((bArr[i11] & 255) | i12)) * 1000) + j3;
                                if (iQ3 != 0 || dVar.f17286f) {
                                    if (iQ3 == 1 && dVar.f17286f) {
                                        int i13 = dVar.f17288h == 1 ? 1 : 0;
                                        if (dVar.f17287g || i13 != 0) {
                                            byte[] bArr2 = aVar4.f15602a;
                                            bArr2[0] = 0;
                                            bArr2[1] = 0;
                                            bArr2[2] = 0;
                                            int i14 = 4 - dVar.f17285e;
                                            int i15 = 0;
                                            while (aVarB2.a() > 0) {
                                                aVarB2.c(i14, aVar4.f15602a, dVar.f17285e);
                                                aVar4.A(0);
                                                int iT = aVar4.t();
                                                aVar3.A(0);
                                                vVar.c(i4, aVar3);
                                                vVar.c(iT, aVarB2);
                                                i15 = i15 + 4 + iT;
                                                i4 = 4;
                                            }
                                            ((v) dVar.b).e(j7, i13, i15, 0, null);
                                            dVar.f17287g = true;
                                            z3 = true;
                                        }
                                    }
                                    z = z3;
                                    z2 = true;
                                } else {
                                    byte[] bArr3 = new byte[aVarB2.a()];
                                    com.bumptech.glide.util.a aVar5 = new com.bumptech.glide.util.a(bArr3);
                                    aVarB2.c(0, bArr3, aVarB2.a());
                                    com.google.android.exoplayer2.video.a aVarA = com.google.android.exoplayer2.video.a.a(aVar5);
                                    dVar.f17285e = aVarA.b;
                                    n0 n0Var = new n0();
                                    n0Var.f18067k = "video/avc";
                                    n0Var.f18064h = aVarA.f19787f;
                                    n0Var.p = aVarA.f19784c;
                                    n0Var.q = aVarA.f19785d;
                                    n0Var.t = aVarA.f19786e;
                                    n0Var.f18069m = aVarA.f19783a;
                                    vVar.b(new o0(n0Var));
                                    dVar.f17286f = true;
                                }
                                z3 = false;
                                if (z3) {
                                }
                                z2 = true;
                            } else {
                                j4 = -9223372036854775807L;
                            }
                            z2 = true;
                        }
                    } else {
                        if (!this.n) {
                            this.f17272f.v(new n(-9223372036854775807L));
                            this.n = true;
                        }
                        a aVar6 = this.o;
                        com.bumptech.glide.util.a aVarB3 = b(kVar);
                        v vVar2 = (v) aVar6.b;
                        if (aVar6.f17265c) {
                            aVarB3.B(1);
                        } else {
                            int iQ4 = aVarB3.q();
                            int i16 = (iQ4 >> 4) & 15;
                            aVar6.f17267e = i16;
                            if (i16 == 2) {
                                int i17 = a.f17264f[(iQ4 >> 2) & 3];
                                n0 n0Var2 = new n0();
                                n0Var2.f18067k = "audio/mpeg";
                                n0Var2.x = 1;
                                n0Var2.y = i17;
                                vVar2.b(new o0(n0Var2));
                                aVar6.f17266d = true;
                            } else if (i16 == 7 || i16 == 8) {
                                String str = i16 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw";
                                n0 n0Var3 = new n0();
                                n0Var3.f18067k = str;
                                n0Var3.x = 1;
                                n0Var3.y = 8000;
                                vVar2.b(new o0(n0Var3));
                                aVar6.f17266d = true;
                            } else if (i16 != 10) {
                                final String strI2 = a1.i(39, i16, "Audio format not supported: ");
                                throw new ParserException(strI2) { // from class: com.google.android.exoplayer2.extractor.flv.TagPayloadReader$UnsupportedFormatException
                                };
                            }
                            aVar6.f17265c = true;
                        }
                        v vVar3 = (v) aVar6.b;
                        if (aVar6.f17267e == 2) {
                            int iA = aVarB3.a();
                            vVar3.c(iA, aVarB3);
                            ((v) aVar6.b).e(j3, 1, iA, 0, null);
                        } else {
                            int iQ5 = aVarB3.q();
                            if (iQ5 != 0 || aVar6.f17266d) {
                                if (aVar6.f17267e != 10 || iQ5 == 1) {
                                    int iA2 = aVarB3.a();
                                    vVar3.c(iA2, aVarB3);
                                    ((v) aVar6.b).e(j3, 1, iA2, 0, null);
                                }
                                z2 = true;
                                j4 = -9223372036854775807L;
                            } else {
                                int iA3 = aVarB3.a();
                                byte[] bArr4 = new byte[iA3];
                                aVarB3.c(0, bArr4, iA3);
                                in.swiggy.android.mxn.grid.helpers.i iVarF = com.google.android.exoplayer2.audio.a.f(new x(bArr4, iA3), false);
                                n0 n0Var4 = new n0();
                                n0Var4.f18067k = "audio/mp4a-latm";
                                n0Var4.f18064h = (String) iVarF.f59419c;
                                n0Var4.x = iVarF.b;
                                n0Var4.y = iVarF.f59418a;
                                n0Var4.f18069m = Collections.singletonList(bArr4);
                                vVar3.b(new o0(n0Var4));
                                aVar6.f17266d = true;
                            }
                            z = false;
                            z2 = true;
                            j4 = -9223372036854775807L;
                        }
                        z = true;
                        z2 = true;
                        j4 = -9223372036854775807L;
                    }
                    if (!this.f17274h && z) {
                        this.f17274h = true;
                        if (cVar.f17280c == j4) {
                            j5 = -this.f17279m;
                        } else {
                            j5 = 0;
                        }
                        this.f17275i = j5;
                    }
                    this.f17276j = 4;
                    this.f17273g = 2;
                    if (z2) {
                        return 0;
                    }
                }
                j3 = j2;
                i2 = this.f17277k;
                if (i2 == 8) {
                    int i18 = 4;
                    if (i2 == 9) {
                        j4 = -9223372036854775807L;
                        if (i2 == 18) {
                            ((g) kVar).w(this.f17278l);
                            z = false;
                            z2 = false;
                        } else {
                            ((g) kVar).w(this.f17278l);
                            z = false;
                            z2 = false;
                        }
                    } else {
                        j4 = -9223372036854775807L;
                        if (i2 == 18) {
                            ((g) kVar).w(this.f17278l);
                            z = false;
                            z2 = false;
                        } else {
                            ((g) kVar).w(this.f17278l);
                            z = false;
                            z2 = false;
                        }
                    }
                } else {
                    int i19 = 4;
                    if (i2 == 9) {
                        j4 = -9223372036854775807L;
                        if (i2 == 18) {
                            ((g) kVar).w(this.f17278l);
                            z = false;
                            z2 = false;
                        } else {
                            ((g) kVar).w(this.f17278l);
                            z = false;
                            z2 = false;
                        }
                    } else {
                        j4 = -9223372036854775807L;
                        if (i2 == 18) {
                            ((g) kVar).w(this.f17278l);
                            z = false;
                            z2 = false;
                        } else {
                            ((g) kVar).w(this.f17278l);
                            z = false;
                            z2 = false;
                        }
                    }
                }
                if (!this.f17274h) {
                    this.f17274h = true;
                    if (cVar.f17280c == j4) {
                        j5 = -this.f17279m;
                    } else {
                        j5 = 0;
                    }
                    this.f17275i = j5;
                }
                this.f17276j = 4;
                this.f17273g = 2;
                if (z2) {
                    return 0;
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void release() {
    }
}
