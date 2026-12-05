package in.swiggy.android.foodcommons.adapters;

import android.view.View;
import android.view.animation.Animation;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51343a;
    public final /* synthetic */ View b;

    public /* synthetic */ c(View view, int i2) {
        this.f51343a = i2;
        this.b = view;
    }

    public final void a(Animation animation) {
        animation.getClass();
    }

    public final void b(Animation animation) {
        animation.getClass();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        int i2 = this.f51343a;
        View view = this.b;
        switch (i2) {
            case 1:
                view.setVisibility(4);
                break;
            case 2:
                animation.getClass();
                animation.getClass();
                view.setVisibility(8);
                break;
            default:
                a(animation);
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        animation.getClass();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        int i2 = this.f51343a;
        View view = this.b;
        switch (i2) {
            case 0:
                view.setVisibility(0);
                break;
            case 1:
            default:
                b(animation);
                break;
            case 2:
                animation.getClass();
                animation.getClass();
                view.setVisibility(0);
                break;
        }
    }
}
