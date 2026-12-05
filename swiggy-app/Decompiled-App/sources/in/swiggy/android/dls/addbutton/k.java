package in.swiggy.android.dls.addbutton;

import android.view.animation.Animation;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43969a;
    public final /* synthetic */ AddItemButtonV2 b;

    public /* synthetic */ k(AddItemButtonV2 addItemButtonV2, int i2) {
        this.f43969a = i2;
        this.b = addItemButtonV2;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        int i2 = this.f43969a;
        AddItemButtonV2 addItemButtonV2 = this.b;
        animation.getClass();
        switch (i2) {
            case 0:
                AddItemButtonV2.m(addItemButtonV2);
                addItemButtonV2.getDecrementButton().clearAnimation();
                break;
            case 1:
                addItemButtonV2.getIncrementButton$lib_release().clearAnimation();
                break;
            case 2:
                AddItemButtonV2.m(addItemButtonV2);
                addItemButtonV2.getDecrementButton().clearAnimation();
                break;
            default:
                addItemButtonV2.getIncrementButton$lib_release().clearAnimation();
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        int i2 = this.f43969a;
        animation.getClass();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        int i2 = this.f43969a;
        animation.getClass();
    }
}
