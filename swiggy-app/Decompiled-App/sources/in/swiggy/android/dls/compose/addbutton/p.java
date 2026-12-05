package in.swiggy.android.dls.compose.addbutton;

import android.content.Context;
import android.view.View;
import androidx.compose.animation.core.w1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.lazy.layout.y0;
import androidx.compose.material.i1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.dls.addbutton.ItemButtonSize;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public abstract class p {
    /* JADX WARN: Code duplicated, block: B:51:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0093  */
    /* JADX WARN: Code duplicated, block: B:56:0x009b  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    public static final void a(a aVar, int i2, androidx.compose.ui.q qVar, ItemButtonSize itemButtonSize, Haptic haptic, boolean z, androidx.compose.runtime.m mVar, int i3, int i4) {
        int i5;
        boolean z2;
        Haptic haptic2;
        boolean z3;
        Integer numValueOf;
        int iIntValue;
        i0 i0Var;
        boolean z4;
        y1 y1VarW;
        ThemeColorMode themeColorMode = aVar.f44086g;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-490994114);
        if ((i3 & 6) == 0) {
            i5 = (i0Var2.g(aVar) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= i0Var2.e(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= i0Var2.g(qVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= i0Var2.e(itemButtonSize == null ? -1 : itemButtonSize.ordinal()) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i6 = i5 | 24576;
        int i7 = i4 & 32;
        if (i7 == 0) {
            if ((196608 & i3) == 0) {
                z2 = z;
                i6 |= i0Var2.h(z2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
            }
            if ((74899 & i6) == 74898 || !i0Var2.I()) {
                haptic2 = Haptic.Neutral;
                if (i7 != 0) {
                    z2 = true;
                }
                z3 = z2;
                numValueOf = Integer.valueOf(i2);
                if (i2 >= 0 || i2 >= 10000) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
                if (themeColorMode == null) {
                    i0Var2.j0(1453512455);
                    b(aVar, iIntValue, qVar, itemButtonSize, z3, haptic2, i0Var2, (i6 & 8078) | ((i6 >> 3) & 57344) | ((i6 << 3) & 458752));
                    i0Var = i0Var2;
                    i0Var.s(false);
                } else {
                    i0Var = i0Var2;
                    i0Var.j0(1453743591);
                    i iVar = new i(aVar, iIntValue, qVar, itemButtonSize, z3, haptic2, 3);
                    z3 = z3;
                    haptic2 = haptic2;
                    com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1049997637, iVar, i0Var), i0Var, 48);
                    i0Var.s(false);
                }
                z4 = z3;
            } else {
                i0Var2.c0();
                haptic2 = haptic;
                i0Var = i0Var2;
                z4 = z2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new b(aVar, i2, qVar, itemButtonSize, haptic2, z4, i3, i4, 1);
            }
        }
        i6 = 221184 | i5;
        z2 = z;
        if ((74899 & i6) == 74898) {
            haptic2 = Haptic.Neutral;
            if (i7 != 0) {
                z2 = true;
            }
            z3 = z2;
            numValueOf = Integer.valueOf(i2);
            if (i2 >= 0) {
                numValueOf = null;
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 0;
            }
            if (themeColorMode == null) {
                i0Var2.j0(1453512455);
                b(aVar, iIntValue, qVar, itemButtonSize, z3, haptic2, i0Var2, (i6 & 8078) | ((i6 >> 3) & 57344) | ((i6 << 3) & 458752));
                i0Var = i0Var2;
                i0Var.s(false);
            } else {
                i0Var = i0Var2;
                i0Var.j0(1453743591);
                i iVar2 = new i(aVar, iIntValue, qVar, itemButtonSize, z3, haptic2, 3);
                z3 = z3;
                haptic2 = haptic2;
                com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1049997637, iVar2, i0Var), i0Var, 48);
                i0Var.s(false);
            }
            z4 = z3;
        } else {
            haptic2 = Haptic.Neutral;
            if (i7 != 0) {
                z2 = true;
            }
            z3 = z2;
            numValueOf = Integer.valueOf(i2);
            if (i2 >= 0) {
                numValueOf = null;
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 0;
            }
            if (themeColorMode == null) {
                i0Var2.j0(1453512455);
                b(aVar, iIntValue, qVar, itemButtonSize, z3, haptic2, i0Var2, (i6 & 8078) | ((i6 >> 3) & 57344) | ((i6 << 3) & 458752));
                i0Var = i0Var2;
                i0Var.s(false);
            } else {
                i0Var = i0Var2;
                i0Var.j0(1453743591);
                i iVar3 = new i(aVar, iIntValue, qVar, itemButtonSize, z3, haptic2, 3);
                z3 = z3;
                haptic2 = haptic2;
                com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1049997637, iVar3, i0Var), i0Var, 48);
                i0Var.s(false);
            }
            z4 = z3;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(aVar, i2, qVar, itemButtonSize, haptic2, z4, i3, i4, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:269:0x0783  */
    /* JADX WARN: Code duplicated, block: B:270:0x0785  */
    /* JADX WARN: Code duplicated, block: B:273:0x078c  */
    /* JADX WARN: Code duplicated, block: B:274:0x078e  */
    /* JADX WARN: Code duplicated, block: B:277:0x0796  */
    /* JADX WARN: Code duplicated, block: B:278:0x0798  */
    /* JADX WARN: Code duplicated, block: B:282:0x07a2  */
    /* JADX WARN: Code duplicated, block: B:321:0x08f2  */
    /* JADX WARN: Code duplicated, block: B:340:0x0967  */
    /* JADX WARN: Code duplicated, block: B:343:0x0980  */
    /* JADX WARN: Code duplicated, block: B:344:0x0982  */
    /* JADX WARN: Code duplicated, block: B:348:0x098b  */
    /* JADX WARN: Code duplicated, block: B:352:0x09ad  */
    /* JADX WARN: Code duplicated, block: B:356:0x09b6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v24 */
    public static final void b(a aVar, int i2, androidx.compose.ui.q qVar, ItemButtonSize itemButtonSize, boolean z, Haptic haptic, androidx.compose.runtime.m mVar, int i3) {
        int i4;
        float f2;
        long jS;
        long jZ0;
        ?? r11;
        androidx.compose.animation.f0 f0VarO;
        androidx.compose.animation.g0 g0VarR;
        i0 i0Var;
        Object obj;
        androidx.compose.ui.q qVar2;
        View view;
        i0 i0Var2;
        a aVar2;
        int i5;
        androidx.compose.foundation.layout.w wVar;
        View view2;
        androidx.compose.ui.focus.r rVar;
        float f3;
        Object obj2;
        Object obj3;
        int i6;
        Object obj4;
        boolean z2;
        boolean z3;
        Object objU;
        boolean z4;
        Object objU2;
        Object gVar;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        Object objU3;
        androidx.compose.animation.f0 f0VarO2;
        androidx.compose.animation.g0 g0VarR2;
        i0 i0Var3;
        String str = aVar.f44083d;
        i0 i0Var4 = (i0) mVar;
        i0Var4.l0(-810666314);
        if ((i3 & 6) == 0) {
            i4 = (i0Var4.g(aVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= i0Var4.e(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= i0Var4.g(qVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= i0Var4.e(itemButtonSize == null ? -1 : itemButtonSize.ordinal()) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= i0Var4.h(z) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= i0Var4.e(haptic.ordinal()) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((74899 & i4) == 74898 && i0Var4.I()) {
            i0Var4.c0();
            i0Var3 = i0Var4;
            i5 = i2;
        } else {
            i0Var4.j0(1849434622);
            Object objU4 = i0Var4.U();
            Object obj5 = androidx.compose.runtime.l.f6605a;
            if (objU4 == obj5) {
                objU4 = androidx.camera.camera2.internal.l.e(i0Var4);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU4;
            Object objF = androidx.compose.ui.unit.a.f(1849434622, i0Var4, false);
            if (objF == obj5) {
                objF = androidx.camera.camera2.internal.l.e(i0Var4);
            }
            androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objF;
            Object objF2 = androidx.compose.ui.unit.a.f(1849434622, i0Var4, false);
            if (objF2 == obj5) {
                objF2 = androidx.camera.camera2.internal.l.e(i0Var4);
            }
            androidx.compose.foundation.interaction.l lVar3 = (androidx.compose.foundation.interaction.l) objF2;
            i0Var4.s(false);
            com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
            float f4 = (str == null || str.length() == 0) ? 8.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            h1 h1VarB = androidx.compose.foundation.interaction.e.b(lVar3, i0Var4);
            Context context = (Context) i0Var4.k(AndroidCompositionLocals_androidKt.b);
            ItemButtonSize itemButtonSize2 = ItemButtonSize.NORMAL;
            if (itemButtonSize == itemButtonSize2) {
                i0Var4.j0(-1661221124);
                com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                i0Var4.s(false);
                f2 = 16.0f;
            } else {
                i0Var4.j0(-1661220100);
                com.google.android.gms.dynamite.f.p0(i0Var4).getClass();
                i0Var4.s(false);
                f2 = 8.0f;
            }
            float fJ = kotlin.jvm.internal.m.j(i0Var4, in.swiggy.android.dls.h.add_button_touch_target);
            float f5 = ((androidx.compose.ui.unit.g) com.swiggy.gandalf.widgets.v2.h.n(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.unit.g(((kotlin.jvm.internal.m.j(i0Var4, itemButtonSize.getHeight()) - fJ) / 2.0f) + 8.0f))).f8729a;
            i0Var4.j0(5004770);
            int i7 = i4 & 7168;
            boolean z9 = i7 == 2048;
            int i8 = i4;
            Object objU5 = i0Var4.U();
            if (z9 || objU5 == obj5) {
                objU5 = Integer.valueOf(itemButtonSize == itemButtonSize2 ? in.swiggy.android.dls.i.ic_add_icon_large : in.swiggy.android.dls.i.ic_add_icon_small);
                i0Var4.t0(objU5);
            }
            int iIntValue = ((Number) objU5).intValue();
            i0Var4.s(false);
            i0Var4.j0(1849434622);
            Object objU6 = i0Var4.U();
            if (objU6 == obj5) {
                objU6 = androidx.compose.runtime.t.p(Boolean.TRUE);
                i0Var4.t0(objU6);
            }
            h1 h1Var = (h1) objU6;
            Context context2 = context;
            String str2 = str;
            Object objF3 = androidx.compose.ui.unit.a.f(1849434622, i0Var4, false);
            if (objF3 == obj5) {
                objF3 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var4.t0(objF3);
            }
            h1 h1Var2 = (h1) objF3;
            Object objF4 = androidx.compose.ui.unit.a.f(1849434622, i0Var4, false);
            if (objF4 == obj5) {
                objF4 = defpackage.w.d(i0Var4);
            }
            androidx.compose.ui.focus.r rVar2 = (androidx.compose.ui.focus.r) objF4;
            Object objF5 = androidx.compose.ui.unit.a.f(1849434622, i0Var4, false);
            if (objF5 == obj5) {
                objF5 = defpackage.w.d(i0Var4);
            }
            androidx.compose.ui.focus.r rVar3 = (androidx.compose.ui.focus.r) objF5;
            Object objF6 = androidx.compose.ui.unit.a.f(1849434622, i0Var4, false);
            if (objF6 == obj5) {
                objF6 = defpackage.w.d(i0Var4);
            }
            androidx.compose.ui.focus.r rVar4 = (androidx.compose.ui.focus.r) objF6;
            i0Var4.s(false);
            Object objU7 = i0Var4.U();
            if (objU7 == obj5) {
                objU7 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var4);
                i0Var4.t0(objU7);
            }
            kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) objU7;
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var4, in.swiggy.android.dls.h.corner_radius_x_small));
            if (!com.google.android.gms.dynamite.f.e0(i0Var4) || i2 <= 0) {
                i0Var4.j0(42745020);
                jS = com.google.android.gms.dynamite.f.b0(i0Var4).s();
                i0Var4.s(false);
            } else {
                i0Var4.j0(42688569);
                jS = com.google.android.gms.dynamite.f.b0(i0Var4).R();
                i0Var4.s(false);
            }
            long j2 = jS;
            if (com.google.android.gms.dynamite.f.e0(i0Var4)) {
                i0Var4.j0(42837090);
                jZ0 = com.google.android.gms.dynamite.f.b0(i0Var4).h0();
                i0Var4.s(false);
            } else if (aVar.f44085f == ItemEmphasis.LOW) {
                i0Var4.j0(42924820);
                i0Var4.s(false);
                int i9 = androidx.compose.ui.graphics.a0.f7016l;
                jZ0 = androidx.compose.ui.graphics.a0.f7014j;
            } else {
                i0Var4.j0(42986045);
                jZ0 = com.google.android.gms.dynamite.f.b0(i0Var4).z0();
                i0Var4.s(false);
            }
            long j3 = jZ0;
            i0Var4.j0(5004770);
            boolean z10 = i7 == 2048;
            Object objU8 = i0Var4.U();
            if (z10 || objU8 == obj5) {
                objU8 = Integer.valueOf(itemButtonSize == itemButtonSize2 ? in.swiggy.android.dls.i.ic_sub_icon_large : in.swiggy.android.dls.i.ic_sub_icon_small);
                i0Var4.t0(objU8);
            }
            int iIntValue2 = ((Number) objU8).intValue();
            i0Var4.s(false);
            View view3 = (View) i0Var4.k(AndroidCompositionLocals_androidKt.f7936f);
            Unit unit = Unit.f87273a;
            i0Var4.j0(1849434622);
            Object objU9 = i0Var4.U();
            if (objU9 == obj5) {
                objU9 = o.b;
                i0Var4.t0(objU9);
            }
            i0Var4.s(false);
            androidx.compose.ui.q qVarA = androidx.compose.ui.input.pointer.f0.a(qVar, unit, (PointerInputEventHandler) objU9);
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6879a;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar2, false);
            int iHashCode = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM = i0Var4.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var4, qVarA);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var4, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var4, kVarM, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            if (i0Var4.S || !Intrinsics.e(i0Var4.U(), Integer.valueOf(iHashCode))) {
                defpackage.w.A(iHashCode, i0Var4, iHashCode, function4);
            }
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var4, qVarD, function5);
            i0Var4.j0(1849434622);
            Object objU10 = i0Var4.U();
            if (objU10 == obj5) {
                objU10 = new in.swiggy.android.dish.dishviewmodels.f0(21);
                i0Var4.t0(objU10);
            }
            i0Var4.s(false);
            androidx.compose.ui.q qVarI = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarA2 = androidx.compose.ui.semantics.r.a(qVarI, (Function1) objU10);
            float f6 = f2;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var4, 48);
            int iHashCode2 = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var4, qVarA2);
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var4, kVarM2, function3);
            if (i0Var4.S || !Intrinsics.e(i0Var4.U(), Integer.valueOf(iHashCode2))) {
                defpackage.w.A(iHashCode2, i0Var4, iHashCode2, function4);
            }
            androidx.compose.runtime.j.r(i0Var4, qVarD2, function5);
            androidx.compose.ui.q qVarD3 = androidx.compose.foundation.p.d(androidx.compose.foundation.layout.k.n(qVarI, 8.0f, 8.0f, 8.0f, f4), j2, fVarB);
            i0Var4.j0(-544006860);
            i0Var4.j0(-544006887);
            boolean z11 = ((Boolean) h1VarB.getValue()).booleanValue() && !com.google.android.gms.dynamite.f.e0(i0Var4);
            i0Var4.s(false);
            androidx.compose.ui.q qVarD4 = z11 ? androidx.compose.foundation.p.d(qVarI, com.google.android.gms.dynamite.f.b0(i0Var4).j0(), fVarB) : qVarI;
            i0Var4.s(false);
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(qVarD3.then(qVarD4), 1.0f, j3, fVarB);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar2, false);
            int iHashCode3 = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var4.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var4, qVarF);
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var4, kVarM3, function3);
            if (i0Var4.S || !Intrinsics.e(i0Var4.U(), Integer.valueOf(iHashCode3))) {
                defpackage.w.A(iHashCode3, i0Var4, iHashCode3, function4);
            }
            androidx.compose.runtime.j.r(i0Var4, qVarD5, function5);
            z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar2, false);
            int iHashCode4 = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var4.m();
            androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var4, qVarI);
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, z0VarD3, function2);
            androidx.compose.runtime.j.r(i0Var4, kVarM4, function3);
            if (i0Var4.S || !Intrinsics.e(i0Var4.U(), Integer.valueOf(iHashCode4))) {
                defpackage.w.A(iHashCode4, i0Var4, iHashCode4, function4);
            }
            androidx.compose.runtime.j.r(i0Var4, qVarD6, function5);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.ui.q qVarG = n2.g(n2.s(qVarI, kotlin.jvm.internal.m.j(i0Var4, itemButtonSize.getWidth())), kotlin.jvm.internal.m.j(i0Var4, itemButtonSize.getHeight()));
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var4, 48);
            int iHashCode5 = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var4.m();
            androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var4, qVarG);
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var4, kVarM5, function3);
            if (i0Var4.S || !Intrinsics.e(i0Var4.U(), Integer.valueOf(iHashCode5))) {
                defpackage.w.A(iHashCode5, i0Var4, iHashCode5, function4);
            }
            androidx.compose.runtime.j.r(i0Var4, qVarD7, function5);
            boolean z12 = i2 > 0;
            androidx.compose.ui.q qVarB = androidx.compose.ui.draw.n.b(qVarI);
            i0Var4.j0(1926175864);
            int i10 = 22;
            if (z) {
                r11 = 0;
                w1 w1VarI = androidx.compose.animation.core.c.i(100, 0, null, 6);
                i0Var4.j0(1849434622);
                Object objU11 = i0Var4.U();
                if (objU11 == obj5) {
                    objU11 = new in.swiggy.android.dish.dishviewmodels.f0(i10);
                    i0Var4.t0(objU11);
                }
                i0Var4.s(false);
                f0VarO = androidx.compose.animation.c0.o(w1VarI, (Function1) objU11);
            } else {
                r11 = 0;
                f0VarO = androidx.compose.animation.f0.b;
            }
            i0Var4.s(r11);
            i0Var4.j0(1926181144);
            if (z) {
                w1 w1VarI2 = androidx.compose.animation.core.c.i(100, r11, null, 6);
                i0Var4.j0(1849434622);
                Object objU12 = i0Var4.U();
                if (objU12 == obj5) {
                    objU12 = new in.swiggy.android.dish.dishviewmodels.f0(23);
                    i0Var4.t0(objU12);
                }
                i0Var4.s(r11);
                g0VarR = androidx.compose.animation.c0.r(w1VarI2, (Function1) objU12);
            } else {
                g0VarR = androidx.compose.animation.g0.b;
            }
            i0Var4.s(r11);
            androidx.compose.animation.f0 f0Var = f0VarO;
            androidx.compose.ui.g gVar3 = gVar2;
            androidx.compose.animation.o.e(z12, qVarB, f0Var, g0VarR, null, androidx.compose.runtime.internal.g.d(-1846196110, new k(iIntValue2, f6, 2), i0Var4), i0Var4, 1573254, 16);
            i0 i0Var5 = i0Var4;
            n1.a(i0Var5, j2.a(qVarI, 1.0f));
            i0Var5.j0(1926200116);
            if (i2 < 9999) {
                boolean z13 = i2 > 0;
                androidx.compose.ui.q qVarB2 = androidx.compose.ui.draw.n.b(qVarI);
                i0Var5.j0(1926204827);
                if (z) {
                    w1 w1VarI3 = androidx.compose.animation.core.c.i(100, 0, null, 6);
                    i0Var5.j0(1849434622);
                    Object objU13 = i0Var5.U();
                    if (objU13 == obj5) {
                        objU13 = new com.mixpanel.android.sessionreplay.models.a(22);
                        i0Var5.t0(objU13);
                    }
                    i0Var5.s(false);
                    f0VarO2 = androidx.compose.animation.c0.o(w1VarI3, (Function1) objU13);
                } else {
                    f0VarO2 = androidx.compose.animation.f0.b;
                }
                androidx.compose.animation.f0 f0Var2 = f0VarO2;
                i0Var5.s(false);
                i0Var5.j0(1926210267);
                if (z) {
                    w1 w1VarI4 = androidx.compose.animation.core.c.i(100, 0, null, 6);
                    i0Var5.j0(1849434622);
                    Object objU14 = i0Var5.U();
                    if (objU14 == obj5) {
                        objU14 = new com.mixpanel.android.sessionreplay.models.a(22);
                        i0Var5.t0(objU14);
                    }
                    i0Var5.s(false);
                    g0VarR2 = androidx.compose.animation.c0.r(w1VarI4, (Function1) objU14);
                } else {
                    g0VarR2 = androidx.compose.animation.g0.b;
                }
                i0Var5.s(false);
                androidx.compose.animation.o.e(z13, qVarB2, f0Var2, g0VarR2, null, androidx.compose.runtime.internal.g.d(1577725303, new k(iIntValue, f6, 3), i0Var5), i0Var5, 1573254, 16);
                i0Var = i0Var5;
            } else {
                i0Var = i0Var5;
            }
            i0Var.s(false);
            i0Var.s(true);
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
            androidx.compose.ui.q qVarA3 = wVar2.a(wVar2.b(qVarI), androidx.compose.ui.b.f6882e);
            i0Var.j0(-828878246);
            if (i2 == 0) {
                i0Var.j0(-1224400529);
                boolean zI = ((i8 & 458752) == 131072) | i0Var.i(view3) | ((i8 & 14) == 4) | i0Var.i(d0Var);
                Object objU15 = i0Var.U();
                if (zI || objU15 == obj5) {
                    obj = obj5;
                    view = view3;
                    Object jVar = new j(view, haptic, aVar, d0Var, h1Var, 1);
                    i0Var.t0(jVar);
                    objU15 = jVar;
                } else {
                    view = view3;
                    obj = obj5;
                }
                i0Var.s(false);
                qVarI = androidx.compose.foundation.p.i(qVarI, lVar3, null, false, null, null, (Function0) objU15, 28);
                qVar2 = qVarI;
            } else {
                gVar3 = gVar3;
                obj = obj5;
                qVar2 = qVarI;
                context2 = context2;
                rVar3 = rVar3;
                rVar4 = rVar4;
                view = view3;
                i8 = i8;
            }
            i0Var.s(false);
            int i11 = i8 >> 3;
            View view4 = view;
            c(i2, qVarA3.then(qVarI), itemButtonSize, z, TextColor.TEXT_COLOR_ADD_BUTTON, i0Var, (i11 & 14) | 24576 | (i11 & 896) | (i11 & 7168));
            i0Var.s(true);
            i0Var.s(true);
            i0Var.j0(-543907715);
            if (str2 == null || StringsKt.T(str2)) {
                i0Var2 = i0Var;
            } else {
                if (str2 == null) {
                    str2 = "";
                }
                TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                TextColor textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                i0 i0Var6 = i0Var;
                com.facebook.internal.x.g(str2, textStyleV2, textColor, androidx.compose.foundation.layout.k.o(qVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, null, 0, false, null, false, null, null, null, i0Var6, 432, 0, 8176);
                i0Var2 = i0Var6;
            }
            i0Var2.s(false);
            i0Var2.s(true);
            i0Var2.j0(-1829777339);
            if (i2 > 0) {
                androidx.compose.ui.q qVarA4 = wVar2.a(n2.o(qVar2, fJ), gVar3);
                f3 = f5;
                rVar = rVar2;
                androidx.compose.ui.q qVarL = com.facebook.appevents.codeless.i.L(androidx.compose.foundation.p.n(androidx.compose.ui.focus.t.c(n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, 1, qVarA4), rVar), false, 3), 2.0f);
                i0Var2.j0(5004770);
                boolean zI2 = i0Var2.i(context2);
                Object objU16 = i0Var2.U();
                if (zI2) {
                    obj2 = obj;
                } else {
                    obj2 = obj;
                    if (objU16 == obj2) {
                    }
                    i0Var2.s(false);
                    androidx.compose.ui.q qVarB3 = androidx.compose.ui.semantics.r.b(qVarL, false, (Function1) objU16);
                    i0Var2.j0(-1224400529);
                    boolean zI3 = i0Var2.i(view4);
                    if ((i8 & 458752) == 131072) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z14 = z5 | zI3;
                    if ((i8 & 14) == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean z15 = z14 | z6;
                    if ((i8 & 112) == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z15 | z7;
                    objU3 = i0Var2.U();
                    if (!z8 || objU3 == obj2) {
                        view2 = view4;
                        aVar2 = aVar;
                        wVar = wVar2;
                        Object eVar = new e(view2, haptic, aVar2, i2, h1Var2, 1);
                        i5 = i2;
                        i0Var2.t0(eVar);
                        objU3 = eVar;
                    } else {
                        view2 = view4;
                        aVar2 = aVar;
                        i5 = i2;
                        wVar = wVar2;
                    }
                    i0Var2.s(false);
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.i(qVarB3, lVar, null, false, null, null, (Function0) objU3, 28), i0Var2, 0);
                }
                objU16 = new d(context2, 3);
                i0Var2.t0(objU16);
                i0Var2.s(false);
                androidx.compose.ui.q qVarB4 = androidx.compose.ui.semantics.r.b(qVarL, false, (Function1) objU16);
                i0Var2.j0(-1224400529);
                boolean zI4 = i0Var2.i(view4);
                if ((i8 & 458752) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z16 = z5 | zI4;
                if ((i8 & 14) == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z17 = z16 | z6;
                if ((i8 & 112) == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z17 | z7;
                objU3 = i0Var2.U();
                if (z8) {
                    view2 = view4;
                    aVar2 = aVar;
                    wVar = wVar2;
                    Object eVar2 = new e(view2, haptic, aVar2, i2, h1Var2, 1);
                    i5 = i2;
                    i0Var2.t0(eVar2);
                    objU3 = eVar2;
                } else {
                    view2 = view4;
                    aVar2 = aVar;
                    wVar = wVar2;
                    Object eVar3 = new e(view2, haptic, aVar2, i2, h1Var2, 1);
                    i5 = i2;
                    i0Var2.t0(eVar3);
                    objU3 = eVar3;
                }
                i0Var2.s(false);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.i(qVarB4, lVar, null, false, null, null, (Function0) objU3, 28), i0Var2, 0);
            } else {
                aVar2 = aVar;
                i5 = i2;
                wVar = wVar2;
                view2 = view4;
                rVar = rVar2;
                f3 = f5;
                obj2 = obj;
            }
            i0Var2.s(false);
            androidx.compose.ui.focus.r rVar5 = rVar4;
            androidx.compose.ui.q qVarN = androidx.compose.foundation.p.n(androidx.compose.ui.focus.t.c(n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, 1, wVar.a(n2.o(qVar2, fJ), androidx.compose.ui.b.b)), rVar5), false, 3);
            i0Var2.j0(-1633490746);
            int i12 = i8 & 112;
            boolean zI5 = (i12 == 32) | i0Var2.i(context2);
            Object objU17 = i0Var2.U();
            if (zI5) {
                obj3 = obj2;
            } else {
                obj3 = obj2;
                if (objU17 == obj3) {
                }
                boolean z18 = false;
                i0Var2.s(false);
                androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.b(qVarN, false, (Function1) objU17), i0Var2, 0);
                i0Var2.j0(-1829745779);
                if (i5 < 9999 || i5 == 0) {
                    i6 = 4;
                } else {
                    androidx.compose.ui.q qVarH = n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, 1, wVar.a(com.facebook.appevents.codeless.i.L(androidx.compose.foundation.p.n(androidx.compose.ui.focus.t.c(n2.o(qVar2, fJ), rVar3), false, 3), 3.0f), androidx.compose.ui.b.f6880c));
                    i0Var2.j0(5004770);
                    boolean zI6 = i0Var2.i(context2);
                    Object objU18 = i0Var2.U();
                    if (zI6 || objU18 == obj3) {
                        objU18 = new d(context2, 2);
                        i0Var2.t0(objU18);
                    }
                    i0Var2.s(false);
                    androidx.compose.ui.q qVarB5 = androidx.compose.ui.semantics.r.b(qVarH, false, (Function1) objU18);
                    String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.dls.p.increment_button_description);
                    i0Var2.j0(-1746271574);
                    i6 = 4;
                    boolean zI7 = i0Var2.i(view2) | ((i8 & 458752) == 131072) | ((i8 & 14) == 4);
                    Object objU19 = i0Var2.U();
                    if (zI7 || objU19 == obj3) {
                        objU19 = new c(view2, haptic, aVar2, 3);
                        i0Var2.t0(objU19);
                    }
                    Function0 function1 = (Function0) objU19;
                    z18 = false;
                    i0Var2.s(false);
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.i(qVarB5, lVar2, null, false, strA, null, function1, 20), i0Var2, 0);
                }
                i0Var2.s(z18);
                i0Var2.j0(-1829724416);
                if (aVar2.f44082c != null || i5 <= 0) {
                    i12 = i12;
                    obj4 = obj3;
                    h1Var2 = h1Var2;
                    rVar5 = rVar5;
                    z2 = false;
                } else {
                    androidx.compose.ui.q qVarO = n2.o(wVar.a(qVar2, androidx.compose.ui.b.f6886i), 1.0f);
                    i0Var2.j0(-1224400529);
                    boolean zI8 = i0Var2.i(context2) | i0Var2.i(view2) | ((i8 & 458752) == 131072) | ((i8 & 14) == i6);
                    Object objU20 = i0Var2.U();
                    if (zI8 || objU20 == obj3) {
                        obj4 = obj3;
                        gVar = new g(context2, view2, haptic, aVar2, 1);
                        i0Var2.t0(gVar);
                    } else {
                        obj4 = obj3;
                        gVar = objU20;
                    }
                    z2 = false;
                    i0Var2.s(false);
                    androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.b(qVarO, false, (Function1) gVar), i0Var2, 0);
                }
                i0Var2.s(z2);
                i0Var2.s(true);
                Object value = h1Var.getValue();
                i0Var2.j0(-1746271574);
                if (i12 == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objU = i0Var2.U();
                if (z3 || objU == obj4) {
                    objU = new AddItemButtonLegacyKt$AddItemButtonLegacyImpl$3$1(i5, h1Var, rVar, null);
                    i0Var2.t0(objU);
                }
                i0Var2.s(false);
                androidx.compose.runtime.j.g(i0Var2, value, (Function2) objU);
                Object value2 = h1Var2.getValue();
                Integer numValueOf = Integer.valueOf(i5);
                i0Var2.j0(-1746271574);
                z4 = i12 == 32;
                objU2 = i0Var2.U();
                if (z4 || objU2 == obj4) {
                    objU2 = new AddItemButtonLegacyKt$AddItemButtonLegacyImpl$4$1(i5, h1Var2, rVar5, null);
                    i0Var2.t0(objU2);
                }
                i0Var2.s(false);
                androidx.compose.runtime.j.i(value2, numValueOf, (Function2) objU2, i0Var2);
                i0Var3 = i0Var2;
            }
            objU17 = new f(context2, i5, 1);
            i0Var2.t0(objU17);
            boolean z19 = false;
            i0Var2.s(false);
            androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.b(qVarN, false, (Function1) objU17), i0Var2, 0);
            i0Var2.j0(-1829745779);
            if (i5 < 9999) {
                i6 = 4;
            } else {
                i6 = 4;
            }
            i0Var2.s(z19);
            i0Var2.j0(-1829724416);
            if (aVar2.f44082c != null) {
                i12 = i12;
                obj4 = obj3;
                h1Var2 = h1Var2;
                rVar5 = rVar5;
                z2 = false;
            } else {
                i12 = i12;
                obj4 = obj3;
                h1Var2 = h1Var2;
                rVar5 = rVar5;
                z2 = false;
            }
            i0Var2.s(z2);
            i0Var2.s(true);
            Object value3 = h1Var.getValue();
            i0Var2.j0(-1746271574);
            if (i12 == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            objU = i0Var2.U();
            if (z3) {
                objU = new AddItemButtonLegacyKt$AddItemButtonLegacyImpl$3$1(i5, h1Var, rVar, null);
                i0Var2.t0(objU);
            } else {
                objU = new AddItemButtonLegacyKt$AddItemButtonLegacyImpl$3$1(i5, h1Var, rVar, null);
                i0Var2.t0(objU);
            }
            i0Var2.s(false);
            androidx.compose.runtime.j.g(i0Var2, value3, (Function2) objU);
            Object value4 = h1Var2.getValue();
            Integer numValueOf2 = Integer.valueOf(i5);
            i0Var2.j0(-1746271574);
            if (i12 == 32) {
            }
            objU2 = i0Var2.U();
            if (z4) {
                objU2 = new AddItemButtonLegacyKt$AddItemButtonLegacyImpl$4$1(i5, h1Var2, rVar5, null);
                i0Var2.t0(objU2);
            } else {
                objU2 = new AddItemButtonLegacyKt$AddItemButtonLegacyImpl$4$1(i5, h1Var2, rVar5, null);
                i0Var2.t0(objU2);
            }
            i0Var2.s(false);
            androidx.compose.runtime.j.i(value4, numValueOf2, (Function2) objU2, i0Var2);
            i0Var3 = i0Var2;
        }
        y1 y1VarW = i0Var3.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h(aVar, i5, qVar, itemButtonSize, z, haptic, i3, 1);
        }
    }

    public static final void c(int i2, androidx.compose.ui.q qVar, ItemButtonSize itemButtonSize, boolean z, TextColor textColor, androidx.compose.runtime.m mVar, int i3) {
        int i4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(520808006);
        if ((i3 & 6) == 0) {
            i4 = (i0Var.e(i2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= i0Var.g(qVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= i0Var.e(itemButtonSize == null ? -1 : itemButtonSize.ordinal()) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= i0Var.h(z) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= i0Var.e(textColor != null ? textColor.ordinal() : -1) ? 16384 : 8192;
        }
        if ((i4 & 9363) == 9362 && i0Var.I()) {
            i0Var.c0();
        } else {
            androidx.compose.ui.q qVarC = n2.c(qVar, 1.0f);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
            Integer numValueOf = Integer.valueOf(i2);
            i0Var.j0(5004770);
            int i5 = 1;
            boolean z2 = (i4 & 7168) == 2048;
            Object objU = i0Var.U();
            if (z2 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new androidx.compose.foundation.k(z, 5);
                i0Var.t0(objU);
            }
            i0Var.s(false);
            androidx.compose.animation.f.b(numValueOf, qVarC, (Function1) objU, gVar, null, null, androidx.compose.runtime.internal.g.d(-1895930308, new m(itemButtonSize, textColor, i5), i0Var), i0Var, (i4 & 14) | 1575936, 48);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.layout.x(i2, qVar, itemButtonSize, z, textColor, i3);
        }
    }

    public static final void d(androidx.compose.ui.q qVar, ItemButtonSize itemButtonSize, String str, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        String strA;
        TextStyleV2 textStyleV2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1262965330);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.e(itemButtonSize == null ? -1 : itemButtonSize.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            if ((i3 & 4) == 0) {
                strA = str;
                int i5 = i0Var.g(strA) ? 256 : 128;
                i4 |= i5;
            } else {
                strA = str;
            }
            i4 |= i5;
        } else {
            strA = str;
        }
        int i6 = i4 | 14380032;
        if ((4793491 & i6) == 4793490 && i0Var.I()) {
            i0Var.c0();
        } else {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
                if ((i3 & 4) != 0) {
                    i6 &= -897;
                }
            } else if ((i3 & 4) != 0) {
                strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dls.p.add_button_unavailable);
                i6 &= -897;
            }
            i0Var.t();
            i0Var.j0(1766075367);
            float fJ = kotlin.jvm.internal.m.j(i0Var, itemButtonSize.getWidth());
            i0Var.s(false);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            int i7 = h0.f44126a[itemButtonSize.ordinal()];
            if (i7 == 1) {
                textStyleV2 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
            } else {
                if (i7 != 2 && i7 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_BOLD;
            }
            androidx.compose.ui.q qVarS = n2.s(qVar, fJ);
            i0Var.j0(1766087182);
            float fJ2 = kotlin.jvm.internal.m.j(i0Var, itemButtonSize.getHeight());
            i0Var.s(false);
            androidx.compose.ui.q qVarG = n2.g(qVarS, fJ2);
            i0Var.j0(1766090270);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            i0Var.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(qVarG, androidx.compose.foundation.shape.g.b(8.0f)), com.google.android.gms.dynamite.f.b0(i0Var).s(), androidx.compose.ui.graphics.i0.b);
            long jX1 = com.google.android.gms.dynamite.f.b0(i0Var).X1();
            i0Var.j0(1766096958);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            i0Var.s(false);
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(qVarD, 1.0f, jX1, androidx.compose.foundation.shape.g.b(8.0f));
            i0Var.j0(5004770);
            boolean z = (((i6 & 896) ^ 384) > 256 && i0Var.g(strA)) || (i6 & 384) == 256;
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new i1(strA, 24);
                i0Var.t0(objU);
            }
            i0Var.s(false);
            androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(qVarF, (Function1) objU);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarA);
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
            Function2 function2 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                defpackage.w.A(iHashCode, i0Var, iHashCode, function2);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            com.facebook.internal.x.g(strA, textStyleV2, TextColor.TEXT_COLOR_MED_EMPHASIS, n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fJ - 8.0f, 1, androidx.compose.foundation.layout.w.f3660a.a(androidx.compose.ui.n.b, androidx.compose.ui.b.f6882e)), 2, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, i0Var, ((i6 >> 6) & 14) | 1597440, 0, 8064);
            i0Var.s(true);
        }
        String str2 = strA;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new y0(qVar, itemButtonSize, str2, i2, i3, 11);
        }
    }
}
