package in.swiggy.android.widget.rig.compose;

import android.view.View;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.rig.compose.kit.RigBaseMarkerType;
import in.swiggy.android.widget.rig.compose.kit.RigBaseOfferKind;
import in.swiggy.android.widget.rig.compose.kit.RigBaseOneType;
import in.swiggy.android.widget.rig.compose.kit.RigBaseSlaIcon;
import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final in.swiggy.android.dls.icon.compose.b f77887a = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_ic_forward_arrow_20dp);
    public static final in.swiggy.android.dls.icon.compose.b b = new in.swiggy.android.dls.icon.compose.b(c.rig_highly_rated_star);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final in.swiggy.android.dls.icon.compose.b f77888c = new in.swiggy.android.dls.icon.compose.b(in.swiggy.dls.componentkit.f.dls_ck_heart_filled_16dp);

    public static final void a(in.swiggy.android.widget.rig.compose.kit.m mVar, in.swiggy.android.widget.compose.kit.k0 k0Var, Function0 function0, androidx.compose.runtime.m mVar2, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        Object rigBaseRendererKt$DishRail$1$1;
        androidx.compose.ui.focus.j jVar;
        androidx.compose.foundation.lazy.d0 d0Var;
        in.swiggy.android.widget.rig.compose.kit.m mVar3 = mVar;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
        i0Var2.l0(-590813674);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(mVar3) ? 4 : 2) | i2;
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
            androidx.compose.foundation.lazy.d0 d0VarA = androidx.compose.foundation.lazy.g0.a(0, 0, i0Var2, 3);
            androidx.compose.ui.focus.j jVar2 = (androidx.compose.ui.focus.j) i0Var2.k(androidx.compose.ui.platform.i1.f8067i);
            int size = mVar3.f77752e.size();
            y2 y2Var = (y2) i0Var2.k(in.swiggy.android.widget.compose.kit.d0.f69864a);
            Object[] objArr = {d0VarA, Integer.valueOf(size), mVar3.f77750c, y2Var};
            int i5 = i4 & 14;
            boolean zG = i0Var2.g(d0VarA) | i0Var2.e(size) | i0Var2.g(y2Var) | (i5 == 4);
            Object objU = i0Var2.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                jVar = jVar2;
                rigBaseRendererKt$DishRail$1$1 = new RigBaseRendererKt$DishRail$1$1(d0VarA, size, y2Var, mVar3, null);
                size = size;
                d0Var = d0VarA;
                mVar3 = mVar3;
                i0Var2.t0(rigBaseRendererKt$DishRail$1$1);
            } else {
                d0Var = d0VarA;
                rigBaseRendererKt$DishRail$1$1 = objU;
                jVar = jVar2;
            }
            androidx.compose.runtime.j.j(objArr, (Function2) rigBaseRendererKt$DishRail$1$1, i0Var2);
            c2 c2VarC = androidx.compose.foundation.layout.k.c(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.e(androidx.compose.ui.n.b, 1.0f), "rig_horizontal_recycler");
            Unit unit = Unit.f87273a;
            boolean zI = i0Var2.i(jVar);
            Object objU2 = i0Var2.U();
            if (zI || objU2 == w0Var) {
                objU2 = new m(jVar, 0);
                i0Var2.t0(objU2);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.input.pointer.f0.a(qVarJ, unit, (PointerInputEventHandler) objU2);
            boolean zE = i0Var2.e(size);
            Object objU3 = i0Var2.U();
            if (zE || objU3 == w0Var) {
                objU3 = new in.swiggy.android.cappingsdk.data.dao.b(size, 12);
                i0Var2.t0(objU3);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarA, false, (Function1) objU3);
            boolean z = ((i4 & 896) == 256) | (i5 == 4) | ((i4 & 112) == 32);
            Object objU4 = i0Var2.U();
            if (z || objU4 == w0Var) {
                objU4 = new in.swiggy.android.widget.dish.compose.factory.j(15, function0, mVar3, k0Var);
                i0Var2.t0(objU4);
            }
            i0Var = i0Var2;
            androidx.compose.foundation.lazy.s.c(qVarB, d0Var, c2VarC, androidx.compose.foundation.layout.k.f3586a, null, null, false, null, (Function1) objU4, i0Var, 24960, 488);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a(mVar3, k0Var, function0, i2, 24);
        }
    }

    public static final void b(int i2, androidx.compose.runtime.m mVar, String str, boolean z) {
        String str2 = str;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2101440833);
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
            in.swiggy.android.dls.icon.compose.b bVar = z ? b : f77888c;
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, n2.o(nVar, 14.0f), IconColor.TEXT_COLOR_HIGH_EMPHASIS, false, i0Var, 3504, 16);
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
            y1VarW.f6839d = new in.swiggy.android.composer.common.d0(i2, 4, str2, z);
        }
    }

    public static final void c(in.swiggy.android.widget.rig.compose.kit.g gVar, in.swiggy.android.widget.compose.kit.k0 k0Var, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1673913562);
        int i3 = i2 | (i0Var.g(gVar) ? 4 : 2) | (i0Var.g(k0Var) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128);
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            in.swiggy.android.widget.compose.kit.h0 h0Var = gVar.b;
            in.swiggy.android.widget.compose.kit.h0 h0Var2 = gVar.b;
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(h0Var.f69889a, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            boolean zG = i0Var.g(h0Var2);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.widget.compose.kit.y(new h(gVar, i4), null, null, 14);
                i0Var.t0(objU);
            }
            in.swiggy.android.widget.compose.kit.y yVar = (in.swiggy.android.widget.compose.kit.y) objU;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.d0.a(h0Var2, null, gVar.f77694a, 5), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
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
            y1VarW.f6839d = new in.swiggy.android.widget.page.section.navigator.compose.c(gVar, k0Var, function0, i2, 12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:103:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:106:0x0522  */
    /* JADX WARN: Code duplicated, block: B:110:0x0532  */
    /* JADX WARN: Code duplicated, block: B:114:0x055a  */
    /* JADX WARN: Code duplicated, block: B:116:0x0567  */
    /* JADX WARN: Code duplicated, block: B:118:0x0578  */
    /* JADX WARN: Code duplicated, block: B:120:0x057b  */
    /* JADX WARN: Code duplicated, block: B:123:0x0580  */
    /* JADX WARN: Code duplicated, block: B:124:0x058a  */
    /* JADX WARN: Code duplicated, block: B:126:0x058e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0593  */
    /* JADX WARN: Code duplicated, block: B:132:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:134:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:138:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:139:0x05df  */
    /* JADX WARN: Code duplicated, block: B:142:0x063b  */
    /* JADX WARN: Code duplicated, block: B:143:0x064a  */
    /* JADX WARN: Code duplicated, block: B:145:0x0685  */
    /* JADX WARN: Code duplicated, block: B:147:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:148:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:151:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:153:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:156:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:158:0x06f0  */
    /* JADX WARN: Code duplicated, block: B:160:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:161:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:163:0x0701  */
    /* JADX WARN: Code duplicated, block: B:164:0x0706  */
    /* JADX WARN: Code duplicated, block: B:167:0x0722  */
    /* JADX WARN: Code duplicated, block: B:66:0x0277  */
    /* JADX WARN: Code duplicated, block: B:67:0x0297  */
    /* JADX WARN: Code duplicated, block: B:69:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:74:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:77:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:79:0x0307  */
    /* JADX WARN: Code duplicated, block: B:83:0x0370  */
    /* JADX WARN: Code duplicated, block: B:87:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:89:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:92:0x0414  */
    /* JADX WARN: Code duplicated, block: B:94:0x041c  */
    /* JADX WARN: Code duplicated, block: B:97:0x0499  */
    /* JADX WARN: Code duplicated, block: B:98:0x04a5  */
    public static final void d(in.swiggy.android.widget.rig.compose.kit.c cVar, Function0 function0, Function0 function1, androidx.compose.runtime.m mVar, int i2) {
        Function0 function2;
        Function2 function3;
        Function1 function4;
        Function2 function5;
        Function2 function6;
        in.swiggy.android.widget.rig.compose.kit.h hVar;
        androidx.compose.foundation.layout.f fVar;
        boolean z;
        Function0 function7;
        androidx.compose.runtime.w0 w0Var;
        androidx.compose.runtime.w0 w0Var2;
        Function0 function8;
        androidx.compose.runtime.i0 i0Var;
        in.swiggy.android.widget.rig.compose.kit.b bVar;
        boolean z2;
        Object objU;
        androidx.compose.ui.f fVar2;
        Function0 function9;
        Function1 function10;
        Function0 function11;
        Function2 function12;
        Function2 function13;
        int i3;
        androidx.compose.foundation.layout.f fVar3;
        Function2 function14;
        Function2 function15;
        in.swiggy.android.dls.icon.compose.b bVar2;
        androidx.compose.ui.n nVar;
        boolean z3;
        float f2;
        Function0 function16;
        Function2 function17;
        Function2 function18;
        Function2 function19;
        Function1 function20;
        Function2 function21;
        Function0 function22;
        TextStyleV2 textStyleV2;
        androidx.compose.ui.n nVar2;
        float f3;
        float f4;
        String str;
        String str2;
        boolean z4;
        String str3;
        RigBaseSlaIcon rigBaseSlaIcon;
        int i4;
        in.swiggy.android.dls.icon.compose.b bVar3;
        IconColor iconColor;
        androidx.compose.ui.n nVar3;
        in.swiggy.android.widget.rig.compose.kit.e eVar;
        boolean z5;
        String str4;
        androidx.compose.ui.n nVar4;
        boolean z6;
        Unit unit;
        boolean z7;
        in.swiggy.android.widget.rig.compose.kit.h hVar2;
        boolean z8;
        in.swiggy.android.widget.rig.compose.kit.i iVar;
        float f5;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1250196703);
        int i5 = i2 | (i0Var2.g(cVar) ? 4 : 2) | (i0Var2.i(function0) ? 32 : 16) | (i0Var2.i(function1) ? 256 : 128);
        if (i0Var2.Z(i5 & 1, (i5 & 147) != 146)) {
            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            String str5 = cVar.f77655l;
            in.swiggy.android.widget.rig.compose.kit.h hVar3 = cVar.f77653j;
            float f6 = str5 == null ? 16.0f : 8.0f;
            androidx.compose.ui.n nVar5 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar5, 1.0f), "restaurant_details");
            Object objU2 = i0Var2.U();
            androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
            if (objU2 == w0Var3) {
                objU2 = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU2;
            boolean zI = ((i5 & 112) == 32) | i0Var2.i(view);
            Object objU3 = i0Var2.U();
            if (zI || objU3 == w0Var3) {
                objU3 = new in.swiggy.address.formV2.ui.buildingPhoto.f(26, view, function0);
                i0Var2.t0(objU3);
            }
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.i(qVarJ, lVar, null, false, null, null, (Function0) objU3, 28), 16.0f, 20.0f, 24.0f, f6);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function23 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function23);
            } else {
                i0Var2.w0();
            }
            Function2 function24 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function24);
            Function2 function25 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function25);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function26 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function26);
            Function1 function27 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function27);
            Function2 function28 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function28);
            androidx.compose.ui.f fVar4 = androidx.compose.ui.b.f6888k;
            androidx.compose.ui.q qVarE = n2.e(nVar5, 1.0f);
            androidx.compose.foundation.layout.f fVar5 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar5, fVar4, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarE);
            i0Var2.n0();
            if (i0Var2.S) {
                function2 = function23;
                i0Var2.l(function2);
            } else {
                function2 = function23;
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function24);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function25);
            androidx.activity.a.u(iHashCode2, i0Var2, function26, i0Var2, function27);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function28);
            if (cVar.f77646c) {
                i0Var2.j0(-887463263);
                fVar = fVar5;
                function3 = function25;
                function5 = function26;
                function6 = function28;
                hVar = hVar3;
                function4 = function27;
                z = false;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.ad_label_20dp, i0Var2, 0), null, n2.o(androidx.compose.foundation.layout.k.o(nVar5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3.0f, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), 18.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 440, 120);
                i0Var2 = i0Var2;
            } else {
                function3 = function25;
                function4 = function27;
                function5 = function26;
                function6 = function28;
                hVar = hVar3;
                fVar = fVar5;
                z = false;
                i0Var2.j0(-898076857);
            }
            i0Var2.s(z);
            androidx.compose.ui.q qVarA = j2.a(nVar5, 1.0f);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, z);
            int iHashCode3 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarA);
            i0Var2.n0();
            if (i0Var2.S) {
                function7 = function2;
                i0Var2.l(function7);
            } else {
                function7 = function2;
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function24);
            Function2 function29 = function3;
            androidx.compose.runtime.j.r(i0Var2, kVarM3, function29);
            Function2 function30 = function5;
            Function1 function31 = function4;
            androidx.activity.a.u(iHashCode3, i0Var2, function30, i0Var2, function31);
            Function2 function32 = function6;
            androidx.compose.runtime.j.r(i0Var2, qVarD3, function32);
            String str6 = cVar.f77645a;
            TextStyleV2 textStyleV3 = TextStyleV2.HEADER2_NEUTRAL_BLACK;
            TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            androidx.compose.ui.q qVarE2 = n2.e(nVar5, 1.0f);
            boolean z9 = (i5 & 14) == 4;
            Object objU4 = i0Var2.U();
            if (z9) {
                w0Var = r26;
            } else {
                w0Var = w0Var3;
                if (objU4 != w0Var) {
                    w0Var2 = w0Var;
                }
                androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarE2, false, (Function1) objU4);
                androidx.compose.runtime.i0 i0Var3 = i0Var2;
                function8 = function7;
                androidx.compose.runtime.w0 w0Var4 = w0Var2;
                com.facebook.internal.x.g(str6, textStyleV3, textColor, qVarB, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8096);
                i0Var = i0Var3;
                i0Var.s(true);
                bVar = cVar.n;
                if (bVar == null) {
                    i0Var.j0(-886313257);
                    i0Var.s(false);
                    function11 = function8;
                    nVar = nVar5;
                    fVar2 = fVar4;
                    fVar3 = fVar;
                    function14 = function24;
                    function15 = function29;
                    function12 = function30;
                    function10 = function31;
                    function13 = function32;
                    i3 = 48;
                } else {
                    i0Var.j0(-886313256);
                    androidx.compose.ui.q qVarH = n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1, androidx.compose.foundation.layout.k.o(nVar5, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14));
                    if ((i5 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objU = i0Var.U();
                    if (z2 || objU == w0Var4) {
                        objU = new f(function1, 1);
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(qVarH, false, null, null, null, (Function0) objU, 15);
                    fVar2 = r30;
                    androidx.compose.foundation.layout.f fVar6 = fVar;
                    i2 i2VarA2 = g2.a(fVar6, fVar2, i0Var, 48);
                    int iHashCode4 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                    androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarK);
                    i0Var.n0();
                    if (i0Var.S) {
                        function9 = function8;
                        i0Var.l(function9);
                    } else {
                        function9 = function8;
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, i2VarA2, function24);
                    androidx.compose.runtime.j.r(i0Var, kVarM4, function29);
                    androidx.activity.a.u(iHashCode4, i0Var, function30, i0Var, function31);
                    androidx.compose.runtime.j.r(i0Var, qVarD4, function32);
                    function10 = function31;
                    function11 = function9;
                    function12 = function30;
                    function13 = function32;
                    i3 = 48;
                    fVar3 = fVar6;
                    function14 = function24;
                    function15 = function29;
                    com.facebook.internal.x.g(bVar.f77638a, bVar.b, bVar.f77639c, null, 1, null, 0, false, null, false, null, null, null, i0Var, 24576, 0, 8168);
                    i0Var = i0Var;
                    bVar2 = androidx.transition.h.f12101d;
                    if (bVar2 == null) {
                        bVar2 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp);
                        androidx.transition.h.f12101d = bVar2;
                    }
                    nVar = nVar5;
                    in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, null, n2.o(androidx.compose.foundation.layout.k.o(nVar, bVar.f77641e, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 12.0f), bVar.f77640d, false, i0Var, 48, 16);
                    i0Var.s(true);
                    i0Var.s(false);
                }
                if (cVar.o) {
                    i0Var.j0(-884892836);
                    IconColor iconColor2 = IconColor.TEXT_COLOR_MED_EMPHASIS;
                    androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    in.swiggy.android.widget.grid.rxcards.view.di.b.a(f77887a, null, n2.o(n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -3.75f, 1, qVarO), 20.0f), iconColor2, false, i0Var, 3120, 16);
                    z3 = false;
                } else {
                    z3 = false;
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    i0Var.j0(-898076857);
                }
                i0Var.s(z3);
                i0Var.s(true);
                androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                i2 i2VarA3 = g2.a(fVar3, fVar2, i0Var, i3);
                int iHashCode5 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarO2);
                i0Var.n0();
                if (i0Var.S) {
                    function16 = function11;
                    i0Var.l(function16);
                } else {
                    function16 = function11;
                    i0Var.w0();
                }
                function17 = function14;
                androidx.compose.runtime.j.r(i0Var, i2VarA3, function17);
                function18 = function15;
                androidx.compose.runtime.j.r(i0Var, kVarM5, function18);
                function19 = function12;
                function20 = function10;
                androidx.activity.a.u(iHashCode5, i0Var, function19, i0Var, function20);
                function21 = function13;
                androidx.compose.runtime.j.r(i0Var, qVarD5, function21);
                f(cVar.q, cVar.f77648e, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), i0Var, 384);
                String str7 = cVar.f77648e;
                function22 = function16;
                textStyleV2 = TextStyleV2.BODY1_NEUTRAL_BOLD;
                nVar2 = nVar;
                f3 = 1.0f;
                androidx.compose.runtime.i0 i0Var4 = i0Var;
                f4 = f2;
                com.facebook.internal.x.g(str7, textStyleV2, textColor, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, null, 0, false, null, false, null, null, null, i0Var4, 3504, 0, 8176);
                i0Var2 = i0Var4;
                str = cVar.f77649f;
                if (str == null) {
                    i0Var2.j0(-505333879);
                    z4 = false;
                    i0Var2.s(false);
                    str2 = " • ";
                } else {
                    i0Var2.j0(-505333878);
                    f3 = 1.0f;
                    str2 = " • ";
                    com.facebook.internal.x.g(" • ".concat(str), textStyleV2, TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, null, 0, false, null, false, null, null, null, i0Var2, 3504, 0, 8176);
                    i0Var2 = i0Var2;
                    z4 = false;
                    i0Var2.s(false);
                }
                str3 = cVar.f77650g;
                if (str3 == null) {
                    i0Var2.j0(-505008410);
                } else {
                    i0Var2.j0(-505008409);
                    String strConcat = str2.concat(str3);
                    TextColor textColor2 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                    androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    if (1.0f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        androidx.compose.foundation.layout.internal.a.a("invalid weight; must be greater than zero");
                    }
                    androidx.compose.runtime.i0 i0Var5 = i0Var2;
                    com.facebook.internal.x.g(strConcat, textStyleV2, textColor2, qVarO3.then(new r1(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, false)), 1, null, 2, false, null, false, null, null, null, i0Var5, 1597872, 0, 8096);
                    i0Var2 = i0Var5;
                    z4 = false;
                }
                i0Var2.s(z4);
                rigBaseSlaIcon = cVar.f77651h;
                if (rigBaseSlaIcon == null) {
                    i0Var2.j0(-504518207);
                    i0Var2.s(z4);
                    nVar3 = nVar2;
                } else {
                    i0Var2.j0(-504518206);
                    i4 = p.f77884a[rigBaseSlaIcon.ordinal()];
                    if (i4 != 1) {
                        bVar3 = com.google.android.gms.ads.y.b;
                        if (bVar3 == null) {
                            bVar3 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_bolt_16dp);
                            com.google.android.gms.ads.y.b = bVar3;
                        }
                    } else {
                        if (i4 == 2) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        bVar3 = androidx.camera.core.impl.utils.executor.i.f1566d;
                        if (bVar3 == null) {
                            bVar3 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_one_blck_express_16dp);
                            androidx.camera.core.impl.utils.executor.i.f1566d = bVar3;
                        }
                    }
                    if (rigBaseSlaIcon == RigBaseSlaIcon.ONE_BLACK_EXPRESS) {
                        iconColor = IconColor.COLOR_SECONDARY_ONE_BLCK;
                    } else {
                        iconColor = IconColor.TEXT_COLOR_HIGH_EMPHASIS;
                    }
                    nVar3 = nVar2;
                    in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar3, null, n2.o(androidx.compose.foundation.layout.k.o(nVar3, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 16.0f), iconColor, false, i0Var2, 432, 16);
                    z4 = false;
                    i0Var2.s(false);
                }
                i0Var2.s(true);
                eVar = cVar.f77652i;
                if (eVar == null) {
                    i0Var2.j0(1588219386);
                    i0Var2.s(z4);
                    z5 = z4;
                } else {
                    i0Var2.j0(1588219387);
                    String str8 = eVar.f77680a;
                    in.swiggy.android.dls.imageloading.a aVar = eVar.b;
                    String str9 = eVar.f77681c;
                    androidx.compose.ui.q qVarS = n2.s(n2.g(androidx.compose.foundation.layout.k.o(nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 24.0f), 72.0f);
                    i0Var2.j0(1866375751);
                    in.swiggy.android.dls.compose.theme.b0 b0Var = (in.swiggy.android.dls.compose.theme.b0) i0Var2.k(in.swiggy.android.dls.compose.theme.c0.f44682a);
                    i0Var2.s(false);
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(b0Var.f44669a, i0Var2, 0);
                    androidx.compose.runtime.i0 i0Var6 = i0Var2;
                    z5 = false;
                    in.swiggy.android.dls.compose.imagecard.g.b(str8, aVar, qVarS, cVarA0, str9, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var6, 4480, 16352);
                    i0Var2 = i0Var6;
                    i0Var2.s(false);
                }
                str4 = cVar.f77655l;
                if (str4 == null) {
                    i0Var2.j0(1588716192);
                    i0Var2.s(z5);
                    unit = null;
                    nVar4 = nVar3;
                    z6 = false;
                } else {
                    i0Var2.j0(1588716193);
                    androidx.compose.ui.n nVar6 = nVar3;
                    nVar4 = nVar6;
                    androidx.compose.runtime.i0 i0Var7 = i0Var2;
                    com.facebook.internal.x.g(str4, TextStyleV2.BODY3_NEUTRAL_MEDIUM, cVar.f77656m, androidx.compose.foundation.layout.k.o(nVar6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 2, null, 0, false, null, false, null, null, null, i0Var7, 27696, 0, 8160);
                    i0Var2 = i0Var7;
                    z6 = false;
                    i0Var2.s(false);
                    unit = Unit.f87273a;
                }
                if (unit == null) {
                    i0Var2.j0(-364382820);
                    androidx.compose.ui.q qVarE3 = n2.e(nVar4, 1.0f);
                    androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, z6);
                    int iHashCode6 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM6 = i0Var2.m();
                    androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var2, qVarE3);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function22);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, z0VarD2, function17);
                    androidx.compose.runtime.j.r(i0Var2, kVarM6, function18);
                    androidx.activity.a.u(iHashCode6, i0Var2, function19, i0Var2, function20);
                    androidx.compose.runtime.j.r(i0Var2, qVarD6, function21);
                    hVar2 = hVar;
                    if (hVar2 == null) {
                        i0Var2.j0(-1268461782);
                        z8 = false;
                    } else {
                        z8 = false;
                        i0Var2.j0(-1268461781);
                        e(hVar2, i0Var2, 0);
                    }
                    i0Var2.s(z8);
                    iVar = cVar.f77654k;
                    if (iVar == null) {
                        i0Var2.j0(-1268337317);
                    } else {
                        i0Var2.j0(-1268337316);
                        if (hVar2 == null) {
                            f5 = f4;
                        } else if (hVar2.b == RigBaseOfferKind.SOS) {
                            f5 = 6.0f;
                        } else {
                            f5 = 4.0f;
                        }
                        z8 = false;
                        h(iVar, androidx.compose.foundation.layout.k.o(nVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var2, 0);
                    }
                    i0Var2.s(z8);
                    z7 = true;
                    i0Var2.s(true);
                    i0Var2.s(z8);
                } else {
                    z7 = true;
                    i0Var2.j0(-364393205);
                    i0Var2.s(z6);
                }
                i0Var2.s(z7);
            }
            w0Var2 = w0Var;
            objU4 = new h(cVar, 2);
            i0Var2.t0(objU4);
            androidx.compose.ui.q qVarB2 = androidx.compose.ui.semantics.r.b(qVarE2, false, (Function1) objU4);
            androidx.compose.runtime.i0 i0Var8 = i0Var2;
            function8 = function7;
            androidx.compose.runtime.w0 w0Var5 = w0Var2;
            com.facebook.internal.x.g(str6, textStyleV3, textColor, qVarB2, 1, null, 2, false, null, false, null, null, null, i0Var8, 1597872, 0, 8096);
            i0Var = i0Var8;
            i0Var.s(true);
            bVar = cVar.n;
            if (bVar == null) {
                i0Var.j0(-886313257);
                i0Var.s(false);
                function11 = function8;
                nVar = nVar5;
                fVar2 = fVar4;
                fVar3 = fVar;
                function14 = function24;
                function15 = function29;
                function12 = function30;
                function10 = function31;
                function13 = function32;
                i3 = 48;
            } else {
                i0Var.j0(-886313256);
                androidx.compose.ui.q qVarH2 = n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1, androidx.compose.foundation.layout.k.o(nVar5, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14));
                if ((i5 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objU = i0Var.U();
                if (z2) {
                    objU = new f(function1, 1);
                    i0Var.t0(objU);
                } else {
                    objU = new f(function1, 1);
                    i0Var.t0(objU);
                }
                androidx.compose.ui.q qVarK2 = androidx.compose.foundation.p.k(qVarH2, false, null, null, null, (Function0) objU, 15);
                fVar2 = r30;
                androidx.compose.foundation.layout.f fVar7 = fVar;
                i2 i2VarA4 = g2.a(fVar7, fVar2, i0Var, 48);
                int iHashCode7 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM7 = i0Var.m();
                androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var, qVarK2);
                i0Var.n0();
                if (i0Var.S) {
                    function9 = function8;
                    i0Var.l(function9);
                } else {
                    function9 = function8;
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA4, function24);
                androidx.compose.runtime.j.r(i0Var, kVarM7, function29);
                androidx.activity.a.u(iHashCode7, i0Var, function30, i0Var, function31);
                androidx.compose.runtime.j.r(i0Var, qVarD7, function32);
                function10 = function31;
                function11 = function9;
                function12 = function30;
                function13 = function32;
                i3 = 48;
                fVar3 = fVar7;
                function14 = function24;
                function15 = function29;
                com.facebook.internal.x.g(bVar.f77638a, bVar.b, bVar.f77639c, null, 1, null, 0, false, null, false, null, null, null, i0Var, 24576, 0, 8168);
                i0Var = i0Var;
                bVar2 = androidx.transition.h.f12101d;
                if (bVar2 == null) {
                    bVar2 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp);
                    androidx.transition.h.f12101d = bVar2;
                }
                nVar = nVar5;
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, null, n2.o(androidx.compose.foundation.layout.k.o(nVar, bVar.f77641e, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 12.0f), bVar.f77640d, false, i0Var, 48, 16);
                i0Var.s(true);
                i0Var.s(false);
            }
            if (cVar.o) {
                i0Var.j0(-884892836);
                IconColor iconColor3 = IconColor.TEXT_COLOR_MED_EMPHASIS;
                androidx.compose.ui.q qVarO4 = androidx.compose.foundation.layout.k.o(nVar, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(f77887a, null, n2.o(n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -3.75f, 1, qVarO4), 20.0f), iconColor3, false, i0Var, 3120, 16);
                z3 = false;
            } else {
                z3 = false;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                i0Var.j0(-898076857);
            }
            i0Var.s(z3);
            i0Var.s(true);
            androidx.compose.ui.q qVarO5 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            i2 i2VarA5 = g2.a(fVar3, fVar2, i0Var, i3);
            int iHashCode8 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM8 = i0Var.m();
            androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(i0Var, qVarO5);
            i0Var.n0();
            if (i0Var.S) {
                function16 = function11;
                i0Var.l(function16);
            } else {
                function16 = function11;
                i0Var.w0();
            }
            function17 = function14;
            androidx.compose.runtime.j.r(i0Var, i2VarA5, function17);
            function18 = function15;
            androidx.compose.runtime.j.r(i0Var, kVarM8, function18);
            function19 = function12;
            function20 = function10;
            androidx.activity.a.u(iHashCode8, i0Var, function19, i0Var, function20);
            function21 = function13;
            androidx.compose.runtime.j.r(i0Var, qVarD8, function21);
            f(cVar.q, cVar.f77648e, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), i0Var, 384);
            String str10 = cVar.f77648e;
            function22 = function16;
            textStyleV2 = TextStyleV2.BODY1_NEUTRAL_BOLD;
            nVar2 = nVar;
            f3 = 1.0f;
            androidx.compose.runtime.i0 i0Var9 = i0Var;
            f4 = f2;
            com.facebook.internal.x.g(str10, textStyleV2, textColor, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, null, 0, false, null, false, null, null, null, i0Var9, 3504, 0, 8176);
            i0Var2 = i0Var9;
            str = cVar.f77649f;
            if (str == null) {
                i0Var2.j0(-505333879);
                z4 = false;
                i0Var2.s(false);
                str2 = " • ";
            } else {
                i0Var2.j0(-505333878);
                f3 = 1.0f;
                str2 = " • ";
                com.facebook.internal.x.g(" • ".concat(str), textStyleV2, TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, null, 0, false, null, false, null, null, null, i0Var2, 3504, 0, 8176);
                i0Var2 = i0Var2;
                z4 = false;
                i0Var2.s(false);
            }
            str3 = cVar.f77650g;
            if (str3 == null) {
                i0Var2.j0(-505008410);
            } else {
                i0Var2.j0(-505008409);
                String strConcat2 = str2.concat(str3);
                TextColor textColor3 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                androidx.compose.ui.q qVarO6 = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                if (1.0f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    androidx.compose.foundation.layout.internal.a.a("invalid weight; must be greater than zero");
                }
                androidx.compose.runtime.i0 i0Var10 = i0Var2;
                com.facebook.internal.x.g(strConcat2, textStyleV2, textColor3, qVarO6.then(new r1(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, false)), 1, null, 2, false, null, false, null, null, null, i0Var10, 1597872, 0, 8096);
                i0Var2 = i0Var10;
                z4 = false;
            }
            i0Var2.s(z4);
            rigBaseSlaIcon = cVar.f77651h;
            if (rigBaseSlaIcon == null) {
                i0Var2.j0(-504518207);
                i0Var2.s(z4);
                nVar3 = nVar2;
            } else {
                i0Var2.j0(-504518206);
                i4 = p.f77884a[rigBaseSlaIcon.ordinal()];
                if (i4 != 1) {
                    bVar3 = com.google.android.gms.ads.y.b;
                    if (bVar3 == null) {
                        bVar3 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_bolt_16dp);
                        com.google.android.gms.ads.y.b = bVar3;
                    }
                } else {
                    if (i4 == 2) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    bVar3 = androidx.camera.core.impl.utils.executor.i.f1566d;
                    if (bVar3 == null) {
                        bVar3 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_one_blck_express_16dp);
                        androidx.camera.core.impl.utils.executor.i.f1566d = bVar3;
                    }
                }
                if (rigBaseSlaIcon == RigBaseSlaIcon.ONE_BLACK_EXPRESS) {
                    iconColor = IconColor.COLOR_SECONDARY_ONE_BLCK;
                } else {
                    iconColor = IconColor.TEXT_COLOR_HIGH_EMPHASIS;
                }
                nVar3 = nVar2;
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar3, null, n2.o(androidx.compose.foundation.layout.k.o(nVar3, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 16.0f), iconColor, false, i0Var2, 432, 16);
                z4 = false;
                i0Var2.s(false);
            }
            i0Var2.s(true);
            eVar = cVar.f77652i;
            if (eVar == null) {
                i0Var2.j0(1588219386);
                i0Var2.s(z4);
                z5 = z4;
            } else {
                i0Var2.j0(1588219387);
                String str11 = eVar.f77680a;
                in.swiggy.android.dls.imageloading.a aVar2 = eVar.b;
                String str12 = eVar.f77681c;
                androidx.compose.ui.q qVarS2 = n2.s(n2.g(androidx.compose.foundation.layout.k.o(nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 24.0f), 72.0f);
                i0Var2.j0(1866375751);
                in.swiggy.android.dls.compose.theme.b0 b0Var2 = (in.swiggy.android.dls.compose.theme.b0) i0Var2.k(in.swiggy.android.dls.compose.theme.c0.f44682a);
                i0Var2.s(false);
                androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(b0Var2.f44669a, i0Var2, 0);
                androidx.compose.runtime.i0 i0Var11 = i0Var2;
                z5 = false;
                in.swiggy.android.dls.compose.imagecard.g.b(str11, aVar2, qVarS2, cVarA1, str12, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var11, 4480, 16352);
                i0Var2 = i0Var11;
                i0Var2.s(false);
            }
            str4 = cVar.f77655l;
            if (str4 == null) {
                i0Var2.j0(1588716192);
                i0Var2.s(z5);
                unit = null;
                nVar4 = nVar3;
                z6 = false;
            } else {
                i0Var2.j0(1588716193);
                androidx.compose.ui.n nVar7 = nVar3;
                nVar4 = nVar7;
                androidx.compose.runtime.i0 i0Var12 = i0Var2;
                com.facebook.internal.x.g(str4, TextStyleV2.BODY3_NEUTRAL_MEDIUM, cVar.f77656m, androidx.compose.foundation.layout.k.o(nVar7, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 2, null, 0, false, null, false, null, null, null, i0Var12, 27696, 0, 8160);
                i0Var2 = i0Var12;
                z6 = false;
                i0Var2.s(false);
                unit = Unit.f87273a;
            }
            if (unit == null) {
                i0Var2.j0(-364382820);
                androidx.compose.ui.q qVarE4 = n2.e(nVar4, 1.0f);
                androidx.compose.ui.layout.z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar, z6);
                int iHashCode9 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM9 = i0Var2.m();
                androidx.compose.ui.q qVarD9 = androidx.compose.ui.j.d(i0Var2, qVarE4);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function22);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD3, function17);
                androidx.compose.runtime.j.r(i0Var2, kVarM9, function18);
                androidx.activity.a.u(iHashCode9, i0Var2, function19, i0Var2, function20);
                androidx.compose.runtime.j.r(i0Var2, qVarD9, function21);
                hVar2 = hVar;
                if (hVar2 == null) {
                    i0Var2.j0(-1268461782);
                    z8 = false;
                } else {
                    z8 = false;
                    i0Var2.j0(-1268461781);
                    e(hVar2, i0Var2, 0);
                }
                i0Var2.s(z8);
                iVar = cVar.f77654k;
                if (iVar == null) {
                    i0Var2.j0(-1268337317);
                } else {
                    i0Var2.j0(-1268337316);
                    if (hVar2 == null) {
                        f5 = f4;
                    } else if (hVar2.b == RigBaseOfferKind.SOS) {
                        f5 = 6.0f;
                    } else {
                        f5 = 4.0f;
                    }
                    z8 = false;
                    h(iVar, androidx.compose.foundation.layout.k.o(nVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var2, 0);
                }
                i0Var2.s(z8);
                z7 = true;
                i0Var2.s(true);
                i0Var2.s(z8);
            } else {
                z7 = true;
                i0Var2.j0(-364393205);
                i0Var2.s(z6);
            }
            i0Var2.s(z7);
        } else {
            i0Var2.c0();
        }
        y1 y1VarW = i0Var2.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.page.section.navigator.compose.c(cVar, function0, function1, i2, 10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13 */
    public static final void e(in.swiggy.android.widget.rig.compose.kit.h hVar, androidx.compose.runtime.m mVar, int i2) {
        ?? r1;
        androidx.compose.runtime.i0 i0Var;
        RigBaseOfferKind rigBaseOfferKind;
        boolean z;
        androidx.compose.ui.n nVar;
        int i3;
        androidx.compose.runtime.i0 i0Var2;
        boolean z2;
        androidx.compose.runtime.i0 i0Var3;
        in.swiggy.android.widget.rig.compose.kit.h hVar2 = hVar;
        androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar;
        i0Var4.l0(2011497077);
        int i4 = i2 | (i0Var4.g(hVar2) ? 4 : 2);
        if (i0Var4.Z(i4 & 1, (i4 & 3) != 2)) {
            in.swiggy.android.widget.rig.compose.kit.e eVar = hVar2.f77705c;
            RigBaseOfferKind rigBaseOfferKind2 = hVar2.b;
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
            RigBaseOfferKind rigBaseOfferKind3 = RigBaseOfferKind.SOS;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, rigBaseOfferKind2 == rigBaseOfferKind3 ? 6.0f : 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var4, 48);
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
            if (rigBaseOfferKind2 != rigBaseOfferKind3 || eVar == null) {
                rigBaseOfferKind = rigBaseOfferKind2;
                z = false;
                nVar = nVar2;
                i0Var4.j0(-1684502394);
                switch (p.f77885c[rigBaseOfferKind.ordinal()]) {
                    case 1:
                        i3 = in.swiggy.dls.componentkit.f.dls_ck_flash_deal;
                        break;
                    case 2:
                        i3 = in.swiggy.dls.componentkit.f.dls_ck_ic_cashback_rupee_symbol_new;
                        break;
                    case 3:
                        i3 = in.swiggy.dls.componentkit.f.dls_ck_ic_free_del_scooter;
                        break;
                    case 4:
                    case 5:
                    case 6:
                        i3 = in.swiggy.dls.componentkit.f.dls_ck_offers_icon;
                        break;
                    default:
                        androidx.work.impl.model.p.j();
                        return;
                }
                i0Var2 = i0Var4;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i3, i0Var4, 0), null, n2.o(nVar, 15.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 440, 120);
                i0Var2.s(false);
            } else {
                i0Var4.j0(-1684854151);
                nVar = nVar2;
                rigBaseOfferKind = rigBaseOfferKind2;
                z = false;
                in.swiggy.android.dls.compose.imagecard.g.b(eVar.f77680a, eVar.b, n2.o(nVar2, 20.0f), com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_offers_icon, i0Var4, 0), eVar.f77681c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var4, 4480, 16352);
                i0Var4.s(false);
                i0Var2 = i0Var4;
            }
            RigBaseOfferKind rigBaseOfferKind4 = rigBaseOfferKind;
            androidx.compose.ui.n nVar3 = nVar;
            androidx.compose.runtime.i0 i0Var5 = i0Var2;
            hVar2 = hVar;
            com.facebook.internal.x.g(hVar.f77704a, rigBaseOfferKind4 == rigBaseOfferKind3 ? TextStyleV2.BODY2_NEUTRAL_MEDIUM : TextStyleV2.BODY3_NEUTRAL_MEDIUM, rigBaseOfferKind4 == rigBaseOfferKind3 ? TextColor.TEXT_COLOR_MED_EMPHASIS : TextColor.TEXT_COLOR_LOW_EMPHASIS, androidx.appcompat.widget.a1.h(1.0f, androidx.compose.foundation.layout.k.o(nVar3, rigBaseOfferKind4 == rigBaseOfferKind3 ? 8.0f : 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), z), 1, null, 2, false, null, false, null, null, null, i0Var5, 1597440, 0, 8096);
            if (rigBaseOfferKind4 == RigBaseOfferKind.POCKET_HERO) {
                i0Var5.j0(-1683340731);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.pocket_hero_black, i0Var5, 0), null, n2.g(n2.s(androidx.compose.foundation.layout.k.o(nVar3, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 70.0f), 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var5, 440, 120);
                i0Var3 = i0Var5;
                z2 = false;
            } else {
                androidx.compose.runtime.i0 i0Var6 = i0Var5;
                z2 = false;
                i0Var6.j0(-1710366903);
                i0Var3 = i0Var6;
            }
            i0Var3.s(z2);
            i0Var3.s(true);
            r1 = z2;
            i0Var = i0Var3;
        } else {
            r1 = 0;
            androidx.compose.runtime.i0 i0Var7 = i0Var4;
            i0Var7.c0();
            i0Var = i0Var7;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new i(hVar2, i2, r1);
        }
    }

    public static final void f(in.swiggy.android.widget.rig.compose.kit.l lVar, String str, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        TextColor textColor;
        long jK;
        TextColor textColor2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1052996334);
        int i3 = i2 | (i0Var.g(lVar) ? 4 : 2) | (i0Var.g(str) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            RatingAssetBracket ratingAssetBracket = lVar.b;
            float f2 = lVar.f77745d;
            RatingAssetBracket ratingAssetBracket2 = lVar.f77743a;
            int[] iArr = p.b;
            int i4 = iArr[ratingAssetBracket.ordinal()];
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (i4 == 1) {
                i0Var.j0(627614081);
                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h);
                float fN0 = dVar.n0((int) Math.floor(dVar.v0(f2)));
                long jD = in.swiggy.android.instamart_widgets.di.b.D(ratingAssetBracket2, i0Var);
                androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
                androidx.compose.ui.q qVarO = n2.o(qVar, fN0);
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
                androidx.compose.ui.q qVarB = androidx.compose.foundation.layout.w.f3660a.b(nVar);
                boolean zF = i0Var.f(jD);
                Object objU = i0Var.U();
                if (zF || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.widget.grid.open.item.v4.compose.o(jD, 12);
                    i0Var.t0(objU);
                }
                f2.c(qVarB, (Function1) objU, i0Var, 0);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.instamart_widgets.di.b.H(ratingAssetBracket2), i0Var, 0), null, n1.g(n2.g(n2.s(nVar, 0.6388889f * fN0), 0.5555556f * fN0), -(fN0 / 36.0f), -(fN0 / 18.0f)), null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0Var.s(true);
                i0Var.s(false);
            } else if (i4 != 2) {
                i0Var.j0(629783988);
                boolean z = lVar.f77744c == ConfigurableRatingType.PARTIAL_FILLED;
                int i5 = iArr[ratingAssetBracket.ordinal()];
                if (i5 == 2 || i5 == 3) {
                    i0Var.j0(2041289472);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jK = wVar.k();
                    i0Var.s(false);
                } else if (i5 != 4) {
                    i0Var.j0(2041292871);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jK = wVar2.M1();
                    i0Var.s(false);
                } else {
                    i0Var.j0(2041291367);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jK = wVar3.D0();
                    i0Var.s(false);
                }
                androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
                androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(qVar, androidx.compose.foundation.shape.g.b(4.0f));
                if (z) {
                    jK = androidx.compose.ui.graphics.a0.c(0.1f, jK, 14);
                }
                androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.d(qVarA, jK, androidx.compose.ui.graphics.i0.b), 8.0f, 3.0f);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarL);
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
                TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                if (z) {
                    switch (iArr[ratingAssetBracket.ordinal()]) {
                        case 1:
                        case 2:
                        case 3:
                        case 5:
                            textColor2 = TextColor.COLOR_POSITIVE;
                            break;
                        case 4:
                            textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                            break;
                        case 6:
                            textColor2 = TextColor.COLOR_PRIMARY;
                            break;
                        default:
                            androidx.work.impl.model.p.j();
                            return;
                    }
                } else {
                    textColor2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                }
                com.facebook.internal.x.g("★", textStyleV2, textColor2, null, 0, null, 0, false, null, false, null, null, null, i0Var, 54, 0, 8184);
                com.facebook.internal.x.g(str, textStyleV2, z ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS : TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, androidx.compose.foundation.layout.k.o(nVar, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 0, null, 0, false, null, false, null, null, null, i0Var, ((i3 >> 3) & 14) | 3120, 0, 8176);
                i0Var = i0Var;
                i0Var.s(true);
                i0Var.s(false);
            } else {
                i0Var.j0(629456256);
                TextStyleV2 textStyleV3 = TextStyleV2.BODY3_NEUTRAL_BOLD;
                switch (iArr[ratingAssetBracket2.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 5:
                        textColor = TextColor.COLOR_POSITIVE;
                        break;
                    case 4:
                        textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                        break;
                    case 6:
                        textColor = TextColor.COLOR_PRIMARY;
                        break;
                    default:
                        androidx.work.impl.model.p.j();
                        return;
                }
                com.facebook.internal.x.g("★", textStyleV3, textColor, n2.o(qVar, f2), 0, null, 0, false, null, false, null, null, null, i0Var, 54, 0, 8176);
                i0Var = i0Var;
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.page.section.navigator.compose.c(lVar, str, qVar, i2, 11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v9 */
    public static final void g(in.swiggy.android.widget.rig.compose.kit.m mVar, Function1 function1, androidx.compose.ui.q qVar, in.swiggy.android.widget.compose.kit.k0 k0Var, Function0 function0, androidx.compose.runtime.m mVar2, int i2) {
        int i3;
        Function1 function2;
        in.swiggy.android.widget.rig.compose.kit.m mVar3;
        int i4;
        ?? r12;
        boolean z;
        boolean z2;
        in.swiggy.android.widget.compose.kit.k0 k0Var2 = k0Var;
        Function0 function3 = function0;
        mVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar2;
        i0Var.l0(-701376081);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(mVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function1) ? 32 : 16;
        }
        androidx.compose.ui.q qVar2 = qVar;
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(k0Var2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function3) ? 16384 : 8192;
        }
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
            }
            i0Var.t();
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(24.0f);
            boolean z3 = mVar.f77753f;
            in.swiggy.android.widget.rig.compose.kit.c cVar = mVar.f77751d;
            if (z3) {
                i0Var.j0(321415899);
                i0Var.s(false);
                i4 = 0;
            } else {
                i0Var.j0(321452696);
                i0Var.j0(468356887);
                z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                long jM1 = wVar.m1();
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                i4 = 0;
                androidx.compose.ui.q qVarD = androidx.compose.ui.draw.n.d(qVar2, 6.0f, fVarB, false, jM1, wVar2.X1());
                i0Var.s(false);
                qVar2 = qVarD;
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "info_container");
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, i4);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            int i5 = i3;
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            Function2 function5 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function7 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function7);
            Function1 function8 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function9);
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(in.swiggy.android.widget.compose.kit.e.j(n2.e(qVar2, 1.0f), "rig_layout"), fVarB);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarD3 = androidx.compose.foundation.p.d(qVarA, wVar3.Q1(), androidx.compose.ui.graphics.i0.b);
            int i6 = i5 & 14;
            boolean z4 = i6 == 4;
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z4 || objU == w0Var) {
                r12 = 0;
                objU = new h(mVar, 0 == true ? 1 : 0);
                i0Var.t0(objU);
            } else {
                r12 = 0;
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarD3, r12, (Function1) objU);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, r12);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarB);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function6);
            androidx.activity.a.u(iHashCode2, i0Var, function7, i0Var, function8);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function9);
            in.swiggy.android.widget.rig.compose.kit.f fVar = cVar.f77647d;
            if (fVar == null) {
                i0Var.j0(-457152034);
                z = false;
            } else {
                z = false;
                i0Var.j0(-457152033);
                b(0, i0Var, fVar.f77691a, fVar.b == RigBaseMarkerType.HIGHLY_RATED);
            }
            i0Var.s(z);
            int i7 = i5 & 112;
            boolean z5 = i7 == 32;
            Object objU2 = i0Var.U();
            if (z5 || objU2 == w0Var) {
                function2 = function1;
                objU2 = new j(0, function2);
                i0Var.t0(objU2);
            } else {
                function2 = function1;
            }
            Function0 function10 = (Function0) objU2;
            boolean z6 = i7 == 32;
            Object objU3 = i0Var.U();
            if (z6 || objU3 == w0Var) {
                z2 = true;
                objU3 = new j(1, function2);
                i0Var.t0(objU3);
            } else {
                z2 = true;
            }
            d(cVar, function10, (Function0) objU3, i0Var, 0);
            int i8 = i5 >> 6;
            int i9 = (i8 & 896) | (i8 & 112) | i6;
            mVar3 = mVar;
            k0Var2 = k0Var;
            function3 = function0;
            a(mVar3, k0Var2, function3, i0Var, i9);
            com.swiggy.gandalf.widgets.v2.h.D(nVar, 16.0f, i0Var, z2);
            com.swiggy.gandalf.widgets.v2.h.D(nVar, 24.0f, i0Var, z2);
        } else {
            function2 = function1;
            mVar3 = mVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.r1(mVar3, function2, qVar, k0Var2, function3, i2, 18);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v17 */
    public static final void h(in.swiggy.android.widget.rig.compose.kit.i iVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        ?? r2;
        RigBaseOneType rigBaseOneType;
        Function2 function2;
        Function0 function0;
        Function2 function3;
        androidx.compose.ui.n nVar;
        Unit unit;
        androidx.compose.runtime.i0 i0Var2;
        androidx.compose.runtime.i0 i0Var3;
        androidx.compose.runtime.i0 i0Var4;
        in.swiggy.android.widget.rig.compose.kit.i iVar2 = iVar;
        androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar;
        i0Var5.l0(1822904477);
        int i3 = i2 | (i0Var5.g(iVar2) ? 4 : 2) | (i0Var5.g(qVar) ? 32 : 16);
        if (i0Var5.Z(i3 & 1, (i3 & 19) != 18)) {
            RigBaseOneType rigBaseOneType2 = iVar2.b;
            RigBaseOneType rigBaseOneType3 = RigBaseOneType.ONE_BLACK;
            boolean z = rigBaseOneType2 != rigBaseOneType3;
            androidx.compose.ui.q qVarG = n2.g(n2.e(androidx.compose.foundation.layout.k.o(qVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, iVar2.f77710d, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f), 28.0f);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var5.T);
            androidx.compose.runtime.internal.k kVarM = i0Var5.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var5, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var5.n0();
            if (i0Var5.S) {
                i0Var5.l(function1);
            } else {
                i0Var5.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var5, z0VarD, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var5, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var5, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var5, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var5, qVarD, function8);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            if (z) {
                i0Var5.j0(599346513);
                r2 = 0;
                rigBaseOneType = rigBaseOneType2;
                function2 = function6;
                function0 = function1;
                function3 = function4;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(c.rig_one_gradient, i0Var5, 0), null, n2.g(n2.s(androidx.compose.foundation.layout.w.f3660a.a(nVar2, androidx.compose.ui.b.f6883f), 212.0f), 28.0f), null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var5, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            } else {
                r2 = 0;
                rigBaseOneType = rigBaseOneType2;
                function2 = function6;
                function0 = function1;
                function3 = function4;
                i0Var5.j0(581517483);
            }
            i0Var5.s(r2);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var5, 48);
            int iHashCode2 = Long.hashCode(i0Var5.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var5.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var5, k0Var);
            i0Var5.n0();
            if (i0Var5.S) {
                i0Var5.l(function0);
            } else {
                i0Var5.w0();
            }
            androidx.compose.runtime.j.r(i0Var5, i2VarA, function3);
            androidx.compose.runtime.j.r(i0Var5, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var5, function2, i0Var5, function7);
            androidx.compose.runtime.j.r(i0Var5, qVarD2, function8);
            iVar2 = iVar;
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(rigBaseOneType == rigBaseOneType3 ? in.swiggy.android.dls.i.dls_ck_one_blck_star : c.rig_one_round_logo, i0Var5, r2), null, n2.o(androidx.compose.foundation.layout.k.o(nVar2, iVar2.f77711e, iVar2.f77712f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 14.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var5, 56, 120);
            String str = iVar2.f77708a;
            if (str == null) {
                i0Var5.j0(1622794448);
                i0Var5.s(r2);
                unit = null;
                nVar = nVar2;
                i0Var2 = i0Var5;
            } else {
                i0Var5.j0(1622794449);
                nVar = nVar2;
                com.facebook.internal.x.g(str, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, j2.a(androidx.compose.foundation.layout.k.o(nVar2, iVar2.f77713g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1.0f), 1, null, 2, false, null, false, null, null, null, i0Var5, 1597872, 0, 8096);
                androidx.compose.runtime.i0 i0Var6 = i0Var5;
                i0Var6.s(r2);
                unit = Unit.f87273a;
                i0Var2 = i0Var6;
            }
            if (unit == null) {
                i0Var2.j0(1160741849);
                n1.a(i0Var2, j2.a(nVar, 1.0f));
                i0Var2.s(r2);
            } else {
                i0Var2.j0(1160726535);
                i0Var2.s(r2);
            }
            if (z) {
                i0Var2.j0(1623358401);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(rigBaseOneType == RigBaseOneType.ONE_LITE ? in.swiggy.dls.componentkit.f.icon_one_lite_horizontal_logo : in.swiggy.android.commonsui.ui.h.ic_one_on_both_b_and_w, i0Var2, r2), null, n2.g(nVar, iVar2.f77714h), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 56, 120);
                String str2 = iVar2.f77709c;
                if (str2 == null) {
                    i0Var2.j0(1623885710);
                    i0Var4 = i0Var2;
                } else {
                    i0Var2.j0(1623885711);
                    androidx.compose.runtime.i0 i0Var7 = i0Var2;
                    com.facebook.internal.x.g(str2, TextStyleV2.OVERLINE_NEUTRAL_REGULAR, TextColor.COLOR_SWIGGY_ONE, androidx.compose.foundation.layout.k.o(nVar, 2.0f, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 1, null, 0, false, null, false, null, null, null, i0Var7, 28080, 0, 8160);
                    i0Var4 = i0Var7;
                }
                i0Var4.s(r2);
                com.swiggy.gandalf.widgets.v2.h.v(nVar, 10.0f, i0Var4, r2);
                i0Var3 = i0Var4;
            } else {
                i0Var2.j0(1603841359);
                i0Var2.s(r2);
                i0Var3 = i0Var2;
            }
            i0Var3.s(true);
            i0Var3.s(true);
            i0Var = i0Var3;
        } else {
            i0Var5.c0();
            i0Var = i0Var5;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.restaurant.collection.header.compose.a(iVar2, qVar, i2, 3);
        }
    }
}
