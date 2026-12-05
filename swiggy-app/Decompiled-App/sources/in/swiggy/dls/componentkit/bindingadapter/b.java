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
public final /* synthetic */ class b implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f80239a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f80240c;

    public /* synthetic */ b(int i2, boolean z, boolean z2) {
        this.f80239a = i2;
        this.b = z;
        this.f80240c = z2;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x017e  */
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i2 = this.f80239a;
        boolean z2 = this.f80240c;
        boolean z3 = this.b;
        View view = (View) obj;
        k2 k2Var = (k2) obj2;
        a aVar = (a) obj3;
        switch (i2) {
            case 0:
                view.getClass();
                k2Var.getClass();
                aVar.getClass();
                h2 h2Var = k2Var.f9964a;
                androidx.core.graphics.c cVarG = h2Var.g(519);
                androidx.core.graphics.c cVarD = com.airbnb.lottie.compose.a.d(cVarG, h2Var, 128);
                int iMax = z3 ? Math.max(cVarG.b, cVarD.b) : 0;
                int iMax2 = z2 ? Math.max(cVarG.f9753d, cVarD.f9753d) : 0;
                z = !z3 && z2;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                boolean z4 = layoutParams instanceof ViewGroup.MarginLayoutParams;
                if (z4 && Build.VERSION.SDK_INT <= 29 && z) {
                    Context context = view.getContext();
                    context.getClass();
                    int iA = u.A(context);
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                    if (iA != (marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0)) {
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams;
                        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                        int i3 = marginLayoutParams4 != null ? marginLayoutParams4.leftMargin : 0;
                        ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                        int i4 = marginLayoutParams5 != null ? marginLayoutParams5.topMargin : 0;
                        ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
                        marginLayoutParams = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
                        marginLayoutParams3.setMargins(i3, i4, marginLayoutParams != null ? marginLayoutParams.rightMargin : 0, iA);
                        view.setLayoutParams(layoutParams);
                    }
                } else if (z4) {
                    ViewGroup.LayoutParams layoutParams6 = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams6 = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : null;
                    if (iMax2 == (marginLayoutParams6 != null ? marginLayoutParams6.bottomMargin : 0)) {
                        ViewGroup.LayoutParams layoutParams7 = view.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams7 = layoutParams7 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams7 : null;
                        if (iMax == (marginLayoutParams7 != null ? marginLayoutParams7.topMargin : 0)) {
                            ViewGroup.LayoutParams layoutParams8 = view.getLayoutParams();
                            ViewGroup.MarginLayoutParams marginLayoutParams8 = layoutParams8 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams8 : null;
                            if ((marginLayoutParams8 != null ? marginLayoutParams8.leftMargin : 0) == 0) {
                                ViewGroup.LayoutParams layoutParams9 = view.getLayoutParams();
                                marginLayoutParams = layoutParams9 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams9 : null;
                                if ((marginLayoutParams != null ? marginLayoutParams.rightMargin : 0) != 0) {
                                    ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, iMax, 0, iMax2);
                                    view.setLayoutParams(layoutParams);
                                }
                            } else {
                                ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, iMax, 0, iMax2);
                                view.setLayoutParams(layoutParams);
                            }
                        } else {
                            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, iMax, 0, iMax2);
                            view.setLayoutParams(layoutParams);
                        }
                    } else {
                        ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, iMax, 0, iMax2);
                        view.setLayoutParams(layoutParams);
                    }
                }
                break;
            default:
                view.getClass();
                k2Var.getClass();
                aVar.getClass();
                int i5 = aVar.f80237c;
                int i6 = aVar.b;
                int i7 = aVar.f80238d;
                int i8 = aVar.f80236a;
                h2 h2Var2 = k2Var.f9964a;
                androidx.core.graphics.c cVarG2 = h2Var2.g(519);
                androidx.core.graphics.c cVarD2 = com.airbnb.lottie.compose.a.d(cVarG2, h2Var2, 128);
                int iMax3 = z3 ? Math.max(cVarG2.b, cVarD2.b) : 0;
                int iMax4 = z2 ? Math.max(cVarG2.f9753d, cVarD2.f9753d) : 0;
                z = z2 && !z3;
                if (Build.VERSION.SDK_INT <= 29 && z) {
                    Context context2 = view.getContext();
                    context2.getClass();
                    int iA2 = i7 + u.A(context2);
                    if (view.getPaddingBottom() != iA2) {
                        view.setPadding(i8, i6, i5, iA2);
                    }
                } else if (view.getPaddingLeft() != i8 || view.getPaddingTop() != i6 + iMax3 || view.getPaddingBottom() != i7 + iMax4 || view.getPaddingRight() != i5) {
                    view.setPadding(i8, i6 + iMax3, i5, i7 + iMax4);
                }
                break;
        }
        return Unit.f87273a;
    }
}
