package in.swiggy.android.widget.grid.dish.first.compose;

import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.y1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.compose.kit.ImageBucket;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstDietaryType;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstRatingBand;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d0 {
    public static final void a(GridDishFirstDietaryType gridDishFirstDietaryType, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1116415828);
        int i4 = (i0Var.e(gridDishFirstDietaryType.ordinal()) ? 4 : 2) | i2;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            int i5 = c0.f71874a[gridDishFirstDietaryType.ordinal()];
            if (i5 == 1) {
                i3 = in.swiggy.android.dls.i.dls_ic_veg_16dp;
            } else if (i5 == 2) {
                i3 = in.swiggy.android.dls.i.dls_ic_non_veg_16dp;
            } else {
                if (i5 != 3) {
                    if (i5 != 4) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    y1 y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new w(gridDishFirstDietaryType, i2, 3);
                        return;
                    }
                    return;
                }
                i3 = in.swiggy.android.dls.i.dls_ic_egg_16dp;
            }
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i3, i0Var, 0), null, n2.o(androidx.compose.ui.n.b, kotlin.jvm.internal.m.j(i0Var, in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp)), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
        } else {
            i0Var.c0();
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new w(gridDishFirstDietaryType, i2, 4);
        }
    }

    public static final void b(final in.swiggy.android.widget.grid.dish.first.compose.kit.j0 j0Var, final Function0 function0, final Function0 function1, final Function0 function2, androidx.compose.runtime.m mVar, final int i2) {
        y1 y1VarW;
        Function2 function3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1757417344);
        int i3 = i2 | (i0Var.g(j0Var) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128) | (i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            boolean z = j0Var.f72194h;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (z) {
                i0Var.j0(-431019252);
                com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(-328582128, new in.swiggy.android.feature.landing.service.b(17, j0Var.f72197k, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp), 7), j0Var), i0Var), i0Var, 54);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i4 = 0;
                function3 = new Function2(j0Var, function0, function1, function2, i2, i4) { // from class: in.swiggy.android.widget.grid.dish.first.compose.a0

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f71866a;
                    public final /* synthetic */ in.swiggy.android.widget.grid.dish.first.compose.kit.j0 b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ Function0 f71867c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ Function0 f71868d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ Function0 f71869e;

                    {
                        this.f71866a = i4;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (this.f71866a) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(24577);
                                d0.b(this.b, this.f71867c, this.f71868d, this.f71869e, (androidx.compose.runtime.m) obj, iT);
                                break;
                            case 1:
                                ((Integer) obj2).getClass();
                                int iT2 = androidx.compose.runtime.j.t(24577);
                                d0.b(this.b, this.f71867c, this.f71868d, this.f71869e, (androidx.compose.runtime.m) obj, iT2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iT3 = androidx.compose.runtime.j.t(24577);
                                d0.b(this.b, this.f71867c, this.f71868d, this.f71869e, (androidx.compose.runtime.m) obj, iT3);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                i0Var.j0(-453212958);
                i0Var.s(false);
                if (j0Var.f72195i) {
                    in.swiggy.android.dish.dishviewmodels.s.c(((Number) FlowExtKt.collectAsStateWithLifecycle(j0Var.f72198l, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7).getValue()).intValue(), function0, function1, function2, nVar, in.swiggy.android.dls.addbutton.r.f43982c, ItemEmphasis.HIGH, null, null, null, null, null, null, in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.dls.componentkit.l.dls_ck_add_item_description, new Object[]{j0Var.f72188a, ""}, i0Var), i0Var, (i3 & 112) | 1572864 | (i3 & 896) | (i3 & 7168) | 24576, 8064);
                } else {
                    y1VarW = i0Var.w();
                    if (y1VarW == null) {
                        return;
                    }
                    final int i5 = 1;
                    function3 = new Function2(j0Var, function0, function1, function2, i2, i5) { // from class: in.swiggy.android.widget.grid.dish.first.compose.a0

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f71866a;
                        public final /* synthetic */ in.swiggy.android.widget.grid.dish.first.compose.kit.j0 b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ Function0 f71867c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ Function0 f71868d;

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public final /* synthetic */ Function0 f71869e;

                        {
                            this.f71866a = i5;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (this.f71866a) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iT = androidx.compose.runtime.j.t(24577);
                                    d0.b(this.b, this.f71867c, this.f71868d, this.f71869e, (androidx.compose.runtime.m) obj, iT);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    int iT2 = androidx.compose.runtime.j.t(24577);
                                    d0.b(this.b, this.f71867c, this.f71868d, this.f71869e, (androidx.compose.runtime.m) obj, iT2);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iT3 = androidx.compose.runtime.j.t(24577);
                                    d0.b(this.b, this.f71867c, this.f71868d, this.f71869e, (androidx.compose.runtime.m) obj, iT3);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            }
            y1VarW.f6839d = function3;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i6 = 2;
            function3 = new Function2(j0Var, function0, function1, function2, i2, i6) { // from class: in.swiggy.android.widget.grid.dish.first.compose.a0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f71866a;
                public final /* synthetic */ in.swiggy.android.widget.grid.dish.first.compose.kit.j0 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function0 f71867c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function0 f71868d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function0 f71869e;

                {
                    this.f71866a = i6;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.f71866a) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(24577);
                            d0.b(this.b, this.f71867c, this.f71868d, this.f71869e, (androidx.compose.runtime.m) obj, iT);
                            break;
                        case 1:
                            ((Integer) obj2).getClass();
                            int iT2 = androidx.compose.runtime.j.t(24577);
                            d0.b(this.b, this.f71867c, this.f71868d, this.f71869e, (androidx.compose.runtime.m) obj, iT2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iT3 = androidx.compose.runtime.j.t(24577);
                            d0.b(this.b, this.f71867c, this.f71868d, this.f71869e, (androidx.compose.runtime.m) obj, iT3);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function3;
        }
    }

    public static final void c(String str, TextStyleV2 textStyleV2, TextColor textColor, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1096333422);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(null) ? 32 : 16) | (i0Var.g(qVar) ? 1048576 : 524288);
        if (i0Var.Z(i3 & 1, (599187 & i3) != 599186)) {
            boolean z = ((i3 & 14) == 4) | ((i3 & 112) == 32);
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new androidx.compose.ui.text.h(str);
                i0Var.t0(objU);
            }
            com.facebook.internal.x.d(qVar, (androidx.compose.ui.text.h) objU, textStyleV2, textColor, 1, null, 1, false, null, null, false, i0Var, ((i3 >> 18) & 14) | 1600896, 1952);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.dish.compose.v(i2, 3, str, textStyleV2, textColor, qVar);
        }
    }

    public static final void d(in.swiggy.android.widget.grid.dish.first.compose.kit.j0 j0Var, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, androidx.compose.ui.q qVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        j0Var.getClass();
        aVar.getClass();
        aVar2.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-793746120);
        int i3 = i2 | (i0Var.g(j0Var) ? 4 : 2) | (i0Var.g(null) ? 32 : 16) | (i0Var.g(aVar) ? 256 : 128) | (i0Var.g(aVar2) ? Barcode.FORMAT_PDF417 : 1024) | 24576 | (i0Var.i(function0) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function1) ? 1048576 : 524288) | (i0Var.i(function2) ? 8388608 : 4194304) | (i0Var.i(function3) ? 67108864 : 33554432) | (i0Var.i(function4) ? 536870912 : 268435456);
        if (i0Var.Z(i3 & 1, (306783379 & i3) != 306783378)) {
            com.facebook.appevents.internal.e.e(ThemeColorMode.Dark, androidx.compose.runtime.internal.g.d(1473263149, new in.swiggy.address.v5.ui.c(aVar, aVar2, j0Var, function0, function2, function3, function4, function1), i0Var), i0Var, 54);
            qVar2 = androidx.compose.ui.n.b;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.giftcard.orders.ui.f(j0Var, aVar, aVar2, qVar2, function0, function1, function2, function3, function4, i2);
        }
    }

    public static final void e(in.swiggy.android.widget.grid.dish.first.compose.kit.j0 j0Var, Function0 function0, Function0 function1, Function0 function2, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1358314523);
        int i3 = i2 | (i0Var.g(j0Var) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128) | (i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            z2.a(qVar, null, false, androidx.compose.runtime.internal.g.d(-1906422543, new androidx.compose.foundation.contextmenu.e(j0Var, function0, function1, function2), i0Var), i0Var, 3078, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.k(j0Var, function0, function1, function2, qVar, i2, 20);
        }
    }

    public static final void f(in.swiggy.android.widget.grid.dish.first.compose.kit.j0 j0Var, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        in.swiggy.android.widget.grid.dish.first.compose.kit.j0 j0Var2;
        androidx.compose.ui.q qVar2 = qVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(681555690);
        androidx.compose.ui.graphics.c0 c0Var = null;
        int i3 = i2 | (i0Var.g(j0Var) ? 4 : 2) | (i0Var.g(null) ? 32 : 16) | (i0Var.g(qVar2) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_dish_placeholder, i0Var, 0);
            boolean zH = i0Var.h(j0Var.f72194h);
            Object objU = i0Var.U();
            if (zH || objU == androidx.compose.runtime.l.f6605a) {
                if (j0Var.f72194h) {
                    float[] fArrG = in.swiggy.android.accounts.utils.b.g();
                    in.swiggy.android.accounts.utils.b.C(fArrG);
                    c0Var = new androidx.compose.ui.graphics.c0(fArrG);
                }
                i0Var.t0(c0Var);
                objU = c0Var;
            }
            androidx.compose.ui.graphics.b0 b0Var = (androidx.compose.ui.graphics.b0) objU;
            String str = j0Var.f72191e;
            if (str == null) {
                str = "";
            }
            if (str.length() > 0) {
                i0Var.j0(1916118343);
                coil.compose.l.b(in.swiggy.android.utils.toolargetool.d.C(str, ImageBucket.AGGRESSIVE, i0Var, 48), null, qVar, cVarA0, cVarA0, null, null, null, null, androidx.compose.ui.layout.o.f7679a, b0Var, i0Var, (i3 & 896) | 36912, 6, 11232);
                i0Var.s(false);
                j0Var2 = j0Var;
                qVar2 = qVar;
            } else {
                i0Var.j0(1916561302);
                j0Var2 = j0Var;
                qVar2 = qVar;
                in.swiggy.android.dls.compose.imagecard.g.a(null, qVar2, cVarA0, null, kotlin.jvm.internal.m.j(i0Var, in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, j0Var2.f72194h, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, ((i3 >> 3) & 112) | 200198, 0, 1920);
                i0Var = i0Var;
                i0Var.s(false);
            }
        } else {
            j0Var2 = j0Var;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.instamartcommons.fragments.b(j0Var2, qVar2, i2, 29);
        }
    }

    public static final void g(String str, GridDishFirstRatingBand gridDishFirstRatingBand, androidx.compose.runtime.m mVar, int i2) {
        TextColor textColor;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(983989646);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.e(gridDishFirstRatingBand.ordinal()) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            int i4 = c0.b[gridDishFirstRatingBand.ordinal()];
            if (i4 == 1) {
                textColor = TextColor.RATING_LOW;
            } else if (i4 == 2) {
                textColor = TextColor.RATING_MEDIUM;
            } else {
                if (i4 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                textColor = TextColor.RATING_VERY_GOOD;
            }
            float fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(kotlin.jvm.internal.m.j(i0Var, in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.g(nVar, fJ), androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var, in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp))), androidx.compose.ui.text.android.k.e(textColor, i0Var), androidx.compose.ui.graphics.i0.b));
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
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
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_star, i0Var, 0), null, n2.o(nVar, kotlin.jvm.internal.m.j(i0Var, in.swiggy.dls.componentkit.e.dls_ck_dimen_9dp)), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            n1.a(i0Var, n2.s(nVar, kotlin.jvm.internal.m.j(i0Var, in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp)));
            com.facebook.internal.x.g(str, TextStyleV2.CAPTION_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 1, null, 0, false, null, false, null, null, null, i0Var, (i3 & 14) | 25008, 0, 8168);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.instamartcommons.fragments.b(str, gridDishFirstRatingBand, i2, 28);
        }
    }
}
