package in.swiggy.android.swiggylocation.animator;

import android.animation.ValueAnimator;
import android.view.animation.AccelerateInterpolator;
import androidx.annotation.Keep;
import androidx.camera.view.l;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.g;
import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.android.activityservices.impl.quickOverlayAnimation.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylocation/animator/PolyLineAnimator;", "", "Lcom/google/android/gms/maps/model/LatLng;", "endLatLng", "", "setAddPoints", "(Lcom/google/android/gms/maps/model/LatLng;)V", FirebaseAnalytics.Param.LOCATION}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PolyLineAnimator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f64723a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f64724c;

    public PolyLineAnimator(g gVar, List list, int i2) {
        this.f64723a = list;
        this.b = i2;
        this.f64724c = gVar;
    }

    public final void a(Function0 function0) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 100);
        valueAnimatorOfInt.setDuration(this.b);
        valueAnimatorOfInt.setInterpolator(new AccelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new l(this, 24));
        valueAnimatorOfInt.addListener(new f(8, function0));
        valueAnimatorOfInt.start();
    }

    @Keep
    public final void setAddPoints(@NotNull LatLng endLatLng) {
        endLatLng.getClass();
        g gVar = this.f64724c;
        if (gVar != null) {
            List listA = gVar.a();
            listA.getClass();
            listA.add(endLatLng);
            gVar.d(listA);
        }
    }
}
