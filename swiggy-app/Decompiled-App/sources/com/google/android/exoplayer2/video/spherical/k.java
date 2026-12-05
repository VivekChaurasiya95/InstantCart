package com.google.android.exoplayer2.video.spherical;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.View;
import android.view.WindowManager;
import com.google.android.exoplayer2.util.x;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends GLSurfaceView {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f19887l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList f19888a;
    public final SensorManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Sensor f19889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f19890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f19891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f19892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SurfaceTexture f19893g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Surface f19894h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f19895i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f19896j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f19897k;

    public k(Context context) {
        super(context, null);
        this.f19888a = new CopyOnWriteArrayList();
        this.f19891e = new Handler(Looper.getMainLooper());
        Object systemService = context.getSystemService("sensor");
        systemService.getClass();
        SensorManager sensorManager = (SensorManager) systemService;
        this.b = sensorManager;
        Sensor defaultSensor = x.f19759a >= 18 ? sensorManager.getDefaultSensor(15) : null;
        this.f19889c = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        i iVar = new i();
        this.f19892f = iVar;
        j jVar = new j(this, iVar);
        View.OnTouchListener lVar = new l(context, jVar);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        windowManager.getClass();
        this.f19890d = new d(windowManager.getDefaultDisplay(), lVar, jVar);
        this.f19895i = true;
        setEGLContextClientVersion(2);
        setRenderer(jVar);
        setOnTouchListener(lVar);
    }

    public final void a() {
        boolean z = this.f19895i && this.f19896j;
        Sensor sensor = this.f19889c;
        if (sensor == null || z == this.f19897k) {
            return;
        }
        d dVar = this.f19890d;
        SensorManager sensorManager = this.b;
        if (z) {
            sensorManager.registerListener(dVar, sensor, 0);
        } else {
            sensorManager.unregisterListener(dVar);
        }
        this.f19897k = z;
    }

    public a getCameraMotionListener() {
        return this.f19892f;
    }

    public com.google.android.exoplayer2.video.l getVideoFrameMetadataListener() {
        return this.f19892f;
    }

    public Surface getVideoSurface() {
        return this.f19894h;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f19891e.post(new com.appsflyer.internal.i(this, 11));
    }

    @Override // android.opengl.GLSurfaceView
    public final void onPause() {
        this.f19896j = false;
        a();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public final void onResume() {
        super.onResume();
        this.f19896j = true;
        a();
    }

    public void setDefaultStereoMode(int i2) {
        this.f19892f.f19874k = i2;
    }

    public void setUseSensorRotation(boolean z) {
        this.f19895i = z;
        a();
    }
}
