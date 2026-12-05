package com.google.android.exoplayer2.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.opengl.Matrix;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f19899c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final GestureDetector f19901e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PointF f19898a = new PointF();
    public final PointF b = new PointF();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f19900d = 25.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile float f19902f = 3.1415927f;

    public l(Context context, j jVar) {
        this.f19899c = jVar;
        this.f19901e = new GestureDetector(context, this);
    }

    @Override // com.google.android.exoplayer2.video.spherical.c
    public final void a(float[] fArr, float f2) {
        this.f19902f = -f2;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        this.f19898a.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        float x = (motionEvent2.getX() - this.f19898a.x) / this.f19900d;
        float y = motionEvent2.getY();
        PointF pointF = this.f19898a;
        float f4 = (y - pointF.y) / this.f19900d;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d2 = this.f19902f;
        float fCos = (float) Math.cos(d2);
        float fSin = (float) Math.sin(d2);
        PointF pointF2 = this.b;
        pointF2.x -= (fCos * x) - (fSin * f4);
        float f5 = (fCos * f4) + (fSin * x) + pointF2.y;
        pointF2.y = f5;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f5));
        j jVar = this.f19899c;
        PointF pointF3 = this.b;
        synchronized (jVar) {
            float f6 = pointF3.y;
            jVar.f19882g = f6;
            Matrix.setRotateM(jVar.f19880e, 0, -f6, (float) Math.cos(jVar.f19883h), (float) Math.sin(jVar.f19883h), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            Matrix.setRotateM(jVar.f19881f, 0, -pointF3.x, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.f19899c.f19886k.performClick();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f19901e.onTouchEvent(motionEvent);
    }
}
