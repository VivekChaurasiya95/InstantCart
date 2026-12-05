package in.swiggy.android.dls.compose.addbutton;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.compose.animation.core.j0;
import androidx.compose.animation.core.w1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.lazy.layout.y0;
import androidx.compose.material.q1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.f1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.addbutton.ItemButtonSize;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public abstract class n {
    public static final void a(in.swiggy.android.dls.addbutton.a aVar, androidx.compose.ui.q qVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(44565921);
        int i3 = i2 | (i0Var.g(aVar) ? 4 : 2) | (i0Var.g(qVar) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128);
        if ((i3 & 147) == 146 && i0Var.I()) {
            i0Var.c0();
        } else {
            com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.q(aVar.f43939a.f43940a), null, i0Var, 0, 62);
            com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(lVarG.getValue(), false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1, i0Var, 958);
            Integer num = aVar.b;
            i0Var.j0(-121804198);
            androidx.compose.ui.graphics.a0 a0Var = num == null ? null : new androidx.compose.ui.graphics.a0(in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, num.intValue()));
            i0Var.s(false);
            long j2 = a0Var != null ? a0Var.f7017a : androidx.compose.ui.graphics.a0.f7014j;
            com.airbnb.lottie.j value = lVarG.getValue();
            Boolean boolValueOf = Boolean.valueOf(fVarA.k());
            i0Var.j0(-1746271574);
            boolean zG = ((i3 & 896) == 256) | i0Var.g(lVarG) | i0Var.g(fVarA);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = new AddItemButtonV2Kt$AddButtonLottie$2$1(fVarA, lVarG, null, function0);
                i0Var.t0(objU);
            }
            i0Var.s(false);
            androidx.compose.runtime.j.i(value, boolValueOf, (Function2) objU, i0Var);
            if (lVarG.getValue() != null) {
                androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVar, j2, androidx.compose.ui.graphics.i0.b);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function1 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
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
                com.airbnb.lottie.j value2 = lVarG.getValue();
                i0Var.j0(5004770);
                boolean zG2 = i0Var.g(fVarA);
                Object objU2 = i0Var.U();
                if (zG2 || objU2 == w0Var) {
                    objU2 = new in.swiggy.android.compose.search.cart.b(fVarA, 1);
                    i0Var.t0(objU2);
                }
                i0Var.s(false);
                com.airbnb.lottie.compose.c.c(value2, (Function0) objU2, n2.f3607c, false, false, false, false, null, false, null, null, androidx.compose.ui.layout.o.f7682e, false, false, null, null, false, i0Var, 384, 48, 129016);
                i0Var = i0Var;
                i0Var.s(true);
            }
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.e(i2, 16, qVar, (Object) aVar, (Object) function0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:78:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:83:0x0117  */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    public static final void b(a aVar, int i2, androidx.compose.ui.q qVar, ItemButtonSize itemButtonSize, Haptic haptic, boolean z, androidx.compose.runtime.m mVar, int i3, int i4) {
        int i5;
        boolean z2;
        androidx.compose.ui.q qVar2;
        Haptic haptic2;
        boolean z3;
        i0 i0Var;
        androidx.compose.ui.q qVar3;
        androidx.compose.ui.q qVar4;
        boolean z4;
        y1 y1VarW;
        ThemeColorMode themeColorMode = aVar.f44086g;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-320295280);
        if ((i3 & 6) == 0) {
            i5 = (i0Var2.g(aVar) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= i0Var2.e(i2) ? 32 : 16;
        }
        int i6 = i4 & 4;
        if (i6 != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= i0Var2.g(qVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= i0Var2.e(itemButtonSize == null ? -1 : itemButtonSize.ordinal()) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i7 = i4 & 16;
        if (i7 != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            i5 |= i0Var2.e(haptic != null ? haptic.ordinal() : -1) ? 16384 : 8192;
        }
        int i8 = i4 & 32;
        if (i8 == 0) {
            if ((196608 & i3) == 0) {
                z2 = z;
                i5 |= i0Var2.h(z2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
            }
            if ((74899 & i5) == 74898 || !i0Var2.I()) {
                if (i6 != 0) {
                    qVar2 = androidx.compose.ui.n.b;
                } else {
                    qVar2 = qVar;
                }
                if (i7 != 0) {
                    haptic2 = Haptic.Neutral;
                } else {
                    haptic2 = haptic;
                }
                if (i8 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (themeColorMode == null) {
                    i0Var2.j0(1500925474);
                    qVar3 = qVar2;
                    c(aVar, i2, qVar3, itemButtonSize, z3, haptic2, i0Var2, (i5 & 8190) | ((i5 >> 3) & 57344) | ((i5 << 3) & 458752));
                    i0Var = i0Var2;
                    i0Var.s(false);
                } else {
                    i0Var = i0Var2;
                    i0Var.j0(1501143714);
                    Haptic haptic3 = haptic2;
                    boolean z5 = z3;
                    i iVar = new i(aVar, i2, qVar2, itemButtonSize, z5, haptic3, 1);
                    qVar3 = qVar2;
                    z3 = z5;
                    haptic2 = haptic3;
                    com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(-1814205417, iVar, i0Var), i0Var, 48);
                    i0Var.s(false);
                }
                qVar4 = qVar3;
                z4 = z3;
            } else {
                i0Var2.c0();
                qVar4 = qVar;
                haptic2 = haptic;
                i0Var = i0Var2;
                z4 = z2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new b(aVar, i2, qVar4, itemButtonSize, haptic2, z4, i3, i4, 0);
            }
        }
        i5 |= 196608;
        z2 = z;
        if ((74899 & i5) == 74898) {
            if (i6 != 0) {
                qVar2 = androidx.compose.ui.n.b;
            } else {
                qVar2 = qVar;
            }
            if (i7 != 0) {
                haptic2 = Haptic.Neutral;
            } else {
                haptic2 = haptic;
            }
            if (i8 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (themeColorMode == null) {
                i0Var2.j0(1500925474);
                qVar3 = qVar2;
                c(aVar, i2, qVar3, itemButtonSize, z3, haptic2, i0Var2, (i5 & 8190) | ((i5 >> 3) & 57344) | ((i5 << 3) & 458752));
                i0Var = i0Var2;
                i0Var.s(false);
            } else {
                i0Var = i0Var2;
                i0Var.j0(1501143714);
                Haptic haptic4 = haptic2;
                boolean z6 = z3;
                i iVar2 = new i(aVar, i2, qVar2, itemButtonSize, z6, haptic4, 1);
                qVar3 = qVar2;
                z3 = z6;
                haptic2 = haptic4;
                com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(-1814205417, iVar2, i0Var), i0Var, 48);
                i0Var.s(false);
            }
            qVar4 = qVar3;
            z4 = z3;
        } else {
            if (i6 != 0) {
                qVar2 = androidx.compose.ui.n.b;
            } else {
                qVar2 = qVar;
            }
            if (i7 != 0) {
                haptic2 = Haptic.Neutral;
            } else {
                haptic2 = haptic;
            }
            if (i8 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (themeColorMode == null) {
                i0Var2.j0(1500925474);
                qVar3 = qVar2;
                c(aVar, i2, qVar3, itemButtonSize, z3, haptic2, i0Var2, (i5 & 8190) | ((i5 >> 3) & 57344) | ((i5 << 3) & 458752));
                i0Var = i0Var2;
                i0Var.s(false);
            } else {
                i0Var = i0Var2;
                i0Var.j0(1501143714);
                Haptic haptic5 = haptic2;
                boolean z7 = z3;
                i iVar3 = new i(aVar, i2, qVar2, itemButtonSize, z7, haptic5, 1);
                qVar3 = qVar2;
                z3 = z7;
                haptic2 = haptic5;
                com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(-1814205417, iVar3, i0Var), i0Var, 48);
                i0Var.s(false);
            }
            qVar4 = qVar3;
            z4 = z3;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(aVar, i2, qVar4, itemButtonSize, haptic2, z4, i3, i4, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:129:0x0284  */
    /* JADX WARN: Code duplicated, block: B:132:0x02be  */
    /* JADX WARN: Code duplicated, block: B:133:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:138:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:141:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:143:0x02f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:144:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:148:0x030e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x0310  */
    /* JADX WARN: Code duplicated, block: B:158:0x0333 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x0335  */
    /* JADX WARN: Code duplicated, block: B:161:0x033a  */
    /* JADX WARN: Code duplicated, block: B:162:0x033d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:163:0x033f  */
    /* JADX WARN: Code duplicated, block: B:165:0x034b  */
    /* JADX WARN: Code duplicated, block: B:166:0x034e  */
    /* JADX WARN: Code duplicated, block: B:171:0x03af  */
    /* JADX WARN: Code duplicated, block: B:178:0x0407  */
    /* JADX WARN: Code duplicated, block: B:181:0x0443  */
    /* JADX WARN: Code duplicated, block: B:184:0x0461  */
    /* JADX WARN: Code duplicated, block: B:185:0x0463  */
    /* JADX WARN: Code duplicated, block: B:188:0x046a  */
    /* JADX WARN: Code duplicated, block: B:189:0x046c  */
    /* JADX WARN: Code duplicated, block: B:192:0x0474  */
    /* JADX WARN: Code duplicated, block: B:193:0x0476  */
    /* JADX WARN: Code duplicated, block: B:197:0x0480  */
    /* JADX WARN: Code duplicated, block: B:202:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:204:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:207:0x0527  */
    /* JADX WARN: Code duplicated, block: B:208:0x0529  */
    /* JADX WARN: Code duplicated, block: B:214:0x053d  */
    /* JADX WARN: Code duplicated, block: B:237:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:256:0x0666  */
    /* JADX WARN: Code duplicated, block: B:259:0x067d  */
    /* JADX WARN: Code duplicated, block: B:260:0x067f  */
    /* JADX WARN: Code duplicated, block: B:264:0x0689  */
    /* JADX WARN: Code duplicated, block: B:267:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:268:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:272:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:278:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:280:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:282:0x06eb  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v41 */
    public static final void c(a aVar, int i2, androidx.compose.ui.q qVar, ItemButtonSize itemButtonSize, boolean z, Haptic haptic, androidx.compose.runtime.m mVar, int i3) {
        int i4;
        float f2;
        Context context;
        Object objU;
        androidx.compose.ui.n nVar;
        int iHashCode;
        boolean zE0;
        in.swiggy.android.dls.cardcontainer.k kVar;
        boolean zE1;
        in.swiggy.android.dls.cardcontainer.j gVar;
        boolean zE2;
        CardThemeColor cardThemeColor;
        Context context2;
        h1 h1Var;
        i0 i0Var;
        androidx.compose.ui.n nVar2;
        int i5;
        androidx.compose.foundation.layout.w wVar;
        int i6;
        boolean z2;
        a aVar2;
        int i7;
        View view;
        float f3;
        float f4;
        h1 h1Var2;
        Context context3;
        androidx.compose.ui.focus.r rVar;
        Object obj;
        int i8;
        boolean z3;
        boolean zI;
        int i9;
        Object objU2;
        ?? r4;
        int i10;
        boolean z4;
        int i11;
        h1 h1Var3;
        boolean z5;
        boolean z6;
        Object objU3;
        boolean z7;
        Object objU4;
        Object gVar2;
        boolean zI2;
        Object objU5;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        Object objU6;
        Object objU7;
        i0 i0Var2;
        String str = aVar.f44083d;
        i0 i0Var3 = (i0) mVar;
        i0Var3.l0(-1980265336);
        if ((i3 & 6) == 0) {
            i4 = (i0Var3.g(aVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= i0Var3.e(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= i0Var3.g(qVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= i0Var3.e(itemButtonSize == null ? -1 : itemButtonSize.ordinal()) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= i0Var3.h(z) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= i0Var3.e(haptic.ordinal()) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((74899 & i4) == 74898 && i0Var3.I()) {
            i0Var3.c0();
            i0Var2 = i0Var3;
            i7 = i2;
        } else {
            i0Var3.j0(1849434622);
            Object objU8 = i0Var3.U();
            Object obj2 = androidx.compose.runtime.l.f6605a;
            if (objU8 == obj2) {
                objU8 = androidx.camera.camera2.internal.l.e(i0Var3);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU8;
            Object objF = androidx.compose.ui.unit.a.f(1849434622, i0Var3, false);
            if (objF == obj2) {
                objF = androidx.camera.camera2.internal.l.e(i0Var3);
            }
            androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objF;
            Object objF2 = androidx.compose.ui.unit.a.f(1849434622, i0Var3, false);
            if (objF2 == obj2) {
                objF2 = androidx.camera.camera2.internal.l.e(i0Var3);
            }
            androidx.compose.foundation.interaction.l lVar3 = (androidx.compose.foundation.interaction.l) objF2;
            i0Var3.s(false);
            com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
            float f5 = (str == null || str.length() == 0) ? 8.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            h1 h1VarB = androidx.compose.foundation.interaction.e.b(lVar3, i0Var3);
            Context context4 = (Context) i0Var3.k(AndroidCompositionLocals_androidKt.b);
            ItemButtonSize itemButtonSize2 = ItemButtonSize.NORMAL;
            if (itemButtonSize == itemButtonSize2) {
                i0Var3.j0(-364449906);
                com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                i0Var3.s(false);
                f2 = 16.0f;
            } else {
                i0Var3.j0(-364448882);
                com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                i0Var3.s(false);
                f2 = 8.0f;
            }
            float fJ = kotlin.jvm.internal.m.j(i0Var3, in.swiggy.android.dls.h.add_button_touch_target);
            float f6 = ((androidx.compose.ui.unit.g) com.swiggy.gandalf.widgets.v2.h.n(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.unit.g(((kotlin.jvm.internal.m.j(i0Var3, itemButtonSize.getHeight()) - fJ) / 2.0f) + 8.0f))).f8729a;
            i0Var3.j0(5004770);
            int i12 = i4 & 7168;
            boolean z12 = i12 == 2048;
            int i13 = i4;
            Object objU9 = i0Var3.U();
            if (z12 || objU9 == obj2) {
                objU9 = Integer.valueOf(itemButtonSize == itemButtonSize2 ? in.swiggy.android.dls.i.ic_add_icon_large : in.swiggy.android.dls.i.ic_add_icon_small);
                i0Var3.t0(objU9);
            }
            int iIntValue = ((Number) objU9).intValue();
            i0Var3.s(false);
            i0Var3.j0(1849434622);
            Object objU10 = i0Var3.U();
            if (objU10 == obj2) {
                objU10 = androidx.compose.runtime.t.p(Boolean.TRUE);
                i0Var3.t0(objU10);
            }
            h1 h1Var4 = (h1) objU10;
            Object objF3 = androidx.compose.ui.unit.a.f(1849434622, i0Var3, false);
            if (objF3 == obj2) {
                objF3 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var3.t0(objF3);
            }
            h1 h1Var5 = (h1) objF3;
            Object objF4 = androidx.compose.ui.unit.a.f(1849434622, i0Var3, false);
            if (objF4 == obj2) {
                objF4 = defpackage.w.d(i0Var3);
            }
            androidx.compose.ui.focus.r rVar2 = (androidx.compose.ui.focus.r) objF4;
            Object objF5 = androidx.compose.ui.unit.a.f(1849434622, i0Var3, false);
            if (objF5 == obj2) {
                objF5 = defpackage.w.d(i0Var3);
            }
            androidx.compose.ui.focus.r rVar3 = (androidx.compose.ui.focus.r) objF5;
            Object objF6 = androidx.compose.ui.unit.a.f(1849434622, i0Var3, false);
            if (objF6 == obj2) {
                objF6 = defpackage.w.d(i0Var3);
            }
            androidx.compose.ui.focus.r rVar4 = (androidx.compose.ui.focus.r) objF6;
            i0Var3.s(false);
            Object objU11 = i0Var3.U();
            if (objU11 == obj2) {
                objU11 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var3);
                i0Var3.t0(objU11);
            }
            kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) objU11;
            i0Var3.j0(5004770);
            boolean z13 = i12 == 2048;
            Object objU12 = i0Var3.U();
            if (z13 || objU12 == obj2) {
                objU12 = Integer.valueOf(itemButtonSize == itemButtonSize2 ? in.swiggy.android.dls.i.ic_sub_icon_large : in.swiggy.android.dls.i.ic_sub_icon_small);
                i0Var3.t0(objU12);
            }
            int iIntValue2 = ((Number) objU12).intValue();
            i0Var3.s(false);
            View view2 = (View) i0Var3.k(AndroidCompositionLocals_androidKt.f7936f);
            androidx.compose.ui.g gVar3 = androidx.compose.ui.b.f6879a;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar3, false);
            int iHashCode2 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            float f7 = f2;
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var3, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var3, kVarM, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            if (i0Var3.S) {
                context = context4;
            } else {
                context = context4;
                if (!Intrinsics.e(i0Var3.U(), Integer.valueOf(iHashCode2))) {
                }
                Function2 function5 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var3, qVarD, function5);
                i0Var3.j0(1849434622);
                objU = i0Var3.U();
                if (objU == obj2) {
                    objU = new in.swiggy.android.dish.dishviewmodels.f0(13);
                    i0Var3.t0(objU);
                }
                i0Var3.s(false);
                nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(nVar, (Function1) objU);
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var3, 48);
                iHashCode = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarA);
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function0);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(i0Var3, a0VarA, function2);
                androidx.compose.runtime.j.r(i0Var3, kVarM2, function3);
                if (i0Var3.S || !Intrinsics.e(i0Var3.U(), Integer.valueOf(iHashCode))) {
                    defpackage.w.A(iHashCode, i0Var3, iHashCode, function4);
                }
                androidx.compose.runtime.j.r(i0Var3, qVarD2, function5);
                zE0 = com.google.android.gms.dynamite.f.e0(i0Var3);
                if (zE0) {
                    kVar = new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.TEXT_COLOR_BUTTON_PRIMARY_SUB);
                } else {
                    if (!zE0) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    kVar = new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.COLOR_BORDER_SUB_SECONDARY);
                }
                in.swiggy.android.dls.cardcontainer.k kVar2 = kVar;
                in.swiggy.android.dls.cardcontainer.f fVar = in.swiggy.android.dls.cardcontainer.f.p;
                zE1 = com.google.android.gms.dynamite.f.e0(i0Var3);
                gVar = in.swiggy.android.dls.cardcontainer.h.f44054a;
                if (!zE1) {
                    if (!zE1) {
                        androidx.work.impl.model.p.j();
                        return;
                    } else if (!((Boolean) h1VarB.getValue()).booleanValue() && aVar.f44085f != ItemEmphasis.LOW) {
                        gVar = new in.swiggy.android.dls.cardcontainer.g(in.swiggy.android.dls.h.spacing_xx_small);
                    }
                }
                in.swiggy.android.dls.cardcontainer.j jVar = gVar;
                zE2 = com.google.android.gms.dynamite.f.e0(i0Var3);
                if (zE2) {
                    if (i2 == 0) {
                        cardThemeColor = CardThemeColor.COLOR_BACKGROUND_ADD_BUTTON;
                    } else {
                        cardThemeColor = CardThemeColor.COLOR_BACKGROUND_ADD_BUTTON_SUB;
                    }
                } else if (!zE2) {
                    androidx.work.impl.model.p.j();
                    return;
                } else if (((Boolean) h1VarB.getValue()).booleanValue()) {
                    cardThemeColor = CardThemeColor.COLOR_BACKGROUND_OVERLAY_LIGHT;
                } else {
                    cardThemeColor = CardThemeColor.COLOR_BACKGROUND_ADD_BUTTON;
                }
                context2 = context;
                com.facebook.appevents.c.a(new in.swiggy.android.dls.cardcontainer.a(kVar2, fVar, jVar, cardThemeColor, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, com.google.android.gms.dynamite.f.e0(i0Var3), 16), androidx.compose.foundation.layout.k.n(nVar, 8.0f, 8.0f, 8.0f, f5), androidx.compose.runtime.internal.g.d(1350970536, new l(itemButtonSize, i2, lVar3, view2, haptic, aVar, d0Var, z, iIntValue2, f7, iIntValue, h1Var4), i0Var3), i0Var3, 384);
                i0Var3.j0(1754705561);
                if (str != null || StringsKt.T(str)) {
                    h1Var = h1Var4;
                    i0Var = i0Var3;
                    nVar2 = nVar;
                } else {
                    String str2 = str == null ? "" : str;
                    TextStyle textStyle = TextStyle.BODY3_REGULAR;
                    TextColor textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                    com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                    nVar2 = nVar;
                    i0 i0Var4 = i0Var3;
                    h1Var = h1Var4;
                    com.facebook.internal.x.f(str2, textStyle, textColor, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, null, 0, false, null, false, i0Var4, 432, 1008);
                    i0Var = i0Var4;
                }
                i0Var.s(false);
                i0Var.s(true);
                i0Var.j0(-902054695);
                i5 = 14;
                wVar = androidx.compose.foundation.layout.w.f3660a;
                if (i2 > 0) {
                    f3 = f6;
                    rVar = rVar2;
                    androidx.compose.ui.q qVarL = com.facebook.appevents.codeless.i.L(androidx.compose.foundation.p.n(androidx.compose.ui.focus.t.c(n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, 1, wVar.a(n2.o(nVar2, fJ), gVar3)), rVar), false, 3), 2.0f);
                    i0Var.j0(5004770);
                    zI2 = i0Var.i(context2);
                    objU5 = i0Var.U();
                    obj = obj2;
                    i6 = 458752;
                    if (zI2 || objU5 == obj) {
                        objU5 = new d(context2, 0);
                        i0Var.t0(objU5);
                    }
                    i0Var.s(false);
                    androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarL, false, (Function1) objU5);
                    i0Var.j0(-1224400529);
                    boolean zI3 = i0Var.i(r36);
                    if ((i13 & 458752) == 131072) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z14 = zI3 | z8;
                    if ((i13 & 14) == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z15 = z14 | z9;
                    if ((i13 & 112) == 32) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z15 | z10;
                    objU6 = i0Var.U();
                    if (!z11 || objU6 == obj) {
                        h1Var2 = h1Var5;
                        context3 = context2;
                        f4 = fJ;
                        Object eVar = new e(r36, haptic, aVar, i2, h1Var2, 0);
                        view = r36;
                        aVar2 = aVar;
                        i7 = i2;
                        i0Var.t0(eVar);
                        objU6 = eVar;
                    } else {
                        aVar2 = aVar;
                        f4 = fJ;
                        view = view2;
                        h1Var2 = h1Var5;
                        context3 = context2;
                        i7 = i2;
                    }
                    i0Var.s(false);
                    androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarB, lVar, null, false, null, null, (Function0) objU6, 28);
                    i0Var.j0(1849434622);
                    objU7 = i0Var.U();
                    if (objU7 == obj) {
                        objU7 = new in.swiggy.android.dish.dishviewmodels.f0(i5);
                        i0Var.t0(objU7);
                    }
                    z2 = false;
                    i0Var.s(false);
                    androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.a(qVarI, (Function1) objU7), i0Var, 0);
                } else {
                    i6 = 458752;
                    z2 = false;
                    aVar2 = aVar;
                    i7 = i2;
                    view = r36;
                    f3 = f6;
                    f4 = fJ;
                    h1Var2 = h1Var5;
                    context3 = context2;
                    rVar = rVar2;
                    obj = obj2;
                }
                i0Var.s(z2);
                androidx.compose.ui.q qVarN = androidx.compose.foundation.p.n(androidx.compose.ui.focus.t.c(n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, 1, wVar.a(n2.o(nVar2, f4), androidx.compose.ui.b.b)), rVar4), z2, 3);
                i0Var.j0(-1633490746);
                i8 = i13 & 112;
                if (i8 == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zI = z3 | i0Var.i(context3);
                i9 = i8;
                objU2 = i0Var.U();
                if (!zI || objU2 == obj) {
                    r4 = 0;
                    objU2 = new f(context3, i7, 0);
                    i0Var.t0(objU2);
                } else {
                    r4 = 0;
                }
                i0Var.s(r4);
                androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.b(qVarN, r4, (Function1) objU2), i0Var, r4);
                i0Var.j0(-902022081);
                i10 = -1746271574;
                if (i7 < 9999 || i7 == 0) {
                    z4 = r4;
                    i11 = 131072;
                } else {
                    androidx.compose.ui.q qVarH = n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, 1, wVar.a(com.facebook.appevents.codeless.i.L(androidx.compose.foundation.p.n(androidx.compose.ui.focus.t.c(n2.o(nVar2, f4), rVar3), r4, 3), 3.0f), androidx.compose.ui.b.f6880c));
                    i0Var.j0(5004770);
                    boolean zI4 = i0Var.i(context3);
                    Object objU13 = i0Var.U();
                    if (zI4 || objU13 == obj) {
                        objU13 = new d(context3, 1);
                        i0Var.t0(objU13);
                    }
                    i0Var.s(false);
                    androidx.compose.ui.q qVarB2 = androidx.compose.ui.semantics.r.b(qVarH, false, (Function1) objU13);
                    String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dls.p.increment_button_description);
                    i0Var.j0(-1746271574);
                    i11 = 131072;
                    boolean zI5 = i0Var.i(view) | ((i13 & i6) == 131072) | ((i13 & 14) == 4);
                    Object objU14 = i0Var.U();
                    if (zI5 || objU14 == obj) {
                        objU14 = new c(view, haptic, aVar2, 1);
                        i0Var.t0(objU14);
                    }
                    z4 = 0;
                    i0Var.s(false);
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.i(qVarB2, lVar2, null, false, strA, null, (Function0) objU14, 20), i0Var, 0);
                }
                i0Var.s(z4);
                i0Var.j0(-902000718);
                if (aVar2.f44082c != null || i7 <= 0) {
                    i10 = -1746271574;
                    h1Var3 = h1Var2;
                    i9 = i9;
                    z5 = false;
                } else {
                    androidx.compose.ui.q qVarO = n2.o(wVar.a(nVar2, androidx.compose.ui.b.f6886i), 1.0f);
                    i0Var.j0(-1224400529);
                    boolean zI6 = i0Var.i(context3) | i0Var.i(view) | ((i13 & i6) == i11) | ((i13 & 14) == 4);
                    Object objU15 = i0Var.U();
                    if (zI6 || objU15 == obj) {
                        h1Var3 = h1Var2;
                        gVar2 = new g(context3, view, haptic, aVar2, 0);
                        i0Var.t0(gVar2);
                    } else {
                        gVar2 = objU15;
                        h1Var3 = h1Var2;
                    }
                    z5 = false;
                    i0Var.s(false);
                    androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.b(qVarO, false, (Function1) gVar2), i0Var, 0);
                }
                i0Var.s(z5);
                i0Var.s(true);
                Object value = h1Var.getValue();
                i0Var.j0(i10);
                if (i9 == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objU3 = i0Var.U();
                if (z6 || objU3 == obj) {
                    objU3 = new AddItemButtonKt$AddItemButtonImpl$2$1(i7, h1Var, rVar, null);
                    i0Var.t0(objU3);
                }
                i0Var.s(false);
                androidx.compose.runtime.j.g(i0Var, value, (Function2) objU3);
                Object value2 = h1Var3.getValue();
                Integer numValueOf = Integer.valueOf(i7);
                i0Var.j0(i10);
                if (i9 == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                objU4 = i0Var.U();
                if (z7 || objU4 == obj) {
                    objU4 = new AddItemButtonKt$AddItemButtonImpl$3$1(i7, h1Var3, rVar4, null);
                    i0Var.t0(objU4);
                }
                i0Var.s(false);
                androidx.compose.runtime.j.i(value2, numValueOf, (Function2) objU4, i0Var);
                i0Var2 = i0Var;
            }
            defpackage.w.A(iHashCode2, i0Var3, iHashCode2, function4);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var3, qVarD, function6);
            i0Var3.j0(1849434622);
            objU = i0Var3.U();
            if (objU == obj2) {
                objU = new in.swiggy.android.dish.dishviewmodels.f0(13);
                i0Var3.t0(objU);
            }
            i0Var3.s(false);
            nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarA2 = androidx.compose.ui.semantics.r.a(nVar, (Function1) objU);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var3, 48);
            iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var3.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var3, qVarA2);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var3, kVarM3, function3);
            if (i0Var3.S) {
                defpackage.w.A(iHashCode, i0Var3, iHashCode, function4);
            } else {
                defpackage.w.A(iHashCode, i0Var3, iHashCode, function4);
            }
            androidx.compose.runtime.j.r(i0Var3, qVarD3, function6);
            zE0 = com.google.android.gms.dynamite.f.e0(i0Var3);
            if (zE0) {
                kVar = new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.TEXT_COLOR_BUTTON_PRIMARY_SUB);
            } else {
                if (!zE0) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                kVar = new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.COLOR_BORDER_SUB_SECONDARY);
            }
            in.swiggy.android.dls.cardcontainer.k kVar3 = kVar;
            in.swiggy.android.dls.cardcontainer.f fVar2 = in.swiggy.android.dls.cardcontainer.f.p;
            zE1 = com.google.android.gms.dynamite.f.e0(i0Var3);
            gVar = in.swiggy.android.dls.cardcontainer.h.f44054a;
            if (!zE1) {
                if (!zE1) {
                    androidx.work.impl.model.p.j();
                    return;
                } else if (!((Boolean) h1VarB.getValue()).booleanValue()) {
                    gVar = new in.swiggy.android.dls.cardcontainer.g(in.swiggy.android.dls.h.spacing_xx_small);
                }
            }
            in.swiggy.android.dls.cardcontainer.j jVar2 = gVar;
            zE2 = com.google.android.gms.dynamite.f.e0(i0Var3);
            if (zE2) {
                if (i2 == 0) {
                    cardThemeColor = CardThemeColor.COLOR_BACKGROUND_ADD_BUTTON;
                } else {
                    cardThemeColor = CardThemeColor.COLOR_BACKGROUND_ADD_BUTTON_SUB;
                }
            } else if (!zE2) {
                androidx.work.impl.model.p.j();
                return;
            } else if (((Boolean) h1VarB.getValue()).booleanValue()) {
                cardThemeColor = CardThemeColor.COLOR_BACKGROUND_OVERLAY_LIGHT;
            } else {
                cardThemeColor = CardThemeColor.COLOR_BACKGROUND_ADD_BUTTON;
            }
            context2 = context;
            com.facebook.appevents.c.a(new in.swiggy.android.dls.cardcontainer.a(kVar3, fVar2, jVar2, cardThemeColor, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, com.google.android.gms.dynamite.f.e0(i0Var3), 16), androidx.compose.foundation.layout.k.n(nVar, 8.0f, 8.0f, 8.0f, f5), androidx.compose.runtime.internal.g.d(1350970536, new l(itemButtonSize, i2, lVar3, view2, haptic, aVar, d0Var, z, iIntValue2, f7, iIntValue, h1Var4), i0Var3), i0Var3, 384);
            i0Var3.j0(1754705561);
            if (str != null) {
                h1Var = h1Var4;
                i0Var = i0Var3;
                nVar2 = nVar;
            } else {
                h1Var = h1Var4;
                i0Var = i0Var3;
                nVar2 = nVar;
            }
            i0Var.s(false);
            i0Var.s(true);
            i0Var.j0(-902054695);
            i5 = 14;
            wVar = androidx.compose.foundation.layout.w.f3660a;
            if (i2 > 0) {
                f3 = f6;
                rVar = rVar2;
                androidx.compose.ui.q qVarL2 = com.facebook.appevents.codeless.i.L(androidx.compose.foundation.p.n(androidx.compose.ui.focus.t.c(n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, 1, wVar.a(n2.o(nVar2, fJ), gVar3)), rVar), false, 3), 2.0f);
                i0Var.j0(5004770);
                zI2 = i0Var.i(context2);
                objU5 = i0Var.U();
                obj = obj2;
                i6 = 458752;
                if (zI2) {
                    objU5 = new d(context2, 0);
                    i0Var.t0(objU5);
                } else {
                    objU5 = new d(context2, 0);
                    i0Var.t0(objU5);
                }
                i0Var.s(false);
                androidx.compose.ui.q qVarB3 = androidx.compose.ui.semantics.r.b(qVarL2, false, (Function1) objU5);
                i0Var.j0(-1224400529);
                boolean zI7 = i0Var.i(r36);
                if ((i13 & 458752) == 131072) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z16 = zI7 | z8;
                if ((i13 & 14) == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z17 = z16 | z9;
                if ((i13 & 112) == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z17 | z10;
                objU6 = i0Var.U();
                if (z11) {
                    h1Var2 = h1Var5;
                    context3 = context2;
                    f4 = fJ;
                    Object eVar2 = new e(r36, haptic, aVar, i2, h1Var2, 0);
                    view = r36;
                    aVar2 = aVar;
                    i7 = i2;
                    i0Var.t0(eVar2);
                    objU6 = eVar2;
                } else {
                    h1Var2 = h1Var5;
                    context3 = context2;
                    f4 = fJ;
                    Object eVar3 = new e(r36, haptic, aVar, i2, h1Var2, 0);
                    view = r36;
                    aVar2 = aVar;
                    i7 = i2;
                    i0Var.t0(eVar3);
                    objU6 = eVar3;
                }
                i0Var.s(false);
                androidx.compose.ui.q qVarI2 = androidx.compose.foundation.p.i(qVarB3, lVar, null, false, null, null, (Function0) objU6, 28);
                i0Var.j0(1849434622);
                objU7 = i0Var.U();
                if (objU7 == obj) {
                    objU7 = new in.swiggy.android.dish.dishviewmodels.f0(i5);
                    i0Var.t0(objU7);
                }
                z2 = false;
                i0Var.s(false);
                androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.a(qVarI2, (Function1) objU7), i0Var, 0);
            } else {
                i6 = 458752;
                z2 = false;
                aVar2 = aVar;
                i7 = i2;
                view = r36;
                f3 = f6;
                f4 = fJ;
                h1Var2 = h1Var5;
                context3 = context2;
                rVar = rVar2;
                obj = obj2;
            }
            i0Var.s(z2);
            androidx.compose.ui.q qVarN2 = androidx.compose.foundation.p.n(androidx.compose.ui.focus.t.c(n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, 1, wVar.a(n2.o(nVar2, f4), androidx.compose.ui.b.b)), rVar4), z2, 3);
            i0Var.j0(-1633490746);
            i8 = i13 & 112;
            if (i8 == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            zI = z3 | i0Var.i(context3);
            i9 = i8;
            objU2 = i0Var.U();
            if (zI) {
                r4 = 0;
                objU2 = new f(context3, i7, 0);
                i0Var.t0(objU2);
            } else {
                r4 = 0;
                objU2 = new f(context3, i7, 0);
                i0Var.t0(objU2);
            }
            i0Var.s(r4);
            androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.b(qVarN2, r4, (Function1) objU2), i0Var, r4);
            i0Var.j0(-902022081);
            i10 = -1746271574;
            if (i7 < 9999) {
                z4 = r4;
                i11 = 131072;
            } else {
                z4 = r4;
                i11 = 131072;
            }
            i0Var.s(z4);
            i0Var.j0(-902000718);
            if (aVar2.f44082c != null) {
                i10 = -1746271574;
                h1Var3 = h1Var2;
                i9 = i9;
                z5 = false;
            } else {
                i10 = -1746271574;
                h1Var3 = h1Var2;
                i9 = i9;
                z5 = false;
            }
            i0Var.s(z5);
            i0Var.s(true);
            Object value3 = h1Var.getValue();
            i0Var.j0(i10);
            if (i9 == 32) {
                z6 = true;
            } else {
                z6 = false;
            }
            objU3 = i0Var.U();
            if (z6) {
                objU3 = new AddItemButtonKt$AddItemButtonImpl$2$1(i7, h1Var, rVar, null);
                i0Var.t0(objU3);
            } else {
                objU3 = new AddItemButtonKt$AddItemButtonImpl$2$1(i7, h1Var, rVar, null);
                i0Var.t0(objU3);
            }
            i0Var.s(false);
            androidx.compose.runtime.j.g(i0Var, value3, (Function2) objU3);
            Object value4 = h1Var3.getValue();
            Integer numValueOf2 = Integer.valueOf(i7);
            i0Var.j0(i10);
            if (i9 == 32) {
                z7 = true;
            } else {
                z7 = false;
            }
            objU4 = i0Var.U();
            if (z7) {
                objU4 = new AddItemButtonKt$AddItemButtonImpl$3$1(i7, h1Var3, rVar4, null);
                i0Var.t0(objU4);
            } else {
                objU4 = new AddItemButtonKt$AddItemButtonImpl$3$1(i7, h1Var3, rVar4, null);
                i0Var.t0(objU4);
            }
            i0Var.s(false);
            androidx.compose.runtime.j.i(value4, numValueOf2, (Function2) objU4, i0Var);
            i0Var2 = i0Var;
        }
        y1 y1VarW = i0Var2.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h(aVar, i7, qVar, itemButtonSize, z, haptic, i3, 0);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:79:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f7  */
    public static final void d(in.swiggy.android.dls.addbutton.g gVar, int i2, androidx.compose.ui.q qVar, Haptic haptic, String str, androidx.compose.runtime.m mVar, int i3, int i4) {
        androidx.compose.ui.q qVar2;
        Haptic haptic2;
        String str2;
        int i5;
        i0 i0Var = (i0) mVar;
        i0Var.l0(415715395);
        int i6 = (i3 & 6) == 0 ? (i0Var.i(gVar) ? 4 : 2) | i3 : i3;
        if ((i3 & 48) == 0) {
            i6 |= i0Var.e(i2) ? 32 : 16;
        }
        int i7 = i4 & 4;
        if (i7 != 0) {
            i6 |= 384;
        } else if ((i3 & 384) == 0) {
            i6 |= i0Var.g(qVar) ? 256 : 128;
        }
        int i8 = i6 | 3072;
        if ((i3 & 24576) == 0) {
            i8 |= i0Var.h(true) ? 16384 : 8192;
        }
        int i9 = i4 & 32;
        if (i9 != 0) {
            i8 |= 196608;
        } else if ((196608 & i3) == 0) {
            i8 |= i0Var.g(str) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((i8 & 74899) == 74898 && i0Var.I()) {
            i0Var.c0();
            qVar2 = qVar;
            haptic2 = haptic;
            str2 = str;
        } else {
            qVar2 = i7 != 0 ? androidx.compose.ui.n.b : qVar;
            haptic2 = Haptic.Neutral;
            ThemeColorMode themeColorMode = null;
            str2 = i9 != 0 ? null : str;
            androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(-1412815710, new x(gVar, i2, qVar2, haptic2, str2, 1), i0Var);
            switch (b0.f44098a[gVar.f43962k.ordinal()]) {
                case 1:
                    i5 = 0;
                    if (themeColorMode != null) {
                        i0Var.j0(-2107582370);
                        com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1057735562, new w(fVarD, i5), i0Var), i0Var, 48);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-2107608596);
                        fVarD.invoke(i0Var, 6);
                        i0Var.s(false);
                    }
                    break;
                case 2:
                    themeColorMode = ThemeColorMode.Light;
                    i5 = 0;
                    if (themeColorMode != null) {
                        i0Var.j0(-2107582370);
                        com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1057735562, new w(fVarD, i5), i0Var), i0Var, 48);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-2107608596);
                        fVarD.invoke(i0Var, 6);
                        i0Var.s(false);
                    }
                    break;
                case 3:
                    themeColorMode = ThemeColorMode.Dark;
                    i5 = 0;
                    if (themeColorMode != null) {
                        i0Var.j0(-2107582370);
                        com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1057735562, new w(fVarD, i5), i0Var), i0Var, 48);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-2107608596);
                        fVarD.invoke(i0Var, 6);
                        i0Var.s(false);
                    }
                    break;
                case 4:
                    themeColorMode = ThemeColorMode.POP;
                    i5 = 0;
                    if (themeColorMode != null) {
                        i0Var.j0(-2107582370);
                        com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1057735562, new w(fVarD, i5), i0Var), i0Var, 48);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-2107608596);
                        fVarD.invoke(i0Var, 6);
                        i0Var.s(false);
                    }
                    break;
                case 5:
                    themeColorMode = ThemeColorMode.InstamartLight;
                    i5 = 0;
                    if (themeColorMode != null) {
                        i0Var.j0(-2107582370);
                        com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1057735562, new w(fVarD, i5), i0Var), i0Var, 48);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-2107608596);
                        fVarD.invoke(i0Var, 6);
                        i0Var.s(false);
                    }
                    break;
                case 6:
                    themeColorMode = ThemeColorMode.InstamartDark;
                    i5 = 0;
                    if (themeColorMode != null) {
                        i0Var.j0(-2107582370);
                        com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1057735562, new w(fVarD, i5), i0Var), i0Var, 48);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-2107608596);
                        fVarD.invoke(i0Var, 6);
                        i0Var.s(false);
                    }
                    break;
                case 7:
                    themeColorMode = ThemeColorMode.TOING;
                    i5 = 0;
                    if (themeColorMode != null) {
                        i0Var.j0(-2107582370);
                        com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1057735562, new w(fVarD, i5), i0Var), i0Var, 48);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-2107608596);
                        fVarD.invoke(i0Var, 6);
                        i0Var.s(false);
                    }
                    break;
                case 8:
                    themeColorMode = ThemeColorMode.GiftingLight;
                    i5 = 0;
                    if (themeColorMode != null) {
                        i0Var.j0(-2107582370);
                        com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1057735562, new w(fVarD, i5), i0Var), i0Var, 48);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-2107608596);
                        fVarD.invoke(i0Var, 6);
                        i0Var.s(false);
                    }
                    break;
                case 9:
                    themeColorMode = ThemeColorMode.DigitalMenuBrandBlue;
                    i5 = 0;
                    if (themeColorMode != null) {
                        i0Var.j0(-2107582370);
                        com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1057735562, new w(fVarD, i5), i0Var), i0Var, 48);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-2107608596);
                        fVarD.invoke(i0Var, 6);
                        i0Var.s(false);
                    }
                    break;
                case 10:
                    themeColorMode = ThemeColorMode.DigitalMenuBrandGreen;
                    i5 = 0;
                    if (themeColorMode != null) {
                        i0Var.j0(-2107582370);
                        com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1057735562, new w(fVarD, i5), i0Var), i0Var, 48);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-2107608596);
                        fVarD.invoke(i0Var, 6);
                        i0Var.s(false);
                    }
                    break;
                case 11:
                    themeColorMode = ThemeColorMode.DigitalMenuBrandOrange;
                    i5 = 0;
                    if (themeColorMode != null) {
                        i0Var.j0(-2107582370);
                        com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1057735562, new w(fVarD, i5), i0Var), i0Var, 48);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-2107608596);
                        fVarD.invoke(i0Var, 6);
                        i0Var.s(false);
                    }
                    break;
                case 12:
                    themeColorMode = ThemeColorMode.DigitalMenuBrandBlack;
                    i5 = 0;
                    if (themeColorMode != null) {
                        i0Var.j0(-2107582370);
                        com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1057735562, new w(fVarD, i5), i0Var), i0Var, 48);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-2107608596);
                        fVarD.invoke(i0Var, 6);
                        i0Var.s(false);
                    }
                    break;
                case 13:
                    themeColorMode = ThemeColorMode.GourmetDark;
                    i5 = 0;
                    if (themeColorMode != null) {
                        i0Var.j0(-2107582370);
                        com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1057735562, new w(fVarD, i5), i0Var), i0Var, 48);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-2107608596);
                        fVarD.invoke(i0Var, 6);
                        i0Var.s(false);
                    }
                    break;
                case 14:
                    themeColorMode = ThemeColorMode.DineoutLight;
                    i5 = 0;
                    if (themeColorMode != null) {
                        i0Var.j0(-2107582370);
                        com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1057735562, new w(fVarD, i5), i0Var), i0Var, 48);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-2107608596);
                        fVarD.invoke(i0Var, 6);
                        i0Var.s(false);
                    }
                    break;
                case 15:
                    themeColorMode = ThemeColorMode.DineoutDark;
                    i5 = 0;
                    if (themeColorMode != null) {
                        i0Var.j0(-2107582370);
                        com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1057735562, new w(fVarD, i5), i0Var), i0Var, 48);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-2107608596);
                        fVarD.invoke(i0Var, 6);
                        i0Var.s(false);
                    }
                    break;
                case 16:
                    themeColorMode = ThemeColorMode.AIP;
                    i5 = 0;
                    if (themeColorMode != null) {
                        i0Var.j0(-2107582370);
                        com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1057735562, new w(fVarD, i5), i0Var), i0Var, 48);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-2107608596);
                        fVarD.invoke(i0Var, 6);
                        i0Var.s(false);
                    }
                    break;
                case 17:
                    themeColorMode = ThemeColorMode.FoodGenAITheme;
                    i5 = 0;
                    if (themeColorMode != null) {
                        i0Var.j0(-2107582370);
                        com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1057735562, new w(fVarD, i5), i0Var), i0Var, 48);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-2107608596);
                        fVarD.invoke(i0Var, 6);
                        i0Var.s(false);
                    }
                    break;
                default:
                    androidx.work.impl.model.p.j();
                    return;
            }
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q(gVar, i2, qVar2, haptic2, str2, i3, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:174:0x040c  */
    /* JADX WARN: Code duplicated, block: B:176:0x0413  */
    /* JADX WARN: Code duplicated, block: B:179:0x0441  */
    /* JADX WARN: Code duplicated, block: B:180:0x0445  */
    /* JADX WARN: Code duplicated, block: B:185:0x0460  */
    /* JADX WARN: Code duplicated, block: B:188:0x046e  */
    /* JADX WARN: Code duplicated, block: B:189:0x0475  */
    /* JADX WARN: Code duplicated, block: B:192:0x048f  */
    /* JADX WARN: Code duplicated, block: B:197:0x050b  */
    /* JADX WARN: Code duplicated, block: B:199:0x0517  */
    /* JADX WARN: Code duplicated, block: B:201:0x051b  */
    /* JADX WARN: Code duplicated, block: B:203:0x0526  */
    /* JADX WARN: Code duplicated, block: B:212:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:220:0x0618  */
    /* JADX WARN: Code duplicated, block: B:247:0x0733  */
    /* JADX WARN: Code duplicated, block: B:248:0x074a  */
    /* JADX WARN: Code duplicated, block: B:251:0x0757  */
    /* JADX WARN: Code duplicated, block: B:253:0x076a  */
    /* JADX WARN: Code duplicated, block: B:256:0x0772  */
    /* JADX WARN: Code duplicated, block: B:257:0x077c  */
    /* JADX WARN: Code duplicated, block: B:259:0x0781  */
    /* JADX WARN: Code duplicated, block: B:262:0x0791  */
    /* JADX WARN: Code duplicated, block: B:264:0x079e  */
    /* JADX WARN: Code duplicated, block: B:266:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:267:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:269:0x07b3  */
    /* JADX WARN: Code duplicated, block: B:272:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:273:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:275:0x07e0  */
    /* JADX WARN: Code duplicated, block: B:277:0x07e6  */
    /* JADX WARN: Code duplicated, block: B:280:0x080e  */
    /* JADX WARN: Code duplicated, block: B:281:0x0812  */
    /* JADX WARN: Code duplicated, block: B:284:0x081f  */
    /* JADX WARN: Code duplicated, block: B:286:0x082d  */
    /* JADX WARN: Code duplicated, block: B:292:0x0869  */
    /* JADX WARN: Code duplicated, block: B:293:0x086d  */
    /* JADX WARN: Code duplicated, block: B:296:0x087a  */
    /* JADX WARN: Code duplicated, block: B:298:0x0888  */
    /* JADX WARN: Code duplicated, block: B:301:0x089c  */
    /* JADX WARN: Code duplicated, block: B:302:0x08b1  */
    /* JADX WARN: Code duplicated, block: B:304:0x08c6  */
    /* JADX WARN: Code duplicated, block: B:308:0x08e4  */
    /* JADX WARN: Code duplicated, block: B:309:0x08e9  */
    /* JADX WARN: Code duplicated, block: B:311:0x08fd  */
    /* JADX WARN: Code duplicated, block: B:315:0x0957 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:319:0x095f  */
    /* JADX WARN: Code duplicated, block: B:322:0x0964  */
    /* JADX WARN: Code duplicated, block: B:325:0x096e  */
    /* JADX WARN: Code duplicated, block: B:328:0x0975  */
    /* JADX WARN: Code duplicated, block: B:330:0x0980 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:345:0x09a2  */
    /* JADX WARN: Code duplicated, block: B:348:0x09ab A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:351:0x09b1  */
    /* JADX WARN: Code duplicated, block: B:354:0x09bb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:357:0x09cb  */
    /* JADX WARN: Code duplicated, block: B:360:0x09fc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:362:0x0a38  */
    /* JADX WARN: Code duplicated, block: B:364:0x0a4b  */
    /* JADX WARN: Code duplicated, block: B:365:0x0a79  */
    /* JADX WARN: Code duplicated, block: B:367:0x0a82  */
    /* JADX WARN: Code duplicated, block: B:369:0x0a86 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:374:0x0ac3  */
    /* JADX WARN: Code duplicated, block: B:376:0x0ad9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:377:0x0adb  */
    /* JADX WARN: Code duplicated, block: B:379:0x0aef  */
    /* JADX WARN: Code duplicated, block: B:382:0x0b01  */
    /* JADX WARN: Code duplicated, block: B:384:0x0b32 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:385:0x0b34  */
    /* JADX WARN: Code duplicated, block: B:388:0x0b5d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:389:0x0b5f  */
    /* JADX WARN: Code duplicated, block: B:392:0x0ba7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:395:0x0bad  */
    /* JADX WARN: Code duplicated, block: B:397:0x0bc7  */
    /* JADX WARN: Code duplicated, block: B:400:0x0bea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:406:0x0c25  */
    /* JADX WARN: Code duplicated, block: B:409:0x0c40  */
    /* JADX WARN: Code duplicated, block: B:411:0x0c46  */
    /* JADX WARN: Code duplicated, block: B:413:0x0c4a  */
    /* JADX WARN: Code duplicated, block: B:414:0x0c4c  */
    /* JADX WARN: Code duplicated, block: B:417:0x0c5e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:418:0x0c60  */
    /* JADX WARN: Code duplicated, block: B:423:0x0ca8  */
    /* JADX WARN: Code duplicated, block: B:442:0x0d72  */
    /* JADX WARN: Code duplicated, block: B:445:0x0d80 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:457:0x0de0  */
    /* JADX WARN: Code duplicated, block: B:460:0x0df3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:461:0x0df5  */
    /* JADX WARN: Code duplicated, block: B:464:0x0dfd  */
    /* JADX WARN: Code duplicated, block: B:471:0x0e12  */
    /* JADX WARN: Code duplicated, block: B:474:0x0e3a  */
    /* JADX WARN: Code duplicated, block: B:477:0x0e7c  */
    /* JADX WARN: Code duplicated, block: B:480:0x0ea1  */
    /* JADX WARN: Code duplicated, block: B:481:0x0ea3  */
    /* JADX WARN: Code duplicated, block: B:484:0x0eaa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:487:0x0eaf  */
    /* JADX WARN: Code duplicated, block: B:490:0x0ed6  */
    /* JADX WARN: Code duplicated, block: B:491:0x0ed8  */
    /* JADX WARN: Code duplicated, block: B:494:0x0edf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:495:0x0ee1  */
    /* JADX WARN: Code duplicated, block: B:498:0x0f11  */
    /* JADX WARN: Code duplicated, block: B:499:0x0f13  */
    /* JADX WARN: Code duplicated, block: B:502:0x0f22 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:503:0x0f24  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v117 */
    /* JADX WARN: Type inference failed for: r0v124 */
    /* JADX WARN: Type inference failed for: r0v125 */
    /* JADX WARN: Type inference failed for: r0v61, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r0v67, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r0v74 */
    /* JADX WARN: Type inference failed for: r0v75, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r13v1, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v27, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r26v1 */
    /* JADX WARN: Type inference failed for: r26v2, types: [androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v54 */
    /* JADX WARN: Type inference failed for: r8v17, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r8v18, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v40 */
    public static final void e(in.swiggy.android.dls.addbutton.g gVar, final int i2, androidx.compose.ui.q qVar, final Haptic haptic, String str, androidx.compose.runtime.m mVar, int i3) {
        in.swiggy.android.dls.addbutton.w wVar;
        final h1 h1Var;
        final h1 h1Var2;
        int i4;
        View view;
        Object obj;
        Object obj2;
        Object obj3;
        View view2;
        float f2;
        androidx.compose.ui.focus.r rVar;
        boolean z;
        androidx.compose.ui.n nVar;
        androidx.compose.ui.q qVarS;
        androidx.compose.ui.g gVar2;
        int iHashCode;
        androidx.compose.foundation.layout.w wVar2;
        androidx.compose.ui.q qVarS2;
        Object objU;
        boolean zBooleanValue;
        int i5;
        boolean zP;
        AddItemButtonV2Variant addItemButtonV2Variant;
        int i6;
        boolean z2;
        n g0Var;
        n g0Var2;
        AddItemButtonV2Variant addItemButtonV2Variant2;
        e0 e0Var;
        boolean z3;
        Object d0Var;
        float f3;
        int iB;
        androidx.compose.ui.n nVar2;
        androidx.compose.ui.q qVarD;
        androidx.compose.ui.q qVarE;
        boolean z4;
        androidx.compose.ui.q qVarD2;
        androidx.compose.ui.q qVarThen;
        int iHashCode2;
        Function2 function2;
        int iHashCode3;
        ?? r6;
        Object objU2;
        androidx.compose.animation.f0 f0VarO;
        int i7;
        Object objU3;
        androidx.compose.animation.g0 g0VarR;
        boolean z5;
        boolean z6;
        int i8;
        int iIntValue;
        float f4;
        androidx.compose.ui.g gVar3;
        androidx.compose.foundation.layout.w wVar3;
        androidx.compose.ui.g gVar4;
        androidx.compose.ui.q qVarO;
        androidx.compose.ui.g gVar5;
        h1 h1Var3;
        Function0 function0;
        View view3;
        h1 h1Var4;
        in.swiggy.android.dls.addbutton.a aVar;
        androidx.compose.ui.n nVar3;
        androidx.compose.ui.g gVar6;
        Function0 function1;
        in.swiggy.android.dls.addbutton.w wVar4;
        in.swiggy.android.dls.addbutton.g gVar7;
        ?? r0;
        h1 h1Var5;
        boolean z7;
        androidx.compose.ui.n nVar4;
        androidx.compose.ui.focus.r rVar2;
        androidx.compose.ui.n nVar5;
        int i9;
        boolean z8;
        androidx.compose.ui.q qVarI;
        boolean z9;
        boolean z10;
        boolean zI;
        Object objU4;
        int i10;
        final Context context;
        int i11;
        ?? r8;
        boolean z11;
        in.swiggy.android.dls.addbutton.g gVar8;
        boolean z12;
        ?? r13;
        int i12;
        boolean z13;
        Object objU5;
        kotlin.coroutines.d dVar;
        boolean z14;
        Object objU6;
        h1 h1Var6;
        boolean z15;
        boolean zG;
        Object objU7;
        TextStyleV2 textStyleV2;
        Object objU8;
        final Function0 function3;
        boolean z16;
        androidx.compose.ui.q qVarI2;
        boolean zI2;
        Object objU9;
        boolean zG2;
        Object objU10;
        boolean zI3;
        Object objU11;
        boolean zG3;
        Object objU12;
        Integer num;
        androidx.compose.ui.q qVar2;
        androidx.compose.ui.q qVarF;
        in.swiggy.android.dls.addbutton.n nVar6;
        ?? r14;
        final in.swiggy.android.dls.addbutton.g gVar9 = gVar;
        androidx.compose.ui.g gVar10 = androidx.compose.ui.b.f6883f;
        String str2 = gVar9.f43956e;
        in.swiggy.android.dls.addbutton.w wVar5 = gVar9.f43953a;
        Integer num2 = gVar9.f43958g;
        in.swiggy.android.dls.addbutton.a aVar2 = gVar9.f43960i;
        ?? r15 = (i0) mVar;
        r15.l0(1243638787);
        int i13 = i3 | (r15.i(gVar9) ? 4 : 2) | (r15.e(i2) ? 32 : 16) | (r15.g(qVar) ? 256 : 128) | (r15.e(haptic.ordinal()) ? Barcode.FORMAT_PDF417 : 1024) | (r15.h(true) ? 16384 : 8192) | (r15.g(str) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if ((i13 & 74899) == 74898 && r15.I()) {
            r15.c0();
            r14 = r15;
        } else {
            Context context2 = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
            final View view4 = (View) r15.k(AndroidCompositionLocals_androidKt.f7936f);
            Object objU13 = r15.U();
            Object obj4 = androidx.compose.runtime.l.f6605a;
            if (objU13 == obj4) {
                objU13 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, r15);
                r15.t0(objU13);
            }
            final kotlinx.coroutines.d0 d0Var2 = (kotlinx.coroutines.d0) objU13;
            r15.j0(1849434622);
            Object objU14 = r15.U();
            if (objU14 == obj4) {
                objU14 = androidx.camera.camera2.internal.l.e(r15);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU14;
            String str3 = str2;
            Object objF = androidx.compose.ui.unit.a.f(1849434622, r15, false);
            if (objF == obj4) {
                objF = androidx.camera.camera2.internal.l.e(r15);
            }
            androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objF;
            Object objF2 = androidx.compose.ui.unit.a.f(1849434622, r15, false);
            if (objF2 == obj4) {
                objF2 = androidx.camera.camera2.internal.l.e(r15);
            }
            androidx.compose.foundation.interaction.l lVar3 = (androidx.compose.foundation.interaction.l) objF2;
            r15.s(false);
            h1 h1VarB = androidx.compose.foundation.interaction.e.b(lVar, r15);
            if (wVar5 instanceof in.swiggy.android.dls.addbutton.v) {
                if (i2 == 0) {
                    wVar = wVar5;
                } else {
                    wVar = ((in.swiggy.android.dls.addbutton.v) wVar5).f43986c;
                }
            } else if (!(wVar5 instanceof in.swiggy.android.dls.addbutton.s) || i2 == 0) {
                wVar = wVar5;
            } else {
                wVar = ((in.swiggy.android.dls.addbutton.s) wVar5).f43983c;
            }
            float fJ = kotlin.jvm.internal.m.j(r15, wVar.f43987a);
            float fJ2 = kotlin.jvm.internal.m.j(r15, wVar.b);
            com.google.android.gms.dynamite.f.p0(r15).getClass();
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(8.0f);
            r15.j0(1849434622);
            Object objU15 = r15.U();
            if (objU15 == obj4) {
                objU15 = defpackage.w.d(r15);
            }
            androidx.compose.ui.focus.r rVar3 = (androidx.compose.ui.focus.r) objU15;
            in.swiggy.android.dls.addbutton.w wVar6 = wVar;
            Object objF3 = androidx.compose.ui.unit.a.f(1849434622, r15, false);
            if (objF3 == obj4) {
                objF3 = defpackage.w.d(r15);
            }
            androidx.compose.ui.focus.r rVar4 = (androidx.compose.ui.focus.r) objF3;
            Object objF4 = androidx.compose.ui.unit.a.f(1849434622, r15, false);
            if (objF4 == obj4) {
                objF4 = defpackage.w.d(r15);
            }
            androidx.compose.ui.focus.r rVar5 = (androidx.compose.ui.focus.r) objF4;
            Object objF5 = androidx.compose.ui.unit.a.f(1849434622, r15, false);
            if (objF5 == obj4) {
                objF5 = androidx.compose.runtime.t.p(Boolean.FALSE);
                r15.t0(objF5);
            }
            final h1 h1Var7 = (h1) objF5;
            Object objF6 = androidx.compose.ui.unit.a.f(1849434622, r15, false);
            if (objF6 == obj4) {
                objF6 = androidx.compose.runtime.t.p(Boolean.FALSE);
                r15.t0(objF6);
            }
            h1 h1Var8 = (h1) objF6;
            r15.s(false);
            boolean z17 = 1 <= i2 && i2 < 9999 && ((nVar6 = gVar9.p) == null || !nVar6.f43979a || i2 < nVar6.b);
            boolean z18 = i2 > 0;
            boolean z19 = (wVar5 instanceof in.swiggy.android.dls.addbutton.v) || (wVar5 instanceof in.swiggy.android.dls.addbutton.s);
            r15.j0(5004770);
            boolean zG4 = r15.g(aVar2);
            Object objU16 = r15.U();
            if (zG4 || objU16 == obj4) {
                objU16 = androidx.compose.runtime.t.p(Integer.valueOf(i2));
                r15.t0(objU16);
            }
            h1 h1Var9 = (h1) objU16;
            r15.s(false);
            r15.j0(5004770);
            boolean zG5 = r15.g(aVar2);
            Object objU17 = r15.U();
            if (zG5 || objU17 == obj4) {
                objU17 = androidx.compose.runtime.t.p(Boolean.FALSE);
                r15.t0(objU17);
            }
            h1 h1Var10 = (h1) objU17;
            r15.s(false);
            r15.j0(5004770);
            boolean zG6 = r15.g(aVar2);
            Object objU18 = r15.U();
            if (zG6 || objU18 == obj4) {
                objU18 = androidx.compose.runtime.t.p(Boolean.FALSE);
                r15.t0(objU18);
            }
            h1 h1Var11 = (h1) objU18;
            r15.s(false);
            r15.j0(-1224400529);
            int i14 = i13 & 7168;
            boolean zI4 = r15.i(view4) | (i14 == 2048) | r15.g(h1Var11) | r15.i(gVar9) | r15.i(d0Var2);
            Object objU19 = r15.U();
            if (zI4 || objU19 == obj4) {
                h1Var = h1Var11;
                h1Var2 = h1Var8;
                i4 = -1224400529;
                objU19 = new Function0() { // from class: in.swiggy.android.dls.compose.addbutton.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        in.swiggy.android.widget.grid.meals.view.di.a.C(view4, haptic);
                        h1Var.setValue(Boolean.TRUE);
                        gVar9.b.invoke();
                        kotlinx.coroutines.n.w(d0Var2, null, null, new AddItemButtonV2Kt$AddItemButtonV2Impl$addClick$1$1$1(h1Var2, null), 3);
                        return Unit.f87273a;
                    }
                };
                view = view4;
                gVar9 = gVar9;
                r15.t0(objU19);
            } else {
                view = view4;
                h1Var = h1Var11;
                h1Var2 = h1Var8;
                i4 = -1224400529;
            }
            Function0 function4 = (Function0) objU19;
            r15.s(false);
            r15.j0(i4);
            boolean zI5 = r15.i(view) | (i14 == 2048) | r15.g(h1Var) | r15.i(gVar9);
            Object objU20 = r15.U();
            if (zI5) {
                h1 h1Var12 = h1Var;
                obj = obj4;
                in.swiggy.android.dls.addbutton.g gVar11 = gVar9;
                View view5 = view;
                j0 j0Var = new j0(view5, haptic, gVar11, h1Var12, 26);
                view = view5;
                gVar9 = gVar11;
                h1Var = h1Var12;
                r15.t0(j0Var);
                objU20 = j0Var;
            } else if (objU20 == obj4) {
                obj4 = obj4;
                h1 h1Var13 = h1Var;
                obj = obj4;
                in.swiggy.android.dls.addbutton.g gVar12 = gVar9;
                View view6 = view;
                j0 j0Var2 = new j0(view6, haptic, gVar12, h1Var13, 26);
                view = view6;
                gVar9 = gVar12;
                h1Var = h1Var13;
                r15.t0(j0Var2);
                objU20 = j0Var2;
            } else {
                obj = obj4;
            }
            Function0 function5 = (Function0) objU20;
            r15.s(false);
            r15.j0(i4);
            int i15 = i13 & 112;
            boolean zI6 = r15.i(view) | (i14 == 2048) | r15.g(h1Var) | r15.i(gVar9) | (i15 == 32);
            Object objU21 = r15.U();
            if (zI6) {
                obj3 = obj;
                final in.swiggy.android.dls.addbutton.g gVar13 = gVar9;
                final View view7 = view;
                obj2 = new Function0() { // from class: in.swiggy.android.dls.compose.addbutton.r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        in.swiggy.android.widget.grid.meals.view.di.a.C(view7, haptic);
                        h1Var.setValue(Boolean.FALSE);
                        gVar13.f43954c.invoke();
                        if (i2 - 1 == 0) {
                            h1Var7.setValue(Boolean.TRUE);
                        }
                        return Unit.f87273a;
                    }
                };
                view2 = view7;
                gVar9 = gVar13;
                r15.t0(obj2);
            } else {
                Object obj5 = obj;
                if (objU21 == obj5) {
                    obj = obj5;
                    obj3 = obj;
                    final in.swiggy.android.dls.addbutton.g gVar14 = gVar9;
                    final View view8 = view;
                    obj2 = new Function0() { // from class: in.swiggy.android.dls.compose.addbutton.r
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            in.swiggy.android.widget.grid.meals.view.di.a.C(view8, haptic);
                            h1Var.setValue(Boolean.FALSE);
                            gVar14.f43954c.invoke();
                            if (i2 - 1 == 0) {
                                h1Var7.setValue(Boolean.TRUE);
                            }
                            return Unit.f87273a;
                        }
                    };
                    view2 = view8;
                    gVar9 = gVar14;
                    r15.t0(obj2);
                } else {
                    obj3 = obj5;
                    obj2 = objU21;
                    view2 = view;
                }
            }
            Function0 function6 = (Function0) obj2;
            r15.s(false);
            in.swiggy.android.dls.addbutton.a aVar3 = (aVar2 == 0 || !((Boolean) h1Var10.getValue()).booleanValue()) ? null : aVar2;
            boolean z20 = (str3 == null || StringsKt.T(str3) || (num2 != null && i2 <= 0)) ? false : true;
            Unit unit = Unit.f87273a;
            r15.j0(1849434622);
            Object objU22 = r15.U();
            if (objU22 == obj3) {
                objU22 = o.f44153c;
                r15.t0(objU22);
            }
            r15.s(false);
            androidx.compose.ui.q qVarA = androidx.compose.ui.input.pointer.f0.a(qVar, unit, (PointerInputEventHandler) objU22);
            com.google.android.gms.dynamite.f.p0(r15).getClass();
            com.google.android.gms.dynamite.f.p0(r15).getClass();
            com.google.android.gms.dynamite.f.p0(r15).getClass();
            r15.j0(1136063457);
            if (z20) {
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                com.google.android.gms.dynamite.f.p0(r15).getClass();
                f2 = 4.0f;
            }
            View view9 = view2;
            r15.s(false);
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(qVarA, 4.0f, 4.0f, 4.0f, f2);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, r15, 48);
            int iHashCode4 = Long.hashCode(r15.T);
            androidx.compose.runtime.internal.k kVarM = r15.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(r15, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function7 = androidx.compose.ui.node.f.b;
            r15.n0();
            h1 h1Var14 = h1Var;
            if (r15.S) {
                r15.l(function7);
            } else {
                r15.w0();
            }
            Function2 function8 = androidx.compose.ui.node.f.f7797g;
            in.swiggy.android.dls.addbutton.a aVar4 = aVar3;
            androidx.compose.runtime.j.r(r15, a0VarA, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(r15, kVarM, function9);
            Function2 function10 = androidx.compose.ui.node.f.f7800j;
            if (r15.S) {
                rVar = rVar4;
            } else {
                rVar = rVar4;
                if (!Intrinsics.e(r15.U(), Integer.valueOf(iHashCode4))) {
                }
                Function2 function11 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(r15, qVarD3, function11);
                z = wVar6 instanceof in.swiggy.android.dls.addbutton.p;
                nVar = androidx.compose.ui.n.b;
                if (z) {
                    qVarS = n2.e(nVar, 1.0f);
                } else {
                    qVarS = n2.s(nVar, fJ);
                }
                androidx.compose.ui.q qVarG = n2.g(qVarS, r25);
                gVar2 = androidx.compose.ui.b.f6882e;
                z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar2, false);
                iHashCode = Long.hashCode(r15.T);
                androidx.compose.runtime.internal.k kVarM2 = r15.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(r15, qVarG);
                r15.n0();
                if (r15.S) {
                    r15.l(function7);
                } else {
                    r15.w0();
                }
                androidx.compose.runtime.j.r(r15, z0VarD, function8);
                androidx.compose.runtime.j.r(r15, kVarM2, function9);
                if (r15.S || !Intrinsics.e(r15.U(), Integer.valueOf(iHashCode))) {
                    defpackage.w.A(iHashCode, r15, iHashCode, function10);
                }
                androidx.compose.runtime.j.r(r15, qVarD4, function11);
                wVar2 = androidx.compose.foundation.layout.w.f3660a;
                androidx.compose.ui.q qVarA2 = wVar2.a(nVar, gVar2);
                if (z) {
                    qVarS2 = n2.e(nVar, 1.0f);
                } else {
                    qVarS2 = n2.s(nVar, fJ);
                }
                androidx.compose.ui.q qVarG2 = n2.g(qVarA2.then(qVarS2), fJ2);
                r15.j0(1849434622);
                objU = r15.U();
                if (objU == obj3) {
                    objU = new in.swiggy.android.dish.dishviewmodels.f0(24);
                    r15.t0(objU);
                }
                r15.s(false);
                androidx.compose.ui.q qVarJ = androidx.compose.animation.o.j(androidx.compose.ui.semantics.r.a(qVarG2, (Function1) objU), androidx.compose.animation.core.c.i(100, 0, null, 6), 2);
                zBooleanValue = ((Boolean) h1VarB.getValue()).booleanValue();
                i5 = i13 << 6;
                r15.j0(964690647);
                r15.j0(767049667);
                r15.j0(-1599641489);
                zP = p(gVar9);
                addItemButtonV2Variant = gVar9.f43961j;
                if (zP || i2 <= 0) {
                    r15.s(false);
                    if (addItemButtonV2Variant == null) {
                        i6 = -1;
                    } else {
                        i6 = b0.b[addItemButtonV2Variant.ordinal()];
                    }
                    if (i6 != 1 || i6 == 2) {
                        z2 = false;
                        r15.j0(-1599632304);
                        r15.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar7 = (in.swiggy.android.dls.compose.theme.w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                        r15.s(false);
                        g0Var = new g0(wVar7.c1());
                        r15.s(false);
                    } else {
                        if (i6 == 3 || i6 == 4) {
                            r15.j0(-1599626760);
                            Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            r15.j0(468356887);
                            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                            in.swiggy.android.dls.compose.theme.w wVar8 = (in.swiggy.android.dls.compose.theme.w) r15.k(z2Var);
                            r15.s(false);
                            Pair pair = new Pair(fValueOf, new androidx.compose.ui.graphics.a0(wVar8.s()));
                            Float fValueOf2 = Float.valueOf(0.6f);
                            r15.j0(468356887);
                            in.swiggy.android.dls.compose.theme.w wVar9 = (in.swiggy.android.dls.compose.theme.w) r15.k(z2Var);
                            r15.s(false);
                            g0Var = new f0(com.moengage.pushbase.a.X(new Pair[]{pair, new Pair(fValueOf2, new androidx.compose.ui.graphics.a0(wVar9.s())), new Pair(Float.valueOf(1.0f), new androidx.compose.ui.graphics.a0(q(gVar9, in.swiggy.android.dls.f.gradientColorAddButton, r15)))}));
                            z2 = false;
                            r15.s(false);
                        } else {
                            r15.j0(-1599617356);
                            r15.j0(468356887);
                            in.swiggy.android.dls.compose.theme.w wVar10 = (in.swiggy.android.dls.compose.theme.w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                            r15.s(false);
                            n g0Var3 = new g0(wVar10.s());
                            r15.s(false);
                            g0Var2 = g0Var3;
                            function11 = function11;
                            function10 = function10;
                            z2 = false;
                        }
                        r15.s(z2);
                    }
                    g0Var2 = g0Var;
                    r15.s(z2);
                } else {
                    r15.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar11 = (in.swiggy.android.dls.compose.theme.w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                    r15.s(false);
                    g0Var2 = new g0(wVar11.R());
                    r15.s(false);
                    r15.s(false);
                    function11 = function11;
                    function10 = function10;
                }
                r15.j0(38454254);
                addItemButtonV2Variant2 = AddItemButtonV2Variant.NO_STROKE;
                e0Var = e0.f44110a;
                if (addItemButtonV2Variant != addItemButtonV2Variant2 || addItemButtonV2Variant == AddItemButtonV2Variant.PRIMARY_BACKGROUND_NO_STROKE || p(gVar9)) {
                    z3 = false;
                    r15.s(false);
                    d0Var = e0Var;
                } else {
                    r15.j0(-1700157845);
                    in.swiggy.android.dls.addbutton.n nVar7 = gVar9.p;
                    if (nVar7 == null || nVar7.f43979a || i2 != 0) {
                        r15.s(false);
                        int i16 = addItemButtonV2Variant == null ? -1 : b0.b[addItemButtonV2Variant.ordinal()];
                        if (i16 == 1) {
                            z3 = false;
                            r15.j0(-1700147905);
                            r15.j0(468356887);
                            in.swiggy.android.dls.compose.theme.w wVar12 = (in.swiggy.android.dls.compose.theme.w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                            r15.s(false);
                            d0Var = new d0(wVar12.Q1());
                            r15.s(false);
                        } else if (i16 == 3 || i16 == 4) {
                            z3 = false;
                            r15.j0(-1700142189);
                            d0Var = new d0(q(gVar9, in.swiggy.android.dls.f.gradientBorderColorAddButton, r15));
                            r15.s(false);
                        } else if (i16 != 5) {
                            r15.j0(-1700135779);
                            r15.j0(468356887);
                            in.swiggy.android.dls.compose.theme.w wVar13 = (in.swiggy.android.dls.compose.theme.w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                            z3 = false;
                            r15.s(false);
                            d0Var = new d0(wVar13.X1());
                            r15.s(false);
                        } else {
                            z3 = false;
                            r15.j0(-1700138115);
                            r15.j0(468356887);
                            in.swiggy.android.dls.compose.theme.w wVar14 = (in.swiggy.android.dls.compose.theme.w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                            r15.s(false);
                            d0Var = new d0(wVar14.c1());
                            r15.s(false);
                        }
                        r15.s(z3);
                    } else {
                        r15.j0(468356887);
                        z2 z2Var2 = in.swiggy.android.dls.compose.theme.i0.b;
                        in.swiggy.android.dls.compose.theme.w wVar15 = (in.swiggy.android.dls.compose.theme.w) r15.k(z2Var2);
                        z3 = false;
                        r15.s(false);
                        androidx.compose.ui.graphics.a0 a0VarM = com.swiggy.gandalf.widgets.v2.h.m(wVar15.s1(), r15, 468356887);
                        in.swiggy.android.dls.compose.theme.w wVar16 = (in.swiggy.android.dls.compose.theme.w) r15.k(z2Var2);
                        r15.s(false);
                        d0Var = new c0(com.moengage.pushbase.a.z(kotlin.collections.a0.j(a0VarM, new androidx.compose.ui.graphics.a0(wVar16.c1())), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14));
                        r15.s(false);
                        r15.s(false);
                    }
                }
                r15.j0(-645214377);
                if (p(gVar9)) {
                    r15.j0(1043118094);
                    in.swiggy.android.dls.compose.theme.d0 d0Var3 = (in.swiggy.android.dls.compose.theme.d0) r15.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                    r15.s(z3);
                    d0Var3.getClass();
                    f3 = 4.0f;
                } else {
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                r15.s(z3);
                iB = androidx.compose.ui.unit.g.b(f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                nVar2 = androidx.compose.ui.n.b;
                if (iB > 0) {
                    qVarE = androidx.compose.ui.draw.n.e(nVar2, f3, fVarB, false, 0L, 0L, 24);
                    qVarD = nVar2;
                } else {
                    qVarD = nVar2;
                    qVarE = qVarD;
                }
                if (g0Var2 instanceof f0) {
                    qVarD2 = androidx.compose.foundation.p.c(qVarD, ((f0) g0Var2).f44113a, fVarB, 4);
                } else {
                    if (g0Var2 instanceof g0) {
                        qVarD2 = androidx.compose.foundation.p.d(qVarD, ((g0) g0Var2).f44118a, fVarB);
                    } else {
                        z4 = false;
                        androidx.work.impl.model.p.j();
                    }
                    qVarThen = null;
                    androidx.compose.ui.q qVarA3 = androidx.compose.ui.draw.n.a(qVarJ.then(qVarThen), fVarB);
                    z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z4);
                    iHashCode2 = Long.hashCode(r15.T);
                    androidx.compose.runtime.internal.k kVarM3 = r15.m();
                    androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(r15, qVarA3);
                    r15.n0();
                    if (r15.S) {
                        r15.l(function7);
                    } else {
                        r15.w0();
                    }
                    androidx.compose.runtime.j.r(r15, z0VarD2, function8);
                    androidx.compose.runtime.j.r(r15, kVarM3, function9);
                    if (r15.S && Intrinsics.e(r15.U(), Integer.valueOf(iHashCode2))) {
                        function2 = function10;
                    } else {
                        function2 = function10;
                        defpackage.w.A(iHashCode2, r15, iHashCode2, function2);
                    }
                    Function2 function12 = function11;
                    androidx.compose.runtime.j.r(r15, qVarD5, function12);
                    androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(m(gVar9, wVar6, r15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.f3607c);
                    i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, r15, 48);
                    iHashCode3 = Long.hashCode(r15.T);
                    androidx.compose.runtime.internal.k kVarM4 = r15.m();
                    androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(r15, qVarM);
                    r15.n0();
                    if (r15.S) {
                        r15.l(function7);
                    } else {
                        r15.w0();
                    }
                    androidx.compose.runtime.j.r(r15, i2VarA, function8);
                    androidx.compose.runtime.j.r(r15, kVarM4, function9);
                    if (r15.S || !Intrinsics.e(r15.U(), Integer.valueOf(iHashCode3))) {
                        defpackage.w.A(iHashCode3, r15, iHashCode3, function2);
                    }
                    androidx.compose.runtime.j.r(r15, qVarD6, function12);
                    androidx.compose.ui.q qVarB = androidx.compose.ui.draw.n.b(nVar);
                    r15.j0(-513135044);
                    if (z19) {
                        r6 = 0;
                        f0VarO = androidx.compose.animation.c0.g(androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, null, 6), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, com.facebook.appevents.cloudbridge.c.e(1.0f, 0.5f));
                    } else {
                        r6 = 0;
                        w1 w1VarI = androidx.compose.animation.core.c.i(100, 0, null, 6);
                        r15.j0(1849434622);
                        objU2 = r15.U();
                        if (objU2 == obj3) {
                            objU2 = new in.swiggy.android.dish.dishviewmodels.f0(25);
                            r15.t0(objU2);
                        }
                        r15.s(false);
                        f0VarO = androidx.compose.animation.c0.o(w1VarI, (Function1) objU2);
                    }
                    r15.s(r6);
                    r15.j0(-513123316);
                    if (z19) {
                        g0VarR = androidx.compose.animation.g0.b;
                        i7 = 6;
                    } else {
                        i7 = 6;
                        w1 w1VarI2 = androidx.compose.animation.core.c.i(100, r6, null, 6);
                        r15.j0(1849434622);
                        objU3 = r15.U();
                        if (objU3 == obj3) {
                            objU3 = new in.swiggy.android.dish.dishviewmodels.f0(26);
                            r15.t0(objU3);
                        }
                        r15.s(r6);
                        g0VarR = androidx.compose.animation.c0.r(w1VarI2, (Function1) objU3);
                    }
                    r15.s(r6);
                    androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(27794693, new y(gVar9, wVar6, i2, true), r15);
                    int i17 = i7;
                    z5 = z18;
                    androidx.compose.animation.o.e(z5, qVarB, f0VarO, g0VarR, null, fVarD, r15, 1573254, 16);
                    n1.a(r15, j2.a(nVar, 1.0f));
                    r15.s(true);
                    if (i2 < 9999 || !(z5 || (z19 && num2 == null))) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    boolean z21 = !z19;
                    if (i2 == 0 || (num = gVar9.o) == null) {
                        AddItemButtonV2Variant addItemButtonV2Variant3 = gVar9.f43961j;
                        i8 = addItemButtonV2Variant3 != null ? b0.b[addItemButtonV2Variant3.ordinal()] : -1;
                        if (i8 != 1 || i8 == 2) {
                            iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                        } else if (i8 == 3) {
                            iIntValue = in.swiggy.android.dls.i.ic_add_icon_green;
                        } else if (i8 == 4) {
                            iIntValue = in.swiggy.android.dls.i.ic_add_icon_green_medium;
                        } else if (i8 != i17) {
                            iIntValue = ((wVar6 instanceof in.swiggy.android.dls.addbutton.s) || (wVar6 instanceof in.swiggy.android.dls.addbutton.q)) ? in.swiggy.android.dls.i.ic_add_icon_large : in.swiggy.android.dls.i.ic_add_icon_small;
                        } else {
                            iIntValue = in.swiggy.android.dls.i.ic_add_icon_white_10dp;
                        }
                    } else {
                        iIntValue = num.intValue();
                    }
                    androidx.compose.ui.graphics.a0 a0VarN = n(gVar9, i2, true, r15);
                    if (z5 || z17) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.5f;
                    }
                    r15.j0(2087696966);
                    if (z19 || z5) {
                        gVar3 = gVar2;
                        wVar3 = wVar2;
                        gVar4 = gVar10;
                        qVarO = androidx.compose.foundation.layout.k.o(wVar3.a(nVar, gVar4), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, m(gVar9, wVar6, r15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                    } else {
                        gVar3 = gVar2;
                        wVar3 = wVar2;
                        qVarO = wVar3.a(nVar, gVar3);
                        gVar4 = gVar10;
                    }
                    r15.s(false);
                    i(z6, z21, iIntValue, a0VarN, f4, qVarO, r15, 0);
                    if (num2 == null && i2 == 0) {
                        r15.j0(294440763);
                        gVar5 = gVar3;
                        h1Var3 = h1Var7;
                        function0 = function6;
                        view3 = view9;
                        h1Var4 = h1Var14;
                        aVar = aVar4;
                        nVar3 = nVar;
                        j(num2.intValue(), gVar9, function4, lVar, wVar3.b(nVar), r15, ((i13 << 3) & 112) | 3072);
                        r15.s(false);
                        gVar7 = gVar;
                        r0 = r15;
                        gVar6 = gVar4;
                        function1 = function4;
                        wVar4 = wVar6;
                    } else {
                        gVar5 = gVar3;
                        h1Var3 = h1Var7;
                        function0 = function6;
                        view3 = view9;
                        h1Var4 = h1Var14;
                        aVar = aVar4;
                        nVar3 = nVar;
                        if (z19) {
                            r15.j0(294730985);
                            gVar6 = gVar4;
                            function1 = function4;
                            k(z5, i2, gVar, wVar6, wVar3.b(nVar3), r15, i15 | (i5 & 896) | (i13 & 57344));
                            wVar4 = wVar6;
                            r15.s(false);
                            gVar7 = gVar;
                            r0 = r15;
                        } else {
                            gVar6 = gVar4;
                            function1 = function4;
                            wVar4 = wVar6;
                            if ((!(wVar4 instanceof in.swiggy.android.dls.addbutton.v) || (wVar4 instanceof in.swiggy.android.dls.addbutton.s)) && i2 <= 0) {
                                gVar7 = gVar;
                                ?? r1 = r15;
                                r1.j0(295286753);
                                r1.s(false);
                                r0 = r1;
                            } else {
                                r15.j0(295054191);
                                int i18 = i13 >> 3;
                                f(i2, gVar, wVar4, wVar3.b(nVar3), r15, (i18 & 7168) | (i18 & 14) | ((i13 << 3) & 112));
                                gVar7 = gVar;
                                ?? r2 = r15;
                                r2.s(false);
                                r0 = r2;
                            }
                        }
                    }
                    r0.j0(2087735891);
                    if (aVar != null) {
                        androidx.compose.ui.q qVarB2 = wVar3.b(nVar3);
                        r0.j0(5004770);
                        h1Var5 = r36;
                        zG3 = r0.g(h1Var5);
                        objU12 = r0.U();
                        if (zG3 || objU12 == obj3) {
                            objU12 = new androidx.compose.foundation.lazy.o(23, h1Var5);
                            r0.t0(objU12);
                        }
                        z7 = false;
                        r0.s(false);
                        a(aVar, qVarB2, (Function0) objU12, r0, 0);
                    } else {
                        h1Var5 = r36;
                        z7 = false;
                    }
                    r0.s(z7);
                    r0.s(true);
                    r0.j0(-1971601136);
                    if (i2 > 0) {
                        androidx.compose.ui.q qVarC = n2.c(n2.s(wVar3.a(nVar3, androidx.compose.ui.b.f6881d), fJ2), 1.0f);
                        rVar2 = rVar;
                        androidx.compose.ui.q qVarL = com.facebook.appevents.codeless.i.L(androidx.compose.foundation.p.n(androidx.compose.ui.focus.t.c(qVarC, rVar2), z7, 3), 2.0f);
                        r0.j0(5004770);
                        zI2 = r0.i(context2);
                        objU9 = r0.U();
                        if (zI2 || objU9 == obj3) {
                            objU9 = new d(context2, 4);
                            r0.t0(objU9);
                        }
                        r0.s(false);
                        androidx.compose.ui.q qVarB3 = androidx.compose.ui.semantics.r.b(qVarL, false, (Function1) objU9);
                        r0.j0(-1971587775);
                        r0.j0(5004770);
                        zG2 = r0.g(function0);
                        objU10 = r0.U();
                        if (zG2 || objU10 == obj3) {
                            objU10 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(8, function0);
                            r0.t0(objU10);
                        }
                        r0.s(false);
                        androidx.compose.ui.n nVar8 = nVar3;
                        androidx.compose.ui.q qVarI3 = androidx.compose.foundation.p.i(nVar8, lVar2, null, false, null, null, (Function0) objU10, 28);
                        nVar4 = nVar8;
                        r0.s(false);
                        androidx.compose.ui.q qVarThen2 = qVarB3.then(qVarI3);
                        r0.j0(-1746271574);
                        zI3 = r0.i(context2) | r0.h(true) | r0.g(function0);
                        objU11 = r0.U();
                        if (zI3 || objU11 == obj3) {
                            objU11 = new androidx.compose.foundation.pager.s((Object) context2, true, (Object) function0, 3);
                            r0.t0(objU11);
                        }
                        z7 = false;
                        r0.s(false);
                        androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.a(qVarThen2, (Function1) objU11), r0, 0);
                    } else {
                        wVar4 = wVar4;
                        nVar4 = nVar3;
                        rVar2 = rVar;
                    }
                    r0.s(z7);
                    androidx.compose.ui.q qVarN2 = androidx.compose.foundation.p.n(androidx.compose.ui.focus.t.c(wVar3.b(wVar3.a(nVar4, gVar5)), rVar3), z7, 3);
                    r0.j0(-1971561423);
                    if (i2 == 0 || num2 != null) {
                        nVar5 = nVar4;
                        i9 = 5004770;
                        z8 = false;
                        qVarI = nVar5;
                    } else {
                        i9 = 5004770;
                        r0.j0(5004770);
                        boolean zG7 = r0.g(function1);
                        Object objU23 = r0.U();
                        if (zG7 || objU23 == obj3) {
                            objU23 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(12, function1);
                            r0.t0(objU23);
                        }
                        z8 = false;
                        r0.s(false);
                        androidx.compose.ui.n nVar9 = nVar4;
                        qVarI = androidx.compose.foundation.p.i(nVar9, lVar, null, false, null, null, (Function0) objU23, 28);
                        nVar5 = nVar9;
                    }
                    r0.s(z8);
                    androidx.compose.ui.q qVarThen3 = qVarN2.then(qVarI);
                    r0.j0(-1224400529);
                    if ((i13 & 458752) == 131072) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (i15 == 32) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zI = z9 | z10 | r0.i(context2) | r0.g(function1);
                    objU4 = r0.U();
                    if (!zI || objU4 == obj3) {
                        i10 = i9;
                        context = context2;
                        ?? r9 = r0;
                        androidx.compose.material.g gVar15 = new androidx.compose.material.g(str, i2, context, function1, 2);
                        i11 = i2;
                        r9.t0(gVar15);
                        objU4 = gVar15;
                        r8 = r9;
                    } else {
                        i11 = i2;
                        i10 = i9;
                        context = context2;
                        r8 = r0;
                    }
                    r8.s(false);
                    androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.a(qVarThen3, (Function1) objU4), r8, 0);
                    r8.j0(-1971535885);
                    if (1 <= i11 || i11 >= 9999) {
                        z11 = false;
                    } else {
                        androidx.compose.ui.q qVarL2 = com.facebook.appevents.codeless.i.L(androidx.compose.foundation.p.n(androidx.compose.ui.focus.t.c(n2.c(n2.s(wVar3.a(nVar5, gVar6), fJ2), 1.0f), rVar5), false, 3), 3.0f);
                        r8.j0(i10);
                        boolean zI7 = r8.i(context);
                        Object objU24 = r8.U();
                        if (zI7 || objU24 == obj3) {
                            objU24 = new d(context, 5);
                            r8.t0(objU24);
                        }
                        r8.s(false);
                        androidx.compose.ui.q qVarB4 = androidx.compose.ui.semantics.r.b(qVarL2, false, (Function1) objU24);
                        r8.j0(-1971522447);
                        if (z17 != 0) {
                            r8.j0(i10);
                            function3 = function5;
                            boolean zG8 = r8.g(function3);
                            Object objU25 = r8.U();
                            if (zG8 || objU25 == obj3) {
                                objU25 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(13, function3);
                                r8.t0(objU25);
                            }
                            z16 = false;
                            r8.s(false);
                            qVarI2 = androidx.compose.foundation.p.i(nVar5, lVar3, null, false, null, null, (Function0) objU25, 28);
                        } else {
                            function3 = function5;
                            z16 = false;
                            qVarI2 = nVar5;
                        }
                        r8.s(z16);
                        androidx.compose.ui.q qVarThen4 = qVarB4.then(qVarI2);
                        r8.j0(-1224400529);
                        final boolean z22 = z17;
                        final boolean z23 = true;
                        boolean zI8 = r8.i(context) | r8.h(z22) | r8.h(true) | r8.g(function3);
                        Object objU26 = r8.U();
                        if (zI8 || objU26 == obj3) {
                            objU26 = new Function1() { // from class: in.swiggy.android.dls.compose.addbutton.v
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj6;
                                    b0Var.getClass();
                                    int i19 = in.swiggy.android.dls.p.increment_button_description;
                                    Context context3 = context;
                                    String string = context3.getString(i19);
                                    string.getClass();
                                    androidx.compose.ui.semantics.y.h(b0Var, string);
                                    if (z22 && z23) {
                                        androidx.compose.ui.semantics.y.e(b0Var, context3.getString(in.swiggy.android.dls.p.increment_button_description), new in.swiggy.android.composer.feature.voiceSearch.ui.f(11, function3));
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            r8.t0(objU26);
                        }
                        z11 = false;
                        r8.s(false);
                        androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.a(qVarThen4, (Function1) objU26), r8, 0);
                    }
                    r8.s(z11);
                    r8.j0(-1971500961);
                    if (gVar7.f43955d != null || i11 <= 0) {
                        in.swiggy.android.dls.addbutton.g gVar16 = gVar7;
                        i11 = i11;
                        gVar8 = gVar16;
                        z12 = false;
                    } else {
                        androidx.compose.ui.q qVarO2 = n2.o(wVar3.a(nVar5, androidx.compose.ui.b.f6886i), kotlin.jvm.internal.m.j(r8, in.swiggy.android.dls.h.cart_button_touch_target));
                        r8.j0(-1224400529);
                        View view10 = view3;
                        boolean zI9 = r8.i(context) | r8.i(view10) | (i14 == 2048) | r8.i(gVar7);
                        Object objU27 = r8.U();
                        if (zI9 || objU27 == obj3) {
                            in.swiggy.android.dls.addbutton.g gVar17 = gVar7;
                            androidx.compose.animation.core.a aVar5 = new androidx.compose.animation.core.a(context, view10, haptic, gVar17, 20);
                            gVar8 = gVar17;
                            r8.t0(aVar5);
                            objU27 = aVar5;
                        } else {
                            gVar8 = gVar7;
                        }
                        z12 = false;
                        r8.s(false);
                        androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.b(qVarO2, false, (Function1) objU27), r8, 0);
                    }
                    r8.s(z12);
                    r8.s(true);
                    r8.j0(2081281875);
                    if (z20) {
                        if (str3 == null) {
                            str3 = "";
                        }
                        if (!(wVar4 instanceof in.swiggy.android.dls.addbutton.q) || wVar4.equals(in.swiggy.android.dls.addbutton.r.f43982c) || wVar4.equals(in.swiggy.android.dls.addbutton.p.f43980c)) {
                            textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                        } else {
                            textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                        }
                        TextStyleV2 textStyleV3 = textStyleV2;
                        TextColor textColor = gVar8.q;
                        com.google.android.gms.dynamite.f.p0(r8).getClass();
                        androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(nVar5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                        r8.j0(1849434622);
                        objU8 = r8.U();
                        if (objU8 == obj3) {
                            objU8 = new u(2);
                            r8.t0(objU8);
                        }
                        r8.s(false);
                        androidx.compose.ui.q qVarA4 = androidx.compose.ui.semantics.r.a(qVarO3, (Function1) objU8);
                        ?? r26 = r8;
                        i12 = -1746271574;
                        com.facebook.internal.x.g(str3, textStyleV3, textColor, qVarA4, 0, null, 0, false, null, false, null, null, null, r26, 0, 0, 8176);
                        r13 = r26;
                    } else {
                        r13 = r8;
                        i12 = -1746271574;
                    }
                    r13.s(false);
                    r13.s(true);
                    Boolean bool = (Boolean) h1Var2.getValue();
                    bool.getClass();
                    Integer numValueOf = Integer.valueOf(i11);
                    r13.j0(i12);
                    if (r15 == 32) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objU5 = r13.U();
                    if (!z13 || objU5 == obj3) {
                        dVar = null;
                        objU5 = new AddItemButtonV2Kt$AddItemButtonV2Impl$3$1(i11, h1Var2, rVar2, null);
                        r13.t0(objU5);
                    } else {
                        dVar = null;
                    }
                    r13.v();
                    androidx.compose.runtime.j.i(bool, numValueOf, (Function2) objU5, r13);
                    Boolean bool2 = (Boolean) h1Var3.getValue();
                    bool2.getClass();
                    Integer numValueOf2 = Integer.valueOf(i11);
                    r13.j0(i12);
                    if (r15 == 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objU6 = r13.U();
                    if (z14 || objU6 == obj3) {
                        objU6 = new AddItemButtonV2Kt$AddItemButtonV2Impl$4$1(i11, h1Var3, rVar3, dVar);
                        r13.t0(objU6);
                    }
                    r13.v();
                    androidx.compose.runtime.j.i(bool2, numValueOf2, (Function2) objU6, r13);
                    Integer numValueOf3 = Integer.valueOf(i11);
                    r13.j0(-1224400529);
                    h1Var6 = h1Var5;
                    boolean zI10 = r13.i(gVar8) | r13.g(h1Var6) | r13.g(h1Var4);
                    if (i15 == 32) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    zG = zI10 | z15 | r13.g(h1Var9);
                    objU7 = r13.U();
                    if (zG || objU7 == obj3) {
                        AddItemButtonV2Kt$AddItemButtonV2Impl$5$1 addItemButtonV2Kt$AddItemButtonV2Impl$5$1 = new AddItemButtonV2Kt$AddItemButtonV2Impl$5$1(gVar8, i2, h1Var4, h1Var9, h1Var6, null);
                        r13.t0(addItemButtonV2Kt$AddItemButtonV2Impl$5$1);
                        objU7 = addItemButtonV2Kt$AddItemButtonV2Impl$5$1;
                    }
                    r13.v();
                    androidx.compose.runtime.j.i(numValueOf3, aVar2, (Function2) objU7, r13);
                    r14 = r13;
                }
                androidx.compose.ui.q qVarThen5 = qVarE.then(qVarD2);
                if (d0Var instanceof c0) {
                    qVarF = androidx.compose.foundation.p.g(qVarD, 1.0f, ((c0) d0Var).f44102a, fVarB);
                } else {
                    if (d0Var instanceof d0) {
                        qVarF = androidx.compose.foundation.p.f(qVarD, 1.0f, ((d0) d0Var).f44104a, fVarB);
                    } else if (d0Var.equals(e0Var)) {
                        qVar2 = qVarD;
                    } else {
                        z4 = false;
                        androidx.work.impl.model.p.j();
                        qVarThen = null;
                        androidx.compose.ui.q qVarA5 = androidx.compose.ui.draw.n.a(qVarJ.then(qVarThen), fVarB);
                        z0 z0VarD3 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z4);
                        iHashCode2 = Long.hashCode(r15.T);
                        androidx.compose.runtime.internal.k kVarM5 = r15.m();
                        androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(r15, qVarA5);
                        r15.n0();
                        if (r15.S) {
                            r15.l(function7);
                        } else {
                            r15.w0();
                        }
                        androidx.compose.runtime.j.r(r15, z0VarD3, function8);
                        androidx.compose.runtime.j.r(r15, kVarM5, function9);
                        if (r15.S) {
                            function2 = function10;
                            defpackage.w.A(iHashCode2, r15, iHashCode2, function2);
                        } else {
                            function2 = function10;
                            defpackage.w.A(iHashCode2, r15, iHashCode2, function2);
                        }
                        Function2 function13 = function11;
                        androidx.compose.runtime.j.r(r15, qVarD7, function13);
                        androidx.compose.ui.q qVarM2 = androidx.compose.foundation.layout.k.m(m(gVar9, wVar6, r15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.f3607c);
                        i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, r15, 48);
                        iHashCode3 = Long.hashCode(r15.T);
                        androidx.compose.runtime.internal.k kVarM6 = r15.m();
                        androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(r15, qVarM2);
                        r15.n0();
                        if (r15.S) {
                            r15.l(function7);
                        } else {
                            r15.w0();
                        }
                        androidx.compose.runtime.j.r(r15, i2VarA2, function8);
                        androidx.compose.runtime.j.r(r15, kVarM6, function9);
                        if (r15.S) {
                            defpackage.w.A(iHashCode3, r15, iHashCode3, function2);
                        } else {
                            defpackage.w.A(iHashCode3, r15, iHashCode3, function2);
                        }
                        androidx.compose.runtime.j.r(r15, qVarD8, function13);
                        androidx.compose.ui.q qVarB5 = androidx.compose.ui.draw.n.b(nVar);
                        r15.j0(-513135044);
                        if (z19) {
                            r6 = 0;
                            f0VarO = androidx.compose.animation.c0.g(androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, null, 6), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, com.facebook.appevents.cloudbridge.c.e(1.0f, 0.5f));
                        } else {
                            r6 = 0;
                            w1 w1VarI3 = androidx.compose.animation.core.c.i(100, 0, null, 6);
                            r15.j0(1849434622);
                            objU2 = r15.U();
                            if (objU2 == obj3) {
                                objU2 = new in.swiggy.android.dish.dishviewmodels.f0(25);
                                r15.t0(objU2);
                            }
                            r15.s(false);
                            f0VarO = androidx.compose.animation.c0.o(w1VarI3, (Function1) objU2);
                        }
                        r15.s(r6);
                        r15.j0(-513123316);
                        if (z19) {
                            g0VarR = androidx.compose.animation.g0.b;
                            i7 = 6;
                        } else {
                            i7 = 6;
                            w1 w1VarI4 = androidx.compose.animation.core.c.i(100, r6, null, 6);
                            r15.j0(1849434622);
                            objU3 = r15.U();
                            if (objU3 == obj3) {
                                objU3 = new in.swiggy.android.dish.dishviewmodels.f0(26);
                                r15.t0(objU3);
                            }
                            r15.s(r6);
                            g0VarR = androidx.compose.animation.c0.r(w1VarI4, (Function1) objU3);
                        }
                        r15.s(r6);
                        androidx.compose.runtime.internal.f fVarD2 = androidx.compose.runtime.internal.g.d(27794693, new y(gVar9, wVar6, i2, true), r15);
                        int i19 = i7;
                        z5 = z18;
                        androidx.compose.animation.o.e(z5, qVarB5, f0VarO, g0VarR, null, fVarD2, r15, 1573254, 16);
                        n1.a(r15, j2.a(nVar, 1.0f));
                        r15.s(true);
                        if (i2 < 9999) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        boolean z24 = !z19;
                        if (i2 == 0) {
                            AddItemButtonV2Variant addItemButtonV2Variant4 = gVar9.f43961j;
                            i8 = addItemButtonV2Variant4 != null ? b0.b[addItemButtonV2Variant4.ordinal()] : -1;
                            if (i8 != 1) {
                                iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                            } else {
                                iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                            }
                        } else {
                            AddItemButtonV2Variant addItemButtonV2Variant5 = gVar9.f43961j;
                            i8 = addItemButtonV2Variant5 != null ? b0.b[addItemButtonV2Variant5.ordinal()] : -1;
                            if (i8 != 1) {
                                iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                            } else {
                                iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                            }
                        }
                        androidx.compose.ui.graphics.a0 a0VarN2 = n(gVar9, i2, true, r15);
                        if (z5) {
                            f4 = 1.0f;
                        } else {
                            f4 = 1.0f;
                        }
                        r15.j0(2087696966);
                        if (z19) {
                            gVar3 = gVar2;
                            wVar3 = wVar2;
                            gVar4 = gVar10;
                            qVarO = androidx.compose.foundation.layout.k.o(wVar3.a(nVar, gVar4), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, m(gVar9, wVar6, r15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                        } else {
                            gVar3 = gVar2;
                            wVar3 = wVar2;
                            gVar4 = gVar10;
                            qVarO = androidx.compose.foundation.layout.k.o(wVar3.a(nVar, gVar4), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, m(gVar9, wVar6, r15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                        }
                        r15.s(false);
                        i(z6, z24, iIntValue, a0VarN2, f4, qVarO, r15, 0);
                        if (num2 == null) {
                            gVar5 = gVar3;
                            h1Var3 = h1Var7;
                            function0 = function6;
                            view3 = view9;
                            h1Var4 = h1Var14;
                            aVar = aVar4;
                            nVar3 = nVar;
                            if (z19) {
                                r15.j0(294730985);
                                gVar6 = gVar4;
                                function1 = function4;
                                k(z5, i2, gVar, wVar6, wVar3.b(nVar3), r15, i15 | (i5 & 896) | (i13 & 57344));
                                wVar4 = wVar6;
                                r15.s(false);
                                gVar7 = gVar;
                                r0 = r15;
                            } else {
                                gVar6 = gVar4;
                                function1 = function4;
                                wVar4 = wVar6;
                                if (wVar4 instanceof in.swiggy.android.dls.addbutton.v) {
                                    gVar7 = gVar;
                                    ?? r3 = r15;
                                    r3.j0(295286753);
                                    r3.s(false);
                                    r0 = r3;
                                } else {
                                    gVar7 = gVar;
                                    ?? r4 = r15;
                                    r4.j0(295286753);
                                    r4.s(false);
                                    r0 = r4;
                                }
                            }
                        } else {
                            gVar5 = gVar3;
                            h1Var3 = h1Var7;
                            function0 = function6;
                            view3 = view9;
                            h1Var4 = h1Var14;
                            aVar = aVar4;
                            nVar3 = nVar;
                            if (z19) {
                                r15.j0(294730985);
                                gVar6 = gVar4;
                                function1 = function4;
                                k(z5, i2, gVar, wVar6, wVar3.b(nVar3), r15, i15 | (i5 & 896) | (i13 & 57344));
                                wVar4 = wVar6;
                                r15.s(false);
                                gVar7 = gVar;
                                r0 = r15;
                            } else {
                                gVar6 = gVar4;
                                function1 = function4;
                                wVar4 = wVar6;
                                if (wVar4 instanceof in.swiggy.android.dls.addbutton.v) {
                                    gVar7 = gVar;
                                    ?? r5 = r15;
                                    r5.j0(295286753);
                                    r5.s(false);
                                    r0 = r5;
                                } else {
                                    gVar7 = gVar;
                                    ?? r7 = r15;
                                    r7.j0(295286753);
                                    r7.s(false);
                                    r0 = r7;
                                }
                            }
                        }
                        r0.j0(2087735891);
                        if (aVar != null) {
                            androidx.compose.ui.q qVarB6 = wVar3.b(nVar3);
                            r0.j0(5004770);
                            h1Var5 = r36;
                            zG3 = r0.g(h1Var5);
                            objU12 = r0.U();
                            if (zG3) {
                                objU12 = new androidx.compose.foundation.lazy.o(23, h1Var5);
                                r0.t0(objU12);
                            } else {
                                objU12 = new androidx.compose.foundation.lazy.o(23, h1Var5);
                                r0.t0(objU12);
                            }
                            z7 = false;
                            r0.s(false);
                            a(aVar, qVarB6, (Function0) objU12, r0, 0);
                        } else {
                            h1Var5 = r36;
                            z7 = false;
                        }
                        r0.s(z7);
                        r0.s(true);
                        r0.j0(-1971601136);
                        if (i2 > 0) {
                            androidx.compose.ui.q qVarC2 = n2.c(n2.s(wVar3.a(nVar3, androidx.compose.ui.b.f6881d), fJ2), 1.0f);
                            rVar2 = rVar;
                            androidx.compose.ui.q qVarL3 = com.facebook.appevents.codeless.i.L(androidx.compose.foundation.p.n(androidx.compose.ui.focus.t.c(qVarC2, rVar2), z7, 3), 2.0f);
                            r0.j0(5004770);
                            zI2 = r0.i(context2);
                            objU9 = r0.U();
                            if (zI2) {
                                objU9 = new d(context2, 4);
                                r0.t0(objU9);
                            } else {
                                objU9 = new d(context2, 4);
                                r0.t0(objU9);
                            }
                            r0.s(false);
                            androidx.compose.ui.q qVarB7 = androidx.compose.ui.semantics.r.b(qVarL3, false, (Function1) objU9);
                            r0.j0(-1971587775);
                            r0.j0(5004770);
                            zG2 = r0.g(function0);
                            objU10 = r0.U();
                            if (zG2) {
                                objU10 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(8, function0);
                                r0.t0(objU10);
                            } else {
                                objU10 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(8, function0);
                                r0.t0(objU10);
                            }
                            r0.s(false);
                            androidx.compose.ui.n nVar10 = nVar3;
                            androidx.compose.ui.q qVarI4 = androidx.compose.foundation.p.i(nVar10, lVar2, null, false, null, null, (Function0) objU10, 28);
                            nVar4 = nVar10;
                            r0.s(false);
                            androidx.compose.ui.q qVarThen6 = qVarB7.then(qVarI4);
                            r0.j0(-1746271574);
                            zI3 = r0.i(context2) | r0.h(true) | r0.g(function0);
                            objU11 = r0.U();
                            if (zI3) {
                                objU11 = new androidx.compose.foundation.pager.s((Object) context2, true, (Object) function0, 3);
                                r0.t0(objU11);
                            } else {
                                objU11 = new androidx.compose.foundation.pager.s((Object) context2, true, (Object) function0, 3);
                                r0.t0(objU11);
                            }
                            z7 = false;
                            r0.s(false);
                            androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.a(qVarThen6, (Function1) objU11), r0, 0);
                        } else {
                            wVar4 = wVar4;
                            nVar4 = nVar3;
                            rVar2 = rVar;
                        }
                        r0.s(z7);
                        androidx.compose.ui.q qVarN3 = androidx.compose.foundation.p.n(androidx.compose.ui.focus.t.c(wVar3.b(wVar3.a(nVar4, gVar5)), rVar3), z7, 3);
                        r0.j0(-1971561423);
                        if (i2 == 0) {
                            nVar5 = nVar4;
                            i9 = 5004770;
                            z8 = false;
                            qVarI = nVar5;
                        } else {
                            nVar5 = nVar4;
                            i9 = 5004770;
                            z8 = false;
                            qVarI = nVar5;
                        }
                        r0.s(z8);
                        androidx.compose.ui.q qVarThen7 = qVarN3.then(qVarI);
                        r0.j0(-1224400529);
                        if ((i13 & 458752) == 131072) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (i15 == 32) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        zI = z9 | z10 | r0.i(context2) | r0.g(function1);
                        objU4 = r0.U();
                        if (zI) {
                            i10 = i9;
                            context = context2;
                            ?? r10 = r0;
                            androidx.compose.material.g gVar18 = new androidx.compose.material.g(str, i2, context, function1, 2);
                            i11 = i2;
                            r10.t0(gVar18);
                            objU4 = gVar18;
                            r8 = r10;
                        } else {
                            i10 = i9;
                            context = context2;
                            ?? r11 = r0;
                            androidx.compose.material.g gVar19 = new androidx.compose.material.g(str, i2, context, function1, 2);
                            i11 = i2;
                            r11.t0(gVar19);
                            objU4 = gVar19;
                            r8 = r11;
                        }
                        r8.s(false);
                        androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.a(qVarThen7, (Function1) objU4), r8, 0);
                        r8.j0(-1971535885);
                        if (1 <= i11) {
                            z11 = false;
                        } else {
                            z11 = false;
                        }
                        r8.s(z11);
                        r8.j0(-1971500961);
                        if (gVar7.f43955d != null) {
                            in.swiggy.android.dls.addbutton.g gVar110 = gVar7;
                            i11 = i11;
                            gVar8 = gVar110;
                            z12 = false;
                        } else {
                            in.swiggy.android.dls.addbutton.g gVar111 = gVar7;
                            i11 = i11;
                            gVar8 = gVar111;
                            z12 = false;
                        }
                        r8.s(z12);
                        r8.s(true);
                        r8.j0(2081281875);
                        if (z20) {
                            if (str3 == null) {
                                str3 = "";
                            }
                            if (wVar4 instanceof in.swiggy.android.dls.addbutton.q) {
                                textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                            } else {
                                textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                            }
                            TextStyleV2 textStyleV4 = textStyleV2;
                            TextColor textColor2 = gVar8.q;
                            com.google.android.gms.dynamite.f.p0(r8).getClass();
                            androidx.compose.ui.q qVarO4 = androidx.compose.foundation.layout.k.o(nVar5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                            r8.j0(1849434622);
                            objU8 = r8.U();
                            if (objU8 == obj3) {
                                objU8 = new u(2);
                                r8.t0(objU8);
                            }
                            r8.s(false);
                            androidx.compose.ui.q qVarA6 = androidx.compose.ui.semantics.r.a(qVarO4, (Function1) objU8);
                            ?? r27 = r8;
                            i12 = -1746271574;
                            com.facebook.internal.x.g(str3, textStyleV4, textColor2, qVarA6, 0, null, 0, false, null, false, null, null, null, r27, 0, 0, 8176);
                            r13 = r27;
                        } else {
                            r13 = r8;
                            i12 = -1746271574;
                        }
                        r13.s(false);
                        r13.s(true);
                        Boolean bool3 = (Boolean) h1Var2.getValue();
                        bool3.getClass();
                        Integer numValueOf4 = Integer.valueOf(i11);
                        r13.j0(i12);
                        if (r15 == 32) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        objU5 = r13.U();
                        if (z13) {
                            dVar = null;
                            objU5 = new AddItemButtonV2Kt$AddItemButtonV2Impl$3$1(i11, h1Var2, rVar2, null);
                            r13.t0(objU5);
                        } else {
                            dVar = null;
                            objU5 = new AddItemButtonV2Kt$AddItemButtonV2Impl$3$1(i11, h1Var2, rVar2, null);
                            r13.t0(objU5);
                        }
                        r13.v();
                        androidx.compose.runtime.j.i(bool3, numValueOf4, (Function2) objU5, r13);
                        Boolean bool4 = (Boolean) h1Var3.getValue();
                        bool4.getClass();
                        Integer numValueOf5 = Integer.valueOf(i11);
                        r13.j0(i12);
                        if (r15 == 32) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        objU6 = r13.U();
                        if (z14) {
                            objU6 = new AddItemButtonV2Kt$AddItemButtonV2Impl$4$1(i11, h1Var3, rVar3, dVar);
                            r13.t0(objU6);
                        } else {
                            objU6 = new AddItemButtonV2Kt$AddItemButtonV2Impl$4$1(i11, h1Var3, rVar3, dVar);
                            r13.t0(objU6);
                        }
                        r13.v();
                        androidx.compose.runtime.j.i(bool4, numValueOf5, (Function2) objU6, r13);
                        Integer numValueOf6 = Integer.valueOf(i11);
                        r13.j0(-1224400529);
                        h1Var6 = h1Var5;
                        boolean zI11 = r13.i(gVar8) | r13.g(h1Var6) | r13.g(h1Var4);
                        if (i15 == 32) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        zG = zI11 | z15 | r13.g(h1Var9);
                        objU7 = r13.U();
                        if (zG) {
                            AddItemButtonV2Kt$AddItemButtonV2Impl$5$1 addItemButtonV2Kt$AddItemButtonV2Impl$5$2 = new AddItemButtonV2Kt$AddItemButtonV2Impl$5$1(gVar8, i2, h1Var4, h1Var9, h1Var6, null);
                            r13.t0(addItemButtonV2Kt$AddItemButtonV2Impl$5$2);
                            objU7 = addItemButtonV2Kt$AddItemButtonV2Impl$5$2;
                        } else {
                            AddItemButtonV2Kt$AddItemButtonV2Impl$5$1 addItemButtonV2Kt$AddItemButtonV2Impl$5$3 = new AddItemButtonV2Kt$AddItemButtonV2Impl$5$1(gVar8, i2, h1Var4, h1Var9, h1Var6, null);
                            r13.t0(addItemButtonV2Kt$AddItemButtonV2Impl$5$3);
                            objU7 = addItemButtonV2Kt$AddItemButtonV2Impl$5$3;
                        }
                        r13.v();
                        androidx.compose.runtime.j.i(numValueOf6, aVar2, (Function2) objU7, r13);
                        r14 = r13;
                    }
                    androidx.compose.ui.q qVarThen8 = qVarThen5.then(qVar2);
                    if (zBooleanValue) {
                        r15.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar17 = (in.swiggy.android.dls.compose.theme.w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                        z4 = false;
                        r15.s(false);
                        qVarD = androidx.compose.foundation.p.d(qVarD, wVar17.j0(), fVarB);
                    } else {
                        z4 = false;
                    }
                    qVarThen = qVarThen8.then(qVarD);
                    r15.s(z4);
                    androidx.compose.ui.q qVarA7 = androidx.compose.ui.draw.n.a(qVarJ.then(qVarThen), fVarB);
                    z0 z0VarD4 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z4);
                    iHashCode2 = Long.hashCode(r15.T);
                    androidx.compose.runtime.internal.k kVarM7 = r15.m();
                    androidx.compose.ui.q qVarD9 = androidx.compose.ui.j.d(r15, qVarA7);
                    r15.n0();
                    if (r15.S) {
                        r15.l(function7);
                    } else {
                        r15.w0();
                    }
                    androidx.compose.runtime.j.r(r15, z0VarD4, function8);
                    androidx.compose.runtime.j.r(r15, kVarM7, function9);
                    if (r15.S) {
                        function2 = function10;
                        defpackage.w.A(iHashCode2, r15, iHashCode2, function2);
                    } else {
                        function2 = function10;
                        defpackage.w.A(iHashCode2, r15, iHashCode2, function2);
                    }
                    Function2 function14 = function11;
                    androidx.compose.runtime.j.r(r15, qVarD9, function14);
                    androidx.compose.ui.q qVarM3 = androidx.compose.foundation.layout.k.m(m(gVar9, wVar6, r15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.f3607c);
                    i2 i2VarA3 = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, r15, 48);
                    iHashCode3 = Long.hashCode(r15.T);
                    androidx.compose.runtime.internal.k kVarM8 = r15.m();
                    androidx.compose.ui.q qVarD10 = androidx.compose.ui.j.d(r15, qVarM3);
                    r15.n0();
                    if (r15.S) {
                        r15.l(function7);
                    } else {
                        r15.w0();
                    }
                    androidx.compose.runtime.j.r(r15, i2VarA3, function8);
                    androidx.compose.runtime.j.r(r15, kVarM8, function9);
                    if (r15.S) {
                        defpackage.w.A(iHashCode3, r15, iHashCode3, function2);
                    } else {
                        defpackage.w.A(iHashCode3, r15, iHashCode3, function2);
                    }
                    androidx.compose.runtime.j.r(r15, qVarD10, function14);
                    androidx.compose.ui.q qVarB8 = androidx.compose.ui.draw.n.b(nVar);
                    r15.j0(-513135044);
                    if (z19) {
                        r6 = 0;
                        f0VarO = androidx.compose.animation.c0.g(androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, null, 6), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, com.facebook.appevents.cloudbridge.c.e(1.0f, 0.5f));
                    } else {
                        r6 = 0;
                        w1 w1VarI5 = androidx.compose.animation.core.c.i(100, 0, null, 6);
                        r15.j0(1849434622);
                        objU2 = r15.U();
                        if (objU2 == obj3) {
                            objU2 = new in.swiggy.android.dish.dishviewmodels.f0(25);
                            r15.t0(objU2);
                        }
                        r15.s(false);
                        f0VarO = androidx.compose.animation.c0.o(w1VarI5, (Function1) objU2);
                    }
                    r15.s(r6);
                    r15.j0(-513123316);
                    if (z19) {
                        g0VarR = androidx.compose.animation.g0.b;
                        i7 = 6;
                    } else {
                        i7 = 6;
                        w1 w1VarI6 = androidx.compose.animation.core.c.i(100, r6, null, 6);
                        r15.j0(1849434622);
                        objU3 = r15.U();
                        if (objU3 == obj3) {
                            objU3 = new in.swiggy.android.dish.dishviewmodels.f0(26);
                            r15.t0(objU3);
                        }
                        r15.s(r6);
                        g0VarR = androidx.compose.animation.c0.r(w1VarI6, (Function1) objU3);
                    }
                    r15.s(r6);
                    androidx.compose.runtime.internal.f fVarD3 = androidx.compose.runtime.internal.g.d(27794693, new y(gVar9, wVar6, i2, true), r15);
                    int i110 = i7;
                    z5 = z18;
                    androidx.compose.animation.o.e(z5, qVarB8, f0VarO, g0VarR, null, fVarD3, r15, 1573254, 16);
                    n1.a(r15, j2.a(nVar, 1.0f));
                    r15.s(true);
                    if (i2 < 9999) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    boolean z25 = !z19;
                    if (i2 == 0) {
                        AddItemButtonV2Variant addItemButtonV2Variant6 = gVar9.f43961j;
                        i8 = addItemButtonV2Variant6 != null ? b0.b[addItemButtonV2Variant6.ordinal()] : -1;
                        if (i8 != 1) {
                            iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                        } else {
                            iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                        }
                    } else {
                        AddItemButtonV2Variant addItemButtonV2Variant7 = gVar9.f43961j;
                        i8 = addItemButtonV2Variant7 != null ? b0.b[addItemButtonV2Variant7.ordinal()] : -1;
                        if (i8 != 1) {
                            iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                        } else {
                            iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                        }
                    }
                    androidx.compose.ui.graphics.a0 a0VarN3 = n(gVar9, i2, true, r15);
                    if (z5) {
                        f4 = 1.0f;
                    } else {
                        f4 = 1.0f;
                    }
                    r15.j0(2087696966);
                    if (z19) {
                        gVar3 = gVar2;
                        wVar3 = wVar2;
                        gVar4 = gVar10;
                        qVarO = androidx.compose.foundation.layout.k.o(wVar3.a(nVar, gVar4), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, m(gVar9, wVar6, r15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                    } else {
                        gVar3 = gVar2;
                        wVar3 = wVar2;
                        gVar4 = gVar10;
                        qVarO = androidx.compose.foundation.layout.k.o(wVar3.a(nVar, gVar4), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, m(gVar9, wVar6, r15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                    }
                    r15.s(false);
                    i(z6, z25, iIntValue, a0VarN3, f4, qVarO, r15, 0);
                    if (num2 == null) {
                        gVar5 = gVar3;
                        h1Var3 = h1Var7;
                        function0 = function6;
                        view3 = view9;
                        h1Var4 = h1Var14;
                        aVar = aVar4;
                        nVar3 = nVar;
                        if (z19) {
                            r15.j0(294730985);
                            gVar6 = gVar4;
                            function1 = function4;
                            k(z5, i2, gVar, wVar6, wVar3.b(nVar3), r15, i15 | (i5 & 896) | (i13 & 57344));
                            wVar4 = wVar6;
                            r15.s(false);
                            gVar7 = gVar;
                            r0 = r15;
                        } else {
                            gVar6 = gVar4;
                            function1 = function4;
                            wVar4 = wVar6;
                            if (wVar4 instanceof in.swiggy.android.dls.addbutton.v) {
                                gVar7 = gVar;
                                ?? r12 = r15;
                                r12.j0(295286753);
                                r12.s(false);
                                r0 = r12;
                            } else {
                                gVar7 = gVar;
                                ?? r16 = r15;
                                r16.j0(295286753);
                                r16.s(false);
                                r0 = r16;
                            }
                        }
                    } else {
                        gVar5 = gVar3;
                        h1Var3 = h1Var7;
                        function0 = function6;
                        view3 = view9;
                        h1Var4 = h1Var14;
                        aVar = aVar4;
                        nVar3 = nVar;
                        if (z19) {
                            r15.j0(294730985);
                            gVar6 = gVar4;
                            function1 = function4;
                            k(z5, i2, gVar, wVar6, wVar3.b(nVar3), r15, i15 | (i5 & 896) | (i13 & 57344));
                            wVar4 = wVar6;
                            r15.s(false);
                            gVar7 = gVar;
                            r0 = r15;
                        } else {
                            gVar6 = gVar4;
                            function1 = function4;
                            wVar4 = wVar6;
                            if (wVar4 instanceof in.swiggy.android.dls.addbutton.v) {
                                gVar7 = gVar;
                                ?? r17 = r15;
                                r17.j0(295286753);
                                r17.s(false);
                                r0 = r17;
                            } else {
                                gVar7 = gVar;
                                ?? r18 = r15;
                                r18.j0(295286753);
                                r18.s(false);
                                r0 = r18;
                            }
                        }
                    }
                    r0.j0(2087735891);
                    if (aVar != null) {
                        androidx.compose.ui.q qVarB9 = wVar3.b(nVar3);
                        r0.j0(5004770);
                        h1Var5 = r36;
                        zG3 = r0.g(h1Var5);
                        objU12 = r0.U();
                        if (zG3) {
                            objU12 = new androidx.compose.foundation.lazy.o(23, h1Var5);
                            r0.t0(objU12);
                        } else {
                            objU12 = new androidx.compose.foundation.lazy.o(23, h1Var5);
                            r0.t0(objU12);
                        }
                        z7 = false;
                        r0.s(false);
                        a(aVar, qVarB9, (Function0) objU12, r0, 0);
                    } else {
                        h1Var5 = r36;
                        z7 = false;
                    }
                    r0.s(z7);
                    r0.s(true);
                    r0.j0(-1971601136);
                    if (i2 > 0) {
                        androidx.compose.ui.q qVarC3 = n2.c(n2.s(wVar3.a(nVar3, androidx.compose.ui.b.f6881d), fJ2), 1.0f);
                        rVar2 = rVar;
                        androidx.compose.ui.q qVarL4 = com.facebook.appevents.codeless.i.L(androidx.compose.foundation.p.n(androidx.compose.ui.focus.t.c(qVarC3, rVar2), z7, 3), 2.0f);
                        r0.j0(5004770);
                        zI2 = r0.i(context2);
                        objU9 = r0.U();
                        if (zI2) {
                            objU9 = new d(context2, 4);
                            r0.t0(objU9);
                        } else {
                            objU9 = new d(context2, 4);
                            r0.t0(objU9);
                        }
                        r0.s(false);
                        androidx.compose.ui.q qVarB10 = androidx.compose.ui.semantics.r.b(qVarL4, false, (Function1) objU9);
                        r0.j0(-1971587775);
                        r0.j0(5004770);
                        zG2 = r0.g(function0);
                        objU10 = r0.U();
                        if (zG2) {
                            objU10 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(8, function0);
                            r0.t0(objU10);
                        } else {
                            objU10 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(8, function0);
                            r0.t0(objU10);
                        }
                        r0.s(false);
                        androidx.compose.ui.n nVar11 = nVar3;
                        androidx.compose.ui.q qVarI5 = androidx.compose.foundation.p.i(nVar11, lVar2, null, false, null, null, (Function0) objU10, 28);
                        nVar4 = nVar11;
                        r0.s(false);
                        androidx.compose.ui.q qVarThen9 = qVarB10.then(qVarI5);
                        r0.j0(-1746271574);
                        zI3 = r0.i(context2) | r0.h(true) | r0.g(function0);
                        objU11 = r0.U();
                        if (zI3) {
                            objU11 = new androidx.compose.foundation.pager.s((Object) context2, true, (Object) function0, 3);
                            r0.t0(objU11);
                        } else {
                            objU11 = new androidx.compose.foundation.pager.s((Object) context2, true, (Object) function0, 3);
                            r0.t0(objU11);
                        }
                        z7 = false;
                        r0.s(false);
                        androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.a(qVarThen9, (Function1) objU11), r0, 0);
                    } else {
                        wVar4 = wVar4;
                        nVar4 = nVar3;
                        rVar2 = rVar;
                    }
                    r0.s(z7);
                    androidx.compose.ui.q qVarN4 = androidx.compose.foundation.p.n(androidx.compose.ui.focus.t.c(wVar3.b(wVar3.a(nVar4, gVar5)), rVar3), z7, 3);
                    r0.j0(-1971561423);
                    if (i2 == 0) {
                        nVar5 = nVar4;
                        i9 = 5004770;
                        z8 = false;
                        qVarI = nVar5;
                    } else {
                        nVar5 = nVar4;
                        i9 = 5004770;
                        z8 = false;
                        qVarI = nVar5;
                    }
                    r0.s(z8);
                    androidx.compose.ui.q qVarThen10 = qVarN4.then(qVarI);
                    r0.j0(-1224400529);
                    if ((i13 & 458752) == 131072) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (i15 == 32) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zI = z9 | z10 | r0.i(context2) | r0.g(function1);
                    objU4 = r0.U();
                    if (zI) {
                        i10 = i9;
                        context = context2;
                        ?? r19 = r0;
                        androidx.compose.material.g gVar112 = new androidx.compose.material.g(str, i2, context, function1, 2);
                        i11 = i2;
                        r19.t0(gVar112);
                        objU4 = gVar112;
                        r8 = r19;
                    } else {
                        i10 = i9;
                        context = context2;
                        ?? r110 = r0;
                        androidx.compose.material.g gVar113 = new androidx.compose.material.g(str, i2, context, function1, 2);
                        i11 = i2;
                        r110.t0(gVar113);
                        objU4 = gVar113;
                        r8 = r110;
                    }
                    r8.s(false);
                    androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.a(qVarThen10, (Function1) objU4), r8, 0);
                    r8.j0(-1971535885);
                    if (1 <= i11) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    r8.s(z11);
                    r8.j0(-1971500961);
                    if (gVar7.f43955d != null) {
                        in.swiggy.android.dls.addbutton.g gVar114 = gVar7;
                        i11 = i11;
                        gVar8 = gVar114;
                        z12 = false;
                    } else {
                        in.swiggy.android.dls.addbutton.g gVar115 = gVar7;
                        i11 = i11;
                        gVar8 = gVar115;
                        z12 = false;
                    }
                    r8.s(z12);
                    r8.s(true);
                    r8.j0(2081281875);
                    if (z20) {
                        if (str3 == null) {
                            str3 = "";
                        }
                        if (wVar4 instanceof in.swiggy.android.dls.addbutton.q) {
                            textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                        } else {
                            textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                        }
                        TextStyleV2 textStyleV5 = textStyleV2;
                        TextColor textColor3 = gVar8.q;
                        com.google.android.gms.dynamite.f.p0(r8).getClass();
                        androidx.compose.ui.q qVarO5 = androidx.compose.foundation.layout.k.o(nVar5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                        r8.j0(1849434622);
                        objU8 = r8.U();
                        if (objU8 == obj3) {
                            objU8 = new u(2);
                            r8.t0(objU8);
                        }
                        r8.s(false);
                        androidx.compose.ui.q qVarA8 = androidx.compose.ui.semantics.r.a(qVarO5, (Function1) objU8);
                        ?? r28 = r8;
                        i12 = -1746271574;
                        com.facebook.internal.x.g(str3, textStyleV5, textColor3, qVarA8, 0, null, 0, false, null, false, null, null, null, r28, 0, 0, 8176);
                        r13 = r28;
                    } else {
                        r13 = r8;
                        i12 = -1746271574;
                    }
                    r13.s(false);
                    r13.s(true);
                    Boolean bool5 = (Boolean) h1Var2.getValue();
                    bool5.getClass();
                    Integer numValueOf7 = Integer.valueOf(i11);
                    r13.j0(i12);
                    if (r15 == 32) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objU5 = r13.U();
                    if (z13) {
                        dVar = null;
                        objU5 = new AddItemButtonV2Kt$AddItemButtonV2Impl$3$1(i11, h1Var2, rVar2, null);
                        r13.t0(objU5);
                    } else {
                        dVar = null;
                        objU5 = new AddItemButtonV2Kt$AddItemButtonV2Impl$3$1(i11, h1Var2, rVar2, null);
                        r13.t0(objU5);
                    }
                    r13.v();
                    androidx.compose.runtime.j.i(bool5, numValueOf7, (Function2) objU5, r13);
                    Boolean bool6 = (Boolean) h1Var3.getValue();
                    bool6.getClass();
                    Integer numValueOf8 = Integer.valueOf(i11);
                    r13.j0(i12);
                    if (r15 == 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objU6 = r13.U();
                    if (z14) {
                        objU6 = new AddItemButtonV2Kt$AddItemButtonV2Impl$4$1(i11, h1Var3, rVar3, dVar);
                        r13.t0(objU6);
                    } else {
                        objU6 = new AddItemButtonV2Kt$AddItemButtonV2Impl$4$1(i11, h1Var3, rVar3, dVar);
                        r13.t0(objU6);
                    }
                    r13.v();
                    androidx.compose.runtime.j.i(bool6, numValueOf8, (Function2) objU6, r13);
                    Integer numValueOf9 = Integer.valueOf(i11);
                    r13.j0(-1224400529);
                    h1Var6 = h1Var5;
                    boolean zI12 = r13.i(gVar8) | r13.g(h1Var6) | r13.g(h1Var4);
                    if (i15 == 32) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    zG = zI12 | z15 | r13.g(h1Var9);
                    objU7 = r13.U();
                    if (zG) {
                        AddItemButtonV2Kt$AddItemButtonV2Impl$5$1 addItemButtonV2Kt$AddItemButtonV2Impl$5$4 = new AddItemButtonV2Kt$AddItemButtonV2Impl$5$1(gVar8, i2, h1Var4, h1Var9, h1Var6, null);
                        r13.t0(addItemButtonV2Kt$AddItemButtonV2Impl$5$4);
                        objU7 = addItemButtonV2Kt$AddItemButtonV2Impl$5$4;
                    } else {
                        AddItemButtonV2Kt$AddItemButtonV2Impl$5$1 addItemButtonV2Kt$AddItemButtonV2Impl$5$5 = new AddItemButtonV2Kt$AddItemButtonV2Impl$5$1(gVar8, i2, h1Var4, h1Var9, h1Var6, null);
                        r13.t0(addItemButtonV2Kt$AddItemButtonV2Impl$5$5);
                        objU7 = addItemButtonV2Kt$AddItemButtonV2Impl$5$5;
                    }
                    r13.v();
                    androidx.compose.runtime.j.i(numValueOf9, aVar2, (Function2) objU7, r13);
                    r14 = r13;
                }
                qVar2 = qVarF;
                androidx.compose.ui.q qVarThen11 = qVarThen5.then(qVar2);
                if (zBooleanValue) {
                    r15.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar18 = (in.swiggy.android.dls.compose.theme.w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                    z4 = false;
                    r15.s(false);
                    qVarD = androidx.compose.foundation.p.d(qVarD, wVar18.j0(), fVarB);
                } else {
                    z4 = false;
                }
                qVarThen = qVarThen11.then(qVarD);
                r15.s(z4);
                androidx.compose.ui.q qVarA9 = androidx.compose.ui.draw.n.a(qVarJ.then(qVarThen), fVarB);
                z0 z0VarD5 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z4);
                iHashCode2 = Long.hashCode(r15.T);
                androidx.compose.runtime.internal.k kVarM9 = r15.m();
                androidx.compose.ui.q qVarD11 = androidx.compose.ui.j.d(r15, qVarA9);
                r15.n0();
                if (r15.S) {
                    r15.l(function7);
                } else {
                    r15.w0();
                }
                androidx.compose.runtime.j.r(r15, z0VarD5, function8);
                androidx.compose.runtime.j.r(r15, kVarM9, function9);
                if (r15.S) {
                    function2 = function10;
                    defpackage.w.A(iHashCode2, r15, iHashCode2, function2);
                } else {
                    function2 = function10;
                    defpackage.w.A(iHashCode2, r15, iHashCode2, function2);
                }
                Function2 function15 = function11;
                androidx.compose.runtime.j.r(r15, qVarD11, function15);
                androidx.compose.ui.q qVarM4 = androidx.compose.foundation.layout.k.m(m(gVar9, wVar6, r15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.f3607c);
                i2 i2VarA4 = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, r15, 48);
                iHashCode3 = Long.hashCode(r15.T);
                androidx.compose.runtime.internal.k kVarM10 = r15.m();
                androidx.compose.ui.q qVarD12 = androidx.compose.ui.j.d(r15, qVarM4);
                r15.n0();
                if (r15.S) {
                    r15.l(function7);
                } else {
                    r15.w0();
                }
                androidx.compose.runtime.j.r(r15, i2VarA4, function8);
                androidx.compose.runtime.j.r(r15, kVarM10, function9);
                if (r15.S) {
                    defpackage.w.A(iHashCode3, r15, iHashCode3, function2);
                } else {
                    defpackage.w.A(iHashCode3, r15, iHashCode3, function2);
                }
                androidx.compose.runtime.j.r(r15, qVarD12, function15);
                androidx.compose.ui.q qVarB11 = androidx.compose.ui.draw.n.b(nVar);
                r15.j0(-513135044);
                if (z19) {
                    r6 = 0;
                    f0VarO = androidx.compose.animation.c0.g(androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, null, 6), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, com.facebook.appevents.cloudbridge.c.e(1.0f, 0.5f));
                } else {
                    r6 = 0;
                    w1 w1VarI7 = androidx.compose.animation.core.c.i(100, 0, null, 6);
                    r15.j0(1849434622);
                    objU2 = r15.U();
                    if (objU2 == obj3) {
                        objU2 = new in.swiggy.android.dish.dishviewmodels.f0(25);
                        r15.t0(objU2);
                    }
                    r15.s(false);
                    f0VarO = androidx.compose.animation.c0.o(w1VarI7, (Function1) objU2);
                }
                r15.s(r6);
                r15.j0(-513123316);
                if (z19) {
                    g0VarR = androidx.compose.animation.g0.b;
                    i7 = 6;
                } else {
                    i7 = 6;
                    w1 w1VarI8 = androidx.compose.animation.core.c.i(100, r6, null, 6);
                    r15.j0(1849434622);
                    objU3 = r15.U();
                    if (objU3 == obj3) {
                        objU3 = new in.swiggy.android.dish.dishviewmodels.f0(26);
                        r15.t0(objU3);
                    }
                    r15.s(r6);
                    g0VarR = androidx.compose.animation.c0.r(w1VarI8, (Function1) objU3);
                }
                r15.s(r6);
                androidx.compose.runtime.internal.f fVarD4 = androidx.compose.runtime.internal.g.d(27794693, new y(gVar9, wVar6, i2, true), r15);
                int i111 = i7;
                z5 = z18;
                androidx.compose.animation.o.e(z5, qVarB11, f0VarO, g0VarR, null, fVarD4, r15, 1573254, 16);
                n1.a(r15, j2.a(nVar, 1.0f));
                r15.s(true);
                if (i2 < 9999) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                boolean z26 = !z19;
                if (i2 == 0) {
                    AddItemButtonV2Variant addItemButtonV2Variant8 = gVar9.f43961j;
                    i8 = addItemButtonV2Variant8 != null ? b0.b[addItemButtonV2Variant8.ordinal()] : -1;
                    if (i8 != 1) {
                        iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                    } else {
                        iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                    }
                } else {
                    AddItemButtonV2Variant addItemButtonV2Variant9 = gVar9.f43961j;
                    i8 = addItemButtonV2Variant9 != null ? b0.b[addItemButtonV2Variant9.ordinal()] : -1;
                    if (i8 != 1) {
                        iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                    } else {
                        iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                    }
                }
                androidx.compose.ui.graphics.a0 a0VarN4 = n(gVar9, i2, true, r15);
                if (z5) {
                    f4 = 1.0f;
                } else {
                    f4 = 1.0f;
                }
                r15.j0(2087696966);
                if (z19) {
                    gVar3 = gVar2;
                    wVar3 = wVar2;
                    gVar4 = gVar10;
                    qVarO = androidx.compose.foundation.layout.k.o(wVar3.a(nVar, gVar4), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, m(gVar9, wVar6, r15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                } else {
                    gVar3 = gVar2;
                    wVar3 = wVar2;
                    gVar4 = gVar10;
                    qVarO = androidx.compose.foundation.layout.k.o(wVar3.a(nVar, gVar4), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, m(gVar9, wVar6, r15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                }
                r15.s(false);
                i(z6, z26, iIntValue, a0VarN4, f4, qVarO, r15, 0);
                if (num2 == null) {
                    gVar5 = gVar3;
                    h1Var3 = h1Var7;
                    function0 = function6;
                    view3 = view9;
                    h1Var4 = h1Var14;
                    aVar = aVar4;
                    nVar3 = nVar;
                    if (z19) {
                        r15.j0(294730985);
                        gVar6 = gVar4;
                        function1 = function4;
                        k(z5, i2, gVar, wVar6, wVar3.b(nVar3), r15, i15 | (i5 & 896) | (i13 & 57344));
                        wVar4 = wVar6;
                        r15.s(false);
                        gVar7 = gVar;
                        r0 = r15;
                    } else {
                        gVar6 = gVar4;
                        function1 = function4;
                        wVar4 = wVar6;
                        if (wVar4 instanceof in.swiggy.android.dls.addbutton.v) {
                            gVar7 = gVar;
                            ?? r111 = r15;
                            r111.j0(295286753);
                            r111.s(false);
                            r0 = r111;
                        } else {
                            gVar7 = gVar;
                            ?? r112 = r15;
                            r112.j0(295286753);
                            r112.s(false);
                            r0 = r112;
                        }
                    }
                } else {
                    gVar5 = gVar3;
                    h1Var3 = h1Var7;
                    function0 = function6;
                    view3 = view9;
                    h1Var4 = h1Var14;
                    aVar = aVar4;
                    nVar3 = nVar;
                    if (z19) {
                        r15.j0(294730985);
                        gVar6 = gVar4;
                        function1 = function4;
                        k(z5, i2, gVar, wVar6, wVar3.b(nVar3), r15, i15 | (i5 & 896) | (i13 & 57344));
                        wVar4 = wVar6;
                        r15.s(false);
                        gVar7 = gVar;
                        r0 = r15;
                    } else {
                        gVar6 = gVar4;
                        function1 = function4;
                        wVar4 = wVar6;
                        if (wVar4 instanceof in.swiggy.android.dls.addbutton.v) {
                            gVar7 = gVar;
                            ?? r113 = r15;
                            r113.j0(295286753);
                            r113.s(false);
                            r0 = r113;
                        } else {
                            gVar7 = gVar;
                            ?? r114 = r15;
                            r114.j0(295286753);
                            r114.s(false);
                            r0 = r114;
                        }
                    }
                }
                r0.j0(2087735891);
                if (aVar != null) {
                    androidx.compose.ui.q qVarB12 = wVar3.b(nVar3);
                    r0.j0(5004770);
                    h1Var5 = r36;
                    zG3 = r0.g(h1Var5);
                    objU12 = r0.U();
                    if (zG3) {
                        objU12 = new androidx.compose.foundation.lazy.o(23, h1Var5);
                        r0.t0(objU12);
                    } else {
                        objU12 = new androidx.compose.foundation.lazy.o(23, h1Var5);
                        r0.t0(objU12);
                    }
                    z7 = false;
                    r0.s(false);
                    a(aVar, qVarB12, (Function0) objU12, r0, 0);
                } else {
                    h1Var5 = r36;
                    z7 = false;
                }
                r0.s(z7);
                r0.s(true);
                r0.j0(-1971601136);
                if (i2 > 0) {
                    androidx.compose.ui.q qVarC4 = n2.c(n2.s(wVar3.a(nVar3, androidx.compose.ui.b.f6881d), fJ2), 1.0f);
                    rVar2 = rVar;
                    androidx.compose.ui.q qVarL5 = com.facebook.appevents.codeless.i.L(androidx.compose.foundation.p.n(androidx.compose.ui.focus.t.c(qVarC4, rVar2), z7, 3), 2.0f);
                    r0.j0(5004770);
                    zI2 = r0.i(context2);
                    objU9 = r0.U();
                    if (zI2) {
                        objU9 = new d(context2, 4);
                        r0.t0(objU9);
                    } else {
                        objU9 = new d(context2, 4);
                        r0.t0(objU9);
                    }
                    r0.s(false);
                    androidx.compose.ui.q qVarB13 = androidx.compose.ui.semantics.r.b(qVarL5, false, (Function1) objU9);
                    r0.j0(-1971587775);
                    r0.j0(5004770);
                    zG2 = r0.g(function0);
                    objU10 = r0.U();
                    if (zG2) {
                        objU10 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(8, function0);
                        r0.t0(objU10);
                    } else {
                        objU10 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(8, function0);
                        r0.t0(objU10);
                    }
                    r0.s(false);
                    androidx.compose.ui.n nVar12 = nVar3;
                    androidx.compose.ui.q qVarI6 = androidx.compose.foundation.p.i(nVar12, lVar2, null, false, null, null, (Function0) objU10, 28);
                    nVar4 = nVar12;
                    r0.s(false);
                    androidx.compose.ui.q qVarThen12 = qVarB13.then(qVarI6);
                    r0.j0(-1746271574);
                    zI3 = r0.i(context2) | r0.h(true) | r0.g(function0);
                    objU11 = r0.U();
                    if (zI3) {
                        objU11 = new androidx.compose.foundation.pager.s((Object) context2, true, (Object) function0, 3);
                        r0.t0(objU11);
                    } else {
                        objU11 = new androidx.compose.foundation.pager.s((Object) context2, true, (Object) function0, 3);
                        r0.t0(objU11);
                    }
                    z7 = false;
                    r0.s(false);
                    androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.a(qVarThen12, (Function1) objU11), r0, 0);
                } else {
                    wVar4 = wVar4;
                    nVar4 = nVar3;
                    rVar2 = rVar;
                }
                r0.s(z7);
                androidx.compose.ui.q qVarN5 = androidx.compose.foundation.p.n(androidx.compose.ui.focus.t.c(wVar3.b(wVar3.a(nVar4, gVar5)), rVar3), z7, 3);
                r0.j0(-1971561423);
                if (i2 == 0) {
                    nVar5 = nVar4;
                    i9 = 5004770;
                    z8 = false;
                    qVarI = nVar5;
                } else {
                    nVar5 = nVar4;
                    i9 = 5004770;
                    z8 = false;
                    qVarI = nVar5;
                }
                r0.s(z8);
                androidx.compose.ui.q qVarThen13 = qVarN5.then(qVarI);
                r0.j0(-1224400529);
                if ((i13 & 458752) == 131072) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (i15 == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zI = z9 | z10 | r0.i(context2) | r0.g(function1);
                objU4 = r0.U();
                if (zI) {
                    i10 = i9;
                    context = context2;
                    ?? r115 = r0;
                    androidx.compose.material.g gVar116 = new androidx.compose.material.g(str, i2, context, function1, 2);
                    i11 = i2;
                    r115.t0(gVar116);
                    objU4 = gVar116;
                    r8 = r115;
                } else {
                    i10 = i9;
                    context = context2;
                    ?? r116 = r0;
                    androidx.compose.material.g gVar117 = new androidx.compose.material.g(str, i2, context, function1, 2);
                    i11 = i2;
                    r116.t0(gVar117);
                    objU4 = gVar117;
                    r8 = r116;
                }
                r8.s(false);
                androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.a(qVarThen13, (Function1) objU4), r8, 0);
                r8.j0(-1971535885);
                if (1 <= i11) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                r8.s(z11);
                r8.j0(-1971500961);
                if (gVar7.f43955d != null) {
                    in.swiggy.android.dls.addbutton.g gVar118 = gVar7;
                    i11 = i11;
                    gVar8 = gVar118;
                    z12 = false;
                } else {
                    in.swiggy.android.dls.addbutton.g gVar119 = gVar7;
                    i11 = i11;
                    gVar8 = gVar119;
                    z12 = false;
                }
                r8.s(z12);
                r8.s(true);
                r8.j0(2081281875);
                if (z20) {
                    if (str3 == null) {
                        str3 = "";
                    }
                    if (wVar4 instanceof in.swiggy.android.dls.addbutton.q) {
                        textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                    } else {
                        textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                    }
                    TextStyleV2 textStyleV6 = textStyleV2;
                    TextColor textColor4 = gVar8.q;
                    com.google.android.gms.dynamite.f.p0(r8).getClass();
                    androidx.compose.ui.q qVarO6 = androidx.compose.foundation.layout.k.o(nVar5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    r8.j0(1849434622);
                    objU8 = r8.U();
                    if (objU8 == obj3) {
                        objU8 = new u(2);
                        r8.t0(objU8);
                    }
                    r8.s(false);
                    androidx.compose.ui.q qVarA10 = androidx.compose.ui.semantics.r.a(qVarO6, (Function1) objU8);
                    ?? r29 = r8;
                    i12 = -1746271574;
                    com.facebook.internal.x.g(str3, textStyleV6, textColor4, qVarA10, 0, null, 0, false, null, false, null, null, null, r29, 0, 0, 8176);
                    r13 = r29;
                } else {
                    r13 = r8;
                    i12 = -1746271574;
                }
                r13.s(false);
                r13.s(true);
                Boolean bool7 = (Boolean) h1Var2.getValue();
                bool7.getClass();
                Integer numValueOf10 = Integer.valueOf(i11);
                r13.j0(i12);
                if (r15 == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objU5 = r13.U();
                if (z13) {
                    dVar = null;
                    objU5 = new AddItemButtonV2Kt$AddItemButtonV2Impl$3$1(i11, h1Var2, rVar2, null);
                    r13.t0(objU5);
                } else {
                    dVar = null;
                    objU5 = new AddItemButtonV2Kt$AddItemButtonV2Impl$3$1(i11, h1Var2, rVar2, null);
                    r13.t0(objU5);
                }
                r13.v();
                androidx.compose.runtime.j.i(bool7, numValueOf10, (Function2) objU5, r13);
                Boolean bool8 = (Boolean) h1Var3.getValue();
                bool8.getClass();
                Integer numValueOf11 = Integer.valueOf(i11);
                r13.j0(i12);
                if (r15 == 32) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objU6 = r13.U();
                if (z14) {
                    objU6 = new AddItemButtonV2Kt$AddItemButtonV2Impl$4$1(i11, h1Var3, rVar3, dVar);
                    r13.t0(objU6);
                } else {
                    objU6 = new AddItemButtonV2Kt$AddItemButtonV2Impl$4$1(i11, h1Var3, rVar3, dVar);
                    r13.t0(objU6);
                }
                r13.v();
                androidx.compose.runtime.j.i(bool8, numValueOf11, (Function2) objU6, r13);
                Integer numValueOf12 = Integer.valueOf(i11);
                r13.j0(-1224400529);
                h1Var6 = h1Var5;
                boolean zI13 = r13.i(gVar8) | r13.g(h1Var6) | r13.g(h1Var4);
                if (i15 == 32) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                zG = zI13 | z15 | r13.g(h1Var9);
                objU7 = r13.U();
                if (zG) {
                    AddItemButtonV2Kt$AddItemButtonV2Impl$5$1 addItemButtonV2Kt$AddItemButtonV2Impl$5$6 = new AddItemButtonV2Kt$AddItemButtonV2Impl$5$1(gVar8, i2, h1Var4, h1Var9, h1Var6, null);
                    r13.t0(addItemButtonV2Kt$AddItemButtonV2Impl$5$6);
                    objU7 = addItemButtonV2Kt$AddItemButtonV2Impl$5$6;
                } else {
                    AddItemButtonV2Kt$AddItemButtonV2Impl$5$1 addItemButtonV2Kt$AddItemButtonV2Impl$5$7 = new AddItemButtonV2Kt$AddItemButtonV2Impl$5$1(gVar8, i2, h1Var4, h1Var9, h1Var6, null);
                    r13.t0(addItemButtonV2Kt$AddItemButtonV2Impl$5$7);
                    objU7 = addItemButtonV2Kt$AddItemButtonV2Impl$5$7;
                }
                r13.v();
                androidx.compose.runtime.j.i(numValueOf12, aVar2, (Function2) objU7, r13);
                r14 = r13;
            }
            defpackage.w.A(iHashCode4, r15, iHashCode4, function10);
            Function2 function16 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(r15, qVarD3, function16);
            z = wVar6 instanceof in.swiggy.android.dls.addbutton.p;
            nVar = androidx.compose.ui.n.b;
            if (z) {
                qVarS = n2.e(nVar, 1.0f);
            } else {
                qVarS = n2.s(nVar, fJ);
            }
            androidx.compose.ui.q qVarG3 = n2.g(qVarS, r25);
            gVar2 = androidx.compose.ui.b.f6882e;
            z0 z0VarD6 = androidx.compose.foundation.layout.r.d(gVar2, false);
            iHashCode = Long.hashCode(r15.T);
            androidx.compose.runtime.internal.k kVarM11 = r15.m();
            androidx.compose.ui.q qVarD13 = androidx.compose.ui.j.d(r15, qVarG3);
            r15.n0();
            if (r15.S) {
                r15.l(function7);
            } else {
                r15.w0();
            }
            androidx.compose.runtime.j.r(r15, z0VarD6, function8);
            androidx.compose.runtime.j.r(r15, kVarM11, function9);
            if (r15.S) {
                defpackage.w.A(iHashCode, r15, iHashCode, function10);
            } else {
                defpackage.w.A(iHashCode, r15, iHashCode, function10);
            }
            androidx.compose.runtime.j.r(r15, qVarD13, function16);
            wVar2 = androidx.compose.foundation.layout.w.f3660a;
            androidx.compose.ui.q qVarA11 = wVar2.a(nVar, gVar2);
            if (z) {
                qVarS2 = n2.e(nVar, 1.0f);
            } else {
                qVarS2 = n2.s(nVar, fJ);
            }
            androidx.compose.ui.q qVarG4 = n2.g(qVarA11.then(qVarS2), fJ2);
            r15.j0(1849434622);
            objU = r15.U();
            if (objU == obj3) {
                objU = new in.swiggy.android.dish.dishviewmodels.f0(24);
                r15.t0(objU);
            }
            r15.s(false);
            androidx.compose.ui.q qVarJ2 = androidx.compose.animation.o.j(androidx.compose.ui.semantics.r.a(qVarG4, (Function1) objU), androidx.compose.animation.core.c.i(100, 0, null, 6), 2);
            zBooleanValue = ((Boolean) h1VarB.getValue()).booleanValue();
            i5 = i13 << 6;
            r15.j0(964690647);
            r15.j0(767049667);
            r15.j0(-1599641489);
            zP = p(gVar9);
            addItemButtonV2Variant = gVar9.f43961j;
            if (zP) {
                r15.s(false);
                if (addItemButtonV2Variant == null) {
                    i6 = -1;
                } else {
                    i6 = b0.b[addItemButtonV2Variant.ordinal()];
                }
                if (i6 != 1) {
                    z2 = false;
                    r15.j0(-1599632304);
                    r15.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar19 = (in.swiggy.android.dls.compose.theme.w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                    r15.s(false);
                    g0Var = new g0(wVar19.c1());
                    r15.s(false);
                    g0Var2 = g0Var;
                } else {
                    z2 = false;
                    r15.j0(-1599632304);
                    r15.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar110 = (in.swiggy.android.dls.compose.theme.w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                    r15.s(false);
                    g0Var = new g0(wVar110.c1());
                    r15.s(false);
                    g0Var2 = g0Var;
                }
                r15.s(z2);
            } else {
                r15.s(false);
                if (addItemButtonV2Variant == null) {
                    i6 = -1;
                } else {
                    i6 = b0.b[addItemButtonV2Variant.ordinal()];
                }
                if (i6 != 1) {
                    z2 = false;
                    r15.j0(-1599632304);
                    r15.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar111 = (in.swiggy.android.dls.compose.theme.w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                    r15.s(false);
                    g0Var = new g0(wVar111.c1());
                    r15.s(false);
                    g0Var2 = g0Var;
                } else {
                    z2 = false;
                    r15.j0(-1599632304);
                    r15.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar112 = (in.swiggy.android.dls.compose.theme.w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                    r15.s(false);
                    g0Var = new g0(wVar112.c1());
                    r15.s(false);
                    g0Var2 = g0Var;
                }
                r15.s(z2);
            }
            r15.j0(38454254);
            addItemButtonV2Variant2 = AddItemButtonV2Variant.NO_STROKE;
            e0Var = e0.f44110a;
            if (addItemButtonV2Variant != addItemButtonV2Variant2) {
                z3 = false;
                r15.s(false);
                d0Var = e0Var;
            } else {
                z3 = false;
                r15.s(false);
                d0Var = e0Var;
            }
            r15.j0(-645214377);
            if (p(gVar9)) {
                r15.j0(1043118094);
                in.swiggy.android.dls.compose.theme.d0 d0Var4 = (in.swiggy.android.dls.compose.theme.d0) r15.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                r15.s(z3);
                d0Var4.getClass();
                f3 = 4.0f;
            } else {
                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            r15.s(z3);
            iB = androidx.compose.ui.unit.g.b(f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            nVar2 = androidx.compose.ui.n.b;
            if (iB > 0) {
                qVarE = androidx.compose.ui.draw.n.e(nVar2, f3, fVarB, false, 0L, 0L, 24);
                qVarD = nVar2;
            } else {
                qVarD = nVar2;
                qVarE = qVarD;
            }
            if (g0Var2 instanceof f0) {
                qVarD2 = androidx.compose.foundation.p.c(qVarD, ((f0) g0Var2).f44113a, fVarB, 4);
            } else {
                if (g0Var2 instanceof g0) {
                    qVarD2 = androidx.compose.foundation.p.d(qVarD, ((g0) g0Var2).f44118a, fVarB);
                } else {
                    z4 = false;
                    androidx.work.impl.model.p.j();
                }
                qVarThen = null;
                androidx.compose.ui.q qVarA12 = androidx.compose.ui.draw.n.a(qVarJ2.then(qVarThen), fVarB);
                z0 z0VarD7 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z4);
                iHashCode2 = Long.hashCode(r15.T);
                androidx.compose.runtime.internal.k kVarM12 = r15.m();
                androidx.compose.ui.q qVarD14 = androidx.compose.ui.j.d(r15, qVarA12);
                r15.n0();
                if (r15.S) {
                    r15.l(function7);
                } else {
                    r15.w0();
                }
                androidx.compose.runtime.j.r(r15, z0VarD7, function8);
                androidx.compose.runtime.j.r(r15, kVarM12, function9);
                if (r15.S) {
                    function2 = function10;
                    defpackage.w.A(iHashCode2, r15, iHashCode2, function2);
                } else {
                    function2 = function10;
                    defpackage.w.A(iHashCode2, r15, iHashCode2, function2);
                }
                Function2 function17 = function16;
                androidx.compose.runtime.j.r(r15, qVarD14, function17);
                androidx.compose.ui.q qVarM5 = androidx.compose.foundation.layout.k.m(m(gVar9, wVar6, r15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.f3607c);
                i2 i2VarA5 = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, r15, 48);
                iHashCode3 = Long.hashCode(r15.T);
                androidx.compose.runtime.internal.k kVarM13 = r15.m();
                androidx.compose.ui.q qVarD15 = androidx.compose.ui.j.d(r15, qVarM5);
                r15.n0();
                if (r15.S) {
                    r15.l(function7);
                } else {
                    r15.w0();
                }
                androidx.compose.runtime.j.r(r15, i2VarA5, function8);
                androidx.compose.runtime.j.r(r15, kVarM13, function9);
                if (r15.S) {
                    defpackage.w.A(iHashCode3, r15, iHashCode3, function2);
                } else {
                    defpackage.w.A(iHashCode3, r15, iHashCode3, function2);
                }
                androidx.compose.runtime.j.r(r15, qVarD15, function17);
                androidx.compose.ui.q qVarB14 = androidx.compose.ui.draw.n.b(nVar);
                r15.j0(-513135044);
                if (z19) {
                    r6 = 0;
                    f0VarO = androidx.compose.animation.c0.g(androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, null, 6), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, com.facebook.appevents.cloudbridge.c.e(1.0f, 0.5f));
                } else {
                    r6 = 0;
                    w1 w1VarI9 = androidx.compose.animation.core.c.i(100, 0, null, 6);
                    r15.j0(1849434622);
                    objU2 = r15.U();
                    if (objU2 == obj3) {
                        objU2 = new in.swiggy.android.dish.dishviewmodels.f0(25);
                        r15.t0(objU2);
                    }
                    r15.s(false);
                    f0VarO = androidx.compose.animation.c0.o(w1VarI9, (Function1) objU2);
                }
                r15.s(r6);
                r15.j0(-513123316);
                if (z19) {
                    g0VarR = androidx.compose.animation.g0.b;
                    i7 = 6;
                } else {
                    i7 = 6;
                    w1 w1VarI10 = androidx.compose.animation.core.c.i(100, r6, null, 6);
                    r15.j0(1849434622);
                    objU3 = r15.U();
                    if (objU3 == obj3) {
                        objU3 = new in.swiggy.android.dish.dishviewmodels.f0(26);
                        r15.t0(objU3);
                    }
                    r15.s(r6);
                    g0VarR = androidx.compose.animation.c0.r(w1VarI10, (Function1) objU3);
                }
                r15.s(r6);
                androidx.compose.runtime.internal.f fVarD5 = androidx.compose.runtime.internal.g.d(27794693, new y(gVar9, wVar6, i2, true), r15);
                int i112 = i7;
                z5 = z18;
                androidx.compose.animation.o.e(z5, qVarB14, f0VarO, g0VarR, null, fVarD5, r15, 1573254, 16);
                n1.a(r15, j2.a(nVar, 1.0f));
                r15.s(true);
                if (i2 < 9999) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                boolean z27 = !z19;
                if (i2 == 0) {
                    AddItemButtonV2Variant addItemButtonV2Variant10 = gVar9.f43961j;
                    i8 = addItemButtonV2Variant10 != null ? b0.b[addItemButtonV2Variant10.ordinal()] : -1;
                    if (i8 != 1) {
                        iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                    } else {
                        iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                    }
                } else {
                    AddItemButtonV2Variant addItemButtonV2Variant11 = gVar9.f43961j;
                    i8 = addItemButtonV2Variant11 != null ? b0.b[addItemButtonV2Variant11.ordinal()] : -1;
                    if (i8 != 1) {
                        iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                    } else {
                        iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                    }
                }
                androidx.compose.ui.graphics.a0 a0VarN5 = n(gVar9, i2, true, r15);
                if (z5) {
                    f4 = 1.0f;
                } else {
                    f4 = 1.0f;
                }
                r15.j0(2087696966);
                if (z19) {
                    gVar3 = gVar2;
                    wVar3 = wVar2;
                    gVar4 = gVar10;
                    qVarO = androidx.compose.foundation.layout.k.o(wVar3.a(nVar, gVar4), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, m(gVar9, wVar6, r15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                } else {
                    gVar3 = gVar2;
                    wVar3 = wVar2;
                    gVar4 = gVar10;
                    qVarO = androidx.compose.foundation.layout.k.o(wVar3.a(nVar, gVar4), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, m(gVar9, wVar6, r15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                }
                r15.s(false);
                i(z6, z27, iIntValue, a0VarN5, f4, qVarO, r15, 0);
                if (num2 == null) {
                    gVar5 = gVar3;
                    h1Var3 = h1Var7;
                    function0 = function6;
                    view3 = view9;
                    h1Var4 = h1Var14;
                    aVar = aVar4;
                    nVar3 = nVar;
                    if (z19) {
                        r15.j0(294730985);
                        gVar6 = gVar4;
                        function1 = function4;
                        k(z5, i2, gVar, wVar6, wVar3.b(nVar3), r15, i15 | (i5 & 896) | (i13 & 57344));
                        wVar4 = wVar6;
                        r15.s(false);
                        gVar7 = gVar;
                        r0 = r15;
                    } else {
                        gVar6 = gVar4;
                        function1 = function4;
                        wVar4 = wVar6;
                        if (wVar4 instanceof in.swiggy.android.dls.addbutton.v) {
                            gVar7 = gVar;
                            ?? r117 = r15;
                            r117.j0(295286753);
                            r117.s(false);
                            r0 = r117;
                        } else {
                            gVar7 = gVar;
                            ?? r118 = r15;
                            r118.j0(295286753);
                            r118.s(false);
                            r0 = r118;
                        }
                    }
                } else {
                    gVar5 = gVar3;
                    h1Var3 = h1Var7;
                    function0 = function6;
                    view3 = view9;
                    h1Var4 = h1Var14;
                    aVar = aVar4;
                    nVar3 = nVar;
                    if (z19) {
                        r15.j0(294730985);
                        gVar6 = gVar4;
                        function1 = function4;
                        k(z5, i2, gVar, wVar6, wVar3.b(nVar3), r15, i15 | (i5 & 896) | (i13 & 57344));
                        wVar4 = wVar6;
                        r15.s(false);
                        gVar7 = gVar;
                        r0 = r15;
                    } else {
                        gVar6 = gVar4;
                        function1 = function4;
                        wVar4 = wVar6;
                        if (wVar4 instanceof in.swiggy.android.dls.addbutton.v) {
                            gVar7 = gVar;
                            ?? r119 = r15;
                            r119.j0(295286753);
                            r119.s(false);
                            r0 = r119;
                        } else {
                            gVar7 = gVar;
                            ?? r1110 = r15;
                            r1110.j0(295286753);
                            r1110.s(false);
                            r0 = r1110;
                        }
                    }
                }
                r0.j0(2087735891);
                if (aVar != null) {
                    androidx.compose.ui.q qVarB15 = wVar3.b(nVar3);
                    r0.j0(5004770);
                    h1Var5 = r36;
                    zG3 = r0.g(h1Var5);
                    objU12 = r0.U();
                    if (zG3) {
                        objU12 = new androidx.compose.foundation.lazy.o(23, h1Var5);
                        r0.t0(objU12);
                    } else {
                        objU12 = new androidx.compose.foundation.lazy.o(23, h1Var5);
                        r0.t0(objU12);
                    }
                    z7 = false;
                    r0.s(false);
                    a(aVar, qVarB15, (Function0) objU12, r0, 0);
                } else {
                    h1Var5 = r36;
                    z7 = false;
                }
                r0.s(z7);
                r0.s(true);
                r0.j0(-1971601136);
                if (i2 > 0) {
                    androidx.compose.ui.q qVarC5 = n2.c(n2.s(wVar3.a(nVar3, androidx.compose.ui.b.f6881d), fJ2), 1.0f);
                    rVar2 = rVar;
                    androidx.compose.ui.q qVarL6 = com.facebook.appevents.codeless.i.L(androidx.compose.foundation.p.n(androidx.compose.ui.focus.t.c(qVarC5, rVar2), z7, 3), 2.0f);
                    r0.j0(5004770);
                    zI2 = r0.i(context2);
                    objU9 = r0.U();
                    if (zI2) {
                        objU9 = new d(context2, 4);
                        r0.t0(objU9);
                    } else {
                        objU9 = new d(context2, 4);
                        r0.t0(objU9);
                    }
                    r0.s(false);
                    androidx.compose.ui.q qVarB16 = androidx.compose.ui.semantics.r.b(qVarL6, false, (Function1) objU9);
                    r0.j0(-1971587775);
                    r0.j0(5004770);
                    zG2 = r0.g(function0);
                    objU10 = r0.U();
                    if (zG2) {
                        objU10 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(8, function0);
                        r0.t0(objU10);
                    } else {
                        objU10 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(8, function0);
                        r0.t0(objU10);
                    }
                    r0.s(false);
                    androidx.compose.ui.n nVar13 = nVar3;
                    androidx.compose.ui.q qVarI7 = androidx.compose.foundation.p.i(nVar13, lVar2, null, false, null, null, (Function0) objU10, 28);
                    nVar4 = nVar13;
                    r0.s(false);
                    androidx.compose.ui.q qVarThen14 = qVarB16.then(qVarI7);
                    r0.j0(-1746271574);
                    zI3 = r0.i(context2) | r0.h(true) | r0.g(function0);
                    objU11 = r0.U();
                    if (zI3) {
                        objU11 = new androidx.compose.foundation.pager.s((Object) context2, true, (Object) function0, 3);
                        r0.t0(objU11);
                    } else {
                        objU11 = new androidx.compose.foundation.pager.s((Object) context2, true, (Object) function0, 3);
                        r0.t0(objU11);
                    }
                    z7 = false;
                    r0.s(false);
                    androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.a(qVarThen14, (Function1) objU11), r0, 0);
                } else {
                    wVar4 = wVar4;
                    nVar4 = nVar3;
                    rVar2 = rVar;
                }
                r0.s(z7);
                androidx.compose.ui.q qVarN6 = androidx.compose.foundation.p.n(androidx.compose.ui.focus.t.c(wVar3.b(wVar3.a(nVar4, gVar5)), rVar3), z7, 3);
                r0.j0(-1971561423);
                if (i2 == 0) {
                    nVar5 = nVar4;
                    i9 = 5004770;
                    z8 = false;
                    qVarI = nVar5;
                } else {
                    nVar5 = nVar4;
                    i9 = 5004770;
                    z8 = false;
                    qVarI = nVar5;
                }
                r0.s(z8);
                androidx.compose.ui.q qVarThen15 = qVarN6.then(qVarI);
                r0.j0(-1224400529);
                if ((i13 & 458752) == 131072) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (i15 == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zI = z9 | z10 | r0.i(context2) | r0.g(function1);
                objU4 = r0.U();
                if (zI) {
                    i10 = i9;
                    context = context2;
                    ?? r1111 = r0;
                    androidx.compose.material.g gVar1110 = new androidx.compose.material.g(str, i2, context, function1, 2);
                    i11 = i2;
                    r1111.t0(gVar1110);
                    objU4 = gVar1110;
                    r8 = r1111;
                } else {
                    i10 = i9;
                    context = context2;
                    ?? r1112 = r0;
                    androidx.compose.material.g gVar1111 = new androidx.compose.material.g(str, i2, context, function1, 2);
                    i11 = i2;
                    r1112.t0(gVar1111);
                    objU4 = gVar1111;
                    r8 = r1112;
                }
                r8.s(false);
                androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.a(qVarThen15, (Function1) objU4), r8, 0);
                r8.j0(-1971535885);
                if (1 <= i11) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                r8.s(z11);
                r8.j0(-1971500961);
                if (gVar7.f43955d != null) {
                    in.swiggy.android.dls.addbutton.g gVar1112 = gVar7;
                    i11 = i11;
                    gVar8 = gVar1112;
                    z12 = false;
                } else {
                    in.swiggy.android.dls.addbutton.g gVar1113 = gVar7;
                    i11 = i11;
                    gVar8 = gVar1113;
                    z12 = false;
                }
                r8.s(z12);
                r8.s(true);
                r8.j0(2081281875);
                if (z20) {
                    if (str3 == null) {
                        str3 = "";
                    }
                    if (wVar4 instanceof in.swiggy.android.dls.addbutton.q) {
                        textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                    } else {
                        textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                    }
                    TextStyleV2 textStyleV7 = textStyleV2;
                    TextColor textColor5 = gVar8.q;
                    com.google.android.gms.dynamite.f.p0(r8).getClass();
                    androidx.compose.ui.q qVarO7 = androidx.compose.foundation.layout.k.o(nVar5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    r8.j0(1849434622);
                    objU8 = r8.U();
                    if (objU8 == obj3) {
                        objU8 = new u(2);
                        r8.t0(objU8);
                    }
                    r8.s(false);
                    androidx.compose.ui.q qVarA13 = androidx.compose.ui.semantics.r.a(qVarO7, (Function1) objU8);
                    ?? r210 = r8;
                    i12 = -1746271574;
                    com.facebook.internal.x.g(str3, textStyleV7, textColor5, qVarA13, 0, null, 0, false, null, false, null, null, null, r210, 0, 0, 8176);
                    r13 = r210;
                } else {
                    r13 = r8;
                    i12 = -1746271574;
                }
                r13.s(false);
                r13.s(true);
                Boolean bool9 = (Boolean) h1Var2.getValue();
                bool9.getClass();
                Integer numValueOf13 = Integer.valueOf(i11);
                r13.j0(i12);
                if (r15 == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objU5 = r13.U();
                if (z13) {
                    dVar = null;
                    objU5 = new AddItemButtonV2Kt$AddItemButtonV2Impl$3$1(i11, h1Var2, rVar2, null);
                    r13.t0(objU5);
                } else {
                    dVar = null;
                    objU5 = new AddItemButtonV2Kt$AddItemButtonV2Impl$3$1(i11, h1Var2, rVar2, null);
                    r13.t0(objU5);
                }
                r13.v();
                androidx.compose.runtime.j.i(bool9, numValueOf13, (Function2) objU5, r13);
                Boolean bool10 = (Boolean) h1Var3.getValue();
                bool10.getClass();
                Integer numValueOf14 = Integer.valueOf(i11);
                r13.j0(i12);
                if (r15 == 32) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objU6 = r13.U();
                if (z14) {
                    objU6 = new AddItemButtonV2Kt$AddItemButtonV2Impl$4$1(i11, h1Var3, rVar3, dVar);
                    r13.t0(objU6);
                } else {
                    objU6 = new AddItemButtonV2Kt$AddItemButtonV2Impl$4$1(i11, h1Var3, rVar3, dVar);
                    r13.t0(objU6);
                }
                r13.v();
                androidx.compose.runtime.j.i(bool10, numValueOf14, (Function2) objU6, r13);
                Integer numValueOf15 = Integer.valueOf(i11);
                r13.j0(-1224400529);
                h1Var6 = h1Var5;
                boolean zI14 = r13.i(gVar8) | r13.g(h1Var6) | r13.g(h1Var4);
                if (i15 == 32) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                zG = zI14 | z15 | r13.g(h1Var9);
                objU7 = r13.U();
                if (zG) {
                    AddItemButtonV2Kt$AddItemButtonV2Impl$5$1 addItemButtonV2Kt$AddItemButtonV2Impl$5$8 = new AddItemButtonV2Kt$AddItemButtonV2Impl$5$1(gVar8, i2, h1Var4, h1Var9, h1Var6, null);
                    r13.t0(addItemButtonV2Kt$AddItemButtonV2Impl$5$8);
                    objU7 = addItemButtonV2Kt$AddItemButtonV2Impl$5$8;
                } else {
                    AddItemButtonV2Kt$AddItemButtonV2Impl$5$1 addItemButtonV2Kt$AddItemButtonV2Impl$5$9 = new AddItemButtonV2Kt$AddItemButtonV2Impl$5$1(gVar8, i2, h1Var4, h1Var9, h1Var6, null);
                    r13.t0(addItemButtonV2Kt$AddItemButtonV2Impl$5$9);
                    objU7 = addItemButtonV2Kt$AddItemButtonV2Impl$5$9;
                }
                r13.v();
                androidx.compose.runtime.j.i(numValueOf15, aVar2, (Function2) objU7, r13);
                r14 = r13;
            }
            androidx.compose.ui.q qVarThen16 = qVarE.then(qVarD2);
            if (d0Var instanceof c0) {
                qVarF = androidx.compose.foundation.p.g(qVarD, 1.0f, ((c0) d0Var).f44102a, fVarB);
            } else {
                if (d0Var instanceof d0) {
                    qVarF = androidx.compose.foundation.p.f(qVarD, 1.0f, ((d0) d0Var).f44104a, fVarB);
                } else if (d0Var.equals(e0Var)) {
                    qVar2 = qVarD;
                } else {
                    z4 = false;
                    androidx.work.impl.model.p.j();
                    qVarThen = null;
                    androidx.compose.ui.q qVarA14 = androidx.compose.ui.draw.n.a(qVarJ2.then(qVarThen), fVarB);
                    z0 z0VarD8 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z4);
                    iHashCode2 = Long.hashCode(r15.T);
                    androidx.compose.runtime.internal.k kVarM14 = r15.m();
                    androidx.compose.ui.q qVarD16 = androidx.compose.ui.j.d(r15, qVarA14);
                    r15.n0();
                    if (r15.S) {
                        r15.l(function7);
                    } else {
                        r15.w0();
                    }
                    androidx.compose.runtime.j.r(r15, z0VarD8, function8);
                    androidx.compose.runtime.j.r(r15, kVarM14, function9);
                    if (r15.S) {
                        function2 = function10;
                        defpackage.w.A(iHashCode2, r15, iHashCode2, function2);
                    } else {
                        function2 = function10;
                        defpackage.w.A(iHashCode2, r15, iHashCode2, function2);
                    }
                    Function2 function18 = function16;
                    androidx.compose.runtime.j.r(r15, qVarD16, function18);
                    androidx.compose.ui.q qVarM6 = androidx.compose.foundation.layout.k.m(m(gVar9, wVar6, r15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.f3607c);
                    i2 i2VarA6 = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, r15, 48);
                    iHashCode3 = Long.hashCode(r15.T);
                    androidx.compose.runtime.internal.k kVarM15 = r15.m();
                    androidx.compose.ui.q qVarD17 = androidx.compose.ui.j.d(r15, qVarM6);
                    r15.n0();
                    if (r15.S) {
                        r15.l(function7);
                    } else {
                        r15.w0();
                    }
                    androidx.compose.runtime.j.r(r15, i2VarA6, function8);
                    androidx.compose.runtime.j.r(r15, kVarM15, function9);
                    if (r15.S) {
                        defpackage.w.A(iHashCode3, r15, iHashCode3, function2);
                    } else {
                        defpackage.w.A(iHashCode3, r15, iHashCode3, function2);
                    }
                    androidx.compose.runtime.j.r(r15, qVarD17, function18);
                    androidx.compose.ui.q qVarB17 = androidx.compose.ui.draw.n.b(nVar);
                    r15.j0(-513135044);
                    if (z19) {
                        r6 = 0;
                        f0VarO = androidx.compose.animation.c0.g(androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, null, 6), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, com.facebook.appevents.cloudbridge.c.e(1.0f, 0.5f));
                    } else {
                        r6 = 0;
                        w1 w1VarI11 = androidx.compose.animation.core.c.i(100, 0, null, 6);
                        r15.j0(1849434622);
                        objU2 = r15.U();
                        if (objU2 == obj3) {
                            objU2 = new in.swiggy.android.dish.dishviewmodels.f0(25);
                            r15.t0(objU2);
                        }
                        r15.s(false);
                        f0VarO = androidx.compose.animation.c0.o(w1VarI11, (Function1) objU2);
                    }
                    r15.s(r6);
                    r15.j0(-513123316);
                    if (z19) {
                        g0VarR = androidx.compose.animation.g0.b;
                        i7 = 6;
                    } else {
                        i7 = 6;
                        w1 w1VarI12 = androidx.compose.animation.core.c.i(100, r6, null, 6);
                        r15.j0(1849434622);
                        objU3 = r15.U();
                        if (objU3 == obj3) {
                            objU3 = new in.swiggy.android.dish.dishviewmodels.f0(26);
                            r15.t0(objU3);
                        }
                        r15.s(r6);
                        g0VarR = androidx.compose.animation.c0.r(w1VarI12, (Function1) objU3);
                    }
                    r15.s(r6);
                    androidx.compose.runtime.internal.f fVarD6 = androidx.compose.runtime.internal.g.d(27794693, new y(gVar9, wVar6, i2, true), r15);
                    int i113 = i7;
                    z5 = z18;
                    androidx.compose.animation.o.e(z5, qVarB17, f0VarO, g0VarR, null, fVarD6, r15, 1573254, 16);
                    n1.a(r15, j2.a(nVar, 1.0f));
                    r15.s(true);
                    if (i2 < 9999) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    boolean z28 = !z19;
                    if (i2 == 0) {
                        AddItemButtonV2Variant addItemButtonV2Variant12 = gVar9.f43961j;
                        i8 = addItemButtonV2Variant12 != null ? b0.b[addItemButtonV2Variant12.ordinal()] : -1;
                        if (i8 != 1) {
                            iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                        } else {
                            iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                        }
                    } else {
                        AddItemButtonV2Variant addItemButtonV2Variant13 = gVar9.f43961j;
                        i8 = addItemButtonV2Variant13 != null ? b0.b[addItemButtonV2Variant13.ordinal()] : -1;
                        if (i8 != 1) {
                            iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                        } else {
                            iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                        }
                    }
                    androidx.compose.ui.graphics.a0 a0VarN6 = n(gVar9, i2, true, r15);
                    if (z5) {
                        f4 = 1.0f;
                    } else {
                        f4 = 1.0f;
                    }
                    r15.j0(2087696966);
                    if (z19) {
                        gVar3 = gVar2;
                        wVar3 = wVar2;
                        gVar4 = gVar10;
                        qVarO = androidx.compose.foundation.layout.k.o(wVar3.a(nVar, gVar4), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, m(gVar9, wVar6, r15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                    } else {
                        gVar3 = gVar2;
                        wVar3 = wVar2;
                        gVar4 = gVar10;
                        qVarO = androidx.compose.foundation.layout.k.o(wVar3.a(nVar, gVar4), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, m(gVar9, wVar6, r15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                    }
                    r15.s(false);
                    i(z6, z28, iIntValue, a0VarN6, f4, qVarO, r15, 0);
                    if (num2 == null) {
                        gVar5 = gVar3;
                        h1Var3 = h1Var7;
                        function0 = function6;
                        view3 = view9;
                        h1Var4 = h1Var14;
                        aVar = aVar4;
                        nVar3 = nVar;
                        if (z19) {
                            r15.j0(294730985);
                            gVar6 = gVar4;
                            function1 = function4;
                            k(z5, i2, gVar, wVar6, wVar3.b(nVar3), r15, i15 | (i5 & 896) | (i13 & 57344));
                            wVar4 = wVar6;
                            r15.s(false);
                            gVar7 = gVar;
                            r0 = r15;
                        } else {
                            gVar6 = gVar4;
                            function1 = function4;
                            wVar4 = wVar6;
                            if (wVar4 instanceof in.swiggy.android.dls.addbutton.v) {
                                gVar7 = gVar;
                                ?? r1113 = r15;
                                r1113.j0(295286753);
                                r1113.s(false);
                                r0 = r1113;
                            } else {
                                gVar7 = gVar;
                                ?? r1114 = r15;
                                r1114.j0(295286753);
                                r1114.s(false);
                                r0 = r1114;
                            }
                        }
                    } else {
                        gVar5 = gVar3;
                        h1Var3 = h1Var7;
                        function0 = function6;
                        view3 = view9;
                        h1Var4 = h1Var14;
                        aVar = aVar4;
                        nVar3 = nVar;
                        if (z19) {
                            r15.j0(294730985);
                            gVar6 = gVar4;
                            function1 = function4;
                            k(z5, i2, gVar, wVar6, wVar3.b(nVar3), r15, i15 | (i5 & 896) | (i13 & 57344));
                            wVar4 = wVar6;
                            r15.s(false);
                            gVar7 = gVar;
                            r0 = r15;
                        } else {
                            gVar6 = gVar4;
                            function1 = function4;
                            wVar4 = wVar6;
                            if (wVar4 instanceof in.swiggy.android.dls.addbutton.v) {
                                gVar7 = gVar;
                                ?? r1115 = r15;
                                r1115.j0(295286753);
                                r1115.s(false);
                                r0 = r1115;
                            } else {
                                gVar7 = gVar;
                                ?? r1116 = r15;
                                r1116.j0(295286753);
                                r1116.s(false);
                                r0 = r1116;
                            }
                        }
                    }
                    r0.j0(2087735891);
                    if (aVar != null) {
                        androidx.compose.ui.q qVarB18 = wVar3.b(nVar3);
                        r0.j0(5004770);
                        h1Var5 = r36;
                        zG3 = r0.g(h1Var5);
                        objU12 = r0.U();
                        if (zG3) {
                            objU12 = new androidx.compose.foundation.lazy.o(23, h1Var5);
                            r0.t0(objU12);
                        } else {
                            objU12 = new androidx.compose.foundation.lazy.o(23, h1Var5);
                            r0.t0(objU12);
                        }
                        z7 = false;
                        r0.s(false);
                        a(aVar, qVarB18, (Function0) objU12, r0, 0);
                    } else {
                        h1Var5 = r36;
                        z7 = false;
                    }
                    r0.s(z7);
                    r0.s(true);
                    r0.j0(-1971601136);
                    if (i2 > 0) {
                        androidx.compose.ui.q qVarC6 = n2.c(n2.s(wVar3.a(nVar3, androidx.compose.ui.b.f6881d), fJ2), 1.0f);
                        rVar2 = rVar;
                        androidx.compose.ui.q qVarL7 = com.facebook.appevents.codeless.i.L(androidx.compose.foundation.p.n(androidx.compose.ui.focus.t.c(qVarC6, rVar2), z7, 3), 2.0f);
                        r0.j0(5004770);
                        zI2 = r0.i(context2);
                        objU9 = r0.U();
                        if (zI2) {
                            objU9 = new d(context2, 4);
                            r0.t0(objU9);
                        } else {
                            objU9 = new d(context2, 4);
                            r0.t0(objU9);
                        }
                        r0.s(false);
                        androidx.compose.ui.q qVarB19 = androidx.compose.ui.semantics.r.b(qVarL7, false, (Function1) objU9);
                        r0.j0(-1971587775);
                        r0.j0(5004770);
                        zG2 = r0.g(function0);
                        objU10 = r0.U();
                        if (zG2) {
                            objU10 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(8, function0);
                            r0.t0(objU10);
                        } else {
                            objU10 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(8, function0);
                            r0.t0(objU10);
                        }
                        r0.s(false);
                        androidx.compose.ui.n nVar14 = nVar3;
                        androidx.compose.ui.q qVarI8 = androidx.compose.foundation.p.i(nVar14, lVar2, null, false, null, null, (Function0) objU10, 28);
                        nVar4 = nVar14;
                        r0.s(false);
                        androidx.compose.ui.q qVarThen17 = qVarB19.then(qVarI8);
                        r0.j0(-1746271574);
                        zI3 = r0.i(context2) | r0.h(true) | r0.g(function0);
                        objU11 = r0.U();
                        if (zI3) {
                            objU11 = new androidx.compose.foundation.pager.s((Object) context2, true, (Object) function0, 3);
                            r0.t0(objU11);
                        } else {
                            objU11 = new androidx.compose.foundation.pager.s((Object) context2, true, (Object) function0, 3);
                            r0.t0(objU11);
                        }
                        z7 = false;
                        r0.s(false);
                        androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.a(qVarThen17, (Function1) objU11), r0, 0);
                    } else {
                        wVar4 = wVar4;
                        nVar4 = nVar3;
                        rVar2 = rVar;
                    }
                    r0.s(z7);
                    androidx.compose.ui.q qVarN7 = androidx.compose.foundation.p.n(androidx.compose.ui.focus.t.c(wVar3.b(wVar3.a(nVar4, gVar5)), rVar3), z7, 3);
                    r0.j0(-1971561423);
                    if (i2 == 0) {
                        nVar5 = nVar4;
                        i9 = 5004770;
                        z8 = false;
                        qVarI = nVar5;
                    } else {
                        nVar5 = nVar4;
                        i9 = 5004770;
                        z8 = false;
                        qVarI = nVar5;
                    }
                    r0.s(z8);
                    androidx.compose.ui.q qVarThen18 = qVarN7.then(qVarI);
                    r0.j0(-1224400529);
                    if ((i13 & 458752) == 131072) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (i15 == 32) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zI = z9 | z10 | r0.i(context2) | r0.g(function1);
                    objU4 = r0.U();
                    if (zI) {
                        i10 = i9;
                        context = context2;
                        ?? r1117 = r0;
                        androidx.compose.material.g gVar1114 = new androidx.compose.material.g(str, i2, context, function1, 2);
                        i11 = i2;
                        r1117.t0(gVar1114);
                        objU4 = gVar1114;
                        r8 = r1117;
                    } else {
                        i10 = i9;
                        context = context2;
                        ?? r1118 = r0;
                        androidx.compose.material.g gVar1115 = new androidx.compose.material.g(str, i2, context, function1, 2);
                        i11 = i2;
                        r1118.t0(gVar1115);
                        objU4 = gVar1115;
                        r8 = r1118;
                    }
                    r8.s(false);
                    androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.a(qVarThen18, (Function1) objU4), r8, 0);
                    r8.j0(-1971535885);
                    if (1 <= i11) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    r8.s(z11);
                    r8.j0(-1971500961);
                    if (gVar7.f43955d != null) {
                        in.swiggy.android.dls.addbutton.g gVar1116 = gVar7;
                        i11 = i11;
                        gVar8 = gVar1116;
                        z12 = false;
                    } else {
                        in.swiggy.android.dls.addbutton.g gVar1117 = gVar7;
                        i11 = i11;
                        gVar8 = gVar1117;
                        z12 = false;
                    }
                    r8.s(z12);
                    r8.s(true);
                    r8.j0(2081281875);
                    if (z20) {
                        if (str3 == null) {
                            str3 = "";
                        }
                        if (wVar4 instanceof in.swiggy.android.dls.addbutton.q) {
                            textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                        } else {
                            textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                        }
                        TextStyleV2 textStyleV8 = textStyleV2;
                        TextColor textColor6 = gVar8.q;
                        com.google.android.gms.dynamite.f.p0(r8).getClass();
                        androidx.compose.ui.q qVarO8 = androidx.compose.foundation.layout.k.o(nVar5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                        r8.j0(1849434622);
                        objU8 = r8.U();
                        if (objU8 == obj3) {
                            objU8 = new u(2);
                            r8.t0(objU8);
                        }
                        r8.s(false);
                        androidx.compose.ui.q qVarA15 = androidx.compose.ui.semantics.r.a(qVarO8, (Function1) objU8);
                        ?? r211 = r8;
                        i12 = -1746271574;
                        com.facebook.internal.x.g(str3, textStyleV8, textColor6, qVarA15, 0, null, 0, false, null, false, null, null, null, r211, 0, 0, 8176);
                        r13 = r211;
                    } else {
                        r13 = r8;
                        i12 = -1746271574;
                    }
                    r13.s(false);
                    r13.s(true);
                    Boolean bool11 = (Boolean) h1Var2.getValue();
                    bool11.getClass();
                    Integer numValueOf16 = Integer.valueOf(i11);
                    r13.j0(i12);
                    if (r15 == 32) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objU5 = r13.U();
                    if (z13) {
                        dVar = null;
                        objU5 = new AddItemButtonV2Kt$AddItemButtonV2Impl$3$1(i11, h1Var2, rVar2, null);
                        r13.t0(objU5);
                    } else {
                        dVar = null;
                        objU5 = new AddItemButtonV2Kt$AddItemButtonV2Impl$3$1(i11, h1Var2, rVar2, null);
                        r13.t0(objU5);
                    }
                    r13.v();
                    androidx.compose.runtime.j.i(bool11, numValueOf16, (Function2) objU5, r13);
                    Boolean bool12 = (Boolean) h1Var3.getValue();
                    bool12.getClass();
                    Integer numValueOf17 = Integer.valueOf(i11);
                    r13.j0(i12);
                    if (r15 == 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objU6 = r13.U();
                    if (z14) {
                        objU6 = new AddItemButtonV2Kt$AddItemButtonV2Impl$4$1(i11, h1Var3, rVar3, dVar);
                        r13.t0(objU6);
                    } else {
                        objU6 = new AddItemButtonV2Kt$AddItemButtonV2Impl$4$1(i11, h1Var3, rVar3, dVar);
                        r13.t0(objU6);
                    }
                    r13.v();
                    androidx.compose.runtime.j.i(bool12, numValueOf17, (Function2) objU6, r13);
                    Integer numValueOf18 = Integer.valueOf(i11);
                    r13.j0(-1224400529);
                    h1Var6 = h1Var5;
                    boolean zI15 = r13.i(gVar8) | r13.g(h1Var6) | r13.g(h1Var4);
                    if (i15 == 32) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    zG = zI15 | z15 | r13.g(h1Var9);
                    objU7 = r13.U();
                    if (zG) {
                        AddItemButtonV2Kt$AddItemButtonV2Impl$5$1 addItemButtonV2Kt$AddItemButtonV2Impl$5$10 = new AddItemButtonV2Kt$AddItemButtonV2Impl$5$1(gVar8, i2, h1Var4, h1Var9, h1Var6, null);
                        r13.t0(addItemButtonV2Kt$AddItemButtonV2Impl$5$10);
                        objU7 = addItemButtonV2Kt$AddItemButtonV2Impl$5$10;
                    } else {
                        AddItemButtonV2Kt$AddItemButtonV2Impl$5$1 addItemButtonV2Kt$AddItemButtonV2Impl$5$11 = new AddItemButtonV2Kt$AddItemButtonV2Impl$5$1(gVar8, i2, h1Var4, h1Var9, h1Var6, null);
                        r13.t0(addItemButtonV2Kt$AddItemButtonV2Impl$5$11);
                        objU7 = addItemButtonV2Kt$AddItemButtonV2Impl$5$11;
                    }
                    r13.v();
                    androidx.compose.runtime.j.i(numValueOf18, aVar2, (Function2) objU7, r13);
                    r14 = r13;
                }
                androidx.compose.ui.q qVarThen19 = qVarThen16.then(qVar2);
                if (zBooleanValue) {
                    r15.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar113 = (in.swiggy.android.dls.compose.theme.w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                    z4 = false;
                    r15.s(false);
                    qVarD = androidx.compose.foundation.p.d(qVarD, wVar113.j0(), fVarB);
                } else {
                    z4 = false;
                }
                qVarThen = qVarThen19.then(qVarD);
                r15.s(z4);
                androidx.compose.ui.q qVarA16 = androidx.compose.ui.draw.n.a(qVarJ2.then(qVarThen), fVarB);
                z0 z0VarD9 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z4);
                iHashCode2 = Long.hashCode(r15.T);
                androidx.compose.runtime.internal.k kVarM16 = r15.m();
                androidx.compose.ui.q qVarD18 = androidx.compose.ui.j.d(r15, qVarA16);
                r15.n0();
                if (r15.S) {
                    r15.l(function7);
                } else {
                    r15.w0();
                }
                androidx.compose.runtime.j.r(r15, z0VarD9, function8);
                androidx.compose.runtime.j.r(r15, kVarM16, function9);
                if (r15.S) {
                    function2 = function10;
                    defpackage.w.A(iHashCode2, r15, iHashCode2, function2);
                } else {
                    function2 = function10;
                    defpackage.w.A(iHashCode2, r15, iHashCode2, function2);
                }
                Function2 function19 = function16;
                androidx.compose.runtime.j.r(r15, qVarD18, function19);
                androidx.compose.ui.q qVarM7 = androidx.compose.foundation.layout.k.m(m(gVar9, wVar6, r15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.f3607c);
                i2 i2VarA7 = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, r15, 48);
                iHashCode3 = Long.hashCode(r15.T);
                androidx.compose.runtime.internal.k kVarM17 = r15.m();
                androidx.compose.ui.q qVarD19 = androidx.compose.ui.j.d(r15, qVarM7);
                r15.n0();
                if (r15.S) {
                    r15.l(function7);
                } else {
                    r15.w0();
                }
                androidx.compose.runtime.j.r(r15, i2VarA7, function8);
                androidx.compose.runtime.j.r(r15, kVarM17, function9);
                if (r15.S) {
                    defpackage.w.A(iHashCode3, r15, iHashCode3, function2);
                } else {
                    defpackage.w.A(iHashCode3, r15, iHashCode3, function2);
                }
                androidx.compose.runtime.j.r(r15, qVarD19, function19);
                androidx.compose.ui.q qVarB110 = androidx.compose.ui.draw.n.b(nVar);
                r15.j0(-513135044);
                if (z19) {
                    r6 = 0;
                    f0VarO = androidx.compose.animation.c0.g(androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, null, 6), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, com.facebook.appevents.cloudbridge.c.e(1.0f, 0.5f));
                } else {
                    r6 = 0;
                    w1 w1VarI13 = androidx.compose.animation.core.c.i(100, 0, null, 6);
                    r15.j0(1849434622);
                    objU2 = r15.U();
                    if (objU2 == obj3) {
                        objU2 = new in.swiggy.android.dish.dishviewmodels.f0(25);
                        r15.t0(objU2);
                    }
                    r15.s(false);
                    f0VarO = androidx.compose.animation.c0.o(w1VarI13, (Function1) objU2);
                }
                r15.s(r6);
                r15.j0(-513123316);
                if (z19) {
                    g0VarR = androidx.compose.animation.g0.b;
                    i7 = 6;
                } else {
                    i7 = 6;
                    w1 w1VarI14 = androidx.compose.animation.core.c.i(100, r6, null, 6);
                    r15.j0(1849434622);
                    objU3 = r15.U();
                    if (objU3 == obj3) {
                        objU3 = new in.swiggy.android.dish.dishviewmodels.f0(26);
                        r15.t0(objU3);
                    }
                    r15.s(r6);
                    g0VarR = androidx.compose.animation.c0.r(w1VarI14, (Function1) objU3);
                }
                r15.s(r6);
                androidx.compose.runtime.internal.f fVarD7 = androidx.compose.runtime.internal.g.d(27794693, new y(gVar9, wVar6, i2, true), r15);
                int i114 = i7;
                z5 = z18;
                androidx.compose.animation.o.e(z5, qVarB110, f0VarO, g0VarR, null, fVarD7, r15, 1573254, 16);
                n1.a(r15, j2.a(nVar, 1.0f));
                r15.s(true);
                if (i2 < 9999) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                boolean z29 = !z19;
                if (i2 == 0) {
                    AddItemButtonV2Variant addItemButtonV2Variant14 = gVar9.f43961j;
                    i8 = addItemButtonV2Variant14 != null ? b0.b[addItemButtonV2Variant14.ordinal()] : -1;
                    if (i8 != 1) {
                        iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                    } else {
                        iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                    }
                } else {
                    AddItemButtonV2Variant addItemButtonV2Variant15 = gVar9.f43961j;
                    i8 = addItemButtonV2Variant15 != null ? b0.b[addItemButtonV2Variant15.ordinal()] : -1;
                    if (i8 != 1) {
                        iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                    } else {
                        iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                    }
                }
                androidx.compose.ui.graphics.a0 a0VarN7 = n(gVar9, i2, true, r15);
                if (z5) {
                    f4 = 1.0f;
                } else {
                    f4 = 1.0f;
                }
                r15.j0(2087696966);
                if (z19) {
                    gVar3 = gVar2;
                    wVar3 = wVar2;
                    gVar4 = gVar10;
                    qVarO = androidx.compose.foundation.layout.k.o(wVar3.a(nVar, gVar4), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, m(gVar9, wVar6, r15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                } else {
                    gVar3 = gVar2;
                    wVar3 = wVar2;
                    gVar4 = gVar10;
                    qVarO = androidx.compose.foundation.layout.k.o(wVar3.a(nVar, gVar4), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, m(gVar9, wVar6, r15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                }
                r15.s(false);
                i(z6, z29, iIntValue, a0VarN7, f4, qVarO, r15, 0);
                if (num2 == null) {
                    gVar5 = gVar3;
                    h1Var3 = h1Var7;
                    function0 = function6;
                    view3 = view9;
                    h1Var4 = h1Var14;
                    aVar = aVar4;
                    nVar3 = nVar;
                    if (z19) {
                        r15.j0(294730985);
                        gVar6 = gVar4;
                        function1 = function4;
                        k(z5, i2, gVar, wVar6, wVar3.b(nVar3), r15, i15 | (i5 & 896) | (i13 & 57344));
                        wVar4 = wVar6;
                        r15.s(false);
                        gVar7 = gVar;
                        r0 = r15;
                    } else {
                        gVar6 = gVar4;
                        function1 = function4;
                        wVar4 = wVar6;
                        if (wVar4 instanceof in.swiggy.android.dls.addbutton.v) {
                            gVar7 = gVar;
                            ?? r1119 = r15;
                            r1119.j0(295286753);
                            r1119.s(false);
                            r0 = r1119;
                        } else {
                            gVar7 = gVar;
                            ?? r11110 = r15;
                            r11110.j0(295286753);
                            r11110.s(false);
                            r0 = r11110;
                        }
                    }
                } else {
                    gVar5 = gVar3;
                    h1Var3 = h1Var7;
                    function0 = function6;
                    view3 = view9;
                    h1Var4 = h1Var14;
                    aVar = aVar4;
                    nVar3 = nVar;
                    if (z19) {
                        r15.j0(294730985);
                        gVar6 = gVar4;
                        function1 = function4;
                        k(z5, i2, gVar, wVar6, wVar3.b(nVar3), r15, i15 | (i5 & 896) | (i13 & 57344));
                        wVar4 = wVar6;
                        r15.s(false);
                        gVar7 = gVar;
                        r0 = r15;
                    } else {
                        gVar6 = gVar4;
                        function1 = function4;
                        wVar4 = wVar6;
                        if (wVar4 instanceof in.swiggy.android.dls.addbutton.v) {
                            gVar7 = gVar;
                            ?? r11111 = r15;
                            r11111.j0(295286753);
                            r11111.s(false);
                            r0 = r11111;
                        } else {
                            gVar7 = gVar;
                            ?? r11112 = r15;
                            r11112.j0(295286753);
                            r11112.s(false);
                            r0 = r11112;
                        }
                    }
                }
                r0.j0(2087735891);
                if (aVar != null) {
                    androidx.compose.ui.q qVarB111 = wVar3.b(nVar3);
                    r0.j0(5004770);
                    h1Var5 = r36;
                    zG3 = r0.g(h1Var5);
                    objU12 = r0.U();
                    if (zG3) {
                        objU12 = new androidx.compose.foundation.lazy.o(23, h1Var5);
                        r0.t0(objU12);
                    } else {
                        objU12 = new androidx.compose.foundation.lazy.o(23, h1Var5);
                        r0.t0(objU12);
                    }
                    z7 = false;
                    r0.s(false);
                    a(aVar, qVarB111, (Function0) objU12, r0, 0);
                } else {
                    h1Var5 = r36;
                    z7 = false;
                }
                r0.s(z7);
                r0.s(true);
                r0.j0(-1971601136);
                if (i2 > 0) {
                    androidx.compose.ui.q qVarC7 = n2.c(n2.s(wVar3.a(nVar3, androidx.compose.ui.b.f6881d), fJ2), 1.0f);
                    rVar2 = rVar;
                    androidx.compose.ui.q qVarL8 = com.facebook.appevents.codeless.i.L(androidx.compose.foundation.p.n(androidx.compose.ui.focus.t.c(qVarC7, rVar2), z7, 3), 2.0f);
                    r0.j0(5004770);
                    zI2 = r0.i(context2);
                    objU9 = r0.U();
                    if (zI2) {
                        objU9 = new d(context2, 4);
                        r0.t0(objU9);
                    } else {
                        objU9 = new d(context2, 4);
                        r0.t0(objU9);
                    }
                    r0.s(false);
                    androidx.compose.ui.q qVarB112 = androidx.compose.ui.semantics.r.b(qVarL8, false, (Function1) objU9);
                    r0.j0(-1971587775);
                    r0.j0(5004770);
                    zG2 = r0.g(function0);
                    objU10 = r0.U();
                    if (zG2) {
                        objU10 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(8, function0);
                        r0.t0(objU10);
                    } else {
                        objU10 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(8, function0);
                        r0.t0(objU10);
                    }
                    r0.s(false);
                    androidx.compose.ui.n nVar15 = nVar3;
                    androidx.compose.ui.q qVarI9 = androidx.compose.foundation.p.i(nVar15, lVar2, null, false, null, null, (Function0) objU10, 28);
                    nVar4 = nVar15;
                    r0.s(false);
                    androidx.compose.ui.q qVarThen110 = qVarB112.then(qVarI9);
                    r0.j0(-1746271574);
                    zI3 = r0.i(context2) | r0.h(true) | r0.g(function0);
                    objU11 = r0.U();
                    if (zI3) {
                        objU11 = new androidx.compose.foundation.pager.s((Object) context2, true, (Object) function0, 3);
                        r0.t0(objU11);
                    } else {
                        objU11 = new androidx.compose.foundation.pager.s((Object) context2, true, (Object) function0, 3);
                        r0.t0(objU11);
                    }
                    z7 = false;
                    r0.s(false);
                    androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.a(qVarThen110, (Function1) objU11), r0, 0);
                } else {
                    wVar4 = wVar4;
                    nVar4 = nVar3;
                    rVar2 = rVar;
                }
                r0.s(z7);
                androidx.compose.ui.q qVarN8 = androidx.compose.foundation.p.n(androidx.compose.ui.focus.t.c(wVar3.b(wVar3.a(nVar4, gVar5)), rVar3), z7, 3);
                r0.j0(-1971561423);
                if (i2 == 0) {
                    nVar5 = nVar4;
                    i9 = 5004770;
                    z8 = false;
                    qVarI = nVar5;
                } else {
                    nVar5 = nVar4;
                    i9 = 5004770;
                    z8 = false;
                    qVarI = nVar5;
                }
                r0.s(z8);
                androidx.compose.ui.q qVarThen111 = qVarN8.then(qVarI);
                r0.j0(-1224400529);
                if ((i13 & 458752) == 131072) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (i15 == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zI = z9 | z10 | r0.i(context2) | r0.g(function1);
                objU4 = r0.U();
                if (zI) {
                    i10 = i9;
                    context = context2;
                    ?? r11113 = r0;
                    androidx.compose.material.g gVar1118 = new androidx.compose.material.g(str, i2, context, function1, 2);
                    i11 = i2;
                    r11113.t0(gVar1118);
                    objU4 = gVar1118;
                    r8 = r11113;
                } else {
                    i10 = i9;
                    context = context2;
                    ?? r11114 = r0;
                    androidx.compose.material.g gVar1119 = new androidx.compose.material.g(str, i2, context, function1, 2);
                    i11 = i2;
                    r11114.t0(gVar1119);
                    objU4 = gVar1119;
                    r8 = r11114;
                }
                r8.s(false);
                androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.a(qVarThen111, (Function1) objU4), r8, 0);
                r8.j0(-1971535885);
                if (1 <= i11) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                r8.s(z11);
                r8.j0(-1971500961);
                if (gVar7.f43955d != null) {
                    in.swiggy.android.dls.addbutton.g gVar11110 = gVar7;
                    i11 = i11;
                    gVar8 = gVar11110;
                    z12 = false;
                } else {
                    in.swiggy.android.dls.addbutton.g gVar11111 = gVar7;
                    i11 = i11;
                    gVar8 = gVar11111;
                    z12 = false;
                }
                r8.s(z12);
                r8.s(true);
                r8.j0(2081281875);
                if (z20) {
                    if (str3 == null) {
                        str3 = "";
                    }
                    if (wVar4 instanceof in.swiggy.android.dls.addbutton.q) {
                        textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                    } else {
                        textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                    }
                    TextStyleV2 textStyleV9 = textStyleV2;
                    TextColor textColor7 = gVar8.q;
                    com.google.android.gms.dynamite.f.p0(r8).getClass();
                    androidx.compose.ui.q qVarO9 = androidx.compose.foundation.layout.k.o(nVar5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    r8.j0(1849434622);
                    objU8 = r8.U();
                    if (objU8 == obj3) {
                        objU8 = new u(2);
                        r8.t0(objU8);
                    }
                    r8.s(false);
                    androidx.compose.ui.q qVarA17 = androidx.compose.ui.semantics.r.a(qVarO9, (Function1) objU8);
                    ?? r212 = r8;
                    i12 = -1746271574;
                    com.facebook.internal.x.g(str3, textStyleV9, textColor7, qVarA17, 0, null, 0, false, null, false, null, null, null, r212, 0, 0, 8176);
                    r13 = r212;
                } else {
                    r13 = r8;
                    i12 = -1746271574;
                }
                r13.s(false);
                r13.s(true);
                Boolean bool13 = (Boolean) h1Var2.getValue();
                bool13.getClass();
                Integer numValueOf19 = Integer.valueOf(i11);
                r13.j0(i12);
                if (r15 == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objU5 = r13.U();
                if (z13) {
                    dVar = null;
                    objU5 = new AddItemButtonV2Kt$AddItemButtonV2Impl$3$1(i11, h1Var2, rVar2, null);
                    r13.t0(objU5);
                } else {
                    dVar = null;
                    objU5 = new AddItemButtonV2Kt$AddItemButtonV2Impl$3$1(i11, h1Var2, rVar2, null);
                    r13.t0(objU5);
                }
                r13.v();
                androidx.compose.runtime.j.i(bool13, numValueOf19, (Function2) objU5, r13);
                Boolean bool14 = (Boolean) h1Var3.getValue();
                bool14.getClass();
                Integer numValueOf110 = Integer.valueOf(i11);
                r13.j0(i12);
                if (r15 == 32) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objU6 = r13.U();
                if (z14) {
                    objU6 = new AddItemButtonV2Kt$AddItemButtonV2Impl$4$1(i11, h1Var3, rVar3, dVar);
                    r13.t0(objU6);
                } else {
                    objU6 = new AddItemButtonV2Kt$AddItemButtonV2Impl$4$1(i11, h1Var3, rVar3, dVar);
                    r13.t0(objU6);
                }
                r13.v();
                androidx.compose.runtime.j.i(bool14, numValueOf110, (Function2) objU6, r13);
                Integer numValueOf111 = Integer.valueOf(i11);
                r13.j0(-1224400529);
                h1Var6 = h1Var5;
                boolean zI16 = r13.i(gVar8) | r13.g(h1Var6) | r13.g(h1Var4);
                if (i15 == 32) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                zG = zI16 | z15 | r13.g(h1Var9);
                objU7 = r13.U();
                if (zG) {
                    AddItemButtonV2Kt$AddItemButtonV2Impl$5$1 addItemButtonV2Kt$AddItemButtonV2Impl$5$12 = new AddItemButtonV2Kt$AddItemButtonV2Impl$5$1(gVar8, i2, h1Var4, h1Var9, h1Var6, null);
                    r13.t0(addItemButtonV2Kt$AddItemButtonV2Impl$5$12);
                    objU7 = addItemButtonV2Kt$AddItemButtonV2Impl$5$12;
                } else {
                    AddItemButtonV2Kt$AddItemButtonV2Impl$5$1 addItemButtonV2Kt$AddItemButtonV2Impl$5$13 = new AddItemButtonV2Kt$AddItemButtonV2Impl$5$1(gVar8, i2, h1Var4, h1Var9, h1Var6, null);
                    r13.t0(addItemButtonV2Kt$AddItemButtonV2Impl$5$13);
                    objU7 = addItemButtonV2Kt$AddItemButtonV2Impl$5$13;
                }
                r13.v();
                androidx.compose.runtime.j.i(numValueOf111, aVar2, (Function2) objU7, r13);
                r14 = r13;
            }
            qVar2 = qVarF;
            androidx.compose.ui.q qVarThen112 = qVarThen16.then(qVar2);
            if (zBooleanValue) {
                r15.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar114 = (in.swiggy.android.dls.compose.theme.w) r15.k(in.swiggy.android.dls.compose.theme.i0.b);
                z4 = false;
                r15.s(false);
                qVarD = androidx.compose.foundation.p.d(qVarD, wVar114.j0(), fVarB);
            } else {
                z4 = false;
            }
            qVarThen = qVarThen112.then(qVarD);
            r15.s(z4);
            androidx.compose.ui.q qVarA18 = androidx.compose.ui.draw.n.a(qVarJ2.then(qVarThen), fVarB);
            z0 z0VarD10 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z4);
            iHashCode2 = Long.hashCode(r15.T);
            androidx.compose.runtime.internal.k kVarM18 = r15.m();
            androidx.compose.ui.q qVarD110 = androidx.compose.ui.j.d(r15, qVarA18);
            r15.n0();
            if (r15.S) {
                r15.l(function7);
            } else {
                r15.w0();
            }
            androidx.compose.runtime.j.r(r15, z0VarD10, function8);
            androidx.compose.runtime.j.r(r15, kVarM18, function9);
            if (r15.S) {
                function2 = function10;
                defpackage.w.A(iHashCode2, r15, iHashCode2, function2);
            } else {
                function2 = function10;
                defpackage.w.A(iHashCode2, r15, iHashCode2, function2);
            }
            Function2 function110 = function16;
            androidx.compose.runtime.j.r(r15, qVarD110, function110);
            androidx.compose.ui.q qVarM8 = androidx.compose.foundation.layout.k.m(m(gVar9, wVar6, r15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.f3607c);
            i2 i2VarA8 = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, r15, 48);
            iHashCode3 = Long.hashCode(r15.T);
            androidx.compose.runtime.internal.k kVarM19 = r15.m();
            androidx.compose.ui.q qVarD111 = androidx.compose.ui.j.d(r15, qVarM8);
            r15.n0();
            if (r15.S) {
                r15.l(function7);
            } else {
                r15.w0();
            }
            androidx.compose.runtime.j.r(r15, i2VarA8, function8);
            androidx.compose.runtime.j.r(r15, kVarM19, function9);
            if (r15.S) {
                defpackage.w.A(iHashCode3, r15, iHashCode3, function2);
            } else {
                defpackage.w.A(iHashCode3, r15, iHashCode3, function2);
            }
            androidx.compose.runtime.j.r(r15, qVarD111, function110);
            androidx.compose.ui.q qVarB113 = androidx.compose.ui.draw.n.b(nVar);
            r15.j0(-513135044);
            if (z19) {
                r6 = 0;
                f0VarO = androidx.compose.animation.c0.g(androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, null, 6), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, com.facebook.appevents.cloudbridge.c.e(1.0f, 0.5f));
            } else {
                r6 = 0;
                w1 w1VarI15 = androidx.compose.animation.core.c.i(100, 0, null, 6);
                r15.j0(1849434622);
                objU2 = r15.U();
                if (objU2 == obj3) {
                    objU2 = new in.swiggy.android.dish.dishviewmodels.f0(25);
                    r15.t0(objU2);
                }
                r15.s(false);
                f0VarO = androidx.compose.animation.c0.o(w1VarI15, (Function1) objU2);
            }
            r15.s(r6);
            r15.j0(-513123316);
            if (z19) {
                g0VarR = androidx.compose.animation.g0.b;
                i7 = 6;
            } else {
                i7 = 6;
                w1 w1VarI16 = androidx.compose.animation.core.c.i(100, r6, null, 6);
                r15.j0(1849434622);
                objU3 = r15.U();
                if (objU3 == obj3) {
                    objU3 = new in.swiggy.android.dish.dishviewmodels.f0(26);
                    r15.t0(objU3);
                }
                r15.s(r6);
                g0VarR = androidx.compose.animation.c0.r(w1VarI16, (Function1) objU3);
            }
            r15.s(r6);
            androidx.compose.runtime.internal.f fVarD8 = androidx.compose.runtime.internal.g.d(27794693, new y(gVar9, wVar6, i2, true), r15);
            int i115 = i7;
            z5 = z18;
            androidx.compose.animation.o.e(z5, qVarB113, f0VarO, g0VarR, null, fVarD8, r15, 1573254, 16);
            n1.a(r15, j2.a(nVar, 1.0f));
            r15.s(true);
            if (i2 < 9999) {
                z6 = false;
            } else {
                z6 = false;
            }
            boolean z210 = !z19;
            if (i2 == 0) {
                AddItemButtonV2Variant addItemButtonV2Variant16 = gVar9.f43961j;
                i8 = addItemButtonV2Variant16 != null ? b0.b[addItemButtonV2Variant16.ordinal()] : -1;
                if (i8 != 1) {
                    iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                } else {
                    iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                }
            } else {
                AddItemButtonV2Variant addItemButtonV2Variant17 = gVar9.f43961j;
                i8 = addItemButtonV2Variant17 != null ? b0.b[addItemButtonV2Variant17.ordinal()] : -1;
                if (i8 != 1) {
                    iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                } else {
                    iIntValue = in.swiggy.android.dls.i.ic_add_icon_white;
                }
            }
            androidx.compose.ui.graphics.a0 a0VarN8 = n(gVar9, i2, true, r15);
            if (z5) {
                f4 = 1.0f;
            } else {
                f4 = 1.0f;
            }
            r15.j0(2087696966);
            if (z19) {
                gVar3 = gVar2;
                wVar3 = wVar2;
                gVar4 = gVar10;
                qVarO = androidx.compose.foundation.layout.k.o(wVar3.a(nVar, gVar4), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, m(gVar9, wVar6, r15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
            } else {
                gVar3 = gVar2;
                wVar3 = wVar2;
                gVar4 = gVar10;
                qVarO = androidx.compose.foundation.layout.k.o(wVar3.a(nVar, gVar4), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, m(gVar9, wVar6, r15), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
            }
            r15.s(false);
            i(z6, z210, iIntValue, a0VarN8, f4, qVarO, r15, 0);
            if (num2 == null) {
                gVar5 = gVar3;
                h1Var3 = h1Var7;
                function0 = function6;
                view3 = view9;
                h1Var4 = h1Var14;
                aVar = aVar4;
                nVar3 = nVar;
                if (z19) {
                    r15.j0(294730985);
                    gVar6 = gVar4;
                    function1 = function4;
                    k(z5, i2, gVar, wVar6, wVar3.b(nVar3), r15, i15 | (i5 & 896) | (i13 & 57344));
                    wVar4 = wVar6;
                    r15.s(false);
                    gVar7 = gVar;
                    r0 = r15;
                } else {
                    gVar6 = gVar4;
                    function1 = function4;
                    wVar4 = wVar6;
                    if (wVar4 instanceof in.swiggy.android.dls.addbutton.v) {
                        gVar7 = gVar;
                        ?? r11115 = r15;
                        r11115.j0(295286753);
                        r11115.s(false);
                        r0 = r11115;
                    } else {
                        gVar7 = gVar;
                        ?? r11116 = r15;
                        r11116.j0(295286753);
                        r11116.s(false);
                        r0 = r11116;
                    }
                }
            } else {
                gVar5 = gVar3;
                h1Var3 = h1Var7;
                function0 = function6;
                view3 = view9;
                h1Var4 = h1Var14;
                aVar = aVar4;
                nVar3 = nVar;
                if (z19) {
                    r15.j0(294730985);
                    gVar6 = gVar4;
                    function1 = function4;
                    k(z5, i2, gVar, wVar6, wVar3.b(nVar3), r15, i15 | (i5 & 896) | (i13 & 57344));
                    wVar4 = wVar6;
                    r15.s(false);
                    gVar7 = gVar;
                    r0 = r15;
                } else {
                    gVar6 = gVar4;
                    function1 = function4;
                    wVar4 = wVar6;
                    if (wVar4 instanceof in.swiggy.android.dls.addbutton.v) {
                        gVar7 = gVar;
                        ?? r11117 = r15;
                        r11117.j0(295286753);
                        r11117.s(false);
                        r0 = r11117;
                    } else {
                        gVar7 = gVar;
                        ?? r11118 = r15;
                        r11118.j0(295286753);
                        r11118.s(false);
                        r0 = r11118;
                    }
                }
            }
            r0.j0(2087735891);
            if (aVar != null) {
                androidx.compose.ui.q qVarB114 = wVar3.b(nVar3);
                r0.j0(5004770);
                h1Var5 = r36;
                zG3 = r0.g(h1Var5);
                objU12 = r0.U();
                if (zG3) {
                    objU12 = new androidx.compose.foundation.lazy.o(23, h1Var5);
                    r0.t0(objU12);
                } else {
                    objU12 = new androidx.compose.foundation.lazy.o(23, h1Var5);
                    r0.t0(objU12);
                }
                z7 = false;
                r0.s(false);
                a(aVar, qVarB114, (Function0) objU12, r0, 0);
            } else {
                h1Var5 = r36;
                z7 = false;
            }
            r0.s(z7);
            r0.s(true);
            r0.j0(-1971601136);
            if (i2 > 0) {
                androidx.compose.ui.q qVarC8 = n2.c(n2.s(wVar3.a(nVar3, androidx.compose.ui.b.f6881d), fJ2), 1.0f);
                rVar2 = rVar;
                androidx.compose.ui.q qVarL9 = com.facebook.appevents.codeless.i.L(androidx.compose.foundation.p.n(androidx.compose.ui.focus.t.c(qVarC8, rVar2), z7, 3), 2.0f);
                r0.j0(5004770);
                zI2 = r0.i(context2);
                objU9 = r0.U();
                if (zI2) {
                    objU9 = new d(context2, 4);
                    r0.t0(objU9);
                } else {
                    objU9 = new d(context2, 4);
                    r0.t0(objU9);
                }
                r0.s(false);
                androidx.compose.ui.q qVarB115 = androidx.compose.ui.semantics.r.b(qVarL9, false, (Function1) objU9);
                r0.j0(-1971587775);
                r0.j0(5004770);
                zG2 = r0.g(function0);
                objU10 = r0.U();
                if (zG2) {
                    objU10 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(8, function0);
                    r0.t0(objU10);
                } else {
                    objU10 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(8, function0);
                    r0.t0(objU10);
                }
                r0.s(false);
                androidx.compose.ui.n nVar16 = nVar3;
                androidx.compose.ui.q qVarI10 = androidx.compose.foundation.p.i(nVar16, lVar2, null, false, null, null, (Function0) objU10, 28);
                nVar4 = nVar16;
                r0.s(false);
                androidx.compose.ui.q qVarThen113 = qVarB115.then(qVarI10);
                r0.j0(-1746271574);
                zI3 = r0.i(context2) | r0.h(true) | r0.g(function0);
                objU11 = r0.U();
                if (zI3) {
                    objU11 = new androidx.compose.foundation.pager.s((Object) context2, true, (Object) function0, 3);
                    r0.t0(objU11);
                } else {
                    objU11 = new androidx.compose.foundation.pager.s((Object) context2, true, (Object) function0, 3);
                    r0.t0(objU11);
                }
                z7 = false;
                r0.s(false);
                androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.a(qVarThen113, (Function1) objU11), r0, 0);
            } else {
                wVar4 = wVar4;
                nVar4 = nVar3;
                rVar2 = rVar;
            }
            r0.s(z7);
            androidx.compose.ui.q qVarN9 = androidx.compose.foundation.p.n(androidx.compose.ui.focus.t.c(wVar3.b(wVar3.a(nVar4, gVar5)), rVar3), z7, 3);
            r0.j0(-1971561423);
            if (i2 == 0) {
                nVar5 = nVar4;
                i9 = 5004770;
                z8 = false;
                qVarI = nVar5;
            } else {
                nVar5 = nVar4;
                i9 = 5004770;
                z8 = false;
                qVarI = nVar5;
            }
            r0.s(z8);
            androidx.compose.ui.q qVarThen114 = qVarN9.then(qVarI);
            r0.j0(-1224400529);
            if ((i13 & 458752) == 131072) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (i15 == 32) {
                z10 = true;
            } else {
                z10 = false;
            }
            zI = z9 | z10 | r0.i(context2) | r0.g(function1);
            objU4 = r0.U();
            if (zI) {
                i10 = i9;
                context = context2;
                ?? r11119 = r0;
                androidx.compose.material.g gVar11112 = new androidx.compose.material.g(str, i2, context, function1, 2);
                i11 = i2;
                r11119.t0(gVar11112);
                objU4 = gVar11112;
                r8 = r11119;
            } else {
                i10 = i9;
                context = context2;
                ?? r111110 = r0;
                androidx.compose.material.g gVar11113 = new androidx.compose.material.g(str, i2, context, function1, 2);
                i11 = i2;
                r111110.t0(gVar11113);
                objU4 = gVar11113;
                r8 = r111110;
            }
            r8.s(false);
            androidx.compose.foundation.layout.r.a(androidx.compose.ui.semantics.r.a(qVarThen114, (Function1) objU4), r8, 0);
            r8.j0(-1971535885);
            if (1 <= i11) {
                z11 = false;
            } else {
                z11 = false;
            }
            r8.s(z11);
            r8.j0(-1971500961);
            if (gVar7.f43955d != null) {
                in.swiggy.android.dls.addbutton.g gVar11114 = gVar7;
                i11 = i11;
                gVar8 = gVar11114;
                z12 = false;
            } else {
                in.swiggy.android.dls.addbutton.g gVar11115 = gVar7;
                i11 = i11;
                gVar8 = gVar11115;
                z12 = false;
            }
            r8.s(z12);
            r8.s(true);
            r8.j0(2081281875);
            if (z20) {
                if (str3 == null) {
                    str3 = "";
                }
                if (wVar4 instanceof in.swiggy.android.dls.addbutton.q) {
                    textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                } else {
                    textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                }
                TextStyleV2 textStyleV10 = textStyleV2;
                TextColor textColor8 = gVar8.q;
                com.google.android.gms.dynamite.f.p0(r8).getClass();
                androidx.compose.ui.q qVarO10 = androidx.compose.foundation.layout.k.o(nVar5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                r8.j0(1849434622);
                objU8 = r8.U();
                if (objU8 == obj3) {
                    objU8 = new u(2);
                    r8.t0(objU8);
                }
                r8.s(false);
                androidx.compose.ui.q qVarA19 = androidx.compose.ui.semantics.r.a(qVarO10, (Function1) objU8);
                ?? r213 = r8;
                i12 = -1746271574;
                com.facebook.internal.x.g(str3, textStyleV10, textColor8, qVarA19, 0, null, 0, false, null, false, null, null, null, r213, 0, 0, 8176);
                r13 = r213;
            } else {
                r13 = r8;
                i12 = -1746271574;
            }
            r13.s(false);
            r13.s(true);
            Boolean bool15 = (Boolean) h1Var2.getValue();
            bool15.getClass();
            Integer numValueOf112 = Integer.valueOf(i11);
            r13.j0(i12);
            if (r15 == 32) {
                z13 = true;
            } else {
                z13 = false;
            }
            objU5 = r13.U();
            if (z13) {
                dVar = null;
                objU5 = new AddItemButtonV2Kt$AddItemButtonV2Impl$3$1(i11, h1Var2, rVar2, null);
                r13.t0(objU5);
            } else {
                dVar = null;
                objU5 = new AddItemButtonV2Kt$AddItemButtonV2Impl$3$1(i11, h1Var2, rVar2, null);
                r13.t0(objU5);
            }
            r13.v();
            androidx.compose.runtime.j.i(bool15, numValueOf112, (Function2) objU5, r13);
            Boolean bool16 = (Boolean) h1Var3.getValue();
            bool16.getClass();
            Integer numValueOf113 = Integer.valueOf(i11);
            r13.j0(i12);
            if (r15 == 32) {
                z14 = true;
            } else {
                z14 = false;
            }
            objU6 = r13.U();
            if (z14) {
                objU6 = new AddItemButtonV2Kt$AddItemButtonV2Impl$4$1(i11, h1Var3, rVar3, dVar);
                r13.t0(objU6);
            } else {
                objU6 = new AddItemButtonV2Kt$AddItemButtonV2Impl$4$1(i11, h1Var3, rVar3, dVar);
                r13.t0(objU6);
            }
            r13.v();
            androidx.compose.runtime.j.i(bool16, numValueOf113, (Function2) objU6, r13);
            Integer numValueOf114 = Integer.valueOf(i11);
            r13.j0(-1224400529);
            h1Var6 = h1Var5;
            boolean zI17 = r13.i(gVar8) | r13.g(h1Var6) | r13.g(h1Var4);
            if (i15 == 32) {
                z15 = true;
            } else {
                z15 = false;
            }
            zG = zI17 | z15 | r13.g(h1Var9);
            objU7 = r13.U();
            if (zG) {
                AddItemButtonV2Kt$AddItemButtonV2Impl$5$1 addItemButtonV2Kt$AddItemButtonV2Impl$5$14 = new AddItemButtonV2Kt$AddItemButtonV2Impl$5$1(gVar8, i2, h1Var4, h1Var9, h1Var6, null);
                r13.t0(addItemButtonV2Kt$AddItemButtonV2Impl$5$14);
                objU7 = addItemButtonV2Kt$AddItemButtonV2Impl$5$14;
            } else {
                AddItemButtonV2Kt$AddItemButtonV2Impl$5$1 addItemButtonV2Kt$AddItemButtonV2Impl$5$15 = new AddItemButtonV2Kt$AddItemButtonV2Impl$5$1(gVar8, i2, h1Var4, h1Var9, h1Var6, null);
                r13.t0(addItemButtonV2Kt$AddItemButtonV2Impl$5$15);
                objU7 = addItemButtonV2Kt$AddItemButtonV2Impl$5$15;
            }
            r13.v();
            androidx.compose.runtime.j.i(numValueOf114, aVar2, (Function2) objU7, r13);
            r14 = r13;
        }
        y1 y1VarW = r14.w();
        if (y1VarW != null) {
            y1VarW.e(new androidx.compose.runtime.internal.d(gVar, i2, qVar, haptic, str, i3));
        }
    }

    public static final void f(int i2, in.swiggy.android.dls.addbutton.g gVar, in.swiggy.android.dls.addbutton.w wVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i3) {
        int i4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-185219953);
        if ((i3 & 6) == 0) {
            i4 = (i0Var.e(i2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= i0Var.i(gVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= i0Var.g(wVar) ? 256 : 128;
        }
        int i5 = 1;
        if ((i3 & 3072) == 0) {
            i4 |= i0Var.h(true) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= i0Var.g(qVar) ? 16384 : 8192;
        }
        if ((i4 & 9363) == 9362 && i0Var.I()) {
            i0Var.c0();
        } else {
            androidx.compose.ui.q qVarC = n2.c(qVar, 1.0f);
            float f2 = -2.0f;
            float f3 = p(gVar) ? -2.0f : 0.0f;
            boolean zP = p(gVar);
            if (wVar instanceof in.swiggy.android.dls.addbutton.t) {
                f2 = 0.0f;
            } else if (!zP) {
                f2 = -1.0f;
            }
            androidx.compose.ui.q qVarG = n1.g(qVarC, f3, f2);
            Integer numValueOf = Integer.valueOf(i2);
            i0Var.j0(5004770);
            boolean z = (i4 & 7168) == 2048;
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.dish.dishviewmodels.f0(27);
                i0Var.t0(objU);
            }
            i0Var.s(false);
            androidx.compose.animation.f.b(numValueOf, qVarG, (Function1) objU, null, null, null, androidx.compose.runtime.internal.g.d(784133765, new in.swiggy.android.compose.instamart.print.composable.u(i5, gVar, wVar), i0Var), i0Var, (i4 & 14) | 1572864, 56);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new y0(i2, gVar, wVar, qVar, i3, 10);
        }
    }

    public static final void g(int i2, androidx.compose.ui.q qVar, ItemButtonSize itemButtonSize, boolean z, TextColor textColor, androidx.compose.runtime.m mVar, int i3) {
        TextColor textColor2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1154092954);
        int i4 = 4;
        int i5 = i3 | (i0Var.e(i2) ? 4 : 2) | (i0Var.g(qVar) ? 32 : 16) | (i0Var.e(itemButtonSize == null ? -1 : itemButtonSize.ordinal()) ? 256 : 128) | (i0Var.h(z) ? 2048 : 1024);
        if ((i5 & 9363) == 9362 && i0Var.I()) {
            i0Var.c0();
            textColor2 = textColor;
        } else {
            androidx.compose.ui.q qVarC = n2.c(qVar, 1.0f);
            Integer numValueOf = Integer.valueOf(i2);
            i0Var.j0(5004770);
            int i6 = 0;
            boolean z2 = (i5 & 7168) == 2048;
            Object objU = i0Var.U();
            if (z2 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new androidx.compose.foundation.k(z, i4);
                i0Var.t0(objU);
            }
            i0Var.s(false);
            textColor2 = textColor;
            androidx.compose.animation.f.b(numValueOf, qVarC, (Function1) objU, null, null, null, androidx.compose.runtime.internal.g.d(1075917148, new m(itemButtonSize, textColor2, i6), i0Var), i0Var, (i5 & 14) | 1572864, 56);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.material.a0(i2, qVar, itemButtonSize, z, textColor2, i3);
        }
    }

    public static final void h(androidx.compose.ui.q qVar, int i2, androidx.compose.ui.graphics.a0 a0Var, float f2, androidx.compose.runtime.m mVar, int i3) {
        float f3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(210820899);
        int i4 = i3 | 6 | (i0Var.e(i2) ? 32 : 16) | (i0Var.g(a0Var) ? 256 : 128) | (i0Var.d(f2) ? Barcode.FORMAT_PDF417 : 1024);
        if ((i4 & 1171) == 1170 && i0Var.I()) {
            i0Var.c0();
            f3 = f2;
        } else {
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(i2, i0Var, (i4 >> 3) & 14);
            androidx.compose.ui.graphics.q qVar2 = a0Var != null ? new androidx.compose.ui.graphics.q(a0Var.f7017a, 5) : null;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.foundation.p.a(cVarA0, null, nVar, null, null, f2, qVar2, i0Var, 432 | ((i4 << 6) & 458752), 24);
            f3 = f2;
            qVar = nVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.header.l(qVar, i2, a0Var, f3, i3);
        }
    }

    public static final void i(final boolean z, final boolean z2, final int i2, final androidx.compose.ui.graphics.a0 a0Var, final float f2, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i3) {
        androidx.compose.animation.f0 f0VarO;
        androidx.compose.animation.g0 g0VarR;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-877022745);
        int i4 = i3 | (i0Var.h(z) ? 4 : 2) | (i0Var.h(z2) ? 32 : 16) | (i0Var.e(i2) ? 256 : 128) | (i0Var.g(a0Var) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.d(f2) ? 16384 : 8192) | (i0Var.g(qVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if ((74899 & i4) == 74898 && i0Var.I()) {
            i0Var.c0();
        } else {
            androidx.compose.ui.q qVarB = androidx.compose.ui.draw.n.b(qVar);
            i0Var.j0(-1005259254);
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z2) {
                w1 w1VarI = androidx.compose.animation.core.c.i(100, 0, null, 6);
                i0Var.j0(1849434622);
                Object objU = i0Var.U();
                if (objU == w0Var) {
                    objU = new com.mixpanel.android.sessionreplay.models.a(22);
                    i0Var.t0(objU);
                }
                i0Var.s(false);
                f0VarO = androidx.compose.animation.c0.o(w1VarI, (Function1) objU);
            } else {
                f0VarO = androidx.compose.animation.f0.b;
            }
            i0Var.s(false);
            i0Var.j0(-1005254646);
            if (z2) {
                w1 w1VarI2 = androidx.compose.animation.core.c.i(100, 0, null, 6);
                i0Var.j0(1849434622);
                Object objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = new com.mixpanel.android.sessionreplay.models.a(22);
                    i0Var.t0(objU2);
                }
                i0Var.s(false);
                g0VarR = androidx.compose.animation.c0.r(w1VarI2, (Function1) objU2);
            } else {
                g0VarR = androidx.compose.animation.g0.b;
            }
            androidx.compose.animation.g0 g0Var = g0VarR;
            i0Var.s(false);
            androidx.compose.animation.o.d(z, qVarB, f0VarO, g0Var, null, androidx.compose.runtime.internal.g.d(-2070905153, new z(i2, a0Var, f2), i0Var), i0Var, (i4 & 14) | 196608, 16);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(z, z2, i2, a0Var, f2, qVar, i3) { // from class: in.swiggy.android.dls.compose.addbutton.t

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f44172a;
                public final /* synthetic */ boolean b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ int f44173c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.graphics.a0 f44174d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ float f44175e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f44176f;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    n.i(this.f44172a, this.b, this.f44173c, this.f44174d, this.f44175e, this.f44176f, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void j(int i2, in.swiggy.android.dls.addbutton.g gVar, Function0 function0, androidx.compose.foundation.interaction.l lVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i3) {
        int i4;
        Function0 function1;
        androidx.compose.foundation.interaction.l lVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1829091819);
        if ((i3 & 6) == 0) {
            i4 = (i0Var.e(i2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= i0Var.i(gVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            function1 = function0;
            i4 |= i0Var.i(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        if ((i3 & 3072) == 0) {
            lVar2 = lVar;
            i4 |= i0Var.g(lVar2) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            lVar2 = lVar;
        }
        if ((i3 & 24576) == 0) {
            i4 |= i0Var.g(qVar) ? 16384 : 8192;
        }
        if ((i4 & 9363) == 9362 && i0Var.I()) {
            i0Var.c0();
        } else {
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVar, lVar2, null, false, null, null, function1, 28);
            i0Var.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarI);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6888k, i0Var, 54);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            Function2 function3 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                defpackage.w.A(iHashCode, i0Var, iHashCode, function3);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            String quantityString = ((Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c)).getQuantityString(in.swiggy.android.dls.n.options_text, i2, Integer.valueOf(i2));
            quantityString.getClass();
            com.facebook.internal.x.g(quantityString, TextStyleV2.BODY3_NEUTRAL_MEDIUM, l(gVar, i0Var), null, 0, null, 0, false, null, false, null, null, null, i0Var, 48, 0, 8184);
            i0Var = i0Var;
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_generic_chevron_down_12dp, i0Var, 0), null, n2.o(androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, 3.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(l(gVar, i0Var), i0Var), 5), i0Var, 432, 56);
            i0Var.s(true);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q1(i2, gVar, function0, lVar, qVar, i3);
        }
    }

    public static final void k(boolean z, int i2, in.swiggy.android.dls.addbutton.g gVar, in.swiggy.android.dls.addbutton.w wVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i3) {
        boolean z2;
        androidx.compose.ui.q qVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1346748706);
        int i4 = (i0Var.h(z) ? 4 : 2) | i3 | (i0Var.e(i2) ? 32 : 16);
        if ((i3 & 384) == 0) {
            i4 |= i0Var.i(gVar) ? 256 : 128;
        }
        int i5 = i4 | (i0Var.g(wVar) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.h(true) ? 16384 : 8192) | (i0Var.g(qVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if ((74899 & i5) == 74898 && i0Var.I()) {
            i0Var.c0();
            z2 = z;
            qVar2 = qVar;
        } else {
            z2 = z;
            androidx.compose.animation.o.d(z2, qVar, androidx.compose.animation.c0.g(androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, null, 6), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f1.b), androidx.compose.animation.g0.b, null, androidx.compose.runtime.internal.g.d(1481333066, new a0(i2, gVar, wVar), i0Var), i0Var, (i5 & 14) | 196608 | ((i5 >> 12) & 112), 16);
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.layout.x(z2, i2, gVar, wVar, qVar2, i3);
        }
    }

    public static final TextColor l(in.swiggy.android.dls.addbutton.g gVar, androidx.compose.runtime.m mVar) {
        TextColor textColor;
        i0 i0Var = (i0) mVar;
        i0Var.j0(1542949240);
        AddItemButtonV2Variant addItemButtonV2Variant = gVar.f43961j;
        int i2 = addItemButtonV2Variant == null ? -1 : b0.b[addItemButtonV2Variant.ordinal()];
        if (i2 == 1 || i2 == 2) {
            textColor = TextColor.TEXT_COLOR_BUTTON_PRIMARY;
        } else {
            textColor = i2 != 6 ? TextColor.TEXT_COLOR_ADD_BUTTON : TextColor.TEXT_COLOR_BUTTON_TERTIARY;
        }
        i0Var.s(false);
        return textColor;
    }

    public static final float m(in.swiggy.android.dls.addbutton.g gVar, in.swiggy.android.dls.addbutton.w wVar, androidx.compose.runtime.m mVar) {
        float f2;
        i0 i0Var = (i0) mVar;
        i0Var.j0(-431869283);
        if ((wVar instanceof in.swiggy.android.dls.addbutton.s) || (wVar instanceof in.swiggy.android.dls.addbutton.q) || wVar.equals(in.swiggy.android.dls.addbutton.t.f43984c) || wVar.equals(in.swiggy.android.dls.addbutton.p.f43980c)) {
            i0Var.j0(1585455459);
            i0Var.j0(1043118094);
            com.swiggy.gandalf.widgets.v2.h.u(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a), false);
            f2 = 16.0f;
        } else {
            if (!wVar.equals(in.swiggy.android.dls.addbutton.u.f43985c) && !wVar.equals(in.swiggy.android.dls.addbutton.r.f43982c) && !(wVar instanceof in.swiggy.android.dls.addbutton.v)) {
                throw defpackage.w.y(1585450454, i0Var, false);
            }
            i0Var.j0(1585458512);
            if (o(gVar.f43961j)) {
                i0Var.j0(1904608865);
                i0Var.j0(1043118094);
                com.swiggy.gandalf.widgets.v2.h.u(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a), false);
                f2 = 8.0f;
            } else {
                i0Var.j0(1904650498);
                i0Var.j0(1043118094);
                com.swiggy.gandalf.widgets.v2.h.u(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a), false);
                f2 = 12.0f;
            }
            i0Var.s(false);
        }
        i0Var.s(false);
        return f2;
    }

    public static final androidx.compose.ui.graphics.a0 n(in.swiggy.android.dls.addbutton.g gVar, int i2, boolean z, androidx.compose.runtime.m mVar) {
        androidx.compose.ui.graphics.a0 a0Var;
        i0 i0Var = (i0) mVar;
        i0Var.j0(-1641613017);
        in.swiggy.android.dls.addbutton.n nVar = gVar.p;
        i0Var.j0(-1337106750);
        if (z && nVar != null) {
            if (!nVar.f43979a) {
                i0Var.j0(1499456309);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                long jS1 = wVar.s1();
                i0Var.s(false);
                i0Var.s(false);
                i0Var.s(false);
                return new androidx.compose.ui.graphics.a0(jS1);
            }
            if (i2 >= nVar.b) {
                i0Var.j0(1499552719);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                long jO1 = wVar2.O1();
                i0Var.s(false);
                i0Var.s(false);
                i0Var.s(false);
                return new androidx.compose.ui.graphics.a0(jO1);
            }
            i0Var.j0(1499600955);
            i0Var.s(false);
        }
        i0Var.s(false);
        AddItemButtonV2Variant addItemButtonV2Variant = gVar.f43961j;
        int i3 = addItemButtonV2Variant == null ? -1 : b0.b[addItemButtonV2Variant.ordinal()];
        if (i3 == 1 || i3 == 2) {
            i0Var.j0(1499742934);
            i0Var.s(false);
            a0Var = null;
        } else if (i3 == 3 || i3 == 4) {
            i0Var.j0(-1337090250);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jC1 = wVar3.c1();
            i0Var.s(false);
            a0Var = new androidx.compose.ui.graphics.a0(jC1);
        } else {
            i0Var.j0(-1337088752);
            long jE = androidx.compose.ui.text.android.k.e(l(gVar, i0Var), i0Var);
            i0Var.s(false);
            a0Var = new androidx.compose.ui.graphics.a0(jE);
        }
        i0Var.s(false);
        return a0Var;
    }

    public static final boolean o(AddItemButtonV2Variant addItemButtonV2Variant) {
        int i2 = addItemButtonV2Variant == null ? -1 : b0.b[addItemButtonV2Variant.ordinal()];
        return i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
    }

    public static final boolean p(in.swiggy.android.dls.addbutton.g gVar) {
        return gVar.f43961j == AddItemButtonV2Variant.DROP_SHADOW || gVar.f43962k == ThemeType.POP;
    }

    public static final long q(in.swiggy.android.dls.addbutton.g gVar, int i2, androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        i0Var.j0(1201322449);
        Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
        long jB = androidx.compose.ui.graphics.i0.b(kotlin.jvm.internal.m.R(i2, context, kotlin.jvm.internal.u.k0(gVar.f43962k, context)));
        i0Var.s(false);
        return jB;
    }
}
