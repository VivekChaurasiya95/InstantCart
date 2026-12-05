package in.swiggy.android.feature.dbbpopup.view;

import android.view.animation.Animation;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48405a;
    public final /* synthetic */ BottomBarPopup b;

    public /* synthetic */ b(BottomBarPopup bottomBarPopup, int i2) {
        this.f48405a = i2;
        this.b = bottomBarPopup;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        int i2 = this.f48405a;
        BottomBarPopup bottomBarPopup = this.b;
        switch (i2) {
            case 0:
                bottomBarPopup.setEnabled(true);
                bottomBarPopup.setVisibility(8);
                break;
            default:
                bottomBarPopup.setEnabled(true);
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        int i2 = this.f48405a;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        int i2 = this.f48405a;
        BottomBarPopup bottomBarPopup = this.b;
        switch (i2) {
            case 0:
                bottomBarPopup.setEnabled(false);
                bottomBarPopup.setVisibility(0);
                break;
            default:
                bottomBarPopup.setEnabled(false);
                bottomBarPopup.setVisibility(0);
                break;
        }
    }

    private final void a(Animation animation) {
    }

    private final void b(Animation animation) {
    }
}
