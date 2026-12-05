package in.swiggy.dls.componentkit.menuitem;

import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class l implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81100a;
    public final /* synthetic */ ConstraintLayout b;

    public /* synthetic */ l(ConstraintLayout constraintLayout, int i2) {
        this.f81100a = i2;
        this.b = constraintLayout;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i2 = this.f81100a;
        ConstraintLayout constraintLayout = this.b;
        switch (i2) {
            case 0:
                HorizontalMenuItemV2 horizontalMenuItemV2 = (HorizontalMenuItemV2) constraintLayout;
                int i3 = HorizontalMenuItemV2.f80945g;
                int action = motionEvent.getAction();
                if (action == 0) {
                    horizontalMenuItemV2.setPressed(true);
                } else {
                    if (action == 1) {
                        horizontalMenuItemV2.setPressed(false);
                        view.performClick();
                        return true;
                    }
                    if (action == 3) {
                        horizontalMenuItemV2.setPressed(false);
                    }
                }
                return false;
            default:
                RecommendedMenuItem recommendedMenuItem = (RecommendedMenuItem) constraintLayout;
                int i4 = RecommendedMenuItem.f80995e;
                int action2 = motionEvent.getAction();
                if (action2 == 0) {
                    recommendedMenuItem.setPressed(true);
                } else {
                    if (action2 == 1) {
                        recommendedMenuItem.setPressed(false);
                        view.performClick();
                        return true;
                    }
                    if (action2 == 3) {
                        recommendedMenuItem.setPressed(false);
                    }
                }
                return false;
        }
    }
}
