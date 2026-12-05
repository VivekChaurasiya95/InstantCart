package androidx.appcompat.app;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.core.view.h1;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class x extends h1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f333d;

    public /* synthetic */ x(Object obj, int i2) {
        this.f332c = i2;
        this.f333d = obj;
    }

    @Override // androidx.core.view.g1
    public final void onAnimationEnd(View view) {
        int i2 = this.f332c;
        Object obj = this.f333d;
        switch (i2) {
            case 0:
                n0 n0Var = (n0) ((y) obj).b;
                n0Var.v.setAlpha(1.0f);
                n0Var.y.e(null);
                n0Var.y = null;
                break;
            case 1:
                n0 n0Var2 = (n0) obj;
                n0Var2.v.setAlpha(1.0f);
                n0Var2.y.e(null);
                n0Var2.y = null;
                break;
            default:
                n0 n0Var3 = (n0) ((com.airbnb.lottie.network.f) obj).f14457c;
                n0Var3.v.setVisibility(8);
                PopupWindow popupWindow = n0Var3.w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (n0Var3.v.getParent() instanceof View) {
                    View view2 = (View) n0Var3.v.getParent();
                    WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                    androidx.core.view.m0.c(view2);
                }
                n0Var3.v.e();
                n0Var3.y.e(null);
                n0Var3.y = null;
                ViewGroup viewGroup = n0Var3.A;
                WeakHashMap weakHashMap2 = androidx.core.view.x0.f10008a;
                androidx.core.view.m0.c(viewGroup);
                break;
        }
    }

    @Override // androidx.core.view.h1, androidx.core.view.g1
    public void onAnimationStart(View view) {
        int i2 = this.f332c;
        Object obj = this.f333d;
        switch (i2) {
            case 0:
                ((n0) ((y) obj).b).v.setVisibility(0);
                break;
            case 1:
                n0 n0Var = (n0) obj;
                n0Var.v.setVisibility(0);
                if (n0Var.v.getParent() instanceof View) {
                    View view2 = (View) n0Var.v.getParent();
                    WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                    androidx.core.view.m0.c(view2);
                }
                break;
            default:
                super.onAnimationStart(view);
                break;
        }
    }
}
