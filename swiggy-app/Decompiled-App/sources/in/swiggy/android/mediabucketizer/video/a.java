package in.swiggy.android.mediabucketizer.video;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.a0;
import androidx.compose.animation.core.h0;
import androidx.compose.animation.core.u1;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.y;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.foundation.shape.g;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.ui.draw.h;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.j;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.unit.d;
import androidx.core.view.h2;
import androidx.core.view.k2;
import in.swiggy.address.formV2.ui.r;
import in.swiggy.android.apputils.u;
import in.swiggy.android.discovery.viewmodels.l;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.rating.compose.screen.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.c;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55632a;

    public /* synthetic */ a(int i2) {
        this.f55632a = i2;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i2 = 2;
        switch (this.f55632a) {
            case 0:
                ((Integer) obj2).intValue();
                ((Integer) obj3).intValue();
                ((String) obj).getClass();
                return Boolean.TRUE;
            case 1:
                y yVar = (y) obj;
                m mVar = (m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                yVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((i0) mVar).g(yVar) ? 4 : 2;
                }
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                    float fD = yVar.d();
                    float f2 = e.f62379c;
                    float fV0 = ((d) i0Var.k(i1.f8066h)).v0(fD);
                    if (fV0 < 1.0f) {
                        fV0 = 1.0f;
                    }
                    h0 h0VarB = u1.b(u1.h("rating_loading_shimmer", i0Var, 0), -fV0, fV0 * 2.0f, androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(1000, 0, a0.f2464d, 2), RepeatMode.Restart), "rating_loading_shimmer_offset", i0Var, 28680, 0);
                    long j2 = androidx.compose.ui.graphics.a0.f7009e;
                    m0 m0Var = new m0(0, (((long) Float.floatToRawIntBits(((Number) h0VarB.getValue()).floatValue())) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(((Number) h0VarB.getValue()).floatValue() + fV0)) << 32) | (((long) Float.floatToRawIntBits(fV0 * 0.36f)) & 4294967295L), null, kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.3f, j2, 14)), new androidx.compose.ui.graphics.a0(j2), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.3f, j2, 14))));
                    n nVar = n.b;
                    q qVarC = h.c(androidx.compose.ui.graphics.i0.j(n2.g(n2.e(nVar, 1.0f), e.f62379c), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 458751), new r(m0Var, i2));
                    float f3 = e.f62381e;
                    q qVarA = androidx.compose.ui.draw.n.a(qVarC, g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, f3, 3));
                    i0Var.j0(468356887);
                    w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    long jQ1 = wVar.Q1();
                    u0 u0Var = androidx.compose.ui.graphics.i0.b;
                    q qVarK = k.k(p.d(p.d(qVarA, jQ1, u0Var), e.f62378a, u0Var), e.f62380d);
                    androidx.compose.foundation.layout.a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    q qVarD = j.d(i0Var, qVarK);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, a0VarA, f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD, f.f7794d);
                    i0Var.j0(1494041884);
                    int i3 = 0;
                    while (i3 < 4) {
                        n1.a(i0Var, n2.g(nVar, i3 == 0 ? e.f62388l : e.f62389m));
                        e.c(i3 == 0 ? e.f62387k : e.f62386j, 0, i0Var, null);
                        i3++;
                    }
                    i0Var.s(false);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 2:
                m mVar2 = (m) obj2;
                ((Integer) obj3).getClass();
                ((androidx.compose.animation.p) obj).getClass();
                l.e(in.swiggy.android.widget.instamart.grid.di.a.A(mVar2, in.swiggy.android.track.n.order_id_copied), u.green_tick_circular, mVar2, 0);
                return Unit.f87273a;
            case 3:
                ((Boolean) obj).booleanValue();
                ((Long) obj2).longValue();
                return Unit.f87273a;
            case 4:
                ((Integer) obj2).intValue();
                ((Integer) obj3).intValue();
                ((String) obj).getClass();
                return Unit.f87273a;
            case 5:
                View view = (View) obj;
                k2 k2Var = (k2) obj2;
                view.getClass();
                k2Var.getClass();
                ((in.swiggy.dls.common_component_kit.util.bindingadapters.a) obj3).getClass();
                int i4 = k2Var.f9964a.g(1).b;
                if (i4 > 0) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    layoutParams.height = i4;
                    view.setLayoutParams(layoutParams);
                } else {
                    view.setVisibility(8);
                }
                return Unit.f87273a;
            case 6:
                View view2 = (View) obj;
                k2 k2Var2 = (k2) obj2;
                view2.getClass();
                k2Var2.getClass();
                ((in.swiggy.dls.common_component_kit.util.bindingadapters.a) obj3).getClass();
                int i5 = k2Var2.f9964a.g(1).b;
                if (i5 > 0) {
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    layoutParams2.height = i5;
                    view2.setLayoutParams(layoutParams2);
                    view2.setVisibility(0);
                } else {
                    view2.setVisibility(8);
                }
                return Unit.f87273a;
            case 7:
                Function2 function2 = (Function2) obj;
                m mVar3 = (m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                function2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((i0) mVar3).i(function2) ? 4 : 2;
                }
                i0 i0Var2 = (i0) mVar3;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    function2.invoke(i0Var2, Integer.valueOf(14 & iIntValue2));
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 8:
                View view3 = (View) obj;
                k2 k2Var3 = (k2) obj2;
                view3.getClass();
                k2Var3.getClass();
                ((in.swiggy.dls.componentkit.bindingadapter.a) obj3).getClass();
                h2 h2Var = k2Var3.f9964a;
                androidx.core.graphics.c cVarG = h2Var.g(519);
                androidx.core.graphics.c cVarD = com.airbnb.lottie.compose.a.d(cVarG, h2Var, 128);
                ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                boolean z = layoutParams3 instanceof ViewGroup.MarginLayoutParams;
                if (z && Build.VERSION.SDK_INT <= 29) {
                    Context context = view3.getContext();
                    context.getClass();
                    int iA = kotlin.jvm.internal.u.A(context);
                    ViewGroup.LayoutParams layoutParams4 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                    if (iA != (marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0)) {
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                        ViewGroup.LayoutParams layoutParams5 = view3.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
                        int i6 = marginLayoutParams4 != null ? marginLayoutParams4.leftMargin : 0;
                        ViewGroup.LayoutParams layoutParams6 = view3.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : null;
                        int i7 = marginLayoutParams5 != null ? marginLayoutParams5.topMargin : 0;
                        ViewGroup.LayoutParams layoutParams7 = view3.getLayoutParams();
                        marginLayoutParams = layoutParams7 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams7 : null;
                        marginLayoutParams3.setMargins(i6, i7, marginLayoutParams != null ? marginLayoutParams.rightMargin : 0, iA);
                        view3.setLayoutParams(layoutParams3);
                    }
                } else if (z) {
                    int iMax = Math.max(cVarG.f9753d, cVarD.f9753d);
                    ViewGroup.LayoutParams layoutParams8 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams6 = layoutParams8 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams8 : null;
                    if (iMax != (marginLayoutParams6 != null ? marginLayoutParams6.bottomMargin : 0)) {
                        ViewGroup.MarginLayoutParams marginLayoutParams7 = (ViewGroup.MarginLayoutParams) layoutParams3;
                        ViewGroup.LayoutParams layoutParams9 = view3.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams8 = layoutParams9 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams9 : null;
                        int i8 = marginLayoutParams8 != null ? marginLayoutParams8.leftMargin : 0;
                        ViewGroup.LayoutParams layoutParams10 = view3.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams9 = layoutParams10 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams10 : null;
                        int i9 = marginLayoutParams9 != null ? marginLayoutParams9.topMargin : 0;
                        ViewGroup.LayoutParams layoutParams11 = view3.getLayoutParams();
                        marginLayoutParams = layoutParams11 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams11 : null;
                        marginLayoutParams7.setMargins(i8, i9, marginLayoutParams != null ? marginLayoutParams.rightMargin : 0, iMax);
                        view3.setLayoutParams(layoutParams3);
                    }
                }
                return Unit.f87273a;
            default:
                ((Integer) obj2).intValue();
                ((Float) obj3).floatValue();
                ((String) obj).getClass();
                return Unit.f87273a;
        }
    }
}
