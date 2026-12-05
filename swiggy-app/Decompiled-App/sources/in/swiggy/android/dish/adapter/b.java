package in.swiggy.android.dish.adapter;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43336a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ConstraintLayout f43337c;

    public /* synthetic */ b(View view, ConstraintLayout constraintLayout, int i2) {
        this.f43336a = i2;
        this.b = view;
        this.f43337c = constraintLayout;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        switch (this.f43336a) {
            case 0:
                this.b.setVisibility(4);
                break;
            default:
                this.b.setVisibility(4);
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        int i2 = this.f43336a;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        int i2 = this.f43336a;
        ConstraintLayout constraintLayout = this.f43337c;
        View view = this.b;
        switch (i2) {
            case 0:
                view.setVisibility(0);
                view.startAnimation(AnimationUtils.loadAnimation(constraintLayout.getContext(), in.swiggy.android.dish.b.bg_view_scale_animation));
                break;
            default:
                view.setVisibility(0);
                view.startAnimation(AnimationUtils.loadAnimation(constraintLayout.getContext(), in.swiggy.android.dish.b.bg_view_scale_animation));
                break;
        }
    }

    private final void a(Animation animation) {
    }

    private final void b(Animation animation) {
    }
}
