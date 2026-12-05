package in.swiggy.android.fragmentservices.impl;

import android.view.View;
import android.widget.FrameLayout;
import in.swiggy.android.dagger.z2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51564a;
    public final /* synthetic */ l b;

    public /* synthetic */ g(l lVar, int i2) {
        this.f51564a = i2;
        this.b = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        View view2;
        FrameLayout frameLayout;
        View view3;
        View view4;
        int i2 = this.f51564a;
        l lVar = this.b;
        switch (i2) {
            case 0:
                lVar.y = false;
                lVar.z = false;
                z2 z2Var = lVar.f51575f;
                if (z2Var != null && (view3 = (View) z2Var.f40677e) != null) {
                    view3.setVisibility(8);
                }
                z2 z2Var2 = lVar.f51575f;
                if (z2Var2 != null && (frameLayout = (FrameLayout) z2Var2.f40675c) != null) {
                    frameLayout.setVisibility(8);
                }
                z2 z2Var3 = lVar.f51575f;
                if (z2Var3 != null && (view2 = (View) z2Var3.f40676d) != null) {
                    view2.setVisibility(8);
                }
                z2 z2Var4 = lVar.f51575f;
                if (z2Var4 != null && (view = (View) z2Var4.f40676d) != null) {
                    view.setOnClickListener(null);
                    break;
                }
                break;
            case 1:
                z2 z2Var5 = lVar.f51575f;
                if (z2Var5 != null && (view4 = (View) z2Var5.f40679g) != null) {
                    view4.setVisibility(8);
                    break;
                }
                break;
            default:
                lVar.x = false;
                lVar.z = true;
                break;
        }
    }
}
