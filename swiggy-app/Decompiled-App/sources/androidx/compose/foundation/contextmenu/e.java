package androidx.compose.foundation.contextmenu;

import android.view.View;
import androidx.compose.animation.core.d1;
import androidx.compose.animation.p;
import androidx.compose.foundation.gestures.v;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import androidx.compose.ui.unit.LayoutDirection;
import com.facebook.internal.x;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.swiggy.android.dw.renderer.compose.view.y;
import com.swiggy.android.dw.schema.model.v2.g1;
import in.swiggy.android.compose.search.result.overlays.s;
import in.swiggy.android.dls.compose.inputfield.model.DlsKeyboardType;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k0;
import in.swiggy.android.widget.grid.dish.first.compose.b0;
import in.swiggy.android.widget.grid.dish.first.compose.d0;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstRatingBand;
import in.swiggy.android.widget.grid.dish.first.compose.kit.j0;
import in.swiggy.dls.componentkit.checkbox.DlsCheckBoxSize;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.u;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2985a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2988e;

    public /* synthetic */ e(j0 j0Var, Function0 function0, Function0 function1, Function0 function2) {
        this.f2985a = 7;
        this.b = j0Var;
        this.f2988e = function0;
        this.f2986c = function1;
        this.f2987d = function2;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j2;
        float fJ;
        boolean z;
        boolean z2;
        int i2 = this.f2985a;
        int i3 = 25;
        androidx.compose.foundation.layout.f fVar = androidx.compose.foundation.layout.k.f3586a;
        androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
        int i4 = 18;
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        Object obj4 = this.f2987d;
        Object obj5 = this.f2986c;
        Object obj6 = this.f2988e;
        Object obj7 = this.b;
        switch (i2) {
            case 0:
                Function2 function2 = (Function2) obj7;
                g gVar = (g) obj5;
                kotlin.jvm.functions.c cVar = (kotlin.jvm.functions.c) obj4;
                Function0 function0 = (Function0) obj6;
                d dVar2 = (d) obj;
                m mVar = (m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((i0) mVar).g(dVar2) ? 4 : 2;
                }
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                    String str = (String) function2.invoke(i0Var, 0);
                    if (StringsKt.T(str)) {
                        androidx.compose.foundation.internal.a.c("Label must not be blank");
                    }
                    gVar.getClass();
                    c.f2980a.h(str, Boolean.TRUE, dVar2, cVar, function0, i0Var, Integer.valueOf((iIntValue << 9) & 7168));
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 1:
                ((Integer) obj3).getClass();
                ((p) obj).getClass();
                y.f((com.swiggy.android.dw.renderer.compose.h) obj7, (g1) obj5, ((Number) ((h1) obj4).getValue()).intValue(), ((Number) ((h1) obj6).getValue()).intValue(), n2.f3607c, (m) obj2, 24576);
                return Unit.f87273a;
            case 2:
                in.swiggy.address.formV2.statemanagers.i iVar = (in.swiggy.address.formV2.statemanagers.i) obj7;
                Function1 function1 = (Function1) obj5;
                Function1 function3 = (Function1) obj4;
                Function1 function4 = (Function1) obj6;
                m mVar2 = (m) obj2;
                ((Integer) obj3).getClass();
                ((p) obj).getClass();
                a0 a0VarA = z.a(dVar, androidx.compose.ui.b.f6890m, mVar2, 0);
                i0 i0Var2 = (i0) mVar2;
                int iHashCode = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                n nVar = n.b;
                q qVarD = androidx.compose.ui.j.d(mVar2, nVar);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function5 = androidx.compose.ui.node.f.b;
                i0 i0Var3 = (i0) mVar2;
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function5);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(mVar2, a0VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(mVar2, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(mVar2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(mVar2, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(mVar2, qVarD, androidx.compose.ui.node.f.f7794d);
                h1 h1VarD = t.d(iVar.b, mVar2, 0);
                h1 h1VarD2 = t.d(iVar.f28032c, mVar2, 0);
                com.google.android.gms.dynamite.f.p0(mVar2).getClass();
                com.google.android.gms.dynamite.f.p0(mVar2).getClass();
                com.google.android.gms.dynamite.f.p0(mVar2).getClass();
                q qVarE = n2.e(androidx.compose.foundation.layout.k.o(nVar, 12.0f, 8.0f, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 1.0f);
                in.swiggy.address.formV2.statemanagers.common.a aVar = (in.swiggy.address.formV2.statemanagers.common.a) h1VarD.getValue();
                DlsKeyboardType dlsKeyboardType = DlsKeyboardType.Default;
                dlsKeyboardType.getClass();
                in.swiggy.android.dls.compose.inputfield.model.p pVar = new in.swiggy.android.dls.compose.inputfield.model.p(dlsKeyboardType, 3, 6, 1, null);
                boolean zG = i0Var3.g(function1);
                Object objU = i0Var3.U();
                if (zG || objU == w0Var) {
                    objU = new d1(16, function1);
                    i0Var3.t0(objU);
                }
                Function1 function6 = (Function1) objU;
                boolean zG2 = i0Var3.g(function3);
                Object objU2 = i0Var3.U();
                if (zG2 || objU2 == w0Var) {
                    objU2 = new d1(17, function3);
                    i0Var3.t0(objU2);
                }
                in.swiggy.address.formV2.ui.common.e.c(qVarE, aVar, pVar, function6, (Function1) objU2, function4, mVar2, 0);
                com.google.android.gms.dynamite.f.p0(mVar2).getClass();
                q qVarM = androidx.compose.foundation.layout.k.m(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar);
                com.google.android.gms.dynamite.f.p0(mVar2).getClass();
                com.google.android.gms.dynamite.f.p0(mVar2).getClass();
                q qVarE2 = n2.e(androidx.compose.foundation.layout.k.o(qVarM, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 5), 1.0f);
                in.swiggy.address.formV2.statemanagers.common.a aVar2 = (in.swiggy.address.formV2.statemanagers.common.a) h1VarD2.getValue();
                DlsKeyboardType dlsKeyboardType2 = DlsKeyboardType.Number;
                dlsKeyboardType2.getClass();
                in.swiggy.android.dls.compose.inputfield.model.p pVar2 = new in.swiggy.android.dls.compose.inputfield.model.p(dlsKeyboardType2, 0, 6, 1, null);
                boolean zG3 = i0Var3.g(function1);
                Object objU3 = i0Var3.U();
                if (zG3 || objU3 == w0Var) {
                    objU3 = new d1(i4, function1);
                    i0Var3.t0(objU3);
                }
                Function1 function7 = (Function1) objU3;
                boolean zG4 = i0Var3.g(function3);
                Object objU4 = i0Var3.U();
                if (zG4 || objU4 == w0Var) {
                    objU4 = new d1(19, function3);
                    i0Var3.t0(objU4);
                }
                in.swiggy.address.formV2.ui.common.e.c(qVarE2, aVar2, pVar2, function7, (Function1) objU4, function4, mVar2, 0);
                i0Var3.s(true);
                return Unit.f87273a;
            case 3:
                Ref$FloatRef ref$FloatRef = (Ref$FloatRef) obj7;
                Ref$FloatRef ref$FloatRef2 = (Ref$FloatRef) obj4;
                Ref$FloatRef ref$FloatRef3 = (Ref$FloatRef) obj6;
                androidx.compose.ui.graphics.l lVar = (androidx.compose.ui.graphics.l) obj;
                androidx.compose.ui.geometry.e eVar = (androidx.compose.ui.geometry.e) obj2;
                lVar.getClass();
                ((LayoutDirection) obj3).getClass();
                Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                float f2 = ref$FloatRef.f87426a;
                long jFloatToRawIntBits = Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                long jFloatToRawIntBits2 = Float.floatToRawIntBits(f2);
                char c2 = SafeJsonPrimitive.NULL_CHAR;
                long j3 = 4294967295L;
                androidx.compose.ui.geometry.c cVarA = u.a((jFloatToRawIntBits << 32) | (jFloatToRawIntBits2 & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (eVar.f7003a & 4294967295L)) - ref$FloatRef.f87426a)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (eVar.f7003a >> 32)))) << 32));
                float f3 = ((Ref$FloatRef) obj5).f87426a;
                long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L);
                androidx.compose.ui.graphics.l.d(lVar, com.bumptech.glide.d.q(cVarA.f6993a, cVarA.b, cVarA.f6994c, cVarA.f6995d, Float.intBitsToFloat((int) (jFloatToRawIntBits3 >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits3 & 4294967295L))));
                androidx.compose.ui.graphics.l lVarA = androidx.compose.ui.graphics.p.a();
                List listJ = kotlin.collections.a0.j(fValueOf, Float.valueOf(ref$FloatRef.f87426a), fValueOf);
                float f4 = ref$FloatRef.f87426a - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                float size = ref$FloatRef2.f87426a / (listJ.size() - 1.0f);
                long jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L);
                int size2 = listJ.size();
                androidx.compose.ui.geometry.b bVar = null;
                int i5 = 0;
                while (i5 < size2) {
                    char c3 = c2;
                    float f5 = (i5 * size) + ref$FloatRef3.f87426a;
                    float f6 = ref$FloatRef.f87426a;
                    float fFloatValue = f6 - (((((Number) listJ.get(i5)).floatValue() - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) / f4) * f6);
                    if (bVar != null) {
                        j2 = j3;
                        long j4 = bVar.f6991a;
                        long jFloatToRawIntBits5 = (((long) Float.floatToRawIntBits(f5)) << c3) | (((long) Float.floatToRawIntBits(fFloatValue)) & j2);
                        int i6 = (int) (j4 >> c3);
                        float fIntBitsToFloat = Float.intBitsToFloat(i6);
                        int i7 = (int) (jFloatToRawIntBits5 >> c3);
                        long jFloatToRawIntBits6 = (((long) Float.floatToRawIntBits(((Float.intBitsToFloat(i7) - Float.intBitsToFloat(i6)) / 2.0f) + fIntBitsToFloat)) << c3) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j4 & j2)) + 3.0f)) & j2);
                        float fIntBitsToFloat2 = ((Float.intBitsToFloat(i7) - Float.intBitsToFloat(i6)) / 2.0f) + Float.intBitsToFloat(i6);
                        int i8 = (int) (jFloatToRawIntBits5 & j2);
                        long jFloatToRawIntBits7 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i8) + 3.0f)) & j2) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << c3);
                        lVarA.f(Float.intBitsToFloat((int) (jFloatToRawIntBits6 >> c3)), Float.intBitsToFloat((int) (jFloatToRawIntBits6 & j2)), Float.intBitsToFloat((int) (jFloatToRawIntBits7 >> c3)), Float.intBitsToFloat((int) (jFloatToRawIntBits7 & j2)), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                    } else {
                        j2 = j3;
                    }
                    androidx.compose.ui.graphics.l lVar2 = lVarA;
                    float f7 = size;
                    androidx.compose.ui.geometry.b bVar2 = new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(fFloatValue)) & j2) | (((long) Float.floatToRawIntBits(f5)) << c3));
                    if (i5 == 0) {
                        lVar2.i(f5, fFloatValue);
                        jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(f5)) << c3) | (((long) Float.floatToRawIntBits(fFloatValue)) & j2);
                    }
                    i5++;
                    c2 = c3;
                    lVarA = lVar2;
                    size = f7;
                    bVar = bVar2;
                    listJ = listJ;
                    f4 = f4;
                    j3 = j2;
                }
                char c4 = c2;
                long j5 = j3;
                androidx.compose.ui.graphics.l lVar3 = lVarA;
                lVar3.h(ref$FloatRef2.f87426a, ref$FloatRef.f87426a);
                lVar3.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ref$FloatRef.f87426a);
                lVar3.h(Float.intBitsToFloat((int) (jFloatToRawIntBits4 >> c4)), Float.intBitsToFloat((int) (jFloatToRawIntBits4 & j5)));
                lVar.a(lVar3, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << c4) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & j5));
                return Unit.f87273a;
            case 4:
                in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a aVar3 = (in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a) obj7;
                in.swiggy.android.dodigitalmenu.ui.compose.m mVar3 = (in.swiggy.android.dodigitalmenu.ui.compose.m) obj5;
                Function0 function8 = (Function0) obj6;
                h1 h1Var = (h1) obj4;
                ((Integer) obj3).getClass();
                ((p) obj).getClass();
                boolean zBooleanValue = ((Boolean) h1Var.getValue()).booleanValue();
                i0 i0Var4 = (i0) ((m) obj2);
                boolean zG5 = i0Var4.g(function8) | i0Var4.g(h1Var);
                Object objU5 = i0Var4.U();
                if (zG5 || objU5 == w0Var) {
                    objU5 = new s(function8, h1Var, 5);
                    i0Var4.t0(objU5);
                }
                in.swiggy.android.dodigitalmenu.ui.compose.b.a(aVar3, mVar3, zBooleanValue, (Function0) objU5, androidx.compose.runtime.internal.g.d(-1644177163, new v(aVar3, i3), i0Var4), i0Var4, 24576);
                return Unit.f87273a;
            case 5:
                ((Integer) obj3).getClass();
                ((p) obj).getClass();
                ((in.swiggy.android.widget.compose.factory.a) obj7).a((c2) ((y2) obj6).getValue(), (k0) obj5, (in.swiggy.android.widget.compose.kit.y) obj4, (m) obj2, 4096);
                return Unit.f87273a;
            case 6:
                View view = (View) obj7;
                in.swiggy.android.track.editreceiverdetails.handlers.a aVar4 = (in.swiggy.android.track.editreceiverdetails.handlers.a) obj5;
                y2 y2Var = (y2) obj4;
                String str2 = (String) obj6;
                m mVar4 = (m) obj2;
                ((Integer) obj3).getClass();
                ((p) obj).getClass();
                androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6888k;
                n nVar2 = n.b;
                q qVarO = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 7);
                i2 i2VarA = g2.a(fVar, fVar2, mVar4, 48);
                i0 i0Var5 = (i0) mVar4;
                int iHashCode2 = Long.hashCode(i0Var5.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var5.m();
                q qVarD2 = androidx.compose.ui.j.d(mVar4, qVarO);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function9 = androidx.compose.ui.node.f.b;
                i0 i0Var6 = (i0) mVar4;
                i0Var6.n0();
                if (i0Var6.S) {
                    i0Var6.l(function9);
                } else {
                    i0Var6.w0();
                }
                androidx.compose.runtime.j.r(mVar4, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(mVar4, kVarM2, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(mVar4, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(mVar4, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(mVar4, qVarD2, androidx.compose.ui.node.f.f7794d);
                boolean zBooleanValue2 = ((Boolean) y2Var.getValue()).booleanValue();
                DlsCheckBoxSize dlsCheckBoxSize = DlsCheckBoxSize.SIZE16;
                boolean zI = i0Var6.i(view) | i0Var6.i(aVar4) | i0Var6.g(y2Var);
                Object objU6 = i0Var6.U();
                if (zI || objU6 == w0Var) {
                    objU6 = new in.swiggy.android.dls.compose.filterchip.dropdown.a(25, view, aVar4, y2Var);
                    i0Var6.t0(objU6);
                }
                in.swiggy.dls.componentkit.checkbox.a aVar5 = new in.swiggy.dls.componentkit.checkbox.a(zBooleanValue2, dlsCheckBoxSize, (Function1) objU6);
                in.swiggy.dls.componentkit.checkbox.c cVarH = in.swiggy.android.instamart_widgets.di.a.H(mVar4);
                i0Var6.j0(468356887);
                w wVar = (w) i0Var6.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var6.s(false);
                in.swiggy.android.widget.griddishfirst.view.di.a.b(aVar5, androidx.compose.foundation.layout.k.m(4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar2), new in.swiggy.dls.componentkit.checkbox.c(wVar.T0(), cVarH.b, cVarH.f80254c), mVar4, 48);
                Lazy lazy = in.swiggy.android.track.editreceiverdetails.utils.a.f66335a;
                if (str2 == null) {
                    str2 = "";
                }
                x.g(kotlin.text.x.t("Remember for future orders at “{address_tag}” address", "{address_tag}", str2, false), TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, n2.w(n2.e(nVar2, 1.0f), null, 3), 1, null, 2, false, null, false, null, null, null, mVar4, 1600944, 0, 8096);
                i0Var6.s(true);
                return Unit.f87273a;
            default:
                j0 j0Var = (j0) obj7;
                Function0 function10 = (Function0) obj6;
                Function0 function11 = (Function0) obj5;
                Function0 function12 = (Function0) obj4;
                androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                m mVar5 = (m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                yVar.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((i0) mVar5).g(yVar) ? 4 : 2;
                }
                i0 i0Var7 = (i0) mVar5;
                if (i0Var7.Z(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    float fJ2 = kotlin.jvm.internal.m.j(i0Var7, in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp);
                    float fJ3 = (kotlin.jvm.internal.m.j(i0Var7, in.swiggy.dls.componentkit.e.dls_ck_dimen_100dp) + (yVar.c() - fJ2)) / 2.0f;
                    boolean z3 = j0Var.f72194h;
                    List list = j0Var.n;
                    if (z3) {
                        i0Var7.j0(-1880994618);
                        fJ = kotlin.jvm.internal.m.j(i0Var7, j0Var.q.getWidth());
                        i0Var7.s(false);
                    } else {
                        i0Var7.j0(-1880911228);
                        fJ = kotlin.jvm.internal.m.j(i0Var7, in.swiggy.android.dls.h.add_button_v2_medium_width) + 8.0f;
                        i0Var7.s(false);
                    }
                    n nVar3 = n.b;
                    q qVarO2 = androidx.compose.foundation.layout.k.o(n2.e(nVar3, 1.0f), kotlin.jvm.internal.m.j(i0Var7, in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp), fJ3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
                    a0 a0VarA2 = z.a(dVar, androidx.compose.ui.b.f6890m, i0Var7, 0);
                    int iHashCode3 = Long.hashCode(i0Var7.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var7.m();
                    q qVarD3 = androidx.compose.ui.j.d(i0Var7, qVarO2);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function13 = androidx.compose.ui.node.f.b;
                    i0Var7.n0();
                    if (i0Var7.S) {
                        i0Var7.l(function13);
                    } else {
                        i0Var7.w0();
                    }
                    Function2 function14 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var7, a0VarA2, function14);
                    Function2 function15 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var7, kVarM3, function15);
                    Integer numValueOf = Integer.valueOf(iHashCode3);
                    Function2 function16 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var7, numValueOf, function16);
                    Function1 function17 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var7, function17);
                    Function2 function18 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var7, qVarD3, function18);
                    androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6888k;
                    i2 i2VarA2 = g2.a(fVar, fVar3, i0Var7, 48);
                    int iHashCode4 = Long.hashCode(i0Var7.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var7.m();
                    q qVarD4 = androidx.compose.ui.j.d(i0Var7, nVar3);
                    i0Var7.n0();
                    float f8 = fJ;
                    if (i0Var7.S) {
                        i0Var7.l(function13);
                    } else {
                        i0Var7.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var7, i2VarA2, function14);
                    androidx.compose.runtime.j.r(i0Var7, kVarM4, function15);
                    androidx.activity.a.u(iHashCode4, i0Var7, function16, i0Var7, function17);
                    androidx.compose.runtime.j.r(i0Var7, qVarD4, function18);
                    d0.a(j0Var.f72190d, i0Var7, 0);
                    i0Var7.j0(1379358344);
                    i0Var7.s(false);
                    i0Var7.s(true);
                    String str3 = j0Var.f72188a;
                    TextStyleV2 textStyleV2 = TextStyleV2.HEADER2_NEUTRAL_BLACK;
                    TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                    q qVarO3 = androidx.compose.foundation.layout.k.o(n2.g(nVar3, kotlin.jvm.internal.m.j(i0Var7, in.swiggy.dls.componentkit.e.dls_ck_dimen_40dp)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var7, in.swiggy.dls.componentkit.e.dls_ck_dimen_10dp) + f8, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                    Object objU7 = i0Var7.U();
                    if (objU7 == w0Var) {
                        objU7 = new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(29);
                        i0Var7.t0(objU7);
                    }
                    x.g(str3, textStyleV2, textColor, r.a(qVarO3, (Function1) objU7), 2, null, 2, false, null, false, null, null, null, i0Var7, 1597872, 0, 8096);
                    n1.a(i0Var7, n2.g(nVar3, kotlin.jvm.internal.m.j(i0Var7, in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp)));
                    i2 i2VarA3 = g2.a(fVar, fVar3, i0Var7, 48);
                    int iHashCode5 = Long.hashCode(i0Var7.T);
                    androidx.compose.runtime.internal.k kVarM5 = i0Var7.m();
                    q qVarD5 = androidx.compose.ui.j.d(i0Var7, nVar3);
                    i0Var7.n0();
                    if (i0Var7.S) {
                        i0Var7.l(function13);
                    } else {
                        i0Var7.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var7, i2VarA3, function14);
                    androidx.compose.runtime.j.r(i0Var7, kVarM5, function15);
                    androidx.activity.a.u(iHashCode5, i0Var7, function16, i0Var7, function17);
                    androidx.compose.runtime.j.r(i0Var7, qVarD5, function18);
                    String str4 = j0Var.b;
                    TextStyleV2 textStyleV3 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                    Object objU8 = i0Var7.U();
                    if (objU8 == w0Var) {
                        objU8 = new b0(0);
                        i0Var7.t0(objU8);
                    }
                    d0.c(str4, textStyleV3, textColor, r.a(nVar3, (Function1) objU8), i0Var7, 224640);
                    String str5 = j0Var.f72189c;
                    String str6 = (str5 == null || StringsKt.T(str5)) ? null : str5;
                    if (str6 == null) {
                        i0Var7.j0(1461374796);
                    } else {
                        i0Var7.j0(1461374797);
                        n1.a(i0Var7, n2.s(nVar3, kotlin.jvm.internal.m.j(i0Var7, in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp)));
                        TextColor textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                        Object objU9 = i0Var7.U();
                        if (objU9 == w0Var) {
                            objU9 = new b0(1);
                            i0Var7.t0(objU9);
                        }
                        x.g(str6, textStyleV3, textColor2, r.a(nVar3, (Function1) objU9), 1, null, 0, false, null, false, null, null, androidx.compose.ui.text.style.k.f8661d, i0Var7, 25008, 384, 4064);
                    }
                    i0Var7.s(false);
                    i0Var7.s(true);
                    n1.a(i0Var7, n2.g(nVar3, kotlin.jvm.internal.m.j(i0Var7, in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp)));
                    i2 i2VarA4 = g2.a(fVar, androidx.compose.ui.b.f6887j, i0Var7, 48);
                    int iHashCode6 = Long.hashCode(i0Var7.T);
                    androidx.compose.runtime.internal.k kVarM6 = i0Var7.m();
                    q qVarD6 = androidx.compose.ui.j.d(i0Var7, nVar3);
                    i0Var7.n0();
                    if (i0Var7.S) {
                        i0Var7.l(function13);
                    } else {
                        i0Var7.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var7, i2VarA4, function14);
                    androidx.compose.runtime.j.r(i0Var7, kVarM6, function15);
                    androidx.activity.a.u(iHashCode6, i0Var7, function16, i0Var7, function17);
                    androidx.compose.runtime.j.r(i0Var7, qVarD6, function18);
                    String str7 = j0Var.f72192f;
                    if (str7 == null) {
                        i0Var7.j0(-2121052370);
                        z = false;
                    } else {
                        z = false;
                        i0Var7.j0(-2121052369);
                        d0.g(str7, GridDishFirstRatingBand.LOW, i0Var7, 0);
                    }
                    i0Var7.s(z);
                    if (list.isEmpty()) {
                        z2 = false;
                        i0Var7.j0(-2136964545);
                    } else {
                        i0Var7.j0(-2120782297);
                        n1.a(i0Var7, n2.s(nVar3, kotlin.jvm.internal.m.j(i0Var7, in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp)));
                        List list2 = list;
                        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
                        Iterator it = list2.iterator();
                        if (it.hasNext()) {
                            it.next().getClass();
                            defpackage.e.c();
                            return null;
                        }
                        z2 = false;
                        k.a.b(new in.swiggy.dls.componentkit.menuitem.dishtagitem.d(arrayList), new r1(1.0f, true), i0Var7, 8, 0);
                    }
                    i0Var7.s(z2);
                    i0Var7.s(true);
                    i0Var7.s(true);
                    q qVarI = n2.i(kotlin.jvm.internal.m.j(i0Var7, in.swiggy.dls.componentkit.e.dls_ck_add_button_container_height), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.u(f8, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.w.f3660a.a(nVar3, androidx.compose.ui.b.f6880c), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var7, in.swiggy.dls.componentkit.e.dls_ck_dimen_10dp) + fJ3 + fJ2, kotlin.jvm.internal.m.j(i0Var7, in.swiggy.dls.componentkit.e.dls_ck_dimen_10dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9)));
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6886i, false);
                    int iHashCode7 = Long.hashCode(i0Var7.T);
                    androidx.compose.runtime.internal.k kVarM7 = i0Var7.m();
                    q qVarD7 = androidx.compose.ui.j.d(i0Var7, qVarI);
                    i0Var7.n0();
                    if (i0Var7.S) {
                        i0Var7.l(function13);
                    } else {
                        i0Var7.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var7, z0VarD, function14);
                    androidx.compose.runtime.j.r(i0Var7, kVarM7, function15);
                    androidx.activity.a.u(iHashCode7, i0Var7, function16, i0Var7, function17);
                    androidx.compose.runtime.j.r(i0Var7, qVarD7, function18);
                    d0.b(j0Var, function10, function11, function12, i0Var7, 24576);
                    i0Var7.s(true);
                } else {
                    i0Var7.c0();
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ e(in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a aVar, in.swiggy.android.dodigitalmenu.ui.compose.m mVar, Function0 function0, h1 h1Var) {
        this.f2985a = 4;
        this.b = aVar;
        this.f2986c = mVar;
        this.f2988e = function0;
        this.f2987d = h1Var;
    }

    public /* synthetic */ e(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f2985a = i2;
        this.b = obj;
        this.f2986c = obj2;
        this.f2987d = obj3;
        this.f2988e = obj4;
    }

    public /* synthetic */ e(Function2 function2, g gVar, kotlin.jvm.functions.c cVar, Function0 function0) {
        this.f2985a = 0;
        this.b = function2;
        this.f2986c = gVar;
        this.f2987d = cVar;
        this.f2988e = function0;
    }
}
