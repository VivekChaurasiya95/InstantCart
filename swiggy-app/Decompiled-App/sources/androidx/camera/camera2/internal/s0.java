package androidx.camera.camera2.internal;

import android.content.Context;
import android.content.res.Resources;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import in.swiggy.android.dodigitalmenu.view.ParentCategoryView;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s0 implements androidx.camera.core.impl.utils.futures.a, com.google.android.exoplayer2.util.h, androidx.core.view.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1208a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1209c;

    public /* synthetic */ s0(Object obj, int i2, int i3) {
        this.f1208a = i3;
        this.f1209c = obj;
        this.b = i2;
    }

    @Override // androidx.camera.core.impl.utils.futures.a
    public com.google.common.util.concurrent.j apply(Object obj) {
        v0 v0Var = (v0) this.f1209c;
        TotalCaptureResult totalCaptureResult = (TotalCaptureResult) obj;
        if (d1.g(this.b, totalCaptureResult)) {
            v0Var.f1255g = 5000000000L;
        }
        return v0Var.f1257i.a(totalCaptureResult);
    }

    @Override // androidx.core.view.x
    public androidx.core.view.k2 h(View view, androidx.core.view.k2 k2Var) {
        int i2 = this.f1208a;
        int iMax = 0;
        int i3 = this.b;
        Object obj = this.f1209c;
        switch (i2) {
            case 2:
                ParentCategoryView parentCategoryView = (ParentCategoryView) obj;
                view.getClass();
                androidx.core.view.h2 h2Var = k2Var.f9964a;
                androidx.core.graphics.c cVarG = h2Var.g(519);
                androidx.core.graphics.c cVarD = com.airbnb.lottie.compose.a.d(cVarG, h2Var, 128);
                if (Build.VERSION.SDK_INT <= 29) {
                    Context context = parentCategoryView.getContext();
                    context.getClass();
                    Resources resources = context.getResources();
                    int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
                    if (identifier > 0) {
                        iMax = resources.getDimensionPixelSize(identifier);
                    }
                } else {
                    iMax = Math.max(cVarG.f9753d, cVarD.f9753d);
                }
                int i4 = i3 + iMax;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return null;
                }
                layoutParams.height = i4;
                view.setLayoutParams(layoutParams);
                return k2Var;
            default:
                View view2 = (View) obj;
                view.getClass();
                int i5 = k2Var.f9964a.g(519).f9753d;
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                if (layoutParams2 == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    return null;
                }
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
                layoutParams3.height = i5;
                layoutParams3.gravity = 80;
                view2.setLayoutParams(layoutParams3);
                view2.setBackgroundColor(i3);
                view2.setVisibility(i5 <= 0 ? 8 : 0);
                return k2Var;
        }
    }

    @Override // com.google.android.exoplayer2.util.h
    public void invoke(Object obj) {
        ((com.google.android.exoplayer2.m1) obj).onMediaItemTransition((com.google.android.exoplayer2.x0) this.f1209c, this.b);
    }
}
