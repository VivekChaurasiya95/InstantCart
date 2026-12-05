package androidx.compose.ui.viewinterop;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.w;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.node.f0;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f8775a;
    public final /* synthetic */ f0 b;

    public b(c cVar, f0 f0Var) {
        this.f8775a = cVar;
        this.b = f0Var;
    }

    @Override // androidx.compose.ui.layout.z0
    public final int maxIntrinsicHeight(w wVar, List list, int i2) {
        c cVar = this.f8775a;
        ViewGroup.LayoutParams layoutParams = cVar.getLayoutParams();
        layoutParams.getClass();
        cVar.measure(c.i(cVar, 0, i2, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return cVar.getMeasuredHeight();
    }

    @Override // androidx.compose.ui.layout.z0
    public final int maxIntrinsicWidth(w wVar, List list, int i2) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        c cVar = this.f8775a;
        ViewGroup.LayoutParams layoutParams = cVar.getLayoutParams();
        layoutParams.getClass();
        cVar.measure(iMakeMeasureSpec, c.i(cVar, 0, i2, layoutParams.height));
        return cVar.getMeasuredWidth();
    }

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final a1 mo3measure3p2s80s(b1 b1Var, List list, long j2) {
        final c cVar = this.f8775a;
        if (cVar.getChildCount() == 0) {
            return b1Var.c0(androidx.compose.ui.unit.b.k(j2), androidx.compose.ui.unit.b.j(j2), p0.c(), AndroidViewHolder$layoutNode$1$5$measure$1.b);
        }
        if (androidx.compose.ui.unit.b.k(j2) != 0) {
            cVar.getChildAt(0).setMinimumWidth(androidx.compose.ui.unit.b.k(j2));
        }
        if (androidx.compose.ui.unit.b.j(j2) != 0) {
            cVar.getChildAt(0).setMinimumHeight(androidx.compose.ui.unit.b.j(j2));
        }
        int iK = androidx.compose.ui.unit.b.k(j2);
        int i2 = androidx.compose.ui.unit.b.i(j2);
        ViewGroup.LayoutParams layoutParams = cVar.getLayoutParams();
        layoutParams.getClass();
        int i3 = c.i(cVar, iK, i2, layoutParams.width);
        int iJ = androidx.compose.ui.unit.b.j(j2);
        int iH = androidx.compose.ui.unit.b.h(j2);
        ViewGroup.LayoutParams layoutParams2 = cVar.getLayoutParams();
        layoutParams2.getClass();
        cVar.measure(i3, c.i(cVar, iJ, iH, layoutParams2.height));
        int measuredWidth = cVar.getMeasuredWidth();
        int measuredHeight = cVar.getMeasuredHeight();
        final f0 f0Var = this.b;
        return b1Var.c0(measuredWidth, measuredHeight, p0.c(), new Function1<s1, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$5$measure$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                e.a(cVar, f0Var);
                return Unit.f87273a;
            }
        });
    }

    @Override // androidx.compose.ui.layout.z0
    public final int minIntrinsicHeight(w wVar, List list, int i2) {
        c cVar = this.f8775a;
        ViewGroup.LayoutParams layoutParams = cVar.getLayoutParams();
        layoutParams.getClass();
        cVar.measure(c.i(cVar, 0, i2, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return cVar.getMeasuredHeight();
    }

    @Override // androidx.compose.ui.layout.z0
    public final int minIntrinsicWidth(w wVar, List list, int i2) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        c cVar = this.f8775a;
        ViewGroup.LayoutParams layoutParams = cVar.getLayoutParams();
        layoutParams.getClass();
        cVar.measure(iMakeMeasureSpec, c.i(cVar, 0, i2, layoutParams.height));
        return cVar.getMeasuredWidth();
    }
}
