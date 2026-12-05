package in.swiggy.android.instamart.discovery.landing.compose.screen;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class w implements androidx.core.view.x, io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f53903a;

    public /* synthetic */ w(Object obj) {
        this.f53903a = obj;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        ((c2) this.f53903a).invoke(obj);
    }

    @Override // androidx.core.view.x
    public androidx.core.view.k2 h(View view, androidx.core.view.k2 k2Var) {
        ViewGroup viewGroup = (ViewGroup) this.f53903a;
        view.getClass();
        androidx.core.view.h2 h2Var = k2Var.f9964a;
        androidx.core.graphics.c cVarG = h2Var.g(519);
        int iMax = Math.max(cVarG.f9753d, com.airbnb.lottie.compose.a.d(cVarG, h2Var, 128).f9753d);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            int i2 = -viewGroup.getPaddingTop();
            int paddingBottom = iMax - viewGroup.getPaddingBottom();
            if (marginLayoutParams.topMargin != i2 || marginLayoutParams.bottomMargin != paddingBottom) {
                marginLayoutParams.topMargin = i2;
                marginLayoutParams.bottomMargin = paddingBottom;
                view.setLayoutParams(marginLayoutParams);
            }
        }
        return k2Var;
    }
}
