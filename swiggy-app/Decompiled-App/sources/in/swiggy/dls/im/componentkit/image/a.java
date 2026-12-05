package in.swiggy.dls.im.componentkit.image;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.view.ScaleGestureDetector;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends ScaleGestureDetector.SimpleOnScaleGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ZoomableImageView f83720a;

    public a(ZoomableImageView zoomableImageView) {
        this.f83720a = zoomableImageView;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        scaleGestureDetector.getClass();
        ZoomableImageView zoomableImageView = this.f83720a;
        if (!zoomableImageView.f83712f) {
            return false;
        }
        float fC = r.c(scaleGestureDetector.getScaleFactor() * zoomableImageView.getScaleFactor$im_component_kit(), 1.0f, 5.0f);
        if (fC == zoomableImageView.getScaleFactor$im_component_kit()) {
            return true;
        }
        zoomableImageView.setScaleFactor$im_component_kit(fC);
        zoomableImageView.f();
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        scaleGestureDetector.getClass();
        ZoomableImageView zoomableImageView = this.f83720a;
        zoomableImageView.f83712f = true;
        ValueAnimator valueAnimator = zoomableImageView.f83710d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        scaleGestureDetector.getFocusX();
        scaleGestureDetector.getFocusY();
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        scaleGestureDetector.getClass();
        ZoomableImageView zoomableImageView = this.f83720a;
        Matrix matrix = zoomableImageView.f83711e;
        zoomableImageView.f83712f = false;
        zoomableImageView.getScaleFactor$im_component_kit();
        if (zoomableImageView.getScaleFactor$im_component_kit() > 1.0f) {
            Matrix matrix2 = new Matrix(matrix);
            zoomableImageView.f();
            if (Intrinsics.e(matrix, matrix2)) {
                return;
            }
            zoomableImageView.setImageMatrix(matrix);
        }
    }
}
