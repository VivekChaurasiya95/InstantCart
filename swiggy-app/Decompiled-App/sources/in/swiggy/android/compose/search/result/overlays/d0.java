package in.swiggy.android.compose.search.result.overlays;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.compose.screen.host.le;
import in.swiggy.android.dls.theme.ThemeColorMode;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.animation.core.s f37023a = new androidx.compose.animation.core.s(0.67f, 0.9f, 0.2f, 1.0f);
    public static final androidx.compose.animation.core.s b = new androidx.compose.animation.core.s(0.61f, 0.61f, 0.8f, 0.8f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.compose.animation.core.x f37024c = new androidx.compose.animation.core.x(15);

    /* JADX WARN: Code duplicated, block: B:102:0x016b  */
    /* JADX WARN: Code duplicated, block: B:107:0x019f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:110:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:113:0x01d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:114:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:117:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:118:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:121:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:122:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:128:0x0229  */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    public static final void a(final e0 e0Var, final Function0 function0, final Function0 function1, final Function1 function2, final Function0 function3, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        final androidx.compose.ui.q qVar2;
        y1 y1VarW;
        Function2 function4;
        TriggerPresentation triggerPresentation;
        t0 t0Var;
        boolean z;
        boolean zH;
        Object objU;
        s0 s0Var;
        h1 h1Var;
        boolean zG;
        Object objU2;
        boolean z2;
        boolean z3;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2045324160);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var.g(e0Var) : i0Var.i(e0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            qVar2 = qVar;
            i3 |= i0Var.g(qVar2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        } else {
            qVar2 = qVar;
        }
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            q qVar3 = e0Var.f37026a;
            if (qVar3 == null) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i4 = 0;
                function4 = new Function2() { // from class: in.swiggy.android.compose.search.result.overlays.u
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i5 = i4;
                        int i6 = i2;
                        switch (i5) {
                            case 0:
                                ((Integer) obj2).getClass();
                                d0.a(e0Var, function0, function1, function2, function3, qVar2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i6 | 1));
                                break;
                            case 1:
                                ((Integer) obj2).getClass();
                                d0.a(e0Var, function0, function1, function2, function3, qVar2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i6 | 1));
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                d0.a(e0Var, function0, function1, function2, function3, qVar2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i6 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                h1 h1VarW = androidx.compose.runtime.t.w(function3, i0Var);
                h1 h1VarW2 = androidx.compose.runtime.t.w(e0Var, i0Var);
                h1 h1VarW3 = androidx.compose.runtime.t.w(function0, i0Var);
                h1 h1VarW4 = androidx.compose.runtime.t.w(function1, i0Var);
                boolean zG2 = i0Var.g(h1VarW2) | i0Var.g(h1VarW);
                Object objU3 = i0Var.U();
                w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (zG2 || objU3 == w0Var) {
                    objU3 = new w(h1VarW2, h1VarW, 0);
                    i0Var.t0(objU3);
                }
                Function0 function5 = (Function0) objU3;
                if (e0Var.b) {
                    triggerPresentation = e0Var.f37027c ? TriggerPresentation.Expanded : TriggerPresentation.Collapsed;
                } else {
                    triggerPresentation = TriggerPresentation.Hidden;
                }
                Object objU4 = i0Var.U();
                if (objU4 == w0Var) {
                    objU4 = new t0();
                    i0Var.t0(objU4);
                }
                t0 t0Var2 = (t0) objU4;
                boolean zE = i0Var.e(triggerPresentation.ordinal());
                Object objU5 = i0Var.U();
                if (zE || objU5 == w0Var) {
                    objU5 = t0Var2.f37145a;
                    i0Var.t0(objU5);
                }
                s0 s0Var2 = (s0) objU5;
                boolean z4 = triggerPresentation == TriggerPresentation.Collapsed && e0Var.f37028d;
                boolean zE2 = i0Var.e(triggerPresentation.ordinal());
                Object objU6 = i0Var.U();
                if (zE2 || objU6 == w0Var) {
                    objU6 = androidx.compose.animation.core.c.a(z4 ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    i0Var.t0(objU6);
                }
                androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) objU6;
                h1 h1VarW5 = androidx.compose.runtime.t.w(function2, i0Var);
                TriggerPresentation triggerPresentation2 = TriggerPresentation.Hidden;
                TriggerPresentation triggerPresentation3 = triggerPresentation;
                if (triggerPresentation == triggerPresentation2) {
                    if (s0Var2 != null) {
                        t0Var = t0Var2;
                        z3 = true;
                        boolean z5 = s0Var2.o;
                        z = z5 ? z3 : false;
                        zH = i0Var.h(z4) | i0Var.e(triggerPresentation3.ordinal()) | i0Var.g(s0Var2) | i0Var.g(h1VarW5) | i0Var.i(bVar) | i0Var.h(z);
                        objU = i0Var.U();
                        if (!zH || objU == w0Var) {
                            s0Var = s0Var2;
                            objU = new SearchContextualTriggerKt$SearchContextualTrigger$2$1(z4, triggerPresentation3, s0Var, h1VarW5, bVar, z, null);
                            h1Var = h1VarW5;
                            i0Var.t0(objU);
                        } else {
                            s0Var = s0Var2;
                            h1Var = h1VarW5;
                        }
                        androidx.compose.runtime.j.g(i0Var, triggerPresentation3, (Function2) objU);
                        Unit unit = Unit.f87273a;
                        zG = i0Var.g(h1Var);
                        objU2 = i0Var.U();
                        if (zG || objU2 == w0Var) {
                            objU2 = new androidx.compose.foundation.text.n(17, h1Var);
                            i0Var.t0(objU2);
                        }
                        androidx.compose.runtime.j.e(unit, (Function1) objU2, i0Var);
                        if (e0Var.f37030f) {
                            if (triggerPresentation3 == triggerPresentation2) {
                                if (s0Var != null) {
                                    if (((Number) bVar.d()).floatValue() == 1.0f) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                    }
                                }
                            }
                            com.facebook.appevents.internal.e.e(ThemeColorMode.Dark, androidx.compose.runtime.internal.g.d(-1925555659, new a0(qVar, qVar3, triggerPresentation3, bVar, s0Var, t0Var, e0Var, function3, function5, h1VarW3, h1VarW4, 0), i0Var), i0Var, 54);
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW == null) {
                            return;
                        }
                        final int i5 = 1;
                        function4 = new Function2() { // from class: in.swiggy.android.compose.search.result.overlays.u
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int i6 = i5;
                                int i7 = i2;
                                switch (i6) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        d0.a(e0Var, function0, function1, function2, function3, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                                        break;
                                    case 1:
                                        ((Integer) obj2).getClass();
                                        d0.a(e0Var, function0, function1, function2, function3, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        d0.a(e0Var, function0, function1, function2, function3, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i7 | 1));
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                    } else {
                        t0Var = t0Var2;
                        z3 = true;
                    }
                    if (z5) {
                    }
                    zH = i0Var.h(z4) | i0Var.e(triggerPresentation3.ordinal()) | i0Var.g(s0Var2) | i0Var.g(h1VarW5) | i0Var.i(bVar) | i0Var.h(z);
                    objU = i0Var.U();
                    if (zH) {
                        s0Var = s0Var2;
                        objU = new SearchContextualTriggerKt$SearchContextualTrigger$2$1(z4, triggerPresentation3, s0Var, h1VarW5, bVar, z, null);
                        h1Var = h1VarW5;
                        i0Var.t0(objU);
                    } else {
                        s0Var = s0Var2;
                        objU = new SearchContextualTriggerKt$SearchContextualTrigger$2$1(z4, triggerPresentation3, s0Var, h1VarW5, bVar, z, null);
                        h1Var = h1VarW5;
                        i0Var.t0(objU);
                    }
                    androidx.compose.runtime.j.g(i0Var, triggerPresentation3, (Function2) objU);
                    Unit unit2 = Unit.f87273a;
                    zG = i0Var.g(h1Var);
                    objU2 = i0Var.U();
                    if (zG) {
                        objU2 = new androidx.compose.foundation.text.n(17, h1Var);
                        i0Var.t0(objU2);
                    } else {
                        objU2 = new androidx.compose.foundation.text.n(17, h1Var);
                        i0Var.t0(objU2);
                    }
                    androidx.compose.runtime.j.e(unit2, (Function1) objU2, i0Var);
                    if (e0Var.f37030f) {
                        if (triggerPresentation3 == triggerPresentation2) {
                            if (s0Var != null) {
                                if (((Number) bVar.d()).floatValue() == 1.0f) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                }
                            }
                        }
                        com.facebook.appevents.internal.e.e(ThemeColorMode.Dark, androidx.compose.runtime.internal.g.d(-1925555659, new a0(qVar, qVar3, triggerPresentation3, bVar, s0Var, t0Var, e0Var, function3, function5, h1VarW3, h1VarW4, 0), i0Var), i0Var, 54);
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW == null) {
                        return;
                    }
                    final int i6 = 1;
                    function4 = new Function2() { // from class: in.swiggy.android.compose.search.result.overlays.u
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i7 = i6;
                            int i8 = i2;
                            switch (i7) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    d0.a(e0Var, function0, function1, function2, function3, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i8 | 1));
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    d0.a(e0Var, function0, function1, function2, function3, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i8 | 1));
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    d0.a(e0Var, function0, function1, function2, function3, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i8 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                } else {
                    t0Var = t0Var2;
                }
                zH = i0Var.h(z4) | i0Var.e(triggerPresentation3.ordinal()) | i0Var.g(s0Var2) | i0Var.g(h1VarW5) | i0Var.i(bVar) | i0Var.h(z);
                objU = i0Var.U();
                if (zH) {
                    s0Var = s0Var2;
                    objU = new SearchContextualTriggerKt$SearchContextualTrigger$2$1(z4, triggerPresentation3, s0Var, h1VarW5, bVar, z, null);
                    h1Var = h1VarW5;
                    i0Var.t0(objU);
                } else {
                    s0Var = s0Var2;
                    objU = new SearchContextualTriggerKt$SearchContextualTrigger$2$1(z4, triggerPresentation3, s0Var, h1VarW5, bVar, z, null);
                    h1Var = h1VarW5;
                    i0Var.t0(objU);
                }
                androidx.compose.runtime.j.g(i0Var, triggerPresentation3, (Function2) objU);
                Unit unit3 = Unit.f87273a;
                zG = i0Var.g(h1Var);
                objU2 = i0Var.U();
                if (zG) {
                    objU2 = new androidx.compose.foundation.text.n(17, h1Var);
                    i0Var.t0(objU2);
                } else {
                    objU2 = new androidx.compose.foundation.text.n(17, h1Var);
                    i0Var.t0(objU2);
                }
                androidx.compose.runtime.j.e(unit3, (Function1) objU2, i0Var);
                if (e0Var.f37030f) {
                    if (triggerPresentation3 == triggerPresentation2) {
                        if (s0Var != null) {
                            if (((Number) bVar.d()).floatValue() == 1.0f) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                            }
                        }
                    }
                    com.facebook.appevents.internal.e.e(ThemeColorMode.Dark, androidx.compose.runtime.internal.g.d(-1925555659, new a0(qVar, qVar3, triggerPresentation3, bVar, s0Var, t0Var, e0Var, function3, function5, h1VarW3, h1VarW4, 0), i0Var), i0Var, 54);
                }
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i7 = 1;
                function4 = new Function2() { // from class: in.swiggy.android.compose.search.result.overlays.u
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i8 = i7;
                        int i9 = i2;
                        switch (i8) {
                            case 0:
                                ((Integer) obj2).getClass();
                                d0.a(e0Var, function0, function1, function2, function3, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i9 | 1));
                                break;
                            case 1:
                                ((Integer) obj2).getClass();
                                d0.a(e0Var, function0, function1, function2, function3, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i9 | 1));
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                d0.a(e0Var, function0, function1, function2, function3, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i9 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            }
            y1VarW.f6839d = function4;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i8 = 2;
            function4 = new Function2() { // from class: in.swiggy.android.compose.search.result.overlays.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i9 = i8;
                    int i10 = i2;
                    switch (i9) {
                        case 0:
                            ((Integer) obj2).getClass();
                            d0.a(e0Var, function0, function1, function2, function3, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i10 | 1));
                            break;
                        case 1:
                            ((Integer) obj2).getClass();
                            d0.a(e0Var, function0, function1, function2, function3, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i10 | 1));
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            d0.a(e0Var, function0, function1, function2, function3, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i10 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00e0  */
    public static final void b(final q qVar, final boolean z, final androidx.compose.ui.q qVar2, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.ui.q qVar3;
        y1 y1VarW;
        Function2 function2;
        int i3;
        float fIntBitsToFloat;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1607017514);
        int i4 = 4;
        int i5 = (i0Var.g(qVar) ? 4 : 2) | i2 | (i0Var.h(z) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i5 |= i0Var.g(qVar2) ? 256 : 128;
        }
        int i6 = i5;
        int i7 = 0;
        if (i0Var.Z(i6 & 1, (i6 & 147) != 146)) {
            int i8 = qVar.q;
            boolean z2 = qVar.f37121m;
            in.swiggy.android.dls.imageloading.a aVar = qVar.p;
            String str = qVar.f37119k;
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(i8, i0Var, 0);
            boolean z3 = qVar.f37120l;
            androidx.compose.ui.q qVarA = androidx.compose.ui.n.b;
            androidx.compose.ui.layout.n nVar = androidx.compose.ui.layout.o.b;
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            MapBuilder mapBuilderB = null;
            if (z3) {
                i0Var.j0(1324372588);
                i0Var.s(false);
                str.getClass();
                com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str), "remote_lottie_images/", i0Var, 48, 60);
                com.airbnb.lottie.j value = lVarG.getValue();
                int i9 = i6 & 112;
                z2 z2Var = AndroidCompositionLocals_androidKt.b;
                Context context = (Context) i0Var.k(z2Var);
                boolean zG = i0Var.g(context);
                Object objU = i0Var.U();
                if (zG || objU == w0Var) {
                    Object systemService = context.getSystemService("accessibility");
                    objU = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
                    i0Var.t0(objU);
                }
                AccessibilityManager accessibilityManager = (AccessibilityManager) objU;
                boolean zG2 = i0Var.g(accessibilityManager);
                Object objU2 = i0Var.U();
                if (zG2 || objU2 == w0Var) {
                    objU2 = com.airbnb.lottie.compose.a.c(accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled(), i0Var);
                }
                h1 h1Var = (h1) objU2;
                boolean zG3 = i0Var.g(h1Var) | i0Var.i(accessibilityManager);
                Object objU3 = i0Var.U();
                if (zG3 || objU3 == w0Var) {
                    objU3 = new y(accessibilityManager, h1Var, 0);
                    i0Var.t0(objU3);
                }
                androidx.compose.runtime.j.e(accessibilityManager, (Function1) objU3, i0Var);
                Object objU4 = i0Var.U();
                if (objU4 == w0Var) {
                    objU4 = androidx.compose.runtime.t.p(Boolean.FALSE);
                    i0Var.t0(objU4);
                }
                h1 h1Var2 = (h1) objU4;
                com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(value, z && !((Boolean) h1Var2.getValue()).booleanValue(), false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Integer.MAX_VALUE, i0Var, 696);
                Boolean boolValueOf = Boolean.valueOf(z);
                Boolean bool = (Boolean) h1Var.getValue();
                bool.getClass();
                boolean zG4 = i0Var.g(h1Var) | (((i9 ^ 48) > 32 && i0Var.h(z)) || (i6 & 48) == 32) | i0Var.g(fVarA);
                Object objU5 = i0Var.U();
                if (zG4 || objU5 == w0Var) {
                    SearchContextualTriggerKt$rememberTriggerLottieAnimation$2$1 searchContextualTriggerKt$rememberTriggerLottieAnimation$2$1 = new SearchContextualTriggerKt$rememberTriggerLottieAnimation$2$1(z, fVarA, h1Var2, h1Var, null);
                    i0Var.t0(searchContextualTriggerKt$rememberTriggerLottieAnimation$2$1);
                    objU5 = searchContextualTriggerKt$rememberTriggerLottieAnimation$2$1;
                }
                androidx.compose.runtime.j.i(boolValueOf, bool, (Function2) objU5, i0Var);
                com.airbnb.lottie.j value2 = lVarG.getValue();
                if (value2 == null) {
                    i0Var.j0(1343276946);
                    androidx.compose.ui.q qVarB = androidx.compose.ui.draw.n.b(qVar2);
                    Object objU6 = i0Var.U();
                    if (objU6 == w0Var) {
                        objU6 = new le(29);
                        i0Var.t0(objU6);
                    }
                    androidx.compose.foundation.p.a(cVarA0, null, androidx.compose.ui.semantics.r.a(qVarB, (Function1) objU6), null, nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    i0Var.s(false);
                    qVar3 = qVar2;
                } else {
                    i0Var.j0(1343433403);
                    float fWidth = value2.f14299k.width();
                    int iHeight = value2.f14299k.height();
                    if (iHeight < 1) {
                        iHeight = 1;
                    }
                    float f2 = fWidth / iHeight;
                    Context context2 = (Context) i0Var.k(z2Var);
                    boolean zG5 = i0Var.g(value2) | i0Var.g(context2);
                    Object objU7 = i0Var.U();
                    if (zG5 || objU7 == w0Var) {
                        if (!value2.f14294f.isEmpty() && value2.f14296h.e() <= 0) {
                            in.swiggy.android.dls.utils.a aVar2 = new in.swiggy.android.dls.utils.a(context2);
                            MapBuilder mapBuilder = new MapBuilder();
                            for (com.airbnb.lottie.model.c cVar : value2.f14294f.values()) {
                                String str2 = cVar.f14345c;
                                String str3 = cVar.f14344a;
                                str2.getClass();
                                if (StringsKt.K(str2, "Bold", false) && StringsKt.K(str2, "Italic", false)) {
                                    i3 = 3;
                                } else if (StringsKt.K(str2, "Bold", false)) {
                                    i3 = 1;
                                } else {
                                    i3 = StringsKt.K(str2, "Italic", false) ? 2 : 0;
                                }
                                Typeface typefaceCreate = Typeface.create(aVar2.a(str3), i3);
                                String str4 = cVar.b;
                                str4.getClass();
                                typefaceCreate.getClass();
                                mapBuilder.put(str4, typefaceCreate);
                                mapBuilder.put(defpackage.w.p(new StringBuilder(), str3, "-", str2), typefaceCreate);
                            }
                            mapBuilderB = mapBuilder.b();
                        }
                        MapBuilder mapBuilder2 = mapBuilderB;
                        i0Var.t0(mapBuilder2);
                        objU7 = mapBuilder2;
                    }
                    Map map = (Map) objU7;
                    if (z2) {
                        qVarA = androidx.compose.foundation.layout.c.a(f2, qVarA, false);
                    }
                    qVar3 = qVar2;
                    androidx.compose.ui.q qVarB2 = androidx.compose.ui.draw.n.b(qVar3.then(qVarA));
                    Object objU8 = i0Var.U();
                    if (objU8 == w0Var) {
                        objU8 = new x(i7);
                        i0Var.t0(objU8);
                    }
                    androidx.compose.foundation.layout.z2.a(androidx.compose.ui.semantics.r.a(qVarB2, (Function1) objU8), null, false, androidx.compose.runtime.internal.g.d(-1955200059, new com.swiggy.android.dw.renderer.compose.view.l(f2, fVarA, map, lVarG), i0Var), i0Var, 3072, 6);
                    i0Var.s(false);
                }
            } else {
                i0Var.j0(1341909350);
                boolean zG6 = i0Var.g(str) | i0Var.g(aVar);
                Object objU9 = i0Var.U();
                if (zG6 || objU9 == w0Var) {
                    objU9 = androidx.compose.runtime.t.p(null);
                    i0Var.t0(objU9);
                }
                h1 h1Var3 = (h1) objU9;
                boolean zG7 = i0Var.g(h1Var3) | ((i6 & 14) == 4);
                Object objU10 = i0Var.U();
                if (zG7 || objU10 == w0Var) {
                    objU10 = new in.swiggy.android.compose.search.result.l0(i4, qVar, h1Var3);
                    i0Var.t0(objU10);
                }
                androidx.compose.runtime.j.d(str, aVar, (Function1) objU10, i0Var);
                androidx.compose.ui.graphics.painter.c cVar2 = (androidx.compose.ui.graphics.painter.c) h1Var3.getValue();
                androidx.compose.ui.graphics.painter.c cVar3 = cVar2 == null ? cVarA0 : cVar2;
                long jI = cVar3.i();
                int i10 = (int) (jI >> 32);
                if (Float.intBitsToFloat(i10) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    int i11 = (int) (jI & 4294967295L);
                    if (Float.intBitsToFloat(i11) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        fIntBitsToFloat = Float.intBitsToFloat(i10) / Float.intBitsToFloat(i11);
                    } else {
                        fIntBitsToFloat = 1.0f;
                    }
                } else {
                    fIntBitsToFloat = 1.0f;
                }
                if (z2) {
                    qVarA = androidx.compose.foundation.layout.c.a(fIntBitsToFloat, qVarA, false);
                }
                androidx.compose.ui.q qVarB3 = androidx.compose.ui.draw.n.b(qVar2.then(qVarA));
                Object objU11 = i0Var.U();
                if (objU11 == w0Var) {
                    objU11 = new le(28);
                    i0Var.t0(objU11);
                }
                androidx.compose.foundation.p.a(cVar3, null, androidx.compose.ui.semantics.r.a(qVarB3, (Function1) objU11), null, nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i12 = 0;
                function2 = new Function2() { // from class: in.swiggy.android.compose.search.result.overlays.v
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i13 = i12;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        ((Integer) obj2).getClass();
                        switch (i13) {
                            case 0:
                                d0.b(qVar, z, qVar2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                break;
                            default:
                                d0.b(qVar, z, qVar2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            }
            y1VarW.f6839d = function2;
        }
        qVar3 = qVar2;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i13 = 1;
            final androidx.compose.ui.q qVar4 = qVar3;
            function2 = new Function2() { // from class: in.swiggy.android.compose.search.result.overlays.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i14 = i13;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i14) {
                        case 0:
                            d0.b(qVar, z, qVar4, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            d0.b(qVar, z, qVar4, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void c(Ref$BooleanRef ref$BooleanRef, h1 h1Var, Drawable drawable) {
        if (ref$BooleanRef.f87424a) {
            h1Var.setValue(drawable != null ? new androidx.compose.ui.graphics.painter.a(new androidx.compose.ui.graphics.i(com.facebook.appevents.iap.t.S(drawable, 0, 0, 7))) : null);
        }
    }

    public static final float d(float f2, float f3, float f4) {
        return kotlin.ranges.r.c((f2 - f3) / (f4 - f3), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
    }
}
