package com.google.android.exoplayer2.extractor.mkv;

import android.util.Pair;
import android.util.SparseArray;
import androidx.compose.foundation.gestures.k0;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.extractor.j;
import com.google.android.exoplayer2.extractor.k;
import com.google.android.exoplayer2.extractor.l;
import com.google.android.exoplayer2.extractor.m;
import com.google.android.exoplayer2.extractor.n;
import com.google.android.exoplayer2.extractor.s;
import com.google.android.exoplayer2.extractor.u;
import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.extractor.w;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.util.x;
import com.google.android.exoplayer2.video.f;
import com.google.android.gms.auth.api.signin.internal.h;
import com.google.common.base.i;
import com.google.common.collect.ImmutableList;
import com.google.firebase.FirebaseError;
import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.util.Constants;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements j {
    public static final byte[] b0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] c0;
    public static final byte[] d0;
    public static final byte[] e0;
    public static final UUID f0;
    public static final Map g0;
    public long A;
    public long B;
    public androidx.compose.ui.input.pointer.util.b C;
    public androidx.compose.ui.input.pointer.util.b D;
    public boolean E;
    public boolean F;
    public int G;
    public long H;
    public long I;
    public int J;
    public int K;
    public int[] L;
    public int M;
    public int N;
    public int O;
    public int P;
    public boolean Q;
    public int R;
    public int S;
    public int T;
    public boolean U;
    public boolean V;
    public boolean W;
    public int X;
    public byte Y;
    public boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f17332a;
    public l a0;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseArray f17333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f17334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17336f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17337g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17338h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17339i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17340j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17341k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17342l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17343m;
    public final com.bumptech.glide.util.a n;
    public ByteBuffer o;
    public long p;
    public long q;
    public long r;
    public long s;
    public long t;
    public c u;
    public boolean v;
    public int w;
    public long x;
    public boolean y;
    public long z;

    static {
        int i2 = x.f19759a;
        c0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(i.f22913c);
        d0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        e0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        f0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap map = new HashMap();
        com.airbnb.lottie.compose.a.w(0, map, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        com.airbnb.lottie.compose.a.w(180, map, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        g0 = Collections.unmodifiableMap(map);
    }

    public d(int i2) {
        b bVar = new b();
        this.q = -1L;
        this.r = -9223372036854775807L;
        this.s = -9223372036854775807L;
        this.t = -9223372036854775807L;
        this.z = -1L;
        this.A = -1L;
        this.B = -9223372036854775807L;
        this.f17332a = bVar;
        bVar.f17316d = new h(this, 27);
        this.f17334d = (i2 & 1) == 0;
        this.b = new e();
        this.f17333c = new SparseArray();
        this.f17337g = new com.bumptech.glide.util.a(4);
        this.f17338h = new com.bumptech.glide.util.a(ByteBuffer.allocate(4).putInt(-1).array());
        this.f17339i = new com.bumptech.glide.util.a(4);
        this.f17335e = new com.bumptech.glide.util.a(com.google.android.exoplayer2.util.b.f19695a);
        this.f17336f = new com.bumptech.glide.util.a(4);
        this.f17340j = new com.bumptech.glide.util.a();
        this.f17341k = new com.bumptech.glide.util.a();
        this.f17342l = new com.bumptech.glide.util.a(8);
        this.f17343m = new com.bumptech.glide.util.a();
        this.n = new com.bumptech.glide.util.a();
        this.L = new int[1];
    }

    public static byte[] h(long j2, long j3, String str) {
        com.google.android.exoplayer2.util.c.e(j2 != -9223372036854775807L);
        int i2 = (int) (j2 / 3600000000L);
        long j4 = j2 - (((long) (i2 * 3600)) * Constants.Network.MAX_PAYLOAD_SIZE);
        int i3 = (int) (j4 / 60000000);
        long j5 = j4 - (((long) (i3 * 60)) * Constants.Network.MAX_PAYLOAD_SIZE);
        int i4 = (int) (j5 / Constants.Network.MAX_PAYLOAD_SIZE);
        String str2 = String.format(Locale.US, str, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf((int) ((j5 - (((long) i4) * Constants.Network.MAX_PAYLOAD_SIZE)) / j3)));
        int i5 = x.f19759a;
        return str2.getBytes(i.f22913c);
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void a(long j2, long j3) {
        this.B = -9223372036854775807L;
        this.G = 0;
        b bVar = this.f17332a;
        bVar.f17317e = 0;
        bVar.b.clear();
        e eVar = bVar.f17315c;
        eVar.b = 0;
        eVar.f17346c = 0;
        e eVar2 = this.b;
        eVar2.b = 0;
        eVar2.f17346c = 0;
        j();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.f17333c;
            if (i2 >= sparseArray.size()) {
                return;
            }
            w wVar = ((c) sparseArray.valueAt(i2)).T;
            if (wVar != null) {
                wVar.b = false;
                wVar.f17775c = 0;
            }
            i2++;
        }
    }

    public final void b(int i2) {
        if (this.C == null || this.D == null) {
            StringBuilder sb = new StringBuilder(37);
            sb.append("Element ");
            sb.append(i2);
            sb.append(" must be in a Cues");
            throw ParserException.a(sb.toString(), null);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final boolean c(k kVar) throws EOFException, InterruptedIOException {
        k0 k0Var = new k0(4);
        com.bumptech.glide.util.a aVar = (com.bumptech.glide.util.a) k0Var.f3388c;
        g gVar = (g) kVar;
        long j2 = gVar.f17290c;
        long j3 = FileUtils.ONE_KB;
        if (j2 != -1 && j2 <= FileUtils.ONE_KB) {
            j3 = j2;
        }
        int i2 = (int) j3;
        gVar.i(aVar.f15602a, 0, 4, false);
        k0Var.b = 4;
        for (long jR = aVar.r(); jR != 440786851; jR = ((jR << 8) & (-256)) | ((long) (aVar.f15602a[0] & 255))) {
            int i3 = k0Var.b + 1;
            k0Var.b = i3;
            if (i3 == i2) {
                return false;
            }
            gVar.i(aVar.f15602a, 0, 1, false);
        }
        long jI = k0Var.i(gVar);
        long j4 = k0Var.b;
        if (jI != Long.MIN_VALUE && (j2 == -1 || j4 + jI < j2)) {
            while (true) {
                long j5 = k0Var.b;
                long j6 = j4 + jI;
                if (j5 < j6) {
                    if (k0Var.i(gVar) == Long.MIN_VALUE) {
                        break;
                    }
                    long jI2 = k0Var.i(gVar);
                    if (jI2 < 0 || jI2 > 2147483647L) {
                        break;
                    }
                    if (jI2 != 0) {
                        int i4 = (int) jI2;
                        gVar.b(i4, false);
                        k0Var.b += i4;
                    }
                } else if (j5 == j6) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void d(l lVar) {
        this.a0 = lVar;
    }

    public final void e(int i2) {
        if (this.u != null) {
            return;
        }
        StringBuilder sb = new StringBuilder(43);
        sb.append("Element ");
        sb.append(i2);
        sb.append(" must be in a TrackEntry");
        throw ParserException.a(sb.toString(), null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:230:0x039c  */
    /* JADX WARN: Code duplicated, block: B:516:0x0913  */
    /* JADX WARN: Code duplicated, block: B:521:0x0928  */
    /* JADX WARN: Code duplicated, block: B:522:0x092a  */
    /* JADX WARN: Code duplicated, block: B:525:0x093b  */
    /* JADX WARN: Code duplicated, block: B:526:0x0948  */
    /* JADX WARN: Code duplicated, block: B:528:0x094e  */
    /* JADX WARN: Code duplicated, block: B:530:0x0952  */
    /* JADX WARN: Code duplicated, block: B:532:0x0957  */
    /* JADX WARN: Code duplicated, block: B:535:0x095f  */
    /* JADX WARN: Code duplicated, block: B:537:0x0964  */
    /* JADX WARN: Code duplicated, block: B:540:0x0969  */
    /* JADX WARN: Code duplicated, block: B:543:0x0977  */
    /* JADX WARN: Code duplicated, block: B:546:0x097d  */
    /* JADX WARN: Code duplicated, block: B:548:0x0983  */
    /* JADX WARN: Code duplicated, block: B:568:0x0a37  */
    /* JADX WARN: Code duplicated, block: B:570:0x0a44  */
    /* JADX WARN: Code duplicated, block: B:573:0x0a49  */
    /* JADX WARN: Code duplicated, block: B:576:0x0a5e  */
    /* JADX WARN: Code duplicated, block: B:579:0x0a64  */
    /* JADX WARN: Code duplicated, block: B:598:0x0ab1  */
    /* JADX WARN: Code duplicated, block: B:600:0x0acb  */
    /* JADX WARN: Code duplicated, block: B:602:0x0ad1  */
    /* JADX WARN: Code duplicated, block: B:618:0x0afd  */
    /* JADX WARN: Code duplicated, block: B:820:0x0f3a  */
    /* JADX WARN: Code duplicated, block: B:824:0x0f52  */
    /* JADX WARN: Code duplicated, block: B:826:0x0f5a  */
    /* JADX WARN: Code duplicated, block: B:830:0x0f67  */
    /* JADX WARN: Code duplicated, block: B:880:0x0f45 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:881:0x0f62 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:883:0x0f6d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:884:0x0f6d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x01e3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v52, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v53 */
    /* JADX WARN: Type inference failed for: r10v54, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v57, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v63 */
    /* JADX WARN: Type inference failed for: r5v33, types: [com.google.android.exoplayer2.extractor.g] */
    @Override // com.google.android.exoplayer2.extractor.j
    public final int f(k kVar, m mVar) throws ParserException, EOFException, InterruptedIOException {
        k kVar2;
        boolean z;
        int i2;
        boolean z2;
        boolean z3;
        String str;
        ?? r5;
        int i3;
        int iA;
        boolean z4;
        d dVar;
        long j2;
        long j3;
        byte b;
        int i4;
        List listSingletonList;
        int i5;
        int i6;
        List list;
        Exception exc;
        Pair pair;
        String str2;
        String str3;
        List list2;
        List listP;
        List list3;
        List list4;
        List list5;
        byte[] bArr;
        int i7;
        n0 n0Var;
        boolean zJ;
        int i8;
        int i9;
        int i10;
        float f2;
        com.google.android.exoplayer2.video.b bVar;
        String str4;
        int iIntValue;
        int i11;
        byte[] bArr2;
        int i12;
        int i13;
        int i14;
        String str5;
        com.amazon.android.apay.commonlibrary.instrumentationlib.encryptor.a aVarC;
        List list6;
        s nVar;
        int i15;
        long[] jArrCopyOf;
        d dVar2 = this;
        dVar2.F = false;
        boolean z5 = true;
        boolean z6 = true;
        while (z6 && !dVar2.F) {
            b bVar2 = dVar2.f17332a;
            ArrayDeque arrayDeque = bVar2.b;
            e eVar = bVar2.f17315c;
            com.google.android.exoplayer2.util.c.j(bVar2.f17316d);
            while (true) {
                a aVar = (a) arrayDeque.peek();
                if (aVar == null || ((g) kVar).f17291d < aVar.b) {
                    ?? r1 = 0;
                    if (bVar2.f17317e == 0) {
                        kVar2 = kVar;
                        int i16 = 4;
                        long jB = eVar.b(kVar2, true, false, 4);
                        if (jB == -2) {
                            byte[] bArr3 = bVar2.f17314a;
                            ((g) kVar2).f17293f = 0;
                            while (true) {
                                r5 = (g) kVar2;
                                r5.i(bArr3, r1, i16, r1);
                                byte b2 = bArr3[r1];
                                int i17 = 0;
                                while (true) {
                                    if (i17 >= 8) {
                                        i3 = -1;
                                    } else if ((e.f17344d[i17] & ((long) b2)) != 0) {
                                        i3 = i17 + 1;
                                    } else {
                                        i17++;
                                    }
                                }
                                if (i3 != -1 && i3 <= 4) {
                                    iA = (int) e.a(i3, false, bArr3);
                                    Object obj = bVar2.f17316d.b;
                                    if (iA == 357149030 || iA == 524531317 || iA == 475249515 || iA == 374648427) {
                                    }
                                }
                                r5.w(1);
                                r1 = 0;
                                i16 = 4;
                            }
                            r5.w(i3);
                            jB = iA;
                        }
                        z = true;
                        if (jB == -1) {
                            z6 = false;
                            z2 = false;
                        } else {
                            bVar2.f17318f = (int) jB;
                            bVar2.f17317e = 1;
                        }
                        if (z6) {
                            j2 = ((g) kVar2).f17291d;
                            dVar = this;
                            if (dVar.y) {
                                dVar.A = j2;
                                mVar.f17312a = dVar.z;
                                dVar.y = z2;
                                return 1;
                            }
                            z4 = true;
                            if (dVar.v) {
                                j3 = dVar.A;
                                if (j3 != -1) {
                                    mVar.f17312a = j3;
                                    dVar.A = -1L;
                                    return 1;
                                }
                            } else {
                                continue;
                            }
                        } else {
                            z4 = true;
                            dVar = this;
                        }
                        dVar2 = dVar;
                        z5 = z4;
                    } else {
                        kVar2 = kVar;
                        z = true;
                    }
                    if (bVar2.f17317e == z) {
                        bVar2.f17319g = eVar.b(kVar2, false, z, 8);
                        bVar2.f17317e = 2;
                    }
                    h hVar = bVar2.f17316d;
                    int i18 = bVar2.f17318f;
                    Object obj2 = hVar.b;
                    switch (i18) {
                        case 131:
                        case 136:
                        case 155:
                        case 159:
                        case 176:
                        case 179:
                        case 186:
                        case 215:
                        case 231:
                        case 238:
                        case 241:
                        case 251:
                        case 16871:
                        case 16980:
                        case 17029:
                        case 17143:
                        case 18401:
                        case 18408:
                        case 20529:
                        case 20530:
                        case 21420:
                        case 21432:
                        case 21680:
                        case 21682:
                        case 21690:
                        case 21930:
                        case 21945:
                        case 21946:
                        case 21947:
                        case 21948:
                        case 21949:
                        case 21998:
                        case 22186:
                        case 22203:
                        case 25188:
                        case 30321:
                        case 2352003:
                        case 2807729:
                            i2 = 2;
                            break;
                        case 134:
                        case FirebaseError.ERROR_WEAK_PASSWORD /* 17026 */:
                        case 21358:
                        case 2274716:
                            i2 = 3;
                            break;
                        case 160:
                        case 166:
                        case 174:
                        case 183:
                        case 187:
                        case 224:
                        case 225:
                        case 16868:
                        case 18407:
                        case 19899:
                        case 20532:
                        case 20533:
                        case 21936:
                        case 21968:
                        case 25152:
                        case 28032:
                        case 30113:
                        case 30320:
                        case 290298740:
                        case 357149030:
                        case 374648427:
                        case 408125543:
                        case 440786851:
                        case 475249515:
                        case 524531317:
                            i2 = 1;
                            break;
                        case 161:
                        case 163:
                        case 165:
                        case 16877:
                        case 16981:
                        case 18402:
                        case 21419:
                        case 25506:
                        case 30322:
                            i2 = 4;
                            break;
                        case 181:
                        case 17545:
                        case 21969:
                        case 21970:
                        case 21971:
                        case 21972:
                        case 21973:
                        case 21974:
                        case 21975:
                        case 21976:
                        case 21977:
                        case 21978:
                        case 30323:
                        case 30324:
                        case 30325:
                            i2 = 5;
                            break;
                        default:
                            i2 = 0;
                            break;
                    }
                    if (i2 != 0) {
                        if (i2 == 1) {
                            long j4 = ((g) kVar2).f17291d;
                            arrayDeque.push(new a(i18, bVar2.f17319g + j4));
                            h hVar2 = bVar2.f17316d;
                            int i19 = bVar2.f17318f;
                            long j5 = bVar2.f17319g;
                            d dVar3 = (d) hVar2.b;
                            com.google.android.exoplayer2.util.c.j(dVar3.a0);
                            if (i19 != 160) {
                                if (i19 == 174) {
                                    c cVar = new c();
                                    cVar.f17331m = -1;
                                    cVar.n = -1;
                                    cVar.o = -1;
                                    cVar.p = -1;
                                    cVar.q = 0;
                                    cVar.r = -1;
                                    cVar.s = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                    cVar.t = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                    cVar.u = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                    cVar.v = null;
                                    cVar.w = -1;
                                    cVar.x = false;
                                    cVar.y = -1;
                                    cVar.z = -1;
                                    cVar.A = -1;
                                    cVar.B = 1000;
                                    cVar.C = 200;
                                    cVar.D = -1.0f;
                                    cVar.E = -1.0f;
                                    cVar.F = -1.0f;
                                    cVar.G = -1.0f;
                                    cVar.H = -1.0f;
                                    cVar.I = -1.0f;
                                    cVar.J = -1.0f;
                                    cVar.K = -1.0f;
                                    cVar.L = -1.0f;
                                    cVar.M = -1.0f;
                                    cVar.O = 1;
                                    cVar.P = -1;
                                    cVar.Q = 8000;
                                    cVar.R = 0L;
                                    cVar.S = 0L;
                                    cVar.V = true;
                                    cVar.W = "eng";
                                    dVar3.u = cVar;
                                } else if (i19 == 187) {
                                    z2 = false;
                                    dVar3.E = false;
                                } else if (i19 == 19899) {
                                    dVar3.w = -1;
                                    dVar3.x = -1L;
                                } else if (i19 == 20533) {
                                    dVar3.e(i19);
                                    dVar3.u.f17326h = true;
                                } else if (i19 == 21968) {
                                    dVar3.e(i19);
                                    dVar3.u.x = true;
                                } else if (i19 == 408125543) {
                                    long j6 = dVar3.q;
                                    if (j6 != -1 && j6 != j4) {
                                        throw ParserException.a("Multiple Segment elements not supported", null);
                                    }
                                    dVar3.q = j4;
                                    dVar3.p = j5;
                                } else if (i19 == 475249515) {
                                    dVar3.C = new androidx.compose.ui.input.pointer.util.b(1);
                                    dVar3.D = new androidx.compose.ui.input.pointer.util.b(1);
                                } else if (i19 == 524531317 && !dVar3.v) {
                                    if (!dVar3.f17334d || dVar3.z == -1) {
                                        dVar3.a0.v(new n(dVar3.t));
                                        dVar3.v = true;
                                    } else {
                                        dVar3.y = true;
                                    }
                                }
                                z2 = false;
                            } else {
                                z2 = false;
                                dVar3.Q = false;
                            }
                            bVar2.f17317e = z2 ? 1 : 0;
                        } else if (i2 == 2) {
                            long j7 = bVar2.f17319g;
                            if (j7 > 8) {
                                StringBuilder sb = new StringBuilder(42);
                                sb.append("Invalid integer size: ");
                                sb.append(j7);
                                throw ParserException.a(sb.toString(), null);
                            }
                            hVar.R(i18, bVar2.a(kVar2, (int) j7));
                            z3 = false;
                            bVar2.f17317e = 0;
                        } else if (i2 == 3) {
                            long j8 = bVar2.f17319g;
                            if (j8 > 2147483647L) {
                                StringBuilder sb2 = new StringBuilder(41);
                                sb2.append("String element size: ");
                                sb2.append(j8);
                                throw ParserException.a(sb2.toString(), null);
                            }
                            int i20 = (int) j8;
                            if (i20 == 0) {
                                str = "";
                            } else {
                                byte[] bArr4 = new byte[i20];
                                ((g) kVar2).m(bArr4, 0, i20, false);
                                while (i20 > 0 && bArr4[i20 - 1] == 0) {
                                    i20--;
                                }
                                str = new String(bArr4, 0, i20);
                            }
                            d dVar4 = (d) hVar.b;
                            if (i18 == 134) {
                                dVar4.e(i18);
                                dVar4.u.b = str;
                            } else if (i18 != 17026) {
                                if (i18 == 21358) {
                                    dVar4.e(i18);
                                    dVar4.u.f17320a = str;
                                } else if (i18 == 2274716) {
                                    dVar4.e(i18);
                                    dVar4.u.W = str;
                                }
                            } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                                StringBuilder sb3 = new StringBuilder(str.length() + 22);
                                sb3.append("DocType ");
                                sb3.append(str);
                                sb3.append(" not supported");
                                throw ParserException.a(sb3.toString(), null);
                            }
                            z3 = false;
                            bVar2.f17317e = 0;
                        } else if (i2 == 4) {
                            hVar.D(i18, (int) bVar2.f17319g, kVar2);
                            z3 = false;
                            bVar2.f17317e = 0;
                        } else {
                            if (i2 != 5) {
                                StringBuilder sb4 = new StringBuilder(32);
                                sb4.append("Invalid element type ");
                                sb4.append(i2);
                                throw ParserException.a(sb4.toString(), null);
                            }
                            long j9 = bVar2.f17319g;
                            if (j9 != 4 && j9 != 8) {
                                StringBuilder sb5 = new StringBuilder(40);
                                sb5.append("Invalid float size: ");
                                sb5.append(j9);
                                throw ParserException.a(sb5.toString(), null);
                            }
                            int i21 = (int) j9;
                            long jA = bVar2.a(kVar2, i21);
                            double dIntBitsToFloat = i21 == 4 ? Float.intBitsToFloat((int) jA) : Double.longBitsToDouble(jA);
                            d dVar5 = (d) hVar.b;
                            if (i18 == 181) {
                                dVar5.e(i18);
                                dVar5.u.Q = (int) dIntBitsToFloat;
                            } else if (i18 != 17545) {
                                switch (i18) {
                                    case 21969:
                                        dVar5.e(i18);
                                        dVar5.u.D = (float) dIntBitsToFloat;
                                        break;
                                    case 21970:
                                        dVar5.e(i18);
                                        dVar5.u.E = (float) dIntBitsToFloat;
                                        break;
                                    case 21971:
                                        dVar5.e(i18);
                                        dVar5.u.F = (float) dIntBitsToFloat;
                                        break;
                                    case 21972:
                                        dVar5.e(i18);
                                        dVar5.u.G = (float) dIntBitsToFloat;
                                        break;
                                    case 21973:
                                        dVar5.e(i18);
                                        dVar5.u.H = (float) dIntBitsToFloat;
                                        break;
                                    case 21974:
                                        dVar5.e(i18);
                                        dVar5.u.I = (float) dIntBitsToFloat;
                                        break;
                                    case 21975:
                                        dVar5.e(i18);
                                        dVar5.u.J = (float) dIntBitsToFloat;
                                        break;
                                    case 21976:
                                        dVar5.e(i18);
                                        dVar5.u.K = (float) dIntBitsToFloat;
                                        break;
                                    case 21977:
                                        dVar5.e(i18);
                                        dVar5.u.L = (float) dIntBitsToFloat;
                                        break;
                                    case 21978:
                                        dVar5.e(i18);
                                        dVar5.u.M = (float) dIntBitsToFloat;
                                        break;
                                    default:
                                        switch (i18) {
                                            case 30323:
                                                dVar5.e(i18);
                                                dVar5.u.s = (float) dIntBitsToFloat;
                                                break;
                                            case 30324:
                                                dVar5.e(i18);
                                                dVar5.u.t = (float) dIntBitsToFloat;
                                                break;
                                            case 30325:
                                                dVar5.e(i18);
                                                dVar5.u.u = (float) dIntBitsToFloat;
                                                break;
                                        }
                                        break;
                                }
                            } else {
                                dVar5.s = (long) dIntBitsToFloat;
                            }
                            z3 = false;
                            bVar2.f17317e = 0;
                        }
                        z6 = true;
                        if (z6) {
                            j2 = ((g) kVar2).f17291d;
                            dVar = this;
                            if (dVar.y) {
                                dVar.A = j2;
                                mVar.f17312a = dVar.z;
                                dVar.y = z2;
                                return 1;
                            }
                            z4 = true;
                            if (dVar.v) {
                                j3 = dVar.A;
                                if (j3 != -1) {
                                    mVar.f17312a = j3;
                                    dVar.A = -1L;
                                    return 1;
                                }
                            } else {
                                continue;
                            }
                        } else {
                            z4 = true;
                            dVar = this;
                        }
                        dVar2 = dVar;
                        z5 = z4;
                    } else {
                        ((g) kVar2).w((int) bVar2.f17319g);
                        bVar2.f17317e = 0;
                        z5 = true;
                    }
                } else {
                    h hVar3 = bVar2.f17316d;
                    int i22 = ((a) arrayDeque.pop()).f17313a;
                    d dVar6 = (d) hVar3.b;
                    SparseArray sparseArray = dVar6.f17333c;
                    com.google.android.exoplayer2.util.c.j(dVar6.a0);
                    if (i22 == 160) {
                        if (dVar6.G == 2) {
                            int i23 = 0;
                            for (int i24 = 0; i24 < dVar6.K; i24++) {
                                i23 += dVar6.L[i24];
                            }
                            c cVar2 = (c) sparseArray.get(dVar6.M);
                            cVar2.X.getClass();
                            int i25 = 0;
                            while (i25 < dVar6.K) {
                                long j10 = dVar6.H + ((long) ((cVar2.f17323e * i25) / 1000));
                                int i26 = dVar6.O;
                                if (i25 == 0 && !dVar6.Q) {
                                    i26 |= 1;
                                }
                                int i27 = dVar6.L[i25];
                                int i28 = i23 - i27;
                                dVar6.g(cVar2, j10, i26, i27, i28);
                                i25++;
                                i23 = i28;
                            }
                            z3 = false;
                            dVar6.G = 0;
                        }
                        kVar2 = kVar;
                    } else if (i22 == 174) {
                        c cVar3 = dVar6.u;
                        com.google.android.exoplayer2.util.c.j(cVar3);
                        String str6 = cVar3.b;
                        if (str6 == null) {
                            throw ParserException.a("CodecId is missing in TrackEntry element", null);
                        }
                        switch (str6) {
                            case "V_MPEG4/ISO/AP":
                            case "V_MPEG4/ISO/SP":
                            case "A_MS/ACM":
                            case "A_TRUEHD":
                            case "A_VORBIS":
                            case "A_MPEG/L2":
                            case "A_MPEG/L3":
                            case "V_MS/VFW/FOURCC":
                            case "S_DVBSUB":
                            case "V_MPEG4/ISO/ASP":
                            case "V_MPEG4/ISO/AVC":
                            case "S_VOBSUB":
                            case "A_DTS/LOSSLESS":
                            case "A_AAC":
                            case "A_AC3":
                            case "A_DTS":
                            case "V_AV1":
                            case "V_VP8":
                            case "V_VP9":
                            case "S_HDMV/PGS":
                            case "V_THEORA":
                            case "A_DTS/EXPRESS":
                            case "A_PCM/FLOAT/IEEE":
                            case "A_PCM/INT/BIG":
                            case "A_PCM/INT/LIT":
                            case "S_TEXT/ASS":
                            case "V_MPEGH/ISO/HEVC":
                            case "S_TEXT/WEBVTT":
                            case "S_TEXT/UTF8":
                            case "V_MPEG2":
                            case "A_EAC3":
                            case "A_FLAC":
                            case "A_OPUS":
                                l lVar = dVar6.a0;
                                int i29 = cVar3.f17321c;
                                switch (str6) {
                                    case "V_MPEG4/ISO/AP":
                                        b = 0;
                                        break;
                                    case "V_MPEG4/ISO/SP":
                                        b = 1;
                                        break;
                                    case "A_MS/ACM":
                                        b = 2;
                                        break;
                                    case "A_TRUEHD":
                                        b = 3;
                                        break;
                                    case "A_VORBIS":
                                        b = 4;
                                        break;
                                    case "A_MPEG/L2":
                                        b = 5;
                                        break;
                                    case "A_MPEG/L3":
                                        b = 6;
                                        break;
                                    case "V_MS/VFW/FOURCC":
                                        b = 7;
                                        break;
                                    case "S_DVBSUB":
                                        b = 8;
                                        break;
                                    case "V_MPEG4/ISO/ASP":
                                        b = 9;
                                        break;
                                    case "V_MPEG4/ISO/AVC":
                                        b = 10;
                                        break;
                                    case "S_VOBSUB":
                                        b = 11;
                                        break;
                                    case "A_DTS/LOSSLESS":
                                        b = 12;
                                        break;
                                    case "A_AAC":
                                        b = 13;
                                        break;
                                    case "A_AC3":
                                        b = 14;
                                        break;
                                    case "A_DTS":
                                        b = 15;
                                        break;
                                    case "V_AV1":
                                        b = 16;
                                        break;
                                    case "V_VP8":
                                        b = 17;
                                        break;
                                    case "V_VP9":
                                        b = 18;
                                        break;
                                    case "S_HDMV/PGS":
                                        b = 19;
                                        break;
                                    case "V_THEORA":
                                        b = 20;
                                        break;
                                    case "A_DTS/EXPRESS":
                                        b = 21;
                                        break;
                                    case "A_PCM/FLOAT/IEEE":
                                        b = 22;
                                        break;
                                    case "A_PCM/INT/BIG":
                                        b = 23;
                                        break;
                                    case "A_PCM/INT/LIT":
                                        b = 24;
                                        break;
                                    case "S_TEXT/ASS":
                                        b = 25;
                                        break;
                                    case "V_MPEGH/ISO/HEVC":
                                        b = 26;
                                        break;
                                    case "S_TEXT/WEBVTT":
                                        b = 27;
                                        break;
                                    case "S_TEXT/UTF8":
                                        b = 28;
                                        break;
                                    case "V_MPEG2":
                                        b = 29;
                                        break;
                                    case "A_EAC3":
                                        b = 30;
                                        break;
                                    case "A_FLAC":
                                        b = 31;
                                        break;
                                    case "A_OPUS":
                                        b = 32;
                                        break;
                                    default:
                                        b = -1;
                                        break;
                                }
                                String str7 = "video/x-unknown";
                                byte b3 = b;
                                ?? r10 = ". Setting mimeType to audio/x-unknown";
                                switch (b3) {
                                    case 0:
                                    case 1:
                                    case 9:
                                        i4 = 90;
                                        byte[] bArr5 = cVar3.f17329k;
                                        str7 = "video/mp4v-es";
                                        listSingletonList = bArr5 == null ? null : Collections.singletonList(bArr5);
                                        i5 = -1;
                                        i6 = -1;
                                        list = listSingletonList;
                                        str3 = null;
                                        list5 = list;
                                        bArr = cVar3.N;
                                        if (bArr != null && (aVarC = com.amazon.android.apay.commonlibrary.instrumentationlib.encryptor.a.c(new com.bumptech.glide.util.a(bArr))) != null) {
                                            str3 = aVarC.f14652a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z7 = cVar3.V;
                                        if (cVar3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i30 = (z7 ? 1 : 0) | i7;
                                        n0Var = new n0();
                                        zJ = com.google.android.exoplayer2.util.m.j(str7);
                                        Map map = g0;
                                        if (zJ) {
                                            n0Var.x = cVar3.O;
                                            n0Var.y = cVar3.Q;
                                            n0Var.z = i5;
                                            i8 = 1;
                                        } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                            if (cVar3.q == 0) {
                                                i13 = cVar3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = cVar3.f17331m;
                                                }
                                                cVar3.o = i13;
                                                i14 = cVar3.p;
                                                if (i14 == -1) {
                                                    i14 = cVar3.n;
                                                }
                                                cVar3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = cVar3.o;
                                            if (i10 != i9 || (i12 = cVar3.p) == i9) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = (cVar3.n * i10) / (cVar3.f17331m * i12);
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.D != -1.0f || cVar3.E == -1.0f || cVar3.F == -1.0f || cVar3.G == -1.0f || cVar3.H == -1.0f || cVar3.I == -1.0f || cVar3.J == -1.0f || cVar3.K == -1.0f || cVar3.L == -1.0f || cVar3.M == -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = new byte[25];
                                                    ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr2).order(ByteOrder.LITTLE_ENDIAN);
                                                    byteBufferOrder.put((byte) 0);
                                                    byteBufferOrder.putShort((short) ((cVar3.D * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((cVar3.E * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((cVar3.F * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((cVar3.G * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((cVar3.H * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((cVar3.I * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((cVar3.J * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) ((cVar3.K * 50000.0f) + 0.5f));
                                                    byteBufferOrder.putShort((short) (cVar3.L + 0.5f));
                                                    byteBufferOrder.putShort((short) (cVar3.M + 0.5f));
                                                    byteBufferOrder.putShort((short) cVar3.B);
                                                    byteBufferOrder.putShort((short) cVar3.C);
                                                }
                                                bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f17320a;
                                            if (str4 == null && map.containsKey(str4)) {
                                                iIntValue = ((Integer) map.get(cVar3.f17320a)).intValue();
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.r == 0 || Float.compare(cVar3.s, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) != 0 || Float.compare(cVar3.t, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) != 0) {
                                                i11 = iIntValue;
                                            } else if (Float.compare(cVar3.u, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) == 0) {
                                                i11 = 0;
                                            } else if (Float.compare(cVar3.t, 90.0f) == 0) {
                                                i11 = i4;
                                            } else if (Float.compare(cVar3.t, -180.0f) == 0 || Float.compare(cVar3.t, 180.0f) == 0) {
                                                i11 = 180;
                                            } else if (Float.compare(cVar3.t, -90.0f) == 0) {
                                                i11 = 270;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            n0Var.p = cVar3.f17331m;
                                            n0Var.q = cVar3.n;
                                            n0Var.t = f2;
                                            n0Var.s = i11;
                                            n0Var.u = cVar3.v;
                                            n0Var.v = cVar3.w;
                                            n0Var.w = bVar;
                                            i8 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7) && !"text/x-ssa".equals(str7) && !"text/vtt".equals(str7) && !"application/vobsub".equals(str7) && !"application/pgs".equals(str7) && !"application/dvbsubs".equals(str7)) {
                                                throw ParserException.a("Unexpected MIME type.", null);
                                            }
                                            i8 = 3;
                                        }
                                        str5 = cVar3.f17320a;
                                        if (str5 != null && !map.containsKey(str5)) {
                                            n0Var.b = cVar3.f17320a;
                                        }
                                        n0Var.f18058a = Integer.toString(i29);
                                        n0Var.f18067k = str7;
                                        n0Var.f18068l = i6;
                                        n0Var.f18059c = cVar3.W;
                                        n0Var.f18060d = i30;
                                        n0Var.f18069m = list5;
                                        n0Var.f18064h = str3;
                                        n0Var.n = cVar3.f17330l;
                                        o0 o0Var = new o0(n0Var);
                                        v vVarY = lVar.y(cVar3.f17321c, i8);
                                        cVar3.X = vVarY;
                                        vVarY.b(o0Var);
                                        sparseArray.put(cVar3.f17321c, cVar3);
                                        dVar6 = dVar6;
                                        break;
                                    case 2:
                                        lVar = lVar;
                                        i4 = 90;
                                        com.bumptech.glide.util.a aVar2 = new com.bumptech.glide.util.a(cVar3.a(str6));
                                        try {
                                            int iJ = aVar2.j();
                                            if (iJ != 1) {
                                                if (iJ == 65534) {
                                                    aVar2.A(24);
                                                    long jK = aVar2.k();
                                                    UUID uuid = f0;
                                                    if (jK != uuid.getMostSignificantBits() || aVar2.k() != uuid.getLeastSignificantBits()) {
                                                    }
                                                    str7 = "audio/x-unknown";
                                                    i5 = -1;
                                                    i6 = -1;
                                                    list = null;
                                                    str3 = null;
                                                    list5 = list;
                                                    bArr = cVar3.N;
                                                    if (bArr != null) {
                                                        str3 = aVarC.f14652a;
                                                        str7 = "video/dolby-vision";
                                                    }
                                                    boolean z8 = cVar3.V;
                                                    if (cVar3.U) {
                                                        i7 = 2;
                                                    } else {
                                                        i7 = 0;
                                                    }
                                                    int i31 = (z8 ? 1 : 0) | i7;
                                                    n0Var = new n0();
                                                    zJ = com.google.android.exoplayer2.util.m.j(str7);
                                                    Map map2 = g0;
                                                    if (zJ) {
                                                        n0Var.x = cVar3.O;
                                                        n0Var.y = cVar3.Q;
                                                        n0Var.z = i5;
                                                        i8 = 1;
                                                    } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                                        if (cVar3.q == 0) {
                                                            i13 = cVar3.o;
                                                            i9 = -1;
                                                            if (i13 == -1) {
                                                                i13 = cVar3.f17331m;
                                                            }
                                                            cVar3.o = i13;
                                                            i14 = cVar3.p;
                                                            if (i14 == -1) {
                                                                i14 = cVar3.n;
                                                            }
                                                            cVar3.p = i14;
                                                        } else {
                                                            i9 = -1;
                                                        }
                                                        i10 = cVar3.o;
                                                        if (i10 != i9) {
                                                            f2 = -1.0f;
                                                        } else {
                                                            f2 = -1.0f;
                                                        }
                                                        if (cVar3.x) {
                                                            if (cVar3.D != -1.0f) {
                                                                bArr2 = null;
                                                            } else {
                                                                bArr2 = null;
                                                            }
                                                            bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                                        } else {
                                                            bVar = null;
                                                        }
                                                        str4 = cVar3.f17320a;
                                                        if (str4 == null) {
                                                            iIntValue = -1;
                                                        } else {
                                                            iIntValue = -1;
                                                        }
                                                        if (cVar3.r == 0) {
                                                            i11 = iIntValue;
                                                        } else {
                                                            i11 = iIntValue;
                                                        }
                                                        n0Var.p = cVar3.f17331m;
                                                        n0Var.q = cVar3.n;
                                                        n0Var.t = f2;
                                                        n0Var.s = i11;
                                                        n0Var.u = cVar3.v;
                                                        n0Var.v = cVar3.w;
                                                        n0Var.w = bVar;
                                                        i8 = 2;
                                                    } else {
                                                        if ("application/x-subrip".equals(str7)) {
                                                        }
                                                        i8 = 3;
                                                    }
                                                    str5 = cVar3.f17320a;
                                                    if (str5 != null) {
                                                        n0Var.b = cVar3.f17320a;
                                                    }
                                                    n0Var.f18058a = Integer.toString(i29);
                                                    n0Var.f18067k = str7;
                                                    n0Var.f18068l = i6;
                                                    n0Var.f18059c = cVar3.W;
                                                    n0Var.f18060d = i31;
                                                    n0Var.f18069m = list5;
                                                    n0Var.f18064h = str3;
                                                    n0Var.n = cVar3.f17330l;
                                                    o0 o0Var2 = new o0(n0Var);
                                                    v vVarY2 = lVar.y(cVar3.f17321c, i8);
                                                    cVar3.X = vVarY2;
                                                    vVarY2.b(o0Var2);
                                                    sparseArray.put(cVar3.f17321c, cVar3);
                                                    dVar6 = dVar6;
                                                }
                                                LogInstrumentation.w("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to ".concat("audio/x-unknown"));
                                                str7 = "audio/x-unknown";
                                                i5 = -1;
                                                i6 = -1;
                                                list = null;
                                                str3 = null;
                                                list5 = list;
                                                bArr = cVar3.N;
                                                if (bArr != null) {
                                                    str3 = aVarC.f14652a;
                                                    str7 = "video/dolby-vision";
                                                }
                                                boolean z9 = cVar3.V;
                                                if (cVar3.U) {
                                                    i7 = 2;
                                                } else {
                                                    i7 = 0;
                                                }
                                                int i32 = (z9 ? 1 : 0) | i7;
                                                n0Var = new n0();
                                                zJ = com.google.android.exoplayer2.util.m.j(str7);
                                                Map map3 = g0;
                                                if (zJ) {
                                                    n0Var.x = cVar3.O;
                                                    n0Var.y = cVar3.Q;
                                                    n0Var.z = i5;
                                                    i8 = 1;
                                                } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                                    if (cVar3.q == 0) {
                                                        i13 = cVar3.o;
                                                        i9 = -1;
                                                        if (i13 == -1) {
                                                            i13 = cVar3.f17331m;
                                                        }
                                                        cVar3.o = i13;
                                                        i14 = cVar3.p;
                                                        if (i14 == -1) {
                                                            i14 = cVar3.n;
                                                        }
                                                        cVar3.p = i14;
                                                    } else {
                                                        i9 = -1;
                                                    }
                                                    i10 = cVar3.o;
                                                    if (i10 != i9) {
                                                        f2 = -1.0f;
                                                    } else {
                                                        f2 = -1.0f;
                                                    }
                                                    if (cVar3.x) {
                                                        if (cVar3.D != -1.0f) {
                                                            bArr2 = null;
                                                        } else {
                                                            bArr2 = null;
                                                        }
                                                        bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                                    } else {
                                                        bVar = null;
                                                    }
                                                    str4 = cVar3.f17320a;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (cVar3.r == 0) {
                                                        i11 = iIntValue;
                                                    } else {
                                                        i11 = iIntValue;
                                                    }
                                                    n0Var.p = cVar3.f17331m;
                                                    n0Var.q = cVar3.n;
                                                    n0Var.t = f2;
                                                    n0Var.s = i11;
                                                    n0Var.u = cVar3.v;
                                                    n0Var.v = cVar3.w;
                                                    n0Var.w = bVar;
                                                    i8 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str7)) {
                                                    }
                                                    i8 = 3;
                                                }
                                                str5 = cVar3.f17320a;
                                                if (str5 != null) {
                                                    n0Var.b = cVar3.f17320a;
                                                }
                                                n0Var.f18058a = Integer.toString(i29);
                                                n0Var.f18067k = str7;
                                                n0Var.f18068l = i6;
                                                n0Var.f18059c = cVar3.W;
                                                n0Var.f18060d = i32;
                                                n0Var.f18069m = list5;
                                                n0Var.f18064h = str3;
                                                n0Var.n = cVar3.f17330l;
                                                o0 o0Var3 = new o0(n0Var);
                                                v vVarY3 = lVar.y(cVar3.f17321c, i8);
                                                cVar3.X = vVarY3;
                                                vVarY3.b(o0Var3);
                                                sparseArray.put(cVar3.f17321c, cVar3);
                                                dVar6 = dVar6;
                                                break;
                                            }
                                            int iT = x.t(cVar3.P);
                                            if (iT == 0) {
                                                int i33 = cVar3.P;
                                                StringBuilder sb6 = new StringBuilder(75);
                                                sb6.append("Unsupported PCM bit depth: ");
                                                sb6.append(i33);
                                                sb6.append(". Setting mimeType to audio/x-unknown");
                                                LogInstrumentation.w("MatroskaExtractor", sb6.toString());
                                                str7 = "audio/x-unknown";
                                                i5 = -1;
                                            } else {
                                                i5 = iT;
                                                str7 = "audio/raw";
                                            }
                                            i6 = -1;
                                            list = null;
                                            str3 = null;
                                            list5 = list;
                                            bArr = cVar3.N;
                                            if (bArr != null) {
                                                str3 = aVarC.f14652a;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z10 = cVar3.V;
                                            if (cVar3.U) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i34 = (z10 ? 1 : 0) | i7;
                                            n0Var = new n0();
                                            zJ = com.google.android.exoplayer2.util.m.j(str7);
                                            Map map4 = g0;
                                            if (zJ) {
                                                n0Var.x = cVar3.O;
                                                n0Var.y = cVar3.Q;
                                                n0Var.z = i5;
                                                i8 = 1;
                                            } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                                if (cVar3.q == 0) {
                                                    i13 = cVar3.o;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = cVar3.f17331m;
                                                    }
                                                    cVar3.o = i13;
                                                    i14 = cVar3.p;
                                                    if (i14 == -1) {
                                                        i14 = cVar3.n;
                                                    }
                                                    cVar3.p = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = cVar3.o;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (cVar3.x) {
                                                    if (cVar3.D != -1.0f) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = null;
                                                    }
                                                    bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                                } else {
                                                    bVar = null;
                                                }
                                                str4 = cVar3.f17320a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (cVar3.r == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                n0Var.p = cVar3.f17331m;
                                                n0Var.q = cVar3.n;
                                                n0Var.t = f2;
                                                n0Var.s = i11;
                                                n0Var.u = cVar3.v;
                                                n0Var.v = cVar3.w;
                                                n0Var.w = bVar;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = cVar3.f17320a;
                                            if (str5 != null) {
                                                n0Var.b = cVar3.f17320a;
                                            }
                                            n0Var.f18058a = Integer.toString(i29);
                                            n0Var.f18067k = str7;
                                            n0Var.f18068l = i6;
                                            n0Var.f18059c = cVar3.W;
                                            n0Var.f18060d = i34;
                                            n0Var.f18069m = list5;
                                            n0Var.f18064h = str3;
                                            n0Var.n = cVar3.f17330l;
                                            o0 o0Var4 = new o0(n0Var);
                                            v vVarY4 = lVar.y(cVar3.f17321c, i8);
                                            cVar3.X = vVarY4;
                                            vVarY4.b(o0Var4);
                                            sparseArray.put(cVar3.f17321c, cVar3);
                                            dVar6 = dVar6;
                                        } catch (ArrayIndexOutOfBoundsException unused) {
                                            throw ParserException.a("Error parsing MS/ACM codec private", null);
                                        }
                                        break;
                                    case 3:
                                        lVar = lVar;
                                        i4 = 90;
                                        cVar3.T = new w();
                                        str7 = "audio/true-hd";
                                        i5 = -1;
                                        i6 = -1;
                                        list = null;
                                        str3 = null;
                                        list5 = list;
                                        bArr = cVar3.N;
                                        if (bArr != null) {
                                            str3 = aVarC.f14652a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z11 = cVar3.V;
                                        if (cVar3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i35 = (z11 ? 1 : 0) | i7;
                                        n0Var = new n0();
                                        zJ = com.google.android.exoplayer2.util.m.j(str7);
                                        Map map5 = g0;
                                        if (zJ) {
                                            n0Var.x = cVar3.O;
                                            n0Var.y = cVar3.Q;
                                            n0Var.z = i5;
                                            i8 = 1;
                                        } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                            if (cVar3.q == 0) {
                                                i13 = cVar3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = cVar3.f17331m;
                                                }
                                                cVar3.o = i13;
                                                i14 = cVar3.p;
                                                if (i14 == -1) {
                                                    i14 = cVar3.n;
                                                }
                                                cVar3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = cVar3.o;
                                            if (i10 != i9) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f17320a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            n0Var.p = cVar3.f17331m;
                                            n0Var.q = cVar3.n;
                                            n0Var.t = f2;
                                            n0Var.s = i11;
                                            n0Var.u = cVar3.v;
                                            n0Var.v = cVar3.w;
                                            n0Var.w = bVar;
                                            i8 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = cVar3.f17320a;
                                        if (str5 != null) {
                                            n0Var.b = cVar3.f17320a;
                                        }
                                        n0Var.f18058a = Integer.toString(i29);
                                        n0Var.f18067k = str7;
                                        n0Var.f18068l = i6;
                                        n0Var.f18059c = cVar3.W;
                                        n0Var.f18060d = i35;
                                        n0Var.f18069m = list5;
                                        n0Var.f18064h = str3;
                                        n0Var.n = cVar3.f17330l;
                                        o0 o0Var5 = new o0(n0Var);
                                        v vVarY5 = lVar.y(cVar3.f17321c, i8);
                                        cVar3.X = vVarY5;
                                        vVarY5.b(o0Var5);
                                        sparseArray.put(cVar3.f17321c, cVar3);
                                        dVar6 = dVar6;
                                        break;
                                    case 4:
                                        lVar = lVar;
                                        i4 = 90;
                                        byte[] bArrA = cVar3.a(str6);
                                        try {
                                            try {
                                                if (bArrA[0] != 2) {
                                                    throw ParserException.a("Error parsing vorbis codec private", null);
                                                }
                                                int i36 = 0;
                                                int i37 = 1;
                                                while (true) {
                                                    int i38 = bArrA[i37] & 255;
                                                    if (i38 != 255) {
                                                        int i39 = i36 + i38;
                                                        int i40 = i37 + 1;
                                                        int i41 = 0;
                                                        while (true) {
                                                            int i42 = bArrA[i40] & 255;
                                                            if (i42 != 255) {
                                                                int i43 = i40 + 1;
                                                                int i44 = i41 + i42;
                                                                if (bArrA[i43] != 1) {
                                                                    throw ParserException.a("Error parsing vorbis codec private", null);
                                                                }
                                                                byte[] bArr6 = new byte[i39];
                                                                System.arraycopy(bArrA, i43, bArr6, 0, i39);
                                                                int i45 = i43 + i39;
                                                                if (bArrA[i45] != 3) {
                                                                    throw ParserException.a("Error parsing vorbis codec private", null);
                                                                }
                                                                int i46 = i45 + i44;
                                                                if (bArrA[i46] != 5) {
                                                                    throw ParserException.a("Error parsing vorbis codec private", null);
                                                                }
                                                                byte[] bArr7 = new byte[bArrA.length - i46];
                                                                System.arraycopy(bArrA, i46, bArr7, 0, bArrA.length - i46);
                                                                ArrayList arrayList = new ArrayList(2);
                                                                arrayList.add(bArr6);
                                                                arrayList.add(bArr7);
                                                                str7 = "audio/vorbis";
                                                                i6 = 8192;
                                                                list = arrayList;
                                                                i5 = -1;
                                                                str3 = null;
                                                                list5 = list;
                                                                bArr = cVar3.N;
                                                                if (bArr != null) {
                                                                    str3 = aVarC.f14652a;
                                                                    str7 = "video/dolby-vision";
                                                                }
                                                                boolean z12 = cVar3.V;
                                                                if (cVar3.U) {
                                                                    i7 = 2;
                                                                } else {
                                                                    i7 = 0;
                                                                }
                                                                int i310 = (z12 ? 1 : 0) | i7;
                                                                n0Var = new n0();
                                                                zJ = com.google.android.exoplayer2.util.m.j(str7);
                                                                Map map6 = g0;
                                                                if (zJ) {
                                                                    n0Var.x = cVar3.O;
                                                                    n0Var.y = cVar3.Q;
                                                                    n0Var.z = i5;
                                                                    i8 = 1;
                                                                } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                                                    if (cVar3.q == 0) {
                                                                        i13 = cVar3.o;
                                                                        i9 = -1;
                                                                        if (i13 == -1) {
                                                                            i13 = cVar3.f17331m;
                                                                        }
                                                                        cVar3.o = i13;
                                                                        i14 = cVar3.p;
                                                                        if (i14 == -1) {
                                                                            i14 = cVar3.n;
                                                                        }
                                                                        cVar3.p = i14;
                                                                    } else {
                                                                        i9 = -1;
                                                                    }
                                                                    i10 = cVar3.o;
                                                                    if (i10 != i9) {
                                                                        f2 = -1.0f;
                                                                    } else {
                                                                        f2 = -1.0f;
                                                                    }
                                                                    if (cVar3.x) {
                                                                        if (cVar3.D != -1.0f) {
                                                                            bArr2 = null;
                                                                        } else {
                                                                            bArr2 = null;
                                                                        }
                                                                        bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                                                    } else {
                                                                        bVar = null;
                                                                    }
                                                                    str4 = cVar3.f17320a;
                                                                    if (str4 == null) {
                                                                        iIntValue = -1;
                                                                    } else {
                                                                        iIntValue = -1;
                                                                    }
                                                                    if (cVar3.r == 0) {
                                                                        i11 = iIntValue;
                                                                    } else {
                                                                        i11 = iIntValue;
                                                                    }
                                                                    n0Var.p = cVar3.f17331m;
                                                                    n0Var.q = cVar3.n;
                                                                    n0Var.t = f2;
                                                                    n0Var.s = i11;
                                                                    n0Var.u = cVar3.v;
                                                                    n0Var.v = cVar3.w;
                                                                    n0Var.w = bVar;
                                                                    i8 = 2;
                                                                } else {
                                                                    if ("application/x-subrip".equals(str7)) {
                                                                    }
                                                                    i8 = 3;
                                                                }
                                                                str5 = cVar3.f17320a;
                                                                if (str5 != null) {
                                                                    n0Var.b = cVar3.f17320a;
                                                                }
                                                                n0Var.f18058a = Integer.toString(i29);
                                                                n0Var.f18067k = str7;
                                                                n0Var.f18068l = i6;
                                                                n0Var.f18059c = cVar3.W;
                                                                n0Var.f18060d = i310;
                                                                n0Var.f18069m = list5;
                                                                n0Var.f18064h = str3;
                                                                n0Var.n = cVar3.f17330l;
                                                                o0 o0Var6 = new o0(n0Var);
                                                                v vVarY6 = lVar.y(cVar3.f17321c, i8);
                                                                cVar3.X = vVarY6;
                                                                vVarY6.b(o0Var6);
                                                                sparseArray.put(cVar3.f17321c, cVar3);
                                                                dVar6 = dVar6;
                                                            } else {
                                                                i41 += 255;
                                                                i40++;
                                                            }
                                                        }
                                                    } else {
                                                        i36 += 255;
                                                        i37++;
                                                    }
                                                }
                                            } catch (ArrayIndexOutOfBoundsException unused2) {
                                                throw ParserException.a("Error parsing vorbis codec private", r10);
                                            }
                                        } catch (ArrayIndexOutOfBoundsException unused3) {
                                            r10 = 0;
                                        }
                                        break;
                                    case 5:
                                        i4 = 90;
                                        str7 = "audio/mpeg-L2";
                                        i5 = -1;
                                        i6 = 4096;
                                        list = null;
                                        str3 = null;
                                        list5 = list;
                                        bArr = cVar3.N;
                                        if (bArr != null) {
                                            str3 = aVarC.f14652a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z13 = cVar3.V;
                                        if (cVar3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i311 = (z13 ? 1 : 0) | i7;
                                        n0Var = new n0();
                                        zJ = com.google.android.exoplayer2.util.m.j(str7);
                                        Map map7 = g0;
                                        if (zJ) {
                                            n0Var.x = cVar3.O;
                                            n0Var.y = cVar3.Q;
                                            n0Var.z = i5;
                                            i8 = 1;
                                        } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                            if (cVar3.q == 0) {
                                                i13 = cVar3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = cVar3.f17331m;
                                                }
                                                cVar3.o = i13;
                                                i14 = cVar3.p;
                                                if (i14 == -1) {
                                                    i14 = cVar3.n;
                                                }
                                                cVar3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = cVar3.o;
                                            if (i10 != i9) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f17320a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            n0Var.p = cVar3.f17331m;
                                            n0Var.q = cVar3.n;
                                            n0Var.t = f2;
                                            n0Var.s = i11;
                                            n0Var.u = cVar3.v;
                                            n0Var.v = cVar3.w;
                                            n0Var.w = bVar;
                                            i8 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = cVar3.f17320a;
                                        if (str5 != null) {
                                            n0Var.b = cVar3.f17320a;
                                        }
                                        n0Var.f18058a = Integer.toString(i29);
                                        n0Var.f18067k = str7;
                                        n0Var.f18068l = i6;
                                        n0Var.f18059c = cVar3.W;
                                        n0Var.f18060d = i311;
                                        n0Var.f18069m = list5;
                                        n0Var.f18064h = str3;
                                        n0Var.n = cVar3.f17330l;
                                        o0 o0Var7 = new o0(n0Var);
                                        v vVarY7 = lVar.y(cVar3.f17321c, i8);
                                        cVar3.X = vVarY7;
                                        vVarY7.b(o0Var7);
                                        sparseArray.put(cVar3.f17321c, cVar3);
                                        dVar6 = dVar6;
                                        break;
                                    case 6:
                                        i4 = 90;
                                        str7 = "audio/mpeg";
                                        i5 = -1;
                                        i6 = 4096;
                                        list = null;
                                        str3 = null;
                                        list5 = list;
                                        bArr = cVar3.N;
                                        if (bArr != null) {
                                            str3 = aVarC.f14652a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z14 = cVar3.V;
                                        if (cVar3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i312 = (z14 ? 1 : 0) | i7;
                                        n0Var = new n0();
                                        zJ = com.google.android.exoplayer2.util.m.j(str7);
                                        Map map8 = g0;
                                        if (zJ) {
                                            n0Var.x = cVar3.O;
                                            n0Var.y = cVar3.Q;
                                            n0Var.z = i5;
                                            i8 = 1;
                                        } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                            if (cVar3.q == 0) {
                                                i13 = cVar3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = cVar3.f17331m;
                                                }
                                                cVar3.o = i13;
                                                i14 = cVar3.p;
                                                if (i14 == -1) {
                                                    i14 = cVar3.n;
                                                }
                                                cVar3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = cVar3.o;
                                            if (i10 != i9) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f17320a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            n0Var.p = cVar3.f17331m;
                                            n0Var.q = cVar3.n;
                                            n0Var.t = f2;
                                            n0Var.s = i11;
                                            n0Var.u = cVar3.v;
                                            n0Var.v = cVar3.w;
                                            n0Var.w = bVar;
                                            i8 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = cVar3.f17320a;
                                        if (str5 != null) {
                                            n0Var.b = cVar3.f17320a;
                                        }
                                        n0Var.f18058a = Integer.toString(i29);
                                        n0Var.f18067k = str7;
                                        n0Var.f18068l = i6;
                                        n0Var.f18059c = cVar3.W;
                                        n0Var.f18060d = i312;
                                        n0Var.f18069m = list5;
                                        n0Var.f18064h = str3;
                                        n0Var.n = cVar3.f17330l;
                                        o0 o0Var8 = new o0(n0Var);
                                        v vVarY8 = lVar.y(cVar3.f17321c, i8);
                                        cVar3.X = vVarY8;
                                        vVarY8.b(o0Var8);
                                        sparseArray.put(cVar3.f17321c, cVar3);
                                        dVar6 = dVar6;
                                        break;
                                    case 7:
                                        i4 = 90;
                                        com.bumptech.glide.util.a aVar3 = new com.bumptech.glide.util.a(cVar3.a(str6));
                                        try {
                                            aVar3.B(16);
                                            long jH = aVar3.h();
                                            if (jH == 1482049860) {
                                                try {
                                                    pair = new Pair("video/divx", null);
                                                    str2 = null;
                                                } catch (ArrayIndexOutOfBoundsException unused4) {
                                                    exc = null;
                                                }
                                            } else {
                                                if (jH == 859189832) {
                                                    pair = new Pair("video/3gpp", null);
                                                } else {
                                                    if (jH == 826496599) {
                                                        int i47 = aVar3.b + 20;
                                                        byte[] bArr8 = aVar3.f15602a;
                                                        while (true) {
                                                            if (i47 < bArr8.length - 4) {
                                                                if (bArr8[i47] == 0 && bArr8[i47 + 1] == 0 && bArr8[i47 + 2] == 1) {
                                                                    if (bArr8[i47 + 3] == 15) {
                                                                        pair = new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArr8, i47, bArr8.length)));
                                                                    }
                                                                }
                                                                i47++;
                                                            } else {
                                                                exc = null;
                                                                try {
                                                                    throw ParserException.a("Failed to find FourCC VC1 initialization data", null);
                                                                } catch (ArrayIndexOutOfBoundsException unused5) {
                                                                }
                                                            }
                                                            throw ParserException.a("Error parsing FourCC private data", exc);
                                                        }
                                                    }
                                                    LogInstrumentation.w("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                                                    str2 = null;
                                                    pair = new Pair("video/x-unknown", null);
                                                }
                                                str2 = null;
                                            }
                                            str7 = (String) pair.first;
                                            str3 = str2;
                                            list2 = (List) pair.second;
                                            i5 = -1;
                                            i6 = -1;
                                            list5 = list2;
                                            bArr = cVar3.N;
                                            if (bArr != null) {
                                                str3 = aVarC.f14652a;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z15 = cVar3.V;
                                            if (cVar3.U) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i313 = (z15 ? 1 : 0) | i7;
                                            n0Var = new n0();
                                            zJ = com.google.android.exoplayer2.util.m.j(str7);
                                            Map map9 = g0;
                                            if (zJ) {
                                                n0Var.x = cVar3.O;
                                                n0Var.y = cVar3.Q;
                                                n0Var.z = i5;
                                                i8 = 1;
                                            } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                                if (cVar3.q == 0) {
                                                    i13 = cVar3.o;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = cVar3.f17331m;
                                                    }
                                                    cVar3.o = i13;
                                                    i14 = cVar3.p;
                                                    if (i14 == -1) {
                                                        i14 = cVar3.n;
                                                    }
                                                    cVar3.p = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = cVar3.o;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (cVar3.x) {
                                                    if (cVar3.D != -1.0f) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = null;
                                                    }
                                                    bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                                } else {
                                                    bVar = null;
                                                }
                                                str4 = cVar3.f17320a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (cVar3.r == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                n0Var.p = cVar3.f17331m;
                                                n0Var.q = cVar3.n;
                                                n0Var.t = f2;
                                                n0Var.s = i11;
                                                n0Var.u = cVar3.v;
                                                n0Var.v = cVar3.w;
                                                n0Var.w = bVar;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = cVar3.f17320a;
                                            if (str5 != null) {
                                                n0Var.b = cVar3.f17320a;
                                            }
                                            n0Var.f18058a = Integer.toString(i29);
                                            n0Var.f18067k = str7;
                                            n0Var.f18068l = i6;
                                            n0Var.f18059c = cVar3.W;
                                            n0Var.f18060d = i313;
                                            n0Var.f18069m = list5;
                                            n0Var.f18064h = str3;
                                            n0Var.n = cVar3.f17330l;
                                            o0 o0Var9 = new o0(n0Var);
                                            v vVarY9 = lVar.y(cVar3.f17321c, i8);
                                            cVar3.X = vVarY9;
                                            vVarY9.b(o0Var9);
                                            sparseArray.put(cVar3.f17321c, cVar3);
                                            dVar6 = dVar6;
                                        } catch (ArrayIndexOutOfBoundsException unused6) {
                                            exc = null;
                                        }
                                        break;
                                    case 8:
                                        i4 = 90;
                                        byte[] bArr9 = new byte[4];
                                        System.arraycopy(cVar3.a(str6), 0, bArr9, 0, 4);
                                        listSingletonList = ImmutableList.o(bArr9);
                                        str7 = "application/dvbsubs";
                                        i5 = -1;
                                        i6 = -1;
                                        list = listSingletonList;
                                        str3 = null;
                                        list5 = list;
                                        bArr = cVar3.N;
                                        if (bArr != null) {
                                            str3 = aVarC.f14652a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z16 = cVar3.V;
                                        if (cVar3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i314 = (z16 ? 1 : 0) | i7;
                                        n0Var = new n0();
                                        zJ = com.google.android.exoplayer2.util.m.j(str7);
                                        Map map10 = g0;
                                        if (zJ) {
                                            n0Var.x = cVar3.O;
                                            n0Var.y = cVar3.Q;
                                            n0Var.z = i5;
                                            i8 = 1;
                                        } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                            if (cVar3.q == 0) {
                                                i13 = cVar3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = cVar3.f17331m;
                                                }
                                                cVar3.o = i13;
                                                i14 = cVar3.p;
                                                if (i14 == -1) {
                                                    i14 = cVar3.n;
                                                }
                                                cVar3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = cVar3.o;
                                            if (i10 != i9) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f17320a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            n0Var.p = cVar3.f17331m;
                                            n0Var.q = cVar3.n;
                                            n0Var.t = f2;
                                            n0Var.s = i11;
                                            n0Var.u = cVar3.v;
                                            n0Var.v = cVar3.w;
                                            n0Var.w = bVar;
                                            i8 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = cVar3.f17320a;
                                        if (str5 != null) {
                                            n0Var.b = cVar3.f17320a;
                                        }
                                        n0Var.f18058a = Integer.toString(i29);
                                        n0Var.f18067k = str7;
                                        n0Var.f18068l = i6;
                                        n0Var.f18059c = cVar3.W;
                                        n0Var.f18060d = i314;
                                        n0Var.f18069m = list5;
                                        n0Var.f18064h = str3;
                                        n0Var.n = cVar3.f17330l;
                                        o0 o0Var10 = new o0(n0Var);
                                        v vVarY10 = lVar.y(cVar3.f17321c, i8);
                                        cVar3.X = vVarY10;
                                        vVarY10.b(o0Var10);
                                        sparseArray.put(cVar3.f17321c, cVar3);
                                        dVar6 = dVar6;
                                        break;
                                    case 10:
                                        i4 = 90;
                                        com.google.android.exoplayer2.video.a aVarA = com.google.android.exoplayer2.video.a.a(new com.bumptech.glide.util.a(cVar3.a(str6)));
                                        ArrayList arrayList2 = aVarA.f19783a;
                                        cVar3.Y = aVarA.b;
                                        str7 = "video/avc";
                                        str3 = aVarA.f19787f;
                                        list2 = arrayList2;
                                        i5 = -1;
                                        i6 = -1;
                                        list5 = list2;
                                        bArr = cVar3.N;
                                        if (bArr != null) {
                                            str3 = aVarC.f14652a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z17 = cVar3.V;
                                        if (cVar3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i315 = (z17 ? 1 : 0) | i7;
                                        n0Var = new n0();
                                        zJ = com.google.android.exoplayer2.util.m.j(str7);
                                        Map map11 = g0;
                                        if (zJ) {
                                            n0Var.x = cVar3.O;
                                            n0Var.y = cVar3.Q;
                                            n0Var.z = i5;
                                            i8 = 1;
                                        } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                            if (cVar3.q == 0) {
                                                i13 = cVar3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = cVar3.f17331m;
                                                }
                                                cVar3.o = i13;
                                                i14 = cVar3.p;
                                                if (i14 == -1) {
                                                    i14 = cVar3.n;
                                                }
                                                cVar3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = cVar3.o;
                                            if (i10 != i9) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f17320a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            n0Var.p = cVar3.f17331m;
                                            n0Var.q = cVar3.n;
                                            n0Var.t = f2;
                                            n0Var.s = i11;
                                            n0Var.u = cVar3.v;
                                            n0Var.v = cVar3.w;
                                            n0Var.w = bVar;
                                            i8 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = cVar3.f17320a;
                                        if (str5 != null) {
                                            n0Var.b = cVar3.f17320a;
                                        }
                                        n0Var.f18058a = Integer.toString(i29);
                                        n0Var.f18067k = str7;
                                        n0Var.f18068l = i6;
                                        n0Var.f18059c = cVar3.W;
                                        n0Var.f18060d = i315;
                                        n0Var.f18069m = list5;
                                        n0Var.f18064h = str3;
                                        n0Var.n = cVar3.f17330l;
                                        o0 o0Var11 = new o0(n0Var);
                                        v vVarY11 = lVar.y(cVar3.f17321c, i8);
                                        cVar3.X = vVarY11;
                                        vVarY11.b(o0Var11);
                                        sparseArray.put(cVar3.f17321c, cVar3);
                                        dVar6 = dVar6;
                                        break;
                                    case 11:
                                        i4 = 90;
                                        listSingletonList = ImmutableList.o(cVar3.a(str6));
                                        str7 = "application/vobsub";
                                        i5 = -1;
                                        i6 = -1;
                                        list = listSingletonList;
                                        str3 = null;
                                        list5 = list;
                                        bArr = cVar3.N;
                                        if (bArr != null) {
                                            str3 = aVarC.f14652a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z18 = cVar3.V;
                                        if (cVar3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i316 = (z18 ? 1 : 0) | i7;
                                        n0Var = new n0();
                                        zJ = com.google.android.exoplayer2.util.m.j(str7);
                                        Map map12 = g0;
                                        if (zJ) {
                                            n0Var.x = cVar3.O;
                                            n0Var.y = cVar3.Q;
                                            n0Var.z = i5;
                                            i8 = 1;
                                        } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                            if (cVar3.q == 0) {
                                                i13 = cVar3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = cVar3.f17331m;
                                                }
                                                cVar3.o = i13;
                                                i14 = cVar3.p;
                                                if (i14 == -1) {
                                                    i14 = cVar3.n;
                                                }
                                                cVar3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = cVar3.o;
                                            if (i10 != i9) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f17320a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            n0Var.p = cVar3.f17331m;
                                            n0Var.q = cVar3.n;
                                            n0Var.t = f2;
                                            n0Var.s = i11;
                                            n0Var.u = cVar3.v;
                                            n0Var.v = cVar3.w;
                                            n0Var.w = bVar;
                                            i8 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = cVar3.f17320a;
                                        if (str5 != null) {
                                            n0Var.b = cVar3.f17320a;
                                        }
                                        n0Var.f18058a = Integer.toString(i29);
                                        n0Var.f18067k = str7;
                                        n0Var.f18068l = i6;
                                        n0Var.f18059c = cVar3.W;
                                        n0Var.f18060d = i316;
                                        n0Var.f18069m = list5;
                                        n0Var.f18064h = str3;
                                        n0Var.n = cVar3.f17330l;
                                        o0 o0Var12 = new o0(n0Var);
                                        v vVarY12 = lVar.y(cVar3.f17321c, i8);
                                        cVar3.X = vVarY12;
                                        vVarY12.b(o0Var12);
                                        sparseArray.put(cVar3.f17321c, cVar3);
                                        dVar6 = dVar6;
                                        break;
                                    case 12:
                                        lVar = lVar;
                                        i4 = 90;
                                        str7 = "audio/vnd.dts.hd";
                                        i5 = -1;
                                        i6 = -1;
                                        list = null;
                                        str3 = null;
                                        list5 = list;
                                        bArr = cVar3.N;
                                        if (bArr != null) {
                                            str3 = aVarC.f14652a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z19 = cVar3.V;
                                        if (cVar3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i317 = (z19 ? 1 : 0) | i7;
                                        n0Var = new n0();
                                        zJ = com.google.android.exoplayer2.util.m.j(str7);
                                        Map map13 = g0;
                                        if (zJ) {
                                            n0Var.x = cVar3.O;
                                            n0Var.y = cVar3.Q;
                                            n0Var.z = i5;
                                            i8 = 1;
                                        } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                            if (cVar3.q == 0) {
                                                i13 = cVar3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = cVar3.f17331m;
                                                }
                                                cVar3.o = i13;
                                                i14 = cVar3.p;
                                                if (i14 == -1) {
                                                    i14 = cVar3.n;
                                                }
                                                cVar3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = cVar3.o;
                                            if (i10 != i9) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f17320a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            n0Var.p = cVar3.f17331m;
                                            n0Var.q = cVar3.n;
                                            n0Var.t = f2;
                                            n0Var.s = i11;
                                            n0Var.u = cVar3.v;
                                            n0Var.v = cVar3.w;
                                            n0Var.w = bVar;
                                            i8 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = cVar3.f17320a;
                                        if (str5 != null) {
                                            n0Var.b = cVar3.f17320a;
                                        }
                                        n0Var.f18058a = Integer.toString(i29);
                                        n0Var.f18067k = str7;
                                        n0Var.f18068l = i6;
                                        n0Var.f18059c = cVar3.W;
                                        n0Var.f18060d = i317;
                                        n0Var.f18069m = list5;
                                        n0Var.f18064h = str3;
                                        n0Var.n = cVar3.f17330l;
                                        o0 o0Var13 = new o0(n0Var);
                                        v vVarY13 = lVar.y(cVar3.f17321c, i8);
                                        cVar3.X = vVarY13;
                                        vVarY13.b(o0Var13);
                                        sparseArray.put(cVar3.f17321c, cVar3);
                                        dVar6 = dVar6;
                                        break;
                                    case 13:
                                        i4 = 90;
                                        List listSingletonList2 = Collections.singletonList(cVar3.a(str6));
                                        byte[] bArr10 = cVar3.f17329k;
                                        in.swiggy.android.mxn.grid.helpers.i iVarF = com.google.android.exoplayer2.audio.a.f(new com.google.android.exoplayer2.extractor.x(bArr10, bArr10.length), false);
                                        cVar3.Q = iVarF.f59418a;
                                        cVar3.O = iVarF.b;
                                        str7 = "audio/mp4a-latm";
                                        str3 = (String) iVarF.f59419c;
                                        i6 = -1;
                                        list6 = listSingletonList2;
                                        list5 = list6;
                                        i5 = -1;
                                        bArr = cVar3.N;
                                        if (bArr != null) {
                                            str3 = aVarC.f14652a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z110 = cVar3.V;
                                        if (cVar3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i318 = (z110 ? 1 : 0) | i7;
                                        n0Var = new n0();
                                        zJ = com.google.android.exoplayer2.util.m.j(str7);
                                        Map map14 = g0;
                                        if (zJ) {
                                            n0Var.x = cVar3.O;
                                            n0Var.y = cVar3.Q;
                                            n0Var.z = i5;
                                            i8 = 1;
                                        } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                            if (cVar3.q == 0) {
                                                i13 = cVar3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = cVar3.f17331m;
                                                }
                                                cVar3.o = i13;
                                                i14 = cVar3.p;
                                                if (i14 == -1) {
                                                    i14 = cVar3.n;
                                                }
                                                cVar3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = cVar3.o;
                                            if (i10 != i9) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f17320a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            n0Var.p = cVar3.f17331m;
                                            n0Var.q = cVar3.n;
                                            n0Var.t = f2;
                                            n0Var.s = i11;
                                            n0Var.u = cVar3.v;
                                            n0Var.v = cVar3.w;
                                            n0Var.w = bVar;
                                            i8 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = cVar3.f17320a;
                                        if (str5 != null) {
                                            n0Var.b = cVar3.f17320a;
                                        }
                                        n0Var.f18058a = Integer.toString(i29);
                                        n0Var.f18067k = str7;
                                        n0Var.f18068l = i6;
                                        n0Var.f18059c = cVar3.W;
                                        n0Var.f18060d = i318;
                                        n0Var.f18069m = list5;
                                        n0Var.f18064h = str3;
                                        n0Var.n = cVar3.f17330l;
                                        o0 o0Var14 = new o0(n0Var);
                                        v vVarY14 = lVar.y(cVar3.f17321c, i8);
                                        cVar3.X = vVarY14;
                                        vVarY14.b(o0Var14);
                                        sparseArray.put(cVar3.f17321c, cVar3);
                                        dVar6 = dVar6;
                                        break;
                                    case 14:
                                        lVar = lVar;
                                        i4 = 90;
                                        str7 = "audio/ac3";
                                        i5 = -1;
                                        i6 = -1;
                                        list = null;
                                        str3 = null;
                                        list5 = list;
                                        bArr = cVar3.N;
                                        if (bArr != null) {
                                            str3 = aVarC.f14652a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z111 = cVar3.V;
                                        if (cVar3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i319 = (z111 ? 1 : 0) | i7;
                                        n0Var = new n0();
                                        zJ = com.google.android.exoplayer2.util.m.j(str7);
                                        Map map15 = g0;
                                        if (zJ) {
                                            n0Var.x = cVar3.O;
                                            n0Var.y = cVar3.Q;
                                            n0Var.z = i5;
                                            i8 = 1;
                                        } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                            if (cVar3.q == 0) {
                                                i13 = cVar3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = cVar3.f17331m;
                                                }
                                                cVar3.o = i13;
                                                i14 = cVar3.p;
                                                if (i14 == -1) {
                                                    i14 = cVar3.n;
                                                }
                                                cVar3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = cVar3.o;
                                            if (i10 != i9) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f17320a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            n0Var.p = cVar3.f17331m;
                                            n0Var.q = cVar3.n;
                                            n0Var.t = f2;
                                            n0Var.s = i11;
                                            n0Var.u = cVar3.v;
                                            n0Var.v = cVar3.w;
                                            n0Var.w = bVar;
                                            i8 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = cVar3.f17320a;
                                        if (str5 != null) {
                                            n0Var.b = cVar3.f17320a;
                                        }
                                        n0Var.f18058a = Integer.toString(i29);
                                        n0Var.f18067k = str7;
                                        n0Var.f18068l = i6;
                                        n0Var.f18059c = cVar3.W;
                                        n0Var.f18060d = i319;
                                        n0Var.f18069m = list5;
                                        n0Var.f18064h = str3;
                                        n0Var.n = cVar3.f17330l;
                                        o0 o0Var15 = new o0(n0Var);
                                        v vVarY15 = lVar.y(cVar3.f17321c, i8);
                                        cVar3.X = vVarY15;
                                        vVarY15.b(o0Var15);
                                        sparseArray.put(cVar3.f17321c, cVar3);
                                        dVar6 = dVar6;
                                        break;
                                    case 15:
                                    case 21:
                                        lVar = lVar;
                                        i4 = 90;
                                        str7 = "audio/vnd.dts";
                                        i5 = -1;
                                        i6 = -1;
                                        list = null;
                                        str3 = null;
                                        list5 = list;
                                        bArr = cVar3.N;
                                        if (bArr != null) {
                                            str3 = aVarC.f14652a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z112 = cVar3.V;
                                        if (cVar3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i3110 = (z112 ? 1 : 0) | i7;
                                        n0Var = new n0();
                                        zJ = com.google.android.exoplayer2.util.m.j(str7);
                                        Map map16 = g0;
                                        if (zJ) {
                                            n0Var.x = cVar3.O;
                                            n0Var.y = cVar3.Q;
                                            n0Var.z = i5;
                                            i8 = 1;
                                        } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                            if (cVar3.q == 0) {
                                                i13 = cVar3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = cVar3.f17331m;
                                                }
                                                cVar3.o = i13;
                                                i14 = cVar3.p;
                                                if (i14 == -1) {
                                                    i14 = cVar3.n;
                                                }
                                                cVar3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = cVar3.o;
                                            if (i10 != i9) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f17320a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            n0Var.p = cVar3.f17331m;
                                            n0Var.q = cVar3.n;
                                            n0Var.t = f2;
                                            n0Var.s = i11;
                                            n0Var.u = cVar3.v;
                                            n0Var.v = cVar3.w;
                                            n0Var.w = bVar;
                                            i8 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = cVar3.f17320a;
                                        if (str5 != null) {
                                            n0Var.b = cVar3.f17320a;
                                        }
                                        n0Var.f18058a = Integer.toString(i29);
                                        n0Var.f18067k = str7;
                                        n0Var.f18068l = i6;
                                        n0Var.f18059c = cVar3.W;
                                        n0Var.f18060d = i3110;
                                        n0Var.f18069m = list5;
                                        n0Var.f18064h = str3;
                                        n0Var.n = cVar3.f17330l;
                                        o0 o0Var16 = new o0(n0Var);
                                        v vVarY16 = lVar.y(cVar3.f17321c, i8);
                                        cVar3.X = vVarY16;
                                        vVarY16.b(o0Var16);
                                        sparseArray.put(cVar3.f17321c, cVar3);
                                        dVar6 = dVar6;
                                        break;
                                    case 16:
                                        lVar = lVar;
                                        i4 = 90;
                                        str7 = "video/av01";
                                        i5 = -1;
                                        i6 = -1;
                                        list = null;
                                        str3 = null;
                                        list5 = list;
                                        bArr = cVar3.N;
                                        if (bArr != null) {
                                            str3 = aVarC.f14652a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z113 = cVar3.V;
                                        if (cVar3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i3111 = (z113 ? 1 : 0) | i7;
                                        n0Var = new n0();
                                        zJ = com.google.android.exoplayer2.util.m.j(str7);
                                        Map map17 = g0;
                                        if (zJ) {
                                            n0Var.x = cVar3.O;
                                            n0Var.y = cVar3.Q;
                                            n0Var.z = i5;
                                            i8 = 1;
                                        } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                            if (cVar3.q == 0) {
                                                i13 = cVar3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = cVar3.f17331m;
                                                }
                                                cVar3.o = i13;
                                                i14 = cVar3.p;
                                                if (i14 == -1) {
                                                    i14 = cVar3.n;
                                                }
                                                cVar3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = cVar3.o;
                                            if (i10 != i9) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f17320a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            n0Var.p = cVar3.f17331m;
                                            n0Var.q = cVar3.n;
                                            n0Var.t = f2;
                                            n0Var.s = i11;
                                            n0Var.u = cVar3.v;
                                            n0Var.v = cVar3.w;
                                            n0Var.w = bVar;
                                            i8 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = cVar3.f17320a;
                                        if (str5 != null) {
                                            n0Var.b = cVar3.f17320a;
                                        }
                                        n0Var.f18058a = Integer.toString(i29);
                                        n0Var.f18067k = str7;
                                        n0Var.f18068l = i6;
                                        n0Var.f18059c = cVar3.W;
                                        n0Var.f18060d = i3111;
                                        n0Var.f18069m = list5;
                                        n0Var.f18064h = str3;
                                        n0Var.n = cVar3.f17330l;
                                        o0 o0Var17 = new o0(n0Var);
                                        v vVarY17 = lVar.y(cVar3.f17321c, i8);
                                        cVar3.X = vVarY17;
                                        vVarY17.b(o0Var17);
                                        sparseArray.put(cVar3.f17321c, cVar3);
                                        dVar6 = dVar6;
                                        break;
                                    case 17:
                                        lVar = lVar;
                                        i4 = 90;
                                        str7 = "video/x-vnd.on2.vp8";
                                        i5 = -1;
                                        i6 = -1;
                                        list = null;
                                        str3 = null;
                                        list5 = list;
                                        bArr = cVar3.N;
                                        if (bArr != null) {
                                            str3 = aVarC.f14652a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z114 = cVar3.V;
                                        if (cVar3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i3112 = (z114 ? 1 : 0) | i7;
                                        n0Var = new n0();
                                        zJ = com.google.android.exoplayer2.util.m.j(str7);
                                        Map map18 = g0;
                                        if (zJ) {
                                            n0Var.x = cVar3.O;
                                            n0Var.y = cVar3.Q;
                                            n0Var.z = i5;
                                            i8 = 1;
                                        } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                            if (cVar3.q == 0) {
                                                i13 = cVar3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = cVar3.f17331m;
                                                }
                                                cVar3.o = i13;
                                                i14 = cVar3.p;
                                                if (i14 == -1) {
                                                    i14 = cVar3.n;
                                                }
                                                cVar3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = cVar3.o;
                                            if (i10 != i9) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f17320a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            n0Var.p = cVar3.f17331m;
                                            n0Var.q = cVar3.n;
                                            n0Var.t = f2;
                                            n0Var.s = i11;
                                            n0Var.u = cVar3.v;
                                            n0Var.v = cVar3.w;
                                            n0Var.w = bVar;
                                            i8 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = cVar3.f17320a;
                                        if (str5 != null) {
                                            n0Var.b = cVar3.f17320a;
                                        }
                                        n0Var.f18058a = Integer.toString(i29);
                                        n0Var.f18067k = str7;
                                        n0Var.f18068l = i6;
                                        n0Var.f18059c = cVar3.W;
                                        n0Var.f18060d = i3112;
                                        n0Var.f18069m = list5;
                                        n0Var.f18064h = str3;
                                        n0Var.n = cVar3.f17330l;
                                        o0 o0Var18 = new o0(n0Var);
                                        v vVarY18 = lVar.y(cVar3.f17321c, i8);
                                        cVar3.X = vVarY18;
                                        vVarY18.b(o0Var18);
                                        sparseArray.put(cVar3.f17321c, cVar3);
                                        dVar6 = dVar6;
                                        break;
                                    case 18:
                                        lVar = lVar;
                                        i4 = 90;
                                        str7 = "video/x-vnd.on2.vp9";
                                        i5 = -1;
                                        i6 = -1;
                                        list = null;
                                        str3 = null;
                                        list5 = list;
                                        bArr = cVar3.N;
                                        if (bArr != null) {
                                            str3 = aVarC.f14652a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z115 = cVar3.V;
                                        if (cVar3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i3113 = (z115 ? 1 : 0) | i7;
                                        n0Var = new n0();
                                        zJ = com.google.android.exoplayer2.util.m.j(str7);
                                        Map map19 = g0;
                                        if (zJ) {
                                            n0Var.x = cVar3.O;
                                            n0Var.y = cVar3.Q;
                                            n0Var.z = i5;
                                            i8 = 1;
                                        } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                            if (cVar3.q == 0) {
                                                i13 = cVar3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = cVar3.f17331m;
                                                }
                                                cVar3.o = i13;
                                                i14 = cVar3.p;
                                                if (i14 == -1) {
                                                    i14 = cVar3.n;
                                                }
                                                cVar3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = cVar3.o;
                                            if (i10 != i9) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f17320a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            n0Var.p = cVar3.f17331m;
                                            n0Var.q = cVar3.n;
                                            n0Var.t = f2;
                                            n0Var.s = i11;
                                            n0Var.u = cVar3.v;
                                            n0Var.v = cVar3.w;
                                            n0Var.w = bVar;
                                            i8 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = cVar3.f17320a;
                                        if (str5 != null) {
                                            n0Var.b = cVar3.f17320a;
                                        }
                                        n0Var.f18058a = Integer.toString(i29);
                                        n0Var.f18067k = str7;
                                        n0Var.f18068l = i6;
                                        n0Var.f18059c = cVar3.W;
                                        n0Var.f18060d = i3113;
                                        n0Var.f18069m = list5;
                                        n0Var.f18064h = str3;
                                        n0Var.n = cVar3.f17330l;
                                        o0 o0Var19 = new o0(n0Var);
                                        v vVarY19 = lVar.y(cVar3.f17321c, i8);
                                        cVar3.X = vVarY19;
                                        vVarY19.b(o0Var19);
                                        sparseArray.put(cVar3.f17321c, cVar3);
                                        dVar6 = dVar6;
                                        break;
                                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                                        lVar = lVar;
                                        i4 = 90;
                                        str7 = "application/pgs";
                                        i5 = -1;
                                        i6 = -1;
                                        list = null;
                                        str3 = null;
                                        list5 = list;
                                        bArr = cVar3.N;
                                        if (bArr != null) {
                                            str3 = aVarC.f14652a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z116 = cVar3.V;
                                        if (cVar3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i3114 = (z116 ? 1 : 0) | i7;
                                        n0Var = new n0();
                                        zJ = com.google.android.exoplayer2.util.m.j(str7);
                                        Map map110 = g0;
                                        if (zJ) {
                                            n0Var.x = cVar3.O;
                                            n0Var.y = cVar3.Q;
                                            n0Var.z = i5;
                                            i8 = 1;
                                        } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                            if (cVar3.q == 0) {
                                                i13 = cVar3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = cVar3.f17331m;
                                                }
                                                cVar3.o = i13;
                                                i14 = cVar3.p;
                                                if (i14 == -1) {
                                                    i14 = cVar3.n;
                                                }
                                                cVar3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = cVar3.o;
                                            if (i10 != i9) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f17320a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            n0Var.p = cVar3.f17331m;
                                            n0Var.q = cVar3.n;
                                            n0Var.t = f2;
                                            n0Var.s = i11;
                                            n0Var.u = cVar3.v;
                                            n0Var.v = cVar3.w;
                                            n0Var.w = bVar;
                                            i8 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = cVar3.f17320a;
                                        if (str5 != null) {
                                            n0Var.b = cVar3.f17320a;
                                        }
                                        n0Var.f18058a = Integer.toString(i29);
                                        n0Var.f18067k = str7;
                                        n0Var.f18068l = i6;
                                        n0Var.f18059c = cVar3.W;
                                        n0Var.f18060d = i3114;
                                        n0Var.f18069m = list5;
                                        n0Var.f18064h = str3;
                                        n0Var.n = cVar3.f17330l;
                                        o0 o0Var110 = new o0(n0Var);
                                        v vVarY110 = lVar.y(cVar3.f17321c, i8);
                                        cVar3.X = vVarY110;
                                        vVarY110.b(o0Var110);
                                        sparseArray.put(cVar3.f17321c, cVar3);
                                        dVar6 = dVar6;
                                        break;
                                    case 20:
                                        lVar = lVar;
                                        i4 = 90;
                                        i5 = -1;
                                        i6 = -1;
                                        list = null;
                                        str3 = null;
                                        list5 = list;
                                        bArr = cVar3.N;
                                        if (bArr != null) {
                                            str3 = aVarC.f14652a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z117 = cVar3.V;
                                        if (cVar3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i3115 = (z117 ? 1 : 0) | i7;
                                        n0Var = new n0();
                                        zJ = com.google.android.exoplayer2.util.m.j(str7);
                                        Map map111 = g0;
                                        if (zJ) {
                                            n0Var.x = cVar3.O;
                                            n0Var.y = cVar3.Q;
                                            n0Var.z = i5;
                                            i8 = 1;
                                        } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                            if (cVar3.q == 0) {
                                                i13 = cVar3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = cVar3.f17331m;
                                                }
                                                cVar3.o = i13;
                                                i14 = cVar3.p;
                                                if (i14 == -1) {
                                                    i14 = cVar3.n;
                                                }
                                                cVar3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = cVar3.o;
                                            if (i10 != i9) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f17320a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            n0Var.p = cVar3.f17331m;
                                            n0Var.q = cVar3.n;
                                            n0Var.t = f2;
                                            n0Var.s = i11;
                                            n0Var.u = cVar3.v;
                                            n0Var.v = cVar3.w;
                                            n0Var.w = bVar;
                                            i8 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = cVar3.f17320a;
                                        if (str5 != null) {
                                            n0Var.b = cVar3.f17320a;
                                        }
                                        n0Var.f18058a = Integer.toString(i29);
                                        n0Var.f18067k = str7;
                                        n0Var.f18068l = i6;
                                        n0Var.f18059c = cVar3.W;
                                        n0Var.f18060d = i3115;
                                        n0Var.f18069m = list5;
                                        n0Var.f18064h = str3;
                                        n0Var.n = cVar3.f17330l;
                                        o0 o0Var111 = new o0(n0Var);
                                        v vVarY111 = lVar.y(cVar3.f17321c, i8);
                                        cVar3.X = vVarY111;
                                        vVarY111.b(o0Var111);
                                        sparseArray.put(cVar3.f17321c, cVar3);
                                        dVar6 = dVar6;
                                        break;
                                    case 22:
                                        lVar = lVar;
                                        int i48 = cVar3.P;
                                        if (i48 == 32) {
                                            str7 = "audio/raw";
                                            i5 = 4;
                                        } else {
                                            StringBuilder sb7 = new StringBuilder(90);
                                            sb7.append("Unsupported floating point PCM bit depth: ");
                                            sb7.append(i48);
                                            sb7.append(". Setting mimeType to audio/x-unknown");
                                            LogInstrumentation.w("MatroskaExtractor", sb7.toString());
                                            str7 = "audio/x-unknown";
                                            i5 = -1;
                                        }
                                        i6 = -1;
                                        list3 = null;
                                        str3 = null;
                                        list4 = list3;
                                        i4 = 90;
                                        list5 = list4;
                                        bArr = cVar3.N;
                                        if (bArr != null) {
                                            str3 = aVarC.f14652a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z118 = cVar3.V;
                                        if (cVar3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i3116 = (z118 ? 1 : 0) | i7;
                                        n0Var = new n0();
                                        zJ = com.google.android.exoplayer2.util.m.j(str7);
                                        Map map112 = g0;
                                        if (zJ) {
                                            n0Var.x = cVar3.O;
                                            n0Var.y = cVar3.Q;
                                            n0Var.z = i5;
                                            i8 = 1;
                                        } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                            if (cVar3.q == 0) {
                                                i13 = cVar3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = cVar3.f17331m;
                                                }
                                                cVar3.o = i13;
                                                i14 = cVar3.p;
                                                if (i14 == -1) {
                                                    i14 = cVar3.n;
                                                }
                                                cVar3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = cVar3.o;
                                            if (i10 != i9) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f17320a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            n0Var.p = cVar3.f17331m;
                                            n0Var.q = cVar3.n;
                                            n0Var.t = f2;
                                            n0Var.s = i11;
                                            n0Var.u = cVar3.v;
                                            n0Var.v = cVar3.w;
                                            n0Var.w = bVar;
                                            i8 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = cVar3.f17320a;
                                        if (str5 != null) {
                                            n0Var.b = cVar3.f17320a;
                                        }
                                        n0Var.f18058a = Integer.toString(i29);
                                        n0Var.f18067k = str7;
                                        n0Var.f18068l = i6;
                                        n0Var.f18059c = cVar3.W;
                                        n0Var.f18060d = i3116;
                                        n0Var.f18069m = list5;
                                        n0Var.f18064h = str3;
                                        n0Var.n = cVar3.f17330l;
                                        o0 o0Var112 = new o0(n0Var);
                                        v vVarY112 = lVar.y(cVar3.f17321c, i8);
                                        cVar3.X = vVarY112;
                                        vVarY112.b(o0Var112);
                                        sparseArray.put(cVar3.f17321c, cVar3);
                                        dVar6 = dVar6;
                                        break;
                                    case 23:
                                        lVar = lVar;
                                        int i49 = cVar3.P;
                                        if (i49 == 8) {
                                            str7 = "audio/raw";
                                            i5 = 3;
                                        } else if (i49 == 16) {
                                            i5 = 268435456;
                                            str7 = "audio/raw";
                                        } else {
                                            StringBuilder sb8 = new StringBuilder(86);
                                            sb8.append("Unsupported big endian PCM bit depth: ");
                                            sb8.append(i49);
                                            sb8.append(". Setting mimeType to audio/x-unknown");
                                            LogInstrumentation.w("MatroskaExtractor", sb8.toString());
                                            str7 = "audio/x-unknown";
                                            i5 = -1;
                                        }
                                        i6 = -1;
                                        list3 = null;
                                        str3 = null;
                                        list4 = list3;
                                        i4 = 90;
                                        list5 = list4;
                                        bArr = cVar3.N;
                                        if (bArr != null) {
                                            str3 = aVarC.f14652a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z119 = cVar3.V;
                                        if (cVar3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i3117 = (z119 ? 1 : 0) | i7;
                                        n0Var = new n0();
                                        zJ = com.google.android.exoplayer2.util.m.j(str7);
                                        Map map113 = g0;
                                        if (zJ) {
                                            n0Var.x = cVar3.O;
                                            n0Var.y = cVar3.Q;
                                            n0Var.z = i5;
                                            i8 = 1;
                                        } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                            if (cVar3.q == 0) {
                                                i13 = cVar3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = cVar3.f17331m;
                                                }
                                                cVar3.o = i13;
                                                i14 = cVar3.p;
                                                if (i14 == -1) {
                                                    i14 = cVar3.n;
                                                }
                                                cVar3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = cVar3.o;
                                            if (i10 != i9) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f17320a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            n0Var.p = cVar3.f17331m;
                                            n0Var.q = cVar3.n;
                                            n0Var.t = f2;
                                            n0Var.s = i11;
                                            n0Var.u = cVar3.v;
                                            n0Var.v = cVar3.w;
                                            n0Var.w = bVar;
                                            i8 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = cVar3.f17320a;
                                        if (str5 != null) {
                                            n0Var.b = cVar3.f17320a;
                                        }
                                        n0Var.f18058a = Integer.toString(i29);
                                        n0Var.f18067k = str7;
                                        n0Var.f18068l = i6;
                                        n0Var.f18059c = cVar3.W;
                                        n0Var.f18060d = i3117;
                                        n0Var.f18069m = list5;
                                        n0Var.f18064h = str3;
                                        n0Var.n = cVar3.f17330l;
                                        o0 o0Var113 = new o0(n0Var);
                                        v vVarY113 = lVar.y(cVar3.f17321c, i8);
                                        cVar3.X = vVarY113;
                                        vVarY113.b(o0Var113);
                                        sparseArray.put(cVar3.f17321c, cVar3);
                                        dVar6 = dVar6;
                                        break;
                                    case 24:
                                        lVar = lVar;
                                        int iT2 = x.t(cVar3.P);
                                        if (iT2 == 0) {
                                            int i50 = cVar3.P;
                                            StringBuilder sb9 = new StringBuilder(89);
                                            sb9.append("Unsupported little endian PCM bit depth: ");
                                            sb9.append(i50);
                                            sb9.append(". Setting mimeType to audio/x-unknown");
                                            LogInstrumentation.w("MatroskaExtractor", sb9.toString());
                                            str7 = "audio/x-unknown";
                                            i5 = -1;
                                            i6 = -1;
                                            list3 = null;
                                            str3 = null;
                                            list4 = list3;
                                            i4 = 90;
                                            list5 = list4;
                                            bArr = cVar3.N;
                                            if (bArr != null) {
                                                str3 = aVarC.f14652a;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z1110 = cVar3.V;
                                            if (cVar3.U) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i3118 = (z1110 ? 1 : 0) | i7;
                                            n0Var = new n0();
                                            zJ = com.google.android.exoplayer2.util.m.j(str7);
                                            Map map114 = g0;
                                            if (zJ) {
                                                n0Var.x = cVar3.O;
                                                n0Var.y = cVar3.Q;
                                                n0Var.z = i5;
                                                i8 = 1;
                                            } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                                if (cVar3.q == 0) {
                                                    i13 = cVar3.o;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = cVar3.f17331m;
                                                    }
                                                    cVar3.o = i13;
                                                    i14 = cVar3.p;
                                                    if (i14 == -1) {
                                                        i14 = cVar3.n;
                                                    }
                                                    cVar3.p = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = cVar3.o;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (cVar3.x) {
                                                    if (cVar3.D != -1.0f) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = null;
                                                    }
                                                    bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                                } else {
                                                    bVar = null;
                                                }
                                                str4 = cVar3.f17320a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (cVar3.r == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                n0Var.p = cVar3.f17331m;
                                                n0Var.q = cVar3.n;
                                                n0Var.t = f2;
                                                n0Var.s = i11;
                                                n0Var.u = cVar3.v;
                                                n0Var.v = cVar3.w;
                                                n0Var.w = bVar;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = cVar3.f17320a;
                                            if (str5 != null) {
                                                n0Var.b = cVar3.f17320a;
                                            }
                                            n0Var.f18058a = Integer.toString(i29);
                                            n0Var.f18067k = str7;
                                            n0Var.f18068l = i6;
                                            n0Var.f18059c = cVar3.W;
                                            n0Var.f18060d = i3118;
                                            n0Var.f18069m = list5;
                                            n0Var.f18064h = str3;
                                            n0Var.n = cVar3.f17330l;
                                            o0 o0Var114 = new o0(n0Var);
                                            v vVarY114 = lVar.y(cVar3.f17321c, i8);
                                            cVar3.X = vVarY114;
                                            vVarY114.b(o0Var114);
                                            sparseArray.put(cVar3.f17321c, cVar3);
                                            dVar6 = dVar6;
                                        } else {
                                            i5 = iT2;
                                            str7 = "audio/raw";
                                            i6 = -1;
                                            list3 = null;
                                            str3 = null;
                                            list4 = list3;
                                            i4 = 90;
                                            list5 = list4;
                                            bArr = cVar3.N;
                                            if (bArr != null) {
                                                str3 = aVarC.f14652a;
                                                str7 = "video/dolby-vision";
                                            }
                                            boolean z1111 = cVar3.V;
                                            if (cVar3.U) {
                                                i7 = 2;
                                            } else {
                                                i7 = 0;
                                            }
                                            int i3119 = (z1111 ? 1 : 0) | i7;
                                            n0Var = new n0();
                                            zJ = com.google.android.exoplayer2.util.m.j(str7);
                                            Map map115 = g0;
                                            if (zJ) {
                                                n0Var.x = cVar3.O;
                                                n0Var.y = cVar3.Q;
                                                n0Var.z = i5;
                                                i8 = 1;
                                            } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                                if (cVar3.q == 0) {
                                                    i13 = cVar3.o;
                                                    i9 = -1;
                                                    if (i13 == -1) {
                                                        i13 = cVar3.f17331m;
                                                    }
                                                    cVar3.o = i13;
                                                    i14 = cVar3.p;
                                                    if (i14 == -1) {
                                                        i14 = cVar3.n;
                                                    }
                                                    cVar3.p = i14;
                                                } else {
                                                    i9 = -1;
                                                }
                                                i10 = cVar3.o;
                                                if (i10 != i9) {
                                                    f2 = -1.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                if (cVar3.x) {
                                                    if (cVar3.D != -1.0f) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = null;
                                                    }
                                                    bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                                } else {
                                                    bVar = null;
                                                }
                                                str4 = cVar3.f17320a;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (cVar3.r == 0) {
                                                    i11 = iIntValue;
                                                } else {
                                                    i11 = iIntValue;
                                                }
                                                n0Var.p = cVar3.f17331m;
                                                n0Var.q = cVar3.n;
                                                n0Var.t = f2;
                                                n0Var.s = i11;
                                                n0Var.u = cVar3.v;
                                                n0Var.v = cVar3.w;
                                                n0Var.w = bVar;
                                                i8 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str7)) {
                                                }
                                                i8 = 3;
                                            }
                                            str5 = cVar3.f17320a;
                                            if (str5 != null) {
                                                n0Var.b = cVar3.f17320a;
                                            }
                                            n0Var.f18058a = Integer.toString(i29);
                                            n0Var.f18067k = str7;
                                            n0Var.f18068l = i6;
                                            n0Var.f18059c = cVar3.W;
                                            n0Var.f18060d = i3119;
                                            n0Var.f18069m = list5;
                                            n0Var.f18064h = str3;
                                            n0Var.n = cVar3.f17330l;
                                            o0 o0Var115 = new o0(n0Var);
                                            v vVarY115 = lVar.y(cVar3.f17321c, i8);
                                            cVar3.X = vVarY115;
                                            vVarY115.b(o0Var115);
                                            sparseArray.put(cVar3.f17321c, cVar3);
                                            dVar6 = dVar6;
                                        }
                                        break;
                                    case 25:
                                        listP = ImmutableList.p(c0, cVar3.a(str6));
                                        str7 = "text/x-ssa";
                                        i5 = -1;
                                        i6 = -1;
                                        list3 = listP;
                                        str3 = null;
                                        list4 = list3;
                                        i4 = 90;
                                        list5 = list4;
                                        bArr = cVar3.N;
                                        if (bArr != null) {
                                            str3 = aVarC.f14652a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z1112 = cVar3.V;
                                        if (cVar3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31110 = (z1112 ? 1 : 0) | i7;
                                        n0Var = new n0();
                                        zJ = com.google.android.exoplayer2.util.m.j(str7);
                                        Map map116 = g0;
                                        if (zJ) {
                                            n0Var.x = cVar3.O;
                                            n0Var.y = cVar3.Q;
                                            n0Var.z = i5;
                                            i8 = 1;
                                        } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                            if (cVar3.q == 0) {
                                                i13 = cVar3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = cVar3.f17331m;
                                                }
                                                cVar3.o = i13;
                                                i14 = cVar3.p;
                                                if (i14 == -1) {
                                                    i14 = cVar3.n;
                                                }
                                                cVar3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = cVar3.o;
                                            if (i10 != i9) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f17320a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            n0Var.p = cVar3.f17331m;
                                            n0Var.q = cVar3.n;
                                            n0Var.t = f2;
                                            n0Var.s = i11;
                                            n0Var.u = cVar3.v;
                                            n0Var.v = cVar3.w;
                                            n0Var.w = bVar;
                                            i8 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = cVar3.f17320a;
                                        if (str5 != null) {
                                            n0Var.b = cVar3.f17320a;
                                        }
                                        n0Var.f18058a = Integer.toString(i29);
                                        n0Var.f18067k = str7;
                                        n0Var.f18068l = i6;
                                        n0Var.f18059c = cVar3.W;
                                        n0Var.f18060d = i31110;
                                        n0Var.f18069m = list5;
                                        n0Var.f18064h = str3;
                                        n0Var.n = cVar3.f17330l;
                                        o0 o0Var116 = new o0(n0Var);
                                        v vVarY116 = lVar.y(cVar3.f17321c, i8);
                                        cVar3.X = vVarY116;
                                        vVarY116.b(o0Var116);
                                        sparseArray.put(cVar3.f17321c, cVar3);
                                        dVar6 = dVar6;
                                        break;
                                    case 26:
                                        lVar = lVar;
                                        f fVarA = f.a(new com.bumptech.glide.util.a(cVar3.a(str6)));
                                        List list7 = fVarA.f19807a;
                                        cVar3.Y = fVarA.b;
                                        str7 = "video/hevc";
                                        str3 = fVarA.f19809d;
                                        i5 = -1;
                                        i6 = -1;
                                        list4 = list7;
                                        i4 = 90;
                                        list5 = list4;
                                        bArr = cVar3.N;
                                        if (bArr != null) {
                                            str3 = aVarC.f14652a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z1113 = cVar3.V;
                                        if (cVar3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31111 = (z1113 ? 1 : 0) | i7;
                                        n0Var = new n0();
                                        zJ = com.google.android.exoplayer2.util.m.j(str7);
                                        Map map117 = g0;
                                        if (zJ) {
                                            n0Var.x = cVar3.O;
                                            n0Var.y = cVar3.Q;
                                            n0Var.z = i5;
                                            i8 = 1;
                                        } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                            if (cVar3.q == 0) {
                                                i13 = cVar3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = cVar3.f17331m;
                                                }
                                                cVar3.o = i13;
                                                i14 = cVar3.p;
                                                if (i14 == -1) {
                                                    i14 = cVar3.n;
                                                }
                                                cVar3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = cVar3.o;
                                            if (i10 != i9) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f17320a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            n0Var.p = cVar3.f17331m;
                                            n0Var.q = cVar3.n;
                                            n0Var.t = f2;
                                            n0Var.s = i11;
                                            n0Var.u = cVar3.v;
                                            n0Var.v = cVar3.w;
                                            n0Var.w = bVar;
                                            i8 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = cVar3.f17320a;
                                        if (str5 != null) {
                                            n0Var.b = cVar3.f17320a;
                                        }
                                        n0Var.f18058a = Integer.toString(i29);
                                        n0Var.f18067k = str7;
                                        n0Var.f18068l = i6;
                                        n0Var.f18059c = cVar3.W;
                                        n0Var.f18060d = i31111;
                                        n0Var.f18069m = list5;
                                        n0Var.f18064h = str3;
                                        n0Var.n = cVar3.f17330l;
                                        o0 o0Var117 = new o0(n0Var);
                                        v vVarY117 = lVar.y(cVar3.f17321c, i8);
                                        cVar3.X = vVarY117;
                                        vVarY117.b(o0Var117);
                                        sparseArray.put(cVar3.f17321c, cVar3);
                                        dVar6 = dVar6;
                                        break;
                                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                                        lVar = lVar;
                                        str7 = "text/vtt";
                                        i5 = -1;
                                        i6 = -1;
                                        list3 = null;
                                        str3 = null;
                                        list4 = list3;
                                        i4 = 90;
                                        list5 = list4;
                                        bArr = cVar3.N;
                                        if (bArr != null) {
                                            str3 = aVarC.f14652a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z1114 = cVar3.V;
                                        if (cVar3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31112 = (z1114 ? 1 : 0) | i7;
                                        n0Var = new n0();
                                        zJ = com.google.android.exoplayer2.util.m.j(str7);
                                        Map map118 = g0;
                                        if (zJ) {
                                            n0Var.x = cVar3.O;
                                            n0Var.y = cVar3.Q;
                                            n0Var.z = i5;
                                            i8 = 1;
                                        } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                            if (cVar3.q == 0) {
                                                i13 = cVar3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = cVar3.f17331m;
                                                }
                                                cVar3.o = i13;
                                                i14 = cVar3.p;
                                                if (i14 == -1) {
                                                    i14 = cVar3.n;
                                                }
                                                cVar3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = cVar3.o;
                                            if (i10 != i9) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f17320a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            n0Var.p = cVar3.f17331m;
                                            n0Var.q = cVar3.n;
                                            n0Var.t = f2;
                                            n0Var.s = i11;
                                            n0Var.u = cVar3.v;
                                            n0Var.v = cVar3.w;
                                            n0Var.w = bVar;
                                            i8 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = cVar3.f17320a;
                                        if (str5 != null) {
                                            n0Var.b = cVar3.f17320a;
                                        }
                                        n0Var.f18058a = Integer.toString(i29);
                                        n0Var.f18067k = str7;
                                        n0Var.f18068l = i6;
                                        n0Var.f18059c = cVar3.W;
                                        n0Var.f18060d = i31112;
                                        n0Var.f18069m = list5;
                                        n0Var.f18064h = str3;
                                        n0Var.n = cVar3.f17330l;
                                        o0 o0Var118 = new o0(n0Var);
                                        v vVarY118 = lVar.y(cVar3.f17321c, i8);
                                        cVar3.X = vVarY118;
                                        vVarY118.b(o0Var118);
                                        sparseArray.put(cVar3.f17321c, cVar3);
                                        dVar6 = dVar6;
                                        break;
                                    case 28:
                                        lVar = lVar;
                                        str7 = "application/x-subrip";
                                        i5 = -1;
                                        i6 = -1;
                                        list3 = null;
                                        str3 = null;
                                        list4 = list3;
                                        i4 = 90;
                                        list5 = list4;
                                        bArr = cVar3.N;
                                        if (bArr != null) {
                                            str3 = aVarC.f14652a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z1115 = cVar3.V;
                                        if (cVar3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31113 = (z1115 ? 1 : 0) | i7;
                                        n0Var = new n0();
                                        zJ = com.google.android.exoplayer2.util.m.j(str7);
                                        Map map119 = g0;
                                        if (zJ) {
                                            n0Var.x = cVar3.O;
                                            n0Var.y = cVar3.Q;
                                            n0Var.z = i5;
                                            i8 = 1;
                                        } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                            if (cVar3.q == 0) {
                                                i13 = cVar3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = cVar3.f17331m;
                                                }
                                                cVar3.o = i13;
                                                i14 = cVar3.p;
                                                if (i14 == -1) {
                                                    i14 = cVar3.n;
                                                }
                                                cVar3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = cVar3.o;
                                            if (i10 != i9) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f17320a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            n0Var.p = cVar3.f17331m;
                                            n0Var.q = cVar3.n;
                                            n0Var.t = f2;
                                            n0Var.s = i11;
                                            n0Var.u = cVar3.v;
                                            n0Var.v = cVar3.w;
                                            n0Var.w = bVar;
                                            i8 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = cVar3.f17320a;
                                        if (str5 != null) {
                                            n0Var.b = cVar3.f17320a;
                                        }
                                        n0Var.f18058a = Integer.toString(i29);
                                        n0Var.f18067k = str7;
                                        n0Var.f18068l = i6;
                                        n0Var.f18059c = cVar3.W;
                                        n0Var.f18060d = i31113;
                                        n0Var.f18069m = list5;
                                        n0Var.f18064h = str3;
                                        n0Var.n = cVar3.f17330l;
                                        o0 o0Var119 = new o0(n0Var);
                                        v vVarY119 = lVar.y(cVar3.f17321c, i8);
                                        cVar3.X = vVarY119;
                                        vVarY119.b(o0Var119);
                                        sparseArray.put(cVar3.f17321c, cVar3);
                                        dVar6 = dVar6;
                                        break;
                                    case 29:
                                        lVar = lVar;
                                        str7 = "video/mpeg2";
                                        i5 = -1;
                                        i6 = -1;
                                        list3 = null;
                                        str3 = null;
                                        list4 = list3;
                                        i4 = 90;
                                        list5 = list4;
                                        bArr = cVar3.N;
                                        if (bArr != null) {
                                            str3 = aVarC.f14652a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z1116 = cVar3.V;
                                        if (cVar3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31114 = (z1116 ? 1 : 0) | i7;
                                        n0Var = new n0();
                                        zJ = com.google.android.exoplayer2.util.m.j(str7);
                                        Map map1110 = g0;
                                        if (zJ) {
                                            n0Var.x = cVar3.O;
                                            n0Var.y = cVar3.Q;
                                            n0Var.z = i5;
                                            i8 = 1;
                                        } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                            if (cVar3.q == 0) {
                                                i13 = cVar3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = cVar3.f17331m;
                                                }
                                                cVar3.o = i13;
                                                i14 = cVar3.p;
                                                if (i14 == -1) {
                                                    i14 = cVar3.n;
                                                }
                                                cVar3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = cVar3.o;
                                            if (i10 != i9) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f17320a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            n0Var.p = cVar3.f17331m;
                                            n0Var.q = cVar3.n;
                                            n0Var.t = f2;
                                            n0Var.s = i11;
                                            n0Var.u = cVar3.v;
                                            n0Var.v = cVar3.w;
                                            n0Var.w = bVar;
                                            i8 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = cVar3.f17320a;
                                        if (str5 != null) {
                                            n0Var.b = cVar3.f17320a;
                                        }
                                        n0Var.f18058a = Integer.toString(i29);
                                        n0Var.f18067k = str7;
                                        n0Var.f18068l = i6;
                                        n0Var.f18059c = cVar3.W;
                                        n0Var.f18060d = i31114;
                                        n0Var.f18069m = list5;
                                        n0Var.f18064h = str3;
                                        n0Var.n = cVar3.f17330l;
                                        o0 o0Var1110 = new o0(n0Var);
                                        v vVarY1110 = lVar.y(cVar3.f17321c, i8);
                                        cVar3.X = vVarY1110;
                                        vVarY1110.b(o0Var1110);
                                        sparseArray.put(cVar3.f17321c, cVar3);
                                        dVar6 = dVar6;
                                        break;
                                    case 30:
                                        lVar = lVar;
                                        str7 = "audio/eac3";
                                        i5 = -1;
                                        i6 = -1;
                                        list3 = null;
                                        str3 = null;
                                        list4 = list3;
                                        i4 = 90;
                                        list5 = list4;
                                        bArr = cVar3.N;
                                        if (bArr != null) {
                                            str3 = aVarC.f14652a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z1117 = cVar3.V;
                                        if (cVar3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31115 = (z1117 ? 1 : 0) | i7;
                                        n0Var = new n0();
                                        zJ = com.google.android.exoplayer2.util.m.j(str7);
                                        Map map1111 = g0;
                                        if (zJ) {
                                            n0Var.x = cVar3.O;
                                            n0Var.y = cVar3.Q;
                                            n0Var.z = i5;
                                            i8 = 1;
                                        } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                            if (cVar3.q == 0) {
                                                i13 = cVar3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = cVar3.f17331m;
                                                }
                                                cVar3.o = i13;
                                                i14 = cVar3.p;
                                                if (i14 == -1) {
                                                    i14 = cVar3.n;
                                                }
                                                cVar3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = cVar3.o;
                                            if (i10 != i9) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f17320a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            n0Var.p = cVar3.f17331m;
                                            n0Var.q = cVar3.n;
                                            n0Var.t = f2;
                                            n0Var.s = i11;
                                            n0Var.u = cVar3.v;
                                            n0Var.v = cVar3.w;
                                            n0Var.w = bVar;
                                            i8 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = cVar3.f17320a;
                                        if (str5 != null) {
                                            n0Var.b = cVar3.f17320a;
                                        }
                                        n0Var.f18058a = Integer.toString(i29);
                                        n0Var.f18067k = str7;
                                        n0Var.f18068l = i6;
                                        n0Var.f18059c = cVar3.W;
                                        n0Var.f18060d = i31115;
                                        n0Var.f18069m = list5;
                                        n0Var.f18064h = str3;
                                        n0Var.n = cVar3.f17330l;
                                        o0 o0Var1111 = new o0(n0Var);
                                        v vVarY1111 = lVar.y(cVar3.f17321c, i8);
                                        cVar3.X = vVarY1111;
                                        vVarY1111.b(o0Var1111);
                                        sparseArray.put(cVar3.f17321c, cVar3);
                                        dVar6 = dVar6;
                                        break;
                                    case 31:
                                        str7 = "audio/flac";
                                        listP = Collections.singletonList(cVar3.a(str6));
                                        i5 = -1;
                                        i6 = -1;
                                        list3 = listP;
                                        str3 = null;
                                        list4 = list3;
                                        i4 = 90;
                                        list5 = list4;
                                        bArr = cVar3.N;
                                        if (bArr != null) {
                                            str3 = aVarC.f14652a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z1118 = cVar3.V;
                                        if (cVar3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31116 = (z1118 ? 1 : 0) | i7;
                                        n0Var = new n0();
                                        zJ = com.google.android.exoplayer2.util.m.j(str7);
                                        Map map1112 = g0;
                                        if (zJ) {
                                            n0Var.x = cVar3.O;
                                            n0Var.y = cVar3.Q;
                                            n0Var.z = i5;
                                            i8 = 1;
                                        } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                            if (cVar3.q == 0) {
                                                i13 = cVar3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = cVar3.f17331m;
                                                }
                                                cVar3.o = i13;
                                                i14 = cVar3.p;
                                                if (i14 == -1) {
                                                    i14 = cVar3.n;
                                                }
                                                cVar3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = cVar3.o;
                                            if (i10 != i9) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f17320a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            n0Var.p = cVar3.f17331m;
                                            n0Var.q = cVar3.n;
                                            n0Var.t = f2;
                                            n0Var.s = i11;
                                            n0Var.u = cVar3.v;
                                            n0Var.v = cVar3.w;
                                            n0Var.w = bVar;
                                            i8 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = cVar3.f17320a;
                                        if (str5 != null) {
                                            n0Var.b = cVar3.f17320a;
                                        }
                                        n0Var.f18058a = Integer.toString(i29);
                                        n0Var.f18067k = str7;
                                        n0Var.f18068l = i6;
                                        n0Var.f18059c = cVar3.W;
                                        n0Var.f18060d = i31116;
                                        n0Var.f18069m = list5;
                                        n0Var.f18064h = str3;
                                        n0Var.n = cVar3.f17330l;
                                        o0 o0Var1112 = new o0(n0Var);
                                        v vVarY1112 = lVar.y(cVar3.f17321c, i8);
                                        cVar3.X = vVarY1112;
                                        vVarY1112.b(o0Var1112);
                                        sparseArray.put(cVar3.f17321c, cVar3);
                                        dVar6 = dVar6;
                                        break;
                                    case 32:
                                        ArrayList arrayList3 = new ArrayList(3);
                                        arrayList3.add(cVar3.a(cVar3.b));
                                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                                        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                                        arrayList3.add(byteBufferAllocate.order(byteOrder).putLong(cVar3.R).array());
                                        arrayList3.add(ByteBuffer.allocate(8).order(byteOrder).putLong(cVar3.S).array());
                                        str7 = "audio/opus";
                                        i6 = 5760;
                                        str3 = null;
                                        i4 = 90;
                                        list6 = arrayList3;
                                        list5 = list6;
                                        i5 = -1;
                                        bArr = cVar3.N;
                                        if (bArr != null) {
                                            str3 = aVarC.f14652a;
                                            str7 = "video/dolby-vision";
                                        }
                                        boolean z1119 = cVar3.V;
                                        if (cVar3.U) {
                                            i7 = 2;
                                        } else {
                                            i7 = 0;
                                        }
                                        int i31117 = (z1119 ? 1 : 0) | i7;
                                        n0Var = new n0();
                                        zJ = com.google.android.exoplayer2.util.m.j(str7);
                                        Map map1113 = g0;
                                        if (zJ) {
                                            n0Var.x = cVar3.O;
                                            n0Var.y = cVar3.Q;
                                            n0Var.z = i5;
                                            i8 = 1;
                                        } else if (com.google.android.exoplayer2.util.m.l(str7)) {
                                            if (cVar3.q == 0) {
                                                i13 = cVar3.o;
                                                i9 = -1;
                                                if (i13 == -1) {
                                                    i13 = cVar3.f17331m;
                                                }
                                                cVar3.o = i13;
                                                i14 = cVar3.p;
                                                if (i14 == -1) {
                                                    i14 = cVar3.n;
                                                }
                                                cVar3.p = i14;
                                            } else {
                                                i9 = -1;
                                            }
                                            i10 = cVar3.o;
                                            if (i10 != i9) {
                                                f2 = -1.0f;
                                            } else {
                                                f2 = -1.0f;
                                            }
                                            if (cVar3.x) {
                                                if (cVar3.D != -1.0f) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = null;
                                                }
                                                bVar = new com.google.android.exoplayer2.video.b(cVar3.y, bArr2, cVar3.A, cVar3.z);
                                            } else {
                                                bVar = null;
                                            }
                                            str4 = cVar3.f17320a;
                                            if (str4 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (cVar3.r == 0) {
                                                i11 = iIntValue;
                                            } else {
                                                i11 = iIntValue;
                                            }
                                            n0Var.p = cVar3.f17331m;
                                            n0Var.q = cVar3.n;
                                            n0Var.t = f2;
                                            n0Var.s = i11;
                                            n0Var.u = cVar3.v;
                                            n0Var.v = cVar3.w;
                                            n0Var.w = bVar;
                                            i8 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str7)) {
                                            }
                                            i8 = 3;
                                        }
                                        str5 = cVar3.f17320a;
                                        if (str5 != null) {
                                            n0Var.b = cVar3.f17320a;
                                        }
                                        n0Var.f18058a = Integer.toString(i29);
                                        n0Var.f18067k = str7;
                                        n0Var.f18068l = i6;
                                        n0Var.f18059c = cVar3.W;
                                        n0Var.f18060d = i31117;
                                        n0Var.f18069m = list5;
                                        n0Var.f18064h = str3;
                                        n0Var.n = cVar3.f17330l;
                                        o0 o0Var1113 = new o0(n0Var);
                                        v vVarY1113 = lVar.y(cVar3.f17321c, i8);
                                        cVar3.X = vVarY1113;
                                        vVarY1113.b(o0Var1113);
                                        sparseArray.put(cVar3.f17321c, cVar3);
                                        dVar6 = dVar6;
                                        break;
                                    default:
                                        throw ParserException.a("Unrecognized codec identifier.", null);
                                }
                            default:
                                dVar6.u = null;
                                break;
                        }
                    } else {
                        if (i22 == 19899) {
                            int i51 = dVar6.w;
                            if (i51 != -1) {
                                long j11 = dVar6.x;
                                if (j11 != -1) {
                                    if (i51 == 475249515) {
                                        dVar6.z = j11;
                                    }
                                }
                            }
                            throw ParserException.a("Mandatory element SeekID or SeekPosition not found", null);
                        }
                        if (i22 == 25152) {
                            dVar6.e(i22);
                            c cVar4 = dVar6.u;
                            if (cVar4.f17326h) {
                                u uVar = cVar4.f17328j;
                                if (uVar == null) {
                                    throw ParserException.a("Encrypted Track found but ContentEncKeyID was not found", null);
                                }
                                cVar4.f17330l = new DrmInitData(new DrmInitData.SchemeData(com.google.android.exoplayer2.h.f17823a, null, "video/webm", uVar.b));
                            }
                        } else if (i22 == 28032) {
                            dVar6.e(i22);
                            c cVar5 = dVar6.u;
                            if (cVar5.f17326h && cVar5.f17327i != null) {
                                throw ParserException.a("Combining encryption and compression is not supported", null);
                            }
                        } else if (i22 == 357149030) {
                            if (dVar6.r == -9223372036854775807L) {
                                dVar6.r = Constants.Network.MAX_PAYLOAD_SIZE;
                            }
                            long j12 = dVar6.s;
                            if (j12 != -9223372036854775807L) {
                                dVar6.t = dVar6.k(j12);
                            }
                        } else if (i22 == 374648427) {
                            if (sparseArray.size() == 0) {
                                throw ParserException.a("No valid tracks were found", null);
                            }
                            dVar6.a0.x();
                        } else if (i22 == 475249515) {
                            if (!dVar6.v) {
                                l lVar2 = dVar6.a0;
                                androidx.compose.ui.input.pointer.util.b bVar3 = dVar6.C;
                                androidx.compose.ui.input.pointer.util.b bVar4 = dVar6.D;
                                if (dVar6.q == -1 || dVar6.t == -9223372036854775807L || bVar3 == null || (i15 = bVar3.b) == 0 || bVar4 == null || bVar4.b != i15) {
                                    nVar = new n(dVar6.t);
                                } else {
                                    int[] iArrCopyOf = new int[i15];
                                    long[] jArrCopyOf2 = new long[i15];
                                    long[] jArrCopyOf3 = new long[i15];
                                    long[] jArr = new long[i15];
                                    int i52 = 0;
                                    while (i52 < i15) {
                                        jArr[i52] = bVar3.d(i52);
                                        jArrCopyOf2[i52] = bVar4.d(i52) + dVar6.q;
                                        i52++;
                                        jArr = jArr;
                                    }
                                    long[] jArr2 = jArr;
                                    int i53 = 0;
                                    while (true) {
                                        int i54 = i15 - 1;
                                        if (i53 < i54) {
                                            int i55 = i53 + 1;
                                            iArrCopyOf[i53] = (int) (jArrCopyOf2[i55] - jArrCopyOf2[i53]);
                                            jArrCopyOf3[i53] = jArr2[i55] - jArr2[i53];
                                            i53 = i55;
                                        } else {
                                            iArrCopyOf[i54] = (int) ((dVar6.q + dVar6.p) - jArrCopyOf2[i54]);
                                            long j13 = dVar6.t - jArr2[i54];
                                            jArrCopyOf3[i54] = j13;
                                            if (j13 <= 0) {
                                                StringBuilder sb10 = new StringBuilder(72);
                                                sb10.append("Discarding last cue point with unexpected duration: ");
                                                sb10.append(j13);
                                                LogInstrumentation.w("MatroskaExtractor", sb10.toString());
                                                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i54);
                                                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i54);
                                                jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i54);
                                                jArrCopyOf = Arrays.copyOf(jArr2, i54);
                                            } else {
                                                jArrCopyOf = jArr2;
                                            }
                                            nVar = new com.google.android.exoplayer2.extractor.f(iArrCopyOf, jArrCopyOf2, jArrCopyOf3, jArrCopyOf);
                                        }
                                    }
                                }
                                lVar2.v(nVar);
                                dVar6.v = z5;
                            }
                            dVar6.C = null;
                            dVar6.D = null;
                        }
                    }
                    z3 = false;
                    kVar2 = kVar;
                }
                z2 = z3;
                z6 = true;
                if (z6) {
                    j2 = ((g) kVar2).f17291d;
                    dVar = this;
                    if (dVar.y) {
                        dVar.A = j2;
                        mVar.f17312a = dVar.z;
                        dVar.y = z2;
                        return 1;
                    }
                    z4 = true;
                    if (dVar.v) {
                        j3 = dVar.A;
                        if (j3 != -1) {
                            mVar.f17312a = j3;
                            dVar.A = -1L;
                            return 1;
                        }
                    } else {
                        continue;
                    }
                } else {
                    z4 = true;
                    dVar = this;
                }
                dVar2 = dVar;
                z5 = z4;
            }
        }
        d dVar7 = dVar2;
        if (z6) {
            return 0;
        }
        int i56 = 0;
        while (true) {
            SparseArray sparseArray2 = dVar7.f17333c;
            if (i56 >= sparseArray2.size()) {
                return -1;
            }
            c cVar6 = (c) sparseArray2.valueAt(i56);
            cVar6.X.getClass();
            w wVar = cVar6.T;
            if (wVar != null) {
                wVar.a(cVar6.X, cVar6.f17328j);
            }
            i56++;
        }
    }

    public final void g(c cVar, long j2, int i2, int i3, int i4) {
        byte[] bArrH;
        int i5;
        int i6;
        int i7;
        int i8;
        w wVar = cVar.T;
        if (wVar != null) {
            wVar.b(cVar.X, j2, i2, i3, i4, cVar.f17328j);
        } else {
            if ("S_TEXT/UTF8".equals(cVar.b) || "S_TEXT/ASS".equals(cVar.b) || "S_TEXT/WEBVTT".equals(cVar.b)) {
                if (this.K > 1) {
                    LogInstrumentation.w("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j3 = this.I;
                    if (j3 == -9223372036854775807L) {
                        LogInstrumentation.w("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = cVar.b;
                        com.bumptech.glide.util.a aVar = this.f17341k;
                        byte[] bArr = aVar.f15602a;
                        str.getClass();
                        switch (str) {
                            case "S_TEXT/ASS":
                                bArrH = h(j3, 10000L, "%01d:%02d:%02d:%02d");
                                i5 = 21;
                                break;
                            case "S_TEXT/WEBVTT":
                                bArrH = h(j3, 1000L, "%02d:%02d:%02d.%03d");
                                i5 = 25;
                                break;
                            case "S_TEXT/UTF8":
                                bArrH = h(j3, 1000L, "%02d:%02d:%02d,%03d");
                                i5 = 19;
                                break;
                            default:
                                kotlinx.io.a.w();
                                return;
                        }
                        System.arraycopy(bArrH, 0, bArr, i5, bArrH.length);
                        for (int i9 = aVar.b; i9 < aVar.f15603c; i9++) {
                            if (aVar.f15602a[i9] == 0) {
                                aVar.z(i9);
                                cVar.X.c(aVar.f15603c, aVar);
                                i6 = i3 + aVar.f15603c;
                            }
                        }
                        cVar.X.c(aVar.f15603c, aVar);
                        i6 = i3 + aVar.f15603c;
                    }
                }
                i6 = i3;
            } else {
                i6 = i3;
            }
            if ((i2 & 268435456) == 0) {
                i7 = i2;
                i8 = i6;
            } else if (this.K > 1) {
                i8 = i6;
                i7 = i2 & (-268435457);
            } else {
                com.bumptech.glide.util.a aVar2 = this.n;
                int i10 = aVar2.f15603c;
                cVar.X.c(i10, aVar2);
                i6 += i10;
                i7 = i2;
                i8 = i6;
            }
            cVar.X.e(j2, i7, i8, i4, cVar.f17328j);
        }
        this.F = true;
    }

    public final void i(k kVar, int i2) {
        com.bumptech.glide.util.a aVar = this.f17337g;
        if (aVar.f15603c >= i2) {
            return;
        }
        byte[] bArr = aVar.f15602a;
        if (bArr.length < i2) {
            aVar.b(Math.max(bArr.length * 2, i2));
        }
        byte[] bArr2 = aVar.f15602a;
        int i3 = aVar.f15603c;
        kVar.readFully(bArr2, i3, i2 - i3);
        aVar.z(i2);
    }

    public final void j() {
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = false;
        this.V = false;
        this.W = false;
        this.X = 0;
        this.Y = (byte) 0;
        this.Z = false;
        this.f17340j.x(0);
    }

    public final long k(long j2) throws ParserException {
        long j3 = this.r;
        if (j3 != -9223372036854775807L) {
            return x.J(j2, j3, 1000L);
        }
        throw ParserException.a("Can't scale timecode prior to timecodeScale being set.", null);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x016c  */
    public final int l(k kVar, c cVar, int i2) {
        char c2;
        int iA;
        int iA2;
        int i3;
        if ("S_TEXT/UTF8".equals(cVar.b)) {
            m(kVar, b0, i2);
            int i4 = this.S;
            j();
            return i4;
        }
        if ("S_TEXT/ASS".equals(cVar.b)) {
            m(kVar, d0, i2);
            int i5 = this.S;
            j();
            return i5;
        }
        if ("S_TEXT/WEBVTT".equals(cVar.b)) {
            m(kVar, e0, i2);
            int i6 = this.S;
            j();
            return i6;
        }
        v vVar = cVar.X;
        boolean z = this.U;
        com.bumptech.glide.util.a aVar = this.f17340j;
        char c3 = 2;
        if (z) {
            c2 = 2;
        } else {
            boolean z2 = cVar.f17326h;
            com.bumptech.glide.util.a aVar2 = this.f17337g;
            if (z2) {
                this.O &= -1073741825;
                if (!this.V) {
                    kVar.readFully(aVar2.f15602a, 0, 1);
                    this.R++;
                    byte b = aVar2.f15602a[0];
                    if ((b & 128) == 128) {
                        throw ParserException.a("Extension bit is set in signal byte", null);
                    }
                    this.Y = b;
                    this.V = true;
                }
                byte b2 = this.Y;
                if ((b2 & 1) != 1) {
                    c2 = 2;
                } else {
                    boolean z3 = (b2 & 2) == 2;
                    this.O |= 1073741824;
                    if (!this.Z) {
                        com.bumptech.glide.util.a aVar3 = this.f17342l;
                        kVar.readFully(aVar3.f15602a, 0, 8);
                        this.R += 8;
                        this.Z = true;
                        aVar2.f15602a[0] = (byte) ((z3 ? 128 : 0) | 8);
                        aVar2.A(0);
                        vVar.c(1, aVar2);
                        this.S++;
                        aVar3.A(0);
                        vVar.c(8, aVar3);
                        this.S += 8;
                    }
                    if (z3) {
                        if (!this.W) {
                            kVar.readFully(aVar2.f15602a, 0, 1);
                            this.R++;
                            aVar2.A(0);
                            this.X = aVar2.q();
                            this.W = true;
                        }
                        int i7 = this.X * 4;
                        aVar2.x(i7);
                        kVar.readFully(aVar2.f15602a, 0, i7);
                        this.R += i7;
                        short s = (short) ((this.X / 2) + 1);
                        int i8 = (s * 6) + 2;
                        ByteBuffer byteBuffer = this.o;
                        if (byteBuffer == null || byteBuffer.capacity() < i8) {
                            this.o = ByteBuffer.allocate(i8);
                        }
                        this.o.position(0);
                        this.o.putShort(s);
                        int i9 = 0;
                        int i10 = 0;
                        while (true) {
                            i3 = this.X;
                            if (i9 >= i3) {
                                break;
                            }
                            int iT = aVar2.t();
                            int i11 = i9 % 2;
                            char c4 = c3;
                            ByteBuffer byteBuffer2 = this.o;
                            if (i11 == 0) {
                                byteBuffer2.putShort((short) (iT - i10));
                            } else {
                                byteBuffer2.putInt(iT - i10);
                            }
                            i9++;
                            i10 = iT;
                            c3 = c4;
                        }
                        c2 = c3;
                        int i12 = (i2 - this.R) - i10;
                        int i13 = i3 % 2;
                        ByteBuffer byteBuffer3 = this.o;
                        if (i13 == 1) {
                            byteBuffer3.putInt(i12);
                        } else {
                            byteBuffer3.putShort((short) i12);
                            this.o.putInt(0);
                        }
                        byte[] bArrArray = this.o.array();
                        com.bumptech.glide.util.a aVar4 = this.f17343m;
                        aVar4.y(i8, bArrArray);
                        vVar.c(i8, aVar4);
                        this.S += i8;
                    } else {
                        c2 = 2;
                    }
                }
            } else {
                c2 = 2;
                byte[] bArr = cVar.f17327i;
                if (bArr != null) {
                    aVar.y(bArr.length, bArr);
                }
            }
            if (cVar.f17324f > 0) {
                this.O |= 268435456;
                this.n.x(0);
                aVar2.x(4);
                byte[] bArr2 = aVar2.f15602a;
                bArr2[0] = (byte) ((i2 >> 24) & 255);
                bArr2[1] = (byte) ((i2 >> 16) & 255);
                bArr2[c2] = (byte) ((i2 >> 8) & 255);
                bArr2[3] = (byte) (i2 & 255);
                vVar.c(4, aVar2);
                this.S += 4;
            }
            this.U = true;
        }
        int i14 = i2 + aVar.f15603c;
        if (!"V_MPEG4/ISO/AVC".equals(cVar.b) && !"V_MPEGH/ISO/HEVC".equals(cVar.b)) {
            if (cVar.T != null) {
                com.google.android.exoplayer2.util.c.i(aVar.f15603c == 0);
                cVar.T.c(kVar);
            }
            while (true) {
                int i15 = this.R;
                if (i15 >= i14) {
                    break;
                }
                int i16 = i14 - i15;
                int iA3 = aVar.a();
                if (iA3 > 0) {
                    iA2 = Math.min(i16, iA3);
                    vVar.c(iA2, aVar);
                } else {
                    iA2 = vVar.a(kVar, i16, false);
                }
                this.R += iA2;
                this.S += iA2;
            }
        } else {
            com.bumptech.glide.util.a aVar5 = this.f17336f;
            byte[] bArr3 = aVar5.f15602a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[c2] = 0;
            int i17 = cVar.Y;
            int i18 = 4 - i17;
            while (this.R < i14) {
                int i19 = this.T;
                if (i19 == 0) {
                    int iMin = Math.min(i17, aVar.a());
                    kVar.readFully(bArr3, i18 + iMin, i17 - iMin);
                    if (iMin > 0) {
                        aVar.c(i18, bArr3, iMin);
                    }
                    this.R += i17;
                    aVar5.A(0);
                    this.T = aVar5.t();
                    com.bumptech.glide.util.a aVar6 = this.f17335e;
                    aVar6.A(0);
                    vVar.c(4, aVar6);
                    this.S += 4;
                } else {
                    int iA4 = aVar.a();
                    if (iA4 > 0) {
                        iA = Math.min(i19, iA4);
                        vVar.c(iA, aVar);
                    } else {
                        iA = vVar.a(kVar, i19, false);
                    }
                    this.R += iA;
                    this.S += iA;
                    this.T -= iA;
                }
            }
        }
        if ("A_VORBIS".equals(cVar.b)) {
            com.bumptech.glide.util.a aVar7 = this.f17338h;
            aVar7.A(0);
            vVar.c(4, aVar7);
            this.S += 4;
        }
        int i20 = this.S;
        j();
        return i20;
    }

    public final void m(k kVar, byte[] bArr, int i2) {
        int length = bArr.length + i2;
        com.bumptech.glide.util.a aVar = this.f17341k;
        byte[] bArr2 = aVar.f15602a;
        if (bArr2.length < length) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, length + i2);
            aVar.getClass();
            aVar.y(bArrCopyOf.length, bArrCopyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        kVar.readFully(aVar.f15602a, bArr.length, i2);
        aVar.A(0);
        aVar.z(length);
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void release() {
    }
}
