package in.swiggy.android.adapters;

import android.view.View;
import android.view.animation.Animation;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29939a;
    public final /* synthetic */ View b;

    public /* synthetic */ c(View view, int i2) {
        this.f29939a = i2;
        this.b = view;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        switch (this.f29939a) {
            case 0:
                animation.getClass();
                break;
            case 1:
                animation.getClass();
                break;
            case 2:
                animation.getClass();
                this.b.setVisibility(8);
                break;
            case 3:
                animation.getClass();
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        switch (this.f29939a) {
            case 0:
                animation.getClass();
                break;
            case 1:
                animation.getClass();
                break;
            case 2:
                animation.getClass();
                break;
            case 3:
                animation.getClass();
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        int i2 = this.f29939a;
        View view = this.b;
        switch (i2) {
            case 0:
                animation.getClass();
                view.setVisibility(0);
                break;
            case 1:
                animation.getClass();
                view.setVisibility(0);
                break;
            case 2:
                animation.getClass();
                break;
            case 3:
                animation.getClass();
                view.setVisibility(0);
                break;
            default:
                view.setVisibility(0);
                break;
        }
    }

    private final void a(Animation animation) {
    }

    private final void b(Animation animation) {
    }
}
