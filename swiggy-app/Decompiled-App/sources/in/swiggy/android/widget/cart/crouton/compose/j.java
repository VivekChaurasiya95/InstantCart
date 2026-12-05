package in.swiggy.android.widget.cart.crouton.compose;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.appcompat.app.c0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.runtime.q2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.node.h0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f69165a = i0.b(1375731712);
    public static final float b = 40.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f69166c = 15.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final in.swiggy.android.widget.cart.crouton.compose.kit.i f69167d;

    static {
        long j2 = a0.f7009e;
        f69167d = new in.swiggy.android.widget.cart.crouton.compose.kit.i(1, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, j2, j2);
    }

    public static final void a(in.swiggy.android.widget.cart.crouton.compose.kit.i iVar, boolean z, boolean z2, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        float f2;
        boolean z3;
        int i4;
        in.swiggy.android.widget.cart.crouton.compose.kit.i iVar2 = iVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1067159350);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(iVar2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.h(z2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        boolean z4 = false;
        boolean z5 = true;
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            float f3 = 1.0f;
            androidx.compose.ui.q qVarE = n2.e(qVar, 1.0f);
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(4.0f, true, new c0(false)), androidx.compose.ui.b.f6887j, i0Var, 6);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(-1546057800);
            int i5 = iVar2.f69184a;
            int i6 = iVar2.b;
            int i7 = 0;
            while (i7 < i5) {
                i0Var.j0(-683111180);
                if (z || i7 == i6) {
                    if (i7 < i6) {
                        f2 = f3;
                    } else {
                        f2 = i7 == i6 ? iVar2.f69185c * 0.01f : 0.0f;
                    }
                    boolean z6 = i7 == i6 ? z5 : z4;
                    float f4 = z6 ? iVar2.f69186d : iVar2.f69187e;
                    boolean z7 = (!z6 || f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f2 >= f3) ? z4 : z5;
                    if (z6 && f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f2 < f3 && !z2) {
                        z4 = z5;
                    }
                    float f5 = f2;
                    long j2 = iVar2.f69188f;
                    long j3 = iVar2.f69189g;
                    if (f4 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        androidx.compose.foundation.layout.internal.a.a("invalid weight; must be greater than zero");
                    }
                    z3 = false;
                    if (f4 > Float.MAX_VALUE) {
                        f4 = Float.MAX_VALUE;
                    }
                    i4 = i5;
                    b(f5, z7, z4, j2, j3, new r1(f4, z5), i0Var, 0);
                    i0Var.s(false);
                } else {
                    i0Var.s(z4);
                    i4 = i5;
                    i6 = i6;
                    z3 = z4;
                }
                i7++;
                i5 = i4;
                z4 = z3;
                z5 = z5;
                i6 = i6;
                f3 = 1.0f;
                iVar2 = iVar;
            }
            i0Var.s(z4);
            i0Var.s(z5);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.searchLocation.ui.header.a(iVar, z, z2, qVar, i2);
        }
    }

    public static final void b(final float f2, final boolean z, final boolean z2, final long j2, final long j3, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(349617491);
        int i3 = i2 | (i0Var.d(f2) ? 4 : 2) | (i0Var.h(z) ? 32 : 16) | (i0Var.h(z2) ? 256 : 128) | (i0Var.f(j2) ? 2048 : 1024) | (i0Var.f(j3) ? 16384 : 8192) | (i0Var.g(qVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            final y2 y2VarB = androidx.compose.animation.core.e.b(f2, null, null, null, i0Var, i3 & 14, 30);
            boolean z3 = ((Number) y2VarB.getValue()).floatValue() >= 1.0f;
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.j.o(-1.0f);
                i0Var.t0(objU);
            }
            final q2 q2Var = (q2) objU;
            Boolean boolValueOf = Boolean.valueOf(z2);
            Float fValueOf = Float.valueOf(f2);
            boolean z4 = (i3 & 896) == 256;
            Object objU2 = i0Var.U();
            if (z4 || objU2 == w0Var) {
                objU2 = new CartCroutonProgressBarKt$ProgressSegment$1$1(z2, q2Var, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.i(boolValueOf, fValueOf, (Function2) objU2, i0Var);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            final float fV0 = dVar.v0(b);
            final float fV1 = dVar.v0(3.0f);
            final float fV2 = dVar.v0(f69166c);
            final float fV3 = dVar.v0(2.0f);
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            boolean zG = i0Var.g(context);
            Object objU3 = i0Var.U();
            if (zG || objU3 == w0Var) {
                objU3 = context.getDrawable(in.swiggy.dls.im.componentkit.c.im_ck_glow);
                i0Var.t0(objU3);
            }
            final Drawable drawable = (Drawable) objU3;
            androidx.compose.ui.q qVarG = n2.g(qVar, 3.0f);
            boolean zD = ((i3 & 7168) == 2048) | i0Var.d(fV3) | i0Var.g(y2VarB) | i0Var.h(z3) | ((i3 & 57344) == 16384) | i0Var.d(fV0) | ((i3 & 112) == 32) | i0Var.i(drawable) | i0Var.d(fV2) | i0Var.d(fV1);
            Object objU4 = i0Var.U();
            if (zD || objU4 == w0Var) {
                final boolean z5 = z3;
                Function1 function1 = new Function1() { // from class: in.swiggy.android.widget.cart.crouton.compose.h
                    /* JADX WARN: Code duplicated, block: B:23:0x0169  */
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        List listJ;
                        Drawable drawable2;
                        h0 h0Var = (h0) obj;
                        h0Var.getClass();
                        androidx.compose.ui.graphics.drawscope.b bVar = h0Var.f7814a;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (bVar.h() >> 32));
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (bVar.h() & 4294967295L));
                        long j4 = j.f69165a;
                        float f3 = fV3;
                        androidx.compose.ui.graphics.drawscope.d.T(h0Var, j4, 0L, bVar.h(), (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), null, 242);
                        y2 y2Var = y2VarB;
                        if (((Number) y2Var.getValue()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            float fFloatValue = fIntBitsToFloat * ((Number) y2Var.getValue()).floatValue();
                            if (z5) {
                                long j5 = j3;
                                listJ = kotlin.collections.a0.j(new a0(j5), new a0(j5));
                            } else {
                                long j6 = j2;
                                listJ = kotlin.collections.a0.j(new a0(a0.c(0.4f, j6, 14)), new a0(j6));
                            }
                            androidx.compose.ui.graphics.drawscope.d.X(h0Var, com.moengage.pushbase.a.z(listJ, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 0L, (((long) Float.floatToRawIntBits(fFloatValue)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), null, 242);
                            q2 q2Var2 = q2Var;
                            float fI = q2Var2.i();
                            if (in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO <= fI && fI <= 1.0f) {
                                float f4 = fV0;
                                float fI2 = (q2Var2.i() * (fFloatValue + f4)) + (-f4);
                                float f5 = f4 + fI2;
                                float f6 = fI2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : fI2;
                                float f7 = f5 > fFloatValue ? fFloatValue : f5;
                                if (f7 > f6) {
                                    Float fValueOf2 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    long j7 = a0.f7009e;
                                    float f8 = f6;
                                    androidx.compose.ui.graphics.drawscope.d.A(h0Var, com.moengage.pushbase.a.A(new Pair[]{new Pair(fValueOf2, new a0(a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, j7, 14))), new Pair(Float.valueOf(0.5f), new a0(a0.c(0.7f, j7, 14))), new Pair(Float.valueOf(1.0f), new a0(a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, j7, 14)))}, fI2, f5, 8), (((long) Float.floatToRawIntBits(f8)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(f7 - f8)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 120);
                                }
                            }
                            if (z && (drawable2 = drawable) != null) {
                                float f9 = fV2;
                                int i4 = (int) (fFloatValue - (f9 / 2.0f));
                                int i5 = (int) ((fV1 - f9) / 2.0f);
                                androidx.compose.ui.graphics.y yVarK = bVar.b.k();
                                drawable2.setBounds(i4, i5, (int) (i4 + f9), (int) (i5 + f9));
                                drawable2.draw(androidx.compose.ui.graphics.d.a(yVarK));
                            }
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(function1);
                objU4 = function1;
            }
            androidx.compose.ui.q qVarC = androidx.compose.ui.draw.h.c(qVarG, (Function1) objU4);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarC);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(f2, z, z2, j2, j3, qVar, i2) { // from class: in.swiggy.android.widget.cart.crouton.compose.i

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ float f69160a;
                public final /* synthetic */ boolean b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f69161c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ long f69162d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ long f69163e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f69164f;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    j.b(this.f69160a, this.b, this.f69161c, this.f69162d, this.f69163e, this.f69164f, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }
}
