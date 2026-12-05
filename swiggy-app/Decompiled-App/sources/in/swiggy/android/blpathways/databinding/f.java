package in.swiggy.android.blpathways.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f30554a;
    public final ConstraintLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsTextView f30555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f30556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f30557e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AppCompatImageView f30558f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final FrameLayout f30559g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DLSLottieAnimationView f30560h;

    public f(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, DlsTextView dlsTextView, View view, DlsTextView dlsTextView2, AppCompatImageView appCompatImageView, FrameLayout frameLayout, DLSLottieAnimationView dLSLottieAnimationView) {
        this.f30554a = constraintLayout;
        this.b = constraintLayout2;
        this.f30555c = dlsTextView;
        this.f30556d = view;
        this.f30557e = dlsTextView2;
        this.f30558f = appCompatImageView;
        this.f30559g = frameLayout;
        this.f30560h = dLSLottieAnimationView;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f30554a;
    }
}
