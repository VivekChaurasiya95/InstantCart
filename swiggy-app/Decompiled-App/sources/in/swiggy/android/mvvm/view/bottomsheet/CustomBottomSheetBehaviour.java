package in.swiggy.android.mvvm.view.bottomsheet;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import in.swiggy.android.imPdp.views.g;

/* JADX INFO: loaded from: classes6.dex */
public class CustomBottomSheetBehaviour<V extends View> extends BottomSheetBehavior<V> {
    public static final /* synthetic */ int d0 = 0;
    public boolean Y;
    public int Z;
    public boolean a0;
    public int b0;
    public boolean c0;

    public CustomBottomSheetBehaviour() {
        this.Z = -1;
        this.a0 = false;
        this.b0 = 0;
        this.c0 = false;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public final void I(int i2) {
        J(i2 + (Build.VERSION.SDK_INT >= 35 ? this.b0 : 0), false);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.b
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        return super.g(coordinatorLayout, view, motionEvent) && this.Y;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.b
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i2) {
        boolean z;
        WindowInsets rootWindowInsets;
        if (!this.c0) {
            if (Build.VERSION.SDK_INT >= 35 && (rootWindowInsets = view.getRootWindowInsets()) != null) {
                this.b0 = rootWindowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.systemBars()).bottom;
            }
            this.c0 = true;
        }
        super.h(coordinatorLayout, view, i2);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i3 = this.Z;
        if (measuredHeight <= i3 || i3 == -1) {
            z = false;
        } else {
            layoutParams.height = i3 + (Build.VERSION.SDK_INT >= 35 ? this.b0 : 0);
            z = true;
        }
        if (this.a0) {
            layoutParams.height = measuredHeight + (Build.VERSION.SDK_INT >= 35 ? this.b0 : 0);
            this.a0 = false;
            z = true;
        }
        if (z) {
            view.post(new g(13, view, layoutParams));
        }
        return true;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.b
    public final boolean j(CoordinatorLayout coordinatorLayout, View view, View view2, float f2, float f3) {
        return super.j(coordinatorLayout, view, view2, f2, f3) && this.Y;
    }

    public CustomBottomSheetBehaviour(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Z = -1;
        this.a0 = false;
        this.b0 = 0;
        this.c0 = false;
    }
}
