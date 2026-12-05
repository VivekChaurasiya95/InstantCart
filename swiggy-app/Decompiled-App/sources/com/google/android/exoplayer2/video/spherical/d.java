package com.google.android.exoplayer2.video.spherical;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import androidx.compose.foundation.lazy.layout.r1;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f19844a = new float[16];
    public final float[] b = new float[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f19845c = new float[16];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f19846d = new float[3];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Display f19847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c[] f19848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f19849g;

    public d(Display display, c... cVarArr) {
        this.f19847e = display;
        this.f19848f = cVarArr;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i2) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int i2;
        float[] fArr = sensorEvent.values;
        float[] fArr2 = this.f19844a;
        SensorManager.getRotationMatrixFromVector(fArr2, fArr);
        int rotation = this.f19847e.getRotation();
        float[] fArr3 = this.b;
        if (rotation != 0) {
            int i3 = 129;
            if (rotation != 1) {
                i2 = 130;
                if (rotation != 2) {
                    if (rotation != 3) {
                        kotlinx.io.a.z();
                        return;
                    } else {
                        i3 = 130;
                        i2 = 1;
                    }
                }
            } else {
                i2 = 129;
                i3 = 2;
            }
            System.arraycopy(fArr2, 0, fArr3, 0, fArr3.length);
            SensorManager.remapCoordinateSystem(fArr3, i3, i2, fArr2);
        }
        SensorManager.remapCoordinateSystem(fArr2, 1, 131, fArr3);
        float[] fArr4 = this.f19846d;
        SensorManager.getOrientation(fArr3, fArr4);
        float f2 = fArr4[2];
        Matrix.rotateM(fArr2, 0, 90.0f, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        boolean z = this.f19849g;
        float[] fArr5 = this.f19845c;
        if (!z) {
            r1.j(fArr5, fArr2);
            this.f19849g = true;
        }
        System.arraycopy(fArr2, 0, fArr3, 0, fArr3.length);
        Matrix.multiplyMM(fArr2, 0, fArr3, 0, fArr5, 0);
        for (int i4 = 0; i4 < 2; i4++) {
            this.f19848f[i4].a(fArr2, f2);
        }
    }
}
