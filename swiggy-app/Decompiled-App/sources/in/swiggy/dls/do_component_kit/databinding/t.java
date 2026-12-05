package in.swiggy.dls.do_component_kit.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoView;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.dls.common_component_kit.view.dotIndicator.CanvasDotIndicator;
import in.swiggy.dls.componentkit.view.recycler.AutoScrollRecyclerView;

/* JADX INFO: loaded from: classes8.dex */
public final class t implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f82667a;
    public final AppCompatImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f82668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ExoPlayerCustomVideoView f82669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AppCompatImageView f82670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AutoScrollRecyclerView f82671f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CanvasDotIndicator f82672g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DLSLottieAnimationView f82673h;

    public t(View view, AppCompatImageView appCompatImageView, View view2, ExoPlayerCustomVideoView exoPlayerCustomVideoView, AppCompatImageView appCompatImageView2, AutoScrollRecyclerView autoScrollRecyclerView, CanvasDotIndicator canvasDotIndicator, DLSLottieAnimationView dLSLottieAnimationView) {
        this.f82667a = view;
        this.b = appCompatImageView;
        this.f82668c = view2;
        this.f82669d = exoPlayerCustomVideoView;
        this.f82670e = appCompatImageView2;
        this.f82671f = autoScrollRecyclerView;
        this.f82672g = canvasDotIndicator;
        this.f82673h = dLSLottieAnimationView;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f82667a;
    }
}
