package in.swiggy.android.swiggylocation.animator;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.RemoteException;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.Keep;
import androidx.core.view.d1;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.e;
import com.google.android.gms.maps.model.g;
import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.android.activityservices.impl.quickOverlayAnimation.f;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.mxn_common.helpers.b;
import in.swiggy.android.track.v4.service.extension.maps.d;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$IntRef;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylocation/animator/MarkerPositionAnimator;", "", "Lcom/google/android/gms/maps/model/LatLng;", "endLatLng", "", "setMarkerPosition", "(Lcom/google/android/gms/maps/model/LatLng;)V", FirebaseAnalytics.Param.LOCATION}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MarkerPositionAnimator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f64718a;
    public final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f64719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f64720d;

    public MarkerPositionAnimator(e eVar, g gVar, int i2) {
        this.f64718a = eVar;
        this.b = gVar;
        this.f64719c = i2;
    }

    public final void a(long j2, Function0 function0, boolean z) {
        List listA;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 100);
        if (!z) {
            j2 += j2 / 2;
        }
        valueAnimatorOfInt.setDuration(j2);
        valueAnimatorOfInt.setInterpolator(z ? new AccelerateDecelerateInterpolator() : new DecelerateInterpolator());
        int i2 = this.f64719c;
        if (i2 != -1) {
            g gVar = this.b;
            this.f64720d = (gVar == null || (listA = gVar.a()) == null) ? null : listA.subList(0, i2);
        }
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.f87427a = -1;
        valueAnimatorOfInt.addUpdateListener(new d1(4, ref$IntRef, this));
        valueAnimatorOfInt.addListener(new f(6, function0));
        valueAnimatorOfInt.start();
    }

    public final void b(Function0 function0, d dVar, long j2) {
        g gVar;
        Long lValueOf = j2 > 0 ? Long.valueOf(j2) : null;
        if (this.f64719c != -1) {
            androidx.compose.foundation.text.contextmenu.provider.d dVar2 = new androidx.compose.foundation.text.contextmenu.provider.d(this, lValueOf, function0, dVar, 20);
            e eVar = this.f64718a;
            if (eVar == null || (gVar = this.b) == null) {
                return;
            }
            dVar2.invoke(eVar, gVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a A[PHI: r2
  0x000a: PHI (r2v5 long) = (r2v0 long), (r2v1 long) binds: [B:3:0x0008, B:6:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    public final void c(Long l2, LatLng[] latLngArr, Function0 function0, Function0 function1) {
        long length = latLngArr.length * 60;
        long j2 = 1800;
        if (length < 1800) {
            length = j2;
        } else {
            j2 = 4000;
            if (length > 4000) {
                length = j2;
            }
        }
        if (l2 != null) {
            length = l2.longValue();
        }
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(this, "markerPosition", new a(1), Arrays.copyOf(latLngArr, latLngArr.length));
        objectAnimatorOfObject.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfObject.setDuration(length);
        objectAnimatorOfObject.addListener(new in.swiggy.android.menu.adapter.d(4, function0));
        objectAnimatorOfObject.start();
        a(length, function1, l2 != null);
    }

    public final void d(e eVar, LatLng latLng, Function0 function0, Function0 function1) {
        LatLng latLngA = eVar.a();
        latLngA.getClass();
        b bVar = new b(5);
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.addUpdateListener(new in.swiggy.android.swiggylocation.b(eVar, bVar, latLngA, latLng, 1));
        valueAnimator.addListener(new f(7, function0));
        valueAnimator.setFloatValues(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        valueAnimator.setDuration(1800L);
        valueAnimator.setStartDelay(600L);
        valueAnimator.start();
        try {
            float fZze = eVar.f21305a.zze();
            LatLng latLngA2 = eVar.a();
            latLngA2.getClass();
            float fT = b0.t(latLngA2, latLng);
            ValueAnimator valueAnimator2 = new ValueAnimator();
            valueAnimator2.addUpdateListener(new in.swiggy.android.feature.home.stackedwidget.b(eVar, this, fZze, fT, 1));
            valueAnimator2.setFloatValues(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            valueAnimator2.setDuration(600L);
            valueAnimator2.start();
            a(10L, function1, false);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    @Keep
    public final void setMarkerPosition(@NotNull LatLng endLatLng) {
        endLatLng.getClass();
        e eVar = this.f64718a;
        if (eVar != null) {
            eVar.e(endLatLng);
        }
    }
}
