package in.swiggy.android.mxn.databinding;

import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.databinding.ObservableField;
import in.swiggy.android.mxn.feature.floatingwidget.view.FloatyWidgetView;

/* JADX INFO: loaded from: classes6.dex */
public final class t1 extends androidx.databinding.z {
    public in.swiggy.android.track.v4.viewmodels.p w;
    public final FloatyWidgetView x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 1, null, null);
        this.y = -1L;
        FloatyWidgetView floatyWidgetView = (FloatyWidgetView) objArrX[0];
        this.x = floatyWidgetView;
        floatyWidgetView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.y |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (126 != i2) {
            return false;
        }
        Z((in.swiggy.android.track.v4.viewmodels.p) obj);
        return true;
    }

    public final void Z(in.swiggy.android.track.v4.viewmodels.p pVar) {
        this.w = pVar;
        synchronized (this) {
            this.y |= 2;
        }
        c(126);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        Animation animationLoadAnimation;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.p pVar = this.w;
        long j3 = 7 & j2;
        in.swiggy.android.mxn.feature.floatingwidget.datamodel.a aVar = null;
        if (j3 != 0) {
            ObservableField observableField = pVar != null ? pVar.b3 : null;
            R(0, observableField);
            if (observableField != null) {
                aVar = (in.swiggy.android.mxn.feature.floatingwidget.datamodel.a) observableField.e();
            }
        }
        if (j3 != 0) {
            FloatyWidgetView floatyWidgetView = this.x;
            floatyWidgetView.getClass();
            if (aVar != null) {
                floatyWidgetView.setDataModel(aVar);
            } else if (floatyWidgetView.getVisibility() != 8 && floatyWidgetView.getVisibility() != 4 && (animationLoadAnimation = AnimationUtils.loadAnimation(floatyWidgetView.getContext(), in.swiggy.android.mxn.g.slide_down)) != null) {
                animationLoadAnimation.setDuration(500L);
                animationLoadAnimation.setInterpolator(new AccelerateInterpolator());
                animationLoadAnimation.setAnimationListener(new in.swiggy.android.mxn.feature.floatingwidget.view.b(floatyWidgetView, 0));
                floatyWidgetView.startAnimation(animationLoadAnimation);
            }
        }
        if ((j2 & 4) != 0) {
            kotlin.jvm.internal.u.g(this.x, false, true);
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
            this.y = 4L;
        }
        C();
    }
}
