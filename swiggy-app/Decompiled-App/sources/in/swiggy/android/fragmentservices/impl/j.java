package in.swiggy.android.fragmentservices.impl;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.n;
import in.swiggy.android.dagger.z2;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends androidx.databinding.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ObservableBoolean f51569a;
    public final /* synthetic */ l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f51570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f51571d;

    public j(ObservableBoolean observableBoolean, l lVar, int i2, int i3) {
        this.f51569a = observableBoolean;
        this.b = lVar;
        this.f51570c = i2;
        this.f51571d = i3;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, n nVar) {
        FrameLayout frameLayout;
        boolean z = this.f51569a.b;
        z2 z2Var = this.b.f51575f;
        if (z2Var == null || (frameLayout = (FrameLayout) z2Var.n) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = z ? this.f51571d : this.f51570c;
            frameLayout.setLayoutParams(marginLayoutParams);
        }
    }
}
