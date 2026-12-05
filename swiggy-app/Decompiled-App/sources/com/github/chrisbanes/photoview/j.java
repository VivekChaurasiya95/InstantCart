package com.github.chrisbanes.photoview;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements GestureDetector.OnDoubleTapListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f16491a;

    public j(n nVar) {
        this.f16491a = nVar;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        n nVar = this.f16491a;
        try {
            float fD = nVar.d();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float f2 = nVar.f16504d;
            if (fD < f2) {
                nVar.e(f2, x, y, true);
                return true;
            }
            if (fD >= f2) {
                float f3 = nVar.f16505e;
                if (fD < f3) {
                    nVar.e(f3, x, y, true);
                    return true;
                }
            }
            nVar.e(nVar.f16503c, x, y, true);
            return true;
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        n nVar = this.f16491a;
        PhotoView photoView = nVar.f16508h;
        View.OnClickListener onClickListener = nVar.p;
        if (onClickListener != null) {
            onClickListener.onClick(photoView);
        }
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
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (rectF == null || !rectF.contains(x, y)) {
            return false;
        }
        rectF.width();
        rectF.height();
        return true;
    }
}
