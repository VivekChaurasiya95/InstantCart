package com.github.chrisbanes.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.dish.dishviewmodels.s;

/* JADX INFO: loaded from: classes3.dex */
public class PhotoView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f16480a;
    public ImageView.ScaleType b;

    public PhotoView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f16480a = new n(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.b;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.b = null;
        }
    }

    public n getAttacher() {
        return this.f16480a;
    }

    public RectF getDisplayRect() {
        n nVar = this.f16480a;
        nVar.b();
        Matrix matrixC = nVar.c();
        RectF rectF = nVar.n;
        Drawable drawable = nVar.f16508h.getDrawable();
        if (drawable == null) {
            return null;
        }
        rectF.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrixC.mapRect(rectF);
        return rectF;
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.f16480a.f16512l;
    }

    public float getMaximumScale() {
        return this.f16480a.f16505e;
    }

    public float getMediumScale() {
        return this.f16480a.f16504d;
    }

    public float getMinimumScale() {
        return this.f16480a.f16503c;
    }

    public float getScale() {
        return this.f16480a.d();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f16480a.v;
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.f16480a.f16506f = z;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i2, int i3, int i4, int i5) {
        boolean frame = super.setFrame(i2, i3, i4, i5);
        if (frame) {
            this.f16480a.f();
        }
        return frame;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        n nVar = this.f16480a;
        if (nVar != null) {
            nVar.f();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i2) {
        super.setImageResource(i2);
        n nVar = this.f16480a;
        if (nVar != null) {
            nVar.f();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        n nVar = this.f16480a;
        if (nVar != null) {
            nVar.f();
        }
    }

    public void setMaximumScale(float f2) {
        n nVar = this.f16480a;
        s.k(nVar.f16503c, nVar.f16504d, f2);
        nVar.f16505e = f2;
    }

    public void setMediumScale(float f2) {
        n nVar = this.f16480a;
        s.k(nVar.f16503c, f2, nVar.f16505e);
        nVar.f16504d = f2;
    }

    public void setMinimumScale(float f2) {
        n nVar = this.f16480a;
        s.k(f2, nVar.f16504d, nVar.f16505e);
        nVar.f16503c = f2;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f16480a.p = onClickListener;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f16480a.f16509i.setOnDoubleTapListener(onDoubleTapListener);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f16480a.q = onLongClickListener;
    }

    public void setOnMatrixChangeListener(c cVar) {
        this.f16480a.getClass();
    }

    public void setOnOutsidePhotoTapListener(d dVar) {
        this.f16480a.getClass();
    }

    public void setOnPhotoTapListener(e eVar) {
        this.f16480a.getClass();
    }

    public void setOnScaleChangeListener(f fVar) {
        this.f16480a.getClass();
    }

    public void setOnSingleFlingListener(g gVar) {
        this.f16480a.getClass();
    }

    public void setOnViewDragListener(h hVar) {
        this.f16480a.getClass();
    }

    public void setOnViewTapListener(i iVar) {
        this.f16480a.getClass();
    }

    public void setRotationBy(float f2) {
        n nVar = this.f16480a;
        nVar.f16513m.postRotate(f2 % 360.0f);
        nVar.a();
    }

    public void setRotationTo(float f2) {
        n nVar = this.f16480a;
        nVar.f16513m.setRotate(f2 % 360.0f);
        nVar.a();
    }

    public void setScale(float f2) {
        n nVar = this.f16480a;
        PhotoView photoView = nVar.f16508h;
        nVar.e(f2, photoView.getRight() / 2, photoView.getBottom() / 2, false);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        n nVar = this.f16480a;
        if (nVar == null) {
            this.b = scaleType;
            return;
        }
        nVar.getClass();
        if (scaleType == null) {
            return;
        }
        if (o.f16514a[scaleType.ordinal()] == 1) {
            defpackage.e.f("Matrix scale type is not supported");
        } else if (scaleType != nVar.v) {
            nVar.v = scaleType;
            nVar.f();
        }
    }

    public void setZoomTransitionDuration(int i2) {
        this.f16480a.b = i2;
    }

    public void setZoomable(boolean z) {
        n nVar = this.f16480a;
        nVar.u = z;
        nVar.f();
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhotoView(Context context) {
        this(context, null);
    }
}
