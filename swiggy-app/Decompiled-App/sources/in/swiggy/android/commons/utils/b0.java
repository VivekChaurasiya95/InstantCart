package in.swiggy.android.commons.utils;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class b0 implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f31939a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.camera.core.internal.j f31940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f31941d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Sensor f31942e;

    public b0(Context context, int i2, Function0 function0) {
        context.getClass();
        this.f31939a = function0;
        this.b = i2;
        this.f31940c = new androidx.camera.core.internal.j(2);
        this.f31941d = LazyKt.lazy(new z(context, 0));
    }

    public final boolean a() {
        if (this.f31942e == null) {
            Lazy lazy = this.f31941d;
            Sensor defaultSensor = ((SensorManager) lazy.getF87262a()).getDefaultSensor(1);
            this.f31942e = defaultSensor;
            if (defaultSensor != null) {
                ((SensorManager) lazy.getF87262a()).registerListener(this, this.f31942e, 1);
            }
            if (this.f31942e == null) {
                return false;
            }
        }
        return true;
    }

    public final void b() {
        if (this.f31942e == null) {
            return;
        }
        while (true) {
            androidx.camera.core.internal.j jVar = this.f31940c;
            a0 a0Var = (a0) jVar.f1679d;
            if (a0Var == null) {
                jVar.f1680e = null;
                jVar.f1677a = 0;
                jVar.b = 0;
                ((SensorManager) this.f31941d.getF87262a()).unregisterListener(this, this.f31942e);
                this.f31942e = null;
                return;
            }
            jVar.f1679d = a0Var.f31938c;
            com.google.android.material.internal.l lVar = (com.google.android.material.internal.l) jVar.f1678c;
            a0Var.f31938c = (a0) lVar.b;
            lVar.b = a0Var;
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i2) {
        sensor.getClass();
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int i2;
        a0 a0Var;
        sensorEvent.getClass();
        float[] fArr = sensorEvent.values;
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        double d2 = (f4 * f4) + (f3 * f3) + (f2 * f2);
        int i3 = this.b;
        boolean z = d2 > ((double) (i3 * i3));
        long j2 = sensorEvent.timestamp;
        androidx.camera.core.internal.j jVar = this.f31940c;
        com.google.android.material.internal.l lVar = (com.google.android.material.internal.l) jVar.f1678c;
        long j3 = j2 - 500000000;
        while (true) {
            i2 = jVar.f1677a;
            if (i2 < 4 || (a0Var = (a0) jVar.f1679d) == null || j3 - a0Var.f31937a <= 0) {
                break;
            }
            if (Boolean.valueOf(a0Var.b).equals(Boolean.TRUE)) {
                jVar.b--;
            }
            jVar.f1677a--;
            a0 a0Var2 = a0Var.f31938c;
            jVar.f1679d = a0Var2;
            if (a0Var2 == null) {
                jVar.f1680e = null;
            }
            a0Var.f31938c = (a0) lVar.b;
            lVar.b = a0Var;
        }
        a0 a0Var3 = (a0) lVar.b;
        if (a0Var3 == null) {
            a0Var3 = new a0();
        } else {
            lVar.b = a0Var3.f31938c;
        }
        a0Var3.f31937a = j2;
        a0Var3.b = z;
        a0Var3.f31938c = null;
        a0 a0Var4 = (a0) jVar.f1680e;
        if (a0Var4 != null) {
            a0Var4.f31938c = a0Var3;
        }
        jVar.f1680e = a0Var3;
        if (((a0) jVar.f1679d) == null) {
            jVar.f1679d = a0Var3;
        }
        int i4 = i2 + 1;
        jVar.f1677a = i4;
        if (z) {
            jVar.b++;
        }
        a0 a0Var5 = (a0) jVar.f1679d;
        if (a0Var5 == null || j2 - a0Var5.f31937a < 250000000 || jVar.b < (i4 >> 1) + (i4 >> 2)) {
            return;
        }
        while (true) {
            a0 a0Var6 = (a0) jVar.f1679d;
            if (a0Var6 == null) {
                jVar.f1680e = null;
                jVar.f1677a = 0;
                jVar.b = 0;
                this.f31939a.invoke();
                return;
            }
            jVar.f1679d = a0Var6.f31938c;
            com.google.android.material.internal.l lVar2 = (com.google.android.material.internal.l) jVar.f1678c;
            a0Var6.f31938c = (a0) lVar2.b;
            lVar2.b = a0Var6;
        }
    }
}
