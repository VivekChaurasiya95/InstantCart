package in.swiggy.android.dls.tilt;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.view.View;
import androidx.appcompat.widget.a1;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f45247a;
    public final in.swiggy.android.dls.tilt.model.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f45248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SensorManager f45249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Sensor f45250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f45251f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f45252g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f45253h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f45254i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f45255j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f45256k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f45257l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public a f45258m;
    public com.facebook.shimmer.a n;
    public boolean o;

    public c(Context context, View view, in.swiggy.android.dls.tilt.model.b bVar, float f2) {
        context.getClass();
        view.getClass();
        bVar.getClass();
        this.f45247a = view;
        this.b = bVar;
        this.f45248c = f2;
        Object systemService = context.getSystemService("sensor");
        SensorManager sensorManager = systemService instanceof SensorManager ? (SensorManager) systemService : null;
        this.f45249d = sensorManager;
        this.f45250e = sensorManager != null ? sensorManager.getDefaultSensor(4) : null;
        this.f45256k = 0.001f;
        this.f45257l = 0.01f;
    }

    public final void a(Canvas canvas, int i2, int i3) {
        canvas.getClass();
        a aVar = this.f45258m;
        if (aVar != null) {
            Paint paint = aVar.f45233d;
            Paint paint2 = aVar.f45232c;
            Path path = aVar.f45235f;
            Path path2 = aVar.f45234e;
            RectF rectF = aVar.f45236g;
            if (i2 == 0 || i3 == 0) {
                return;
            }
            boolean z = true;
            boolean z2 = (i2 == aVar.f45240k && i3 == aVar.f45241l) ? false : true;
            if (aVar.f45237h == aVar.f45242m && aVar.f45238i == aVar.n) {
                z = false;
            }
            if (z2) {
                rectF.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i2, i3);
                path2.reset();
                float f2 = aVar.b;
                path2.addRoundRect(rectF, f2, f2, Path.Direction.CW);
            }
            if (z2 || z) {
                aVar.f45240k = i2;
                aVar.f45241l = i3;
                aVar.f45242m = aVar.f45237h;
                aVar.n = aVar.f45238i;
                float f3 = aVar.x;
                float f4 = aVar.w;
                float f5 = aVar.v;
                float f6 = aVar.u;
                float fSqrt = (float) Math.sqrt((i3 * i3) + (i2 * i2));
                in.swiggy.android.dls.tilt.model.a aVar2 = aVar.f45231a;
                float f7 = aVar2.f45260c * fSqrt * 0.35f;
                float f8 = aVar.f45239j;
                float f9 = (-(f8 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? aVar.f45238i / f8 : 0.0f)) * fSqrt * 0.5f * aVar2.f45262e;
                float f10 = (f6 * f9) + (i2 / 2.0f);
                aVar.o = f10;
                float f11 = (f9 * f5) + (i3 / 2.0f);
                aVar.p = f11;
                float f12 = f7 / 2.0f;
                float f13 = f6 * f12;
                float f14 = f10 - f13;
                float f15 = f5 * f12;
                float f16 = f11 - f15;
                float f17 = f13 + f10;
                float f18 = f15 + f11;
                int[] iArr = aVar.z;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                float[] fArr = a.B;
                paint2.setShader(new LinearGradient(f14, f16, f17, f18, iArr, fArr, tileMode));
                path.reset();
                float f19 = f4 * fSqrt;
                float f20 = f3 * fSqrt;
                path.moveTo((aVar.o - f13) - f19, (aVar.p - f15) - f20);
                path.lineTo((aVar.o + f13) - f19, (aVar.p + f15) - f20);
                path.lineTo(aVar.o + f13 + f19, aVar.p + f15 + f20);
                path.lineTo((aVar.o - f13) + f19, (aVar.p - f15) + f20);
                path.close();
                paint.setShader(new ComposeShader(new LinearGradient(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.y, Color.argb(190, 255, 255, 255), 0, tileMode), new LinearGradient(f14, f16, f17, f18, aVar.A, fArr, tileMode), PorterDuff.Mode.MULTIPLY));
            }
            int iSave = canvas.save();
            canvas.clipPath(path2);
            try {
                canvas.drawRect(rectF, paint2);
                canvas.clipPath(path);
                canvas.drawRect(rectF, paint);
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    public final void b() {
        Sensor sensor = this.f45250e;
        if (sensor == null || this.o) {
            return;
        }
        this.o = true;
        this.f45251f = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f45252g = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f45253h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f45254i = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f45255j = 0L;
        in.swiggy.android.dls.tilt.model.b bVar = this.b;
        in.swiggy.android.dls.tilt.model.a aVar = bVar.f45269h;
        if (aVar != null) {
            View view = this.f45247a;
            this.f45258m = new a(aVar, this.f45248c * view.getResources().getDisplayMetrics().density);
            if (view.getWidth() > 0 && view.getHeight() > 0) {
                a aVar2 = this.f45258m;
                if (aVar2 != null) {
                    aVar2.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, bVar.f45263a);
                }
                view.invalidate();
            } else if (this.n == null) {
                this.n = new com.facebook.shimmer.a(this, 3);
                view.getViewTreeObserver().addOnGlobalLayoutListener(this.n);
            }
        }
        SensorManager sensorManager = this.f45249d;
        if (sensorManager != null) {
            sensorManager.registerListener(this, sensor, 1);
        }
    }

    public final void c() {
        if (this.o) {
            this.o = false;
            SensorManager sensorManager = this.f45249d;
            if (sensorManager != null) {
                sensorManager.unregisterListener(this);
            }
            com.facebook.shimmer.a aVar = this.n;
            if (aVar != null) {
                this.f45247a.getViewTreeObserver().removeOnGlobalLayoutListener(aVar);
            }
            this.n = null;
            this.f45258m = null;
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i2) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        sensorEvent.getClass();
        if (sensorEvent.sensor.getType() != 4) {
            return;
        }
        long j2 = sensorEvent.timestamp;
        long j3 = this.f45255j;
        if (j3 == 0) {
            this.f45255j = j2;
            return;
        }
        float f2 = (j2 - j3) * 1.0E-9f;
        this.f45255j = j2;
        float[] fArr = sensorEvent.values;
        float f3 = fArr[0];
        float f4 = fArr[1];
        float fAbs = Math.abs(f3);
        float f5 = this.f45257l;
        if (fAbs > f5) {
            this.f45251f += (float) Math.toDegrees(f3 * f2);
        }
        if (Math.abs(f4) > f5) {
            this.f45252g += (float) Math.toDegrees(f4 * f2);
        }
        float f6 = this.f45251f;
        float f7 = 1.0f - this.f45256k;
        this.f45251f = f6 * f7;
        this.f45252g = f7 * this.f45252g;
        in.swiggy.android.dls.tilt.model.b bVar = this.b;
        Float f8 = bVar.f45264c;
        float fFloatValue = bVar.b;
        float f9 = bVar.f45263a;
        float fFloatValue2 = f8 != null ? f8.floatValue() : fFloatValue;
        Float f10 = bVar.f45265d;
        if (f10 != null) {
            fFloatValue = f10.floatValue();
        }
        boolean z = bVar.f45266e;
        float fC = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fC2 = z ? r.c(this.f45251f * fFloatValue2, -f9, f9) : 0.0f;
        if (bVar.f45267f) {
            fC = r.c(this.f45252g * fFloatValue, -f9, f9);
        }
        float f11 = this.f45253h;
        float f12 = bVar.f45268g;
        this.f45253h = a1.a(fC2, f11, 1.0f - f12, f11);
        float f13 = this.f45254i;
        this.f45254i = a1.a(fC, f13, 1.0f - f12, f13);
        View view = this.f45247a;
        view.setPivotX(view.getWidth() / 2.0f);
        view.setPivotY(view.getHeight() / 2.0f);
        view.setRotationX(this.f45253h);
        view.setRotationY(this.f45254i);
        float f14 = view.getResources().getDisplayMetrics().density * 12.0f;
        int width = view.getWidth();
        view.setCameraDistance(f14 * (width >= 1 ? width : 1));
        a aVar = this.f45258m;
        if (aVar != null ? aVar.a(this.f45253h, this.f45254i, f9) : false) {
            view.invalidate();
        }
    }
}
