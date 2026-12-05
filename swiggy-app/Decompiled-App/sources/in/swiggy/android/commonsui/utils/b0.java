package in.swiggy.android.commonsui.utils;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class b0 extends Animation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32551a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32552c;

    public b0(ConstraintLayout constraintLayout, int i2) {
        this.f32551a = 3;
        constraintLayout.getClass();
        this.b = constraintLayout;
        this.f32552c = i2;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f2, Transformation transformation) {
        int i2 = this.f32551a;
        int i3 = this.f32552c;
        View view = this.b;
        switch (i2) {
            case 0:
                view.getLayoutParams().height = f2 != 1.0f ? (int) (i3 * f2) : -2;
                view.requestLayout();
                break;
            case 1:
                view.getLayoutParams().height = f2 != 1.0f ? (int) (i3 * f2) : -2;
                view.requestLayout();
                break;
            case 2:
                if (f2 != 1.0f) {
                    view.getLayoutParams().height = i3 - ((int) (i3 * f2));
                    view.requestLayout();
                } else {
                    view.setVisibility(8);
                }
                break;
            case 3:
                transformation.getClass();
                view.getLayoutParams().width = (int) (((i3 - view.getMeasuredWidth()) * f2) + view.getMeasuredWidth());
                view.requestLayout();
                break;
            default:
                transformation.getClass();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (f2 != 1.0f) {
                    i3 = (int) (i3 * f2);
                }
                layoutParams.height = i3;
                view.requestLayout();
                break;
        }
    }

    @Override // android.view.animation.Animation
    public boolean willChangeBounds() {
        switch (this.f32551a) {
            case 0:
                return true;
            case 1:
                return true;
            case 2:
                return true;
            default:
                return super.willChangeBounds();
        }
    }

    public /* synthetic */ b0(View view, int i2, int i3) {
        this.f32551a = i3;
        this.b = view;
        this.f32552c = i2;
    }
}
