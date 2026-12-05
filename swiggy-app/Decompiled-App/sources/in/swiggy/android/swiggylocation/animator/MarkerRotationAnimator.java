package in.swiggy.android.swiggylocation.animator;

import androidx.annotation.Keep;
import com.google.android.gms.maps.model.e;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylocation/animator/MarkerRotationAnimator;", "", "", "endLatLng", "", "setMarkerRotation", "(F)V", FirebaseAnalytics.Param.LOCATION}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MarkerRotationAnimator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f64721a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f64722c;

    public MarkerRotationAnimator(e eVar, ArrayList arrayList, int i2) {
        this.f64721a = eVar;
        this.b = arrayList;
        this.f64722c = i2;
    }

    @Keep
    public final void setMarkerRotation(float endLatLng) {
        e eVar = this.f64721a;
        if (eVar != null) {
            eVar.f(endLatLng);
        }
    }
}
