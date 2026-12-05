package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class e2 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f80456a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f80457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatTextView f80458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AppCompatImageView f80459e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f80460f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AppCompatImageView f80461g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final FrameLayout f80462h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DlsTextView f80463i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DlsTextView f80464j;

    public e2(ConstraintLayout constraintLayout, View view, ConstraintLayout constraintLayout2, AppCompatTextView appCompatTextView, AppCompatImageView appCompatImageView, View view2, AppCompatImageView appCompatImageView2, FrameLayout frameLayout, DlsTextView dlsTextView, DlsTextView dlsTextView2) {
        this.f80456a = constraintLayout;
        this.b = view;
        this.f80457c = constraintLayout2;
        this.f80458d = appCompatTextView;
        this.f80459e = appCompatImageView;
        this.f80460f = view2;
        this.f80461g = appCompatImageView2;
        this.f80462h = frameLayout;
        this.f80463i = dlsTextView;
        this.f80464j = dlsTextView2;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80456a;
    }
}
