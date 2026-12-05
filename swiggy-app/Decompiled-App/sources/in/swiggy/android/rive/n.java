package in.swiggy.android.rive;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.widget.a1;
import app.rive.runtime.kotlin.RiveAnimationView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class n implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RiveAnimationView f62935a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f62936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SensorManager f62937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Sensor f62938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f62939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f62940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f62941h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f62942i;

    public n(Context context, RiveAnimationView riveAnimationView, String str, Function1 function1) {
        this.f62935a = riveAnimationView;
        this.b = str;
        this.f62936c = function1;
        Object systemService = context.getSystemService("sensor");
        SensorManager sensorManager = systemService instanceof SensorManager ? (SensorManager) systemService : null;
        this.f62937d = sensorManager;
        this.f62938e = sensorManager != null ? sensorManager.getDefaultSensor(1) : null;
    }

    public final void a(float f2) {
        if (in.swiggy.android.swiggylynx.utils.f.v(this.f62935a, this.b)) {
            new Handler(Looper.getMainLooper()).post(new m(this, f2));
        }
    }

    public final void b() {
        Sensor sensor;
        if (this.f62939f || !in.swiggy.android.swiggylynx.utils.f.v(this.f62935a, this.b) || (sensor = this.f62938e) == null) {
            return;
        }
        this.f62939f = true;
        this.f62940g = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f62941h = false;
        this.f62942i = false;
        SensorManager sensorManager = this.f62937d;
        if (sensorManager != null) {
            sensorManager.registerListener(this, sensor, 1);
        }
    }

    public final void c() {
        if (this.f62939f) {
            this.f62939f = false;
            SensorManager sensorManager = this.f62937d;
            if (sensorManager != null) {
                sensorManager.unregisterListener(this);
            }
            if (in.swiggy.android.swiggylynx.utils.f.v(this.f62935a, this.b)) {
                a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i2) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        sensorEvent.getClass();
        if (this.f62939f) {
            float f2 = this.f62940g;
            float fA = a1.a(sensorEvent.values[0], f2, 0.08f, f2);
            this.f62940g = fA;
            float fAbs = Math.abs(fA);
            float fC = kotlin.ranges.r.c((-(fAbs <= 0.35f ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : Math.signum(fA) * (fAbs - 0.35f))) * 3.0f, -30.0f, 30.0f);
            Function1 function1 = this.f62936c;
            if (fC >= 15.0f && !this.f62941h) {
                this.f62941h = true;
                if (function1 != null) {
                    function1.invoke(Float.valueOf(15.0f));
                }
            } else if (fC <= -15.0f && !this.f62942i) {
                this.f62942i = true;
                if (function1 != null) {
                    function1.invoke(Float.valueOf(-15.0f));
                }
            }
            a(fC);
        }
    }
}
