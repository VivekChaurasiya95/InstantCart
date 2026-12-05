package in.swiggy.android.swiggylocation.animator;

import android.animation.TypeEvaluator;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements TypeEvaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64725a;

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f2, Object obj, Object obj2) {
        switch (this.f64725a) {
            case 0:
                float fFloatValue = ((Number) obj).floatValue();
                return Float.valueOf(((((Number) obj2).floatValue() - fFloatValue) * f2) + fFloatValue);
            default:
                LatLng latLng = (LatLng) obj;
                LatLng latLng2 = (LatLng) obj2;
                double d2 = latLng.f21233a;
                double d3 = f2;
                double d4 = ((latLng2.f21233a - d2) * d3) + d2;
                double d5 = latLng.b;
                return new LatLng(d4, ((latLng2.b - d5) * d3) + d5);
        }
    }
}
