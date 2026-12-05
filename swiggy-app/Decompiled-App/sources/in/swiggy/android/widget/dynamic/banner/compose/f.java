package in.swiggy.android.widget.dynamic.banner.compose;

import android.content.Context;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.material.f0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.draw.n;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.p;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import com.facebook.internal.x;
import com.google.android.gms.ads.y;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f71081a = i0.b(1711276032);
    public static final long b = i0.b(436207616);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f71082c = 8.0f;

    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:46:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:57:0x0099  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00df  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:81:0x0114  */
    /* JADX WARN: Code duplicated, block: B:84:0x011f  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    public static final void a(final in.swiggy.android.dls.imageloading.e eVar, final q qVar, final p pVar, Function0 function0, Function0 function1, m mVar, final int i2, final int i3) {
        int i4;
        final q qVar2;
        final p pVar2;
        Function0 function2;
        int i5;
        Function0 function3;
        int i6;
        boolean z;
        Function0 function4;
        final Function0 function5;
        y1 y1VarW;
        w0 w0Var;
        Function0 function6;
        Context context;
        String str;
        y1 y1VarW2;
        Object objU;
        Object objU2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1895147092);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? i0Var.g(eVar) : i0Var.i(eVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            qVar2 = qVar;
            i4 |= i0Var.g(qVar2) ? 32 : 16;
        } else {
            qVar2 = qVar;
        }
        if ((i2 & 384) == 0) {
            pVar2 = pVar;
            i4 |= i0Var.g(pVar2) ? 256 : 128;
        } else {
            pVar2 = pVar;
        }
        int i7 = i3 & 8;
        if (i7 == 0) {
            if ((i2 & 3072) == 0) {
                function2 = function0;
                i4 |= i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                if ((i2 & 24576) == 0) {
                    function3 = function1;
                    if (i0Var.i(function3)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i4 |= i6;
                }
                if ((i4 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i4 & 1, z)) {
                    w0Var = l.f6605a;
                    if (i7 != 0) {
                        objU2 = i0Var.U();
                        if (objU2 == w0Var) {
                            objU2 = new in.swiggy.android.widget.dish.compose.kit.q(2);
                            i0Var.t0(objU2);
                        }
                        function6 = (Function0) objU2;
                    } else {
                        function6 = function2;
                    }
                    if (i5 != 0) {
                        objU = i0Var.U();
                        if (objU == w0Var) {
                            objU = new in.swiggy.android.widget.dish.compose.kit.q(3);
                            i0Var.t0(objU);
                        }
                        function3 = (Function0) objU;
                    }
                    context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
                    str = eVar.f45173a;
                    if (str.length() == 0) {
                        y1VarW2 = i0Var.w();
                        if (y1VarW2 != null) {
                            final int i8 = 0;
                            final Function0 function7 = function6;
                            final Function0 function8 = function3;
                            y1VarW2.f6839d = new Function2() { // from class: in.swiggy.android.widget.dynamic.banner.compose.b
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    int i9 = i8;
                                    int i10 = i2;
                                    switch (i9) {
                                        case 0:
                                            ((Integer) obj2).getClass();
                                            f.a(eVar, qVar2, pVar2, function7, function8, (m) obj, j.t(i10 | 1), i3);
                                            break;
                                        default:
                                            ((Integer) obj2).getClass();
                                            f.a(eVar, qVar2, pVar2, function7, function8, (m) obj, j.t(i10 | 1), i3);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    function4 = function6;
                    z2.a(qVar, null, false, androidx.compose.runtime.internal.g.d(-22781034, new c(str, context, com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_imagecard_placeholder_medium_light, i0Var, 0), function3, function4, pVar, eVar), i0Var), i0Var, ((i4 >> 3) & 14) | 3072, 6);
                } else {
                    i0Var.c0();
                    function4 = function2;
                }
                function5 = function3;
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final int i9 = 1;
                    final Function0 function9 = function4;
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.dynamic.banner.compose.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i10 = i9;
                            int i11 = i2;
                            switch (i10) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    f.a(eVar, qVar, pVar, function9, function5, (m) obj, j.t(i11 | 1), i3);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    f.a(eVar, qVar, pVar, function9, function5, (m) obj, j.t(i11 | 1), i3);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 24576;
            function3 = function1;
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                w0Var = l.f6605a;
                if (i7 != 0) {
                    objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = new in.swiggy.android.widget.dish.compose.kit.q(2);
                        i0Var.t0(objU2);
                    }
                    function6 = (Function0) objU2;
                } else {
                    function6 = function2;
                }
                if (i5 != 0) {
                    objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = new in.swiggy.android.widget.dish.compose.kit.q(3);
                        i0Var.t0(objU);
                    }
                    function3 = (Function0) objU;
                }
                context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
                str = eVar.f45173a;
                if (str.length() == 0) {
                    y1VarW2 = i0Var.w();
                    if (y1VarW2 != null) {
                        final int i10 = 0;
                        final Function0 function10 = function6;
                        final Function0 function11 = function3;
                        y1VarW2.f6839d = new Function2() { // from class: in.swiggy.android.widget.dynamic.banner.compose.b
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int i11 = i10;
                                int i12 = i2;
                                switch (i11) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        f.a(eVar, qVar2, pVar2, function10, function11, (m) obj, j.t(i12 | 1), i3);
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        f.a(eVar, qVar2, pVar2, function10, function11, (m) obj, j.t(i12 | 1), i3);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        return;
                    }
                    return;
                }
                function4 = function6;
                z2.a(qVar, null, false, androidx.compose.runtime.internal.g.d(-22781034, new c(str, context, com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_imagecard_placeholder_medium_light, i0Var, 0), function3, function4, pVar, eVar), i0Var), i0Var, ((i4 >> 3) & 14) | 3072, 6);
            } else {
                i0Var.c0();
                function4 = function2;
            }
            function5 = function3;
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                final int i11 = 1;
                final Function0 function12 = function4;
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.dynamic.banner.compose.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i12 = i11;
                        int i13 = i2;
                        switch (i12) {
                            case 0:
                                ((Integer) obj2).getClass();
                                f.a(eVar, qVar, pVar, function12, function5, (m) obj, j.t(i13 | 1), i3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                f.a(eVar, qVar, pVar, function12, function5, (m) obj, j.t(i13 | 1), i3);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 3072;
        function2 = function0;
        i5 = i3 & 16;
        if (i5 != 0) {
            if ((i2 & 24576) == 0) {
                function3 = function1;
                if (i0Var.i(function3)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                w0Var = l.f6605a;
                if (i7 != 0) {
                    objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = new in.swiggy.android.widget.dish.compose.kit.q(2);
                        i0Var.t0(objU2);
                    }
                    function6 = (Function0) objU2;
                } else {
                    function6 = function2;
                }
                if (i5 != 0) {
                    objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = new in.swiggy.android.widget.dish.compose.kit.q(3);
                        i0Var.t0(objU);
                    }
                    function3 = (Function0) objU;
                }
                context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
                str = eVar.f45173a;
                if (str.length() == 0) {
                    y1VarW2 = i0Var.w();
                    if (y1VarW2 != null) {
                        final int i12 = 0;
                        final Function0 function13 = function6;
                        final Function0 function14 = function3;
                        y1VarW2.f6839d = new Function2() { // from class: in.swiggy.android.widget.dynamic.banner.compose.b
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int i13 = i12;
                                int i14 = i2;
                                switch (i13) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        f.a(eVar, qVar2, pVar2, function13, function14, (m) obj, j.t(i14 | 1), i3);
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        f.a(eVar, qVar2, pVar2, function13, function14, (m) obj, j.t(i14 | 1), i3);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        return;
                    }
                    return;
                }
                function4 = function6;
                z2.a(qVar, null, false, androidx.compose.runtime.internal.g.d(-22781034, new c(str, context, com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_imagecard_placeholder_medium_light, i0Var, 0), function3, function4, pVar, eVar), i0Var), i0Var, ((i4 >> 3) & 14) | 3072, 6);
            } else {
                i0Var.c0();
                function4 = function2;
            }
            function5 = function3;
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                final int i13 = 1;
                final Function0 function15 = function4;
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.dynamic.banner.compose.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i14 = i13;
                        int i15 = i2;
                        switch (i14) {
                            case 0:
                                ((Integer) obj2).getClass();
                                f.a(eVar, qVar, pVar, function15, function5, (m) obj, j.t(i15 | 1), i3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                f.a(eVar, qVar, pVar, function15, function5, (m) obj, j.t(i15 | 1), i3);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 24576;
        function3 = function1;
        if ((i4 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i4 & 1, z)) {
            w0Var = l.f6605a;
            if (i7 != 0) {
                objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = new in.swiggy.android.widget.dish.compose.kit.q(2);
                    i0Var.t0(objU2);
                }
                function6 = (Function0) objU2;
            } else {
                function6 = function2;
            }
            if (i5 != 0) {
                objU = i0Var.U();
                if (objU == w0Var) {
                    objU = new in.swiggy.android.widget.dish.compose.kit.q(3);
                    i0Var.t0(objU);
                }
                function3 = (Function0) objU;
            }
            context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            str = eVar.f45173a;
            if (str.length() == 0) {
                y1VarW2 = i0Var.w();
                if (y1VarW2 != null) {
                    final int i14 = 0;
                    final Function0 function16 = function6;
                    final Function0 function17 = function3;
                    y1VarW2.f6839d = new Function2() { // from class: in.swiggy.android.widget.dynamic.banner.compose.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i15 = i14;
                            int i16 = i2;
                            switch (i15) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    f.a(eVar, qVar2, pVar2, function16, function17, (m) obj, j.t(i16 | 1), i3);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    f.a(eVar, qVar2, pVar2, function16, function17, (m) obj, j.t(i16 | 1), i3);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            function4 = function6;
            z2.a(qVar, null, false, androidx.compose.runtime.internal.g.d(-22781034, new c(str, context, com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_imagecard_placeholder_medium_light, i0Var, 0), function3, function4, pVar, eVar), i0Var), i0Var, ((i4 >> 3) & 14) | 3072, 6);
        } else {
            i0Var.c0();
            function4 = function2;
        }
        function5 = function3;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i15 = 1;
            final Function0 function18 = function4;
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.dynamic.banner.compose.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i16 = i15;
                    int i17 = i2;
                    switch (i16) {
                        case 0:
                            ((Integer) obj2).getClass();
                            f.a(eVar, qVar, pVar, function18, function5, (m) obj, j.t(i17 | 1), i3);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            f.a(eVar, qVar, pVar, function18, function5, (m) obj, j.t(i17 | 1), i3);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00cc  */
    public static final void b(final in.swiggy.dls.componentkit.eatapp.datamodel.a aVar, q qVar, Function0 function0, m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        float fFloatValue;
        aVar.getClass();
        in.swiggy.android.dls.imageloading.e eVar = aVar.f80896d;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-618748262);
        int i3 = i2 | (i0Var2.g(aVar) ? 4 : 2) | (i0Var2.g(qVar) ? 32 : 16) | (i0Var2.i(function0) ? 256 : 128);
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            Object objU = i0Var2.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            in.swiggy.dls.componentkit.eatapp.datamodel.b bVar = aVar.f80900h;
            String str = aVar.f80899g.f45173a;
            boolean zG = i0Var2.g(eVar.f45173a);
            Object objU2 = i0Var2.U();
            if (zG || objU2 == w0Var) {
                objU2 = com.airbnb.lottie.compose.a.c(eVar.f45173a.length() > 0, i0Var2);
            }
            final h1 h1Var = (h1) objU2;
            boolean zG2 = i0Var2.g(str);
            Object objU3 = i0Var2.U();
            if (zG2 || objU3 == w0Var) {
                objU3 = t.p(Boolean.FALSE);
                i0Var2.t0(objU3);
            }
            final h1 h1Var2 = (h1) objU3;
            boolean zG3 = i0Var2.g(str);
            Object objU4 = i0Var2.U();
            if (zG3 || objU4 == w0Var) {
                objU4 = t.p(Boolean.FALSE);
                i0Var2.t0(objU4);
            }
            final h1 h1Var3 = (h1) objU4;
            boolean z = str.length() > 0;
            Float f2 = bVar.b;
            final float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            androidx.compose.ui.unit.g gVar = null;
            if (f2 == null) {
                fFloatValue = 100.0f;
            } else {
                if (f2.floatValue() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f2 = null;
                }
                if (f2 != null) {
                    fFloatValue = f2.floatValue();
                } else {
                    fFloatValue = 100.0f;
                }
            }
            Float f4 = bVar.f80901a;
            if (f4 != null) {
                if (f4.floatValue() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f4 = null;
                }
                if (f4 != null) {
                    gVar = new androidx.compose.ui.unit.g(f4.floatValue());
                }
            }
            final float f5 = gVar != null ? gVar.f8729a : 130.0f;
            float fE = e(bVar);
            if (z && !((Boolean) h1Var3.getValue()).booleanValue()) {
                f3 = 12.0f + fFloatValue + 12.0f + 6.0f + fE;
            }
            final float f6 = fFloatValue;
            final boolean z2 = z;
            i0Var = i0Var2;
            f0.c(androidx.compose.foundation.p.i(in.swiggy.android.widget.compose.kit.e.j(qVar, "dynamic_banner_card_view"), lVar, null, false, null, null, function0, 28), androidx.compose.foundation.shape.g.b(16.0f), a0.f7014j, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(611589399, new Function2() { // from class: in.swiggy.android.widget.dynamic.banner.compose.a
                /* JADX WARN: Code duplicated, block: B:34:0x0174  */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r7v18 */
                /* JADX WARN: Type inference failed for: r7v6 */
                /* JADX WARN: Type inference failed for: r7v7, types: [boolean, int] */
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ?? r7;
                    a aVar2;
                    Object obj3;
                    Function0 function1;
                    in.swiggy.dls.componentkit.eatapp.datamodel.a aVar3;
                    androidx.compose.runtime.i0 i0Var3;
                    in.swiggy.dls.componentkit.eatapp.datamodel.a aVar4;
                    androidx.compose.runtime.i0 i0Var4;
                    m mVar2 = (m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var5.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        k0 k0Var = n2.f3607c;
                        q qVarA = n.a(k0Var, androidx.compose.foundation.shape.g.b(16.0f));
                        androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6879a;
                        z0 z0VarD = r.d(gVar2, false);
                        int iHashCode = Long.hashCode(i0Var5.T);
                        k kVarM = i0Var5.m();
                        q qVarD = androidx.compose.ui.j.d(i0Var5, qVarA);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function2 = androidx.compose.ui.node.f.b;
                        i0Var5.n0();
                        if (i0Var5.S) {
                            i0Var5.l(function2);
                        } else {
                            i0Var5.w0();
                        }
                        Function2 function3 = androidx.compose.ui.node.f.f7797g;
                        j.r(i0Var5, z0VarD, function3);
                        Function2 function4 = androidx.compose.ui.node.f.f7796f;
                        j.r(i0Var5, kVarM, function4);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        Function2 function5 = androidx.compose.ui.node.f.f7800j;
                        j.r(i0Var5, numValueOf, function5);
                        Function1 function6 = androidx.compose.ui.node.f.f7801k;
                        j.q(i0Var5, function6);
                        Function2 function7 = androidx.compose.ui.node.f.f7794d;
                        j.r(i0Var5, qVarD, function7);
                        in.swiggy.dls.componentkit.eatapp.datamodel.a aVar5 = aVar;
                        f.a(aVar5.f80897e, in.swiggy.android.widget.compose.kit.e.j(k0Var, "background_image"), o.f7684g, null, null, i0Var5, 384, 24);
                        androidx.compose.runtime.i0 i0Var6 = i0Var5;
                        z0 z0VarD2 = r.d(gVar2, false);
                        int iHashCode2 = Long.hashCode(i0Var6.T);
                        k kVarM2 = i0Var6.m();
                        q qVarD2 = androidx.compose.ui.j.d(i0Var6, k0Var);
                        i0Var6.n0();
                        if (i0Var6.S) {
                            i0Var6.l(function2);
                        } else {
                            i0Var6.w0();
                        }
                        j.r(i0Var6, z0VarD2, function3);
                        j.r(i0Var6, kVarM2, function4);
                        androidx.activity.a.u(iHashCode2, i0Var6, function5, i0Var6, function6);
                        j.r(i0Var6, qVarD2, function7);
                        boolean z3 = z2;
                        Object obj4 = l.f6605a;
                        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                        if (z3) {
                            h1 h1Var4 = h1Var3;
                            if (((Boolean) h1Var4.getValue()).booleanValue()) {
                                r7 = 0;
                                aVar2 = this;
                                obj3 = obj4;
                                function1 = function2;
                                aVar3 = aVar5;
                                i0Var6.j0(810906359);
                                i0Var3 = i0Var6;
                            } else {
                                i0Var6.j0(815901699);
                                in.swiggy.android.dls.imageloading.e eVar2 = aVar5.f80899g;
                                in.swiggy.dls.componentkit.eatapp.datamodel.b bVar2 = aVar5.f80900h;
                                q qVarA2 = w.f3660a.a(nVar, androidx.compose.ui.b.f6880c);
                                h1 h1Var5 = h1Var2;
                                q qVarJ = y.j(qVarA2, ((Boolean) h1Var5.getValue()).booleanValue() ? 1.0f : 0.0f);
                                boolean zG4 = i0Var6.g(h1Var5);
                                Object objU5 = i0Var6.U();
                                if (zG4 || objU5 == obj4) {
                                    objU5 = new in.swiggy.android.track.v4.ui.orderinfo.widgets.a(5, h1Var5);
                                    i0Var6.t0(objU5);
                                }
                                Function0 function8 = (Function0) objU5;
                                boolean zG5 = i0Var6.g(h1Var4);
                                Object objU6 = i0Var6.U();
                                if (zG5 || objU6 == obj4) {
                                    objU6 = new in.swiggy.android.track.v4.ui.orderinfo.widgets.a(6, h1Var4);
                                    i0Var6.t0(objU6);
                                }
                                obj3 = obj4;
                                aVar3 = aVar5;
                                function1 = function2;
                                aVar2 = this;
                                f.c(eVar2, bVar2, f6, f5, qVarJ, function8, (Function0) objU6, i0Var6, 0);
                                i0Var3 = i0Var6;
                                r7 = 0;
                            }
                        } else {
                            r7 = 0;
                            aVar2 = this;
                            obj3 = obj4;
                            function1 = function2;
                            aVar3 = aVar5;
                            i0Var6.j0(810906359);
                            i0Var3 = i0Var6;
                        }
                        i0Var3.s(r7);
                        q qVarN = androidx.compose.foundation.layout.k.n(k0Var, 16.0f, 16.0f, 16.0f + f3, 16.0f);
                        androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var3, r7);
                        int iHashCode3 = Long.hashCode(i0Var3.T);
                        k kVarM3 = i0Var3.m();
                        q qVarD3 = androidx.compose.ui.j.d(i0Var3, qVarN);
                        i0Var3.n0();
                        if (i0Var3.S) {
                            i0Var3.l(function1);
                        } else {
                            i0Var3.w0();
                        }
                        j.r(i0Var3, a0VarA, function3);
                        j.r(i0Var3, kVarM3, function4);
                        androidx.activity.a.u(iHashCode3, i0Var3, function5, i0Var3, function6);
                        j.r(i0Var3, qVarD3, function7);
                        i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var3, 48);
                        int iHashCode4 = Long.hashCode(i0Var3.T);
                        k kVarM4 = i0Var3.m();
                        q qVarD4 = androidx.compose.ui.j.d(i0Var3, nVar);
                        i0Var3.n0();
                        if (i0Var3.S) {
                            i0Var3.l(function1);
                        } else {
                            i0Var3.w0();
                        }
                        j.r(i0Var3, i2VarA, function3);
                        j.r(i0Var3, kVarM4, function4);
                        androidx.activity.a.u(iHashCode4, i0Var3, function5, i0Var3, function6);
                        j.r(i0Var3, qVarD4, function7);
                        h1 h1Var6 = h1Var;
                        if (((Boolean) h1Var6.getValue()).booleanValue()) {
                            i0Var3.j0(1383494627);
                            aVar4 = aVar3;
                            in.swiggy.android.dls.imageloading.e eVar3 = aVar4.f80896d;
                            q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(n2.o(nVar, 14.0f), "icon");
                            boolean zG6 = i0Var3.g(h1Var6);
                            Object objU7 = i0Var3.U();
                            if (zG6 || objU7 == obj3) {
                                objU7 = new in.swiggy.android.track.v4.ui.orderinfo.widgets.a(7, h1Var6);
                                i0Var3.t0(objU7);
                            }
                            androidx.compose.runtime.i0 i0Var7 = i0Var3;
                            f.a(eVar3, qVarJ2, o.b, (Function0) objU7, null, i0Var7, 384, 16);
                            androidx.compose.runtime.i0 i0Var8 = i0Var7;
                            h.v(nVar, 4.0f, i0Var8, false);
                            i0Var4 = i0Var8;
                        } else {
                            aVar4 = aVar3;
                            i0Var3.j0(1377424145);
                            i0Var3.s(false);
                            i0Var4 = i0Var3;
                        }
                        DoTextInfoV2 doTextInfoV2 = aVar4.f80894a;
                        TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
                        f.d(doTextInfoV2, 1, textColor, in.swiggy.android.widget.compose.kit.e.j(new r1(1.0f, true), EntityTileTextContainer.TITLE), i0Var4, 432);
                        i0Var4.s(true);
                        f.d(aVar4.b, 2, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT), i0Var4, 432);
                        f.d(aVar4.f80895c, 1, textColor, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), "subtitle"), i0Var4, 432);
                        n1.a(i0Var4, new r1(1.0f, true));
                        f.d(aVar4.f80898f, 1, textColor, in.swiggy.android.widget.compose.kit.e.j(nVar, "cta_text"), i0Var4, 432);
                        a1.x(i0Var4, true, true, true);
                    } else {
                        i0Var5.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var2), i0Var, 1769856, 24);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.feature.landing.service.b(aVar, qVar, function0, i2, 15);
        }
    }

    public static final void c(final in.swiggy.android.dls.imageloading.e eVar, final in.swiggy.dls.componentkit.eatapp.datamodel.b bVar, final float f2, final float f3, final q qVar, final Function0 function0, final Function0 function1, m mVar, final int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1859028574);
        int i3 = i2 | (i0Var.g(eVar) ? 4 : 2) | (i0Var.g(bVar) ? 32 : 16) | (i0Var.d(f2) ? 256 : 128) | (i0Var.d(f3) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(qVar) ? 16384 : 8192) | (i0Var.i(function0) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function1) ? 1048576 : 524288);
        if (i0Var.Z(i3 & 1, (599187 & i3) != 599186)) {
            float f4 = bVar.f80902c.b;
            Float fValueOf = Float.valueOf(f4);
            if (f4 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                fValueOf = null;
            }
            if (fValueOf == null) {
                f4 = 14.0f;
            }
            q qVarO = androidx.compose.foundation.layout.k.o(n1.h(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n1.e(qVar, IntrinsicSize.Min)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, 6.0f + e(bVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            j.r(i0Var, i2VarA, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            j.r(i0Var, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            j.r(i0Var, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            j.q(i0Var, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            j.r(i0Var, qVarD, function7);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarG = n2.g(n2.s(nVar, 12.0f), f3);
            long j2 = a0.f7014j;
            a0 a0Var = new a0(j2);
            long j3 = f71081a;
            r.a(androidx.compose.foundation.p.c(qVarG, com.moengage.pushbase.a.z(kotlin.collections.a0.j(a0Var, new a0(j3)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var, 0);
            q qVarG2 = n2.g(in.swiggy.android.widget.compose.kit.e.j(n2.s(nVar, f2), "cv_thumbnail"), f3);
            float f5 = f71082c;
            q qVarK = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.f(androidx.compose.foundation.p.d(n.a(qVarG2, androidx.compose.foundation.shape.g.b(f5)), b, i0.b), 1.0f, j3, androidx.compose.foundation.shape.g.b(f5)), 1.0f);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarK);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, z0VarD, function3);
            j.r(i0Var, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function6);
            j.r(i0Var, qVarD2, function7);
            a(eVar, in.swiggy.android.widget.compose.kit.e.j(n2.f3607c, "thumbnail"), o.f7679a, function1, function0, i0Var, (i3 & 14) | 384 | ((i3 >> 9) & 7168) | ((i3 >> 3) & 57344), 0);
            i0Var.s(true);
            r.a(androidx.compose.foundation.p.c(n2.g(n2.s(nVar, 12.0f), f3), com.moengage.pushbase.a.z(kotlin.collections.a0.j(new a0(j3), new a0(j2)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var, 0);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(bVar, f2, f3, qVar, function0, function1, i2) { // from class: in.swiggy.android.widget.dynamic.banner.compose.d
                public final /* synthetic */ in.swiggy.dls.componentkit.eatapp.datamodel.b b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f71072c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ float f71073d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ q f71074e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ Function0 f71075f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ Function0 f71076g;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = j.t(1);
                    f.c(this.f71071a, this.b, this.f71072c, this.f71073d, this.f71074e, this.f71075f, this.f71076g, (m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void d(final DoTextInfoV2 doTextInfoV2, final int i2, final TextColor textColor, final q qVar, m mVar, final int i3) {
        y1 y1VarW;
        Function2 function2;
        TextStyleV2 textStyleV2;
        TextColor textColor2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(879731137);
        int i4 = i3 | (i0Var.g(doTextInfoV2) ? 4 : 2) | (i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            String str = doTextInfoV2 != null ? doTextInfoV2.f79601a : null;
            if (str == null) {
                str = "";
            }
            if (str.length() == 0) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i5 = 0;
                function2 = new Function2(doTextInfoV2, i2, textColor, qVar, i3, i5) { // from class: in.swiggy.android.widget.dynamic.banner.compose.e

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f71077a;
                    public final /* synthetic */ DoTextInfoV2 b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ int f71078c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ TextColor f71079d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ q f71080e;

                    {
                        this.f71077a = i5;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (this.f71077a) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iT = j.t(433);
                                f.d(this.b, this.f71078c, this.f71079d, this.f71080e, (m) obj, iT);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iT2 = j.t(433);
                                f.d(this.b, this.f71078c, this.f71079d, this.f71080e, (m) obj, iT2);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                if (doTextInfoV2 == null || (textStyleV2 = doTextInfoV2.f79602c) == null) {
                    textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                }
                if (doTextInfoV2 == null || (textColor2 = doTextInfoV2.b) == null) {
                    textColor2 = textColor;
                }
                x.g(str, textStyleV2, textColor2, qVar, i2, null, 2, false, null, false, null, null, null, i0Var, (i4 & 7168) | 1597440, 0, 8096);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i6 = 1;
            function2 = new Function2(doTextInfoV2, i2, textColor, qVar, i3, i6) { // from class: in.swiggy.android.widget.dynamic.banner.compose.e

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f71077a;
                public final /* synthetic */ DoTextInfoV2 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ int f71078c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ TextColor f71079d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ q f71080e;

                {
                    this.f71077a = i6;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.f71077a) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iT = j.t(433);
                            f.d(this.b, this.f71078c, this.f71079d, this.f71080e, (m) obj, iT);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iT2 = j.t(433);
                            f.d(this.b, this.f71078c, this.f71079d, this.f71080e, (m) obj, iT2);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final float e(in.swiggy.dls.componentkit.eatapp.datamodel.b bVar) {
        float f2 = bVar.f80902c.f79672c;
        Float fValueOf = Float.valueOf(f2);
        if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            fValueOf = null;
        }
        if (fValueOf != null) {
            return f2;
        }
        return 18.0f;
    }
}
