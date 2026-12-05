package in.swiggy.android.widget.grid.dish.first.compose;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.Html;
import android.text.Spanned;
import android.text.style.SuperscriptSpan;
import androidx.compose.animation.core.r1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.text.b1;
import androidx.compose.foundation.text.d1;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstDietaryType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class t {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [boolean, int] */
    public static final void a(String str, String str2, int i2, boolean z, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i3) {
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.ui.graphics.b0 b0Var;
        ?? r3;
        androidx.compose.runtime.i0 i0Var2;
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(-1138757644);
        int i4 = i3 | (i0Var3.g(str) ? 4 : 2) | (i0Var3.g(str2) ? 32 : 16) | (i0Var3.e(i2) ? 256 : 128) | (i0Var3.h(z) ? 2048 : 1024) | (i0Var3.g(qVar) ? 16384 : 8192);
        if (i0Var3.Z(i4 & 1, (i4 & 9363) != 9362)) {
            Context context = (Context) i0Var3.k(AndroidCompositionLocals_androidKt.b);
            i0Var3.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var3.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVar, wVar.r0(), androidx.compose.ui.graphics.i0.b);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var3, qVarD2, androidx.compose.ui.node.f.f7794d);
            boolean z2 = (i4 & 7168) == 2048;
            Object objU = i0Var3.U();
            Unit unit = null;
            if (z2 || objU == androidx.compose.runtime.l.f6605a) {
                if (z) {
                    float[] fArrG = in.swiggy.android.accounts.utils.b.g();
                    in.swiggy.android.accounts.utils.b.C(fArrG);
                    objU = new androidx.compose.ui.graphics.c0(fArrG);
                } else {
                    objU = null;
                }
                i0Var3.t0(objU);
            }
            androidx.compose.ui.graphics.b0 b0Var2 = (androidx.compose.ui.graphics.b0) objU;
            String strJ = (str == null || StringsKt.T(str)) ? null : str;
            if (strJ == null) {
                i0Var3.j0(-669509021);
                i0Var3.s(false);
                r3 = 0;
                b0Var = b0Var2;
                i0Var2 = i0Var3;
            } else {
                i0Var3.j0(-669509020);
                BusinessLine businessLine = BusinessLine.Food;
                context.getClass();
                businessLine.getClass();
                if (!kotlin.text.x.x(strJ, "http", false)) {
                    strJ = in.swiggy.android.commons.utils.imageutil.g.j(context, strJ, i2, i2, false, false, false, businessLine, false, false, 1536);
                }
                String str3 = strJ;
                i0Var3.j0(1866375751);
                in.swiggy.android.dls.compose.theme.b0 b0Var3 = (in.swiggy.android.dls.compose.theme.b0) i0Var3.k(in.swiggy.android.dls.compose.theme.c0.f44682a);
                i0Var3.s(false);
                b0Var = b0Var2;
                r3 = 0;
                coil.compose.l.b(str3, str2, n2.f3607c, com.google.android.play.core.appupdate.b.A0(b0Var3.f44669a, i0Var3, 0), null, null, null, null, null, androidx.compose.ui.layout.o.f7679a, b0Var, i0Var3, (i4 & 112) | 4480, 6, 11248);
                androidx.compose.runtime.i0 i0Var4 = i0Var3;
                i0Var4.s(false);
                unit = Unit.f87273a;
                i0Var2 = i0Var4;
            }
            if (unit == null) {
                i0Var2.j0(-852861337);
                i0Var2.j0(1866375751);
                in.swiggy.android.dls.compose.theme.b0 b0Var4 = (in.swiggy.android.dls.compose.theme.b0) i0Var2.k(in.swiggy.android.dls.compose.theme.c0.f44682a);
                i0Var2.s(r3);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(b0Var4.f44669a, i0Var2, r3), str2, n2.f3607c, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, b0Var, i0Var2, 392 | (i4 & 112), 56);
                i0Var2.s(r3);
            } else {
                i0Var2.j0(-852881952);
                i0Var2.s(r3);
            }
            i0Var2.s(true);
            i0Var = i0Var2;
        } else {
            i0Var3.c0();
            i0Var = i0Var3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.material.a0(str, str2, i2, z, qVar, i3);
        }
    }

    public static final void b(in.swiggy.android.widget.grid.dish.first.compose.kit.m mVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, androidx.compose.runtime.m mVar2, int i2) {
        String strT;
        boolean z;
        in.swiggy.android.widget.grid.dish.first.compose.kit.m mVar3 = mVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar2;
        i0Var.l0(640157304);
        int i3 = (i2 & 6) == 0 ? (i0Var.g(mVar3) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.d(94.0f) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.i(function3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            int i4 = in.swiggy.dls.componentkit.l.dls_ck_add_item_description;
            String str = mVar3.f72207a;
            boolean z2 = mVar3.v;
            String str2 = mVar3.r;
            if (str2 == null) {
                str2 = "";
            }
            String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(i4, new Object[]{str, str2}, i0Var);
            Integer numK = k(mVar3.f72210e);
            if (numK == null) {
                i0Var.j0(1272254357);
                i0Var.s(false);
                strT = null;
            } else {
                i0Var.j0(1272254358);
                strT = in.swiggy.android.orderdetails.utils.b.t((Context) i0Var.k(AndroidCompositionLocals_androidKt.b), numK.intValue());
                i0Var.s(false);
            }
            if (strT == null) {
                strT = "";
            }
            List listJ = kotlin.collections.a0.j(strT, mVar3.f72207a);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listJ) {
                if (!StringsKt.T((String) obj)) {
                    arrayList.add(obj);
                }
            }
            String strB0 = CollectionsKt.b0(arrayList, ", ", null, null, null, 62);
            boolean zG = ((i3 & 112) == 32) | i0Var.g(dVar);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                int iS = dVar.S(94.0f);
                if (iS < 1) {
                    iS = 1;
                }
                objU = Integer.valueOf(iS);
                i0Var.t0(objU);
            }
            int iIntValue = ((Number) objU).intValue();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = n2.o(nVar, 94.0f);
            int i5 = i3;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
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
            mVar3 = mVar;
            String str3 = mVar3.f72211f;
            boolean z3 = mVar3.t;
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            a(str3, strB0, iIntValue, z3, in.swiggy.android.widget.compose.kit.e.c(androidx.compose.ui.draw.n.a(in.swiggy.android.widget.compose.kit.e.j(k0Var, "item_image"), androidx.compose.foundation.shape.g.b(16.0f)), function0), i0Var, 0);
            i0Var = i0Var;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(k0Var, androidx.compose.foundation.shape.g.b(16.0f));
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.f(qVarA, 1.0f, wVar.m1(), androidx.compose.foundation.shape.g.b(16.0f)), i0Var, 0);
            String str4 = mVar3.f72212g;
            if (str4 == null) {
                i0Var.j0(1901320107);
            } else {
                i0Var.j0(1901320108);
                c(str4, i0Var, 0);
            }
            i0Var.s(false);
            boolean z4 = mVar3.t;
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
            if (z4) {
                i0Var.j0(-631397137);
                String str5 = mVar3.w;
                if (str5 == null || str5.length() <= 0) {
                    str5 = null;
                }
                if (str5 == null) {
                    i0Var.j0(1901525234);
                    i0Var.s(false);
                    z = false;
                } else {
                    i0Var.j0(1901525235);
                    androidx.compose.ui.q qVarA2 = androidx.compose.ui.draw.n.a(n2.g(n2.e(wVar2.a(nVar, androidx.compose.ui.b.f6885h), 1.0f), 47.0f), androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 12.0f, 3));
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                    i0Var.s(false);
                    androidx.compose.ui.graphics.a0 a0VarM = com.swiggy.gandalf.widgets.v2.h.m(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, wVar3.X0(), 14), i0Var, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                    i0Var.s(false);
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.c(qVarA2, com.moengage.pushbase.a.W(kotlin.collections.a0.j(a0VarM, new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.7f, wVar4.X0(), 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var, 0);
                    z = false;
                    com.facebook.internal.x.g(str5, TextStyleV2.CAPTION_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, androidx.compose.foundation.layout.k.o(n2.e(wVar2.a(nVar, androidx.compose.ui.b.f6884g), 1.0f), 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 8.0f, 2), 0, new androidx.compose.ui.text.style.j(5), 0, false, null, false, null, null, null, i0Var, 432, 0, 8144);
                    i0Var = i0Var;
                    i0Var.s(false);
                }
                i0Var.s(z);
            } else {
                if (mVar3.u) {
                    i0Var.j0(1902976469);
                    int iIntValue2 = ((Number) FlowExtKt.collectAsStateWithLifecycle(mVar3.x, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7).getValue()).intValue();
                    in.swiggy.android.dls.addbutton.v vVar = new in.swiggy.android.dls.addbutton.v(in.swiggy.android.dls.addbutton.u.f43985c);
                    Integer numValueOf = z2 ? Integer.valueOf(in.swiggy.android.dls.i.dls_direct_cart) : null;
                    AddItemButtonV2Variant addItemButtonV2Variant = z2 ? AddItemButtonV2Variant.PRIMARY_STROKE_GRADIENT : AddItemButtonV2Variant.DEFAULT;
                    androidx.compose.ui.q qVarA3 = wVar2.a(nVar, androidx.compose.ui.b.f6886i);
                    float f2 = mVar3.y;
                    androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(qVarA3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, f2, 3);
                    boolean zG2 = i0Var.g(strZ);
                    Object objU2 = i0Var.U();
                    if (zG2 || objU2 == w0Var) {
                        objU2 = new in.swiggy.android.header_widget.c(strZ, 15);
                        i0Var.t0(objU2);
                    }
                    in.swiggy.android.dish.dishviewmodels.s.c(iIntValue2, function1, function2, function3, androidx.compose.ui.semantics.r.b(qVarO2, false, (Function1) objU2), vVar, null, null, addItemButtonV2Variant, numValueOf, null, null, null, null, i0Var, (i5 >> 6) & 8176, 15552);
                    i0Var = i0Var;
                } else {
                    i0Var.j0(1889585616);
                }
                i0Var.s(false);
            }
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r1(mVar3, function0, function1, function2, function3, i2, 12);
        }
    }

    public static final void c(String str, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-878839617);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.g(n2.e(nVar, 1.0f), 22.0f), androidx.compose.foundation.shape.g.d(12.0f, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.text.android.k.e(TextColor.TEXT_COLOR_MED_EMPHASIS, i0Var), androidx.compose.ui.graphics.i0.b), 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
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
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_overlay_image, i0Var, 0), null, n2.o(nVar, 10.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            n1.a(i0Var, n2.s(nVar, 2.0f));
            com.facebook.internal.x.g(str, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, TextColor.COLOR_BACKGROUND_PRIMARY, null, 1, null, 2, false, null, false, null, null, null, i0Var, (i3 & 14) | 1597872, 0, 8104);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.appUpdate.a(str, i2, 16);
        }
    }

    public static final void d(String str, String str2, String str3, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        y1 y1VarW;
        in.swiggy.android.feature.collection.service.d dVar;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(931713183);
        int i3 = i0Var2.S ? -i0Var2.I.v : i0Var2.G.f6392i;
        int i4 = i2 | (i0Var2.g(str) ? 4 : 2) | (i0Var2.g(str2) ? 32 : 16) | (i0Var2.g(str3) ? 256 : 128) | (i0Var2.h(false) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var2.Z(i4 & 1, (i4 & 1171) != 1170)) {
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6889l, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, nVar);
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
            i0Var2.j0(-1853229498);
            if (str3 == null || StringsKt.T(str3)) {
                i0Var2.j0(-1853203428);
                e((i4 & 14) | 3456 | (i4 & 112), 16, i0Var2, null, TextColor.TEXT_COLOR_HIGH_EMPHASIS, TextStyleV2.BODY3_NEUTRAL_MEDIUM, str, str2);
                i0Var2.z(i3);
                y1VarW = i0Var2.w();
                if (y1VarW == null) {
                    return;
                } else {
                    dVar = new in.swiggy.android.feature.collection.service.d(str, str2, i2, 3, str3);
                }
            } else {
                i0Var2.j0(-1872842145);
                i0Var2.s(false);
                j(str3, i0Var2, (i4 >> 6) & 14);
                n1.a(i0Var2, n2.s(nVar, 3.5f));
                i0Var2.j0(-1852734584);
                i0Var = i0Var2;
                in.swiggy.android.widget.rxcards.viewmodels.rig.h.b(str, TextStyleV2.BODY2_NEUTRAL_BOLD, null, str2, i0Var, 48 | (i4 & 14) | ((i4 << 6) & 7168));
                androidx.appcompat.widget.a1.x(i0Var, false, false, true);
            }
            y1VarW.f6839d = dVar;
        }
        i0Var = i0Var2;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            dVar = new in.swiggy.android.feature.collection.service.d(str, str2, i2, 4, str3);
            y1VarW.f6839d = dVar;
        }
    }

    public static final void e(int i2, int i3, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, TextColor textColor, TextStyleV2 textStyleV2, String str, String str2) {
        androidx.compose.ui.q qVar2;
        int i4;
        androidx.compose.ui.q qVar3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(254802030);
        int i5 = i2 | (i0Var.g(str) ? 4 : 2);
        if ((i2 & 48) == 0) {
            i5 |= i0Var.g(str2) ? 32 : 16;
        }
        int i6 = i3 & 16;
        if (i6 != 0) {
            i4 = i5 | 24576;
            qVar2 = qVar;
        } else {
            qVar2 = qVar;
            i4 = i5 | (i0Var.g(qVar2) ? 16384 : 8192);
        }
        if (i0Var.Z(i4 & 1, (i4 & 9363) != 9362)) {
            androidx.compose.ui.q qVar4 = i6 != 0 ? androidx.compose.ui.n.b : qVar2;
            boolean z = ((i4 & 14) == 4) | ((i4 & 112) == 32);
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                if (str2 != null) {
                    Spanned spannedFromHtml = Html.fromHtml(str2, 63);
                    spannedFromHtml.getClass();
                    StringBuilder sb = new StringBuilder(16);
                    new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    new ArrayList();
                    sb.append(spannedFromHtml.toString());
                    Object[] spans = spannedFromHtml.getSpans(0, spannedFromHtml.length(), SuperscriptSpan.class);
                    spans.getClass();
                    for (Object obj : spans) {
                        SuperscriptSpan superscriptSpan = (SuperscriptSpan) obj;
                        androidx.compose.ui.text.s0 s0Var = new androidx.compose.ui.text.s0(0L, com.google.android.gms.dynamite.f.o0(10), null, null, null, null, null, 0L, new androidx.compose.ui.text.style.a(0.5f), null, null, 0L, null, null, 65277);
                        int spanStart = spannedFromHtml.getSpanStart(superscriptSpan);
                        int i7 = spanStart < 0 ? 0 : spanStart;
                        int spanEnd = spannedFromHtml.getSpanEnd(superscriptSpan);
                        int length = spannedFromHtml.length();
                        arrayList.add(new androidx.compose.ui.text.c(null, i7, spanEnd > length ? length : spanEnd, 8, s0Var));
                    }
                    String string = sb.toString();
                    ArrayList arrayList2 = new ArrayList(arrayList.size());
                    int size = arrayList.size();
                    for (int i8 = 0; i8 < size; i8++) {
                        arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i8)).a(sb.length()));
                    }
                    objU = new androidx.compose.ui.text.h(string, arrayList2);
                } else {
                    objU = new androidx.compose.ui.text.h(str);
                }
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVar5 = qVar4;
            com.facebook.internal.x.d(qVar5, (androidx.compose.ui.text.h) objU, textStyleV2, textColor, 1, null, 1, false, null, null, false, i0Var, ((i4 >> 12) & 14) | 1600896, 1952);
            qVar3 = qVar5;
        } else {
            i0Var.c0();
            qVar3 = qVar2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.dish.compose.e(str, str2, textStyleV2, textColor, qVar3, i2, i3, 2);
        }
    }

    public static final void f(String str, String str2, List list, GradientDrawable.Orientation orientation, TextColor textColor, TextColor textColor2, TextColor textColor3, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, boolean z, androidx.compose.runtime.m mVar, int i2) {
        Object failure;
        androidx.compose.ui.graphics.m0 m0VarW;
        androidx.compose.ui.graphics.m0 m0Var;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-172202924);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16) | (i0Var.i(list) ? 256 : 128) | (i0Var.e(orientation.ordinal()) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.e(textColor.ordinal()) ? 16384 : 8192) | (i0Var.e(textColor2.ordinal()) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.e(textColor3.ordinal()) ? 1048576 : 524288) | (i0Var.e(textStyleV2.ordinal()) ? 8388608 : 4194304) | (i0Var.e(textStyleV3.ordinal()) ? 67108864 : 33554432) | (i0Var.h(z) ? 536870912 : 268435456);
        if (!i0Var.Z(i3 & 1, (i3 & 306783379) != 306783378)) {
            i0Var.c0();
        } else {
            if (!z) {
                i0Var.j0(-1905945313);
                i(str, str2, i0Var, i3 & 126);
                i0Var.s(false);
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new r(str, str2, list, orientation, textColor, textColor2, textColor3, textStyleV2, textStyleV3, z, i2, 0);
                    return;
                }
                return;
            }
            i0Var.j0(-1928993906);
            i0Var.s(false);
            boolean zG = i0Var.g(list);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str3 = (String) it.next();
                    try {
                        kotlin.k kVar = Result.b;
                        failure = new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(Color.parseColor(str3)));
                    } catch (Throwable th) {
                        kotlin.k kVar2 = Result.b;
                        failure = new Result.Failure(th);
                    }
                    if (failure instanceof Result.Failure) {
                        failure = null;
                    }
                    androidx.compose.ui.graphics.a0 a0Var = (androidx.compose.ui.graphics.a0) failure;
                    if (a0Var != null) {
                        arrayList.add(a0Var);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (!androidx.compose.ui.graphics.a0.d(((androidx.compose.ui.graphics.a0) obj).f7017a, androidx.compose.ui.graphics.a0.f7014j)) {
                        arrayList2.add(obj);
                    }
                }
                i0Var.t0(arrayList2);
                objU = arrayList2;
            }
            List list2 = (List) objU;
            if (list.isEmpty()) {
                i0Var.j0(2016741220);
                i0Var.j0(468356887);
                z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                androidx.compose.ui.graphics.a0 a0VarM = com.swiggy.gandalf.widgets.v2.h.m(wVar.k0(), i0Var, 468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                m0VarW = com.moengage.pushbase.a.z(kotlin.collections.a0.j(a0VarM, new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, wVar2.k0(), 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                i0Var.s(false);
            } else {
                if (list2.size() >= 2) {
                    i0Var.j0(2016751979);
                    i0Var.s(false);
                    switch (s.b[orientation.ordinal()]) {
                        case 1:
                            m0VarW = com.moengage.pushbase.a.W(list2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                            break;
                        case 2:
                            m0VarW = com.moengage.pushbase.a.W(CollectionsKt.n0(list2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                            break;
                        case 3:
                            m0VarW = com.moengage.pushbase.a.z(list2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                            break;
                        case 4:
                            m0VarW = com.moengage.pushbase.a.z(CollectionsKt.n0(list2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                            break;
                        case 5:
                            m0Var = new androidx.compose.ui.graphics.m0(0, 0L, 9187343241974906880L, null, list2);
                            m0VarW = m0Var;
                            break;
                        case 6:
                            m0VarW = new androidx.compose.ui.graphics.m0(0, 0L, 9187343241974906880L, null, CollectionsKt.n0(list2));
                            break;
                        case 7:
                            m0Var = new androidx.compose.ui.graphics.m0(0, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))), null, list2);
                            m0VarW = m0Var;
                            break;
                        case 8:
                            m0Var = new androidx.compose.ui.graphics.m0(0, (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY))), null, list2);
                            m0VarW = m0Var;
                            break;
                        default:
                            androidx.work.impl.model.p.j();
                            break;
                    }
                    return;
                }
                i0Var.j0(2016748106);
                i0Var.s(false);
                long j2 = androidx.compose.ui.graphics.a0.f7014j;
                m0VarW = com.moengage.pushbase.a.z(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(j2), new androidx.compose.ui.graphics.a0(j2)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            }
            String str4 = (str2 == null || str2.length() <= 0) ? null : str2;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.c(androidx.compose.ui.draw.n.a(n2.g(nVar, 16.0f), androidx.compose.foundation.shape.g.b(6.0f)), m0VarW, null, 6), 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, str4 == null ? 0.0f : 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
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
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            int i4 = i3 >> 12;
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_star, i0Var, 0), null, n2.o(nVar, 9.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(textColor, i0Var), 5), i0Var, 440, 56);
            n1.a(i0Var, n2.s(nVar, 2.0f));
            com.facebook.internal.x.g(str, textStyleV2, textColor2, null, 1, null, 1, false, null, false, null, null, null, i0Var, (i3 & 14) | 1597440 | ((i3 >> 18) & 112) | ((i3 >> 9) & 896), 0, 8104);
            i0Var = i0Var;
            if (str4 == null) {
                i0Var.j0(-397005344);
            } else {
                com.swiggy.assure.v1.x0.t(i0Var, -397005343, nVar, 2.0f, i0Var);
                com.facebook.internal.x.g(str4, textStyleV3, textColor3, null, 1, null, 1, false, null, false, null, null, null, i0Var, ((i3 >> 21) & 112) | 1597440 | (i4 & 896), 0, 8104);
                i0Var = i0Var;
            }
            i0Var.s(false);
            i0Var.s(true);
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new r(str, str2, list, orientation, textColor, textColor2, textColor3, textStyleV2, textStyleV3, z, i2, 1);
        }
    }

    public static final void g(String str, GridDishFirstDietaryType gridDishFirstDietaryType, androidx.compose.runtime.m mVar, int i2) {
        Map mapB;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1726125082);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2 | (i0Var.e(gridDishFirstDietaryType.ordinal()) ? 32 : 16);
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            Integer numK = k(gridDishFirstDietaryType);
            androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
            if (numK != null) {
                d1.a(dVar, "compact_dietary_icon", " ");
                dVar.c(" ");
            }
            dVar.c(str);
            androidx.compose.ui.text.h hVarJ = dVar.j();
            if (numK == null) {
                i0Var.j0(-650683826);
                i0Var.s(false);
                mapB = kotlin.collections.p0.c();
            } else {
                i0Var.j0(-650629607);
                mapB = kotlin.collections.o0.b(new Pair("compact_dietary_icon", new b1(new androidx.compose.ui.text.e0(7, com.google.android.gms.dynamite.f.F0(4294967296L, 12.0f), com.google.android.gms.dynamite.f.F0(4294967296L, 12.0f)), androidx.compose.runtime.internal.g.d(1184602076, new in.swiggy.android.widget.entity.masthead.compose.i(i4, numK, context), i0Var))));
                i0Var.s(false);
            }
            Map map = mapB;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
            TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            androidx.compose.ui.q qVarH = n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1, androidx.compose.ui.n.b);
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(28);
                i0Var.t0(objU);
            }
            com.facebook.internal.x.d(androidx.compose.ui.semantics.r.a(qVarH, (Function1) objU), hVarJ, textStyleV2, textColor, 2, null, 2, false, null, map, false, i0Var, 1600896, 1440);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q(str, gridDishFirstDietaryType, i2, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [boolean, int] */
    public static final void h(in.swiggy.android.widget.grid.dish.first.compose.kit.m mVar, androidx.compose.ui.q qVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, androidx.compose.runtime.m mVar2, int i2) {
        androidx.compose.ui.q qVar2;
        androidx.compose.runtime.i0 i0Var;
        ?? r6;
        float f2;
        boolean z;
        androidx.compose.ui.n nVar;
        boolean z2;
        androidx.compose.runtime.i0 i0Var2;
        androidx.compose.runtime.i0 i0Var3;
        mVar.getClass();
        String str = mVar.f72209d;
        androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar2;
        i0Var4.l0(-2055238973);
        int i3 = i2 | (i0Var4.g(mVar) ? 4 : 2) | 48 | (i0Var4.i(function0) ? 256 : 128) | (i0Var4.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var4.i(function2) ? 16384 : 8192) | (i0Var4.i(function3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var4.Z(i3 & 1, (74899 & i3) != 74898)) {
            boolean z3 = mVar.q;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarI = n2.i(mVar.s ? 175.0f : 153.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.s(in.swiggy.android.widget.compose.kit.e.j(nVar2, "grid_dish_compact_item"), 94.0f));
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var4, 0);
            int iHashCode = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM = i0Var4.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var4, qVarI);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function4);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var4, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var4, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var4, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var4, qVarD, androidx.compose.ui.node.f.f7794d);
            b(mVar, function0, function1, function2, function3, i0Var4, i3 & 524174);
            n1.a(i0Var4, n2.g(nVar2, 8.0f));
            g(mVar.f72207a, mVar.f72210e, i0Var4, 0);
            n1.a(i0Var4, n2.g(nVar2, 4.0f));
            d(mVar.b, mVar.f72208c, str, i0Var4, 0);
            String str2 = mVar.f72213h;
            String str3 = null;
            String str4 = (str2 == null || str2.length() <= 0) ? null : str2;
            if (str4 == null) {
                i0Var4.j0(-1952593293);
                r6 = 0;
                i0Var4.s(false);
                z = z3;
                z2 = true;
                i0Var2 = i0Var4;
                nVar = nVar2;
            } else {
                r6 = 0;
                i0Var4.j0(-1952593292);
                if (z3) {
                    f2 = (str == null || StringsKt.T(str)) ? 4.0f : 6.0f;
                } else {
                    f2 = 2.0f;
                }
                n1.a(i0Var4, n2.g(nVar2, f2));
                z = z3;
                nVar = nVar2;
                z2 = true;
                f(str4, mVar.f72214i, mVar.f72215j, mVar.f72216k, mVar.f72217l, mVar.f72218m, mVar.n, mVar.o, mVar.p, mVar.q, i0Var4, 0);
                androidx.compose.runtime.i0 i0Var5 = i0Var4;
                i0Var5.s(false);
                i0Var2 = i0Var5;
            }
            if (str4 == null && z) {
                i0Var2.j0(-1951572338);
                com.swiggy.gandalf.widgets.v2.h.D(nVar, (str == null || StringsKt.T(str)) ? 4.0f : 6.0f, i0Var2, r6);
            } else {
                i0Var2.j0(-1960166871);
                i0Var2.s(r6);
            }
            String str5 = mVar.r;
            if (str5 != null && str5.length() > 0) {
                str3 = str5;
            }
            if (str3 == null) {
                i0Var2.j0(-1951128171);
                i0Var3 = i0Var2;
            } else {
                i0Var2.j0(-1951128170);
                n1.a(i0Var2, n2.g(nVar, z ? 8.0f : 4.0f));
                androidx.compose.ui.q qVarG = n2.g(n2.s(nVar, 14.0f), 1.0f);
                i0Var2.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(r6);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarG, wVar.K(), androidx.compose.ui.graphics.i0.b), i0Var2, r6);
                n1.a(i0Var2, n2.g(nVar, 4.0f));
                androidx.compose.runtime.i0 i0Var6 = i0Var2;
                com.facebook.internal.x.g(str3, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var6, 1597872, 0, 8104);
                i0Var3 = i0Var6;
            }
            i0Var3.s(r6);
            i0Var3.s(z2);
            qVar2 = nVar;
            i0Var = i0Var3;
        } else {
            androidx.compose.runtime.i0 i0Var7 = i0Var4;
            i0Var7.c0();
            qVar2 = qVar;
            i0Var = i0Var7;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.f(mVar, qVar2, function0, function1, function2, function3, i2, 10);
        }
    }

    public static final void i(String str, String str2, androidx.compose.runtime.m mVar, int i2) {
        TextColor textColor;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(969185601);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            Float fG = kotlin.text.w.g(str);
            if (fG == null || fG.floatValue() < 4.0f) {
                Float fG2 = kotlin.text.w.g(str);
                textColor = (fG2 == null || fG2.floatValue() < 3.0f) ? TextColor.RATING_LOW : TextColor.RATING_VERY_GOOD;
            } else {
                textColor = TextColor.RATING_EXCELLENT;
            }
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG = n2.g(nVar, 22.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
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
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_star, i0Var, 0), null, n2.o(nVar, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(textColor, i0Var), 5), i0Var, 440, 56);
            n1.a(i0Var, n2.s(nVar, 2.0f));
            i0Var = i0Var;
            com.facebook.internal.x.g(str, TextStyleV2.BODY3_NEUTRAL_BOLD, textColor, null, 1, null, 1, false, null, false, null, null, null, i0Var, (i3 & 14) | 1597488, 0, 8104);
            String str3 = (str2 == null || str2.length() <= 0) ? null : str2;
            if (str3 == null) {
                i0Var.j0(-332246462);
            } else {
                com.swiggy.assure.v1.x0.t(i0Var, -332246461, nVar, 2.0f, i0Var);
                com.facebook.internal.x.g(str3, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 1, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.ui.tooling.a(i2, 6, str, str2);
        }
    }

    public static final void j(String str, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(58058669);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(str) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            com.facebook.internal.x.g(str, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 1, null, 1, false, null, false, null, null, androidx.compose.ui.text.style.k.f8661d, i0Var, (i3 & 14) | 1597872, 384, 4008);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets.b(str, i2, 5);
        }
    }

    public static final Integer k(GridDishFirstDietaryType gridDishFirstDietaryType) {
        int i2 = s.f72338a[gridDishFirstDietaryType.ordinal()];
        if (i2 == 1) {
            return Integer.valueOf(in.swiggy.android.dls.i.dls_ic_veg_12dp);
        }
        if (i2 == 2) {
            return Integer.valueOf(in.swiggy.android.dls.i.dls_ic_non_veg_12dp);
        }
        if (i2 == 3) {
            return Integer.valueOf(in.swiggy.android.dls.i.dls_ic_egg_12dp);
        }
        if (i2 == 4) {
            return null;
        }
        androidx.work.impl.model.p.j();
        return null;
    }
}
