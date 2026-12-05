package in.swiggy.android.widget.compact.item.v2.compose;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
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
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.foundation.text.b1;
import androidx.compose.foundation.text.d1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.v1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.o;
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
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.address.formV2.ui.e0;
import in.swiggy.android.compose.screen.host.k7;
import in.swiggy.android.compose.screen.host.sf;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.addbutton.u;
import in.swiggy.android.dls.addbutton.v;
import in.swiggy.android.dls.compose.theme.DlsTextV2RenderingMode;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.compact.item.v2.compose.kit.CompactItemV2DietaryClassification;
import in.swiggy.android.widget.compact.item.v2.compose.kit.CompactItemV2OfferKind;
import in.swiggy.android.widget.compact.item.v2.compose.kit.CompactItemV2RatingLayout;
import in.swiggy.android.widget.compact.item.v2.compose.kit.h;
import in.swiggy.android.widget.compact.item.v2.compose.kit.i;
import in.swiggy.android.widget.compact.item.v2.compose.kit.j;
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
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class g {
    public static final void a(j jVar, Function1 function1, q qVar, m mVar, int i2) {
        int i3;
        q qVar2;
        jVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-77555394);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(jVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function1) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            n nVar = n.b;
            q qVarG = h2.g(k.o(n2.i(175.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.c(n2.s(nVar, 158.0f), 1.0f)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), "compact_item_v2:" + jVar.f69823d);
            int i5 = i4 & 14;
            boolean z = i5 == 4;
            Object objU = i0Var.U();
            if (z || objU == l.f6605a) {
                objU = new in.swiggy.android.swiggylynx.webchromeclient.a(jVar, 22);
                i0Var.t0(objU);
            }
            q qVarB = r.b(qVarG, false, (Function1) objU);
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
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
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            h(jVar, function1, i0Var, i4 & 126);
            f(jVar, i0Var, i5);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(jVar, function1, qVar2, i2, 1);
        }
    }

    public static final void b(j jVar, Function1 function1, q qVar, m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1243421779);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(jVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(jVar.z, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            v vVar = new v(u.f43985c);
            int i4 = i3 & 112;
            boolean zG = (i4 == 32) | i0Var.g(y2VarCollectAsStateWithLifecycle);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (zG || objU == w0Var) {
                objU = new in.swiggy.android.composer.feature.voiceSearch.ui.e(function1, y2VarCollectAsStateWithLifecycle, 1);
                i0Var.t0(objU);
            }
            Function0 function0 = (Function0) objU;
            boolean z = i4 == 32;
            Object objU2 = i0Var.U();
            if (z || objU2 == w0Var) {
                objU2 = new in.swiggy.address.formV2.ui.common.d(24, function1);
                i0Var.t0(objU2);
            }
            Function0 function2 = (Function0) objU2;
            boolean z2 = i4 == 32;
            Object objU3 = i0Var.U();
            if (z2 || objU3 == w0Var) {
                objU3 = new in.swiggy.address.formV2.ui.common.d(25, function1);
                i0Var.t0(objU3);
            }
            in.swiggy.android.dls.addbutton.g gVar = new in.swiggy.android.dls.addbutton.g(vVar, function0, function2, (Function0) objU3, "", ((Number) y2VarCollectAsStateWithLifecycle.getValue()).intValue(), null, ItemEmphasis.LOW, null, jVar.y ? AddItemButtonV2Variant.DROP_SHADOW : AddItemButtonV2Variant.DEFAULT, null, null, null, null, null, null, null, 260928);
            int iIntValue = ((Number) y2VarCollectAsStateWithLifecycle.getValue()).intValue();
            String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.dls.componentkit.l.dls_ck_add_item_description, new Object[]{jVar.f69824e, ""}, i0Var);
            q qVarG = h2.g(qVar, "compact_item_v2_add:" + jVar.f69823d);
            Object objU4 = i0Var.U();
            if (objU4 == w0Var) {
                objU4 = new in.swiggy.android.viewmodels.g(10);
                i0Var.t0(objU4);
            }
            q qVarB = r.b(qVarG, false, (Function1) objU4);
            int iIntValue2 = ((Number) y2VarCollectAsStateWithLifecycle.getValue()).intValue();
            q qVarC = n.b;
            if (iIntValue2 == 0) {
                i0Var.j0(-1313142511);
                boolean z3 = i4 == 32;
                Object objU5 = i0Var.U();
                if (z3 || objU5 == w0Var) {
                    objU5 = new in.swiggy.address.formV2.ui.common.d(26, function1);
                    i0Var.t0(objU5);
                }
                qVarC = in.swiggy.android.widget.compose.kit.e.c(qVarC, (Function0) objU5);
                i0Var.s(false);
            } else {
                i0Var.j0(-1312983233);
                i0Var.s(false);
            }
            in.swiggy.android.dls.compose.addbutton.n.d(gVar, iIntValue, qVarB.then(qVarC), null, strZ, i0Var, 24584, 8);
            i0Var = i0Var;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(jVar, function1, qVar, i2, 0);
        }
    }

    public static final void c(final in.swiggy.android.widget.compact.item.v2.compose.kit.f fVar, final q qVar, m mVar, final int i2) {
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
        i0Var.l0(-2090022907);
        int i4 = (i2 & 6) == 0 ? (i0Var.g(fVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i4 |= i0Var.g(qVar) ? 32 : 16;
        }
        final int i5 = 0;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            float f2 = fVar.f69798a;
            int i6 = fVar.f69807k;
            Integer num = fVar.f69804h;
            List list = fVar.f69802f;
            if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.compact.item.v2.compose.e
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i7 = i5;
                            m mVar2 = (m) obj;
                            ((Integer) obj2).intValue();
                            switch (i7) {
                                case 0:
                                    g.c(fVar, qVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                default:
                                    g.c(fVar, qVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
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
            float f3 = fVar.f69809m;
            androidx.compose.foundation.shape.f fVarC = androidx.compose.foundation.shape.g.c(f3, f3, fVar.q ? 0.0f : f3, f3);
            String str2 = fVar.p ? String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f2)}, 1)) : NumberFormat.getNumberInstance().format(Float.valueOf(f2));
            if (num != null) {
                i0Var.j0(269445262);
                jB = androidx.compose.ui.text.android.k.e(fVar.f69799c, i0Var);
                i0Var.s(false);
            } else {
                i0Var.j0(269501868);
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
            androidx.compose.runtime.j.r(i0Var, z0VarD, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function7 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function7);
            Function1 function8 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function9);
            boolean zIsEmpty = list.isEmpty();
            n nVar2 = n.b;
            w wVar = w.f3660a;
            if (zIsEmpty) {
                i0Var.j0(1404254850);
                function1 = function8;
                function2 = function9;
                nVar = nVar2;
                function3 = function6;
                p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_preview_gradient_container, i0Var, 0), null, wVar.b(nVar2), null, o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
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
                    i0Var.j0(1404645977);
                    q qVarB = wVar.b(nVar);
                    switch (f.b[fVar.f69803g.ordinal()]) {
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
                i0Var.j0(1376327415);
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
            androidx.compose.runtime.j.r(i0Var, i2VarA, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            Function1 function10 = function1;
            androidx.activity.a.u(iHashCode2, i0Var, function7, i0Var, function10);
            Function2 function11 = function2;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function11);
            i iVar = fVar.n;
            q qVarO = n2.o(k.n(nVar, iVar.f69819a, iVar.b, iVar.f69820c, iVar.f69821d), fVar.f69808l);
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
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function7, i0Var, function10);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function11);
            if (num != null) {
                i0Var.j0(1170195166);
                z2 = false;
                p.a(com.google.android.play.core.appupdate.b.A0(num.intValue(), i0Var, 0), null, n2.f3607c, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(j2, 5), i0Var, 440, 56);
                i0Var.s(false);
            } else {
                i0Var.j0(1170500888);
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
            TextStyleV2 textStyleV2 = fVar.f69805i;
            if (textStyleV2 == null) {
                textStyleV2 = TextStyleV2.BODY3_NEUTRAL_BOLD;
            }
            TextColor textColor = fVar.f69800d;
            i iVar2 = fVar.o;
            boolean z3 = z2;
            String str3 = str;
            x.g(str2, textStyleV2, textColor, k.n(nVar, iVar2.f69819a, iVar2.b, iVar2.f69820c, iVar2.f69821d), 0, null, 0, false, null, false, null, null, null, i0Var, 0, 0, 8176);
            i0Var = i0Var;
            String str4 = fVar.b;
            String str5 = (str4 == null || str4.length() <= 0) ? str3 : str4;
            if (str5 == null) {
                i0Var.j0(924602768);
            } else {
                i0Var.j0(924602769);
                TextStyleV2 textStyleV3 = fVar.f69806j;
                if (textStyleV3 == null) {
                    textStyleV3 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                }
                x.g(str5, textStyleV3, fVar.f69801e, k.o(nVar, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 1, null, 2, false, null, false, null, null, null, i0Var, 1600512, 0, 8096);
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
            y1VarW2.f6839d = new Function2() { // from class: in.swiggy.android.widget.compact.item.v2.compose.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    int i8 = i3;
                    m mVar2 = (m) obj2;
                    ((Integer) obj3).intValue();
                    switch (i8) {
                        case 0:
                            g.c(fVar, qVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            g.c(fVar, qVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void d(q qVar, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(514964806);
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
                k7 k7Var = new k7(4, jA, jJ0);
                i0Var.t0(k7Var);
                objU = k7Var;
            }
            f2.c(qVar, (Function1) objU, i0Var, i3 & 14);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(qVar, i2, 11);
        }
    }

    public static final void e(int i2, m mVar, q qVar, String str, String str2, String str3, boolean z) {
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1198655116);
        int i3 = i2 | (i0Var2.g(str) ? 4 : 2) | (i0Var2.h(z) ? 32 : 16) | (i0Var2.g(str2) ? 256 : 128) | (i0Var2.g(str3) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var2.Z(i3 & 1, (i3 & 9363) != 9362)) {
            boolean z2 = (str2 == null || str2.length() == 0 || str3 == null || str3.length() == 0) ? false : true;
            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function5);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            n nVar = n.b;
            q qVarD2 = androidx.compose.ui.j.d(i0Var2, nVar);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function5);
            d(w.f3660a.b(nVar), i0Var2, 0);
            x.g(str, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, k.n(nVar, 3.0f, 3.0f, 7.0f, 3.0f), 0, null, 0, false, null, false, null, null, z ? androidx.compose.ui.text.style.k.f8661d : androidx.compose.ui.text.style.k.b, i0Var2, (i3 & 14) | 3504, 0, 4080);
            i0Var = i0Var2;
            i0Var.s(true);
            if (z2) {
                i0Var.j0(-1931855027);
                in.swiggy.android.dls.compose.theme.j.a(DlsTextV2RenderingMode.Legacy, androidx.compose.runtime.internal.g.d(754454614, new androidx.compose.ui.tooling.a(str2, str3, 3), i0Var), i0Var, 54, 0);
            } else {
                i0Var.j0(-1952347174);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d(str, z, str2, str3, qVar, i2);
        }
    }

    public static final void f(j jVar, m mVar, int i2) {
        int i3;
        String strA;
        int i4;
        String str;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1216290540);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(jVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            n nVar = n.b;
            q qVarO = k.o(n2.s(nVar, 148.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            Object objU = i0Var.U();
            if (objU == l.f6605a) {
                objU = new in.swiggy.android.viewmodels.g(11);
                i0Var.t0(objU);
            }
            q qVarA = r.a(qVarO, (Function1) objU);
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarA);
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
            CompactItemV2DietaryClassification compactItemV2DietaryClassification = jVar.f69826g;
            int[] iArr = f.f69747a;
            int i5 = iArr[compactItemV2DietaryClassification.ordinal()];
            if (i5 == 1) {
                i0Var.j0(860587021);
                strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.dls.componentkit.l.dls_ck_dietary_veg);
                i0Var.s(false);
            } else {
                if (i5 != 2) {
                    throw defpackage.w.y(860583879, i0Var, false);
                }
                i0Var.j0(860591185);
                strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.dls.componentkit.l.dls_ck_dietary_non_veg);
                i0Var.s(false);
            }
            int i6 = iArr[jVar.f69826g.ordinal()];
            if (i6 == 1) {
                i4 = in.swiggy.android.dls.i.dls_ic_veg_12dp;
            } else {
                if (i6 != 2) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                i4 = in.swiggy.android.dls.i.dls_ic_non_veg_12dp;
            }
            long jP = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).p(12.0f);
            androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
            d1.a(dVar, "compact-item-v2-dietary", strA);
            dVar.c(" ");
            dVar.c(jVar.f69824e);
            x.d(n2.e(nVar, 1.0f), dVar.j(), TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, 2, null, 2, false, null, o0.b(new Pair("compact-item-v2-dietary", new b1(new androidx.compose.ui.text.e0(7, jP, jP), androidx.compose.runtime.internal.g.d(6586644, new sf(i4, 3), i0Var)))), false, i0Var, 1600902, 1440);
            int i7 = i3 & 14;
            l(jVar, k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (jVar.f69832m == null || jVar.n != CompactItemV2RatingLayout.GRADIENT) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var, i7);
            j(jVar, k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (jVar.r != CompactItemV2OfferKind.DEAL_RUSH || (str = jVar.f69828i) == null || StringsKt.T(str)) ? 6.0f : 5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var, i7);
            in.swiggy.android.widget.compact.item.v2.compose.kit.g gVar = jVar.s;
            if (gVar == null) {
                i0Var.j0(911060434);
            } else {
                i0Var.j0(911060435);
                g(gVar, jVar.t, k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var, 384);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.m(jVar, i2, 15);
        }
    }

    public static final void g(in.swiggy.android.widget.compact.item.v2.compose.kit.g gVar, p0 p0Var, q qVar, m mVar, int i2) {
        TextColor textColor;
        i0 i0Var;
        long jB;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1142759173);
        int i3 = i2 | (i0Var2.g(gVar) ? 4 : 2) | (i0Var2.i(p0Var) ? 32 : 16);
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(p0Var, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, (i3 >> 3) & 14, 7);
            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            List listJ = kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(context.getColor(gVar.f69815g))), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(context.getColor(gVar.f69816h))));
            TextColor textColor2 = gVar.f69813e;
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            q qVarN = k.n(p.c(androidx.compose.ui.draw.n.a(n2.g(n2.e(qVar, 1.0f), 23.0f), androidx.compose.foundation.shape.g.a(50)), com.moengage.pushbase.a.z(listJ, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), 4.0f, 5.0f, 4.0f, 4.0f);
            i2 i2VarA = g2.a(k.f3586a, fVar, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVarN);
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
            boolean zBooleanValue = ((Boolean) y2VarCollectAsStateWithLifecycle.getValue()).booleanValue();
            n nVar = n.b;
            if (zBooleanValue) {
                textColor = textColor2;
                i0Var = i0Var2;
                i0Var.j0(249871297);
            } else {
                i0Var2.j0(283561632);
                androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_ic_lock_primary, i0Var2, 0);
                int i4 = gVar.f69814f;
                TypedValue typedValue = new TypedValue();
                if (context.getTheme().resolveAttribute(i4, typedValue, true)) {
                    int i5 = typedValue.resourceId;
                    jB = i5 != 0 ? androidx.compose.ui.graphics.i0.b(context.getColor(i5)) : androidx.compose.ui.graphics.i0.b(typedValue.data);
                } else {
                    jB = androidx.compose.ui.graphics.a0.f7014j;
                }
                textColor = textColor2;
                p.a(cVarA0, null, k.o(n2.g(n2.s(k.o(nVar, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 11.0f), 14.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 7), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(jB, 5), i0Var2, 440, 56);
                i0Var = i0Var2;
            }
            i0Var.s(false);
            i0Var2 = i0Var;
            TextColor textColor3 = textColor;
            x.g(gVar.f69810a, TextStyleV2.OVERLINE_NEUTRAL_BOLD, textColor3, k.o(nVar, ((Boolean) y2VarCollectAsStateWithLifecycle.getValue()).booleanValue() ? 2.0f : 0.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 0, false, null, false, null, null, null, i0Var2, 805330992, 0, 7648);
            n1.a(i0Var2, p.d(n2.g(n2.s(k.o(nVar, 3.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1.0f), 14.0f), androidx.compose.ui.graphics.a0.c(0.28f, androidx.compose.ui.text.android.k.e(textColor3, i0Var2), 14), androidx.compose.ui.graphics.i0.b));
            x.g(((Boolean) y2VarCollectAsStateWithLifecycle.getValue()).booleanValue() ? gVar.f69811c : gVar.b, TextStyleV2.CAPTION_NEUTRAL_BOLD, textColor3, k.o(new r1(1.0f, true), 3.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 2, false, null, false, null, null, null, i0Var2, 806903856, 0, 7584);
            i0Var2.s(true);
        } else {
            i0Var2.c0();
        }
        y1 y1VarW = i0Var2.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.feature.landing.service.b(gVar, p0Var, qVar, i2, 10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    public static final void h(j jVar, Function1 function1, m mVar, int i2) {
        int i3;
        j jVar2;
        Function1 function2;
        i0 i0Var;
        ?? r1;
        Function1 function3;
        Function2 function4;
        Function2 function5;
        Object obj;
        float f2;
        v1 v1Var;
        i0 i0Var2;
        Function0 function0;
        Function2 function6;
        Function0 function7;
        n nVar;
        Function2 function8;
        w wVar;
        boolean z;
        i0 i0Var3;
        boolean z2;
        boolean z3;
        n nVar2;
        w wVar2;
        i0 i0Var4;
        boolean z4;
        Drawable drawableMutate;
        i0 i0Var5 = (i0) mVar;
        i0Var5.l0(235524882);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var5.g(jVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var5.i(function1) ? 32 : 16;
        }
        int i4 = i3;
        if (i0Var5.Z(i4 & 1, (i4 & 19) != 18)) {
            View view = (View) i0Var5.k(AndroidCompositionLocals_androidKt.f7936f);
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(16.0f);
            Object objU = i0Var5.U();
            Object obj2 = l.f6605a;
            if (objU == obj2) {
                objU = androidx.camera.camera2.internal.l.e(i0Var5);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            n nVar3 = n.b;
            q qVarO = n2.o(nVar3, 148.0f);
            i0Var5.j0(468356887);
            v1 v1Var2 = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var5.k(v1Var2);
            i0Var5.s(false);
            q qVarF = p.f(qVarO, 1.0f, wVar3.m1(), fVarB);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var5.T);
            androidx.compose.runtime.internal.k kVarM = i0Var5.m();
            q qVarD = androidx.compose.ui.j.d(i0Var5, qVarF);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function9 = androidx.compose.ui.node.f.b;
            i0Var5.n0();
            if (i0Var5.S) {
                i0Var5.l(function9);
            } else {
                i0Var5.w0();
            }
            Function2 function10 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var5, z0VarD, function10);
            Function2 function11 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var5, kVarM, function11);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function12 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var5, numValueOf, function12);
            Function1 function13 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var5, function13);
            Function2 function14 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var5, qVarD, function14);
            w wVar4 = w.f3660a;
            q qVarB = wVar4.b(nVar3);
            boolean zI = i0Var5.i(view) | ((i4 & 112) == 32);
            Object objU2 = i0Var5.U();
            if (zI || objU2 == obj2) {
                objU2 = new in.swiggy.android.widget.compact.item.compose.e(5, view, function1);
                i0Var5.t0(objU2);
            }
            q qVarI = p.i(qVarB, lVar, null, false, null, null, (Function0) objU2, 28);
            Object objU3 = i0Var5.U();
            if (objU3 == obj2) {
                objU3 = new in.swiggy.android.viewmodels.g(12);
                i0Var5.t0(objU3);
            }
            q qVarA = r.a(qVarI, (Function1) objU3);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var5.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var5.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var5, qVarA);
            i0Var5.n0();
            if (i0Var5.S) {
                i0Var5.l(function9);
            } else {
                i0Var5.w0();
            }
            androidx.compose.runtime.j.r(i0Var5, z0VarD2, function10);
            androidx.compose.runtime.j.r(i0Var5, kVarM2, function11);
            androidx.activity.a.u(iHashCode2, i0Var5, function12, i0Var5, function13);
            androidx.compose.runtime.j.r(i0Var5, qVarD2, function14);
            k0 k0Var = n2.f3607c;
            q qVarA2 = androidx.compose.ui.draw.n.a(k0Var, fVarB);
            i0Var5.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar5 = (in.swiggy.android.dls.compose.theme.w) i0Var5.k(v1Var2);
            i0Var5.s(false);
            long jR0 = wVar5.r0();
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            i0 i0Var6 = i0Var5;
            n1.a(i0Var6, p.d(qVarA2, jR0, u0Var));
            h hVar = jVar.f69825f;
            boolean z5 = jVar.u;
            if (hVar == null) {
                i0Var6.j0(-1807355215);
                i0Var6.s(false);
                r1 = 0;
                function3 = function13;
                function5 = function11;
                obj = obj2;
                v1Var = v1Var2;
                function4 = function12;
                f2 = 16.0f;
                i0Var2 = i0Var6;
            } else {
                i0Var6.j0(-1807355214);
                r1 = 0;
                function3 = function13;
                function4 = function12;
                function5 = function11;
                obj = obj2;
                f2 = 16.0f;
                v1Var = v1Var2;
                in.swiggy.android.dls.compose.imagecard.g.b(hVar.f69817a, hVar.b, k0Var, com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_placeholder_vertical_listing, i0Var6, 0), null, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, !z5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var6, 1798528, 16128);
                i0 i0Var7 = i0Var6;
                i0Var7.s(false);
                i0Var2 = i0Var7;
            }
            String str = jVar.o;
            String str2 = (str == null || str.length() <= 0) ? null : str;
            if (str2 == null) {
                i0Var2.j0(-1806625661);
                i0Var2.s(r1);
                nVar = nVar3;
                function7 = function9;
                function8 = function10;
                function6 = function5;
                wVar = wVar4;
                z = true;
                i0Var3 = i0Var2;
            } else {
                i0Var2.j0(-1806625660);
                androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
                q qVarA3 = androidx.compose.ui.draw.n.a(n2.g(n2.e(r30.a(r31, androidx.compose.ui.b.b), 1.0f), 22.0f), androidx.compose.foundation.shape.g.d(f2, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12));
                i0Var2.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar6 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(v1Var);
                i0Var2.s(r1);
                q qVarM = k.m(6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, p.d(qVarA3, wVar6.f(), u0Var));
                i2 i2VarA = g2.a(k.f3589e, fVar, i0Var2, 54);
                int iHashCode3 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarM);
                i0Var2.n0();
                if (i0Var2.S) {
                    function0 = function9;
                    i0Var2.l(function0);
                } else {
                    function0 = function9;
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, i2VarA, function10);
                Function2 function15 = function5;
                androidx.compose.runtime.j.r(i0Var2, kVarM3, function15);
                androidx.activity.a.u(iHashCode3, i0Var2, function4, i0Var2, function3);
                androidx.compose.runtime.j.r(i0Var2, qVarD3, function14);
                function6 = function15;
                p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_overlay_image, i0Var2, r1), null, n2.o(r31, 10.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 440, 120);
                function7 = function0;
                i0 i0Var8 = i0Var2;
                nVar = r31;
                function8 = function10;
                wVar = r30;
                x.g(str2, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, k.o(r31, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 2, false, null, false, null, null, null, i0Var8, 1600944, 0, 8096);
                i0 i0Var9 = i0Var8;
                z = true;
                i0Var9.s(true);
                i0Var9.s(r1);
                i0Var3 = i0Var9;
            }
            if (z5 == 0) {
                i0Var3.j0(1188700706);
                String str3 = jVar.v;
                String str4 = (str3 == null || str3.length() <= 0) ? null : str3;
                if (str4 == null) {
                    i0Var3.j0(-1804983777);
                    i0Var3.s(r1);
                    z2 = r1;
                    z3 = z;
                    nVar2 = nVar;
                    wVar2 = wVar;
                    i0Var4 = i0Var3;
                } else {
                    i0Var3.j0(-1804983776);
                    int i5 = in.swiggy.dls.componentkit.f.dls_ck_bottom_overlay_shape;
                    Context context = (Context) i0Var3.k(AndroidCompositionLocals_androidKt.b);
                    boolean zG = i0Var3.g(context) | i0Var3.e(i5);
                    Object objU4 = i0Var3.U();
                    if (zG || objU4 == obj) {
                        Drawable drawable = context.getDrawable(i5);
                        Object aVar = (drawable == null || (drawableMutate = drawable.mutate()) == null) ? null : new a(drawableMutate);
                        i0Var3.t0(aVar);
                        objU4 = aVar;
                    }
                    a aVar2 = (a) objU4;
                    androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6885h;
                    n nVar4 = nVar;
                    w wVar7 = wVar;
                    q qVarG = n2.g(n2.e(wVar7.a(nVar4, gVar2), 1.0f), 47.0f);
                    z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar2, r1);
                    int iHashCode4 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var3.m();
                    q qVarD4 = androidx.compose.ui.j.d(i0Var3, qVarG);
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function7);
                    } else {
                        i0Var3.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var3, z0VarD3, function8);
                    androidx.compose.runtime.j.r(i0Var3, kVarM4, function6);
                    androidx.activity.a.u(iHashCode4, i0Var3, function4, i0Var3, function3);
                    androidx.compose.runtime.j.r(i0Var3, qVarD4, function14);
                    if (aVar2 == null) {
                        i0Var3.j0(-2092025522);
                        i0Var3.s(r1);
                        wVar2 = wVar7;
                    } else {
                        i0Var3.j0(-2092025521);
                        wVar2 = wVar7;
                        p.a(aVar2, null, wVar2.b(nVar4), null, o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var3, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                        i0Var3.s(r1);
                    }
                    i0 i0Var10 = i0Var3;
                    z3 = z;
                    nVar2 = nVar4;
                    x.g(str4, TextStyleV2.CAPTION_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, k.l(nVar4, 8.0f, 8.0f), 2, null, 2, false, null, false, null, null, null, i0Var10, 1600944, 0, 8096);
                    i0 i0Var11 = i0Var10;
                    i0Var11.s(z3);
                    z2 = 0;
                    i0Var11.s(false);
                    i0Var4 = i0Var11;
                }
            } else {
                z2 = r1;
                z3 = z;
                nVar2 = nVar;
                wVar2 = wVar;
                i0Var3.j0(-1814941348);
                i0Var4 = i0Var3;
            }
            i0Var4.s(z2);
            i0Var4.s(z3);
            if (z5) {
                i0Var4.j0(1863086344);
                q qVarA4 = wVar2.a(nVar2, androidx.compose.ui.b.f6886i);
                jVar2 = jVar;
                function2 = function1;
                b(jVar2, function2, n1.g(qVarA4, -6.0f, jVar2.x ? -2.0f : -5.0f), i0Var4, i4 & 126);
                z4 = false;
            } else {
                z4 = false;
                jVar2 = jVar;
                function2 = function1;
                i0Var4.j0(1851467606);
            }
            i0Var4.s(z4);
            i0Var4.s(z3);
            i0Var = i0Var4;
        } else {
            jVar2 = jVar;
            function2 = function1;
            i0Var5.c0();
            i0Var = i0Var5;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.e0(jVar2, function2, i2, 15);
        }
    }

    public static final void i(j jVar, q qVar, m mVar, int i2) {
        int i3;
        q qVar2;
        c cVar;
        y1 y1VarW;
        Float fG;
        TextColor textColor;
        i0 i0Var = (i0) mVar;
        i0Var.l0(611811559);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(jVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            String str = jVar.f69830k;
            if (str == null || (fG = kotlin.text.w.g(str)) == null) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    cVar = new c(jVar, qVar, i2, 3);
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
                androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_star, i0Var, 0);
                androidx.compose.ui.graphics.q qVar3 = new androidx.compose.ui.graphics.q(jE, 5);
                n nVar = n.b;
                p.a(cVarA0, null, n2.o(nVar, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar3, i0Var, 440, 56);
                n1.a(i0Var, n2.s(nVar, 2.0f));
                x.g(String.valueOf(fFloatValue), TextStyleV2.BODY3_NEUTRAL_BOLD, textColor, null, 0, null, 0, false, null, false, null, null, null, i0Var, 48, 0, 8184);
                i0Var = i0Var;
                String str2 = jVar.f69831l;
                if (str2 == null) {
                    i0Var.j0(-1642476037);
                } else {
                    i0Var.j0(-1642476036);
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
            cVar = new c(jVar, qVar2, i2, 4);
            y1VarW.f6839d = cVar;
        }
    }

    public static final void j(j jVar, q qVar, m mVar, int i2) {
        int i3;
        boolean z;
        androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1524531434);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(jVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            boolean z2 = jVar.s != null && ((Boolean) FlowExtKt.collectAsStateWithLifecycle(jVar.t, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7).getValue()).booleanValue();
            String str = jVar.f69828i;
            if (str == null || StringsKt.T(str)) {
                str = null;
            }
            CompactItemV2OfferKind compactItemV2OfferKind = jVar.r;
            CompactItemV2OfferKind compactItemV2OfferKind2 = CompactItemV2OfferKind.DEAL_RUSH;
            n nVar = n.b;
            androidx.compose.foundation.layout.f fVar2 = k.f3586a;
            androidx.compose.ui.text.style.k kVar = androidx.compose.ui.text.style.k.f8661d;
            if (compactItemV2OfferKind == compactItemV2OfferKind2 && str != null) {
                i0Var.j0(-1962715724);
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
                androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                x.g(str, TextStyleV2.OVERLINE_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 0, null, 0, false, null, false, null, null, kVar, i0Var, 432, 384, 4088);
                e(24576, i0Var, k.o(nVar, 5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), jVar.f69827h, jVar.p, jVar.q, z2);
                i0Var.s(true);
                i0Var.s(false);
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new c(jVar, qVar, i2, 1);
                    return;
                }
                return;
            }
            String str2 = str;
            boolean z3 = z2;
            i0Var.j0(-1980439912);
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
            androidx.compose.runtime.j.r(i0Var, i2VarA2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            k(jVar.f69827h, jVar.f69829j, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, z3 ? kVar : androidx.compose.ui.text.style.k.b, i0Var, 3456);
            i0Var = i0Var;
            if (str2 == null) {
                i0Var.j0(-23383797);
                i0Var.s(false);
                z = true;
            } else {
                i0Var.j0(-23383796);
                x.g(str2, TextStyleV2.OVERLINE_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 0, null, 0, false, null, false, null, null, kVar, i0Var, 3504, 384, 4080);
                i0Var = i0Var;
                i0Var.s(false);
                z = true;
            }
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new c(jVar, qVar, i2, 2);
        }
    }

    public static final void k(String str, boolean z, TextStyleV2 textStyleV2, TextColor textColor, androidx.compose.ui.text.style.k kVar, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(2010193317);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.h(z) ? 32 : 16) | (i0Var.g(kVar) ? 16384 : 8192);
        if (!i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            i0Var.c0();
        } else if (z && kotlin.text.x.x(str, "₹", false)) {
            i0Var.j0(940326657);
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
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            int i4 = (i3 >> 6) & 896;
            x.g("₹", TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, textColor, n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -2.0f, 1, nVar), 0, null, 0, false, null, false, null, null, kVar, i0Var, 3510, i4, 4080);
            x.g(StringsKt.X(str, "₹"), textStyleV2, textColor, null, 0, null, 0, false, null, false, null, null, kVar, i0Var, 432, i4, 4088);
            i0Var.s(true);
            i0Var.s(false);
        } else {
            i0Var.j0(940856757);
            x.g(str, textStyleV2, textColor, null, 0, null, 0, false, null, false, null, null, kVar, i0Var, (i3 & 14) | 432, (i3 >> 6) & 896, 4088);
            i0Var = i0Var;
            i0Var.s(false);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.l(str, z, textStyleV2, textColor, kVar, i2, 11);
        }
    }

    public static final void l(j jVar, q qVar, m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1879896242);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(jVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            in.swiggy.android.widget.compact.item.v2.compose.kit.f fVar = jVar.f69832m;
            if (fVar != null && jVar.n == CompactItemV2RatingLayout.GRADIENT) {
                i0Var.j0(1600951399);
                c(fVar, qVar, i0Var, i3 & 112);
                i0Var.s(false);
            } else if (fVar != null) {
                i0Var.j0(1600956210);
                i0Var.s(false);
            } else {
                i0Var.j0(1600956937);
                i(jVar, qVar, i0Var, i3 & 126);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(jVar, qVar, i2, 0);
        }
    }
}
