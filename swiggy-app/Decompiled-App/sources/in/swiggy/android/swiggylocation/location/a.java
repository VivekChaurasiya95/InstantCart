package in.swiggy.android.swiggylocation.location;

import android.animation.ValueAnimator;
import androidx.camera.view.l;
import com.payu.threedsui.constants.UIConstant;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f64756a;
    public com.google.android.gms.maps.model.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.gms.maps.model.e f64757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f64758d = 16.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f64759e = 1.0d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f64760f = 1.0d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ValueAnimator f64761g;

    public a(int i2) {
        this.f64756a = i2;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 150);
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.setDuration(UIConstant.DOUBLE_CLICK_TIME_INTERVAL);
            valueAnimatorOfInt.setRepeatCount(-1);
            valueAnimatorOfInt.setRepeatMode(1);
            valueAnimatorOfInt.addUpdateListener(new l(this, 25));
        } else {
            valueAnimatorOfInt = null;
        }
        this.f64761g = valueAnimatorOfInt;
    }
}
