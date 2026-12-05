package androidx.compose.material;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final class x4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x4 f6075a = new x4();
    public static final x4 b = new x4();

    public static r0 e(long j2, long j3, long j4, long j5, long j6, long j7, androidx.compose.runtime.m mVar, int i2) {
        long jC;
        double d2;
        long jC2;
        long jC3;
        long jC4;
        long jC5;
        if ((i2 & 1) != 0) {
            androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
            jC = androidx.compose.ui.graphics.a0.c(((Number) i0Var.k(g0.f5606a)).floatValue(), ((androidx.compose.ui.graphics.a0) i0Var.k(i0.f5646a)).f7017a, 14);
        } else {
            jC = j2;
        }
        androidx.compose.runtime.x xVar = i0.f5646a;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        long j8 = ((androidx.compose.ui.graphics.a0) i0Var2.k(xVar)).f7017a;
        androidx.compose.runtime.z2 z2Var = d0.f5512a;
        if (((c0) i0Var2.k(z2Var)).h()) {
            androidx.compose.ui.graphics.i0.l(j8);
        } else {
            androidx.compose.ui.graphics.i0.l(j8);
        }
        long jC6 = androidx.compose.ui.graphics.a0.c(0.38f, jC, 14);
        long j9 = androidx.compose.ui.graphics.a0.f7014j;
        long jD = (i2 & 8) != 0 ? ((c0) ((androidx.compose.runtime.i0) mVar).k(z2Var)).d() : j3;
        long jB = ((c0) ((androidx.compose.runtime.i0) mVar).k(z2Var)).b();
        if ((i2 & 32) != 0) {
            androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
            long jD2 = ((c0) i0Var3.k(z2Var)).d();
            d2 = 0.5d;
            long j10 = ((androidx.compose.ui.graphics.a0) i0Var3.k(xVar)).f7017a;
            jC2 = androidx.compose.ui.graphics.a0.c((!((c0) i0Var3.k(z2Var)).h() ? ((double) androidx.compose.ui.graphics.i0.l(j10)) < 0.5d : ((double) androidx.compose.ui.graphics.i0.l(j10)) > 0.5d) ? 0.87f : 1.0f, jD2, 14);
        } else {
            d2 = 0.5d;
            jC2 = j4;
        }
        if ((i2 & 64) != 0) {
            androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar;
            long jC7 = ((c0) i0Var4.k(z2Var)).c();
            long j11 = ((androidx.compose.ui.graphics.a0) i0Var4.k(xVar)).f7017a;
            if (((c0) i0Var4.k(z2Var)).h()) {
                androidx.compose.ui.graphics.i0.l(j11);
            } else {
                androidx.compose.ui.graphics.i0.l(j11);
            }
            jC3 = androidx.compose.ui.graphics.a0.c(0.38f, jC7, 14);
        } else {
            jC3 = j5;
        }
        androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar;
        long j12 = ((androidx.compose.ui.graphics.a0) i0Var5.k(xVar)).f7017a;
        if (((c0) i0Var5.k(z2Var)).h()) {
            androidx.compose.ui.graphics.i0.l(j12);
        } else {
            androidx.compose.ui.graphics.i0.l(j12);
        }
        long j13 = jC;
        long jC8 = androidx.compose.ui.graphics.a0.c(0.38f, jC3, 14);
        long jB2 = ((c0) ((androidx.compose.runtime.i0) mVar).k(z2Var)).b();
        long j14 = jC3;
        long jC9 = androidx.compose.ui.graphics.a0.c(0.54f, ((c0) ((androidx.compose.runtime.i0) mVar).k(z2Var)).c(), 14);
        androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar;
        long j15 = ((androidx.compose.ui.graphics.a0) i0Var6.k(xVar)).f7017a;
        if (((c0) i0Var6.k(z2Var)).h()) {
            androidx.compose.ui.graphics.i0.l(j15);
        } else {
            androidx.compose.ui.graphics.i0.l(j15);
        }
        long jC10 = androidx.compose.ui.graphics.a0.c(0.38f, jC9, 14);
        long jC11 = androidx.compose.ui.graphics.a0.c(0.54f, ((c0) ((androidx.compose.runtime.i0) mVar).k(z2Var)).c(), 14);
        androidx.compose.runtime.i0 i0Var7 = (androidx.compose.runtime.i0) mVar;
        long j16 = ((androidx.compose.ui.graphics.a0) i0Var7.k(xVar)).f7017a;
        if (((c0) i0Var7.k(z2Var)).h()) {
            androidx.compose.ui.graphics.i0.l(j16);
        } else {
            androidx.compose.ui.graphics.i0.l(j16);
        }
        long jC12 = androidx.compose.ui.graphics.a0.c(0.38f, jC11, 14);
        long jB3 = ((c0) ((androidx.compose.runtime.i0) mVar).k(z2Var)).b();
        if ((i2 & MessageValidator.MAX_MESSAGE_LEN) != 0) {
            androidx.compose.runtime.i0 i0Var8 = (androidx.compose.runtime.i0) mVar;
            long jD3 = ((c0) i0Var8.k(z2Var)).d();
            long j17 = ((androidx.compose.ui.graphics.a0) i0Var8.k(xVar)).f7017a;
            jC4 = androidx.compose.ui.graphics.a0.c((!((c0) i0Var8.k(z2Var)).h() ? ((double) androidx.compose.ui.graphics.i0.l(j17)) < d2 : ((double) androidx.compose.ui.graphics.i0.l(j17)) > d2) ? 0.87f : 1.0f, jD3, 14);
        } else {
            jC4 = j6;
        }
        if ((i2 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
            androidx.compose.runtime.i0 i0Var9 = (androidx.compose.runtime.i0) mVar;
            long jC13 = ((c0) i0Var9.k(z2Var)).c();
            long j18 = ((androidx.compose.ui.graphics.a0) i0Var9.k(xVar)).f7017a;
            jC5 = androidx.compose.ui.graphics.a0.c((!((c0) i0Var9.k(z2Var)).h() ? ((double) androidx.compose.ui.graphics.i0.l(j18)) < d2 : ((double) androidx.compose.ui.graphics.i0.l(j18)) > d2) ? 0.6f : 0.74f, jC13, 14);
        } else {
            jC5 = j7;
        }
        androidx.compose.runtime.i0 i0Var10 = (androidx.compose.runtime.i0) mVar;
        long j19 = ((androidx.compose.ui.graphics.a0) i0Var10.k(xVar)).f7017a;
        if (((c0) i0Var10.k(z2Var)).h()) {
            androidx.compose.ui.graphics.i0.l(j19);
        } else {
            androidx.compose.ui.graphics.i0.l(j19);
        }
        long jC14 = androidx.compose.ui.graphics.a0.c(0.38f, jC5, 14);
        long jB4 = ((c0) ((androidx.compose.runtime.i0) mVar).k(z2Var)).b();
        androidx.compose.runtime.i0 i0Var11 = (androidx.compose.runtime.i0) mVar;
        long jC15 = ((c0) i0Var11.k(z2Var)).c();
        long j20 = jC5;
        long j21 = ((androidx.compose.ui.graphics.a0) i0Var11.k(xVar)).f7017a;
        long jC16 = androidx.compose.ui.graphics.a0.c((!((c0) i0Var11.k(z2Var)).h() ? ((double) androidx.compose.ui.graphics.i0.l(j21)) < d2 : ((double) androidx.compose.ui.graphics.i0.l(j21)) > d2) ? 0.6f : 0.74f, jC15, 14);
        androidx.compose.runtime.i0 i0Var12 = (androidx.compose.runtime.i0) mVar;
        long j22 = ((androidx.compose.ui.graphics.a0) i0Var12.k(xVar)).f7017a;
        if (((c0) i0Var12.k(z2Var)).h()) {
            androidx.compose.ui.graphics.i0.l(j22);
        } else {
            androidx.compose.ui.graphics.i0.l(j22);
        }
        return new r0(j13, jC6, jD, jB, jC2, j14, jB2, jC8, jC9, jC10, jC9, jC11, jC12, jB3, j9, jC4, j20, jC14, jB4, jC16, androidx.compose.ui.graphics.a0.c(0.38f, jC16, 14));
    }

    public static r0 f(androidx.compose.runtime.m mVar) {
        androidx.compose.runtime.x xVar = i0.f5646a;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        long jC = androidx.compose.ui.graphics.a0.c(((Number) i0Var.k(g0.f5606a)).floatValue(), ((androidx.compose.ui.graphics.a0) i0Var.k(xVar)).f7017a, 14);
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        long j2 = ((androidx.compose.ui.graphics.a0) i0Var2.k(xVar)).f7017a;
        androidx.compose.runtime.z2 z2Var = d0.f5512a;
        if (((c0) i0Var2.k(z2Var)).h()) {
            androidx.compose.ui.graphics.i0.l(j2);
        } else {
            androidx.compose.ui.graphics.i0.l(j2);
        }
        long jC2 = androidx.compose.ui.graphics.a0.c(0.38f, jC, 14);
        long jC3 = androidx.compose.ui.graphics.a0.c(0.12f, ((c0) ((androidx.compose.runtime.i0) mVar).k(z2Var)).c(), 14);
        long jD = ((c0) ((androidx.compose.runtime.i0) mVar).k(z2Var)).d();
        long jB = ((c0) ((androidx.compose.runtime.i0) mVar).k(z2Var)).b();
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        long jD2 = ((c0) i0Var3.k(z2Var)).d();
        long j3 = ((androidx.compose.ui.graphics.a0) i0Var3.k(xVar)).f7017a;
        long jC4 = androidx.compose.ui.graphics.a0.c((!((c0) i0Var3.k(z2Var)).h() ? ((double) androidx.compose.ui.graphics.i0.l(j3)) < 0.5d : ((double) androidx.compose.ui.graphics.i0.l(j3)) > 0.5d) ? 0.87f : 1.0f, jD2, 14);
        long jC5 = androidx.compose.ui.graphics.a0.c(0.42f, ((c0) ((androidx.compose.runtime.i0) mVar).k(z2Var)).c(), 14);
        androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar;
        long j4 = ((androidx.compose.ui.graphics.a0) i0Var4.k(xVar)).f7017a;
        if (((c0) i0Var4.k(z2Var)).h()) {
            androidx.compose.ui.graphics.i0.l(j4);
        } else {
            androidx.compose.ui.graphics.i0.l(j4);
        }
        long jC6 = androidx.compose.ui.graphics.a0.c(0.38f, jC5, 14);
        long jB2 = ((c0) ((androidx.compose.runtime.i0) mVar).k(z2Var)).b();
        long jC7 = androidx.compose.ui.graphics.a0.c(0.54f, ((c0) ((androidx.compose.runtime.i0) mVar).k(z2Var)).c(), 14);
        androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar;
        long j5 = ((androidx.compose.ui.graphics.a0) i0Var5.k(xVar)).f7017a;
        if (((c0) i0Var5.k(z2Var)).h()) {
            androidx.compose.ui.graphics.i0.l(j5);
        } else {
            androidx.compose.ui.graphics.i0.l(j5);
        }
        long jC8 = androidx.compose.ui.graphics.a0.c(0.38f, jC7, 14);
        long jC9 = androidx.compose.ui.graphics.a0.c(0.54f, ((c0) ((androidx.compose.runtime.i0) mVar).k(z2Var)).c(), 14);
        androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar;
        long j6 = ((androidx.compose.ui.graphics.a0) i0Var6.k(xVar)).f7017a;
        if (((c0) i0Var6.k(z2Var)).h()) {
            androidx.compose.ui.graphics.i0.l(j6);
        } else {
            androidx.compose.ui.graphics.i0.l(j6);
        }
        long jC10 = androidx.compose.ui.graphics.a0.c(0.38f, jC9, 14);
        long jB3 = ((c0) ((androidx.compose.runtime.i0) mVar).k(z2Var)).b();
        androidx.compose.runtime.i0 i0Var7 = (androidx.compose.runtime.i0) mVar;
        long jD3 = ((c0) i0Var7.k(z2Var)).d();
        long j7 = ((androidx.compose.ui.graphics.a0) i0Var7.k(xVar)).f7017a;
        long jC11 = androidx.compose.ui.graphics.a0.c((!((c0) i0Var7.k(z2Var)).h() ? ((double) androidx.compose.ui.graphics.i0.l(j7)) < 0.5d : ((double) androidx.compose.ui.graphics.i0.l(j7)) > 0.5d) ? 0.87f : 1.0f, jD3, 14);
        androidx.compose.runtime.i0 i0Var8 = (androidx.compose.runtime.i0) mVar;
        long jC12 = ((c0) i0Var8.k(z2Var)).c();
        long j8 = ((androidx.compose.ui.graphics.a0) i0Var8.k(xVar)).f7017a;
        long jC13 = androidx.compose.ui.graphics.a0.c((!((c0) i0Var8.k(z2Var)).h() ? ((double) androidx.compose.ui.graphics.i0.l(j8)) < 0.5d : ((double) androidx.compose.ui.graphics.i0.l(j8)) > 0.5d) ? 0.6f : 0.74f, jC12, 14);
        androidx.compose.runtime.i0 i0Var9 = (androidx.compose.runtime.i0) mVar;
        long j9 = ((androidx.compose.ui.graphics.a0) i0Var9.k(xVar)).f7017a;
        if (((c0) i0Var9.k(z2Var)).h()) {
            androidx.compose.ui.graphics.i0.l(j9);
        } else {
            androidx.compose.ui.graphics.i0.l(j9);
        }
        long jC14 = androidx.compose.ui.graphics.a0.c(0.38f, jC13, 14);
        long jB4 = ((c0) ((androidx.compose.runtime.i0) mVar).k(z2Var)).b();
        androidx.compose.runtime.i0 i0Var10 = (androidx.compose.runtime.i0) mVar;
        long jC15 = ((c0) i0Var10.k(z2Var)).c();
        long j10 = ((androidx.compose.ui.graphics.a0) i0Var10.k(xVar)).f7017a;
        long jC16 = androidx.compose.ui.graphics.a0.c((!((c0) i0Var10.k(z2Var)).h() ? ((double) androidx.compose.ui.graphics.i0.l(j10)) < 0.5d : ((double) androidx.compose.ui.graphics.i0.l(j10)) > 0.5d) ? 0.6f : 0.74f, jC15, 14);
        androidx.compose.runtime.i0 i0Var11 = (androidx.compose.runtime.i0) mVar;
        long j11 = ((androidx.compose.ui.graphics.a0) i0Var11.k(xVar)).f7017a;
        if (((c0) i0Var11.k(z2Var)).h()) {
            androidx.compose.ui.graphics.i0.l(j11);
        } else {
            androidx.compose.ui.graphics.i0.l(j11);
        }
        return new r0(jC, jC2, jD, jB, jC4, jC5, jB2, jC6, jC7, jC8, jC7, jC9, jC10, jB3, jC3, jC11, jC13, jC14, jB4, jC16, androidx.compose.ui.graphics.a0.c(0.38f, jC16, 14));
    }

    public void a(final boolean z, final boolean z2, final androidx.compose.foundation.interaction.l lVar, final r0 r0Var, final androidx.compose.ui.graphics.z0 z0Var, float f2, float f3, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        float f4;
        float f5;
        androidx.compose.runtime.i0 i0Var;
        final float f6;
        final float f7;
        int i5;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(943754022);
        if ((i2 & 6) == 0) {
            i4 = (i0Var2.h(z) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var2.h(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var2.g(lVar) ? 256 : 128;
        }
        int i6 = i4 | (i0Var2.g(r0Var) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.g(z0Var) ? 16384 : 8192);
        if ((196608 & i2) == 0) {
            if ((i3 & 32) == 0) {
                f4 = f2;
                if (i0Var2.d(f4)) {
                    i5 = 131072;
                }
                i6 |= i5;
            } else {
                f4 = f2;
            }
            i5 = Streams.DEFAULT_BUFFER_SIZE;
            i6 |= i5;
        } else {
            f4 = f2;
        }
        if ((1572864 & i2) == 0) {
            if ((i3 & 64) == 0) {
                f5 = f3;
                int i7 = i0Var2.d(f5) ? 1048576 : 524288;
                i6 |= i7;
            } else {
                f5 = f3;
            }
            i6 |= i7;
        } else {
            f5 = f3;
        }
        if (i0Var2.Z(i6 & 1, (4793491 & i6) != 4793490)) {
            i0Var2.e0();
            if ((i2 & 1) == 0 || i0Var2.F()) {
                if ((i3 & 32) != 0) {
                    i6 &= -458753;
                    f4 = 2.0f;
                }
                if ((i3 & 64) != 0) {
                    i6 &= -3670017;
                    f5 = 1.0f;
                }
            } else {
                i0Var2.c0();
                if ((i3 & 32) != 0) {
                    i6 &= -458753;
                }
                if ((i3 & 64) != 0) {
                    i6 &= -3670017;
                }
            }
            float f8 = f4;
            float f9 = f5;
            i0Var2.t();
            int i8 = i6 & 8190;
            int i9 = i6 >> 3;
            androidx.compose.runtime.h1 h1VarP = f0.p(z, z2, lVar, r0Var, f8, f9, i0Var2, i8 | (57344 & i9) | (i9 & 458752));
            i0Var = i0Var2;
            androidx.compose.foundation.c0 c0Var = (androidx.compose.foundation.c0) h1VarP.getValue();
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.g(androidx.compose.ui.n.b, c0Var.f2969a, c0Var.b, z0Var), i0Var, 0);
            f6 = f8;
            f7 = f9;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            f6 = f4;
            f7 = f5;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: androidx.compose.material.v4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.f6031a.a(z, z2, lVar, r0Var, z0Var, f6, f7, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public void b(String str, Function2 function2, boolean z, androidx.compose.ui.graphics.a aVar, androidx.compose.foundation.interaction.l lVar, Function2 function3, Function2 function4, androidx.compose.ui.graphics.z0 z0Var, r0 r0Var, androidx.compose.foundation.layout.a2 a2Var, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        Function2 function5;
        boolean z2;
        androidx.compose.ui.graphics.a aVar2;
        Function2 function6;
        int i5;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.foundation.layout.a2 a2Var2;
        Function2 function7;
        androidx.compose.foundation.layout.a2 c2Var;
        int i6;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1154925202);
        if ((i2 & 6) == 0) {
            i4 = (i0Var2.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            function5 = function2;
            i4 |= i0Var2.i(function5) ? 32 : 16;
        } else {
            function5 = function2;
        }
        if ((i2 & 384) == 0) {
            z2 = z;
            i4 |= i0Var2.h(z2) ? 256 : 128;
        } else {
            z2 = z;
        }
        if ((i2 & 3072) == 0) {
            i4 |= i0Var2.h(false) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            aVar2 = aVar;
            i4 |= i0Var2.g(aVar2) ? 16384 : 8192;
        } else {
            aVar2 = aVar;
        }
        if ((i2 & 196608) == 0) {
            i4 |= i0Var2.g(lVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((i3 & 64) != 0) {
            i4 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            i4 |= i0Var2.h(false) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= i0Var2.i(function3) ? 8388608 : 4194304;
        }
        int i7 = i3 & 256;
        if (i7 != 0) {
            i4 |= 100663296;
            function6 = function4;
        } else {
            function6 = function4;
            if ((i2 & 100663296) == 0) {
                i4 |= i0Var2.i(function6) ? 67108864 : 33554432;
            }
        }
        if ((i3 & 512) != 0) {
            i4 |= 805306368;
        } else if ((i2 & 805306368) == 0) {
            i4 |= i0Var2.i(null) ? 536870912 : 268435456;
        }
        if ((i3 & 1024) != 0) {
            i5 = 221190;
        } else {
            i5 = 221184 | (i0Var2.i(null) ? 4 : 2);
        }
        int i8 = i5 | (i0Var2.g(z0Var) ? 32 : 16) | (i0Var2.g(r0Var) ? 256 : 128) | 1024;
        if (i0Var2.Z(i4 & 1, ((306783379 & i4) == 306783378 && (74899 & i8) == 74898) ? false : true)) {
            i0Var2.e0();
            if ((i2 & 1) == 0 || i0Var2.F()) {
                if (i7 != 0) {
                    function6 = null;
                }
                c2Var = new androidx.compose.foundation.layout.c2(16.0f, 16.0f, 16.0f, 16.0f);
                i6 = i8 & (-7169);
            } else {
                i0Var2.c0();
                i6 = i8 & (-7169);
                c2Var = a2Var;
            }
            Function2 function8 = function6;
            i0Var2.t();
            int i9 = i4 << 3;
            int i10 = i4 >> 9;
            int i11 = (i9 & 896) | (i9 & 112) | 6 | ((i4 >> 3) & 7168) | (i10 & 57344) | (i10 & 458752) | (i10 & 3670016) | ((i6 << 21) & 29360128) | ((i4 << 15) & 234881024) | ((i4 << 21) & 1879048192);
            int i12 = i6 << 6;
            i0Var = i0Var2;
            androidx.compose.ui.graphics.a aVar3 = aVar2;
            l.b(TextFieldType.Outlined, str, function5, aVar3, function3, function8, z2, lVar, c2Var, z0Var, r0Var, fVar, i0Var, i11, (i12 & 57344) | ((i4 >> 12) & 112) | ((i4 >> 18) & 14) | (i12 & 7168) | 196608);
            function7 = function8;
            a2Var2 = c2Var;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            a2Var2 = a2Var;
            function7 = function6;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new u4(this, str, function2, z, aVar, lVar, function3, function7, z0Var, r0Var, a2Var2, fVar, i2, i3);
        }
    }

    public void c(String str, Function2 function2, boolean z, androidx.compose.ui.graphics.a aVar, androidx.compose.foundation.interaction.l lVar, androidx.compose.ui.graphics.z0 z0Var, r0 r0Var, androidx.compose.foundation.layout.a2 a2Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z2;
        androidx.compose.ui.graphics.a aVar2;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.foundation.layout.a2 a2Var2;
        int i4;
        androidx.compose.foundation.layout.a2 c2Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(2088762355);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(function2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            z2 = z;
            i3 |= i0Var2.h(z2) ? 256 : 128;
        } else {
            z2 = z;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.h(false) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            aVar2 = aVar;
            i3 |= i0Var2.g(aVar2) ? 16384 : 8192;
        } else {
            aVar2 = aVar;
        }
        if ((i2 & 196608) == 0) {
            i3 |= i0Var2.g(lVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((i2 & 1572864) == 0) {
            i3 |= i0Var2.h(false) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i3 |= i0Var2.i(null) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i3 |= i0Var2.i(null) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i3 |= i0Var2.i(null) ? 536870912 : 268435456;
        }
        int i5 = 24576 | (i0Var2.i(null) ? 4 : 2) | (i0Var2.g(z0Var) ? 32 : 16) | (i0Var2.g(r0Var) ? 256 : 128) | 1024;
        if (i0Var2.Z(i3 & 1, ((306783379 & i3) == 306783378 && (i5 & 9363) == 9362) ? false : true)) {
            i0Var2.e0();
            if ((i2 & 1) == 0 || i0Var2.F()) {
                i4 = i5 & (-7169);
                c2Var = new androidx.compose.foundation.layout.c2(16.0f, 16.0f, 16.0f, 16.0f);
            } else {
                i0Var2.c0();
                i4 = i5 & (-7169);
                c2Var = a2Var;
            }
            i0Var2.t();
            int i6 = i3 << 3;
            int i7 = i3 >> 9;
            int i8 = i4 << 6;
            i0Var = i0Var2;
            l.b(TextFieldType.Filled, str, function2, aVar2, null, null, z2, lVar, c2Var, z0Var, r0Var, null, i0Var, (i6 & 896) | (i6 & 112) | 6 | ((i3 >> 3) & 7168) | (i7 & 57344) | (i7 & 458752) | (i7 & 3670016) | ((i4 << 21) & 29360128) | ((i3 << 15) & 234881024) | ((i3 << 21) & 1879048192), ((i3 >> 12) & 112) | ((i3 >> 18) & 14) | 196608 | (i8 & 7168) | (i8 & 57344));
            a2Var2 = c2Var;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            a2Var2 = a2Var;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new defpackage.p(this, str, function2, z, aVar, lVar, z0Var, r0Var, a2Var2, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0132  */
    /* JADX WARN: Code duplicated, block: B:70:0x015b  */
    public void d(final InputPhase inputPhase, final long j2, final long j3, final d5 d5Var, final boolean z, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2) {
        float f2;
        float f3;
        float f4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(509439888);
        int i3 = i2 | (i0Var.e(inputPhase.ordinal()) ? 4 : 2) | (i0Var.f(j2) ? 32 : 16) | (i0Var.f(j3) ? 256 : 128) | (i0Var.i(d5Var) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.h(z) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            androidx.compose.animation.core.q1 q1VarJ = androidx.compose.animation.core.u1.j(inputPhase, "TextFieldInputState", i0Var, (i3 & 14) | 48, 0);
            androidx.compose.animation.core.v1 v1Var = q1VarJ.f2630a;
            androidx.compose.runtime.h1 h1Var = q1VarJ.f2632d;
            androidx.compose.animation.core.x1 x1Var = androidx.compose.animation.core.c.f2488i;
            InputPhase inputPhase2 = (InputPhase) v1Var.h();
            i0Var.j0(389927550);
            int[] iArr = k5.f5715a;
            int i4 = iArr[inputPhase2.ordinal()];
            float f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (i4 == 1) {
                f2 = 1.0f;
            } else if (i4 != 2) {
                if (i4 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            i0Var.s(false);
            Float fValueOf = Float.valueOf(f2);
            androidx.compose.runtime.w2 w2Var = (androidx.compose.runtime.w2) h1Var;
            InputPhase inputPhase3 = (InputPhase) w2Var.getValue();
            i0Var.j0(389927550);
            int i5 = iArr[inputPhase3.ordinal()];
            if (i5 == 1) {
                f3 = 1.0f;
            } else if (i5 != 2) {
                if (i5 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            int i6 = 0;
            i0Var.s(false);
            Float fValueOf2 = Float.valueOf(f3);
            q1VarJ.f();
            i0Var.j0(-883519390);
            androidx.compose.animation.core.w1 w1VarI = androidx.compose.animation.core.c.i(150, 0, null, 6);
            i0Var.s(false);
            androidx.compose.animation.core.n1 n1VarG = androidx.compose.animation.core.u1.g(q1VarJ, fValueOf, fValueOf2, w1VarI, x1Var, i0Var, 196608);
            i5 i5Var = new i5(i6);
            InputPhase inputPhase4 = (InputPhase) v1Var.h();
            i0Var.j0(1246942589);
            int i7 = iArr[inputPhase4.ordinal()];
            if (i7 == 1) {
                f4 = 1.0f;
            } else {
                if (i7 != 2) {
                    if (i7 != 3) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                } else if (!z) {
                    f4 = 1.0f;
                }
                f4 = 0.0f;
            }
            i0Var.s(false);
            Float fValueOf3 = Float.valueOf(f4);
            InputPhase inputPhase5 = (InputPhase) w2Var.getValue();
            i0Var.j0(1246942589);
            int i8 = iArr[inputPhase5.ordinal()];
            if (i8 == 1) {
                f5 = 1.0f;
            } else if (i8 != 2) {
                if (i8 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                }
            } else if (!z) {
                f5 = 1.0f;
            }
            i0Var.s(false);
            androidx.compose.animation.core.n1 n1VarG2 = androidx.compose.animation.core.u1.g(q1VarJ, fValueOf3, Float.valueOf(f5), (androidx.compose.animation.core.b0) i5Var.invoke(q1VarJ.f(), i0Var, 0), x1Var, i0Var, 196608);
            InputPhase inputPhase6 = (InputPhase) w2Var.getValue();
            i0Var.j0(-2001931362);
            long j4 = iArr[inputPhase6.ordinal()] == 1 ? j2 : j3;
            i0Var.s(false);
            androidx.compose.ui.graphics.colorspace.b bVarG = androidx.compose.ui.graphics.a0.g(j4);
            boolean zG = i0Var.g(bVarG);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                int i9 = androidx.compose.ui.graphics.a0.f7016l;
                objU = (androidx.compose.animation.core.x1) androidx.compose.animation.u.a().invoke(bVarG);
                i0Var.t0(objU);
            }
            androidx.compose.animation.core.x1 x1Var2 = (androidx.compose.animation.core.x1) objU;
            InputPhase inputPhase7 = (InputPhase) v1Var.h();
            i0Var.j0(-2001931362);
            long j5 = iArr[inputPhase7.ordinal()] == 1 ? j2 : j3;
            i0Var.s(false);
            androidx.compose.ui.graphics.a0 a0Var = new androidx.compose.ui.graphics.a0(j5);
            InputPhase inputPhase8 = (InputPhase) w2Var.getValue();
            i0Var.j0(-2001931362);
            long j6 = iArr[inputPhase8.ordinal()] == 1 ? j2 : j3;
            i0Var.s(false);
            androidx.compose.ui.graphics.a0 a0Var2 = new androidx.compose.ui.graphics.a0(j6);
            q1VarJ.f();
            i0Var.j0(-2017811095);
            androidx.compose.animation.core.w1 w1VarI2 = androidx.compose.animation.core.c.i(150, 0, null, 6);
            i0Var.s(false);
            androidx.compose.animation.core.n1 n1VarG3 = androidx.compose.animation.core.u1.g(q1VarJ, a0Var, a0Var2, w1VarI2, x1Var2, i0Var, 196608);
            int i10 = (i3 & 7168) | 384;
            androidx.compose.ui.graphics.colorspace.b bVarG2 = androidx.compose.ui.graphics.a0.g(((androidx.compose.ui.graphics.a0) d5Var.invoke(w2Var.getValue(), i0Var, Integer.valueOf((i10 >> 6) & 112))).f7017a);
            boolean zG2 = i0Var.g(bVarG2);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                int i11 = androidx.compose.ui.graphics.a0.f7016l;
                objU2 = (androidx.compose.animation.core.x1) androidx.compose.animation.u.a().invoke(bVarG2);
                i0Var.t0(objU2);
            }
            androidx.compose.animation.core.x1 x1Var3 = (androidx.compose.animation.core.x1) objU2;
            int i12 = ((((i10 << 3) & 57344) | 3072) >> 9) & 112;
            Object objInvoke = d5Var.invoke(v1Var.h(), i0Var, Integer.valueOf(i12));
            Object objInvoke2 = d5Var.invoke(w2Var.getValue(), i0Var, Integer.valueOf(i12));
            q1VarJ.f();
            i0Var.j0(-1176639650);
            androidx.compose.animation.core.w1 w1VarI3 = androidx.compose.animation.core.c.i(150, 0, null, 6);
            i0Var.s(false);
            fVar.z(Float.valueOf(((Number) n1VarG.getValue()).floatValue()), new androidx.compose.ui.graphics.a0(((androidx.compose.ui.graphics.a0) n1VarG3.getValue()).f7017a), new androidx.compose.ui.graphics.a0(((androidx.compose.ui.graphics.a0) androidx.compose.animation.core.u1.g(q1VarJ, objInvoke, objInvoke2, w1VarI3, x1Var3, i0Var, 196608).getValue()).f7017a), Float.valueOf(((Number) n1VarG2.getValue()).floatValue()), i0Var, 24576);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(inputPhase, j2, j3, d5Var, z, fVar, i2) { // from class: androidx.compose.material.j5
                public final /* synthetic */ InputPhase b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f5693c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ long f5694d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ d5 f5695e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f5696f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.runtime.internal.f f5697g;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1769473);
                    this.f5692a.d(this.b, this.f5693c, this.f5694d, this.f5695e, this.f5696f, this.f5697g, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }
}
