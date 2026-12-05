package in.swiggy.android.widget.grid.dish.first.compose;

import android.content.Context;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.addbutton.ItemButtonSize;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstDietaryType;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a1 {
    public static final void a(in.swiggy.android.widget.grid.dish.first.compose.kit.h0 h0Var, in.swiggy.android.dls.imageloading.a aVar, androidx.compose.ui.q qVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, Function1 function7, androidx.compose.runtime.m mVar, int i2) {
        Function0 function8;
        androidx.compose.ui.q qVar2;
        String str;
        h0Var.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1647504876);
        int i3 = i2 | (i0Var.g(h0Var) ? 4 : 2) | (i0Var.g(aVar) ? 32 : 16) | 384 | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function1) ? 16384 : 8192) | (i0Var.i(function2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function3) ? 1048576 : 524288) | (i0Var.i(function4) ? 8388608 : 4194304) | (i0Var.i(function5) ? 67108864 : 33554432) | (i0Var.i(function6) ? 536870912 : 268435456);
        char c2 = i0Var.i(function7) ? (char) 4 : (char) 2;
        if (i0Var.Z(i3 & 1, ((i3 & 306783379) == 306783378 && (c2 & 3) == 2) ? false : true)) {
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(h0Var.s, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            boolean z = (c2 & 14) == 4;
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.mvvm.lifecycle.b(6, function7);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarC = in.swiggy.android.widget.compose.kit.e.c(androidx.compose.ui.layout.i0.h(qVarE, 0L, 0.91f, (Function1) objU, 4), function0);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarC);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function9 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function9);
            } else {
                i0Var.w0();
            }
            Function2 function10 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function10);
            Function2 function11 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function11);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function12 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function12);
            Function1 function13 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function13);
            Function2 function14 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function14);
            int i4 = i3 & 14;
            int i5 = i3 >> 9;
            d(h0Var, aVar, function1, function3, function4, function5, function6, i0Var, (i5 & 3670016) | (i3 & 126) | ((i3 >> 6) & 896) | (i5 & 7168) | (i5 & 57344) | (i5 & 458752));
            i0Var = i0Var;
            androidx.compose.ui.q qVarI = n2.i(h0Var.f72173g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarI);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function9);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function10);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function11);
            androidx.activity.a.u(iHashCode2, i0Var, function12, i0Var, function13);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function14);
            float f2 = 8.0f;
            n1.a(i0Var, n2.g(nVar, 8.0f));
            i(h0Var.f72168a, h0Var.b, i0Var, 0);
            String str2 = h0Var.f72178l;
            if (str2 == null || StringsKt.T(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                i0Var.j0(-1230388613);
                i0Var.s(false);
                function8 = function2;
            } else {
                com.swiggy.assure.v1.x0.D(i0Var, -1230388612, nVar, 2.0f, i0Var);
                function8 = function2;
                com.facebook.internal.x.g(defpackage.w.m(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.dls.componentkit.l.dls_ck_restaurant_name_prefix), " ", str2), TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, in.swiggy.android.widget.compose.kit.e.c(androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), function8), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
                i0Var.s(false);
            }
            h(h0Var, i0Var, i4);
            if (h0Var.f72174h > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || ((str = h0Var.f72179m) != null && !StringsKt.T(str))) {
                f2 = 6.0f;
            }
            n1.a(i0Var, n2.g(nVar, f2));
            e((in.swiggy.android.widget.grid.dish.first.compose.kit.g0) y2VarCollectAsStateWithLifecycle.getValue(), i0Var, 0);
            in.swiggy.android.widget.grid.dish.first.compose.kit.f0 f0Var = h0Var.t;
            if (f0Var == null) {
                i0Var.j0(-1229430961);
                i0Var.s(false);
            } else {
                com.swiggy.assure.v1.x0.D(i0Var, -1229430960, nVar, 2.0f, i0Var);
                g(f0Var, h0Var.u, i0Var, 0);
                com.swiggy.gandalf.widgets.v2.h.D(nVar, 4.0f, i0Var, false);
            }
            i0Var.s(true);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            function8 = function2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.navigation3.ui.e(h0Var, aVar, qVar2, function0, function1, function8, function3, function4, function5, function6, function7, i2);
        }
    }

    public static final void b(final in.swiggy.android.widget.grid.dish.first.compose.kit.h0 h0Var, final Function0 function0, final Function0 function1, final Function0 function2, final Function0 function3, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-944527949);
        int i3 = i2 | (i0Var.g(h0Var) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128) | (i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function3) ? 16384 : 8192) | (i0Var.g(qVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (!i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            i0Var.c0();
        } else {
            if (h0Var.n) {
                i0Var.j0(-2101112719);
                ItemButtonSize itemButtonSize = ItemButtonSize.SMALL;
                String strA = h0Var.q;
                if (strA == null || StringsKt.T(strA)) {
                    strA = null;
                }
                if (strA == null) {
                    i0Var.j0(-1453245915);
                    strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dls.p.add_button_unavailable);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-1453247992);
                    i0Var.s(false);
                }
                in.swiggy.android.dls.compose.addbutton.p.d(qVar, itemButtonSize, strA, i0Var, ((i3 >> 15) & 14) | 48, 248);
                i0Var.s(false);
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final int i4 = 0;
                    y1VarW.f6839d = new Function2(h0Var, function0, function1, function2, function3, qVar, i2, i4) { // from class: in.swiggy.android.widget.grid.dish.first.compose.w0

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f72355a;
                        public final /* synthetic */ in.swiggy.android.widget.grid.dish.first.compose.kit.h0 b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ Function0 f72356c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ Function0 f72357d;

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public final /* synthetic */ Function0 f72358e;

                        /* JADX INFO: renamed from: f, reason: collision with root package name */
                        public final /* synthetic */ Function0 f72359f;

                        /* JADX INFO: renamed from: g, reason: collision with root package name */
                        public final /* synthetic */ androidx.compose.ui.q f72360g;

                        {
                            this.f72355a = i4;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (this.f72355a) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iT = androidx.compose.runtime.j.t(1);
                                    a1.b(this.b, this.f72356c, this.f72357d, this.f72358e, this.f72359f, this.f72360g, (androidx.compose.runtime.m) obj, iT);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    int iT2 = androidx.compose.runtime.j.t(1);
                                    a1.b(this.b, this.f72356c, this.f72357d, this.f72358e, this.f72359f, this.f72360g, (androidx.compose.runtime.m) obj, iT2);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iT3 = androidx.compose.runtime.j.t(1);
                                    a1.b(this.b, this.f72356c, this.f72357d, this.f72358e, this.f72359f, this.f72360g, (androidx.compose.runtime.m) obj, iT3);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            i0Var.j0(-2125679537);
            i0Var.s(false);
            if (!h0Var.o) {
                y1 y1VarW2 = i0Var.w();
                if (y1VarW2 != null) {
                    final int i5 = 1;
                    y1VarW2.f6839d = new Function2(h0Var, function0, function1, function2, function3, qVar, i2, i5) { // from class: in.swiggy.android.widget.grid.dish.first.compose.w0

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f72355a;
                        public final /* synthetic */ in.swiggy.android.widget.grid.dish.first.compose.kit.h0 b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ Function0 f72356c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ Function0 f72357d;

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public final /* synthetic */ Function0 f72358e;

                        /* JADX INFO: renamed from: f, reason: collision with root package name */
                        public final /* synthetic */ Function0 f72359f;

                        /* JADX INFO: renamed from: g, reason: collision with root package name */
                        public final /* synthetic */ androidx.compose.ui.q f72360g;

                        {
                            this.f72355a = i5;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (this.f72355a) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iT = androidx.compose.runtime.j.t(1);
                                    a1.b(this.b, this.f72356c, this.f72357d, this.f72358e, this.f72359f, this.f72360g, (androidx.compose.runtime.m) obj, iT);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    int iT2 = androidx.compose.runtime.j.t(1);
                                    a1.b(this.b, this.f72356c, this.f72357d, this.f72358e, this.f72359f, this.f72360g, (androidx.compose.runtime.m) obj, iT2);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iT3 = androidx.compose.runtime.j.t(1);
                                    a1.b(this.b, this.f72356c, this.f72357d, this.f72358e, this.f72359f, this.f72360g, (androidx.compose.runtime.m) obj, iT3);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(h0Var.r, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            androidx.compose.ui.q qVarG = n2.g(n2.s(qVar, 104.0f), 44.0f);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6886i, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            int i6 = i3 >> 3;
            in.swiggy.android.dish.dishviewmodels.s.c(((Number) y2VarCollectAsStateWithLifecycle.getValue()).intValue(), ((Number) y2VarCollectAsStateWithLifecycle.getValue()).intValue() == 0 ? function0 : function1, function2, function3, androidx.compose.ui.n.b, new in.swiggy.android.dls.addbutton.s(in.swiggy.android.dls.addbutton.t.f43984c), null, ThemeType.TOING, null, null, null, null, null, null, i0Var, (i6 & 896) | 12607488 | (i6 & 7168), 16192);
            i0Var.s(true);
        }
        y1 y1VarW3 = i0Var.w();
        if (y1VarW3 != null) {
            final int i7 = 2;
            y1VarW3.f6839d = new Function2(h0Var, function0, function1, function2, function3, qVar, i2, i7) { // from class: in.swiggy.android.widget.grid.dish.first.compose.w0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f72355a;
                public final /* synthetic */ in.swiggy.android.widget.grid.dish.first.compose.kit.h0 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function0 f72356c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function0 f72357d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function0 f72358e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ Function0 f72359f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f72360g;

                {
                    this.f72355a = i7;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.f72355a) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(1);
                            a1.b(this.b, this.f72356c, this.f72357d, this.f72358e, this.f72359f, this.f72360g, (androidx.compose.runtime.m) obj, iT);
                            break;
                        case 1:
                            ((Integer) obj2).getClass();
                            int iT2 = androidx.compose.runtime.j.t(1);
                            a1.b(this.b, this.f72356c, this.f72357d, this.f72358e, this.f72359f, this.f72360g, (androidx.compose.runtime.m) obj, iT2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iT3 = androidx.compose.runtime.j.t(1);
                            a1.b(this.b, this.f72356c, this.f72357d, this.f72358e, this.f72359f, this.f72360g, (androidx.compose.runtime.m) obj, iT3);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void c(final GridDishFirstDietaryType gridDishFirstDietaryType, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        y1 y1VarW;
        Function2 function2;
        int i4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1770784452);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.e(gridDishFirstDietaryType.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        final int i5 = 0;
        final int i6 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            int i7 = z0.f72378a[gridDishFirstDietaryType.ordinal()];
            if (i7 == 1) {
                i4 = in.swiggy.android.dls.i.dls_ic_veg_16dp;
            } else {
                if (i7 != 2) {
                    if (i7 == 3) {
                        i4 = in.swiggy.android.dls.i.dls_ic_egg_16dp;
                    } else {
                        if (i7 != 4) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW == null) {
                            return;
                        } else {
                            function2 = new Function2() { // from class: in.swiggy.android.widget.grid.dish.first.compose.v0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    int i8 = i5;
                                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                                    ((Integer) obj2).intValue();
                                    switch (i8) {
                                        case 0:
                                            a1.c(gridDishFirstDietaryType, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                            break;
                                        default:
                                            a1.c(gridDishFirstDietaryType, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    y1VarW.f6839d = function2;
                }
                i4 = in.swiggy.android.dls.i.dls_ic_non_veg_16dp;
            }
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i4, i0Var, 0), null, n2.o(androidx.compose.ui.n.b, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
        } else {
            i0Var.c0();
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2() { // from class: in.swiggy.android.widget.grid.dish.first.compose.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i8 = i6;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).intValue();
                    switch (i8) {
                        case 0:
                            a1.c(gridDishFirstDietaryType, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            a1.c(gridDishFirstDietaryType, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void d(final in.swiggy.android.widget.grid.dish.first.compose.kit.h0 h0Var, final in.swiggy.android.dls.imageloading.a aVar, Function0 function0, Function0 function1, Function0 function2, final Function0 function3, final Function0 function4, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        final Function0 function5;
        Function0 function6;
        Function0 function7;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1422493279);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(h0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? i0Var2.g(aVar) : i0Var2.i(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            function5 = function0;
            i3 |= i0Var2.i(function5) ? 256 : 128;
        } else {
            function5 = function0;
        }
        if ((i2 & 3072) == 0) {
            function6 = function1;
            i3 |= i0Var2.i(function6) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            function6 = function1;
        }
        if ((i2 & 24576) == 0) {
            function7 = function2;
            i3 |= i0Var2.i(function7) ? 16384 : 8192;
        } else {
            function7 = function2;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var2.i(function3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i3 |= i0Var2.i(function4) ? 1048576 : 524288;
        }
        if (i0Var2.Z(i3 & 1, (599187 & i3) != 599186)) {
            float f2 = h0Var.f72172f;
            Float fValueOf = Float.valueOf(f2);
            if (!(f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                fValueOf = null;
            }
            final float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 1.0f;
            final Function0 function8 = function7;
            final Function0 function9 = function6;
            i0Var = i0Var2;
            z2.a(n2.e(androidx.compose.ui.n.b, 1.0f), null, false, androidx.compose.runtime.internal.g.d(-1698330315, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.grid.dish.first.compose.y0
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    in.swiggy.android.widget.grid.dish.first.compose.kit.h0 h0Var2;
                    boolean z;
                    androidx.compose.ui.n nVar;
                    Context context;
                    androidx.compose.runtime.i0 i0Var3;
                    int i4;
                    String str;
                    boolean z2;
                    in.swiggy.android.dls.imageloading.a aVar2;
                    androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    yVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                    }
                    androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var4.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                        androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var4.k(i1.f8066h);
                        Context context2 = (Context) i0Var4.k(AndroidCompositionLocals_androidKt.b);
                        float fD = yVar.d();
                        int iS = dVar.S(yVar.d());
                        if (iS < 1) {
                            iS = 1;
                        }
                        int i5 = (int) (iS * fFloatValue);
                        if (i5 < 1) {
                            i5 = 1;
                        }
                        float fN0 = dVar.n0(i5);
                        androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_dish_placeholder, i0Var4, 0);
                        in.swiggy.android.widget.grid.dish.first.compose.kit.h0 h0Var3 = h0Var;
                        boolean z3 = h0Var3.n;
                        boolean zH = i0Var4.h(z3);
                        Object objU = i0Var4.U();
                        if (zH || objU == androidx.compose.runtime.l.f6605a) {
                            if (z3) {
                                float[] fArrG = in.swiggy.android.accounts.utils.b.g();
                                in.swiggy.android.accounts.utils.b.C(fArrG);
                                objU = new androidx.compose.ui.graphics.c0(fArrG);
                            } else {
                                objU = null;
                            }
                            i0Var4.t0(objU);
                        }
                        androidx.compose.ui.graphics.b0 b0Var = (androidx.compose.ui.graphics.b0) objU;
                        androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarI = com.swiggy.gandalf.widgets.v2.h.i(16.0f, n2.g(n2.e(nVar2, 1.0f), fN0), i0Var4, 468356887);
                        in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var4.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var4.s(false);
                        androidx.compose.ui.q qVarC = in.swiggy.android.widget.compose.kit.e.c(androidx.compose.foundation.p.d(qVarI, wVar.r0(), androidx.compose.ui.graphics.i0.b), function5);
                        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
                        androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                        int iHashCode = Long.hashCode(i0Var4.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var4.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var4, qVarC);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function10 = androidx.compose.ui.node.f.b;
                        i0Var4.n0();
                        int i6 = iS;
                        if (i0Var4.S) {
                            i0Var4.l(function10);
                        } else {
                            i0Var4.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var4, z0VarD, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var4, kVarM, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var4, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var4, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var4, qVarD, androidx.compose.ui.node.f.f7794d);
                        String str2 = h0Var3.f72169c;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        if (StringsKt.T(str3) || (aVar2 = aVar) == null) {
                            h0Var2 = h0Var3;
                            z = z3;
                            if (StringsKt.T(str3)) {
                                nVar = nVar2;
                                context = context2;
                                i0Var4.j0(-1296518535);
                                in.swiggy.android.dls.compose.imagecard.g.a(null, n2.f3607c, cVarA0, null, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, h0Var2.n, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var4, 224822, 0, 1920);
                                i0Var3 = i0Var4;
                                i4 = 0;
                                i0Var3.s(false);
                            } else {
                                i0Var4.j0(-1297121671);
                                BusinessLine businessLine = BusinessLine.Food;
                                context2.getClass();
                                businessLine.getClass();
                                if (kotlin.text.x.x(str3, "http", false)) {
                                    str = str3;
                                    context = context2;
                                } else {
                                    String strJ = in.swiggy.android.commons.utils.imageutil.g.j(context2, str3, i6, i5, false, false, false, businessLine, false, false, 1536);
                                    context = context2;
                                    str = strJ;
                                }
                                nVar = nVar2;
                                coil.compose.l.b(str, null, n2.f3607c, cVarA0, cVarA0, null, null, null, null, androidx.compose.ui.layout.o.f7679a, b0Var, i0Var4, 37296, 6, 11232);
                                i0Var3 = i0Var4;
                                i4 = 0;
                                i0Var3.s(false);
                            }
                        } else {
                            i0Var4.j0(-1297584253);
                            z = z3;
                            h0Var2 = h0Var3;
                            in.swiggy.android.dls.compose.imagecard.g.b(str3, aVar2, n2.f3607c, cVarA0, null, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, h0Var3.n, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var4, 1798528, 16128);
                            i0Var3 = i0Var4;
                            i4 = 0;
                            i0Var3.s(false);
                            nVar = nVar2;
                            context = context2;
                        }
                        androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_dish_first_revamped_shadow_toing, i0Var3, i4), null, n2.f3607c, null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var3, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                        String strJ2 = h0Var2.f72170d;
                        if (strJ2 == null || StringsKt.T(strJ2)) {
                            strJ2 = null;
                        }
                        androidx.compose.ui.layout.n nVar3 = androidx.compose.ui.layout.o.b;
                        androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
                        if (strJ2 == null) {
                            i0Var3.j0(-1295781945);
                            i0Var3.s(false);
                            z2 = false;
                        } else {
                            i0Var3.j0(-1295781944);
                            int iS2 = dVar.S(22.0f);
                            BusinessLine businessLine2 = BusinessLine.Food;
                            context.getClass();
                            businessLine2.getClass();
                            if (!kotlin.text.x.x(strJ2, "http", false)) {
                                strJ2 = in.swiggy.android.commons.utils.imageutil.g.j(context, strJ2, iS2, 0, false, false, false, businessLine2, false, false, 1536);
                            }
                            coil.compose.l.a(strJ2, null, n2.g(n2.e(androidx.compose.foundation.layout.k.o(wVar2.a(nVar, gVar), 6.0f, 6.0f, 25.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 1.0f), 22.0f), null, androidx.compose.ui.b.f6881d, nVar3, null, i0Var3, 1769520, 920);
                            z2 = false;
                            i0Var3.s(false);
                        }
                        in.swiggy.android.widget.grid.dish.first.compose.kit.p pVar = h0Var2.f72171e;
                        if (pVar == null) {
                            i0Var3.j0(-1294983323);
                        } else {
                            float f3 = pVar.f72250c;
                            i0Var3.j0(-1294983322);
                            float f4 = pVar.b * fD;
                            String strJ3 = pVar.f72249a;
                            int iS3 = dVar.S(f4);
                            float f5 = f3 * f4;
                            int iS4 = dVar.S(f5);
                            BusinessLine businessLine3 = BusinessLine.Food;
                            context.getClass();
                            strJ3.getClass();
                            businessLine3.getClass();
                            if (!kotlin.text.x.x(strJ3, "http", false)) {
                                strJ3 = in.swiggy.android.commons.utils.imageutil.g.j(context, strJ3, iS3, iS4, false, false, false, businessLine3, false, false, 1536);
                            }
                            coil.compose.l.a(strJ3, null, n2.g(n2.s(androidx.compose.foundation.layout.k.o(wVar2.a(nVar, androidx.compose.ui.b.f6880c), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, pVar.f72251d, pVar.f72252e, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), f4), f5), null, null, nVar3, null, i0Var3, 1572912, 952);
                            z2 = false;
                        }
                        i0Var3.s(z2);
                        androidx.compose.runtime.i0 i0Var5 = i0Var3;
                        a1.b(h0Var2, function9, function8, function3, function4, androidx.compose.foundation.layout.k.o(wVar2.a(nVar, androidx.compose.ui.b.f6886i), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, z ? 4.0f : 5.0f, 3), i0Var5, 0);
                        i0Var5.s(true);
                    } else {
                        i0Var4.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var2), i0Var, 3078, 6);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.navigation3.ui.h(h0Var, aVar, function0, function1, function2, function3, function4, i2, 6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    public static final void e(final in.swiggy.android.widget.grid.dish.first.compose.kit.g0 g0Var, androidx.compose.runtime.m mVar, final int i2) {
        final in.swiggy.android.widget.grid.dish.first.compose.kit.g0 g0Var2;
        final ?? r0;
        androidx.compose.foundation.shape.f fVarB;
        boolean z;
        long jE;
        androidx.compose.ui.q qVar;
        boolean z2;
        boolean z3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-40059297);
        int i3 = i2 | (i0Var.g(g0Var) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            String str = g0Var.b;
            String str2 = g0Var.f72163a;
            String str3 = g0Var.f72166e;
            String str4 = g0Var.f72165d;
            boolean z4 = g0Var.f72164c;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (str == null || StringsKt.T(str)) {
                i0Var.j0(594532103);
                com.facebook.internal.x.g(str2, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 0, false, null, false, null, null, null, i0Var, 28080, 0, 8160);
                final int i4 = 0;
                i0Var.s(false);
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2(g0Var, i2, i4) { // from class: in.swiggy.android.widget.grid.dish.first.compose.x0

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f72369a;
                        public final /* synthetic */ in.swiggy.android.widget.grid.dish.first.compose.kit.g0 b;

                        {
                            this.f72369a = i4;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i5 = this.f72369a;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).getClass();
                            switch (i5) {
                                case 0:
                                    a1.e(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                                default:
                                    a1.e(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            i0Var.j0(576874627);
            i0Var.s(false);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            com.facebook.internal.x.g(str, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 0, false, null, false, null, null, androidx.compose.ui.text.style.k.f8661d, i0Var, 25008, 384, 4072);
            n1.a(i0Var, n2.s(nVar, 4.0f));
            if (!z4 || str4 == null || StringsKt.T(str4)) {
                fVarB = z4 ? androidx.compose.foundation.shape.g.b(6.0f) : androidx.compose.foundation.shape.g.b(16.0f);
            } else {
                fVarB = androidx.compose.foundation.shape.g.c(6.0f, 2.0f, 2.0f, 6.0f);
            }
            TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_BOLD;
            TextColor textColor = z4 ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : TextColor.SPECIAL_PRICE_TEXT;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(nVar, fVarB);
            if (z4) {
                i0Var.j0(1882886316);
                jE = androidx.compose.ui.text.android.k.e(TextColor.FOOD_DEAL_RUSH_PRIMARY, i0Var);
                z = false;
                i0Var.s(false);
            } else {
                z = false;
                i0Var.j0(1882888556);
                jE = androidx.compose.ui.text.android.k.e(TextColor.SPECIAL_PRICE_BACKGROUND, i0Var);
                i0Var.s(false);
            }
            androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(qVarA, jE, androidx.compose.ui.graphics.i0.b);
            if (z4) {
                i0Var.j0(1882891595);
                i0Var.s(z);
                qVar = nVar;
            } else {
                i0Var.j0(1882893172);
                androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(nVar, 1.0f, androidx.compose.ui.graphics.a0.c(0.15f, androidx.compose.ui.text.android.k.e(TextColor.SPECIAL_PRICE_TEXT, i0Var), 14), fVarB);
                i0Var.s(z);
                qVar = qVarF;
            }
            com.facebook.internal.x.g(str2, textStyleV2, textColor, androidx.compose.foundation.layout.k.n(qVarD2.then(qVar), 5.0f, 1.0f, 6.0f, 1.0f), 1, null, 0, false, null, false, null, null, null, i0Var, 24624, 0, 8160);
            if (!z4 || str4 == null || StringsKt.T(str4) || str3 == null || StringsKt.T(str3)) {
                z2 = true;
                z3 = false;
                i0Var.j0(-1779258849);
            } else {
                i0Var.j0(-1759364134);
                androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
                TextStyleV2 textStyleV3 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                TextColor textColor2 = TextColor.FOOD_DEAL_RUSH_PRIMARY;
                com.facebook.internal.x.g(str4, textStyleV3, textColor2, null, 1, null, 0, false, null, false, null, null, null, i0Var, 25008, 0, 8168);
                com.facebook.internal.x.g(str3, TextStyleV2.CAPTION_NEUTRAL_BOLD, textColor2, null, 1, null, 0, false, null, false, null, null, null, i0Var, 25008, 0, 8168);
                z2 = true;
                i0Var.s(true);
                z3 = false;
            }
            i0Var.s(z3);
            i0Var.s(z2);
            g0Var2 = g0Var;
            r0 = z2;
        } else {
            g0Var2 = g0Var;
            r0 = 1;
            i0Var.c0();
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new Function2(g0Var2, i2, r0) { // from class: in.swiggy.android.widget.grid.dish.first.compose.x0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f72369a;
                public final /* synthetic */ in.swiggy.android.widget.grid.dish.first.compose.kit.g0 b;

                {
                    this.f72369a = r0;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i5 = this.f72369a;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i5) {
                        case 0:
                            a1.e(this.b, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            a1.e(this.b, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void f(in.swiggy.android.widget.grid.dish.first.compose.kit.e0 e0Var, String str, androidx.compose.runtime.m mVar, int i2) {
        Object failure;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1220140314);
        int i3 = (i0Var.g(e0Var) ? 4 : 2) | i2 | (i0Var.g(str) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            boolean z = (i3 & 112) == 32;
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                try {
                    kotlin.k kVar = Result.b;
                    failure = URLDecoder.decode(str, StandardCharsets.UTF_8.name());
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                if (failure instanceof Result.Failure) {
                    failure = str;
                }
                objU = (String) failure;
                i0Var.t0(objU);
            }
            String strJ = (String) objU;
            int iS = dVar.S(20.0f);
            boolean zG = i0Var.g(strJ) | i0Var.e(iS);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                strJ.getClass();
                BusinessLine businessLine = BusinessLine.Food;
                context.getClass();
                businessLine.getClass();
                if (!kotlin.text.x.x(strJ, "http", false)) {
                    strJ = in.swiggy.android.commons.utils.imageutil.g.j(context, strJ, iS, 0, false, false, false, businessLine, false, false, 1536);
                }
                i0Var.t0(strJ);
                objU2 = strJ;
            }
            String str2 = (String) objU2;
            boolean z2 = e0Var.b;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.layout.n nVar2 = androidx.compose.ui.layout.o.b;
            if (z2) {
                i0Var.j0(-891319872);
                str2.getClass();
                com.airbnb.lottie.compose.c.b(com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str2), null, i0Var, 0, 62).getValue(), n2.o(nVar, 20.0f), false, null, 1, false, nVar2, false, i0Var, 1572912, 1572864, 4128700);
                i0Var.s(false);
            } else {
                i0Var.j0(-891025651);
                coil.compose.l.a(str2, null, n2.o(nVar, 20.0f), null, null, nVar2, null, i0Var, 1573296, 952);
                i0Var = i0Var;
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(e0Var, str, i2, 5);
        }
    }

    public static final void g(in.swiggy.android.widget.grid.dish.first.compose.kit.f0 f0Var, kotlinx.coroutines.flow.e0 e0Var, androidx.compose.runtime.m mVar, int i2) {
        Object gridDishFirstToingV2RendererKt$ToingPriceComparisonStrip$1$1;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1028915375);
        int i3 = (i0Var.g(f0Var) ? 4 : 2) | i2 | (i0Var.i(e0Var) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(e0Var, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, (i3 >> 3) & 14, 7);
            ArrayList arrayList = f0Var.f72160a;
            boolean zG = i0Var.g(arrayList);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = androidx.compose.runtime.j.p(0);
                i0Var.t0(objU);
            }
            g1 g1Var = (g1) objU;
            float fV0 = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).v0(22.0f);
            boolean zG2 = i0Var.g(arrayList);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var.t0(objU2);
            }
            androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) objU2;
            Boolean bool = (Boolean) y2VarCollectAsStateWithLifecycle.getValue();
            bool.booleanValue();
            Float fValueOf = Float.valueOf(fV0);
            boolean zG3 = i0Var.g(y2VarCollectAsStateWithLifecycle) | ((i3 & 14) == 4) | i0Var.i(bVar) | i0Var.d(fV0) | i0Var.g(g1Var);
            Object objU3 = i0Var.U();
            if (zG3 || objU3 == w0Var) {
                gridDishFirstToingV2RendererKt$ToingPriceComparisonStrip$1$1 = new GridDishFirstToingV2RendererKt$ToingPriceComparisonStrip$1$1(f0Var, bVar, fV0, y2VarCollectAsStateWithLifecycle, g1Var, null);
                i0Var.t0(gridDishFirstToingV2RendererKt$ToingPriceComparisonStrip$1$1);
            } else {
                gridDishFirstToingV2RendererKt$ToingPriceComparisonStrip$1$1 = objU3;
            }
            androidx.compose.runtime.j.h(f0Var, bool, fValueOf, (Function2) gridDishFirstToingV2RendererKt$ToingPriceComparisonStrip$1$1, i0Var);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarB = androidx.compose.ui.draw.n.b(n2.g(n2.e(nVar, 1.0f), 22.0f));
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            in.swiggy.android.widget.grid.dish.first.compose.kit.e0 e0Var2 = (in.swiggy.android.widget.grid.dish.first.compose.kit.e0) arrayList.get(((s2) g1Var).i());
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            boolean zI = i0Var.i(bVar);
            Object objU4 = i0Var.U();
            if (zI || objU4 == w0Var) {
                objU4 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 8);
                i0Var.t0(objU4);
            }
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.ui.graphics.i0.h(k0Var, (Function1) objU4), 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            String str = e0Var2.f72155a;
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str == null) {
                i0Var.j0(-439913365);
                i0Var.s(false);
            } else {
                i0Var.j0(-439913364);
                f(e0Var2, str, i0Var, 0);
                com.swiggy.gandalf.widgets.v2.h.v(nVar, 2.0f, i0Var, false);
            }
            com.facebook.internal.x.g(e0Var2.f72156c, e0Var2.f72158e, e0Var2.f72157d, new r1(1.0f, true), 1, null, 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8096);
            i0Var = i0Var;
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(f0Var, e0Var, i2, 6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public static final void h(final in.swiggy.android.widget.grid.dish.first.compose.kit.h0 h0Var, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        final ?? r1;
        androidx.compose.runtime.i0 i0Var;
        y1 y1VarW;
        Function2 function2;
        boolean z;
        androidx.compose.runtime.i0 i0Var2;
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(-784076644);
        if ((i2 & 6) == 0) {
            i3 = (i0Var3.g(h0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        final int i4 = 1;
        if (i0Var3.Z(i3 & 1, (i3 & 3) != 2)) {
            boolean z2 = h0Var.f72174h > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            String str = h0Var.f72179m;
            String str2 = (str == null || StringsKt.T(str)) ? null : str;
            if (z2 || str2 != null) {
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 4.0f, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var3, 48);
                int iHashCode = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarO);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function0);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(i0Var3, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
                if (z2) {
                    i0Var3.j0(1752819670);
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_star, i0Var3, 0), null, n2.o(nVar, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(h0Var.f72176j, i0Var3), 5), i0Var3, 440, 56);
                    n1.a(i0Var3, n2.s(nVar, 3.0f));
                    androidx.compose.runtime.i0 i0Var4 = i0Var3;
                    z = false;
                    com.facebook.internal.x.g(String.valueOf(h0Var.f72174h), TextStyleV2.OVERLINE_NEUTRAL_BOLD, h0Var.f72176j, null, 1, null, 0, false, null, false, null, null, null, i0Var4, 24624, 0, 8168);
                    String str3 = h0Var.f72175i;
                    if (str3 == null) {
                        i0Var4.j0(1753492059);
                    } else {
                        com.swiggy.assure.v1.x0.t(i0Var4, 1753492060, nVar, 2.0f, i0Var4);
                        com.facebook.internal.x.g(str3, TextStyleV2.OVERLINE_NEUTRAL_REGULAR, h0Var.f72177k, null, 1, null, 0, false, null, false, null, null, null, i0Var4, 24624, 0, 8168);
                    }
                    i0Var4.s(false);
                    i0Var2 = i0Var4;
                } else {
                    z = false;
                    i0Var3.j0(1736660610);
                    i0Var2 = i0Var3;
                }
                i0Var2.s(z);
                if (str2 == 0) {
                    i0Var2.j0(1753839104);
                } else {
                    i0Var2.j0(1753839105);
                    com.facebook.internal.x.g(z2 ? " • ".concat(str2) : str2, TextStyleV2.OVERLINE_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var2, 1597872, 0, 8104);
                }
                i0Var2.s(z);
                i0Var2.s(true);
                r1 = z;
                i0Var = i0Var2;
            } else {
                y1VarW = i0Var3.w();
                if (y1VarW == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: in.swiggy.android.widget.grid.dish.first.compose.u0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i5 = i4;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).intValue();
                            switch (i5) {
                                case 0:
                                    a1.h(h0Var, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                default:
                                    a1.h(h0Var, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            }
            y1VarW.f6839d = function2;
        }
        r1 = 0;
        i0Var3.c0();
        i0Var = i0Var3;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2() { // from class: in.swiggy.android.widget.grid.dish.first.compose.u0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i5 = r1;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).intValue();
                    switch (i5) {
                        case 0:
                            a1.h(h0Var, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            a1.h(h0Var, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void i(String str, GridDishFirstDietaryType gridDishFirstDietaryType, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1283427906);
        int i4 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.e(gridDishFirstDietaryType.ordinal()) ? 32 : 16);
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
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
            c(gridDishFirstDietaryType, i0Var, (i4 >> 3) & 14);
            if (gridDishFirstDietaryType != GridDishFirstDietaryType.NONE) {
                com.swiggy.assure.v1.x0.t(i0Var, -727688023, nVar, 4.0f, i0Var);
            } else {
                i0Var.j0(-1098319872);
            }
            i0Var.s(false);
            com.facebook.internal.x.g(str, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, new r1(1.0f, true), 2, null, 2, false, null, false, null, null, null, i0Var, (i4 & 14) | 1597872, 0, 8096);
            i3 = 1;
            i0Var.s(true);
        } else {
            i3 = 1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q(str, gridDishFirstDietaryType, i2, i3);
        }
    }
}
