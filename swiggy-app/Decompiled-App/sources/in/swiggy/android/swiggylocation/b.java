package in.swiggy.android.swiggylocation;

import android.animation.ValueAnimator;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.e;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64726a;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LatLng f64727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LatLng f64728d;

    public /* synthetic */ b(e eVar, in.swiggy.android.mxn_common.helpers.b bVar, LatLng latLng, LatLng latLng2, int i2) {
        this.f64726a = i2;
        this.b = eVar;
        this.f64727c = latLng;
        this.f64728d = latLng2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.f64726a;
        LatLng latLng = this.f64728d;
        LatLng latLng2 = this.f64727c;
        e eVar = this.b;
        switch (i2) {
            case 0:
                valueAnimator.getClass();
                eVar.e(in.swiggy.android.mxn_common.helpers.b.b(valueAnimator.getAnimatedFraction(), latLng2, latLng));
                break;
            default:
                valueAnimator.getClass();
                eVar.e(in.swiggy.android.mxn_common.helpers.b.b(valueAnimator.getAnimatedFraction(), latLng2, latLng));
                break;
        }
    }
}
