package com.github.chrisbanes.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.OverScroller;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16482a = -1;
    public int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScaleGestureDetector f16483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public VelocityTracker f16484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f16485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f16486f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f16487g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f16488h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f16489i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.gms.auth.api.signin.internal.h f16490j;

    public b(Context context, com.google.android.gms.auth.api.signin.internal.h hVar) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f16489i = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f16488h = viewConfiguration.getScaledTouchSlop();
        this.f16490j = hVar;
        this.f16483c = new ScaleGestureDetector(context, new a(this));
    }

    public final void a(MotionEvent motionEvent) {
        float x;
        float y;
        float x2;
        float y2;
        int iRound;
        int i2;
        int iRound2;
        int i3;
        float x3;
        float y3;
        int i4;
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            com.google.android.gms.auth.api.signin.internal.h hVar = this.f16490j;
            if (action == 1) {
                this.f16482a = -1;
                if (this.f16485e && this.f16484d != null) {
                    try {
                        x2 = motionEvent.getX(this.b);
                    } catch (Exception unused) {
                        x2 = motionEvent.getX();
                    }
                    this.f16486f = x2;
                    try {
                        y2 = motionEvent.getY(this.b);
                    } catch (Exception unused2) {
                        y2 = motionEvent.getY();
                    }
                    this.f16487g = y2;
                    this.f16484d.addMovement(motionEvent);
                    this.f16484d.computeCurrentVelocity(1000);
                    float xVelocity = this.f16484d.getXVelocity();
                    float yVelocity = this.f16484d.getYVelocity();
                    if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f16489i) {
                        n nVar = (n) hVar.b;
                        PhotoView photoView = nVar.f16508h;
                        m mVar = new m(nVar, photoView.getContext());
                        nVar.r = mVar;
                        int width = (photoView.getWidth() - photoView.getPaddingLeft()) - photoView.getPaddingRight();
                        int height = (photoView.getHeight() - photoView.getPaddingTop()) - photoView.getPaddingBottom();
                        int i5 = (int) (-xVelocity);
                        int i6 = (int) (-yVelocity);
                        nVar.b();
                        Matrix matrixC = nVar.c();
                        RectF rectF = nVar.n;
                        Drawable drawable = photoView.getDrawable();
                        if (drawable != null) {
                            rectF.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                            matrixC.mapRect(rectF);
                        } else {
                            rectF = null;
                        }
                        if (rectF != null) {
                            int iRound3 = Math.round(-rectF.left);
                            float f2 = width;
                            if (f2 < rectF.width()) {
                                iRound = Math.round(rectF.width() - f2);
                                i2 = 0;
                            } else {
                                iRound = iRound3;
                                i2 = iRound;
                            }
                            int iRound4 = Math.round(-rectF.top);
                            float f3 = height;
                            if (f3 < rectF.height()) {
                                iRound2 = Math.round(rectF.height() - f3);
                                i3 = 0;
                            } else {
                                iRound2 = iRound4;
                                i3 = iRound2;
                            }
                            mVar.b = iRound3;
                            mVar.f16499c = iRound4;
                            if (iRound3 != iRound || iRound4 != iRound2) {
                                ((OverScroller) mVar.f16500d).fling(iRound3, iRound4, i5, i6, i2, iRound, i3, iRound2, 0, 0);
                            }
                        }
                        photoView.post(nVar.r);
                    }
                }
                VelocityTracker velocityTracker = this.f16484d;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f16484d = null;
                }
            } else if (action == 2) {
                try {
                    x3 = motionEvent.getX(this.b);
                } catch (Exception unused3) {
                    x3 = motionEvent.getX();
                }
                try {
                    y3 = motionEvent.getY(this.b);
                } catch (Exception unused4) {
                    y3 = motionEvent.getY();
                }
                float f4 = x3 - this.f16486f;
                float f5 = y3 - this.f16487g;
                if (!this.f16485e) {
                    this.f16485e = Math.sqrt((double) ((f5 * f5) + (f4 * f4))) >= ((double) this.f16488h);
                }
                if (this.f16485e) {
                    n nVar2 = (n) hVar.b;
                    b bVar = nVar2.f16510j;
                    if (!bVar.f16483c.isInProgress()) {
                        nVar2.f16513m.postTranslate(f4, f5);
                        nVar2.a();
                        ViewParent parent = nVar2.f16508h.getParent();
                        if (nVar2.f16506f && !bVar.f16483c.isInProgress() && !nVar2.f16507g) {
                            int i7 = nVar2.s;
                            if ((i7 == 2 || ((i7 == 0 && f4 >= 1.0f) || ((i7 == 1 && f4 <= -1.0f) || (((i4 = nVar2.t) == 0 && f5 >= 1.0f) || (i4 == 1 && f5 <= -1.0f))))) && parent != null) {
                                parent.requestDisallowInterceptTouchEvent(false);
                            }
                        } else if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    this.f16486f = x3;
                    this.f16487g = y3;
                    VelocityTracker velocityTracker2 = this.f16484d;
                    if (velocityTracker2 != null) {
                        velocityTracker2.addMovement(motionEvent);
                    }
                }
            } else if (action == 3) {
                this.f16482a = -1;
                VelocityTracker velocityTracker3 = this.f16484d;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f16484d = null;
                }
            } else if (action == 6) {
                int action2 = (motionEvent.getAction() & 65280) >> 8;
                if (motionEvent.getPointerId(action2) == this.f16482a) {
                    int i8 = action2 != 0 ? 0 : 1;
                    this.f16482a = motionEvent.getPointerId(i8);
                    this.f16486f = motionEvent.getX(i8);
                    this.f16487g = motionEvent.getY(i8);
                }
            }
        } else {
            this.f16482a = motionEvent.getPointerId(0);
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.f16484d = velocityTrackerObtain;
            if (velocityTrackerObtain != null) {
                velocityTrackerObtain.addMovement(motionEvent);
            }
            try {
                x = motionEvent.getX(this.b);
            } catch (Exception unused5) {
                x = motionEvent.getX();
            }
            this.f16486f = x;
            try {
                y = motionEvent.getY(this.b);
            } catch (Exception unused6) {
                y = motionEvent.getY();
            }
            this.f16487g = y;
            this.f16485e = false;
        }
        int i9 = this.f16482a;
        this.b = motionEvent.findPointerIndex(i9 != -1 ? i9 : 0);
    }
}
