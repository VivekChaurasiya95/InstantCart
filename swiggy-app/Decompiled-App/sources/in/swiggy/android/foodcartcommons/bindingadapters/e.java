package in.swiggy.android.foodcartcommons.bindingadapters;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.h2;
import androidx.core.view.k2;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.dls.h;
import in.swiggy.android.feature.landing.viewmodel.k0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e {
    public static void a(FrameLayout frameLayout, boolean z, boolean z2, k2 k2Var) {
        h2 h2Var = k2Var.f9964a;
        int iMax = 0;
        View childAt = frameLayout.getChildAt(0);
        if (childAt == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        int dimensionPixelSize = frameLayout.getResources().getDimensionPixelSize(z ? h.spacing_x_small : h.spacing_xx_small);
        if (z && !z2) {
            iMax = Math.max(h2Var.g(519).f9753d, h2Var.g(128).f9753d);
        }
        layoutParams2.setMargins(layoutParams2.leftMargin, frameLayout.getResources().getDimensionPixelSize(h.spacing_xx_small), layoutParams2.rightMargin, dimensionPixelSize + iMax);
        childAt.setLayoutParams(layoutParams2);
    }

    public static void b(View view, k0 k0Var, LifecycleOwner lifecycleOwner) {
        AppCompatActivity appCompatActivity;
        if (lifecycleOwner == null) {
            return;
        }
        Context context = view.getContext();
        context.getClass();
        while (true) {
            if (!(context instanceof AppCompatActivity)) {
                if (!(context instanceof ContextWrapper)) {
                    appCompatActivity = null;
                    break;
                } else {
                    context = ((ContextWrapper) context).getBaseContext();
                    context.getClass();
                }
            } else {
                appCompatActivity = (AppCompatActivity) context;
                break;
            }
        }
        if (appCompatActivity == null) {
            return;
        }
        n.w(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new FoodCartBindingAdapters$collectMroCartDialogEvents$1(lifecycleOwner, k0Var, view, appCompatActivity, null), 3);
    }
}
