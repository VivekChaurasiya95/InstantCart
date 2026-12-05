package in.swiggy.android.widget.rig.compose;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.rig.compose.kit.RigBaseMarkerType;
import in.swiggy.android.widget.rig.compose.kit.RigBaseOneType;
import in.swiggy.android.widget.rig.compose.kit.RigBaseSlaIcon;
import in.swiggy.android.widget.rig.compose.kit.RigThumbnailChicletOfferType;
import in.swiggy.android.widget.rig.compose.kit.RigThumbnailCollectionPosition;
import in.swiggy.android.widget.rig.compose.kit.RigThumbnailNestedImpressionPolicy;
import in.swiggy.android.widget.rig.compose.kit.k1;
import in.swiggy.android.widget.rig.compose.kit.l1;
import in.swiggy.android.widget.rig.compose.kit.m1;
import in.swiggy.android.widget.rig.compose.kit.o1;
import in.swiggy.android.widget.rig.compose.kit.r1;
import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class y0 {
    /* JADX WARN: Code duplicated, block: B:78:0x00f2  */
    public static final void a(r1 r1Var, Function1 function1, androidx.compose.ui.q qVar, in.swiggy.android.widget.compose.kit.k0 k0Var, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        in.swiggy.android.widget.rig.compose.kit.i1 i1Var;
        int i9;
        androidx.compose.ui.q qVar2;
        boolean z;
        in.swiggy.android.widget.compose.kit.k0 k0Var2 = k0Var;
        Function0 function2 = function0;
        r1Var.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1910500554);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(r1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(k0Var2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function2) ? 16384 : 8192;
        }
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
            }
            i0Var.t();
            in.swiggy.android.widget.rig.compose.kit.g1 g1Var = r1Var.f77793h;
            in.swiggy.android.widget.rig.compose.kit.i1 i1Var2 = r1Var.f77789d;
            RigThumbnailCollectionPosition rigThumbnailCollectionPosition = g1Var.f77703a;
            RigThumbnailCollectionPosition rigThumbnailCollectionPosition2 = g1Var.f77703a;
            int[] iArr = in.swiggy.android.widget.rig.compose.kit.f1.f77693a;
            switch (iArr[rigThumbnailCollectionPosition.ordinal()]) {
                case 1:
                case 2:
                    i4 = 24;
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                    i4 = 0;
                    break;
                default:
                    androidx.work.impl.model.p.j();
                    return;
            }
            float f2 = i4;
            switch (iArr[rigThumbnailCollectionPosition2.ordinal()]) {
                case 1:
                case 2:
                    i5 = 24;
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                    i5 = 0;
                    break;
                default:
                    androidx.work.impl.model.p.j();
                    return;
            }
            float f3 = i5;
            switch (iArr[rigThumbnailCollectionPosition2.ordinal()]) {
                case 1:
                case 6:
                    i6 = 24;
                    break;
                case 2:
                case 3:
                case 4:
                case 5:
                    i6 = 0;
                    break;
                default:
                    androidx.work.impl.model.p.j();
                    return;
            }
            float f4 = i6;
            switch (iArr[rigThumbnailCollectionPosition2.ordinal()]) {
                case 1:
                case 6:
                    i7 = 24;
                    break;
                case 2:
                case 3:
                case 4:
                case 5:
                    i7 = 0;
                    break;
                default:
                    androidx.work.impl.model.p.j();
                    return;
            }
            androidx.compose.foundation.shape.f fVarC = androidx.compose.foundation.shape.g.c(f2, f3, i7, f4);
            if (Build.VERSION.SDK_INT >= 28) {
                if (rigThumbnailCollectionPosition2 != RigThumbnailCollectionPosition.DIRECT) {
                    i8 = 0;
                } else {
                    i8 = 6;
                }
            } else if (rigThumbnailCollectionPosition2 != RigThumbnailCollectionPosition.DIRECT) {
                i8 = 0;
            } else {
                i8 = 2;
            }
            float f5 = i8;
            if (androidx.compose.ui.unit.g.b(f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) > 0) {
                i0Var.j0(-1183697300);
                i9 = 0;
                i1Var = i1Var2;
                androidx.compose.ui.q qVarD = androidx.compose.ui.draw.n.d(qVar, f5, fVarC, false, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.dls.componentkit.d.dls_ck_shadow_ambient_2), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.dls.componentkit.d.dls_ck_shadow_spot_2));
                i0Var.s(false);
                qVar2 = qVarD;
            } else {
                i1Var = i1Var2;
                i9 = 0;
                i0Var.j0(-1183340800);
                i0Var.s(false);
                qVar2 = qVar;
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "info_container");
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, i9);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            int i10 = i3;
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function8);
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(in.swiggy.android.widget.compose.kit.e.j(n2.e(qVar2, 1.0f), "rig_layout"), fVarC);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarN = androidx.compose.foundation.p.n(androidx.compose.foundation.p.d(qVarA, wVar.Q1(), androidx.compose.ui.graphics.i0.b), false, 3);
            int i11 = i10 & 14;
            boolean z2 = i11 == 4;
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z2 || objU == w0Var) {
                objU = new h(r1Var, 13);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarN, false, (Function1) objU);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarB);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var, function6, i0Var, function7);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function8);
            in.swiggy.android.widget.rig.compose.kit.f fVar = i1Var.f77722f;
            if (fVar == null) {
                i0Var.j0(-369782110);
                z = false;
            } else {
                z = false;
                i0Var.j0(-369782109);
                g(0, i0Var, fVar.f77691a, fVar.b == RigBaseMarkerType.HIGHLY_RATED);
            }
            i0Var.s(z);
            boolean z3 = (i10 & 112) == 32;
            Object objU2 = i0Var.U();
            if (z3 || objU2 == w0Var) {
                objU2 = new j(4, function1);
                i0Var.t0(objU2);
            }
            k(i1Var, (Function0) objU2, i0Var, 0);
            String str = r1Var.f77790e;
            if (str == null) {
                i0Var.j0(-369356666);
            } else {
                i0Var.j0(-369356665);
                if (r1Var.f77791f) {
                    i0Var.j0(154646095);
                    o(str, i0Var, 0);
                } else {
                    i0Var.j0(144734899);
                }
                i0Var.s(false);
            }
            i0Var.s(false);
            int i12 = i10 >> 6;
            k0Var2 = k0Var;
            function2 = function0;
            d(r1Var, k0Var2, function2, i0Var, (i12 & 896) | i11 | (i12 & 112));
            com.swiggy.gandalf.widgets.v2.h.D(nVar, 16.0f, i0Var, true);
            com.swiggy.gandalf.widgets.v2.h.D(nVar, 10.0f, i0Var, true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.r1(r1Var, function1, qVar, k0Var2, function2, i2, 20);
        }
    }

    public static final void b(in.swiggy.android.widget.rig.compose.kit.e1 e1Var, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        boolean z;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(552496325);
        int i3 = i2 | (i0Var.g(e1Var) ? 4 : 2) | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            androidx.compose.ui.q qVarE = n2.e(qVar, 1.0f);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.c(n2.g(n2.e(nVar, 1.0f), 41.0f), com.moengage.pushbase.a.W(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(q(context, in.swiggy.android.dls.f.colorOverlayGradientEnd)), new androidx.compose.ui.graphics.a0(q(context, in.swiggy.android.dls.f.colorOverlayGradientRegularCentre)), new androidx.compose.ui.graphics.a0(q(context, in.swiggy.android.dls.f.colorOverlayGradientRegularStart))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), 6.0f, 2.0f, 6.0f, 6.0f);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarN);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            com.facebook.internal.x.g(com.swiggy.assure.v1.x0.k(e1Var.f77685a), TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_OVERLAY_HEADING, n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.5f, 1, nVar), 2, null, 2, false, null, false, null, null, null, i0Var, 1600944, 0, 8096);
            i0Var = i0Var;
            String str = e1Var.b;
            if (str == null || str.length() <= 0) {
                str = null;
            }
            if (str == null) {
                i0Var.j0(-1547161261);
                i0Var.s(false);
                z = true;
            } else {
                i0Var.j0(-1547161260);
                Locale locale = Locale.getDefault();
                locale.getClass();
                String upperCase = str.toUpperCase(locale);
                upperCase.getClass();
                z = true;
                com.facebook.internal.x.g(upperCase, TextStyleV2.CAPTION_NEUTRAL_BOLD, TextColor.TEXT_COLOR_OVERLAY_SUBHEADING, n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.5f, 1, nVar), 1, null, 2, false, null, false, null, null, null, i0Var, 1600944, 0, 8096);
                i0Var = i0Var;
                i0Var.s(false);
            }
            i0Var.s(z);
            if (e1Var.f77690g != RigThumbnailChicletOfferType.INVALID) {
                i0Var.j0(-1783057938);
                c(e1Var, i0Var, i3 & 14);
            } else {
                i0Var.j0(-1804764665);
            }
            i0Var.s(false);
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.restaurant.collection.header.compose.a(e1Var, qVar, i2, 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0222  */
    /* JADX WARN: Code duplicated, block: B:101:0x0231  */
    /* JADX WARN: Code duplicated, block: B:104:0x026b  */
    /* JADX WARN: Code duplicated, block: B:105:0x026f  */
    /* JADX WARN: Code duplicated, block: B:108:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:80:0x010d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0111  */
    /* JADX WARN: Code duplicated, block: B:84:0x0139  */
    /* JADX WARN: Code duplicated, block: B:86:0x0147  */
    /* JADX WARN: Code duplicated, block: B:87:0x0161  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:91:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:96:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ff  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [int] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static final void c(final in.swiggy.android.widget.rig.compose.kit.e1 e1Var, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        final in.swiggy.android.widget.rig.compose.kit.e1 e1Var2;
        final int i4;
        androidx.compose.runtime.i0 i0Var;
        y1 y1VarW;
        Function2 function2;
        int i5;
        Integer numValueOf;
        Integer num;
        int i6;
        TextColor textColor;
        boolean z;
        boolean z2;
        float f2;
        androidx.compose.ui.n nVar;
        Function0 function0;
        Function2 function3;
        Function2 function4;
        Function2 function5;
        Function1 function1;
        boolean z3;
        Function2 function6;
        androidx.compose.ui.graphics.u0 u0Var;
        androidx.compose.foundation.layout.w wVar;
        Function2 function7;
        androidx.compose.ui.n nVar2;
        Function2 function8;
        Function2 function9;
        Function1 function10;
        ?? r3;
        androidx.compose.ui.graphics.u0 u0Var2;
        long jB;
        String str;
        a aVarP;
        float f3;
        boolean z4;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-660655410);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(e1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        final int i7 = 0;
        if (i0Var2.Z(i3 & 1, (i3 & 3) != 2)) {
            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            RigThumbnailChicletOfferType rigThumbnailChicletOfferType = e1Var.f77690g;
            int[] iArr = x0.b;
            int i8 = iArr[rigThumbnailChicletOfferType.ordinal()];
            if (i8 == 1) {
                i5 = in.swiggy.dls.componentkit.f.pocket_hero_sm_white_tag;
            } else {
                if (i8 != 2) {
                    if (i8 == 3 || i8 == 4) {
                        i5 = in.swiggy.dls.componentkit.f.dls_ck_crazy_deal_icon;
                    } else {
                        if (i8 != 5) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        y1VarW = i0Var2.w();
                        if (y1VarW == null) {
                            return;
                        } else {
                            function2 = new Function2() { // from class: in.swiggy.android.widget.rig.compose.w0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    int i9 = i7;
                                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                                    ((Integer) obj2).intValue();
                                    switch (i9) {
                                        case 0:
                                            y0.c(e1Var, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                            break;
                                        default:
                                            y0.c(e1Var, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    y1VarW.f6839d = function2;
                }
                i5 = in.swiggy.dls.componentkit.f.dls_ck_ic_cashback_rupee_symbol_new;
            }
            int i9 = iArr[rigThumbnailChicletOfferType.ordinal()];
            if (i9 != 1) {
                numValueOf = null;
                if (i9 == 2) {
                    Integer numValueOf2 = Integer.valueOf(in.swiggy.dls.componentkit.d.dls_ck_cashback_divider_bg);
                    if (!StringsKt.T(e1Var.f77685a)) {
                        num = numValueOf2;
                    }
                    i6 = iArr[rigThumbnailChicletOfferType.ordinal()];
                    if (i6 != 1) {
                        textColor = TextColor.TEXT_COLOR_OVERLAY_SUBHEADING;
                    } else if (i6 == 2) {
                        textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                    } else if (i6 != 3) {
                        textColor = TextColor.COLOR_NOTEWORTHY;
                    } else if (i6 != 4) {
                        textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                    } else {
                        if (i6 == 5) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        textColor = TextColor.TEXT_COLOR_OVERLAY_SUBHEADING;
                    }
                    TextColor textColor2 = textColor;
                    if (rigThumbnailChicletOfferType == RigThumbnailChicletOfferType.POCKET_HERO || !e1Var.f77689f) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (rigThumbnailChicletOfferType != RigThumbnailChicletOfferType.CRAZY_DEAL || rigThumbnailChicletOfferType == RigThumbnailChicletOfferType.NEXT_ORDER_BENEFIT) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z || z2) {
                        f2 = 8.0f;
                    } else {
                        f2 = 10.0f;
                    }
                    nVar = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
                    androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarE);
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    function3 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var2, z0VarD, function3);
                    function4 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var2, kVarM, function4);
                    Integer numValueOf3 = Integer.valueOf(iHashCode);
                    function5 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var2, numValueOf3, function5);
                    function1 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var2, function1);
                    z3 = z;
                    function6 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var2, qVarD, function6);
                    u0Var = androidx.compose.ui.graphics.i0.b;
                    wVar = androidx.compose.foundation.layout.w.f3660a;
                    if (z3) {
                        i0Var2.j0(-280642332);
                        aVarP = p(i0Var2, in.swiggy.dls.componentkit.f.dls_ck_ph_offer_container_bg);
                        if (aVarP == null) {
                            i0Var2.j0(-109977699);
                            i0Var2.s(false);
                            function7 = function6;
                            f3 = f2;
                            nVar2 = nVar;
                            function8 = function3;
                            function9 = function4;
                            function10 = function1;
                            z4 = false;
                            u0Var2 = u0Var;
                        } else {
                            i0Var2.j0(-109977698);
                            function10 = function1;
                            function7 = function6;
                            nVar2 = nVar;
                            function8 = function3;
                            u0Var2 = u0Var;
                            function9 = function4;
                            f3 = f2;
                            androidx.compose.foundation.p.a(aVarP, null, wVar.b(nVar), null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                            z4 = false;
                            i0Var2.s(false);
                        }
                        i0Var2.s(z4);
                        f2 = f3;
                        i5 = i5;
                        r3 = z4;
                    } else {
                        function7 = function6;
                        nVar2 = nVar;
                        function8 = function3;
                        function9 = function4;
                        function10 = function1;
                        function5 = function5;
                        r3 = 0;
                        u0Var2 = u0Var;
                        if (z2) {
                            i0Var2.j0(-135794002);
                        } else {
                            i0Var2.j0(-280630989);
                            n1.a(i0Var2, androidx.compose.foundation.p.d(wVar.b(nVar2), androidx.compose.ui.graphics.i0.b(context.getColor(in.swiggy.dls.componentkit.d.dls_ck_ph_offer_overlay_bg)), u0Var2));
                        }
                        i0Var2.s(false);
                    }
                    androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar2);
                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, r3);
                    int iHashCode2 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarM);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, a0VarA, function8);
                    Function2 function11 = function9;
                    androidx.compose.runtime.j.r(i0Var2, kVarM2, function11);
                    Function2 function12 = function5;
                    Function1 function13 = function10;
                    androidx.activity.a.u(iHashCode2, i0Var2, function12, i0Var2, function13);
                    Function2 function14 = function7;
                    androidx.compose.runtime.j.r(i0Var2, qVarD2, function14);
                    androidx.compose.ui.q qVarG = n2.g(n2.e(nVar2, 1.0f), 1.0f);
                    if (num != null) {
                        jB = androidx.compose.ui.graphics.i0.b(context.getColor(num.intValue()));
                    } else {
                        jB = androidx.compose.ui.graphics.a0.f7014j;
                    }
                    n1.a(i0Var2, androidx.compose.foundation.p.d(qVarG, jB, u0Var2));
                    androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
                    androidx.compose.ui.n nVar3 = nVar2;
                    androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 5);
                    i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 48);
                    int iHashCode3 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarO);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, i2VarA, function8);
                    androidx.compose.runtime.j.r(i0Var2, kVarM3, function11);
                    androidx.activity.a.u(iHashCode3, i0Var2, function12, i0Var2, function13);
                    androidx.compose.runtime.j.r(i0Var2, qVarD3, function14);
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i5, i0Var2, 0), null, n2.g(nVar3, 12.0f), null, androidx.compose.ui.layout.o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    e1Var2 = e1Var;
                    str = e1Var2.f77687d;
                    if (str == null) {
                        str = "";
                    }
                    i4 = 1;
                    com.facebook.internal.x.g(com.swiggy.assure.v1.x0.k(str), e1Var2.f77688e, textColor2, androidx.compose.foundation.layout.k.o(new androidx.compose.foundation.layout.r1(1.0f, true), 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                    androidx.compose.runtime.i0 i0Var3 = i0Var2;
                    androidx.appcompat.widget.a1.x(i0Var3, true, true, true);
                    i0Var = i0Var3;
                } else if (i9 == 3 || i9 == 4) {
                    numValueOf = Integer.valueOf(in.swiggy.dls.componentkit.d.dls_ck_cd_offer_overlay_bg);
                } else if (i9 != 5) {
                    androidx.work.impl.model.p.j();
                    return;
                }
            } else {
                numValueOf = Integer.valueOf(in.swiggy.dls.componentkit.d.dls_ck_ph_divider_bg);
            }
            num = numValueOf;
            i6 = iArr[rigThumbnailChicletOfferType.ordinal()];
            if (i6 != 1) {
                textColor = TextColor.TEXT_COLOR_OVERLAY_SUBHEADING;
            } else if (i6 == 2) {
                textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
            } else if (i6 != 3) {
                textColor = TextColor.COLOR_NOTEWORTHY;
            } else if (i6 != 4) {
                textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
            } else {
                if (i6 == 5) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                textColor = TextColor.TEXT_COLOR_OVERLAY_SUBHEADING;
            }
            TextColor textColor3 = textColor;
            if (rigThumbnailChicletOfferType == RigThumbnailChicletOfferType.POCKET_HERO) {
                z = false;
            } else {
                z = false;
            }
            if (rigThumbnailChicletOfferType != RigThumbnailChicletOfferType.CRAZY_DEAL) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (z) {
                f2 = 8.0f;
            } else {
                f2 = 8.0f;
            }
            nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE2 = n2.e(nVar, 1.0f);
            androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode4 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var2, qVarE2);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, z0VarD2, function3);
            function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM4, function4);
            Integer numValueOf4 = Integer.valueOf(iHashCode4);
            function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf4, function5);
            function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function1);
            z3 = z;
            function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD4, function6);
            u0Var = androidx.compose.ui.graphics.i0.b;
            wVar = androidx.compose.foundation.layout.w.f3660a;
            if (z3) {
                i0Var2.j0(-280642332);
                aVarP = p(i0Var2, in.swiggy.dls.componentkit.f.dls_ck_ph_offer_container_bg);
                if (aVarP == null) {
                    i0Var2.j0(-109977699);
                    i0Var2.s(false);
                    function7 = function6;
                    f3 = f2;
                    nVar2 = nVar;
                    function8 = function3;
                    function9 = function4;
                    function10 = function1;
                    z4 = false;
                    u0Var2 = u0Var;
                } else {
                    i0Var2.j0(-109977698);
                    function10 = function1;
                    function7 = function6;
                    nVar2 = nVar;
                    function8 = function3;
                    u0Var2 = u0Var;
                    function9 = function4;
                    f3 = f2;
                    androidx.compose.foundation.p.a(aVarP, null, wVar.b(nVar), null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    z4 = false;
                    i0Var2.s(false);
                }
                i0Var2.s(z4);
                f2 = f3;
                i5 = i5;
                r3 = z4;
            } else {
                function7 = function6;
                nVar2 = nVar;
                function8 = function3;
                function9 = function4;
                function10 = function1;
                function5 = function5;
                r3 = 0;
                u0Var2 = u0Var;
                if (z2) {
                    i0Var2.j0(-280630989);
                    n1.a(i0Var2, androidx.compose.foundation.p.d(wVar.b(nVar2), androidx.compose.ui.graphics.i0.b(context.getColor(in.swiggy.dls.componentkit.d.dls_ck_ph_offer_overlay_bg)), u0Var2));
                } else {
                    i0Var2.j0(-135794002);
                }
                i0Var2.s(false);
            }
            androidx.compose.ui.q qVarM2 = androidx.compose.foundation.layout.k.m(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar2);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, r3);
            int iHashCode5 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var2.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var2, qVarM2);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA2, function8);
            Function2 function15 = function9;
            androidx.compose.runtime.j.r(i0Var2, kVarM5, function15);
            Function2 function16 = function5;
            Function1 function17 = function10;
            androidx.activity.a.u(iHashCode5, i0Var2, function16, i0Var2, function17);
            Function2 function18 = function7;
            androidx.compose.runtime.j.r(i0Var2, qVarD5, function18);
            androidx.compose.ui.q qVarG2 = n2.g(n2.e(nVar2, 1.0f), 1.0f);
            if (num != null) {
                jB = androidx.compose.ui.graphics.i0.b(context.getColor(num.intValue()));
            } else {
                jB = androidx.compose.ui.graphics.a0.f7014j;
            }
            n1.a(i0Var2, androidx.compose.foundation.p.d(qVarG2, jB, u0Var2));
            androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6888k;
            androidx.compose.ui.n nVar4 = nVar2;
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 5);
            i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar2, i0Var2, 48);
            int iHashCode6 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM6 = i0Var2.m();
            androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var2, qVarO2);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA2, function8);
            androidx.compose.runtime.j.r(i0Var2, kVarM6, function15);
            androidx.activity.a.u(iHashCode6, i0Var2, function16, i0Var2, function17);
            androidx.compose.runtime.j.r(i0Var2, qVarD6, function18);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i5, i0Var2, 0), null, n2.g(nVar4, 12.0f), null, androidx.compose.ui.layout.o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            e1Var2 = e1Var;
            str = e1Var2.f77687d;
            if (str == null) {
                str = "";
            }
            i4 = 1;
            com.facebook.internal.x.g(com.swiggy.assure.v1.x0.k(str), e1Var2.f77688e, textColor3, androidx.compose.foundation.layout.k.o(new androidx.compose.foundation.layout.r1(1.0f, true), 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
            androidx.compose.runtime.i0 i0Var4 = i0Var2;
            androidx.appcompat.widget.a1.x(i0Var4, true, true, true);
            i0Var = i0Var4;
        } else {
            e1Var2 = e1Var;
            i4 = 1;
            i0Var2.c0();
            i0Var = i0Var2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2() { // from class: in.swiggy.android.widget.rig.compose.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i10 = i4;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).intValue();
                    switch (i10) {
                        case 0:
                            y0.c(e1Var2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            y0.c(e1Var2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0075  */
    public static final void d(r1 r1Var, in.swiggy.android.widget.compose.kit.k0 k0Var, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        int iIntValue;
        Object rigThumbnailRendererKt$ThumbnailDishRail$1$1;
        androidx.compose.foundation.lazy.d0 d0Var;
        androidx.compose.ui.q qVarG;
        r1 r1Var2 = r1Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-669993842);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(r1Var2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.g(k0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.i(function0) ? 256 : 128;
        }
        int i4 = i3;
        if (i0Var2.Z(i4 & 1, (i4 & 147) != 146)) {
            int size = r1Var2.f77792g.size();
            Integer num = r1Var2.f77795j;
            if (num == null) {
                iIntValue = 0;
            } else {
                int iIntValue2 = num.intValue();
                if (iIntValue2 < 0 || iIntValue2 >= size) {
                    num = null;
                }
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
            }
            androidx.compose.foundation.lazy.d0 d0VarA = androidx.compose.foundation.lazy.g0.a(iIntValue, 0, i0Var2, 2);
            androidx.compose.ui.focus.j jVar = (androidx.compose.ui.focus.j) i0Var2.k(androidx.compose.ui.platform.i1.f8067i);
            y2 y2Var = (y2) i0Var2.k(in.swiggy.android.widget.compose.kit.d0.f69864a);
            Object[] objArr = {d0VarA, Integer.valueOf(size), r1Var2.f77788c, y2Var};
            int i5 = i4 & 14;
            boolean zG = i0Var2.g(d0VarA) | i0Var2.e(size) | i0Var2.g(y2Var) | (i5 == 4);
            Object objU = i0Var2.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                rigThumbnailRendererKt$ThumbnailDishRail$1$1 = new RigThumbnailRendererKt$ThumbnailDishRail$1$1(d0VarA, size, y2Var, r1Var, null);
                d0Var = d0VarA;
                r1Var2 = r1Var;
                i0Var2.t0(rigThumbnailRendererKt$ThumbnailDishRail$1$1);
            } else {
                d0Var = d0VarA;
                rigThumbnailRendererKt$ThumbnailDishRail$1$1 = objU;
            }
            androidx.compose.runtime.j.j(objArr, (Function2) rigThumbnailRendererKt$ThumbnailDishRail$1$1, i0Var2);
            c2 c2VarC = androidx.compose.foundation.layout.k.c(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.ui.q qVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(qVar, 1.0f);
            Integer num2 = r1Var2.f77794i;
            if (num2 != null) {
                Integer num3 = num2.intValue() > 0 ? num2 : null;
                if (num3 != null && (qVarG = n2.g(qVar, num3.intValue())) != null) {
                    qVar = qVarG;
                }
            }
            androidx.compose.ui.q qVarThen = qVarE.then(qVar);
            Unit unit = Unit.f87273a;
            boolean zI = i0Var2.i(jVar);
            Object objU2 = i0Var2.U();
            if (zI || objU2 == w0Var) {
                objU2 = new m(jVar, 2);
                i0Var2.t0(objU2);
            }
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.input.pointer.f0.a(qVarThen, unit, (PointerInputEventHandler) objU2), "rig_horizontal_recycler");
            boolean zE = i0Var2.e(size);
            Object objU3 = i0Var2.U();
            if (zE || objU3 == w0Var) {
                objU3 = new in.swiggy.android.cappingsdk.data.dao.b(size, 14);
                i0Var2.t0(objU3);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarJ, false, (Function1) objU3);
            boolean z = (i5 == 4) | ((i4 & 896) == 256) | ((i4 & 112) == 32);
            Object objU4 = i0Var2.U();
            if (z || objU4 == w0Var) {
                objU4 = new in.swiggy.android.widget.dish.compose.factory.j(17, r1Var2, function0, k0Var);
                i0Var2.t0(objU4);
            }
            i0Var = i0Var2;
            androidx.compose.foundation.lazy.s.c(qVarB, d0Var, c2VarC, null, null, null, false, null, (Function1) objU4, i0Var, 0, 504);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a(r1Var2, k0Var, function0, i2, 29);
        }
    }

    public static final void e(in.swiggy.android.widget.rig.compose.kit.i1 i1Var, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.n nVar;
        androidx.compose.ui.g gVar;
        String str;
        in.swiggy.android.widget.rig.compose.kit.i1 i1Var2 = i1Var;
        androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6884g;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-44840426);
        int i3 = i2 | (i0Var.g(i1Var2) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(16.0f);
            i1Var2.getClass();
            k1 k1Var = i1Var2.n;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(n2.g(n2.s(nVar2, 88.0f), 96.0f), fVarB);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jR0 = wVar.r0();
            androidx.compose.ui.graphics.u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarA, jR0, u0Var);
            androidx.compose.ui.g gVar3 = androidx.compose.ui.b.f6879a;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar3, false);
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
            in.swiggy.android.widget.rig.compose.kit.e eVar = i1Var2.f77719c;
            i0Var.j0(382275417);
            String str2 = eVar.f77680a;
            in.swiggy.android.dls.imageloading.a aVar = eVar.b;
            String str3 = eVar.f77681c;
            boolean z = k1Var != null;
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_ic_place_light_small, i0Var, 0);
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            in.swiggy.android.dls.compose.imagecard.g.b(str2, aVar, k0Var, cVarA0, str3, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 1773952, 16128);
            i0Var.s(false);
            n1.a(i0Var, androidx.compose.foundation.p.d(k0Var, androidx.compose.ui.graphics.i0.b(context.getColor(in.swiggy.android.dls.g.slateAlpha05)), u0Var));
            i1Var2 = i1Var;
            in.swiggy.android.widget.rig.compose.kit.i iVar = i1Var2.f77729m;
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
            if (iVar == null) {
                i0Var.j0(383041581);
                i0Var.s(false);
                nVar = nVar2;
            } else {
                i0Var.j0(383041582);
                nVar = nVar2;
                i(iVar.b, wVar2.a(nVar, gVar3), i0Var, 0);
                i0Var.s(false);
            }
            in.swiggy.android.widget.rig.compose.kit.e1 e1Var = i1Var2.f77728l;
            if (e1Var == null) {
                i0Var.j0(383226279);
                i0Var.s(false);
                gVar = gVar2;
            } else {
                i0Var.j0(383226280);
                gVar = gVar2;
                b(e1Var, wVar2.a(nVar, gVar), i0Var, 0);
                i0Var.s(false);
            }
            k1 k1Var2 = null;
            if (k1Var != null && (str = k1Var.f77742a) != null && !StringsKt.T(str)) {
                k1Var2 = k1Var;
            }
            if (k1Var2 == null) {
                i0Var.j0(383491112);
            } else {
                i0Var.j0(383491113);
                String str4 = k1Var2.f77742a;
                if (str4 == null) {
                    str4 = "";
                }
                f(0, i0Var, wVar2.a(nVar, gVar), str4, k1Var2.b);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new u0(i1Var2, i2, 3);
        }
    }

    public static final void f(int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, String str, String str2) {
        boolean z;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(135888801);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.c(n2.g(n2.e(qVar, 1.0f), 41.0f), com.moengage.pushbase.a.W(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(q(context, in.swiggy.android.dls.f.colorOverlayGradientEnd)), new androidx.compose.ui.graphics.a0(q(context, in.swiggy.android.dls.f.colorOverlayGradientInactiveCentre)), new androidx.compose.ui.graphics.a0(q(context, in.swiggy.android.dls.f.colorOverlayGradientInactiveStart))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), 6.0f, 2.0f, 6.0f, 6.0f);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            Locale locale = Locale.getDefault();
            locale.getClass();
            String upperCase = str.toUpperCase(locale);
            upperCase.getClass();
            TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_BOLD;
            TextColor textColor = TextColor.TEXT_COLOR_OVERLAY_HEADING;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            com.facebook.internal.x.g(upperCase, textStyleV2, textColor, n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.5f, 1, nVar), 2, null, 2, false, null, false, null, null, null, i0Var, 1600944, 0, 8096);
            i0Var = i0Var;
            String str3 = (str2 == null || str2.length() <= 0) ? null : str2;
            if (str3 == null) {
                i0Var.j0(773163741);
                i0Var.s(false);
                z = true;
            } else {
                i0Var.j0(773163742);
                Locale locale2 = Locale.getDefault();
                locale2.getClass();
                String upperCase2 = str3.toUpperCase(locale2);
                upperCase2.getClass();
                z = true;
                com.facebook.internal.x.g(upperCase2, TextStyleV2.CAPTION_NEUTRAL_BOLD, TextColor.TEXT_COLOR_OVERLAY_SUBHEADING, n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.5f, 1, nVar), 1, null, 2, false, null, false, null, null, null, i0Var, 1600944, 0, 8096);
                i0Var = i0Var;
                i0Var.s(false);
            }
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.common.j(str, str2, qVar, i2);
        }
    }

    public static final void g(int i2, androidx.compose.runtime.m mVar, String str, boolean z) {
        String str2 = str;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(2053264124);
        int i3 = i2 | (i0Var.g(str2) ? 4 : 2) | (i0Var.h(z) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "marker_details"), 16.0f, 14.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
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
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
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
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(z ? in.swiggy.android.widget.restaurant.commons.d.star_high_rated : in.swiggy.dls.componentkit.f.dls_ck_heart_filled_16dp, i0Var, 0), null, n2.o(nVar, 14.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            i0Var = i0Var;
            str2 = str;
            com.facebook.internal.x.g(str2, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 2, false, null, false, null, null, null, i0Var, (i3 & 14) | 1600944, 0, 8096);
            i0Var.s(true);
            androidx.compose.ui.q qVarG = n2.g(n2.e(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f), 1.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            n1.a(i0Var, androidx.compose.foundation.p.d(qVarG, wVar.w1(), androidx.compose.ui.graphics.i0.b));
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.common.d0(i2, 6, str2, z);
        }
    }

    public static final void h(l1 l1Var, in.swiggy.android.widget.compose.kit.k0 k0Var, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVarC;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1908150760);
        int i3 = i2 | (i0Var.g(l1Var) ? 4 : 2) | (i0Var.g(k0Var) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            in.swiggy.android.widget.compose.kit.h0 h0Var = l1Var.b;
            in.swiggy.android.widget.compose.kit.h0 h0Var2 = l1Var.b;
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(h0Var.f69889a, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            boolean zG = i0Var.g(h0Var2);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.widget.compose.kit.y(new s(l1Var, 1), null, null, 14);
                i0Var.t0(objU);
            }
            in.swiggy.android.widget.compose.kit.y yVar = (in.swiggy.android.widget.compose.kit.y) objU;
            o1 o1Var = l1Var.f77748c;
            boolean z = o1Var instanceof m1;
            androidx.compose.ui.q qVarA = androidx.compose.ui.n.b;
            if (z) {
                qVarC = n2.c(qVarA, 1.0f);
            } else {
                if (!(o1Var instanceof in.swiggy.android.widget.rig.compose.kit.n1)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                qVarC = qVarA;
            }
            if (l1Var.f77749d == RigThumbnailNestedImpressionPolicy.FORWARD) {
                qVarA = in.swiggy.android.widget.compose.kit.d0.a(h0Var2, null, l1Var.f77747a, 5);
            }
            androidx.compose.ui.q qVarThen = qVarC.then(qVarA);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarThen);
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
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            ((in.swiggy.android.widget.compose.factory.a) function0.invoke()).b((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle.getValue()).a((in.swiggy.android.widget.compose.kit.c2) y2VarCollectAsStateWithLifecycle.getValue(), k0Var, yVar, i0Var, i3 & 112);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new t(l1Var, k0Var, function0, i2, 1);
        }
    }

    public static final void i(RigBaseOneType rigBaseOneType, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.n nVar;
        float f2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2023296023);
        int i4 = (i0Var.e(rigBaseOneType.ordinal()) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            a aVarP = p(i0Var, in.swiggy.android.dls.i.rounded_one_banner_20dp);
            int i5 = x0.f77921a[rigBaseOneType.ordinal()];
            if (i5 == 1) {
                i3 = in.swiggy.android.dls.i.one_lite_horizontal_logo;
            } else if (i5 == 2) {
                i3 = in.swiggy.android.dls.i.swiggy_black_logo;
            } else {
                if (i5 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                i3 = in.swiggy.android.dls.i.one_banner_component_logo;
            }
            int i6 = i3;
            RigBaseOneType rigBaseOneType2 = RigBaseOneType.ONE_BLACK;
            androidx.compose.ui.layout.n nVar2 = androidx.compose.ui.layout.o.b;
            if (rigBaseOneType == rigBaseOneType2) {
                i0Var.j0(-440277286);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i6, i0Var, 0), null, n2.g(androidx.compose.foundation.layout.k.n(qVar, 4.0f, 4.0f, 6.0f, 6.0f), 26.0f), null, nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0Var.s(false);
            } else {
                i0Var.j0(-439963876);
                androidx.compose.ui.q qVarG = n2.g(androidx.compose.foundation.layout.k.n(qVar, 7.0f, 7.0f, 6.0f, 6.0f), 20.0f);
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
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
                androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
                if (aVarP == null) {
                    i0Var.j0(-85655110);
                    i0Var.s(false);
                    nVar = nVar3;
                    f2 = 20.0f;
                } else {
                    i0Var.j0(-85655109);
                    nVar = nVar3;
                    f2 = 20.0f;
                    androidx.compose.foundation.p.a(aVarP, null, androidx.compose.foundation.layout.w.f3660a.b(nVar3), null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    i0Var.s(false);
                }
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i6, i0Var, 0), null, androidx.compose.foundation.layout.k.n(n2.g(nVar, f2), 6.0f, 5.0f, 6.0f, 6.0f), null, nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0Var.s(true);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.restaurant.collection.header.compose.a(rigBaseOneType, qVar, i2, 10);
        }
    }

    public static final void j(in.swiggy.android.widget.rig.compose.kit.l lVar, String str, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        int i3;
        int i4;
        int i5;
        RatingAssetBracket ratingAssetBracket;
        androidx.compose.ui.n nVar;
        Function1 function1;
        boolean z;
        TextColor textColor;
        float f2 = lVar.f77745d;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(411679590);
        int i6 = (i0Var.g(lVar) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i6 |= i0Var.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i6 |= i0Var.g(qVar) ? 256 : 128;
        }
        if (i0Var.Z(i6 & 1, (i6 & 147) != 146)) {
            RatingAssetBracket ratingAssetBracket2 = lVar.f77743a;
            RatingAssetBracket ratingAssetBracket3 = lVar.b;
            int[] iArr = x0.f77923d;
            int i7 = iArr[ratingAssetBracket3.ordinal()];
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
            androidx.compose.ui.layout.n nVar3 = androidx.compose.ui.layout.o.f7684g;
            if (i7 == 1) {
                qVar2 = qVar;
                i0Var.j0(-2079613252);
                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h);
                float fN0 = dVar.n0((int) Math.floor(dVar.v0(f2)));
                long jD = in.swiggy.android.instamart_widgets.di.b.D(ratingAssetBracket2, i0Var);
                androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
                androidx.compose.ui.q qVarO = n2.o(qVar2, fN0);
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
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
                androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                androidx.compose.ui.q qVarB = wVar.b(nVar2);
                boolean zF = i0Var.f(jD);
                Object objU = i0Var.U();
                if (zF || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.widget.grid.open.item.v4.compose.o(jD, 13);
                    i0Var.t0(objU);
                }
                f2.c(qVarB, (Function1) objU, i0Var, 0);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.instamart_widgets.di.b.H(ratingAssetBracket2), i0Var, 0), null, n1.g(n2.g(n2.s(nVar2, 0.6388889f * fN0), 0.5555556f * fN0), -(fN0 / 36.0f), -(fN0 / 18.0f)), null, nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0Var.s(true);
                i0Var.s(false);
            } else if (i7 != 2) {
                i0Var.j0(-2077402704);
                boolean z2 = lVar.f77744c == ConfigurableRatingType.PARTIAL_FILLED;
                if (z2) {
                    switch (in.swiggy.dls.componentkit.util.g.f82243a[ratingAssetBracket3.ordinal()]) {
                        case 1:
                            i4 = in.swiggy.dls.componentkit.f.dls_ck_rating_v2_partially_filled_background_grey;
                            break;
                        case 2:
                            i4 = in.swiggy.dls.componentkit.f.dls_ck_rating_v2_partially_filled_background_orange;
                            break;
                        case 3:
                            i4 = in.swiggy.dls.componentkit.f.dls_ck_rating_v2_partially_filled_background_green;
                            break;
                        case 4:
                            i4 = in.swiggy.dls.componentkit.f.dls_ck_rating_v2_partially_filled_background_green_2;
                            break;
                        case 5:
                            i4 = in.swiggy.dls.componentkit.f.dls_ck_rating_v2_partially_filled_background_green;
                            break;
                        case 6:
                            i4 = in.swiggy.dls.componentkit.f.dls_ck_rating_v2_partially_filled_background_green;
                            break;
                        default:
                            androidx.work.impl.model.p.j();
                            return;
                    }
                } else {
                    switch (in.swiggy.dls.componentkit.util.g.f82243a[ratingAssetBracket3.ordinal()]) {
                        case 1:
                            i4 = in.swiggy.dls.componentkit.f.dls_ck_rating_v2_background_grey;
                            break;
                        case 2:
                            i4 = in.swiggy.dls.componentkit.f.dls_ck_rating_v2_background_orange;
                            break;
                        case 3:
                            i4 = in.swiggy.dls.componentkit.f.dls_ck_rating_v2_background_green;
                            break;
                        case 4:
                            i4 = in.swiggy.dls.componentkit.f.dls_ck_rating_v2_background_green_2;
                            break;
                        case 5:
                            i4 = in.swiggy.dls.componentkit.f.dls_ck_rating_v2_background_green;
                            break;
                        case 6:
                            i4 = in.swiggy.dls.componentkit.f.dls_ck_rating_v2_background_green;
                            break;
                        default:
                            androidx.work.impl.model.p.j();
                            return;
                    }
                }
                a aVarP = p(i0Var, i4);
                if (z2) {
                    switch (in.swiggy.dls.componentkit.util.g.f82243a[ratingAssetBracket3.ordinal()]) {
                        case 1:
                            i5 = in.swiggy.dls.componentkit.f.dls_ck_rating_padded_bottom_grey;
                            break;
                        case 2:
                            i5 = in.swiggy.dls.componentkit.f.dls_ck_rating_padded_bottom_orange;
                            break;
                        case 3:
                            i5 = in.swiggy.dls.componentkit.f.dls_ck_rating_padded_bottom_green;
                            break;
                        case 4:
                            i5 = in.swiggy.dls.componentkit.f.dls_ck_rating_padded_bottom_green2;
                            break;
                        case 5:
                            i5 = in.swiggy.dls.componentkit.f.dls_ck_rating_padded_bottom_green;
                            break;
                        case 6:
                            i5 = in.swiggy.dls.componentkit.f.dls_ck_rating_padded_bottom_green;
                            break;
                        default:
                            androidx.work.impl.model.p.j();
                            return;
                    }
                } else {
                    i5 = in.swiggy.dls.componentkit.f.dls_ck_rating_padded_bottom_white;
                }
                a aVarP2 = p(i0Var, i5);
                androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVar);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function2 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                boolean z3 = z2;
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                Function2 function3 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var, z0VarD2, function3);
                Function2 function4 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
                Integer numValueOf = Integer.valueOf(iHashCode2);
                Function2 function5 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var, numValueOf, function5);
                Function1 function6 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var, function6);
                Function2 function7 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD2, function7);
                if (aVarP == null) {
                    i0Var.j0(-861550318);
                    i0Var.s(false);
                    ratingAssetBracket = ratingAssetBracket3;
                    nVar = nVar2;
                    function1 = function6;
                    z = false;
                } else {
                    i0Var.j0(-861550317);
                    ratingAssetBracket = ratingAssetBracket3;
                    nVar = nVar2;
                    function1 = function6;
                    z = false;
                    androidx.compose.foundation.p.a(aVarP, null, wVar.b(nVar2), null, nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    i0Var.s(false);
                }
                androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
                androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(nVar, 8.0f, 3.0f);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarL);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, function3);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function4);
                androidx.activity.a.u(iHashCode3, i0Var, function5, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD3, function7);
                if (aVarP2 == null) {
                    i0Var.j0(-934022463);
                } else {
                    i0Var.j0(-934022462);
                    androidx.compose.foundation.p.a(aVarP2, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 124);
                }
                i0Var.s(z);
                n1.a(i0Var, n2.s(nVar, 1.0f));
                String str2 = str == null ? "" : str;
                TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                if (z3) {
                    switch (iArr[ratingAssetBracket.ordinal()]) {
                        case 1:
                        case 2:
                            textColor = TextColor.RATING_VERY_GOOD;
                            break;
                        case 3:
                            textColor = TextColor.RATING_VERY_GOOD;
                            break;
                        case 4:
                            textColor = TextColor.RATING_EXCELLENT;
                            break;
                        case 5:
                            textColor = TextColor.RATING_LOW;
                            break;
                        case 6:
                            textColor = TextColor.RATING_NONE;
                            break;
                        default:
                            androidx.work.impl.model.p.j();
                            return;
                    }
                } else {
                    textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                }
                com.facebook.internal.x.g(str2, textStyleV2, textColor, null, 0, null, 0, false, null, false, null, null, null, i0Var, 48, 0, 8184);
                i0Var = i0Var;
                androidx.appcompat.widget.a1.x(i0Var, true, true, z);
                qVar2 = qVar;
            } else {
                i0Var.j0(-2077772534);
                ratingAssetBracket2.getClass();
                switch (in.swiggy.dls.componentkit.util.g.f82243a[ratingAssetBracket2.ordinal()]) {
                    case 1:
                        i3 = in.swiggy.dls.componentkit.f.dls_ck_rating_padded_bottom_grey;
                        break;
                    case 2:
                        i3 = in.swiggy.dls.componentkit.f.dls_ck_rating_padded_bottom_orange;
                        break;
                    case 3:
                        i3 = in.swiggy.dls.componentkit.f.dls_ck_rating_padded_bottom_green;
                        break;
                    case 4:
                        i3 = in.swiggy.dls.componentkit.f.dls_ck_rating_padded_bottom_green2;
                        break;
                    case 5:
                        i3 = in.swiggy.dls.componentkit.f.dls_ck_rating_padded_bottom_green;
                        break;
                    case 6:
                        i3 = in.swiggy.dls.componentkit.f.dls_ck_rating_padded_bottom_green;
                        break;
                    default:
                        androidx.work.impl.model.p.j();
                        return;
                }
                a aVarP3 = p(i0Var, i3);
                if (aVarP3 == null) {
                    i0Var.j0(-2077772535);
                    i0Var.s(false);
                    qVar2 = qVar;
                } else {
                    i0Var.j0(-2077772534);
                    qVar2 = qVar;
                    androidx.compose.foundation.p.a(aVarP3, null, n2.o(qVar2, f2), null, nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    i0Var.s(false);
                }
                i0Var.s(false);
            }
        } else {
            qVar2 = qVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a(lVar, str, qVar2, i2);
        }
    }

    public static final void k(in.swiggy.android.widget.rig.compose.kit.i1 i1Var, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        char c2;
        Function2 function2;
        Function2 function3;
        boolean z;
        boolean z2;
        boolean z3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-208321247);
        int i3 = i2 | (i0Var.g(i1Var) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "restaurant_details");
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            boolean zI = ((i3 & 112) == 32) | i0Var.i(view);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new in.swiggy.address.formV2.ui.buildingPhoto.f(28, view, function0);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarJ, lVar, null, false, null, null, (Function0) objU2, 28);
            String str = i1Var.r;
            in.swiggy.android.widget.rig.compose.kit.e eVar = i1Var.f77720d;
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(qVarI, 16.0f, 20.0f, 24.0f, str == null ? 16.0f : 8.0f);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6887j;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar2, fVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function8);
            int i4 = i3 & 14;
            e(i1Var, i0Var, i4);
            n1.a(i0Var, n2.s(nVar, 8.0f));
            androidx.compose.ui.q qVarI2 = n2.i(96.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, j2.a(nVar, 1.0f));
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarI2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var, function6, i0Var, function7);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function8);
            if (eVar == null) {
                i0Var.j0(1245164782);
                i0Var.s(false);
                function2 = function4;
                function3 = function5;
                z = true;
                c2 = 0;
            } else {
                com.swiggy.assure.v1.x0.D(i0Var, 1245164783, nVar, 6.0f, i0Var);
                int iS = ((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).S(19.0f);
                androidx.compose.ui.g gVar = androidx.compose.ui.b.f6881d;
                androidx.compose.ui.q qVarG = n2.g(n2.e(nVar, 1.0f), 19.0f);
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarG);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, function4);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function5);
                androidx.activity.a.u(iHashCode3, i0Var, function6, i0Var, function7);
                androidx.compose.runtime.j.r(i0Var, qVarD3, function8);
                c2 = 0;
                function2 = function4;
                function3 = function5;
                in.swiggy.android.dls.compose.utils.f.a(eVar.f77680a, eVar.b, iS, -1, n2.g(nVar, 19.0f), i0Var, 3072);
                z = true;
                i0Var.s(true);
                i0Var.s(false);
            }
            androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6888k;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, eVar == null ? 16.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
            i2 i2VarA2 = g2.a(fVar2, fVar3, i0Var, 48);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
            androidx.activity.a.u(iHashCode4, i0Var, function6, i0Var, function7);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function8);
            if (i1Var.f77721e) {
                i0Var.j0(-642944925);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.ad_label_20dp, i0Var, 0), null, n2.o(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3.0f, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), 18.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                i0Var = i0Var;
                z2 = false;
            } else {
                z2 = false;
                i0Var.j0(-656859585);
            }
            i0Var.s(z2);
            String str2 = i1Var.f77718a;
            TextStyleV2 textStyleV2 = TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
            TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            androidx.compose.ui.q qVarA = j2.a(r16, c2);
            boolean z4 = i4 == 4 ? z : false;
            Object objU3 = i0Var.U();
            if (z4 || objU3 == w0Var) {
                objU3 = new v0(i1Var, 3);
                i0Var.t0(objU3);
            }
            androidx.compose.runtime.i0 i0Var2 = i0Var;
            boolean z5 = z;
            com.facebook.internal.x.g(str2, textStyleV2, textColor, androidx.compose.ui.semantics.r.b(qVarA, false, (Function1) objU3), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597872, 0, 8096);
            i0Var = i0Var2;
            i0Var.s(z5);
            m(i1Var, i0Var, i4);
            in.swiggy.android.widget.rig.compose.kit.e eVar2 = i1Var.f77727k;
            if (eVar2 == null) {
                i0Var.j0(1247599584);
                z3 = false;
            } else {
                z3 = false;
                i0Var.j0(1247599585);
                in.swiggy.android.dls.compose.utils.f.a(eVar2.f77680a, eVar2.b, ((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).S(24.0f), -1, n2.g(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 24.0f), i0Var, 27648);
            }
            i0Var.s(z3);
            l(i1Var, i0Var, i4);
            i0Var.s(z5);
            i0Var.s(z5);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.restaurant.collection.header.compose.a(i1Var, function0, i2, 8);
        }
    }

    public static final void l(in.swiggy.android.widget.rig.compose.kit.i1 i1Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        String str;
        boolean z;
        androidx.compose.ui.n nVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(909450635);
        int i4 = (i0Var.g(i1Var) ? 4 : 2) | i2;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            String str2 = i1Var.o;
            String str3 = i1Var.p;
            if (str2 == null && str3 == null) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new u0(i1Var, i2, 0);
                    return;
                }
                return;
            }
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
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
            String str4 = i1Var.o;
            if (str4 == null) {
                i0Var.j0(-1780716737);
                i0Var.s(false);
                str = str3;
                z = false;
                nVar = nVar2;
            } else {
                i0Var.j0(-1780716736);
                str = str3;
                z = false;
                nVar = nVar2;
                com.facebook.internal.x.g(str4, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, new androidx.compose.foundation.layout.r1(1.0f, false), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
                i0Var.s(false);
            }
            if (i1Var.q) {
                i0Var.j0(-1780331282);
                com.facebook.internal.x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.dls.componentkit.l.dls_ck_subtitle_text_separator), TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.m(4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), 0, null, 0, false, null, false, null, null, null, i0Var, 3504, 0, 8176);
            } else {
                i0Var.j0(-1812063781);
            }
            i0Var.s(z);
            if (str == null) {
                i0Var.j0(-1779977635);
            } else {
                i0Var.j0(-1779977634);
                com.facebook.internal.x.g(str, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
            }
            i0Var.s(z);
            i3 = 1;
            i0Var.s(true);
        } else {
            i3 = 1;
            i0Var.c0();
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new u0(i1Var, i2, i3);
        }
    }

    public static final void m(in.swiggy.android.widget.rig.compose.kit.i1 i1Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.w0 w0Var;
        androidx.compose.runtime.w0 w0Var2;
        int i4;
        char c2;
        in.swiggy.android.dls.icon.compose.b bVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(919804189);
        int i5 = i2 | (i0Var.g(i1Var) ? 4 : 2);
        if (i0Var.Z(i5 & 1, (i5 & 3) != 2)) {
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            int i6 = i1Var.C;
            int i7 = i1Var.D;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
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
            j(i1Var.x, i1Var.w, androidx.compose.foundation.layout.k.o(nVar, i1Var.E, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i1Var.F, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), i0Var, 0);
            String str = i1Var.f77723g;
            TextStyleV2 textStyleV2 = i1Var.y;
            TextColor textColor = i1Var.z;
            float f2 = i7;
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            int i8 = i5 & 14;
            boolean z = i8 == 4;
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var3) {
                objU = new v0(i1Var, 0);
                i0Var.t0(objU);
            }
            com.facebook.internal.x.g(str, textStyleV2, textColor, androidx.compose.ui.semantics.r.a(qVarO2, (Function1) objU), 0, null, 0, false, null, false, null, null, null, i0Var, 0, 0, 8176);
            String str2 = i1Var.f77724h;
            if (str2 == null) {
                i0Var.j0(-855869515);
                i0Var.s(false);
                w0Var2 = w0Var3;
                i4 = i8;
            } else {
                i0Var.j0(-855869514);
                n(i1Var, i0Var, i8);
                TextStyleV2 textStyleV3 = i1Var.y;
                TextColor textColor2 = i1Var.A;
                androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                boolean z2 = i8 == 4;
                Object objU2 = i0Var.U();
                if (z2) {
                    w0Var = w0Var3;
                } else {
                    w0Var = w0Var3;
                    if (objU2 == w0Var) {
                    }
                    w0Var2 = w0Var;
                    i4 = i8;
                    com.facebook.internal.x.g(str2, textStyleV3, textColor2, androidx.compose.ui.semantics.r.a(qVarO3, (Function1) objU2), 0, null, 0, false, null, false, null, null, null, i0Var, 0, 0, 8176);
                    i0Var.s(false);
                }
                objU2 = new v0(i1Var, 1);
                i0Var.t0(objU2);
                w0Var2 = w0Var;
                i4 = i8;
                com.facebook.internal.x.g(str2, textStyleV3, textColor2, androidx.compose.ui.semantics.r.a(qVarO3, (Function1) objU2), 0, null, 0, false, null, false, null, null, null, i0Var, 0, 0, 8176);
                i0Var.s(false);
            }
            String str3 = i1Var.f77725i;
            if (str3 == null) {
                i0Var.j0(-855282065);
            } else {
                i0Var.j0(-855282064);
                int i9 = i4;
                n(i1Var, i0Var, i9);
                TextStyleV2 textStyleV4 = i1Var.y;
                TextColor textColor3 = i1Var.z;
                androidx.compose.ui.q qVarO4 = androidx.compose.foundation.layout.k.o(new androidx.compose.foundation.layout.r1(1.0f, false), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                boolean z3 = i9 == 4;
                Object objU3 = i0Var.U();
                if (z3 || objU3 == w0Var2) {
                    c2 = 2;
                    objU3 = new v0(i1Var, 2);
                    i0Var.t0(objU3);
                } else {
                    c2 = 2;
                }
                com.facebook.internal.x.g(str3, textStyleV4, textColor3, androidx.compose.ui.semantics.r.a(qVarO4, (Function1) objU3), 1, null, 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8096);
            }
            i0Var.s(false);
            RigBaseSlaIcon rigBaseSlaIcon = i1Var.f77726j;
            if (rigBaseSlaIcon == null) {
                i0Var.j0(-854572971);
                i0Var.s(false);
                i3 = 2;
            } else {
                i0Var.j0(-854572970);
                int i10 = x0.f77922c[rigBaseSlaIcon.ordinal()];
                if (i10 != 1) {
                    i3 = 2;
                    if (i10 != 2) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    bVar = androidx.camera.core.impl.utils.executor.i.f1566d;
                    if (bVar == null) {
                        bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_one_blck_express_16dp);
                        androidx.camera.core.impl.utils.executor.i.f1566d = bVar;
                    }
                } else {
                    i3 = 2;
                    bVar = com.google.android.gms.ads.y.b;
                    if (bVar == null) {
                        bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_bolt_16dp);
                        com.google.android.gms.ads.y.b = bVar;
                    }
                }
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, n2.o(androidx.compose.foundation.layout.k.o(nVar, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 16.0f), i1Var.B, false, i0Var, 432, 16);
                i0Var.s(false);
            }
            i0Var.s(true);
        } else {
            i3 = 2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new u0(i1Var, i2, i3);
        }
    }

    public static final void n(in.swiggy.android.widget.rig.compose.kit.i1 i1Var, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1560957144);
        int i3 = (i0Var.g(i1Var) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            com.facebook.internal.x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.dls.p.subtitle_text_separator), i1Var.y, i1Var.z, androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, 4.0f, i1Var.D, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 0, null, 0, false, null, false, null, null, null, i0Var, 0, 0, 8176);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new u0(i1Var, i2, 4);
        }
    }

    public static final void o(String str, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(407298385);
        int i4 = i2 | (i0Var.g(str) ? 4 : 2);
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "menu_items_title"), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 12.0f, 2);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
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
            com.facebook.internal.x.g(str, TextStyleV2.OVERLINE_NEUTRAL_BOLD_SPACED, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var, (i4 & 14) | 1597872, 0, 8104);
            n1.a(i0Var, n2.s(nVar, 11.0f));
            i3 = 1;
            androidx.compose.ui.q qVarG = n2.g(new androidx.compose.foundation.layout.r1(1.0f, true), 1.0f);
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.graphics.a0 a0VarM = com.swiggy.gandalf.widgets.v2.h.m(wVar.m1(), i0Var, 468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            n1.a(i0Var, androidx.compose.foundation.p.c(qVarG, com.moengage.pushbase.a.z(kotlin.collections.a0.j(a0VarM, new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, wVar2.Q1(), 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6));
            i0Var.s(true);
        } else {
            i3 = 1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new w(str, i2, i3);
        }
    }

    public static final a p(androidx.compose.runtime.m mVar, int i2) {
        Drawable drawableMutate;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
        boolean zG = i0Var.g(context) | i0Var.e(i2);
        Object objU = i0Var.U();
        if (zG || objU == androidx.compose.runtime.l.f6605a) {
            Drawable drawable = context.getDrawable(i2);
            objU = (drawable == null || (drawableMutate = drawable.mutate()) == null) ? null : new a(drawableMutate);
            i0Var.t0(objU);
        }
        return (a) objU;
    }

    public static final long q(Context context, int i2) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i2, typedValue, true)) {
            int i3 = typedValue.resourceId;
            return i3 != 0 ? androidx.compose.ui.graphics.i0.b(context.getColor(i3)) : androidx.compose.ui.graphics.i0.b(typedValue.data);
        }
        int i4 = androidx.compose.ui.graphics.a0.f7016l;
        return androidx.compose.ui.graphics.a0.f7014j;
    }
}
