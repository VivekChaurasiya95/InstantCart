package in.swiggy.android.dls.addbutton;

import android.view.animation.Animation;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43947a;
    public final /* synthetic */ AddItemButton b;

    public /* synthetic */ e(AddItemButton addItemButton, int i2) {
        this.f43947a = i2;
        this.b = addItemButton;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        int i2 = this.f43947a;
        AddItemButton addItemButton = this.b;
        animation.getClass();
        switch (i2) {
            case 0:
                AddItemButton.n(addItemButton);
                addItemButton.getDecrementButton().clearAnimation();
                break;
            case 1:
                addItemButton.getIncrementButton().clearAnimation();
                break;
            case 2:
                AddItemButton.n(addItemButton);
                addItemButton.getDecrementButton().clearAnimation();
                break;
            default:
                addItemButton.getIncrementButton().clearAnimation();
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        int i2 = this.f43947a;
        animation.getClass();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        int i2 = this.f43947a;
        animation.getClass();
    }
}
