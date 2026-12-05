package in.swiggy.dls.common_component_kit.util.bindingadapters;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.h2;
import androidx.core.view.k2;
import com.bumptech.glide.d;
import kotlin.Unit;
import kotlin.jvm.functions.c;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f79770a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f79771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f79772d;

    public /* synthetic */ b(boolean z, boolean z2, ViewGroup viewGroup, int i2) {
        this.f79770a = i2;
        this.b = z;
        this.f79771c = z2;
        this.f79772d = viewGroup;
    }

    /* JADX WARN: Code duplicated, block: B:80:0x0106  */
    /* JADX WARN: Code duplicated, block: B:82:0x010e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0113  */
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i2 = this.f79770a;
        ViewGroup viewGroup = this.f79772d;
        boolean z2 = this.f79771c;
        boolean z3 = this.b;
        View view = (View) obj;
        k2 k2Var = (k2) obj2;
        a aVar = (a) obj3;
        switch (i2) {
            case 0:
                view.getClass();
                k2Var.getClass();
                aVar.getClass();
                int i3 = aVar.f79768c;
                int i4 = aVar.b;
                int i5 = aVar.f79767a;
                int i6 = aVar.f79769d;
                h2 h2Var = k2Var.f9964a;
                androidx.core.graphics.c cVarG = h2Var.g(519);
                androidx.core.graphics.c cVarD = com.airbnb.lottie.compose.a.d(cVarG, h2Var, 128);
                int iMax = z3 ? Math.max(cVarG.b, cVarD.b) : 0;
                int iMax2 = z2 ? Math.max(cVarG.f9753d, cVarD.f9753d) : 0;
                z = z2 && !z3;
                boolean zE = Intrinsics.e(viewGroup.getTag(), "paddingApplied");
                if (Build.VERSION.SDK_INT <= 29 && z && !zE) {
                    Context context = viewGroup.getContext();
                    context.getClass();
                    int iP = i6 + d.P(context);
                    if (viewGroup.getPaddingBottom() != iP) {
                        viewGroup.setTag("paddingApplied");
                        viewGroup.setPadding(i5, i4, i3, iP);
                    }
                } else if ((viewGroup.getPaddingLeft() != i5 || viewGroup.getPaddingTop() != i4 + iMax || viewGroup.getPaddingBottom() != i6 + iMax2 || viewGroup.getPaddingRight() != i3) && !zE) {
                    viewGroup.setTag("paddingApplied");
                    viewGroup.setPadding(i5, i4 + iMax, i3, i6 + iMax2);
                }
                break;
            default:
                view.getClass();
                k2Var.getClass();
                aVar.getClass();
                h2 h2Var2 = k2Var.f9964a;
                androidx.core.graphics.c cVarG2 = h2Var2.g(519);
                androidx.core.graphics.c cVarD2 = com.airbnb.lottie.compose.a.d(cVarG2, h2Var2, 128);
                int iMax3 = z3 ? Math.max(cVarG2.b, cVarD2.b) : 0;
                int iMax4 = z2 ? Math.max(cVarG2.f9753d, cVarD2.f9753d) : 0;
                z = !z3 && z2;
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && Build.VERSION.SDK_INT <= 29 && z) {
                    Context context2 = viewGroup.getContext();
                    context2.getClass();
                    int iP2 = d.P(context2);
                    ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                    if (iP2 != (marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0)) {
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams;
                        ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                        int i7 = marginLayoutParams4 != null ? marginLayoutParams4.leftMargin : 0;
                        ViewGroup.LayoutParams layoutParams4 = viewGroup.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                        int i8 = marginLayoutParams5 != null ? marginLayoutParams5.topMargin : 0;
                        ViewGroup.LayoutParams layoutParams5 = viewGroup.getLayoutParams();
                        marginLayoutParams = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
                        marginLayoutParams3.setMargins(i7, i8, marginLayoutParams != null ? marginLayoutParams.rightMargin : 0, iP2);
                        viewGroup.setLayoutParams(layoutParams);
                    }
                } else {
                    ViewGroup.LayoutParams layoutParams6 = viewGroup.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams6 = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : null;
                    if (iMax4 == (marginLayoutParams6 != null ? marginLayoutParams6.bottomMargin : 0)) {
                        ViewGroup.LayoutParams layoutParams7 = viewGroup.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams7 = layoutParams7 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams7 : null;
                        if (iMax3 == (marginLayoutParams7 != null ? marginLayoutParams7.topMargin : 0)) {
                            ViewGroup.LayoutParams layoutParams8 = viewGroup.getLayoutParams();
                            ViewGroup.MarginLayoutParams marginLayoutParams8 = layoutParams8 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams8 : null;
                            if ((marginLayoutParams8 != null ? marginLayoutParams8.leftMargin : 0) == 0) {
                                ViewGroup.LayoutParams layoutParams9 = viewGroup.getLayoutParams();
                                ViewGroup.MarginLayoutParams marginLayoutParams9 = layoutParams9 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams9 : null;
                                if ((marginLayoutParams9 != null ? marginLayoutParams9.rightMargin : 0) != 0) {
                                    ViewGroup.LayoutParams layoutParams10 = viewGroup.getLayoutParams();
                                    marginLayoutParams = layoutParams10 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams10 : null;
                                    if (marginLayoutParams != null) {
                                        marginLayoutParams.setMargins(0, iMax3, 0, iMax4);
                                        viewGroup.setLayoutParams(marginLayoutParams);
                                    }
                                }
                            } else {
                                ViewGroup.LayoutParams layoutParams11 = viewGroup.getLayoutParams();
                                if (layoutParams11 instanceof ViewGroup.MarginLayoutParams) {
                                }
                                if (marginLayoutParams != null) {
                                    marginLayoutParams.setMargins(0, iMax3, 0, iMax4);
                                    viewGroup.setLayoutParams(marginLayoutParams);
                                }
                            }
                        } else {
                            ViewGroup.LayoutParams layoutParams12 = viewGroup.getLayoutParams();
                            if (layoutParams12 instanceof ViewGroup.MarginLayoutParams) {
                            }
                            if (marginLayoutParams != null) {
                                marginLayoutParams.setMargins(0, iMax3, 0, iMax4);
                                viewGroup.setLayoutParams(marginLayoutParams);
                            }
                        }
                    } else {
                        ViewGroup.LayoutParams layoutParams13 = viewGroup.getLayoutParams();
                        if (layoutParams13 instanceof ViewGroup.MarginLayoutParams) {
                        }
                        if (marginLayoutParams != null) {
                            marginLayoutParams.setMargins(0, iMax3, 0, iMax4);
                            viewGroup.setLayoutParams(marginLayoutParams);
                        }
                    }
                }
                break;
        }
        return Unit.f87273a;
    }
}
