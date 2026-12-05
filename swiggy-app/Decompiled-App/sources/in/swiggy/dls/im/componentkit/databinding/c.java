package in.swiggy.dls.im.componentkit.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.im.componentkit.croutons.cart.InstamartCartCroutonV2;
import in.swiggy.dls.im.componentkit.croutons.cart.MultiSegmentProgressBar;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InstamartCartCroutonV2 f83618a;
    public final Group b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FrameLayout f83619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageCard f83620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConstraintLayout f83621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final FrameLayout f83622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AppCompatImageView f83623g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AppCompatImageView f83624h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MultiSegmentProgressBar f83625i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DLSLottieAnimationView f83626j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DlsTextView f83627k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final DlsTextView f83628l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ConstraintLayout f83629m;
    public final View n;
    public final LinearLayoutCompat o;
    public final DlsTextView p;

    public c(InstamartCartCroutonV2 instamartCartCroutonV2, Group group, FrameLayout frameLayout, ImageCard imageCard, ConstraintLayout constraintLayout, FrameLayout frameLayout2, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, MultiSegmentProgressBar multiSegmentProgressBar, DLSLottieAnimationView dLSLottieAnimationView, DlsTextView dlsTextView, DlsTextView dlsTextView2, ConstraintLayout constraintLayout2, View view, LinearLayoutCompat linearLayoutCompat, DlsTextView dlsTextView3) {
        this.f83618a = instamartCartCroutonV2;
        this.b = group;
        this.f83619c = frameLayout;
        this.f83620d = imageCard;
        this.f83621e = constraintLayout;
        this.f83622f = frameLayout2;
        this.f83623g = appCompatImageView;
        this.f83624h = appCompatImageView2;
        this.f83625i = multiSegmentProgressBar;
        this.f83626j = dLSLottieAnimationView;
        this.f83627k = dlsTextView;
        this.f83628l = dlsTextView2;
        this.f83629m = constraintLayout2;
        this.n = view;
        this.o = linearLayoutCompat;
        this.p = dlsTextView3;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f83618a;
    }
}
