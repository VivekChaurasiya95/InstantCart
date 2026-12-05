package in.swiggy.android.commonsui.utils;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.h2;
import androidx.core.view.k2;
import in.swiggy.android.suggesterpage.activity.SuggesterActivity;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o implements androidx.core.view.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32652a;
    public final /* synthetic */ View b;

    public /* synthetic */ o(View view, int i2) {
        this.f32652a = i2;
        this.b = view;
    }

    @Override // androidx.core.view.x
    public final k2 h(View view, k2 k2Var) {
        int i2 = this.f32652a;
        View view2 = this.b;
        switch (i2) {
            case 0:
                view.getClass();
                h2 h2Var = k2Var.f9964a;
                androidx.core.graphics.c cVarG = h2Var.g(519);
                androidx.core.graphics.c cVarD = com.airbnb.lottie.compose.a.d(cVarG, h2Var, 128);
                if (Build.VERSION.SDK_INT <= 29) {
                    Context context = view2.getContext();
                    context.getClass();
                    Resources resources = context.getResources();
                    int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
                    view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0);
                } else {
                    view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), Math.max(cVarG.f9753d, cVarD.f9753d));
                }
                return k2Var;
            default:
                int i3 = SuggesterActivity.w;
                view.getClass();
                int i4 = k2Var.f9964a.g(519).f9753d;
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    return null;
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.height = i4;
                layoutParams2.gravity = 80;
                view2.setLayoutParams(layoutParams2);
                view2.setVisibility(i4 <= 0 ? 8 : 0);
                return k2Var;
        }
    }
}
