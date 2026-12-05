package in.swiggy.android.widget.grid.dish.first.compose;

import android.content.Context;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.y1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.addbutton.ItemButtonSize;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstDietaryType;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class z {
    public static final void a(in.swiggy.android.widget.grid.dish.first.compose.kit.j0 j0Var, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, in.swiggy.android.dls.imageloading.a aVar3, androidx.compose.ui.q qVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function1 function4, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.ui.q qVar2;
        androidx.compose.ui.q qVar3;
        j0Var.getClass();
        aVar.getClass();
        aVar2.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1239841895);
        int i3 = i2 | (i0Var2.g(j0Var) ? 4 : 2) | (i0Var2.g(aVar) ? 32 : 16) | (i0Var2.g(aVar2) ? 256 : 128) | (i0Var2.g(aVar3) ? Barcode.FORMAT_PDF417 : 1024) | 204800 | (i0Var2.i(function0) ? 1048576 : 524288) | (i0Var2.i(function1) ? 8388608 : 4194304) | (i0Var2.i(function2) ? 67108864 : 33554432) | (i0Var2.i(function3) ? 536870912 : 268435456);
        if (i0Var2.Z(i3 & 1, ((306783379 & i3) == 306783378 && ((i0Var2.i(function4) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            i0Var2.e0();
            if ((i2 & 1) == 0 || i0Var2.F()) {
                qVar3 = androidx.compose.ui.n.b;
            } else {
                i0Var2.c0();
                qVar3 = qVar;
            }
            i0Var2.t();
            i0Var = i0Var2;
            z2.a(qVar3.then(in.swiggy.android.widget.compose.kit.e.m(aVar, aVar2, i0Var2)), null, false, androidx.compose.runtime.internal.g.d(292550461, new in.swiggy.android.widget.dish.compose.b(aVar2, j0Var, function0, aVar3, function1, function2, function3, function4), i0Var2), i0Var, 3072, 6);
            qVar2 = qVar3;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.u(j0Var, aVar, aVar2, aVar3, qVar2, function0, function1, function2, function3, function4, i2, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0089  */
    public static final void b(final in.swiggy.android.widget.grid.dish.first.compose.kit.j0 j0Var, final Function0 function0, final Function0 function1, final Function0 function2, androidx.compose.runtime.m mVar, final int i2) {
        final Function0 function3;
        final Function0 function4;
        final Function0 function5;
        y1 y1VarW;
        Function2 function6;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(836543639);
        int i3 = (i0Var.g(j0Var) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            function3 = function0;
            i3 |= i0Var.i(function3) ? 32 : 16;
        } else {
            function3 = function0;
        }
        if ((i2 & 384) == 0) {
            function4 = function1;
            i3 |= i0Var.i(function4) ? 256 : 128;
        } else {
            function4 = function1;
        }
        if ((i2 & 3072) == 0) {
            function5 = function2;
            i3 |= i0Var.i(function5) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            function5 = function2;
        }
        int i4 = i3;
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            boolean z = j0Var.f72194h;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (z) {
                i0Var.j0(2071493576);
                ItemButtonSize itemButtonSize = ItemButtonSize.SMALL;
                String str = j0Var.f72197k;
                if (str == null) {
                    str = "Unavailable";
                } else {
                    if (StringsKt.T(str)) {
                        str = null;
                    }
                    if (str == null) {
                        str = "Unavailable";
                    }
                }
                in.swiggy.android.dls.compose.addbutton.p.d(androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 1, nVar), itemButtonSize, str, i0Var, 54, 248);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i5 = 0;
                function6 = new Function2() { // from class: in.swiggy.android.widget.grid.dish.first.compose.v
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i5) {
                            case 0:
                                ((Integer) obj2).getClass();
                                z.b(j0Var, function3, function4, function5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                                break;
                            case 1:
                                ((Integer) obj2).getClass();
                                z.b(j0Var, function3, function4, function5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                z.b(j0Var, function3, function4, function5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                i0Var.j0(2045645931);
                i0Var.s(false);
                if (j0Var.f72195i) {
                    in.swiggy.android.dish.dishviewmodels.s.c(((Number) FlowExtKt.collectAsStateWithLifecycle(j0Var.f72198l, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7).getValue()).intValue(), function0, function1, function2, nVar, in.swiggy.android.dls.addbutton.u.f43985c, ItemEmphasis.HIGH, null, null, null, null, null, null, null, i0Var, (i4 & 112) | 1597440 | (i4 & 896) | (i4 & 7168), 16256);
                } else {
                    y1VarW = i0Var.w();
                    if (y1VarW == null) {
                        return;
                    }
                    final int i6 = 1;
                    function6 = new Function2() { // from class: in.swiggy.android.widget.grid.dish.first.compose.v
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i6) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    z.b(j0Var, function0, function1, function2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    z.b(j0Var, function0, function1, function2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    z.b(j0Var, function0, function1, function2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            }
            y1VarW.f6839d = function6;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i7 = 2;
            function6 = new Function2() { // from class: in.swiggy.android.widget.grid.dish.first.compose.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (i7) {
                        case 0:
                            ((Integer) obj2).getClass();
                            z.b(j0Var, function0, function1, function2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        case 1:
                            ((Integer) obj2).getClass();
                            z.b(j0Var, function0, function1, function2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            z.b(j0Var, function0, function1, function2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function6;
        }
    }

    public static final void c(GridDishFirstDietaryType gridDishFirstDietaryType, androidx.compose.runtime.m mVar, int i2) {
        y1 y1VarW;
        w wVar;
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1881188540);
        int i4 = (i0Var.e(gridDishFirstDietaryType.ordinal()) ? 4 : 2) | i2;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            GridDishFirstDietaryType gridDishFirstDietaryType2 = GridDishFirstDietaryType.NONE;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (gridDishFirstDietaryType == gridDishFirstDietaryType2) {
                i0Var.j0(-1754396898);
                n1.a(i0Var, n2.o(nVar, 14.0f));
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    wVar = new w(gridDishFirstDietaryType, i2, 0);
                }
            } else {
                i0Var.j0(-1778190018);
                i0Var.s(false);
                int i5 = y.f72370a[gridDishFirstDietaryType.ordinal()];
                if (i5 == 1) {
                    i3 = in.swiggy.android.dls.i.dls_ic_veg_16dp;
                } else if (i5 == 2) {
                    i3 = in.swiggy.android.dls.i.dls_ic_non_veg_16dp;
                } else if (i5 == 3) {
                    i3 = in.swiggy.android.dls.i.dls_ic_egg_16dp;
                } else {
                    if (i5 != 4) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW == null) {
                        return;
                    } else {
                        wVar = new w(gridDishFirstDietaryType, i2, 1);
                    }
                }
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i3, i0Var, 0), null, n2.o(nVar, 14.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            }
            y1VarW.f6839d = wVar;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            wVar = new w(gridDishFirstDietaryType, i2, 2);
            y1VarW.f6839d = wVar;
        }
    }

    public static final void d(String str, in.swiggy.android.dls.imageloading.a aVar, int i2, int i3, boolean z, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i4) {
        androidx.compose.ui.graphics.painter.c cVar;
        boolean z2;
        Unit unit;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1447551498);
        int i5 = i4 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(aVar) ? 32 : 16) | (i0Var.e(i2) ? 256 : 128) | (i0Var.e(i3) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.h(z) ? 16384 : 8192) | (i0Var.g(null) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.g(qVar) ? 1048576 : 524288);
        if (i0Var.Z(i5 & 1, (i5 & 599187) != 599186)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            i0Var.j0(1866375751);
            in.swiggy.android.dls.compose.theme.b0 b0Var = (in.swiggy.android.dls.compose.theme.b0) i0Var.k(in.swiggy.android.dls.compose.theme.c0.f44682a);
            i0Var.s(false);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(b0Var.f44669a, i0Var, 0);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVar, wVar.r0(), androidx.compose.ui.graphics.i0.b);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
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
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            boolean z3 = (i5 & 57344) == 16384;
            Object objU = i0Var.U();
            if (z3 || objU == androidx.compose.runtime.l.f6605a) {
                if (z) {
                    float[] fArrG = in.swiggy.android.accounts.utils.b.g();
                    in.swiggy.android.accounts.utils.b.C(fArrG);
                    objU = new androidx.compose.ui.graphics.c0(fArrG);
                } else {
                    objU = null;
                }
                i0Var.t0(objU);
            }
            androidx.compose.ui.graphics.b0 b0Var2 = (androidx.compose.ui.graphics.b0) objU;
            String str2 = (str == null || StringsKt.T(str)) ? null : str;
            if (str2 == null) {
                i0Var.j0(965959893);
                i0Var.s(false);
                cVar = cVarA0;
                z2 = false;
                unit = null;
            } else {
                i0Var.j0(965959894);
                if (aVar != null) {
                    i0Var.j0(-4607241);
                    cVar = cVarA0;
                    z2 = false;
                    in.swiggy.android.dls.compose.imagecard.g.b(str2, aVar, n2.f3607c, cVar, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, (i5 & 112) | 1798528 | ((i5 << 9) & 29360128), 16128);
                    i0Var.s(false);
                } else {
                    cVar = cVarA0;
                    z2 = false;
                    String str3 = str2;
                    i0Var.j0(-4165553);
                    BusinessLine businessLine = BusinessLine.Food;
                    context.getClass();
                    businessLine.getClass();
                    coil.compose.l.b(kotlin.text.x.x(str3, "http", false) ? str3 : in.swiggy.android.commons.utils.imageutil.g.j(context, str3, i2, i3, false, false, false, businessLine, false, false, 1536), null, n2.f3607c, cVar, cVar, cVar, null, null, null, androidx.compose.ui.layout.o.f7679a, b0Var2, i0Var, 299440, 6, 11200);
                    i0Var.s(false);
                }
                i0Var.s(z2);
                unit = Unit.f87273a;
            }
            if (unit == null) {
                i0Var.j0(967118240);
                in.swiggy.android.dls.compose.imagecard.g.a(null, n2.f3607c, cVar, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, (3670016 & (i5 << 6)) | 224822, 0, 1920);
                i0Var = i0Var;
                i0Var.s(z2);
            } else {
                i0Var.j0(-523030189);
                i0Var.s(z2);
            }
            i0Var.j0(967479637);
            i0Var.s(z2);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.layout.x(str, aVar, i2, i3, z, qVar, i4);
        }
    }

    public static final void e(int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, String str, String str2, String str3) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-78089933);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16) | (i0Var.g(str3) ? 256 : 128) | (i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d((str3 == null || StringsKt.T(str3)) ? androidx.compose.ui.b.f6881d : androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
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
            TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
            TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
            TextStyleV2 textStyleV3 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
            TextColor textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
            androidx.compose.ui.q qVarO = androidx.compose.ui.n.b;
            if (str3 != null && !StringsKt.T(str3)) {
                qVarO = androidx.compose.foundation.layout.k.o(qVarO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            }
            in.swiggy.android.widget.rxcards.viewmodels.rig.h.d(str, str2, str3, textStyleV2, textColor, textStyleV3, textColor2, textStyleV2, qVarO, i0Var, (i3 & 14) | 14380032 | (i3 & 112) | (i3 & 896));
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.landing.plan.a(str, str2, str3, qVar, i2, 2);
        }
    }

    public static final void f(in.swiggy.android.widget.grid.dish.first.compose.kit.j0 j0Var, in.swiggy.android.widget.grid.dish.first.compose.kit.m0 m0Var, boolean z, Function0 function0, Function0 function1, Function0 function2, Function1 function3, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        boolean z2 = m0Var.f72221d;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1949270981);
        int i3 = i2 | (i0Var2.g(j0Var) ? 4 : 2) | (i0Var2.g(m0Var) ? 32 : 16) | (i0Var2.h(z) ? 256 : 128) | (i0Var2.i(function0) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.i(function1) ? 16384 : 8192) | (i0Var2.i(function2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.i(function3) ? 1048576 : 524288);
        if (i0Var2.Z(i3 & 1, (599187 & i3) != 599186)) {
            androidx.compose.ui.q qVarG = in.swiggy.android.widget.compose.kit.e.g(!z2, function3, i0Var2, (i3 >> 15) & 112);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarThen = n2.e(nVar, 1.0f).then(z ? androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13) : nVar);
            Object objU = i0Var2.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = n.f72307c;
                i0Var2.t0(objU);
            }
            androidx.compose.ui.layout.z0 z0Var = (androidx.compose.ui.layout.z0) objU;
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarThen);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function4);
            } else {
                i0Var2.w0();
            }
            Function2 function5 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, z0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function7 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function7);
            Function1 function8 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function9);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, nVar);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function4);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function5);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function6);
            androidx.activity.a.u(iHashCode2, i0Var2, function7, i0Var2, function8);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function9);
            String str = j0Var.b;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
            TextColor textColor = z2 ? TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE : TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
            androidx.compose.ui.text.style.k kVar = androidx.compose.ui.text.style.k.f8661d;
            com.facebook.internal.x.g(str, textStyleV2, textColor, null, 1, null, 1, false, null, false, null, null, z2 ? kVar : androidx.compose.ui.text.style.k.b, i0Var2, 1597488, 0, 4008);
            androidx.compose.runtime.i0 i0Var3 = i0Var2;
            String str2 = j0Var.f72189c;
            if (str2 == null || StringsKt.T(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                i0Var3.j0(-878068984);
                i0Var3.s(false);
            } else {
                i0Var3.j0(-878068983);
                com.facebook.internal.x.g(str2, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE, androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 1, false, null, false, null, null, kVar, i0Var3, 1600944, 384, 4000);
                i0Var3 = i0Var3;
                i0Var3.s(false);
            }
            i0Var3.s(true);
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(r29, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var3, in.swiggy.android.dls.g.chalkAlpha15), androidx.compose.ui.graphics.i0.b), i0Var3, 0);
            androidx.compose.runtime.i0 i0Var4 = i0Var3;
            com.google.android.play.core.splitinstall.l.d(m0Var.f72219a, m0Var.b, m0Var.f72220c, m0Var.f72221d, qVarG, m0Var.f72224g, m0Var.f72225h, i0Var4, 0, 0);
            i0Var = i0Var4;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function6);
            androidx.activity.a.u(iHashCode3, i0Var, function7, i0Var, function8);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function9);
            int i4 = i3 >> 6;
            b(j0Var, function0, function1, function2, i0Var, (i3 & 14) | (i4 & 112) | (i4 & 896) | (i4 & 7168));
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new defpackage.v(j0Var, m0Var, z, function0, function1, function2, function3, i2);
        }
    }
}
