package in.swiggy.dls.do_component_kit.floatingProgressWidget.ui;

import android.graphics.Color;
import android.view.View;
import androidx.appcompat.app.c0;
import androidx.compose.foundation.e0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.y;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.p;
import androidx.compose.foundation.shape.f;
import androidx.compose.foundation.shape.g;
import androidx.compose.material.q1;
import androidx.compose.material.t2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.u2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.t1;
import androidx.compose.ui.q;
import coil.compose.l;
import com.facebook.internal.x;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.compose.search.result.filters.v;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.restaurant.card.compose.r1;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.h;
import in.swiggy.dls.do_component_kit.floatingProgressWidget.model.SecondaryButtonStyle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e {
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:48:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x008b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:65:0x010c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0148  */
    /* JADX WARN: Code duplicated, block: B:76:0x0154  */
    /* JADX WARN: Code duplicated, block: B:79:0x017b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0184  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    public static final void a(in.swiggy.dls.do_component_kit.floatingProgressWidget.model.b bVar, TextColor textColor, Integer num, Function0 function0, m mVar, int i2, int i3) {
        int i4;
        Integer num2;
        boolean z;
        y1 y1VarW;
        n nVar;
        q qVarY;
        q qVarL;
        SecondaryButtonStyle secondaryButtonStyle;
        SecondaryButtonStyle secondaryButtonStyle2;
        f fVarB;
        int iJ;
        Function0 function1;
        Function2 function2;
        boolean z2;
        String str;
        String str2;
        int i5;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-206206617);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(bVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.e(textColor.ordinal()) ? 32 : 16;
        }
        int i6 = i3 & 4;
        if (i6 == 0) {
            if ((i2 & 384) == 0) {
                num2 = num;
                i4 |= i0Var.g(num2) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                if (i0Var.i(function0)) {
                    i5 = Barcode.FORMAT_PDF417;
                } else {
                    i5 = 1024;
                }
                i4 |= i5;
            }
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                if (i6 != 0) {
                    num2 = null;
                }
                nVar = n.b;
                if (num2 != null || (qVarY = n2.o(nVar, num2.intValue())) == null) {
                    qVarY = n2.y(nVar, null, 3);
                }
                if (num2 == null) {
                    qVarL = k.l(nVar, 12.0f, 6.0f);
                } else {
                    qVarL = nVar;
                }
                secondaryButtonStyle = bVar.f82895d;
                secondaryButtonStyle2 = SecondaryButtonStyle.ICON;
                if (secondaryButtonStyle == secondaryButtonStyle2 || num2 == null) {
                    fVarB = g.b(bVar.b);
                } else {
                    fVarB = g.f4514a;
                }
                q qVarThen = j.a(p.f(p.d(androidx.compose.ui.draw.n.a(qVarY, fVarB), a0.f7014j, androidx.compose.ui.graphics.i0.b), 1.0f, androidx.compose.ui.text.android.k.e(textColor, i0Var), fVarB), t1.a(), new e0(0, function0)).then(qVarL);
                z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
                iJ = t.j(i0Var);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                q qVarD = j.d(i0Var, qVarThen);
                androidx.compose.ui.node.g.N0.getClass();
                function1 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                function2 = androidx.compose.ui.node.f.f7800j;
                if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                    w.A(iJ, i0Var, iJ, function2);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                if (bVar.f82895d == secondaryButtonStyle2 || (str2 = bVar.f82894c) == null || StringsKt.T(str2)) {
                    z2 = true;
                    i0Var.j0(1649448378);
                    str = bVar.f82893a;
                    if (str == null) {
                        str = "";
                    }
                    x.g(str, TextStyleV2.OVERLINE_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
                    i0Var = i0Var;
                    i0Var.s(false);
                } else {
                    i0Var.j0(1649281908);
                    z2 = true;
                    l.a(bVar.f82894c, bVar.f82893a, n2.o(nVar, 16.0f), null, null, null, null, i0Var, 384, 1016);
                    i0Var.s(false);
                }
                i0Var.s(z2);
            } else {
                i0Var.c0();
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new q1(bVar, textColor, num2, function0, i2, i3, 12);
            }
        }
        i4 |= 384;
        num2 = num;
        if ((i2 & 3072) == 0) {
            if (i0Var.i(function0)) {
                i5 = Barcode.FORMAT_PDF417;
            } else {
                i5 = 1024;
            }
            i4 |= i5;
        }
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i4 & 1, z)) {
            if (i6 != 0) {
                num2 = null;
            }
            nVar = n.b;
            if (num2 != null) {
                qVarY = n2.y(nVar, null, 3);
            } else {
                qVarY = n2.y(nVar, null, 3);
            }
            if (num2 == null) {
                qVarL = k.l(nVar, 12.0f, 6.0f);
            } else {
                qVarL = nVar;
            }
            secondaryButtonStyle = bVar.f82895d;
            secondaryButtonStyle2 = SecondaryButtonStyle.ICON;
            if (secondaryButtonStyle == secondaryButtonStyle2) {
                fVarB = g.b(bVar.b);
            } else {
                fVarB = g.b(bVar.b);
            }
            q qVarThen2 = j.a(p.f(p.d(androidx.compose.ui.draw.n.a(qVarY, fVarB), a0.f7014j, androidx.compose.ui.graphics.i0.b), 1.0f, androidx.compose.ui.text.android.k.e(textColor, i0Var), fVarB), t1.a(), new e0(0, function0)).then(qVarL);
            z0 z0VarD2 = r.d(androidx.compose.ui.b.f6882e, false);
            iJ = t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = j.d(i0Var, qVarThen2);
            androidx.compose.ui.node.g.N0.getClass();
            function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
            function2 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S) {
                w.A(iJ, i0Var, iJ, function2);
            } else {
                w.A(iJ, i0Var, iJ, function2);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            if (bVar.f82895d == secondaryButtonStyle2) {
                z2 = true;
                i0Var.j0(1649448378);
                str = bVar.f82893a;
                if (str == null) {
                    str = "";
                }
                x.g(str, TextStyleV2.OVERLINE_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
                i0Var = i0Var;
                i0Var.s(false);
            } else {
                z2 = true;
                i0Var.j0(1649448378);
                str = bVar.f82893a;
                if (str == null) {
                    str = "";
                }
                x.g(str, TextStyleV2.OVERLINE_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
                i0Var = i0Var;
                i0Var.s(false);
            }
            i0Var.s(z2);
        } else {
            i0Var.c0();
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q1(bVar, textColor, num2, function0, i2, i3, 12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:137:0x0305  */
    /* JADX WARN: Code duplicated, block: B:157:0x034b  */
    /* JADX WARN: Code duplicated, block: B:181:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:186:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:223:0x043b  */
    public static final void b(final in.swiggy.dls.do_component_kit.floatingProgressWidget.model.a aVar, final q qVar, Haptic haptic, long j2, long j3, TextColor textColor, boolean z, Float f2, m mVar, final int i2, final int i3) {
        long j4;
        int i4;
        int i5;
        Float f3;
        int i6;
        final Haptic haptic2;
        final long j5;
        final long j6;
        final boolean z2;
        final Float f4;
        final TextColor textColor2;
        y1 y1VarW;
        Function2 function2;
        Haptic haptic3;
        TextColor textColor3;
        int i7;
        Float f5;
        boolean z3;
        h1 h1Var;
        final h1 h1Var2;
        h hVar;
        CornerRadius cornerRadius;
        Float f6;
        long jB;
        long jB2;
        in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.b bVar;
        in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.a aVar2;
        boolean z4;
        long jE;
        Float fValueOf;
        h hVar2;
        aVar.getClass();
        String str = aVar.f82888i;
        String str2 = aVar.f82889j;
        Float f7 = aVar.f82892m;
        in.swiggy.dls.do_component_kit.floatingProgressWidget.model.b bVar2 = aVar.f82891l;
        i0 i0Var = (i0) mVar;
        i0Var.l0(538431957);
        long jG = j2;
        int i8 = i2 | (i0Var.i(aVar) ? 4 : 2) | 384 | (((i3 & 8) == 0 && i0Var.f(jG)) ? Barcode.FORMAT_PDF417 : 1024);
        int i9 = i3 & 16;
        if (i9 != 0) {
            i4 = i8 | 24576;
            j4 = j3;
        } else {
            j4 = j3;
            i4 = i8 | (i0Var.f(j4) ? 16384 : 8192);
        }
        int i10 = 196608 | i4;
        int i11 = i3 & 64;
        if (i11 != 0) {
            i5 = i4 | 1769472;
        } else {
            i5 = i10 | (i0Var.h(z) ? 1048576 : 524288);
        }
        int i12 = i3 & 128;
        if (i12 != 0) {
            i6 = i5 | 12582912;
            f3 = f2;
        } else {
            f3 = f2;
            i6 = i5 | (i0Var.g(f3) ? 8388608 : 4194304);
        }
        if (i0Var.Z(i6 & 1, (i6 & 4793491) != 4793490)) {
            i0Var.e0();
            if ((i2 & 1) == 0 || i0Var.F()) {
                haptic3 = Haptic.Neutral;
                if ((i3 & 8) != 0) {
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jG = wVar.g();
                    i6 &= -7169;
                }
                if (i9 != 0) {
                    j4 = a0.b;
                }
                textColor3 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                boolean z5 = i11 != 0 ? false : z;
                if (i12 != 0) {
                    i7 = i6;
                    f5 = null;
                } else {
                    i7 = i6;
                    f5 = f3;
                }
                z3 = z5;
            } else {
                i0Var.c0();
                if ((i3 & 8) != 0) {
                    i6 &= -7169;
                }
                z3 = z;
                f5 = f3;
                jG = jG;
                j4 = j4;
                i7 = i6;
                haptic3 = haptic;
                textColor3 = textColor;
            }
            i0Var.t();
            final View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            Function0 function0 = aVar.o;
            float f8 = aVar.f82881a;
            in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.g gVar = aVar.n;
            h1 h1VarW = t.w(function0, i0Var);
            final h1 h1VarW2 = t.w(aVar.p, i0Var);
            h1 h1VarW3 = t.w(aVar.q, i0Var);
            boolean zD = i0Var.d(f8);
            final TextColor textColor4 = textColor3;
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zD || objU == w0Var) {
                objU = t.n((long) (1000.0f * f8));
                i0Var.t0(objU);
            }
            u2 u2Var = (u2) objU;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = t.p(Boolean.FALSE);
                i0Var.t0(objU2);
            }
            h1 h1Var3 = (h1) objU2;
            boolean zG = i0Var.g(bVar2) | i0Var.g(f7);
            Object objU3 = i0Var.U();
            if (zG || objU3 == w0Var) {
                objU3 = com.airbnb.lottie.compose.a.c(bVar2 != null, i0Var);
            }
            h1 h1Var4 = (h1) objU3;
            Object objU4 = i0Var.U();
            if (objU4 == w0Var) {
                objU4 = t.h(new r1(8, aVar, h1Var3, u2Var));
                i0Var.t0(objU4);
            }
            final y2 y2VarB = androidx.compose.animation.core.e.b(((Number) ((y2) objU4).getValue()).floatValue(), androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6), "progress", null, i0Var, 3120, 20);
            Float fValueOf2 = Float.valueOf(f8);
            Boolean boolValueOf = Boolean.valueOf(c(h1Var3));
            boolean zI = i0Var.i(aVar) | i0Var.g(h1VarW) | i0Var.g(u2Var);
            Object objU5 = i0Var.U();
            if (zI || objU5 == w0Var) {
                objU5 = new FloatingProgressButtonWidgetKt$FloatingProgressButtonWidget$1$1(aVar, h1VarW, h1Var3, u2Var, null);
                i0Var.t0(objU5);
            }
            androidx.compose.runtime.j.i(fValueOf2, boolValueOf, (Function2) objU5, i0Var);
            Boolean bool = (Boolean) h1Var3.getValue();
            bool.getClass();
            boolean zI2 = i0Var.i(aVar) | i0Var.g(h1Var4) | i0Var.g(h1VarW3);
            Object objU6 = i0Var.U();
            if (zI2 || objU6 == w0Var) {
                objU6 = new FloatingProgressButtonWidgetKt$FloatingProgressButtonWidget$2$1(aVar, h1VarW3, h1Var3, h1Var4, null);
                h1Var = h1Var3;
                h1Var2 = h1Var4;
                i0Var.t0(objU6);
            } else {
                h1Var = h1Var3;
                h1Var2 = h1Var4;
            }
            androidx.compose.runtime.j.h(bVar2, f7, bool, (Function2) objU6, i0Var);
            Unit unit = Unit.f87273a;
            Object objU7 = i0Var.U();
            if (objU7 == w0Var) {
                objU7 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.b(15, h1Var);
                i0Var.t0(objU7);
            }
            androidx.compose.runtime.j.e(unit, (Function1) objU7, i0Var);
            boolean zG2 = i0Var.g(gVar);
            Object objU8 = i0Var.U();
            if (zG2 || objU8 == w0Var) {
                objU8 = Integer.valueOf((gVar == null || (hVar = gVar.f82418f) == null) ? 60 : hVar.b.b);
                i0Var.t0(objU8);
            }
            int iIntValue = ((Number) objU8).intValue();
            boolean zG3 = i0Var.g(gVar);
            Object objU9 = i0Var.U();
            if (zG3 || objU9 == w0Var) {
                objU9 = Integer.valueOf((gVar == null || (cornerRadius = gVar.f82415c) == null || (f6 = cornerRadius.f79598a) == null) ? 12 : (int) f6.floatValue());
                i0Var.t0(objU9);
            }
            final int iIntValue2 = ((Number) objU9).intValue();
            final long j7 = jG;
            boolean zG4 = i0Var.g(str2) | ((((i7 & 7168) ^ 3072) > 2048 && i0Var.f(j7)) || (i7 & 3072) == 2048);
            Object objU10 = i0Var.U();
            if (zG4 || objU10 == w0Var) {
                if (str2 == null) {
                    jB = j7;
                } else {
                    if (StringsKt.T(str2)) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        int iO = androidx.compose.ui.graphics.i0.o(j7);
                        try {
                            iO = Color.parseColor(str2);
                        } catch (Exception unused) {
                        }
                        jB = androidx.compose.ui.graphics.i0.b(iO);
                    } else {
                        jB = j7;
                    }
                }
                objU10 = com.google.android.gms.internal.ads.a.c(jB, i0Var);
            }
            final long j8 = ((a0) objU10).f7017a;
            String str3 = str;
            boolean zG5 = i0Var.g(str3) | ((57344 & i7) == 16384);
            Object objU11 = i0Var.U();
            if (zG5 || objU11 == w0Var) {
                if (str3 == null) {
                    jB2 = j4;
                } else {
                    if (StringsKt.T(str3)) {
                        str3 = null;
                    }
                    if (str3 != null) {
                        int iO2 = androidx.compose.ui.graphics.i0.o(j4);
                        try {
                            iO2 = Color.parseColor(str3);
                        } catch (Exception unused2) {
                        }
                        jB2 = androidx.compose.ui.graphics.i0.b(iO2);
                    } else {
                        jB2 = j4;
                    }
                }
                objU11 = com.google.android.gms.internal.ads.a.c(jB2, i0Var);
            } else {
                i7 = i7;
                iIntValue = iIntValue;
            }
            long j9 = ((a0) objU11).f7017a;
            boolean zG6 = i0Var.g(gVar);
            Object objU12 = i0Var.U();
            if (zG6 || objU12 == w0Var) {
                objU12 = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f((gVar == null || (bVar = gVar.f82417e) == null) ? null : bVar.f82384a, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                i0Var.t0(objU12);
            }
            final TextColor textColor5 = (TextColor) objU12;
            boolean zG7 = i0Var.g(gVar);
            long j10 = j9;
            Object objU13 = i0Var.U();
            if (zG7 || objU13 == w0Var) {
                if (gVar == null || (aVar2 = gVar.f82416d) == null) {
                    objU13 = null;
                } else {
                    String str4 = aVar2.f82382d;
                    if (str4 == null) {
                        str4 = aVar2.b;
                        if (str4 != null || StringsKt.T(str4)) {
                            str4 = null;
                        }
                    } else {
                        if (StringsKt.T(str4)) {
                            str4 = null;
                        }
                        if (str4 == null) {
                            str4 = aVar2.b;
                            if (str4 != null) {
                                str4 = null;
                            } else {
                                str4 = null;
                            }
                        }
                    }
                    objU13 = str4;
                }
                i0Var.t0(objU13);
            }
            String str5 = (String) objU13;
            if (str5 == null || StringsKt.T(str5)) {
                z4 = false;
                if (gVar == null) {
                    i0Var.j0(2037174874);
                    i0Var.s(false);
                    jE = a0.b;
                } else {
                    i0Var.j0(2037175642);
                    i0Var.s(false);
                    jE = a0.b;
                }
            } else {
                i0Var.j0(2037173150);
                jE = androidx.compose.ui.text.android.k.e(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(str5, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS), i0Var);
                z4 = false;
                i0Var.s(false);
            }
            if (str5 != null && !StringsKt.T(str5)) {
                j10 = a0.f7014j;
            }
            boolean zG8 = ((29360128 & i7) == 8388608 ? true : z4) | i0Var.g(gVar);
            Object objU14 = i0Var.U();
            if (zG8 || objU14 == w0Var) {
                if (f5 != null) {
                    fValueOf = f5;
                } else if (gVar == null || (hVar2 = gVar.f82418f) == null) {
                    fValueOf = null;
                } else {
                    int i13 = hVar2.f82420a.f79647a;
                    Integer numValueOf = Integer.valueOf(i13);
                    if (1 > i13 || i13 >= 101) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        fValueOf = Float.valueOf(numValueOf.intValue() / 100.0f);
                    } else {
                        fValueOf = null;
                    }
                }
                i0Var.t0(fValueOf);
                objU14 = fValueOf;
            }
            final Float f9 = (Float) objU14;
            if (z3) {
                i0Var.j0(-1271464748);
                final int i14 = iIntValue;
                final h1 h1Var5 = h1Var;
                final Haptic haptic4 = haptic3;
                final long j11 = j10;
                final long j12 = jE;
                z2.a(qVar, null, false, androidx.compose.runtime.internal.g.d(-317946746, new kotlin.jvm.functions.c() { // from class: in.swiggy.dls.do_component_kit.floatingProgressWidget.ui.a
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        float fD;
                        Object cVar;
                        h1 h1Var6;
                        h1 h1Var7;
                        boolean z6;
                        y yVar = (y) obj;
                        m mVar2 = (m) obj2;
                        int iIntValue3 = ((Integer) obj3).intValue();
                        yVar.getClass();
                        if ((iIntValue3 & 6) == 0) {
                            iIntValue3 |= ((i0) mVar2).g(yVar) ? 4 : 2;
                        }
                        i0 i0Var2 = (i0) mVar2;
                        if (i0Var2.Z(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                            Float f10 = f9;
                            if (f10 != null) {
                                fD = yVar.d() * f10.floatValue();
                            } else {
                                fD = yVar.d();
                            }
                            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(8.0f, true, new c0(false)), androidx.compose.ui.b.f6888k, i0Var2, 54);
                            int iJ = t.j(i0Var2);
                            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                            n nVar = n.b;
                            q qVarD = j.d(i0Var2, nVar);
                            androidx.compose.ui.node.g.N0.getClass();
                            Function0 function1 = androidx.compose.ui.node.f.b;
                            i0Var2.n0();
                            if (i0Var2.S) {
                                i0Var2.l(function1);
                            } else {
                                i0Var2.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                            Function2 function3 = androidx.compose.ui.node.f.f7800j;
                            if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iJ))) {
                                w.A(iJ, i0Var2, iJ, function3);
                            }
                            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                            float fFloatValue = ((Number) y2VarB.getValue()).floatValue();
                            View view2 = view;
                            boolean zI3 = i0Var2.i(view2);
                            Haptic haptic5 = haptic4;
                            boolean zE = zI3 | i0Var2.e(haptic5.ordinal());
                            h1 h1Var8 = h1VarW2;
                            boolean zG9 = zE | i0Var2.g(h1Var8);
                            Object objU15 = i0Var2.U();
                            h1 h1Var9 = h1Var5;
                            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                            if (zG9 || objU15 == w0Var2) {
                                cVar = new c(view2, haptic5, h1Var8, h1Var9, 1);
                                h1Var6 = h1Var8;
                                h1Var7 = h1Var9;
                                i0Var2.t0(cVar);
                            } else {
                                cVar = objU15;
                                h1Var7 = h1Var9;
                                h1Var6 = h1Var8;
                            }
                            q qVarS = n2.s(nVar, fD);
                            int i15 = i14;
                            q qVarG = n2.g(qVarS, i15);
                            in.swiggy.dls.do_component_kit.floatingProgressWidget.model.a aVar3 = aVar;
                            int i16 = iIntValue2;
                            long j13 = j8;
                            long j14 = j11;
                            long j15 = j12;
                            TextColor textColor6 = textColor4;
                            TextColor textColor7 = textColor5;
                            e.d(aVar3, fFloatValue, i15, i16, j13, j14, j15, textColor6, false, textColor7, (Function0) cVar, qVarG, i0Var2, 100663296);
                            in.swiggy.dls.do_component_kit.floatingProgressWidget.model.b bVar3 = aVar3.f82891l;
                            h1 h1Var10 = h1Var2;
                            if (!((Boolean) h1Var10.getValue()).booleanValue() || bVar3 == null) {
                                z6 = false;
                                i0Var2.j0(2111160184);
                            } else {
                                i0Var2.j0(2121687722);
                                Integer numValueOf2 = Integer.valueOf(i15);
                                boolean zI4 = i0Var2.i(view2) | i0Var2.e(haptic5.ordinal()) | i0Var2.g(h1Var10) | i0Var2.g(h1Var6);
                                Object objU16 = i0Var2.U();
                                if (zI4 || objU16 == w0Var2) {
                                    v vVar = new v(view2, haptic5, h1Var6, h1Var7, h1Var10);
                                    i0Var2.t0(vVar);
                                    objU16 = vVar;
                                }
                                e.a(bVar3, textColor7, numValueOf2, (Function0) objU16, i0Var2, 0, 0);
                                z6 = false;
                            }
                            i0Var2.s(z6);
                            i0Var2.s(true);
                        } else {
                            i0Var2.c0();
                        }
                        return Unit.f87273a;
                    }
                }, i0Var), i0Var, 3078, 6);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i15 = 0;
                final boolean z6 = z3;
                final long j13 = j4;
                final Float f10 = f5;
                function2 = new Function2(aVar, qVar, haptic4, j7, j13, textColor4, z6, f10, i2, i3, i15) { // from class: in.swiggy.dls.do_component_kit.floatingProgressWidget.ui.b

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f82917a;
                    public final /* synthetic */ in.swiggy.dls.do_component_kit.floatingProgressWidget.model.a b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ q f82918c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ Haptic f82919d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ long f82920e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    public final /* synthetic */ long f82921f;

                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                    public final /* synthetic */ TextColor f82922g;

                    /* JADX INFO: renamed from: h, reason: collision with root package name */
                    public final /* synthetic */ boolean f82923h;

                    /* JADX INFO: renamed from: i, reason: collision with root package name */
                    public final /* synthetic */ Float f82924i;

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    public final /* synthetic */ int f82925j;

                    {
                        this.f82917a = i15;
                        this.f82925j = i3;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (this.f82917a) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(57);
                                e.b(this.b, this.f82918c, this.f82919d, this.f82920e, this.f82921f, this.f82922g, this.f82923h, this.f82924i, (m) obj, iT, this.f82925j);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iT2 = androidx.compose.runtime.j.t(57);
                                e.b(this.b, this.f82918c, this.f82919d, this.f82920e, this.f82921f, this.f82922g, this.f82923h, this.f82924i, (m) obj, iT2, this.f82925j);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                h1 h1Var6 = h1Var;
                boolean z7 = z3;
                long j14 = j4;
                Float f11 = f5;
                long j15 = j10;
                int i16 = i7;
                i0Var = i0Var;
                long j16 = jE;
                int i17 = iIntValue;
                i0Var.j0(-1280872659);
                i0Var.s(z4);
                float fFloatValue = ((Number) y2VarB.getValue()).floatValue();
                boolean zI3 = i0Var.i(view) | i0Var.g(h1VarW2);
                Object objU15 = i0Var.U();
                if (zI3 || objU15 == w0Var) {
                    objU15 = new c(view, haptic3, h1VarW2, h1Var6, 0);
                    i0Var.t0(objU15);
                }
                d(aVar, fFloatValue, i17, iIntValue2, j8, j15, j16, textColor4, true, textColor5, (Function0) objU15, n2.g(n2.e(qVar, 1.0f), i17), i0Var, (i16 & 14) | 113246208);
                textColor2 = textColor4;
                j6 = j14;
                f4 = f11;
                z2 = z7;
                haptic2 = haptic3;
                j5 = j7;
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        haptic2 = haptic;
        j5 = jG;
        j6 = j4;
        z2 = z;
        f4 = f3;
        textColor2 = textColor;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i18 = 1;
            function2 = new Function2(aVar, qVar, haptic2, j5, j6, textColor2, z2, f4, i2, i3, i18) { // from class: in.swiggy.dls.do_component_kit.floatingProgressWidget.ui.b

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f82917a;
                public final /* synthetic */ in.swiggy.dls.do_component_kit.floatingProgressWidget.model.a b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ q f82918c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Haptic f82919d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ long f82920e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ long f82921f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ TextColor f82922g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ boolean f82923h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ Float f82924i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ int f82925j;

                {
                    this.f82917a = i18;
                    this.f82925j = i3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.f82917a) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(57);
                            e.b(this.b, this.f82918c, this.f82919d, this.f82920e, this.f82921f, this.f82922g, this.f82923h, this.f82924i, (m) obj, iT, this.f82925j);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iT2 = androidx.compose.runtime.j.t(57);
                            e.b(this.b, this.f82918c, this.f82919d, this.f82920e, this.f82921f, this.f82922g, this.f82923h, this.f82924i, (m) obj, iT2, this.f82925j);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final boolean c(h1 h1Var) {
        return ((Boolean) h1Var.getValue()).booleanValue();
    }

    public static final void d(final in.swiggy.dls.do_component_kit.floatingProgressWidget.model.a aVar, final float f2, final int i2, final int i3, final long j2, final long j3, final long j4, final TextColor textColor, final boolean z, final TextColor textColor2, final Function0 function0, final q qVar, m mVar, final int i4) {
        int i5;
        long j5;
        boolean z2;
        in.swiggy.dls.common_component_kit.model.l lVar;
        in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.j jVar;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-907020344);
        if ((i4 & 6) == 0) {
            i5 = (i0Var.i(aVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= i0Var.d(f2) ? 32 : 16;
        }
        if ((i4 & 3072) == 0) {
            i5 |= i0Var.e(i3) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i4 & 24576) == 0) {
            j5 = j2;
            i5 |= i0Var.f(j5) ? 16384 : 8192;
        } else {
            j5 = j2;
        }
        if ((i4 & 196608) == 0) {
            i5 |= i0Var.f(j3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((i4 & 1572864) == 0) {
            i5 |= i0Var.f(j4) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i5 |= i0Var.e(textColor.ordinal()) ? 8388608 : 4194304;
        }
        if ((100663296 & i4) == 0) {
            i5 |= i0Var.h(z) ? 67108864 : 33554432;
        }
        if ((805306368 & i4) == 0) {
            i5 |= i0Var.e(textColor2.ordinal()) ? 536870912 : 268435456;
        }
        int i6 = (i0Var.i(function0) ? 4 : 2) | (i0Var.g(qVar) ? 32 : 16);
        int i7 = i5;
        if (i0Var.Z(i7 & 1, ((i5 & 306783251) == 306783250 && (i6 & 19) == 18) ? false : true)) {
            in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.g gVar = aVar.n;
            int i8 = i7 >> 3;
            q qVarN = (gVar == null || (jVar = gVar.b) == null) ? qVar : k.n(qVar, jVar.f82423a, jVar.b, jVar.f82424c, jVar.f82425d);
            f fVarB = g.b(i3);
            q qVarD = p.d(androidx.compose.ui.draw.n.a(qVarN, fVarB), j4, fVarB);
            if ((gVar != null ? gVar.f82417e : null) == null) {
                i0Var.j0(1005655727);
                i0Var.s(false);
            } else {
                i0Var.j0(1005655728);
                qVarD = p.f(qVarD, 1.0f, androidx.compose.ui.text.android.k.e(textColor2, i0Var), fVarB);
                i0Var.s(false);
            }
            if (gVar != null && (lVar = gVar.f82414a) != null) {
                qVarD = k.n(qVarD, lVar.f79671a, lVar.b, lVar.f79672c, lVar.f79673d);
            }
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iJ = t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = j.d(i0Var, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                w.A(iJ, i0Var, iJ, function4);
            }
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            k0 k0Var = n2.f3607c;
            int i9 = i7 >> 6;
            t2.b(f2, k0Var, j5, j3, i0Var, (i8 & 14) | 48 | (i9 & 896) | (i9 & 7168));
            q qVarM = k.m(20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, k0Var);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            i2 i2VarA = g2.a(k.f3591g, fVar, i0Var, 54);
            int iJ2 = t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD3 = j.d(i0Var, qVarM);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ2))) {
                w.A(iJ2, i0Var, iJ2, function4);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            n nVar = n.b;
            q qVarA = j2.a(nVar, 1.0f);
            i2 i2VarA2 = g2.a(k.f3586a, fVar, i0Var, 54);
            int iJ3 = t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD4 = j.d(i0Var, qVarA);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ3))) {
                w.A(iJ3, i0Var, iJ3, function4);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD4, function5);
            String str = aVar.f82887h;
            if (str == null) {
                i0Var.j0(-384281674);
                z2 = false;
                i0Var.s(false);
            } else {
                i0Var.j0(-384281673);
                l.a(str, "Timer Icon", n2.o(nVar, 20.0f), null, null, null, null, i0Var, 432, 1016);
                z2 = false;
                com.swiggy.gandalf.widgets.v2.h.v(nVar, 8.0f, i0Var, false);
            }
            String str2 = aVar.f82883d;
            if (str2 == null) {
                i0Var.j0(-384012408);
            } else {
                i0Var.j0(-384012407);
                TextStyleV2 textStyleV2 = aVar.f82884e;
                if (textStyleV2 == null) {
                    textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                }
                TextStyleV2 textStyleV3 = textStyleV2;
                TextColor textColor3 = aVar.f82885f;
                TextColor textColor4 = textColor3 == null ? textColor : textColor3;
                if (1.0f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    androidx.compose.foundation.layout.internal.a.a("invalid weight; must be greater than zero");
                }
                x.g(str2, textStyleV3, textColor4, new androidx.compose.foundation.layout.r1(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), 1, null, 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8096);
                z2 = false;
            }
            i0Var.s(z2);
            i0Var.s(true);
            if (z) {
                i0Var.j0(855660658);
                in.swiggy.dls.do_component_kit.floatingProgressWidget.model.b bVar = aVar.f82891l;
                if (bVar == null) {
                    i0Var.j0(755676623);
                } else {
                    i0Var.j0(755676624);
                    a(bVar, textColor2, null, function0, i0Var, ((i7 >> 24) & 112) | ((i6 << 9) & 7168), 4);
                    z2 = false;
                }
                i0Var.s(z2);
            } else {
                i0Var.j0(742030672);
            }
            i0Var.s(z2);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.dls.do_component_kit.floatingProgressWidget.ui.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i4 | 1);
                    e.d(aVar, f2, i2, i3, j2, j3, j4, textColor, z, textColor2, function0, qVar, (m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }
}
