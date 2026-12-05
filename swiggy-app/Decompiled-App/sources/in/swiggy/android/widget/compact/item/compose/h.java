package in.swiggy.android.widget.compact.item.compose;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.s0;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.foundation.text.b1;
import androidx.compose.foundation.text.d1;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.transition.o;
import com.facebook.internal.x;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.compose.screen.host.je;
import in.swiggy.android.compose.screen.host.k7;
import in.swiggy.android.compose.screen.host.sf;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.compact.item.compose.kit.CompactItemDietaryClassification;
import in.swiggy.android.widget.compact.item.compose.kit.CompactItemOfferKind;
import in.swiggy.android.widget.compact.item.compose.kit.CompactItemRatingLayout;
import in.swiggy.android.widget.compact.item.compose.kit.i;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class h {
    public static final void a(i iVar, Function1 function1, q qVar, m mVar, int i2) {
        int i3;
        q qVar2;
        i iVar2 = iVar;
        Function1 function2 = function1;
        iVar2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1951130848);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(iVar2) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function2) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) androidx.compose.foundation.interaction.e.b(lVar, i0Var).getValue()).booleanValue() ? 0.96f : 1.0f, null, "compact-item-v1-root-press", null, i0Var, 3072, 22);
            boolean zG = i0Var.g(iVar2.f69720c) | i0Var.g(iVar2.u);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                objU2 = j.p(0);
                i0Var.t0(objU2);
            }
            g1 g1Var = (g1) objU2;
            float fN0 = dVar.n0(((s2) g1Var).i());
            float fFloatValue = ((Number) y2VarB.getValue()).floatValue();
            n nVar = n.b;
            q qVarI = n2.i(((androidx.compose.ui.unit.g) kotlin.comparisons.b.e(new androidx.compose.ui.unit.g(175.0f), new androidx.compose.ui.unit.g(fN0))).f8729a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, o.I(nVar, fFloatValue));
            int i5 = i4 & 14;
            boolean zG2 = (i5 == 4) | i0Var.g(g1Var);
            Object objU3 = i0Var.U();
            if (zG2 || objU3 == w0Var) {
                objU3 = new in.swiggy.android.widget.animated.carousel.compose.factory.a(2, iVar2, g1Var);
                i0Var.t0(objU3);
            }
            q qVarG = h2.g(f0.h(qVarI, (Function1) objU3), "compact_item:" + iVar2.f69721d);
            Object objU4 = i0Var.U();
            if (objU4 == w0Var) {
                objU4 = new in.swiggy.android.viewmodels.g(8);
                i0Var.t0(objU4);
            }
            q qVarB = r.b(qVarG, false, (Function1) objU4);
            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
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
            q qVarS = n2.s(nVar, 94.0f);
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarS);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, a0VarA, function3);
            j.r(i0Var, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function6);
            j.r(i0Var, qVarD2, function7);
            iVar2 = iVar;
            function2 = function1;
            h(iVar2, lVar, function2, i0Var, i5 | 48 | ((i4 << 3) & 896));
            g(iVar2, i0Var, i5);
            i0Var.s(true);
            n1.a(i0Var, n2.s(nVar, 10.0f));
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(iVar2, function2, qVar2, i2, 1);
        }
    }

    public static final void b(i iVar, q qVar, m mVar, int i2) {
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(281150270);
        int i3 = (i2 & 6) == 0 ? (i0Var2.g(iVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.g(qVar) ? 32 : 16;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 19) != 18)) {
            String str = iVar.f69725h;
            int i4 = 0;
            for (int i5 = 0; i5 < str.length(); i5++) {
                if (Character.isDigit(str.charAt(i5))) {
                    i4++;
                }
            }
            boolean z = i4 <= 3;
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
            q qVarG = n2.g(qVar, 19.0f);
            n nVar = n.b;
            q qVarThen = qVarG.then(z ? n2.s(nVar, 35.0f) : nVar);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVarThen);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            j.r(i0Var2, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            j.r(i0Var2, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            j.r(i0Var2, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            j.q(i0Var2, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            j.r(i0Var2, qVarD, function5);
            i0Var = i0Var2;
            p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.bg_actual_price, i0Var2, 0), null, w.f3660a.b(nVar), null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            q qVarM = k.m(z ? 0.0f : 4.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarM);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, z0VarD2, function2);
            j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            j.r(i0Var, qVarD2, function5);
            k(iVar.f69725h, iVar.f69727j, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, i0Var, 28032);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(iVar, qVar, i2, 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v8 */
    public static final void c(final i iVar, final Function1 function1, q qVar, m mVar, int i2) {
        int i3;
        i0 i0Var;
        n nVar;
        q qVarI;
        Object obj;
        final View view;
        ?? r12;
        char c2;
        boolean z;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1611065635);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(iVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.g(qVar) ? 256 : 128;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            e0 e0Var = iVar.w;
            boolean z2 = iVar.v;
            final y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(e0Var, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            i0 i0Var3 = i0Var2;
            View view2 = (View) i0Var3.k(AndroidCompositionLocals_androidKt.f7936f);
            Context context = (Context) i0Var3.k(AndroidCompositionLocals_androidKt.b);
            Object objU = i0Var3.U();
            Object obj2 = l.f6605a;
            if (objU == obj2) {
                objU = androidx.camera.camera2.internal.l.e(i0Var3);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            Object objU2 = i0Var3.U();
            if (objU2 == obj2) {
                objU2 = androidx.camera.camera2.internal.l.e(i0Var3);
            }
            final androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objU2;
            Object objU3 = i0Var3.U();
            if (objU3 == obj2) {
                objU3 = androidx.camera.camera2.internal.l.e(i0Var3);
            }
            final androidx.compose.foundation.interaction.l lVar3 = (androidx.compose.foundation.interaction.l) objU3;
            h1 h1VarB = androidx.compose.foundation.interaction.e.b(lVar, i0Var3);
            h1 h1VarB2 = androidx.compose.foundation.interaction.e.b(lVar2, i0Var3);
            h1 h1VarB3 = androidx.compose.foundation.interaction.e.b(lVar3, i0Var3);
            int i4 = i3;
            y2 y2VarA = androidx.compose.animation.core.e.a(kotlin.jvm.internal.m.j(i0Var3, ((Number) y2VarCollectAsStateWithLifecycle.getValue()).intValue() == 0 ? in.swiggy.android.dls.h.add_button_v2_x_small_width : in.swiggy.android.dls.h.add_button_v2_small_width), androidx.compose.animation.core.c.i(context.getResources().getInteger(in.swiggy.android.dls.l.add_button_animation_duration), 0, null, 6), "compact-item-v1-add-button-width", i0Var3, 384, 8);
            float fJ = kotlin.jvm.internal.m.j(i0Var3, in.swiggy.android.dls.h.add_button_v2_x_small_height);
            float f2 = ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a + 8.0f;
            float fJ2 = kotlin.jvm.internal.m.j(i0Var3, in.swiggy.android.dls.h.add_button_v2_touch_target_size);
            String string = context.getString(in.swiggy.dls.componentkit.l.dls_ck_add_item_description, iVar.f69722e, "");
            string.getClass();
            final TextColor textColor = z2 ? TextColor.TEXT_COLOR_BUTTON_TERTIARY : TextColor.TEXT_COLOR_ADD_BUTTON;
            final long jE = androidx.compose.ui.text.android.k.e(textColor, i0Var3);
            boolean z3 = ((Boolean) h1VarB.getValue()).booleanValue() || ((Boolean) h1VarB2.getValue()).booleanValue() || ((Boolean) h1VarB3.getValue()).booleanValue();
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
            q qVarG = n2.g(n2.s(qVar, f2), fJ2);
            int iIntValue = ((Number) y2VarCollectAsStateWithLifecycle.getValue()).intValue();
            n nVar2 = n.b;
            if (iIntValue == 0) {
                i0Var3.j0(-1001102960);
                boolean zI = ((i4 & 112) == 32) | i0Var3.i(view2);
                Object objU4 = i0Var3.U();
                if (zI || objU4 == obj2) {
                    objU4 = new e(4, view2, function1);
                    i0Var3.t0(objU4);
                }
                qVarI = p.i(nVar2, lVar, null, false, null, null, (Function0) objU4, 28);
                nVar = nVar2;
                i0Var3.s(false);
            } else {
                nVar = nVar2;
                i0Var3.j0(-1000773585);
                i0Var3.s(false);
                qVarI = nVar;
            }
            q qVarThen = qVarG.then(qVarI);
            boolean zG = ((i4 & 112) == 32) | i0Var3.g(y2VarCollectAsStateWithLifecycle) | i0Var3.g(string) | i0Var3.i(context) | i0Var3.i(view2);
            Object objU5 = i0Var3.U();
            if (zG || objU5 == obj2) {
                obj = obj2;
                view = view2;
                r12 = 0;
                c2 = 1;
                androidx.activity.compose.c cVar = new androidx.activity.compose.c(string, (Object) context, (Object) y2VarCollectAsStateWithLifecycle, (Object) view, (kotlin.f) function1, 16);
                i0Var3.t0(cVar);
                objU5 = cVar;
            } else {
                obj = obj2;
                view = view2;
                r12 = 0;
                c2 = 1;
            }
            q qVarG2 = h2.g(r.b(qVarThen, r12, (Function1) objU5), "compact_item_add:" + iVar.f69721d);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, r12);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            q qVarD = androidx.compose.ui.j.d(i0Var3, qVarG2);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            j.r(i0Var3, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            j.r(i0Var3, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            j.r(i0Var3, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            j.q(i0Var3, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            j.r(i0Var3, qVarD, function6);
            androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(-655389298, new Function2() { // from class: in.swiggy.android.widget.compact.item.compose.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    boolean z4;
                    boolean z5;
                    m mVar2 = (m) obj3;
                    int iIntValue2 = ((Integer) obj4).intValue();
                    i0 i0Var4 = (i0) mVar2;
                    if (i0Var4.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                        k0 k0Var = n2.f3607c;
                        z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                        int iHashCode2 = Long.hashCode(i0Var4.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
                        q qVarD2 = androidx.compose.ui.j.d(i0Var4, k0Var);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function7 = androidx.compose.ui.node.f.b;
                        i0Var4.n0();
                        if (i0Var4.S) {
                            i0Var4.l(function7);
                        } else {
                            i0Var4.w0();
                        }
                        j.r(i0Var4, z0VarD2, androidx.compose.ui.node.f.f7797g);
                        j.r(i0Var4, kVarM2, androidx.compose.ui.node.f.f7796f);
                        j.r(i0Var4, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                        j.q(i0Var4, androidx.compose.ui.node.f.f7801k);
                        j.r(i0Var4, qVarD2, androidx.compose.ui.node.f.f7794d);
                        y2 y2Var = y2VarCollectAsStateWithLifecycle;
                        int iIntValue3 = ((Number) y2Var.getValue()).intValue();
                        i iVar2 = iVar;
                        long j2 = jE;
                        if (iIntValue3 == 0) {
                            i0Var4.j0(-1556844438);
                            p.a(com.google.android.play.core.appupdate.b.A0(iVar2.v ? in.swiggy.android.dls.i.ic_add_icon_white_10dp : in.swiggy.android.dls.i.ic_add_icon_small, i0Var4, 0), null, k.k(k0Var, 11.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, !iVar2.v ? new androidx.compose.ui.graphics.q(j2, 5) : null, i0Var4, 440, 56);
                            i0Var4.s(false);
                            z5 = true;
                        } else {
                            i0Var4.j0(-1555984498);
                            String strValueOf = String.valueOf(((Number) y2Var.getValue()).intValue());
                            TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BLACK;
                            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6882e;
                            w wVar = w.f3660a;
                            n nVar3 = n.b;
                            x.g(strValueOf, textStyleV2, textColor, wVar.a(nVar3, gVar2), 0, null, 0, false, null, false, null, null, null, i0Var4, 48, 0, 8176);
                            i0Var4 = i0Var4;
                            boolean z6 = iVar2.v;
                            String str = iVar2.f69721d;
                            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(z6 ? in.swiggy.android.dls.i.ic_sub_icon_white_10dp : in.swiggy.android.dls.i.ic_sub_icon_small, i0Var4, 0);
                            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var4, in.swiggy.android.dls.p.decrement_button_description);
                            androidx.compose.ui.graphics.q qVar2 = !z6 ? new androidx.compose.ui.graphics.q(j2, 5) : null;
                            q qVarO = n2.o(wVar.a(nVar3, androidx.compose.ui.b.f6881d), 32.0f);
                            View view3 = view;
                            boolean zI2 = i0Var4.i(view3);
                            Function1 function8 = function1;
                            boolean zG2 = zI2 | i0Var4.g(function8);
                            Object objU6 = i0Var4.U();
                            w0 w0Var = l.f6605a;
                            if (zG2 || objU6 == w0Var) {
                                objU6 = new e(1, view3, function8);
                                i0Var4.t0(objU6);
                            }
                            p.a(cVarA0, strA, k.k(h2.g(p.i(qVarO, lVar2, null, false, null, null, (Function0) objU6, 28), "compact_item_decrement:" + str), 11.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar2, i0Var4, 8, 56);
                            if (((Number) y2Var.getValue()).intValue() < 9999) {
                                i0Var4.j0(-1554069504);
                                androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(z6 ? in.swiggy.android.dls.i.ic_add_icon_white_10dp : in.swiggy.android.dls.i.ic_add_icon_small, i0Var4, 0);
                                String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var4, in.swiggy.android.dls.p.increment_button_description);
                                androidx.compose.ui.graphics.q qVar3 = !z6 ? new androidx.compose.ui.graphics.q(j2, 5) : null;
                                q qVarO2 = n2.o(wVar.a(nVar3, androidx.compose.ui.b.f6883f), 32.0f);
                                boolean zI3 = i0Var4.i(view3) | i0Var4.g(function8);
                                Object objU7 = i0Var4.U();
                                if (zI3 || objU7 == w0Var) {
                                    objU7 = new e(2, view3, function8);
                                    i0Var4.t0(objU7);
                                }
                                p.a(cVarA1, strA2, k.k(h2.g(p.i(qVarO2, lVar3, null, false, null, null, (Function0) objU7, 28), "compact_item_increment:" + str), 11.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar3, i0Var4, 8, 56);
                                z4 = false;
                            } else {
                                z4 = false;
                                i0Var4.j0(-1575693926);
                            }
                            i0Var4.s(z4);
                            i0Var4.s(z4);
                            z5 = true;
                        }
                        i0Var4.s(z5);
                    } else {
                        i0Var4.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var3);
            if (z2) {
                i0Var3.j0(1855350845);
                com.facebook.appevents.c.a(new in.swiggy.android.dls.cardcontainer.a(new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.TEXT_COLOR_BUTTON_PRIMARY_SUB), in.swiggy.android.dls.cardcontainer.f.p, in.swiggy.android.dls.cardcontainer.h.f44054a, CardThemeColor.SPECIAL_POSITIVE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, 16), n2.g(n2.s(nVar, ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a), fJ), androidx.compose.runtime.internal.g.d(721631742, new s0(fVarD, 12), i0Var3), i0Var3, 384);
                i0Var3.s(r12);
                z = c2;
            } else {
                i0Var3.j0(1856025436);
                q qVarG3 = n2.g(n2.s(nVar, ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a), fJ);
                z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, r12);
                int iHashCode2 = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarG3);
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function0);
                } else {
                    i0Var3.w0();
                }
                j.r(i0Var3, z0VarD2, function2);
                j.r(i0Var3, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var3, function4, i0Var3, function5);
                j.r(i0Var3, qVarD2, function6);
                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var3.k(i1.f8066h);
                i0Var3.j0(468356887);
                z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var);
                i0Var3.s(r12);
                long jS = wVar.s();
                i0Var3.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var);
                i0Var3.s(r12);
                long jX1 = wVar2.X1();
                i0Var3.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var);
                i0Var3.s(r12);
                long jJ0 = wVar3.j0();
                boolean zD = i0Var3.d(dVar.l0()) | i0Var3.f(jS) | i0Var3.f(jX1) | i0Var3.f(jJ0) | i0Var3.h(z3);
                Object objU6 = i0Var3.U();
                if (zD || objU6 == obj) {
                    float fV0 = dVar.v0(8.0f);
                    int iS = dVar.S(1.0f);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(r12);
                    gradientDrawable.setCornerRadius(fV0);
                    gradientDrawable.setColor(androidx.compose.ui.graphics.i0.o(jS));
                    gradientDrawable.setStroke(iS, androidx.compose.ui.graphics.i0.o(jX1));
                    Drawable layerDrawable = gradientDrawable;
                    if (z3) {
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setShape(r12);
                        gradientDrawable2.setCornerRadius(fV0);
                        gradientDrawable2.setColor(androidx.compose.ui.graphics.i0.o(jJ0));
                        Drawable[] drawableArr = new Drawable[2];
                        drawableArr[r12] = gradientDrawable;
                        drawableArr[c2] = gradientDrawable2;
                        layerDrawable = new LayerDrawable(drawableArr);
                    }
                    a aVar = new a(layerDrawable);
                    i0Var3.t0(aVar);
                    objU6 = aVar;
                }
                p.a((a) objU6, null, n2.f3607c, null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var3, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                fVarD.invoke(i0Var3, 6);
                boolean z4 = c2;
                i0Var3.s(z4);
                i0Var3.s(r12);
                z = z4;
            }
            i0Var3.s(z);
            i0Var = i0Var3;
        } else {
            i0Var2.c0();
            i0Var = i0Var2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(iVar, function1, qVar, i2, 0);
        }
    }

    public static final void d(final in.swiggy.android.widget.compact.item.compose.kit.f fVar, final q qVar, m mVar, final int i2) {
        final int i3;
        long jB;
        Function2 function2;
        n nVar;
        androidx.compose.ui.g gVar;
        Function2 function3;
        Function1 function1;
        Function2 function4;
        boolean z;
        String str;
        Pair pair;
        Pair pair2;
        boolean z2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-452351063);
        int i4 = (i2 & 6) == 0 ? (i0Var.g(fVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i4 |= i0Var.g(qVar) ? 32 : 16;
        }
        final int i5 = 0;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            float f2 = fVar.f69702a;
            int i6 = fVar.f69711k;
            Integer num = fVar.f69708h;
            List list = fVar.f69706f;
            if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.compact.item.compose.d
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i7 = i5;
                            m mVar2 = (m) obj;
                            ((Integer) obj2).intValue();
                            switch (i7) {
                                case 0:
                                    h.d(fVar, qVar, mVar2, j.t(i2 | 1));
                                    break;
                                default:
                                    h.d(fVar, qVar, mVar2, j.t(i2 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            List list2 = list;
            ArrayList arrayList = new ArrayList(b0.q(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(in.swiggy.android.foodcartcommons.services.c.N((String) it.next(), 0)));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((Number) obj).intValue() != 0) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(((Number) it2.next()).intValue())));
                i6 = i6;
            }
            int i7 = i6;
            float f3 = fVar.f69713m;
            androidx.compose.foundation.shape.f fVarC = androidx.compose.foundation.shape.g.c(f3, f3, fVar.q ? 0.0f : f3, f3);
            String str2 = fVar.p ? String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f2)}, 1)) : NumberFormat.getNumberInstance().format(Float.valueOf(f2));
            if (num != null) {
                i0Var.j0(1617830634);
                jB = androidx.compose.ui.text.android.k.e(fVar.f69703c, i0Var);
                i0Var.s(false);
            } else {
                i0Var.j0(1617887240);
                i0Var.s(false);
                jB = androidx.compose.ui.graphics.i0.b(context.getColor(f2 >= 4.0f ? in.swiggy.dls.componentkit.d.dls_ck_dish_first_star_positive : in.swiggy.dls.componentkit.d.dls_ck_dish_first_star_teal));
            }
            float f4 = i7;
            q qVarA = androidx.compose.ui.draw.n.a(n2.g(qVar, f4), fVarC);
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6879a;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar2, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarA);
            androidx.compose.ui.node.g.N0.getClass();
            long j2 = jB;
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function5 = androidx.compose.ui.node.f.f7797g;
            j.r(i0Var, z0VarD, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7796f;
            j.r(i0Var, kVarM, function6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function7 = androidx.compose.ui.node.f.f7800j;
            j.r(i0Var, numValueOf, function7);
            Function1 function8 = androidx.compose.ui.node.f.f7801k;
            j.q(i0Var, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7794d;
            j.r(i0Var, qVarD, function9);
            boolean zIsEmpty = list.isEmpty();
            n nVar2 = n.b;
            w wVar = w.f3660a;
            if (zIsEmpty) {
                i0Var.j0(2119878058);
                function1 = function8;
                function2 = function9;
                nVar = nVar2;
                function3 = function6;
                p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_preview_gradient_container, i0Var, 0), null, wVar.b(nVar2), null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0Var.s(false);
                function4 = function5;
                f4 = f4;
                gVar = gVar2;
                str = null;
            } else {
                function2 = function9;
                nVar = nVar2;
                gVar = gVar2;
                function3 = function6;
                function1 = function8;
                function4 = function5;
                if (arrayList3.size() >= 2) {
                    i0Var.j0(2120269185);
                    q qVarB = wVar.b(nVar);
                    switch (g.b[fVar.f69707g.ordinal()]) {
                        case 1:
                            arrayList3 = arrayList3;
                            pair = new Pair(new androidx.compose.ui.geometry.b(0L), new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L)));
                            str = null;
                            n1.a(i0Var, p.c(qVarB, new m0(0, ((androidx.compose.ui.geometry.b) pair.f87263a).f6991a, ((androidx.compose.ui.geometry.b) pair.b).f6991a, null, arrayList3), null, 6));
                            z = false;
                            break;
                        case 2:
                            arrayList3 = arrayList3;
                            pair = new Pair(new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L)), new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L)));
                            str = null;
                            n1.a(i0Var, p.c(qVarB, new m0(0, ((androidx.compose.ui.geometry.b) pair.f87263a).f6991a, ((androidx.compose.ui.geometry.b) pair.b).f6991a, null, arrayList3), null, 6));
                            z = false;
                            break;
                        case 3:
                            pair2 = new Pair(new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L)), new androidx.compose.ui.geometry.b(0L));
                            pair = pair2;
                            str = null;
                            n1.a(i0Var, p.c(qVarB, new m0(0, ((androidx.compose.ui.geometry.b) pair.f87263a).f6991a, ((androidx.compose.ui.geometry.b) pair.b).f6991a, null, arrayList3), null, 6));
                            z = false;
                            break;
                        case 4:
                            pair2 = new Pair(new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32)), new androidx.compose.ui.geometry.b(0L));
                            pair = pair2;
                            str = null;
                            n1.a(i0Var, p.c(qVarB, new m0(0, ((androidx.compose.ui.geometry.b) pair.f87263a).f6991a, ((androidx.compose.ui.geometry.b) pair.b).f6991a, null, arrayList3), null, 6));
                            z = false;
                            break;
                        case 5:
                            pair2 = new Pair(new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32)), new androidx.compose.ui.geometry.b(0L));
                            pair = pair2;
                            str = null;
                            n1.a(i0Var, p.c(qVarB, new m0(0, ((androidx.compose.ui.geometry.b) pair.f87263a).f6991a, ((androidx.compose.ui.geometry.b) pair.b).f6991a, null, arrayList3), null, 6));
                            z = false;
                            break;
                        case 6:
                            arrayList3 = arrayList3;
                            pair = new Pair(new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L)), new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L)));
                            str = null;
                            n1.a(i0Var, p.c(qVarB, new m0(0, ((androidx.compose.ui.geometry.b) pair.f87263a).f6991a, ((androidx.compose.ui.geometry.b) pair.b).f6991a, null, arrayList3), null, 6));
                            z = false;
                            break;
                        case 7:
                            arrayList3 = arrayList3;
                            pair = new Pair(new androidx.compose.ui.geometry.b(0L), new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L)));
                            str = null;
                            n1.a(i0Var, p.c(qVarB, new m0(0, ((androidx.compose.ui.geometry.b) pair.f87263a).f6991a, ((androidx.compose.ui.geometry.b) pair.b).f6991a, null, arrayList3), null, 6));
                            z = false;
                            break;
                        case 8:
                            arrayList3 = arrayList3;
                            pair = new Pair(new androidx.compose.ui.geometry.b(0L), new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32)));
                            str = null;
                            n1.a(i0Var, p.c(qVarB, new m0(0, ((androidx.compose.ui.geometry.b) pair.f87263a).f6991a, ((androidx.compose.ui.geometry.b) pair.b).f6991a, null, arrayList3), null, 6));
                            z = false;
                            break;
                        default:
                            androidx.work.impl.model.p.j();
                            break;
                    }
                    return;
                }
                z = false;
                str = null;
                i0Var.j0(2082531583);
                i0Var.s(z);
            }
            androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6888k;
            q qVarG = n2.g(nVar, f4);
            i2 i2VarA = g2.a(k.f3586a, fVar2, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarG);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, i2VarA, function4);
            j.r(i0Var, kVarM2, function3);
            Function1 function10 = function1;
            androidx.activity.a.u(iHashCode2, i0Var, function7, i0Var, function10);
            Function2 function11 = function2;
            j.r(i0Var, qVarD2, function11);
            in.swiggy.android.widget.compact.item.compose.kit.h hVar = fVar.n;
            q qVarO = n2.o(k.n(nVar, hVar.f69717a, hVar.b, hVar.f69718c, hVar.f69719d), fVar.f69712l);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(r21);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, z0VarD2, function4);
            j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function7, i0Var, function10);
            j.r(i0Var, qVarD3, function11);
            if (num != null) {
                i0Var.j0(947534746);
                z2 = false;
                p.a(com.google.android.play.core.appupdate.b.A0(num.intValue(), i0Var, 0), null, n2.f3607c, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(j2, 5), i0Var, 440, 56);
                i0Var.s(false);
            } else {
                i0Var.j0(947840468);
                androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_star, i0Var, 0);
                androidx.compose.ui.graphics.q qVar2 = new androidx.compose.ui.graphics.q(j2, 5);
                k0 k0Var = n2.f3607c;
                p.a(cVarA0, null, k0Var, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar2, i0Var, 440, 56);
                z2 = false;
                p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_border_star, i0Var, 0), null, k0Var, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                i0Var.s(false);
            }
            i0Var.s(true);
            n1.a(i0Var, n2.s(nVar, 2.0f));
            str2.getClass();
            TextStyleV2 textStyleV2 = fVar.f69709i;
            if (textStyleV2 == null) {
                textStyleV2 = TextStyleV2.BODY3_NEUTRAL_BOLD;
            }
            TextColor textColor = fVar.f69704d;
            in.swiggy.android.widget.compact.item.compose.kit.h hVar2 = fVar.o;
            boolean z3 = z2;
            String str3 = str;
            x.g(str2, textStyleV2, textColor, k.n(nVar, hVar2.f69717a, hVar2.b, hVar2.f69718c, hVar2.f69719d), 0, null, 0, false, null, false, null, null, null, i0Var, 0, 0, 8176);
            i0Var = i0Var;
            String str4 = fVar.b;
            String str5 = (str4 == null || str4.length() <= 0) ? str3 : str4;
            if (str5 == null) {
                i0Var.j0(-336456960);
            } else {
                i0Var.j0(-336456959);
                TextStyleV2 textStyleV3 = fVar.f69710j;
                if (textStyleV3 == null) {
                    textStyleV3 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                }
                x.g(str5, textStyleV3, fVar.f69705e, k.o(nVar, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 1, null, 2, false, null, false, null, null, null, i0Var, 1600512, 0, 8096);
                i0Var = i0Var;
            }
            i0Var.s(z3);
            i3 = 1;
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i3 = 1;
            i0Var.c0();
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new Function2() { // from class: in.swiggy.android.widget.compact.item.compose.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    int i8 = i3;
                    m mVar2 = (m) obj2;
                    ((Integer) obj3).intValue();
                    switch (i8) {
                        case 0:
                            h.d(fVar, qVar, mVar2, j.t(i2 | 1));
                            break;
                        default:
                            h.d(fVar, qVar, mVar2, j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void e(int i2, m mVar, q qVar, String str) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1436363726);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            w wVar = w.f3660a;
            n nVar = n.b;
            f(wVar.b(nVar), i0Var, 0);
            x.g(str, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, k.n(nVar, 3.0f, 3.0f, 7.0f, 3.0f), 0, null, 0, false, null, false, null, null, null, i0Var, (i3 & 14) | 3504, 0, 8176);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.onboarding.compose.giftreveal.b(str, qVar, i2, 6);
        }
    }

    public static final void f(q qVar, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-592681723);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jA = wVar.A();
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jJ0 = wVar2.J0();
            boolean zF = i0Var.f(jA) | i0Var.f(jJ0);
            Object objU = i0Var.U();
            if (zF || objU == l.f6605a) {
                k7 k7Var = new k7(3, jA, jJ0);
                i0Var.t0(k7Var);
                objU = k7Var;
            }
            f2.c(qVar, (Function1) objU, i0Var, i3 & 14);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.e0(qVar, i2, 10);
        }
    }

    public static final void g(i iVar, m mVar, int i2) {
        int i3;
        int i4;
        String strA;
        int i5;
        CompactItemRatingLayout compactItemRatingLayout;
        String str;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1696636074);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(iVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            n nVar = n.b;
            q qVarO = k.o(n2.s(nVar, 94.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            CompactItemDietaryClassification compactItemDietaryClassification = iVar.f69724g;
            CompactItemRatingLayout compactItemRatingLayout2 = iVar.n;
            in.swiggy.android.widget.compact.item.compose.kit.f fVar = iVar.f69730m;
            int[] iArr = g.f69696a;
            int i6 = iArr[compactItemDietaryClassification.ordinal()];
            if (i6 == 1) {
                i0Var.j0(-1822117321);
                strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.dls.componentkit.l.dls_ck_dietary_veg);
                i0Var.s(false);
            } else {
                if (i6 != 2) {
                    throw defpackage.w.y(-1822120403, i0Var, false);
                }
                i0Var.j0(-1822113221);
                strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.dls.componentkit.l.dls_ck_dietary_non_veg);
                i0Var.s(false);
            }
            int i7 = iArr[iVar.f69724g.ordinal()];
            if (i7 == 1) {
                i5 = in.swiggy.android.dls.i.dls_ic_veg_12dp;
            } else {
                if (i7 != 2) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                i5 = in.swiggy.android.dls.i.dls_ic_non_veg_12dp;
            }
            long jP = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).p(12.0f);
            androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
            d1.a(dVar, "compact-item-v1-dietary", strA);
            dVar.c(" ");
            String strM = iVar.f69722e;
            if (!iVar.t && strM.length() > 10 && !StringsKt.K(strM.substring(0, 10), " ", false)) {
                strM = defpackage.w.m(strM.substring(0, 10), " ", strM.substring(10));
            }
            dVar.c(strM);
            i4 = 14;
            x.d(n2.e(nVar, 1.0f), dVar.j(), TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, 2, null, 2, false, null, o0.b(new Pair("compact-item-v1-dietary", new b1(new androidx.compose.ui.text.e0(7, jP, jP), androidx.compose.runtime.internal.g.d(2059709826, new sf(i5, 2), i0Var)))), false, i0Var, 1600902, 1440);
            float f2 = 4.0f;
            int i8 = i3 & 14;
            j(iVar, k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var, i8 | 48);
            if (fVar != null) {
                compactItemRatingLayout = compactItemRatingLayout2;
                if (compactItemRatingLayout == CompactItemRatingLayout.GRADIENT && (str = iVar.f69726i) != null && !StringsKt.T(str)) {
                    f2 = 6.0f;
                }
                l(iVar, k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var, i8);
                i0Var.s(true);
            } else {
                compactItemRatingLayout = compactItemRatingLayout2;
            }
            if (fVar == null || compactItemRatingLayout != CompactItemRatingLayout.GRADIENT) {
                f2 = 2.0f;
            }
            l(iVar, k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var, i8);
            i0Var.s(true);
        } else {
            i4 = 14;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.m(iVar, i2, i4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    public static final void h(i iVar, androidx.compose.foundation.interaction.l lVar, Function1 function1, m mVar, int i2) {
        int i3;
        i0 i0Var;
        int i4;
        int i5;
        Function2 function2;
        n nVar;
        Function0 function0;
        Function1 function3;
        Function2 function4;
        i0 i0Var2;
        ?? r3;
        w wVar;
        Function2 function5;
        Function1 function6;
        ?? r4;
        i0 i0Var3;
        Drawable drawableMutate;
        i0 i0Var4;
        i0 i0Var5;
        i0 i0Var6 = (i0) mVar;
        i0Var6.l0(1104388321);
        if ((i2 & 6) == 0) {
            i3 = (i0Var6.g(iVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var6.g(lVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var6.i(function1) ? 256 : 128;
        }
        if (i0Var6.Z(i3 & 1, (i3 & 147) != 146)) {
            View view = (View) i0Var6.k(AndroidCompositionLocals_androidKt.f7936f);
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(16.0f);
            n nVar2 = n.b;
            q qVarF = p.f(n2.o(nVar2, 94.0f), 1.0f, com.google.android.gms.dynamite.f.b0(i0Var6).m1(), fVarB);
            boolean zI = ((i3 & 896) == 256) | i0Var6.i(view);
            Object objU = i0Var6.U();
            Object obj = l.f6605a;
            if (zI || objU == obj) {
                objU = new e(3, view, function1);
                i0Var6.t0(objU);
            }
            q qVarI = p.i(qVarF, lVar, null, false, null, null, (Function0) objU, 28);
            String str = iVar.f69721d;
            boolean z = iVar.q;
            q qVarG = h2.g(qVarI, "compact_item_image:" + str);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var6.T);
            androidx.compose.runtime.internal.k kVarM = i0Var6.m();
            q qVarD = androidx.compose.ui.j.d(i0Var6, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function7 = androidx.compose.ui.node.f.b;
            i0Var6.n0();
            if (i0Var6.S) {
                i0Var6.l(function7);
            } else {
                i0Var6.w0();
            }
            Function2 function8 = androidx.compose.ui.node.f.f7797g;
            j.r(i0Var6, z0VarD, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7796f;
            j.r(i0Var6, kVarM, function9);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function10 = androidx.compose.ui.node.f.f7800j;
            j.r(i0Var6, numValueOf, function10);
            Function1 function11 = androidx.compose.ui.node.f.f7801k;
            j.q(i0Var6, function11);
            Function2 function12 = androidx.compose.ui.node.f.f7794d;
            j.r(i0Var6, qVarD, function12);
            k0 k0Var = n2.f3607c;
            q qVarA = androidx.compose.ui.draw.n.a(k0Var, fVarB);
            long jR0 = com.google.android.gms.dynamite.f.b0(i0Var6).r0();
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            i0 i0Var7 = i0Var6;
            n1.a(i0Var7, p.d(qVarA, jR0, u0Var));
            in.swiggy.android.widget.compact.item.compose.kit.g gVar = iVar.f69723f;
            if (gVar == null) {
                i0Var7.j0(534588968);
                i0Var7.s(false);
                i3 = i3;
                function2 = function8;
                nVar = nVar2;
                r3 = 0;
                function4 = function9;
                function3 = function11;
                function0 = function7;
                i0Var2 = i0Var7;
            } else {
                i0Var7.j0(534588969);
                String str2 = gVar.f69714a;
                in.swiggy.android.dls.imageloading.a aVar = gVar.b;
                String str3 = gVar.f69715c;
                boolean z2 = !z;
                if (gVar.f69716d) {
                    i0Var7.j0(-1301488882);
                    i5 = com.google.android.gms.dynamite.f.m0(i0Var7).f44669a;
                    i4 = 0;
                    i0Var7.s(false);
                } else {
                    i4 = 0;
                    i0Var7.j0(-1301383544);
                    i0Var7.s(false);
                    i5 = in.swiggy.dls.componentkit.f.dls_ck_placeholder_vertical_listing;
                }
                androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(i5, i0Var7, i4);
                function2 = function8;
                boolean z3 = i4;
                nVar = nVar2;
                function0 = function7;
                function3 = function11;
                function4 = function9;
                in.swiggy.android.dls.compose.imagecard.g.b(str2, aVar, k0Var, cVarA0, str3, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var7, 1773952, 16128);
                i0 i0Var8 = i0Var7;
                i0Var8.s(z3);
                r3 = z3;
                i0Var2 = i0Var8;
            }
            String str4 = iVar.o;
            String str5 = (str4 == null || str4.length() <= 0) ? null : str4;
            w wVar2 = w.f3660a;
            if (str5 == null) {
                i0Var2.j0(535391093);
                i0Var2.s(r3);
                wVar = wVar2;
                function5 = function2;
                function6 = function3;
                r4 = 1;
                i0Var3 = i0Var2;
            } else {
                i0Var2.j0(535391094);
                androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
                q qVarM = k.m(6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, p.d(androidx.compose.ui.draw.n.a(n2.g(n2.e(wVar2.a(nVar, androidx.compose.ui.b.b), 1.0f), 22.0f), androidx.compose.foundation.shape.g.d(12.0f, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), com.google.android.gms.dynamite.f.b0(i0Var2).f(), u0Var));
                i2 i2VarA = g2.a(k.f3586a, fVar, i0Var2, 48);
                int iHashCode2 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarM);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                Function2 function13 = function2;
                j.r(i0Var2, i2VarA, function13);
                j.r(i0Var2, kVarM2, function4);
                Function1 function14 = function3;
                androidx.activity.a.u(iHashCode2, i0Var2, function10, i0Var2, function14);
                j.r(i0Var2, qVarD2, r19);
                wVar = wVar2;
                function5 = function13;
                function6 = function14;
                p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_overlay_image, i0Var2, r3), null, n2.o(nVar, 10.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 440, 120);
                i0 i0Var9 = i0Var2;
                r4 = 1;
                x.g(str5, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, k.o(new r1(1.0f, true), 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 2, false, null, false, null, null, null, i0Var9, 1597872, 0, 8096);
                i0 i0Var10 = i0Var9;
                i0Var10.s(true);
                i0Var10.s(false);
                i0Var3 = i0Var10;
            }
            if (z) {
                i0Var3.j0(536738354);
                c(iVar, function1, n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, iVar.t ? -2.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, r4, wVar.a(nVar, androidx.compose.ui.b.f6886i)), i0Var3, (i3 & 14) | ((i3 >> 3) & 112));
                i0Var3.s(false);
                i0Var5 = i0Var3;
            } else {
                i0Var3.j0(537159861);
                String str6 = iVar.r;
                String str7 = (str6 == null || str6.length() <= 0) ? null : str6;
                if (str7 == null) {
                    i0Var3.j0(537159860);
                    i0Var4 = i0Var3;
                } else {
                    i0Var3.j0(537159861);
                    int i6 = in.swiggy.dls.componentkit.f.dls_ck_bottom_overlay_shape;
                    Context context = (Context) i0Var3.k(AndroidCompositionLocals_androidKt.b);
                    boolean zG = i0Var3.g(context) | i0Var3.e(i6);
                    Object objU2 = i0Var3.U();
                    if (zG || objU2 == obj) {
                        Drawable drawable = context.getDrawable(i6);
                        Object aVar2 = (drawable == null || (drawableMutate = drawable.mutate()) == null) ? null : new a(drawableMutate);
                        i0Var3.t0(aVar2);
                        objU2 = aVar2;
                    }
                    a aVar3 = (a) objU2;
                    androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6885h;
                    q qVarG2 = n2.g(n2.e(wVar.a(nVar, gVar2), 1.0f), 47.0f);
                    z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar2, false);
                    int iHashCode3 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var3.m();
                    q qVarD3 = androidx.compose.ui.j.d(i0Var3, qVarG2);
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function0);
                    } else {
                        i0Var3.w0();
                    }
                    j.r(i0Var3, z0VarD2, function5);
                    j.r(i0Var3, kVarM3, function4);
                    androidx.activity.a.u(iHashCode3, i0Var3, function10, i0Var3, function6);
                    j.r(i0Var3, qVarD3, function12);
                    if (aVar3 == null) {
                        i0Var3.j0(-584224418);
                    } else {
                        i0Var3.j0(-584224417);
                        p.a(aVar3, null, wVar.b(nVar), null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var3, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    }
                    i0Var3.s(false);
                    i0 i0Var11 = i0Var3;
                    x.g(str7, TextStyleV2.CAPTION_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, k.l(nVar, 8.0f, 8.0f), 2, null, 2, false, null, false, null, null, null, i0Var11, 1600944, 0, 8096);
                    i0 i0Var12 = i0Var11;
                    i0Var12.s(r4);
                    i0Var4 = i0Var12;
                }
                i0Var4.s(false);
                i0Var4.s(false);
                i0Var5 = i0Var4;
            }
            i0Var5.s(r4);
            i0Var = i0Var5;
        } else {
            i0Var6.c0();
            i0Var = i0Var6;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new je((Object) iVar, (Object) lVar, (kotlin.f) function1, i2, 14);
        }
    }

    public static final void i(i iVar, q qVar, m mVar, int i2) {
        int i3;
        q qVar2;
        c cVar;
        y1 y1VarW;
        Float fG;
        TextColor textColor;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1453413225);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(iVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            String str = iVar.f69728k;
            if (str == null || (fG = kotlin.text.w.g(str)) == null) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    cVar = new c(iVar, qVar, i2, 4);
                }
            } else {
                float fFloatValue = fG.floatValue();
                if (fFloatValue < 3.0f) {
                    textColor = TextColor.RATING_LOW;
                } else {
                    textColor = fFloatValue < 4.0f ? TextColor.RATING_VERY_GOOD : TextColor.RATING_EXCELLENT;
                }
                long jE = androidx.compose.ui.text.android.k.e(textColor, i0Var);
                androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
                q qVarG = n2.g(qVar, 22.0f);
                i2 i2VarA = g2.a(k.f3586a, fVar, i0Var, 48);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_star, i0Var, 0);
                androidx.compose.ui.graphics.q qVar3 = new androidx.compose.ui.graphics.q(jE, 5);
                n nVar = n.b;
                p.a(cVarA0, null, n2.o(nVar, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar3, i0Var, 440, 56);
                n1.a(i0Var, n2.s(nVar, 2.0f));
                x.g(String.valueOf(fFloatValue), TextStyleV2.BODY3_NEUTRAL_BOLD, textColor, null, 0, null, 0, false, null, false, null, null, null, i0Var, 48, 0, 8184);
                i0Var = i0Var;
                String str2 = iVar.f69729l;
                if (str2 == null) {
                    i0Var.j0(-734834941);
                } else {
                    i0Var.j0(-734834940);
                    x.g(str2, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, k.o(nVar, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 2, false, null, false, null, null, null, i0Var, 1600944, 0, 8096);
                    i0Var = i0Var;
                }
                i0Var.s(false);
                i0Var.s(true);
                qVar2 = qVar;
            }
            y1VarW.f6839d = cVar;
        }
        qVar2 = qVar;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            cVar = new c(iVar, qVar2, i2, 5);
            y1VarW.f6839d = cVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [boolean, int] */
    public static final void j(i iVar, q qVar, m mVar, int i2) {
        int i3;
        int i4;
        y1 y1VarW;
        c cVar;
        ?? r12;
        androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-117314132);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(iVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        int i5 = i3;
        if (i0Var.Z(i5 & 1, (i5 & 19) != 18)) {
            String str = iVar.f69726i;
            if (str == null || StringsKt.T(str)) {
                str = null;
            }
            boolean z = (iVar.p != CompactItemOfferKind.DEAL_RUSH || str == null || StringsKt.T(str)) ? false : true;
            androidx.compose.foundation.layout.f fVar2 = k.f3586a;
            if (str != null) {
                i0Var.j0(1198443511);
                i2 i2VarA = g2.a(fVar2, fVar, i0Var, 48);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                x.g(str, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 0, null, 0, false, null, false, null, null, androidx.compose.ui.text.style.k.f8661d, i0Var, 432, 384, 4088);
                n nVar = n.b;
                if (z) {
                    i0Var.j0(1090623235);
                    e(48, i0Var, k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), iVar.f69725h);
                    r12 = 0;
                    i0Var.s(false);
                } else {
                    i0Var.j0(1090805484);
                    b(iVar, k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), i0Var, 48 | (i5 & 14));
                    r12 = 0;
                    i0Var.s(false);
                }
                i0Var.s(true);
                i0Var.s(r12);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    cVar = new c(iVar, qVar, i2, r12);
                }
            } else {
                i4 = 1;
                i0Var.j0(1170241974);
                i0Var.s(false);
                i2 i2VarA2 = g2.a(fVar2, fVar, i0Var, 48);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                q qVarD2 = androidx.compose.ui.j.d(i0Var, qVar);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function1 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                j.r(i0Var, i2VarA2, androidx.compose.ui.node.f.f7797g);
                j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                k(iVar.f69725h, iVar.f69727j, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, i0Var, 28032);
                i0Var.s(true);
            }
            y1VarW.f6839d = cVar;
        }
        i4 = 1;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            cVar = new c(iVar, qVar, i2, i4);
            y1VarW.f6839d = cVar;
        }
    }

    public static final void k(String str, boolean z, TextStyleV2 textStyleV2, TextColor textColor, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1646781493);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.h(z) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            androidx.compose.ui.text.style.k kVar = androidx.compose.ui.text.style.k.b;
            if (z && kotlin.text.x.x(str, "₹", false)) {
                i0Var.j0(-2143738191);
                i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 48);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                n nVar = n.b;
                q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                x.g("₹", TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, textColor, n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -2.0f, 1, nVar), 0, null, 0, false, null, false, null, null, kVar, i0Var, 3510, 384, 4080);
                x.g(StringsKt.X(str, "₹"), textStyleV2, textColor, null, 0, null, 0, false, null, false, null, null, kVar, i0Var, 432, 384, 4088);
                i0Var.s(true);
                i0Var.s(false);
            } else {
                i0Var.j0(-2143208091);
                x.g(str, textStyleV2, textColor, null, 0, null, 0, false, null, false, null, null, kVar, i0Var, (i3 & 14) | 432, 384, 4088);
                i0Var = i0Var;
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new defpackage.o(str, z, textStyleV2, textColor, i2, 16);
        }
    }

    public static final void l(i iVar, q qVar, m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1109659408);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(iVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            in.swiggy.android.widget.compact.item.compose.kit.f fVar = iVar.f69730m;
            if (fVar != null && iVar.n == CompactItemRatingLayout.GRADIENT) {
                i0Var.j0(1230809831);
                d(fVar, qVar, i0Var, i3 & 112);
                i0Var.s(false);
            } else if (fVar != null) {
                i0Var.j0(1230814580);
                i0Var.s(false);
            } else {
                i0Var.j0(1230815305);
                i(iVar, qVar, i0Var, i3 & 126);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(iVar, qVar, i2, 2);
        }
    }
}
