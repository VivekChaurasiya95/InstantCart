package in.swiggy.dls.componentkit.bindingadapter;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.h2;
import androidx.core.view.k2;
import kotlin.Unit;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f80244a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f80245c;

    public /* synthetic */ d(ViewGroup viewGroup, boolean z, boolean z2) {
        this.f80244a = z;
        this.b = z2;
        this.f80245c = viewGroup;
    }

    /* JADX WARN: Code duplicated, block: B:79:0x0101  */
    /* JADX WARN: Code duplicated, block: B:81:0x0109  */
    /* JADX WARN: Code duplicated, block: B:83:0x010e  */
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        k2 k2Var = (k2) obj2;
        ((View) obj).getClass();
        k2Var.getClass();
        ((a) obj3).getClass();
        h2 h2Var = k2Var.f9964a;
        androidx.core.graphics.c cVarG = h2Var.g(519);
        androidx.core.graphics.c cVarD = com.airbnb.lottie.compose.a.d(cVarG, h2Var, 128);
        boolean z = this.f80244a;
        int iMax = z ? Math.max(cVarG.b, cVarD.b) : 0;
        boolean z2 = this.b;
        int iMax2 = z2 ? Math.max(cVarG.f9753d, cVarD.f9753d) : 0;
        boolean z3 = !z && z2;
        ViewGroup viewGroup = this.f80245c;
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && Build.VERSION.SDK_INT <= 29 && z3) {
            Context context = viewGroup.getContext();
            context.getClass();
            int iA = u.A(context);
            ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (iA != (marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0)) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams;
                ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                int i2 = marginLayoutParams4 != null ? marginLayoutParams4.leftMargin : 0;
                ViewGroup.LayoutParams layoutParams4 = viewGroup.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                int i3 = marginLayoutParams5 != null ? marginLayoutParams5.topMargin : 0;
                ViewGroup.LayoutParams layoutParams5 = viewGroup.getLayoutParams();
                marginLayoutParams = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
                marginLayoutParams3.setMargins(i2, i3, marginLayoutParams != null ? marginLayoutParams.rightMargin : 0, iA);
                viewGroup.setLayoutParams(layoutParams);
            }
        } else {
            ViewGroup.LayoutParams layoutParams6 = viewGroup.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams6 = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : null;
            if (iMax2 == (marginLayoutParams6 != null ? marginLayoutParams6.bottomMargin : 0)) {
                ViewGroup.LayoutParams layoutParams7 = viewGroup.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams7 = layoutParams7 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams7 : null;
                if (iMax == (marginLayoutParams7 != null ? marginLayoutParams7.topMargin : 0)) {
                    ViewGroup.LayoutParams layoutParams8 = viewGroup.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams8 = layoutParams8 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams8 : null;
                    if ((marginLayoutParams8 != null ? marginLayoutParams8.leftMargin : 0) == 0) {
                        ViewGroup.LayoutParams layoutParams9 = viewGroup.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams9 = layoutParams9 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams9 : null;
                        if ((marginLayoutParams9 != null ? marginLayoutParams9.rightMargin : 0) != 0) {
                            ViewGroup.LayoutParams layoutParams10 = viewGroup.getLayoutParams();
                            marginLayoutParams = layoutParams10 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams10 : null;
                            if (marginLayoutParams != null) {
                                marginLayoutParams.setMargins(0, iMax, 0, iMax2);
                                viewGroup.setLayoutParams(marginLayoutParams);
                            }
                        }
                    } else {
                        ViewGroup.LayoutParams layoutParams11 = viewGroup.getLayoutParams();
                        if (layoutParams11 instanceof ViewGroup.MarginLayoutParams) {
                        }
                        if (marginLayoutParams != null) {
                            marginLayoutParams.setMargins(0, iMax, 0, iMax2);
                            viewGroup.setLayoutParams(marginLayoutParams);
                        }
                    }
                } else {
                    ViewGroup.LayoutParams layoutParams12 = viewGroup.getLayoutParams();
                    if (layoutParams12 instanceof ViewGroup.MarginLayoutParams) {
                    }
                    if (marginLayoutParams != null) {
                        marginLayoutParams.setMargins(0, iMax, 0, iMax2);
                        viewGroup.setLayoutParams(marginLayoutParams);
                    }
                }
            } else {
                ViewGroup.LayoutParams layoutParams13 = viewGroup.getLayoutParams();
                if (layoutParams13 instanceof ViewGroup.MarginLayoutParams) {
                }
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMargins(0, iMax, 0, iMax2);
                    viewGroup.setLayoutParams(marginLayoutParams);
                }
            }
        }
        return Unit.f87273a;
    }
}
