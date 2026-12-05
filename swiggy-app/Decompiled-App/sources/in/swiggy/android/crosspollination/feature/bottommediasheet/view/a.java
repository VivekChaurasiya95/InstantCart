package in.swiggy.android.crosspollination.feature.bottommediasheet.view;

import android.view.animation.Animation;
import in.swiggy.android.crosspollination.feature.bottommediasheet.viewmodel.b;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39150a;
    public final /* synthetic */ BottomMediaSheet b;

    public /* synthetic */ a(BottomMediaSheet bottomMediaSheet, int i2) {
        this.f39150a = i2;
        this.b = bottomMediaSheet;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        int i2 = this.f39150a;
        BottomMediaSheet bottomMediaSheet = this.b;
        switch (i2) {
            case 0:
                bottomMediaSheet.setEnabled(true);
                bottomMediaSheet.setVisibility(8);
                break;
            default:
                b bVar = bottomMediaSheet.f39149c;
                if (bVar != null) {
                    bVar.f39152a.f(true);
                }
                bottomMediaSheet.setEnabled(true);
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        int i2 = this.f39150a;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        int i2 = this.f39150a;
        BottomMediaSheet bottomMediaSheet = this.b;
        switch (i2) {
            case 0:
                bottomMediaSheet.setEnabled(false);
                bottomMediaSheet.setVisibility(0);
                break;
            default:
                b bVar = bottomMediaSheet.f39149c;
                if (bVar != null) {
                    bVar.f39152a.f(false);
                }
                bottomMediaSheet.setEnabled(false);
                bottomMediaSheet.setVisibility(0);
                break;
        }
    }

    private final void a(Animation animation) {
    }

    private final void b(Animation animation) {
    }
}
