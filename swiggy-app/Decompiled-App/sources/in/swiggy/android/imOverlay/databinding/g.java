package in.swiggy.android.imOverlay.databinding;

import android.animation.ValueAnimator;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import in.swiggy.android.dish.databinding.w0;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.imOverlay.multivariant.viewmodel.u;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends z {
    public static final SparseIntArray B;
    public long A;
    public final LinearLayout w;
    public final DlsTextView x;
    public u y;
    public w0 z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imOverlay.e.view_cart_cta, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, B);
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.w = linearLayout;
        this.x = dlsTextView;
        this.A = -1L;
        linearLayout.setTag(null);
        ((FrameLayout) objArrX[0]).setTag(null);
        dlsTextView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 2;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.y = (u) obj;
        synchronized (this) {
            this.A |= 8;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        boolean z;
        boolean z2;
        String str;
        w0 w0Var;
        int height;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        synchronized (this) {
            j2 = this.A;
            j3 = 0;
            this.A = 0L;
        }
        u uVar = this.y;
        if ((31 & j2) != 0) {
            if ((j2 & 24) == 0 || uVar == null) {
                j3 = 0;
                w0Var = null;
            } else {
                w0Var = this.z;
                if (w0Var == null) {
                    w0Var = new w0(23);
                    this.z = w0Var;
                }
                w0Var.b = uVar;
            }
            if ((j2 & 25) == j3) {
                str = null;
            } else {
                ObservableField observableField = uVar != null ? uVar.f52662h : null;
                R(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 30) != j3) {
                if (uVar != null) {
                    observableBoolean2 = uVar.f52663i;
                    observableBoolean = uVar.f52664j;
                } else {
                    observableBoolean = null;
                    observableBoolean2 = null;
                }
                R(1, observableBoolean2);
                j4 = 30;
                R(2, observableBoolean);
                z2 = observableBoolean2 != null ? observableBoolean2.b : false;
                z = observableBoolean != null ? observableBoolean.b : false;
            } else {
                j4 = 30;
                z = false;
                z2 = false;
            }
        } else {
            j3 = 0;
            j4 = 30;
            z = false;
            z2 = false;
            str = null;
            w0Var = null;
        }
        if ((j2 & 24) != j3) {
            com.facebook.appevents.c.o0(this.w, w0Var);
        }
        if ((j2 & j4) != j3) {
            LinearLayout linearLayout = this.w;
            linearLayout.getClass();
            Object tag = linearLayout.getTag(in.swiggy.android.imOverlay.e.tag_mini_mxn_crouton_height_animator);
            ValueAnimator valueAnimator = tag instanceof ValueAnimator ? (ValueAnimator) tag : null;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
                valueAnimator.cancel();
            }
            linearLayout.setTag(in.swiggy.android.imOverlay.e.tag_mini_mxn_crouton_height_animator, null);
            linearLayout.animate().setListener(null);
            linearLayout.animate().cancel();
            Object tag2 = linearLayout.getTag(in.swiggy.android.imOverlay.e.tag_mini_mxn_crouton_visibility);
            if (!Intrinsics.e(tag2 instanceof Boolean ? (Boolean) tag2 : null, Boolean.valueOf(z2))) {
                linearLayout.setTag(in.swiggy.android.imOverlay.e.tag_mini_mxn_crouton_visibility, Boolean.valueOf(z2));
                if (!z) {
                    linearLayout.setAlpha(1.0f);
                    linearLayout.setVisibility(z2 ? 0 : 8);
                } else if (z2) {
                    linearLayout.post(new com.swiggy.android.dw.renderer.view.utils.video.a(linearLayout, 11));
                } else if (linearLayout.getVisibility() == 0 && (height = linearLayout.getHeight()) > 0) {
                    ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(height, 0);
                    valueAnimatorOfInt.setDuration(500L);
                    valueAnimatorOfInt.addUpdateListener(new in.swiggy.android.imOverlay.bindingadapters.a(linearLayout, 0, layoutParams));
                    valueAnimatorOfInt.addListener(new in.swiggy.android.imOverlay.bindingadapters.b(linearLayout, 1, layoutParams));
                    linearLayout.setTag(in.swiggy.android.imOverlay.e.tag_mini_mxn_crouton_height_animator, valueAnimatorOfInt);
                    valueAnimatorOfInt.start();
                    linearLayout.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(500L).start();
                } else {
                    linearLayout.setVisibility(8);
                }
            }
        }
        if ((j2 & 25) != j3) {
            com.bumptech.glide.d.y0(this.x, str);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 16L;
        }
        C();
    }
}
