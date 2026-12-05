package com.google.maps.android.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;

/* JADX INFO: loaded from: classes4.dex */
public class RotationLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23451a;

    public RotationLayout(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i2 = this.f23451a;
        if (i2 == 0) {
            super.dispatchDraw(canvas);
            return;
        }
        if (i2 == 1) {
            canvas.translate(getWidth(), b.DEFAULT_ASPECT_RATIO);
            canvas.rotate(90.0f, getWidth() / 2, b.DEFAULT_ASPECT_RATIO);
            canvas.translate(getHeight() / 2, getWidth() / 2);
        } else if (i2 == 2) {
            canvas.rotate(180.0f, getWidth() / 2, getHeight() / 2);
        } else {
            canvas.translate(b.DEFAULT_ASPECT_RATIO, getHeight());
            canvas.rotate(270.0f, getWidth() / 2, b.DEFAULT_ASPECT_RATIO);
            canvas.translate(getHeight() / 2, (-getWidth()) / 2);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4 = this.f23451a;
        if (i4 != 1 && i4 != 3) {
            super.onMeasure(i2, i3);
        } else {
            super.onMeasure(i2, i3);
            setMeasuredDimension(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public void setViewRotation(int i2) {
        this.f23451a = ((i2 + 360) % 360) / 90;
    }

    public RotationLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public RotationLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }
}
