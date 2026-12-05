package in.swiggy.android.composer.feature.onboarding.compose.otp;

import androidx.appcompat.widget.a1;
import androidx.compose.animation.core.d1;
import androidx.compose.foundation.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.material.f0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.focus.r;
import androidx.compose.ui.graphics.p;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.f2;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.input.y;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.compose.search.result.l0;
import in.swiggy.android.compose.search.result.overlays.x;
import in.swiggy.android.composer.common.c0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.b0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e {
    public static final void a(final q qVar, final int i2, final float f2, final String str, final b1 b1Var, final boolean z, final boolean z2, final boolean z3, final long j2, final long j3, final long j4, final long j5, final long j6, final androidx.dynamicanimation.animation.g gVar, final androidx.compose.ui.graphics.drawscope.h hVar, final r rVar, final Function1 function1, final Function1 function2, final Function1 function3, m mVar, final int i3, final int i4) {
        int i5;
        int i6;
        String strValueOf;
        i0 i0Var = (i0) mVar;
        i0Var.l0(106026518);
        if ((i3 & 6) == 0) {
            i5 = (i0Var.g(qVar) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= i0Var.e(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= i0Var.d(f2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= i0Var.g(str) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= i0Var.g(b1Var) ? 16384 : 8192;
        }
        int i7 = i3 & 196608;
        int i8 = Streams.DEFAULT_BUFFER_SIZE;
        if (i7 == 0) {
            i5 |= i0Var.h(z) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= i0Var.h(z2) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= i0Var.h(z3) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= i0Var.f(j2) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i5 |= i0Var.f(j3) ? 536870912 : 268435456;
        }
        if ((i4 & 6) == 0) {
            i6 = i4 | (i0Var.f(j4) ? 4 : 2);
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= i0Var.f(j5) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= i0Var.f(j6) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= (i4 & 4096) == 0 ? i0Var.g(gVar) : i0Var.i(gVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= (32768 & i4) == 0 ? i0Var.g(hVar) : i0Var.i(hVar) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            if (i0Var.g(rVar)) {
                i8 = 131072;
            }
            i6 |= i8;
        }
        if ((i4 & 1572864) == 0) {
            i6 |= i0Var.i(function1) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i6 |= i0Var.i(function2) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i6 |= i0Var.i(function3) ? 67108864 : 33554432;
        }
        if (i0Var.Z(i5 & 1, ((i5 & 306783379) == 306783378 && (i6 & 38347923) == 38347922) ? false : true)) {
            q qVarE = n2.e(qVar, 1.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function8);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                int length = str.length();
                objU = t.p(new y(4, str, com.facebook.appevents.j.e(length, length)));
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            boolean z4 = (i5 & 7168) == 2048;
            Object objU2 = i0Var.U();
            if (z4 || objU2 == w0Var) {
                objU2 = new OTPViewKt$OtpView$8$1$1(h1Var, str, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, str, (Function2) objU2);
            y yVar = (y) h1Var.getValue();
            boolean z5 = ((i6 & 234881024) == 67108864) | ((i5 & 112) == 32);
            Object objU3 = i0Var.U();
            if (z5 || objU3 == w0Var) {
                objU3 = new g2(i2, function3, h1Var, 4);
                i0Var.t0(objU3);
            }
            Function1 function9 = (Function1) objU3;
            n nVar = n.b;
            q qVarC = androidx.compose.ui.focus.t.c(com.google.android.gms.ads.y.j(n2.o(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), rVar);
            boolean z6 = (i6 & 3670016) == 1048576;
            Object objU4 = i0Var.U();
            if (z6 || objU4 == w0Var) {
                objU4 = new d1(24, function1);
                i0Var.t0(objU4);
            }
            String str2 = "otpView";
            q qVarG = h2.g(androidx.compose.ui.focus.c.b(qVarC, (Function1) objU4), "otpView");
            androidx.compose.foundation.text.h1 h1Var2 = androidx.compose.foundation.text.h1.f4731e;
            int i9 = i5;
            f0.m(yVar, function9, qVarG, false, null, null, androidx.compose.foundation.text.h1.a(0, 3, 0, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU), null, 0, 0, null, null, i0Var, 0);
            i0Var = i0Var;
            q qVarE2 = n2.e(nVar, 1.0f);
            i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3591g, androidx.compose.ui.b.f6887j, i0Var, 6);
            int iHashCode2 = Long.hashCode(i0Var.T);
            k kVarM2 = i0Var.m();
            q qVarD2 = j.d(i0Var, qVarE2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var, function6, i0Var, function7);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function8);
            int length2 = str.length();
            i0Var.j0(634254505);
            int i10 = 0;
            while (i10 < i2) {
                q qVarG2 = h2.g(nVar, str2 + i10);
                Character chF = b0.F(i10, str);
                if (chF == null || (strValueOf = String.valueOf(chF.charValue())) == null) {
                    strValueOf = "";
                }
                int i11 = i9 >> 3;
                int i12 = i6 << 6;
                i0 i0Var2 = i0Var;
                c(qVarG2, f2, i10, strValueOf, b1Var, z2, b0.F(i10, str) != null, length2 == i10, z3, z, j2, j3, j4, j5, j6, gVar, hVar, function2, i0Var2, (i11 & 458752) | (i11 & 112) | (i9 & 57344) | ((i9 << 3) & 234881024) | ((i9 << 12) & 1879048192), ((i9 >> 24) & 126) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752) | (i12 & 3670016) | (i6 & 29360128));
                i0Var = i0Var2;
                i10++;
                str2 = str2;
                nVar = nVar;
            }
            a1.x(i0Var, false, true, true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.feature.onboarding.compose.otp.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i3 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i4);
                    e.a(qVar, i2, f2, str, b1Var, z, z2, z3, j2, j3, j4, j5, j6, gVar, hVar, rVar, function1, function2, function3, (m) obj, iT, iT2);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(final q qVar, int i2, final String str, final float f2, final float f3, boolean z, long j2, final long j3, final long j4, long j5, final long j6, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final androidx.compose.ui.graphics.drawscope.h hVar, final androidx.dynamicanimation.animation.g gVar, final b1 b1Var, final Function1 function1, m mVar, final int i3) {
        i0 i0Var;
        final int i4;
        final boolean z6;
        final long j7;
        final long j8;
        int i5;
        int i6;
        boolean z7;
        long j9;
        long j10;
        r rVar;
        boolean z8;
        f2 f2Var;
        long j11;
        function1.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(2075350392);
        int i7 = i3 | (i0Var2.g(qVar) ? 4 : 2) | 48 | (i0Var2.g(str) ? 256 : 128) | (i0Var2.d(f2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.d(f3) ? 16384 : 8192) | 720896 | (i0Var2.f(j3) ? 8388608 : 4194304) | (i0Var2.f(j4) ? 67108864 : 33554432) | 268435456;
        int i8 = 262144 | (i0Var2.f(j6) ? 4 : 2) | (i0Var2.h(z2) ? 32 : 16) | (i0Var2.h(z3) ? 256 : 128) | (i0Var2.h(z4) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.h(z5) ? 16384 : 8192) | (i0Var2.i(hVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.g(gVar) ? 1048576 : 524288) | (i0Var2.g(b1Var) ? 8388608 : 4194304) | (i0Var2.i(function1) ? 67108864 : 33554432);
        if (i0Var2.Z(i7 & 1, ((i7 & 306783379) == 306783378 && (i8 & 38347923) == 38347922) ? false : true)) {
            i0Var2.e0();
            if ((i3 & 1) == 0 || i0Var2.F()) {
                i5 = i7 & (-1882718209);
                i6 = 6;
                z7 = true;
                j9 = in.swiggy.android.dls.compose.theme.a.n0;
                j10 = in.swiggy.android.dls.compose.theme.a.T;
            } else {
                i0Var2.c0();
                i5 = i7 & (-1882718209);
                i6 = i2;
                z7 = z;
                j9 = j2;
                j10 = j5;
            }
            i0Var2.t();
            Object objU = i0Var2.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = Integer.valueOf(i6);
                i0Var2.t0(objU);
            }
            int iIntValue = ((Number) objU).intValue();
            int i9 = i5;
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = t.p(Boolean.FALSE);
                i0Var2.t0(objU2);
            }
            h1 h1Var = (h1) objU2;
            int i10 = i6;
            Object objU3 = i0Var2.U();
            if (objU3 == w0Var) {
                objU3 = w.d(i0Var2);
            }
            r rVar2 = (r) objU3;
            androidx.compose.ui.focus.j jVar = (androidx.compose.ui.focus.j) i0Var2.k(i1.f8067i);
            f2 f2Var2 = (f2) i0Var2.k(i1.q);
            h1 h1VarD = t.d(((LifecycleOwner) i0Var2.k(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle().getCurrentStateFlow(), i0Var2, 0);
            Object objU4 = i0Var2.U();
            if (objU4 == w0Var) {
                objU4 = t.p(Boolean.FALSE);
                i0Var2.t0(objU4);
            }
            h1 h1Var2 = (h1) objU4;
            if (z5) {
                i0Var2.j0(710656234);
                Lifecycle.State state = (Lifecycle.State) h1VarD.getValue();
                Boolean bool = (Boolean) h1Var2.getValue();
                bool.getClass();
                boolean zG = i0Var2.g(h1VarD) | i0Var2.g(f2Var2);
                f2Var = f2Var2;
                Object objU5 = i0Var2.U();
                if (zG || objU5 == w0Var) {
                    objU5 = new OTPViewKt$OtpView$2$1(rVar2, f2Var, h1Var2, h1VarD, null);
                    rVar = rVar2;
                    i0Var2.t0(objU5);
                } else {
                    rVar = rVar2;
                }
                androidx.compose.runtime.j.i(state, bool, (Function2) objU5, i0Var2);
                z8 = false;
            } else {
                z7 = z7;
                rVar = rVar2;
                z8 = false;
                f2Var = f2Var2;
                i0Var2.j0(704948266);
            }
            i0Var2.s(z8);
            Boolean boolValueOf = Boolean.valueOf(z5);
            boolean zI = ((i8 & 57344) == 16384) | i0Var2.i(jVar) | i0Var2.g(f2Var);
            Object objU6 = i0Var2.U();
            if (zI || objU6 == w0Var) {
                objU6 = new OTPViewKt$OtpView$3$1(z5, jVar, f2Var, null);
                i0Var2.t0(objU6);
            }
            androidx.compose.runtime.j.g(i0Var2, boolValueOf, (Function2) objU6);
            q qVarG = n2.g(qVar, f3);
            boolean zBooleanValue = ((Boolean) h1Var.getValue()).booleanValue();
            if (z4) {
                j11 = in.swiggy.android.dls.compose.theme.a.f44646d;
            } else {
                j11 = z3 ? in.swiggy.android.dls.compose.theme.a.n0 : j6;
            }
            Object objU7 = i0Var2.U();
            if (objU7 == w0Var) {
                objU7 = new androidx.compose.foundation.text.n(23, h1Var);
                i0Var2.t0(objU7);
            }
            Function1 function2 = (Function1) objU7;
            boolean zG2 = i0Var2.g(f2Var);
            Object objU8 = i0Var2.U();
            if (zG2 || objU8 == w0Var) {
                objU8 = new l0(17, rVar, f2Var);
                i0Var2.t0(objU8);
            }
            Function1 function3 = (Function1) objU8;
            boolean z9 = (i8 & 234881024) == 67108864;
            Object objU9 = i0Var2.U();
            if (z9 || objU9 == w0Var) {
                objU9 = new in.swiggy.android.atlas.polygon.c(iIntValue, function1);
                i0Var2.t0(objU9);
            }
            int i11 = i8 >> 9;
            boolean z10 = z7;
            i0Var = i0Var2;
            a(qVarG, iIntValue, f2, str, b1Var, z2, zBooleanValue, z10, j9, j3, j11, j4, j10, gVar, hVar, rVar, function2, function3, (Function1) objU9, i0Var, ((i9 >> 3) & 896) | 48 | ((i9 << 3) & 7168) | (i11 & 57344) | ((i8 << 12) & 458752) | 12582912 | ((i9 << 6) & 1879048192), ((i9 >> 21) & 112) | 1769472 | (i11 & 7168) | ((i8 >> 3) & 57344));
            i4 = i10;
            z6 = z10;
            j7 = j9;
            j8 = j10;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            i4 = i2;
            z6 = z;
            j7 = j2;
            j8 = j5;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(i4, str, f2, f3, z6, j7, j3, j4, j8, j6, z2, z3, z4, z5, hVar, gVar, b1Var, function1, i3) { // from class: in.swiggy.android.composer.feature.onboarding.compose.otp.b
                public final /* synthetic */ int b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f38065c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ float f38066d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ float f38067e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f38068f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ long f38069g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ long f38070h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ long f38071i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ long f38072j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ long f38073k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ boolean f38074l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                public final /* synthetic */ boolean f38075m;
                public final /* synthetic */ boolean n;
                public final /* synthetic */ boolean o;
                public final /* synthetic */ androidx.compose.ui.graphics.drawscope.h p;
                public final /* synthetic */ androidx.dynamicanimation.animation.g q;
                public final /* synthetic */ b1 r;
                public final /* synthetic */ Function1 s;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    e.b(this.f38064a, this.b, this.f38065c, this.f38066d, this.f38067e, this.f38068f, this.f38069g, this.f38070h, this.f38071i, this.f38072j, this.f38073k, this.f38074l, this.f38075m, this.n, this.o, this.p, this.q, this.r, this.s, (m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void c(final q qVar, final float f2, int i2, final String str, final b1 b1Var, final boolean z, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final long j2, final long j3, final long j4, final long j5, final long j6, final androidx.dynamicanimation.animation.g gVar, final androidx.compose.ui.graphics.drawscope.h hVar, final Function1 function1, m mVar, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        i0 i0Var;
        boolean z6;
        i0 i0Var2;
        int i8;
        i0 i0Var3;
        int i9;
        boolean z7;
        function1.getClass();
        i0 i0Var4 = (i0) mVar;
        i0Var4.l0(-1860916713);
        if ((i3 & 6) == 0) {
            i5 = i3 | (i0Var4.g(qVar) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= i0Var4.d(f2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= i0Var4.e(i2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= i0Var4.g(str) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= i0Var4.g(b1Var) ? 16384 : 8192;
        }
        int i10 = i3 & 196608;
        int i11 = Streams.DEFAULT_BUFFER_SIZE;
        if (i10 == 0) {
            i5 |= i0Var4.h(z) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= i0Var4.h(z2) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= i0Var4.h(z3) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= i0Var4.h(z4) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i5 |= i0Var4.h(z5) ? 536870912 : 268435456;
        }
        int i12 = i5;
        if ((i4 & 6) == 0) {
            i6 = i4 | (i0Var4.f(j2) ? 4 : 2);
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= i0Var4.f(j3) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= i0Var4.f(j4) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= i0Var4.f(j5) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= i0Var4.f(j6) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            if ((i4 & 262144) == 0 ? i0Var4.g(gVar) : i0Var4.i(gVar)) {
                i11 = 131072;
            }
            i6 |= i11;
        }
        if ((i4 & 1572864) == 0) {
            i6 |= (i4 & 2097152) == 0 ? i0Var4.g(hVar) : i0Var4.i(hVar) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i6 |= i0Var4.i(function1) ? 8388608 : 4194304;
        }
        int i13 = i6;
        if (i0Var4.Z(i12 & 1, ((i12 & 306783379) == 306783378 && (4793491 & i13) == 4793490) ? false : true)) {
            Object objU = i0Var4.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = t.p("");
                i0Var4.t0(objU);
            }
            h1 h1Var = (h1) objU;
            if (z4 && z && z3 && !z2) {
                i0Var4.j0(868676284);
                String str2 = (String) h1Var.getValue();
                Boolean bool = Boolean.TRUE;
                Object objU2 = i0Var4.U();
                if (objU2 == w0Var) {
                    objU2 = new OTPViewKt$PinField$1$1(h1Var, null);
                    i0Var4.t0(objU2);
                }
                androidx.compose.runtime.j.i(str2, bool, (Function2) objU2, i0Var4);
                z6 = false;
            } else {
                z6 = false;
                i0Var4.j0(856709323);
            }
            i0Var4.s(z6);
            Object objU3 = i0Var4.U();
            if (objU3 == w0Var) {
                objU3 = new x(21);
                i0Var4.t0(objU3);
            }
            q qVarC = n2.c(n2.s(androidx.compose.ui.semantics.r.a(qVar, (Function1) objU3), f2), 1.0f);
            boolean z8 = ((i13 & 458752) == 131072 || ((i13 & 262144) != 0 && i0Var4.i(gVar))) | ((1879048192 & i12) == 536870912) | ((57344 & i13) == 16384) | ((i12 & 3670016) == 1048576) | ((i13 & 896) == 256) | ((i12 & 458752) == 131072) | ((i12 & 29360128) == 8388608) | ((i13 & 112) == 32) | ((i13 & 14) == 4) | ((i13 & 3670016) == 1048576 || ((i13 & 2097152) != 0 && i0Var4.i(hVar)));
            Object objU4 = i0Var4.U();
            if (z8 || objU4 == w0Var) {
                i0Var2 = i0Var4;
                i8 = 8388608;
                Function1 function2 = new Function1() { // from class: in.swiggy.android.composer.feature.onboarding.compose.otp.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        long j7;
                        androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                        dVar.getClass();
                        long jH = dVar.h();
                        androidx.compose.ui.graphics.l lVarA = p.a();
                        lVarA.l();
                        float f3 = gVar.f10501a;
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L);
                        androidx.compose.ui.graphics.l.d(lVarA, new androidx.compose.ui.geometry.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Float.intBitsToFloat((int) (jH >> 32)), Float.intBitsToFloat((int) (jH & 4294967295L)), jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits));
                        lVarA.e();
                        if (z5) {
                            j7 = j6;
                        } else if (z2) {
                            j7 = j4;
                        } else {
                            j7 = (z && z3) ? j3 : j2;
                        }
                        androidx.compose.ui.graphics.drawscope.d.j0(dVar, lVarA, j7, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, hVar, 52);
                        return Unit.f87273a;
                    }
                };
                i0Var2.t0(function2);
                objU4 = function2;
            } else {
                i0Var2 = i0Var4;
                i8 = 8388608;
            }
            q qVarA = androidx.compose.ui.draw.h.a(qVarC, (Function1) objU4);
            boolean z9 = ((i12 & 896) == 256) | ((i13 & 29360128) == i8);
            Object objU5 = i0Var2.U();
            if (z9 || objU5 == w0Var) {
                i7 = i2;
                objU5 = new c0(i7, 2, function1);
                i0Var2.t0(objU5);
            } else {
                i7 = i2;
            }
            q qVarK = androidx.compose.foundation.p.k(qVarA, false, null, null, null, (Function0) objU5, 15);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            k kVarM = i0Var2.m();
            q qVarD = j.d(i0Var2, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            n nVar = n.b;
            if (z4 && str.equals("") && z && z3 && !z2) {
                i0Var2.j0(-406777072);
                i0 i0Var5 = i0Var2;
                i9 = 3;
                in.swiggy.android.commons.utils.c.p((String) h1Var.getValue(), n2.y(nVar, null, 3), z5 ? j6 : j5, 0L, null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 0, false, 0, 0, null, b1Var, false, i0Var5, 48, (i12 << 6) & 3670016, 196088);
                i0Var3 = i0Var5;
                z7 = false;
            } else {
                i0Var3 = i0Var2;
                i9 = 3;
                z7 = false;
                i0Var3.j0(-419716379);
            }
            i0Var3.s(z7);
            i0 i0Var6 = i0Var3;
            in.swiggy.android.commons.utils.c.p(str, n2.y(nVar, null, i9), 0L, 0L, null, 0L, new androidx.compose.ui.text.style.j(i9), 0L, 0, false, 0, 0, null, b1Var, false, i0Var6, ((i12 >> 9) & 14) | 48, (i12 << 6) & 3670016, 196092);
            i0Var = i0Var6;
            i0Var.s(true);
        } else {
            i7 = i2;
            i0Var = i0Var4;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i14 = i7;
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.feature.onboarding.compose.otp.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i3 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i4);
                    e.c(qVar, f2, i14, str, b1Var, z, z2, z3, z4, z5, j2, j3, j4, j5, j6, gVar, hVar, function1, (m) obj, iT, iT2);
                    return Unit.f87273a;
                }
            };
        }
    }
}
