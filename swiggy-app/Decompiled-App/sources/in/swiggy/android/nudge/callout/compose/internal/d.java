package in.swiggy.android.nudge.callout.compose.internal;

import androidx.camera.core.impl.utils.executor.i;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.p;
import androidx.compose.foundation.text.selection.q0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import coil.compose.l;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.FloatyWidgetPosition;
import in.swiggy.dls.common_component_kit.model.g;
import in.swiggy.dls.common_component_kit.model.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d {
    public static final void a(k kVar, q qVar, boolean z, m mVar, int i2) {
        i0 i0Var;
        boolean z2;
        kVar.getClass();
        g gVar = kVar.f79666i;
        g gVar2 = kVar.f79665h;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-549633217);
        int i3 = (i0Var2.g(kVar) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(null) ? 32 : 16;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.h(z) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 1171) != 1170)) {
            q qVarM = androidx.compose.foundation.layout.k.m(in.swiggy.android.nudge.callout.compose.a.f60473i, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVar);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6888k, i0Var2, 54);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = j.d(i0Var2, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            in.swiggy.android.dls.imageloading.e eVar = kVar.f79660c;
            FloatyWidgetPosition floatyWidgetPosition = kVar.s;
            FloatyWidgetPosition floatyWidgetPosition2 = kVar.r;
            int i4 = (i3 << 6) & 458752;
            int i5 = 3072 | i4;
            b(eVar, gVar2, floatyWidgetPosition2 == null ? FloatyWidgetPosition.LEFT : floatyWidgetPosition2, IconSlot.Info, null, z, i0Var2, i5, 16);
            DoTextInfoV2 doTextInfoV2 = kVar.f79659a;
            if (StringsKt.T(doTextInfoV2.f79601a)) {
                doTextInfoV2 = null;
            }
            if (doTextInfoV2 == null) {
                i0Var2.j0(957894772);
            } else {
                i0Var2.j0(957894773);
                d(doTextInfoV2, 2, i0Var2, 48);
            }
            i0Var2.s(false);
            in.swiggy.android.dls.imageloading.e eVar2 = kVar.f79660c;
            if (floatyWidgetPosition2 == null) {
                floatyWidgetPosition2 = FloatyWidgetPosition.LEFT;
            }
            b(eVar2, gVar2, floatyWidgetPosition2, IconSlot.InfoEnd, null, z, i0Var2, i5, 16);
            if (Intrinsics.e(kVar.p, Boolean.TRUE)) {
                i0Var2.j0(958276569);
                float f2 = in.swiggy.android.nudge.callout.compose.a.f60476l;
                n nVar = n.b;
                n1.a(i0Var2, n2.s(nVar, f2));
                q qVarG = n2.g(n2.s(nVar, in.swiggy.android.nudge.callout.compose.a.f60474j), in.swiggy.android.nudge.callout.compose.a.f60475k);
                i0Var2.j0(468356887);
                w wVar = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(false);
                r.a(p.d(qVarG, wVar.d(), androidx.compose.ui.graphics.i0.b), i0Var2, 0);
                h.v(nVar, in.swiggy.android.nudge.callout.compose.a.f60477m, i0Var2, false);
            } else {
                i0Var2.j0(955735871);
                i0Var2.s(false);
            }
            b(kVar.f79661d, gVar, floatyWidgetPosition == null ? FloatyWidgetPosition.RIGHT : floatyWidgetPosition, IconSlot.SubInfoStart, null, z, i0Var2, i5, 16);
            DoTextInfoV2 doTextInfoV3 = kVar.b;
            if (StringsKt.T(doTextInfoV3.f79601a)) {
                doTextInfoV3 = null;
            }
            if (doTextInfoV3 == null) {
                i0Var2.j0(959068308);
                i0Var2.s(false);
                z2 = true;
            } else {
                i0Var2.j0(959068309);
                z2 = true;
                d(doTextInfoV3, 1, i0Var2, 48);
                i0Var2.s(false);
            }
            in.swiggy.android.dls.imageloading.e eVar3 = kVar.f79661d;
            if (floatyWidgetPosition == null) {
                floatyWidgetPosition = FloatyWidgetPosition.RIGHT;
            }
            b(eVar3, gVar, floatyWidgetPosition, IconSlot.SubInfoEnd, null, z, i0Var2, 3072 | ((i3 << 9) & 57344) | i4, 0);
            i0Var = i0Var2;
            i0Var.s(z2);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q0(kVar, qVar, z, i2, 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0142  */
    /* JADX WARN: Code duplicated, block: B:104:0x014a  */
    /* JADX WARN: Code duplicated, block: B:105:0x015c  */
    /* JADX WARN: Code duplicated, block: B:110:0x016b  */
    /* JADX WARN: Code duplicated, block: B:115:0x019e  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:119:0x01c0 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0090  */
    /* JADX WARN: Code duplicated, block: B:52:0x0096  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00da  */
    /* JADX WARN: Code duplicated, block: B:82:0x00df  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:87:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:92:0x0102  */
    /* JADX WARN: Code duplicated, block: B:94:0x0108  */
    /* JADX WARN: Code duplicated, block: B:95:0x0119  */
    /* JADX WARN: Code duplicated, block: B:97:0x0130  */
    /* JADX WARN: Code duplicated, block: B:98:0x0133  */
    /* JADX WARN: Instruction removed from duplicated block: B:95:0x0119, please report this as an issue */
    public static final void b(final in.swiggy.android.dls.imageloading.e eVar, final g gVar, final FloatyWidgetPosition floatyWidgetPosition, final IconSlot iconSlot, Function0 function0, final boolean z, m mVar, final int i2, final int i3) {
        int i4;
        Function0 function1;
        boolean z2;
        boolean z3;
        IconSlot iconSlot2;
        i0 i0Var;
        g gVar2;
        boolean z4;
        final Function0 function2;
        y1 y1VarW;
        Function2 function3;
        Function0 function4;
        int i5;
        final Function0 function5;
        String strQ;
        androidx.compose.ui.unit.g gVarC;
        float f2;
        q qVarK;
        Function0 function6;
        q qVar;
        float f3;
        int i6;
        float f4;
        float f5;
        float f6;
        int i7;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-889375676);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? i0Var2.g(eVar) : i0Var2.i(eVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? i0Var2.g(gVar) : i0Var2.i(gVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var2.e(floatyWidgetPosition.ordinal()) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= i0Var2.e(iconSlot.ordinal()) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i8 = i3 & 16;
        if (i8 == 0) {
            if ((i2 & 24576) == 0) {
                function1 = function0;
                i4 |= i0Var2.i(function1) ? 16384 : 8192;
            }
            if ((196608 & i2) == 0) {
                if (i0Var2.h(z)) {
                    i7 = 131072;
                } else {
                    i7 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i4 |= i7;
            }
            z2 = true;
            if ((74899 & i4) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var2.Z(i4 & 1, z3)) {
                if (i8 != 0) {
                    function4 = null;
                } else {
                    function4 = function1;
                }
                i5 = c.f60491a[iconSlot.ordinal()];
                if (i5 != 1) {
                    if (i5 != 2) {
                        if (i5 != 3) {
                            if (i5 == 4) {
                                androidx.work.impl.model.p.j();
                                return;
                            } else if (floatyWidgetPosition != FloatyWidgetPosition.RIGHT) {
                                z2 = false;
                            }
                        } else if (floatyWidgetPosition == FloatyWidgetPosition.RIGHT) {
                            z2 = false;
                        }
                    } else if (floatyWidgetPosition != FloatyWidgetPosition.RIGHT) {
                        z2 = false;
                    }
                } else if (floatyWidgetPosition == FloatyWidgetPosition.RIGHT) {
                    z2 = false;
                }
                if (z2) {
                    function5 = function4;
                    strQ = i.q(eVar, gVar, false);
                    if (strQ == null) {
                        y1VarW = i0Var2.w();
                        if (y1VarW != null) {
                            return;
                        }
                        final int i9 = 1;
                        function3 = new Function2() { // from class: in.swiggy.android.nudge.callout.compose.internal.b
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i9) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        d.b(eVar, gVar, floatyWidgetPosition, iconSlot, function5, z, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                        break;
                                    case 1:
                                        ((Integer) obj2).getClass();
                                        d.b(eVar, gVar, floatyWidgetPosition, iconSlot, function5, z, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        d.b(eVar, gVar, floatyWidgetPosition, iconSlot, function5, z, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                    } else {
                        iconSlot2 = iconSlot;
                        z4 = z;
                        gVar2 = gVar;
                        androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
                        gVarC = c(gVar2.b, z4, dVar);
                        if (gVarC != null) {
                            f2 = gVarC.f8729a;
                        } else {
                            f2 = 24.0f;
                        }
                        qVarK = n.b;
                        q qVarG = n2.g(qVarK, f2);
                        androidx.compose.ui.unit.g gVarC2 = c(gVar2.f79647a, z4, dVar);
                        q qVarS = n2.s(qVarG, gVarC2 != null ? gVarC2.f8729a : 24.0f);
                        if (function5 != null) {
                            function6 = function5;
                            qVar = qVarK;
                            qVarK = p.k(qVar, false, null, null, null, function6, 15);
                        } else {
                            function6 = function5;
                            qVar = qVarK;
                        }
                        q qVarThen = qVarS.then(qVarK);
                        if (iconSlot2 != IconSlot.Info || iconSlot2 == IconSlot.SubInfoStart) {
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            i6 = 11;
                            f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f6 = 4.0f;
                        } else {
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            i6 = 14;
                            f4 = 4.0f;
                            f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        i0Var = i0Var2;
                        l.a(strQ, null, qVarThen.then(androidx.compose.foundation.layout.k.o(qVar, f4, f5, f6, f3, i6)), null, null, o.b, null, i0Var, 1572912, 952);
                        function2 = function6;
                    }
                } else {
                    y1VarW = i0Var2.w();
                    if (y1VarW != null) {
                        return;
                    }
                    final int i10 = 0;
                    final Function0 function7 = function4;
                    function3 = new Function2() { // from class: in.swiggy.android.nudge.callout.compose.internal.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i10) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    d.b(eVar, gVar, floatyWidgetPosition, iconSlot, function7, z, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    d.b(eVar, gVar, floatyWidgetPosition, iconSlot, function7, z, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    d.b(eVar, gVar, floatyWidgetPosition, iconSlot, function7, z, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
                y1VarW.f6839d = function3;
            }
            iconSlot2 = iconSlot;
            i0Var = i0Var2;
            gVar2 = gVar;
            z4 = z;
            i0Var.c0();
            function2 = function1;
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                final int i11 = 2;
                final g gVar3 = gVar2;
                final IconSlot iconSlot3 = iconSlot2;
                final boolean z5 = z4;
                function3 = new Function2() { // from class: in.swiggy.android.nudge.callout.compose.internal.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i11) {
                            case 0:
                                ((Integer) obj2).getClass();
                                d.b(eVar, gVar3, floatyWidgetPosition, iconSlot3, function2, z5, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                break;
                            case 1:
                                ((Integer) obj2).getClass();
                                d.b(eVar, gVar3, floatyWidgetPosition, iconSlot3, function2, z5, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                d.b(eVar, gVar3, floatyWidgetPosition, iconSlot3, function2, z5, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                y1VarW.f6839d = function3;
            }
        }
        i4 |= 24576;
        function1 = function0;
        if ((196608 & i2) == 0) {
            if (i0Var2.h(z)) {
                i7 = 131072;
            } else {
                i7 = Streams.DEFAULT_BUFFER_SIZE;
            }
            i4 |= i7;
        }
        z2 = true;
        if ((74899 & i4) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i0Var2.Z(i4 & 1, z3)) {
            if (i8 != 0) {
                function4 = null;
            } else {
                function4 = function1;
            }
            i5 = c.f60491a[iconSlot.ordinal()];
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 == 4) {
                            androidx.work.impl.model.p.j();
                            return;
                        } else if (floatyWidgetPosition != FloatyWidgetPosition.RIGHT) {
                            z2 = false;
                        }
                    } else if (floatyWidgetPosition == FloatyWidgetPosition.RIGHT) {
                        z2 = false;
                    }
                } else if (floatyWidgetPosition != FloatyWidgetPosition.RIGHT) {
                    z2 = false;
                }
            } else if (floatyWidgetPosition == FloatyWidgetPosition.RIGHT) {
                z2 = false;
            }
            if (z2) {
                y1VarW = i0Var2.w();
                if (y1VarW != null) {
                    return;
                }
                final int i12 = 0;
                final Function0 function8 = function4;
                function3 = new Function2() { // from class: in.swiggy.android.nudge.callout.compose.internal.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i12) {
                            case 0:
                                ((Integer) obj2).getClass();
                                d.b(eVar, gVar, floatyWidgetPosition, iconSlot, function8, z, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                break;
                            case 1:
                                ((Integer) obj2).getClass();
                                d.b(eVar, gVar, floatyWidgetPosition, iconSlot, function8, z, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                d.b(eVar, gVar, floatyWidgetPosition, iconSlot, function8, z, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                function5 = function4;
                strQ = i.q(eVar, gVar, false);
                if (strQ == null) {
                    y1VarW = i0Var2.w();
                    if (y1VarW != null) {
                        return;
                    }
                    final int i13 = 1;
                    function3 = new Function2() { // from class: in.swiggy.android.nudge.callout.compose.internal.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i13) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    d.b(eVar, gVar, floatyWidgetPosition, iconSlot, function5, z, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    d.b(eVar, gVar, floatyWidgetPosition, iconSlot, function5, z, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    d.b(eVar, gVar, floatyWidgetPosition, iconSlot, function5, z, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                } else {
                    iconSlot2 = iconSlot;
                    z4 = z;
                    gVar2 = gVar;
                    androidx.compose.ui.unit.d dVar2 = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
                    gVarC = c(gVar2.b, z4, dVar2);
                    if (gVarC != null) {
                        f2 = gVarC.f8729a;
                    } else {
                        f2 = 24.0f;
                    }
                    qVarK = n.b;
                    q qVarG2 = n2.g(qVarK, f2);
                    androidx.compose.ui.unit.g gVarC3 = c(gVar2.f79647a, z4, dVar2);
                    q qVarS2 = n2.s(qVarG2, gVarC3 != null ? gVarC3.f8729a : 24.0f);
                    if (function5 != null) {
                        function6 = function5;
                        qVar = qVarK;
                        qVarK = p.k(qVar, false, null, null, null, function6, 15);
                    } else {
                        function6 = function5;
                        qVar = qVarK;
                    }
                    q qVarThen2 = qVarS2.then(qVarK);
                    if (iconSlot2 != IconSlot.Info) {
                        f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        i6 = 11;
                        f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f6 = 4.0f;
                    } else {
                        f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        i6 = 11;
                        f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f6 = 4.0f;
                    }
                    i0Var = i0Var2;
                    l.a(strQ, null, qVarThen2.then(androidx.compose.foundation.layout.k.o(qVar, f4, f5, f6, f3, i6)), null, null, o.b, null, i0Var, 1572912, 952);
                    function2 = function6;
                }
            }
            y1VarW.f6839d = function3;
        }
        iconSlot2 = iconSlot;
        i0Var = i0Var2;
        gVar2 = gVar;
        z4 = z;
        i0Var.c0();
        function2 = function1;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i14 = 2;
            final g gVar4 = gVar2;
            final IconSlot iconSlot4 = iconSlot2;
            final boolean z6 = z4;
            function3 = new Function2() { // from class: in.swiggy.android.nudge.callout.compose.internal.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (i14) {
                        case 0:
                            ((Integer) obj2).getClass();
                            d.b(eVar, gVar4, floatyWidgetPosition, iconSlot4, function2, z6, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            break;
                        case 1:
                            ((Integer) obj2).getClass();
                            d.b(eVar, gVar4, floatyWidgetPosition, iconSlot4, function2, z6, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            d.b(eVar, gVar4, floatyWidgetPosition, iconSlot4, function2, z6, (m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function3;
        }
    }

    public static final androidx.compose.ui.unit.g c(int i2, boolean z, androidx.compose.ui.unit.d dVar) {
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 <= 0) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return null;
        }
        int iIntValue = numValueOf.intValue();
        return new androidx.compose.ui.unit.g(z ? dVar.n0(iIntValue) : iIntValue);
    }

    public static final void d(DoTextInfoV2 doTextInfoV2, int i2, m mVar, int i3) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-471323259);
        int i4 = (i0Var.g(doTextInfoV2) ? 4 : 2) | i3;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            String str = doTextInfoV2.f79601a;
            TextStyleV2 textStyleV2 = doTextInfoV2.f79602c;
            if (textStyleV2 == null) {
                textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
            }
            x.g(str, textStyleV2, doTextInfoV2.b, null, i2, null, 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8104);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.m(doTextInfoV2, i2, i3, 12);
        }
    }
}
