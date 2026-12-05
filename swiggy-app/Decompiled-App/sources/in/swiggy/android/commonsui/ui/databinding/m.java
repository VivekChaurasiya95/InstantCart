package in.swiggy.android.commonsui.ui.databinding;

import android.animation.ObjectAnimator;
import android.util.SparseIntArray;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends z {
    public static final SparseIntArray z;
    public final View w;
    public final View x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.shadowView, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, z);
        View view2 = (View) objArrX[1];
        View view3 = (View) objArrX[2];
        this.w = view2;
        this.x = view3;
        this.y = -1L;
        ((ConstraintLayout) objArrX[0]).setTag(null);
        view2.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        if ((j2 & 1) != 0) {
            View view = this.w;
            view.getClass();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", view.getTranslationX(), view.getContext().getResources().getDisplayMetrics().widthPixels - view.getWidth());
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setDuration(800L);
            objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            objectAnimatorOfFloat.setRepeatMode(2);
            objectAnimatorOfFloat.addListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(view, 4));
            objectAnimatorOfFloat.setAutoCancel(true);
            objectAnimatorOfFloat.start();
            view.addOnAttachStateChangeListener(new in.swiggy.android.commonsui.bindingadapters.p(objectAnimatorOfFloat, view));
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 1L;
        }
        C();
    }
}
