package com.google.android.material.appbar;

import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.k2;
import androidx.core.view.x0;
import com.google.android.material.internal.CollapsingTextHelper;
import java.util.WeakHashMap;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CollapsingToolbarLayout f21879a;

    public h(CollapsingToolbarLayout collapsingToolbarLayout) {
        this.f21879a = collapsingToolbarLayout;
    }

    @Override // com.google.android.material.appbar.f
    public final void a(AppBarLayout appBarLayout, int i2) {
        CollapsingToolbarLayout collapsingToolbarLayout = this.f21879a;
        CollapsingTextHelper collapsingTextHelper = collapsingToolbarLayout.f21867k;
        collapsingToolbarLayout.w = i2;
        k2 k2Var = collapsingToolbarLayout.y;
        int iD = k2Var != null ? k2Var.d() : 0;
        int childCount = collapsingToolbarLayout.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = collapsingToolbarLayout.getChildAt(i3);
            g gVar = (g) childAt.getLayoutParams();
            l lVarB = CollapsingToolbarLayout.b(childAt);
            int i4 = gVar.f21878a;
            if (i4 == 1) {
                lVarB.b(u.t(-i2, 0, ((collapsingToolbarLayout.getHeight() - CollapsingToolbarLayout.b(childAt).b) - childAt.getHeight()) - ((FrameLayout.LayoutParams) ((g) childAt.getLayoutParams())).bottomMargin));
            } else if (i4 == 2) {
                lVarB.b(Math.round((-i2) * gVar.b));
            }
        }
        collapsingToolbarLayout.d();
        if (collapsingToolbarLayout.p != null && iD > 0) {
            WeakHashMap weakHashMap = x0.f10008a;
            collapsingToolbarLayout.postInvalidateOnAnimation();
        }
        int height = collapsingToolbarLayout.getHeight();
        WeakHashMap weakHashMap2 = x0.f10008a;
        int minimumHeight = (height - collapsingToolbarLayout.getMinimumHeight()) - iD;
        float scrimVisibleHeightTrigger = height - collapsingToolbarLayout.getScrimVisibleHeightTrigger();
        float f2 = minimumHeight;
        collapsingTextHelper.setFadeModeStartFraction(Math.min(1.0f, scrimVisibleHeightTrigger / f2));
        collapsingTextHelper.setCurrentOffsetY(collapsingToolbarLayout.w + minimumHeight);
        collapsingTextHelper.setExpansionFraction(Math.abs(i2) / f2);
    }
}
