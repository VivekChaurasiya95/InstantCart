package in.swiggy.dls.do_component_kit.fabButtonWidget.ui.composable;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.p;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.x0;
import androidx.compose.ui.text.z0;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.composer.feature.referral.ui.pop.k;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.widget.restaurant.card.compose.r1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;
import kotlin.text.b0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class g {
    public static final void a(final float f2, final float f3, final float f4, final float f5, final long j2, final androidx.compose.animation.core.b bVar, m mVar, final int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(786542445);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.d(f2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.d(f3) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.d(f4) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.d(f5) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.f(j2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= (i2 & 262144) == 0 ? i0Var.g(bVar) : i0Var.i(bVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            q qVarO = n2.o(n.b, f2);
            boolean z = (458752 & i3) == 131072 || ((i3 & 262144) != 0 && i0Var.i(bVar));
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (z || objU == w0Var) {
                objU = new in.swiggy.android.compose.search.result.overlays.g(bVar, 14);
                i0Var.t0(objU);
            }
            q qVarH = androidx.compose.ui.graphics.i0.h(qVarO, (Function1) objU);
            boolean z2 = ((i3 & 896) == 256) | ((57344 & i3) == 16384) | ((i3 & 112) == 32) | ((i3 & 7168) == 2048);
            Object objU2 = i0Var.U();
            if (z2 || objU2 == w0Var) {
                k kVar = new k(f4, f3, f5, 4, j2);
                i0Var.t0(kVar);
                objU2 = kVar;
            }
            f2.c(qVarH, (Function1) objU2, i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.do_component_kit.fabButtonWidget.ui.composable.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    g.a(f2, f3, f4, f5, j2, bVar, (m) obj, j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(final String str, final float f2, final float f3, final float f4, final long j2, final androidx.compose.animation.core.b bVar, final long j3, m mVar, final int i2) {
        int i3;
        str.getClass();
        bVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(27063201);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.d(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.d(f3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.d(f4) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.f(j2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= (i2 & 262144) == 0 ? i0Var.g(bVar) : i0Var.i(bVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        int i4 = i3;
        if ((1572864 & i2) == 0) {
            i4 |= i0Var.f(j3) ? 1048576 : 524288;
        }
        int i5 = i4;
        if (i0Var.Z(i5 & 1, (i5 & 599187) != 599186)) {
            final Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            q qVarO = n2.o(n.b, 2.0f * f2);
            boolean zI = ((458752 & i5) == 131072 || ((i5 & 262144) != 0 && i0Var.i(bVar))) | ((57344 & i5) == 16384) | ((3670016 & i5) == 1048576) | i0Var.i(context) | ((i5 & 14) == 4) | ((i5 & 896) == 256) | ((i5 & 7168) == 2048);
            Object objU = i0Var.U();
            if (zI || objU == l.f6605a) {
                Function1 function1 = new Function1() { // from class: in.swiggy.dls.do_component_kit.fabButtonWidget.ui.composable.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                        dVar.getClass();
                        Paint paint = com.facebook.appevents.c.b().f7118a;
                        paint.setColor(androidx.compose.ui.graphics.i0.o(a0.c(((Number) bVar.d()).floatValue(), j2, 14)));
                        paint.setTextSize(dVar.U(j3));
                        paint.setAntiAlias(true);
                        paint.setTypeface(androidx.core.content.res.m.a(context, in.swiggy.android.dls.j.gilroy_bold));
                        paint.setLetterSpacing(0.02f);
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.h() >> 32));
                        String str2 = str;
                        RectF rectF = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat, str2.length() < 8 ? Float.intBitsToFloat((int) (dVar.h() & 4294967295L)) : Float.intBitsToFloat((int) (dVar.h() & 4294967295L)) + 5.0f);
                        Path path = new Path();
                        path.arcTo(rectF, f3, f4);
                        androidx.compose.ui.graphics.d.a(dVar.x0().k()).drawTextOnPath(str2, path, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, paint);
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(function1);
                objU = function1;
            }
            f2.c(qVarO, (Function1) objU, i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.do_component_kit.fabButtonWidget.ui.composable.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    g.b(str, f2, f3, f4, j2, bVar, j3, (m) obj, j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void c(q qVar, final float f2, final float f3, final float f4, final long j2, long j3, String str, final long j4, final long j5, float f5, final String str2, final Function0 function0, m mVar, final int i2) {
        final String str3;
        i0 i0Var;
        final q qVar2;
        final long j6;
        final float f6;
        float f7;
        w0 w0Var;
        float f8;
        h1 h1Var;
        androidx.compose.animation.core.b bVar;
        boolean z;
        char c2;
        b1 b1Var;
        z0 z0Var;
        androidx.compose.animation.core.b bVar2;
        Object objConcat;
        String str4;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1243923283);
        int i3 = i2 | 6 | (i0Var2.f(j2) ? 16384 : 8192) | 196608 | (i0Var2.g(str) ? 1048576 : 524288) | (i0Var2.f(j4) ? 8388608 : 4194304) | 805306368;
        int i4 = (i0Var2.g(str2) ? 4 : 2) | (i0Var2.i(function0) ? 32 : 16);
        if (i0Var2.Z(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 19) == 18) ? false : true)) {
            long jC = androidx.compose.ui.graphics.i0.c(4293914607L);
            androidx.compose.ui.hapticfeedback.a aVar = (androidx.compose.ui.hapticfeedback.a) i0Var2.k(i1.f8070l);
            Object objU = i0Var2.U();
            w0 w0Var2 = l.f6605a;
            if (objU == w0Var2) {
                objU = t.p(Boolean.FALSE);
                i0Var2.t0(objU);
            }
            h1 h1Var2 = (h1) objU;
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var2) {
                objU2 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var2.t0(objU2);
            }
            androidx.compose.animation.core.b bVar3 = (androidx.compose.animation.core.b) objU2;
            Object objU3 = i0Var2.U();
            if (objU3 == w0Var2) {
                objU3 = androidx.compose.animation.core.c.a(1.0f);
                i0Var2.t0(objU3);
            }
            androidx.compose.animation.core.b bVar4 = (androidx.compose.animation.core.b) objU3;
            Boolean bool = (Boolean) h1Var2.getValue();
            bool.getClass();
            boolean zI = i0Var2.i(bVar4) | i0Var2.i(bVar3);
            Object objU4 = i0Var2.U();
            if (zI || objU4 == w0Var2) {
                objU4 = new FabButtonWithTextCurveWidgetKt$FabButtonWithTextCurveWidget$2$1(bVar4, bVar3, h1Var2, null);
                i0Var2.t0(objU4);
            }
            j.g(i0Var2, bool, (Function2) objU4);
            Object objU5 = i0Var2.U();
            if (objU5 == w0Var2) {
                androidx.compose.ui.unit.g gVar = new androidx.compose.ui.unit.g(0.63f * f2);
                i0Var2.t0(gVar);
                objU5 = gVar;
            }
            float f9 = ((androidx.compose.ui.unit.g) objU5).f8729a;
            Object objU6 = i0Var2.U();
            if (objU6 == w0Var2) {
                androidx.compose.ui.unit.g gVar2 = new androidx.compose.ui.unit.g(0.42f * f2);
                i0Var2.t0(gVar2);
                objU6 = gVar2;
            }
            float f10 = ((androidx.compose.ui.unit.g) objU6).f8729a;
            z0 z0VarE = in.swiggy.android.discovery.viewmodels.l.E(i0Var2);
            float fV0 = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).v0(f10);
            Object objU7 = i0Var2.U();
            if (objU7 == w0Var2) {
                objU7 = new b1(0L, j5, null, null, null, 0L, 0L, null, null, 0, 0L, null, null, 0, 16777213);
                i0Var2.t0(objU7);
            }
            b1 b1Var2 = (b1) objU7;
            boolean zD = ((i3 & 3670016) == 1048576) | i0Var2.d(fV0) | i0Var2.g(b1Var2);
            Object objU8 = i0Var2.U();
            if (zD || objU8 == w0Var2) {
                float f11 = ((float) (((double) fV0) * 6.283185307179586d)) * 0.81666666f;
                f7 = fV0;
                w0Var = w0Var2;
                f8 = f10;
                h1Var = h1Var2;
                bVar = bVar3;
                z = true;
                c2 = SafeJsonPrimitive.NULL_CHAR;
                b1Var = b1Var2;
                z0Var = z0VarE;
                bVar2 = bVar4;
                str3 = str;
                float f12 = (int) (z0.a(z0Var, str, b1Var, 0, 0, 0L, null, 1020).f8701c >> 32);
                if (f12 <= f11) {
                    objConcat = str3;
                } else {
                    int length = ((int) ((str3.length() * f11) / f12)) - 1;
                    if (length < 0) {
                        length = 0;
                    }
                    objConcat = b0.I(length, str3).concat("…");
                }
                i0Var2.t0(objConcat);
            } else {
                objConcat = objU8;
                f8 = f10;
                h1Var = h1Var2;
                bVar = bVar3;
                f7 = fV0;
                w0Var = w0Var2;
                z = true;
                c2 = SafeJsonPrimitive.NULL_CHAR;
                str3 = str;
                b1Var = b1Var2;
                z0Var = z0VarE;
                bVar2 = bVar4;
            }
            String str5 = (String) objConcat;
            boolean zG = i0Var2.g(str5) | i0Var2.g(b1Var);
            Object objU9 = i0Var2.U();
            if (zG || objU9 == w0Var) {
                str4 = str5;
                objU9 = z0.a(z0Var, str4, b1Var, 0, 0, 0L, null, 1020);
                i0Var2.t0(objU9);
            } else {
                str4 = str5;
            }
            x0 x0Var = (x0) objU9;
            boolean zG2 = i0Var2.g(x0Var) | i0Var2.d(f7);
            Object objU10 = i0Var2.U();
            if (zG2 || objU10 == w0Var) {
                float fC = r.c((((int) (x0Var.f8701c >> c2)) / ((float) (((double) f7) * 6.283185307179586d))) * 360.0f, 10.0f, 294.0f) + 10.0f;
                float f13 = (340.0f - fC) - 10.0f;
                objU10 = new a(((((f4 - f13) - 5.0f) + 360.0f) % 360.0f) + 5.0f, f13, (((f4 - 5.0f) + 360.0f) % 360.0f) + 20.0f, fC);
                i0Var2.t0(objU10);
            }
            a aVar2 = (a) objU10;
            n nVar = n.b;
            q qVarO = n2.o(nVar, f2);
            boolean z2 = !((Boolean) h1Var.getValue()).booleanValue();
            Object objU11 = i0Var2.U();
            if (objU11 == w0Var) {
                objU11 = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU11;
            boolean zI2 = i0Var2.i(r47) | ((i4 & 112) == c2 ? z : false);
            Object objU12 = i0Var2.U();
            if (zI2 || objU12 == w0Var) {
                objU12 = new r1(7, aVar, function0, h1Var);
                i0Var2.t0(objU12);
            }
            q qVarI = p.i(qVarO, lVar, null, z2, null, null, (Function0) objU12, 24);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iJ = t.j(i0Var2);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVarI);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
            j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            Function2 function2 = androidx.compose.ui.node.f.f7800j;
            if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iJ))) {
                w.A(iJ, i0Var2, iJ, function2);
            }
            j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            a(f2, aVar2.b, aVar2.f82844a, f3, j2, bVar, i0Var2, (i3 & 57344) | 265222);
            i0Var = i0Var2;
            d(f9, 48.0f, jC, str2, i0Var, 432 | ((i4 << 9) & 7168));
            b(str4, f8, aVar2.f82845c, aVar2.f82846d, j4, bVar2, j5, i0Var2, (57344 & (i3 >> 9)) | 1835008);
            i0Var.s(z);
            f6 = 48.0f;
            j6 = jC;
            qVar2 = nVar;
        } else {
            str3 = str;
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
            j6 = j3;
            f6 = f5;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(f2, f3, f4, j2, j6, str3, j4, j5, f6, str2, function0, i2) { // from class: in.swiggy.dls.do_component_kit.fabButtonWidget.ui.composable.b
                public final /* synthetic */ float b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f82848c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ float f82849d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ long f82850e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ long f82851f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ String f82852g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ long f82853h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ long f82854i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ float f82855j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ String f82856k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ Function0 f82857l;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = j.t(100666801);
                    g.c(this.f82847a, this.b, this.f82848c, this.f82849d, this.f82850e, this.f82851f, this.f82852g, this.f82853h, this.f82854i, this.f82855j, this.f82856k, this.f82857l, (m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void d(final float f2, final float f3, final long j2, final String str, m mVar, final int i2) {
        int i3;
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(20418471);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.d(f2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.d(f3) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.f(j2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.g(str) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 1171) != 1170)) {
            n nVar = n.b;
            q qVarO = n2.o(nVar, f2);
            androidx.compose.foundation.shape.f fVar = androidx.compose.foundation.shape.g.f4514a;
            q qVarD = p.d(qVarO, j2, fVar);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iJ = t.j(i0Var2);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
            j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            Function2 function2 = androidx.compose.ui.node.f.f7800j;
            if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iJ))) {
                w.A(iJ, i0Var2, iJ, function2);
            }
            j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
            if (str != null) {
                i0Var2.j0(-1974119877);
                i0Var = i0Var2;
                coil.compose.l.a(str, null, androidx.compose.ui.draw.n.a(n2.o(nVar, f3), fVar), null, null, o.f7679a, null, i0Var, ((i3 >> 9) & 14) | 1572912, 952);
                i0Var.s(false);
            } else {
                i0Var2.j0(-1973890539);
                in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.accounts.utils.b.f29709e;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(i.dls_generic_close_24dp);
                    in.swiggy.android.accounts.utils.b.f29709e = bVar;
                }
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, n2.o(nVar, f3), IconColor.TEXT_COLOR_MED_EMPHASIS, false, i0Var2, 3120, 16);
                i0Var = i0Var2;
                i0Var.s(false);
            }
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.do_component_kit.fabButtonWidget.ui.composable.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    g.d(f2, f3, j2, str, (m) obj, j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }
}
