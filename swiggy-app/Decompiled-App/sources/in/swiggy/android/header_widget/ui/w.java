package in.swiggy.android.header_widget.ui;

import androidx.appcompat.widget.a1;
import androidx.compose.animation.core.r1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.material.q5;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.z0;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.header_widget.data.PmmAnimationSequence;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.animation.core.s f51924a = new androidx.compose.animation.core.s(0.2f, 0.9f, 0.25f, 1.1f);
    public static final androidx.compose.animation.core.s b = new androidx.compose.animation.core.s(0.4f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.2f, 1.0f);

    public static final void a(in.swiggy.android.header_widget.data.a aVar, Function0 function0, Function1 function1, Function0 function2, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        Object obj;
        boolean z;
        b1 b1Var;
        int i3;
        float f2;
        int i4;
        androidx.compose.ui.n nVar;
        boolean z2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(153328014);
        int i5 = (i2 & 6) == 0 ? (i0Var.g(aVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i5 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= i0Var.i(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i6 = i5 | 24576;
        if (i0Var.Z(i6 & 1, (i6 & 9363) != 9362)) {
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            z0 z0VarE = in.swiggy.android.discovery.viewmodels.l.E(i0Var);
            b1 b1VarF = androidx.compose.ui.text.android.k.f(TextStyleV2.BODY2_NEUTRAL_BOLD, i0Var);
            i0Var.j0(1043118094);
            z2 z2Var = e0.f44707a;
            d0 d0Var = (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (d0) i0Var.k(z2Var), 1043118094, z2Var);
            i0Var.s(false);
            d0Var.getClass();
            List list = aVar.f51797d;
            boolean z3 = aVar.n;
            boolean z4 = aVar.f51803j;
            boolean zIsEmpty = list.isEmpty();
            PmmAnimationSequence pmmAnimationSequence = aVar.f51802i;
            boolean z5 = pmmAnimationSequence == PmmAnimationSequence.ELONGATED_STANDALONE && !zIsEmpty;
            boolean z6 = pmmAnimationSequence == PmmAnimationSequence.LOGO_ELONGATED_LOGO;
            boolean z7 = (zIsEmpty || pmmAnimationSequence == PmmAnimationSequence.LOGO_STANDALONE || pmmAnimationSequence == PmmAnimationSequence.NONE) ? false : true;
            int i7 = v.f51923a[pmmAnimationSequence.ordinal()];
            if (i7 == 1 || i7 == 2) {
                z = true;
            } else {
                if (i7 != 3 && i7 != 4 && i7 != 5) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                z = false;
            }
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.j.p((!z4 || zIsEmpty) ? 0 : kotlin.collections.a0.i(list));
                i0Var.t0(objU);
            }
            final g1 g1Var = (g1) objU;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = com.airbnb.lottie.compose.a.c(z4 ? z && !zIsEmpty : z5, i0Var);
            }
            h1 h1Var = (h1) objU2;
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.runtime.t.p(Float.valueOf(1.0f));
                i0Var.t0(objU3);
            }
            h1 h1Var2 = (h1) objU3;
            boolean zG = i0Var.g(list) | i0Var.g(dVar) | i0Var.h(((Boolean) h1Var.getValue()).booleanValue());
            Object objU4 = i0Var.U();
            if (zG || objU4 == w0Var) {
                if (zIsEmpty || !((Boolean) h1Var.getValue()).booleanValue()) {
                    b1Var = b1VarF;
                    objU4 = p0.c();
                } else {
                    List list2 = list;
                    int iA = o0.a(b0.q(list2, 10));
                    if (iA < 16) {
                        iA = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                    for (Object obj2 : list2) {
                        b1 b1Var2 = b1VarF;
                        linkedHashMap.put(obj2, new androidx.compose.ui.unit.g(dVar.n0((int) (z0.a(z0VarE, (String) obj2, b1Var2, 0, 1, 0L, null, RibbonData.CONTENT_MODE_TEXT).f8701c >> 32)) + 54.0f));
                        b1VarF = b1Var2;
                    }
                    b1Var = b1VarF;
                    objU4 = linkedHashMap;
                }
                i0Var.t0(objU4);
            } else {
                i6 = i6;
                b1Var = b1VarF;
            }
            Map map = (Map) objU4;
            int i8 = ((s2) g1Var).i();
            final String str = (String) ((i8 < 0 || i8 >= list.size()) ? "" : list.get(i8));
            androidx.compose.ui.unit.g gVar = (androidx.compose.ui.unit.g) map.get(str);
            y2 y2VarA = androidx.compose.animation.core.e.a((!((Boolean) h1Var.getValue()).booleanValue() || zIsEmpty) ? 40.0f : gVar != null ? gVar.f8729a : 40.0f, androidx.compose.animation.core.c.i(700, 0, f51924a, 2), "pmmWidth", i0Var, 432, 8);
            y2 y2VarB = androidx.compose.animation.core.e.b((!((Boolean) h1Var.getValue()).booleanValue() || zIsEmpty) ? 0.0f : ((Number) h1Var2.getValue()).floatValue(), androidx.compose.animation.core.c.i(700, 0, b, 2), "pmmTextAlpha", null, i0Var, 3120, 20);
            float f3 = 8.0f;
            if (!((Boolean) h1Var.getValue()).booleanValue() || zIsEmpty) {
                i3 = 1043118094;
                i0Var.j0(1319448726);
                i0Var.j0(1043118094);
                com.swiggy.gandalf.widgets.v2.h.u(i0Var, false, (d0) i0Var.k(e0.f44707a), false);
                f2 = 2.0f;
            } else {
                i0Var.j0(1319447700);
                i3 = 1043118094;
                i0Var.j0(1043118094);
                com.swiggy.gandalf.widgets.v2.h.u(i0Var, false, (d0) i0Var.k(e0.f44707a), false);
                f2 = 8.0f;
            }
            if (!((Boolean) h1Var.getValue()).booleanValue() || zIsEmpty) {
                i0Var.j0(1319451760);
                i0Var.s(false);
                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                i0Var.j0(1319451316);
                i0Var.j0(i3);
                com.swiggy.gandalf.widgets.v2.h.u(i0Var, false, (d0) i0Var.k(e0.f44707a), false);
            }
            boolean z8 = z7 && !z3;
            boolean z9 = z4 || z3;
            Object objU5 = i0Var.U();
            if (objU5 == w0Var) {
                objU5 = new a(2, h1Var);
                i0Var.t0(objU5);
            }
            Function1 function3 = (Function1) objU5;
            Object objU6 = i0Var.U();
            if (objU6 == w0Var) {
                final int i9 = 0;
                objU6 = new Function1() { // from class: in.swiggy.android.header_widget.ui.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        int i10 = i9;
                        Object obj4 = g1Var;
                        switch (i10) {
                            case 0:
                                ((s2) ((g1) obj4)).j(((Integer) obj3).intValue());
                                break;
                            default:
                                String str2 = (String) obj4;
                                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj3;
                                b0Var.getClass();
                                if (str2.length() == 0) {
                                    str2 = "PMM badge";
                                }
                                androidx.compose.ui.semantics.y.h(b0Var, str2);
                                androidx.compose.ui.semantics.y.l(b0Var, 0);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU6);
            }
            Function1 function4 = (Function1) objU6;
            Object objU7 = i0Var.U();
            if (objU7 == w0Var) {
                objU7 = new a(3, h1Var2);
                i0Var.t0(objU7);
            }
            float f4 = f3;
            float f5 = f2;
            c(list, z8, z9, z5, z6, z, function3, function4, (Function1) objU7, function1, function2, i0Var, ((i6 << 21) & 1879048192) | 114819072, (i6 >> 9) & 14);
            i0Var = i0Var;
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(52.0f);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG = n2.g(nVar2, 32.0f);
            boolean zG2 = i0Var.g(y2VarA);
            Object objU8 = i0Var.U();
            if (zG2 || objU8 == w0Var) {
                objU8 = new t(y2VarA, 0);
                i0Var.t0(objU8);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(f0.f(qVarG, (kotlin.jvm.functions.c) objU8), fVarB);
            int i10 = i6 & 14;
            boolean z10 = i10 == 4;
            Object objU9 = i0Var.U();
            if (z10 || objU9 == w0Var) {
                i4 = 1;
                objU9 = new d(aVar, 1);
                i0Var.t0(objU9);
            } else {
                i4 = 1;
            }
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(androidx.compose.ui.draw.h.a(qVarA, (Function1) objU9), 0.5f, androidx.compose.ui.graphics.a0.c(0.4f, aVar.f51800g, 14), fVarB);
            Object objU10 = i0Var.U();
            if (objU10 == w0Var) {
                objU10 = androidx.camera.camera2.internal.l.e(i0Var);
            }
            final int i11 = i4;
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarF, (androidx.compose.foundation.interaction.l) objU10, null, false, null, null, function0, 28);
            boolean zG3 = i0Var.g(str);
            Object objU11 = i0Var.U();
            if (zG3 || objU11 == w0Var) {
                objU11 = new Function1() { // from class: in.swiggy.android.header_widget.ui.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        int i12 = i11;
                        Object obj4 = str;
                        switch (i12) {
                            case 0:
                                ((s2) ((g1) obj4)).j(((Integer) obj3).intValue());
                                break;
                            default:
                                String str2 = (String) obj4;
                                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj3;
                                b0Var.getClass();
                                if (str2.length() == 0) {
                                    str2 = "PMM badge";
                                }
                                androidx.compose.ui.semantics.y.h(b0Var, str2);
                                androidx.compose.ui.semantics.y.l(b0Var, 0);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU11);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarI, false, (Function1) objU11);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6883f, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function5 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function5);
            } else {
                i0Var.w0();
            }
            Function2 function6 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function7);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function8 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function8);
            Function1 function9 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function9);
            Function2 function10 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function10);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            i0Var.j0(1043118094);
            z2 z2Var2 = e0.f44707a;
            d0 d0Var2 = (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (d0) i0Var.k(z2Var2), 1043118094, z2Var2), 1043118094, z2Var2);
            i0Var.s(false);
            d0Var2.getClass();
            androidx.compose.ui.q qVarU = n2.u(40.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.k.n(nVar2, f5, 2.0f, 2.0f, 2.0f));
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarU);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function5);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function6);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function7);
            androidx.activity.a.u(iHashCode2, i0Var, function8, i0Var, function9);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function10);
            if (zIsEmpty) {
                nVar = nVar2;
                z2 = true;
                i0Var.j0(-1460647522);
                i0Var.s(false);
            } else {
                i0Var.j0(-1450966904);
                b1 b1VarB = b1.b(b1Var, aVar.f51800g, 0L, null, null, 0L, 0, 0L, null, null, 16777214);
                boolean zG4 = i0Var.g(y2VarB);
                Object objU12 = i0Var.U();
                if (zG4 || objU12 == w0Var) {
                    objU12 = new m(y2VarB, 3);
                    i0Var.t0(objU12);
                }
                nVar = nVar2;
                z2 = true;
                q5.b(str, a1.h(1.0f, androidx.compose.ui.graphics.i0.h(nVar2, (Function1) objU12), false), 0L, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, b1VarB, i0Var, 0, 3120, 55292);
                i0Var = i0Var;
                com.swiggy.gandalf.widgets.v2.h.v(nVar, f4, i0Var, false);
            }
            b(aVar, i0Var, i10);
            i0Var.s(z2);
            i0Var.s(z2);
            obj = nVar;
        } else {
            i0Var.c0();
            obj = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r1(aVar, function0, function1, function2, obj, i2, 8);
        }
    }

    public static final void b(in.swiggy.android.header_widget.data.a aVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-866679395);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(n2.p(androidx.compose.ui.n.b, 36.0f, 28.0f), androidx.compose.foundation.shape.g.b(52.0f));
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarA);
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
            androidx.compose.foundation.p.a(coil.compose.b.h(aVar.f51798e, i0Var, 0), null, n2.f3607c, null, androidx.compose.ui.layout.o.f7679a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 25008, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f(aVar, i2, 1);
        }
    }

    public static final void c(final List list, final boolean z, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final Function1 function1, final Function1 function2, final Function1 function3, final Function1 function4, final Function0 function0, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        boolean z6;
        boolean z7;
        boolean z8;
        int i5;
        i0 i0Var = (i0) mVar;
        i0Var.l0(2097702954);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.i(list) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            z6 = z2;
            i4 |= i0Var.h(z6) ? 256 : 128;
        } else {
            z6 = z2;
        }
        if ((i2 & 3072) == 0) {
            z7 = z3;
            i4 |= i0Var.h(z7) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            z7 = z3;
        }
        if ((i2 & 24576) == 0) {
            z8 = z4;
            i4 |= i0Var.h(z8) ? 16384 : 8192;
        } else {
            z8 = z4;
        }
        if ((196608 & i2) == 0) {
            i4 |= i0Var.h(z5) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= i0Var.i(function1) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= i0Var.i(function2) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= i0Var.i(function3) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= i0Var.i(function4) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (i0Var.i(function0) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if (i0Var.Z(i4 & 1, ((i4 & 306783379) == 306783378 && (i5 & 3) == 2) ? false : true)) {
            Boolean boolValueOf = Boolean.valueOf(z6);
            boolean zI = ((i4 & 7168) == 2048) | ((i4 & 896) == 256) | ((3670016 & i4) == 1048576) | ((458752 & i4) == 131072) | i0Var.i(list) | ((29360128 & i4) == 8388608) | ((234881024 & i4) == 67108864) | ((1879048192 & i4) == 536870912) | ((i4 & 112) == 32) | ((i4 & 57344) == 16384) | ((i5 & 14) == 4);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                GlobalPMMLogoViewKt$PmmLabelAnimationEffect$1$1 globalPMMLogoViewKt$PmmLabelAnimationEffect$1$1 = new GlobalPMMLogoViewKt$PmmLabelAnimationEffect$1$1(z6, function1, z5, list, function2, function3, function4, z, z7, z8, function0, null);
                i0Var.t0(globalPMMLogoViewKt$PmmLabelAnimationEffect$1$1);
                objU = globalPMMLogoViewKt$PmmLabelAnimationEffect$1$1;
            }
            androidx.compose.runtime.j.g(i0Var, boolValueOf, (Function2) objU);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.header_widget.ui.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i3);
                    w.c(list, z, z2, z3, z4, z5, function1, function2, function3, function4, function0, (androidx.compose.runtime.m) obj, iT, iT2);
                    return Unit.f87273a;
                }
            };
        }
    }
}
