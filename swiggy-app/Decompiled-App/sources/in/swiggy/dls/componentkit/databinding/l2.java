package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class l2 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80572a;
    public final ConstraintLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FrameLayout f80573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FrameLayout f80574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f80575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AppCompatImageView f80576f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DlsTextView f80577g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AppCompatImageView f80578h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DlsTextView f80579i;

    public l2(ViewGroup viewGroup, ConstraintLayout constraintLayout, FrameLayout frameLayout, FrameLayout frameLayout2, DlsTextView dlsTextView, AppCompatImageView appCompatImageView, DLSLottieAnimationView dLSLottieAnimationView, DlsTextView dlsTextView2, AppCompatImageView appCompatImageView2, DLSLottieAnimationView dLSLottieAnimationView2, DlsTextView dlsTextView3) {
        this.f80572a = viewGroup;
        this.b = constraintLayout;
        this.f80573c = frameLayout;
        this.f80574d = frameLayout2;
        this.f80575e = dlsTextView;
        this.f80576f = appCompatImageView;
        this.f80577g = dlsTextView2;
        this.f80578h = appCompatImageView2;
        this.f80579i = dlsTextView3;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80572a;
    }
}
