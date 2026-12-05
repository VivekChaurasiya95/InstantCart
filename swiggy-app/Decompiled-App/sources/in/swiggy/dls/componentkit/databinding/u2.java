package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes.dex */
public final class u2 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80737a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FrameLayout f80738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f80739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f80740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f80741f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final FrameLayout f80742g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f80743h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f80744i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DlsTextView f80745j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ConstraintLayout f80746k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinearLayout f80747l;

    public u2(ViewGroup viewGroup, View view, FrameLayout frameLayout, View view2, View view3, View view4, FrameLayout frameLayout2, View view5, View view6, DlsTextView dlsTextView, ConstraintLayout constraintLayout, LinearLayout linearLayout) {
        this.f80737a = viewGroup;
        this.b = view;
        this.f80738c = frameLayout;
        this.f80739d = view2;
        this.f80740e = view3;
        this.f80741f = view4;
        this.f80742g = frameLayout2;
        this.f80743h = view5;
        this.f80744i = view6;
        this.f80745j = dlsTextView;
        this.f80746k = constraintLayout;
        this.f80747l = linearLayout;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80737a;
    }
}
