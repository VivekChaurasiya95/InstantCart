package in.swiggy.android.widget.grid.dish.first.compose;

import android.graphics.Color;
import android.view.View;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.text.b1;
import androidx.compose.foundation.text.d1;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.j1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.compose.screen.host.sf;
import in.swiggy.android.dls.addbutton.ItemButtonSize;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstDietaryType;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class l0 {
    public static final void a(final in.swiggy.android.widget.grid.dish.first.compose.kit.z zVar, final in.swiggy.android.dls.imageloading.a aVar, androidx.compose.ui.q qVar, Function0 function0, final Function0 function1, final Function0 function2, final Function0 function3, final Function0 function4, final Function0 function5, androidx.compose.runtime.m mVar, int i2) {
        zVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1950820864);
        int i3 = i2 | (i0Var.g(zVar) ? 4 : 2) | (i0Var.g(aVar) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function1) ? 16384 : 8192) | (i0Var.i(function2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function3) ? 1048576 : 524288) | (i0Var.i(function4) ? 8388608 : 4194304) | (i0Var.i(function5) ? 67108864 : 33554432);
        if (i0Var.Z(i3 & 1, (38347923 & i3) != 38347922)) {
            final y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(zVar.n, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU);
            }
            final h1 h1Var = (h1) objU;
            LifecycleOwner lifecycleOwner = (LifecycleOwner) i0Var.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
            boolean zG = i0Var.g(lifecycleOwner);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                objU2 = androidx.compose.runtime.t.p(Boolean.valueOf(lifecycleOwner.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)));
                i0Var.t0(objU2);
            }
            final h1 h1Var2 = (h1) objU2;
            final View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = androidx.camera.camera2.internal.l.e(i0Var);
            }
            final androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU3;
            y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) androidx.compose.foundation.interaction.e.b(lVar, i0Var).getValue()).booleanValue() ? 0.97f : 1.0f, androidx.compose.animation.core.c.i(100, 0, null, 6), "toing-bold-v2-press-scale", null, i0Var, 3120, 20);
            boolean zG2 = i0Var.g(h1Var2) | i0Var.i(lifecycleOwner);
            Object objU4 = i0Var.U();
            if (zG2 || objU4 == w0Var) {
                objU4 = new in.swiggy.android.widget.animated.carousel.compose.g(lifecycleOwner, h1Var2, 3);
                i0Var.t0(objU4);
            }
            androidx.compose.runtime.j.e(lifecycleOwner, (Function1) objU4, i0Var);
            androidx.compose.ui.q qVarE = n2.e(qVar, 1.0f);
            boolean zG3 = i0Var.g(y2VarB);
            Object objU5 = i0Var.U();
            if (zG3 || objU5 == w0Var) {
                objU5 = new defpackage.r(y2VarB, 22);
                i0Var.t0(objU5);
            }
            androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarE, (Function1) objU5);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarH, wVar.Q1(), androidx.compose.ui.graphics.i0.b);
            Object objU6 = i0Var.U();
            if (objU6 == w0Var) {
                objU6 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(22, h1Var);
                i0Var.t0(objU6);
            }
            z2.a(androidx.compose.foundation.p.i(j1.b(qVarD, (Function1) objU6), lVar, null, false, null, null, function0, 28), null, false, androidx.compose.runtime.internal.g.d(-934775062, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.grid.dish.first.compose.i0
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    float fFloatValue;
                    androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    yVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                    }
                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                        in.swiggy.android.widget.grid.dish.first.compose.kit.z zVar2 = zVar;
                        Float f2 = zVar2.f72286h;
                        String str = null;
                        if (f2 != null) {
                            fFloatValue = f2.floatValue();
                        } else {
                            float fD = yVar.d();
                            float f3 = zVar2.f72285g;
                            Float fValueOf = Float.valueOf(f3);
                            if (f3 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                fValueOf = null;
                            }
                            fFloatValue = fD * (fValueOf != null ? fValueOf.floatValue() : 1.0f);
                        }
                        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarI = n2.i(fFloatValue, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar, 1.0f));
                        androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                        int iHashCode = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                        androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarI);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function6 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function6);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
                        View view2 = view;
                        boolean zI = i0Var2.i(view2);
                        Function0 function7 = function1;
                        boolean zG4 = zI | i0Var2.g(function7);
                        Object objU7 = i0Var2.U();
                        androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                        if (zG4 || objU7 == w0Var2) {
                            objU7 = new in.swiggy.address.formV2.ui.buildingPhoto.f(12, view2, function7);
                            i0Var2.t0(objU7);
                        }
                        l0.c(zVar2, aVar, lVar, (Function0) objU7, function3, function4, function5, i0Var2, 384);
                        n1.a(i0Var2, n2.g(nVar, 7.0f));
                        String str2 = zVar2.f72288j;
                        if (str2 != null && !StringsKt.T(str2)) {
                            str = str2;
                        }
                        if (str == null) {
                            i0Var2.j0(-1550313998);
                            i0Var2.s(false);
                        } else {
                            i0Var2.j0(-1550313997);
                            TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                            TextColor textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                            boolean zI2 = i0Var2.i(view2);
                            Function0 function8 = function2;
                            boolean zG5 = zI2 | i0Var2.g(function8);
                            Object objU8 = i0Var2.U();
                            if (zG5 || objU8 == w0Var2) {
                                objU8 = new in.swiggy.address.formV2.ui.buildingPhoto.f(13, view2, function8);
                                i0Var2.t0(objU8);
                            }
                            com.facebook.internal.x.g(str, textStyleV2, textColor, in.swiggy.android.widget.compose.kit.e.c(qVarO, (Function0) objU8), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597872, 0, 8096);
                            i0Var2.s(false);
                        }
                        l0.h(zVar2, i0Var2, 0);
                        y2 y2Var = y2VarCollectAsStateWithLifecycle;
                        String str3 = ((in.swiggy.android.widget.grid.dish.first.compose.kit.x) y2Var.getValue()).b;
                        n1.a(i0Var2, n2.g(nVar, (str3 == null || StringsKt.T(str3)) ? 7.0f : 6.0f));
                        l0.f((in.swiggy.android.widget.grid.dish.first.compose.kit.x) y2Var.getValue(), androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), i0Var2, 48);
                        in.swiggy.android.widget.grid.dish.first.compose.kit.w wVar2 = zVar2.o;
                        if (wVar2 == null) {
                            i0Var2.j0(-1549188295);
                        } else {
                            i0Var2.j0(-1549188294);
                            l0.e(wVar2, ((Boolean) h1Var.getValue()).booleanValue() && ((Boolean) h1Var2.getValue()).booleanValue(), i0Var2, 0);
                        }
                        i0Var2.s(false);
                        com.swiggy.gandalf.widgets.v2.h.D(nVar, 4.0f, i0Var2, true);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 3072, 6);
            i0Var = i0Var;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.giftcard.orders.ui.f(zVar, aVar, qVar, function0, function1, function2, function3, function4, function5, i2, 3);
        }
    }

    public static final void b(final in.swiggy.android.widget.grid.dish.first.compose.kit.z zVar, final Function0 function0, final Function0 function1, final Function0 function2, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(213730278);
        int i3 = i2 | (i0Var.g(zVar) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128) | (i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(qVar) ? 16384 : 8192);
        if (!i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            i0Var.c0();
        } else {
            if (zVar.f72289k) {
                i0Var.j0(2097412565);
                ItemButtonSize itemButtonSize = ItemButtonSize.NORMAL;
                String str = zVar.f72290l;
                if (str == null) {
                    str = "";
                }
                in.swiggy.android.dls.compose.addbutton.p.d(qVar, itemButtonSize, str, i0Var, ((i3 >> 12) & 14) | 48, 248);
                i0Var.s(false);
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final int i4 = 0;
                    y1VarW.f6839d = new Function2(zVar, function0, function1, function2, qVar, i2, i4) { // from class: in.swiggy.android.widget.grid.dish.first.compose.h0

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f72074a;
                        public final /* synthetic */ in.swiggy.android.widget.grid.dish.first.compose.kit.z b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ Function0 f72075c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ Function0 f72076d;

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public final /* synthetic */ Function0 f72077e;

                        /* JADX INFO: renamed from: f, reason: collision with root package name */
                        public final /* synthetic */ androidx.compose.ui.q f72078f;

                        {
                            this.f72074a = i4;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (this.f72074a) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iT = androidx.compose.runtime.j.t(1);
                                    l0.b(this.b, this.f72075c, this.f72076d, this.f72077e, this.f72078f, (androidx.compose.runtime.m) obj, iT);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iT2 = androidx.compose.runtime.j.t(1);
                                    l0.b(this.b, this.f72075c, this.f72076d, this.f72077e, this.f72078f, (androidx.compose.runtime.m) obj, iT2);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            i0Var.j0(2068345756);
            i0Var.s(false);
            in.swiggy.android.dish.dishviewmodels.s.c(((Number) FlowExtKt.collectAsStateWithLifecycle(zVar.f72291m, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7).getValue()).intValue(), function0, function1, function2, androidx.compose.foundation.layout.k.o(qVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 5.0f, 3), new in.swiggy.android.dls.addbutton.s(in.swiggy.android.dls.addbutton.t.f43984c), null, ThemeType.TOING, null, null, null, null, null, null, i0Var, (i3 & 112) | 12582912 | (i3 & 896) | (i3 & 7168), 16192);
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            final int i5 = 1;
            y1VarW2.f6839d = new Function2(zVar, function0, function1, function2, qVar, i2, i5) { // from class: in.swiggy.android.widget.grid.dish.first.compose.h0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f72074a;
                public final /* synthetic */ in.swiggy.android.widget.grid.dish.first.compose.kit.z b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function0 f72075c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function0 f72076d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function0 f72077e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f72078f;

                {
                    this.f72074a = i5;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.f72074a) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(1);
                            l0.b(this.b, this.f72075c, this.f72076d, this.f72077e, this.f72078f, (androidx.compose.runtime.m) obj, iT);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iT2 = androidx.compose.runtime.j.t(1);
                            l0.b(this.b, this.f72075c, this.f72076d, this.f72077e, this.f72078f, (androidx.compose.runtime.m) obj, iT2);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00aa  */
    public static final void c(in.swiggy.android.widget.grid.dish.first.compose.kit.z zVar, in.swiggy.android.dls.imageloading.a aVar, androidx.compose.foundation.interaction.l lVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVarA;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1794710445);
        int i3 = i2 | (i0Var.g(zVar) ? 4 : 2) | (i0Var.g(aVar) ? 32 : 16) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function1) ? 16384 : 8192) | (i0Var.i(function2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function3) ? 1048576 : 524288);
        if (i0Var.Z(i3 & 1, (599187 & i3) != 599186)) {
            float f2 = zVar.f72285g;
            Float fValueOf = Float.valueOf(f2);
            if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                fValueOf = null;
            }
            float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 1.0f;
            Float f3 = zVar.f72286h;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (f3 == null) {
                qVarA = androidx.compose.foundation.layout.c.a(1.0f / fFloatValue, n2.e(nVar, 1.0f), false);
            } else {
                Float f4 = f3.floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? f3 : null;
                if (f4 != null) {
                    qVarA = n2.g(n2.e(nVar, 1.0f), f4.floatValue());
                    if (qVarA == null) {
                        qVarA = androidx.compose.foundation.layout.c.a(1.0f / fFloatValue, n2.e(nVar, 1.0f), false);
                    }
                } else {
                    qVarA = androidx.compose.foundation.layout.c.a(1.0f / fFloatValue, n2.e(nVar, 1.0f), false);
                }
            }
            z2.a(qVarA, null, false, androidx.compose.runtime.internal.g.d(1245288765, new in.swiggy.android.widget.dynamic.banner.compose.c(zVar, lVar, function0, function1, function2, function3, aVar, 2), i0Var), i0Var, 3072, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.j(zVar, aVar, lVar, function0, function1, function2, function3, i2, 7);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v8 */
    public static final void d(in.swiggy.android.widget.grid.dish.first.compose.kit.v vVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        ?? r3;
        androidx.compose.runtime.i0 i0Var;
        Object failure;
        boolean z;
        boolean z2;
        androidx.compose.ui.n nVar;
        androidx.compose.runtime.i0 i0Var2;
        androidx.compose.runtime.i0 i0Var3;
        boolean z3;
        androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar;
        i0Var4.l0(-939990806);
        int i3 = i2 | (i0Var4.g(vVar) ? 4 : 2) | (i0Var4.g(qVar) ? 32 : 16);
        if (i0Var4.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var4.k(i1.f8066h);
            boolean zG = i0Var4.g(dVar);
            Object objU = i0Var4.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = Integer.valueOf(dVar.S(20.0f));
                i0Var4.t0(objU);
            }
            int iIntValue = ((Number) objU).intValue();
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.c(n2.e(qVar, 1.0f), 1.0f), 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var4, 48);
            int iHashCode = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM = i0Var4.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var4, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var4, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var4, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var4, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var4, qVarD, androidx.compose.ui.node.f.f7794d);
            String str = vVar.f72264a;
            String str2 = !StringsKt.T(str) ? str : null;
            if (str2 == null) {
                i0Var4.j0(-560053147);
                i0Var4.s(false);
                z3 = true;
                i0Var3 = i0Var4;
            } else {
                i0Var4.j0(-560053146);
                boolean zG2 = i0Var4.g(str2);
                Object objU2 = i0Var4.U();
                if (zG2 || objU2 == w0Var) {
                    try {
                        kotlin.k kVar = Result.b;
                        failure = URLDecoder.decode(str2, StandardCharsets.UTF_8.name());
                    } catch (Throwable th) {
                        kotlin.k kVar2 = Result.b;
                        failure = new Result.Failure(th);
                    }
                    Object obj = str2;
                    if (Result.a(failure) == null) {
                        obj = failure;
                    }
                    objU2 = (String) obj;
                    i0Var4.t0(objU2);
                }
                String str3 = (String) objU2;
                boolean zG3 = i0Var4.g(str3) | i0Var4.e(iIntValue);
                Object objU3 = i0Var4.U();
                if (zG3 || objU3 == w0Var) {
                    str3.getClass();
                    objU3 = in.swiggy.android.widget.compose.kit.r.a(iIntValue, 0, 248, null, str3, false, false, false, false);
                    i0Var4.t0(objU3);
                }
                String str4 = (String) objU3;
                boolean z4 = vVar.b;
                androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                androidx.compose.ui.layout.n nVar3 = androidx.compose.ui.layout.o.b;
                if (z4) {
                    i0Var4.j0(-1651957027);
                    str4.getClass();
                    nVar = nVar2;
                    z2 = true;
                    z = false;
                    com.airbnb.lottie.compose.c.b(com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str4), null, i0Var4, 0, 62).getValue(), n2.o(nVar2, 20.0f), false, null, 1, false, nVar3, false, i0Var4, 1572912, 1572864, 4128700);
                    i0Var4.s(false);
                    i0Var2 = i0Var4;
                } else {
                    z = false;
                    z2 = true;
                    nVar = nVar2;
                    i0Var4.j0(-1651587166);
                    coil.compose.l.a(str4, null, n2.o(nVar, 20.0f), null, null, nVar3, null, i0Var4, 1573296, 952);
                    androidx.compose.runtime.i0 i0Var5 = i0Var4;
                    i0Var5.s(false);
                    i0Var2 = i0Var5;
                }
                com.swiggy.gandalf.widgets.v2.h.v(nVar, 2.0f, i0Var2, z);
                z3 = z2;
                i0Var3 = i0Var2;
            }
            androidx.compose.runtime.i0 i0Var6 = i0Var3;
            com.facebook.internal.x.g(vVar.f72265c, vVar.f72267e, vVar.f72266d, null, 1, null, 2, false, null, false, null, null, null, i0Var6, 1597440, 0, 8104);
            androidx.compose.runtime.i0 i0Var7 = i0Var6;
            i0Var7.s(z3);
            r3 = z3;
            i0Var = i0Var7;
        } else {
            r3 = 1;
            i0Var4.c0();
            i0Var = i0Var4;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(vVar, qVar, i2, r3);
        }
    }

    public static final void e(final in.swiggy.android.widget.grid.dish.first.compose.kit.w wVar, final boolean z, androidx.compose.runtime.m mVar, final int i2) {
        final int i3;
        Object gridDishFirstToingBoldV2RendererKt$ToingBoldV2PriceComparisonStrip$2$1;
        g1 g1Var;
        androidx.compose.animation.core.b bVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(74312999);
        int i4 = (i0Var.g(wVar) ? 4 : 2) | i2 | (i0Var.h(z) ? 32 : 16);
        final int i5 = 0;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            ArrayList arrayList = wVar.f72268a;
            if (arrayList.isEmpty()) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2(wVar, z, i2, i5) { // from class: in.swiggy.android.widget.grid.dish.first.compose.f0

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f71898a;
                        public final /* synthetic */ in.swiggy.android.widget.grid.dish.first.compose.kit.w b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ boolean f71899c;

                        {
                            this.f71898a = i5;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = this.f71898a;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).getClass();
                            switch (i6) {
                                case 0:
                                    l0.e(this.b, this.f71899c, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                                default:
                                    l0.e(this.b, this.f71899c, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            boolean zG = i0Var.g(arrayList);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = androidx.compose.runtime.j.p(0);
                i0Var.t0(objU);
            }
            g1 g1Var2 = (g1) objU;
            boolean zG2 = i0Var.g(arrayList);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var.t0(objU2);
            }
            androidx.compose.animation.core.b bVar2 = (androidx.compose.animation.core.b) objU2;
            float fV0 = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).v0(22.0f);
            Object[] objArr = {arrayList, Boolean.valueOf(wVar.b), Integer.valueOf(wVar.f72269c), Boolean.valueOf(z)};
            boolean zI = ((i4 & 14) == 4) | ((i4 & 112) == 32) | i0Var.i(bVar2) | i0Var.g(g1Var2) | i0Var.d(fV0);
            Object objU3 = i0Var.U();
            if (zI || objU3 == w0Var) {
                g1Var = g1Var2;
                bVar = bVar2;
                gridDishFirstToingBoldV2RendererKt$ToingBoldV2PriceComparisonStrip$2$1 = new GridDishFirstToingBoldV2RendererKt$ToingBoldV2PriceComparisonStrip$2$1(bVar, z, wVar, fV0, g1Var, null);
                i0Var.t0(gridDishFirstToingBoldV2RendererKt$ToingBoldV2PriceComparisonStrip$2$1);
            } else {
                gridDishFirstToingBoldV2RendererKt$ToingBoldV2PriceComparisonStrip$2$1 = objU3;
                g1Var = g1Var2;
                bVar = bVar2;
            }
            androidx.compose.runtime.j.j(objArr, (Function2) gridDishFirstToingBoldV2RendererKt$ToingBoldV2PriceComparisonStrip$2$1, i0Var);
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
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            in.swiggy.android.widget.grid.dish.first.compose.kit.v vVar = (in.swiggy.android.widget.grid.dish.first.compose.kit.v) arrayList.get(((s2) g1Var).i());
            boolean zI2 = i0Var.i(bVar);
            Object objU4 = i0Var.U();
            if (zI2 || objU4 == w0Var) {
                objU4 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 7);
                i0Var.t0(objU4);
            }
            d(vVar, n1.f(nVar, (Function1) objU4), i0Var, 0);
            i3 = 1;
            i0Var.s(true);
        } else {
            i3 = 1;
            i0Var.c0();
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new Function2(wVar, z, i2, i3) { // from class: in.swiggy.android.widget.grid.dish.first.compose.f0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f71898a;
                public final /* synthetic */ in.swiggy.android.widget.grid.dish.first.compose.kit.w b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f71899c;

                {
                    this.f71898a = i3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = this.f71898a;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i6) {
                        case 0:
                            l0.e(this.b, this.f71899c, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            l0.e(this.b, this.f71899c, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    public static final void f(final in.swiggy.android.widget.grid.dish.first.compose.kit.x xVar, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        final in.swiggy.android.widget.grid.dish.first.compose.kit.x xVar2;
        final ?? r1;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.foundation.shape.f fVarB;
        long jE;
        androidx.compose.ui.q qVarF;
        boolean z;
        androidx.compose.runtime.i0 i0Var2;
        final androidx.compose.ui.q qVar2 = qVar;
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(-494888532);
        int i3 = i2 | (i0Var3.g(xVar) ? 4 : 2);
        final int i4 = 0;
        if (i0Var3.Z(i3 & 1, (i3 & 19) != 18)) {
            String str = xVar.b;
            String str2 = xVar.f72270a;
            String str3 = xVar.f72273e;
            String str4 = xVar.f72272d;
            boolean z2 = xVar.f72271c;
            if (str == null || StringsKt.T(str)) {
                i0Var3.j0(1398691388);
                com.facebook.internal.x.g(str2, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, qVar, 1, null, 1, false, null, false, null, null, null, i0Var3, 1600944, 0, 8096);
                i0Var3.s(false);
                y1 y1VarW = i0Var3.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2(xVar, qVar, i2, i4) { // from class: in.swiggy.android.widget.grid.dish.first.compose.g0

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f72067a;
                        public final /* synthetic */ in.swiggy.android.widget.grid.dish.first.compose.kit.x b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ androidx.compose.ui.q f72068c;

                        {
                            this.f72067a = i4;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i5 = this.f72067a;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).getClass();
                            switch (i5) {
                                case 0:
                                    l0.f(this.b, this.f72068c, mVar2, androidx.compose.runtime.j.t(49));
                                    break;
                                default:
                                    l0.f(this.b, this.f72068c, mVar2, androidx.compose.runtime.j.t(49));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            i0Var3.j0(1376778294);
            i0Var3.s(false);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var3, 48);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVar2);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var3, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var3, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var3, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var3, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var3, qVarD, function5);
            com.facebook.internal.x.g(str, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 1, false, null, false, null, null, androidx.compose.ui.text.style.k.f8661d, i0Var3, 1597872, 384, 4008);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            n1.a(i0Var3, n2.s(nVar, 4.0f));
            if (!z2 || str4 == null || StringsKt.T(str4)) {
                fVarB = z2 ? androidx.compose.foundation.shape.g.b(6.0f) : androidx.compose.foundation.shape.g.b(16.0f);
            } else {
                fVarB = androidx.compose.foundation.shape.g.c(6.0f, 2.0f, 2.0f, 6.0f);
            }
            TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_BOLD;
            TextColor textColor = z2 ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : TextColor.SPECIAL_PRICE_TEXT;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(nVar, fVarB);
            if (z2) {
                i0Var3.j0(-1497869935);
                jE = androidx.compose.ui.text.android.k.e(TextColor.FOOD_DEAL_RUSH_PRIMARY, i0Var3);
                i0Var3.s(false);
            } else {
                i0Var3.j0(-1497867695);
                jE = androidx.compose.ui.text.android.k.e(TextColor.SPECIAL_PRICE_BACKGROUND, i0Var3);
                i0Var3.s(false);
            }
            androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(qVarA, jE, androidx.compose.ui.graphics.i0.b);
            if (z2) {
                i0Var3.j0(-1497864656);
                i0Var3.s(false);
                qVarF = nVar;
            } else {
                i0Var3.j0(-1497863079);
                qVarF = androidx.compose.foundation.p.f(nVar, 1.0f, androidx.compose.ui.graphics.a0.c(0.15f, androidx.compose.ui.text.android.k.e(TextColor.SPECIAL_PRICE_TEXT, i0Var3), 14), fVarB);
                i0Var3.s(false);
            }
            com.facebook.internal.x.g(str2, textStyleV2, textColor, androidx.compose.foundation.layout.k.n(qVarD2.then(qVarF), 5.0f, 1.0f, 6.0f, 1.0f), 1, null, 1, false, null, false, null, null, null, i0Var3, 1597488, 0, 8096);
            androidx.compose.runtime.i0 i0Var4 = i0Var3;
            if (!z2 || str4 == null || StringsKt.T(str4) || str3 == null || StringsKt.T(str3)) {
                z = true;
                i0Var4.j0(787106042);
                i0Var2 = i0Var4;
            } else {
                i0Var4.j0(811375229);
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var4, 0);
                int iHashCode2 = Long.hashCode(i0Var4.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var4, qVarO);
                i0Var4.n0();
                if (i0Var4.S) {
                    i0Var4.l(function0);
                } else {
                    i0Var4.w0();
                }
                androidx.compose.runtime.j.r(i0Var4, a0VarA, function2);
                androidx.compose.runtime.j.r(i0Var4, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var4, function4, i0Var4, function1);
                androidx.compose.runtime.j.r(i0Var4, qVarD3, function5);
                TextStyleV2 textStyleV3 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                TextColor textColor2 = TextColor.FOOD_DEAL_RUSH_PRIMARY;
                com.facebook.internal.x.g(str4, textStyleV3, textColor2, null, 1, null, 0, false, null, false, null, null, null, i0Var4, 25008, 0, 8168);
                com.facebook.internal.x.g(str3, TextStyleV2.CAPTION_NEUTRAL_BOLD, textColor2, null, 1, null, 0, false, null, false, null, null, null, i0Var4, 25008, 0, 8168);
                androidx.compose.runtime.i0 i0Var5 = i0Var4;
                z = true;
                i0Var5.s(true);
                i0Var2 = i0Var5;
            }
            i0Var2.s(false);
            i0Var2.s(z);
            xVar2 = xVar;
            qVar2 = qVar;
            r1 = z;
            i0Var = i0Var2;
        } else {
            xVar2 = xVar;
            r1 = 1;
            i0Var3.c0();
            i0Var = i0Var3;
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new Function2(xVar2, qVar2, i2, r1) { // from class: in.swiggy.android.widget.grid.dish.first.compose.g0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f72067a;
                public final /* synthetic */ in.swiggy.android.widget.grid.dish.first.compose.kit.x b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f72068c;

                {
                    this.f72067a = r1;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i5 = this.f72067a;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i5) {
                        case 0:
                            l0.f(this.b, this.f72068c, mVar2, androidx.compose.runtime.j.t(49));
                            break;
                        default:
                            l0.f(this.b, this.f72068c, mVar2, androidx.compose.runtime.j.t(49));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void g(in.swiggy.android.widget.grid.dish.first.compose.kit.y yVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVarC;
        boolean z;
        androidx.compose.ui.graphics.m0 m0VarZ;
        Object failure;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-581616384);
        int i3 = (i0Var.g(yVar) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.q qVarG = n2.g(n2.s(qVar, 54.0f), 21.0f);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6884g, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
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
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_rating_background, i0Var, 0), null, n2.f3607c, null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            List list = yVar.f72278f;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str = (String) it.next();
                try {
                    kotlin.k kVar = Result.b;
                    failure = new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(Color.parseColor(str)));
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                androidx.compose.ui.graphics.a0 a0Var = (androidx.compose.ui.graphics.a0) (failure instanceof Result.Failure ? null : failure);
                if (a0Var != null) {
                    arrayList.add(a0Var);
                }
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(n2.g(nVar, 17.0f), androidx.compose.foundation.shape.g.b(6.0f));
            if (arrayList.isEmpty()) {
                qVarC = nVar;
            } else {
                int i4 = k0.b[yVar.f72279g.ordinal()];
                if (i4 == 1) {
                    m0VarZ = com.moengage.pushbase.a.z(arrayList, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                } else if (i4 == 2) {
                    m0VarZ = com.moengage.pushbase.a.z(CollectionsKt.n0(arrayList), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                } else if (i4 == 3) {
                    m0VarZ = com.moengage.pushbase.a.W(arrayList, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                } else {
                    if (i4 != 4) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    m0VarZ = com.moengage.pushbase.a.W(CollectionsKt.n0(arrayList), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                }
                qVarC = androidx.compose.foundation.p.c(nVar, m0VarZ, null, 6);
            }
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarA.then(qVarC), 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_star, i0Var, 0), null, n2.o(nVar, 9.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(yVar.f72275c, i0Var), 5), i0Var, 440, 56);
            com.facebook.internal.x.g(yVar.f72274a, TextStyleV2.BODY3_NEUTRAL_BOLD, yVar.f72276d, null, 1, null, 1, false, null, false, null, null, null, i0Var, 1597488, 0, 8104);
            i0Var = i0Var;
            String str2 = yVar.b;
            String str3 = (str2 == null || StringsKt.T(str2)) ? null : str2;
            if (str3 == null) {
                i0Var.j0(1304497435);
                i0Var.s(false);
                z = true;
            } else {
                com.swiggy.assure.v1.x0.t(i0Var, 1304497436, nVar, 1.0f, i0Var);
                com.facebook.internal.x.g(str3, TextStyleV2.OVERLINE_NEUTRAL_REGULAR, yVar.f72277e, null, 1, null, 1, false, null, false, null, null, null, i0Var, 1597488, 0, 8104);
                i0Var = i0Var;
                i0Var.s(false);
                z = true;
            }
            i0Var.s(z);
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(yVar, qVar, i2, 2);
        }
    }

    public static final void h(in.swiggy.android.widget.grid.dish.first.compose.kit.z zVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1711234519);
        int i4 = (i0Var.g(zVar) ? 4 : 2) | i2;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            GridDishFirstDietaryType gridDishFirstDietaryType = zVar.b;
            boolean z = zVar.f72281c;
            int i5 = k0.f72105a[gridDishFirstDietaryType.ordinal()];
            if (i5 == 1) {
                i3 = z ? in.swiggy.dls.componentkit.f.dls_ck_veg_white_12 : in.swiggy.android.dls.i.dls_ic_veg_12dp;
            } else if (i5 == 2) {
                i3 = z ? in.swiggy.dls.componentkit.f.dls_ck_non_veg_white_12 : in.swiggy.android.dls.i.dls_ic_non_veg_12dp;
            } else if (i5 == 3) {
                i3 = in.swiggy.android.dls.i.dls_ic_egg_12dp;
            } else {
                if (i5 != 4) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                i3 = in.swiggy.dls.componentkit.f.dls_ck_ic_dietary_none;
            }
            androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
            d1.a(dVar, "toing-bold-v2-dietary-icon", " ");
            dVar.c(" ");
            String strM = zVar.f72280a;
            if (strM.length() > 10 && !StringsKt.L(strM.substring(0, 10), SafeJsonPrimitive.NULL_CHAR)) {
                strM = defpackage.w.m(strM.substring(0, 10), " ", strM.substring(10));
            }
            dVar.c(strM);
            com.facebook.internal.x.d(androidx.compose.foundation.layout.k.o(n2.e(androidx.compose.ui.n.b, 1.0f), 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), dVar.j(), TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, 2, null, 2, false, null, kotlin.collections.o0.b(new Pair("toing-bold-v2-dietary-icon", new b1(new androidx.compose.ui.text.e0(7, com.google.android.gms.dynamite.f.o0(12), com.google.android.gms.dynamite.f.o0(12)), androidx.compose.runtime.internal.g.d(-971796566, new sf(i3, 4), i0Var)))), false, i0Var, 1600902, 1440);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j0(zVar, i2, 0);
        }
    }
}
