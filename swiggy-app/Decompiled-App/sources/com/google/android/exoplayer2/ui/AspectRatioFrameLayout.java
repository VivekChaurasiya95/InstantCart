package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f19325d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f19326a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19327c;

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19327c = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, w.AspectRatioFrameLayout, 0, 0);
            try {
                this.f19327c = typedArrayObtainStyledAttributes.getInt(w.AspectRatioFrameLayout_resize_mode, 0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        this.f19326a = new b(this);
    }

    public int getResizeMode() {
        return this.f19327c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004a, code lost:
    
        if (r4 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004c, code lost:
    
        r2 = r2 * r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004f, code lost:
    
        r1 = r1 / r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005e, code lost:
    
        if (r4 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) goto L23;
     */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i2, int i3) {
        float f2;
        super.onMeasure(i2, i3);
        if (this.b <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f3 = measuredWidth;
        float f4 = measuredHeight;
        float f5 = (this.b / (f3 / f4)) - 1.0f;
        float fAbs = Math.abs(f5);
        b bVar = this.f19326a;
        if (fAbs <= 0.01f) {
            if (bVar.b) {
                return;
            }
            bVar.b = true;
            ((AspectRatioFrameLayout) bVar.f19379c).post(bVar);
            return;
        }
        int i4 = this.f19327c;
        if (i4 == 0) {
            f2 = this.b;
        } else if (i4 == 1) {
            float f6 = f3 / this.b;
            measuredHeight = (int) f6;
        } else if (i4 == 2) {
            float f7 = f4 * this.b;
            measuredWidth = (int) f7;
        } else if (i4 == 4) {
            f2 = this.b;
        }
        if (!bVar.b) {
            bVar.b = true;
            ((AspectRatioFrameLayout) bVar.f19379c).post(bVar);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public void setAspectRatio(float f2) {
        if (this.b != f2) {
            this.b = f2;
            requestLayout();
        }
    }

    public void setAspectRatioListener(a aVar) {
    }

    public void setResizeMode(int i2) {
        if (this.f19327c != i2) {
            this.f19327c = i2;
            requestLayout();
        }
    }

    public AspectRatioFrameLayout(Context context) {
        this(context, null);
    }
}
